package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9xP */
/* loaded from: classes5.dex */
public final class C209349xP {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public static final void A00(DialogInterfaceC37358Hog dialogInterfaceC37358Hog) {
        try {
            dialogInterfaceC37358Hog.show();
        } catch (WindowManager.BadTokenException e) {
            C78343kV.A03.A03("VideoChatLinkDialogs", "Cannot display alert dialog", e, C18N.A1Z());
        }
    }

    public final void A01(Context context, DialogInterface.OnClickListener onClickListener, FbUserSession fbUserSession) {
        boolean zA0V = C24750yX.A0V(fbUserSession, context);
        C273418w.A0G(this.A02);
        C273318u.A06(this.A00.A00.A00, 68401);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A01);
        C24750yX.A0I(context, migColorSchemeA0o);
        C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0o);
        C273418w.A0G(this.A02);
        c23061AwO.A0M(2132031544);
        C273418w.A0G(this.A02);
        c23061AwO.A05(2132031545);
        c23061AwO.A0K(zA0V);
        c23061AwO.A0D(onClickListener, 2132019628);
        c23061AwO.A07(A6s.A00);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
        dialogInterfaceC37358HogA0L.setOnShowListener(new DialogInterfaceOnShowListenerC22880AtC(dialogInterfaceC37358HogA0L, 2));
        A00(dialogInterfaceC37358HogA0L);
    }

    public final void A02(Context context, FbUserSession fbUserSession, String str, boolean z) {
        AbstractC93764aE.A13(context, fbUserSession, str);
        C8BY c8by = (C8BY) AbstractC93754aD.A0m(this.A00, fbUserSession, 66419);
        if (!c8by.A0v()) {
            if (c8by.A1W.A00 != 0) {
                C8ML c8mlA00 = ((C8MG) C273418w.A0D(c8by.A0r)).A00(c8by.A0M, C8MK.A03, AbstractC186988qx.A03(c8by.A0X.get()).localCallId);
                c8mlA00.A03 = "VideoChatLinkDialogs";
                c8mlA00.A07 = true;
                C8BY.A0E(c8mlA00, c8by, "VideoChatLinkDialogs");
                return;
            }
            return;
        }
        String strA09 = ((C40611px) AbstractC165617oR.A0m(this.A00, fbUserSession, 66479)).A09();
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        C8JM c8jm = (C8JM) C1C7.A03(interfaceC76673fl, fbUserSession, 68187);
        C8JM.A09(c8jm, "meetup_creator_end_room_dialog_shown", strA09, null);
        AbstractC165627oS.A1P(C78343kV.A03, "meetup_creator_end_room_dialog_shown", strA09);
        C273418w c273418wA01 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 68125);
        C273318u.A06(interfaceC76673fl, 68401);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A01);
        C24750yX.A0I(context, migColorSchemeA0o);
        C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0o);
        c23061AwO.A0C(new DialogInterfaceOnClickListenerC21086A6m(context, fbUserSession, c273418wA01, this, c8jm, strA09, str, z), 2132019641);
        c23061AwO.A0D(new A6l(fbUserSession, c273418wA01, this, c8jm, str, 1, z), 2132031883);
        c23061AwO.A0M(2132019629);
        c23061AwO.A05(2132031543);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
        dialogInterfaceC37358HogA0L.setOnShowListener(new DialogInterfaceOnShowListenerC22880AtC(dialogInterfaceC37358HogA0L, 1));
        A00(dialogInterfaceC37358HogA0L);
    }
}
