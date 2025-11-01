package com.facebook.messaging.wellbeing.ondevicenudity.modelloader;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mantle.common.mantledatavalue.MantleDataValue;
import com.facebook.mantle.messenger.MessengerMantle;
import com.facebook.mantle.messenger.voltronmanager.MantleVoltronManager;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC08010Dg;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22353AkE;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C123945sU;
import p000X.C18O;
import p000X.C1CO;
import p000X.C22689App;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C28995Dkl;
import p000X.C29005Dkv;
import p000X.C48394N2l;
import p000X.C48c;
import p000X.C4D0;
import p000X.C5L7;
import p000X.EnumC123975sa;
import p000X.InterfaceC09350Kg;

/* loaded from: classes9.dex */
public final class NudityModelDownloadManager {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C28051Cd A04;
    public AtomicBoolean A05;
    public C0K4 A06;
    public MessengerMantle A07;

    /* JADX WARN: Removed duplicated region for block: B:68:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00b9 A[Catch: Exception -> 0x0120, TryCatch #0 {Exception -> 0x0120, blocks: (B:88:0x00b2, B:89:0x00b5, B:91:0x00b9, B:93:0x00d0, B:95:0x00da, B:97:0x00de, B:99:0x00e4, B:100:0x00e6, B:103:0x00f1, B:105:0x00f7, B:106:0x0112, B:81:0x007e, B:83:0x0082, B:84:0x008b, B:85:0x008c), top: B:111:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00d0 A[Catch: Exception -> 0x0120, TryCatch #0 {Exception -> 0x0120, blocks: (B:88:0x00b2, B:89:0x00b5, B:91:0x00b9, B:93:0x00d0, B:95:0x00da, B:97:0x00de, B:99:0x00e4, B:100:0x00e6, B:103:0x00f1, B:105:0x00f7, B:106:0x0112, B:81:0x007e, B:83:0x0082, B:84:0x008b, B:85:0x008c), top: B:111:0x0025 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(NudityModelDownloadManager nudityModelDownloadManager, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29005Dkv c29005Dkv;
        int iA03;
        ImmutableMap immutableMap;
        if (C29005Dkv.A01(4, interfaceC09350Kg)) {
            c29005Dkv = (C29005Dkv) interfaceC09350Kg;
            int i = c29005Dkv.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29005Dkv.A01 = i - Integer.MIN_VALUE;
            } else {
                c29005Dkv = new C29005Dkv(nudityModelDownloadManager, interfaceC09350Kg, 4);
            }
        }
        Object objA00 = c29005Dkv.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c29005Dkv.A01;
        String str2 = null;
        try {
        } catch (Exception e) {
            e.getMessage();
            ((C48394N2l) C273418w.A0D(nudityModelDownloadManager.A02)).A01(1, AbstractC10760Rg.A1C("Exception during model downloading: ", e));
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            nudityModelDownloadManager.A05.set(true);
            c29005Dkv.A02 = nudityModelDownloadManager;
            c29005Dkv.A03 = str;
            c29005Dkv.A01 = 1;
            if (A01(nudityModelDownloadManager, c29005Dkv) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                iA03 = c29005Dkv.A00;
                str = (String) c29005Dkv.A03;
                nudityModelDownloadManager = (NudityModelDownloadManager) c29005Dkv.A02;
                C0AX.A01(objA00);
                immutableMap = (ImmutableMap) objA00;
                if (immutableMap != null) {
                    ((C48394N2l) C273418w.A0D(nudityModelDownloadManager.A02)).A01(iA03, AbstractC10760Rg.A0k("Failed to download ", str, " model"));
                    nudityModelDownloadManager.A05.set(false);
                    return C0Es.A00;
                }
                MantleDataValue mantleDataValue = (MantleDataValue) immutableMap.get("model_path");
                if (mantleDataValue != null) {
                    Object obj = mantleDataValue.value;
                    str2 = (obj == null || mantleDataValue.type != EnumC123975sa.A0A) ? "" : (String) obj;
                }
                nudityModelDownloadManager.A05.set(false);
                if (str2 == null || str2.length() == 0) {
                    ((C48394N2l) C273418w.A0D(nudityModelDownloadManager.A02)).A01(iA03, "Failed to get model path");
                    return C0Es.A00;
                }
                C48c c48cA0A = C273418w.A0A(nudityModelDownloadManager.A01);
                c48cA0A.CkF(nudityModelDownloadManager.A04, str2);
                c48cA0A.commit();
                ((C48394N2l) C273418w.A0D(nudityModelDownloadManager.A02)).A00(iA03);
                return C0Es.A00;
            }
            str = (String) c29005Dkv.A03;
            nudityModelDownloadManager = (NudityModelDownloadManager) c29005Dkv.A02;
            C0AX.A01(objA00);
        }
        if (nudityModelDownloadManager.A07 == null) {
            nudityModelDownloadManager.A05.set(false);
            return C0Es.A00;
        }
        iA03 = AbstractC08010Dg.A01.A03();
        ((C48394N2l) C273418w.A0D(nudityModelDownloadManager.A02)).A02(iA03, str);
        MessengerMantle messengerMantle = nudityModelDownloadManager.A07;
        if (messengerMantle == null) {
            C24750yX.A0O("messengerMantle");
            throw C0RU.createAndThrow();
        }
        ListenableFuture listenableFutureRunMantleWithConfigStr = messengerMantle.runMantleWithConfigStr(str, C18O.A0k(C1CO.A03(), 72905759884771830L), RegularImmutableMap.A03);
        C24750yX.A0C(listenableFutureRunMantleWithConfigStr);
        c29005Dkv.A02 = nudityModelDownloadManager;
        c29005Dkv.A03 = str;
        c29005Dkv.A00 = iA03;
        c29005Dkv.A01 = 2;
        objA00 = C5L7.A00(listenableFutureRunMantleWithConfigStr, c29005Dkv);
        if (objA00 == c0ay) {
            return c0ay;
        }
        immutableMap = (ImmutableMap) objA00;
        if (immutableMap != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(NudityModelDownloadManager nudityModelDownloadManager, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        if (C28995Dkl.A00(22, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(nudityModelDownloadManager, interfaceC09350Kg, 22);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (nudityModelDownloadManager.A07 == null) {
                C123945sU c123945sU = (C123945sU) AbstractC29061Hl.A06(nudityModelDownloadManager.A00, 131871);
                ((MantleVoltronManager) C273418w.A0D(nudityModelDownloadManager.A03)).fetchExecuTorchVoltronModule();
                ListenableFuture listenableFutureA00 = c123945sU.A00();
                c28995Dkl.A01 = nudityModelDownloadManager;
                c28995Dkl.A00 = 1;
                objA00 = C5L7.A00(listenableFutureA00, c28995Dkl);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        nudityModelDownloadManager = (NudityModelDownloadManager) c28995Dkl.A01;
        C0AX.A01(objA00);
        MessengerMantle messengerMantle = (MessengerMantle) objA00;
        if (messengerMantle != null) {
            nudityModelDownloadManager.A07 = messengerMantle;
        }
        return C0Es.A00;
    }

    @NeverInline
    public final void A02() {
        if (this.A05.get()) {
            return;
        }
        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22689App(this, null, 7), (C4D0) this.A06.getValue(), 2);
    }
}
