package p000X;

import android.graphics.drawable.GradientDrawable;

/* renamed from: X.P2r, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51786P2r extends R6O {
    public RWK A00;
    public R6I A01;
    public C51792P2x A02;
    public C51790P2v A03;

    public static RWK A00(C51786P2r c51786P2r, int i, int i2, boolean z) {
        if (!z) {
            return null;
        }
        if (c51786P2r.A00 == null) {
            InterfaceC55992Rtt interfaceC55992Rtt = ((R6O) c51786P2r).A00;
            AnonymousClass066.A00(interfaceC55992Rtt);
            RWK rwk = new RWK(interfaceC55992Rtt.B7k());
            c51786P2r.A00 = rwk;
            rwk.A00();
        }
        c51786P2r.A00.A01(GradientDrawable.Orientation.BOTTOM_TOP, i, i2);
        return c51786P2r.A00;
    }

    public static R6I A01(AbstractC54072Qnj abstractC54072Qnj, C51786P2r c51786P2r, int i, int i2) {
        R6I r6i = c51786P2r.A01;
        if (r6i == null) {
            c51786P2r.A01 = new R6I(c51786P2r.A04, new C51793P2y(), abstractC54072Qnj);
            AnonymousClass066.A00(((R6O) c51786P2r).A01);
            c51786P2r.A01.A02(i, i2, 0);
            R6I r6i2 = c51786P2r.A01;
            InterfaceC55992Rtt interfaceC55992Rtt = ((R6O) c51786P2r).A00;
            AnonymousClass066.A00(interfaceC55992Rtt);
            r6i2.AAP(interfaceC55992Rtt);
        } else {
            r6i.A02(i, i2, 0);
            c51786P2r.A01.A01 = abstractC54072Qnj;
        }
        return c51786P2r.A01;
    }
}
