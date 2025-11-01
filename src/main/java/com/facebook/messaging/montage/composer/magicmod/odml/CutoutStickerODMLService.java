package com.facebook.messaging.montage.composer.magicmod.odml;

import android.graphics.Bitmap;
import android.graphics.PointF;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mantle.common.mantledatavalue.MantleDataValue;
import com.facebook.mantle.messenger.MessengerMantle;
import com.facebook.mantle.messenger.voltronmanager.MantleVoltronManager;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC08010Dg;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C03R;
import p000X.C05A;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RU;
import p000X.C123945sU;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1DM;
import p000X.C22571Anq;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27364CtT;
import p000X.C28051Cd;
import p000X.C29004Dku;
import p000X.C43305Kcn;
import p000X.C48394N2l;
import p000X.C48c;
import p000X.C5L7;
import p000X.EnumC123975sa;
import p000X.EnumC25920CJs;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC90164Io;
import p000X.OLS;

/* loaded from: classes9.dex */
public final class CutoutStickerODMLService {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C27364CtT A04;
    public AtomicBoolean A05;
    public MessengerMantle A06;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cf A[Catch: Exception -> 0x0134, TryCatch #0 {Exception -> 0x0134, blocks: (B:36:0x00c8, B:37:0x00cb, B:39:0x00cf, B:41:0x00e6, B:43:0x00f0, B:45:0x00f4, B:47:0x00fa, B:48:0x00fc, B:51:0x0107, B:53:0x010d, B:54:0x0126, B:29:0x0099, B:31:0x009d, B:32:0x00a6, B:33:0x00a7), top: B:59:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6 A[Catch: Exception -> 0x0134, TryCatch #0 {Exception -> 0x0134, blocks: (B:36:0x00c8, B:37:0x00cb, B:39:0x00cf, B:41:0x00e6, B:43:0x00f0, B:45:0x00f4, B:47:0x00fa, B:48:0x00fc, B:51:0x0107, B:53:0x010d, B:54:0x0126, B:29:0x0099, B:31:0x009d, B:32:0x00a6, B:33:0x00a7), top: B:59:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(EnumC25920CJs enumC25920CJs, CutoutStickerODMLService cutoutStickerODMLService, C28051Cd c28051Cd, String str, InterfaceC09350Kg interfaceC09350Kg) {
        boolean z;
        OLS ols;
        int iA03;
        ImmutableMap immutableMap;
        if (interfaceC09350Kg instanceof OLS) {
            z = ((OLS) interfaceC09350Kg).f3039$t == 0;
        }
        if (z) {
            ols = (OLS) interfaceC09350Kg;
            int i = ols.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                ols.A01 = i - Integer.MIN_VALUE;
            } else {
                ols = new OLS(cutoutStickerODMLService, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = ols.A06;
        C0AY c0ay = C0AY.A02;
        int i2 = ols.A01;
        String str2 = null;
        try {
        } catch (Exception e) {
            e.getMessage();
            ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A01(interfaceC09350Kg, AbstractC10760Rg.A1C("Exception during model downloading: ", e));
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            cutoutStickerODMLService.A05.set(true);
            ols.A02 = cutoutStickerODMLService;
            ols.A03 = str;
            ols.A04 = enumC25920CJs;
            ols.A05 = c28051Cd;
            ols.A01 = 1;
            if (A01(cutoutStickerODMLService, ols) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                iA03 = ols.A00;
                c28051Cd = (C28051Cd) ols.A04;
                str = (String) ols.A03;
                cutoutStickerODMLService = (CutoutStickerODMLService) ols.A02;
                C0AX.A01(objA00);
                immutableMap = (ImmutableMap) objA00;
                if (immutableMap != null) {
                    ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A01(iA03, AbstractC10760Rg.A0k("Failed to download ", str, " model"));
                    cutoutStickerODMLService.A05.set(false);
                    return C0Es.A00;
                }
                MantleDataValue mantleDataValue = (MantleDataValue) immutableMap.get("model_path");
                if (mantleDataValue != null) {
                    Object obj = mantleDataValue.value;
                    str2 = (obj == null || mantleDataValue.type != EnumC123975sa.A0A) ? "" : (String) obj;
                }
                cutoutStickerODMLService.A05.set(false);
                if (str2 == null || str2.length() == 0) {
                    ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A01(iA03, "Failed to get model path");
                    return C0Es.A00;
                }
                C48c c48cA0A = C273418w.A0A(cutoutStickerODMLService.A01);
                c48cA0A.CkF(c28051Cd, str2);
                c48cA0A.commit();
                ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A00(iA03);
                return C0Es.A00;
            }
            c28051Cd = (C28051Cd) ols.A05;
            enumC25920CJs = (EnumC25920CJs) ols.A04;
            str = (String) ols.A03;
            cutoutStickerODMLService = (CutoutStickerODMLService) ols.A02;
            C0AX.A01(objA00);
        }
        if (cutoutStickerODMLService.A06 == null) {
            cutoutStickerODMLService.A05.set(false);
            return C0Es.A00;
        }
        iA03 = AbstractC08010Dg.A01.A03();
        ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A02(iA03, str);
        MessengerMantle messengerMantle = cutoutStickerODMLService.A06;
        if (messengerMantle == null) {
            C24750yX.A0O("messengerMantle");
            throw C0RU.createAndThrow();
        }
        ListenableFuture listenableFutureRunMantleWithConfigStr = messengerMantle.runMantleWithConfigStr(str, cutoutStickerODMLService.A02(enumC25920CJs), RegularImmutableMap.A03);
        C24750yX.A0C(listenableFutureRunMantleWithConfigStr);
        ols.A02 = cutoutStickerODMLService;
        ols.A03 = str;
        ols.A04 = c28051Cd;
        ols.A05 = null;
        ols.A00 = iA03;
        ols.A01 = 2;
        objA00 = C5L7.A00(listenableFutureRunMantleWithConfigStr, ols);
        if (objA00 == c0ay) {
            return c0ay;
        }
        immutableMap = (ImmutableMap) objA00;
        if (immutableMap != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(CutoutStickerODMLService cutoutStickerODMLService, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004Dku;
        if (C29004Dku.A02(11, interfaceC09350Kg)) {
            c29004Dku = (C29004Dku) interfaceC09350Kg;
            int i = c29004Dku.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004Dku.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004Dku = new C29004Dku(cutoutStickerODMLService, interfaceC09350Kg, 11);
            }
        }
        Object objA00 = c29004Dku.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004Dku.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (cutoutStickerODMLService.A06 == null) {
                C123945sU c123945sU = (C123945sU) AbstractC29061Hl.A06(cutoutStickerODMLService.A00, 131871);
                ((MantleVoltronManager) C273418w.A0D(cutoutStickerODMLService.A03)).fetchExecuTorchVoltronModule();
                ListenableFuture listenableFutureA00 = c123945sU.A00();
                c29004Dku.A01 = cutoutStickerODMLService;
                c29004Dku.A00 = 1;
                objA00 = C5L7.A00(listenableFutureA00, c29004Dku);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        cutoutStickerODMLService = (CutoutStickerODMLService) c29004Dku.A01;
        C0AX.A01(objA00);
        MessengerMantle messengerMantle = (MessengerMantle) objA00;
        if (messengerMantle != null) {
            cutoutStickerODMLService.A06 = messengerMantle;
        }
        return C0Es.A00;
    }

    private final String A02(EnumC25920CJs enumC25920CJs) {
        long j;
        InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(enumC25920CJs, 0);
        int iOrdinal = enumC25920CJs.ordinal();
        if (iOrdinal == 0) {
            j = 36887120464381647L;
        } else if (iOrdinal == 1) {
            j = 36887120464316110L;
        } else if (iOrdinal == 2) {
            j = 36887120464447184L;
        } else {
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            j = 36887120464512721L;
        }
        return C18O.A0k(interfaceC90164IoA0B, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0102 A[Catch: Exception -> 0x0159, TryCatch #0 {Exception -> 0x0159, blocks: (B:44:0x00fb, B:45:0x00fe, B:47:0x0102, B:49:0x010e, B:51:0x0118, B:53:0x011c, B:55:0x0122, B:59:0x012d, B:61:0x0139, B:56:0x0125), top: B:69:0x00fb }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010e A[Catch: Exception -> 0x0159, TryCatch #0 {Exception -> 0x0159, blocks: (B:44:0x00fb, B:45:0x00fe, B:47:0x0102, B:49:0x010e, B:51:0x0118, B:53:0x011c, B:55:0x0122, B:59:0x012d, B:61:0x0139, B:56:0x0125), top: B:69:0x00fb }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A03(Bitmap bitmap, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C43305Kcn c43305Kcn;
        CutoutStickerODMLService cutoutStickerODMLService;
        String str2;
        Object objA0u;
        int iA03;
        String str3;
        ImmutableMap immutableMap;
        List list;
        String strA00 = AbstractC22351AkC.A00(356);
        if (C43305Kcn.A00(1, interfaceC09350Kg)) {
            c43305Kcn = (C43305Kcn) interfaceC09350Kg;
            int i = c43305Kcn.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43305Kcn.A01 = i - Integer.MIN_VALUE;
            } else {
                c43305Kcn = new C43305Kcn(this, interfaceC09350Kg, 1);
            }
        }
        Object objA00 = c43305Kcn.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c43305Kcn.A01;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c43305Kcn.A02 = this;
            c43305Kcn.A03 = bitmap;
            c43305Kcn.A04 = str;
            c43305Kcn.A01 = 1;
            if (A01(this, c43305Kcn) == c0ay) {
                return c0ay;
            }
            cutoutStickerODMLService = this;
            str2 = str;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                iA03 = c43305Kcn.A00;
                Object obj = c43305Kcn.A03;
                cutoutStickerODMLService = (CutoutStickerODMLService) c43305Kcn.A02;
                try {
                    C0AX.A01(objA00);
                    str3 = obj;
                    immutableMap = (ImmutableMap) objA00;
                    if (immutableMap != null) {
                        ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A01(iA03, "Failed to process image");
                        return null;
                    }
                    MantleDataValue mantleDataValue = (MantleDataValue) immutableMap.get("indices-with-positive-mask");
                    if (mantleDataValue != null) {
                        Object objM410of = mantleDataValue.value;
                        if (objM410of == null || mantleDataValue.type != EnumC123975sa.A08) {
                            objM410of = ImmutableList.m410of();
                        }
                        list = (List) objM410of;
                    } else {
                        list = null;
                    }
                    if (list == null) {
                        ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A01(iA03, "Mask is null");
                        return null;
                    }
                    ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A00(iA03);
                    C27364CtT c27364CtT = cutoutStickerODMLService.A04;
                    C22571Anq c22571Anq = new C22571Anq(list, 14);
                    C24750yX.A0G(str3, 0);
                    c27364CtT.A01.put(str3, c22571Anq);
                    return list;
                } catch (Exception e) {
                    e = e;
                    e.getMessage();
                    ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A01(iA03, AbstractC10760Rg.A1C("Exception during model processing: ", e));
                    return null;
                }
            }
            Object obj2 = c43305Kcn.A04;
            bitmap = (Bitmap) c43305Kcn.A03;
            cutoutStickerODMLService = (CutoutStickerODMLService) c43305Kcn.A02;
            C0AX.A01(objA00);
            str2 = obj2;
        }
        if (cutoutStickerODMLService.A06 == null) {
            return null;
        }
        C22571Anq c22571Anq2 = (C22571Anq) cutoutStickerODMLService.A04.A03.get(str2);
        if (c22571Anq2 != null) {
            return c22571Anq2.A00;
        }
        try {
            objA0u = AbstractC44813L6s.A1Y(bitmap);
            C24750yX.A0C(objA0u);
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        if (objA0u == null) {
            return null;
        }
        String strBGH = C273418w.A0B(cutoutStickerODMLService.A01).BGH(C1DM.A17);
        if (strBGH == null || strBGH.length() == 0) {
            return null;
        }
        LinkedHashMap linkedHashMapA0w = AbstractC165637oT.A0w("u2netModelPath", new MantleDataValue(EnumC123975sa.A0A, strBGH), C18N.A17("imageDataPtr", new MantleDataValue(EnumC123975sa.A03, objA0u)));
        iA03 = AbstractC08010Dg.A01.A03();
        try {
            ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A02(iA03, strA00);
            MessengerMantle messengerMantle = cutoutStickerODMLService.A06;
            if (messengerMantle == null) {
                C24750yX.A0O("messengerMantle");
                throw C0RU.createAndThrow();
            }
            ListenableFuture listenableFutureRunMantleWithConfigStr = messengerMantle.runMantleWithConfigStr(strA00, cutoutStickerODMLService.A02(EnumC25920CJs.A05), AbstractC165607oQ.A0y(linkedHashMapA0w));
            C24750yX.A0C(listenableFutureRunMantleWithConfigStr);
            c43305Kcn.A02 = cutoutStickerODMLService;
            c43305Kcn.A03 = str2;
            c43305Kcn.A04 = null;
            c43305Kcn.A00 = iA03;
            c43305Kcn.A01 = 2;
            objA00 = C5L7.A00(listenableFutureRunMantleWithConfigStr, c43305Kcn);
            str3 = str2;
            if (objA00 == c0ay) {
                return c0ay;
            }
            immutableMap = (ImmutableMap) objA00;
            if (immutableMap != null) {
            }
        } catch (Exception e2) {
            e = e2;
            e.getMessage();
            ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A01(iA03, AbstractC10760Rg.A1C("Exception during model processing: ", e));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0155 A[Catch: Exception -> 0x019a, TryCatch #1 {Exception -> 0x019a, blocks: (B:50:0x014e, B:51:0x0151, B:53:0x0155, B:55:0x0161, B:57:0x016b, B:59:0x016f, B:61:0x0175, B:65:0x0180, B:67:0x018c, B:62:0x0178), top: B:77:0x014e }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0161 A[Catch: Exception -> 0x019a, TryCatch #1 {Exception -> 0x019a, blocks: (B:50:0x014e, B:51:0x0151, B:53:0x0155, B:55:0x0161, B:57:0x016b, B:59:0x016f, B:61:0x0175, B:65:0x0180, B:67:0x018c, B:62:0x0178), top: B:77:0x014e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A04(Bitmap bitmap, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C43305Kcn c43305Kcn;
        Object objA0u;
        int iA03;
        ImmutableMap immutableMap;
        List list2;
        Bitmap bitmap2 = bitmap;
        List list3 = list;
        String strA00 = AbstractC22351AkC.A00(355);
        CutoutStickerODMLService cutoutStickerODMLService = this;
        if (C43305Kcn.A00(2, interfaceC09350Kg)) {
            c43305Kcn = (C43305Kcn) interfaceC09350Kg;
            int i = c43305Kcn.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43305Kcn.A01 = i - Integer.MIN_VALUE;
            } else {
                c43305Kcn = new C43305Kcn(cutoutStickerODMLService, interfaceC09350Kg, 2);
            }
        }
        Object objA00 = c43305Kcn.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c43305Kcn.A01;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c43305Kcn.A02 = cutoutStickerODMLService;
            c43305Kcn.A03 = bitmap2;
            c43305Kcn.A04 = list3;
            c43305Kcn.A01 = 1;
            if (A01(cutoutStickerODMLService, c43305Kcn) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                iA03 = c43305Kcn.A00;
                cutoutStickerODMLService = (CutoutStickerODMLService) c43305Kcn.A02;
                try {
                    C0AX.A01(objA00);
                    immutableMap = (ImmutableMap) objA00;
                    if (immutableMap != null) {
                        ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A01(iA03, "Failed to process image");
                        return null;
                    }
                    MantleDataValue mantleDataValue = (MantleDataValue) immutableMap.get("indices-with-positive-mask");
                    if (mantleDataValue != null) {
                        Object objM410of = mantleDataValue.value;
                        if (objM410of == null || mantleDataValue.type != EnumC123975sa.A08) {
                            objM410of = ImmutableList.m410of();
                        }
                        list2 = (List) objM410of;
                    } else {
                        list2 = null;
                    }
                    if (list2 == null) {
                        ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A01(iA03, "Mask is null");
                        return null;
                    }
                    ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A00(iA03);
                    return list2;
                } catch (Exception e) {
                    e = e;
                    e.getMessage();
                    ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A01(iA03, AbstractC10760Rg.A1C("Exception during model processing: ", e));
                    return null;
                }
            }
            list3 = (List) c43305Kcn.A04;
            bitmap2 = (Bitmap) c43305Kcn.A03;
            cutoutStickerODMLService = (CutoutStickerODMLService) c43305Kcn.A02;
            C0AX.A01(objA00);
        }
        if (cutoutStickerODMLService.A06 == null) {
            return null;
        }
        try {
            objA0u = AbstractC44813L6s.A1Y(bitmap2);
            C24750yX.A0C(objA0u);
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        if (objA0u == null) {
            return null;
        }
        String strBGH = C273418w.A0B(cutoutStickerODMLService.A01).BGH(C1DM.A16);
        if (strBGH == null || strBGH.length() == 0) {
            return null;
        }
        C03R c03rA17 = C18N.A17("imageDataPtr", new MantleDataValue(EnumC123975sa.A03, objA0u));
        C03R c03rA172 = C18N.A17("squeezeSamModelPath", new MantleDataValue(EnumC123975sa.A0A, strBGH));
        EnumC123975sa enumC123975sa = EnumC123975sa.A07;
        ArrayList arrayListA1S = AnonymousClass177.A1S(list3);
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(new Double(((PointF) it.next()).x));
        }
        C03R c03rA173 = C18N.A17("pointsX", new MantleDataValue(enumC123975sa, arrayListA1S));
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(list3);
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayListA1S2.add(new Double(((PointF) it2.next()).y));
        }
        LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC44812L6r.A1a("pointsY", new MantleDataValue(enumC123975sa, arrayListA1S2), c03rA17, c03rA172, c03rA173));
        iA03 = AbstractC08010Dg.A01.A03();
        try {
            ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A02(iA03, strA00);
            MessengerMantle messengerMantle = cutoutStickerODMLService.A06;
            if (messengerMantle == null) {
                C24750yX.A0O("messengerMantle");
                throw C0RU.createAndThrow();
            }
            ListenableFuture listenableFutureRunMantleWithConfigStr = messengerMantle.runMantleWithConfigStr(strA00, cutoutStickerODMLService.A02(EnumC25920CJs.A03), AbstractC165607oQ.A0y(linkedHashMapA07));
            C24750yX.A0C(listenableFutureRunMantleWithConfigStr);
            c43305Kcn.A02 = cutoutStickerODMLService;
            c43305Kcn.A03 = null;
            c43305Kcn.A04 = null;
            c43305Kcn.A00 = iA03;
            c43305Kcn.A01 = 2;
            objA00 = C5L7.A00(listenableFutureRunMantleWithConfigStr, c43305Kcn);
            if (objA00 == c0ay) {
                return c0ay;
            }
            immutableMap = (ImmutableMap) objA00;
            if (immutableMap != null) {
            }
        } catch (Exception e2) {
            e = e2;
            e.getMessage();
            ((C48394N2l) C273418w.A0D(cutoutStickerODMLService.A02)).A01(iA03, AbstractC10760Rg.A1C("Exception during model processing: ", e));
            return null;
        }
    }
}
