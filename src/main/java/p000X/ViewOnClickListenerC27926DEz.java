package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.leavecommunityrow.LeaveCommunityRowImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* renamed from: X.DEz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27926DEz implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1184$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public ViewOnClickListenerC27926DEz(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1184$t = i;
        this.A04 = obj4;
        this.A01 = obj2;
        this.A03 = obj5;
        this.A00 = obj;
        this.A02 = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.Pj8] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.util.Map] */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        int iA05;
        int i;
        ThreadKey threadKey;
        String str;
        CO8 co8;
        String str2;
        String str3;
        String str4;
        switch (this.f1184$t) {
            case 0:
                iA05 = C0DX.A05(1520328393);
                Context contextA0B = AbstractC22353AkE.A0B(this.A03);
                MigColorScheme migColorScheme = ((C24466BgF) this.A04).A03;
                C24750yX.A0I(contextA0B, migColorScheme);
                C23061AwO c23061AwO = new C23061AwO(contextA0B, migColorScheme);
                c23061AwO.A0B((GTO) this.A01, 2132025638);
                c23061AwO.A0D((DDF) this.A02, 2132025639);
                c23061AwO.A0M(2132025640);
                c23061AwO.A05(2132025637);
                AbstractC22355AkG.A17(c23061AwO);
                i = 1188172448;
                break;
            case 1:
                iA05 = C0DX.A05(-690858797);
                Community community = (Community) this.A00;
                if (community == null || (threadKey = (ThreadKey) this.A03) == null) {
                    LeaveCommunityRowImplementation leaveCommunityRowImplementation = (LeaveCommunityRowImplementation) this.A04;
                    C273418w.A0G(leaveCommunityRowImplementation.A03);
                    Context context = leaveCommunityRowImplementation.A00;
                    MigColorScheme migColorScheme2 = leaveCommunityRowImplementation.A06;
                    String str5 = (String) ((C03G) this.A02).element;
                    String str6 = (String) ((C03G) this.A01).element;
                    AbstractC22363AkO.A1U(context, migColorScheme2, str5, str6);
                    C23061AwO c23061AwOA00 = C23061AwO.A00(context, migColorScheme2);
                    c23061AwOA00.A0P(str5);
                    c23061AwOA00.A0J(str6);
                    c23061AwOA00.A0D(DCM.A00, 2132029486);
                    AbstractC22355AkG.A17(c23061AwOA00);
                } else {
                    InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                    C1289065j c1289065j = C1289065j.A00;
                    String str7 = community.A0T;
                    boolean zA03 = c1289065j.A03(AbstractC93734aB.A09(str7));
                    LeaveCommunityRowImplementation leaveCommunityRowImplementation2 = (LeaveCommunityRowImplementation) this.A04;
                    C27593CyE c27593CyE = (C27593CyE) C273418w.A0D(leaveCommunityRowImplementation2.A03);
                    FbUserSession fbUserSession = leaveCommunityRowImplementation2.A01;
                    Context context2 = leaveCommunityRowImplementation2.A00;
                    Integer numA00 = c27593CyE.A00(fbUserSession, community);
                    C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                    int iIntValue = numA00.intValue();
                    if (iIntValue != 2) {
                        str = community.A0U;
                        co8 = null;
                        str2 = "leave_community_button";
                        str3 = "community_settings";
                        str4 = iIntValue != 3 ? "render_leave_community_dialog" : "transition_to_fb_group";
                    } else {
                        str = community.A0U;
                        co8 = null;
                        str2 = "delete_community_button";
                        str3 = "community_settings";
                        str4 = "render_delete_community_dialog";
                    }
                    c22724AqUA0a.A03(new CommunityMessagingLoggerModel(co8, co8, str, co8, co8, co8, str2, str3, str4, "messenger", co8, co8));
                    if (zA03 || numA00 != C0RG.A0N) {
                        ((C27593CyE) C273418w.A0D(leaveCommunityRowImplementation2.A03)).A01(context2, fbUserSession, community, leaveCommunityRowImplementation2.A05, leaveCommunityRowImplementation2.A06, new C22534AnD(8, community, interfaceC875145mA00, this.A02, leaveCommunityRowImplementation2, this.A01), threadKey.A0w(), zA03);
                    } else {
                        ((D8z) C273418w.A0D(leaveCommunityRowImplementation2.A02)).A01(context2, fbUserSession, str7);
                    }
                }
                i = -255790944;
                break;
            case 2:
                iA05 = C0DX.A05(-1642643625);
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                User user = (User) this.A03;
                Context context3 = (Context) this.A00;
                C1E6.A0E(C28534DcO.A00(context3, 33), ((C112695Px) C273318u.A05(context3, 82912)).A04(fbUserSession2, user, false), AbstractC93734aB.A1F(16436));
                C273418w.A0G((C273418w) this.A02);
                D0W.A00(CNV.INTERACTION, FOO.A03, EnumC26014CNo.CHAT_WITH_PARENT_BUTTON_TAPPED);
                i = 54299171;
                break;
            case 3:
                iA05 = C0DX.A05(1195176176);
                ThreadSummary threadSummary = (ThreadSummary) this.A04;
                if (threadSummary != null) {
                    InterfaceC30127E9n interfaceC30127E9n = (InterfaceC30127E9n) this.A03;
                    User user2 = (User) this.A02;
                    Context context4 = (Context) this.A00;
                    FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                    interfaceC30127E9n.Cfz(null, user2 != null ? user2.A0n : null, null, 6, -1L, false);
                    AbstractC272018e.A05(83203);
                    C27712D0x.A00(context4, AbstractC22352AkD.A0b(threadSummary), false).A03(fbUserSession3);
                }
                i = -1287092584;
                break;
            default:
                return;
        }
        C0DX.A0B(i, iA05);
    }
}
