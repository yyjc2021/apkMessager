package p000X;

/* renamed from: X.42B */
/* loaded from: classes3.dex */
public final class C42B {
    public final C0Iy A00 = (C0Iy) AbstractC272018e.A05(131237);

    public void A00(String str, long j) {
        C24750yX.A0G(str, 0);
        C0Iy c0Iy = this.A00;
        synchronized (c0Iy) {
            C0Iy.A00(c0Iy, str).A01 += j;
            c0Iy.A00.fineTimeMs += j;
        }
    }
}
