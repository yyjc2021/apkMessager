package com.facebook.messaging.encryptedbackups.appjob;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.encryptedbackups.autobackup.setup.AutoBackupSetupManager;
import com.facebook.messaging.encryptedbackups.blockstore.setup.BlockStoreSetupManager;
import com.google.android.gms.common.GoogleApiAvailability;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.AnonymousClass223;
import p000X.C066807l;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C100514mk;
import p000X.C18N;
import p000X.C18O;
import p000X.C1DO;
import p000X.C1V;
import p000X.C1W;
import p000X.C22451Alr;
import p000X.C22613AoX;
import p000X.C22A;
import p000X.C22I;
import p000X.C23229AzN;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29006Dkw;
import p000X.C3OL;
import p000X.C48M;
import p000X.CLG;
import p000X.CPM;
import p000X.DHZ;
import p000X.DMU;
import p000X.EnumC100634mz;
import p000X.EnumC25999CMt;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC90164Io;
import p000X.THD;

/* loaded from: classes4.dex */
public final class DefaultEbStartupJob {
    public final Context A00;
    public final C273418w A04;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A05 = C273318u.A00(82263);
    public final C273418w A06 = C273518x.A00(67219);
    public final C273418w A01 = C273318u.A00(82329);
    public final C273418w A02 = C273518x.A00(67915);
    public final C273418w A03 = C273318u.A00(163843);

    public DefaultEbStartupJob() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A08 = C273318u.A00(68270);
        this.A07 = C273518x.A00(82187);
        this.A04 = C273518x.A00(66011);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Enum A00(FbUserSession fbUserSession, DefaultEbStartupJob defaultEbStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        AutoBackupSetupManager autoBackupSetupManager;
        if (C22451Alr.A01(20, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(defaultEbStartupJob, interfaceC09350Kg, 20);
            }
        }
        Object objA03 = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            C0M4 c0m4 = defaultEbStartupJob.A01.A00;
            c0m4.get();
            Context context = defaultEbStartupJob.A00;
            GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
            C24750yX.A0C(googleApiAvailability);
            if (googleApiAvailability.A04(context) != 0) {
                return EnumC100634mz.A07;
            }
            c0m4.get();
            autoBackupSetupManager = (AutoBackupSetupManager) AbstractC29061Hl.A06(fbUserSession, 82328);
            c22451Alr.A01 = autoBackupSetupManager;
            c22451Alr.A00 = 1;
            objA03 = autoBackupSetupManager.A03(c22451Alr);
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else if (i2 == 1) {
            autoBackupSetupManager = (AutoBackupSetupManager) c22451Alr.A01;
            C0AX.A01(objA03);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                if (C18O.A1Y(objA03, true)) {
                    return null;
                }
                return EnumC100634mz.A05;
            }
            autoBackupSetupManager = (AutoBackupSetupManager) c22451Alr.A01;
            C0AX.A01(objA03);
            if (!C18O.A1Y(objA03, false)) {
                return EnumC100634mz.A0B;
            }
            C22I c22i = new C22I();
            C22A.A01(autoBackupSetupManager.A00).A04(new DHZ(c22i, autoBackupSetupManager));
            c22451Alr.A01 = null;
            c22451Alr.A00 = 3;
            objA03 = CompletableFutureExtensionsKt.A00(c22i, c22451Alr);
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
        c22451Alr.A01 = autoBackupSetupManager;
        c22451Alr.A00 = 2;
        objA03 = CompletableFutureExtensionsKt.A00(c22i2, c22451Alr);
        if (objA03 == c0ay) {
            return c0ay;
        }
        if (!C18O.A1Y(objA03, false)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Enum A01(FbUserSession fbUserSession, DefaultEbStartupJob defaultEbStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        THD thd;
        if (C22451Alr.A01(21, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(defaultEbStartupJob, interfaceC09350Kg, 21);
            }
        }
        Object objA00 = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (!((C066807l) C273418w.A0D(defaultEbStartupJob.A03)).A00(defaultEbStartupJob.A00)) {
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

    /* JADX WARN: Removed duplicated region for block: B:47:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(FbUserSession fbUserSession, DefaultEbStartupJob defaultEbStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        if (C22613AoX.A03(47, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(defaultEbStartupJob, interfaceC09350Kg, 47);
            }
        }
        Object objA00 = c22613AoX.A03;
        Object obj = C0AY.A02;
        int i2 = c22613AoX.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c22613AoX.A01 = defaultEbStartupJob;
            c22613AoX.A02 = fbUserSession;
            c22613AoX.A00 = 1;
            objA00 = A00(fbUserSession, defaultEbStartupJob, c22613AoX);
            if (objA00 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                return C0Es.A00;
            }
            fbUserSession = (FbUserSession) c22613AoX.A02;
            defaultEbStartupJob = (DefaultEbStartupJob) c22613AoX.A01;
            C0AX.A01(objA00);
        }
        if (objA00 == null) {
            c22613AoX.A01 = null;
            c22613AoX.A02 = null;
            c22613AoX.A00 = 2;
            if (A04(fbUserSession, defaultEbStartupJob, c22613AoX) == obj) {
                return obj;
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(FbUserSession fbUserSession, DefaultEbStartupJob defaultEbStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        DMU dmu;
        String string;
        CPM cpm;
        if (C22613AoX.A03(48, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(defaultEbStartupJob, interfaceC09350Kg, 48);
            }
        }
        Object objA01 = c22613AoX.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            c22613AoX.A01 = defaultEbStartupJob;
            c22613AoX.A02 = fbUserSession;
            c22613AoX.A00 = 1;
            objA01 = A01(fbUserSession, defaultEbStartupJob, c22613AoX);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                defaultEbStartupJob = (DefaultEbStartupJob) c22613AoX.A01;
                C0AX.A01(objA01);
                cpm = (CPM) objA01;
                if (cpm instanceof C1V) {
                    if (C24750yX.areEqual(cpm, C1W.A00)) {
                        ((DMU) C273418w.A0D(defaultEbStartupJob.A07)).A05(CLG.A02);
                    }
                    return C0Es.A00;
                }
                string = ((C1V) cpm).A00;
                dmu = (DMU) C273418w.A0D(defaultEbStartupJob.A07);
                dmu.A08(string);
                return C0Es.A00;
            }
            fbUserSession = (FbUserSession) c22613AoX.A02;
            defaultEbStartupJob = (DefaultEbStartupJob) c22613AoX.A01;
            C0AX.A01(objA01);
        }
        if (objA01 != null) {
            dmu = (DMU) C273418w.A0D(defaultEbStartupJob.A07);
            string = objA01.toString();
            dmu.A08(string);
            return C0Es.A00;
        }
        c22613AoX.A01 = defaultEbStartupJob;
        c22613AoX.A02 = null;
        c22613AoX.A00 = 2;
        objA01 = A05(fbUserSession, defaultEbStartupJob, c22613AoX);
        if (objA01 == c0ay) {
            return c0ay;
        }
        cpm = (CPM) objA01;
        if (cpm instanceof C1V) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(FbUserSession fbUserSession, DefaultEbStartupJob defaultEbStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(19, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(defaultEbStartupJob, interfaceC09350Kg, 19);
            }
        }
        Object obj = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            InterfaceC90164Io interfaceC90164IoA01 = AnonymousClass223.A01(defaultEbStartupJob.A06.A00);
            C1DO c1do = C1DO.A07;
            C24750yX.A0D(c1do);
            if (C18N.A1V(c1do, interfaceC90164IoA01, 36315726617126963L)) {
                AutoBackupSetupManager autoBackupSetupManager = (AutoBackupSetupManager) AbstractC29061Hl.A06(fbUserSession, 82328);
                EnumC25999CMt enumC25999CMt = ((C100514mk) C273418w.A0D(defaultEbStartupJob.A05)).A05() ? EnumC25999CMt.A0a : EnumC25999CMt.A0b;
                c29006Dkw.A00 = 1;
                if (AutoBackupSetupManager.A00(autoBackupSetupManager, enumC25999CMt, null, c29006Dkw) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A05(FbUserSession fbUserSession, DefaultEbStartupJob defaultEbStartupJob, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(20, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(defaultEbStartupJob, interfaceC09350Kg, 20);
            }
        }
        Object obj = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        BlockStoreSetupManager blockStoreSetupManager = (BlockStoreSetupManager) AbstractC29061Hl.A06(fbUserSession, 82320);
        EnumC25999CMt enumC25999CMt = ((C100514mk) C273418w.A0D(defaultEbStartupJob.A05)).A05() ? EnumC25999CMt.A0a : EnumC25999CMt.A0b;
        c29006Dkw.A00 = 1;
        C48M c48m = BlockStoreSetupManager.A07;
        Object objA03 = blockStoreSetupManager.A03(enumC25999CMt, null, c29006Dkw, null);
        return objA03 == c0ay ? c0ay : objA03;
    }
}
