package com.facebook.messaging.encryptedbackups.appjob;

import android.content.Context;
import com.encryptedbackups.statemanager.model.WrongRecoveryCodeException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.encryptedbackups.autobackup.restore.AutoBackupRestoreManager;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.AnonymousClass223;
import p000X.C066807l;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C18N;
import p000X.C19p;
import p000X.C1DO;
import p000X.C22451Alr;
import p000X.C22613AoX;
import p000X.C22I;
import p000X.C23227AzL;
import p000X.C23229AzN;
import p000X.C23230AzO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C30851Pw;
import p000X.C93844aN;
import p000X.CK7;
import p000X.CKP;
import p000X.CLF;
import p000X.CP8;
import p000X.CP9;
import p000X.D8b;
import p000X.DMQ;
import p000X.DMR;
import p000X.EnumC105244wp;
import p000X.EnumC25999CMt;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC90164Io;
import p000X.THD;

/* loaded from: classes4.dex */
public final class EncryptedBackupsAutoRestoreStartupJob {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A03;
    public final C273418w A09;
    public final C273418w A06 = C273518x.A00(67219);
    public final C273418w A02 = C273318u.A00(82265);
    public final C273418w A08 = C273318u.A00(67914);
    public final C273418w A04 = C273518x.A00(67915);
    public final C273418w A05 = C273518x.A00(131160);
    public final C273418w A07 = C273318u.A00(68270);

    public EncryptedBackupsAutoRestoreStartupJob() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A03 = C273318u.A00(67394);
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        this.A01 = fbUserSessionA02;
        this.A09 = AbstractC29061Hl.A02(fbUserSessionA02, 82163);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum A00(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        EncryptedBackupsAutoRestoreStartupJob encryptedBackupsAutoRestoreStartupJob;
        if (C22451Alr.A01(22, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(this, interfaceC09350Kg, 22);
            }
        }
        Object objA02 = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            InterfaceC90164Io interfaceC90164IoA01 = AnonymousClass223.A01(this.A06.A00);
            C1DO c1do = C1DO.A07;
            C24750yX.A0D(c1do);
            if (!C18N.A1V(c1do, interfaceC90164IoA01, 36315726617192500L)) {
                return EnumC105244wp.A0F;
            }
            AutoBackupRestoreManager autoBackupRestoreManager = (AutoBackupRestoreManager) AbstractC29061Hl.A06(this.A01, 82327);
            if (autoBackupRestoreManager.A0A.getValue() == CK7.A04) {
                return EnumC105244wp.A0E;
            }
            c22451Alr.A01 = this;
            c22451Alr.A00 = 1;
            objA02 = autoBackupRestoreManager.A02(c22451Alr);
            if (objA02 == c0ay) {
                return c0ay;
            }
            encryptedBackupsAutoRestoreStartupJob = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            encryptedBackupsAutoRestoreStartupJob = (EncryptedBackupsAutoRestoreStartupJob) c22451Alr.A01;
            C0AX.A01(objA02);
        }
        CKP ckp = (CKP) objA02;
        if (ckp == CKP.A02) {
            DMR dmr = (DMR) C272118f.A01(82196);
            C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
            FbUserSession fbUserSession = encryptedBackupsAutoRestoreStartupJob.A01;
            dmr.A04(EnumC25999CMt.A0Z, C0RG.A01);
            dmr.A09(c30851Pw.A03());
            Integer num = C0RG.A15;
            dmr.A00(fbUserSession, num);
            dmr.A06(num);
        }
        C24750yX.A0G(ckp, 0);
        switch (ckp.ordinal()) {
            case 0:
                return EnumC105244wp.A0R;
            case 1:
                return EnumC105244wp.A09;
            case 2:
                return EnumC105244wp.A0D;
            case 3:
                return EnumC105244wp.A0C;
            case 4:
                return EnumC105244wp.A0A;
            case 5:
                return EnumC105244wp.A0B;
            case 6:
                return EnumC105244wp.A02;
            case 7:
                return EnumC105244wp.A05;
            case 8:
                return EnumC105244wp.A06;
            default:
                throw C18N.A16();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum A01(InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        THD thd;
        EncryptedBackupsAutoRestoreStartupJob encryptedBackupsAutoRestoreStartupJob;
        CP9 cp9;
        if (C22613AoX.A03(49, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(this, interfaceC09350Kg, 49);
            }
        }
        Object objA00 = c22613AoX.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (!((C066807l) AbstractC272018e.A05(163843)).A00(C18N.A0D())) {
                return EnumC105244wp.A0H;
            }
            thd = (THD) AbstractC29061Hl.A06(this.A01, 163940);
            C22I c22iA02 = thd.A02();
            c22613AoX.A01 = this;
            c22613AoX.A02 = thd;
            c22613AoX.A00 = 1;
            objA00 = CompletableFutureExtensionsKt.A00(c22iA02, c22613AoX);
            if (objA00 == c0ay) {
                return c0ay;
            }
            encryptedBackupsAutoRestoreStartupJob = this;
        } else if (i2 == 1) {
            thd = (THD) c22613AoX.A02;
            encryptedBackupsAutoRestoreStartupJob = (EncryptedBackupsAutoRestoreStartupJob) c22613AoX.A01;
            C0AX.A01(objA00);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                CP8 cp8 = (CP8) objA00;
                return !(cp8 instanceof C93844aN) ? EnumC105244wp.A03 : ((cp8 instanceof C23227AzL) && (((C23227AzL) cp8).A00 instanceof WrongRecoveryCodeException)) ? EnumC105244wp.A08 : EnumC105244wp.A07;
            }
            encryptedBackupsAutoRestoreStartupJob = (EncryptedBackupsAutoRestoreStartupJob) c22613AoX.A01;
            C0AX.A01(objA00);
            cp9 = (CP9) objA00;
            if (!(cp9 instanceof C23230AzO)) {
                return EnumC105244wp.A0I;
            }
            C24750yX.A0K(cp9, "null cannot be cast to non-null type com.encryptedbackups.storagemanagers.localstorage.RecoveryCodeResult.Success");
            C23229AzN c23229AzN = (C23229AzN) cp9;
            D8b d8b = (D8b) AbstractC29061Hl.A06(encryptedBackupsAutoRestoreStartupJob.A01, 82319);
            if (d8b.A03.getValue() == CLF.A04) {
                return EnumC105244wp.A0J;
            }
            DMR dmr = (DMR) C272118f.A01(82196);
            C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
            EnumC25999CMt enumC25999CMt = EnumC25999CMt.A0Z;
            dmr.A04(enumC25999CMt, C0RG.A01);
            dmr.A09(c30851Pw.A03());
            C24750yX.A0G(c23229AzN, 1);
            ((DMQ) C273418w.A0D(d8b.A05)).A00(enumC25999CMt);
            C22I c22iA00 = D8b.A00(c23229AzN, d8b);
            c22613AoX.A01 = null;
            c22613AoX.A00 = 3;
            objA00 = CompletableFutureExtensionsKt.A00(c22iA00, c22613AoX);
            if (objA00 == c0ay) {
                return c0ay;
            }
            CP8 cp82 = (CP8) objA00;
            if (!(cp82 instanceof C93844aN)) {
            }
        }
        String str = (String) objA00;
        if (str == null) {
            return EnumC105244wp.A0K;
        }
        C22I c22iA04 = thd.A04(str);
        c22613AoX.A01 = encryptedBackupsAutoRestoreStartupJob;
        c22613AoX.A02 = null;
        c22613AoX.A00 = 2;
        objA00 = CompletableFutureExtensionsKt.A01(c22iA04, c22613AoX);
        if (objA00 == c0ay) {
            return c0ay;
        }
        cp9 = (CP9) objA00;
        if (!(cp9 instanceof C23230AzO)) {
        }
    }
}
