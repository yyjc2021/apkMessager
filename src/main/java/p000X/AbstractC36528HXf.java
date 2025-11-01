package p000X;

import com.facebook.common.dextricks.DexStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* renamed from: X.HXf */
/* loaded from: classes8.dex */
public abstract class AbstractC36528HXf {
    public static C36532HXk A00(C36529HXg c36529HXg, InterfaceC44583Kz3 interfaceC44583Kz3) {
        HashMap mapA0w;
        String strDDh;
        String strDDh2;
        String strDDh3;
        C36532HXk c36532HXk = new C36532HXk();
        Integer numCgt = interfaceC44583Kz3.Cgt();
        Integer num = C0RG.A0C;
        if (numCgt != num) {
            interfaceC44583Kz3.DB9();
            return null;
        }
        while (true) {
            Integer numBlV = interfaceC44583Kz3.BlV();
            Integer num2 = C0RG.A0N;
            if (numBlV == num2) {
                return c36532HXk;
            }
            String strCgs = interfaceC44583Kz3.Cgs();
            boolean z = AbstractC36527HXe.A00(strCgs) >= 32;
            interfaceC44583Kz3.BlV();
            if (!z) {
                if ("payload".equals(strCgs)) {
                    c36532HXk.A01 = A01(interfaceC44583Kz3);
                } else if ("layout".equals(strCgs)) {
                    JP0 jp0 = new JP0();
                    if (interfaceC44583Kz3.Cgt() != num) {
                        interfaceC44583Kz3.DB9();
                        jp0 = null;
                    } else {
                        while (interfaceC44583Kz3.BlV() != num2) {
                            String strCgs2 = interfaceC44583Kz3.Cgs();
                            boolean z2 = AbstractC36527HXe.A00(strCgs2) >= 32;
                            interfaceC44583Kz3.BlV();
                            if (!z2 && "bloks_payload".equals(strCgs2)) {
                                C36529HXg c36529HXg2 = new C36529HXg(c36529HXg);
                                C40830JUh c40830JUh = new C40830JUh();
                                if (interfaceC44583Kz3.Cgt() != num) {
                                    interfaceC44583Kz3.DB9();
                                    c40830JUh = null;
                                } else {
                                    while (interfaceC44583Kz3.BlV() != num2) {
                                        String strCgs3 = interfaceC44583Kz3.Cgs();
                                        boolean z3 = AbstractC36527HXe.A00(strCgs3) >= 32;
                                        interfaceC44583Kz3.BlV();
                                        if (!z3) {
                                            if ("action".equals(strCgs3)) {
                                                InterfaceC44636Kzv interfaceC44636KzvCgu = interfaceC44583Kz3.Cgu();
                                                C36529HXg c36529HXg3 = new C36529HXg(c36529HXg2);
                                                AbstractC11850Vz.A06(c36529HXg3.A03, new String[]{"action"});
                                                c40830JUh.A04 = AbstractC36950Hg0.A00(new C36536HXp(c36529HXg3, new HXn(null, new ArrayList())), interfaceC44636KzvCgu);
                                            } else if ("tree".equals(strCgs3)) {
                                                C36529HXg c36529HXg4 = new C36529HXg(c36529HXg2);
                                                AbstractC11850Vz.A06(c36529HXg4.A03, new String[]{"tree"});
                                                c40830JUh.A00 = (HTZ) AbstractC36535HXo.A01(c36529HXg4, interfaceC44583Kz3);
                                            } else {
                                                ArrayList arrayListA0t = null;
                                                ArrayList arrayList = null;
                                                ArrayList arrayList2 = null;
                                                ArrayList arrayList3 = null;
                                                ArrayList arrayListA0t2 = null;
                                                ArrayList arrayList4 = null;
                                                ArrayList arrayListA0t3 = null;
                                                ArrayList arrayListA0t4 = null;
                                                ArrayList arrayListA0t5 = null;
                                                ArrayList arrayList5 = null;
                                                C40749JQt c40749JQt = null;
                                                JP1 jp1 = null;
                                                ArrayList arrayList6 = null;
                                                ArrayList arrayListA0t6 = null;
                                                if ("data".equals(strCgs3)) {
                                                    if (interfaceC44583Kz3.Cgt() == C0RG.A00) {
                                                        arrayList = new ArrayList();
                                                        while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                                            C36526HXd c36526HXd = new C36526HXd();
                                                            if (interfaceC44583Kz3.Cgt() != num) {
                                                                interfaceC44583Kz3.DB9();
                                                            } else {
                                                                while (interfaceC44583Kz3.BlV() != num2) {
                                                                    String strCgs4 = interfaceC44583Kz3.Cgs();
                                                                    boolean z4 = AbstractC36527HXe.A00(strCgs4) >= 32;
                                                                    interfaceC44583Kz3.BlV();
                                                                    if (!z4) {
                                                                        if ("id".equals(strCgs4)) {
                                                                            c36526HXd.A01 = interfaceC44583Kz3.Cgu().BZc() ? null : interfaceC44583Kz3.Cgu().DDh();
                                                                        } else if ("type".equals(strCgs4)) {
                                                                            c36526HXd.A02 = interfaceC44583Kz3.Cgu().BZc() ? null : interfaceC44583Kz3.Cgu().DDh();
                                                                        } else if ("data".equals(strCgs4)) {
                                                                            c36526HXd.A03 = HXj.A01(interfaceC44583Kz3);
                                                                        } else if ("scoped".equals(strCgs4)) {
                                                                            c36526HXd.A00 = Boolean.valueOf(interfaceC44583Kz3.Cgu().AC8());
                                                                        }
                                                                    }
                                                                    interfaceC44583Kz3.DB9();
                                                                }
                                                                arrayList.add(c36526HXd);
                                                            }
                                                        }
                                                    }
                                                    c40830JUh.A06 = arrayList;
                                                } else if ("embedded_payloads".equals(strCgs3)) {
                                                    if (interfaceC44583Kz3.Cgt() == C0RG.A00) {
                                                        arrayList2 = new ArrayList();
                                                        while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                                            C40748JQs c40748JQsA00 = AbstractC36700Hbn.A00(c36529HXg2, interfaceC44583Kz3, "embedded_payloads");
                                                            if (c40748JQsA00 != null) {
                                                                arrayList2.add(c40748JQsA00);
                                                            }
                                                        }
                                                    }
                                                    c40830JUh.A07 = arrayList2;
                                                } else if ("referenced".equals(strCgs3)) {
                                                    if (interfaceC44583Kz3.Cgt() == C0RG.A00) {
                                                        arrayList3 = new ArrayList();
                                                        while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                                            if (!interfaceC44583Kz3.Cgu().BZc() && (strDDh3 = interfaceC44583Kz3.Cgu().DDh()) != null) {
                                                                arrayList3.add(strDDh3);
                                                            }
                                                        }
                                                    }
                                                    c40830JUh.A0F = arrayList3;
                                                } else if ("referenced_external".equals(strCgs3)) {
                                                    if (interfaceC44583Kz3.Cgt() == C0RG.A00) {
                                                        arrayListA0t2 = AnonymousClass001.A0t();
                                                        while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                                            InterfaceC44636Kzv.A00(interfaceC44583Kz3, arrayListA0t2);
                                                        }
                                                    }
                                                    c40830JUh.A0B = arrayListA0t2;
                                                } else if ("referenced_embedded_payloads".equals(strCgs3)) {
                                                    if (interfaceC44583Kz3.Cgt() == C0RG.A00) {
                                                        arrayList4 = new ArrayList();
                                                        while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                                            if (!interfaceC44583Kz3.Cgu().BZc() && (strDDh2 = interfaceC44583Kz3.Cgu().DDh()) != null) {
                                                                arrayList4.add(strDDh2);
                                                            }
                                                        }
                                                    }
                                                    c40830JUh.A0A = arrayList4;
                                                } else if ("referenced_templates".equals(strCgs3)) {
                                                    if (interfaceC44583Kz3.Cgt() == C0RG.A00) {
                                                        arrayListA0t3 = AnonymousClass001.A0t();
                                                        while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                                            InterfaceC44636Kzv.A00(interfaceC44583Kz3, arrayListA0t3);
                                                        }
                                                    }
                                                    c40830JUh.A0D = arrayListA0t3;
                                                } else if ("referenced_ft_entries".equals(strCgs3)) {
                                                    if (interfaceC44583Kz3.Cgt() == C0RG.A00) {
                                                        arrayListA0t4 = AnonymousClass001.A0t();
                                                        while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                                            InterfaceC44636Kzv.A00(interfaceC44583Kz3, arrayListA0t4);
                                                        }
                                                    }
                                                    c40830JUh.A0C = arrayListA0t4;
                                                } else if ("referenced_values".equals(strCgs3)) {
                                                    if (interfaceC44583Kz3.Cgt() == C0RG.A00) {
                                                        arrayListA0t5 = AnonymousClass001.A0t();
                                                        while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                                            InterfaceC44636Kzv.A00(interfaceC44583Kz3, arrayListA0t5);
                                                        }
                                                    }
                                                    c40830JUh.A0E = arrayListA0t5;
                                                } else if ("props".equals(strCgs3)) {
                                                    if (interfaceC44583Kz3.Cgt() == C0RG.A00) {
                                                        arrayList5 = new ArrayList();
                                                        while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                                            C40747JQr c40747JQr = new C40747JQr();
                                                            if (interfaceC44583Kz3.Cgt() != num) {
                                                                interfaceC44583Kz3.DB9();
                                                            } else {
                                                                while (interfaceC44583Kz3.BlV() != num2) {
                                                                    String strCgs5 = interfaceC44583Kz3.Cgs();
                                                                    boolean z5 = AbstractC36527HXe.A00(strCgs5) >= 32;
                                                                    interfaceC44583Kz3.BlV();
                                                                    if (!z5) {
                                                                        if ("id".equals(strCgs5)) {
                                                                            c40747JQr.A00 = interfaceC44583Kz3.Cgu().BZc() ? null : interfaceC44583Kz3.Cgu().DDh();
                                                                        } else if ("name".equals(strCgs5)) {
                                                                            c40747JQr.A01 = interfaceC44583Kz3.Cgu().BZc() ? null : interfaceC44583Kz3.Cgu().DDh();
                                                                        }
                                                                    }
                                                                    interfaceC44583Kz3.DB9();
                                                                }
                                                                arrayList5.add(c40747JQr);
                                                            }
                                                        }
                                                    }
                                                    c40830JUh.A09 = arrayList5;
                                                } else if ("error_attribution".equals(strCgs3)) {
                                                    C40749JQt c40749JQt2 = new C40749JQt();
                                                    if (interfaceC44583Kz3.Cgt() != num) {
                                                        interfaceC44583Kz3.DB9();
                                                    } else {
                                                        while (interfaceC44583Kz3.BlV() != num2) {
                                                            String strCgs6 = interfaceC44583Kz3.Cgs();
                                                            boolean z6 = AbstractC36527HXe.A00(strCgs6) >= 32;
                                                            interfaceC44583Kz3.BlV();
                                                            if (!z6) {
                                                                if ("logging_id".equals(strCgs6)) {
                                                                    c40749JQt2.A00 = interfaceC44583Kz3.Cgu().BZc() ? null : interfaceC44583Kz3.Cgu().DDh();
                                                                } else if ("source_map_id".equals(strCgs6)) {
                                                                    c40749JQt2.A01 = interfaceC44583Kz3.Cgu().BZc() ? null : interfaceC44583Kz3.Cgu().DDh();
                                                                }
                                                            }
                                                            interfaceC44583Kz3.DB9();
                                                        }
                                                        c40749JQt = c40749JQt2;
                                                    }
                                                    c40830JUh.A01 = c40749JQt;
                                                } else if ("step_debugger_metadata".equals(strCgs3)) {
                                                    JP1 jp12 = new JP1();
                                                    if (interfaceC44583Kz3.Cgt() != num) {
                                                        interfaceC44583Kz3.DB9();
                                                    } else {
                                                        while (interfaceC44583Kz3.BlV() != num2) {
                                                            String strCgs7 = interfaceC44583Kz3.Cgs();
                                                            boolean zA1U = C18O.A1U(AbstractC36527HXe.A00(strCgs7), 32);
                                                            interfaceC44583Kz3.BlV();
                                                            if (!zA1U && "breakpoints".equals(strCgs7)) {
                                                                jp12.A00 = HXj.A01(interfaceC44583Kz3);
                                                            }
                                                            interfaceC44583Kz3.DB9();
                                                        }
                                                        jp1 = jp12;
                                                    }
                                                    c40830JUh.A03 = jp1;
                                                } else if ("component_queries".equals(strCgs3)) {
                                                    Integer numCgt2 = interfaceC44583Kz3.Cgt();
                                                    Integer num3 = C0RG.A00;
                                                    if (numCgt2 == num3) {
                                                        arrayList6 = new ArrayList();
                                                        while (true) {
                                                            Integer numBlV2 = interfaceC44583Kz3.BlV();
                                                            Integer num4 = C0RG.A01;
                                                            if (numBlV2 == num4) {
                                                                break;
                                                            }
                                                            C36998Hgn c36998Hgn = new C36998Hgn();
                                                            if (interfaceC44583Kz3.Cgt() != num) {
                                                                interfaceC44583Kz3.DB9();
                                                            } else {
                                                                while (interfaceC44583Kz3.BlV() != num2) {
                                                                    String strCgs8 = interfaceC44583Kz3.Cgs();
                                                                    boolean z7 = AbstractC36527HXe.A00(strCgs8) >= 32;
                                                                    interfaceC44583Kz3.BlV();
                                                                    if (!z7) {
                                                                        HashMap map = null;
                                                                        HashSet hashSetA0x = null;
                                                                        if ("id".equals(strCgs8)) {
                                                                            c36998Hgn.A06 = interfaceC44583Kz3.Cgu().BZc() ? null : interfaceC44583Kz3.Cgu().DDh();
                                                                        } else if ("app_id_expr".equals(strCgs8)) {
                                                                            c36998Hgn.A00 = AbstractC36950Hg0.A00(null, interfaceC44583Kz3.Cgu());
                                                                        } else if ("params".equals(strCgs8)) {
                                                                            c36998Hgn.A03 = AbstractC36950Hg0.A00(null, interfaceC44583Kz3.Cgu());
                                                                        } else if ("client_params".equals(strCgs8)) {
                                                                            c36998Hgn.A02 = AbstractC36950Hg0.A00(null, interfaceC44583Kz3.Cgu());
                                                                        } else if (DexStore.DEPS_FILENAME.equals(strCgs8)) {
                                                                            if (interfaceC44583Kz3.Cgt() == num3) {
                                                                                hashSetA0x = AnonymousClass001.A0x();
                                                                                while (interfaceC44583Kz3.BlV() != num4) {
                                                                                    InterfaceC44636Kzv.A00(interfaceC44583Kz3, hashSetA0x);
                                                                                }
                                                                            }
                                                                            c36998Hgn.A08 = hashSetA0x;
                                                                        } else if ("targets".equals(strCgs8)) {
                                                                            if (interfaceC44583Kz3.Cgt() == num) {
                                                                                HashMap map2 = new HashMap();
                                                                                while (interfaceC44583Kz3.BlV() != num2) {
                                                                                    String strCgs9 = interfaceC44583Kz3.Cgs();
                                                                                    interfaceC44583Kz3.BlV();
                                                                                    if (interfaceC44583Kz3.Cgt() == C0RG.A1O) {
                                                                                        map2.put(strCgs9, null);
                                                                                    } else if (!interfaceC44583Kz3.Cgu().BZc() && (strDDh = interfaceC44583Kz3.Cgu().DDh()) != null) {
                                                                                        map2.put(strCgs9, strDDh);
                                                                                    }
                                                                                }
                                                                                map = map2;
                                                                            }
                                                                            c36998Hgn.A07 = map;
                                                                        } else if ("cache_ttl_expr".equals(strCgs8)) {
                                                                            c36998Hgn.A01 = AbstractC36950Hg0.A00(null, interfaceC44583Kz3.Cgu());
                                                                        } else if ("disk_cache_enabled".equals(strCgs8)) {
                                                                            c36998Hgn.A04 = Boolean.valueOf(interfaceC44583Kz3.Cgu().AC8());
                                                                        } else if ("is_scoped".equals(strCgs8)) {
                                                                            c36998Hgn.A05 = Boolean.valueOf(interfaceC44583Kz3.Cgu().AC8());
                                                                        }
                                                                    }
                                                                    interfaceC44583Kz3.DB9();
                                                                }
                                                                arrayList6.add(c36998Hgn);
                                                            }
                                                        }
                                                    }
                                                    c40830JUh.A05 = arrayList6;
                                                } else if ("hoisted_async_components".equals(strCgs3)) {
                                                    if (interfaceC44583Kz3.Cgt() == C0RG.A00) {
                                                        arrayListA0t6 = AnonymousClass001.A0t();
                                                        while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                                            C40750JQu c40750JQu = new C40750JQu();
                                                            if (interfaceC44583Kz3.Cgt() != num) {
                                                                interfaceC44583Kz3.DB9();
                                                            } else {
                                                                while (interfaceC44583Kz3.BlV() != num2) {
                                                                    String strCgs10 = interfaceC44583Kz3.Cgs();
                                                                    boolean zA1U2 = C18O.A1U(AbstractC36527HXe.A00(strCgs10), 32);
                                                                    interfaceC44583Kz3.BlV();
                                                                    if (!zA1U2) {
                                                                        if ("id".equals(strCgs10)) {
                                                                            c40750JQu.A01 = A01(interfaceC44583Kz3);
                                                                        } else if ("payload".equals(strCgs10)) {
                                                                            c40750JQu.A00 = C36935Hfl.A00(interfaceC44583Kz3);
                                                                        }
                                                                    }
                                                                    interfaceC44583Kz3.DB9();
                                                                }
                                                                arrayListA0t6.add(c40750JQu);
                                                            }
                                                        }
                                                    }
                                                    c40830JUh.A08 = arrayListA0t6;
                                                } else if ("ft".equals(strCgs3)) {
                                                    HYE hye = null;
                                                    if (interfaceC44583Kz3.Cgt() == num) {
                                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                        while (interfaceC44583Kz3.BlV() != num2) {
                                                            String strCgs11 = interfaceC44583Kz3.Cgs();
                                                            interfaceC44583Kz3.BlV();
                                                            Object objA00 = HXj.A00(interfaceC44583Kz3);
                                                            if (objA00 == null) {
                                                                C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.String");
                                                                throw C0RU.createAndThrow();
                                                            }
                                                            C36529HXg c36529HXg5 = new C36529HXg(c36529HXg2);
                                                            AbstractC11850Vz.A06(c36529HXg5.A03, new String[]{"ft", strCgs11});
                                                            linkedHashMap.put(strCgs11, new HY9(new C36536HXp(c36529HXg5, new HXn(null, new ArrayList())), (String) objA00, null, -1));
                                                        }
                                                        hye = new HYE(linkedHashMap);
                                                    }
                                                    c40830JUh.A02 = hye;
                                                } else if ("templates".equals(strCgs3)) {
                                                    if (interfaceC44583Kz3.Cgt() == num) {
                                                        mapA0w = AnonymousClass001.A0w();
                                                        while (interfaceC44583Kz3.BlV() != num2) {
                                                            String strCgs12 = interfaceC44583Kz3.Cgs();
                                                            interfaceC44583Kz3.BlV();
                                                            C36529HXg c36529HXg6 = new C36529HXg(c36529HXg2);
                                                            AbstractC11850Vz.A06(c36529HXg6.A03, new String[]{"templates", strCgs12});
                                                            mapA0w.put(strCgs12, AbstractC36535HXo.A01(c36529HXg6, interfaceC44583Kz3));
                                                        }
                                                    } else {
                                                        mapA0w = null;
                                                    }
                                                    c40830JUh.A0H = mapA0w;
                                                } else if ("values".equals(strCgs3)) {
                                                    if (interfaceC44583Kz3.Cgt() == C0RG.A00) {
                                                        arrayListA0t = AnonymousClass001.A0t();
                                                        while (interfaceC44583Kz3.BlV() != C0RG.A01) {
                                                            JSJ jsj = new JSJ();
                                                            if (interfaceC44583Kz3.Cgt() != num) {
                                                                interfaceC44583Kz3.DB9();
                                                            } else {
                                                                while (interfaceC44583Kz3.BlV() != num2) {
                                                                    String strCgs13 = interfaceC44583Kz3.Cgs();
                                                                    boolean zA1U3 = C18O.A1U(AbstractC36527HXe.A00(strCgs13), 32);
                                                                    interfaceC44583Kz3.BlV();
                                                                    if (!zA1U3) {
                                                                        if ("id".equals(strCgs13)) {
                                                                            jsj.A02 = A01(interfaceC44583Kz3);
                                                                        } else if ("depth".equals(strCgs13)) {
                                                                            jsj.A01 = Integer.valueOf(interfaceC44583Kz3.Cgu().BUN());
                                                                        } else if ("expression".equals(strCgs13)) {
                                                                            jsj.A00 = new HY9(null, interfaceC44583Kz3.Cgu().DDh(), null, -1);
                                                                        }
                                                                    }
                                                                    interfaceC44583Kz3.DB9();
                                                                }
                                                                arrayListA0t.add(jsj);
                                                            }
                                                        }
                                                    }
                                                    c40830JUh.A0G = arrayListA0t;
                                                }
                                            }
                                        }
                                        interfaceC44583Kz3.DB9();
                                    }
                                }
                                C40749JQt c40749JQt3 = c40830JUh.A01;
                                if (c40749JQt3 != null) {
                                    String str = c40749JQt3.A01;
                                    if (str != null) {
                                        c36529HXg2.A01 = str;
                                    }
                                    String str2 = c40749JQt3.A00;
                                    if (str2 != null) {
                                        c36529HXg2.A00 = str2;
                                    }
                                }
                                jp0.A00 = c40830JUh;
                            }
                            interfaceC44583Kz3.DB9();
                        }
                    }
                    c36532HXk.A00 = jp0;
                } else {
                    continue;
                }
            }
            interfaceC44583Kz3.DB9();
        }
    }

    public static String A01(InterfaceC44583Kz3 interfaceC44583Kz3) {
        if (interfaceC44583Kz3.Cgu().BZc()) {
            return null;
        }
        return interfaceC44583Kz3.Cgu().DDh();
    }
}
