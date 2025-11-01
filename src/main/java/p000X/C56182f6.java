package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2f6 */
/* loaded from: classes2.dex */
public final class C56182f6 {
    public final C1PO A00;
    public final C56172f5 A01;
    public final InterfaceC90244Iz A02;
    public final InterfaceC12750aj A03;
    public final boolean A04;

    public C56182f6(C1PO c1po, C56172f5 c56172f5, InterfaceC90244Iz interfaceC90244Iz, InterfaceC12750aj interfaceC12750aj, boolean z) {
        this.A01 = c56172f5;
        this.A03 = interfaceC12750aj;
        this.A02 = interfaceC90244Iz;
        this.A00 = c1po;
        this.A04 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x020f A[EDGE_INSN: B:115:0x020f->B:110:0x020f BREAK  A[LOOP:1: B:84:0x0087->B:109:0x020c]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(InterfaceC56195Rxv interfaceC56195Rxv, InterfaceC55812eU interfaceC55812eU, List list, double d, boolean z) {
        String strAn0;
        C24750yX.A0I(interfaceC56195Rxv, interfaceC55812eU);
        C56172f5 c56172f5 = this.A01;
        C54647RGq c54647RGq = (C54647RGq) interfaceC56195Rxv;
        boolean z2 = c54647RGq.A0O;
        interfaceC55812eU.BEv();
        C56332fO c56332fO = new C56332fO(C1NF.A00((C1NF) c56172f5.A00, z2 ? C1OD.A03 : C1OD.A02, "central_nav_from_gesture"), 22);
        if (C0JZ.A00(c56332fO)) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            ArrayList arrayListA0t5 = AnonymousClass001.A0t();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC55812eU interfaceC55812eU2 = (InterfaceC55812eU) it.next();
                    arrayListA0t.add(interfaceC55812eU2.BEv());
                    String strBEu = interfaceC55812eU2.BEu();
                    String str = "";
                    if (strBEu == null) {
                        strBEu = "";
                    }
                    arrayListA0t2.add(strBEu);
                    arrayListA0t3.add(interfaceC55812eU2.Ajg());
                    String strAjf = interfaceC55812eU2.Ajf();
                    if (strAjf == null) {
                        strAjf = "";
                    }
                    arrayListA0t4.add(strAjf);
                    String strAjh = interfaceC55812eU2.Ajh();
                    if (strAjh != null) {
                        str = strAjh;
                    }
                    arrayListA0t5.add(str);
                }
                int iA05 = AnonymousClass001.A05(list);
                if (iA05 >= 0) {
                    while (true) {
                        int i = iA05 - 1;
                        if (((InterfaceC55812eU) list.get(iA05)).An0() == null) {
                            if (i < 0) {
                                break;
                            } else {
                                iA05 = i;
                            }
                        } else {
                            strAn0 = ((InterfaceC55812eU) list.get(iA05)).An0();
                            break;
                        }
                    }
                    strAn0 = null;
                } else {
                    strAn0 = null;
                }
            }
            C1PO c1po = this.A00;
            String strA00 = c1po != null ? c1po.A00(C0RG.A01) : null;
            c56332fO.A0D("before_tracking_nodes", NJ6.A01(c54647RGq.A0M));
            c56332fO.A0D("before_tracking_models", NJ6.A00(c54647RGq.A0L));
            c56332fO.A0D("before_class_names", interfaceC56195Rxv.BLq());
            c56332fO.A0C("before_module", interfaceC55812eU.BEv());
            c56332fO.A0D("after_tracking_nodes", AnonymousClass001.A0t());
            c56332fO.A0D("after_tracking_models", AnonymousClass001.A0t());
            c56332fO.A0D("after_class_names", AnonymousClass001.A0t());
            c56332fO.A0C("after_module", interfaceC55812eU.Ajg());
            c56332fO.A0A("gesture_is_ad", Boolean.valueOf(c54647RGq.A0O));
            c56332fO.A0C("gesture_session_id", c54647RGq.A0H);
            c56332fO.A0D("nav_event_source_modules", arrayListA0t);
            c56332fO.A0D("nav_event_dest_modules", arrayListA0t3);
            c56332fO.A0D("nav_event_dest_uris", arrayListA0t5);
            c56332fO.A0C("before_module_class", interfaceC55812eU.BEu());
            c56332fO.A0C("after_module_class", interfaceC55812eU.Ajf());
            c56332fO.A0C("after_module_uri", interfaceC55812eU.Ajh());
            c56332fO.A00.A5g("gesture_nav_check_delay_time", Double.valueOf(d));
            c56332fO.A08(c54647RGq.A0A, AbstractC50862Ofx.A00(236));
            c56332fO.A0A("gesture_generate_link_click", Boolean.valueOf(z));
            c56332fO.A0B(AbstractC50862Ofx.A00(235), Long.valueOf(c54647RGq.A04));
            c56332fO.A08(c54647RGq.A09, "previous_gesture_type");
            c56332fO.A0B(AbstractC50862Ofx.A00(276), Long.valueOf(c54647RGq.A05));
            c56332fO.A0D("nav_event_source_module_classes", arrayListA0t2);
            c56332fO.A0D("nav_event_dest_module_classes", arrayListA0t4);
            c56332fO.A0C("nav_event_event_trace_id", strAn0);
            c56332fO.A00.A5g(AbstractC50862Ofx.A00(233), Double.valueOf(c54647RGq.A00));
            c56332fO.A00.A5g(AbstractC50862Ofx.A00(234), Double.valueOf(c54647RGq.A01));
            InterfaceC90244Iz interfaceC90244Iz = this.A02;
            if (interfaceC90244Iz != null) {
                c56332fO.A0C("correlation_id", interfaceC90244Iz.Agm());
            }
            if (strA00 != null) {
                c56332fO.A0C("trigger_id", strA00);
            }
            QIW qiw = c54647RGq.A07;
            if (qiw != null) {
                c56332fO.A0B("content_id", Long.valueOf(qiw.A00));
            }
            String str2 = c54647RGq.A0E;
            if (str2 != null) {
                c56332fO.A0C("before_click_handler", str2);
            }
            if (!this.A04) {
                c56332fO.A0C("nav_chain", (String) this.A03.get());
            }
            c56332fO.A0C("cobra_ui_tag", (String) AbstractC12100Xa.A0V(c54647RGq.A0J));
            c56332fO.A0C("cobra_config_id", (String) AbstractC12100Xa.A0V(c54647RGq.A0I));
            c56332fO.Beo();
            if (strA00 != null) {
                c1po.A01(C39G.LINK_CLICK_2M_CONSISTENCY, strA00);
            }
        }
    }
}
