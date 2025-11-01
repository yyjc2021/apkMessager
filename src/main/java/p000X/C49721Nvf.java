package p000X;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.UserMessengerPayHistoryItemView;
import com.facebook.payments.p2p.model.Amount;
import com.google.common.base.Preconditions;

/* renamed from: X.Nvf */
/* loaded from: classes9.dex */
public final class C49721Nvf implements OUI {
    public LayoutInflater A00;
    public InterfaceC76673fl A01;
    public C46869MTt A02;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0006  */
    @Override // p000X.OUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OUH BNu(View view, ViewGroup viewGroup, Object obj) throws Resources.NotFoundException {
        Object objA0C;
        C48050Msk c48050Msk;
        Resources resources;
        int i;
        String string;
        KFK kfk;
        String strA0m;
        if (view != null) {
            boolean z = view instanceof UserMessengerPayHistoryItemView;
            objA0C = view;
            if (!z) {
                objA0C = ECF.A0C(this.A00, viewGroup, C01932._name_removed__res_0x7f1e07e3);
            }
        }
        OUH ouh = (OUH) objA0C;
        C46869MTt c46869MTt = this.A02;
        Preconditions.checkArgument(obj instanceof InterfaceC50614ObU);
        InterfaceC50614ObU interfaceC50614ObU = (InterfaceC50614ObU) obj;
        InterfaceC12750aj interfaceC12750aj = c46869MTt.A03;
        if (interfaceC12750aj.get() == null) {
            c46869MTt.A01.DBR(C46869MTt.class.getSimpleName(), "null ViewerContextUser found when creating params for payment request");
            kfk = null;
        } else {
            HT4 ht4 = (HT4) interfaceC50614ObU;
            C58462jc c58462jcA0K = C18N.A0K(ht4, 693933948, 684260477);
            boolean zEquals = (c58462jcA0K == null || (strA0m = c58462jcA0K.A0m()) == null) ? false : AbstractC44811L6q.A0k(interfaceC12750aj).equals(strA0m);
            AbstractC36437HSs.A1Q(c46869MTt.A02);
            if (zEquals) {
                c58462jcA0K = C18N.A0K(ht4, 693933935, 684260477);
            }
            C49723Nvh c49723Nvh = c58462jcA0K == null ? null : new C49723Nvh(c58462jcA0K);
            Integer num = C0RG.A00;
            Boolean boolA0q = AbstractC22353AkE.A0q(zEquals);
            String strA0l = c49723Nvh != null ? c49723Nvh.A00.A0l() : "";
            Amount amountA0M = AbstractC44813L6s.A0M(interfaceC50614ObU.AYn());
            MJ7 mj7BAP = interfaceC50614ObU.BAP();
            if (mj7BAP == null) {
                mj7BAP = MJ7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
            }
            switch (mj7BAP.ordinal()) {
                case 1:
                    c48050Msk = new C48050Msk();
                    c48050Msk.A01 = EnumC46560MFn.CANCELED;
                    c48050Msk.A00 = Typeface.DEFAULT_BOLD;
                    resources = c46869MTt.A00;
                    i = 2132031662;
                    string = resources.getString(i);
                    break;
                case 2:
                    c48050Msk = new C48050Msk();
                    c48050Msk.A01 = EnumC46560MFn.CANCELED;
                    c48050Msk.A00 = Typeface.DEFAULT_BOLD;
                    resources = c46869MTt.A00;
                    i = 2132031665;
                    string = resources.getString(i);
                    break;
                case 3:
                case 5:
                default:
                    c48050Msk = new C48050Msk();
                    c48050Msk.A01 = EnumC46560MFn.PENDING;
                    c48050Msk.A00 = Typeface.DEFAULT_BOLD;
                    string = "";
                    break;
                case 4:
                case 7:
                case 8:
                    c48050Msk = new C48050Msk();
                    c48050Msk.A01 = EnumC46560MFn.COMPLETED;
                    c48050Msk.A00 = Typeface.DEFAULT;
                    resources = c46869MTt.A00;
                    i = 2132031686;
                    string = resources.getString(i);
                    break;
                case 6:
                    c46869MTt.A01.DBR(C46869MTt.class.getSimpleName(), "A TRANSFER_COMPLETED request is seen by the user.");
                    c48050Msk = new C48050Msk();
                    c48050Msk.A01 = EnumC46560MFn.PENDING;
                    c48050Msk.A00 = Typeface.DEFAULT_BOLD;
                    string = "";
                    break;
            }
            c48050Msk.A02 = string;
            kfk = new KFK(new C40792JSm(new C48049Msj(c48050Msk), amountA0M, boolA0q, num, strA0l), c49723Nvh);
        }
        ouh.D1L(ECI.A0F(this.A01), kfk);
        return ouh;
    }
}
