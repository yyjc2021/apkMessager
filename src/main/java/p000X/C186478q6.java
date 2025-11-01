package p000X;

import android.content.res.Resources;
import android.database.SQLException;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import androidx.room.TriggerBasedInvalidationTracker;
import androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.encryptedbackups.appjob.IntegrityCheckStartupJob;
import com.facebook.messaging.integrity.threadlimits.plugins.core.inboxlifecyclesuspense.ThreadLimitsInboxLifecycleSuspenseListenerImplementation;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.featurelimit.inboxlifecyclesuspense.FeatureLimitsInboxLifecycleSuspenseListener;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8q6 */
/* loaded from: classes5.dex */
public final class C186478q6 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f430$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C186478q6(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f430$t = i;
        this.A02 = obj;
    }

    public static Object A00(ECS ecs, QuickPerformanceLogger quickPerformanceLogger, C5TT c5tt) {
        short s;
        if (C18N.A04(ecs) > 0 && ecs.mResultSet.getLong(0, 0) > 0) {
            quickPerformanceLogger.markerStart(392432489);
            String strA00 = AbstractC202559jC.A00(ecs.mResultSet.getInteger(0, 1));
            if (C24750yX.areEqual(strA00, "invalid")) {
                s = 3;
            } else {
                long j = ecs.mResultSet.getLong(0, 0);
                c5tt.A03(strA00, j);
                ((C208979wU) AbstractC272018e.A05(69326)).A00(strA00, j);
                s = 2;
            }
            quickPerformanceLogger.markerEnd(392432489, s);
        }
        return C0Es.A00;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        Object obj3;
        Object obj4;
        int i2;
        switch (this.f430$t) {
            case 0:
                obj2 = this.A02;
                i = 0;
                C186478q6 c186478q6 = new C186478q6(obj2, interfaceC09350Kg, i);
                c186478q6.A01 = obj;
                return c186478q6;
            case 1:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 1;
                return new C186478q6(obj3, obj4, interfaceC09350Kg, i2);
            case 2:
                obj2 = this.A02;
                i = 2;
                C186478q6 c186478q62 = new C186478q6(obj2, interfaceC09350Kg, i);
                c186478q62.A01 = obj;
                return c186478q62;
            case 3:
                C186478q6 c186478q63 = new C186478q6(interfaceC09350Kg, (Function2) this.A01);
                c186478q63.A02 = obj;
                return c186478q63;
            case 4:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 4;
                return new C186478q6(obj3, obj4, interfaceC09350Kg, i2);
            case 5:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 5;
                return new C186478q6(obj3, obj4, interfaceC09350Kg, i2);
            case 6:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 6;
                return new C186478q6(obj3, obj4, interfaceC09350Kg, i2);
            case 7:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 7;
                return new C186478q6(obj3, obj4, interfaceC09350Kg, i2);
            case 8:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 8;
                return new C186478q6(obj3, obj4, interfaceC09350Kg, i2);
            case 9:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 9;
                return new C186478q6(obj3, obj4, interfaceC09350Kg, i2);
            case 10:
                return new C186478q6(this.A02, interfaceC09350Kg, 10);
            case 11:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 11;
                return new C186478q6(obj3, obj4, interfaceC09350Kg, i2);
            default:
                return new C186478q6(this.A02, this.A01, interfaceC09350Kg, 12);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C186478q6) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:384:0x03e6, code lost:
    
        if (r2 == r7) goto L385;
     */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0316 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x04b5  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objDLx;
        C48c c48cA0A;
        C28051Cd c28051CdA01;
        InterfaceC50575Oaq interfaceC50575Oaq;
        C0AY c0ay;
        InterfaceC50575Oaq interfaceC50575Oaq2;
        Object objDLx2;
        EnumC103194s6 enumC103194s6;
        QuickPerformanceLogger quickPerformanceLogger;
        Object objA00 = obj;
        switch (this.f430$t) {
            case 0:
                Object objBSx = objA00;
                C0AY c0ay2 = C0AY.A02;
                int i = this.A00;
                try {
                    if (i == 0) {
                        C0AX.A01(objA00);
                        interfaceC50575Oaq = (InterfaceC50575Oaq) this.A01;
                        this.A01 = interfaceC50575Oaq;
                        this.A00 = 1;
                        objBSx = interfaceC50575Oaq.BSx(this);
                        if (objBSx == c0ay2) {
                            return c0ay2;
                        }
                    } else {
                        if (i != 1) {
                            C0AX.A01(objA00);
                            return objBSx;
                        }
                        interfaceC50575Oaq = (InterfaceC50575Oaq) this.A01;
                        C0AX.A01(objA00);
                    }
                    if (((Boolean) objBSx).booleanValue()) {
                        return C18170lm.A00;
                    }
                    EnumC103264sD enumC103264sD = EnumC103264sD.A03;
                    L74 l74 = new L74(this.A02, (InterfaceC09350Kg) null, 27);
                    this.A01 = null;
                    this.A00 = 2;
                    objDLx = interfaceC50575Oaq.DLx(enumC103264sD, this, l74);
                    return objDLx == c0ay2 ? c0ay2 : objDLx;
                } catch (SQLException unused) {
                    return C18170lm.A00;
                }
            case 1:
                C0AY c0ay3 = C0AY.A02;
                int i2 = this.A00;
                try {
                    if (i2 == 0) {
                        C0AX.A01(objA00);
                        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = (TriggerBasedInvalidationTracker) this.A02;
                        this.A00 = 1;
                        if (TriggerBasedInvalidationTracker.A04(triggerBasedInvalidationTracker, this) == c0ay3) {
                            return c0ay3;
                        }
                    } else {
                        if (i2 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                    }
                    return C0Es.A00;
                } finally {
                    ((Function0) this.A01).invoke();
                }
            case 2:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 == 1) {
                        interfaceC50575Oaq2 = (InterfaceC50575Oaq) this.A01;
                        C0AX.A01(objA00);
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                interfaceC50575Oaq2 = (InterfaceC50575Oaq) this.A01;
                this.A01 = interfaceC50575Oaq2;
                this.A00 = 1;
                objA00 = interfaceC50575Oaq2.BSx(this);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                if (!((Boolean) objA00).booleanValue()) {
                    C102374qG c102374qG = ((TriggerBasedInvalidationTracker) this.A02).A01;
                    ReentrantLock reentrantLock = c102374qG.A01;
                    reentrantLock.lock();
                    try {
                        EnumC103194s6[] enumC103194s6Arr = null;
                        if (c102374qG.A00) {
                            c102374qG.A00 = false;
                            long[] jArr = c102374qG.A02;
                            int length = jArr.length;
                            EnumC103194s6[] enumC103194s6Arr2 = new EnumC103194s6[length];
                            int i4 = 0;
                            boolean z = false;
                            while (i4 < length) {
                                boolean z2 = true;
                                boolean z3 = jArr[i4] > 0;
                                boolean[] zArr = c102374qG.A03;
                                if (z3 != zArr[i4]) {
                                    zArr[i4] = z3;
                                    enumC103194s6 = z3 ? EnumC103194s6.A02 : EnumC103194s6.A04;
                                } else {
                                    enumC103194s6 = EnumC103194s6.A03;
                                    z2 = z;
                                }
                                enumC103194s6Arr2[i4] = enumC103194s6;
                                i4++;
                                z = z2;
                            }
                            if (z) {
                                enumC103194s6Arr = enumC103194s6Arr2;
                            }
                        }
                        if (enumC103194s6Arr != null) {
                            EnumC103264sD enumC103264sD2 = EnumC103264sD.A03;
                            TriggerBasedInvalidationTracker$syncTriggers$2$1$1 triggerBasedInvalidationTracker$syncTriggers$2$1$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1$1(interfaceC50575Oaq2, (TriggerBasedInvalidationTracker) this.A02, null, enumC103194s6Arr);
                            this.A01 = null;
                            this.A00 = 2;
                            objDLx2 = interfaceC50575Oaq2.DLx(enumC103264sD2, this, triggerBasedInvalidationTracker$syncTriggers$2$1$1);
                            if (objDLx2 == c0ay) {
                                return c0ay;
                            }
                        }
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                return C0Es.A00;
            case 3:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                C0LZ c0lz = ((C4D0) this.A02).getCoroutineContext().get(C17K.A00);
                C24750yX.A0F(c0lz);
                C2C4 c2c4 = new C2C4();
                AbstractC42671u6.A01(C0RG.A0N, c0lz, new C22389Akp(c2c4, this.A01, null, 18), C102934rL.A00);
                while (!c2c4.BVw()) {
                    try {
                        return AbstractC102924rJ.A00(c0lz, new C44832L7p(c2c4, null, 27));
                    } catch (InterruptedException unused2) {
                    }
                }
                return c2c4.AfG();
            case 4:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) this.A02;
                C187378rg c187378rg = new C187378rg(this.A01, 0);
                this.A00 = 1;
                objDLx2 = interfaceC17500kW.collect(c187378rg, this);
                if (objDLx2 == c0ay) {
                }
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 == 1) {
                        C0AX.A01(objA00);
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                C0WC c0wc = ((AvatarConfigRepository) this.A02).A08;
                C141296jK c141296jK = new C141296jK((C141366jS) this.A01);
                this.A00 = 1;
                if (c0wc.emit(c141296jK, this) == c0ay) {
                    return c0ay;
                }
                InterfaceC12030Wt interfaceC12030Wt = ((AvatarConfigRepository) this.A02).A07;
                C141376jT c141376jT = C141376jT.A00;
                this.A00 = 2;
                objDLx2 = interfaceC12030Wt.emit(c141376jT, this);
                if (objDLx2 == c0ay) {
                }
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                InterfaceC12030Wt interfaceC12030Wt2 = ((C183598kV) this.A02).A04;
                C29673DwS c29673DwS = new C29673DwS(this.A01, 11);
                this.A00 = 1;
                objDLx2 = interfaceC12030Wt2.emit(c29673DwS, this);
                if (objDLx2 == c0ay) {
                }
                return C0Es.A00;
            case 7:
                C0AY c0ay4 = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(objA00);
                    IntegrityCheckStartupJob integrityCheckStartupJob = (IntegrityCheckStartupJob) this.A02;
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    this.A00 = 1;
                    if (IntegrityCheckStartupJob.A05(fbUserSession, integrityCheckStartupJob, this) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i8 != 1) {
                        C0AX.A01(objA00);
                        C0M4 c0m4 = ((IntegrityCheckStartupJob) this.A02).A04.A00;
                        C100514mk c100514mk = (C100514mk) c0m4.get();
                        FbSharedPreferences fbSharedPreferencesA01 = C100514mk.A01(c100514mk);
                        C28061Ce c28061Ce = C1DM.A5T;
                        int iAtr = fbSharedPreferencesA01.Atr(AbstractC462821t.A01(C100514mk.A00(c100514mk), c28061Ce), 0);
                        C48c c48cEdit = C100514mk.A01(c100514mk).edit();
                        c48cEdit.Ck8(AbstractC462821t.A01(C100514mk.A00(c100514mk), c28061Ce), iAtr + 1);
                        c48cEdit.commitImmediately();
                        C100514mk c100514mk2 = (C100514mk) c0m4.get();
                        C48c c48cEdit2 = C100514mk.A01(c100514mk2).edit();
                        c48cEdit2.CkB(AbstractC462821t.A01(C100514mk.A00(c100514mk2), C1DM.A5U), ((InterfaceC17960lN) c100514mk2.A00.A00.get()).now());
                        c48cEdit2.commitImmediately();
                        return C0Es.A00;
                    }
                    C0AX.A01(objA00);
                }
                IntegrityCheckStartupJob integrityCheckStartupJob2 = (IntegrityCheckStartupJob) this.A02;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                this.A00 = 2;
                if (IntegrityCheckStartupJob.A04(fbUserSession2, integrityCheckStartupJob2, this) == c0ay4) {
                    return c0ay4;
                }
                C0M4 c0m42 = ((IntegrityCheckStartupJob) this.A02).A04.A00;
                C100514mk c100514mk3 = (C100514mk) c0m42.get();
                FbSharedPreferences fbSharedPreferencesA012 = C100514mk.A01(c100514mk3);
                C28061Ce c28061Ce2 = C1DM.A5T;
                int iAtr2 = fbSharedPreferencesA012.Atr(AbstractC462821t.A01(C100514mk.A00(c100514mk3), c28061Ce2), 0);
                C48c c48cEdit3 = C100514mk.A01(c100514mk3).edit();
                c48cEdit3.Ck8(AbstractC462821t.A01(C100514mk.A00(c100514mk3), c28061Ce2), iAtr2 + 1);
                c48cEdit3.commitImmediately();
                C100514mk c100514mk22 = (C100514mk) c0m42.get();
                C48c c48cEdit22 = C100514mk.A01(c100514mk22).edit();
                c48cEdit22.CkB(AbstractC462821t.A01(C100514mk.A00(c100514mk22), C1DM.A5U), ((InterfaceC17960lN) c100514mk22.A00.A00.get()).now());
                c48cEdit22.commitImmediately();
                return C0Es.A00;
            case 8:
                objDLx = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(objA00);
                    MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(((ThreadLimitsInboxLifecycleSuspenseListenerImplementation) this.A02).A01, 99776);
                    PrivacyContext privacyContextA00 = ((C48272Au) ((ThreadLimitsInboxLifecycleSuspenseListenerImplementation) this.A02).A02.A00.get()).A00("264058138846505");
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                    if (!interfaceExecutorC879147rARm.CtE(new C190858yi(5, mailboxFeature, mailboxFutureImpl, privacyContextA00))) {
                        mailboxFutureImpl.cancel(false);
                    }
                    this.A00 = 1;
                    objA00 = C2C2.A00(mailboxFutureImpl, this);
                    break;
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                }
                C124655tu c124655tu = (C124655tu) ((C273418w) this.A01).A00.get();
                FbUserSession fbUserSession3 = ((ThreadLimitsInboxLifecycleSuspenseListenerImplementation) this.A02).A01;
                ECS ecs = (ECS) ((MailboxNullable) objA00).value;
                if (ecs != null) {
                    ecs.mResultSet.getCount();
                }
                C0M4 c0m43 = c124655tu.A01.A00;
                C118965iu c118965iu = (C118965iu) c0m43.get();
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession3;
                boolean z4 = fbUserSessionImpl.A04;
                if (!z4) {
                    c118965iu.A02(fbUserSessionImpl.A00);
                }
                if (ecs != null && ecs.mResultSet.getCount() != 0) {
                    C0K4 c0k4 = c124655tu.A02;
                    ((QuickPerformanceLogger) c0k4.getValue()).markerStart(392431807);
                    int iA04 = C18N.A04(ecs);
                    for (int i10 = 0; i10 < iA04; i10++) {
                        int i11 = (int) ecs.mResultSet.getLong(i10, 1);
                        if (AbstractC93744aC.A0h(EnumC134146Rn.A00, i11) != null) {
                            long j = ecs.mResultSet.getLong(i10, 0);
                            Long nullableLong = ecs.mResultSet.getNullableLong(i10, 2);
                            Long nullableLong2 = ecs.mResultSet.getNullableLong(i10, 3);
                            Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(i10, 4);
                            if (nullableBoolean == null) {
                                nullableBoolean = false;
                            }
                            if (!nullableBoolean.booleanValue() || nullableLong2 == null) {
                                C118965iu c118965iu2 = (C118965iu) c0m43.get();
                                if (!z4) {
                                    String str = fbUserSessionImpl.A00;
                                    c48cA0A = C273418w.A0A(c118965iu2.A01);
                                    c48cA0A.Ck8(AbstractC118975iv.A01(str, j), i11);
                                    c28051CdA01 = AbstractC118975iv.A01(str, j);
                                    c48cA0A.CkB(C18O.A0K(c28051CdA01, "/expiration_time"), nullableLong == null ? nullableLong.longValue() : Long.MAX_VALUE);
                                    c48cA0A.commit();
                                }
                            } else {
                                C118965iu c118965iu3 = (C118965iu) c0m43.get();
                                long jLongValue = nullableLong2.longValue();
                                if (!z4) {
                                    String str2 = fbUserSessionImpl.A00;
                                    c48cA0A = C273418w.A0A(c118965iu3.A01);
                                    c48cA0A.Ck8(AbstractC118975iv.A00(str2, jLongValue), i11);
                                    c28051CdA01 = AbstractC118975iv.A00(str2, jLongValue);
                                    c48cA0A.CkB(C18O.A0K(c28051CdA01, "/expiration_time"), nullableLong == null ? nullableLong.longValue() : Long.MAX_VALUE);
                                    c48cA0A.commit();
                                }
                            }
                        }
                    }
                    ((QuickPerformanceLogger) c0k4.getValue()).markerEnd(392431807, (short) 2);
                }
                return C0Es.A00;
            case 9:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                C136386aP c136386aP = (C136386aP) this.A02;
                FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                C24750yX.A0G(fbUserSession4, 0);
                ((C58342jQ) c136386aP.A00.A00.get()).A0T(fbUserSession4, AbstractC464322m.A0C, C119395k1.class);
                return C0Es.A00;
            case 10:
                C0AY c0ay5 = C0AY.A02;
                int i12 = this.A00;
                if (i12 == 0) {
                    C0AX.A01(objA00);
                    quickPerformanceLogger = (QuickPerformanceLogger) (((MobileConfigUnsafeContext) C461821h.A00((C461821h) ((FeatureLimitsInboxLifecycleSuspenseListener) this.A02).A02.A00.get())).Ac4(36317461771727381L) ? C272118f.A01(16494) : new AnonymousClass053());
                    C48272Au c48272Au = (C48272Au) C272118f.A01(68574);
                    MailboxFeature mailboxFeature2 = (MailboxFeature) AbstractC29061Hl.A06(((FeatureLimitsInboxLifecycleSuspenseListener) this.A02).A01, 98356);
                    PrivacyContext privacyContextA002 = c48272Au.A00("631623624109513");
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                    if (!interfaceExecutorC879147rARm2.CtE(new C56253Rz5(9, mailboxFeature2, mailboxFutureImpl2, privacyContextA002))) {
                        mailboxFutureImpl2.cancel(false);
                    }
                    this.A01 = quickPerformanceLogger;
                    this.A00 = 1;
                    objA00 = C2C2.A00(mailboxFutureImpl2, this);
                    if (objA00 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    quickPerformanceLogger = (QuickPerformanceLogger) this.A01;
                    C0AX.A01(objA00);
                }
                ECS ecs2 = (ECS) ((MailboxNullable) objA00).value;
                if (ecs2 != null) {
                    ecs2.mResultSet.getCount();
                }
                C5TT c5tt = (C5TT) C272118f.A01(67604);
                c5tt.A02();
                if (ecs2 != null) {
                    return A00(ecs2, quickPerformanceLogger, c5tt);
                }
                return C0Es.A00;
            case 11:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                C176448Lr c176448Lr = ((C176438Lq) this.A02).A05;
                C185568o1 c185568o1 = (C185568o1) this.A01;
                C24750yX.A0G(c185568o1, 0);
                Uri uriA00 = c185568o1.A01;
                if (uriA00 == null) {
                    Resources resources = c176448Lr.A03.getResources();
                    C24750yX.A0C(resources);
                    uriA00 = AbstractC185588o4.A00(resources, c185568o1.A00);
                }
                Ringtone ringtone = RingtoneManager.getRingtone(c176448Lr.A03, uriA00);
                if (ringtone != null) {
                    c176448Lr.A09.set(true);
                    c176448Lr.A02 = uriA00;
                    c176448Lr.A01 = ringtone;
                    ringtone.setLooping(true);
                    if (c176448Lr.A04.getRingerMode() == 1) {
                        c176448Lr.A05.postDelayed(c176448Lr.A07, 450L);
                    }
                    ringtone.play();
                }
                return C0Es.A00;
            default:
                C0AY c0ay6 = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                InterfaceC17500kW interfaceC17500kW2 = ((C6CP) ((C273418w) this.A01).A00.get()).A02;
                C22416AlG c22416AlG = new C22416AlG(this.A02, null, 36);
                this.A00 = 1;
                if (C0B1.A00(this, c22416AlG, interfaceC17500kW2) == c0ay6) {
                    return c0ay6;
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C186478q6(InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        super(2, interfaceC09350Kg);
        this.f430$t = 3;
        this.A01 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C186478q6(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f430$t = i;
        this.A02 = obj;
        this.A01 = obj2;
    }
}
