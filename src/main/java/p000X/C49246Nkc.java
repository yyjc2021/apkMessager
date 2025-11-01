package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aiupdates.ThreadSettingsAIUpdatesRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.savemedia.ThreadSettingsSaveMediaRow;
import com.facebook.messaging.msys.advancedcrypto.plugins.viewpinnedmessages.threadsettings.ThreadSettingsPinnedMessagesRow;
import com.facebook.messaging.search.messages.plugins.core.threadsettingsrow.ThreadSettingsSearchInConversationRow;
import com.facebook.messaging.sharedcontent.plugins.core.threadsettingsrow.ThreadSettingsSharedContentRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Nkc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49246Nkc implements HQT {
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
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public String[] A0O;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f A[Catch: Exception -> 0x0044, all -> 0x004a, TryCatch #1 {Exception -> 0x0044, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0035, B:16:0x0041, B:15:0x003f, B:10:0x0021), top: B:28:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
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
                        this.A0J = obj;
                    }
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x003c, all -> 0x0042, TryCatch #1 {Exception -> 0x003c, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x0037, B:17:0x0039, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Boolean boolBZU;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.msys.advancedcrypto.threadsettingsrow.savemedia.ThreadSettingsSaveMediaRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.msys.advancedcrypto.plugins.MsysAdvancedcryptoKillSwitch")) == null) ? AbstractC44813L6s.A1G(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSaveMediaRow.A01(this.A01, this.A03, this.A06) ? C1Y5.A02 : C1Y5.A03;
                        this.A0K = obj;
                    }
                } catch (Exception e) {
                    this.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0K != C1Y5.A03;
    }

    private boolean A02() {
        Boolean boolBZU;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.msys.advancedcrypto.viewpinnedmessages.threadsettings.ThreadSettingsPinnedMessagesRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    this.A0L = (((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.msys.advancedcrypto.plugins.MsysAdvancedcryptoKillSwitch")) == null) ? AbstractC44813L6s.A1G(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) && ThreadSettingsPinnedMessagesRow.A01(this.A06, this.A0D)) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x003b, all -> 0x0041, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0036, B:17:0x0038, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Boolean boolBZU;
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0o = AbstractC44810L6p.A0o(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0o)) == null) ? AbstractC48590NBg.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSearchInConversationRow.A01(this.A03, this.A05, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0039, all -> 0x003f, TryCatch #0 {Exception -> 0x0039, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0034, B:17:0x0036, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0b = AbstractC44811L6q.A0b(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0b)) == null) ? AbstractC48591NBh.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSharedContentRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0O;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A04() ? 1 : 0);
            int i3 = A1N;
            if (A00()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A01()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A02()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A03()) {
                i6 = i5 + 1;
            }
            this.A00 = i6;
            i2 = i6;
        }
        String[] strArr2 = new String[i2];
        boolean zA1U = AbstractC44813L6s.A1U(strArr2, A04() ? 1 : 0);
        boolean zA00 = A00();
        int iA04 = AbstractC44812L6r.A04(strArr2, zA00 ? 1 : 0, zA1U ? 1 : 0);
        if (A01()) {
            strArr2[iA04] = "save_media_row";
            iA04++;
        }
        if (A02()) {
            strArr2[iA04] = "pinned_messages_advanced_crypto_row";
            iA04++;
        }
        if (A03()) {
            strArr2[iA04] = "search_in_conversation_row";
        }
        this.A0O = strArr2;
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
            if (AbstractC44810L6p.A1W(str) && A04()) {
                AbstractC44811L6q.A17(c1ye, strA0Y, atomicIntegerA15);
                try {
                    try {
                        Context context = this.A01;
                        User user = this.A0D;
                        c35533GtwA00 = ThreadSettingsSharedContentRow.A00(context, this.A03, this.A06, this.A0B, user);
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
            } else if (str.equals("save_media_row") && A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.msys.advancedcrypto.threadsettingsrow.savemedia.ThreadSettingsSaveMediaRow", strA0Y);
                try {
                    try {
                        c35533GtwA00 = ThreadSettingsSaveMediaRow.A00(this.A01, this.A06);
                        if (zA0F) {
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
            } else if (str.equals("pinned_messages_advanced_crypto_row") && A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.msys.advancedcrypto.viewpinnedmessages.threadsettings.ThreadSettingsPinnedMessagesRow", strA0Y);
                try {
                    try {
                        c35533GtwA00 = ThreadSettingsPinnedMessagesRow.A00(this.A01, this.A06, this.A09, this.A0B);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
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
                } catch (Exception e3) {
                    throw e3;
                }
            } else {
                if (!AbstractC44810L6p.A1Z(str) || !A03()) {
                    return null;
                }
                AbstractC44811L6q.A1G(c1ye, strA0Y, atomicIntegerA15);
                try {
                    try {
                        c35533GtwA00 = ThreadSettingsSearchInConversationRow.A00(this.A01, this.A06);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                } catch (Exception e4) {
                    throw e4;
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
