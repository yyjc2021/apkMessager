package p000X;

import android.util.Base64;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.privacy.e2ee.E2eeLoggingConstants;
import com.facebook.privacy.e2ee.backupregister.VestaServerBeginRegisterResponse;
import com.facebook.privacy.e2ee.backupregister.VestaServerFinishRegisterResponse;
import com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider;
import com.facebook.privacy.e2ee.backuprestore.VestaServerBeginLoginResponse;
import com.facebook.privacy.e2ee.backuprestore.VestaServerFinishLoginResponse;
import com.facebook.privacy.e2ee.genericimpl.backup.common.VestaFleetKeyListBundleResponsePayload;
import com.facebook.privacy.e2ee.genericimpl.backup.common.VestaServerInitResponse;
import com.facebook.vesta.VestaClient;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tf7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58925Tf7 implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f3365$t;
    public final Object A00;
    public final Object A01;

    public C58925Tf7(Object obj, Object obj2, int i) {
        this.f3365$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public static C57324SlN A00(HT4 ht4) {
        return C59135Tiw.A01(ht4.A0t(807377156), ht4.A0t(-1090144451), ht4.A0t(-1956960625), ht4.A0t(1528959752), ht4.A0t(-1438060289), ht4.A0t(250188152));
    }

    public static S9D A01(String str) {
        return new S9D(new C56849SYo(null, null, null, str));
    }

    public static S9E A02(Integer num, String str) {
        C56848SYn c56848SYn = new C56848SYn(str, num);
        S9E s9e = new S9E();
        s9e.A00 = c56848SYn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s9e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0409 A[Catch: SYu -> 0x04be, TRY_LEAVE, TryCatch #7 {SYu -> 0x04be, blocks: (B:110:0x03d9, B:112:0x0409, B:113:0x0457, B:114:0x046a, B:115:0x0475, B:117:0x0479, B:118:0x047d, B:120:0x0481, B:121:0x048a, B:124:0x049e, B:126:0x04a2, B:128:0x04a6, B:130:0x04aa, B:132:0x04ae, B:137:0x04bd, B:134:0x04b2, B:135:0x04b7, B:136:0x04b8), top: B:543:0x03d9, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04b8 A[Catch: SYu -> 0x04be, TryCatch #7 {SYu -> 0x04be, blocks: (B:110:0x03d9, B:112:0x0409, B:113:0x0457, B:114:0x046a, B:115:0x0475, B:117:0x0479, B:118:0x047d, B:120:0x0481, B:121:0x048a, B:124:0x049e, B:126:0x04a2, B:128:0x04a6, B:130:0x04aa, B:132:0x04ae, B:137:0x04bd, B:134:0x04b2, B:135:0x04b7, B:136:0x04b8), top: B:543:0x03d9, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x026b  */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v180 */
    /* JADX WARN: Type inference failed for: r2v181 */
    /* JADX WARN: Type inference failed for: r2v182 */
    /* JADX WARN: Type inference failed for: r2v183 */
    /* JADX WARN: Type inference failed for: r2v184 */
    /* JADX WARN: Type inference failed for: r2v185 */
    /* JADX WARN: Type inference failed for: r2v186 */
    /* JADX WARN: Type inference failed for: r2v196 */
    /* JADX WARN: Type inference failed for: r2v197 */
    /* JADX WARN: Type inference failed for: r2v198 */
    /* JADX WARN: Type inference failed for: r2v199 */
    /* JADX WARN: Type inference failed for: r2v200 */
    /* JADX WARN: Type inference failed for: r2v201 */
    /* JADX WARN: Type inference failed for: r2v57 */
    @Override // p000X.InterfaceC162207iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) throws Exception {
        Object obj;
        ?? A01;
        Object objA01;
        S9C s9c;
        Object obj2;
        ?? A012;
        Object obj3;
        Object objA012;
        Object obj4;
        Object objA02;
        SUi sUi;
        TMB tmb;
        C56850SYp c56850SYp;
        InterfaceC39441nf interfaceC39441nf;
        byte[] bArr;
        byte[] bArr2;
        Object obj5;
        C56848SYn c56848SYn;
        Object obj6;
        SUi sUi2;
        C56850SYp c56850SYp2;
        boolean zA02;
        int iFinishRegisterProtoNative;
        switch (this.f3365$t) {
            case 0:
                if (interfaceC50532OXf == null || (obj = (InterfaceC60190UCu) interfaceC50532OXf.BAr()) == null) {
                    C18960nH.A0E("VestaLoginServerProvider", "[BEGIN] Missing GraphQL response object");
                    ((IVestaServerRestoreProvider.BeginLoginCallback) this.A00).onFailure(new C56849SYo(null, null, null, "Bad begin response received"));
                    return;
                }
                Object obj7 = (InterfaceC60189UCt) ((HT4) obj).A0L(1620046343, SCs.class, 794074082);
                if (obj7 == null) {
                    A01 = A01("Malformed begin response payload");
                } else {
                    HT4 ht4 = (HT4) obj7;
                    Object obj8 = (InterfaceC60188UCs) ht4.A0W(C56534SCr.class, -1211354222, 1447120299, 764957098);
                    if (obj8 != null) {
                        HT4 ht42 = (HT4) obj8;
                        String strA0p = ht42.A0p();
                        if (strA0p == null) {
                            strA0p = "Unknown begin error message";
                        }
                        C56849SYo c56849SYo = new C56849SYo(ht42.hasFieldValue(-2089136718) ? ECH.A0q(ht42, -2089136718) : null, null, null, strA0p);
                        S9D s9d = new S9D();
                        s9d.A00 = c56849SYo;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A01 = s9d;
                    } else {
                        Object obj9 = (InterfaceC60187UCr) ht4.A0W(C56533SCq.class, -331333581, -856518406, 705944429);
                        if (obj9 == null) {
                            A01 = A01("Malformed begin response inner payload");
                        } else {
                            HT4 ht43 = (HT4) obj9;
                            if (ht43.hasFieldValue(1895780413)) {
                                C57312SlA c57312SlAA00 = C59135Tiw.A00(ht43.A0t(213966708), ht43.A0t(-104271482));
                                if (c57312SlAA00.A00) {
                                    int intValue = ht43.getIntValue(1895780413);
                                    int intValue2 = ht43.getIntValue(390815519);
                                    byte[] bArr3 = c57312SlAA00.A01;
                                    byte[] bArr4 = c57312SlAA00.A02;
                                    if (bArr3 == null) {
                                        bArr3 = new byte[0];
                                    }
                                    if (bArr4 == null) {
                                        bArr4 = new byte[0];
                                    }
                                    VestaServerBeginLoginResponse vestaServerBeginLoginResponse = new VestaServerBeginLoginResponse(bArr3, bArr4, Integer.valueOf(intValue), Integer.valueOf(intValue2), null, null, null, null, null, null, null);
                                    S9C s9c2 = new S9C();
                                    s9c2.A00 = vestaServerBeginLoginResponse;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    A01 = s9c2;
                                } else {
                                    A01 = A01("Missing fields in begin response inner payload");
                                }
                            } else {
                                A01 = A01("Missing fields in begin response inner payload");
                            }
                        }
                    }
                }
                boolean z = A01 instanceof S9C;
                s9c = A01;
                if (!z) {
                    if (!(A01 instanceof S9D)) {
                        throw C18N.A16();
                    }
                    C56849SYo c56849SYo2 = ((S9D) A01).A00;
                    C18960nH.A0H("VestaLoginServerProvider", "[BEGIN] Processing GraphQL response failed", c56849SYo2);
                    ((IVestaServerRestoreProvider.BeginLoginCallback) this.A00).onFailure(c56849SYo2);
                    return;
                }
                break;
            case 1:
                Object obj10 = (InterfaceC60194UCy) interfaceC50532OXf.BAr();
                if (obj10 == null) {
                    C18960nH.A0E("VestaLoginServerProvider", "[FINISH] Missing GraphQL response object");
                    ((IVestaServerRestoreProvider.FinishLoginCallback) this.A00).onFailure(new C56849SYo(null, null, null, "Bad finish response received"));
                    return;
                }
                Object obj11 = (InterfaceC60193UCx) ((HT4) obj10).A0L(-1990209281, SCw.class, -657049634);
                if (obj11 == null) {
                    objA01 = A01("Malformed finish response payload");
                } else {
                    HT4 ht44 = (HT4) obj11;
                    Object obj12 = (InterfaceC60191UCv) ht44.A0W(SCu.class, -1211354222, 1447120299, 1454512401);
                    if (obj12 != null) {
                        HT4 ht45 = (HT4) obj12;
                        String strA0p2 = ht45.A0p();
                        if (strA0p2 == null) {
                            strA0p2 = "Unknown finish error message";
                        }
                        C56849SYo c56849SYo3 = new C56849SYo(ht45.hasFieldValue(-2089136718) ? ECH.A0q(ht45, -2089136718) : null, null, null, strA0p2);
                        S9D s9d2 = new S9D();
                        s9d2.A00 = c56849SYo3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        objA01 = s9d2;
                    } else {
                        Object obj13 = (InterfaceC60192UCw) ht44.A0W(C56535SCv.class, -2015195299, -1116055690, -1044422244);
                        if (obj13 == null) {
                            objA01 = A01("Malformed finish response inner payload");
                        } else {
                            HT4 ht46 = (HT4) obj13;
                            String strA0t = ht46.A0t(-118765560);
                            if (strA0t != null && ht46.hasFieldValue(-501392083) && ht46.hasFieldValue(1895780413)) {
                                VestaServerFinishLoginResponse vestaServerFinishLoginResponse = new VestaServerFinishLoginResponse(Base64.decode(strA0t, 8), ht46.getBooleanValue(-501392083), ECH.A0q(ht46, 1895780413));
                                S9C s9c3 = new S9C();
                                s9c3.A00 = vestaServerFinishLoginResponse;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                objA01 = s9c3;
                            } else {
                                objA01 = A01("Missing fields in finish response inner payload");
                            }
                        }
                    }
                }
                if (objA01 instanceof S9C) {
                    ((IVestaServerRestoreProvider.FinishLoginCallback) this.A00).onSuccess((VestaServerFinishLoginResponse) ((S9C) objA01).A00);
                    return;
                } else {
                    if (!(objA01 instanceof S9D)) {
                        throw C18N.A16();
                    }
                    C56849SYo c56849SYo4 = ((S9D) objA01).A00;
                    C18960nH.A0H("VestaLoginServerProvider", "[FINISH] Processing GraphQL response failed", c56849SYo4);
                    ((IVestaServerRestoreProvider.FinishLoginCallback) this.A00).onFailure(c56849SYo4);
                    return;
                }
            case 2:
                if (interfaceC50532OXf == null || (obj2 = (InterfaceC60190UCu) interfaceC50532OXf.BAr()) == null) {
                    C18960nH.A0E("VestaLoginServerProvider", "[BEGIN] Missing GraphQL response object");
                    ((IVestaServerRestoreProvider.BeginLoginCallback) this.A00).onFailure(new C56849SYo(null, null, null, "Bad begin response received"));
                    return;
                }
                Object obj14 = (InterfaceC60189UCt) ((HT4) obj2).A0L(1620046343, SCs.class, 794074082);
                if (obj14 == null) {
                    A012 = A01("Malformed init and begin response payload");
                } else {
                    HT4 ht47 = (HT4) obj14;
                    Object obj15 = (InterfaceC60188UCs) ht47.A0W(C56534SCr.class, -1211354222, 1447120299, 764957098);
                    VestaFleetKeyListBundleResponsePayload vestaFleetKeyListBundleResponsePayload = null;
                    vestaFleetKeyListBundleResponsePayload = null;
                    if (obj15 != null) {
                        HT4 ht48 = (HT4) obj15;
                        String strA0p3 = ht48.A0p();
                        if (strA0p3 == null) {
                            strA0p3 = "Unknown init and begin error message";
                        }
                        C56849SYo c56849SYo5 = new C56849SYo(ht48.hasFieldValue(-2089136718) ? ECH.A0q(ht48, -2089136718) : null, ht48.hasFieldValue(1895780413) ? ECH.A0q(ht48, 1895780413) : null, ht48.hasFieldValue(1755411560) ? ECH.A0q(ht48, 1755411560) : null, strA0p3);
                        S9D s9d3 = new S9D();
                        s9d3.A00 = c56849SYo5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A012 = s9d3;
                    } else {
                        Object obj16 = (InterfaceC60187UCr) ht47.A0W(C56533SCq.class, -331333581, -856518406, 705944429);
                        if (obj16 == null) {
                            A012 = A01("Malformed init and begin response inner payload");
                        } else {
                            HT4 ht49 = (HT4) obj16;
                            if (ht49.hasFieldValue(1895780413)) {
                                C57324SlN c57324SlNA00 = A00(ht49);
                                if (c57324SlNA00.A00) {
                                    C57312SlA c57312SlAA002 = C59135Tiw.A00(ht49.A0t(213966708), ht49.A0t(-104271482));
                                    if (c57312SlAA002.A00) {
                                        byte[] bArr5 = c57324SlNA00.A03;
                                        byte[] bArr6 = c57324SlNA00.A04;
                                        byte[] bArr7 = c57324SlNA00.A05;
                                        byte[] bArr8 = c57324SlNA00.A06;
                                        byte[] bArr9 = c57324SlNA00.A01;
                                        byte[] bArr10 = c57324SlNA00.A02;
                                        int intValue3 = ht49.getIntValue(1895780413);
                                        int intValue4 = ht49.getIntValue(390815519);
                                        byte[] bArr11 = c57312SlAA002.A01;
                                        byte[] bArr12 = c57312SlAA002.A02;
                                        Object obj17 = (InterfaceC60186UCq) ht49.A0L(-1295534140, C56532SCp.class, 2044278080);
                                        if (obj17 != null) {
                                            HT4 ht410 = (HT4) obj17;
                                            C57321SlK c57321SlKA00 = AbstractC57443SnN.A00(ECH.A0q(ht410, 536105499), ht410.A0t(-1397596528), ht410.A0t(-1046426735), ht410.A0t(-1984971973), ht410.A0t(-1984971972));
                                            if (c57321SlKA00.A01) {
                                                vestaFleetKeyListBundleResponsePayload = new VestaFleetKeyListBundleResponsePayload(c57321SlKA00.A02, c57321SlKA00.A05, c57321SlKA00.A03, c57321SlKA00.A04, c57321SlKA00.A00);
                                            }
                                        }
                                        if (bArr11 == null) {
                                            bArr11 = new byte[0];
                                        }
                                        if (bArr12 == null) {
                                            bArr12 = new byte[0];
                                        }
                                        Integer numValueOf = Integer.valueOf(intValue3);
                                        Integer numValueOf2 = Integer.valueOf(intValue4);
                                        if (bArr5 == null) {
                                            bArr5 = new byte[0];
                                        }
                                        if (bArr6 == null) {
                                            bArr6 = new byte[0];
                                        }
                                        if (bArr7 == null) {
                                            bArr7 = new byte[0];
                                        }
                                        if (bArr8 == null) {
                                            bArr8 = new byte[0];
                                        }
                                        if (bArr9 == null) {
                                            bArr9 = new byte[0];
                                        }
                                        if (bArr10 == null) {
                                            bArr10 = new byte[0];
                                        }
                                        VestaServerBeginLoginResponse vestaServerBeginLoginResponse2 = new VestaServerBeginLoginResponse(bArr11, bArr12, numValueOf, numValueOf2, bArr5, bArr6, bArr7, bArr8, bArr9, bArr10, vestaFleetKeyListBundleResponsePayload);
                                        S9C s9c4 = new S9C();
                                        s9c4.A00 = vestaServerBeginLoginResponse2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        A012 = s9c4;
                                    } else {
                                        A012 = A01("Missing fields in begin response inner payload");
                                    }
                                } else {
                                    A012 = A01("Missing fields in init and begin response inner payload");
                                }
                            } else {
                                A012 = A01("Missing fields in init and begin response inner payload");
                            }
                        }
                    }
                }
                boolean z2 = A012 instanceof S9C;
                s9c = A012;
                if (!z2) {
                    if (!(A012 instanceof S9D)) {
                        throw C18N.A16();
                    }
                    C56849SYo c56849SYo6 = ((S9D) A012).A00;
                    C18960nH.A0H("VestaLoginServerProvider", "[BEGIN] Processing GraphQL response failed", c56849SYo6);
                    ((IVestaServerRestoreProvider.BeginLoginCallback) this.A00).onFailure(c56849SYo6);
                    return;
                }
                break;
            case 3:
                if (interfaceC50532OXf == null || (obj3 = (UD2) interfaceC50532OXf.BAr()) == null) {
                    C18960nH.A0E("VestaLoginServerProvider", "[INIT] Missing GraphQL response object");
                    ((IVestaServerRestoreProvider.InitLoginCallback) this.A00).onFailure(new C56849SYo(null, null, null, "Bad init response received"));
                    return;
                }
                Object obj18 = (UD1) ((HT4) obj3).A0L(1261970742, SD0.class, -730721958);
                if (obj18 == null) {
                    objA012 = A01("Malformed init response payload");
                } else {
                    HT4 ht411 = (HT4) obj18;
                    Object obj19 = (UCz) ht411.A0W(SCy.class, -1211354222, 1447120299, 1242797185);
                    if (obj19 != null) {
                        HT4 ht412 = (HT4) obj19;
                        String strA0p4 = ht412.A0p();
                        if (strA0p4 == null) {
                            strA0p4 = "Unknown init error message";
                        }
                        C56849SYo c56849SYo7 = new C56849SYo(ht412.hasFieldValue(-2089136718) ? ECH.A0q(ht412, -2089136718) : null, null, null, strA0p4);
                        S9D s9d4 = new S9D();
                        s9d4.A00 = c56849SYo7;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        objA012 = s9d4;
                    } else {
                        Object obj20 = (UD0) ht411.A0W(SCz.class, 489123659, 515324818, -1999180934);
                        if (obj20 == null) {
                            objA012 = A01("Malformed init response inner payload");
                        } else {
                            HT4 ht413 = (HT4) obj20;
                            if (ht413.hasFieldValue(435447991) && ht413.hasFieldValue(1895780413)) {
                                C57324SlN c57324SlNA002 = A00(ht413);
                                if (c57324SlNA002.A00) {
                                    byte[] bArr13 = c57324SlNA002.A03;
                                    byte[] bArr14 = c57324SlNA002.A04;
                                    byte[] bArr15 = c57324SlNA002.A05;
                                    byte[] bArr16 = c57324SlNA002.A06;
                                    byte[] bArr17 = c57324SlNA002.A01;
                                    byte[] bArr18 = c57324SlNA002.A02;
                                    int intValue5 = ht413.getIntValue(1895780413);
                                    int intValue6 = ht413.getIntValue(390815519);
                                    boolean booleanValue = ht413.getBooleanValue(435447991);
                                    if (bArr13 == null) {
                                        bArr13 = new byte[0];
                                    }
                                    if (bArr14 == null) {
                                        bArr14 = new byte[0];
                                    }
                                    if (bArr15 == null) {
                                        bArr15 = new byte[0];
                                    }
                                    if (bArr16 == null) {
                                        bArr16 = new byte[0];
                                    }
                                    Integer numValueOf3 = Integer.valueOf(intValue5);
                                    Integer numValueOf4 = Integer.valueOf(intValue6);
                                    if (bArr17 == null) {
                                        bArr17 = new byte[0];
                                    }
                                    if (bArr18 == null) {
                                        bArr18 = new byte[0];
                                    }
                                    VestaServerInitResponse vestaServerInitResponse = new VestaServerInitResponse(bArr13, bArr14, bArr15, bArr16, booleanValue, numValueOf3, numValueOf4, bArr17, bArr18);
                                    S9C s9c5 = new S9C();
                                    s9c5.A00 = vestaServerInitResponse;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    objA012 = s9c5;
                                } else {
                                    objA012 = A01("Missing fields in init response inner payload");
                                }
                            } else {
                                objA012 = A01("Missing fields in init response inner payload");
                            }
                        }
                    }
                }
                if (objA012 instanceof S9C) {
                    ((IVestaServerRestoreProvider.InitLoginCallback) this.A00).onSuccess((VestaServerInitResponse) ((S9C) objA012).A00);
                    return;
                } else {
                    if (!(objA012 instanceof S9D)) {
                        throw C18N.A16();
                    }
                    C56849SYo c56849SYo8 = ((S9D) objA012).A00;
                    C18960nH.A0H("VestaLoginServerProvider", "[INIT] Processing GraphQL response failed", c56849SYo8);
                    ((IVestaServerRestoreProvider.InitLoginCallback) this.A00).onFailure(c56849SYo8);
                    return;
                }
            case 4:
                if (interfaceC50532OXf == null || (obj4 = (UDB) interfaceC50532OXf.BAr()) == null) {
                    C18960nH.A0E("VestaRegisterServerProvider", "[FINISH] Missing GraphQL response object");
                    ((C58417TEi) this.A00).A00(new C56848SYn("Empty finish response received", null));
                    return;
                }
                Object obj21 = (UDA) ((HT4) obj4).A0L(-2092709749, SD9.class, 914727332);
                if (obj21 == null) {
                    objA02 = A02(null, "Malformed finish response payload");
                } else {
                    HT4 ht414 = (HT4) obj21;
                    Object obj22 = (UD8) ht414.A0W(SD7.class, -1211354222, 1447120299, -943710081);
                    if (obj22 != null) {
                        HT4 ht415 = (HT4) obj22;
                        String strA0p5 = ht415.A0p();
                        if (strA0p5 == null) {
                            strA0p5 = "Unknown finish error message";
                        }
                        objA02 = A02(ht415.hasFieldValue(-2089136718) ? ECH.A0q(ht415, -2089136718) : null, strA0p5);
                    } else {
                        Object obj23 = (UD9) ht414.A0W(SD8.class, 479618505, -963314928, 1214079076);
                        if (obj23 == null) {
                            objA02 = A02(null, "Malformed finish response inner payload");
                        } else {
                            TreeJNI treeJNI = (TreeJNI) obj23;
                            if (treeJNI.hasFieldValue(-1009449347)) {
                                VestaServerFinishRegisterResponse vestaServerFinishRegisterResponse = new VestaServerFinishRegisterResponse(treeJNI.getBooleanValue(-1009449347));
                                S9F s9f = new S9F();
                                s9f.A00 = vestaServerFinishRegisterResponse;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                objA02 = s9f;
                            } else {
                                objA02 = A02(null, "Missing fields in finish response inner payload");
                            }
                        }
                    }
                }
                if (objA02 instanceof S9F) {
                    C58417TEi c58417TEi = (C58417TEi) this.A00;
                    VestaServerFinishRegisterResponse vestaServerFinishRegisterResponse2 = (VestaServerFinishRegisterResponse) ((S9F) objA02).A00;
                    C24750yX.A0G(vestaServerFinishRegisterResponse2, 0);
                    THA tha = c58417TEi.A00;
                    tha.A02.markerPoint(tha.A00, tha.A01, "finish_register_network_end");
                    tha.A02.markerPoint(tha.A00, tha.A01, "finish_register_network_call_success");
                    boolean z3 = vestaServerFinishRegisterResponse2.registerSuccess;
                    tmb = c58417TEi.A01;
                    if (z3) {
                        THA tha2 = tmb.A00;
                        tha2.A02.markerPoint(tha2.A00, tha2.A01, "vesta_registration_success");
                        tmb.A01.A05(S9J.A00);
                        return;
                    }
                    c56850SYp = new C56850SYp(null, SUR.A0A, ECF.A1I("Vesta Server Register Failure"));
                } else {
                    if (!(objA02 instanceof S9E)) {
                        throw C18N.A16();
                    }
                    C56848SYn c56848SYn2 = ((S9E) objA02).A00;
                    Integer num = c56848SYn2.vestaErrorCode;
                    if (num == null) {
                        C18960nH.A0H("VestaRegisterServerProvider", "[FINISH] Processing GraphQL response failed", c56848SYn2);
                        ((C58417TEi) this.A00).A00(c56848SYn2);
                        return;
                    }
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("[INIT] Vesta returned an error code: ");
                    sbA0k.append(num);
                    sbA0k.append(", message: ");
                    String message = c56848SYn2.getMessage();
                    if (message == null) {
                        message = "none";
                    }
                    C18960nH.A0E("VestaRegisterServerProvider", AnonymousClass001.A0e(message, sbA0k));
                    C58417TEi c58417TEi2 = (C58417TEi) this.A00;
                    int iIntValue = c56848SYn2.vestaErrorCode.intValue();
                    SUi[] sUiArrValues = SUi.values();
                    int length = sUiArrValues.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            sUi = sUiArrValues[i];
                            if (sUi.value != iIntValue) {
                                i++;
                            }
                        } else {
                            sUi = SUi.A0I;
                        }
                    }
                    String message2 = c56848SYn2.getMessage();
                    c58417TEi2.A00.A03(sUi.value);
                    tmb = c58417TEi2.A01;
                    c56850SYp = new C56850SYp(sUi, SUR.A0A, ECF.A1I(message2));
                }
                tmb.A01(c56850SYp);
                return;
            case 5:
                if (interfaceC50532OXf == null || (obj5 = (UD7) interfaceC50532OXf.BAr()) == null) {
                    C18960nH.A0E("VestaRegisterServerProvider", "[BEGIN] Missing GraphQL response object");
                    ((TFI) this.A00).A00(new C56848SYn("Empty begin response received", null));
                    return;
                }
                Object obj24 = (UD6) ((HT4) obj5).A0L(756525699, SD5.class, -1443514854);
                if (obj24 == null) {
                    c56848SYn = new C56848SYn("Malformed init and begin response payload", null);
                } else {
                    HT4 ht416 = (HT4) obj24;
                    Object obj25 = (UD5) ht416.A0W(SD4.class, -1211354222, 1447120299, 1244456413);
                    if (obj25 != null) {
                        HT4 ht417 = (HT4) obj25;
                        String strA0p6 = ht417.A0p();
                        if (strA0p6 == null) {
                            strA0p6 = "Unknown init and begin error message";
                        }
                        c56848SYn = new C56848SYn(strA0p6, ht417.hasFieldValue(-2089136718) ? ECH.A0q(ht417, -2089136718) : null);
                    } else {
                        Object obj26 = (UD4) ht416.A0W(SD3.class, -813957837, -29220084, -1392575325);
                        if (obj26 == null) {
                            c56848SYn = new C56848SYn("Malformed init and begin response inner payload", null);
                        } else {
                            HT4 ht418 = (HT4) obj26;
                            String strA0t2 = ht418.A0t(807377156);
                            String strA0t3 = ht418.A0t(-1090144451);
                            String strA0t4 = ht418.A0t(-1956960625);
                            String strA0t5 = ht418.A0t(1528959752);
                            String strA0t6 = ht418.A0t(-1438060289);
                            String strA0t7 = ht418.A0t(250188152);
                            C57325SlO c57325SlO = new C57325SlO();
                            c57325SlO.A00 = false;
                            c57325SlO.A03 = null;
                            c57325SlO.A04 = null;
                            c57325SlO.A05 = null;
                            c57325SlO.A06 = null;
                            c57325SlO.A01 = null;
                            c57325SlO.A02 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (strA0t2 != null && strA0t3 != null && strA0t4 != null && strA0t5 != null && strA0t6 != null && strA0t7 != null) {
                                byte[] bArrDecode = Base64.decode(strA0t2, 8);
                                byte[] bArrDecode2 = Base64.decode(strA0t3, 8);
                                byte[] bArrDecode3 = Base64.decode(strA0t4, 8);
                                byte[] bArrDecode4 = Base64.decode(strA0t5, 8);
                                byte[] bArrDecode5 = Base64.decode(strA0t6, 8);
                                byte[] bArrDecode6 = Base64.decode(strA0t7, 8);
                                c57325SlO = new C57325SlO();
                                c57325SlO.A00 = true;
                                c57325SlO.A03 = bArrDecode;
                                c57325SlO.A04 = bArrDecode2;
                                c57325SlO.A05 = bArrDecode3;
                                c57325SlO.A06 = bArrDecode4;
                                c57325SlO.A01 = bArrDecode5;
                                c57325SlO.A02 = bArrDecode6;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            if (c57325SlO.A00) {
                                String strA0t8 = ht418.A0t(213966894);
                                String strA0t9 = ht418.A0t(67503424);
                                String strA0t10 = ht418.A0t(-803243403);
                                C57318SlH c57318SlH = new C57318SlH();
                                c57318SlH.A00 = false;
                                c57318SlH.A02 = null;
                                c57318SlH.A03 = null;
                                c57318SlH.A01 = null;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (strA0t8 != null && strA0t9 != null && strA0t10 != null) {
                                    byte[] bArrDecode7 = Base64.decode(strA0t8, 8);
                                    byte[] bArrDecode8 = Base64.decode(strA0t9, 8);
                                    byte[] bArrDecode9 = Base64.decode(strA0t10, 8);
                                    c57318SlH = new C57318SlH();
                                    c57318SlH.A00 = true;
                                    c57318SlH.A02 = bArrDecode7;
                                    c57318SlH.A03 = bArrDecode8;
                                    c57318SlH.A01 = bArrDecode9;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                                if (c57318SlH.A00) {
                                    byte[] bArr19 = c57325SlO.A03;
                                    byte[] bArr20 = c57325SlO.A04;
                                    byte[] bArr21 = c57325SlO.A05;
                                    byte[] bArr22 = c57325SlO.A06;
                                    byte[] bArr23 = c57325SlO.A01;
                                    byte[] bArr24 = c57325SlO.A02;
                                    byte[] bArr25 = c57318SlH.A02;
                                    byte[] bArr26 = c57318SlH.A03;
                                    byte[] bArr27 = c57318SlH.A01;
                                    Object obj27 = (UD3) ht418.A0L(-1295534140, SD2.class, -2115961858);
                                    if (obj27 != null) {
                                        HT4 ht419 = (HT4) obj27;
                                        C57321SlK c57321SlKA002 = AbstractC57443SnN.A00(ECH.A0q(ht419, 536105499), ht419.A0t(-1397596528), ht419.A0t(-1046426735), ht419.A0t(-1984971973), ht419.A0t(-1984971972));
                                        VestaFleetKeyListBundleResponsePayload vestaFleetKeyListBundleResponsePayload2 = c57321SlKA002.A01 ? new VestaFleetKeyListBundleResponsePayload(c57321SlKA002.A02, c57321SlKA002.A05, c57321SlKA002.A03, c57321SlKA002.A04, c57321SlKA002.A00) : null;
                                        if (bArr25 == null) {
                                            bArr25 = new byte[0];
                                        }
                                        if (bArr26 == null) {
                                            bArr26 = new byte[0];
                                        }
                                        if (bArr27 == null) {
                                            bArr27 = new byte[0];
                                        }
                                        VestaServerBeginRegisterResponse vestaServerBeginRegisterResponse = new VestaServerBeginRegisterResponse(bArr25, bArr26, bArr27, bArr19, bArr20, bArr21, bArr22, bArr23, bArr24, vestaFleetKeyListBundleResponsePayload2);
                                        S9F s9f2 = new S9F();
                                        s9f2.A00 = vestaServerBeginRegisterResponse;
                                        obj6 = s9f2;
                                    }
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    if (obj6 instanceof S9F) {
                                        if (!(obj6 instanceof S9E)) {
                                            throw C18N.A16();
                                        }
                                        C56848SYn c56848SYn3 = ((S9E) obj6).A00;
                                        Integer num2 = c56848SYn3.vestaErrorCode;
                                        if (num2 == null) {
                                            C18960nH.A0H("VestaRegisterServerProvider", "[BEGIN] Processing GraphQL response failed", c56848SYn3);
                                            ((TFI) this.A00).A00(c56848SYn3);
                                            return;
                                        }
                                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                        sbA0k2.append("[BEGIN] Vesta returned an error code: ");
                                        sbA0k2.append(num2);
                                        sbA0k2.append(", message: ");
                                        String message3 = c56848SYn3.getMessage();
                                        if (message3 == null) {
                                            message3 = "none";
                                        }
                                        C18960nH.A0E("VestaRegisterServerProvider", AnonymousClass001.A0e(message3, sbA0k2));
                                        TFI tfi = (TFI) this.A00;
                                        int iIntValue2 = c56848SYn3.vestaErrorCode.intValue();
                                        SUi[] sUiArrValues2 = SUi.values();
                                        int length2 = sUiArrValues2.length;
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < length2) {
                                                sUi2 = sUiArrValues2[i2];
                                                if (sUi2.value != iIntValue2) {
                                                    i2++;
                                                }
                                            } else {
                                                sUi2 = SUi.A0I;
                                            }
                                        }
                                        String message4 = c56848SYn3.getMessage();
                                        tfi.A00.A03(sUi2.value);
                                        TMB.A00(sUi2, SUR.A0A, tfi.A02, ECF.A1I(message4));
                                        return;
                                    }
                                    TFI tfi2 = (TFI) this.A00;
                                    VestaServerBeginRegisterResponse vestaServerBeginRegisterResponse2 = (VestaServerBeginRegisterResponse) ((S9F) obj6).A00;
                                    C24750yX.A0G(vestaServerBeginRegisterResponse2, 0);
                                    THA tha3 = tfi2.A00;
                                    tha3.A02.markerPoint(tha3.A00, tha3.A01, "init_and_begin_register_network_success");
                                    byte[] islandRsaPub = vestaServerBeginRegisterResponse2.getIslandRsaPub();
                                    byte[] islandRsaPubSignature = vestaServerBeginRegisterResponse2.getIslandRsaPubSignature();
                                    byte[] islandEd25519Pub = vestaServerBeginRegisterResponse2.getIslandEd25519Pub();
                                    byte[] islandEd25519PubSignature = vestaServerBeginRegisterResponse2.getIslandEd25519PubSignature();
                                    byte[] opaquePub = vestaServerBeginRegisterResponse2.getOpaquePub();
                                    byte[] opaquePubSignature = vestaServerBeginRegisterResponse2.getOpaquePubSignature();
                                    VestaFleetKeyListBundleResponsePayload vestaFleetKeyListBundleResponsePayload3 = vestaServerBeginRegisterResponse2._vestaFleetKeyListBundle;
                                    C58560TSl c58560TSl = tfi2.A01;
                                    boolean z4 = tfi2.A08;
                                    boolean z5 = tfi2.A09;
                                    TMB tmb2 = tfi2.A02;
                                    boolean zA03 = false;
                                    if (islandRsaPub == null || islandRsaPubSignature == null) {
                                        C18960nH.A0E("VestaRegisterModule", "Null island RSA key or signature");
                                        tha3.A02();
                                        return;
                                    }
                                    if (islandEd25519Pub == null || islandEd25519PubSignature == null) {
                                        C18960nH.A0E("VestaRegisterModule", "Null island ED25519 key or signature");
                                        tha3.A00();
                                        TMB.A00(null, SUR.A06, tmb2, ECF.A1I("Register Island Public RSA Key Is Invalid"));
                                        return;
                                    }
                                    if (opaquePub == null || opaquePubSignature == null) {
                                        C18960nH.A0E("VestaRegisterModule", "Null OPAQUE key or signature");
                                        tha3.A01();
                                        TMB.A00(null, SUR.A04, tmb2, ECF.A1I("Register Opaque Public Key is Invalid"));
                                        return;
                                    }
                                    try {
                                        if (z5) {
                                            tha3.A02.markerPoint(tha3.A00, tha3.A01, "vesta_ota_source_of_truth");
                                            try {
                                                zA02 = C58560TSl.A03(vestaFleetKeyListBundleResponsePayload3, islandRsaPub, islandRsaPubSignature, islandEd25519Pub, islandEd25519PubSignature, opaquePub, opaquePubSignature);
                                            } catch (Exception e) {
                                                if (e instanceof C56852SYu) {
                                                    C56852SYu.A02(tha3, (C56852SYu) e);
                                                }
                                                C18960nH.A0H("VestaRegisterModule", AbstractC10760Rg.A1C("Unexpected Vesta client exception on signature validation: ", e), e);
                                                String strA01 = C58560TSl.A01(e);
                                                C24750yX.A0G(strA01, 0);
                                                tha3.A02.markerAnnotate(tha3.A00, tha3.A01, "vesta_ota_bundle_failure", strA01);
                                                zA02 = C58560TSl.A02(tha3, tmb2, islandRsaPub, islandRsaPubSignature, islandEd25519Pub, islandEd25519PubSignature, opaquePub, opaquePubSignature);
                                            }
                                        } else {
                                            if (!z4) {
                                                try {
                                                    boolean zValidateHsmKey = VestaClient.validateHsmKey(islandRsaPub, islandRsaPubSignature);
                                                    tha3.A02.markerPoint(tha3.A00, tha3.A01, "verified_island_rsa_key");
                                                    if (zValidateHsmKey) {
                                                        boolean zValidateHsmKey2 = VestaClient.validateHsmKey(islandEd25519Pub, islandEd25519PubSignature);
                                                        tha3.A02.markerPoint(tha3.A00, tha3.A01, "verified_island_ed25519_key");
                                                        if (zValidateHsmKey2) {
                                                            boolean zValidateHsmKey3 = VestaClient.validateHsmKey(opaquePub, opaquePubSignature);
                                                            tha3.A02.markerPoint(tha3.A00, tha3.A01, "verified_island_opaque_key");
                                                            if (!zValidateHsmKey3) {
                                                                C18960nH.A0E("VestaRegisterModule", "Failed to validate island OPAQUE key signature");
                                                                tha3.A01();
                                                                c56850SYp2 = new C56850SYp(null, SUR.A04, ECF.A1I("Register Opaque Public Key is Invalid"));
                                                            }
                                                            Integer num3 = tfi2.A04;
                                                            String str = tfi2.A07;
                                                            String str2 = tfi2.A05;
                                                            Sff sff = tfi2.A03;
                                                            byte[] bArr28 = sff.A01;
                                                            C24750yX.A0B(bArr28);
                                                            byte[] bArr29 = sff.A00;
                                                            C24750yX.A0B(bArr29);
                                                            byte[] nonNullIslandRsaPub = vestaServerBeginRegisterResponse2.getNonNullIslandRsaPub();
                                                            byte[] nonNullIslandEd25519Pub = vestaServerBeginRegisterResponse2.getNonNullIslandEd25519Pub();
                                                            String str3 = tfi2.A06;
                                                            Charset charset = StandardCharsets.UTF_8;
                                                            C24750yX.A0D(charset);
                                                            byte[] bytes = str2.getBytes(charset);
                                                            C24750yX.A0C(bytes);
                                                            byte[] bArrA1a = AbstractC44814L6t.A1a(vestaServerBeginRegisterResponse2._opaqueR2);
                                                            byte[] bArrA1a2 = AbstractC44814L6t.A1a(vestaServerBeginRegisterResponse2._opaqueR2Sig);
                                                            byte[] bArrA1a3 = AbstractC44814L6t.A1a(vestaServerBeginRegisterResponse2._opaqueChallenge);
                                                            VestaClient vestaClient = VestaClient.$redex_init_class;
                                                            byte[] bArr30 = new byte[4096];
                                                            iFinishRegisterProtoNative = VestaClient.finishRegisterProtoNative(bArr28, bArrA1a, bArrA1a2, nonNullIslandEd25519Pub, bArr29, bytes, bArrA1a3, nonNullIslandRsaPub, (byte) 10, bArr30);
                                                            if (iFinishRegisterProtoNative == 0) {
                                                                throw new C56852SYu(iFinishRegisterProtoNative);
                                                            }
                                                            byte[] bArr31 = VestaClient.parseNativeResults(bArr30)[0];
                                                            tha3.A02.markerPoint(tha3.A00, tha3.A01, E2eeLoggingConstants.FINISH_REGISTER_VESTA_CLIENT);
                                                            tha3.A02.markerPoint(tha3.A00, tha3.A01, "finish_register_network_start");
                                                            C57178Si0 c57178Si0 = c58560TSl.A00;
                                                            String strA00 = AbstractC57442SnM.A00(num3);
                                                            C24750yX.A0B(bArr31);
                                                            C58417TEi c58417TEi3 = new C58417TEi(tha3, tmb2);
                                                            C06T c06tA0U = AbstractC56224RyX.A0U(strA00, str);
                                                            String strEncodeToString = Base64.encodeToString(bArr31, 8);
                                                            C24750yX.A0C(strEncodeToString);
                                                            C06T.A00(c06tA0U, strEncodeToString, "base64url_encoded_enc_reg_payload");
                                                            C06T.A00(c06tA0U, Integer.valueOf(c57178Si0.A01), "vesta_client_api_version");
                                                            C06T.A00(c06tA0U, str3, "request_uuid");
                                                            try {
                                                                Object objInvoke = C48446N5l.class.getMethod("create", null).invoke(null, null);
                                                                C24750yX.A0K(objInvoke, "null cannot be cast to non-null type com.encryptedbackups.storagemanagers.vesta.registrationclient.graphql.VestaServerRegisterFinishMutation.BuilderForInput");
                                                                C49430Nnx c49430Nnx = (C49430Nnx) objInvoke;
                                                                GraphQlQueryParamSet.A00(c06tA0U, c49430Nnx.A01, "input");
                                                                C99824lL c99824lLA00 = C49430Nnx.A00(c49430Nnx);
                                                                try {
                                                                    if (c57178Si0.A04) {
                                                                        c99824lLA00.setRequestPurpose(2);
                                                                    }
                                                                } catch (UnsupportedOperationException unused) {
                                                                }
                                                                try {
                                                                    if (c57178Si0.A05) {
                                                                        c99824lLA00.setRetryPolicy(1);
                                                                        c99824lLA00.setNetworkTimeoutSeconds(c57178Si0.A00);
                                                                    }
                                                                } catch (UnsupportedOperationException unused2) {
                                                                }
                                                                c57178Si0.A02.ASc(new C58923Tf3(c58417TEi3, 4), new C58925Tf7(c57178Si0, c58417TEi3, 4), c99824lLA00, c57178Si0.A03);
                                                                return;
                                                            } catch (Exception e2) {
                                                                if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InstantiationException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof NoSuchMethodException)) {
                                                                    throw e2;
                                                                }
                                                                throw new RuntimeException(e2);
                                                            }
                                                        }
                                                        C18960nH.A0E("VestaRegisterModule", "Failed to validate island ED25519 key signature");
                                                        tha3.A00();
                                                        c56850SYp2 = new C56850SYp(null, SUR.A05, ECF.A1I("Register Island Public ED25519 Key Is Invalid"));
                                                    } else {
                                                        C18960nH.A0E("VestaRegisterModule", "Failed to validate island RSA key signature");
                                                        tha3.A02();
                                                        c56850SYp2 = new C56850SYp(null, SUR.A06, ECF.A1I("Register Island Public RSA Key Is Invalid"));
                                                    }
                                                    tmb2.A01(c56850SYp2);
                                                    return;
                                                } catch (C56852SYu e3) {
                                                    C56852SYu.A03(e3, "Unexpected Vesta client exception on signature validation, error code: ", "VestaRegisterModule");
                                                    C56852SYu.A02(tha3, e3);
                                                    TMB.A00(null, SUR.A09, tmb2, e3);
                                                    return;
                                                }
                                            }
                                            tha3.A02.markerPoint(tha3.A00, tha3.A01, "vesta_ota_bundle_baked_in_start");
                                            zA02 = C58560TSl.A02(tha3, tmb2, islandRsaPub, islandRsaPubSignature, islandEd25519Pub, islandEd25519PubSignature, opaquePub, opaquePubSignature);
                                            tha3.A02.markerPoint(tha3.A00, tha3.A01, "vesta_ota_bundle_baked_in_end_and_ota_start");
                                            try {
                                                zA03 = C58560TSl.A03(vestaFleetKeyListBundleResponsePayload3, islandRsaPub, islandRsaPubSignature, islandEd25519Pub, islandEd25519PubSignature, opaquePub, opaquePubSignature);
                                            } catch (Exception e4) {
                                                if (e4 instanceof C56852SYu) {
                                                    C56852SYu.A02(tha3, (C56852SYu) e4);
                                                }
                                                C18960nH.A0H("VestaRegisterModule", AbstractC10760Rg.A1C("Unexpected Vesta client exception on signature validation: ", e4), e4);
                                                String strA012 = C58560TSl.A01(e4);
                                                C24750yX.A0G(strA012, 0);
                                                tha3.A02.markerAnnotate(tha3.A00, tha3.A01, "vesta_ota_bundle_failure", strA012);
                                            }
                                            tha3.A02.markerPoint(tha3.A00, tha3.A01, "vesta_ota_bundle_ota_end");
                                            tha3.A02.markerAnnotate(tha3.A00, tha3.A01, "vesta_ota_bundle_shadow_test_result", zA02 ? zA03 ? "success" : "fail_with_ota_denial" : zA03 ? "fail_with_baked_in_denial" : "fail_with_both_denial");
                                        }
                                        Charset charset2 = StandardCharsets.UTF_8;
                                        C24750yX.A0D(charset2);
                                        byte[] bytes2 = str2.getBytes(charset2);
                                        C24750yX.A0C(bytes2);
                                        byte[] bArrA1a4 = AbstractC44814L6t.A1a(vestaServerBeginRegisterResponse2._opaqueR2);
                                        byte[] bArrA1a22 = AbstractC44814L6t.A1a(vestaServerBeginRegisterResponse2._opaqueR2Sig);
                                        byte[] bArrA1a32 = AbstractC44814L6t.A1a(vestaServerBeginRegisterResponse2._opaqueChallenge);
                                        VestaClient vestaClient2 = VestaClient.$redex_init_class;
                                        byte[] bArr302 = new byte[4096];
                                        iFinishRegisterProtoNative = VestaClient.finishRegisterProtoNative(bArr28, bArrA1a4, bArrA1a22, nonNullIslandEd25519Pub, bArr29, bytes2, bArrA1a32, nonNullIslandRsaPub, (byte) 10, bArr302);
                                        if (iFinishRegisterProtoNative == 0) {
                                        }
                                    } catch (C56852SYu e5) {
                                        C56852SYu.A03(e5, "Unexpected Vesta client exception on finishRegisterProto, error code: ", "VestaRegisterModule");
                                        C56852SYu.A02(tha3, e5);
                                        TMB.A00(null, SUR.A09, tmb2, e5);
                                        return;
                                    }
                                    if (!zA02) {
                                        return;
                                    }
                                    Integer num32 = tfi2.A04;
                                    String str4 = tfi2.A07;
                                    String str22 = tfi2.A05;
                                    Sff sff2 = tfi2.A03;
                                    byte[] bArr282 = sff2.A01;
                                    C24750yX.A0B(bArr282);
                                    byte[] bArr292 = sff2.A00;
                                    C24750yX.A0B(bArr292);
                                    byte[] nonNullIslandRsaPub2 = vestaServerBeginRegisterResponse2.getNonNullIslandRsaPub();
                                    byte[] nonNullIslandEd25519Pub2 = vestaServerBeginRegisterResponse2.getNonNullIslandEd25519Pub();
                                    String str32 = tfi2.A06;
                                } else {
                                    c56848SYn = new C56848SYn("Missing fields in init and begin response inner payload", null);
                                }
                            } else {
                                c56848SYn = new C56848SYn("Missing fields in init and begin response inner payload", null);
                            }
                        }
                    }
                }
                S9E s9e = new S9E();
                s9e.A00 = c56848SYn;
                obj6 = s9e;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (obj6 instanceof S9F) {
                }
                break;
            case 6:
                Function2 function2 = (Function2) this.A00;
                C24750yX.A0F(interfaceC50532OXf);
                function2.invoke(interfaceC50532OXf, this.A01);
                return;
            case 7:
                if (interfaceC50532OXf == null || (interfaceC39441nf = (InterfaceC39441nf) interfaceC50532OXf.BAr()) == null) {
                    C58371TBx c58371TBx = (C58371TBx) this.A00;
                    Throwable thA1I = ECF.A1I("Empty AcsIssueQuery Response");
                    C24750yX.A0G(thA1I, 0);
                    c58371TBx.A00.A00.A01.onFailure(thA1I);
                    return;
                }
                AbstractC56249Ryy abstractC56249Ryy = (AbstractC56249Ryy) this.A01;
                ImmutableList immutableListA04 = abstractC56249Ryy.A04(interfaceC39441nf);
                ImmutableList immutableListA05 = abstractC56249Ryy.A05(interfaceC39441nf);
                if (immutableListA04 == null || immutableListA05 == null) {
                    C58371TBx c58371TBx2 = (C58371TBx) this.A00;
                    Throwable thA1I2 = ECF.A1I("Empty AcsIssueQuery response body");
                    C24750yX.A0G(thA1I2, 0);
                    c58371TBx2.A00.A00.A01.onFailure(thA1I2);
                    return;
                }
                C58371TBx c58371TBx3 = (C58371TBx) this.A00;
                int size = immutableListA04.size();
                byte[][] bArr32 = new byte[size][];
                int size2 = immutableListA04.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    String strA013 = c58371TBx3.A01.A01(immutableListA04.get(i3));
                    if (strA013 != null) {
                        try {
                            String string = new JSONObject(strA013).getString("evaluation_data");
                            C24750yX.A0C(string);
                            bArr32[i3] = Base64.decode(AbstractC44812L6r.A1Z(string), 8);
                        } catch (JSONException unused3) {
                            bArr32[i3] = Base64.decode(AbstractC44812L6r.A1Z(strA013), 8);
                        }
                    }
                }
                immutableListA05.size();
                int size3 = immutableListA05.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    AbstractC57295Ski abstractC57295Ski = c58371TBx3.A01;
                    String strA002 = abstractC57295Ski.A00(immutableListA05.get(i4));
                    String strA02 = abstractC57295Ski.A02(immutableListA05.get(i4));
                    if (strA002 == null || strA02 == null) {
                        c58371TBx3.A00.A00.A01.onFailure(ECF.A1I("Empty proofResult"));
                        return;
                    }
                    Charset charset3 = AnonymousClass062.A05;
                    byte[] bytes3 = strA002.getBytes(charset3);
                    C24750yX.A0C(bytes3);
                    Base64.decode(bytes3, 8);
                    byte[] bytes4 = strA02.getBytes(charset3);
                    C24750yX.A0C(bytes4);
                    Base64.decode(bytes4, 8);
                }
                TD1 td1 = c58371TBx3.A00;
                C42Y c42y = td1.A01;
                System.currentTimeMillis();
                C57190SiM c57190SiM = td1.A02;
                ArrayList arrayList = td1.A03;
                TD0 td0 = td1.A00;
                try {
                    UAY uay = c42y.A00;
                    ArrayList arrayListA0m = AbstractC56224RyX.A0m(arrayList);
                    if (size != arrayList.size()) {
                        throw new C56843SYg("Number of signatures do not match number of credentials requested.");
                    }
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        C57141Sgt c57141Sgt = (C57141Sgt) arrayList.get(i5);
                        if (c57141Sgt == null || c57141Sgt.A01 == null || c57141Sgt.A00 == null || bArr32[i5] == null) {
                            throw new C56843SYg("Token or its blinding factor or its blinded once or its signed blinded nonce is null.");
                        }
                        byte[] bArr33 = new byte[uay.getCurveBytes()];
                        byte[] bArr34 = c57190SiM.A06;
                        int iUnblind = uay.unblind(bArr34, c57141Sgt.A01, c57141Sgt.A00, bArr32[i5], false, null, null, bArr33);
                        if (iUnblind != 0) {
                            throw new C56843SYg(AbstractC10760Rg.A0V("VOPRF unblind(...) returned error code: ", iUnblind));
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis() + c57190SiM.A04;
                        byte[] bArr35 = c57141Sgt.A02;
                        String str5 = c57190SiM.A05;
                        C57163ShU c57163ShU = new C57163ShU();
                        c57163ShU.A02 = bArr35;
                        c57163ShU.A03 = bArr33;
                        c57163ShU.A01 = str5;
                        c57163ShU.A00 = jCurrentTimeMillis;
                        arrayListA0m.add(c57163ShU);
                        Base64.encodeToString(bArr34, 8);
                        Base64.encodeToString(c57163ShU.A02, 8);
                        Base64.encodeToString(c57141Sgt.A00, 8);
                        Base64.encodeToString(c57141Sgt.A01, 8);
                        Base64.encodeToString(bArr32[i5], 8);
                        Base64.encodeToString(c57163ShU.A03, 8);
                    }
                    ArrayList arrayListA0m2 = AbstractC56224RyX.A0m(arrayListA0m);
                    Iterator it = arrayListA0m.iterator();
                    while (it.hasNext()) {
                        C57163ShU c57163ShU2 = (C57163ShU) it.next();
                        if (c57163ShU2 == null || (bArr = c57163ShU2.A02) == null || (bArr2 = c57163ShU2.A03) == null) {
                            throw new C56843SYg("Server configuration or token or its fields used for shared secret derivation are null during getting a cached token.");
                        }
                        byte[] bArr36 = new byte[64];
                        int iComputeSharedSecret = uay.computeSharedSecret(bArr, bArr2, bArr36);
                        if (iComputeSharedSecret != 0) {
                            throw new C56843SYg(AbstractC10760Rg.A0V("VOPRF computeSharedSecret(...) returned error code: ", iComputeSharedSecret));
                        }
                        String str6 = c57163ShU2.A01;
                        Base64.encodeToString(c57190SiM.A06, 8);
                        Base64.encodeToString(bArr, 8);
                        Base64.encodeToString(bArr2, 8);
                        Base64.encodeToString(bArr36, 8);
                        long j = c57163ShU2.A00;
                        int i6 = c57190SiM.A02;
                        C57264Sjx c57264Sjx = new C57264Sjx();
                        c57264Sjx.A03 = str6;
                        c57264Sjx.A04 = bArr;
                        c57264Sjx.A05 = bArr36;
                        c57264Sjx.A02 = j;
                        c57264Sjx.A00 = i6;
                        c57264Sjx.A01 = 0;
                        arrayListA0m2.add(c57264Sjx);
                    }
                    C42Y c42y2 = td0.A00;
                    C57190SiM c57190SiM2 = td0.A02;
                    byte[] bArr37 = td0.A03;
                    InterfaceC60124U9c interfaceC60124U9c = td0.A01;
                    if (arrayListA0m2.size() < 1) {
                        e = AnonymousClass001.A0P("No tokens received from ACS.");
                    } else {
                        C57264Sjx c57264Sjx2 = (C57264Sjx) arrayListA0m2.get(0);
                        try {
                            C4T1 c4t1A00 = C42Y.A00(c42y2, c57264Sjx2, bArr37, c57264Sjx2.A03.isEmpty() ? 1 : c57190SiM2.A00);
                            if (c4t1A00 == null) {
                                throw AnonymousClass001.A0P("Redeemable token not generated.");
                            }
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            Iterator it2 = arrayListA0m2.iterator();
                            while (it2.hasNext()) {
                                C57264Sjx c57264Sjx3 = (C57264Sjx) it2.next();
                                if (c57264Sjx3.A00()) {
                                    arrayListA0t.add(c57264Sjx3);
                                } else {
                                    c42y2.A02.A06(c57264Sjx3);
                                }
                            }
                            if (!arrayListA0t.isEmpty()) {
                                c42y2.A02.A08(arrayListA0t);
                            }
                            interfaceC60124U9c.CXw(c4t1A00);
                            return;
                        } catch (C56843SYg | IllegalStateException | InvalidKeyException | NoSuchAlgorithmException e6) {
                            e = e6;
                        }
                    }
                    interfaceC60124U9c.onFailure(e);
                    return;
                } catch (C56843SYg e7) {
                    td0.A01.onFailure(e7);
                    return;
                }
            default:
                return;
        }
        ((IVestaServerRestoreProvider.BeginLoginCallback) this.A00).onSuccess((VestaServerBeginLoginResponse) s9c.A00);
    }
}
