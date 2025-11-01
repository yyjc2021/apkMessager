package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Jnk */
/* loaded from: classes8.dex */
public final class C41797Jnk {
    public static final AtomicInteger A03 = AbstractC36437HSs.A16();
    public final C273418w A02 = AbstractC165607oQ.A0L();
    public final C273418w A01 = C273518x.A00(16795);
    public final int A00 = A03.getAndIncrement();

    public final void A00() {
        String str;
        String str2;
        C0M4 c0m4 = this.A01.A00;
        C56022ep c56022ep = (C56022ep) ((C2TX) c0m4.get()).A00().orNull();
        if (c56022ep == null || (str = c56022ep.A01) == null) {
            str = "(null)";
        }
        C56022ep c56022ep2 = (C56022ep) ((C2TX) c0m4.get()).A00().orNull();
        if (c56022ep2 == null || (str2 = c56022ep2.A02) == null) {
            str2 = "(null)";
        }
        A05("surface_class", str);
        A05("surface_tag", str2);
    }

    public final void A01(int i) {
        C273418w.A0C(this.A02).markerEnd(388901706, i, (short) 3);
    }

    public final void A02(int i) {
        C273418w.A0C(this.A02).markerEnd(388901706, i, (short) 2);
    }

    public final void A03(int i) {
        C273418w.A0C(this.A02).markerStart(388901706, i);
    }

    public final void A04(String str) {
        C24750yX.A0G(str, 0);
        C273418w.A0C(this.A02).markerPoint(388901706, this.A00, str);
    }

    public final void A05(String str, String str2) {
        C24750yX.A0G(str2, 1);
        C273418w.A0C(this.A02).markerAnnotate(388901706, this.A00, str, str2);
    }
}
