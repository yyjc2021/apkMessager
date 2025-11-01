package p000X;

import android.util.Base64;
import com.encryptedbackups.statemanager.model.AddDeviceException;
import com.encryptedbackups.statemanager.model.WrongRecoveryCodeException;
import com.facebook.cameracore.ardelivery.xplat.sparkvision.SparkVisionMetadataCallback;
import com.facebook.cameracore.ardelivery.xplat.sparkvision.SparkVisionMetadataDownloader;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LF8 implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f2701$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public LF8(int i, Object obj, Object obj2, Object obj3) {
        this.f2701$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    public static C03R A00(HT4 ht4, Object obj, int i) {
        return new C03R(obj, ht4.A0t(i));
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        InterfaceC50696Oco interfaceC50696OcoAYT;
        Object objBAr;
        C48346Mzj c48346Mzj;
        int iA10;
        String strA0x;
        Object obj;
        LinkedHashMap linkedHashMapA0w;
        LinkedHashMap linkedHashMapA07;
        byte[] bArrDecode;
        LinkedHashMap linkedHashMapA0w2;
        String strName;
        String strA0p;
        Function1 function1;
        Object addDeviceException;
        EnumC46637MIt enumC46637MIt;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        Object objBAr2;
        switch (this.f2701$t) {
            case 0:
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) this.A02;
                Number number = (Number) this.A01;
                quickPerformanceLogger.markerPoint(637739903, number.intValue(), "mek_register_graphql_request_success");
                Object obj2 = interfaceC50532OXf != null ? (InterfaceC50627Obh) interfaceC50532OXf.BAr() : null;
                if (obj2 != null) {
                    HT4 ht4 = (HT4) obj2;
                    Object obj3 = (InterfaceC50626Obg) ht4.A0L(-1407945053, C45434Lds.class, -1247197006);
                    Object obj4 = obj3 != null ? (InterfaceC50625Obf) ((HT4) obj3).A0W(C45433Ldr.class, -390302700, -287680805, 80487376) : null;
                    Object obj5 = (InterfaceC50626Obg) ht4.A0L(-1407945053, C45434Lds.class, -1247197006);
                    Object obj6 = obj5 != null ? (InterfaceC50624Obe) ((HT4) obj5).A0W(C45432Ldq.class, 1389411093, -2050480722, 977233026) : null;
                    if (obj4 != null) {
                        HT4 ht42 = (HT4) obj4;
                        String strA0t = ht42.A0t(-709453373);
                        Long lA0c = strA0t != null ? C18O.A0c(strA0t) : null;
                        String strA0t2 = ht42.A0t(1294704073);
                        Long lA0c2 = strA0t2 != null ? C18O.A0c(strA0t2) : null;
                        if (lA0c != null && lA0c2 != null) {
                            quickPerformanceLogger.markerPoint(637739903, number.intValue(), "mek_register_graphql_response_success");
                            C48346Mzj c48346Mzj2 = (C48346Mzj) this.A00;
                            c48346Mzj2.A01.markerPoint(637739903, c48346Mzj2.A02.intValue(), "register_mek_success");
                            c48346Mzj2.A00.run(lA0c, lA0c2, null, null);
                            break;
                        } else {
                            quickPerformanceLogger.markerPoint(637739903, number.intValue(), "mek_register_graphql_response_invalid_data");
                            c48346Mzj = (C48346Mzj) this.A00;
                            iA10 = -1;
                            strA0x = "Failed to parse mek fbid or mi thread fbid";
                        }
                    } else {
                        int iIntValue = number.intValue();
                        if (obj6 == null) {
                            quickPerformanceLogger.markerPoint(637739903, iIntValue, "mek_register_graphql_response_unexpected");
                            c48346Mzj = (C48346Mzj) this.A00;
                            iA10 = -1;
                            strA0x = "Invalid Server response";
                        } else {
                            quickPerformanceLogger.markerPoint(637739903, iIntValue, "mek_register_graphql_response_failure");
                            HT4 ht43 = (HT4) obj6;
                            String strA10 = ECH.A10(null, ht43.A0h(MIZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3059181));
                            String strA0p2 = ht43.A0p();
                            if (strA10 == null) {
                                quickPerformanceLogger.markerPoint(637739903, number.intValue(), "mek_register_graphql_response_invalid_error_code");
                                c48346Mzj = (C48346Mzj) this.A00;
                                iA10 = -1;
                                strA0x = "Invalid error code";
                            } else {
                                c48346Mzj = (C48346Mzj) this.A00;
                                iA10 = AbstractC93734aB.A10();
                                strA0x = AbstractC10760Rg.A0x("Error code: ", strA10, ", Error Message: ", strA0p2);
                            }
                        }
                    }
                } else {
                    quickPerformanceLogger.markerPoint(637739903, number.intValue(), "mek_register_graphql_response_null");
                    c48346Mzj = (C48346Mzj) this.A00;
                    iA10 = -1;
                    strA0x = "Malformed response";
                }
                c48346Mzj.A00(strA0x, iA10);
                break;
            case 1:
                AnonymousClass229 anonymousClass229 = (AnonymousClass229) this.A00;
                InterfaceC44249KtV interfaceC44249KtVBGv = interfaceC50532OXf != null ? interfaceC50532OXf.BGv() : null;
                AnonymousClass229.A00(anonymousClass229, interfaceC44249KtVBGv instanceof Summary ? (Summary) interfaceC44249KtVBGv : null, 1021646192);
                if (interfaceC50532OXf != null) {
                    EnumC94414bQ enumC94414bQApw = interfaceC50532OXf.Apw();
                    if (enumC94414bQApw != null && (lightweightQuickPerformanceLogger = anonymousClass229.A05) != null) {
                        lightweightQuickPerformanceLogger.markerAnnotate(1021646192, "gql_data_freshness", enumC94414bQApw.name());
                    }
                    Object obj7 = (InterfaceC50636Obq) interfaceC50532OXf.BAr();
                    if (obj7 != null && (obj = (InterfaceC50635Obp) ((HT4) obj7).A0L(2046552589, C45443Le1.class, 1453567699)) != null) {
                        HT4 ht44 = (HT4) obj;
                        if (!ht44.getBooleanValue(3548)) {
                            Object obj8 = (InterfaceC50634Obo) ht44.A0L(96784904, C45442Le0.class, -1152556229);
                            if ((obj8 != null ? ((HT4) obj8).A0h(EnumC46637MIt.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3059181) : null) == EnumC46637MIt.NO_VIRTUAL_DEVICE_FOUND) {
                                function1 = (Function1) this.A01;
                                addDeviceException = new WrongRecoveryCodeException();
                            } else {
                                Object obj9 = (InterfaceC50634Obo) ht44.A0L(96784904, C45442Le0.class, -1152556229);
                                if (obj9 == null || (enumC46637MIt = (EnumC46637MIt) ((HT4) obj9).A0h(EnumC46637MIt.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3059181)) == null || (strName = enumC46637MIt.name()) == null) {
                                    strName = "UNKNOWN_ERROR";
                                }
                                Object obj10 = (InterfaceC50634Obo) ht44.A0L(96784904, C45442Le0.class, -1152556229);
                                if (obj10 == null || (strA0p = ((HT4) obj10).A0p()) == null) {
                                    strA0p = "";
                                }
                                String strA0c = AbstractC10760Rg.A0c(strName, strA0p, '(', ')');
                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = anonymousClass229.A05;
                                if (lightweightQuickPerformanceLogger2 != null) {
                                    lightweightQuickPerformanceLogger2.markerAnnotate(1021646192, "gql_error_detail", strA0c);
                                }
                                function1 = (Function1) this.A01;
                                addDeviceException = new AddDeviceException();
                            }
                            function1.invoke(addDeviceException);
                            break;
                        } else {
                            Object obj11 = (InterfaceC50633Obn) ht44.A0L(3076010, C45441Ldz.class, -537427840);
                            if (obj11 != null) {
                                HT4 ht45 = (HT4) obj11;
                                Object obj12 = (InterfaceC50628Obi) ht45.A0L(1352206934, C45436Ldu.class, 1978587680);
                                if (obj12 != null) {
                                    HT4 ht46 = (HT4) obj12;
                                    LinkedHashMap linkedHashMapA072 = C05A.A07(A00(ht46, "encrypted_ocmf_client_state", -1005806092), A00(ht46, "encrypted_orf_client_state_v2", -2056419705), A00(ht46, "encrypted_oblivious_validation_token_blob", 1245651929), A00(ht46, "encrypted_mailbox_root_key_blob", -633136204), A00(ht46, "encrypted_epoch_anon_id", -658785667), A00(ht46, "encrypted_epoch_root_key", 1508532307), A00(ht46, "encrypted_epoch_storage_private_key", 126921326));
                                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht45, C45440Ldy.class, -1894350034, 1801491392);
                                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                                    C4GG c4ggA0e = C18N.A0e(immutableListA0x);
                                    while (c4ggA0e.hasNext()) {
                                        HT4 ht47 = (HT4) ((InterfaceC50632Obm) c4ggA0e.next());
                                        Object obj13 = (InterfaceC50630Obk) ht47.A0L(-1654893189, C45438Ldw.class, 1595535299);
                                        if (obj13 != null) {
                                            HT4 ht48 = (HT4) obj13;
                                            String strA0t3 = ht48.A0t(-1067834969);
                                            linkedHashMapA07 = C05A.A07(A00(ht48, "epoch_anon_id", 345511352), A00(ht48, "epoch_root_key", -1717998472), C18N.A17("root_key_fingerprint", strA0t3 != null ? Base64.decode(AbstractC44812L6r.A1Z(strA0t3), 0) : null));
                                        } else {
                                            linkedHashMapA07 = null;
                                        }
                                        String strA0t4 = ht47.A0t(-476160879);
                                        if (strA0t4 == null) {
                                            AbstractC44811L6q.A1R("Missing epochId in response inner payload", (Function1) this.A01);
                                            break;
                                        } else {
                                            String strA0t5 = ht47.A0t(654770890);
                                            if (strA0t5 == null) {
                                                AbstractC44811L6q.A1R("Missing fields in response inner payload", (Function1) this.A01);
                                                break;
                                            } else {
                                                Charset charset = AnonymousClass062.A05;
                                                byte[] bArrDecode2 = Base64.decode(AbstractC93744aC.A1Z(strA0t5, charset), 0);
                                                if (ht47.A0t(109317358) != null) {
                                                    String strA0t6 = ht47.A0t(109317358);
                                                    AbstractC44810L6p.A1J(strA0t6);
                                                    bArrDecode = Base64.decode(AbstractC93744aC.A1Z(strA0t6, charset), 0);
                                                } else {
                                                    bArrDecode = null;
                                                }
                                                Object obj14 = (InterfaceC50631Obl) ht47.A0L(-1026128192, C45439Ldx.class, -457523143);
                                                if (obj14 != null) {
                                                    HT4 ht49 = (HT4) obj14;
                                                    String strA0t7 = ht49.A0t(1970870230);
                                                    C03R c03rA17 = C18N.A17("epoch_head", Base64.decode(strA0t7 != null ? AbstractC93744aC.A1Z(strA0t7, charset) : null, 0));
                                                    String strA0t8 = ht49.A0t(92939663);
                                                    linkedHashMapA0w2 = AbstractC165637oT.A0w("self_epoch_signature", Base64.decode(strA0t8 != null ? AbstractC93744aC.A1Z(strA0t8, charset) : null, 0), c03rA17);
                                                } else {
                                                    linkedHashMapA0w2 = null;
                                                }
                                                C03R c03rA00 = A00(ht47, "backup_id", 1355353272);
                                                C03R c03rA172 = C18N.A17("encrypted_epoch_key", bArrDecode);
                                                String strA0t9 = ht47.A0t(345511352);
                                                linkedHashMapA10.put(strA0t4, C05A.A07(c03rA00, c03rA172, C18N.A17("epoch_anon_id", strA0t9 != null ? AbstractC93744aC.A1Z(strA0t9, charset) : null), C18N.A17("epoch_auth_public_key", bArrDecode2), C18N.A17("epoch_data_v2", linkedHashMapA07), A00(ht47, "epoch_id", -476160879), C18N.A17("is_active_epoch", AbstractC22355AkG.A0n(ht47, 1020883717)), A00(ht47, "next_epoch_id", -354311075), A00(ht47, "prev_epoch_id", 126268701), C18N.A17("minos_epoch", linkedHashMapA0w2)));
                                            }
                                        }
                                    }
                                    String strA0t10 = ht45.A0t(1965100867);
                                    if (strA0t10 == null) {
                                        AbstractC44811L6q.A1R("Missing epochStoragePublicKey in response inner payload", (Function1) this.A01);
                                        break;
                                    } else {
                                        Charset charset2 = AnonymousClass062.A05;
                                        byte[] bArrDecode3 = Base64.decode(AbstractC93744aC.A1Z(strA0t10, charset2), 0);
                                        int intValue = ht45.getIntValue(-959486589);
                                        String strA0t11 = ht45.A0t(-476160879);
                                        if (strA0t11 != null) {
                                            String strA0t12 = ht45.A0t(110986266);
                                            if (strA0t12 != null) {
                                                Object obj15 = (InterfaceC50629Obj) ht45.A0L(-1026128192, C45437Ldv.class, -1114075250);
                                                if (obj15 != null) {
                                                    HT4 ht410 = (HT4) obj15;
                                                    String strA0t13 = ht410.A0t(1970870230);
                                                    C03R c03rA173 = C18N.A17("epoch_head", Base64.decode(strA0t13 != null ? AbstractC93744aC.A1Z(strA0t13, charset2) : null, 0));
                                                    String strA0t14 = ht410.A0t(92939663);
                                                    linkedHashMapA0w = AbstractC165637oT.A0w("self_epoch_signature", Base64.decode(strA0t14 != null ? AbstractC93744aC.A1Z(strA0t14, charset2) : null, 0), c03rA173);
                                                } else {
                                                    linkedHashMapA0w = null;
                                                }
                                                C08T c08t = (C08T) this.A02;
                                                C24750yX.A0F(bArrDecode3);
                                                c08t.invoke(strA0t11, linkedHashMapA072, strA0t12, linkedHashMapA10, bArrDecode3, Integer.valueOf(intValue), linkedHashMapA0w);
                                                break;
                                            } else {
                                                AbstractC44811L6q.A1R("Missing lastEpochId in response inner payload", (Function1) this.A01);
                                                break;
                                            }
                                        } else {
                                            AbstractC44811L6q.A1R("Missing epochId in response inner payload (vdInfo)", (Function1) this.A01);
                                            break;
                                        }
                                    }
                                } else {
                                    AbstractC44811L6q.A1R("Missing encryptedSecretValues in response inner payload", (Function1) this.A01);
                                    break;
                                }
                            } else {
                                AbstractC44811L6q.A1R("result graphql data is null", (Function1) this.A01);
                                break;
                            }
                        }
                    }
                }
                AbstractC44811L6q.A1R("result graphql object is null", (Function1) this.A01);
                break;
            case 2:
                Number number2 = (Number) this.A01;
                if (number2 != null) {
                    LEM lem = (LEM) this.A02;
                    int iIntValue2 = number2.intValue();
                    C0M4 c0m4 = lem.A02.A00;
                    C18N.A0W(c0m4).markerPoint(iIntValue2, "bloks_network_request_end");
                    C18N.A0W(c0m4).markerAnnotate(iIntValue2, "bloks_network_request_result", "success");
                }
                if (interfaceC50532OXf != null && (objBAr = interfaceC50532OXf.BAr()) != null) {
                    if (number2 != null) {
                        C273418w.A0C(((LEM) this.A02).A02).markerPoint(number2.intValue(), "bloks_parse_start");
                    }
                    JT1 jt1A01 = AbstractC36921HfV.A01((C58462jc) objBAr, (C104284ub) AbstractC272018e.A05(49419));
                    Object obj16 = this.A00;
                    if (jt1A01 == null) {
                        ((AbstractC62992t9) obj16).setException(AnonymousClass001.A0T("Bloks payload could not be parsed"));
                    } else {
                        ECF.A1Z(obj16, jt1A01);
                    }
                    if (number2 != null) {
                        C273418w.A0C(((LEM) this.A02).A02).markerPoint(number2.intValue(), "bloks_parse_end");
                        break;
                    }
                } else {
                    ((AbstractC62992t9) this.A00).setException(AnonymousClass001.A0T("Bloks payload is null"));
                    break;
                }
                break;
            case 3:
                try {
                    SparkVisionMetadataCallback sparkVisionMetadataCallback = (SparkVisionMetadataCallback) this.A00;
                    SparkVisionMetadataDownloader sparkVisionMetadataDownloader = (SparkVisionMetadataDownloader) this.A02;
                    InterfaceC50697Ocp interfaceC50697Ocp = (InterfaceC50697Ocp) interfaceC50532OXf.BAr();
                    ImmutableList immutableListB0t = (interfaceC50697Ocp == null || (interfaceC50696OcoAYT = interfaceC50697Ocp.AYT()) == null) ? null : interfaceC50696OcoAYT.B0t();
                    C24750yX.A0K(immutableListB0t, "null cannot be cast to non-null type com.google.common.collect.ImmutableList<com.facebook.cameracore.ardelivery.graphql.NativeMLModelBatchedQueryResponse.AimModelBatchedManifest.Models>");
                    sparkVisionMetadataCallback.onSuccess(sparkVisionMetadataDownloader.parseResults(immutableListB0t));
                    break;
                } catch (Exception e) {
                    AbstractC22352AkD.A1V(this.A01, e);
                    return;
                }
                break;
            default:
                M7R m7r = (M7R) this.A00;
                Function function = (Function) this.A01;
                InterfaceC50456OTm interfaceC50456OTm = (InterfaceC50456OTm) this.A02;
                if (interfaceC50532OXf == null || (objBAr2 = interfaceC50532OXf.BAr()) == null) {
                    interfaceC50456OTm.BUl(new OK6("GraphQLResult is null."));
                    break;
                } else {
                    try {
                        Object objApply = function.apply(objBAr2);
                        Preconditions.checkNotNull(objApply);
                        MX4 mx4 = new MX4();
                        mx4.A00 = objApply;
                        mx4.A01 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        m7r.A00 = mx4;
                        ((AbstractC49868O1u) m7r).A00.notifyObservers(m7r.A00);
                        break;
                    } catch (Exception e2) {
                        interfaceC50456OTm.BUl(e2);
                        return;
                    }
                }
                break;
        }
    }
}
