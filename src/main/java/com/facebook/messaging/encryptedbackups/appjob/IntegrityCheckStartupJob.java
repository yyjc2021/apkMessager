package com.facebook.messaging.encryptedbackups.appjob;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.encryptedbackups.autobackup.setup.AutoBackupSetupManager;
import com.facebook.messaging.encryptedbackups.blockstore.setup.BlockStoreSetupManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.Map;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC462821t;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass223;
import p000X.C03R;
import p000X.C066807l;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C100514mk;
import p000X.C105194wj;
import p000X.C158747cU;
import p000X.C186458q2;
import p000X.C18N;
import p000X.C18O;
import p000X.C1DM;
import p000X.C1DO;
import p000X.C21n;
import p000X.C22451Alr;
import p000X.C22712AqD;
import p000X.C22A;
import p000X.C22I;
import p000X.C23229AzN;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C3OL;
import p000X.C462121l;
import p000X.C48M;
import p000X.C93844aN;
import p000X.CP8;
import p000X.DHZ;
import p000X.EnumC100634mz;
import p000X.EnumC25935CKh;
import p000X.EnumC25999CMt;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC90164Io;
import p000X.THD;

/* loaded from: classes4.dex */
public final class IntegrityCheckStartupJob {
    public final C273418w A03;
    public final C273418w A06;
    public final Context A07;
    public final C273418w A04 = C273318u.A00(82263);
    public final C273418w A05 = C273518x.A00(67219);
    public final C273418w A00 = C273318u.A00(82329);
    public final C273418w A01 = C273518x.A00(67915);
    public final C273418w A02 = C273318u.A00(163843);

    public IntegrityCheckStartupJob() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A07 = contextA00;
        this.A03 = C273518x.A00(131160);
        this.A06 = C273318u.A00(68270);
    }

    private final EnumC100634mz A00() {
        C0M4 c0m4 = this.A04.A00;
        C100514mk c100514mk = (C100514mk) c0m4.get();
        long jAtr = C100514mk.A01(c100514mk).Atr(AbstractC462821t.A01(C100514mk.A00(c100514mk), C1DM.A5T), 0);
        C0M4 c0m42 = this.A05.A00;
        InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) c0m42.get()).A06();
        C1DO c1do = C1DO.A07;
        C24750yX.A0D(c1do);
        if (jAtr >= ((MobileConfigUnsafeContext) interfaceC90164IoA06).AxU(c1do, 36597201592651472L)) {
            return EnumC100634mz.A0C;
        }
        long jNow = ((InterfaceC17960lN) this.A03.A00.get()).now();
        C100514mk c100514mk2 = (C100514mk) c0m4.get();
        if (jNow - C100514mk.A01(c100514mk2).AxM(AbstractC462821t.A01(C100514mk.A00(c100514mk2), C1DM.A5U), 0L) <= ((MobileConfigUnsafeContext) ((AnonymousClass223) c0m42.get()).A06()).AxU(c1do, 36597201592717009L) * 60 * 1000) {
            return EnumC100634mz.A08;
        }
        if (((C462121l) C273418w.A0D(this.A01)).A01() != C21n.A04) {
            return EnumC100634mz.A03;
        }
        if (((C105194wj) C273418w.A0D(this.A06)).A00(this.A07)) {
            return null;
        }
        return EnumC100634mz.A09;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Enum A01(FbUserSession fbUserSession, IntegrityCheckStartupJob integrityCheckStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        C158747cU c158747cU;
        if (C22451Alr.A01(23, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(integrityCheckStartupJob, interfaceC09350Kg, 23);
            }
        }
        Object objA04 = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(objA04);
            InterfaceC90164Io interfaceC90164IoA01 = AnonymousClass223.A01(integrityCheckStartupJob.A05.A00);
            C1DO c1do = C1DO.A07;
            C24750yX.A0D(c1do);
            if (C18N.A1V(c1do, interfaceC90164IoA01, 36315726619093062L)) {
                AutoBackupSetupManager autoBackupSetupManager = (AutoBackupSetupManager) AbstractC29061Hl.A06(fbUserSession, 82328);
                c158747cU = (C158747cU) AbstractC272018e.A05(82237);
                EnumC25999CMt enumC25999CMt = EnumC25999CMt.A0Z;
                C0M4 c0m4 = c158747cU.A01.A00;
                UserFlowLogger userFlowLogger = (UserFlowLogger) c0m4.get();
                long j = c158747cU.A00;
                String string = enumC25999CMt.toString();
                userFlowLogger.flowStartIfNotOngoing(j, new UserFlowConfig(string, false));
                ((UserFlowLogger) c0m4.get()).flowAnnotateWithCrucialData(j, "ENTRY_POINT", string);
                c22451Alr.A01 = c158747cU;
                c22451Alr.A00 = 1;
                objA04 = autoBackupSetupManager.A04(c22451Alr);
                if (objA04 == c0ay) {
                    return c0ay;
                }
            }
            return EnumC100634mz.A05;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        c158747cU = (C158747cU) c22451Alr.A01;
        C0AX.A01(objA04);
        CP8 cp8 = (CP8) objA04;
        if (cp8 instanceof C93844aN) {
            int iOrdinal = ((EnumC25935CKh) ((C93844aN) cp8).A00).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
                AbstractC93744aC.A0O(c158747cU.A01).flowEndFail(c158747cU.A00, "FAILURE_INVALID_RECOVERY_CODE", null);
                return null;
            }
            c158747cU.AV3("EXTEND_TTL_SUCCESS");
            AbstractC93744aC.A0O(c158747cU.A01).flowEndSuccess(c158747cU.A00);
        } else {
            AbstractC93744aC.A0O(c158747cU.A01).flowEndFail(c158747cU.A00, "EXTEND_TTL_FAILURE", null);
        }
        return EnumC100634mz.A05;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Enum A02(FbUserSession fbUserSession, IntegrityCheckStartupJob integrityCheckStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        THD thd;
        if (C22451Alr.A01(24, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(integrityCheckStartupJob, interfaceC09350Kg, 24);
            }
        }
        Object objA00 = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (!((C066807l) C273418w.A0D(integrityCheckStartupJob.A02)).A00(integrityCheckStartupJob.A07)) {
                return EnumC100634mz.A02;
            }
            thd = (THD) AbstractC29061Hl.A06(fbUserSession, 163940);
            C22I c22iA02 = thd.A02();
            c22451Alr.A01 = thd;
            c22451Alr.A00 = 1;
            objA00 = CompletableFutureExtensionsKt.A00(c22iA02, c22451Alr);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                if (objA00 instanceof C23229AzN) {
                    return null;
                }
                return EnumC100634mz.A06;
            }
            thd = (THD) c22451Alr.A01;
            C0AX.A01(objA00);
        }
        String str = (String) objA00;
        if (str == null) {
            return EnumC100634mz.A0A;
        }
        C22I c22iA04 = thd.A04(str);
        c22451Alr.A01 = null;
        c22451Alr.A00 = 2;
        objA00 = CompletableFutureExtensionsKt.A01(c22iA04, c22451Alr);
        if (objA00 == c0ay) {
            return c0ay;
        }
        if (objA00 instanceof C23229AzN) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0100 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(FbUserSession fbUserSession, IntegrityCheckStartupJob integrityCheckStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        AutoBackupSetupManager autoBackupSetupManager;
        if (C22712AqD.A02(10, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(integrityCheckStartupJob, interfaceC09350Kg, 10);
            }
        }
        Object objA03 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            C0M4 c0m4 = integrityCheckStartupJob.A00.A00;
            c0m4.get();
            Context context = integrityCheckStartupJob.A07;
            GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
            C24750yX.A0C(googleApiAvailability);
            if (googleApiAvailability.A04(context) != 0) {
                return EnumC100634mz.A07;
            }
            c0m4.get();
            autoBackupSetupManager = (AutoBackupSetupManager) AbstractC29061Hl.A06(fbUserSession, 82328);
            c22712AqD.A01 = integrityCheckStartupJob;
            c22712AqD.A02 = fbUserSession;
            c22712AqD.A03 = autoBackupSetupManager;
            c22712AqD.A00 = 1;
            objA03 = autoBackupSetupManager.A03(c22712AqD);
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else if (i2 == 1) {
            autoBackupSetupManager = (AutoBackupSetupManager) c22712AqD.A03;
            fbUserSession = (FbUserSession) c22712AqD.A02;
            integrityCheckStartupJob = (IntegrityCheckStartupJob) c22712AqD.A01;
            C0AX.A01(objA03);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return objA03;
                }
                fbUserSession = (FbUserSession) c22712AqD.A02;
                integrityCheckStartupJob = (IntegrityCheckStartupJob) c22712AqD.A01;
                C0AX.A01(objA03);
                if (C18O.A1Y(objA03, true)) {
                    return null;
                }
                c22712AqD.A01 = null;
                c22712AqD.A02 = null;
                c22712AqD.A00 = 4;
                Enum enumA01 = A01(fbUserSession, integrityCheckStartupJob, c22712AqD);
                return enumA01 == c0ay ? c0ay : enumA01;
            }
            autoBackupSetupManager = (AutoBackupSetupManager) c22712AqD.A03;
            fbUserSession = (FbUserSession) c22712AqD.A02;
            integrityCheckStartupJob = (IntegrityCheckStartupJob) c22712AqD.A01;
            C0AX.A01(objA03);
            if (!C18O.A1Y(objA03, false)) {
                return EnumC100634mz.A0B;
            }
            C22I c22i = new C22I();
            C22A.A01(autoBackupSetupManager.A00).A04(new DHZ(c22i, autoBackupSetupManager));
            c22712AqD.A01 = integrityCheckStartupJob;
            c22712AqD.A02 = fbUserSession;
            c22712AqD.A03 = null;
            c22712AqD.A00 = 3;
            objA03 = CompletableFutureExtensionsKt.A00(c22i, c22712AqD);
            if (objA03 == c0ay) {
                return c0ay;
            }
            if (C18O.A1Y(objA03, true)) {
            }
        }
        if (!C18O.A1Y(objA03, false)) {
            return EnumC100634mz.A04;
        }
        C22I c22i2 = new C22I();
        C22A.A01(autoBackupSetupManager.A00).A04(new C3OL(c22i2, 2));
        c22712AqD.A01 = integrityCheckStartupJob;
        c22712AqD.A02 = fbUserSession;
        c22712AqD.A03 = autoBackupSetupManager;
        c22712AqD.A00 = 2;
        objA03 = CompletableFutureExtensionsKt.A00(c22i2, c22712AqD);
        if (objA03 == c0ay) {
            return c0ay;
        }
        if (!C18O.A1Y(objA03, false)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(FbUserSession fbUserSession, IntegrityCheckStartupJob integrityCheckStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C186458q2 c186458q2;
        if (C186458q2.A00(4, interfaceC09350Kg)) {
            c186458q2 = (C186458q2) interfaceC09350Kg;
            int i = c186458q2.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186458q2.A00 = i - Integer.MIN_VALUE;
            } else {
                c186458q2 = new C186458q2(integrityCheckStartupJob, interfaceC09350Kg, 4);
            }
        }
        Object objA03 = c186458q2.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c186458q2.A00;
        if (i2 == 0) {
            if (objA03 instanceof C0AK) {
                C0AX.A01(objA03);
            }
            InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) integrityCheckStartupJob.A05.A00.get()).A06();
            C1DO c1do = C1DO.A07;
            C24750yX.A0D(c1do);
            if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 36315726617323573L) && integrityCheckStartupJob.A00() == null) {
                c186458q2.A01 = integrityCheckStartupJob;
                c186458q2.A02 = fbUserSession;
                c186458q2.A00 = 1;
                objA03 = A03(fbUserSession, integrityCheckStartupJob, c186458q2);
                if (objA03 == c0ay) {
                    return c0ay;
                }
                if (objA03 == null) {
                }
            }
        } else if (i2 == 1) {
            fbUserSession = (FbUserSession) c186458q2.A02;
            integrityCheckStartupJob = (IntegrityCheckStartupJob) c186458q2.A01;
            C0AX.A01(objA03);
            if (objA03 == null) {
                c186458q2.A01 = null;
                c186458q2.A02 = null;
                c186458q2.A00 = 2;
                if (A06(fbUserSession, integrityCheckStartupJob, c186458q2) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA03);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A05(FbUserSession fbUserSession, IntegrityCheckStartupJob integrityCheckStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C186458q2 c186458q2;
        if (C186458q2.A00(5, interfaceC09350Kg)) {
            c186458q2 = (C186458q2) interfaceC09350Kg;
            int i = c186458q2.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186458q2.A00 = i - Integer.MIN_VALUE;
            } else {
                c186458q2 = new C186458q2(integrityCheckStartupJob, interfaceC09350Kg, 5);
            }
        }
        Object objA02 = c186458q2.A03;
        Object obj = C0AY.A02;
        int i2 = c186458q2.A00;
        if (i2 == 0) {
            if (objA02 instanceof C0AK) {
                C0AX.A01(objA02);
            }
            InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) integrityCheckStartupJob.A05.A00.get()).A06();
            C1DO c1do = C1DO.A07;
            C24750yX.A0D(c1do);
            if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 36315726616078380L) && integrityCheckStartupJob.A00() == null) {
                c186458q2.A01 = integrityCheckStartupJob;
                c186458q2.A02 = fbUserSession;
                c186458q2.A00 = 1;
                objA02 = A02(fbUserSession, integrityCheckStartupJob, c186458q2);
                if (objA02 == obj) {
                    return obj;
                }
                if (objA02 == null) {
                }
            }
        } else if (i2 == 1) {
            fbUserSession = (FbUserSession) c186458q2.A02;
            integrityCheckStartupJob = (IntegrityCheckStartupJob) c186458q2.A01;
            C0AX.A01(objA02);
            if (objA02 == null) {
                c186458q2.A01 = null;
                c186458q2.A02 = null;
                c186458q2.A00 = 2;
                if (A07(fbUserSession, integrityCheckStartupJob, c186458q2) == obj) {
                    return obj;
                }
            }
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA02);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A06(FbUserSession fbUserSession, IntegrityCheckStartupJob integrityCheckStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        if (C22451Alr.A01(25, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(integrityCheckStartupJob, interfaceC09350Kg, 25);
            }
        }
        Object obj = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C0M4 c0m4 = integrityCheckStartupJob.A04.A00;
            C100514mk c100514mk = (C100514mk) c0m4.get();
            C03R c03rA17 = C18N.A17("APPJOB_RETRY_COUNT", String.valueOf(C100514mk.A01(c100514mk).Atr(AbstractC462821t.A01(C100514mk.A00(c100514mk), C1DM.A5T), 0)));
            C100514mk c100514mk2 = (C100514mk) c0m4.get();
            Map mapA0y = AbstractC93754aD.A0y("APPJOB_ATTEMPTED", String.valueOf(C100514mk.A01(c100514mk2).Ac7(AbstractC462821t.A01(C100514mk.A00(c100514mk2), C1DM.A5S), false)), c03rA17);
            InterfaceC90164Io interfaceC90164IoA01 = AnonymousClass223.A01(integrityCheckStartupJob.A05.A00);
            C1DO c1do = C1DO.A07;
            C24750yX.A0D(c1do);
            if (C18N.A1V(c1do, interfaceC90164IoA01, 36315726617126963L)) {
                AutoBackupSetupManager autoBackupSetupManager = (AutoBackupSetupManager) AbstractC29061Hl.A06(fbUserSession, 82328);
                EnumC25999CMt enumC25999CMt = EnumC25999CMt.A0Z;
                c22451Alr.A01 = integrityCheckStartupJob;
                c22451Alr.A00 = 1;
                if (AutoBackupSetupManager.A00(autoBackupSetupManager, enumC25999CMt, mapA0y, c22451Alr) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            integrityCheckStartupJob = (IntegrityCheckStartupJob) c22451Alr.A01;
            C0AX.A01(obj);
        }
        C100514mk c100514mk3 = (C100514mk) C273418w.A0D(integrityCheckStartupJob.A04);
        C100514mk.A02(c100514mk3, C100514mk.A01(c100514mk3).edit(), C1DM.A5S, true);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A07(FbUserSession fbUserSession, IntegrityCheckStartupJob integrityCheckStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        if (C22451Alr.A01(26, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(integrityCheckStartupJob, interfaceC09350Kg, 26);
            }
        }
        Object obj = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C0M4 c0m4 = integrityCheckStartupJob.A04.A00;
            C100514mk c100514mk = (C100514mk) c0m4.get();
            C03R c03rA17 = C18N.A17("APPJOB_RETRY_COUNT", String.valueOf(C100514mk.A01(c100514mk).Atr(AbstractC462821t.A01(C100514mk.A00(c100514mk), C1DM.A5T), 0)));
            C100514mk c100514mk2 = (C100514mk) c0m4.get();
            Map mapA0y = AbstractC93754aD.A0y("APPJOB_ATTEMPTED", String.valueOf(C100514mk.A01(c100514mk2).Ac7(AbstractC462821t.A01(C100514mk.A00(c100514mk2), C1DM.A5S), false)), c03rA17);
            BlockStoreSetupManager blockStoreSetupManager = (BlockStoreSetupManager) AbstractC29061Hl.A06(fbUserSession, 82320);
            EnumC25999CMt enumC25999CMt = EnumC25999CMt.A0Z;
            c22451Alr.A01 = integrityCheckStartupJob;
            c22451Alr.A00 = 1;
            C48M c48m = BlockStoreSetupManager.A07;
            if (blockStoreSetupManager.A03(enumC25999CMt, mapA0y, c22451Alr, null) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            integrityCheckStartupJob = (IntegrityCheckStartupJob) c22451Alr.A01;
            C0AX.A01(obj);
        }
        C100514mk c100514mk3 = (C100514mk) C273418w.A0D(integrityCheckStartupJob.A04);
        C100514mk.A02(c100514mk3, C100514mk.A01(c100514mk3).edit(), C1DM.A5S, true);
        return C0Es.A00;
    }
}
