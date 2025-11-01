package com.facebook.messaging.encryptedbackups.autobackup.restore;

import android.content.Context;
import com.encryptedbackups.statemanager.model.WrongRecoveryCodeException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.google.android.gms.common.GoogleApiAvailability;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0WC;
import p000X.C21y;
import p000X.C22A;
import p000X.C22I;
import p000X.C23227AzL;
import p000X.C24750yX;
import p000X.C26369CcL;
import p000X.C27590CyB;
import p000X.C29006Dkw;
import p000X.C29007Dkx;
import p000X.C30851Pw;
import p000X.C93844aN;
import p000X.CK7;
import p000X.CKP;
import p000X.CLS;
import p000X.CP8;
import p000X.D9G;
import p000X.DMP;
import p000X.DMR;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class AutoBackupRestoreManager {
    public Context A00;
    public C22A A01;
    public FbUserSession A02;
    public C30851Pw A03;
    public C26369CcL A04;
    public DMP A05;
    public C27590CyB A06;
    public D9G A07;
    public DMR A08;
    public C21y A09;
    public C0WC A0A;
    public boolean A0B;

    /* JADX WARN: Removed duplicated region for block: B:40:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(AutoBackupRestoreManager autoBackupRestoreManager, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(21, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(autoBackupRestoreManager, interfaceC09350Kg, 21);
            }
        }
        Object objA01 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C22I c22iA01 = C22A.A01(autoBackupRestoreManager.A01);
            c29006DkwA00.A00 = 1;
            objA01 = CompletableFutureExtensionsKt.A01(c22iA01, c29006DkwA00);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        CP8 cp8 = (CP8) objA01;
        if (cp8 instanceof C93844aN) {
            return ((C93844aN) cp8).A00;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(AutoBackupRestoreManager autoBackupRestoreManager, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(22, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(autoBackupRestoreManager, interfaceC09350Kg, 22);
            }
        }
        Object objA01 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C22I c22iA08 = autoBackupRestoreManager.A01.A08();
            c29006DkwA00.A00 = 1;
            objA01 = CompletableFutureExtensionsKt.A01(c22iA08, c29006DkwA00);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        CP8 cp8 = (CP8) objA01;
        if (cp8 instanceof C93844aN) {
            return ((C93844aN) cp8).A00;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum A02(InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        AutoBackupRestoreManager autoBackupRestoreManager;
        String str;
        D9G d9g;
        String str2;
        CP8 cp8;
        if (C29007Dkx.A03(0, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 0);
            }
        }
        Object objA01 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            C0WC c0wc = this.A0A;
            while (!c0wc.AH4(c0wc.getValue(), CK7.A04)) {
            }
            Context context = this.A00;
            C24750yX.A0G(context, 0);
            GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
            C24750yX.A0C(googleApiAvailability);
            if (!(googleApiAvailability.A04(context) == 0)) {
                while (!c0wc.AH4(c0wc.getValue(), CK7.A02)) {
                }
                D9G d9g2 = this.A07;
                if (d9g2 != null) {
                    d9g2.A04("DEVICE_NOT_SUPPORTED");
                }
                return CKP.A0A;
            }
            c29007Dkx.A01 = this;
            c29007Dkx.A00 = 1;
            objA01 = A01(this, c29007Dkx);
            if (objA01 == c0ay) {
                return c0ay;
            }
            autoBackupRestoreManager = this;
        } else if (i2 == 1) {
            autoBackupRestoreManager = (AutoBackupRestoreManager) c29007Dkx.A01;
            C0AX.A01(objA01);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                str2 = (String) c29007Dkx.A02;
                autoBackupRestoreManager = (AutoBackupRestoreManager) c29007Dkx.A01;
                C0AX.A01(objA01);
                cp8 = (CP8) objA01;
                if (!(cp8 instanceof C93844aN)) {
                    C0WC c0wc2 = autoBackupRestoreManager.A0A;
                    while (!c0wc2.AH4(c0wc2.getValue(), CK7.A06)) {
                    }
                    return CKP.A02;
                }
                if (!(cp8 instanceof C23227AzL) || !(((C23227AzL) cp8).A00 instanceof WrongRecoveryCodeException)) {
                    C0WC c0wc3 = autoBackupRestoreManager.A0A;
                    while (!c0wc3.AH4(c0wc3.getValue(), CK7.A02)) {
                    }
                    D9G d9g3 = autoBackupRestoreManager.A07;
                    if (d9g3 != null) {
                        d9g3.A04("FAILED_ADD_DEVICE");
                    }
                    return CKP.A03;
                }
                C0WC c0wc4 = autoBackupRestoreManager.A0A;
                while (!c0wc4.AH4(c0wc4.getValue(), CK7.A02)) {
                }
                autoBackupRestoreManager.A06.A01(str2);
                D9G d9g4 = autoBackupRestoreManager.A07;
                if (d9g4 != null) {
                    d9g4.A04("WRONG_CODE");
                }
                return CKP.A04;
            }
            autoBackupRestoreManager = (AutoBackupRestoreManager) c29007Dkx.A01;
            C0AX.A01(objA01);
            str = (String) objA01;
            if (str != null || str.length() == 0) {
                d9g = autoBackupRestoreManager.A07;
                if (d9g != null) {
                    d9g.A04("FAILED_TPID_FETCH");
                }
                return CKP.A06;
            }
            String strA00 = autoBackupRestoreManager.A06.A00(str);
            if (strA00 == null) {
                C0WC c0wc5 = autoBackupRestoreManager.A0A;
                while (!c0wc5.AH4(c0wc5.getValue(), CK7.A05)) {
                }
                D9G d9g5 = autoBackupRestoreManager.A07;
                if (d9g5 != null) {
                    d9g5.A04("NO_CODE");
                }
                return CKP.A07;
            }
            C22I c22iA0E = autoBackupRestoreManager.A01.A0E(CLS.A07, strA00, autoBackupRestoreManager.A03.A03(), null, null);
            C29007Dkx.A00(autoBackupRestoreManager, str, c29007Dkx, 3);
            Object objA012 = CompletableFutureExtensionsKt.A01(c22iA0E, c29007Dkx);
            if (objA012 == c0ay) {
                return c0ay;
            }
            str2 = str;
            objA01 = objA012;
            cp8 = (CP8) objA01;
            if (!(cp8 instanceof C93844aN)) {
            }
        }
        if (objA01 == null) {
            C0WC c0wc6 = autoBackupRestoreManager.A0A;
            while (!c0wc6.AH4(c0wc6.getValue(), CK7.A02)) {
            }
            D9G d9g6 = autoBackupRestoreManager.A07;
            if (d9g6 != null) {
                d9g6.A04("OPT_OUT_STATUS_UNAVAILABLE");
            }
            return CKP.A09;
        }
        if (!objA01.equals(false)) {
            C0WC c0wc7 = autoBackupRestoreManager.A0A;
            while (!c0wc7.AH4(c0wc7.getValue(), CK7.A02)) {
            }
            D9G d9g7 = autoBackupRestoreManager.A07;
            if (d9g7 != null) {
                d9g7.A04("OPTED_OUT");
            }
            return CKP.A08;
        }
        c29007Dkx.A01 = autoBackupRestoreManager;
        c29007Dkx.A00 = 2;
        objA01 = A00(autoBackupRestoreManager, c29007Dkx);
        if (objA01 == c0ay) {
            return c0ay;
        }
        str = (String) objA01;
        if (str != null) {
        }
        d9g = autoBackupRestoreManager.A07;
        if (d9g != null) {
        }
        return CKP.A06;
    }
}
