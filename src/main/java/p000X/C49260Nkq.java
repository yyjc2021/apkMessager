package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aiupdates.ThreadSettingsAIUpdatesRow;
import com.facebook.messaging.graph.plugins.sharecontact.entrypoints.threadsettingsrow.ThreadSettingsShareContactRow;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.createnewgroup.ThreadSettingsNewGroupRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notificationsound.plugins.customthreadsound.notification.threadsettingsrow.ThreadSettingsNotificationSoundRow;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.mute.ThreadSettingsMuteRow;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.threadlevelcustomizingenabled.ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow;
import com.facebook.messaging.payments.plugins.core.threadsettingsrow.ThreadSettingsPaymentsRow;
import com.facebook.messaging.pinnedmessages.plugins.production.threadsettings.ThreadSettingsPinnedMessagesRow;
import com.facebook.messaging.search.messages.plugins.core.threadsettingsrow.ThreadSettingsSearchInConversationRow;
import com.facebook.messaging.sharedcontent.plugins.core.threadsettingsrow.ThreadSettingsSharedContentRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Nkq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49260Nkq implements HQT {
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
    public ThreadSettingsShareContactRow A0J;
    public ThreadSettingsMuteRow A0K;
    public ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public String[] A0W;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f A[Catch: Exception -> 0x0044, all -> 0x004a, TryCatch #1 {Exception -> 0x0044, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0035, B:16:0x0041, B:15:0x003f, B:10:0x0021), top: B:28:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0M == null) {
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x004c, B:22:0x0054, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:34:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(11);
            c1ye.A02("messaging.graph.sharecontact.entrypoints.threadsettingsrow.ThreadSettingsShareContactRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47572Mkc.A00 != i || (bool = AbstractC47572Mkc.A01) == null) ? AbstractC47572Mkc.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = this.A05;
                        User user = this.A0D;
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        if (AbstractC33093Fjp.A00(fbUserSession, threadKey, user)) {
                            this.A0J = AbstractC47195Me4.A00(context, fbUserSession, user);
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x0040, all -> 0x0046, TryCatch #0 {Exception -> 0x0040, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x003b, B:17:0x003d, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Boolean boolBZU;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.groups.core.threadsettingsrow.createnewgroup.ThreadSettingsNewGroupRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsNewGroupRow.A01(this.A03, this.A05, this.A06, this.A0D, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x004b, all -> 0x0051, TryCatch #1 {Exception -> 0x004b, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x0046, B:22:0x0048, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.notificationsound.customthreadsound.notification.threadsettingsrow.ThreadSettingsNotificationSoundRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notificationsound.plugins.customthreadsound.NotificationsoundCustomthreadsoundKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC47582Mkm.A00 != i || (bool = AbstractC47582Mkm.A01) == null) ? AbstractC47582Mkm.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Object obj = ThreadSettingsNotificationSoundRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x004c, all -> 0x0052, TryCatch #1 {Exception -> 0x004c, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x003b, B:17:0x0049, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Object obj;
        Boolean boolBZU;
        if (this.A0Q == null) {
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
                            this.A0K = AbstractC33230Fm6.A00(this.A01, this.A02, fbUserSession, threadKey, threadSummary, user, this.A0F);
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

    private boolean A05() {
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[Catch: Exception -> 0x0044, all -> 0x004a, TryCatch #1 {Exception -> 0x0044, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:14:0x002f, B:16:0x003f, B:17:0x0041, B:13:0x002c, B:10:0x0025), top: B:29:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC165597oP.A00(8);
            c1ye.A02("messaging.payments.core.threadsettingsrow.ThreadSettingsPaymentsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1K(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsPaymentsRow.A01(this.A03, this.A05, this.A06, this.A0E, this.A0F) ? C1Y5.A02 : C1Y5.A03;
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
    private boolean A07() {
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x003b, all -> 0x0041, TryCatch #1 {Exception -> 0x003b, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0036, B:17:0x0038, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0o = AbstractC44810L6p.A0o(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0o)) == null) ? AbstractC48590NBg.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSearchInConversationRow.A01(this.A03, this.A05, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0039, all -> 0x003f, TryCatch #0 {Exception -> 0x0039, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x0034, B:17:0x0036, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA0b = AbstractC44811L6q.A0b(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0b)) == null) ? AbstractC48591NBh.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Object obj = ThreadSettingsSharedContentRow.A01(this.A03, this.A06, this.A0E) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0W;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A04() ? 1 : 0);
            int i3 = A1N;
            if (A02()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A09()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A00()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A07()) {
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
            if (A06()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A01()) {
                i11 = i10 + 1;
            }
            this.A00 = i11;
            i2 = i11;
        }
        String[] strArr2 = new String[i2];
        boolean zA1X = AbstractC44813L6s.A1X(strArr2, A04() ? 1 : 0);
        boolean z = zA1X;
        if (A02()) {
            ?? r1 = (zA1X ? 1 : 0) + 1;
            strArr2[zA1X ? 1 : 0] = "new_group_row";
            z = r1;
        }
        ?? r2 = z;
        if (A09()) {
            int i12 = (z ? 1 : 0) + 1;
            strArr2[z ? 1 : 0] = "shared_media";
            r2 = i12;
        }
        int iA04 = AbstractC44812L6r.A04(strArr2, A00() ? 1 : 0, r2);
        if (A07()) {
            strArr2[iA04] = "pinned_messages_row";
            iA04++;
        }
        int iA01 = AbstractC44812L6r.A01(strArr2, A05() ? 1 : 0, AbstractC44812L6r.A05(strArr2, A08() ? 1 : 0, iA04));
        if (A03()) {
            strArr2[iA01] = "notification_sound_row";
            iA01++;
        }
        if (A06()) {
            strArr2[iA01] = "payments_row";
            iA01++;
        }
        if (A01()) {
            strArr2[iA01] = "share_contact_row";
        }
        this.A0W = strArr2;
        return strArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0170, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r1) != false) goto L99;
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
                    if (str.equals("mute_row") && A04()) {
                        AbstractC44811L6q.A1D(c1ye, strA0Y, atomicIntegerA15);
                        c35533GtwA00 = this.A0K.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else {
                        if (!str.equals("new_group_row") || !A02()) {
                            if (AbstractC44810L6p.A1W(str) && A09()) {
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
                                        return c35533GtwA00;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    th = th;
                                    if (!zA0F) {
                                    }
                                    C0CT.A00(j, 820237276);
                                    throw th;
                                }
                            }
                            try {
                                try {
                                    if (str.equals("pinned_messages_row") && A07()) {
                                        AbstractC44811L6q.A1E(c1ye, strA0Y, atomicIntegerA15);
                                        c35533GtwA00 = ThreadSettingsPinnedMessagesRow.A00(this.A01, this.A06, this.A0B);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else if (AbstractC44810L6p.A1Z(str) && A08()) {
                                        AbstractC44811L6q.A1G(c1ye, strA0Y, atomicIntegerA15);
                                        c35533GtwA00 = ThreadSettingsSearchInConversationRow.A00(this.A01, this.A06);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else if (AbstractC44810L6p.A1X(str) && A05()) {
                                        AbstractC44811L6q.A1I(c1ye, strA0Y, atomicIntegerA15);
                                        c35533GtwA00 = this.A0L.A00();
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else if (str.equals("notification_sound_row") && A03()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.notificationsound.customthreadsound.notification.threadsettingsrow.ThreadSettingsNotificationSoundRow", strA0Y);
                                        c35533GtwA00 = ThreadSettingsNotificationSoundRow.A00(this.A01, this.A06);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else {
                                        if (str.equals("payments_row") && A06()) {
                                            AbstractC44811L6q.A1F(c1ye, strA0Y, atomicIntegerA15);
                                            C33901cz c33901cz = this.A0F;
                                            c35533GtwA00 = ThreadSettingsPaymentsRow.A00(this.A03, this.A09, c33901cz);
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                            }
                                        } else if (str.equals("share_contact_row") && A01()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.graph.sharecontact.entrypoints.threadsettingsrow.ThreadSettingsShareContactRow", strA0Y);
                                            c35533GtwA00 = this.A0J.A00();
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                            }
                                        }
                                        C0CT.A00(j2, 820237276);
                                    }
                                    return c35533GtwA00;
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    C0CT.A00(j, 820237276);
                                    throw th;
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.groups.core.threadsettingsrow.createnewgroup.ThreadSettingsNewGroupRow", strA0Y);
                        try {
                            try {
                                Context context2 = this.A01;
                                User user2 = this.A0D;
                                c35533GtwA00 = ThreadSettingsNewGroupRow.A00(context2, this.A03, this.A05, user2);
                                j2 = c1ye.A00;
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
                    }
                    return c35533GtwA00;
                } catch (Throwable th3) {
                    th = th3;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                }
            } catch (Exception e4) {
                throw e4;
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
