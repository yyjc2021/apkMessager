package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.quickpromotion.model.MessengerQuickPromotionViewModel;

/* loaded from: classes7.dex */
public final class GaL implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1790$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public GaL(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        this.f1790$t = i;
        this.A04 = obj3;
        this.A02 = obj2;
        this.A00 = obj;
        this.A03 = obj4;
        this.A01 = obj5;
        this.A05 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        String str;
        String str2;
        int i;
        switch (this.f1790$t) {
            case 0:
                iA05 = C0DX.A05(1610679389);
                G9K g9k = (G9K) this.A04;
                Context context = (Context) this.A00;
                C33901cz c33901cz = (C33901cz) this.A03;
                Number number = (Number) this.A01;
                String str3 = this.A05;
                Object objA02 = c33901cz.A02(null, Community.class);
                if (objA02 == null) {
                    throw AnonymousClass001.A0O();
                }
                Community community = (Community) objA02;
                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(g9k.A00);
                String str4 = community.A0U;
                String str5 = community.A0T;
                if (number.intValue() != 0) {
                    str = "thread_details";
                    str2 = "render_host_activity_log";
                } else {
                    str = "community_settings";
                    str2 = "render_admin_activity_log";
                }
                c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, str4, str5, str3, null, "activity_log_button", str, str2, null, null, null));
                if (C1289065j.A00.A03(AbstractC93734aB.A09(str5))) {
                    str5 = str4;
                }
                C24750yX.A0C(str5);
                C44827L7j c44827L7j = (C44827L7j) C273418w.A0D(g9k.A01);
                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bloks.groups.admin_activity_log");
                n3iA0D.A02("group_id", str5);
                n3iA0D.A02("community_id", str4);
                AbstractC165607oQ.A1F(context, c44827L7j, n3iA0D);
                i = 909665667;
                break;
            case 1:
                iA05 = C0DX.A05(639975345);
                C272118f.A01(83071);
                Context contextA03 = AbstractC22354AkF.A03(this.A02);
                String str6 = this.A05;
                if (C0Nt.A04(contextA03.getPackageManager(), "com.facebook.orca")) {
                    Uri.Builder builderBuildUpon = C0C4.A04(str6).buildUpon();
                    Pj8 pj8 = Pj8.A0D;
                    AbstractC10200Or.A08(contextA03, AbstractC93734aB.A0D(AbstractC22356AkH.A0A(builderBuildUpon.appendQueryParameter("send_source", pj8.mValue), "join_source", pj8.mValue)).setPackage("com.facebook.orca"));
                } else {
                    AbstractC10200Or.A0B(contextA03, C111455Kn.A01((C111455Kn) AbstractC272018e.A05(67683), "com.facebook.orca", null, null, null, false));
                }
                C33827FwQ c33827FwQ = (C33827FwQ) this.A01;
                MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = (MessengerStoryViewerLoggerData) this.A04;
                C24750yX.A0G(messengerStoryViewerLoggerData, 0);
                ((C34351GJl) C273418w.A0D(c33827FwQ.A00)).A01(EnumC81693qi.A14, C2KN.A05, C2KO.A04, C2KS.A07, messengerStoryViewerLoggerData);
                MontageViewerFragment montageViewerFragment = ((C27501CwE) this.A00).A01;
                AbstractC30342EIz abstractC30342EIz = montageViewerFragment.A0L;
                if (abstractC30342EIz != null) {
                    abstractC30342EIz.A02();
                }
                MontageViewerFragment.A0g(montageViewerFragment, true);
                i = -543387419;
                break;
            case 2:
                iA05 = C0DX.A05(-453860373);
                C27750D2l c27750D2l = (C27750D2l) this.A03;
                String str7 = this.A05;
                C62112rg c62112rgA0A = C18O.A0A(C27750D2l.A00(c27750D2l), C18M.A00(1673));
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
                    AbstractC22363AkO.A1B(new C30543ERw(), c62112rgA0A, str7);
                }
                C41681s6 c41681s6 = (C41681s6) this.A00;
                ((AnonymousClass251) AbstractC29061Hl.A06(C18P.A0L((Fragment) this.A01), 67908)).A01(C41681s6.A00(c41681s6), true);
                ((InterfaceC30121E9h) this.A02).BnH(c41681s6);
                i = -2094225586;
                break;
            case 3:
                iA05 = C0DX.A05(448008356);
                C0M4 c0m4 = ((C273418w) this.A00).A00;
                if (c0m4.get() != null) {
                    if (AbstractC22359AkK.A1Y(((C23Q) c0m4.get()).A01((Context) this.A02, (InterstitialTriggerContext) this.A03, ((MessengerQuickPromotionViewModel) this.A04).A03, this.A05).get())) {
                        ((LC1) this.A01).A00();
                    }
                }
                i = 1676889890;
                break;
            default:
                iA05 = C0DX.A05(-470419986);
                C0M4 c0m42 = ((C273418w) this.A00).A00;
                if (c0m42.get() != null) {
                    if (AbstractC22359AkK.A1Y(((C23Q) c0m42.get()).A01((Context) this.A02, (InterstitialTriggerContext) this.A03, ((MessengerQuickPromotionViewModel) this.A04).A04, this.A05).get())) {
                        ((LC1) this.A01).A00();
                    }
                }
                i = -156510726;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
