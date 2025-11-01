package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.bugreporter.plugins.threadsettings.reportbugrow.ReportBugRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.unpausechatthreadsettingrow.UnpauseChatThreadSettingRowImplementation;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsrow.ThreadSettingsLeaveGroupRow;
import com.facebook.messaging.marketplace.plugins.block.threadsettingsrow.MarketplaceThreadSettingsBlockUserRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.messagepermissions.MessagePermissionsRow;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.readreceipt.ThreadSettingsReadReceiptRow;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.threadlevelcustomizingdisabled.ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow;
import com.facebook.messaging.threaddelete.plugins.threadsettingsrow.deleteconversation.ThreadSettingsDeleteConversationRow;
import com.facebook.messaging.typingindicatorcontrol.plugins.core.threadsettingsrow.ThreadSettingsTypingIndicatorRow;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.threadsettingsrow.ThreadSettingsFeedbackAndReportingRow;
import com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.threadsettingsrow.IgnoreMessagesThreadSettingsRow;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsrow.blockgroupmember.ThreadSettingsGroupBlockMemberRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Nl2, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49272Nl2 implements HQT {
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
    public ReportBugRowImplementation A0I;
    public PauseChatThreadSettingRowImplementation A0J;
    public UnpauseChatThreadSettingRowImplementation A0K;
    public ThreadSettingsLeaveGroupRow A0L;
    public MarketplaceThreadSettingsBlockUserRow A0M;
    public ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow A0N;
    public ThreadSettingsTypingIndicatorRow A0O;
    public ThreadSettingsFeedbackAndReportingRow A0P;
    public IgnoreMessagesThreadSettingsRow A0Q;
    public ThreadSettingsGroupBlockMemberRow A0R;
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
    public String[] A0f;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[Catch: Exception -> 0x0041, all -> 0x0047, TryCatch #1 {Exception -> 0x0041, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:12:0x0024, B:14:0x0030, B:16:0x003e, B:15:0x003c, B:10:0x001e), top: B:28:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0a = AbstractC44811L6q.A0a(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0a)) == null) ? GPO.A01(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        if (Fi8.A00(this.A03, this.A05, this.A06)) {
                            this.A0I = new ReportBugRowImplementation(this.A01);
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003a, B:17:0x0046, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0T == null) {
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
                            this.A0J = AbstractC33040Fix.A00(context, this.A02, fbUserSession, threadSummary, this.A0C);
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042 A[Catch: Exception -> 0x0047, all -> 0x004d, TryCatch #0 {Exception -> 0x0047, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:12:0x002a, B:14:0x0036, B:16:0x0044, B:15:0x0042, B:10:0x0024), top: B:28:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0U == null) {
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
                            this.A0K = new UnpauseChatThreadSettingRowImplementation(context, fbUserSession, threadSummary, this.A0C);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x0047, all -> 0x004d, TryCatch #0 {Exception -> 0x0047, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003c, B:17:0x0044, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Object obj;
        Boolean boolBZU;
        if (this.A0V == null) {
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
                            this.A0L = AbstractC47197Me6.A00(context, threadSummary, c31759Es8);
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

    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0W == null) {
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
                        this.A0M = new MarketplaceThreadSettingsBlockUserRow();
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x0040, all -> 0x0046, TryCatch #0 {Exception -> 0x0040, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x003b, B:17:0x003d, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Boolean boolBZU;
        if (this.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.msys.advancedcrypto.threadsettingsrow.messagepermissions.MessagePermissionsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.msys.advancedcrypto.plugins.MsysAdvancedcryptoKillSwitch")) == null) ? AbstractC44813L6s.A1G(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = MessagePermissionsRow.A01(this.A01, this.A03, this.A06, this.A0D, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x003b, all -> 0x0041, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0036, B:17:0x0038, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Boolean boolBZU;
        if (this.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0n = AbstractC44810L6p.A0n(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0n)) == null) ? AbstractC44813L6s.A1G(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsReadReceiptRow.A01(this.A01, this.A03, this.A06, this.A0D) ? C1Y5.A02 : C1Y5.A03;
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

    private boolean A07() {
        Object obj;
        Boolean boolBZU;
        if (this.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.notify.mutexapp.threadsettingsrow.threadlevelcustomizingdisabled.ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mutexapp.NotifyMutexappKillSwitch")) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) && NHN.A00(this.A0E)) {
                        this.A0N = AbstractC26467Ce2.A00(this.A01, this.A02, this.A03, this.A05, this.A06, this.A0B, this.A0D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0Z = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034 A[Catch: Exception -> 0x0046, all -> 0x004c, TryCatch #0 {Exception -> 0x0046, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:19:0x0037, B:21:0x0041, B:22:0x0043, B:18:0x0034, B:10:0x001e, B:12:0x0024, B:14:0x0028, B:15:0x002d), top: B:34:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0m = AbstractC44810L6p.A0m(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA0m)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47584Mko.A00 != i || (bool = AbstractC47584Mko.A01) == null) ? AbstractC47584Mko.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Object obj = ThreadSettingsDeleteConversationRow.A01(this.A03, this.A06) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x0053, all -> 0x0059, TryCatch #1 {Exception -> 0x0053, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x0048, B:22:0x0050, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0b == null) {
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
                            this.A0O = AbstractC33411FpC.A00(context, fbUserSession, threadSummary);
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0045, all -> 0x004b, TryCatch #1 {Exception -> 0x0045, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x003a, B:17:0x0042, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        Object obj;
        Boolean boolBZU;
        if (this.A0c == null) {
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
                            this.A0P = AbstractC33416FpH.A00(context, fbUserSession, threadSummary);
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003a, B:17:0x004a, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0B() {
        Object obj;
        Boolean boolBZU;
        if (this.A0d == null) {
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
                            this.A0Q = AbstractC33443Fpi.A00(this.A01, this.A02, fbUserSession, this.A05, threadSummary, this.A0A);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[Catch: Exception -> 0x003f, all -> 0x0045, TryCatch #0 {Exception -> 0x003f, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:12:0x0024, B:14:0x002e, B:16:0x003c, B:15:0x003a, B:10:0x001e), top: B:28:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0C() {
        Object obj;
        Boolean boolBZU;
        if (this.A0e == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0d = AbstractC44811L6q.A0d(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0d)) == null) ? GHM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        if (AbstractC47239Mem.A00(this.A06, this.A0E)) {
                            this.A0R = new ThreadSettingsGroupBlockMemberRow(this.A01);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0f;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A06() ? 1 : 0);
            int i3 = A1N;
            if (A09()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A05()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A07()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A0C()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A04()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A0B()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A0A()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A01()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A02()) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (A00()) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (A03()) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (A08()) {
                i14 = i13 + 1;
            }
            this.A00 = i14;
            i2 = i14;
        }
        String[] strArr2 = new String[i2];
        boolean zA1T = AbstractC44813L6s.A1T(strArr2, A06() ? 1 : 0);
        boolean zA09 = A09();
        int iA02 = AbstractC44812L6r.A02(strArr2, zA09 ? 1 : 0, zA1T ? 1 : 0);
        if (A05()) {
            strArr2[iA02] = "message_permissions_row";
            iA02++;
        }
        int iA01 = AbstractC44812L6r.A01(strArr2, A07() ? 1 : 0, iA02);
        if (A0C()) {
            strArr2[iA01] = "group_block_member_row";
            iA01++;
        }
        if (A04()) {
            strArr2[iA01] = "marketplace_block_user_row";
            iA01++;
        }
        if (A0B()) {
            strArr2[iA01] = "ignore_messages";
            iA01++;
        }
        int iA03 = AbstractC44812L6r.A03(strArr2, A0A() ? 1 : 0, iA01);
        if (A01()) {
            strArr2[iA03] = "pause_chat";
            iA03++;
        }
        if (A02()) {
            strArr2[iA03] = "resume_chat";
            iA03++;
        }
        if (A00()) {
            strArr2[iA03] = "report_bug_row";
            iA03++;
        }
        if (A03()) {
            strArr2[iA03] = "leave_group_row";
            iA03++;
        }
        AbstractC44810L6p.A1R(strArr2, A08() ? 1 : 0, iA03);
        this.A0f = strArr2;
        return strArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0148, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r1) != false) goto L84;
     */
    @Override // p000X.HQT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HO0 BBK(String str) {
        long j;
        long j2;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        C35533Gtw c35533GtwA00 = null;
        try {
            if (!str.equals("read_receipt_row") || !A06()) {
                try {
                    try {
                        if (!str.equals("typing_indicator_row") || !A09()) {
                            try {
                                try {
                                    if (str.equals("message_permissions_row") && A05()) {
                                        AbstractC44811L6q.A1J(c1ye, strA0Y, atomicIntegerA15);
                                        FbUserSession fbUserSession = this.A03;
                                        c35533GtwA00 = MessagePermissionsRow.A00(this.A01, fbUserSession, this.A05, this.A06, this.A0B);
                                        if (zA0F) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } else if (AbstractC44810L6p.A1X(str) && A07()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.notify.mutexapp.threadsettingsrow.threadlevelcustomizingdisabled.ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow", strA0Y);
                                        c35533GtwA00 = this.A0N.A00();
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } else {
                                        if (str.equals("marketplace_block_user_row") && A04()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.marketplace.block.threadsettingsrow.MarketplaceThreadSettingsBlockUserRow", strA0Y);
                                            MarketplaceThreadSettingsBlockUserRow marketplaceThreadSettingsBlockUserRow = this.A0M;
                                            ThreadSummary threadSummary = this.A06;
                                            c35533GtwA00 = marketplaceThreadSettingsBlockUserRow.A00(this.A01, this.A02, this.A03, threadSummary);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else if (str.equals("ignore_messages") && A0B()) {
                                            AbstractC44811L6q.A15(c1ye, strA0Y, atomicIntegerA15);
                                            c35533GtwA00 = this.A0Q.A01();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else if (str.equals("pause_chat") && A01()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation", strA0Y);
                                            c35533GtwA00 = this.A0J.A00();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else if (str.equals("resume_chat") && A02()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.pausechat.unpausechatthreadsettingrow.UnpauseChatThreadSettingRowImplementation", strA0Y);
                                            c35533GtwA00 = this.A0K.A00();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        }
                                        C0CT.A00(j, 820237276);
                                    }
                                    return c35533GtwA00;
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                                th = th;
                                j2 = c1ye.A00;
                                if (!Systrace.A0F(j2)) {
                                }
                                C0CT.A00(j2, 820237276);
                                throw th;
                            }
                        }
                        AbstractC44811L6q.A18(c1ye, strA0Y, atomicIntegerA15);
                        c35533GtwA00 = this.A0O.A01();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                        return c35533GtwA00;
                    } catch (Exception e2) {
                        throw e2;
                    }
                } catch (Throwable th) {
                    th = th;
                    j2 = c1ye.A00;
                    if (!Systrace.A0F(j2)) {
                        throw th;
                    }
                    C0CT.A00(j2, 820237276);
                    throw th;
                }
            }
            AbstractC44811L6q.A1K(c1ye, strA0Y, atomicIntegerA15);
            try {
                try {
                    c35533GtwA00 = ThreadSettingsReadReceiptRow.A00(this.A01, this.A03, this.A06, this.A0D);
                    j = c1ye.A00;
                } catch (Exception e3) {
                    throw e3;
                }
            } catch (Throwable th2) {
                th = th2;
                j2 = c1ye.A00;
                if (!Systrace.A0F(j2)) {
                    throw th;
                }
                C0CT.A00(j2, 820237276);
                throw th;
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
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Z = AbstractC44811L6q.A0Z(c1ye);
        C31788EtO c31788EtOA00 = null;
        try {
            try {
                try {
                    if (str.equals("group_block_member_row") && A0C()) {
                        AbstractC44811L6q.A13(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA00 = this.A0R.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (AbstractC44810L6p.A1Y(str) && A0A()) {
                        AbstractC44811L6q.A1H(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA00 = this.A0P.A01();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("report_bug_row") && A00()) {
                        AbstractC44811L6q.A1L(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA00 = this.A0I.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("leave_group_row") && A03()) {
                        AbstractC44811L6q.A16(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA00 = this.A0L.A01();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("delete_conversation_row") && A08()) {
                        AbstractC44811L6q.A14(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA00 = ThreadSettingsDeleteConversationRow.A00(this.A01, this.A06);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c31788EtOA00;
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
