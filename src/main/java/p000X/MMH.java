package p000X;

import android.text.TextUtils;
import android.util.JsonWriter;
import com.facebook.proxygen.TraceFieldType;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class MMH extends Exception {
    public static final Set A00 = AnonymousClass001.A0y(new String[]{TraceFieldType.ErrorCode, TraceFieldType.ErrorDomain, "description"});
    public Map mAdditionalAnnotations;
    public String mStatusCode;
    public EnumC46609MHr mType;

    public String A00() throws IOException {
        try {
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            jsonWriter.beginObject();
            jsonWriter.name(TraceFieldType.ErrorDomain).value(this.mType.name());
            if (!TextUtils.isEmpty(this.mStatusCode)) {
                jsonWriter.name(TraceFieldType.ErrorCode).value(this.mStatusCode);
            }
            if (!TextUtils.isEmpty(getMessage())) {
                jsonWriter.name("description").value(getMessage().length() > 200 ? getMessage().substring(0, 200) : getMessage());
            }
            Map map = this.mAdditionalAnnotations;
            if (map != null && !map.isEmpty()) {
                Iterator itA12 = AnonymousClass001.A12(this.mAdditionalAnnotations);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    if (!A00.contains(entryA13.getKey())) {
                        jsonWriter.name(AnonymousClass001.A0j(entryA13)).value(AnonymousClass001.A0i(entryA13));
                    }
                }
            }
            jsonWriter.endObject();
            return stringWriter.toString();
        } catch (IOException e) {
            AbstractC19000nL.A04("AssetLoadException", "Failed to convert AssetLoadException to JSON string", e);
            return "";
        }
    }
}
