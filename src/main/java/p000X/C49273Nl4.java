package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aidigest.ThreadSettingsManageAiDigestRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aiinitiatedmessaging.ThreadSettingsAiInitiatedMessagingRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.airemix.ThreadSettingsAiCharacterRemixRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aiupdates.ThreadSettingsAIUpdatesRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.connectedapps.ThreadSettingsManageAiConnectedAppsRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.insights.ThreadSettingsAiCharacterInsightsRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.manageaimemory.ThreadSettingsManageAIMemoryRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.piprow.ThreadSettingsAiBotPipRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.sharecontactrow.ThreadSettingsAiBotShareRow;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.createnewgroup.ThreadSettingsNewGroupRow;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.threadlevelcustomizingenabled.ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow;
import com.facebook.messaging.pinnedmessages.plugins.production.threadsettings.ThreadSettingsPinnedMessagesRow;
import com.facebook.messaging.search.messages.plugins.core.threadsettingsrow.ThreadSettingsSearchInConversationRow;
import com.facebook.messaging.sharedcontent.plugins.core.threadsettingsrow.ThreadSettingsSharedContentRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nl4, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49273Nl4 implements HQT {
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
    public ThreadSettingsManageAiDigestRow A0I;
    public ThreadSettingsAiInitiatedMessagingRow A0J;
    public ThreadSettingsAiCharacterRemixRow A0K;
    public ThreadSettingsAIUpdatesRow A0L;
    public ThreadSettingsManageAiConnectedAppsRow A0M;
    public ThreadSettingsAiCharacterInsightsRow A0N;
    public ThreadSettingsManageAIMemoryRow A0O;
    public ThreadSettingsAiBotPipRow A0P;
    public ThreadSettingsAiBotShareRow A0Q;
    public ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow A0R;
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
    public String[] A0g;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x006d, all -> 0x0073, TryCatch #1 {Exception -> 0x006d, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x0044, B:18:0x0053, B:19:0x006a, B:13:0x0028, B:10:0x0021), top: B:31:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.aidigest.ThreadSettingsManageAiDigestRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = this.A05;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93754aD.A1N(threadKey, fbUserSession, 1);
                        if (AbstractC22359AkK.A0U().A1T(String.valueOf(threadKey.A0x())) && C18N.A1X(C1CO.A08(), 36326326583450663L)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 1);
                            ThreadSettingsManageAiDigestRow threadSettingsManageAiDigestRow = new ThreadSettingsManageAiDigestRow();
                            threadSettingsManageAiDigestRow.A00 = context;
                            threadSettingsManageAiDigestRow.A02 = threadKey;
                            threadSettingsManageAiDigestRow.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0I = threadSettingsManageAiDigestRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0S = obj;
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[Catch: Exception -> 0x0084, all -> 0x008a, TryCatch #1 {Exception -> 0x0084, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:21:0x0059, B:23:0x0068, B:20:0x0056, B:17:0x0045, B:19:0x0054, B:10:0x0021), top: B:35:0x0012, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054 A[Catch: Exception -> 0x0084, all -> 0x008a, TryCatch #1 {Exception -> 0x0084, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:21:0x0059, B:23:0x0068, B:20:0x0056, B:17:0x0045, B:19:0x0054, B:10:0x0021), top: B:35:0x0012, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068 A[Catch: Exception -> 0x0084, all -> 0x008a, TRY_LEAVE, TryCatch #1 {Exception -> 0x0084, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:21:0x0059, B:23:0x0068, B:20:0x0056, B:17:0x0045, B:19:0x0054, B:10:0x0021), top: B:35:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.aiinitiatedmessaging.ThreadSettingsAiInitiatedMessagingRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = this.A05;
                        AbstractC93754aD.A1N(threadKey, this.A03, 1);
                        boolean zA1T = AbstractC22359AkK.A0U().A1T(C18O.A0g(threadKey));
                        if (threadKey.A13()) {
                            if (zA1T) {
                                if (!C18N.A1X(C1CO.A08(), 36325381690710350L)) {
                                }
                            } else if (C18N.A1X(C1CO.A08(), 36325381690775887L)) {
                                Context context = this.A01;
                                Capabilities capabilities = this.A0E;
                                User user = this.A0D;
                                C24750yX.A0H(context, 1, capabilities);
                                ThreadSettingsAiInitiatedMessagingRow threadSettingsAiInitiatedMessagingRow = new ThreadSettingsAiInitiatedMessagingRow();
                                threadSettingsAiInitiatedMessagingRow.A00 = context;
                                threadSettingsAiInitiatedMessagingRow.A02 = capabilities;
                                threadSettingsAiInitiatedMessagingRow.A01 = user;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0J = threadSettingsAiInitiatedMessagingRow;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0T = obj;
                        } else {
                            if (zA1T) {
                            }
                            obj = C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:24:0x0078 A[Catch: Exception -> 0x0082, all -> 0x0088, TryCatch #2 {Exception -> 0x0082, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:15:0x0048, B:18:0x0059, B:20:0x005d, B:25:0x007b, B:26:0x007f, B:23:0x0077, B:24:0x0078, B:10:0x0021), top: B:40:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.airemix.ThreadSettingsAiCharacterRemixRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(fbUserSession, 1, c33901cz);
                        C5TO c5to = (C5TO) c33901cz.A01(C5TO.class);
                        if (!AbstractC31971Xk.A00(context)) {
                            C272118f.A01(67762);
                            if (C18N.A1X(C1CO.A05(fbUserSession), 72340890083334277L) && c5to != null && c5to.A0B) {
                                Capabilities capabilities = this.A0E;
                                User user = this.A0D;
                                C24750yX.A0G(capabilities, 3);
                                ThreadSettingsAiCharacterRemixRow threadSettingsAiCharacterRemixRow = new ThreadSettingsAiCharacterRemixRow();
                                threadSettingsAiCharacterRemixRow.A00 = context;
                                threadSettingsAiCharacterRemixRow.A03 = c33901cz;
                                threadSettingsAiCharacterRemixRow.A02 = capabilities;
                                threadSettingsAiCharacterRemixRow.A01 = user;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0K = threadSettingsAiCharacterRemixRow;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0U = obj;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f A[Catch: Exception -> 0x0044, all -> 0x004a, TryCatch #1 {Exception -> 0x0044, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0035, B:16:0x0041, B:15:0x003f, B:10:0x0021), top: B:28:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Object obj;
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.aiupdates.ThreadSettingsAIUpdatesRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        ThreadKey threadKey = this.A05;
                        Context context = this.A01;
                        if (AbstractC202179iW.A00(context, fbUserSession, threadKey, this.A06)) {
                            this.A0L = new ThreadSettingsAIUpdatesRow(context);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062 A[Catch: Exception -> 0x0067, all -> 0x006d, TryCatch #0 {Exception -> 0x0067, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0040, B:16:0x004b, B:18:0x005d, B:20:0x0064, B:19:0x0062, B:10:0x0021), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Object obj;
        Boolean boolBZU;
        if (this.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.connectedapps.ThreadSettingsManageAiConnectedAppsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = this.A05;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93754aD.A1N(threadKey, fbUserSession, 1);
                        C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
                        String strA0g = C18O.A0g(threadKey);
                        C4A5 c4a5A03 = C1CO.A03();
                        if (c34781eiA0U.A1T(strA0g) && C18N.A1X(c4a5A03, 72341753369206370L)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 2);
                            ThreadSettingsManageAiConnectedAppsRow threadSettingsManageAiConnectedAppsRow = new ThreadSettingsManageAiConnectedAppsRow();
                            threadSettingsManageAiConnectedAppsRow.A01 = fbUserSession;
                            threadSettingsManageAiConnectedAppsRow.A00 = context;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0M = threadSettingsManageAiConnectedAppsRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:25:0x0097 A[Catch: Exception -> 0x009c, all -> 0x00a2, TryCatch #1 {Exception -> 0x009c, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:15:0x004b, B:20:0x0062, B:22:0x007a, B:24:0x0092, B:26:0x0099, B:18:0x0050, B:25:0x0097, B:10:0x0021), top: B:38:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Object obj;
        Boolean boolBZU;
        if (this.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.insights.ThreadSettingsAiCharacterInsightsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C33901cz c33901cz = this.A0F;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(c33901cz, 1, fbUserSession);
                        C271818c c271818cA00 = C271818c.A00(67762);
                        C5TO c5to = (C5TO) c33901cz.A01(C5TO.class);
                        if (AbstractC31971Xk.A00(context)) {
                            obj = C1Y5.A03;
                            this.A0X = obj;
                        } else {
                            if (c5to == null || !c5to.A0A) {
                                c271818cA00.get();
                                if (C18N.A1X(C1CO.A03(), 72340890082482299L)) {
                                }
                            }
                            C34781ei.A02((C34781ei) c271818cA00.get());
                            if (C18N.A1X(C1CO.A03(), 72340890082220151L)) {
                                Capabilities capabilities = this.A0E;
                                User user = this.A0D;
                                C24750yX.A0G(capabilities, 3);
                                ThreadSettingsAiCharacterInsightsRow threadSettingsAiCharacterInsightsRow = new ThreadSettingsAiCharacterInsightsRow();
                                threadSettingsAiCharacterInsightsRow.A00 = context;
                                threadSettingsAiCharacterInsightsRow.A03 = c33901cz;
                                threadSettingsAiCharacterInsightsRow.A02 = capabilities;
                                threadSettingsAiCharacterInsightsRow.A01 = user;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0N = threadSettingsAiCharacterInsightsRow;
                                obj = C1Y5.A02;
                            }
                            this.A0X = obj;
                        }
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:28:0x0076 A[Catch: Exception -> 0x0099, all -> 0x009f, TryCatch #0 {Exception -> 0x0099, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0032, B:16:0x0036, B:18:0x0040, B:20:0x0048, B:29:0x0079, B:31:0x007f, B:32:0x0096, B:23:0x0060, B:25:0x0068, B:28:0x0076, B:10:0x0021), top: B:44:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Object obj;
        ThreadKey threadKey;
        String strValueOf;
        long j;
        Boolean boolBZU;
        if (this.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.manageaimemory.ThreadSettingsManageAIMemoryRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93754aD.A1K(capabilities, fbUserSession);
                        if (threadSummary == null || (threadKey = threadSummary.A0i) == null || (strValueOf = String.valueOf(threadKey.A0x())) == null || !capabilities.A00(246)) {
                            obj = C1Y5.A03;
                            this.A0Y = obj;
                        } else {
                            C34781ei c34781ei = (C34781ei) C273418w.A0D(ThreadSettingsManageAIMemoryRow.A03);
                            C4A5 c4a5A03 = C1CO.A03();
                            if (!c34781ei.A1T(strValueOf)) {
                                j = (capabilities.A00(242) || capabilities.A00(243)) ? 72340563663328747L : 72340563663263210L;
                                obj = C1Y5.A03;
                                this.A0Y = obj;
                            }
                            if (C18N.A1X(c4a5A03, j)) {
                                Context context = this.A01;
                                C24750yX.A0G(context, 1);
                                ThreadSettingsManageAIMemoryRow threadSettingsManageAIMemoryRow = new ThreadSettingsManageAIMemoryRow();
                                threadSettingsManageAIMemoryRow.A00 = context;
                                threadSettingsManageAIMemoryRow.A02 = threadSummary;
                                threadSettingsManageAIMemoryRow.A01 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0O = threadSettingsManageAIMemoryRow;
                                obj = C1Y5.A02;
                            }
                            this.A0Y = obj;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x0080 A[Catch: Exception -> 0x008a, all -> 0x0090, TRY_ENTER, TryCatch #1 {Exception -> 0x008a, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0043, B:16:0x004f, B:18:0x005e, B:20:0x006e, B:23:0x0083, B:24:0x0087, B:22:0x0080, B:10:0x0021), top: B:36:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        Object obj;
        Boolean boolBZU;
        if (this.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.piprow.ThreadSettingsAiBotPipRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0E;
                        ThreadKey threadKey = this.A05;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93754aD.A1N(capabilities, threadKey, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        C271818c c271818cA00 = C271818c.A00(67762);
                        if (capabilities.A00(187) && ((C34781ei) c271818cA00.get()).A0o() && C18N.A1X(C1CO.A08(), 36321052366095440L) && !((C34781ei) c271818cA00.get()).A1T(C18O.A0g(threadKey))) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 2);
                            ThreadSettingsAiBotPipRow threadSettingsAiBotPipRow = new ThreadSettingsAiBotPipRow();
                            threadSettingsAiBotPipRow.A01 = fbUserSession;
                            threadSettingsAiBotPipRow.A00 = context;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0P = threadSettingsAiBotPipRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x006c, all -> 0x0072, TryCatch #1 {Exception -> 0x006c, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x0039, B:17:0x0069, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        Object obj;
        Boolean boolBZU;
        if (this.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.sharecontactrow.ThreadSettingsAiBotShareRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0E;
                        C24750yX.A0G(capabilities, 0);
                        if (capabilities.A00(84)) {
                            Context context = this.A01;
                            User user = this.A0D;
                            ThreadKey threadKey = this.A05;
                            C33901cz c33901cz = this.A0F;
                            FbUserSession fbUserSession = this.A03;
                            AbstractC93764aE.A0k(1, context, threadKey, c33901cz);
                            C24750yX.A0G(fbUserSession, 5);
                            ThreadSettingsAiBotShareRow threadSettingsAiBotShareRow = new ThreadSettingsAiBotShareRow();
                            threadSettingsAiBotShareRow.A00 = context;
                            threadSettingsAiBotShareRow.A04 = user;
                            threadSettingsAiBotShareRow.A03 = threadKey;
                            threadSettingsAiBotShareRow.A05 = c33901cz;
                            threadSettingsAiBotShareRow.A01 = fbUserSession;
                            threadSettingsAiBotShareRow.A02 = C273318u.A00(101328);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0Q = threadSettingsAiBotShareRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x0040, all -> 0x0046, TryCatch #0 {Exception -> 0x0040, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x003b, B:17:0x003d, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        Boolean boolBZU;
        if (this.A0b == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.groups.core.threadsettingsrow.createnewgroup.ThreadSettingsNewGroupRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsNewGroupRow.A01(this.A03, this.A05, this.A06, this.A0D, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    private boolean A0A() {
        Object obj;
        Boolean boolBZU;
        if (this.A0c == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.notify.mutexapp.threadsettingsrow.threadlevelcustomizingenabled.ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mutexapp.NotifyMutexappKillSwitch")) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) && AbstractC47220MeT.A00(this.A0E)) {
                        this.A0R = AbstractC26468Ce3.A00(this.A01, this.A02, this.A03, this.A05, this.A06, this.A0B, this.A0D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0c = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x003f, all -> 0x0045, TryCatch #0 {Exception -> 0x003f, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003a, B:17:0x003c, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0B() {
        Boolean boolBZU;
        if (this.A0d == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(6);
            c1ye.A02("messaging.pinnedmessages.production.threadsettings.ThreadSettingsPinnedMessagesRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1M(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsPinnedMessagesRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
                        this.A0d = obj;
                    }
                } catch (Exception e) {
                    this.A0d = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0d != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x003b, all -> 0x0041, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0036, B:17:0x0038, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0C() {
        Boolean boolBZU;
        if (this.A0e == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0o = AbstractC44810L6p.A0o(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0o)) == null) ? AbstractC48590NBg.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSearchInConversationRow.A01(this.A03, this.A05, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
                        this.A0e = obj;
                    }
                } catch (Exception e) {
                    this.A0e = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0e != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0039, all -> 0x003f, TryCatch #0 {Exception -> 0x0039, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0034, B:17:0x0036, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0D() {
        Boolean boolBZU;
        if (this.A0f == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0b = AbstractC44811L6q.A0b(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0b)) == null) ? AbstractC48591NBh.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSharedContentRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
                        this.A0f = obj;
                    }
                } catch (Exception e) {
                    this.A0f = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0f != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0g;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
            int i3 = A1N;
            if (A05()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A09()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A06()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A00()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A04()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A0D()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A07()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A0B()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A01()) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (A03()) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (A0C()) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (A0A()) {
                i14 = i13 + 1;
            }
            int i15 = i14;
            if (A08()) {
                i15 = i14 + 1;
            }
            this.A00 = i15;
            i2 = i15;
        }
        String[] strArr2 = new String[i2];
        int i16 = 0;
        if (A02()) {
            strArr2[0] = "ai_character_remix_row";
            i16 = 1;
        }
        if (A05()) {
            strArr2[i16] = "ai_character_insights_row";
            i16++;
        }
        if (A09()) {
            strArr2[i16] = "new_group_row";
            i16++;
        }
        if (A06()) {
            strArr2[i16] = "ai_bot_manage_ai_memory_row";
            i16++;
        }
        if (A00()) {
            strArr2[i16] = "ai_bot_manage_ai_digest_row";
            i16++;
        }
        if (A04()) {
            strArr2[i16] = "ai_bot_manage_ai_connected_apps_row";
            i16++;
        }
        if (A0D()) {
            strArr2[i16] = "shared_media";
            i16++;
        }
        if (A07()) {
            strArr2[i16] = "ai_bot_pip_row";
            i16++;
        }
        if (A0B()) {
            strArr2[i16] = "pinned_messages_row";
            i16++;
        }
        if (A01()) {
            strArr2[i16] = "ai_bot_initiated_messaging_row";
            i16++;
        }
        int iA01 = AbstractC44812L6r.A01(strArr2, A0A() ? 1 : 0, AbstractC44812L6r.A05(strArr2, A0C() ? 1 : 0, AbstractC44812L6r.A04(strArr2, A03() ? 1 : 0, i16)));
        if (A08()) {
            strArr2[iA01] = "ai_bot_share_row";
        }
        this.A0g = strArr2;
        return strArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HQT
    public HO0 BBK(String str) {
        long j;
        C35533Gtw c35533GtwA00;
        long j2;
        ThreadKey threadKey;
        String string;
        ThreadKey threadKey2;
        String strValueOf;
        ParticipantInfo participantInfo;
        SecretString secretString;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            if (str.equals("new_group_row") && A09()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.groups.core.threadsettingsrow.createnewgroup.ThreadSettingsNewGroupRow", strA0Y);
                try {
                    try {
                        c35533GtwA00 = ThreadSettingsNewGroupRow.A00(this.A01, this.A03, this.A05, this.A0D);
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
                try {
                    try {
                        if (str.equals("ai_bot_manage_ai_memory_row") && A06()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.manageaimemory.ThreadSettingsManageAIMemoryRow", strA0Y);
                            ThreadSettingsManageAIMemoryRow threadSettingsManageAIMemoryRow = this.A0O;
                            GCM gcm = new GCM(EnumC34141dR.A1D, null);
                            GS9 gs9A00 = GS9.A00();
                            GS9.A01(threadSettingsManageAIMemoryRow.A00, gs9A00, 2132034409);
                            GS9 gs9A04 = gs9A00.A04(FND.A0C);
                            gs9A04.A00 = 216669023L;
                            gs9A04.A04 = gcm;
                            gs9A04.A05 = new GL2(null, null, EnumC34131dQ.A4z, null, null);
                            ThreadSummary threadSummary = threadSettingsManageAIMemoryRow.A02;
                            if (threadSummary == null || (threadKey2 = threadSummary.A0i) == null || (strValueOf = String.valueOf(threadKey2.A0x())) == null) {
                                string = "";
                            } else {
                                if (((C34781ei) C273418w.A0D(ThreadSettingsManageAIMemoryRow.A03)).A1T(strValueOf)) {
                                    string = threadSettingsManageAIMemoryRow.A00.getString(2132034408);
                                } else {
                                    ThreadParticipant threadParticipant = (ThreadParticipant) threadSummary.A1B.get(1);
                                    string = threadSettingsManageAIMemoryRow.A00.getString(2132034407, (threadParticipant == null || (participantInfo = threadParticipant.A05) == null || (secretString = participantInfo.A0A) == null) ? null : secretString.A00);
                                }
                                C24750yX.A0C(string);
                            }
                            gs9A04.A0D = string;
                            c35533GtwA00 = C35533Gtw.A00(new DFG(threadSettingsManageAIMemoryRow, 30), gs9A04);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        } else if (str.equals("ai_bot_manage_ai_digest_row") && A00()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.aidigest.ThreadSettingsManageAiDigestRow", strA0Y);
                            ThreadSettingsManageAiDigestRow threadSettingsManageAiDigestRow = this.A0I;
                            GS9 gs9A002 = GS9.A00();
                            Context context = threadSettingsManageAiDigestRow.A00;
                            GS9.A01(context, gs9A002, 2132034296);
                            GS9 gs9A042 = gs9A002.A04(FND.A0B);
                            gs9A042.A00 = 2074033820L;
                            gs9A042.A05 = new GL2(null, null, EnumC34131dQ.A5H, null, null);
                            gs9A042.A0D = context.getString(2132034295);
                            c35533GtwA00 = C35533Gtw.A00(new DFG(threadSettingsManageAiDigestRow, 28), gs9A042);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        } else if (str.equals("ai_bot_manage_ai_connected_apps_row") && A04()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.connectedapps.ThreadSettingsManageAiConnectedAppsRow", strA0Y);
                            ThreadSettingsManageAiConnectedAppsRow threadSettingsManageAiConnectedAppsRow = this.A0M;
                            InterfaceC30127E9n interfaceC30127E9n = this.A0B;
                            C24750yX.A0G(interfaceC30127E9n, 0);
                            GS9 gs9A003 = GS9.A00();
                            Context context2 = threadSettingsManageAiConnectedAppsRow.A00;
                            GS9.A01(context2, gs9A003, 2132034288);
                            GS9 gs9A043 = gs9A003.A04(FND.A0D);
                            gs9A043.A00 = 973231247L;
                            gs9A043.A05 = new GL2(null, null, EnumC34131dQ.A7Z, null, null);
                            gs9A043.A0D = context2.getString(2132034287);
                            c35533GtwA00 = C35533Gtw.A00(new ViewOnClickListenerC48816NbT(interfaceC30127E9n, threadSettingsManageAiConnectedAppsRow, 13), gs9A043);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        } else if (AbstractC44810L6p.A1W(str) && A0D()) {
                            AbstractC44811L6q.A17(c1ye, strA0Y, atomicIntegerA15);
                            try {
                                try {
                                    c35533GtwA00 = ThreadSettingsSharedContentRow.A00(this.A01, this.A03, this.A06, this.A0B, this.A0D);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } finally {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                    }
                                    C0CT.A00(j, 820237276);
                                    throw th;
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } else if (str.equals("ai_bot_pip_row") && A07()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.piprow.ThreadSettingsAiBotPipRow", strA0Y);
                            ThreadSettingsAiBotPipRow threadSettingsAiBotPipRow = this.A0P;
                            ThreadSummary threadSummary2 = this.A06;
                            GS9 gs9A004 = GS9.A00();
                            Context context3 = threadSettingsAiBotPipRow.A00;
                            GS9.A01(context3, gs9A004, 2132034449);
                            GS9 gs9A044 = gs9A004.A04(FND.A0H);
                            gs9A044.A00 = -2063590559L;
                            String string2 = context3.getString(((C45401z8) C272118f.A01(67779)).A0R(String.valueOf((threadSummary2 == null || (threadKey = threadSummary2.A0i) == null) ? null : Long.valueOf(threadKey.A0x()))) ? 2132034447 : 2132034448);
                            C24750yX.A0F(string2);
                            gs9A044.A0D = string2;
                            GS9.A02(EnumC34141dR.A1e, null, gs9A044);
                            gs9A044.A05 = new GL2(null, null, EnumC34131dQ.A3o, null, null);
                            c35533GtwA00 = C35533Gtw.A00(new DFG(threadSummary2, 32), gs9A044);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        } else if (str.equals("pinned_messages_row") && A0B()) {
                            AbstractC44811L6q.A1E(c1ye, strA0Y, atomicIntegerA15);
                            try {
                                try {
                                    c35533GtwA00 = ThreadSettingsPinnedMessagesRow.A00(this.A01, this.A06, this.A0B);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } catch (Exception e3) {
                                    throw e3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        } else if (AbstractC44810L6p.A1Z(str) && A0C()) {
                            AbstractC44811L6q.A1G(c1ye, strA0Y, atomicIntegerA15);
                            c35533GtwA00 = ThreadSettingsSearchInConversationRow.A00(this.A01, this.A06);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        } else if (AbstractC44810L6p.A1X(str) && A0A()) {
                            AbstractC44811L6q.A1I(c1ye, strA0Y, atomicIntegerA15);
                            c35533GtwA00 = this.A0R.A00();
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        } else {
                            if (!str.equals("ai_bot_share_row") || !A08()) {
                                return null;
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.sharecontactrow.ThreadSettingsAiBotShareRow", strA0Y);
                            ThreadSettingsAiBotShareRow threadSettingsAiBotShareRow = this.A0Q;
                            GCM gcm2 = new GCM(EnumC34141dR.A3C, null);
                            C5TO c5to = (C5TO) threadSettingsAiBotShareRow.A05.A02(null, C5TO.class);
                            GS9 gs9A005 = GS9.A00();
                            GS9.A01(threadSettingsAiBotShareRow.A00, gs9A005, 2132034468);
                            GS9 gs9A045 = gs9A005.A04(FND.A0I);
                            gs9A045.A00 = -360396883L;
                            gs9A045.A04 = gcm2;
                            gs9A045.A05 = new GL2(null, null, EnumC34131dQ.A6l, null, null);
                            c35533GtwA00 = C35533Gtw.A00(new ViewOnClickListenerC48816NbT(c5to, threadSettingsAiBotShareRow, 14), gs9A045);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                    } catch (Exception e4) {
                        throw e4;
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
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQT
    public ImmutableList BBQ(String str) {
        C18N.A19();
        return ECK.A13(this.A07);
    }

    @Override // p000X.HQT
    public C31788EtO BPD(String str) {
        C31788EtO c31788EtOA00;
        long j;
        Name name;
        Name name2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Z = AbstractC44811L6q.A0Z(c1ye);
        Long l = null;
        try {
            try {
                try {
                    if (str.equals("ai_character_remix_row") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.threadsettings.airemix.ThreadSettingsAiCharacterRemixRow", strA0Z);
                        ThreadSettingsAiCharacterRemixRow threadSettingsAiCharacterRemixRow = this.A0K;
                        C5TO c5to = (C5TO) threadSettingsAiCharacterRemixRow.A03.A02(null, C5TO.class);
                        C273418w c273418wA00 = C273318u.A00(82352);
                        C4F8 c4f8 = ThreadSettingsAiCharacterRemixRow.A04;
                        Context context = threadSettingsAiCharacterRemixRow.A00;
                        String strA0t = C18N.A0t(context, 2132034310);
                        String string = context.getString(2132034309);
                        C35811gf c35811gf = HeterogeneousMap.A01;
                        AnonymousClass289 anonymousClass289 = BR5.A03;
                        boolean zA00 = threadSettingsAiCharacterRemixRow.A02.A00(243);
                        String str2 = null;
                        if (c5to != null) {
                            l = c5to.A04;
                            str2 = c5to.A05;
                        }
                        BR5 br5 = new BR5();
                        br5.A02 = zA00;
                        br5.A00 = l;
                        br5.A01 = str2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c31788EtOA00 = new C31788EtO(FND.A0N, c4f8, c35811gf.A04(C18N.A17(anonymousClass289, br5)), C0RG.A00, "ai_character_remix_row", strA0t, string, new C29676DwV(41, c273418wA00, c5to), false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ai_character_insights_row") && A05()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.threadsettings.insights.ThreadSettingsAiCharacterInsightsRow", strA0Z);
                        ThreadSettingsAiCharacterInsightsRow threadSettingsAiCharacterInsightsRow = this.A0N;
                        C5TO c5to2 = (C5TO) threadSettingsAiCharacterInsightsRow.A03.A02(null, C5TO.class);
                        User user = threadSettingsAiCharacterInsightsRow.A01;
                        String strA02 = (user == null || (name2 = user.A0a) == null) ? null : name2.A02();
                        C4F8 c4f82 = ThreadSettingsAiCharacterInsightsRow.A04;
                        String strA0t2 = C18N.A0t(threadSettingsAiCharacterInsightsRow.A00, 2132034305);
                        C35811gf c35811gf2 = HeterogeneousMap.A01;
                        AnonymousClass289 anonymousClass2892 = BR5.A03;
                        boolean zA002 = threadSettingsAiCharacterInsightsRow.A02.A00(243);
                        Long l2 = c5to2 != null ? c5to2.A04 : null;
                        BR5 br52 = new BR5();
                        br52.A02 = zA002;
                        br52.A00 = l2;
                        br52.A01 = strA02;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c31788EtOA00 = new C31788EtO(null, c4f82, c35811gf2.A04(C18N.A17(anonymousClass2892, br52)), C0RG.A00, "ai_character_insights_row", strA0t2, null, null, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ai_bot_initiated_messaging_row") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.threadsettings.aiinitiatedmessaging.ThreadSettingsAiInitiatedMessagingRow", strA0Z);
                        ThreadSettingsAiInitiatedMessagingRow threadSettingsAiInitiatedMessagingRow = this.A0J;
                        User user2 = threadSettingsAiInitiatedMessagingRow.A01;
                        String strA022 = (user2 == null || (name = user2.A0a) == null) ? null : name.A02();
                        boolean zA003 = threadSettingsAiInitiatedMessagingRow.A02.A00(262);
                        C2ZU c2zuA0O = AbstractC44811L6q.A0O(EnumC34131dQ.A50);
                        Context context2 = threadSettingsAiInitiatedMessagingRow.A00;
                        String strA0t3 = C18N.A0t(context2, 2132034300);
                        String string2 = context2.getString(zA003 ? 2132034299 : 2132034298);
                        C35811gf c35811gf3 = HeterogeneousMap.A01;
                        AnonymousClass289 anonymousClass2893 = C23922BQz.A02;
                        C23922BQz c23922BQz = new C23922BQz();
                        c23922BQz.A01 = zA003;
                        c23922BQz.A00 = strA022;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c31788EtOA00 = new C31788EtO(null, c2zuA0O, c35811gf3.A04(C18N.A17(anonymousClass2893, c23922BQz)), C0RG.A00, "ai_bot_initiated_messaging_row", strA0t3, string2, null, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("ai_bot_updates_row") || !A03()) {
                            return null;
                        }
                        AbstractC44811L6q.A19(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA00 = this.A0L.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c31788EtOA00;
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } catch (Exception e) {
                throw e;
            }
        } finally {
            c1ye.A00();
        }
    }
}
