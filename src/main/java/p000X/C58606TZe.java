package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.TZe, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58606TZe implements U7T {

    /* renamed from: $t */
    public final int f3346$t;
    public final Object A00;

    @NeverInline
    public C58606TZe(Object obj, int i) {
        this.f3346$t = i;
        this.A00 = obj;
    }

    @Override // p000X.U7T
    public void dispose() {
        switch (this.f3346$t) {
            case 0:
                ((TD9) this.A00).A01 = null;
                break;
            case 1:
                TDQ tdq = (TDQ) this.A00;
                C57156Sh9 c57156Sh9 = tdq.A03;
                if (c57156Sh9 != null) {
                    c57156Sh9.A03 = false;
                }
                tdq.A03 = null;
                break;
            case 2:
                ((C58713TbQ) this.A00).A06 = true;
                break;
            case 3:
                ((C58628Ta1) this.A00).A00.invoke();
                break;
            case 4:
                C40983JaD c40983JaD = (C40983JaD) this.A00;
                if (!c40983JaD.A0N) {
                    c40983JaD.A0N = true;
                    c40983JaD.A0C = null;
                    break;
                }
                break;
            default:
                DialogC37351HoZ dialogC37351HoZ = (DialogC37351HoZ) this.A00;
                dialogC37351HoZ.dismiss();
                dialogC37351HoZ.A00.A02();
                break;
        }
    }
}
