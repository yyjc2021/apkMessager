package p000X;

import com.facebook.endtoend.EndToEnd;

/* renamed from: X.N0c */
/* loaded from: classes9.dex */
public final class C48362N0c {
    public final C273418w A02 = C18N.A0L();
    public final C273418w A01 = C273518x.A00(16683);
    public final InterfaceC36412HRm A05 = (InterfaceC36412HRm) C272118f.A01(98432);
    public final C273418w A04 = ECG.A0M();
    public final C273418w A00 = C273318u.A00(132363);
    public final C273418w A03 = C273318u.A00(131282);

    public final boolean A00(String str) {
        C44955LEa c44955LEa = (C44955LEa) C273418w.A0D(this.A03);
        MJG mjg = MJG.A0U;
        c44955LEa.A02.get();
        if (AbstractC28351Dx.A01 || EndToEnd.isRunningEndToEndTest()) {
            return false;
        }
        C0M4 c0m4 = c44955LEa.A01;
        int iA01 = AbstractC44812L6r.A0g(c0m4, mjg).A01(str);
        if (iA01 == -1) {
            return false;
        }
        if (!AbstractC44812L6r.A0g(c0m4, mjg).A02()) {
            C48684NKh.A00((C48684NKh) c44955LEa.A00.get(), mjg.name, str, mjg.A00(iA01), false);
        }
        return iA01 == 1;
    }
}
