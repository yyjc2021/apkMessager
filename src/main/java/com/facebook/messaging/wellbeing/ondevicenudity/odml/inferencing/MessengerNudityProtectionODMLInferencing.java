package com.facebook.messaging.wellbeing.ondevicenudity.odml.inferencing;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mantle.common.mantledatavalue.MantleDataValue;
import com.facebook.mantle.messenger.MessengerMantle;
import com.facebook.mantle.messenger.voltronmanager.MantleVoltronManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.LinkedHashMap;
import java.util.List;
import p000X.A2d;
import p000X.A5v;
import p000X.AbstractC08010Dg;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC47238Mel;
import p000X.AbstractC62092re;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0WF;
import p000X.C123945sU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C195009Hp;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C28995Dkl;
import p000X.C29071Hm;
import p000X.C46087Lpo;
import p000X.C46973MYs;
import p000X.C48394N2l;
import p000X.C49636Nrw;
import p000X.C5L7;
import p000X.CB6;
import p000X.DT1;
import p000X.EnumC123975sa;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import p000X.MWT;
import p000X.NsN;
import p000X.OLS;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MessengerNudityProtectionODMLInferencing {
    public MessengerMantle A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C28051Cd A04;
    public final FbUserSession A05;

    public MessengerNudityProtectionODMLInferencing(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A01 = C18N.A0L();
        this.A04 = ((C29071Hm) C1C7.A05(fbUserSession, 131496)).A00("odnc_model_path");
        this.A03 = C273518x.A00(131927);
        this.A02 = C273518x.A00(131872);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(MessengerNudityProtectionODMLInferencing messengerNudityProtectionODMLInferencing, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        if (C28995Dkl.A00(23, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(messengerNudityProtectionODMLInferencing, interfaceC09350Kg, 23);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (messengerNudityProtectionODMLInferencing.A00 == null) {
                C123945sU c123945sU = (C123945sU) AbstractC29061Hl.A06(messengerNudityProtectionODMLInferencing.A05, 131871);
                ((MantleVoltronManager) C273418w.A0D(messengerNudityProtectionODMLInferencing.A03)).fetchExecuTorchVoltronModule();
                ListenableFuture listenableFutureA00 = c123945sU.A00();
                c28995Dkl.A01 = messengerNudityProtectionODMLInferencing;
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
        messengerNudityProtectionODMLInferencing = (MessengerNudityProtectionODMLInferencing) c28995Dkl.A01;
        C0AX.A01(objA00);
        MessengerMantle messengerMantle = (MessengerMantle) objA00;
        if (messengerMantle != null) {
            messengerNudityProtectionODMLInferencing.A00 = messengerMantle;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x004a A[PHI: r2
      0x004a: PHI (r2v2 int) = (r2v8 int), (r2v7 int) binds: [B:143:0x001e, B:145:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0174 A[Catch: Exception -> 0x02d1, TryCatch #3 {Exception -> 0x02d1, blocks: (B:153:0x0050, B:188:0x0170, B:190:0x0174, B:192:0x0185, B:194:0x018b, B:196:0x0193, B:198:0x0197, B:200:0x019d, B:205:0x01aa, B:207:0x01b1, B:209:0x01c8, B:212:0x01d2, B:214:0x01d7, B:215:0x01df, B:217:0x01e8, B:222:0x01f1, B:224:0x01f5, B:226:0x01f9, B:227:0x0223, B:232:0x0261, B:234:0x0265, B:235:0x0270, B:253:0x02af, B:184:0x014f, B:228:0x0227, B:230:0x022b, B:254:0x02b0, B:201:0x01a0, B:255:0x02bd, B:181:0x0142, B:183:0x0146, B:185:0x0150), top: B:266:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0185 A[Catch: Exception -> 0x02d1, TryCatch #3 {Exception -> 0x02d1, blocks: (B:153:0x0050, B:188:0x0170, B:190:0x0174, B:192:0x0185, B:194:0x018b, B:196:0x0193, B:198:0x0197, B:200:0x019d, B:205:0x01aa, B:207:0x01b1, B:209:0x01c8, B:212:0x01d2, B:214:0x01d7, B:215:0x01df, B:217:0x01e8, B:222:0x01f1, B:224:0x01f5, B:226:0x01f9, B:227:0x0223, B:232:0x0261, B:234:0x0265, B:235:0x0270, B:253:0x02af, B:184:0x014f, B:228:0x0227, B:230:0x022b, B:254:0x02b0, B:201:0x01a0, B:255:0x02bd, B:181:0x0142, B:183:0x0146, B:185:0x0150), top: B:266:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0271 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r28v0, types: [X.MWT, com.facebook.messaging.wellbeing.ondevicenudity.odml.inferencing.MessengerNudityProtectionODMLInferencing, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Bitmap bitmap, String str, InterfaceC09350Kg interfaceC09350Kg, byte[] bArr) {
        boolean z;
        int i;
        OLS ols;
        MessengerNudityProtectionODMLInferencing messengerNudityProtectionODMLInferencing;
        MessengerNudityProtectionODMLInferencing messengerNudityProtectionODMLInferencing2;
        MWT mwt;
        int iA03;
        String strA00;
        Context context;
        ImmutableMap immutableMap;
        ?? r8;
        C46087Lpo c46087Lpo;
        MailboxFutureImpl mailboxFutureImplA04;
        C49636Nrw c49636Nrw;
        A5v a5v;
        Bitmap bitmap2 = bitmap;
        Object objA0u = bArr;
        String str2 = str;
        if (interfaceC09350Kg instanceof OLS) {
            i = ((OLS) interfaceC09350Kg).f3039$t;
            z = i == 1;
        }
        if (z) {
            ols = (OLS) interfaceC09350Kg;
            ?? r3 = ols.A01;
            i = Integer.MIN_VALUE;
            if ((r3 & Integer.MIN_VALUE) != 0) {
                ?? r32 = r3 - Integer.MIN_VALUE;
                ols.A01 = r32;
                messengerNudityProtectionODMLInferencing = r32;
            } else {
                ols = new OLS(this, interfaceC09350Kg, 1);
                messengerNudityProtectionODMLInferencing = r3;
            }
        }
        Object objA00 = ols.A06;
        C0AY c0ay = C0AY.A02;
        int i2 = ols.A01;
        try {
        } catch (Exception e) {
            A00(str2, AbstractC10760Rg.A1C("Exception during model processing: ", e));
            ((C48394N2l) C273418w.A0D(messengerNudityProtectionODMLInferencing.A02)).A01(i, AbstractC10760Rg.A1C("Exception during model processing: ", e));
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            ols.A02 = this;
            ols.A03 = bitmap2;
            ols.A04 = str2;
            ols.A05 = objA0u;
            ols.A01 = 1;
            if (A00(this, ols) == c0ay) {
                return c0ay;
            }
            messengerNudityProtectionODMLInferencing2 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                iA03 = ols.A00;
                mwt = (MWT) ols.A04;
                str2 = (String) ols.A03;
                messengerNudityProtectionODMLInferencing2 = (MessengerNudityProtectionODMLInferencing) ols.A02;
                C0AX.A01(objA00);
                context = null;
                immutableMap = (ImmutableMap) objA00;
                if (immutableMap != null) {
                    mwt.A00(str2, "Failed to process image");
                    ((C48394N2l) C273418w.A0D(messengerNudityProtectionODMLInferencing2.A02)).A01(iA03, "Failed to process image");
                    return C0Es.A00;
                }
                if (immutableMap.containsKey("predictions")) {
                    MantleDataValue mantleDataValue = (MantleDataValue) immutableMap.get("predictions");
                    if (mantleDataValue != null) {
                        Object objM410of = mantleDataValue.value;
                        if (objM410of == null || mantleDataValue.type != EnumC123975sa.A07) {
                            objM410of = ImmutableList.m410of();
                        }
                        r8 = (List) objM410of;
                    } else {
                        r8 = context;
                    }
                    boolean z2 = false;
                    if (r8 != 0 && r8.size() == 2) {
                        Double d = (Double) AbstractC12100Xa.A0a(r8, 1);
                        double dAkJ = ((MobileConfigUnsafeContext) C1CO.A03()).AkJ(73187234861547830L);
                        if (d != null && d.doubleValue() >= dAkJ) {
                            z2 = true;
                        }
                    }
                    FbUserSession fbUserSession = messengerNudityProtectionODMLInferencing2.A05;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C24750yX.A0G(str2, 0);
                    C46973MYs c46973MYsA00 = AbstractC47238Mel.A00(fbUserSession);
                    synchronized (c46973MYsA00) {
                        try {
                            c46087Lpo = (C46087Lpo) c46973MYsA00.A01.get(str2);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (c46087Lpo != null) {
                        int i3 = z2 ? 2 : 4;
                        if (c46087Lpo.A04) {
                            Long l = c46087Lpo.A01;
                            if (l != null) {
                                long jLongValue = l.longValue();
                                CB6 cb6 = (CB6) AbstractC29061Hl.A06(fbUserSession, 82435);
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cb6, 0);
                                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new DT1(i3, 4, jLongValue, cb6, mailboxFutureImplA04), false);
                                c49636Nrw = new C49636Nrw(str2, c46973MYsA00, 1);
                                mailboxFutureImplA04.addResultCallback(c49636Nrw);
                                if (z2 && c46087Lpo.A05) {
                                    long j = c46087Lpo.A00;
                                    a5v = (A5v) C1C7.A02(context, fbUserSession, 67021);
                                    synchronized (a5v) {
                                        try {
                                            Long lA01 = A5v.A01(a5v);
                                            if (lA01 != null && j == lA01.longValue()) {
                                                C0WF c0wf = a5v.A05;
                                                if (!A2d.A02((Integer) ((C195009Hp) c0wf.getValue()).A01) && ((Integer) ((C195009Hp) c0wf.getValue()).A01) != C0RG.A0Y && !a5v.A06) {
                                                    A5v.A03(a5v, j);
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            }
                        } else {
                            String str3 = c46087Lpo.A03;
                            if (str3 != null) {
                                CB6 cb62 = (CB6) AbstractC29061Hl.A06(fbUserSession, 82435);
                                long j2 = c46087Lpo.A00;
                                String str4 = c46087Lpo.A02;
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(cb62, 0);
                                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P2, new NsN(mailboxFutureImplA04, cb62, str3, str4, i3, 0, j2), false);
                                c49636Nrw = new C49636Nrw(str2, c46973MYsA00, 2);
                                mailboxFutureImplA04.addResultCallback(c49636Nrw);
                                if (z2) {
                                    long j3 = c46087Lpo.A00;
                                    a5v = (A5v) C1C7.A02(context, fbUserSession, 67021);
                                    synchronized (a5v) {
                                    }
                                }
                            }
                        }
                    }
                    ((C48394N2l) C273418w.A0D(messengerNudityProtectionODMLInferencing2.A02)).A00(iA03);
                } else {
                    mwt.A00(str2, "Failed to get predictions from mantle");
                    ((C48394N2l) C273418w.A0D(messengerNudityProtectionODMLInferencing2.A02)).A01(iA03, "Failed to get predictions from mantle");
                }
                return C0Es.A00;
            }
            objA0u = ols.A05;
            str2 = (String) ols.A04;
            bitmap2 = (Bitmap) ols.A03;
            messengerNudityProtectionODMLInferencing2 = (MessengerNudityProtectionODMLInferencing) ols.A02;
            C0AX.A01(objA00);
        }
        FbUserSession fbUserSession2 = messengerNudityProtectionODMLInferencing2.A05;
        mwt = new MWT();
        mwt.A00 = fbUserSession2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iA03 = AbstractC08010Dg.A01.A03();
        C0M4 c0m4 = messengerNudityProtectionODMLInferencing2.A02.A00;
        ((C48394N2l) c0m4.get()).A02(iA03, "NudityDetectionInferencingConfig");
        if (messengerNudityProtectionODMLInferencing2.A00 == null) {
            strA00 = AbstractC93724aA.A00(687);
        } else {
            String strBGH = C273418w.A0B(messengerNudityProtectionODMLInferencing2.A01).BGH(messengerNudityProtectionODMLInferencing2.A04);
            if (strBGH == null || strBGH.length() == 0) {
                strA00 = "Failed to get model path";
            } else {
                if (objA0u == null) {
                    if (bitmap2 != null) {
                        try {
                            objA0u = AbstractC44813L6s.A1Y(bitmap2);
                            C24750yX.A0C(objA0u);
                        } catch (Throwable th3) {
                            objA0u = AbstractC22352AkD.A0u(th3);
                        }
                        if (objA0u instanceof C0AK) {
                            objA0u = null;
                        }
                    }
                    return C0Es.A00;
                }
                if (objA0u == null) {
                    strA00 = "Failed to get image byte array";
                } else {
                    LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC44812L6r.A1a("useUInt8PixelDataType", new MantleDataValue(EnumC123975sa.A02, (Object) true), C18N.A17("imageDataPtr", new MantleDataValue(EnumC123975sa.A03, objA0u)), C18N.A17("modelPath", new MantleDataValue(EnumC123975sa.A0A, strBGH)), C18N.A17("cacheTTLSeconds", new MantleDataValue(EnumC123975sa.A05, new Long(1800L)))));
                    String strA0k = C18O.A0k(C1CO.A03(), 72905759884706293L);
                    MessengerMantle messengerMantle = messengerNudityProtectionODMLInferencing2.A00;
                    if (messengerMantle == null) {
                        C24750yX.A0O("messengerMantle");
                        throw C0RU.createAndThrow();
                    }
                    ListenableFuture listenableFutureRunMantleWithConfigStr = messengerMantle.runMantleWithConfigStr("NudityDetectionInferencingConfig", strA0k, AbstractC165607oQ.A0y(linkedHashMapA07));
                    C24750yX.A0C(listenableFutureRunMantleWithConfigStr);
                    ols.A02 = messengerNudityProtectionODMLInferencing2;
                    ols.A03 = str2;
                    ols.A04 = mwt;
                    context = null;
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
            }
        }
        mwt.A00(str2, strA00);
        ((C48394N2l) c0m4.get()).A01(iA03, strA00);
        return C0Es.A00;
    }
}
