package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.plugins.core.hotlike.threadsettingsrow.ThreadSettingsEmojiRow;
import com.facebook.messaging.customthreads.plugins.core.nicknames.threadsettingsrow.ThreadSettingsNicknamesRow;
import com.facebook.messaging.customthreads.plugins.core.theme.threadsettingsrow.ThreadSettingsChangeThemeRow;
import com.facebook.messaging.magicwords.plugins.production.threadsettings.ThreadSettingsMagicWordsRow;
import com.facebook.messaging.messengerkids.plugins.core.threadsettingsrow.ParentalControlsRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.pinnedmessages.plugins.production.threadsettings.ThreadSettingsPinnedMessagesRow;
import com.facebook.messaging.sharedcontent.plugins.core.threadsettingsrow.ThreadSettingsSharedContentRow;
import com.facebook.messaging.threadsubscriptions.plugin.plugins.threadsettings.follow.ThreadSettingsFollowingRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nkn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49257Nkn implements HQT {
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
    public ThreadSettingsEmojiRow A0I;
    public ThreadSettingsNicknamesRow A0J;
    public ThreadSettingsChangeThemeRow A0K;
    public ThreadSettingsMagicWordsRow A0L;
    public ParentalControlsRow A0M;
    public ThreadSettingsFollowingRow A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public String[] A0W;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f A[Catch: Exception -> 0x0044, all -> 0x004a, TryCatch #1 {Exception -> 0x0044, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0033, B:16:0x0041, B:15:0x003f, B:10:0x0021), top: B:28:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.customthreads.core.hotlike.threadsettingsrow.ThreadSettingsEmojiRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.customthreads.plugins.core.CustomthreadsCoreKillSwitch")) == null) ? AbstractC44813L6s.A1E(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC47188Mdw.A00(fbUserSession, this.A05, this.A0E)) {
                            this.A0I = new ThreadSettingsEmojiRow(fbUserSession, this.A01);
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x0046, all -> 0x004c, TryCatch #0 {Exception -> 0x0046, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x0039, B:17:0x0043, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.customthreads.core.nicknames.threadsettingsrow.ThreadSettingsNicknamesRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.customthreads.plugins.core.CustomthreadsCoreKillSwitch")) == null) ? AbstractC44813L6s.A1E(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        if (AbstractC47190Mdy.A00(fbUserSession, this.A05, threadSummary, capabilities)) {
                            this.A0J = AbstractC33061FjI.A00(this.A01, fbUserSession, threadSummary);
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d A[Catch: Exception -> 0x0042, all -> 0x0048, TryCatch #1 {Exception -> 0x0042, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0033, B:16:0x003f, B:15:0x003d, B:10:0x0021), top: B:28:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.customthreads.core.theme.threadsettingsrow.ThreadSettingsChangeThemeRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.customthreads.plugins.core.CustomthreadsCoreKillSwitch")) == null) ? AbstractC44813L6s.A1E(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC47191Mdz.A00(fbUserSession, this.A05, this.A0E)) {
                            this.A0K = new ThreadSettingsChangeThemeRow(fbUserSession);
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0048, B:21:0x0054, B:20:0x0052, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:33:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(20);
            c1ye.A02("messaging.magicwords.production.threadsettings.ThreadSettingsMagicWordsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47573Mkd.A00 != i || (bool = AbstractC47573Mkd.A01) == null) ? AbstractC47573Mkd.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC33142Fkf.A00(fbUserSession, this.A05, this.A06, this.A0E)) {
                            this.A0L = new ThreadSettingsMagicWordsRow(fbUserSession);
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

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b A[Catch: Exception -> 0x0070, all -> 0x0076, TryCatch #0 {Exception -> 0x0070, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0046, B:21:0x004e, B:23:0x0066, B:25:0x006d, B:24:0x006b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:37:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(86);
            c1ye.A02("messaging.messengerkids.core.threadsettingsrow.ParentalControlsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47578Mki.A00 != i || (bool = AbstractC47578Mki.A01) == null) ? AbstractC47578Mki.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Capabilities capabilities = this.A0E;
                        User user = this.A0D;
                        long j = ParentalControlsRow.A02;
                        C24750yX.A0G(capabilities, 0);
                        if (user == null || !capabilities.A00(13)) {
                            obj = C1Y5.A03;
                        } else {
                            FbUserSession fbUserSession = this.A03;
                            C24750yX.A0G(fbUserSession, 1);
                            ParentalControlsRow parentalControlsRow = new ParentalControlsRow();
                            parentalControlsRow.A00 = fbUserSession;
                            parentalControlsRow.A01 = C273318u.A00(82249);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0M = parentalControlsRow;
                            obj = C1Y5.A02;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: Exception -> 0x003f, all -> 0x0045, TryCatch #0 {Exception -> 0x003f, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:14:0x002e, B:16:0x003a, B:17:0x003c, B:13:0x002b, B:10:0x0024), top: B:29:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(6);
            c1ye.A02("messaging.pinnedmessages.production.threadsettings.ThreadSettingsPinnedMessagesRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1M(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsPinnedMessagesRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0039, all -> 0x003f, TryCatch #0 {Exception -> 0x0039, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0034, B:17:0x0036, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0b = AbstractC44811L6q.A0b(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0b)) == null) ? AbstractC48591NBh.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSharedContentRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.threadsubscriptions.plugin.threadsettings.follow.ThreadSettingsFollowingRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadsubscriptions.plugin.plugins.threadsettings.ThreadSettingsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47585Mkp.A00 != i || (bool = AbstractC47585Mkp.A01) == null) ? AbstractC47585Mkp.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = this.A06;
                        long j = ThreadSettingsFollowingRow.A03;
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A01;
                        C24750yX.A0H(fbUserSession, 1, context);
                        ThreadSettingsFollowingRow threadSettingsFollowingRow = new ThreadSettingsFollowingRow();
                        threadSettingsFollowingRow.A01 = fbUserSession;
                        threadSettingsFollowingRow.A00 = context;
                        threadSettingsFollowingRow.A02 = threadSummary;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0N = threadSettingsFollowingRow;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0W;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A06() ? 1 : 0);
            int i3 = A1N;
            if (A05()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A04()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A02()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A00()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A01()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A03()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A07()) {
                i9 = i8 + 1;
            }
            this.A00 = i9;
            i2 = i9;
        }
        String[] strArr2 = new String[i2];
        boolean zA1U = AbstractC44813L6s.A1U(strArr2, A06() ? 1 : 0);
        boolean z = zA1U;
        if (A05()) {
            ?? r1 = (zA1U ? 1 : 0) + 1;
            strArr2[zA1U ? 1 : 0] = "pinned_messages_row";
            z = r1;
        }
        boolean z2 = z;
        if (A04()) {
            ?? r12 = (z ? 1 : 0) + 1;
            strArr2[z ? 1 : 0] = "parental_control_row";
            z2 = r12;
        }
        boolean z3 = z2;
        if (A02()) {
            ?? r13 = (z2 ? 1 : 0) + 1;
            strArr2[z2 ? 1 : 0] = "change_theme_row";
            z3 = r13;
        }
        boolean z4 = z3;
        if (A00()) {
            ?? r14 = (z3 ? 1 : 0) + 1;
            strArr2[z3 ? 1 : 0] = "change_emoji_row";
            z4 = r14;
        }
        boolean z5 = z4;
        if (A01()) {
            ?? r15 = (z4 ? 1 : 0) + 1;
            strArr2[z4 ? 1 : 0] = "nicknames_row";
            z5 = r15;
        }
        ?? r3 = z5;
        if (A03()) {
            int i10 = (z5 ? 1 : 0) + 1;
            strArr2[z5 ? 1 : 0] = "magic_words_row";
            r3 = i10;
        }
        if (A07()) {
            strArr2[r3] = "following";
        }
        this.A0W = strArr2;
        return strArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0154, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r2) != false) goto L84;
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
            try {
                try {
                    if (AbstractC44810L6p.A1W(str) && A06()) {
                        AbstractC44811L6q.A17(c1ye, strA0Y, atomicIntegerA15);
                        Context context = this.A01;
                        User user = this.A0D;
                        c35533GtwA00 = ThreadSettingsSharedContentRow.A00(context, this.A03, this.A06, this.A0B, user);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else {
                        try {
                            try {
                                if (str.equals("pinned_messages_row") && A05()) {
                                    AbstractC44811L6q.A1E(c1ye, strA0Y, atomicIntegerA15);
                                    c35533GtwA00 = ThreadSettingsPinnedMessagesRow.A00(this.A01, this.A06, this.A0B);
                                    j2 = c1ye.A00;
                                } else if (str.equals("parental_control_row") && A04()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.messengerkids.core.threadsettingsrow.ParentalControlsRow", strA0Y);
                                    c35533GtwA00 = this.A0M.A00(this.A01, this.A0D);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else if (str.equals("change_theme_row") && A02()) {
                                    AbstractC44811L6q.A1B(c1ye, strA0Y, atomicIntegerA15);
                                    c35533GtwA00 = this.A0K.A01(this.A01, this.A06, this.A09, this.A0C, this.A0G);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else {
                                    if (str.equals("change_emoji_row") && A00()) {
                                        AbstractC44811L6q.A1C(c1ye, strA0Y, atomicIntegerA15);
                                        c35533GtwA00 = this.A0I.A00(this.A01, this.A03, this.A06, this.A09, this.A0C);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                        }
                                    } else {
                                        try {
                                            try {
                                                if (str.equals("nicknames_row") && A01()) {
                                                    AbstractC44811L6q.A1A(c1ye, strA0Y, atomicIntegerA15);
                                                    c35533GtwA00 = this.A0J.A00();
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                    }
                                                } else if (str.equals("magic_words_row") && A03()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.magicwords.production.threadsettings.ThreadSettingsMagicWordsRow", strA0Y);
                                                    c35533GtwA00 = this.A0L.A00(this.A01, this.A06);
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                    }
                                                } else if (str.equals("following") && A07()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.threadsubscriptions.plugin.threadsettings.follow.ThreadSettingsFollowingRow", strA0Y);
                                                    c35533GtwA00 = this.A0N.A00();
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                    }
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
                                    }
                                    C0CT.A00(j2, 820237276);
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } finally {
                            th = th;
                            if (!zA0F) {
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    }
                    return c35533GtwA00;
                } catch (Exception e3) {
                    throw e3;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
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
        C18N.A19();
        return ECI.A0g(this.A07);
    }
}
