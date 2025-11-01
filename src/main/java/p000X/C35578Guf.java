package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.mesetting.pendingchatssetting.PendingChatsSetting;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.List;

/* renamed from: X.Guf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35578Guf implements UBW {

    /* renamed from: $t */
    public final int f1920$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public C35578Guf(int i, int i2, Object obj, Object obj2) {
        this.f1920$t = i2;
        this.A02 = obj;
        this.A01 = obj2;
        this.A00 = i;
    }

    @Override // p000X.UBW
    public final void onClick(View view) throws NumberFormatException {
        G01 g01;
        switch (this.f1920$t) {
            case 0:
                ((HMX) this.A02).CAN((C31734ErZ) this.A01, this.A00);
                break;
            case 1:
                C24575Bi0 c24575Bi0 = (C24575Bi0) this.A02;
                c24575Bi0.A01.A0K((C03R) this.A01, this.A00, c24575Bi0.A05);
                break;
            case 2:
                ImmutableMap immutableMap = RegularImmutableMap.A03;
                B43 b43 = (B43) this.A02;
                ContextualProfileLoggingData contextualProfileLoggingDataA0g = ECG.A0g(b43.A1Y().A0i, immutableMap, "", "user_list_item");
                C8VI c8vi = (C8VI) AbstractC165617oR.A0l(b43, 65790);
                FbUserSession fbUserSessionA1X = b43.A1X();
                Context contextRequireContext = b43.requireContext();
                User user = ((C28565Dct) ((List) this.A01).get(this.A00)).A03;
                C24750yX.A0B(user);
                C8VI.A00(contextRequireContext, b43.getParentFragmentManager(), fbUserSessionA1X, null, b43.A1Y().A0c, b43.A1Y().A0i, c8vi, user, null, contextualProfileLoggingDataA0g, true);
                break;
            default:
                GC1 gc1 = (GC1) AbstractC272018e.A05(100085);
                PendingChatsSetting pendingChatsSetting = (PendingChatsSetting) this.A02;
                FbUserSession fbUserSession = pendingChatsSetting.A01;
                gc1.A00(fbUserSession, "PendingChatsSetting");
                if (this.A00 > 0 && (g01 = pendingChatsSetting.A06) != null) {
                    C42271tO c42271tO = (C42271tO) this.A01;
                    C24750yX.A0F(c42271tO);
                    C24750yX.A0G(fbUserSession, 0);
                    ((EDC) C273418w.A0D(g01.A01)).A01(null, C2GH.MESSAGE_REQUESTS, c42271tO);
                }
                AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30493EPy.A00(ECH.A08(((GQQ) AbstractC272018e.A05(100080)).A00)), C18M.A00(1579));
                if (abstractC62122riA0G.A0C()) {
                    abstractC62122riA0G.A09("entry_point", "settings");
                    abstractC62122riA0G.A03();
                }
                C273418w.A0G(pendingChatsSetting.A03);
                InterfaceC875145m interfaceC875145m = pendingChatsSetting.A02;
                C24750yX.A0G(interfaceC875145m, 1);
                interfaceC875145m.DA5(new MessageRequestsHomeFragment(), C18M.A00(480));
                break;
        }
    }
}
