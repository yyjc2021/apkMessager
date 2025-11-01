package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aistudio.ThreadSettingsAiStudioRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.customization.ThreadSettingsCustomizeMetaAiRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.datausagerow.ThreadSettingsAiBotDataUsageRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.disclaimerrow.ThreadSettingsAiBotDisclaimerRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.metaaiapprow.ThreadSettingsMetaAiAppRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.metaaiglassesrow.ThreadSettingsMetaAiGlassesRow;
import com.facebook.messaging.aibot.plugins.core.threadsettings.voice.ThreadSettingsAiBotVoiceRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.threadsettingsrow.ThreadSettingsFeedbackAndReportingRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nko, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49258Nko implements HQT {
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
    public String A0I;
    public ThreadSettingsAiStudioRow A0J;
    public ThreadSettingsAiBotDataUsageRow A0K;
    public ThreadSettingsAiBotDisclaimerRow A0L;
    public ThreadSettingsMetaAiAppRow A0M;
    public ThreadSettingsMetaAiGlassesRow A0N;
    public ThreadSettingsFeedbackAndReportingRow A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public String[] A0X;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ad A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7 A[Catch: Exception -> 0x00d1, all -> 0x00d7, TRY_ENTER, TryCatch #1 {Exception -> 0x00d1, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:16:0x0037, B:18:0x003b, B:19:0x0043, B:22:0x004d, B:24:0x0055, B:26:0x005f, B:28:0x0068, B:30:0x0074, B:33:0x0085, B:35:0x008e, B:37:0x009a, B:42:0x00af, B:45:0x00ca, B:46:0x00ce, B:44:0x00c7, B:10:0x0021), top: B:58:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        boolean z;
        boolean z2;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.aistudio.ThreadSettingsAiStudioRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0E;
                        ThreadSummary threadSummary = this.A06;
                        String str = this.A0I;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93754aD.A1L(capabilities, fbUserSession);
                        String strA0r = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : AbstractC165617oR.A0r(threadKey.A0x());
                        if (!capabilities.A00(242) || strA0r == null || C24750yX.areEqual(str, "AI_BOT_PICKER")) {
                            obj = C1Y5.A03;
                            this.A0P = obj;
                        } else {
                            C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
                            if (c34781eiA0U.A18(fbUserSession)) {
                                C34781ei.A02(c34781eiA0U);
                                if (C34801ek.A00(fbUserSession) && strA0r.equals(C18M.A00(17))) {
                                    z = true;
                                    if (!C18N.A1X(C1CO.A03(), 72340211477058025L)) {
                                    }
                                    C34781ei.A02(c34781eiA0U);
                                    if (C34801ek.A00(fbUserSession)) {
                                        z2 = false;
                                        if (!z) {
                                        }
                                        Context context = this.A01;
                                        C33901cz c33901cz = this.A0F;
                                        C24750yX.A0H(context, 1, c33901cz);
                                        ThreadSettingsAiStudioRow threadSettingsAiStudioRow = new ThreadSettingsAiStudioRow();
                                        threadSettingsAiStudioRow.A00 = context;
                                        threadSettingsAiStudioRow.A03 = c33901cz;
                                        threadSettingsAiStudioRow.A02 = capabilities;
                                        threadSettingsAiStudioRow.A01 = fbUserSession;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A0J = threadSettingsAiStudioRow;
                                        obj = C1Y5.A02;
                                        this.A0P = obj;
                                    }
                                } else {
                                    z = false;
                                    C34781ei.A02(c34781eiA0U);
                                    if (C34801ek.A00(fbUserSession) || strA0r.equals(C18M.A00(17))) {
                                        z2 = false;
                                        if (!z || z2) {
                                            Context context2 = this.A01;
                                            C33901cz c33901cz2 = this.A0F;
                                            C24750yX.A0H(context2, 1, c33901cz2);
                                            ThreadSettingsAiStudioRow threadSettingsAiStudioRow2 = new ThreadSettingsAiStudioRow();
                                            threadSettingsAiStudioRow2.A00 = context2;
                                            threadSettingsAiStudioRow2.A03 = c33901cz2;
                                            threadSettingsAiStudioRow2.A02 = capabilities;
                                            threadSettingsAiStudioRow2.A01 = fbUserSession;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A0J = threadSettingsAiStudioRow2;
                                            obj = C1Y5.A02;
                                        }
                                        this.A0P = obj;
                                    } else {
                                        z2 = true;
                                        if (!C18N.A1X(C1CO.A03(), 72340211476795878L)) {
                                        }
                                        if (!z) {
                                        }
                                        Context context22 = this.A01;
                                        C33901cz c33901cz22 = this.A0F;
                                        C24750yX.A0H(context22, 1, c33901cz22);
                                        ThreadSettingsAiStudioRow threadSettingsAiStudioRow22 = new ThreadSettingsAiStudioRow();
                                        threadSettingsAiStudioRow22.A00 = context22;
                                        threadSettingsAiStudioRow22.A03 = c33901cz22;
                                        threadSettingsAiStudioRow22.A02 = capabilities;
                                        threadSettingsAiStudioRow22.A01 = fbUserSession;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A0J = threadSettingsAiStudioRow22;
                                        obj = C1Y5.A02;
                                        this.A0P = obj;
                                    }
                                }
                            }
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x005c, all -> 0x0062, TryCatch #1 {Exception -> 0x005c, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x0048, B:18:0x0057, B:19:0x0059, B:13:0x0028, B:10:0x0021), top: B:31:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Boolean boolBZU;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.customization.ThreadSettingsCustomizeMetaAiRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = this.A05;
                        C24750yX.A0G(threadKey, 1);
                        C272118f.A01(67762);
                        Object obj = (C24750yX.areEqual(C18O.A0g(threadKey), C34781ei.A0E(C1BN.A02())) && C18N.A1X(C1CO.A03(), 72342960255280489L)) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[Catch: Exception -> 0x004e, all -> 0x0054, TryCatch #0 {Exception -> 0x004e, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0035, B:16:0x0044, B:18:0x004b, B:17:0x0049, B:10:0x0021), top: B:30:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.datausagerow.ThreadSettingsAiBotDataUsageRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0E;
                        C24750yX.A0G(capabilities, 0);
                        if (capabilities.A00(180)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 1);
                            ThreadSettingsAiBotDataUsageRow threadSettingsAiBotDataUsageRow = new ThreadSettingsAiBotDataUsageRow();
                            threadSettingsAiBotDataUsageRow.A00 = context;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0K = threadSettingsAiBotDataUsageRow;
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[Catch: Exception -> 0x004e, all -> 0x0054, TryCatch #0 {Exception -> 0x004e, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x0035, B:16:0x0044, B:18:0x004b, B:17:0x0049, B:10:0x0021), top: B:30:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Object obj;
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.disclaimerrow.ThreadSettingsAiBotDisclaimerRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Capabilities capabilities = this.A0E;
                        C24750yX.A0G(capabilities, 0);
                        if (capabilities.A00(240)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 1);
                            ThreadSettingsAiBotDisclaimerRow threadSettingsAiBotDisclaimerRow = new ThreadSettingsAiBotDisclaimerRow();
                            threadSettingsAiBotDisclaimerRow.A00 = context;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0L = threadSettingsAiBotDisclaimerRow;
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061 A[Catch: Exception -> 0x0066, all -> 0x006c, TryCatch #0 {Exception -> 0x0066, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x003c, B:16:0x004b, B:18:0x005c, B:20:0x0063, B:19:0x0061, B:10:0x0021), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        Object obj;
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.metaaiapprow.ThreadSettingsMetaAiAppRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        ThreadKey threadKey = this.A05;
                        AbstractC93754aD.A1N(fbUserSession, threadKey, 1);
                        if (AbstractC22359AkK.A0U().A1T(C18O.A0g(threadKey)) && C18N.A1X(C1CO.A08(), 36321052382676155L)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 1);
                            ThreadSettingsMetaAiAppRow threadSettingsMetaAiAppRow = new ThreadSettingsMetaAiAppRow();
                            threadSettingsMetaAiAppRow.A00 = context;
                            threadSettingsMetaAiAppRow.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0M = threadSettingsMetaAiAppRow;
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061 A[Catch: Exception -> 0x0066, all -> 0x006c, TryCatch #0 {Exception -> 0x0066, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:12:0x0027, B:14:0x003c, B:16:0x004b, B:18:0x005c, B:20:0x0063, B:19:0x0061, B:10:0x0021), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Object obj;
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.metaaiglassesrow.ThreadSettingsMetaAiGlassesRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        ThreadKey threadKey = this.A05;
                        AbstractC93754aD.A1N(fbUserSession, threadKey, 1);
                        if (AbstractC22359AkK.A0U().A1T(C18O.A0g(threadKey)) && C18N.A1X(C1CO.A08(), 36326442547633255L)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 1);
                            ThreadSettingsMetaAiGlassesRow threadSettingsMetaAiGlassesRow = new ThreadSettingsMetaAiGlassesRow();
                            threadSettingsMetaAiGlassesRow.A00 = context;
                            threadSettingsMetaAiGlassesRow.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0N = threadSettingsMetaAiGlassesRow;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: Exception -> 0x004a, all -> 0x0050, TryCatch #1 {Exception -> 0x004a, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:14:0x002b, B:16:0x0045, B:17:0x0047, B:13:0x0028, B:10:0x0021), top: B:29:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            c1ye.A02("messaging.aibot.core.threadsettings.voice.ThreadSettingsAiBotVoiceRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        ThreadKey threadKey = this.A05;
                        AbstractC93754aD.A1N(fbUserSession, threadKey, 1);
                        Object obj = ((C40501pk) C272118f.A01(67782)).A0A(fbUserSession, C18O.A0g(threadKey)) ? C1Y5.A02 : C1Y5.A03;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[Catch: Exception -> 0x0045, all -> 0x004b, TryCatch #1 {Exception -> 0x0045, blocks: (B:5:0x000f, B:7:0x0013, B:9:0x0019, B:14:0x0028, B:16:0x003a, B:17:0x0042, B:13:0x0025, B:10:0x001e), top: B:29:0x000f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        Object obj;
        Boolean boolBZU;
        if (this.A0W == null) {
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
            if (A00()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A04()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A05()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A03()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A02()) {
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
        int i10 = 0;
        if (A06()) {
            strArr2[0] = "ai_bot_voice_row";
            i10 = 1;
        }
        if (A01()) {
            strArr2[i10] = "ai_bot_customize_meta_ai_row";
            i10++;
        }
        if (A00()) {
            strArr2[i10] = "ai_bot_ai_studio_row";
            i10++;
        }
        if (A04()) {
            strArr2[i10] = "ai_bot_meta_ai_app_row";
            i10++;
        }
        if (A05()) {
            strArr2[i10] = "ai_bot_meta_ai_glasses_row";
            i10++;
        }
        if (A03()) {
            strArr2[i10] = "ai_bot_disclaimer_row";
            i10++;
        }
        if (A02()) {
            strArr2[i10] = "ai_bot_data_usage_row";
            i10++;
        }
        if (A07()) {
            strArr2[i10] = "feedback_and_report_row";
        }
        this.A0X = strArr2;
        return strArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    @Override // p000X.HQT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HO0 BBK(String str) {
        C35533Gtw c35533GtwA00;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        String strA0Y = AbstractC44811L6q.A0Y(c1ye);
        try {
            try {
                try {
                    if (str.equals("ai_bot_voice_row") && A06()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.threadsettings.voice.ThreadSettingsAiBotVoiceRow", strA0Y);
                        Context context = this.A01;
                        InterfaceC30127E9n interfaceC30127E9n = this.A0B;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93764aE.A13(context, interfaceC30127E9n, fbUserSession);
                        C272118f.A01(67782);
                        if (!C40501pk.A03(fbUserSession)) {
                            int i = C40501pk.A02(fbUserSession) ? 2132034347 : 2132034496;
                            String string = context.getString(i);
                            C24750yX.A0F(string);
                            GS9 gs9A00 = GS9.A00();
                            GS9.A01(context, gs9A00, 2132034497);
                            GS9 gs9A04 = gs9A00.A04(FND.A0L);
                            GS9.A03(gs9A04, ThreadSettingsAiBotVoiceRow.class);
                            GS9.A02(EnumC34141dR.A1k, null, gs9A04);
                            gs9A04.A05 = new GL2(null, null, EnumC34131dQ.A42, null, null);
                            gs9A04.A0D = string;
                            c35533GtwA00 = C35533Gtw.A00(new ViewOnClickListenerC48816NbT(fbUserSession, interfaceC30127E9n, 15), gs9A04);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    } else {
                        if (!str.equals("ai_bot_customize_meta_ai_row") || !A01()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.threadsettings.customization.ThreadSettingsCustomizeMetaAiRow", strA0Y);
                        Context context2 = this.A01;
                        InterfaceC30127E9n interfaceC30127E9n2 = this.A0B;
                        C24750yX.A0I(context2, interfaceC30127E9n2);
                        GS9 gs9A002 = GS9.A00();
                        GS9.A01(context2, gs9A002, 2132034346);
                        GS9 gs9A042 = gs9A002.A04(FND.A0L);
                        GS9.A03(gs9A042, ThreadSettingsCustomizeMetaAiRow.class);
                        gs9A042.A05 = new GL2(null, null, EnumC34131dQ.A6v, null, null);
                        gs9A042.A0D = context2.getString(2132034345);
                        c35533GtwA00 = C35533Gtw.A00(ViewOnClickListenerC48818NbV.A00(interfaceC30127E9n2, 67), gs9A042);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c35533GtwA00;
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
                    if (str.equals("ai_bot_ai_studio_row") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.threadsettings.aistudio.ThreadSettingsAiStudioRow", strA0Z);
                        ThreadSettingsAiStudioRow threadSettingsAiStudioRow = this.A0J;
                        C5TO c5to = (C5TO) threadSettingsAiStudioRow.A03.A02(null, C5TO.class);
                        C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
                        C24750yX.A0G(threadSettingsAiStudioRow.A01, 0);
                        C34781ei.A02(c34781eiA0U);
                        C4F8 c4f8A0O = C18N.A1X(C1CO.A03(), 72340211487478320L) ? AbstractC44811L6q.A0O(EnumC34131dQ.A2E) : ThreadSettingsAiStudioRow.A04;
                        Context context = threadSettingsAiStudioRow.A00;
                        String strA0t = C18N.A0t(context, 2132034312);
                        String string = context.getString(2132034311);
                        C35811gf c35811gf = HeterogeneousMap.A01;
                        AnonymousClass289 anonymousClass289 = BR5.A03;
                        boolean zA00 = threadSettingsAiStudioRow.A02.A00(243);
                        Long l = c5to != null ? c5to.A04 : null;
                        BR5 br5 = new BR5();
                        br5.A02 = zA00;
                        br5.A00 = l;
                        br5.A01 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c31788EtOA01 = new C31788EtO(null, c4f8A0O, c35811gf.A04(C18N.A17(anonymousClass289, br5)), C0RG.A00, "ai_bot_ai_studio_row", strA0t, string, null, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ai_bot_meta_ai_app_row") && A04()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.threadsettings.metaaiapprow.ThreadSettingsMetaAiAppRow", strA0Z);
                        Context context2 = this.A0M.A00;
                        Integer num = C0RG.A00;
                        boolean zA0Q = C24750yX.A0Q(0, context2, num);
                        NKb.A01((NKb) AbstractC272018e.A05(101326), Boolean.valueOf(GQ1.A00(context2)), num);
                        c31788EtOA01 = new C31788EtO(FND.A0F, AbstractC44811L6q.A0O(EnumC34131dQ.A54), ECF.A12(), num, "ai_bot_meta_ai_app_row", C18N.A0t(context2, 2132034426), context2.getString(2132034425), null, zA0Q);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ai_bot_meta_ai_glasses_row") && A05()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.threadsettings.metaaiglassesrow.ThreadSettingsMetaAiGlassesRow", strA0Z);
                        ThreadSettingsMetaAiGlassesRow threadSettingsMetaAiGlassesRow = this.A0N;
                        Set set = AbstractC47502MjB.A00;
                        FbUserSession fbUserSession = threadSettingsMetaAiGlassesRow.A01;
                        C24750yX.A0G(fbUserSession, 0);
                        String str2 = ((FbUserSessionImpl) fbUserSession).A02;
                        Set set2 = AbstractC47502MjB.A00;
                        if (!set2.contains(str2)) {
                            set2.add(str2);
                            InterfaceC12540aG interfaceC12540aG = JJP.A00;
                            C24750yX.A0C(interfaceC12540aG);
                            C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(interfaceC12540aG, C18M.A00(615)), 223);
                            if (C0JZ.A00(c56332fOA0I)) {
                                c56332fOA0I.A0C(TraceFieldType.AdhocEventName, "messenger_meta_ai_info_page_impression");
                                c56332fOA0I.A0C("event_type", "impression");
                                c56332fOA0I.Beo();
                            }
                        }
                        C2ZU c2zuA0O = AbstractC44811L6q.A0O(EnumC34131dQ.A6x);
                        Context context3 = threadSettingsMetaAiGlassesRow.A00;
                        c31788EtOA01 = new C31788EtO(FND.A0G, c2zuA0O, ECF.A12(), C0RG.A00, "ai_bot_meta_ai_glasses_row", C18N.A0t(context3, 2132034428), context3.getString(2132034427), null, true);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ai_bot_disclaimer_row") && A03()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.threadsettings.disclaimerrow.ThreadSettingsAiBotDisclaimerRow", strA0Z);
                        ThreadSettingsAiBotDisclaimerRow threadSettingsAiBotDisclaimerRow = this.A0L;
                        C2ZU c2zuA0O2 = AbstractC44811L6q.A0O(EnumC34131dQ.A0B);
                        Context context4 = threadSettingsAiBotDisclaimerRow.A00;
                        c31788EtOA01 = new C31788EtO(FND.A09, c2zuA0O2, ECF.A12(), C0RG.A00, "ai_bot_disclaimer_row", C18N.A0t(context4, 2132034355), context4.getString(2132034354), null, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ai_bot_data_usage_row") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.threadsettings.datausagerow.ThreadSettingsAiBotDataUsageRow", strA0Z);
                        ThreadSettingsAiBotDataUsageRow threadSettingsAiBotDataUsageRow = this.A0K;
                        C2ZU c2zuA0O3 = AbstractC44811L6q.A0O(EnumC34131dQ.A2V);
                        Context context5 = threadSettingsAiBotDataUsageRow.A00;
                        c31788EtOA01 = new C31788EtO(FND.A08, c2zuA0O3, ECF.A12(), C0RG.A00, "ai_bot_data_usage_row", C18N.A0t(context5, 2132034350), context5.getString(2132034349), null, false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!AbstractC44810L6p.A1Y(str) || !A07()) {
                            return null;
                        }
                        AbstractC44811L6q.A1H(c1ye, strA0Z, atomicIntegerA15);
                        c31788EtOA01 = this.A0O.A01();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c31788EtOA01;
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
