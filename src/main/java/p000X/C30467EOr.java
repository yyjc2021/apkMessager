package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.tiles.UserTileView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.EOr */
/* loaded from: classes7.dex */
public final class C30467EOr extends C4K7 {
    public Context A00;
    public LayoutInflater A01;
    public View.OnClickListener A02;
    public FbUserSession A03;
    public C1CI A04;
    public Fu9 A05;
    public GA0 A06;
    public FbSharedPreferences A07;
    public List A08;
    public List A09;
    public List A0A;
    public InterfaceC12750aj A0B;

    public final void A0J(List list) {
        Object obj = this.A0B.get();
        LinkedList linkedListA11 = C18N.A11();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) it.next();
            if (C24750yX.areEqual(messengerAccountInfo != null ? messengerAccountInfo.A0A : null, obj)) {
                linkedListA11.add(0, messengerAccountInfo);
            } else {
                linkedListA11.add(messengerAccountInfo);
            }
        }
        this.A08 = linkedListA11;
        this.A04.A06(new H9T(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0094, code lost:
    
        r0 = r8.A01;
     */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        MessengerAccountInfo messengerAccountInfo;
        int i2;
        int i3;
        String str;
        View view;
        String str2;
        String str3;
        String str4;
        EOz eOz = (EOz) c44c;
        C24750yX.A0G(eOz, 0);
        if (i >= this.A08.size() || (messengerAccountInfo = (MessengerAccountInfo) this.A08.get(i)) == null) {
            throw AnonymousClass001.A0O();
        }
        FbUserSession fbUserSession = this.A03;
        if (eOz instanceof C32135EzZ) {
            C32135EzZ c32135EzZ = (C32135EzZ) eOz;
            c32135EzZ.A07 = messengerAccountInfo;
            View view2 = c32135EzZ.A0I;
            view2.setTag(messengerAccountInfo);
            view2.setClickable(false);
            MessengerAccountInfo messengerAccountInfo2 = c32135EzZ.A07;
            c32135EzZ.A08.A03(C53512a1.A02(C18N.A0a(messengerAccountInfo2 != null ? messengerAccountInfo2.A0A : null)));
            MessengerAccountInfo messengerAccountInfo3 = c32135EzZ.A07;
            c32135EzZ.A03.setText(messengerAccountInfo3 != null ? messengerAccountInfo3.A05 : null);
            TextView textView = c32135EzZ.A02;
            textView.setText(c32135EzZ.A00.getResources().getString(2132029810));
            textView.setVisibility(0);
            AbstractC165617oR.A11(view2, c32135EzZ.A00.getColor(C01872._name_removed__res_0x7f1802b4));
            Iterator itA0z = C18N.A0z(c32135EzZ.A05);
            while (true) {
                i3 = 8;
                if (!itA0z.hasNext()) {
                    for (LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo : c32135EzZ.A09) {
                        MessengerAccountInfo messengerAccountInfo4 = c32135EzZ.A07;
                        if (messengerAccountInfo4 == null || (str3 = messengerAccountInfo4.A0A) == null || str3.length() == 0 || !str3.equals(linkedFbUserFromIgSessionInfo.A02)) {
                        }
                    }
                    c32135EzZ.A01.setVisibility(0);
                    ViewOnClickListenerC34510Gai.A01(c32135EzZ.A01, c32135EzZ, 2);
                    return;
                }
                FirstPartySsoSessionInfo firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) itA0z.next();
                MessengerAccountInfo messengerAccountInfo5 = c32135EzZ.A07;
                if (messengerAccountInfo5 != null && (str4 = messengerAccountInfo5.A0A) != null && str4.length() != 0 && str4.equals(firstPartySsoSessionInfo.A08)) {
                    break;
                }
            }
        } else {
            if (eOz instanceof C32134EzY) {
                eOz.A0I.setTag("add_account_view_tag");
                return;
            }
            C32136Eza c32136Eza = (C32136Eza) eOz;
            C24750yX.A0G(fbUserSession, 0);
            C28051Cd c28051Cd = c32136Eza.A0D;
            if (c28051Cd != null) {
                c32136Eza.A0C.DH1(c32136Eza.A0B, c28051Cd);
                c32136Eza.A0D = null;
            }
            c32136Eza.A0A = messengerAccountInfo;
            c32136Eza.A0I.setTag(messengerAccountInfo);
            MessengerAccountInfo messengerAccountInfo6 = c32136Eza.A0A;
            if (messengerAccountInfo6 == null) {
                throw AnonymousClass001.A0O();
            }
            c32136Eza.A0E.A03(C53512a1.A02(C18N.A0a(messengerAccountInfo6.A0A)));
            c32136Eza.A04.setText(messengerAccountInfo6.A05);
            String strA00 = c32136Eza.A09.A00(messengerAccountInfo6.A01);
            TextView textView2 = c32136Eza.A02;
            if (strA00 == null) {
                i2 = 4;
            } else {
                textView2.setText(strA00);
                i2 = 0;
            }
            textView2.setVisibility(i2);
            C28051Cd c28051Cd2 = C30721Ph.A02;
            MessengerAccountInfo messengerAccountInfo7 = c32136Eza.A0A;
            String str5 = messengerAccountInfo7 != null ? messengerAccountInfo7.A0A : null;
            if (str5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C28051Cd c28051CdA00 = AbstractC1083156q.A00(str5, true);
            c32136Eza.A0D = c28051CdA00;
            if (c28051CdA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            FbSharedPreferences fbSharedPreferences = c32136Eza.A0C;
            C32136Eza.A00(c32136Eza, fbSharedPreferences.Atr(c28051CdA00, 0));
            fbSharedPreferences.CmX(c32136Eza.A0B, c28051CdA00);
            Iterator itA0z2 = C18N.A0z(c32136Eza.A07);
            while (true) {
                i3 = 8;
                if (!itA0z2.hasNext()) {
                    for (LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo2 : c32136Eza.A0F) {
                        MessengerAccountInfo messengerAccountInfo8 = c32136Eza.A0A;
                        if (messengerAccountInfo8 == null || (str = messengerAccountInfo8.A0A) == null || str.length() == 0 || !str.equals(linkedFbUserFromIgSessionInfo2.A02)) {
                        }
                    }
                    c32136Eza.A01.setVisibility(0);
                    return;
                }
                FirstPartySsoSessionInfo firstPartySsoSessionInfo2 = (FirstPartySsoSessionInfo) itA0z2.next();
                MessengerAccountInfo messengerAccountInfo9 = c32136Eza.A0A;
                if (messengerAccountInfo9 != null && (str2 = messengerAccountInfo9.A0A) != null && str2.length() != 0 && str2.equals(firstPartySsoSessionInfo2.A08)) {
                    break;
                }
            }
            view = c32136Eza.A01;
        }
        view.setVisibility(i3);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        View viewInflate;
        C44C c44c;
        C44C c32134EzY;
        C24750yX.A0G(viewGroup, 0);
        if (i == 0) {
            viewInflate = this.A01.inflate(C01932._name_removed__res_0x7f1e0037, viewGroup, false);
            List list = C44C.A0J;
            FbUserSession fbUserSession = this.A03;
            Context context = this.A00;
            C24750yX.A0B(context);
            List list2 = this.A0A;
            List list3 = this.A09;
            C18P.A1I(fbUserSession, viewInflate);
            AbstractC93754aD.A1M(list2, list3);
            C32135EzZ c32135EzZ = new C32135EzZ(viewInflate);
            c32135EzZ.A04 = fbUserSession;
            c32135EzZ.A00 = context;
            c32135EzZ.A06 = this;
            c32135EzZ.A05 = new C08060Dl(list2);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            c32135EzZ.A09 = arrayListA0t;
            arrayListA0t.addAll(list3);
            c32135EzZ.A03 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b0f3b);
            c32135EzZ.A02 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b0fd2);
            c32135EzZ.A08 = (UserTileView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0d6b);
            c32135EzZ.A01 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b11e1);
            c44c = c32135EzZ;
        } else {
            if (i != 1 && i == 2) {
                viewInflate = this.A01.inflate(C01932._name_removed__res_0x7f1e004a, viewGroup, false);
                List list4 = C44C.A0J;
                C24750yX.A0G(viewInflate, 1);
                c32134EzY = new C32134EzY(viewInflate);
                viewInflate.setOnClickListener(this.A02);
                return c32134EzY;
            }
            viewInflate = this.A01.inflate(C01932._name_removed__res_0x7f1e0037, viewGroup, false);
            List list5 = C44C.A0J;
            FbUserSession fbUserSession2 = this.A03;
            Context context2 = this.A00;
            C24750yX.A0B(context2);
            GA0 ga0 = this.A06;
            FbSharedPreferences fbSharedPreferences = this.A07;
            C1CI c1ci = this.A04;
            List list6 = this.A0A;
            List list7 = this.A09;
            C24750yX.A0G(fbUserSession2, 1);
            AbstractC22363AkO.A0u(2, viewInflate, ga0, fbSharedPreferences, c1ci);
            AbstractC22360AkL.A1Q(list6, list7);
            C32136Eza c32136Eza = new C32136Eza(viewInflate);
            c32136Eza.A05 = fbUserSession2;
            c32136Eza.A00 = context2;
            c32136Eza.A09 = ga0;
            c32136Eza.A0C = fbSharedPreferences;
            c32136Eza.A06 = c1ci;
            c32136Eza.A08 = this;
            c32136Eza.A07 = new C08060Dl(list6);
            c32136Eza.A0F = list7;
            c32136Eza.A0B = new C35696Gyu(c1ci, c32136Eza, 0);
            View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0f3b);
            String strA00 = AbstractC36434HSp.A00(0);
            C24750yX.A0K(viewFindViewById, strA00);
            c32136Eza.A04 = (TextView) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0fd2);
            C24750yX.A0K(viewFindViewById2, strA00);
            c32136Eza.A02 = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0d6b);
            C24750yX.A0K(viewFindViewById3, "null cannot be cast to non-null type com.facebook.user.tiles.UserTileView");
            c32136Eza.A0E = (UserTileView) viewFindViewById3;
            View viewFindViewById4 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b17d1);
            C24750yX.A0K(viewFindViewById4, strA00);
            c32136Eza.A03 = (TextView) viewFindViewById4;
            View viewFindViewById5 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b11e1);
            c32136Eza.A01 = viewFindViewById5;
            ViewOnClickListenerC34510Gai.A01(viewFindViewById5, c32136Eza, 0);
            c44c = c32136Eza;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32134EzY = c44c;
        viewInflate.setOnClickListener(this.A02);
        return c32134EzY;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A08.size() + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        int iAreEqual;
        if (i == this.A08.size()) {
            return 2;
        }
        MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) this.A08.get(i);
        if (i == 0) {
            iAreEqual = C24750yX.areEqual(this.A0B.get(), messengerAccountInfo != null ? messengerAccountInfo.A0A : null);
        } else {
            iAreEqual = 0;
        }
        return iAreEqual ^ 1;
    }
}
