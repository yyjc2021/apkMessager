package p000X;

/* renamed from: X.2aK */
/* loaded from: classes2.dex */
public final class C53702aK extends C49712Gx {
    public C27O A00;
    public int[] A01;
    public boolean[] A02;

    @Override // p000X.C49712Gx, p000X.C4JP
    public void CgP(AnonymousClass277 anonymousClass277, int i) {
        C24750yX.A0G(anonymousClass277, 0);
        float f = i;
        C27O c27o = this.A00;
        if (c27o == null) {
            c27o = new C27O();
            this.A00 = c27o;
        }
        c27o.A02(anonymousClass277, f);
        boolean[] zArr = this.A02;
        if (zArr != null) {
            zArr[anonymousClass277.mIntValue] = false;
        }
    }
}
