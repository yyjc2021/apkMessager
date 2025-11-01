package p000X;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QON {
    public final String A00;
    public final Map A01;
    public final Qm5 A02;
    public final C54056QnG A03;
    public final QW9 A04;
    public volatile C53567QOj A05;

    public QON(String str, Map map, QQW qqw, C54056QnG c54056QnG, QW9 qw9) {
        this.A03 = c54056QnG;
        this.A00 = str;
        this.A02 = new Qm5(qqw);
        this.A04 = qw9;
        byte[] bArr = AbstractC54088QoN.A07;
        this.A01 = map.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Request{method=");
        sbA0k.append(this.A00);
        sbA0k.append(", url=");
        sbA0k.append(this.A03);
        sbA0k.append(", tags=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0f(sbA0k);
    }
}
