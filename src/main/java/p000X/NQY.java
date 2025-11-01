package p000X;

import android.content.DialogInterface;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.runtimepermissions.RequestPermissionsConfig;

/* loaded from: classes9.dex */
public final class NQY implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2796$t;
    public final Object A00;
    public final boolean A01;

    public NQY(NNZ nnz, int i, boolean z) {
        this.f2796$t = i;
        this.A00 = nnz;
        this.A01 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        AccountLoginSegueRecBaseData accountLoginSegueRecBaseData;
        AccountCandidateModel accountCandidateModel;
        C46203LtD c46203LtD;
        int i2 = this.f2796$t;
        NNZ nnz = (NNZ) this.A00;
        if (i2 != 0) {
            OZR ozr = nnz.A09;
            C49550NqR c49550NqR = (C49550NqR) ozr;
            if (1 - c49550NqR.f2894$t == 0) {
                ((AbstractC44967LEr) c49550NqR.A00).A1a();
            }
            NPK npkA0K = AbstractC44810L6p.A0K(nnz.A04);
            FbUserSession fbUserSession = nnz.A02;
            EnumC46611MHt enumC46611MHt = nnz.A0A instanceof LtK ? EnumC46611MHt.A1d : EnumC46611MHt.A21;
            boolean z = this.A01;
            npkA0K.A0K(enumC46611MHt, nnz.A0G, NNZ.A00(nnz), z);
            if (z) {
                if (nnz.A06(fbUserSession, false, false)) {
                    return;
                }
                ozr.CI9(2132024880);
                return;
            } else {
                C51q c51qA0S = AbstractC44815L6u.A0S(nnz);
                String[] strArr = NNZ.A0J;
                C6F3 c6f3 = new C6F3();
                c6f3.A00 = 0;
                c51qA0S.AHe(new RequestPermissionsConfig(c6f3), new M0k(nnz, fbUserSession, 0), strArr);
                dialogInterface.dismiss();
                return;
            }
        }
        NPK npkA0K2 = AbstractC44810L6p.A0K(nnz.A04);
        EnumC46611MHt enumC46611MHt2 = nnz.A0A instanceof LtK ? EnumC46611MHt.A1e : EnumC46611MHt.A22;
        npkA0K2.A0K(enumC46611MHt2, nnz.A0G, NNZ.A00(nnz), this.A01);
        OZR ozr2 = nnz.A09;
        String str = nnz.A0E;
        C49550NqR c49550NqR2 = (C49550NqR) ozr2;
        switch (c49550NqR2.f2894$t) {
            case 1:
                C46193Lt3 c46193Lt3 = (C46193Lt3) c49550NqR2.A00;
                C28051Cd c28051Cd = C46193Lt3.A0x;
                c46193Lt3.A0F = true;
                c46193Lt3.A0C = str;
                c46193Lt3.A1d();
                break;
            case 2:
                LtJ ltJ = (LtJ) c49550NqR2.A00;
                accountLoginSegueRecBaseData = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ).A02;
                accountCandidateModel = ltJ.A00;
                c46203LtD = ltJ;
                accountLoginSegueRecBaseData.A02 = accountCandidateModel;
                c46203LtD.A1b(EnumC46585MGs.A0I);
                break;
            case 3:
                C46203LtD c46203LtD2 = (C46203LtD) c49550NqR2.A00;
                accountLoginSegueRecBaseData = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46203LtD2).A02;
                accountCandidateModel = c46203LtD2.A00;
                c46203LtD = c46203LtD2;
                accountLoginSegueRecBaseData.A02 = accountCandidateModel;
                c46203LtD.A1b(EnumC46585MGs.A0I);
                break;
        }
        dialogInterface.dismiss();
        C18O.A1H(C18P.A0V(nnz.A06), C18N.A0S(AbstractC37941kT.A0N, AbstractC44812L6r.A12(nnz.A08)), NNZ.A00(nnz));
    }
}
