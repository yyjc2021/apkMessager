package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.unpausechatthreadsettingrow.UnpauseChatThreadSettingRowImplementation;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsrow.ThreadSettingsLeaveGroupRow;
import com.facebook.messaging.marketplace.plugins.block.threadsettingsrow.MarketplaceThreadSettingsBlockUserRow;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.readreceipt.ThreadSettingsReadReceiptRow;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.threadlevelcustomizingdisabled.ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow;
import com.facebook.messaging.rtc.marketplace.plugins.calling.threadsettingsrow.MarketplaceCallingThreadSettingsRow;
import com.facebook.messaging.typingindicatorcontrol.plugins.core.threadsettingsrow.ThreadSettingsTypingIndicatorRow;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.threadsettingsrow.ThreadSettingsFeedbackAndReportingRow;
import com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.threadsettingsrow.IgnoreMessagesThreadSettingsRow;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsrow.blockgroupmember.ThreadSettingsGroupBlockMemberRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Nkz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49269Nkz implements HQT {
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
    public PauseChatThreadSettingRowImplementation A0I;
    public UnpauseChatThreadSettingRowImplementation A0J;
    public ThreadSettingsLeaveGroupRow A0K;
    public MarketplaceThreadSettingsBlockUserRow A0L;
    public ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow A0M;
    public ThreadSettingsTypingIndicatorRow A0N;
    public ThreadSettingsFeedbackAndReportingRow A0O;
    public IgnoreMessagesThreadSettingsRow A0P;
    public ThreadSettingsGroupBlockMemberRow A0Q;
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
    public String[] A0c;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003a, B:17:0x0046, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(2);
            c1ye.A02("messaging.communitymessaging.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1F(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        if (Fiw.A00(fbUserSession, threadSummary)) {
                            this.A0I = AbstractC33040Fix.A00(context, this.A02, fbUserSession, threadSummary, this.A0C);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042 A[Catch: Exception -> 0x0047, all -> 0x004d, TryCatch #0 {Exception -> 0x0047, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:12:0x002a, B:14:0x0036, B:16:0x0044, B:15:0x0042, B:10:0x0024), top: B:28:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(2);
            c1ye.A02("messaging.communitymessaging.pausechat.unpausechatthreadsettingrow.UnpauseChatThreadSettingRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1F(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC33041Fiy.A00(fbUserSession, threadSummary)) {
                            this.A0J = new UnpauseChatThreadSettingRowImplementation(context, fbUserSession, threadSummary, this.A0C);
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x0047, all -> 0x004d, TryCatch #0 {Exception -> 0x0047, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003c, B:17:0x0044, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(4);
            c1ye.A02("messaging.groups.leavegroup.threadsettingsrow.ThreadSettingsLeaveGroupRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1I(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        C31759Es8 c31759Es8 = this.A0G;
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        if (ThreadSettingsLeaveGroupRow.A00(context, threadSummary, capabilities, c31759Es8)) {
                            this.A0K = AbstractC47197Me6.A00(context, threadSummary, c31759Es8);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0T = obj;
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

    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.marketplace.block.threadsettingsrow.MarketplaceThreadSettingsBlockUserRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.marketplace.plugins.block.MarketplaceBlockKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47574Mke.A00 != i || (bool = AbstractC47574Mke.A01) == null) ? AbstractC47574Mke.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00 && AbstractC44813L6s.A1O(this.A0E)) {
                        this.A0L = new MarketplaceThreadSettingsBlockUserRow();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0U = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x003b, all -> 0x0041, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0036, B:17:0x0038, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0n = AbstractC44810L6p.A0n(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0n)) == null) ? AbstractC44813L6s.A1G(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsReadReceiptRow.A01(this.A01, this.A03, this.A06, this.A0D) ? C1Y5.A02 : C1Y5.A03;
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

    private boolean A05() {
        Object obj;
        Boolean boolBZU;
        if (this.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.notify.mutexapp.threadsettingsrow.threadlevelcustomizingdisabled.ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mutexapp.NotifyMutexappKillSwitch")) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) && NHN.A00(this.A0E)) {
                        this.A0M = AbstractC26467Ce2.A00(this.A01, this.A02, this.A03, this.A05, this.A06, this.A0B, this.A0D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0W = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x0063, all -> 0x0069, TryCatch #1 {Exception -> 0x0063, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x004b, B:23:0x004f, B:25:0x005e, B:26:0x0060, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:38:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.rtc.marketplace.calling.threadsettingsrow.MarketplaceCallingThreadSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.rtc.marketplace.plugins.calling.RtcMarketplaceCallingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47583Mkn.A00 != i || (bool = AbstractC47583Mkn.A01) == null) ? AbstractC47583Mkn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        C33901cz c33901cz = this.A0F;
                        AbstractC93754aD.A1N(fbUserSession, c33901cz, 1);
                        C46862MTl c46862MTl = (C46862MTl) c33901cz.A01(C46862MTl.class);
                        Object obj = (c46862MTl != null && c46862MTl.A03 && C18N.A1X(C1CO.A05(fbUserSession), 72343518600767484L)) ? C1Y5.A02 : C1Y5.A03;
                        this.A0X = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x0053, all -> 0x0059, TryCatch #1 {Exception -> 0x0053, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x0048, B:22:0x0050, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.typingindicatorcontrol.core.threadsettingsrow.ThreadSettingsTypingIndicatorRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.typingindicatorcontrol.plugins.core.TypingindicatorcontrolCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47586Mkq.A00 != i || (bool = AbstractC47586Mkq.A01) == null) ? AbstractC47586Mkq.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A01;
                        if (ThreadSettingsTypingIndicatorRow.A00(context, fbUserSession, threadSummary, this.A0D)) {
                            this.A0N = AbstractC33411FpC.A00(context, fbUserSession, threadSummary);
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0045, all -> 0x004b, TryCatch #1 {Exception -> 0x0045, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x003a, B:17:0x0042, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        Object obj;
        Boolean boolBZU;
        if (this.A0Z == null) {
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
                            this.A0O = AbstractC33416FpH.A00(context, fbUserSession, threadSummary);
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003a, B:17:0x004a, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        Object obj;
        Boolean boolBZU;
        if (this.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(5);
            c1ye.A02("messaging.wellbeing.selfremediation.ignore.core.threadsettingsrow.IgnoreMessagesThreadSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? ECJ.A1X(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        if (IgnoreMessagesThreadSettingsRow.A00(threadSummary, capabilities)) {
                            this.A0P = AbstractC33443Fpi.A00(this.A01, this.A02, fbUserSession, this.A05, threadSummary, this.A0A);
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[Catch: Exception -> 0x003f, all -> 0x0045, TryCatch #0 {Exception -> 0x003f, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:12:0x0024, B:14:0x002e, B:16:0x003c, B:15:0x003a, B:10:0x001e), top: B:28:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        Object obj;
        Boolean boolBZU;
        if (this.A0b == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0d = AbstractC44811L6q.A0d(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0d)) == null) ? GHM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        if (AbstractC47239Mem.A00(this.A06, this.A0E)) {
                            this.A0Q = new ThreadSettingsGroupBlockMemberRow(this.A01);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v17 */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0c;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A04() ? 1 : 0);
            int i3 = A1N;
            if (A06()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A07()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A05()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A0A()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A03()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A09()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A08()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A00()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A01()) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (A02()) {
                i12 = i11 + 1;
            }
            this.A00 = i12;
            i2 = i12;
        }
        String[] strArr2 = new String[i2];
        boolean zA1T = AbstractC44813L6s.A1T(strArr2, A04() ? 1 : 0);
        ?? r2 = zA1T;
        if (A06()) {
            int i13 = (zA1T ? 1 : 0) + 1;
            strArr2[zA1T ? 1 : 0] = "marketplace_calling_row";
            r2 = i13;
        }
        int iA01 = AbstractC44812L6r.A01(strArr2, A05() ? 1 : 0, AbstractC44812L6r.A02(strArr2, A07() ? 1 : 0, r2));
        if (A0A()) {
            strArr2[iA01] = "group_block_member_row";
            iA01++;
        }
        if (A03()) {
            strArr2[iA01] = "marketplace_block_user_row";
            iA01++;
        }
        if (A09()) {
            strArr2[iA01] = "ignore_messages";
            iA01++;
        }
        int iA03 = AbstractC44812L6r.A03(strArr2, A08() ? 1 : 0, iA01);
        if (A00()) {
            strArr2[iA03] = "pause_chat";
            iA03++;
        }
        if (A01()) {
            strArr2[iA03] = "resume_chat";
            iA03++;
        }
        if (A02()) {
            strArr2[iA03] = "leave_group_row";
        }
        this.A0c = strArr2;
        return strArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x0278, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r1) != false) goto L128;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009a A[Catch: Exception -> 0x01fb, all -> 0x01fd, TryCatch #6 {all -> 0x01fd, blocks: (B:21:0x0051, B:23:0x006e, B:27:0x0075, B:33:0x0084, B:35:0x0088, B:37:0x009a, B:39:0x009e, B:40:0x00a2, B:42:0x00a8, B:44:0x00b5, B:45:0x00b7, B:47:0x00bd, B:49:0x00c1, B:51:0x00c5, B:53:0x00c9, B:54:0x00cb, B:58:0x00e4, B:60:0x0145, B:63:0x014d, B:64:0x0182, B:65:0x0186, B:94:0x01fc, B:89:0x01e3), top: B:147:0x0041, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8 A[Catch: Exception -> 0x01fb, all -> 0x01fd, TryCatch #6 {all -> 0x01fd, blocks: (B:21:0x0051, B:23:0x006e, B:27:0x0075, B:33:0x0084, B:35:0x0088, B:37:0x009a, B:39:0x009e, B:40:0x00a2, B:42:0x00a8, B:44:0x00b5, B:45:0x00b7, B:47:0x00bd, B:49:0x00c1, B:51:0x00c5, B:53:0x00c9, B:54:0x00cb, B:58:0x00e4, B:60:0x0145, B:63:0x014d, B:64:0x0182, B:65:0x0186, B:94:0x01fc, B:89:0x01e3), top: B:147:0x0041, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4 A[Catch: Exception -> 0x01fb, all -> 0x01fd, TryCatch #6 {all -> 0x01fd, blocks: (B:21:0x0051, B:23:0x006e, B:27:0x0075, B:33:0x0084, B:35:0x0088, B:37:0x009a, B:39:0x009e, B:40:0x00a2, B:42:0x00a8, B:44:0x00b5, B:45:0x00b7, B:47:0x00bd, B:49:0x00c1, B:51:0x00c5, B:53:0x00c9, B:54:0x00cb, B:58:0x00e4, B:60:0x0145, B:63:0x014d, B:64:0x0182, B:65:0x0186, B:94:0x01fc, B:89:0x01e3), top: B:147:0x0041, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0182 A[Catch: Exception -> 0x01fb, all -> 0x01fd, TryCatch #6 {all -> 0x01fd, blocks: (B:21:0x0051, B:23:0x006e, B:27:0x0075, B:33:0x0084, B:35:0x0088, B:37:0x009a, B:39:0x009e, B:40:0x00a2, B:42:0x00a8, B:44:0x00b5, B:45:0x00b7, B:47:0x00bd, B:49:0x00c1, B:51:0x00c5, B:53:0x00c9, B:54:0x00cb, B:58:0x00e4, B:60:0x0145, B:63:0x014d, B:64:0x0182, B:65:0x0186, B:94:0x01fc, B:89:0x01e3), top: B:147:0x0041, outer: #0, inners: #1 }] */
    @Override // p000X.HQT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HO0 BBK(String str) {
        long j;
        C35533Gtw c35533GtwA00;
        long j2;
        boolean zA0F;
        boolean z;
        String strA0g;
        ImmutableList immutableList;
        Iterator<E> it;
        Object next;
        ThreadParticipant threadParticipant;
        ParticipantInfo participantInfo;
        SecretString secretString;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            if (str.equals("read_receipt_row") && A04()) {
                AbstractC44811L6q.A1K(c1ye, strA0Y, atomicIntegerA15);
                try {
                    try {
                        c35533GtwA00 = ThreadSettingsReadReceiptRow.A00(this.A01, this.A03, this.A06, this.A0D);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                        return c35533GtwA00;
                    } catch (Exception e) {
                        throw e;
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
            try {
                try {
                    if (!str.equals("marketplace_calling_row") || !A06()) {
                        try {
                            try {
                                if (str.equals("typing_indicator_row") && A07()) {
                                    AbstractC44811L6q.A18(c1ye, strA0Y, atomicIntegerA15);
                                    c35533GtwA00 = this.A0N.A01();
                                    if (zA0F) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else if (AbstractC44810L6p.A1X(str) && A05()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.notify.mutexapp.threadsettingsrow.threadlevelcustomizingdisabled.ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow", strA0Y);
                                    c35533GtwA00 = this.A0M.A00();
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else {
                                    if (str.equals("marketplace_block_user_row") && A03()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.marketplace.block.threadsettingsrow.MarketplaceThreadSettingsBlockUserRow", strA0Y);
                                        c35533GtwA00 = this.A0L.A00(this.A01, this.A02, this.A03, this.A06);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                        }
                                    } else if (str.equals("ignore_messages") && A09()) {
                                        AbstractC44811L6q.A15(c1ye, strA0Y, atomicIntegerA15);
                                        c35533GtwA00 = this.A0P.A01();
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                        }
                                    } else if (str.equals("pause_chat") && A00()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation", strA0Y);
                                        c35533GtwA00 = this.A0I.A00();
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                        }
                                    } else {
                                        if (!str.equals("resume_chat") || !A01()) {
                                            return null;
                                        }
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.pausechat.unpausechatthreadsettingrow.UnpauseChatThreadSettingRowImplementation", strA0Y);
                                        c35533GtwA00 = this.A0J.A00();
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                        }
                                    }
                                    C0CT.A00(j2, 820237276);
                                }
                                return c35533GtwA00;
                            } catch (Exception e2) {
                                throw e2;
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
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.rtc.marketplace.calling.threadsettingsrow.MarketplaceCallingThreadSettingsRow", strA0Y);
                    Context context = this.A01;
                    FbUserSession fbUserSession = this.A03;
                    ThreadSummary threadSummary = this.A06;
                    C33901cz c33901cz = this.A0F;
                    ThreadKey threadKey = this.A05;
                    C24750yX.A0G(context, 0);
                    AbstractC93764aE.A0k(1, fbUserSession, c33901cz, threadKey);
                    C46862MTl c46862MTl = (C46862MTl) c33901cz.A02(null, C46862MTl.class);
                    String str2 = null;
                    String str3 = c46862MTl != null ? c46862MTl.A01 : null;
                    if (c46862MTl != null) {
                        boolean zBooleanValue = true;
                        if (!C18O.A1Y(c46862MTl.A00, true)) {
                            zBooleanValue = false;
                            if (c46862MTl != null) {
                                if (c46862MTl.A02) {
                                }
                                String strA0t = C18N.A0t(context, 2132025291);
                                EnumC34141dR enumC34141dR = EnumC34141dR.A2h;
                                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5X;
                                String str4 = ((FbUserSessionImpl) fbUserSession).A02;
                                if (threadSummary != null && (immutableList = threadSummary.A1B) != null) {
                                    it = immutableList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                        UserKey userKey = ((ThreadParticipant) next).A05.A0G;
                                        if (!C24750yX.areEqual(userKey != null ? userKey.f3830id : null, str4)) {
                                            break;
                                        }
                                    }
                                    threadParticipant = (ThreadParticipant) next;
                                    if (threadParticipant != null && (participantInfo = threadParticipant.A05) != null && (secretString = participantInfo.A0A) != null) {
                                        str2 = secretString.A00;
                                    }
                                }
                                String strA0t2 = C18N.A0t(context, 2132025295);
                                String strA0t3 = C18N.A0t(context, 2132025294);
                                strA0g = C18O.A0g(threadKey);
                                if (strA0g == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                C48101Mti c48101Mti = (C48101Mti) C1C7.A02(null, fbUserSession, 131284);
                                c48101Mti.A03.add(new C47777Mo1(strA0g));
                                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                graphQlQueryParamSetA0U.A06("message_thread_id", strA0g);
                                C1E6.A0E(new C49924O4j(fbUserSession, c48101Mti, strA0g, 0), AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C194719Gl.class, null, AbstractC165597oP.A00(132), null, "fbandroid", null, -166361127, 0, 964481870L, 964481870L, false, true))), ECH.A18(c48101Mti.A01));
                                Boolean bool = (Boolean) MarketplaceCallingThreadSettingsRow.A00.get(strA0g);
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                }
                                if (!zBooleanValue) {
                                    strA0t2 = strA0t3;
                                }
                                GS9 gs9A00 = GS9.A00();
                                gs9A00.A05(strA0t);
                                GS9 gs9A04 = gs9A00.A04(FND.A1Y);
                                gs9A04.A00 = 1868319540L;
                                gs9A04.A0D = strA0t2;
                                GS9.A02(enumC34141dR, null, gs9A04);
                                gs9A04.A05 = new GL2(null, null, enumC34131dQ, null, null);
                                gs9A04.A0G = false;
                                c35533GtwA00 = C35533Gtw.A00(new ViewOnClickListenerC27915DEo(str2, str3, zBooleanValue, z), gs9A04);
                                j2 = c1ye.A00;
                            }
                            String strA0t4 = C18N.A0t(context, 2132025291);
                            EnumC34141dR enumC34141dR2 = EnumC34141dR.A2h;
                            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A5X;
                            String str42 = ((FbUserSessionImpl) fbUserSession).A02;
                            if (threadSummary != null) {
                                it = immutableList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                    }
                                }
                                threadParticipant = (ThreadParticipant) next;
                                if (threadParticipant != null) {
                                    str2 = secretString.A00;
                                }
                            }
                            String strA0t22 = C18N.A0t(context, 2132025295);
                            String strA0t32 = C18N.A0t(context, 2132025294);
                            strA0g = C18O.A0g(threadKey);
                            if (strA0g == null) {
                            }
                        } else {
                            z = c46862MTl.A02;
                            String strA0t42 = C18N.A0t(context, 2132025291);
                            EnumC34141dR enumC34141dR22 = EnumC34141dR.A2h;
                            EnumC34131dQ enumC34131dQ22 = EnumC34131dQ.A5X;
                            String str422 = ((FbUserSessionImpl) fbUserSession).A02;
                            if (threadSummary != null) {
                            }
                            String strA0t222 = C18N.A0t(context, 2132025295);
                            String strA0t322 = C18N.A0t(context, 2132025294);
                            strA0g = C18O.A0g(threadKey);
                            if (strA0g == null) {
                            }
                        }
                    }
                    return c35533GtwA00;
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            } catch (Exception e3) {
                throw e3;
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
        C31788EtO c31788EtOA01;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Z = AbstractC44811L6q.A0Z(c1ye);
        try {
            try {
                try {
                    if (str.equals("group_block_member_row") && A0A()) {
                        AbstractC44811L6q.A13(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA01 = this.A0Q.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (AbstractC44810L6p.A1Y(str) && A08()) {
                        AbstractC44811L6q.A1H(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA01 = this.A0O.A01();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("leave_group_row") || !A02()) {
                            return null;
                        }
                        AbstractC44811L6q.A16(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA01 = this.A0K.A01();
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
