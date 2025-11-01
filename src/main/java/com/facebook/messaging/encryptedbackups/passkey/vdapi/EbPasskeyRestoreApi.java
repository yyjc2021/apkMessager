package com.facebook.messaging.encryptedbackups.passkey.vdapi;

import android.content.Context;
import android.os.CancellationSignal;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.passkey.util.EbApiResultExtensionsKt;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.fbpay.w3c.security.SecurityProviderEphemeral;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165637oT;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44889LAi;
import p000X.AbstractC47192Me0;
import p000X.AbstractC48455N5v;
import p000X.AbstractC63672uT;
import p000X.AbstractC79343mQ;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C072509z;
import p000X.C09O;
import p000X.C09P;
import p000X.C09Q;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0MK;
import p000X.C0MR;
import p000X.C0RU;
import p000X.C14O;
import p000X.C18160ll;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C21100r6;
import p000X.C22433AlX;
import p000X.C22451Alr;
import p000X.C22476AmG;
import p000X.C22559Ane;
import p000X.C22571Anq;
import p000X.C22712AqD;
import p000X.C22A;
import p000X.C22I;
import p000X.C22W;
import p000X.C22X;
import p000X.C24750yX;
import p000X.C26063CQg;
import p000X.C27583Cy1;
import p000X.C29000Dkq;
import p000X.C29001Dkr;
import p000X.C29002Dks;
import p000X.C29003Dkt;
import p000X.C29006Dkw;
import p000X.C29677DwW;
import p000X.C29841DzM;
import p000X.C30851Pw;
import p000X.C36871Heg;
import p000X.C42811uK;
import p000X.C43993Koo;
import p000X.C44961LEk;
import p000X.C46074Lpb;
import p000X.C46075Lpc;
import p000X.C46076Lpd;
import p000X.C46090Lpv;
import p000X.C463021w;
import p000X.C46768MPa;
import p000X.C48069Mt4;
import p000X.C48302Myu;
import p000X.C48456N5w;
import p000X.C49575Nqq;
import p000X.C49576Nqr;
import p000X.C49577Nqs;
import p000X.C49578Nqt;
import p000X.C49579Nqu;
import p000X.C49580Nqv;
import p000X.C49581Nqw;
import p000X.C49582Nqx;
import p000X.C49583Nqy;
import p000X.C49584Nqz;
import p000X.C49943O5c;
import p000X.C4DE;
import p000X.C50239OHz;
import p000X.C50308OLd;
import p000X.CLS;
import p000X.CP0;
import p000X.E3Y;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC50416ORr;
import p000X.LAo;
import p000X.MH6;
import p000X.MHN;
import p000X.MNN;
import p000X.MYV;
import p000X.Ma7;
import p000X.NC1;
import p000X.NER;
import p000X.NGA;
import p000X.OPg;

/* loaded from: classes9.dex */
public final class EbPasskeyRestoreApi {
    public C22A A00;
    public C48302Myu A01;
    public C30851Pw A02;
    public C22571Anq A03;
    public C48456N5w A04;

    public static final Object A00(Context context, C46090Lpv c46090Lpv, C27583Cy1 c27583Cy1, Set set, InterfaceC09350Kg interfaceC09350Kg) {
        C44961LEk c44961LEk;
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        c42811uK.BUr(new E3Y(new CancellationSignal(), 11));
        if (c27583Cy1 != null) {
            c27583Cy1.A00("BLOKS_ASSERTION_FLOW_START");
        }
        MHN mhn = MHN.A03;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        C29677DwW c29677DwW = new C29677DwW(39, c27583Cy1, c42811uK);
        C29677DwW c29677DwW2 = new C29677DwW(40, c27583Cy1, c42811uK);
        C22476AmG c22476AmG = new C22476AmG(33, c27583Cy1, c42811uK);
        C29677DwW c29677DwW3 = new C29677DwW(41, c27583Cy1, c42811uK);
        OPg oPg = OPg.A00;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(oPg, 8);
        LAo lAoA00 = AbstractC44889LAi.A00(context, AbstractC93764aE.A08(context));
        SecurityProviderEphemeral.A01 = false;
        C46768MPa c46768MPa = (C46768MPa) SecurityProviderEphemeral.A00.invoke();
        String strA0n = null;
        synchronized (c46768MPa) {
            SecurityProviderEphemeral securityProviderEphemeral = c46768MPa.A00;
            C24750yX.A0G(securityProviderEphemeral, 0);
            MNN.A00 = AbstractC44812L6r.A16(securityProviderEphemeral.A02());
            C43993Koo c43993Koo = new C43993Koo(3, oPg, securityProviderEphemeral);
            C48069Mt4 c48069Mt4 = new C48069Mt4();
            String str2 = mhn.value;
            Map map = c48069Mt4.A02;
            map.put("entry_point", str2);
            BitSet bitSet = c48069Mt4.A00;
            bitSet.set(0);
            if (!set.isEmpty()) {
                map.put("allowable_credentials", set);
            }
            map.put("credit_card_id", null);
            if (c46090Lpv != null && (c44961LEk = c46090Lpv.A00) != null) {
                strA0n = AbstractC44811L6q.A0n(c44961LEk.A00, 11);
            }
            map.put("prf_input_first", strA0n);
            C36871Heg c36871HegA00 = C50239OHz.A00(c29677DwW2, c48069Mt4, 16);
            Map map2 = c48069Mt4.A01;
            map2.put("on_flow_success", c36871HegA00);
            map2.put("on_flow_error", C50239OHz.A00(c22476AmG, c48069Mt4, 14));
            map2.put("on_flow_cancel", C50239OHz.A00(c29677DwW3, c48069Mt4, 13));
            map2.put("on_flow_no_available_credentials", C50239OHz.A00(c29677DwW, c48069Mt4, 15));
            map2.put("on_entry_point_payments_autofill_success", C50239OHz.A00(c43993Koo, c48069Mt4, 12));
            if (!linkedHashMapA10.isEmpty()) {
                map.put("logging_params", linkedHashMapA10);
            }
            C49943O5c c49943O5c = new C49943O5c(0);
            if (bitSet.nextClearBit(0) < 1) {
                throw AnonymousClass001.A0P("Missing Required Props");
            }
            AbstractC165637oT.A0s(c49943O5c, "com.bloks.www.bloks.caa.passkey.assertion.async", map, map2).A00(context, lAoA00);
        }
        AbstractC47192Me0.A00(context, new C29677DwW(42, c27583Cy1, c42811uK));
        return c42811uK.A0F();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(C4DE c4de, C27583Cy1 c27583Cy1, EbPasskeyRestoreApi ebPasskeyRestoreApi, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        if (C22712AqD.A02(13, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(ebPasskeyRestoreApi, interfaceC09350Kg, 13);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c27583Cy1.A00("ADD_DEVICE_START");
            C22I c22iA0E = ebPasskeyRestoreApi.A00.A0E(CLS.A0F, str, AbstractC44810L6p.A0j(ebPasskeyRestoreApi.A02), null, null);
            c22712AqD.A01 = c4de;
            c22712AqD.A02 = c27583Cy1;
            c22712AqD.A03 = c4de;
            c22712AqD.A00 = 1;
            objA00 = EbApiResultExtensionsKt.A00(c22iA0E, c22712AqD);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c27583Cy1 = (C27583Cy1) c22712AqD.A02;
            c4de = (C4DE) c22712AqD.A01;
            C0AX.A01(objA00);
        }
        AbstractC63672uT abstractC63672uT = (AbstractC63672uT) objA00;
        if (abstractC63672uT instanceof C22X) {
            C24750yX.A0G(AbstractC44814L6t.A0B(abstractC63672uT), 1);
            c27583Cy1.A00("ADD_DEVICE_SUCCESS");
            return C0Es.A00;
        }
        if (!(abstractC63672uT instanceof C22W)) {
            throw C18N.A16();
        }
        c27583Cy1.A00("ADD_DEVICE_FAIL");
        c4de.Cka(C49575Nqq.A00);
        throw C0RU.createAndThrow();
    }

    public static final C09P A02(C26063CQg c26063CQg) {
        final C09Q c09qA05 = C09O.A05(C29841DzM.A00, AbstractC12100Xa.A0H(c26063CQg.A00));
        final C22559Ane c22559Ane = new C22559Ane(5);
        return C09O.A0A(new C072509z() { // from class: X.OQY
            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((C46076Lpd) obj).A02;
            }
        }, C09O.A06(C09O.A0A(new C22433AlX(NER.A00, 38), C09O.A06(C09O.A0A(new C072509z() { // from class: X.E59
            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((CZH) obj).A03;
            }
        }, new C0MR() { // from class: X.0oD
            @Override // p000X.C0MR
            public Iterator iterator() {
                C0MR c0mr = c09qA05;
                C24750yX.A0G(c0mr, 0);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C09O.A0B(arrayListA0t, c0mr);
                C0VB.A02(arrayListA0t, c22559Ane);
                return arrayListA0t.iterator();
            }
        })))));
    }

    public static void A03(C27583Cy1 c27583Cy1, String str) {
        c27583Cy1.A00(str);
        c27583Cy1.A01.flowEndFail(c27583Cy1.A00, str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0156 A[Catch: all -> 0x016b, 3mQ -> 0x016e, TryCatch #7 {3mQ -> 0x016e, all -> 0x016b, blocks: (B:97:0x0072, B:99:0x0078, B:101:0x0080, B:103:0x0084, B:125:0x0145, B:128:0x014d, B:133:0x016a, B:130:0x0156, B:132:0x0161), top: B:149:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0161 A[Catch: all -> 0x016b, 3mQ -> 0x016e, TryCatch #7 {3mQ -> 0x016e, all -> 0x016b, blocks: (B:97:0x0072, B:99:0x0078, B:101:0x0080, B:103:0x0084, B:125:0x0145, B:128:0x014d, B:133:0x016a, B:130:0x0156, B:132:0x0161), top: B:149:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0078 A[Catch: all -> 0x016b, 3mQ -> 0x016e, TryCatch #7 {3mQ -> 0x016e, all -> 0x016b, blocks: (B:97:0x0072, B:99:0x0078, B:101:0x0080, B:103:0x0084, B:125:0x0145, B:128:0x014d, B:133:0x016a, B:130:0x0156, B:132:0x0161), top: B:149:0x0072 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x011f -> B:119:0x0125). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x0145 -> B:149:0x0072). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(C26063CQg c26063CQg, C27583Cy1 c27583Cy1, List list, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29001Dkr c29001Dkr;
        C463021w c463021w;
        AbstractC63672uT abstractC63672uTA00;
        Iterator it;
        EbPasskeyRestoreApi ebPasskeyRestoreApi;
        C463021w c463021w2;
        C4DE c4de;
        Object obj;
        byte[] bArrDecode;
        C4DE c4de2;
        C27583Cy1 c27583Cy12 = c27583Cy1;
        if (C29001Dkr.A00(0, interfaceC09350Kg)) {
            c29001Dkr = (C29001Dkr) interfaceC09350Kg;
            int i = c29001Dkr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29001Dkr.A00 = i - Integer.MIN_VALUE;
            } else {
                c29001Dkr = new C29001Dkr(this, interfaceC09350Kg, 0);
            }
        }
        Object obj2 = c29001Dkr.A07;
        C0AY c0ay = C0AY.A02;
        int i2 = c29001Dkr.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C463021w c463021w3 = (C463021w) c29001Dkr.A06;
            it = (Iterator) c29001Dkr.A05;
            c4de = (C4DE) c29001Dkr.A04;
            c463021w2 = (C463021w) c29001Dkr.A03;
            c27583Cy12 = (C27583Cy1) c29001Dkr.A02;
            ebPasskeyRestoreApi = (EbPasskeyRestoreApi) c29001Dkr.A01;
            try {
                C0AX.A01(obj2);
                c4de2 = c4de;
            } catch (AbstractC79343mQ e) {
                abstractC63672uTA00 = AbstractC63672uT.A00(c463021w3, e);
                c4de = c4de;
            } catch (Throwable th) {
                c463021w3.A00();
                Ma7.A00(th);
                throw th;
            }
            abstractC63672uTA00 = AbstractC44814L6t.A0A(c463021w3, NGA.A00);
            c4de = c4de2;
            while (it.hasNext()) {
                C0MK c0mk = (C0MK) it.next();
                if (abstractC63672uTA00 == null || (abstractC63672uTA00 instanceof C22W)) {
                    C46076Lpd c46076Lpd = (C46076Lpd) c0mk.first;
                    String str = c46076Lpd.A04;
                    C46090Lpv c46090Lpv = c46076Lpd.A02;
                    c27583Cy12.A01("credential_id", str);
                    c27583Cy12.A01("prf_input", AbstractC44811L6q.A0n(c46090Lpv.A00.A00, 11));
                    c463021w3 = new C463021w();
                    C46074Lpb c46074Lpb = (C46074Lpb) c0mk.third;
                    C46075Lpc c46075Lpc = c46076Lpd.A01;
                    MYV myvA00 = NC1.A00(c46074Lpb, c46075Lpc.A04, c46075Lpc.A03);
                    if (myvA00 != null) {
                        c27583Cy12.A00("ENCRYPTION_KEY_DERIVATION_SUCCESS");
                        String str2 = c46076Lpd.A03;
                        C24750yX.A0G(str2, 1);
                        String strA0v = null;
                        try {
                            try {
                            } catch (IllegalArgumentException e2) {
                                C18960nH.A0Q("EncodingUtil", e2, "Failed to decode buffer source");
                                bArrDecode = null;
                            }
                        } catch (Exception e3) {
                            C18960nH.A0Q("CryptoUtil", e3, "decryptRecoveryCode");
                        }
                        bArrDecode = Base64.decode(str2, 11);
                        if (bArrDecode != null) {
                            byte[] bArrA0Q = C14O.A0Q(bArrDecode, 0, 12);
                            byte[] bArrA0Q2 = C14O.A0Q(bArrDecode, 12, bArrDecode.length);
                            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                            cipher.init(2, AbstractC44810L6p.A11(myvA00.A00.A00), new IvParameterSpec(bArrA0Q));
                            byte[] bArrDoFinal = cipher.doFinal(bArrA0Q2);
                            C24750yX.A0C(bArrDoFinal);
                            strA0v = AbstractC44810L6p.A0v(bArrDoFinal);
                        }
                        if (strA0v != null) {
                            c27583Cy12.A00("DECRYPT_RECOVERY_CODE_SUCCESS");
                            c29001Dkr.A01 = ebPasskeyRestoreApi;
                            c29001Dkr.A02 = c27583Cy12;
                            c29001Dkr.A03 = c463021w2;
                            c29001Dkr.A04 = c4de;
                            c29001Dkr.A05 = it;
                            c29001Dkr.A06 = c463021w3;
                            c29001Dkr.A00 = 1;
                            c4de2 = c4de;
                            if (A01(c463021w3, c27583Cy12, ebPasskeyRestoreApi, strA0v, c29001Dkr) == c0ay) {
                                return c0ay;
                            }
                            abstractC63672uTA00 = AbstractC44814L6t.A0A(c463021w3, NGA.A00);
                            c4de = c4de2;
                            while (it.hasNext()) {
                                try {
                                } catch (AbstractC79343mQ e4) {
                                    e = e4;
                                    c463021w = c463021w2;
                                    return AbstractC63672uT.A00(c463021w, e);
                                } catch (Throwable th2) {
                                    th = th2;
                                    c463021w = c463021w2;
                                    c463021w.A00();
                                    Ma7.A00(th);
                                    throw th;
                                }
                            }
                        } else {
                            c27583Cy12.A00("DECRYPT_RECOVERY_CODE_FAIL");
                            obj = C49584Nqz.A00;
                        }
                    } else {
                        c27583Cy12.A00("ENCRYPTION_KEY_DERIVATION_FAIL");
                        obj = C49577Nqs.A00;
                    }
                    c463021w3.Cka(obj);
                    throw C0RU.createAndThrow();
                }
            }
            if (abstractC63672uTA00 == null) {
                return AbstractC44814L6t.A0A(c463021w2, (NGA) c4de.ABX(abstractC63672uTA00));
            }
            c4de.Cka(C49578Nqt.A00);
            throw C0RU.createAndThrow();
        }
        C0AX.A01(obj2);
        c463021w = new C463021w();
        abstractC63672uTA00 = null;
        try {
            List listA03 = C09O.A03(new C18160ll(new C50308OLd(c26063CQg, list, null), 1));
            if (listA03.isEmpty()) {
                c27583Cy12.A00("NO_VD_FOR_CHOSEN_CREDENTIAL");
                c463021w.Cka(C49578Nqt.A00);
                throw C0RU.createAndThrow();
            }
            it = listA03.iterator();
            ebPasskeyRestoreApi = this;
            c463021w2 = c463021w;
            c4de = c463021w;
            while (it.hasNext()) {
            }
            if (abstractC63672uTA00 == null) {
            }
        } catch (AbstractC79343mQ e5) {
            e = e5;
            return AbstractC63672uT.A00(c463021w, e);
        } catch (Throwable th3) {
            th = th3;
            c463021w.A00();
            Ma7.A00(th);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00f3 A[Catch: all -> 0x0166, 3mQ -> 0x0168, TRY_ENTER, TryCatch #5 {3mQ -> 0x0168, all -> 0x0166, blocks: (B:110:0x011d, B:111:0x0120, B:105:0x00f3, B:107:0x0101, B:113:0x012d, B:123:0x0161, B:124:0x0165, B:122:0x015c, B:93:0x00a2, B:94:0x00a5, B:96:0x00c1, B:98:0x00cb, B:115:0x0139, B:117:0x0140, B:118:0x0149, B:119:0x014a, B:120:0x014b, B:121:0x0151), top: B:137:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015c A[Catch: all -> 0x0166, 3mQ -> 0x0168, TryCatch #5 {3mQ -> 0x0168, all -> 0x0166, blocks: (B:110:0x011d, B:111:0x0120, B:105:0x00f3, B:107:0x0101, B:113:0x012d, B:123:0x0161, B:124:0x0165, B:122:0x015c, B:93:0x00a2, B:94:0x00a5, B:96:0x00c1, B:98:0x00cb, B:115:0x0139, B:117:0x0140, B:118:0x0149, B:119:0x014a, B:120:0x014b, B:121:0x0151), top: B:137:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0038  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.21w] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.21w] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.4DE] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.4DE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.4DE] */
    /* JADX WARN: Type inference failed for: r4v6, types: [X.4DE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(FbUserSession fbUserSession, C22571Anq c22571Anq, C27583Cy1 c27583Cy1, String str, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29003Dkt c29003Dkt;
        C463021w c463021w;
        C463021w c463021w2;
        EbPasskeyRestoreApi ebPasskeyRestoreApi;
        C463021w c463021w3;
        C26063CQg c26063CQg;
        Set setA04;
        C4DE c4de;
        C22571Anq c22571Anq2 = c22571Anq;
        C27583Cy1 c27583Cy12 = c27583Cy1;
        String str2 = str;
        ?? r3 = 1;
        if (C29003Dkt.A00(1, interfaceC09350Kg)) {
            c29003Dkt = (C29003Dkt) interfaceC09350Kg;
            int i = c29003Dkt.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29003Dkt.A00 = i - Integer.MIN_VALUE;
            } else {
                c29003Dkt = new C29003Dkt(this, interfaceC09350Kg, 1);
            }
        }
        Object objA08 = c29003Dkt.A09;
        C0AY c0ay = C0AY.A02;
        ?? r2 = c29003Dkt.A00;
        try {
            try {
                if (r2 == 0) {
                    C0AX.A01(objA08);
                    C463021w c463021w4 = new C463021w();
                    try {
                        c29003Dkt.A01 = this;
                        c29003Dkt.A02 = fbUserSession;
                        c29003Dkt.A03 = str2;
                        c29003Dkt.A04 = c27583Cy12;
                        c29003Dkt.A05 = c22571Anq2;
                        c29003Dkt.A06 = c463021w4;
                        c29003Dkt.A07 = c463021w4;
                        c29003Dkt.A08 = c463021w4;
                        c29003Dkt.A00 = 1;
                        objA08 = A08(c27583Cy12, c29003Dkt);
                        if (objA08 == c0ay) {
                            return c0ay;
                        }
                        c463021w = c463021w4;
                        c463021w2 = c463021w4;
                        ebPasskeyRestoreApi = this;
                        c463021w3 = c463021w4;
                    } catch (AbstractC79343mQ e) {
                        e = e;
                        r2 = c463021w4;
                        return AbstractC63672uT.A00(r2, e);
                    } catch (Throwable th) {
                        th = th;
                        r2 = c463021w4;
                        r2.A00();
                        Ma7.A00(th);
                        throw th;
                    }
                } else {
                    if (r2 != 1) {
                        if (r2 != 2) {
                            if (r2 != 3) {
                                throw AnonymousClass001.A0N();
                            }
                            C4DE c4de2 = (C4DE) c29003Dkt.A02;
                            c463021w = (C463021w) c29003Dkt.A01;
                            C0AX.A01(objA08);
                            c4de = c4de2;
                            return AbstractC44814L6t.A0A(c463021w, (NGA) c4de.ABX((AbstractC63672uT) objA08));
                        }
                        setA04 = (Set) c29003Dkt.A07;
                        c26063CQg = (C26063CQg) c29003Dkt.A06;
                        C4DE c4de3 = (C4DE) c29003Dkt.A05;
                        c463021w = (C463021w) c29003Dkt.A04;
                        c27583Cy12 = (C27583Cy1) c29003Dkt.A03;
                        str2 = (String) c29003Dkt.A02;
                        ebPasskeyRestoreApi = (EbPasskeyRestoreApi) c29003Dkt.A01;
                        C0AX.A01(objA08);
                        r3 = c4de3;
                        if (AnonymousClass001.A1U(objA08)) {
                            r3.Cka(C49582Nqx.A00);
                        } else {
                            List listA01 = ebPasskeyRestoreApi.A01.A01(MH6.A02, str2, setA04);
                            if (!listA01.isEmpty()) {
                                c27583Cy12.A00("PRF_OUTPUT_FOUND");
                                c29003Dkt.A01 = c463021w;
                                c29003Dkt.A02 = r3;
                                c29003Dkt.A03 = null;
                                c29003Dkt.A04 = null;
                                c29003Dkt.A05 = null;
                                c29003Dkt.A06 = null;
                                c29003Dkt.A07 = null;
                                c29003Dkt.A00 = 3;
                                objA08 = ebPasskeyRestoreApi.A04(c26063CQg, c27583Cy12, listA01, c29003Dkt);
                                c4de = r3;
                                if (objA08 == c0ay) {
                                    return c0ay;
                                }
                                return AbstractC44814L6t.A0A(c463021w, (NGA) c4de.ABX((AbstractC63672uT) objA08));
                            }
                            c27583Cy12.A00("PRF_OUTPUT_MISSING");
                            r3.Cka(C49583Nqy.A00);
                        }
                        throw C0RU.createAndThrow();
                    }
                    ?? r4 = (C4DE) c29003Dkt.A08;
                    ?? r32 = (C4DE) c29003Dkt.A07;
                    c463021w = (C463021w) c29003Dkt.A06;
                    c22571Anq2 = (C22571Anq) c29003Dkt.A05;
                    c27583Cy12 = (C27583Cy1) c29003Dkt.A04;
                    str2 = (String) c29003Dkt.A03;
                    ebPasskeyRestoreApi = (EbPasskeyRestoreApi) c29003Dkt.A01;
                    C0AX.A01(objA08);
                    c463021w2 = r32;
                    c463021w3 = r4;
                }
                c26063CQg = (C26063CQg) c463021w3.ABX((AbstractC63672uT) objA08);
                setA04 = C09O.A04(C09O.A0A(new C072509z() { // from class: X.OQX
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj) {
                        return ((C46076Lpd) obj).A04;
                    }
                }, EbPasskeyCommonApiKt.A01(c26063CQg)));
                if (setA04.isEmpty()) {
                    c27583Cy12.A00("PASSKEY_VD_MISSING");
                    c463021w2.Cka(C49580Nqv.A00);
                } else {
                    Object objA02 = C09O.A02(A02(c26063CQg));
                    if (objA02 != null) {
                        C46090Lpv c46090Lpv = (C46090Lpv) objA02;
                        Context context = (Context) c22571Anq2.A00;
                        c29003Dkt.A01 = ebPasskeyRestoreApi;
                        c29003Dkt.A02 = str2;
                        c29003Dkt.A03 = c27583Cy12;
                        c29003Dkt.A04 = c463021w;
                        c29003Dkt.A05 = c463021w2;
                        c29003Dkt.A06 = c26063CQg;
                        c29003Dkt.A07 = setA04;
                        c29003Dkt.A08 = null;
                        c29003Dkt.A00 = 2;
                        objA08 = A00(context, c46090Lpv, c27583Cy12, setA04, c29003Dkt);
                        r3 = c463021w2;
                        if (objA08 == c0ay) {
                            return c0ay;
                        }
                        if (AnonymousClass001.A1U(objA08)) {
                        }
                    } else {
                        c463021w2.Cka(C49580Nqv.A00);
                    }
                }
                throw C0RU.createAndThrow();
            } catch (AbstractC79343mQ e2) {
                e = e2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            Ma7.A00(th3);
            if (!(th3 instanceof CP0)) {
                throw th3;
            }
            r3.Cka(C49576Nqr.A00);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(FbUserSession fbUserSession, C27583Cy1 c27583Cy1, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29000Dkq c29000Dkq;
        C463021w c463021w;
        C22571Anq c22571Anq;
        C27583Cy1 c27583Cy12 = c27583Cy1;
        if (C29000Dkq.A00(1, interfaceC09350Kg)) {
            c29000Dkq = (C29000Dkq) interfaceC09350Kg;
            int i = c29000Dkq.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                c29000Dkq.A00 = i2;
                c463021w = i2;
            } else {
                c29000Dkq = new C29000Dkq(this, interfaceC09350Kg, 1);
                c463021w = i;
            }
        }
        Object objA05 = c29000Dkq.A06;
        Object obj = C0AY.A02;
        int i3 = c29000Dkq.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objA05);
                C463021w c463021w2 = new C463021w();
                c22571Anq = this.A03;
                if (c22571Anq == null) {
                    c463021w2.Cka(C49580Nqv.A00);
                    throw C0RU.createAndThrow();
                }
                c27583Cy12.A01.flowStart(c27583Cy12.A00, new UserFlowConfig("passkey_login", false));
                c27583Cy12.A01.flowAnnotate(c27583Cy12.A00, "gms_version", C48456N5w.A00());
                AbstractC48455N5v.A01((Context) c22571Anq.A00, c27583Cy12);
                c29000Dkq.A01 = this;
                c29000Dkq.A02 = fbUserSession;
                c29000Dkq.A03 = c27583Cy12;
                c29000Dkq.A04 = c463021w2;
                c29000Dkq.A05 = c22571Anq;
                c29000Dkq.A00 = 1;
                objA05 = A05(fbUserSession, c22571Anq, c27583Cy12, str, c29000Dkq);
                if (objA05 == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                c22571Anq = (C22571Anq) c29000Dkq.A05;
                c27583Cy12 = (C27583Cy1) c29000Dkq.A03;
                C0AX.A01(objA05);
            }
            AbstractC63672uT abstractC63672uT = (AbstractC63672uT) objA05;
            AbstractC48455N5v.A00((Context) c22571Anq.A00, c27583Cy12);
            if (abstractC63672uT instanceof C22X) {
                c27583Cy12.A01.flowEndSuccess(c27583Cy12.A00);
                return abstractC63672uT;
            }
            if (!(abstractC63672uT instanceof C22W)) {
                throw C18N.A16();
            }
            InterfaceC50416ORr interfaceC50416ORr = (InterfaceC50416ORr) ((C22W) abstractC63672uT).A00;
            if (interfaceC50416ORr instanceof C49576Nqr) {
                c27583Cy12.A01.flowEndCancel(c27583Cy12.A00, CancelReason.USER_CANCELLED);
                return abstractC63672uT;
            }
            if (C24750yX.areEqual(interfaceC50416ORr, C49583Nqy.A00)) {
                c27583Cy12.A01.flowEndFail(c27583Cy12.A00, "PRF_RESULT_NOT_FOUND", null);
                return abstractC63672uT;
            }
            if (C24750yX.areEqual(interfaceC50416ORr, C49581Nqw.A00)) {
                A03(c27583Cy12, "NOT_PUBLIC_KEY_CREDENTIAL");
                return abstractC63672uT;
            }
            if (C24750yX.areEqual(interfaceC50416ORr, C49579Nqu.A00) || C24750yX.areEqual(interfaceC50416ORr, C49578Nqt.A00)) {
                A03(c27583Cy12, "FETCH_VD_LIST_FAIL");
                return abstractC63672uT;
            }
            if (C24750yX.areEqual(interfaceC50416ORr, C49577Nqs.A00)) {
                A03(c27583Cy12, "ENCRYPTION_KEY_DERIVATION_FAIL");
                return abstractC63672uT;
            }
            if (C24750yX.areEqual(interfaceC50416ORr, C49584Nqz.A00)) {
                A03(c27583Cy12, "RC_DECRYPTION_FAIL");
                return abstractC63672uT;
            }
            if (C24750yX.areEqual(interfaceC50416ORr, C49575Nqq.A00)) {
                A03(c27583Cy12, "ADD_DEVICE_FAIL");
                return abstractC63672uT;
            }
            if (C24750yX.areEqual(interfaceC50416ORr, C49582Nqx.A00)) {
                A03(c27583Cy12, "PASSKEY_ID_NOT_FOUND_IN_RESPONSE");
                return abstractC63672uT;
            }
            if (!C24750yX.areEqual(interfaceC50416ORr, C49580Nqv.A00)) {
                throw C18N.A16();
            }
            A03(c27583Cy12, "NO_PASSKEY_VDS_EXIST");
            return abstractC63672uT;
        } catch (AbstractC79343mQ e) {
            return AbstractC63672uT.A00(c463021w, e);
        } catch (Throwable th) {
            c463021w.A00();
            Ma7.A00(th);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x002c  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v9, types: [X.21w] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A07(C27583Cy1 c27583Cy1, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29002Dks c29002Dks;
        C4DE c463021w;
        List listA01;
        EbPasskeyRestoreApi ebPasskeyRestoreApi;
        C4DE c4de;
        C4DE c4de2;
        C463021w c463021w2 = 1;
        c463021w2 = 1;
        if (C29002Dks.A00(1, interfaceC09350Kg)) {
            c29002Dks = (C29002Dks) interfaceC09350Kg;
            int i = c29002Dks.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29002Dks.A00 = i - Integer.MIN_VALUE;
            } else {
                c29002Dks = new C29002Dks(this, interfaceC09350Kg, 1);
            }
        }
        Object objA08 = c29002Dks.A08;
        C0AY c0ay = C0AY.A02;
        int i2 = c29002Dks.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA08);
                c463021w = new C463021w();
                try {
                    listA01 = this.A01.A01(MH6.A02, str, null);
                    if (listA01.isEmpty()) {
                        c27583Cy1.A00("PRF_OUTPUT_MISSING");
                        c463021w.Cka(C49583Nqy.A00);
                        throw C0RU.createAndThrow();
                    }
                    c27583Cy1.A00("PRF_OUTPUT_FOUND");
                    c29002Dks.A01 = this;
                    c29002Dks.A02 = str;
                    c29002Dks.A03 = c27583Cy1;
                    c29002Dks.A04 = c463021w;
                    c29002Dks.A05 = listA01;
                    c29002Dks.A06 = c463021w;
                    c29002Dks.A07 = c463021w;
                    c29002Dks.A00 = 1;
                    objA08 = A08(c27583Cy1, c29002Dks);
                    if (objA08 == c0ay) {
                        return c0ay;
                    }
                    ebPasskeyRestoreApi = this;
                    c4de = c463021w;
                    c4de2 = c463021w;
                } catch (AbstractC79343mQ e) {
                    e = e;
                    c463021w2 = c463021w;
                    return AbstractC63672uT.A00(c463021w2, e);
                } catch (Throwable th) {
                    th = th;
                    c463021w2 = c463021w;
                    c463021w2.A00();
                    Ma7.A00(th);
                    throw th;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    c4de2 = (C4DE) c29002Dks.A02;
                    C463021w c463021w3 = (C463021w) c29002Dks.A01;
                    C0AX.A01(objA08);
                    c463021w2 = c463021w3;
                    return AbstractC44814L6t.A0A(c463021w2, (NGA) c4de2.ABX((AbstractC63672uT) objA08));
                }
                c463021w = (C4DE) c29002Dks.A07;
                c4de2 = (C4DE) c29002Dks.A06;
                listA01 = (List) c29002Dks.A05;
                C463021w c463021w4 = (C463021w) c29002Dks.A04;
                c27583Cy1 = (C27583Cy1) c29002Dks.A03;
                ebPasskeyRestoreApi = (EbPasskeyRestoreApi) c29002Dks.A01;
                C0AX.A01(objA08);
                c4de = c463021w4;
            }
            C26063CQg c26063CQg = (C26063CQg) c463021w.ABX((AbstractC63672uT) objA08);
            c29002Dks.A01 = c4de;
            c29002Dks.A02 = c4de2;
            c29002Dks.A03 = null;
            c29002Dks.A04 = null;
            c29002Dks.A05 = null;
            c29002Dks.A06 = null;
            c29002Dks.A07 = null;
            c29002Dks.A00 = 2;
            objA08 = ebPasskeyRestoreApi.A04(c26063CQg, c27583Cy1, listA01, c29002Dks);
            c463021w2 = c4de;
            if (objA08 == c0ay) {
                return c0ay;
            }
            return AbstractC44814L6t.A0A(c463021w2, (NGA) c4de2.ABX((AbstractC63672uT) objA08));
        } catch (AbstractC79343mQ e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A08(C27583Cy1 c27583Cy1, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(26, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(this, interfaceC09350Kg, 26);
            }
        }
        Object objA00 = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C22A c22a = this.A00;
            c29006Dkw.A00 = 1;
            objA00 = EbPasskeyCommonApiKt.A00(c22a, c27583Cy1, c29006Dkw);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        AbstractC63672uT abstractC63672uT = (AbstractC63672uT) objA00;
        if (abstractC63672uT instanceof C22X) {
            return AbstractC44814L6t.A0B(abstractC63672uT);
        }
        if (abstractC63672uT instanceof C22W) {
            return new C22W(C49579Nqu.A00);
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A09(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        if (C22451Alr.A01(44, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(this, interfaceC09350Kg, 44);
            }
        }
        Object objA00 = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C22A c22a = this.A00;
            c22451Alr.A01 = this;
            c22451Alr.A00 = 1;
            objA00 = EbPasskeyCommonApiKt.A00(c22a, null, c22451Alr);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object c22x = (AbstractC63672uT) objA00;
        if (c22x instanceof C22X) {
            c22x = new C22X(A02((C26063CQg) ((C22X) c22x).A00));
        } else if (!(c22x instanceof C22W)) {
            throw C18N.A16();
        }
        if (c22x instanceof C22X) {
            return ((C22X) c22x).A00;
        }
        if (c22x instanceof C22W) {
            return C21100r6.A00;
        }
        throw C18N.A16();
    }
}
