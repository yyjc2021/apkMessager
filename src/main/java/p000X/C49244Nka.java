package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.plugins.core.hotlike.threadsettingsrow.ThreadSettingsEmojiRow;
import com.facebook.messaging.customthreads.plugins.core.nicknames.threadsettingsrow.ThreadSettingsNicknamesRow;
import com.facebook.messaging.customthreads.plugins.core.theme.threadsettingsrow.ThreadSettingsChangeThemeRow;
import com.facebook.messaging.magicwords.plugins.production.threadsettings.ThreadSettingsMagicWordsRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Nka, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49244Nka implements HQT {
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
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public String[] A0Q;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f A[Catch: Exception -> 0x0044, all -> 0x004a, TryCatch #1 {Exception -> 0x0044, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0033, B:16:0x0041, B:15:0x003f, B:10:0x0021), top: B:28:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0M == null) {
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
                        this.A0M = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x0046, all -> 0x004c, TryCatch #0 {Exception -> 0x0046, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x0039, B:17:0x0043, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0N == null) {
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
                        this.A0N = obj;
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d A[Catch: Exception -> 0x0042, all -> 0x0048, TryCatch #1 {Exception -> 0x0042, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0033, B:16:0x003f, B:15:0x003d, B:10:0x0021), top: B:28:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0O == null) {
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0048, B:21:0x0054, B:20:0x0052, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:33:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0P == null) {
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

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0Q;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
            int i3 = A1N;
            if (A00()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A01()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A03()) {
                i5 = i4 + 1;
            }
            this.A00 = i5;
            i2 = i5;
        }
        String[] strArr2 = new String[i2];
        int i6 = 0;
        if (A02()) {
            strArr2[0] = "change_theme_row";
            i6 = 1;
        }
        if (A00()) {
            strArr2[i6] = "change_emoji_row";
            i6++;
        }
        if (A01()) {
            strArr2[i6] = "nicknames_row";
            i6++;
        }
        if (A03()) {
            strArr2[i6] = "magic_words_row";
        }
        this.A0Q = strArr2;
        return strArr2;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        long j;
        long j2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        C35533Gtw c35533GtwA00 = null;
        try {
            try {
                try {
                    if (str.equals("change_theme_row") && A02()) {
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
                        } else if (str.equals("nicknames_row") && A01()) {
                            AbstractC44811L6q.A1A(c1ye, strA0Y, atomicIntegerA15);
                            try {
                                try {
                                    c35533GtwA00 = this.A0J.A00();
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
                        } else if (str.equals("magic_words_row") && A03()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.magicwords.production.threadsettings.ThreadSettingsMagicWordsRow", strA0Y);
                            try {
                                try {
                                    c35533GtwA00 = this.A0L.A00(this.A01, this.A06);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                    }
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
                        C0CT.A00(j2, 820237276);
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
