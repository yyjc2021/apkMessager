package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aipagecustomcommand.row.ThreadSettingsAiPageCustomCommandRow;
import com.facebook.messaging.business.ads.leadgen.plugins.messenger.threadsettingsrow.pagectas.MessengerThreadSettingsPageCtaRows;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.inproductcontrolrows.MessengerThreadSettingsInProductControlRows;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.plugins.b2pcallconsent.threadsettings.B2PCallConsentThreadSettingsRow;
import com.facebook.messaging.business.plugins.marketingmessaging.threadsettings.MarketingMessagesStatusHubThreadSettingsRow;
import com.facebook.messaging.business.plugins.p2bdifferentiation.threadsettings.P2BPrivacyDisclosureThreadSettingsRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.core.integrity.threadsettingsrow.ThreadSettingsPageBanRow;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.base.ThreadSettingsNotificationsRow;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.mute.ThreadSettingsMuteRow;
import com.facebook.messaging.pinnedmessages.plugins.production.threadsettings.ThreadSettingsPinnedMessagesRow;
import com.facebook.messaging.search.messages.plugins.core.threadsettingsrow.ThreadSettingsSearchInConversationRow;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.threadsettingsrow.ThreadSettingsFeedbackAndReportingRow;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsrow.blockuser.ThreadSettingsBlockUserRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nl3 implements HQT {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public C1YE A07;
    public HRZ A08;
    public InterfaceC30126E9m A09;
    public HPU A0A;
    public InterfaceC30127E9n A0B;
    public MigColorScheme A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public C31759Es8 A0G;
    public ImmutableList A0H;
    public ThreadSettingsAiPageCustomCommandRow A0I;
    public MessengerThreadSettingsPageCtaRows A0J;
    public ThreadSettingsPageBanRow A0K;
    public ThreadSettingsNotificationsRow A0L;
    public ThreadSettingsMuteRow A0M;
    public ThreadSettingsFeedbackAndReportingRow A0N;
    public ThreadSettingsBlockUserRow A0O;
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
    public String[] A0d;

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e A[Catch: Exception -> 0x0063, all -> 0x0069, TryCatch #1 {Exception -> 0x0063, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0038, B:16:0x003c, B:18:0x0042, B:20:0x0060, B:19:0x005e, B:10:0x0021), top: B:32:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        List list;
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.aipagecustomcommand.row.ThreadSettingsAiPageCustomCommandRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 0);
                        Object objA02 = c33901cz.A02("AiPageCustomCommands", null);
                        if (!(objA02 instanceof List) || (list = (List) objA02) == null || list.size() <= 0) {
                            obj = C1Y5.A03;
                        } else {
                            FbUserSession fbUserSession = this.A03;
                            Context context = this.A01;
                            ThreadKey threadKey = this.A05;
                            AbstractC93764aE.A0j(1, fbUserSession, context, threadKey);
                            ThreadSettingsAiPageCustomCommandRow threadSettingsAiPageCustomCommandRow = new ThreadSettingsAiPageCustomCommandRow();
                            threadSettingsAiPageCustomCommandRow.A01 = fbUserSession;
                            threadSettingsAiPageCustomCommandRow.A00 = context;
                            threadSettingsAiPageCustomCommandRow.A02 = threadKey;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0I = threadSettingsAiPageCustomCommandRow;
                            obj = C1Y5.A02;
                        }
                        this.A0P = obj;
                    }
                } catch (Exception e) {
                    this.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0P != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0076 A[Catch: Exception -> 0x007b, all -> 0x0081, TryCatch #1 {Exception -> 0x007b, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0046, B:21:0x004a, B:23:0x0050, B:25:0x0078, B:24:0x0076, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:37:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ImmutableList immutableList;
        Boolean boolBZU;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.business.ads.leadgen.messenger.threadsettingsrow.pagectas.MessengerThreadSettingsPageCtaRows");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.business.ads.leadgen.plugins.messenger.BusinessAdsLeadgenMessengerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47568MkY.A00 != i || (bool = AbstractC47568MkY.A01) == null) ? AbstractC47568MkY.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 0);
                        C32697FYd c32697FYd = (C32697FYd) c33901cz.A01(C32697FYd.class);
                        if (c32697FYd == null || (immutableList = c32697FYd.A00) == null || immutableList.isEmpty()) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = this.A01;
                            ThreadKey threadKey = this.A05;
                            FbUserSession fbUserSession = this.A03;
                            C0X0 c0x0 = this.A02;
                            AbstractC93764aE.A0j(1, context, threadKey, fbUserSession);
                            C24750yX.A0G(c0x0, 5);
                            MessengerThreadSettingsPageCtaRows messengerThreadSettingsPageCtaRows = new MessengerThreadSettingsPageCtaRows();
                            messengerThreadSettingsPageCtaRows.A00 = context;
                            messengerThreadSettingsPageCtaRows.A03 = threadKey;
                            messengerThreadSettingsPageCtaRows.A02 = fbUserSession;
                            messengerThreadSettingsPageCtaRows.A04 = c33901cz;
                            messengerThreadSettingsPageCtaRows.A01 = c0x0;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0J = messengerThreadSettingsPageCtaRows;
                            obj = C1Y5.A02;
                        }
                        this.A0Q = obj;
                    }
                } catch (Exception e) {
                    this.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[Catch: Exception -> 0x005b, all -> 0x0061, TryCatch #1 {Exception -> 0x005b, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:17:0x0039, B:21:0x0047, B:23:0x0056, B:24:0x0058, B:20:0x0044, B:10:0x0024, B:12:0x002a, B:14:0x002e, B:15:0x0033), top: B:36:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC93724aA.A00(2);
            c1ye.A02("messaging.business.bmcconsiderationgrowth.sellerprofile.inproductcontrolrows.MessengerThreadSettingsInProductControlRows");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182878j6.A00 != i || (bool = AbstractC182878j6.A01) == null) ? AbstractC182878j6.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        ThreadSummary threadSummary = this.A06;
                        C24750yX.A0G(fbUserSession, 0);
                        Object obj = (threadSummary == null || !C18N.A1X(C1CO.A03(), 72342444858942243L)) ? C1Y5.A03 : C1Y5.A02;
                        this.A0R = obj;
                    }
                } catch (Exception e) {
                    this.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0R != C1Y5.A03;
    }

    private boolean A03() {
        int i;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.business.notificationmessages.threadsettingrow.edittopic.ThreadSettingEditTopicsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || c4h2.BZU("com.facebook.messaging.business.notificationmessages.plugins.threadsettingrow.BusinessNotificationmessagesThreadsettingrowKillSwitch") == null) && (AbstractC47570Mka.A00 != (i = C1Y5.A00) || AbstractC47570Mka.A01 == null)) {
                        AbstractC47570Mka.A00(c1ye, atomicIntegerA15, i);
                    }
                    this.A0S = C1Y5.A03;
                } catch (Exception e) {
                    this.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0S != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0068 A[Catch: Exception -> 0x0070, all -> 0x0076, TryCatch #0 {Exception -> 0x0070, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0041, B:21:0x0047, B:23:0x0051, B:25:0x0055, B:30:0x006b, B:31:0x006d, B:29:0x0068, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:43:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        C46764MOv c46764MOv;
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.business.b2pcallconsent.threadsettings.B2PCallConsentThreadSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.business.plugins.b2pcallconsent.BusinessB2pcallconsentKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47571Mkb.A00 != i || (bool = AbstractC47571Mkb.A01) == null) ? AbstractC47571Mkb.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        User user = this.A0D;
                        C33901cz c33901cz = this.A0F;
                        ThreadKey threadKey = this.A05;
                        C24750yX.A0H(c33901cz, 1, threadKey);
                        if (user == null || !user.A0D() || (c46764MOv = (C46764MOv) c33901cz.A01(C46764MOv.class)) == null || !c46764MOv.A00) {
                            obj = C1Y5.A03;
                            this.A0T = obj;
                        } else {
                            String strA0r = AbstractC165617oR.A0r(threadKey.A0w());
                            String strA0r2 = AbstractC165617oR.A0r(threadKey.A02);
                            if (strA0r != null && strA0r2 != null) {
                                obj = C1Y5.A02;
                            }
                            this.A0T = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0T != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063 A[Catch: Exception -> 0x006b, all -> 0x0071, TryCatch #1 {Exception -> 0x006b, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:23:0x0066, B:24:0x0068, B:22:0x0063, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:36:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(81);
            c1ye.A02("messaging.business.marketingmessaging.threadsettings.MarketingMessagesStatusHubThreadSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1282562d.A00 != i || (bool = AbstractC1282562d.A01) == null) ? AbstractC1282562d.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = this.A05;
                        C24750yX.A0H(threadKey, 1, this.A03);
                        Object obj = (!C18N.A1X(C1CO.A08(), 36326227799333886L) || AbstractC165617oR.A0r(threadKey.A0w()) == null || AbstractC165617oR.A0r(threadKey.A02) == null) ? C1Y5.A03 : C1Y5.A02;
                        this.A0U = obj;
                    }
                } catch (Exception e) {
                    this.A0U = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0U != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x0051, all -> 0x0057, TryCatch #1 {Exception -> 0x0051, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x004c, B:22:0x004e, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:34:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(82);
            c1ye.A02("messaging.business.p2bdifferentiation.threadsettings.P2BPrivacyDisclosureThreadSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182488iM.A00 != i || (bool = AbstractC182488iM.A01) == null) ? AbstractC182488iM.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Object obj = P2BPrivacyDisclosureThreadSettingsRow.A01(this.A03, this.A05, this.A0D, this.A0F) ? C1Y5.A02 : C1Y5.A03;
                        this.A0V = obj;
                    }
                } catch (Exception e) {
                    this.A0V = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0V != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039 A[Catch: Exception -> 0x0058, all -> 0x005e, TryCatch #0 {Exception -> 0x0058, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003c, B:19:0x0042, B:21:0x004a, B:22:0x0055, B:16:0x0039, B:10:0x0025, B:12:0x002d, B:13:0x0032), top: B:34:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        boolean zBooleanValue;
        Object obj;
        Boolean boolBZU;
        if (this.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = C18M.A00(26);
            c1ye.A02("messaging.nativepagereply.core.integrity.threadsettingsrow.ThreadSettingsPageBanRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2AN.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2AN.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        User user = this.A0D;
                        Capabilities capabilities = this.A0E;
                        if (user == null || !capabilities.A00(53)) {
                            obj = C1Y5.A03;
                        } else {
                            this.A0K = new ThreadSettingsPageBanRow(this.A01);
                            obj = C1Y5.A02;
                        }
                        this.A0W = obj;
                    }
                } catch (Exception e) {
                    this.A0W = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0W != C1Y5.A03;
    }

    private boolean A08() {
        Object obj;
        Boolean boolBZU;
        if (this.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.notify.mutexapp.threadsettingsrow.base.ThreadSettingsNotificationsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mutexapp.NotifyMutexappKillSwitch")) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) && NHN.A01(this.A0E)) {
                        this.A0L = Ce1.A00(this.A01, this.A02, this.A03, this.A05, this.A06, this.A0B, this.A0D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0X = obj;
                } catch (Exception e) {
                    this.A0X = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0X != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x004c, all -> 0x0052, TryCatch #1 {Exception -> 0x004c, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x003b, B:17:0x0049, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        Object obj;
        Boolean boolBZU;
        if (this.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.notify.mutexapp.threadsettingsrow.mute.ThreadSettingsMuteRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mutexapp.NotifyMutexappKillSwitch")) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        ThreadKey threadKey = this.A05;
                        User user = this.A0D;
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        if (AbstractC33229Fm5.A00(fbUserSession, threadKey, threadSummary, capabilities)) {
                            this.A0M = AbstractC33230Fm6.A00(this.A01, this.A02, fbUserSession, threadKey, threadSummary, user, this.A0F);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0Y = obj;
                    }
                } catch (Exception e) {
                    this.A0Y = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Y != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x003f, all -> 0x0045, TryCatch #0 {Exception -> 0x003f, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003a, B:17:0x003c, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        Boolean boolBZU;
        if (this.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(6);
            c1ye.A02("messaging.pinnedmessages.production.threadsettings.ThreadSettingsPinnedMessagesRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1M(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsPinnedMessagesRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
                        this.A0Z = obj;
                    }
                } catch (Exception e) {
                    this.A0Z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Z != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x003b, all -> 0x0041, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0036, B:17:0x0038, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0B() {
        Boolean boolBZU;
        if (this.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0o = AbstractC44810L6p.A0o(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0o)) == null) ? AbstractC48590NBg.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSearchInConversationRow.A01(this.A03, this.A05, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
                        this.A0a = obj;
                    }
                } catch (Exception e) {
                    this.A0a = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0a != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0045, all -> 0x004b, TryCatch #1 {Exception -> 0x0045, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x003a, B:17:0x0042, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0C() {
        Object obj;
        Boolean boolBZU;
        if (this.A0b == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0p = AbstractC44810L6p.A0p(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0p)) == null) ? GHL.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        User user = this.A0D;
                        C33901cz c33901cz = this.A0F;
                        FbUserSession fbUserSession = this.A03;
                        if (ThreadSettingsFeedbackAndReportingRow.A00(context, fbUserSession, threadSummary, user, capabilities, c33901cz)) {
                            this.A0N = AbstractC33416FpH.A00(context, fbUserSession, threadSummary);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0b = obj;
                    }
                } catch (Exception e) {
                    this.A0b = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0b != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[Catch: Exception -> 0x0041, all -> 0x0047, TryCatch #1 {Exception -> 0x0041, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:12:0x0024, B:14:0x0030, B:16:0x003e, B:15:0x003c, B:10:0x001e), top: B:28:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0D() {
        Object obj;
        Boolean boolBZU;
        if (this.A0c == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0c = AbstractC44811L6q.A0c(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0c)) == null) ? GHM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0E;
                        User user = this.A0D;
                        if (AbstractC47240Men.A00(user, capabilities, this.A0F)) {
                            this.A0O = new ThreadSettingsBlockUserRow(this.A01, user);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0c = obj;
                    }
                } catch (Exception e) {
                    this.A0c = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0c != C1Y5.A03;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0d;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A09() ? 1 : 0);
            int i3 = A1N;
            if (A00()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A0A()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A01()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A0B()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A08()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A05()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A03()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A0D()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A07()) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (A0C()) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (A06()) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (A04()) {
                i14 = i13 + 1;
            }
            int i15 = i14;
            if (A02()) {
                i15 = i14 + 1;
            }
            this.A00 = i15;
            i2 = i15;
        }
        String[] strArr2 = new String[i2];
        boolean zA1X = AbstractC44813L6s.A1X(strArr2, A09() ? 1 : 0);
        boolean z = zA1X;
        if (A00()) {
            ?? r1 = (zA1X ? 1 : 0) + 1;
            strArr2[zA1X ? 1 : 0] = "ai_page_custom_commands";
            z = r1;
        }
        boolean z2 = z;
        if (A0A()) {
            ?? r12 = (z ? 1 : 0) + 1;
            strArr2[z ? 1 : 0] = "pinned_messages_row";
            z2 = r12;
        }
        ?? r2 = z2;
        if (A01()) {
            int i16 = (z2 ? 1 : 0) + 1;
            strArr2[z2 ? 1 : 0] = "page_ctas";
            r2 = i16;
        }
        int iA01 = AbstractC44812L6r.A01(strArr2, A08() ? 1 : 0, AbstractC44812L6r.A05(strArr2, A0B() ? 1 : 0, r2));
        if (A05()) {
            strArr2[iA01] = "marketing_messages_opt_in_status_row";
            iA01++;
        }
        if (A03()) {
            strArr2[iA01] = "notification_edit_topics";
            iA01++;
        }
        if (A0D()) {
            strArr2[iA01] = "block_row";
            iA01++;
        }
        if (A07()) {
            strArr2[iA01] = "page_ban_row";
            iA01++;
        }
        int iA03 = AbstractC44812L6r.A03(strArr2, A0C() ? 1 : 0, iA01);
        if (A06()) {
            strArr2[iA03] = "p2b_privacy_disclosure";
            iA03++;
        }
        if (A04()) {
            strArr2[iA03] = "b2p_call_consent_row";
            iA03++;
        }
        if (A02()) {
            strArr2[iA03] = "in_product_control_rows";
        }
        this.A0d = strArr2;
        return strArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x033c, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r2) != false) goto L122;
     */
    @Override // p000X.HQT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HO0 BBK(String str) {
        long j;
        C35533Gtw c35533GtwA00;
        long j2;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            try {
                try {
                    if (str.equals("mute_row") && A09()) {
                        AbstractC44811L6q.A1D(c1ye, strA0Y, atomicIntegerA15);
                        c35533GtwA00 = this.A0M.A00();
                        j2 = c1ye.A00;
                    } else {
                        if (str.equals("ai_page_custom_commands") && A00()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.aipagecustomcommand.row.ThreadSettingsAiPageCustomCommandRow", strA0Y);
                            ThreadSettingsAiPageCustomCommandRow threadSettingsAiPageCustomCommandRow = this.A0I;
                            GCM gcm = new GCM(EnumC34141dR.A3L, null);
                            GS9 gs9A00 = GS9.A00();
                            GS9.A01(threadSettingsAiPageCustomCommandRow.A00, gs9A00, 2132034303);
                            GS9 gs9A04 = gs9A00.A04(FND.A0P);
                            gs9A04.A00 = 100280996L;
                            gs9A04.A04 = gcm;
                            gs9A04.A05 = new GL2(null, null, EnumC34131dQ.A6u, null, null);
                            c35533GtwA00 = C35533Gtw.A00(new DFG(threadSettingsAiPageCustomCommandRow, 29), gs9A04);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            return c35533GtwA00;
                        }
                        try {
                            try {
                                if (str.equals("pinned_messages_row") && A0A()) {
                                    AbstractC44811L6q.A1E(c1ye, strA0Y, atomicIntegerA15);
                                    c35533GtwA00 = ThreadSettingsPinnedMessagesRow.A00(this.A01, this.A06, this.A0B);
                                    if (zA0F) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else if (AbstractC44810L6p.A1Z(str) && A0B()) {
                                    AbstractC44811L6q.A1G(c1ye, strA0Y, atomicIntegerA15);
                                    c35533GtwA00 = ThreadSettingsSearchInConversationRow.A00(this.A01, this.A06);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else if (AbstractC44810L6p.A1X(str) && A08()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.notify.mutexapp.threadsettingsrow.base.ThreadSettingsNotificationsRow", strA0Y);
                                    c35533GtwA00 = this.A0L.A00();
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else {
                                    try {
                                        try {
                                            if (str.equals("marketing_messages_opt_in_status_row") && A05()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.business.marketingmessaging.threadsettings.MarketingMessagesStatusHubThreadSettingsRow", strA0Y);
                                                Context context = this.A01;
                                                ThreadSummary threadSummary = this.A06;
                                                FbUserSession fbUserSession = this.A03;
                                                ThreadKey threadKey = this.A05;
                                                AbstractC93764aE.A0j(0, context, fbUserSession, threadKey);
                                                String strA0r = AbstractC165617oR.A0r(threadKey.A0w());
                                                String strA0r2 = AbstractC165617oR.A0r(threadKey.A02);
                                                if (threadSummary == null || strA0r == null || strA0r2 == null) {
                                                    c35533GtwA00 = null;
                                                } else {
                                                    String strA0t = C18N.A0t(context, 2132034261);
                                                    String strA0t2 = C18N.A0t(context, 2132034262);
                                                    String strA0t3 = C18N.A0t(context, 2132034263);
                                                    EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4x;
                                                    EnumC34141dR enumC34141dR = EnumC34141dR.A2E;
                                                    C209049we c209049we = new C209049we(fbUserSession);
                                                    c209049we.A01.add(new C49562Nqd(strA0r));
                                                    c209049we.A00(context, fbUserSession, strA0r2, strA0r);
                                                    if (C18O.A1Y(MarketingMessagesStatusHubThreadSettingsRow.A00.get(strA0r), true)) {
                                                        strA0t2 = strA0t3;
                                                    }
                                                    GS9 gs9A002 = GS9.A00();
                                                    gs9A002.A05(strA0t);
                                                    GS9 gs9A042 = gs9A002.A04(FND.A1X);
                                                    GS9.A03(gs9A042, MarketingMessagesStatusHubThreadSettingsRow.class);
                                                    gs9A042.A0D = strA0t2;
                                                    GS9.A02(enumC34141dR, null, gs9A042);
                                                    gs9A042.A05 = new GL2(null, null, enumC34131dQ, null, null);
                                                    gs9A042.A0G = false;
                                                    c35533GtwA00 = C35533Gtw.A00(new ViewOnClickListenerC27917DEq(threadSummary, strA0r2, strA0r, 1), gs9A042);
                                                }
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            } else {
                                                if (str.equals("notification_edit_topics") && A03()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.business.notificationmessages.threadsettingrow.edittopic.ThreadSettingEditTopicsRow", strA0Y);
                                                    throw AnonymousClass001.A0R("context");
                                                }
                                                if (str.equals("page_ban_row") && A07()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.nativepagereply.core.integrity.threadsettingsrow.ThreadSettingsPageBanRow", strA0Y);
                                                    try {
                                                        try {
                                                            c35533GtwA00 = this.A0K.A00(this.A01, this.A02, this.A03, this.A06, this.A0D);
                                                            j2 = c1ye.A00;
                                                            if (Systrace.A0F(j2)) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            j = c1ye.A00;
                                                            if (!Systrace.A0F(j)) {
                                                                throw th;
                                                            }
                                                            C0CT.A00(j, 820237276);
                                                            throw th;
                                                        }
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } else {
                                                    if (str.equals("p2b_privacy_disclosure") && A06()) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.business.p2bdifferentiation.threadsettings.P2BPrivacyDisclosureThreadSettingsRow", strA0Y);
                                                        c35533GtwA00 = P2BPrivacyDisclosureThreadSettingsRow.A00(this.A01, this.A02, this.A03);
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                        }
                                                    } else {
                                                        if (!str.equals("b2p_call_consent_row") || !A04()) {
                                                            return null;
                                                        }
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.business.b2pcallconsent.threadsettings.B2PCallConsentThreadSettingsRow", strA0Y);
                                                        Context context2 = this.A01;
                                                        ThreadSummary threadSummary2 = this.A06;
                                                        FbUserSession fbUserSession2 = this.A03;
                                                        ThreadKey threadKey2 = this.A05;
                                                        C24750yX.A0H(context2, 0, fbUserSession2);
                                                        C24750yX.A0G(threadKey2, 3);
                                                        String strA0r3 = AbstractC165617oR.A0r(threadKey2.A0w());
                                                        String strA0r4 = AbstractC165617oR.A0r(threadKey2.A02);
                                                        if (threadSummary2 == null || strA0r3 == null || strA0r4 == null) {
                                                            c35533GtwA00 = null;
                                                        } else {
                                                            String strA0t4 = C18N.A0t(context2, 2132019035);
                                                            String strA0t5 = C18N.A0t(context2, 2132019037);
                                                            String strA0t6 = C18N.A0t(context2, 2132019036);
                                                            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A5X;
                                                            EnumC34141dR enumC34141dR2 = EnumC34141dR.A2h;
                                                            C48093MtX c48093MtX = new C48093MtX();
                                                            c48093MtX.A00 = fbUserSession2;
                                                            c48093MtX.A01 = AbstractC165607oQ.A0K();
                                                            c48093MtX.A02 = C18N.A10();
                                                            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                                                            c48093MtX.A03 = linkedHashSetA1B;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            linkedHashSetA1B.add(new C47755Mne(strA0r3));
                                                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                                            graphQlQueryParamSetA0U.A06("page_id", strA0r4);
                                                            C1E6.A0E(new C49921O4g(strA0r3, c48093MtX, 3), AbstractC93744aC.A0T(fbUserSession2, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9EX.class, null, AbstractC165597oP.A00(340), null, "fbandroid", null, 780565428, 0, 3584795330L, 3584795330L, false, true))), ECH.A18(c48093MtX.A01));
                                                            if (!C18O.A1Y(B2PCallConsentThreadSettingsRow.A00.get(strA0r3), true)) {
                                                                strA0t5 = strA0t6;
                                                            }
                                                            GS9 gs9A003 = GS9.A00();
                                                            gs9A003.A05(strA0t4);
                                                            GS9 gs9A043 = gs9A003.A04(FND.A0R);
                                                            GS9.A03(gs9A043, B2PCallConsentThreadSettingsRow.class);
                                                            gs9A043.A0D = strA0t5;
                                                            GS9.A02(enumC34141dR2, null, gs9A043);
                                                            gs9A043.A05 = new GL2(null, null, enumC34131dQ2, null, null);
                                                            gs9A043.A0G = false;
                                                            c35533GtwA00 = C35533Gtw.A00(new ViewOnClickListenerC27917DEq(threadSummary2, strA0r4, strA0r3, 0), gs9A043);
                                                        }
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                        }
                                                    }
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            }
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                    }
                                }
                                return c35533GtwA00;
                            } catch (Exception e3) {
                                throw e3;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                        }
                    }
                    return c35533GtwA00;
                } catch (Exception e4) {
                    throw e4;
                }
            } finally {
                th = th;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                }
                C0CT.A00(j, 820237276);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQT
    public ImmutableList BBQ(String str) {
        long j;
        ImmutableList immutableListA01;
        long j2;
        boolean zA0F;
        ImmutableList immutableList;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRows");
        try {
            if (str.equals("page_ctas") && A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.business.ads.leadgen.messenger.threadsettingsrow.pagectas.MessengerThreadSettingsPageCtaRows", "getRows");
                try {
                    try {
                        MessengerThreadSettingsPageCtaRows messengerThreadSettingsPageCtaRows = this.A0J;
                        C32697FYd c32697FYd = (C32697FYd) messengerThreadSettingsPageCtaRows.A04.A02(null, C32697FYd.class);
                        if (c32697FYd == null || (immutableList = c32697FYd.A00) == null) {
                            immutableListA01 = null;
                        } else {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            Iterator<E> it = immutableList.iterator();
                            while (it.hasNext()) {
                                CallToAction callToAction = (CallToAction) it.next();
                                GS9 gs9A00 = GS9.A00();
                                String str2 = callToAction.A0I;
                                if (str2 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                gs9A00.A05(str2);
                                GS9 gs9A04 = gs9A00.A04(FND.A28);
                                gs9A04.A00 = AnonymousClass001.A0b(MessengerThreadSettingsPageCtaRows.class, AnonymousClass001.A0n(str2)).hashCode();
                                arrayListA0t.add(C35533Gtw.A00(new ViewOnClickListenerC34508Gag(callToAction, messengerThreadSettingsPageCtaRows, 6), gs9A04));
                            }
                            immutableListA01 = ImmutableList.copyOf((Collection) arrayListA0t);
                        }
                        if (zA0F) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            } else {
                if (!str.equals("in_product_control_rows") || !A02()) {
                    return null;
                }
                try {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.bmcconsiderationgrowth.sellerprofile.inproductcontrolrows.MessengerThreadSettingsInProductControlRows", "getRows");
                    try {
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        C24750yX.A0I(fbUserSession, context);
                        if (threadSummary == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        ThreadKey threadKey = threadSummary.A0i;
                        C24750yX.A0C(threadKey);
                        builderA0x.addAll(ImmutableList.m412of((Object) MessengerThreadSettingsInProductControlRows.A00(context, fbUserSession, EnumC34131dQ.A34, threadKey, C18N.A0t(context, 2132027063), "satisfied"), (Object) MessengerThreadSettingsInProductControlRows.A00(context, fbUserSession, EnumC34131dQ.A3B, threadKey, C18N.A0t(context, 2132027062), AbstractC76793hO.A00(590))));
                        immutableListA01 = C1C4.A01(builderA0x);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } finally {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            }
            return immutableListA01;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQT
    public C31788EtO BPD(String str) {
        C31788EtO c31788EtOA01;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Z = AbstractC44811L6q.A0Z(c1ye);
        try {
            try {
                try {
                    if (str.equals("block_row") && A0D()) {
                        AbstractC44811L6q.A12(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA01 = this.A0O.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!AbstractC44810L6p.A1Y(str) || !A0C()) {
                            return null;
                        }
                        AbstractC44811L6q.A1H(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA01 = this.A0N.A01();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c31788EtOA01;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }
}
