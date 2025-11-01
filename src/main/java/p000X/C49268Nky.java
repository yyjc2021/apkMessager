package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.unpausechatthreadsettingrow.UnpauseChatThreadSettingRowImplementation;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsrow.ThreadSettingsLeaveGroupRow;
import com.facebook.messaging.marketplace.plugins.block.threadsettingsrow.MarketplaceThreadSettingsBlockUserRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.readreceipt.ThreadSettingsReadReceiptRow;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.threadlevelcustomizingdisabled.ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.threadsettingsrow.ThreadSettingsFeedbackAndReportingRow;
import com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.threadsettingsrow.IgnoreMessagesThreadSettingsRow;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsrow.blockgroupmember.ThreadSettingsGroupBlockMemberRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Nky, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49268Nky implements HQT {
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
    public ThreadSettingsFeedbackAndReportingRow A0N;
    public IgnoreMessagesThreadSettingsRow A0O;
    public ThreadSettingsGroupBlockMemberRow A0P;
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
    public String[] A0b;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003a, B:17:0x0046, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0Q == null) {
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042 A[Catch: Exception -> 0x0047, all -> 0x004d, TryCatch #0 {Exception -> 0x0047, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:12:0x002a, B:14:0x0036, B:16:0x0044, B:15:0x0042, B:10:0x0024), top: B:28:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0R == null) {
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055 A[Catch: Exception -> 0x0075, all -> 0x007b, TryCatch #1 {Exception -> 0x0075, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:22:0x0058, B:24:0x005c, B:26:0x0060, B:28:0x0068, B:30:0x0070, B:31:0x0072, B:21:0x0055, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:43:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        EnumC28011By enumC28011By;
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(13);
            c1ye.A02("messaging.communitymessaging.threadsettingsrow.reportchattoadmin.ThreadSettingsReportThreadToAdminRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33576Fru.A00 != i || (bool = AbstractC33576Fru.A01) == null) ? AbstractC33576Fru.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        Capabilities capabilities = this.A0E;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93764aE.A0j(0, context, capabilities, fbUserSession);
                        Object obj = (AbstractC158037b7.A00(fbUserSession, threadSummary, C0RG.A01, EnumC113315Th.A0M.serverEntryPoint) || threadSummary == null || (enumC28011By = threadSummary.A0c) == null || enumC28011By != EnumC28011By.A0E || threadSummary.A06 <= 0 || !capabilities.A00(88)) ? C1Y5.A03 : C1Y5.A02;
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055 A[Catch: Exception -> 0x0075, all -> 0x007b, TryCatch #1 {Exception -> 0x0075, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:22:0x0058, B:24:0x005c, B:26:0x0060, B:28:0x0068, B:30:0x0070, B:31:0x0072, B:21:0x0055, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:43:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        EnumC28011By enumC28011By;
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(13);
            c1ye.A02("messaging.communitymessaging.threadsettingsrow.streamlinedreportrow.ThreadSettingsStreamlinedReportRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33576Fru.A00 != i || (bool = AbstractC33576Fru.A01) == null) ? AbstractC33576Fru.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        Capabilities capabilities = this.A0E;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93764aE.A0j(0, context, capabilities, fbUserSession);
                        Object obj = (!AbstractC158037b7.A00(fbUserSession, threadSummary, C0RG.A01, EnumC113315Th.A0M.serverEntryPoint) || threadSummary == null || (enumC28011By = threadSummary.A0c) == null || enumC28011By != EnumC28011By.A0E || threadSummary.A06 <= 0 || !capabilities.A00(88)) ? C1Y5.A03 : C1Y5.A02;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x0047, all -> 0x004d, TryCatch #0 {Exception -> 0x0047, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003c, B:17:0x0044, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Object obj;
        Boolean boolBZU;
        if (this.A0U == null) {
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

    private boolean A05() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0V == null) {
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
                    this.A0V = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x003b, all -> 0x0041, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0036, B:17:0x0038, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Boolean boolBZU;
        if (this.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0n = AbstractC44810L6p.A0n(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0n)) == null) ? AbstractC44813L6s.A1G(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsReadReceiptRow.A01(this.A01, this.A03, this.A06, this.A0D) ? C1Y5.A02 : C1Y5.A03;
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

    private boolean A07() {
        Object obj;
        Boolean boolBZU;
        if (this.A0X == null) {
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0045, all -> 0x004b, TryCatch #1 {Exception -> 0x0045, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x003a, B:17:0x0042, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        Object obj;
        Boolean boolBZU;
        if (this.A0Y == null) {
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003a, B:17:0x004a, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        Object obj;
        Boolean boolBZU;
        if (this.A0Z == null) {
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
                            this.A0O = AbstractC33443Fpi.A00(this.A01, this.A02, fbUserSession, this.A05, threadSummary, this.A0A);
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[Catch: Exception -> 0x003f, all -> 0x0045, TryCatch #0 {Exception -> 0x003f, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:12:0x0024, B:14:0x002e, B:16:0x003c, B:15:0x003a, B:10:0x001e), top: B:28:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        Object obj;
        Boolean boolBZU;
        if (this.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0d = AbstractC44811L6q.A0d(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0d)) == null) ? GHM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        if (AbstractC47239Mem.A00(this.A06, this.A0E)) {
                            this.A0P = new ThreadSettingsGroupBlockMemberRow(this.A01);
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

    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0b;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A06() ? 1 : 0);
            int i3 = A1N;
            if (A07()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A0A()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A05()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A09()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A08()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A02()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A03()) {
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
            if (A04()) {
                i12 = i11 + 1;
            }
            this.A00 = i12;
            i2 = i12;
        }
        String[] strArr2 = new String[i2];
        boolean zA1T = AbstractC44813L6s.A1T(strArr2, A06() ? 1 : 0);
        boolean zA07 = A07();
        int iA01 = AbstractC44812L6r.A01(strArr2, zA07 ? 1 : 0, zA1T ? 1 : 0);
        if (A0A()) {
            strArr2[iA01] = "group_block_member_row";
            iA01++;
        }
        if (A05()) {
            strArr2[iA01] = "marketplace_block_user_row";
            iA01++;
        }
        if (A09()) {
            strArr2[iA01] = "ignore_messages";
            iA01++;
        }
        int iA03 = AbstractC44812L6r.A03(strArr2, A08() ? 1 : 0, iA01);
        if (A02()) {
            strArr2[iA03] = "report_chat_to_admin";
            iA03++;
        }
        if (A03()) {
            strArr2[iA03] = "community_messaging_streamlined_report";
            iA03++;
        }
        if (A00()) {
            strArr2[iA03] = "pause_chat";
            iA03++;
        }
        if (A01()) {
            strArr2[iA03] = "resume_chat";
            iA03++;
        }
        if (A04()) {
            strArr2[iA03] = "leave_group_row";
        }
        this.A0b = strArr2;
        return strArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d7, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r3) != false) goto L94;
     */
    @Override // p000X.HQT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HO0 BBK(String str) {
        C35533Gtw c35533GtwA00;
        long j;
        long j2;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            if (str.equals("read_receipt_row") && A06()) {
                AbstractC44811L6q.A1K(c1ye, strA0Y, atomicIntegerA15);
                try {
                    try {
                        c35533GtwA00 = ThreadSettingsReadReceiptRow.A00(this.A01, this.A03, this.A06, this.A0D);
                        j = c1ye.A00;
                    } catch (Exception e) {
                        throw e;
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
            } else {
                try {
                    try {
                        if (AbstractC44810L6p.A1X(str) && A07()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.notify.mutexapp.threadsettingsrow.threadlevelcustomizingdisabled.ThreadSettingsThreadLevelCustomizingDisabledNotificationsRow", strA0Y);
                            c35533GtwA00 = this.A0M.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else {
                            try {
                                try {
                                    if (str.equals("marketplace_block_user_row") && A05()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.marketplace.block.threadsettingsrow.MarketplaceThreadSettingsBlockUserRow", strA0Y);
                                        MarketplaceThreadSettingsBlockUserRow marketplaceThreadSettingsBlockUserRow = this.A0L;
                                        ThreadSummary threadSummary = this.A06;
                                        c35533GtwA00 = marketplaceThreadSettingsBlockUserRow.A00(this.A01, this.A02, this.A03, threadSummary);
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } else if (str.equals("ignore_messages") && A09()) {
                                        AbstractC44811L6q.A15(c1ye, strA0Y, atomicIntegerA15);
                                        c35533GtwA00 = this.A0O.A01();
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } else {
                                        if (str.equals("report_chat_to_admin") && A02()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.threadsettingsrow.reportchattoadmin.ThreadSettingsReportThreadToAdminRow", strA0Y);
                                            try {
                                                try {
                                                    Context context = this.A01;
                                                    ThreadSummary threadSummary2 = this.A06;
                                                    FbUserSession fbUserSession = this.A03;
                                                    AbstractC93754aD.A1K(context, fbUserSession);
                                                    if (threadSummary2 == null) {
                                                        throw C18N.A0j();
                                                    }
                                                    GS9 gs9A00 = GS9.A00();
                                                    GS9.A01(context, gs9A00, 2132031627);
                                                    GS9 gs9A04 = gs9A00.A04(FND.A2D);
                                                    gs9A04.A00 = -1614257295L;
                                                    GS9.A02(EnumC34141dR.A0n, null, gs9A04);
                                                    gs9A04.A05 = new GL2(null, null, EnumC34131dQ.A1h, null, null);
                                                    c35533GtwA00 = C35533Gtw.A00(new GaD(4, context, fbUserSession, threadSummary2), gs9A04);
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                    }
                                                } catch (Exception e2) {
                                                    throw e2;
                                                }
                                            } finally {
                                                th = th;
                                                if (!zA0F) {
                                                }
                                                C0CT.A00(j2, 820237276);
                                                throw th;
                                            }
                                        } else if (str.equals("community_messaging_streamlined_report") && A03()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.threadsettingsrow.streamlinedreportrow.ThreadSettingsStreamlinedReportRow", strA0Y);
                                            Context context2 = this.A01;
                                            ThreadSummary threadSummary3 = this.A06;
                                            ThreadKey threadKey = this.A05;
                                            C0X0 c0x0 = this.A02;
                                            FbUserSession fbUserSession2 = this.A03;
                                            C18Q.A0J(0, context2, threadKey, c0x0, fbUserSession2);
                                            GS9 gs9A002 = GS9.A00();
                                            GS9.A01(context2, gs9A002, 2132034364);
                                            GS9 gs9A042 = gs9A002.A04(FND.A13);
                                            gs9A042.A00 = 1L;
                                            gs9A042.A0D = context2.getString(2132034361);
                                            GS9.A02(EnumC34141dR.A0n, null, gs9A042);
                                            gs9A042.A05 = new GL2(null, null, EnumC34131dQ.A1h, null, null);
                                            c35533GtwA00 = C35533Gtw.A00(new ViewOnClickListenerC34486GaJ(1, context2, c0x0, fbUserSession2, threadKey, threadSummary3), gs9A042);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else if (str.equals("pause_chat") && A00()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation", strA0Y);
                                            c35533GtwA00 = this.A0I.A00();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else {
                                            if (!str.equals("resume_chat") || !A01()) {
                                                return null;
                                            }
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.pausechat.unpausechatthreadsettingrow.UnpauseChatThreadSettingRowImplementation", strA0Y);
                                            c35533GtwA00 = this.A0J.A00();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        }
                                        C0CT.A00(j, 820237276);
                                    }
                                    return c35533GtwA00;
                                } catch (Throwable th2) {
                                    th = th2;
                                    j2 = c1ye.A00;
                                    if (!Systrace.A0F(j2)) {
                                        throw th;
                                    }
                                }
                            } catch (Exception e3) {
                                throw e3;
                            }
                        }
                        return c35533GtwA00;
                    } catch (Exception e4) {
                        throw e4;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j2 = c1ye.A00;
                    if (!Systrace.A0F(j2)) {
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
                        c31788EtOA01 = this.A0P.A00();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (AbstractC44810L6p.A1Y(str) && A08()) {
                        AbstractC44811L6q.A1H(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA01 = this.A0N.A01();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("leave_group_row") || !A04()) {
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
