package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bmcconsiderationgrowth.plugins.considerationlogger.threadsettings.BusinessMessagingThreadSettingsLogger;
import com.facebook.messaging.msys.errorhandler.plugins.errorhandler.threadsettingerrorhandler.ThreadSettingErrorHandlerImplementation;
import com.facebook.messaging.util.launchtimeline.plugins.threadsetting.profileaccessfb4atime.ProfileAccessFB4ATimeImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.ENj */
/* loaded from: classes7.dex */
public final class C30444ENj implements InterfaceC878747m {

    /* renamed from: $t */
    public final int f1699$t;
    public final Object A00;

    public C30444ENj(Object obj, int i) {
        this.f1699$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC878747m
    public void C6m() {
        String str;
        switch (this.f1699$t) {
            case 0:
                InterfaceC78153k7 interfaceC78153k7 = ((F0B) this.A00).A07;
                if (interfaceC78153k7 != null) {
                    interfaceC78153k7.Bki(C0RG.A01);
                    return;
                }
                return;
            case 1:
                EVe eVe = (EVe) this.A00;
                InterfaceC78153k7 interfaceC78153k72 = eVe.A03;
                if (interfaceC78153k72 != null) {
                    interfaceC78153k72.Bki(C0RG.A01);
                }
                GL5 gl5 = eVe.A05;
                if (gl5 != null) {
                    GL5.A00(gl5).A00.A00.stop();
                    return;
                } else {
                    str = "contactsTabUnitLoader";
                    break;
                }
            case 2:
                return;
            case 3:
                C30605EVv c30605EVv = (C30605EVv) this.A00;
                C42301tT c42301tT = c30605EVv.A06;
                if (c42301tT != null) {
                    FbUserSession fbUserSession = c30605EVv.A02;
                    AnonymousClass066.A00(fbUserSession);
                    c42301tT.A03(fbUserSession, c30605EVv.A0J);
                    return;
                }
                return;
            default:
                C30446ENl c30446ENl = (C30446ENl) this.A00;
                int i = C30446ENl.A0E;
                FTJ ftj = c30446ENl.A02;
                if (ftj != null) {
                    G67 g67 = ftj.A00.A00;
                    C18N.A19();
                    C1YE c1ye = g67.A0B;
                    c1ye.A05("messaging.threadsettings.lifecycle.ThreadSettingsLifecycleInterfaceSpec", "onInvisible");
                    c1ye.A00();
                    return;
                }
                str = "lifecycleInterface";
                break;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x00a4 A[Catch: all -> 0x01a2, TRY_LEAVE, TryCatch #4 {all -> 0x01a2, blocks: (B:160:0x002a, B:162:0x002f, B:186:0x009b, B:183:0x0091, B:247:0x019e, B:248:0x01a1, B:187:0x009e, B:189:0x00a4, B:191:0x00c1, B:244:0x0193, B:192:0x00c4, B:194:0x00ca, B:196:0x00e1, B:197:0x00e4, B:199:0x00e8, B:219:0x0148, B:235:0x016d, B:232:0x0161, B:236:0x0170, B:238:0x0174, B:240:0x018b, B:200:0x00f4, B:202:0x00f8, B:204:0x00fe, B:218:0x0133, B:221:0x014e, B:222:0x0152, B:205:0x0103, B:207:0x0109, B:209:0x010d, B:210:0x0112, B:216:0x012b, B:213:0x0118, B:215:0x0128, B:226:0x0158, B:227:0x015b, B:229:0x015d, B:230:0x015f, B:163:0x003b, B:165:0x003f, B:167:0x0045, B:177:0x0063, B:178:0x0087, B:176:0x0060, B:168:0x004a, B:170:0x0050, B:172:0x0054, B:173:0x0059, B:180:0x008b, B:181:0x008f, B:190:0x00ac, B:242:0x0191, B:195:0x00d2, B:239:0x017c), top: B:292:0x002a, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00ca A[Catch: all -> 0x01a2, TRY_LEAVE, TryCatch #4 {all -> 0x01a2, blocks: (B:160:0x002a, B:162:0x002f, B:186:0x009b, B:183:0x0091, B:247:0x019e, B:248:0x01a1, B:187:0x009e, B:189:0x00a4, B:191:0x00c1, B:244:0x0193, B:192:0x00c4, B:194:0x00ca, B:196:0x00e1, B:197:0x00e4, B:199:0x00e8, B:219:0x0148, B:235:0x016d, B:232:0x0161, B:236:0x0170, B:238:0x0174, B:240:0x018b, B:200:0x00f4, B:202:0x00f8, B:204:0x00fe, B:218:0x0133, B:221:0x014e, B:222:0x0152, B:205:0x0103, B:207:0x0109, B:209:0x010d, B:210:0x0112, B:216:0x012b, B:213:0x0118, B:215:0x0128, B:226:0x0158, B:227:0x015b, B:229:0x015d, B:230:0x015f, B:163:0x003b, B:165:0x003f, B:167:0x0045, B:177:0x0063, B:178:0x0087, B:176:0x0060, B:168:0x004a, B:170:0x0050, B:172:0x0054, B:173:0x0059, B:180:0x008b, B:181:0x008f, B:190:0x00ac, B:242:0x0191, B:195:0x00d2, B:239:0x017c), top: B:292:0x002a, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x00e8 A[Catch: all -> 0x01a2, TRY_LEAVE, TryCatch #4 {all -> 0x01a2, blocks: (B:160:0x002a, B:162:0x002f, B:186:0x009b, B:183:0x0091, B:247:0x019e, B:248:0x01a1, B:187:0x009e, B:189:0x00a4, B:191:0x00c1, B:244:0x0193, B:192:0x00c4, B:194:0x00ca, B:196:0x00e1, B:197:0x00e4, B:199:0x00e8, B:219:0x0148, B:235:0x016d, B:232:0x0161, B:236:0x0170, B:238:0x0174, B:240:0x018b, B:200:0x00f4, B:202:0x00f8, B:204:0x00fe, B:218:0x0133, B:221:0x014e, B:222:0x0152, B:205:0x0103, B:207:0x0109, B:209:0x010d, B:210:0x0112, B:216:0x012b, B:213:0x0118, B:215:0x0128, B:226:0x0158, B:227:0x015b, B:229:0x015d, B:230:0x015f, B:163:0x003b, B:165:0x003f, B:167:0x0045, B:177:0x0063, B:178:0x0087, B:176:0x0060, B:168:0x004a, B:170:0x0050, B:172:0x0054, B:173:0x0059, B:180:0x008b, B:181:0x008f, B:190:0x00ac, B:242:0x0191, B:195:0x00d2, B:239:0x017c), top: B:292:0x002a, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0174 A[Catch: all -> 0x01a2, TRY_LEAVE, TryCatch #4 {all -> 0x01a2, blocks: (B:160:0x002a, B:162:0x002f, B:186:0x009b, B:183:0x0091, B:247:0x019e, B:248:0x01a1, B:187:0x009e, B:189:0x00a4, B:191:0x00c1, B:244:0x0193, B:192:0x00c4, B:194:0x00ca, B:196:0x00e1, B:197:0x00e4, B:199:0x00e8, B:219:0x0148, B:235:0x016d, B:232:0x0161, B:236:0x0170, B:238:0x0174, B:240:0x018b, B:200:0x00f4, B:202:0x00f8, B:204:0x00fe, B:218:0x0133, B:221:0x014e, B:222:0x0152, B:205:0x0103, B:207:0x0109, B:209:0x010d, B:210:0x0112, B:216:0x012b, B:213:0x0118, B:215:0x0128, B:226:0x0158, B:227:0x015b, B:229:0x015d, B:230:0x015f, B:163:0x003b, B:165:0x003f, B:167:0x0045, B:177:0x0063, B:178:0x0087, B:176:0x0060, B:168:0x004a, B:170:0x0050, B:172:0x0054, B:173:0x0059, B:180:0x008b, B:181:0x008f, B:190:0x00ac, B:242:0x0191, B:195:0x00d2, B:239:0x017c), top: B:292:0x002a, inners: #0, #2, #3 }] */
    @Override // p000X.InterfaceC878747m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C6q() {
        Object obj;
        Object obj2;
        long j;
        boolean zBooleanValue;
        Boolean bool;
        Object obj3;
        Boolean boolBZU;
        boolean zA0F;
        int i;
        boolean zA00;
        Boolean bool2;
        Object obj4;
        Boolean boolBZU2;
        switch (this.f1699$t) {
            case 0:
                InterfaceC78153k7 interfaceC78153k7 = ((F0B) this.A00).A07;
                if (interfaceC78153k7 != null) {
                    interfaceC78153k7.Bki(C0RG.A00);
                    return;
                }
                return;
            case 1:
                EVe eVe = (EVe) this.A00;
                InterfaceC78153k7 interfaceC78153k72 = eVe.A03;
                if (interfaceC78153k72 != null) {
                    interfaceC78153k72.Bki(C0RG.A00);
                }
                GL5 gl5 = eVe.A05;
                if (gl5 != null) {
                    gl5.A01();
                    return;
                }
                return;
            case 2:
                EVZ evz = (EVZ) this.A00;
                if (evz.getContext() != null && evz.A01 == null && evz.A02 == null) {
                    C271918d c271918dA00 = C271918d.A00(98587);
                    evz.A02 = c271918dA00;
                    if (evz.A00 != null) {
                        c271918dA00.get();
                        C24750yX.A0G(evz.A00, 0);
                        if (C18P.A1O() && C18N.A1X(C1CO.A08(), 36317607799829185L)) {
                            C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(AbstractC22356AkH.A0l(evz, 65619)), new EGR(evz, 10), AnonymousClass000.A00(219));
                            evz.A01 = c28301DrA0N;
                            c28301DrA0N.Cm1();
                        }
                    }
                }
                evz.A05 = false;
                EVZ.A01(evz);
                return;
            case 3:
                C30605EVv c30605EVv = (C30605EVv) this.A00;
                if (c30605EVv.A06 != null) {
                    ExecutorService executorService = c30605EVv.A0A;
                    if (executorService == null) {
                        executorService = (ExecutorService) C272118f.A01(16414);
                        c30605EVv.A0A = executorService;
                    }
                    executorService.execute(new HB3(c30605EVv));
                    return;
                }
                return;
            default:
                C30446ENl c30446ENl = (C30446ENl) this.A00;
                int i2 = C30446ENl.A0E;
                FTJ ftj = c30446ENl.A02;
                if (ftj == null) {
                    C24750yX.A0O("lifecycleInterface");
                    throw C0RU.createAndThrow();
                }
                G67 g67 = ftj.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = g67.A0B;
                c1ye.A05("messaging.threadsettings.lifecycle.ThreadSettingsLifecycleInterfaceSpec", "onVisible");
                try {
                    if (g67.A0J != null) {
                        obj = g67.A0J;
                        obj2 = C1Y5.A03;
                        if (obj != obj2) {
                        }
                        if (G67.A00(g67)) {
                        }
                        if (g67.A0M == null) {
                        }
                        if (g67.A0M != obj2) {
                        }
                        return;
                    }
                    atomicIntegerA15.getAndIncrement();
                    C1YE c1ye2 = g67.A0B;
                    c1ye2.A02("messaging.msys.errorhandler.errorhandler.threadsettingerrorhandler.ThreadSettingErrorHandlerImplementation");
                    try {
                        try {
                            C4H2 c4h2 = g67.A03;
                            if (c4h2 == null || (boolBZU2 = c4h2.BZU("com.facebook.messaging.msys.errorhandler.plugins.errorhandler.MsysErrorhandlerErrorhandlerKillSwitch")) == null) {
                                int i3 = C1Y5.A00;
                                zA00 = (AbstractC39541nu.A00 != i3 || (bool2 = AbstractC39541nu.A01) == null) ? AbstractC39541nu.A00(c1ye2, atomicIntegerA15, i3) : bool2.booleanValue();
                            } else {
                                zA00 = boolBZU2.booleanValue();
                            }
                            if (zA00) {
                                Context context = g67.A00;
                                LifecycleOwner lifecycleOwner = g67.A01;
                                FbUserSession fbUserSession = g67.A02;
                                AbstractC93764aE.A0j(1, context, lifecycleOwner, fbUserSession);
                                ThreadSettingErrorHandlerImplementation threadSettingErrorHandlerImplementation = new ThreadSettingErrorHandlerImplementation();
                                threadSettingErrorHandlerImplementation.A00 = context;
                                threadSettingErrorHandlerImplementation.A01 = lifecycleOwner;
                                threadSettingErrorHandlerImplementation.A02 = fbUserSession;
                                threadSettingErrorHandlerImplementation.A03 = C273318u.A00(67379);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                g67.A09 = threadSettingErrorHandlerImplementation;
                                obj4 = C1Y5.A02;
                            } else {
                                obj4 = C1Y5.A03;
                            }
                            g67.A0J = obj4;
                            C18P.A17(c1ye2);
                            obj = g67.A0J;
                            obj2 = C1Y5.A03;
                            if (obj != obj2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.msys.errorhandler.errorhandler.threadsettingerrorhandler.ThreadSettingErrorHandlerImplementation", "onVisible");
                                try {
                                    try {
                                        ThreadSettingErrorHandlerImplementation threadSettingErrorHandlerImplementation2 = g67.A09;
                                        C273418w.A0G(threadSettingErrorHandlerImplementation2.A03);
                                        new C37741k8(threadSettingErrorHandlerImplementation2.A02, threadSettingErrorHandlerImplementation2.A00).A00(threadSettingErrorHandlerImplementation2.A01);
                                        C18P.A18(c1ye);
                                    } catch (Throwable th) {
                                        th = th;
                                        if (!zA0F) {
                                            throw th;
                                        }
                                        i = 820237276;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            if (G67.A00(g67)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.business.bmcconsiderationgrowth.considerationlogger.threadsettings.BusinessMessagingThreadSettingsLogger", "onVisible");
                                BusinessMessagingThreadSettingsLogger businessMessagingThreadSettingsLogger = g67.A04;
                                ((C113065Rv) C273418w.A0D(businessMessagingThreadSettingsLogger.A02)).A01(businessMessagingThreadSettingsLogger.A01);
                                C18P.A18(c1ye);
                            }
                            if (g67.A0M == null) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye = g67.A0B;
                                c1ye.A02("messaging.util.launchtimeline.threadsetting.profileaccessfb4atime.ProfileAccessFB4ATimeImplementation");
                                try {
                                    try {
                                        C4H2 c4h22 = g67.A03;
                                        if (c4h22 == null || (boolBZU = c4h22.BZU("com.facebook.messaging.util.launchtimeline.plugins.threadsetting.UtilLaunchtimelineThreadsettingKillSwitch")) == null) {
                                            int i4 = C1Y5.A00;
                                            int i5 = FS1.A00;
                                            if (i5 != i4 || (bool = FS1.A01) == null) {
                                                if (FS1.A01 == null || i5 != i4) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A03("messaging.util.launchtimeline.threadsetting.UtilLaunchtimelineThreadsettingKillSwitch");
                                                    try {
                                                        try {
                                                            FS1.A01 = true;
                                                            FS1.A00 = i4;
                                                        } catch (Exception e2) {
                                                            throw e2;
                                                        }
                                                    } finally {
                                                        c1ye.A01();
                                                    }
                                                }
                                                zBooleanValue = FS1.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        } else {
                                            zBooleanValue = boolBZU.booleanValue();
                                        }
                                        if (zBooleanValue) {
                                            FbUserSession fbUserSession2 = g67.A02;
                                            C24750yX.A0G(fbUserSession2, 1);
                                            ProfileAccessFB4ATimeImplementation profileAccessFB4ATimeImplementation = new ProfileAccessFB4ATimeImplementation();
                                            profileAccessFB4ATimeImplementation.A00 = fbUserSession2;
                                            profileAccessFB4ATimeImplementation.A01 = C273518x.A00(82539);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            g67.A0E = profileAccessFB4ATimeImplementation;
                                            obj3 = C1Y5.A02;
                                        } else {
                                            obj3 = obj2;
                                        }
                                        g67.A0M = obj3;
                                        C18P.A17(c1ye);
                                    } catch (Exception e3) {
                                        g67.A0M = obj2;
                                        throw e3;
                                    }
                                } finally {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            }
                            if (g67.A0M != obj2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.util.launchtimeline.threadsetting.profileaccessfb4atime.ProfileAccessFB4ATimeImplementation", "onVisible");
                                ProfileAccessFB4ATimeImplementation profileAccessFB4ATimeImplementation2 = g67.A0E;
                                ((C5S9) C273418w.A0D(profileAccessFB4ATimeImplementation2.A01)).A00(profileAccessFB4ATimeImplementation2.A00);
                                C18P.A18(c1ye);
                            }
                            return;
                        } catch (Exception e4) {
                            g67.A0J = C1Y5.A03;
                            throw e4;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                    C0CT.A00(j, i);
                    throw th;
                } finally {
                    c1ye.A00();
                }
        }
    }
}
