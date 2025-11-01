package com.facebook.messaging.encryptedbackups.nux.viewdata;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.FlowLiveDataConversions;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.autobackup.restore.AutoBackupRestoreManager;
import com.facebook.quicklog.reliability.UserFlowLogger;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC12960b4;
import p000X.AbstractC165627oS;
import p000X.AbstractC17270k4;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC27653CzO;
import p000X.AbstractC42681u7;
import p000X.AbstractC62132rj;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass189;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C104924w1;
import p000X.C18A;
import p000X.C18N;
import p000X.C22440Alf;
import p000X.C22448Alo;
import p000X.C22451Alr;
import p000X.C22458Aly;
import p000X.C22479AmJ;
import p000X.C22938AuA;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29046Dm8;
import p000X.CK7;
import p000X.CLF;
import p000X.D8b;
import p000X.D9G;
import p000X.DMP;
import p000X.DMQ;
import p000X.DMR;
import p000X.EnumC22467Am7;
import p000X.EnumC25999CMt;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12030Wt;
import p000X.InterfaceC12090Wz;
import p000X.InterfaceC17500kW;

/* loaded from: classes6.dex */
public final class EbTransientAutoRestoreViewModel extends AndroidViewModel {
    public Application A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public EnumC25999CMt A0E;
    public C0K4 A0F;
    public C0K4 A0G;
    public InterfaceC12030Wt A0H;
    public C0WC A0I;
    public InterfaceC12090Wz A0J;

    public static EnumC22467Am7 A00(EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel) {
        return (EnumC22467Am7) ebTransientAutoRestoreViewModel.A0G.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x011a, code lost:
    
        if (r0 == r3) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0232  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel;
        Long l;
        if (C22451Alr.A01(35, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 35);
            }
        }
        Object objA02 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        boolean z = true;
        if (i2 == 0) {
            C0AX.A01(objA02);
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            Object objA00 = AbstractC17270k4.A00(AnonymousClass001.A0t(), c22451AlrA00, new AnonymousClass189((Function2) new C22448Alo(this, null, 15), (InterfaceC17500kW) new C18A((InterfaceC17500kW) new C22479AmJ(C22440Alf.A00(this, FlowLiveDataConversions.asFlow(AbstractC22357AkI.A0U(this.A0D).A04), 10), 9), 3), 4));
            if (objA00 != c0ay) {
                objA00 = C0Es.A00;
            }
            if (objA00 != c0ay) {
                ebTransientAutoRestoreViewModel = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    if (!AnonymousClass001.A1U(objA02)) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
                ebTransientAutoRestoreViewModel = (EbTransientAutoRestoreViewModel) c22451AlrA00.A01;
                C0AX.A01(objA02);
                if (!AnonymousClass001.A1U(objA02)) {
                    c22451AlrA00.A01 = null;
                    c22451AlrA00.A00 = 4;
                    C104924w1 c104924w1 = (C104924w1) C273418w.A0D(ebTransientAutoRestoreViewModel.A07);
                    if (!C18N.A1V(c104924w1.A01, c104924w1.A02, 2342158735830755378L)) {
                        objA02 = C18N.A1V(c104924w1.A01, c104924w1.A02, 36315726625581175L) ? AbstractC27653CzO.A01(c22451AlrA00, new C22458Aly(ebTransientAutoRestoreViewModel, null, 7)) : C18N.A0g();
                        if (objA02 == c0ay) {
                            return c0ay;
                        }
                        if (!AnonymousClass001.A1U(objA02)) {
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
            ebTransientAutoRestoreViewModel = (EbTransientAutoRestoreViewModel) c22451AlrA00.A01;
            C0AX.A01(objA02);
            if (!AnonymousClass001.A1U(objA02)) {
                c22451AlrA00.A01 = ebTransientAutoRestoreViewModel;
                c22451AlrA00.A00 = 3;
                if (C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(ebTransientAutoRestoreViewModel.A06), 36315726617192500L)) {
                    if (((AutoBackupRestoreManager) C273418w.A0D(ebTransientAutoRestoreViewModel.A02)).A0A.getValue() != CK7.A04) {
                        AutoBackupRestoreManager autoBackupRestoreManager = (AutoBackupRestoreManager) C273418w.A0D(ebTransientAutoRestoreViewModel.A02);
                        FbUserSession fbUserSession = ebTransientAutoRestoreViewModel.A01;
                        Object value = ebTransientAutoRestoreViewModel.A0F.getValue();
                        boolean zA1X = AbstractC165627oS.A1X(1, fbUserSession, value);
                        DMP dmp = autoBackupRestoreManager.A05;
                        dmp.A00 = true;
                        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(dmp.A02);
                        long j = dmp.A01;
                        String string = value.toString();
                        AbstractC22355AkG.A1T(userFlowLoggerA0O, string, j, zA1X);
                        AbstractC93744aC.A0O(dmp.A02).flowAnnotateWithCrucialData(j, "ENTRY_POINT", string);
                        DMR dmr = autoBackupRestoreManager.A08;
                        if (dmr != null) {
                            dmr.A00(fbUserSession, C0RG.A15);
                        }
                        D9G d9g = autoBackupRestoreManager.A07;
                        if (d9g != null && (l = d9g.A00) != null) {
                            long jLongValue = l.longValue();
                            AbstractC93744aC.A0O(d9g.A01).flowMarkPoint(jLongValue, "AUTOBACKUP_RESTORE_START");
                            AbstractC93744aC.A0O(d9g.A01).flowAnnotateWithCrucialData(jLongValue, "STAGE", "AUTOBACKUP_RESTORE");
                        }
                        AbstractC42681u7.A02(null, null, new C22938AuA(fbUserSession, autoBackupRestoreManager, null, 44), AbstractC93754aD.A10(), 3);
                    }
                    objA02 = AbstractC12960b4.A02(c22451AlrA00, new C18A((InterfaceC17500kW) C22440Alf.A00(ebTransientAutoRestoreViewModel, AbstractC22352AkD.A0z(((AutoBackupRestoreManager) C273418w.A0D(ebTransientAutoRestoreViewModel.A02)).A0A), 11), 4));
                } else {
                    objA02 = C18N.A0g();
                }
                if (objA02 == c0ay) {
                    return c0ay;
                }
                if (!AnonymousClass001.A1U(objA02)) {
                }
            }
            return Boolean.valueOf(z);
        }
        ebTransientAutoRestoreViewModel = (EbTransientAutoRestoreViewModel) c22451AlrA00.A01;
        C0AX.A01(objA02);
        c22451AlrA00.A01 = ebTransientAutoRestoreViewModel;
        c22451AlrA00.A00 = 2;
        ((D8b) C273418w.A0D(ebTransientAutoRestoreViewModel.A03)).A03.getValue();
        if (((D8b) C273418w.A0D(ebTransientAutoRestoreViewModel.A03)).A03.getValue() != CLF.A04) {
            D8b d8b = (D8b) C273418w.A0D(ebTransientAutoRestoreViewModel.A03);
            EnumC25999CMt enumC25999CMt = (EnumC25999CMt) ebTransientAutoRestoreViewModel.A0F.getValue();
            C24750yX.A0G(enumC25999CMt, 0);
            d8b.A0C = false;
            ((DMQ) C273418w.A0D(d8b.A05)).A00(enumC25999CMt);
            D9G d9g2 = (D9G) C273418w.A0D(d8b.A06);
            Long l2 = d9g2.A00;
            if (l2 != null) {
                long jLongValue2 = l2.longValue();
                AbstractC93744aC.A0O(d9g2.A01).flowMarkPoint(jLongValue2, "BLOCKSTORE_RESTORE_START");
                AbstractC93744aC.A0O(d9g2.A01).flowAnnotateWithCrucialData(jLongValue2, "STAGE", "BLOCKSTORE_RESTORE");
            }
            AbstractC42681u7.A02(null, null, new C29046Dm8(d8b, null, 35), AbstractC93754aD.A10(), 3);
        }
        objA02 = AbstractC12960b4.A02(c22451AlrA00, new C18A((InterfaceC17500kW) C22440Alf.A00(ebTransientAutoRestoreViewModel, FlowLiveDataConversions.asFlow(((D8b) C273418w.A0D(ebTransientAutoRestoreViewModel.A03)).A03), 12), 4));
    }
}
