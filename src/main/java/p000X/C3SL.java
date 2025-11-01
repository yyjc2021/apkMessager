package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messengerprefs.OrcaNotificationPreferenceActivity;
import com.facebook.messaging.nativepagereply.faq.mesettings.BusinessInboxFAQSettingActivity;
import com.facebook.messaging.nativepagereply.plugins.aggregatedreminder.disclosure.AggregatedReminderNotifQuickPromotionBanner;
import com.facebook.messaging.nativepagereply.plugins.chatheads.disclosure.BusinessInboxChatHeadsPromotionBanner;
import com.facebook.messaging.nativepagereply.plugins.faq.disclosure.BusinessInboxFAQQuickPromotionBanner;
import com.facebook.messaging.nativepagereply.plugins.toolstab.quickpromotion.ToolsTabQuickPromotionBanner;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3SL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3SL implements EAL {

    /* renamed from: $t */
    public final int f314$t;
    public final Object A00;

    @NeverInline
    public C3SL(Object obj, int i) {
        this.f314$t = i;
        this.A00 = obj;
    }

    @Override // p000X.EAL
    public void C19(View view) {
        InterfaceC88964Cw interfaceC88964Cw;
        String str;
        switch (this.f314$t) {
            case 0:
                AggregatedReminderNotifQuickPromotionBanner aggregatedReminderNotifQuickPromotionBanner = (AggregatedReminderNotifQuickPromotionBanner) this.A00;
                C28051Cd c28051Cd = AggregatedReminderNotifQuickPromotionBanner.A05;
                interfaceC88964Cw = aggregatedReminderNotifQuickPromotionBanner.A03;
                str = "aggregated_reminder_notification_quick_promotion_banner";
                break;
            case 1:
                BusinessInboxChatHeadsPromotionBanner businessInboxChatHeadsPromotionBanner = (BusinessInboxChatHeadsPromotionBanner) this.A00;
                C28051Cd c28051Cd2 = BusinessInboxChatHeadsPromotionBanner.A08;
                interfaceC88964Cw = businessInboxChatHeadsPromotionBanner.A07;
                str = "biim_chat_heads_promotion_banner";
                break;
            case 2:
                BusinessInboxFAQQuickPromotionBanner businessInboxFAQQuickPromotionBanner = (BusinessInboxFAQQuickPromotionBanner) this.A00;
                ((GE2) C273418w.A0D(businessInboxFAQQuickPromotionBanner.A02)).A01();
                interfaceC88964Cw = businessInboxFAQQuickPromotionBanner.A04;
                str = "biim_faq_quick_promotion_banner";
                break;
            default:
                ToolsTabQuickPromotionBanner toolsTabQuickPromotionBanner = (ToolsTabQuickPromotionBanner) this.A00;
                C48c c48cA0A = C273418w.A0A(toolsTabQuickPromotionBanner.A02);
                C28051Cd c28051Cd3 = C23A.A0b;
                C24750yX.A0D(c28051Cd3);
                C18N.A1I(c48cA0A, c28051Cd3, false);
                C273418w.A0G(toolsTabQuickPromotionBanner.A03);
                FbUserSession fbUserSession = toolsTabQuickPromotionBanner.A01;
                C24750yX.A0G(fbUserSession, 0);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_tools_tab_qp_dismiss");
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "biim_tools_tab");
                    C62112rg.A03(new C66582zm(), c62112rgA0A, fbUserSession);
                }
                interfaceC88964Cw = toolsTabQuickPromotionBanner.A04;
                str = "tools_tab_quick_promotion_banner";
                break;
        }
        interfaceC88964Cw.Br8(str);
    }

    @Override // p000X.EAL
    public void CML(View view) {
        InterfaceC88964Cw interfaceC88964Cw;
        String str;
        switch (this.f314$t) {
            case 0:
                AggregatedReminderNotifQuickPromotionBanner aggregatedReminderNotifQuickPromotionBanner = (AggregatedReminderNotifQuickPromotionBanner) this.A00;
                C28051Cd c28051Cd = AggregatedReminderNotifQuickPromotionBanner.A05;
                Context context = aggregatedReminderNotifQuickPromotionBanner.A00;
                AbstractC10200Or.A09(context, C18N.A0E(context, OrcaNotificationPreferenceActivity.class));
                interfaceC88964Cw = aggregatedReminderNotifQuickPromotionBanner.A03;
                str = "aggregated_reminder_notification_quick_promotion_banner";
                break;
            case 1:
                BusinessInboxChatHeadsPromotionBanner businessInboxChatHeadsPromotionBanner = (BusinessInboxChatHeadsPromotionBanner) this.A00;
                C28051Cd c28051Cd2 = BusinessInboxChatHeadsPromotionBanner.A08;
                C69513Gc c69513Gc = (C69513Gc) C273418w.A0D(businessInboxChatHeadsPromotionBanner.A05);
                FbUserSession fbUserSession = businessInboxChatHeadsPromotionBanner.A02;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_chat_heads_upsell_qp_click");
                if (C273418w.A0K(c69513Gc.A00) && c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "biim_chat_heads_upsell");
                    C62112rg.A03(new C66432zX(), c62112rgA0A, fbUserSession);
                }
                Context context2 = businessInboxChatHeadsPromotionBanner.A00;
                if (((L77) C273418w.A0D(businessInboxChatHeadsPromotionBanner.A06)).A0B()) {
                    AbstractC272018e.A05(68086);
                    C18N.A1I(C18P.A0W().edit(), C24N.A09, true);
                    ((C133746Pz) C28231Dh.A01(context2, 49494)).A01(new C152387Av(C18N.A0t(context2, 2132019995)));
                } else {
                    AbstractC272018e.A05(98311);
                    C273418w.A0G(businessInboxChatHeadsPromotionBanner.A03);
                    C48192Aj.A00(businessInboxChatHeadsPromotionBanner.A01);
                }
                interfaceC88964Cw = businessInboxChatHeadsPromotionBanner.A07;
                str = "biim_chat_heads_promotion_banner";
                break;
            case 2:
                BusinessInboxFAQQuickPromotionBanner businessInboxFAQQuickPromotionBanner = (BusinessInboxFAQQuickPromotionBanner) this.A00;
                FbUserSession fbUserSession2 = ((GE2) C273418w.A0D(businessInboxFAQQuickPromotionBanner.A02)).A00;
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_faq_setting_qp_click");
                if (c62112rgA0A2.isSampled()) {
                    C62112rg.A06(c62112rgA0A2, "business_inbox_faq");
                    C62112rg.A03(new C66452zZ(), c62112rgA0A2, fbUserSession2);
                }
                C070909i c070909iA0M = C18O.A0M();
                Context context3 = businessInboxFAQQuickPromotionBanner.A00;
                c070909iA0M.A0B(context3, C18N.A0E(context3, BusinessInboxFAQSettingActivity.class).putExtra(ECE.A00(12), AbstractC22351AkC.A00(156)));
                interfaceC88964Cw = businessInboxFAQQuickPromotionBanner.A04;
                str = "biim_faq_quick_promotion_banner";
                break;
            default:
                C070909i c070909iA0M2 = C18O.A0M();
                Intent intentA07 = C18Q.A07(AbstractC76793hO.A00(158));
                ToolsTabQuickPromotionBanner toolsTabQuickPromotionBanner = (ToolsTabQuickPromotionBanner) this.A00;
                c070909iA0M2.A0B(toolsTabQuickPromotionBanner.A00, intentA07);
                C48c c48cA0A = C273418w.A0A(toolsTabQuickPromotionBanner.A02);
                C28051Cd c28051Cd3 = C23A.A0b;
                C24750yX.A0D(c28051Cd3);
                C18N.A1I(c48cA0A, c28051Cd3, false);
                C273418w.A0G(toolsTabQuickPromotionBanner.A03);
                FbUserSession fbUserSession3 = toolsTabQuickPromotionBanner.A01;
                C24750yX.A0G(fbUserSession3, 0);
                C62112rg c62112rgA0A3 = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_tools_tab_qp_click");
                if (c62112rgA0A3.isSampled()) {
                    C62112rg.A06(c62112rgA0A3, "biim_tools_tab");
                    C62112rg.A03(new C66572zl(), c62112rgA0A3, fbUserSession3);
                }
                interfaceC88964Cw = toolsTabQuickPromotionBanner.A04;
                str = "tools_tab_quick_promotion_banner";
                break;
        }
        interfaceC88964Cw.Br8(str);
    }

    @Override // p000X.EAL
    public void CSS(View view) {
        InterfaceC88964Cw interfaceC88964Cw;
        String str;
        switch (this.f314$t) {
            case 0:
                AggregatedReminderNotifQuickPromotionBanner aggregatedReminderNotifQuickPromotionBanner = (AggregatedReminderNotifQuickPromotionBanner) this.A00;
                C28051Cd c28051Cd = AggregatedReminderNotifQuickPromotionBanner.A05;
                interfaceC88964Cw = aggregatedReminderNotifQuickPromotionBanner.A03;
                str = "aggregated_reminder_notification_quick_promotion_banner";
                break;
            case 1:
                BusinessInboxChatHeadsPromotionBanner businessInboxChatHeadsPromotionBanner = (BusinessInboxChatHeadsPromotionBanner) this.A00;
                C28051Cd c28051Cd2 = BusinessInboxChatHeadsPromotionBanner.A08;
                interfaceC88964Cw = businessInboxChatHeadsPromotionBanner.A07;
                str = "biim_chat_heads_promotion_banner";
                break;
            case 2:
                BusinessInboxFAQQuickPromotionBanner businessInboxFAQQuickPromotionBanner = (BusinessInboxFAQQuickPromotionBanner) this.A00;
                ((GE2) C273418w.A0D(businessInboxFAQQuickPromotionBanner.A02)).A01();
                interfaceC88964Cw = businessInboxFAQQuickPromotionBanner.A04;
                str = "biim_faq_quick_promotion_banner";
                break;
            default:
                return;
        }
        interfaceC88964Cw.Br8(str);
    }
}
