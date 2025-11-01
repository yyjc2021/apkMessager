package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes6.dex */
public final class DNZ implements InterfaceC30155EAp {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ B65 A01;
    public final /* synthetic */ C03G A02;
    public final /* synthetic */ boolean A03;

    public DNZ(Context context, B65 b65, C03G c03g, boolean z) {
        this.A00 = context;
        this.A01 = b65;
        this.A02 = c03g;
        this.A03 = z;
    }

    @Override // p000X.InterfaceC30155EAp
    public void ByR(View view, String str) {
        if (str != null) {
            GSl.A03(this.A00, view, AbstractC165627oS.A0o(this.A01.A08), str);
        }
    }

    @Override // p000X.InterfaceC30155EAp
    public void CNY(String str) {
        ThreadKey threadKey;
        if (str != null) {
            B65 b65 = this.A01;
            AbstractC26414Cd5.A00(AbstractC22352AkD.A09(b65), b65.A06, str, null, "channel_invite_link_sheet", B65.A02(b65, this.A03));
            C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
            Community community = b65.A04;
            Long lA12 = null;
            String str2 = community != null ? community.A0U : null;
            ThreadSummary threadSummary = b65.A06;
            if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                lA12 = AbstractC165607oQ.A12(threadKey);
            }
            c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, str2, null, String.valueOf(lA12), null, null, "invite_link_settings", "view_qr_code", "thread_settings", null, null));
        }
    }

    @Override // p000X.InterfaceC30155EAp
    public void CPw() {
        String str;
        B65 b65 = this.A01;
        C22724AqU c22724AqU = b65.A02;
        if (c22724AqU == null) {
            str = "cmLogger";
        } else {
            c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "invite_link_settings", "render_chat_reset_invite_link_confirmation", "thread_settings", null, null));
            if (b65.A05 != null) {
                C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
                Object objA0l = AbstractC165617oR.A0l(b65, 66203);
                C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(b65, c93784aGA0l);
                AbstractC22355AkG.A14(AbstractC93744aC.A05(b65), c23061AwOA0V, 2132020407);
                AbstractC22354AkF.A13(AbstractC93744aC.A05(b65), c23061AwOA0V, 2132019879);
                c23061AwOA0V.A04();
                DDF.A01(c23061AwOA0V, AbstractC93744aC.A05(b65).getString(2132020405), b65, 39);
                DDF.A00(c23061AwOA0V, AbstractC93744aC.A05(b65).getString(2132020406), b65, 40);
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA0V.A0L();
                dialogInterfaceC37358HogA0L.setOnShowListener(new DDM(0, objA0l, dialogInterfaceC37358HogA0L, b65));
                dialogInterfaceC37358HogA0L.show();
                return;
            }
            str = "threadKey";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30155EAp
    public void CTL(String str) {
        String str2;
        Uri uri;
        ThreadKey threadKey;
        String str3;
        if (str != null) {
            B65 b65 = this.A01;
            FbUserSession fbUserSession = b65.A00;
            String str4 = null;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            Context context = this.A00;
            FLX flx = FLX.A02;
            ThreadSummary threadSummary = b65.A06;
            if (threadSummary != null) {
                str2 = threadSummary.A1s;
                uri = threadSummary.A0S;
                threadKey = threadSummary.A0i;
            } else {
                str2 = null;
                uri = null;
                threadKey = null;
            }
            Community community = b65.A04;
            if (community != null) {
                str3 = community.A0U;
                str4 = community.A0T;
            } else {
                str3 = null;
            }
            GSl.A01(context, uri, fbUserSession, flx, threadKey, C18O.A0Z(), str, str2, "thread_settings", "channel_invite_link_screen", str3, str4, null, false, false);
        }
    }

    @Override // p000X.InterfaceC30155EAp
    public void CUB(String str) {
        Object obj = this.A02.element;
        if (obj != null) {
            if (this.A01.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            GSl.A04(this.A00, (String) obj);
        }
    }

    @Override // p000X.InterfaceC30155EAp
    public void CaJ(boolean z) {
    }
}
