package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.proxygen.TraceFieldType;
import com.meta.analytics.dsp.correlation.p126fb.impl.FbDspCorrelationManagerImpl;

/* renamed from: X.1PO */
/* loaded from: classes2.dex */
public final class C1PO {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C1PU A05;

    public C1PO() {
        C273418w c273418wA00 = C273518x.A00(66006);
        this.A00 = c273418wA00;
        this.A04 = C273518x.A00(65814);
        this.A05 = new C1PU(AbstractC16250gj.A1H((C4Jn) c273418wA00.A00.get(), (C4Jn) this.A04.A00.get()));
        this.A01 = C273518x.A00(65750);
        this.A02 = C273518x.A00(66151);
        this.A03 = C273518x.A00(16518);
    }

    public String A00(Integer num) {
        int i;
        C24750yX.A0G(num, 0);
        C24750yX.A0G((C0Js) C273418w.A0D(this.A01), 1);
        float fNow = r1.now() / 1000.0f;
        switch (num.intValue()) {
            case 0:
                i = 1;
                break;
            case 1:
                i = 2;
                break;
            case 2:
                i = 3;
                break;
            case 3:
                i = 4;
                break;
            default:
                i = 5;
                break;
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d_%.3f", Integer.valueOf(i), Float.valueOf(fNow));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }

    public void A01(C39G c39g, String str) {
        boolean zA1V;
        boolean zA1V2;
        boolean zA1V3;
        boolean zA1V4;
        InterfaceC55812eU interfaceC55812eU;
        InterfaceC56195Rxv interfaceC56195Rxv;
        String strAif;
        C56102ex c56102ex = (C56102ex) C272118f.A01(66003);
        if (c56102ex.A1F) {
            zA1V = c56102ex.A1E;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880504439843L);
            c56102ex.A1E = zA1V;
            c56102ex.A1F = true;
        }
        if (zA1V || c39g != C39G.GNV_SUPPLEMENTAL) {
            if (c56102ex.A1b) {
                zA1V2 = c56102ex.A1a;
            } else {
                zA1V2 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880504505380L);
                c56102ex.A1a = zA1V2;
                c56102ex.A1b = true;
            }
            if (zA1V2 || !AbstractC061004r.A0I(c39g, new C39G[]{C39G.LINK_CLICK_2M_CONSISTENCY, C39G.TOUCH_CLICK_CONSISTENCY})) {
                if (c56102ex.A1T) {
                    zA1V3 = c56102ex.A1S;
                } else {
                    zA1V3 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880504570917L);
                    c56102ex.A1S = zA1V3;
                    c56102ex.A1T = true;
                }
                if (zA1V3 || c39g != C39G.NAVIGATION_CLICK_CONSISTENCY) {
                    if (c56102ex.A0L) {
                        zA1V4 = c56102ex.A0K;
                    } else {
                        zA1V4 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880504636454L);
                        c56102ex.A0K = zA1V4;
                        c56102ex.A0L = true;
                    }
                    if (zA1V4 || c39g != C39G.CONTEXTUAL_AD_TO_PROFILE) {
                        InterfaceC56194Rxu interfaceC56194RxuA00 = AbstractC81193pq.A00(this);
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "two_measurement_debugging_signal");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("trigger_id", str);
                            c62112rgA0A.A7f("correlation_id", ((FbDspCorrelationManagerImpl) C273418w.A0D(this.A02)).Agm());
                            if (c39g != null) {
                                c62112rgA0A.A5q(c39g, "purpose");
                            }
                            if (interfaceC56194RxuA00 != null && (strAif = interfaceC56194RxuA00.Aif()) != null) {
                                c62112rgA0A.A7f("event_trace_id", strAif);
                            }
                            C1PU c1pu = this.A05;
                            InterfaceC873144l interfaceC873144lA00 = c1pu.A00("DSPGnvData");
                            if ((interfaceC873144lA00 instanceof InterfaceC56195Rxv) && (interfaceC56195Rxv = (InterfaceC56195Rxv) interfaceC873144lA00) != null) {
                                C66402zU c66402zU = new C66402zU();
                                C54647RGq c54647RGq = (C54647RGq) interfaceC56195Rxv;
                                c66402zU.A01(c54647RGq.A0A, "type");
                                c66402zU.A08("tracking_nodes", NJ6.A01(c54647RGq.A0M));
                                c66402zU.A08("tracking_models", NJ6.A00(c54647RGq.A0L));
                                c66402zU.A08("class_names", interfaceC56195Rxv.BLq());
                                c66402zU.A03("is_ad", Boolean.valueOf(c54647RGq.A0O));
                                c66402zU.A07("session_id", c54647RGq.A0H);
                                c66402zU.A01(c54647RGq.A09, "previous_gesture_type");
                                c66402zU.A06("coordinate_x", Long.valueOf((long) c54647RGq.A00));
                                c66402zU.A06("coordinate_y", Long.valueOf((long) c54647RGq.A01));
                                c66402zU.A06(TraceFieldType.Duration, Long.valueOf(c54647RGq.A03));
                                c62112rgA0A.A7h(c66402zU, "last_gesture");
                            }
                            InterfaceC873144l interfaceC873144lA002 = c1pu.A00("DSPNavigationData");
                            if ((interfaceC873144lA002 instanceof InterfaceC55812eU) && (interfaceC55812eU = (InterfaceC55812eU) interfaceC873144lA002) != null) {
                                C30M c30m = new C30M();
                                c30m.A07("source_module_name", interfaceC55812eU.BEv());
                                c30m.A07("dest_module_name", interfaceC55812eU.Ajg());
                                String strAmv = interfaceC55812eU.Amv();
                                if (strAmv != null) {
                                    c30m.A07(TraceFieldType.AdhocEventName, strAmv);
                                }
                                String strBEu = interfaceC55812eU.BEu();
                                if (strBEu != null) {
                                    c30m.A07("source_module_class", strBEu);
                                }
                                String strAjf = interfaceC55812eU.Ajf();
                                if (strAjf != null) {
                                    c30m.A07("dest_module_class", strAjf);
                                }
                                String strAjh = interfaceC55812eU.Ajh();
                                if (strAjh != null) {
                                    c30m.A07("dest_module_uri", strAjh);
                                }
                                String strAn0 = interfaceC55812eU.An0();
                                if (strAn0 != null) {
                                    c30m.A07("event_trace_id", strAn0);
                                }
                                String strAxo = interfaceC55812eU.Axo();
                                if (strAxo != null) {
                                    c30m.A07("manual_logging_reason", strAxo);
                                }
                                c62112rgA0A.A7h(c30m, "last_navigation");
                            }
                            InterfaceC56194Rxu interfaceC56194RxuA002 = AbstractC81193pq.A00(this);
                            if (interfaceC56194RxuA002 != null) {
                                C66382zS c66382zS = new C66382zS();
                                C0K4 c0k4 = NJ6.A00;
                                C55802eT c55802eT = (C55802eT) interfaceC56194RxuA002;
                                c66382zS.A08("tracking_nodes", NJ6.A01(C3K7.A01(c55802eT.A03.A01)));
                                c66382zS.A08("tracking", c55802eT.A01);
                                c66382zS.A07("event_trace_id", c55802eT.A00);
                                c62112rgA0A.A7h(c66382zS, "automated_logging_data");
                            }
                            c62112rgA0A.Beo();
                        }
                    }
                }
            }
        }
    }

    public /* synthetic */ void A02(String str) {
        A01(null, str);
    }
}
