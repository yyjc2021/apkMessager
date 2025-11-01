package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.LEl */
/* loaded from: classes9.dex */
public final class C44962LEl implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f2698$t;
    public final Object A00;

    public C44962LEl(C4LW c4lw, int i) {
        this.f2698$t = i;
        switch (i) {
            case 4:
            case 8:
                this.A00 = c4lw;
                break;
            case 5:
            case 6:
            case 7:
            default:
                this.A00 = c4lw;
                break;
        }
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        N05 n05;
        int iA10;
        String strA0x;
        InterfaceC50687Ocf interfaceC50687Ocf;
        InterfaceC50686Oce interfaceC50686OceBO6;
        EnumC40006IyV enumC40006IyVAp6;
        Object objBAr;
        InterfaceC50782OeC interfaceC50782OeCAaU;
        switch (this.f2698$t) {
            case 0:
                Object obj = interfaceC50532OXf != null ? (InterfaceC50623Obd) interfaceC50532OXf.BAr() : null;
                if (obj != null) {
                    HT4 ht4 = (HT4) obj;
                    Object obj2 = (InterfaceC50622Obc) ht4.A0L(-417802842, C45430Ldo.class, 72650937);
                    Object obj3 = obj2 != null ? (InterfaceC50621Obb) ((HT4) obj2).A0W(C45429Ldn.class, -45503693, 1562308410, -1463745593) : null;
                    Object obj4 = (InterfaceC50622Obc) ht4.A0L(-417802842, C45430Ldo.class, 72650937);
                    Object obj5 = obj4 != null ? (InterfaceC50618ObY) ((HT4) obj4).A0W(C45426Ldk.class, 1970860118, -426344017, -1619429193) : null;
                    if (obj3 != null) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        C4GG c4ggA0h = AbstractC93754aD.A0h((HT4) obj3, C45428Ldm.class, -1191654194, 1707014432);
                        C24750yX.A0C(c4ggA0h);
                        while (c4ggA0h.hasNext()) {
                            Object obj6 = (InterfaceC50620Oba) c4ggA0h.next();
                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                            HT4 ht42 = (HT4) obj6;
                            String strA0t = ht42.A0t(139876762);
                            if (strA0t != null) {
                                linkedHashMapA10.put("contact_id", C18O.A0c(strA0t));
                            }
                            Object obj7 = (InterfaceC50619ObZ) ht42.A0L(153339647, C45427Ldl.class, 1717354587);
                            if (obj7 != null) {
                                LinkedHashMap linkedHashMapA102 = C18N.A10();
                                HT4 ht43 = (HT4) obj7;
                                String strA0t2 = ht43.A0t(3136215);
                                if (strA0t2 != null) {
                                    linkedHashMapA102.put("minos_mailbox_public_keys_fbid", C18O.A0c(strA0t2));
                                }
                                linkedHashMapA102.put("minos_epoch_head_creation_time", ECH.A0q(ht43, 1179069447));
                                String strA0t3 = ht43.A0t(1628037815);
                                if (strA0t3 != null) {
                                    linkedHashMapA102.put("minos_epoch_head", strA0t3);
                                }
                                String strA0t4 = ht43.A0t(986914713);
                                if (strA0t4 != null) {
                                    linkedHashMapA102.put("minos_epoch_anon_id", strA0t4);
                                }
                                String strA0t5 = ht43.A0t(-1458247327);
                                if (strA0t5 != null) {
                                    linkedHashMapA102.put("minos_mailbox_encryption_pubkey", strA0t5);
                                }
                                String strA0t6 = ht43.A0t(-976953570);
                                if (strA0t6 != null) {
                                    linkedHashMapA102.put("minos_mailbox_signing_pubkey", strA0t6);
                                }
                                String strA0t7 = ht43.A0t(-648793901);
                                if (strA0t7 != null) {
                                    linkedHashMapA102.put("minos_mailbox_auth_pubkey", strA0t7);
                                }
                                String strA0t8 = ht43.A0t(1250954982);
                                if (strA0t8 != null) {
                                    linkedHashMapA102.put("minos_epoch_signature_self", strA0t8);
                                }
                                String strA0t9 = ht43.A0t(154706499);
                                if (strA0t9 != null) {
                                    linkedHashMapA102.put("minos_previous_epoch_head", strA0t9);
                                }
                                linkedHashMapA10.put("mailbox_public_keys", linkedHashMapA102);
                            } else {
                                linkedHashMapA10.put("mailbox_public_keys", null);
                            }
                            arrayListA0t.add(linkedHashMapA10);
                        }
                        N05 n052 = (N05) this.A00;
                        MaH maH = n052.A00;
                        QuickPerformanceLogger quickPerformanceLogger = n052.A03;
                        quickPerformanceLogger.markerPoint(1021655097, "graphql_request_success");
                        arrayListA0t.size();
                        C46263LvF c46263LvF = new C46263LvF(n052.A02);
                        LinkedHashMap linkedHashMapA103 = C18N.A10();
                        Iterator it = arrayListA0t.iterator();
                        while (it.hasNext()) {
                            Map map = (Map) it.next();
                            Object obj8 = map.get("contact_id");
                            if (!(obj8 instanceof Number)) {
                                obj8 = null;
                            }
                            Object obj9 = map.get("mailbox_public_keys");
                            Object obj10 = obj9 instanceof Map ? obj9 : null;
                            if (obj8 == null) {
                                quickPerformanceLogger.markerPoint(1021655097, "invalid_contact_result");
                            } else {
                                linkedHashMapA103.put(obj8, obj10);
                            }
                        }
                        quickPerformanceLogger.markerPoint(1021655097, "persist_keys_start");
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c46263LvF);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C30265EFs(11, (Object) linkedHashMapA103, (Object) mailboxFutureImplA04, (Object) c46263LvF, (Object) 0), false);
                        mailboxFutureImplA04.addResultCallback(new C49639Nrz(0, quickPerformanceLogger, n052.A01, maH));
                        break;
                    } else if (obj5 == null) {
                        n05 = (N05) this.A00;
                        iA10 = -1;
                        strA0x = "Invalid Server response";
                    } else {
                        HT4 ht44 = (HT4) obj5;
                        String strA10 = ECH.A10(null, ht44.A0h(MIY.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3059181));
                        String strA0p = ht44.A0p();
                        n05 = (N05) this.A00;
                        if (strA10 == null) {
                            iA10 = -1;
                            strA0x = "Invalid error code";
                        } else {
                            iA10 = AbstractC93734aB.A10();
                            strA0x = AbstractC10760Rg.A0x("Error code: ", strA10, ", Error Message: ", strA0p);
                        }
                    }
                } else {
                    n05 = (N05) this.A00;
                    iA10 = -1;
                    strA0x = "Malformed response";
                }
                n05.A00(strA0x, iA10);
                break;
            case 1:
                AbstractC22352AkD.A1V(this.A00, interfaceC50532OXf);
                break;
            case 2:
                InterfaceC50672OcQ interfaceC50672OcQ = (InterfaceC50672OcQ) interfaceC50532OXf.BAr();
                if (interfaceC50672OcQ != null && (interfaceC50782OeCAaU = interfaceC50672OcQ.AaU()) != null) {
                    ((C47663Mm9) this.A00).A00.A00.A00.A07.A05.A05 = new C194979Hm(interfaceC50782OeCAaU.BZu(), interfaceC50782OeCAaU.B4s(), 0);
                    break;
                }
                break;
            case 3:
                if (interfaceC50532OXf != null && (interfaceC50687Ocf = (InterfaceC50687Ocf) interfaceC50532OXf.BAr()) != null && (interfaceC50686OceBO6 = interfaceC50687Ocf.BO6()) != null && (enumC40006IyVAp6 = interfaceC50686OceBO6.Ap6()) != null) {
                    ((OW5) this.A00).CXf(enumC40006IyVAp6);
                    break;
                } else {
                    ((OW5) this.A00).onFailure(AnonymousClass001.A0P("Failed to receive user consent state from graphql"));
                    break;
                }
                break;
            case 4:
            default:
                ((C4LW) this.A00).onSuccess(interfaceC50532OXf);
                break;
            case 5:
                C0VE c0ve = (C0VE) this.A00;
                if (interfaceC50532OXf != null && (objBAr = interfaceC50532OXf.BAr()) != null) {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x((HT4) ((InterfaceC10930Sd) objBAr), C45925LmX.class, -438320051, -1871194588);
                    if (!immutableListA0x.isEmpty()) {
                        HashSet hashSet = new HashSet(immutableListA0x.size());
                        Iterator<E> it2 = immutableListA0x.iterator();
                        while (it2.hasNext()) {
                            try {
                                String strA1J = AbstractC36435HSq.A1J((InterfaceC20170pN) AbstractC165607oQ.A0H((HT4) ((InterfaceC11100Sw) it2.next()), C45930Lmc.class, 1248534075, 1084040127));
                                if (strA1J != null) {
                                    hashSet.add(C0U3.A00(strA1J));
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                        if (!hashSet.isEmpty()) {
                            c0ve.onSuccess(hashSet);
                            break;
                        } else {
                            c0ve.onFailure(new C0TJ("The server responded with a non-zero length list containing no parseable keysIDs"));
                            break;
                        }
                    } else {
                        c0ve.onFailure(new C0UM("GraphQL result contained no keys"));
                        break;
                    }
                } else {
                    c0ve.onFailure(new C0UM("GraphQL result or result.getResult cannot be null"));
                    break;
                }
                break;
            case 6:
                C4LW c4lw = (C4LW) this.A00;
                C24750yX.A0K(interfaceC50532OXf, "null cannot be cast to non-null type com.facebook.graphql.executor.GraphQLResult<@[FlexibleNullability] com.facebook.dogfoodingassistant.graphql.FBDogfoodingAssistantQuickExperimentCheckQueryResponse?>");
                c4lw.onSuccess(interfaceC50532OXf);
                break;
            case 7:
                C45I c45i = (C45I) this.A00;
                C24750yX.A0K(interfaceC50532OXf, "null cannot be cast to non-null type com.facebook.graphql.executor.GraphQLResult<@[FlexibleNullability] com.facebook.facecast.display.protocol.FetchVideoBroadcastLiveQueryResponse?>");
                c45i.onSuccess(interfaceC50532OXf);
                break;
        }
    }

    public C44962LEl(Object obj, int i) {
        this.f2698$t = i;
        this.A00 = obj;
    }
}
