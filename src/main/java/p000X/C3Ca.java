package p000X;

import java.net.InetAddress;

/* renamed from: X.3Ca, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Ca {
    public long A00;
    public InetAddress A01;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InetAddress (");
        sbA0k.append(this.A01);
        sbA0k.append(", expiry: ");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(" ms", sbA0k);
    }
}
