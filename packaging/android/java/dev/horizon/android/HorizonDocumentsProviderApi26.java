package dev.horizon.android;

import android.annotation.TargetApi;
import android.provider.DocumentsContract;
import java.io.FileNotFoundException;
import org.json.JSONArray;
import org.json.JSONException;

/** API 26 adds SAF document paths; keep its type references out of the API 24 provider. */
@TargetApi(26)
public final class HorizonDocumentsProviderApi26 extends HorizonDocumentsProvider {
    @Override public DocumentsContract.Path findDocumentPath(String parent, String child)
            throws FileNotFoundException {
        try {
            JSONArray ids = new JSONArray(call("path", child, parent == null ? "" : parent));
            java.util.ArrayList<String> path = new java.util.ArrayList<>();
            for (int i = 0; i < ids.length(); i++) path.add(ids.getString(i));
            return new DocumentsContract.Path(parent == null ? "horizon" : null, path);
        } catch (JSONException error) {
            throw new FileNotFoundException("Invalid document path");
        }
    }
}
