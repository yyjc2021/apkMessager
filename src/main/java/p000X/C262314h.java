package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.14h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C262314h {
    public C262414i A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public List A06;
    public Map A07;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{clientIdentifier='");
        sbA0k.append(this.A01);
        sbA0k.append("', willTopic='");
        sbA0k.append(this.A05);
        sbA0k.append("', willMessage='");
        sbA0k.append(this.A04);
        sbA0k.append("', userName='");
        sbA0k.append(this.A00);
        sbA0k.append("', phpOverride='");
        sbA0k.append(this.A03);
        sbA0k.append("'");
        return AnonymousClass001.A0f(sbA0k);
    }
}
