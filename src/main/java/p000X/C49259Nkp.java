package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aiupdates.ThreadSettingsAIUpdatesRow;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.threadsettingsbumprow.ThreadSettingsBumpRow;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.threadsettingsunbumprow.ThreadSettingsUnbumpRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.threadlevelcustomizingenabled.ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow;
import com.facebook.messaging.pinnedmessages.plugins.production.threadsettings.ThreadSettingsPinnedMessagesRow;
import com.facebook.messaging.publicchats.plugins.threaddetails.bestpractices.bestpracticessettingsrow.BestPracticesSettingsRow;
import com.facebook.messaging.publicchats.plugins.threaddetails.showchannelinpersonalinboxthreadsettingsrow.ShowChannelInPersonalInboxThreadSettingsRowImplementation;
import com.facebook.messaging.search.messages.plugins.core.threadsettingsrow.ThreadSettingsSearchInConversationRow;
import com.facebook.messaging.sharedcontent.plugins.core.threadsettingsrow.ThreadSettingsSharedContentRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nkp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49259Nkp implements HQT {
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
    public ThreadSettingsAIUpdatesRow A0I;
    public ThreadSettingsBumpRow A0J;
    public ThreadSettingsUnbumpRow A0K;
    public ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow A0L;
    public BestPracticesSettingsRow A0M;
    public ShowChannelInPersonalInboxThreadSettingsRowImplementation A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public String[] A0X;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f A[Catch: Exception -> 0x0044, all -> 0x004a, TryCatch #1 {Exception -> 0x0044, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0035, B:16:0x0041, B:15:0x003f, B:10:0x0021), top: B:28:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0O == null) {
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
                            this.A0I = new ThreadSettingsAIUpdatesRow(context);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x004c, B:22:0x0054, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:34:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = C18M.A00(25);
            c1ye.A02("messaging.communitymessaging.bumpedthreads.threadsettingsbumprow.ThreadSettingsBumpRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C2UY.A00 != i || (bool = C2UY.A01) == null) ? C2UY.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        ThreadSummary threadSummary = this.A06;
                        if (ThreadSettingsBumpRow.A00(context, fbUserSession, threadSummary, this.A0E)) {
                            this.A0J = Fiq.A00(context, fbUserSession, threadSummary);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x004c, B:22:0x0054, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:34:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = C18M.A00(25);
            c1ye.A02("messaging.communitymessaging.bumpedthreads.threadsettingsunbumprow.ThreadSettingsUnbumpRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C2UY.A00 != i || (bool = C2UY.A01) == null) ? C2UY.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        ThreadSummary threadSummary = this.A06;
                        if (ThreadSettingsUnbumpRow.A00(context, fbUserSession, threadSummary, this.A0E)) {
                            this.A0K = Fir.A00(context, fbUserSession, threadSummary);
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

    private boolean A03() {
        Object obj;
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.notify.mutexapp.threadsettingsrow.threadlevelcustomizingenabled.ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mutexapp.NotifyMutexappKillSwitch")) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) && AbstractC47220MeT.A00(this.A0E)) {
                        this.A0L = AbstractC26468Ce3.A00(this.A01, this.A02, this.A03, this.A05, this.A06, this.A0B, this.A0D);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0R = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x003f, all -> 0x0045, TryCatch #0 {Exception -> 0x003f, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003a, B:17:0x003c, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(6);
            c1ye.A02("messaging.pinnedmessages.production.threadsettings.ThreadSettingsPinnedMessagesRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1M(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsPinnedMessagesRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x0066 A[Catch: Exception -> 0x009e, all -> 0x00a4, TryCatch #0 {Exception -> 0x009e, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:12:0x002a, B:14:0x004c, B:20:0x0069, B:22:0x0078, B:23:0x009b, B:18:0x0065, B:19:0x0066, B:10:0x0024), top: B:35:0x0015, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Object obj;
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(3);
            c1ye.A02("messaging.publicchats.threaddetails.bestpractices.bestpracticessettingsrow.BestPracticesSettingsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33604FsM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        ThreadSummary threadSummary = this.A06;
                        Context context = this.A01;
                        AbstractC93754aD.A1K(fbUserSession, context);
                        C27801Bb c27801BbA0U = ECF.A0U(context, 99101);
                        if (((C113355Tl) AbstractC272018e.A05(100163)).A09(threadSummary)) {
                            c27801BbA0U.get();
                            C28051Cd c28051Cd = GJ2.A09;
                            if (!C18N.A1X(C1CO.A08(), 36319175468465230L)) {
                                C272118f.A01(68618);
                                if (!C18N.A1X(C1CO.A08(), 36318990788868964L)) {
                                    obj = C1Y5.A03;
                                }
                                this.A0T = obj;
                            }
                            InterfaceC30127E9n interfaceC30127E9n = this.A0B;
                            C24750yX.A0G(interfaceC30127E9n, 3);
                            BestPracticesSettingsRow bestPracticesSettingsRow = new BestPracticesSettingsRow();
                            bestPracticesSettingsRow.A01 = fbUserSession;
                            bestPracticesSettingsRow.A00 = context;
                            bestPracticesSettingsRow.A03 = interfaceC30127E9n;
                            bestPracticesSettingsRow.A02 = (C118315hS) C272118f.A01(68126);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0M = bestPracticesSettingsRow;
                            obj = C1Y5.A02;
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[Catch: Exception -> 0x00a6, all -> 0x00ac, TryCatch #0 {Exception -> 0x00a6, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:12:0x002a, B:15:0x003f, B:17:0x0043, B:19:0x0049, B:34:0x008e, B:35:0x00a3, B:21:0x0058, B:23:0x005e, B:28:0x006a, B:30:0x006e, B:32:0x0076, B:27:0x0067, B:10:0x0024), top: B:47:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Object obj;
        Capabilities capabilities;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(3);
            c1ye.A02("messaging.publicchats.threaddetails.showchannelinpersonalinboxthreadsettingsrow.ShowChannelInPersonalInboxThreadSettingsRowImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33604FsM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        ThreadSummary threadSummary = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(fbUserSession, 2);
                        if (!(C18P.A1P(98344) && threadSummary != null && (threadKey = threadSummary.A0i) != null && threadKey.A1J() && ((C113355Tl) AbstractC272018e.A05(100163)).A09(threadSummary)) && (C18P.A1P(98344) || !C2TH.A06(threadSummary) || threadSummary == null || (capabilities = threadSummary.A13) == null || !capabilities.A00(254) || !C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990788213597L))) {
                            obj = C1Y5.A03;
                        } else {
                            C24750yX.A0G(context, 1);
                            ShowChannelInPersonalInboxThreadSettingsRowImplementation showChannelInPersonalInboxThreadSettingsRowImplementation = new ShowChannelInPersonalInboxThreadSettingsRowImplementation();
                            showChannelInPersonalInboxThreadSettingsRowImplementation.A00 = context;
                            showChannelInPersonalInboxThreadSettingsRowImplementation.A02 = threadSummary;
                            showChannelInPersonalInboxThreadSettingsRowImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0N = showChannelInPersonalInboxThreadSettingsRowImplementation;
                            obj = C1Y5.A02;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x003b, all -> 0x0041, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0036, B:17:0x0038, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0o = AbstractC44810L6p.A0o(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0o)) == null) ? AbstractC48590NBg.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSearchInConversationRow.A01(this.A03, this.A05, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0039, all -> 0x003f, TryCatch #0 {Exception -> 0x0039, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0034, B:17:0x0036, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        Boolean boolBZU;
        if (this.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0b = AbstractC44811L6q.A0b(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0b)) == null) ? AbstractC48591NBh.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSharedContentRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0X;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A06() ? 1 : 0);
            int i3 = A1N;
            if (A01()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A02()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A08()) {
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
            if (A07()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A03()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A05()) {
                i10 = i9 + 1;
            }
            this.A00 = i10;
            i2 = i10;
        }
        String[] strArr2 = new String[i2];
        int i11 = 0;
        if (A06()) {
            strArr2[0] = "show_channel_in_personal_inbox_row";
            i11 = 1;
        }
        if (A01()) {
            strArr2[i11] = "bump_to_inbox_row";
            i11++;
        }
        if (A02()) {
            strArr2[i11] = "remove_from_inbox_row";
            i11++;
        }
        if (A08()) {
            strArr2[i11] = "shared_media";
            i11++;
        }
        int iA04 = AbstractC44812L6r.A04(strArr2, A00() ? 1 : 0, i11);
        if (A04()) {
            strArr2[iA04] = "pinned_messages_row";
            iA04++;
        }
        int iA01 = AbstractC44812L6r.A01(strArr2, A03() ? 1 : 0, AbstractC44812L6r.A05(strArr2, A07() ? 1 : 0, iA04));
        if (A05()) {
            strArr2[iA01] = "best_practices_row";
        }
        this.A0X = strArr2;
        return strArr2;
    }

    @Override // p000X.HQT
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
                    if (str.equals("show_channel_in_personal_inbox_row") && A06()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threaddetails.showchannelinpersonalinboxthreadsettingsrow.ShowChannelInPersonalInboxThreadSettingsRowImplementation", strA0Y);
                        ShowChannelInPersonalInboxThreadSettingsRowImplementation showChannelInPersonalInboxThreadSettingsRowImplementation = this.A0N;
                        ThreadSummary threadSummary = showChannelInPersonalInboxThreadSettingsRowImplementation.A02;
                        if (threadSummary == null) {
                            throw AnonymousClass001.A0O();
                        }
                        boolean zA1O = C18P.A1O();
                        if (zA1O) {
                            SJ0 sj0 = (SJ0) AbstractC29061Hl.A06(showChannelInPersonalInboxThreadSettingsRowImplementation.A01, 68617);
                            long jA0x = threadSummary.A0i.A0x();
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = sj0.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new LBQ(11, jA0x, sj0, mailboxFutureImplA04), false);
                        }
                        GS9 gs9A00 = GS9.A00();
                        GS9.A01(showChannelInPersonalInboxThreadSettingsRowImplementation.A00, gs9A00, zA1O ? 2132019162 : 2132030393);
                        GS9 gs9A04 = gs9A00.A04(FND.A2S);
                        GS9.A03(gs9A04, ShowChannelInPersonalInboxThreadSettingsRowImplementation.class);
                        GS9.A02(EnumC34141dR.A03, null, gs9A04);
                        gs9A04.A05 = new GL2(null, null, EnumC34131dQ.A03, null, null);
                        c35533GtwA00 = C35533Gtw.A00(new DFH(showChannelInPersonalInboxThreadSettingsRowImplementation, 92), gs9A04);
                        if (zA0F) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("bump_to_inbox_row") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.bumpedthreads.threadsettingsbumprow.ThreadSettingsBumpRow", strA0Y);
                        c35533GtwA00 = this.A0J.A01();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("remove_from_inbox_row") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.bumpedthreads.threadsettingsunbumprow.ThreadSettingsUnbumpRow", strA0Y);
                        c35533GtwA00 = this.A0K.A01();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (AbstractC44810L6p.A1W(str) && A08()) {
                        AbstractC44811L6q.A17(c1ye, strA0Y, atomicIntegerA15);
                        try {
                            try {
                                c35533GtwA00 = ThreadSettingsSharedContentRow.A00(this.A01, this.A03, this.A06, this.A0B, this.A0D);
                                j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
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
                    } else if (str.equals("pinned_messages_row") && A04()) {
                        AbstractC44811L6q.A1E(c1ye, strA0Y, atomicIntegerA15);
                        try {
                            try {
                                c35533GtwA00 = ThreadSettingsPinnedMessagesRow.A00(this.A01, this.A06, this.A0B);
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
                    } else if (AbstractC44810L6p.A1Z(str) && A07()) {
                        AbstractC44811L6q.A1G(c1ye, strA0Y, atomicIntegerA15);
                        c35533GtwA00 = ThreadSettingsSearchInConversationRow.A00(this.A01, this.A06);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (AbstractC44810L6p.A1X(str) && A03()) {
                        AbstractC44811L6q.A1I(c1ye, strA0Y, atomicIntegerA15);
                        c35533GtwA00 = this.A0L.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else {
                        if (!str.equals("best_practices_row") || !A05()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threaddetails.bestpractices.bestpracticessettingsrow.BestPracticesSettingsRow", strA0Y);
                        BestPracticesSettingsRow bestPracticesSettingsRow = this.A0M;
                        GS9 gs9A002 = GS9.A00();
                        GS9.A01(bestPracticesSettingsRow.A00, gs9A002, 2132034316);
                        GS9 gs9A042 = gs9A002.A04(FND.A0T);
                        gs9A042.A00 = 1980436597L;
                        gs9A042.A05 = new GL2(null, null, EnumC34131dQ.A65, null, null);
                        c35533GtwA00 = C35533Gtw.A00(new DFH(bestPracticesSettingsRow, 91), gs9A042);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    }
                    return c35533GtwA00;
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                }
            } catch (Exception e3) {
                throw e3;
            }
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
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Z = AbstractC44811L6q.A0Z(c1ye);
        try {
            if (!str.equals("ai_bot_updates_row") || !A00()) {
                return null;
            }
            AbstractC44811L6q.A19(c1ye, strA0Z, atomicIntegerA15);
            try {
                try {
                    return this.A0I.A00();
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
