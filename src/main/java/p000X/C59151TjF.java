package p000X;

import android.text.TextUtils;

/* renamed from: X.TjF */
/* loaded from: classes11.dex */
public final class C59151TjF implements C0K1 {
    public C0M4 A00;
    public C0M4 A01;
    public String A02;
    public String A03;

    @Override // p000X.C0K1
    public void AFR() {
        C48c c48cA0V = C18P.A0V(this.A00);
        c48cA0V.Co4(((C51042Np) this.A01.get()).A00());
        c48cA0V.commit();
    }

    @Override // p000X.C0K1
    public String Aev() {
        return "";
    }

    @Override // p000X.C0K1
    public String Afu() {
        return C18N.A0Q(this.A00).BGI(((C51042Np) this.A01.get()).A00(), "");
    }

    @Override // p000X.C0K1
    public C0DL Av8() {
        String str = this.A02;
        if (!TextUtils.isEmpty(str)) {
            String str2 = this.A03;
            if (!TextUtils.isEmpty(str2)) {
                return C0DL.A00(str, str2);
            }
        }
        return C0DL.A00;
    }

    @Override // p000X.C0K1
    public void Cxc(String str) {
        C48c c48cA0V = C18P.A0V(this.A00);
        c48cA0V.CkF(((C51042Np) this.A01.get()).A00(), str);
        c48cA0V.commit();
    }

    @Override // p000X.C0K1
    public boolean DHQ(C0DL c0dl) {
        return false;
    }

    @Override // p000X.C0K1
    public void clear() {
    }
}
