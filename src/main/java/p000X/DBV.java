package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.memberactions.resetcommunitynicknamemenuitem.ResetCommunityNicknameMenuItemImplementation;

/* loaded from: classes6.dex */
public final class DBV implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1154$t;
    public final Object A00;
    public final String A01;

    public DBV(String str, Object obj, int i) {
        this.f1154$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        String str;
        Object value;
        C22456Alw c22456Alw;
        switch (this.f1154$t) {
            case 0:
                AbstractC22357AkI.A18(dialogInterface);
                C0C c0c = (C0C) this.A00;
                AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
                if (aiBotCreationViewModel != null) {
                    String str2 = this.A01;
                    C0WC c0wc = aiBotCreationViewModel.A0G;
                    do {
                        value = c0wc.getValue();
                        c22456Alw = (C22456Alw) value;
                    } while (!c0wc.AH4(value, c22456Alw != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw, null, null, null, null, null, null, null, null, null, null, -32769, 1, true, false, false, false, false, false, false) : null));
                    C22550AnU.A0D(aiBotCreationViewModel, str2, ViewModelKt.getViewModelScope(aiBotCreationViewModel), 6);
                }
                C56332fO c56332fOA08 = AbstractC27651CzM.A08(c0c);
                if (C0JZ.A00(c56332fOA08)) {
                    AbstractC22352AkD.A1B(c56332fOA08, "enhanced_creation_drafts_alert_continue_clicked");
                    c56332fOA08.Beo();
                    return;
                }
                return;
            case 1:
                B4O b4o = (B4O) this.A00;
                C22724AqU c22724AqU = b4o.A03;
                if (c22724AqU == null) {
                    str = "cmLogger";
                } else {
                    c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "reset_invite_link_confirmation", "community_reset_invite_link", "invite_link_settings", null, null));
                    C273418w.A0C(b4o.A06).markerStart(1072839062);
                    String str3 = this.A01;
                    C34820Gfu c34820GfuA01 = ((GDQ) AbstractC165617oR.A0l(b4o, 82473)).A01(b4o.requireContext(), 2132020408);
                    c34820GfuA01.ABM();
                    C28533DcN c28533DcN = new C28533DcN(c34820GfuA01, b4o, 5);
                    Context contextRequireContext = b4o.requireContext();
                    FbUserSession fbUserSession = b4o.A00;
                    if (fbUserSession != null) {
                        C273418w.A0J(b4o.A07, c28533DcN, D09.A01(contextRequireContext, fbUserSession, str3));
                        return;
                    }
                    str = "fbUserSession";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
                ResetCommunityNicknameMenuItemImplementation resetCommunityNicknameMenuItemImplementation = (ResetCommunityNicknameMenuItemImplementation) this.A00;
                FbUserSession fbUserSession2 = resetCommunityNicknameMenuItemImplementation.A02;
                Object objA0l = AbstractC22361AkM.A0l(resetCommunityNicknameMenuItemImplementation.A01);
                if (objA0l == null) {
                    throw AnonymousClass001.A0O();
                }
                FragmentActivity fragmentActivityRequireActivity = ((Fragment) objA0l).requireActivity();
                String strA0k = AbstractC93744aC.A0k(resetCommunityNicknameMenuItemImplementation.A00.getResources(), 2132031696);
                C26798Cjj c26798Cjj = (C26798Cjj) C273418w.A0D(resetCommunityNicknameMenuItemImplementation.A04);
                long jA0B = AbstractC22360AkL.A0B(resetCommunityNicknameMenuItemImplementation.A0A, ResetCommunityNicknameMenuItemImplementation.A0B, 1);
                long jA0B2 = AbstractC22358AkJ.A0B(resetCommunityNicknameMenuItemImplementation.A09);
                C24750yX.A0G(fbUserSession2, 0);
                MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                ((C52742Wq) C1C7.A02(null, fbUserSession2, 65699)).A0L(C22463Am3.A00(mutableLiveDataA0A, c26798Cjj, 35), null, null, "", null, jA0B, jA0B2);
                DGL.A00(fragmentActivityRequireActivity, mutableLiveDataA0A, new HK8(fragmentActivityRequireActivity, resetCommunityNicknameMenuItemImplementation, strA0k, 4), 44);
                resetCommunityNicknameMenuItemImplementation.A07.C13("rest_community_nickname");
                ((C26187CWz) C273418w.A0D(resetCommunityNicknameMenuItemImplementation.A03)).A00(this.A01, "", 2, 2);
                return;
            default:
                ((C41870Jqq) this.A00).A02(this.A01, "", C18O.A0x(AbstractC36434HSp.A00(336), "Login"));
                return;
        }
    }
}
