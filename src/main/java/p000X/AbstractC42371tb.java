package p000X;

import com.google.common.collect.ImmutableList;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.1tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC42371tb {
    public static ImmutableList A00(String str) throws IOException {
        if (str.isEmpty()) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                builder.add((Object) jSONArray.getString(i));
            }
            return builder.build();
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }

    public static String A01(ImmutableList immutableList) {
        JSONArray jSONArray = new JSONArray();
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            jSONArray.put(immutableList.get(i));
        }
        return jSONArray.toString();
    }
}
