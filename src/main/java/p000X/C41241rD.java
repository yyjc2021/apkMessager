package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.Either;
import com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchStart;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity;
import com.facebook.messaging.navigation.plugins.msysthreadview.threadviewlauncher.MsysThreadViewLauncher;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1rD */
/* loaded from: classes2.dex */
public final class C41241rD {
    public final C41221rB A00;

    public C41241rD(C41221rB c41221rB) {
        this.A00 = c41221rB;
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x0137 A[Catch: all -> 0x0215, TryCatch #4 {all -> 0x0215, blocks: (B:169:0x00b7, B:171:0x00c1, B:173:0x00d4, B:175:0x00dc, B:177:0x00e2, B:179:0x00f2, B:181:0x00fe, B:182:0x010e, B:186:0x0120, B:188:0x0137, B:189:0x0151, B:191:0x0159, B:193:0x015f, B:195:0x0193, B:197:0x0199, B:198:0x019d, B:200:0x01a3, B:201:0x01a7, B:203:0x01ab, B:205:0x01af, B:206:0x01b3, B:211:0x01e1, B:210:0x01d1), top: B:242:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x01d1 A[Catch: all -> 0x0215, TryCatch #4 {all -> 0x0215, blocks: (B:169:0x00b7, B:171:0x00c1, B:173:0x00d4, B:175:0x00dc, B:177:0x00e2, B:179:0x00f2, B:181:0x00fe, B:182:0x010e, B:186:0x0120, B:188:0x0137, B:189:0x0151, B:191:0x0159, B:193:0x015f, B:195:0x0193, B:197:0x0199, B:198:0x019d, B:200:0x01a3, B:201:0x01a7, B:203:0x01ab, B:205:0x01af, B:206:0x01b3, B:211:0x01e1, B:210:0x01d1), top: B:242:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01ff A[Catch: all -> 0x0234, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0234, blocks: (B:128:0x0015, B:130:0x001a, B:162:0x008b, B:164:0x0093, B:159:0x007e, B:230:0x022b, B:231:0x022e, B:165:0x0099, B:167:0x009f, B:215:0x01ff, B:218:0x0206, B:220:0x020e, B:227:0x0220, B:131:0x0024, B:133:0x002c, B:147:0x0061, B:149:0x006d, B:148:0x006b, B:134:0x0031, B:136:0x0037, B:138:0x003b, B:139:0x0040, B:145:0x0059, B:142:0x0046, B:144:0x0056, B:153:0x0073, B:154:0x0076, B:156:0x0078, B:157:0x007c, B:168:0x00a7, B:184:0x0114, B:213:0x01f3, B:212:0x01ec, B:222:0x0216, B:223:0x021c, B:225:0x021e), top: B:241:0x0015, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0206 A[Catch: all -> 0x0234, TRY_ENTER, TryCatch #3 {all -> 0x0234, blocks: (B:128:0x0015, B:130:0x001a, B:162:0x008b, B:164:0x0093, B:159:0x007e, B:230:0x022b, B:231:0x022e, B:165:0x0099, B:167:0x009f, B:215:0x01ff, B:218:0x0206, B:220:0x020e, B:227:0x0220, B:131:0x0024, B:133:0x002c, B:147:0x0061, B:149:0x006d, B:148:0x006b, B:134:0x0031, B:136:0x0037, B:138:0x003b, B:139:0x0040, B:145:0x0059, B:142:0x0046, B:144:0x0056, B:153:0x0073, B:154:0x0076, B:156:0x0078, B:157:0x007c, B:168:0x00a7, B:184:0x0114, B:213:0x01f3, B:212:0x01ec, B:222:0x0216, B:223:0x021c, B:225:0x021e), top: B:241:0x0015, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(Context context, C0Kf c0Kf, FbUserSession fbUserSession, ThreadViewParams threadViewParams) {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        HeterogeneousMap heterogeneousMapA00;
        boolean z;
        Either eitherA00;
        String str;
        ImmutableList immutableListA00;
        boolean zA16;
        C41231rC c41231rC = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c41231rC.A04;
        c1ye.A05("messaging.navigation.threadviewlauncher.ThreadViewLauncherSpec", "launchThreadView");
        try {
            if (c41231rC.A01 != null) {
                if (c41231rC.A01 != C1Y5.A03) {
                }
                c1ye.A00();
                return false;
            }
            try {
                atomicInteger.getAndIncrement();
                c1ye.A02("messaging.navigation.msysthreadview.threadviewlauncher.MsysThreadViewLauncher");
                try {
                    Boolean boolBZU = c41231rC.A02.BZU("com.facebook.messaging.navigation.plugins.msysthreadview.NavigationMsysthreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        int i3 = AbstractC141066im.A00;
                        if (i3 != i2 || (bool = AbstractC141066im.A01) == null) {
                            if (AbstractC141066im.A01 == null || i3 != i2) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.navigation.msysthreadview.NavigationMsysthreadviewKillSwitch");
                                try {
                                    try {
                                        AbstractC141066im.A01 = true;
                                        AbstractC141066im.A00 = i2;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC141066im.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c41231rC.A00 = new MsysThreadViewLauncher();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c41231rC.A01 = obj;
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, -1763805368);
                    }
                    if (c41231rC.A01 != C1Y5.A03) {
                        try {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.navigation.msysthreadview.threadviewlauncher.MsysThreadViewLauncher", "launchThreadView");
                            try {
                                MsysThreadViewLauncher msysThreadViewLauncher = c41231rC.A00;
                                InterfaceC875145m interfaceC875145m = c41231rC.A03;
                                C24750yX.A0G(interfaceC875145m, 0);
                                C02M.A05("MsysThreadViewLauncher.launchThreadView", -809933613);
                                try {
                                    ThreadKey threadKey = threadViewParams.A08;
                                    boolean z2 = threadViewParams.A0c;
                                    if (z2) {
                                        C4H1 c4h1 = (C4H1) C272118f.A01(32951);
                                        c4h1.A01(threadKey, "MsysThreadViewLauncher launchThreadView");
                                        C272118f.A01(100097);
                                        if (C41201r9.A05(threadKey)) {
                                        }
                                        heterogeneousMapA00 = AbstractC1733587l.A00(fbUserSession, threadViewParams);
                                        if (z2) {
                                            Intent intentA01 = MsysThreadViewActivity.A00.A01(context, fbUserSession, threadKey, heterogeneousMapA00);
                                            intentA01.putExtra("extra_thread_view_source", threadViewParams.A0E);
                                            AbstractC10200Or.A09(context, intentA01);
                                            ((C25U) C272118f.A01(16730)).A00(fbUserSession, threadKey, null, null);
                                            C02M.A00(566653375);
                                            z = true;
                                            if (!c0Kf.test(Boolean.valueOf(z))) {
                                            }
                                        }
                                    } else {
                                        C0M4 c0m4 = msysThreadViewLauncher.A00.A00;
                                        C126565xc c126565xc = (C126565xc) c0m4.get();
                                        C24750yX.A0G(fbUserSession, 0);
                                        if (C126565xc.A00(threadKey, c126565xc)) {
                                            C126565xc c126565xc2 = (C126565xc) c0m4.get();
                                            if (threadKey != null) {
                                                if (!threadKey.A15()) {
                                                    C0M4 c0m42 = c126565xc2.A00.A00;
                                                    if (((C41201r9) c0m42.get()).A07(threadKey)) {
                                                        C41201r9 c41201r9 = (C41201r9) c0m42.get();
                                                        if (c41201r9.A07(threadKey)) {
                                                            zA16 = ((MobileConfigUnsafeContext) C41201r9.A02(c41201r9)).Ac4(36319897019039517L);
                                                        }
                                                    } else {
                                                        zA16 = threadKey.A16();
                                                    }
                                                    if (zA16) {
                                                    }
                                                    if (!c0Kf.test(Boolean.valueOf(z))) {
                                                        C18P.A18(c1ye);
                                                        return z;
                                                    }
                                                    long j3 = c1ye.A00;
                                                    if (Systrace.A0F(j3)) {
                                                        C0CT.A00(j3, 820237276);
                                                    }
                                                }
                                            }
                                            C4H1 c4h12 = (C4H1) C272118f.A01(32951);
                                            c4h12.A01(threadKey, "MsysThreadViewLauncher launchThreadView");
                                            C272118f.A01(100097);
                                            if (C41201r9.A05(threadKey)) {
                                                ((C2S9) C1C7.A01(null, null, fbUserSession, 65705)).A01(null, Integer.valueOf(ThreadKey.A00(threadKey.A06)), threadKey.A0x());
                                            }
                                            heterogeneousMapA00 = AbstractC1733587l.A00(fbUserSession, threadViewParams);
                                            if (z2 && interfaceC875145m.Baj()) {
                                                C273418w.A0G(msysThreadViewLauncher.A00);
                                                threadKey.A0z();
                                                c4h12.A01(threadKey, "MsysThreadViewLauncher start parallel fetch");
                                                C25W.A01(null, new ThreadViewParallelFetchStart(C18O.A03(threadKey)));
                                                C143516nI c143516nI = C34251de.A03;
                                                c143516nI.A04(context, fbUserSession, threadKey, new C64042vE(c4h12, threadKey, 1));
                                                c143516nI.A05(context, fbUserSession, threadKey, new C64042vE(c4h12, threadKey, 2));
                                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                MessageDeepLinkInfo messageDeepLinkInfo = threadViewParams.A0A;
                                                if (messageDeepLinkInfo != null && (immutableListA00 = messageDeepLinkInfo.A00()) != null) {
                                                    C4GG c4ggA0e = C18N.A0e(immutableListA00);
                                                    while (c4ggA0e.hasNext()) {
                                                        C18Q.A0Z(arrayListA0t, c4ggA0e);
                                                    }
                                                }
                                                EnumC28021Bz enumC28021Bz = threadViewParams.A0E;
                                                if (messageDeepLinkInfo == null || (str = messageDeepLinkInfo.A04) == null) {
                                                    eitherA00 = null;
                                                    if (messageDeepLinkInfo == null) {
                                                        arrayListA0t = null;
                                                    }
                                                } else {
                                                    eitherA00 = Either.A00(str);
                                                }
                                                interfaceC875145m.CqH(C143516nI.A00(eitherA00, threadKey, enumC28021Bz, heterogeneousMapA00, null, threadViewParams.A0S, arrayListA0t, R.id._name_removed__res_0x7f0b0d28, threadViewParams.A0j), C0RG.A01, "msys_thread_fragment_via_cvm");
                                            } else {
                                                Intent intentA012 = MsysThreadViewActivity.A00.A01(context, fbUserSession, threadKey, heterogeneousMapA00);
                                                intentA012.putExtra("extra_thread_view_source", threadViewParams.A0E);
                                                AbstractC10200Or.A09(context, intentA012);
                                            }
                                            ((C25U) C272118f.A01(16730)).A00(fbUserSession, threadKey, null, null);
                                            C02M.A00(566653375);
                                            z = true;
                                            if (!c0Kf.test(Boolean.valueOf(z))) {
                                            }
                                        }
                                        C02M.A00(-933002817);
                                        z = false;
                                        if (!c0Kf.test(Boolean.valueOf(z))) {
                                        }
                                    }
                                } catch (Throwable th) {
                                    C02M.A00(150009191);
                                    throw th;
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    }
                    c1ye.A00();
                    return false;
                } catch (Exception e3) {
                    c41231rC.A01 = C1Y5.A03;
                    throw e3;
                }
            } catch (Throwable th3) {
                th = th3;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
