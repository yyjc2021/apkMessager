package com.facebook.messaging.encryptedbackups.passkey.vdapi;

import android.content.Context;
import android.os.CancellationSignal;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.passkey.util.EbApiResultExtensionsKt;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22351AkC;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44889LAi;
import p000X.AbstractC47192Me0;
import p000X.AbstractC48455N5v;
import p000X.AbstractC62092re;
import p000X.AbstractC63672uT;
import p000X.AbstractC79343mQ;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass062;
import p000X.BTR;
import p000X.C03R;
import p000X.C05A;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0MR;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C14O;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22388Ako;
import p000X.C22476AmG;
import p000X.C22571Anq;
import p000X.C22712AqD;
import p000X.C22A;
import p000X.C22B;
import p000X.C22C;
import p000X.C22I;
import p000X.C22W;
import p000X.C22X;
import p000X.C24750yX;
import p000X.C26063CQg;
import p000X.C27583Cy1;
import p000X.C29001Dkr;
import p000X.C29002Dks;
import p000X.C29003Dkt;
import p000X.C29007Dkx;
import p000X.C29008Dky;
import p000X.C29677DwW;
import p000X.C29970E3l;
import p000X.C30851Pw;
import p000X.C36871Heg;
import p000X.C42811uK;
import p000X.C44961LEk;
import p000X.C46074Lpb;
import p000X.C46075Lpc;
import p000X.C46076Lpd;
import p000X.C46084Lpl;
import p000X.C46090Lpv;
import p000X.C463021w;
import p000X.C48070Mt5;
import p000X.C48302Myu;
import p000X.C48456N5w;
import p000X.C49585Nr0;
import p000X.C49586Nr1;
import p000X.C49587Nr2;
import p000X.C49943O5c;
import p000X.C4DE;
import p000X.C50239OHz;
import p000X.CLS;
import p000X.E3Y;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC50417ORs;
import p000X.InterfaceExecutorC879147r;
import p000X.LAo;
import p000X.Lr9;
import p000X.MGP;
import p000X.MH6;
import p000X.MHN;
import p000X.MYV;
import p000X.Ma7;
import p000X.NC1;
import p000X.NGA;
import p000X.NGB;
import p000X.NGC;
import p000X.NGD;
import p000X.S0X;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class EbPasskeySetupApi {
    public C22A A00;
    public C48302Myu A01;
    public C30851Pw A02;
    public C48456N5w A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00bd A[Catch: all -> 0x011c, 3mQ -> 0x0124, TryCatch #3 {3mQ -> 0x0124, all -> 0x011c, blocks: (B:89:0x00b4, B:90:0x00b7, B:92:0x00bd, B:93:0x00c1, B:95:0x00cc, B:97:0x00d0, B:99:0x00e3, B:111:0x0117, B:112:0x011b, B:84:0x0079, B:86:0x008d, B:100:0x00e9, B:102:0x00f9, B:103:0x00fd, B:101:0x00f4, B:105:0x00ff, B:107:0x0104, B:109:0x0108, B:110:0x0116, B:81:0x0072, B:82:0x0075, B:78:0x005d), top: B:119:0x0024, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00cc A[Catch: all -> 0x011c, 3mQ -> 0x0124, TryCatch #3 {3mQ -> 0x0124, all -> 0x011c, blocks: (B:89:0x00b4, B:90:0x00b7, B:92:0x00bd, B:93:0x00c1, B:95:0x00cc, B:97:0x00d0, B:99:0x00e3, B:111:0x0117, B:112:0x011b, B:84:0x0079, B:86:0x008d, B:100:0x00e9, B:102:0x00f9, B:103:0x00fd, B:101:0x00f4, B:105:0x00ff, B:107:0x0104, B:109:0x0108, B:110:0x0116, B:81:0x0072, B:82:0x0075, B:78:0x005d), top: B:119:0x0024, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Context context, FbUserSession fbUserSession, C27583Cy1 c27583Cy1, EbPasskeySetupApi ebPasskeySetupApi, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29001Dkr c29001Dkr;
        C4DE c4de;
        C463021w c463021w;
        C4DE c4de2;
        C463021w c463021w2;
        AbstractC63672uT abstractC63672uT;
        AbstractC63672uT c22w;
        EbPasskeySetupApi ebPasskeySetupApi2 = ebPasskeySetupApi;
        String str2 = str;
        C27583Cy1 c27583Cy12 = c27583Cy1;
        if (C29001Dkr.A00(1, interfaceC09350Kg)) {
            c29001Dkr = (C29001Dkr) interfaceC09350Kg;
            int i = c29001Dkr.A00;
            c463021w = -2147483648;
            c463021w = -2147483648;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                c29001Dkr.A00 = i2;
                c4de = i2;
            } else {
                c29001Dkr = new C29001Dkr(ebPasskeySetupApi2, interfaceC09350Kg, 1);
                c4de = i;
            }
        }
        Object objA01 = c29001Dkr.A07;
        C0AY c0ay = C0AY.A02;
        int i3 = c29001Dkr.A00;
        try {
            try {
                if (i3 == 0) {
                    C0AX.A01(objA01);
                    C463021w c463021w3 = new C463021w();
                    c4de = c463021w3;
                    c29001Dkr.A01 = ebPasskeySetupApi2;
                    c29001Dkr.A02 = fbUserSession;
                    c29001Dkr.A03 = str2;
                    c29001Dkr.A04 = c27583Cy12;
                    c29001Dkr.A05 = c463021w3;
                    c29001Dkr.A06 = c463021w3;
                    c29001Dkr.A00 = 1;
                    objA01 = A01(context, c27583Cy12, c29001Dkr);
                    c463021w = c463021w3;
                    if (objA01 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C4DE c4de3 = (C4DE) c29001Dkr.A02;
                        C463021w c463021w4 = (C463021w) c29001Dkr.A01;
                        C0AX.A01(objA01);
                        c463021w2 = c463021w4;
                        c4de2 = c4de3;
                        abstractC63672uT = (AbstractC63672uT) objA01;
                        if (!(abstractC63672uT instanceof C22X)) {
                            c22w = AbstractC44814L6t.A0B(abstractC63672uT);
                        } else {
                            if (!(abstractC63672uT instanceof C22W)) {
                                throw C18N.A16();
                            }
                            MGP mgp = (MGP) ((C22W) abstractC63672uT).A00;
                            C24750yX.A0G(mgp, 1);
                            Lr9 lr9 = new Lr9();
                            lr9.A00 = mgp;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c22w = new C22W(lr9);
                        }
                        return AbstractC44814L6t.A0A(c463021w2, (NGA) c4de2.ABX(c22w));
                    }
                    C4DE c4de4 = (C4DE) c29001Dkr.A06;
                    C463021w c463021w5 = (C463021w) c29001Dkr.A05;
                    c27583Cy12 = (C27583Cy1) c29001Dkr.A04;
                    str2 = (String) c29001Dkr.A03;
                    ebPasskeySetupApi2 = (EbPasskeySetupApi) c29001Dkr.A01;
                    C0AX.A01(objA01);
                    c463021w = c463021w5;
                    c4de = c4de4;
                }
                String str3 = (String) objA01;
                if (str3 != null) {
                    C03R c03r = (C03R) AbstractC12100Xa.A0V(ebPasskeySetupApi2.A01.A01(MH6.A03, str2, C18N.A13(str3)));
                    if (c03r != null) {
                        c27583Cy12.A00("PRF_OUTPUT_FOUND");
                        C46074Lpb c46074Lpb = (C46074Lpb) c03r.second;
                        C46084Lpl c46084Lpl = (C46084Lpl) c03r.first;
                        String str4 = c46084Lpl.A02;
                        C46090Lpv c46090Lpv = c46084Lpl.A01;
                        c29001Dkr.A01 = c463021w;
                        c29001Dkr.A02 = c4de;
                        c29001Dkr.A03 = null;
                        c29001Dkr.A04 = null;
                        c29001Dkr.A05 = null;
                        c29001Dkr.A06 = null;
                        c29001Dkr.A00 = 2;
                        objA01 = A04(c46074Lpb, c46090Lpv, c27583Cy12, ebPasskeySetupApi2, str4, str2, c29001Dkr);
                        c463021w2 = c463021w;
                        c4de2 = c4de;
                        if (objA01 == c0ay) {
                            return c0ay;
                        }
                        abstractC63672uT = (AbstractC63672uT) objA01;
                        if (!(abstractC63672uT instanceof C22X)) {
                        }
                        return AbstractC44814L6t.A0A(c463021w2, (NGA) c4de2.ABX(c22w));
                    }
                    c27583Cy12.A00("PRF_OUTPUT_MISSING");
                    c4de.Cka(C49587Nr2.A00);
                } else {
                    c4de.Cka(C49586Nr1.A00);
                }
                throw C0RU.createAndThrow();
            } finally {
            }
        } catch (AbstractC79343mQ e) {
            return AbstractC63672uT.A00(c463021w, e);
        } catch (Throwable th) {
            c463021w.A00();
            Ma7.A00(th);
            throw th;
        }
    }

    public static final Object A01(Context context, C27583Cy1 c27583Cy1, InterfaceC09350Kg interfaceC09350Kg) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        c42811uK.BUr(new E3Y(new CancellationSignal(), 12));
        if (c27583Cy1 != null) {
            c27583Cy1.A00("BLOKS_CREATION_FLOW_START");
        }
        MHN mhn = MHN.A03;
        C22476AmG c22476AmG = new C22476AmG(34, c27583Cy1, c42811uK);
        C22476AmG c22476AmG2 = new C22476AmG(35, c27583Cy1, c42811uK);
        C29970E3l c29970E3l = new C29970E3l(38, c42811uK, c27583Cy1);
        C18O.A1O(context, 0, C05A.A0E());
        LAo lAoA00 = AbstractC44889LAi.A00(context, AbstractC93764aE.A08(context));
        C48070Mt5 c48070Mt5 = new C48070Mt5();
        String str2 = mhn.value;
        Map map = c48070Mt5.A02;
        map.put("entry_point", str2);
        BitSet bitSet = c48070Mt5.A00;
        bitSet.set(0);
        map.put("prf_input_first", null);
        C36871Heg c36871HegA00 = C50239OHz.A00(c22476AmG, c48070Mt5, 19);
        Map map2 = c48070Mt5.A01;
        map2.put("on_flow_success", c36871HegA00);
        map2.put("on_flow_error", C50239OHz.A00(c22476AmG2, c48070Mt5, 18));
        map2.put("on_flow_cancel", C50239OHz.A00(c29970E3l, c48070Mt5, 17));
        C49943O5c c49943O5c = new C49943O5c(1);
        if (bitSet.nextClearBit(0) < 1) {
            throw AnonymousClass001.A0P("Missing Required Props");
        }
        AbstractC165637oT.A0s(c49943O5c, "com.bloks.www.bloks.caa.passkey.creation.async", map, map2).A00(context, lAoA00);
        AbstractC47192Me0.A00(context, new C29677DwW(43, c27583Cy1, c42811uK));
        return c42811uK.A0F();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(C4DE c4de, C27583Cy1 c27583Cy1, C46076Lpd c46076Lpd, EbPasskeySetupApi ebPasskeySetupApi, InterfaceC09350Kg interfaceC09350Kg) throws JSONException {
        C22712AqD c22712AqD;
        if (C22712AqD.A02(15, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(ebPasskeySetupApi, interfaceC09350Kg, 15);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c27583Cy1.A00("UPSERT_PASSKEY_DATA_START");
            C22A c22a = ebPasskeySetupApi.A00;
            C24750yX.A0G(c46076Lpd, 0);
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("v", c46076Lpd.A00);
            jSONObjectA15.put("erc", c46076Lpd.A03);
            jSONObjectA15.put("prf", c46076Lpd.A02.A00);
            jSONObjectA15.put("pkid", c46076Lpd.A04);
            C46075Lpc c46075Lpc = c46076Lpd.A01;
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("root_scope", c46075Lpc.A01.toString());
            jSONObjectA152.put("root_rotatable_scope", c46075Lpc.A00.toString());
            jSONObjectA152.put("root_stored_scope", c46075Lpc.A02.toString());
            jSONObjectA152.put("use_case_scope", c46075Lpc.A04.toString());
            jSONObjectA152.put("salt", c46075Lpc.A03.toString());
            jSONObjectA15.put("drvspec", jSONObjectA152);
            String strA0n = AbstractC44811L6q.A0n(AbstractC44812L6r.A1Z(C24750yX.A03(jSONObjectA15)), 0);
            C22B c22b = c22a.A00;
            C22I c22i = new C22I();
            if (c22b.A03.A00()) {
                C22C c22c = c22b.A04;
                C22388Ako c22388Ako = new C22388Ako(c22i, 4);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c22388Ako);
                C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0I, new S0X(c22c, mailboxFutureImplA06, strA0n, 4));
            } else {
                C22B.A04(c22i);
            }
            c22712AqD.A01 = c4de;
            c22712AqD.A02 = c27583Cy1;
            c22712AqD.A03 = c4de;
            c22712AqD.A00 = 1;
            objA00 = EbApiResultExtensionsKt.A00(c22i, c22712AqD);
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
            C22X c22xA0B = AbstractC44814L6t.A0B(abstractC63672uT);
            C24750yX.A0G(c22xA0B, 1);
            if (AnonymousClass001.A1U(c22xA0B.A00)) {
                c27583Cy1.A00("UPSERT_PASSKEY_DATA_SUCCESS");
                return C0Es.A00;
            }
        } else if (!(abstractC63672uT instanceof C22W)) {
            throw C18N.A16();
        }
        c27583Cy1.A00("UPSERT_PASSKEY_DATA_FAIL");
        c4de.Cka(MGP.A06);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(C4DE c4de, C27583Cy1 c27583Cy1, EbPasskeySetupApi ebPasskeySetupApi, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        AbstractC63672uT c22w;
        if (C29007Dkx.A03(16, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(ebPasskeySetupApi, interfaceC09350Kg, 16);
            }
        }
        Object objA00 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c27583Cy1.A00(AbstractC22351AkC.A00(319));
            C22I c22iA0D = ebPasskeySetupApi.A00.A0D(CLS.A0F);
            c29007Dkx.A01 = c27583Cy1;
            c29007Dkx.A02 = c4de;
            c29007Dkx.A00 = 1;
            objA00 = EbApiResultExtensionsKt.A00(c22iA0D, c29007Dkx);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c4de = (C4DE) c29007Dkx.A02;
            c27583Cy1 = (C27583Cy1) c29007Dkx.A01;
            C0AX.A01(objA00);
        }
        AbstractC63672uT abstractC63672uT = (AbstractC63672uT) objA00;
        if (abstractC63672uT instanceof C22X) {
            c22w = AbstractC44814L6t.A0B(abstractC63672uT);
        } else {
            if (!(abstractC63672uT instanceof C22W)) {
                throw C18N.A16();
            }
            c27583Cy1.A00("GENERATE_RECOVERY_CODE_FAIL");
            c22w = new C22W(MGP.A05);
        }
        if (c22w instanceof C22X) {
            c27583Cy1.A00(AbstractC22351AkC.A00(320));
        }
        return c4de.ABX(c22w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0041  */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0Kg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.21w] */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.21w] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(C46074Lpb c46074Lpb, C46090Lpv c46090Lpv, C27583Cy1 c27583Cy1, EbPasskeySetupApi ebPasskeySetupApi, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29003Dkt c29003Dkt;
        C4DE c463021w;
        boolean z;
        String strA0n;
        C463021w c463021w2;
        C463021w c463021w3;
        C46074Lpb c46074Lpb2 = c46074Lpb;
        String str3 = str;
        C46090Lpv c46090Lpv2 = c46090Lpv;
        EbPasskeySetupApi ebPasskeySetupApi2 = ebPasskeySetupApi;
        C27583Cy1 c27583Cy12 = c27583Cy1;
        C46075Lpc c46075Lpc = null;
        ?? r7 = interfaceC09350Kg;
        if (C29003Dkt.A00(2, r7)) {
            c29003Dkt = (C29003Dkt) r7;
            int i = c29003Dkt.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29003Dkt.A00 = i - Integer.MIN_VALUE;
            } else {
                c29003Dkt = new C29003Dkt(ebPasskeySetupApi2, r7, 2);
            }
        }
        Object objA03 = c29003Dkt.A09;
        C0AY c0ay = C0AY.A02;
        int i2 = c29003Dkt.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA03);
                c463021w = new C463021w();
                try {
                    c29003Dkt.A01 = ebPasskeySetupApi2;
                    c29003Dkt.A02 = c46074Lpb2;
                    c29003Dkt.A03 = str3;
                    c29003Dkt.A04 = str2;
                    c29003Dkt.A05 = c27583Cy12;
                    c29003Dkt.A06 = c46090Lpv2;
                    c29003Dkt.A07 = c463021w;
                    c29003Dkt.A08 = c463021w;
                    c29003Dkt.A00 = 1;
                    objA03 = A03(c463021w, c27583Cy12, ebPasskeySetupApi2, c29003Dkt);
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                    r7 = c463021w;
                } catch (AbstractC79343mQ e) {
                    e = e;
                    r7 = c463021w;
                    return AbstractC63672uT.A00(r7, e);
                } catch (Throwable th) {
                    th = th;
                    r7 = c463021w;
                    r7.A00();
                    Ma7.A00(th);
                    throw th;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            throw AnonymousClass001.A0N();
                        }
                        c463021w = (C4DE) c29003Dkt.A02;
                        C463021w c463021w4 = (C463021w) c29003Dkt.A01;
                        C0AX.A01(objA03);
                        c463021w3 = c463021w4;
                        c463021w.ABX((AbstractC63672uT) objA03);
                        return AbstractC44814L6t.A0A(c463021w3, NGA.A00);
                    }
                    c463021w = (C4DE) c29003Dkt.A04;
                    C463021w c463021w5 = (C463021w) c29003Dkt.A03;
                    c27583Cy12 = (C27583Cy1) c29003Dkt.A02;
                    ebPasskeySetupApi2 = (EbPasskeySetupApi) c29003Dkt.A01;
                    C0AX.A01(objA03);
                    c463021w2 = c463021w5;
                    c29003Dkt.A01 = c463021w2;
                    c29003Dkt.A02 = c463021w;
                    c29003Dkt.A03 = null;
                    c29003Dkt.A04 = null;
                    c29003Dkt.A00 = 3;
                    objA03 = A05(c27583Cy12, ebPasskeySetupApi2, c29003Dkt);
                    c463021w3 = c463021w2;
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                    c463021w.ABX((AbstractC63672uT) objA03);
                    return AbstractC44814L6t.A0A(c463021w3, NGA.A00);
                }
                c463021w = (C4DE) c29003Dkt.A08;
                C463021w c463021w6 = (C463021w) c29003Dkt.A07;
                c46090Lpv2 = (C46090Lpv) c29003Dkt.A06;
                c27583Cy12 = (C27583Cy1) c29003Dkt.A05;
                str3 = (String) c29003Dkt.A03;
                c46074Lpb2 = (C46074Lpb) c29003Dkt.A02;
                ebPasskeySetupApi2 = (EbPasskeySetupApi) c29003Dkt.A01;
                C0AX.A01(objA03);
                r7 = c463021w6;
            }
            String str4 = (String) objA03;
            c27583Cy12.A01("credential_id", str3);
            c27583Cy12.A01("prf_input", AbstractC44811L6q.A0n(c46090Lpv2.A00.A00, 11));
            C24750yX.A0G(c46074Lpb2, 0);
            byte[] bArr = new byte[32];
            AbstractC44811L6q.A1T(bArr);
            C44961LEk c44961LEk = new C44961LEk(bArr);
            C24750yX.A0G(C0RG.A00, 1);
            C44961LEk c44961LEk2 = c46074Lpb2.A02;
            C44961LEk c44961LEk3 = c46074Lpb2.A01;
            C44961LEk c44961LEk4 = c46074Lpb2.A03;
            Charset charset = AnonymousClass062.A05;
            C44961LEk c44961LEk5 = new C44961LEk(AbstractC93744aC.A1Z("ENCRYPTED_BACKUP", charset));
            C24750yX.A0G(c44961LEk2, 1);
            C24750yX.A0G(c44961LEk3, 2);
            C24750yX.A0G(c44961LEk4, 3);
            C46075Lpc c46075Lpc2 = new C46075Lpc();
            c46075Lpc2.A01 = c44961LEk2;
            c46075Lpc2.A00 = c44961LEk3;
            c46075Lpc2.A02 = c44961LEk4;
            c46075Lpc2.A04 = c44961LEk5;
            c46075Lpc2.A03 = c44961LEk;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            byte[] bArr2 = NC1.A02;
            MYV myvA00 = NC1.A00(c46074Lpb2, new C44961LEk(AbstractC93744aC.A1Z("ENCRYPTED_BACKUP", charset)), c44961LEk);
            if (myvA00 == null) {
                myvA00 = null;
                z = false;
            } else {
                c46075Lpc = c46075Lpc2;
                z = true;
            }
            if (z) {
                c27583Cy12.A00("ENCRYPTION_KEY_DERIVATION_SUCCESS");
                AbstractC165627oS.A1X(1, myvA00, str4);
                try {
                    byte[] bArrA1Z = AbstractC93744aC.A1Z(str4, charset);
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    SecretKeySpec secretKeySpecA11 = AbstractC44810L6p.A11(myvA00.A00.A00);
                    byte[] bArr3 = new byte[12];
                    AbstractC44811L6q.A1T(bArr3);
                    cipher.init(1, secretKeySpecA11, new IvParameterSpec(bArr3));
                    byte[] bArrDoFinal = cipher.doFinal(bArrA1Z);
                    C24750yX.A0F(bArrDoFinal);
                    strA0n = AbstractC44811L6q.A0n(C14O.A0R(bArr3, bArrDoFinal), 11);
                } catch (Exception e2) {
                    C18960nH.A0Q("CryptoUtil", e2, "encryptRecoveryCode");
                    strA0n = null;
                }
                if (strA0n != null) {
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c27583Cy12.A00("ENCRYPT_RECOVERY_CODE_SUCCESS");
                    C24750yX.A0G(str3, 3);
                    C46075Lpc c46075Lpc3 = c46075Lpc;
                    C24750yX.A0G(c46075Lpc3, 5);
                    C46076Lpd c46076Lpd = new C46076Lpd();
                    c46076Lpd.A00 = 5;
                    c46076Lpd.A03 = strA0n;
                    c46076Lpd.A04 = str3;
                    c46076Lpd.A02 = c46090Lpv2;
                    c46076Lpd.A01 = c46075Lpc3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c29003Dkt.A01 = ebPasskeySetupApi2;
                    c29003Dkt.A02 = c27583Cy12;
                    c29003Dkt.A03 = r7;
                    c29003Dkt.A04 = c463021w;
                    c29003Dkt.A05 = null;
                    c29003Dkt.A06 = null;
                    c29003Dkt.A07 = null;
                    c29003Dkt.A08 = null;
                    c29003Dkt.A00 = 2;
                    c463021w2 = r7;
                    if (A02(c463021w, c27583Cy12, c46076Lpd, ebPasskeySetupApi2, c29003Dkt) == c0ay) {
                        return c0ay;
                    }
                    c29003Dkt.A01 = c463021w2;
                    c29003Dkt.A02 = c463021w;
                    c29003Dkt.A03 = null;
                    c29003Dkt.A04 = null;
                    c29003Dkt.A00 = 3;
                    objA03 = A05(c27583Cy12, ebPasskeySetupApi2, c29003Dkt);
                    c463021w3 = c463021w2;
                    if (objA03 == c0ay) {
                    }
                    c463021w.ABX((AbstractC63672uT) objA03);
                    return AbstractC44814L6t.A0A(c463021w3, NGA.A00);
                }
                c27583Cy12.A00("ENCRYPT_RECOVERY_CODE_FAIL");
                c463021w.Cka(MGP.A03);
            } else {
                c27583Cy12.A00("ENCRYPTION_KEY_DERIVATION_FAIL");
                c463021w.Cka(MGP.A04);
            }
            throw C0RU.createAndThrow();
        } catch (AbstractC79343mQ e3) {
            e = e3;
            return AbstractC63672uT.A00(r7, e);
        } catch (Throwable th2) {
            th = th2;
            r7.A00();
            Ma7.A00(th);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A05(C27583Cy1 c27583Cy1, EbPasskeySetupApi ebPasskeySetupApi, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        C463021w c463021w;
        C463021w c463021w2;
        C4DE c4de;
        AbstractC63672uT c22w;
        if (C22712AqD.A02(14, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                c22712AqD.A00 = i2;
                c463021w = i2;
            } else {
                c22712AqD = new C22712AqD(ebPasskeySetupApi, interfaceC09350Kg, 14);
                c463021w = i;
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i3 = c22712AqD.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objA00);
                c463021w2 = new C463021w();
                c27583Cy1.A00("CREATE_VIRTUAL_DEVICE_START");
                C22I c22iA04 = C22A.A04(ebPasskeySetupApi.A00, AbstractC44810L6p.A0j(ebPasskeySetupApi.A02));
                c22712AqD.A01 = c27583Cy1;
                c22712AqD.A02 = c463021w2;
                c22712AqD.A03 = c463021w2;
                c22712AqD.A00 = 1;
                objA00 = EbApiResultExtensionsKt.A00(c22iA04, c22712AqD);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                c4de = c463021w2;
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                c4de = (C4DE) c22712AqD.A03;
                c463021w2 = (C463021w) c22712AqD.A02;
                c27583Cy1 = (C27583Cy1) c22712AqD.A01;
                C0AX.A01(objA00);
            }
            AbstractC63672uT abstractC63672uT = (AbstractC63672uT) objA00;
            if (abstractC63672uT instanceof C22X) {
                c22w = AbstractC44814L6t.A0B(abstractC63672uT);
            } else {
                if (!(abstractC63672uT instanceof C22W)) {
                    throw C18N.A16();
                }
                c27583Cy1.A00("CREATE_VIRTUAL_DEVICE_FAIL");
                c22w = new C22W(MGP.A02);
            }
            c4de.ABX(c22w);
            c27583Cy1.A00(AbstractC22351AkC.A00(267));
            return AbstractC44814L6t.A0A(c463021w2, C0Es.A00);
        } catch (AbstractC79343mQ e) {
            return AbstractC63672uT.A00(c463021w, e);
        } catch (Throwable th) {
            c463021w.A00();
            Ma7.A00(th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(Context context, FbUserSession fbUserSession, C27583Cy1 c27583Cy1, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        String str2;
        Context context2 = context;
        C27583Cy1 c27583Cy12 = c27583Cy1;
        if (C29008Dky.A02(11, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 11);
            }
        }
        Object objA00 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c27583Cy12.A01.flowStart(c27583Cy12.A00, new UserFlowConfig("passkey_setup", false));
            c27583Cy12.A01.flowAnnotate(c27583Cy12.A00, "gms_version", C48456N5w.A00());
            AbstractC48455N5v.A01(context, c27583Cy12);
            c29008Dky.A01 = this;
            C29008Dky.A00(fbUserSession, context, c27583Cy12, c29008Dky, 1);
            objA00 = A00(context2, fbUserSession, c27583Cy12, this, str, c29008Dky);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c27583Cy12 = (C27583Cy1) c29008Dky.A04;
            context2 = (Context) c29008Dky.A03;
            C0AX.A01(objA00);
        }
        AbstractC63672uT abstractC63672uT = (AbstractC63672uT) objA00;
        AbstractC48455N5v.A00(context2, c27583Cy12);
        if (abstractC63672uT instanceof C22X) {
            C18960nH.A0E("EbPasskeySetupApi", AbstractC22351AkC.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS));
            c27583Cy12.A01.flowEndSuccess(c27583Cy12.A00);
            return abstractC63672uT;
        }
        if (!(abstractC63672uT instanceof C22W)) {
            throw C18N.A16();
        }
        InterfaceC50417ORs interfaceC50417ORs = (InterfaceC50417ORs) ((C22W) abstractC63672uT).A00;
        if (interfaceC50417ORs instanceof C49585Nr0) {
            c27583Cy12.A01.flowEndCancel(c27583Cy12.A00, CancelReason.USER_CANCELLED);
            return abstractC63672uT;
        }
        if (interfaceC50417ORs instanceof C49587Nr2) {
            str2 = "PRF_RESULT_NOT_FOUND";
        } else if (interfaceC50417ORs instanceof C49586Nr1) {
            str2 = "PASSKEY_ID_NOT_FOUND";
        } else {
            if (!(interfaceC50417ORs instanceof Lr9)) {
                throw C18N.A16();
            }
            int iOrdinal = ((Lr9) interfaceC50417ORs).A00.ordinal();
            if (iOrdinal == 1) {
                str2 = "ENCRYPTION_KEY_DERIVATION_FAIL";
            } else if (iOrdinal == 2) {
                str2 = "ENCRYPTION_FAIL";
            } else if (iOrdinal == 0) {
                str2 = "GENERATE_RC_FAIL";
            } else if (iOrdinal == 3) {
                str2 = "UPSERT_PASSKEY_DATA_FAIL";
            } else {
                if (iOrdinal != 4) {
                    throw C18N.A16();
                }
                str2 = "CREATE_VD_FAIL";
            }
        }
        c27583Cy12.A01(AbstractC22351AkC.A00(510), str2);
        c27583Cy12.A01(AbstractC22351AkC.A00(511), str2);
        c27583Cy12.A01.flowEndFail(c27583Cy12.A00, str2, null);
        return abstractC63672uT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0140 A[Catch: all -> 0x01ab, 3mQ -> 0x01b3, TryCatch #2 {3mQ -> 0x01b3, all -> 0x01ab, blocks: (B:143:0x0137, B:144:0x013a, B:146:0x0140, B:147:0x0144, B:149:0x0148, B:150:0x015a, B:152:0x0165, B:154:0x0169, B:166:0x01aa, B:155:0x016e, B:157:0x0172, B:158:0x0183, B:117:0x008e, B:118:0x0091, B:120:0x0097, B:121:0x00a6, B:123:0x00aa, B:124:0x00bd, B:126:0x00c3, B:127:0x00d2, B:129:0x00d8, B:131:0x00e8, B:134:0x00f3, B:138:0x0101, B:140:0x010c, B:159:0x0188, B:160:0x018e, B:162:0x0192, B:164:0x019c, B:135:0x00f7, B:137:0x00fb, B:112:0x0064, B:114:0x0073, B:165:0x01a1), top: B:173:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0148 A[Catch: all -> 0x01ab, 3mQ -> 0x01b3, TryCatch #2 {3mQ -> 0x01b3, all -> 0x01ab, blocks: (B:143:0x0137, B:144:0x013a, B:146:0x0140, B:147:0x0144, B:149:0x0148, B:150:0x015a, B:152:0x0165, B:154:0x0169, B:166:0x01aa, B:155:0x016e, B:157:0x0172, B:158:0x0183, B:117:0x008e, B:118:0x0091, B:120:0x0097, B:121:0x00a6, B:123:0x00aa, B:124:0x00bd, B:126:0x00c3, B:127:0x00d2, B:129:0x00d8, B:131:0x00e8, B:134:0x00f3, B:138:0x0101, B:140:0x010c, B:159:0x0188, B:160:0x018e, B:162:0x0192, B:164:0x019c, B:135:0x00f7, B:137:0x00fb, B:112:0x0064, B:114:0x0073, B:165:0x01a1), top: B:173:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0165 A[Catch: all -> 0x01ab, 3mQ -> 0x01b3, TryCatch #2 {3mQ -> 0x01b3, all -> 0x01ab, blocks: (B:143:0x0137, B:144:0x013a, B:146:0x0140, B:147:0x0144, B:149:0x0148, B:150:0x015a, B:152:0x0165, B:154:0x0169, B:166:0x01aa, B:155:0x016e, B:157:0x0172, B:158:0x0183, B:117:0x008e, B:118:0x0091, B:120:0x0097, B:121:0x00a6, B:123:0x00aa, B:124:0x00bd, B:126:0x00c3, B:127:0x00d2, B:129:0x00d8, B:131:0x00e8, B:134:0x00f3, B:138:0x0101, B:140:0x010c, B:159:0x0188, B:160:0x018e, B:162:0x0192, B:164:0x019c, B:135:0x00f7, B:137:0x00fb, B:112:0x0064, B:114:0x0073, B:165:0x01a1), top: B:173:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x016e A[Catch: all -> 0x01ab, 3mQ -> 0x01b3, TryCatch #2 {3mQ -> 0x01b3, all -> 0x01ab, blocks: (B:143:0x0137, B:144:0x013a, B:146:0x0140, B:147:0x0144, B:149:0x0148, B:150:0x015a, B:152:0x0165, B:154:0x0169, B:166:0x01aa, B:155:0x016e, B:157:0x0172, B:158:0x0183, B:117:0x008e, B:118:0x0091, B:120:0x0097, B:121:0x00a6, B:123:0x00aa, B:124:0x00bd, B:126:0x00c3, B:127:0x00d2, B:129:0x00d8, B:131:0x00e8, B:134:0x00f3, B:138:0x0101, B:140:0x010c, B:159:0x0188, B:160:0x018e, B:162:0x0192, B:164:0x019c, B:135:0x00f7, B:137:0x00fb, B:112:0x0064, B:114:0x0073, B:165:0x01a1), top: B:173:0x0024 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A07(C27583Cy1 c27583Cy1, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29002Dks c29002Dks;
        C463021w c463021w;
        C463021w c463021w2;
        List listA01;
        C4DE c4de;
        EbPasskeySetupApi ebPasskeySetupApi;
        C03R c03r;
        AbstractC63672uT abstractC63672uT;
        AbstractC63672uT c22w;
        String str2 = str;
        C27583Cy1 c27583Cy12 = c27583Cy1;
        if (C29002Dks.A00(2, interfaceC09350Kg)) {
            c29002Dks = (C29002Dks) interfaceC09350Kg;
            int i = c29002Dks.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                c29002Dks.A00 = i2;
                c463021w = i2;
            } else {
                c29002Dks = new C29002Dks(this, interfaceC09350Kg, 2);
                c463021w = i;
            }
        }
        Object objA00 = c29002Dks.A08;
        C0AY c0ay = C0AY.A02;
        int i3 = c29002Dks.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objA00);
                c463021w2 = new C463021w();
                listA01 = this.A01.A01(MH6.A03, str2, null);
                if (listA01.isEmpty()) {
                    c463021w2.Cka(NGD.A00);
                    throw C0RU.createAndThrow();
                }
                C22A c22a = this.A00;
                c29002Dks.A01 = this;
                c29002Dks.A02 = str2;
                c29002Dks.A03 = c27583Cy12;
                c29002Dks.A04 = c463021w2;
                c29002Dks.A05 = c463021w2;
                c29002Dks.A06 = listA01;
                c29002Dks.A07 = c463021w2;
                c29002Dks.A00 = 1;
                objA00 = EbPasskeyCommonApiKt.A00(c22a, c27583Cy12, c29002Dks);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                c4de = c463021w2;
                ebPasskeySetupApi = this;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    c03r = (C03R) c29002Dks.A03;
                    c4de = (C4DE) c29002Dks.A02;
                    c463021w2 = (C463021w) c29002Dks.A01;
                    C0AX.A01(objA00);
                    abstractC63672uT = (AbstractC63672uT) objA00;
                    if (!(abstractC63672uT instanceof C22X)) {
                        c22w = AbstractC44814L6t.A0B(abstractC63672uT);
                    } else {
                        if (!(abstractC63672uT instanceof C22W)) {
                            throw C18N.A16();
                        }
                        c22w = new C22W(new C22571Anq((MGP) ((C22W) abstractC63672uT).A00));
                    }
                    if (!(c22w instanceof C22X)) {
                        C46084Lpl c46084Lpl = (C46084Lpl) c03r.first;
                        c22w = new C22X(new BTR(c46084Lpl.A01, c46084Lpl.A02));
                    } else if (!(c22w instanceof C22W)) {
                        throw C18N.A16();
                    }
                    return AbstractC44814L6t.A0A(c463021w2, (BTR) c4de.ABX(c22w));
                }
                listA01 = (List) c29002Dks.A06;
                c4de = (C4DE) c29002Dks.A05;
                c463021w2 = (C463021w) c29002Dks.A04;
                c27583Cy12 = (C27583Cy1) c29002Dks.A03;
                str2 = (String) c29002Dks.A02;
                ebPasskeySetupApi = (EbPasskeySetupApi) c29002Dks.A01;
                C0AX.A01(objA00);
            }
            Object c22x = (AbstractC63672uT) objA00;
            if (c22x instanceof C22X) {
                c22x = new C22X(EbPasskeyCommonApiKt.A01((C26063CQg) ((C22X) c22x).A00));
            } else if (!(c22x instanceof C22W)) {
                throw C18N.A16();
            }
            if (c22x instanceof C22X) {
                C22X c22xA0B = AbstractC44814L6t.A0B(c22x);
                C24750yX.A0G(c22xA0B, 1);
                C0MR c0mr = (C0MR) c22xA0B.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : listA01) {
                    C46084Lpl c46084Lpl2 = (C46084Lpl) ((C03R) obj).first;
                    Iterator it = c0mr.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            arrayListA0t.add(obj);
                            break;
                        }
                        C46076Lpd c46076Lpd = (C46076Lpd) it.next();
                        if (!C24750yX.areEqual(c46076Lpd.A04, c46084Lpl2.A02) || !C24750yX.areEqual(c46076Lpd.A02, c46084Lpl2.A01)) {
                        }
                    }
                }
                arrayListA0t.size();
                c03r = (C03R) AbstractC12100Xa.A0V(arrayListA0t);
                if (c03r != null) {
                    C46074Lpb c46074Lpb = (C46074Lpb) c03r.second;
                    C46084Lpl c46084Lpl3 = (C46084Lpl) c03r.first;
                    String str3 = c46084Lpl3.A02;
                    C46090Lpv c46090Lpv = c46084Lpl3.A01;
                    c29002Dks.A01 = c463021w2;
                    c29002Dks.A02 = c4de;
                    c29002Dks.A03 = c03r;
                    c29002Dks.A04 = null;
                    c29002Dks.A05 = null;
                    c29002Dks.A06 = null;
                    c29002Dks.A07 = null;
                    c29002Dks.A00 = 2;
                    C27583Cy1 c27583Cy13 = c27583Cy12;
                    objA00 = A04(c46074Lpb, c46090Lpv, c27583Cy13, ebPasskeySetupApi, str3, str2, c29002Dks);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    abstractC63672uT = (AbstractC63672uT) objA00;
                    if (!(abstractC63672uT instanceof C22X)) {
                    }
                    if (!(c22w instanceof C22X)) {
                    }
                    return AbstractC44814L6t.A0A(c463021w2, (BTR) c4de.ABX(c22w));
                }
                c4de.Cka(NGC.A00);
            } else {
                if (!(c22x instanceof C22W)) {
                    throw C18N.A16();
                }
                c4de.Cka(NGB.A00);
            }
            throw C0RU.createAndThrow();
        } catch (AbstractC79343mQ e) {
            return AbstractC63672uT.A00(c463021w, e);
        } catch (Throwable th) {
            c463021w.A00();
            Ma7.A00(th);
            throw th;
        }
    }
}
