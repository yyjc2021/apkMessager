package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.aiprofile.xmatcta.UGCAIProfileXMATCTAHandler;
import com.facebook.messaging.appointments.plugins.xmactas.disclosurecta.ServicesBookingLiabilityDisclosureAdminMessageCta;
import com.facebook.messaging.business.agent.plugins.consumer.disclaimeradmincta.BusinessAiAgentConsumerDisclaimerAdminMessageCta;
import com.facebook.messaging.business.notificationmessages.plugins.implementations.optin.MsysNotificationMessagesOptinCtaHandler;
import com.facebook.messaging.business.notificationmessages.plugins.implementations.optout.MsysNotificationMessagesOptoutCtaHandler;
import com.facebook.messaging.business.plugins.businessinitiatedcalling.admintextfrommissedcallsdontallowcalls.DontAllowCallsTextUpdateBusinessCallingPermissionHandler;
import com.facebook.messaging.business.plugins.businessinitiatedcalling.admintextupdatepermission.BicAdminTextUpdatePermissionXMAHandler;
import com.facebook.messaging.business.plugins.ctmadcontext.adminmessagecta.AdContextAdminMessageCta;
import com.facebook.messaging.business.plugins.marketingmessaging.ctmoptin.CTMOptInImplementation;
import com.facebook.messaging.business.plugins.p2bdifferentiation.adminmessagecta.P2BPrivacyDisclosureAdminMessageCta;
import com.facebook.messaging.business.plugins.usercontrols.p2busercontrols.P2bUserControlsImplementation;
import com.facebook.messaging.communitymessaging.plugins.adminactions.admodremovemessagecta.AdmodRemoveMessageCtaImplementation;
import com.facebook.messaging.customthreads.plugins.core.theme.adminmessagecta.ChangeThemeAdminMessageCta;
import com.facebook.messaging.games.plugins.cta.subscribebot.SubscribeBotCtaImplementation;
import com.facebook.messaging.games.plugins.cta.unsubscribebot.UnsubscribeBotCtaImplementation;
import com.facebook.messaging.games.plugins.customupdatemute.muteadminmessagecta.CustomUpdateMuteAdminMessageCta;
import com.facebook.messaging.games.plugins.customupdatemute.unmuteadminmessagecta.CustomUpdateUnmuteAdminMessageCta;
import com.facebook.messaging.leadoutcomes.plugins.automarkaslead.adminmessagecta.AutoMarkAsLeadAdminMessageCta;
import com.facebook.messaging.leadoutcomes.plugins.leadforms.optoutadmintext.LeadFormOptOutAdminMessageCta;
import com.facebook.messaging.magicwords.plugins.production.adminmessagecta.MagicWordsAdminMessageCta;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.adscontextprovider.adminmessage.AdDetailsAdminMessageCta;
import com.facebook.messaging.polling.plugins.core.adminmessagecta.AdminMessageCTAHandler;
import com.facebook.messaging.sharedalbum.plugins.adminmessagecta.SharedAlbumAdminMessageCta;
import com.facebook.messaging.sharedalbum.plugins.renameadmincta.SharedAlbumRenameAdminCta;
import com.facebook.messaging.threadview.plugins.defaults.weburl.AdminMessageWebUrlHandler;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8ZR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8ZR {
    public UGCAIProfileXMATCTAHandler A00;
    public ServicesBookingLiabilityDisclosureAdminMessageCta A01;
    public BusinessAiAgentConsumerDisclaimerAdminMessageCta A02;
    public MsysNotificationMessagesOptinCtaHandler A03;
    public MsysNotificationMessagesOptoutCtaHandler A04;
    public DontAllowCallsTextUpdateBusinessCallingPermissionHandler A05;
    public BicAdminTextUpdatePermissionXMAHandler A06;
    public AdContextAdminMessageCta A07;
    public CTMOptInImplementation A08;
    public P2BPrivacyDisclosureAdminMessageCta A09;
    public P2bUserControlsImplementation A0A;
    public AdmodRemoveMessageCtaImplementation A0B;
    public ChangeThemeAdminMessageCta A0C;
    public SubscribeBotCtaImplementation A0D;
    public UnsubscribeBotCtaImplementation A0E;
    public CustomUpdateMuteAdminMessageCta A0F;
    public CustomUpdateUnmuteAdminMessageCta A0G;
    public AutoMarkAsLeadAdminMessageCta A0H;
    public LeadFormOptOutAdminMessageCta A0I;
    public MagicWordsAdminMessageCta A0J;
    public AdDetailsAdminMessageCta A0K;
    public AdminMessageCTAHandler A0L;
    public SharedAlbumAdminMessageCta A0M;
    public SharedAlbumRenameAdminCta A0N;
    public AdminMessageWebUrlHandler A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public Object A0X;
    public Object A0Y;
    public Object A0Z;
    public Object A0a;
    public Object A0b;
    public Object A0c;
    public Object A0d;
    public Object A0e;
    public Object A0f;
    public Object A0g;
    public Object A0h;
    public Object A0i;
    public Object A0j;
    public Object A0k;
    public Object A0l;
    public Object A0m;
    public Object A0n;
    public Object A0o;
    public Object A0p;
    public final Context A0q;
    public final C0X0 A0r;
    public final FbUserSession A0s;
    public final AdminMessageCta A0u;
    public final ThreadKey A0v;
    public final ThreadSummary A0w;
    public final InterfaceC165037nE A0y;
    public final String A0z;
    public final InterfaceC187048r6 A10;
    public final C4H2 A0t = C1Y9.A02;
    public final C1YE A0x = C1YE.A01;

    public C8ZR(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, AdminMessageCta adminMessageCta, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC165037nE interfaceC165037nE, String str) {
        this.A0q = context;
        this.A0s = fbUserSession;
        this.A0u = adminMessageCta;
        this.A0z = str;
        this.A0v = threadKey;
        this.A0w = threadSummary;
        this.A10 = interfaceC187048r6;
        this.A0r = c0x0;
        this.A0y = interfaceC165037nE;
    }

    public static Boolean A00(C8ZR c8zr, String str) {
        return c8zr.A0t.BZU(str);
    }

    public static boolean A01(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.aibot.aiprofile.xmatcta.UGCAIProfileXMATCTAHandler");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.aibot.plugins.aiprofile.AibotAiprofileKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204839nl.A00 != i || (bool = AbstractC204839nl.A01) == null) ? AbstractC204839nl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        AbstractC93764aE.A0j(1, context, fbUserSession, adminMessageCta);
                        UGCAIProfileXMATCTAHandler uGCAIProfileXMATCTAHandler = new UGCAIProfileXMATCTAHandler();
                        uGCAIProfileXMATCTAHandler.A00 = context;
                        uGCAIProfileXMATCTAHandler.A01 = fbUserSession;
                        uGCAIProfileXMATCTAHandler.A02 = adminMessageCta;
                        uGCAIProfileXMATCTAHandler.A03 = str;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A00 = uGCAIProfileXMATCTAHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0V = obj;
                } catch (Exception e) {
                    c8zr.A0V = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0V != C1Y5.A03;
    }

    public static boolean A02(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.appointments.xmactas.disclosurecta.ServicesBookingLiabilityDisclosureAdminMessageCta");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.appointments.plugins.xmactas.AppointmentsXmactasKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204859nn.A00 != i || (bool = AbstractC204859nn.A01) == null) ? AbstractC204859nn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c8zr.A0s;
                        Context context = c8zr.A0q;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        C0X0 c0x0 = c8zr.A0r;
                        AbstractC93764aE.A0j(1, fbUserSession, context, adminMessageCta);
                        C24750yX.A0G(c0x0, 5);
                        ServicesBookingLiabilityDisclosureAdminMessageCta servicesBookingLiabilityDisclosureAdminMessageCta = new ServicesBookingLiabilityDisclosureAdminMessageCta();
                        servicesBookingLiabilityDisclosureAdminMessageCta.A02 = fbUserSession;
                        servicesBookingLiabilityDisclosureAdminMessageCta.A00 = context;
                        servicesBookingLiabilityDisclosureAdminMessageCta.A03 = adminMessageCta;
                        servicesBookingLiabilityDisclosureAdminMessageCta.A04 = str;
                        servicesBookingLiabilityDisclosureAdminMessageCta.A01 = c0x0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A01 = servicesBookingLiabilityDisclosureAdminMessageCta;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0W = obj;
                } catch (Exception e) {
                    c8zr.A0W = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0W != C1Y5.A03;
    }

    public static boolean A03(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            String strA00 = AbstractC93724aA.A00(1031);
            c1ye.A02("messaging.business.agent.consumer.disclaimeradmincta.BusinessAiAgentConsumerDisclaimerAdminMessageCta");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, strA00);
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204879np.A00 != i || (bool = AbstractC204879np.A01) == null) ? AbstractC204879np.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c8zr.A0s;
                        Context context = c8zr.A0q;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        ThreadKey threadKey = c8zr.A0v;
                        C0X0 c0x0 = c8zr.A0r;
                        AbstractC93764aE.A0j(1, fbUserSession, context, adminMessageCta);
                        AbstractC93754aD.A1M(threadKey, c0x0);
                        BusinessAiAgentConsumerDisclaimerAdminMessageCta businessAiAgentConsumerDisclaimerAdminMessageCta = new BusinessAiAgentConsumerDisclaimerAdminMessageCta();
                        businessAiAgentConsumerDisclaimerAdminMessageCta.A02 = fbUserSession;
                        businessAiAgentConsumerDisclaimerAdminMessageCta.A00 = context;
                        businessAiAgentConsumerDisclaimerAdminMessageCta.A03 = adminMessageCta;
                        businessAiAgentConsumerDisclaimerAdminMessageCta.A05 = str;
                        businessAiAgentConsumerDisclaimerAdminMessageCta.A04 = threadKey;
                        businessAiAgentConsumerDisclaimerAdminMessageCta.A01 = c0x0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A02 = businessAiAgentConsumerDisclaimerAdminMessageCta;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0X = obj;
                } catch (Exception e) {
                    c8zr.A0X = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0X != C1Y5.A03;
    }

    public static boolean A04(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.business.notificationmessages.implementations.optin.MsysNotificationMessagesOptinCtaHandler");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.business.notificationmessages.plugins.implementations.BusinessNotificationmessagesImplementationsKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204919nt.A00 != i || (bool = AbstractC204919nt.A01) == null) ? AbstractC204919nt.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        ThreadKey threadKey = c8zr.A0v;
                        ThreadSummary threadSummary = c8zr.A0w;
                        C0X0 c0x0 = c8zr.A0r;
                        AbstractC93764aE.A0j(1, context, fbUserSession, adminMessageCta);
                        C18O.A1P(threadKey, 5, c0x0);
                        MsysNotificationMessagesOptinCtaHandler msysNotificationMessagesOptinCtaHandler = new MsysNotificationMessagesOptinCtaHandler();
                        msysNotificationMessagesOptinCtaHandler.A00 = context;
                        msysNotificationMessagesOptinCtaHandler.A02 = fbUserSession;
                        msysNotificationMessagesOptinCtaHandler.A04 = adminMessageCta;
                        msysNotificationMessagesOptinCtaHandler.A07 = str;
                        msysNotificationMessagesOptinCtaHandler.A05 = threadKey;
                        msysNotificationMessagesOptinCtaHandler.A06 = threadSummary;
                        msysNotificationMessagesOptinCtaHandler.A01 = c0x0;
                        msysNotificationMessagesOptinCtaHandler.A03 = C273518x.A00(67850);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A03 = msysNotificationMessagesOptinCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0Y = obj;
                } catch (Exception e) {
                    c8zr.A0Y = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0Y != C1Y5.A03;
    }

    public static boolean A05(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.business.notificationmessages.implementations.optout.MsysNotificationMessagesOptoutCtaHandler");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.business.notificationmessages.plugins.implementations.BusinessNotificationmessagesImplementationsKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204919nt.A00 != i || (bool = AbstractC204919nt.A01) == null) ? AbstractC204919nt.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        ThreadKey threadKey = c8zr.A0v;
                        ThreadSummary threadSummary = c8zr.A0w;
                        C0X0 c0x0 = c8zr.A0r;
                        AbstractC93764aE.A0j(1, context, fbUserSession, adminMessageCta);
                        C18O.A1P(threadKey, 5, c0x0);
                        MsysNotificationMessagesOptoutCtaHandler msysNotificationMessagesOptoutCtaHandler = new MsysNotificationMessagesOptoutCtaHandler();
                        msysNotificationMessagesOptoutCtaHandler.A00 = context;
                        msysNotificationMessagesOptoutCtaHandler.A02 = fbUserSession;
                        msysNotificationMessagesOptoutCtaHandler.A04 = adminMessageCta;
                        msysNotificationMessagesOptoutCtaHandler.A07 = str;
                        msysNotificationMessagesOptoutCtaHandler.A05 = threadKey;
                        msysNotificationMessagesOptoutCtaHandler.A06 = threadSummary;
                        msysNotificationMessagesOptoutCtaHandler.A01 = c0x0;
                        msysNotificationMessagesOptoutCtaHandler.A03 = C273518x.A00(67850);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A04 = msysNotificationMessagesOptoutCtaHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0Z = obj;
                } catch (Exception e) {
                    c8zr.A0Z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0Z != C1Y5.A03;
    }

    public static boolean A06(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.business.businessinitiatedcalling.admintextfrommissedcallsdontallowcalls.DontAllowCallsTextUpdateBusinessCallingPermissionHandler");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.business.plugins.businessinitiatedcalling.BusinessBusinessinitiatedcallingKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204929nu.A00 != i || (bool = AbstractC204929nu.A01) == null) ? AbstractC204929nu.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        ThreadKey threadKey = c8zr.A0v;
                        AbstractC93764aE.A0j(1, context, fbUserSession, adminMessageCta);
                        C24750yX.A0G(threadKey, 5);
                        DontAllowCallsTextUpdateBusinessCallingPermissionHandler dontAllowCallsTextUpdateBusinessCallingPermissionHandler = new DontAllowCallsTextUpdateBusinessCallingPermissionHandler();
                        dontAllowCallsTextUpdateBusinessCallingPermissionHandler.A00 = context;
                        dontAllowCallsTextUpdateBusinessCallingPermissionHandler.A01 = fbUserSession;
                        dontAllowCallsTextUpdateBusinessCallingPermissionHandler.A02 = adminMessageCta;
                        dontAllowCallsTextUpdateBusinessCallingPermissionHandler.A04 = str;
                        dontAllowCallsTextUpdateBusinessCallingPermissionHandler.A03 = threadKey;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A05 = dontAllowCallsTextUpdateBusinessCallingPermissionHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0a = obj;
                } catch (Exception e) {
                    c8zr.A0a = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0a != C1Y5.A03;
    }

    public static boolean A07(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0b == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.business.businessinitiatedcalling.admintextupdatepermission.BicAdminTextUpdatePermissionXMAHandler");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.business.plugins.businessinitiatedcalling.BusinessBusinessinitiatedcallingKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204929nu.A00 != i || (bool = AbstractC204929nu.A01) == null) ? AbstractC204929nu.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        C0X0 c0x0 = c8zr.A0r;
                        ThreadKey threadKey = c8zr.A0v;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AbstractC165637oT.A11(1, context, adminMessageCta, c0x0);
                        AbstractC93754aD.A1M(threadKey, fbUserSession);
                        BicAdminTextUpdatePermissionXMAHandler bicAdminTextUpdatePermissionXMAHandler = new BicAdminTextUpdatePermissionXMAHandler();
                        bicAdminTextUpdatePermissionXMAHandler.A00 = context;
                        bicAdminTextUpdatePermissionXMAHandler.A03 = adminMessageCta;
                        bicAdminTextUpdatePermissionXMAHandler.A05 = str;
                        bicAdminTextUpdatePermissionXMAHandler.A01 = c0x0;
                        bicAdminTextUpdatePermissionXMAHandler.A04 = threadKey;
                        bicAdminTextUpdatePermissionXMAHandler.A02 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A06 = bicAdminTextUpdatePermissionXMAHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0b = obj;
                } catch (Exception e) {
                    c8zr.A0b = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0b != C1Y5.A03;
    }

    public static boolean A08(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0c == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.business.marketingmessaging.ctmoptin.CTMOptInImplementation");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.business.plugins.marketingmessaging.BusinessMarketingmessagingKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1282562d.A00 != i || (bool = AbstractC1282562d.A01) == null) ? AbstractC1282562d.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        FbUserSession fbUserSession = c8zr.A0s;
                        String str = c8zr.A0z;
                        ThreadSummary threadSummary = c8zr.A0w;
                        C0X0 c0x0 = c8zr.A0r;
                        AbstractC93764aE.A0j(1, context, adminMessageCta, fbUserSession);
                        C24750yX.A0G(c0x0, 6);
                        CTMOptInImplementation cTMOptInImplementation = new CTMOptInImplementation();
                        cTMOptInImplementation.A00 = context;
                        cTMOptInImplementation.A04 = adminMessageCta;
                        cTMOptInImplementation.A02 = fbUserSession;
                        cTMOptInImplementation.A06 = str;
                        cTMOptInImplementation.A05 = threadSummary;
                        cTMOptInImplementation.A01 = c0x0;
                        cTMOptInImplementation.A03 = C273518x.A00(67850);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A08 = cTMOptInImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0c = obj;
                } catch (Exception e) {
                    c8zr.A0c = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0c != C1Y5.A03;
    }

    public static boolean A09(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0d == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.business.p2bdifferentiation.adminmessagecta.P2BPrivacyDisclosureAdminMessageCta");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.business.plugins.p2bdifferentiation.BusinessP2bdifferentiationKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182488iM.A00 != i || (bool = AbstractC182488iM.A01) == null) ? AbstractC182488iM.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        C0X0 c0x0 = c8zr.A0r;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AbstractC165637oT.A11(1, context, adminMessageCta, c0x0);
                        C24750yX.A0G(fbUserSession, 5);
                        P2BPrivacyDisclosureAdminMessageCta p2BPrivacyDisclosureAdminMessageCta = new P2BPrivacyDisclosureAdminMessageCta();
                        p2BPrivacyDisclosureAdminMessageCta.A00 = context;
                        p2BPrivacyDisclosureAdminMessageCta.A03 = adminMessageCta;
                        p2BPrivacyDisclosureAdminMessageCta.A04 = str;
                        p2BPrivacyDisclosureAdminMessageCta.A01 = c0x0;
                        p2BPrivacyDisclosureAdminMessageCta.A02 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A09 = p2BPrivacyDisclosureAdminMessageCta;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0d = obj;
                } catch (Exception e) {
                    c8zr.A0d = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0d != C1Y5.A03;
    }

    public static boolean A0A(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0e == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.communitymessaging.adminactions.admodremovemessagecta.AdmodRemoveMessageCtaImplementation");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.communitymessaging.plugins.adminactions.CommunitymessagingAdminactionsKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204939nv.A00 != i || (bool = AbstractC204939nv.A01) == null) ? AbstractC204939nv.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        ThreadSummary threadSummary = c8zr.A0w;
                        C0X0 c0x0 = c8zr.A0r;
                        InterfaceC187048r6 interfaceC187048r6 = c8zr.A10;
                        AbstractC93764aE.A0j(1, context, fbUserSession, adminMessageCta);
                        C18O.A1P(c0x0, 6, interfaceC187048r6);
                        AdmodRemoveMessageCtaImplementation admodRemoveMessageCtaImplementation = new AdmodRemoveMessageCtaImplementation();
                        admodRemoveMessageCtaImplementation.A00 = context;
                        admodRemoveMessageCtaImplementation.A02 = fbUserSession;
                        admodRemoveMessageCtaImplementation.A05 = adminMessageCta;
                        admodRemoveMessageCtaImplementation.A07 = str;
                        admodRemoveMessageCtaImplementation.A06 = threadSummary;
                        admodRemoveMessageCtaImplementation.A01 = c0x0;
                        admodRemoveMessageCtaImplementation.A04 = interfaceC187048r6;
                        admodRemoveMessageCtaImplementation.A03 = C273318u.A00(83048);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A0B = admodRemoveMessageCtaImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0e = obj;
                } catch (Exception e) {
                    c8zr.A0e = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0e != C1Y5.A03;
    }

    public static boolean A0B(C8ZR c8zr) {
        boolean zBooleanValue;
        Object obj;
        if (c8zr.A0f == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.customthreads.core.theme.adminmessagecta.ChangeThemeAdminMessageCta");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.customthreads.plugins.core.CustomthreadsCoreKillSwitch");
                    if (boolA00 != null) {
                        zBooleanValue = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA002 = AbstractC182628ie.A00(i);
                        zBooleanValue = boolA002 != null ? boolA002.booleanValue() : AbstractC182628ie.A01(c1ye, atomicIntegerA15, i);
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c8zr.A0s;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        ThreadKey threadKey = c8zr.A0v;
                        InterfaceC187048r6 interfaceC187048r6 = c8zr.A10;
                        C0X0 c0x0 = c8zr.A0r;
                        AbstractC165637oT.A11(1, fbUserSession, adminMessageCta, threadKey);
                        AbstractC93754aD.A1M(interfaceC187048r6, c0x0);
                        ChangeThemeAdminMessageCta changeThemeAdminMessageCta = new ChangeThemeAdminMessageCta();
                        changeThemeAdminMessageCta.A01 = fbUserSession;
                        changeThemeAdminMessageCta.A05 = adminMessageCta;
                        changeThemeAdminMessageCta.A07 = str;
                        changeThemeAdminMessageCta.A06 = threadKey;
                        changeThemeAdminMessageCta.A04 = interfaceC187048r6;
                        changeThemeAdminMessageCta.A00 = c0x0;
                        changeThemeAdminMessageCta.A03 = C273318u.A00(69174);
                        changeThemeAdminMessageCta.A02 = C273518x.A00(100075);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A0C = changeThemeAdminMessageCta;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0f = obj;
                } catch (Exception e) {
                    c8zr.A0f = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0f != C1Y5.A03;
    }

    public static boolean A0C(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0g == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.games.cta.subscribebot.SubscribeBotCtaImplementation");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.games.plugins.cta.GamesCtaKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C97c.A00 != i || (bool = C97c.A01) == null) ? C97c.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        ThreadKey threadKey = c8zr.A0v;
                        AbstractC93764aE.A0j(1, context, fbUserSession, adminMessageCta);
                        C24750yX.A0G(threadKey, 5);
                        SubscribeBotCtaImplementation subscribeBotCtaImplementation = new SubscribeBotCtaImplementation();
                        subscribeBotCtaImplementation.A00 = context;
                        subscribeBotCtaImplementation.A01 = fbUserSession;
                        subscribeBotCtaImplementation.A03 = adminMessageCta;
                        subscribeBotCtaImplementation.A05 = str;
                        subscribeBotCtaImplementation.A04 = threadKey;
                        subscribeBotCtaImplementation.A02 = AbstractC29061Hl.A02(fbUserSession, 67111);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A0D = subscribeBotCtaImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0g = obj;
                } catch (Exception e) {
                    c8zr.A0g = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0g != C1Y5.A03;
    }

    public static boolean A0D(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0h == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.games.customupdatemute.muteadminmessagecta.CustomUpdateMuteAdminMessageCta");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.games.plugins.customupdatemute.GamesCustomupdatemuteKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204959nx.A00 != i || (bool = AbstractC204959nx.A01) == null) ? AbstractC204959nx.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        ThreadSummary threadSummary = c8zr.A0w;
                        AbstractC93764aE.A0j(1, context, fbUserSession, adminMessageCta);
                        CustomUpdateMuteAdminMessageCta customUpdateMuteAdminMessageCta = new CustomUpdateMuteAdminMessageCta();
                        customUpdateMuteAdminMessageCta.A00 = context;
                        customUpdateMuteAdminMessageCta.A01 = fbUserSession;
                        customUpdateMuteAdminMessageCta.A02 = adminMessageCta;
                        customUpdateMuteAdminMessageCta.A04 = str;
                        customUpdateMuteAdminMessageCta.A03 = threadSummary;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A0F = customUpdateMuteAdminMessageCta;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0h = obj;
                } catch (Exception e) {
                    c8zr.A0h = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0h != C1Y5.A03;
    }

    public static boolean A0E(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0i == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.games.customupdatemute.unmuteadminmessagecta.CustomUpdateUnmuteAdminMessageCta");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.games.plugins.customupdatemute.GamesCustomupdatemuteKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204959nx.A00 != i || (bool = AbstractC204959nx.A01) == null) ? AbstractC204959nx.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        ThreadSummary threadSummary = c8zr.A0w;
                        AbstractC93764aE.A0j(1, context, fbUserSession, adminMessageCta);
                        CustomUpdateUnmuteAdminMessageCta customUpdateUnmuteAdminMessageCta = new CustomUpdateUnmuteAdminMessageCta();
                        customUpdateUnmuteAdminMessageCta.A00 = context;
                        customUpdateUnmuteAdminMessageCta.A01 = fbUserSession;
                        customUpdateUnmuteAdminMessageCta.A02 = adminMessageCta;
                        customUpdateUnmuteAdminMessageCta.A04 = str;
                        customUpdateUnmuteAdminMessageCta.A03 = threadSummary;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A0G = customUpdateUnmuteAdminMessageCta;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0i = obj;
                } catch (Exception e) {
                    c8zr.A0i = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0i != C1Y5.A03;
    }

    public static boolean A0F(C8ZR c8zr) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c8zr.A0j == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.leadoutcomes.automarkaslead.adminmessagecta.AutoMarkAsLeadAdminMessageCta");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.leadoutcomes.plugins.automarkaslead.LeadoutcomesAutomarkasleadKillSwitch");
                    if (boolA00 != null) {
                        zBooleanValue = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC199109aw.A00;
                        if (i2 != i || (bool = AbstractC199109aw.A01) == null) {
                            if (AbstractC199109aw.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.leadoutcomes.automarkaslead.LeadoutcomesAutomarkasleadKillSwitch");
                                try {
                                    try {
                                        AbstractC199109aw.A01 = true;
                                        AbstractC199109aw.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC199109aw.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c8zr.A0s;
                        Context context = c8zr.A0q;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        ThreadKey threadKey = c8zr.A0v;
                        ThreadSummary threadSummary = c8zr.A0w;
                        C0X0 c0x0 = c8zr.A0r;
                        AbstractC93764aE.A0j(1, fbUserSession, context, adminMessageCta);
                        C18O.A1P(threadKey, 5, c0x0);
                        AutoMarkAsLeadAdminMessageCta autoMarkAsLeadAdminMessageCta = new AutoMarkAsLeadAdminMessageCta();
                        autoMarkAsLeadAdminMessageCta.A02 = fbUserSession;
                        autoMarkAsLeadAdminMessageCta.A00 = context;
                        autoMarkAsLeadAdminMessageCta.A04 = adminMessageCta;
                        autoMarkAsLeadAdminMessageCta.A05 = threadKey;
                        autoMarkAsLeadAdminMessageCta.A06 = threadSummary;
                        autoMarkAsLeadAdminMessageCta.A01 = c0x0;
                        autoMarkAsLeadAdminMessageCta.A03 = C273318u.A00(68085);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A0H = autoMarkAsLeadAdminMessageCta;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0j = obj;
                } catch (Exception e2) {
                    c8zr.A0j = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0j != C1Y5.A03;
    }

    public static boolean A0G(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0k == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.leadoutcomes.leadforms.optoutadmintext.LeadFormOptOutAdminMessageCta");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.leadoutcomes.plugins.leadforms.LeadoutcomesLeadformsKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC205009o2.A00 != i || (bool = AbstractC205009o2.A01) == null) ? AbstractC205009o2.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        ThreadSummary threadSummary = c8zr.A0w;
                        C24750yX.A0H(context, 1, fbUserSession);
                        LeadFormOptOutAdminMessageCta leadFormOptOutAdminMessageCta = new LeadFormOptOutAdminMessageCta();
                        leadFormOptOutAdminMessageCta.A00 = context;
                        leadFormOptOutAdminMessageCta.A01 = fbUserSession;
                        leadFormOptOutAdminMessageCta.A02 = threadSummary;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A0I = leadFormOptOutAdminMessageCta;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0k = obj;
                } catch (Exception e) {
                    c8zr.A0k = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0k != C1Y5.A03;
    }

    public static boolean A0H(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0l == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.magicwords.production.adminmessagecta.MagicWordsAdminMessageCta");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.magicwords.plugins.production.MagicWordsProductionKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47573Mkd.A00 != i || (bool = AbstractC47573Mkd.A01) == null) ? AbstractC47573Mkd.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        ThreadKey threadKey = c8zr.A0v;
                        AbstractC93764aE.A0j(1, context, fbUserSession, adminMessageCta);
                        C24750yX.A0G(threadKey, 5);
                        MagicWordsAdminMessageCta magicWordsAdminMessageCta = new MagicWordsAdminMessageCta();
                        magicWordsAdminMessageCta.A00 = context;
                        magicWordsAdminMessageCta.A01 = fbUserSession;
                        magicWordsAdminMessageCta.A03 = adminMessageCta;
                        magicWordsAdminMessageCta.A05 = str;
                        magicWordsAdminMessageCta.A04 = threadKey;
                        magicWordsAdminMessageCta.A02 = C273318u.A00(69163);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A0J = magicWordsAdminMessageCta;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0l = obj;
                } catch (Exception e) {
                    c8zr.A0l = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0l != C1Y5.A03;
    }

    public static boolean A0I(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0m == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.nativepagereply.adscontextprovider.adminmessage.AdDetailsAdminMessageCta");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.nativepagereply.plugins.adscontextprovider.AdsContextProviderKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C97W.A00 != i || (bool = C97W.A01) == null) ? C97W.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        String str = c8zr.A0z;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        ThreadKey threadKey = c8zr.A0v;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AbstractC93764aE.A0k(1, context, adminMessageCta, threadKey);
                        C24750yX.A0G(fbUserSession, 5);
                        AdDetailsAdminMessageCta adDetailsAdminMessageCta = new AdDetailsAdminMessageCta();
                        adDetailsAdminMessageCta.A00 = context;
                        adDetailsAdminMessageCta.A05 = str;
                        adDetailsAdminMessageCta.A02 = adminMessageCta;
                        adDetailsAdminMessageCta.A03 = threadKey;
                        adDetailsAdminMessageCta.A01 = fbUserSession;
                        adDetailsAdminMessageCta.A04 = (C202739jV) C272118f.A01(68098);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A0K = adDetailsAdminMessageCta;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0m = obj;
                } catch (Exception e) {
                    c8zr.A0m = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0m != C1Y5.A03;
    }

    public static boolean A0J(C8ZR c8zr) {
        Object obj;
        if (c8zr.A0n == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.polling.core.adminmessagecta.AdminMessageCTAHandler");
            try {
                try {
                    if (AbstractC165647oU.A1M(c8zr.A0t, c1ye, atomicIntegerA15)) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        String str = c8zr.A0z;
                        ThreadKey threadKey = c8zr.A0v;
                        ThreadSummary threadSummary = c8zr.A0w;
                        InterfaceC165037nE interfaceC165037nE = c8zr.A0y;
                        AbstractC93764aE.A0j(1, context, fbUserSession, adminMessageCta);
                        C18O.A1P(threadKey, 5, interfaceC165037nE);
                        AdminMessageCTAHandler adminMessageCTAHandler = new AdminMessageCTAHandler();
                        adminMessageCTAHandler.A00 = context;
                        adminMessageCTAHandler.A02 = fbUserSession;
                        adminMessageCTAHandler.A03 = adminMessageCta;
                        adminMessageCTAHandler.A07 = str;
                        adminMessageCTAHandler.A04 = threadKey;
                        adminMessageCTAHandler.A05 = threadSummary;
                        adminMessageCTAHandler.A06 = interfaceC165037nE;
                        adminMessageCTAHandler.A01 = EnumC198449Za.VIEW_POLL_ADMIN_MSG;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A0L = adminMessageCTAHandler;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0n = obj;
                } catch (Exception e) {
                    c8zr.A0n = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0n != C1Y5.A03;
    }

    public static boolean A0K(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0o == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.sharedalbum.adminmessagecta.SharedAlbumAdminMessageCta");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.sharedalbum.plugins.SharedalbumKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178038Yn.A00 != i || (bool = AbstractC178038Yn.A01) == null) ? AbstractC178038Yn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        ThreadKey threadKey = c8zr.A0v;
                        String str = c8zr.A0z;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        C0X0 c0x0 = c8zr.A0r;
                        AbstractC93764aE.A0j(1, context, fbUserSession, threadKey);
                        AbstractC93754aD.A1M(adminMessageCta, c0x0);
                        SharedAlbumAdminMessageCta sharedAlbumAdminMessageCta = new SharedAlbumAdminMessageCta();
                        sharedAlbumAdminMessageCta.A00 = context;
                        sharedAlbumAdminMessageCta.A02 = fbUserSession;
                        sharedAlbumAdminMessageCta.A06 = threadKey;
                        sharedAlbumAdminMessageCta.A07 = str;
                        sharedAlbumAdminMessageCta.A05 = adminMessageCta;
                        sharedAlbumAdminMessageCta.A01 = c0x0;
                        sharedAlbumAdminMessageCta.A04 = AbstractC165607oQ.A0K();
                        sharedAlbumAdminMessageCta.A03 = C273318u.A00(83174);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A0M = sharedAlbumAdminMessageCta;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0o = obj;
                } catch (Exception e) {
                    c8zr.A0o = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0o != C1Y5.A03;
    }

    public static boolean A0L(C8ZR c8zr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8zr.A0p == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8zr.A0x;
            c1ye.A02("messaging.sharedalbum.renameadmincta.SharedAlbumRenameAdminCta");
            try {
                try {
                    Boolean boolA00 = A00(c8zr, "com.facebook.messaging.sharedalbum.plugins.SharedalbumKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178038Yn.A00 != i || (bool = AbstractC178038Yn.A01) == null) ? AbstractC178038Yn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c8zr.A0q;
                        FbUserSession fbUserSession = c8zr.A0s;
                        ThreadKey threadKey = c8zr.A0v;
                        String str = c8zr.A0z;
                        AdminMessageCta adminMessageCta = c8zr.A0u;
                        AbstractC93764aE.A0j(1, context, fbUserSession, threadKey);
                        C24750yX.A0G(adminMessageCta, 5);
                        SharedAlbumRenameAdminCta sharedAlbumRenameAdminCta = new SharedAlbumRenameAdminCta();
                        sharedAlbumRenameAdminCta.A00 = context;
                        sharedAlbumRenameAdminCta.A01 = fbUserSession;
                        sharedAlbumRenameAdminCta.A05 = threadKey;
                        sharedAlbumRenameAdminCta.A06 = str;
                        sharedAlbumRenameAdminCta.A04 = adminMessageCta;
                        sharedAlbumRenameAdminCta.A03 = AbstractC165607oQ.A0K();
                        sharedAlbumRenameAdminCta.A02 = C273318u.A00(83174);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c8zr.A0N = sharedAlbumRenameAdminCta;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8zr.A0p = obj;
                } catch (Exception e) {
                    c8zr.A0p = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8zr.A0p != C1Y5.A03;
    }
}
