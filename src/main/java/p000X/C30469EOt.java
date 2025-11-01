package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.EOt */
/* loaded from: classes7.dex */
public final class C30469EOt extends C4K7 {
    public int A00;
    public int A01;
    public Context A02;
    public C5Z2 A03;
    public FbUserSession A04;
    public C34078G3q A05;
    public C33816FwC A06;
    public MigColorScheme A07;
    public String A08;
    public List A09;

    public static final void A00(View.OnClickListener onClickListener, View view, C30469EOt c30469EOt) {
        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b14a6);
        C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type com.facebook.widget.text.BetterButton");
        TextView textView = (TextView) viewFindViewById;
        textView.setText(c30469EOt.A08);
        textView.setBackgroundColor(c30469EOt.A00);
        textView.setTextColor(c30469EOt.A01);
        textView.setOnClickListener(onClickListener);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        EPC epc = (EPC) c44c;
        C24750yX.A0G(epc, 0);
        List list = this.A09;
        if (((FUx) list.get(i)).A00 != 0) {
            C32398FFm c32398FFm = ((FG4) epc).A00;
            EYC eyc = ((FUx) list.get(i)).A01;
            if (eyc != null) {
                FbUserSession fbUserSession = this.A04;
                c32398FFm.A09 = eyc;
                C32398FFm.A01(fbUserSession, c32398FFm);
            }
            MigColorScheme migColorScheme = this.A07;
            int iB7S = migColorScheme.B7S();
            if (c32398FFm.A02 != iB7S) {
                c32398FFm.A02 = iB7S;
                C32398FFm.A03(c32398FFm);
                C32398FFm.A02(c32398FFm);
            }
            C18P.A11(c32398FFm, migColorScheme);
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        C5Z2 c5z2 = this.A03;
        if (i == 0) {
            View viewInflate = LayoutInflater.from(c5z2).inflate(C01932._name_removed__res_0x7f1e044f, viewGroup, false);
            View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b056c);
            C24750yX.A0C(viewFindViewById);
            AbstractC22355AkG.A16((TextView) viewFindViewById, this.A07);
            EPC epc = new EPC(viewInflate);
            A00(new ViewOnClickListenerC34508Gag(AbstractC29061Hl.A06(this.A04, 99682), this, 28), viewInflate, this);
            return epc;
        }
        C32398FFm c32398FFm = new C32398FFm(this.A04, c5z2);
        ECG.A1A(c32398FFm, -1, -2);
        FG4 fg4 = new FG4(c32398FFm);
        View viewFindViewById2 = c32398FFm.findViewById(R.id._name_removed__res_0x7f0b0571);
        C24750yX.A0K(viewFindViewById2, "null cannot be cast to non-null type com.facebook.messaging.contacts.picker.common.ContactPickerListItem");
        fg4.A00 = (C32398FFm) viewFindViewById2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ViewOnClickListenerC34508Gag viewOnClickListenerC34508Gag = new ViewOnClickListenerC34508Gag(fg4, this, 29);
        c32398FFm.setOnClickListener(viewOnClickListenerC34508Gag);
        View viewFindViewById3 = c32398FFm.findViewById(R.id._name_removed__res_0x7f0b14a7);
        C24750yX.A0K(viewFindViewById3, C18M.A00(4));
        ((ViewStub) viewFindViewById3).setOnInflateListener(new ViewStubOnInflateListenerC34518Gaq(viewOnClickListenerC34508Gag, this));
        return fg4;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A09.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return ((FUx) this.A09.get(i)).A00;
    }
}
