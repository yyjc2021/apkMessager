package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class LCx {
    public final String A00;
    public final String A01;
    public final Map A02;

    public LCx(String str, String str2, Map map) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = map;
    }

    public ImmutableList A00() {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator itA12 = AnonymousClass001.A12(this.A02);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            builder.add((Object) new BasicNameValuePair((String) entry.getKey(), (String) entry.getValue()));
        }
        return builder.build();
    }
}
