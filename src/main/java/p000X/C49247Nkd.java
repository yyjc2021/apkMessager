package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.threadsettings.activitychatreset.ThreadSettingsAiGroupActivityChatResetRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.shareactivityrow.ThreadSettingsAiGroupActivityShareRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.threadlevelcustomizingenabled.ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow;
import com.facebook.messaging.search.messages.plugins.core.threadsettingsrow.ThreadSettingsSearchInConversationRow;
import com.facebook.messaging.sharedcontent.plugins.core.threadsettingsrow.ThreadSettingsSharedContentRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nkd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49247Nkd implements HQT {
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
    public ThreadSettingsAiGroupActivityChatResetRow A0I;
    public ThreadSettingsAiGroupActivityShareRow A0J;
    public ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public String[] A0Q;

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[Catch: Exception -> 0x006f, all -> 0x0075, TryCatch #0 {Exception -> 0x006f, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0033, B:20:0x0040, B:22:0x004f, B:23:0x006c, B:18:0x003c, B:19:0x003d, B:10:0x0021), top: B:35:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.activitychatreset.ThreadSettingsAiGroupActivityChatResetRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadSummary threadSummary = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(fbUserSession, 1);
                        if (threadSummary == null || threadSummary.A1V == null) {
                            obj = C1Y5.A03;
                            this.A0L = obj;
                        } else {
                            C272118f.A01(67762);
                            if (C18N.A1X(C1CO.A03(), 72342406204629757L)) {
                                Context context = this.A01;
                                C24750yX.A0G(context, 1);
                                ThreadSettingsAiGroupActivityChatResetRow threadSettingsAiGroupActivityChatResetRow = new ThreadSettingsAiGroupActivityChatResetRow();
                                threadSettingsAiGroupActivityChatResetRow.A00 = context;
                                threadSettingsAiGroupActivityChatResetRow.A03 = threadSummary;
                                threadSettingsAiGroupActivityChatResetRow.A01 = fbUserSession;
                                threadSettingsAiGroupActivityChatResetRow.A02 = ECF.A0a();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0I = threadSettingsAiGroupActivityChatResetRow;
                                obj = C1Y5.A02;
                            }
                            this.A0L = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b A[Catch: Exception -> 0x0070, all -> 0x0076, TryCatch #0 {Exception -> 0x0070, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:15:0x003d, B:18:0x0044, B:20:0x0053, B:22:0x0064, B:26:0x006d, B:24:0x006a, B:25:0x006b, B:10:0x0021), top: B:38:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.shareactivityrow.ThreadSettingsAiGroupActivityShareRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        AbstractC93754aD.A1K(capabilities, this.A03);
                        if (!capabilities.A00(270) || threadSummary == null || threadSummary.A1V == null) {
                            obj = C1Y5.A03;
                            this.A0M = obj;
                        } else {
                            C272118f.A01(67762);
                            if (C18N.A1X(C1CO.A03(), 72342406204367610L)) {
                                Context context = this.A01;
                                C24750yX.A0G(context, 1);
                                ThreadSettingsAiGroupActivityShareRow threadSettingsAiGroupActivityShareRow = new ThreadSettingsAiGroupActivityShareRow();
                                threadSettingsAiGroupActivityShareRow.A00 = context;
                                threadSettingsAiGroupActivityShareRow.A01 = threadSummary;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0J = threadSettingsAiGroupActivityShareRow;
                                obj = C1Y5.A02;
                            }
                            this.A0M = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0M != C1Y5.A03;
    }

    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.notify.mutexapp.threadsettingsrow.threadlevelcustomizingenabled.ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mutexapp.NotifyMutexappKillSwitch")) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) && AbstractC47220MeT.A00(this.A0E)) {
                        this.A0K = AbstractC26468Ce3.A00(this.A01, this.A02, this.A03, this.A05, this.A06, this.A0B, this.A0D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0N = obj;
                } catch (Exception e) {
                    this.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x003b, all -> 0x0041, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0036, B:17:0x0038, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0o = AbstractC44810L6p.A0o(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0o)) == null) ? AbstractC48590NBg.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSearchInConversationRow.A01(this.A03, this.A05, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
                        this.A0O = obj;
                    }
                } catch (Exception e) {
                    this.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0039, all -> 0x003f, TryCatch #0 {Exception -> 0x0039, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0034, B:17:0x0036, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0b = AbstractC44811L6q.A0b(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0b)) == null) ? AbstractC48591NBh.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSharedContentRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0Q;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A04() ? 1 : 0);
            int i3 = A1N;
            if (A03()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A02()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A01()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A00()) {
                i6 = i5 + 1;
            }
            this.A00 = i6;
            i2 = i6;
        }
        String[] strArr2 = new String[i2];
        boolean zA1U = AbstractC44813L6s.A1U(strArr2, A04() ? 1 : 0);
        boolean zA03 = A03();
        int iA01 = AbstractC44812L6r.A01(strArr2, A02() ? 1 : 0, AbstractC44812L6r.A05(strArr2, zA03 ? 1 : 0, zA1U ? 1 : 0));
        if (A01()) {
            strArr2[iA01] = "ai_group_activity_share_row";
            iA01++;
        }
        if (A00()) {
            strArr2[iA01] = "ai_group_activity_chat_reset_row";
        }
        this.A0Q = strArr2;
        return strArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0130, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r1) != false) goto L53;
     */
    @Override // p000X.HQT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HO0 BBK(String str) {
        C35533Gtw c35533GtwA00;
        long j;
        Throwable th;
        long j2;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            if (!AbstractC44810L6p.A1W(str) || !A04()) {
                try {
                    try {
                        if (AbstractC44810L6p.A1Z(str) && A03()) {
                            AbstractC44811L6q.A1G(c1ye, strA0Y, atomicIntegerA15);
                            c35533GtwA00 = ThreadSettingsSearchInConversationRow.A00(this.A01, this.A06);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        } else if (AbstractC44810L6p.A1X(str) && A02()) {
                            AbstractC44811L6q.A1I(c1ye, strA0Y, atomicIntegerA15);
                            c35533GtwA00 = this.A0K.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        } else if (str.equals("ai_group_activity_share_row") && A01()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.shareactivityrow.ThreadSettingsAiGroupActivityShareRow", strA0Y);
                            ThreadSettingsAiGroupActivityShareRow threadSettingsAiGroupActivityShareRow = this.A0J;
                            GCM gcm = new GCM(EnumC34141dR.A3C, null);
                            GS9 gs9A00 = GS9.A00();
                            GS9.A01(threadSettingsAiGroupActivityShareRow.A00, gs9A00, 2132034468);
                            GS9 gs9A04 = gs9A00.A04(FND.A0I);
                            gs9A04.A00 = -360396883L;
                            gs9A04.A04 = gcm;
                            gs9A04.A05 = new GL2(null, null, EnumC34131dQ.A6l, null, null);
                            c35533GtwA00 = C35533Gtw.A00(ViewOnClickListenerC48811NbO.A00, gs9A04);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        } else {
                            if (!str.equals("ai_group_activity_chat_reset_row") || !A00()) {
                                return null;
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.activitychatreset.ThreadSettingsAiGroupActivityChatResetRow", strA0Y);
                            ThreadSettingsAiGroupActivityChatResetRow threadSettingsAiGroupActivityChatResetRow = this.A0I;
                            GCM gcm2 = new GCM(EnumC34141dR.A3h, null);
                            GS9 gs9A002 = GS9.A00();
                            Context context = threadSettingsAiGroupActivityChatResetRow.A00;
                            GS9.A01(context, gs9A002, 2132034283);
                            GS9 gs9A042 = gs9A002.A04(FND.A0O);
                            gs9A042.A00 = 455391068L;
                            gs9A042.A0D = context.getString(2132034282);
                            gs9A042.A04 = gcm2;
                            gs9A042.A05 = new GL2(null, null, EnumC34131dQ.A7m, null, null);
                            c35533GtwA00 = C35533Gtw.A00(ViewOnClickListenerC48818NbV.A00(threadSettingsAiGroupActivityChatResetRow, 66), gs9A042);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                        return c35533GtwA00;
                    } finally {
                        th = th;
                        if (!zA0F) {
                        }
                        C0CT.A00(j2, 820237276);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            AbstractC44811L6q.A17(c1ye, strA0Y, atomicIntegerA15);
            try {
                try {
                    Context context2 = this.A01;
                    User user = this.A0D;
                    c35533GtwA00 = ThreadSettingsSharedContentRow.A00(context2, this.A03, this.A06, this.A0B, user);
                    j = c1ye.A00;
                } catch (Exception e2) {
                    throw e2;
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
            C0CT.A00(j, 820237276);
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
        C18N.A19();
        return ECI.A0g(this.A07);
    }
}
