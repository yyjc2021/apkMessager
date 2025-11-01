package p000X;

import android.text.TextUtils;
import com.facebook.breakpad.BreakpadManager;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: X.8yH */
/* loaded from: classes5.dex */
public abstract class AbstractC190608yH extends AbstractC54465R6y implements InterfaceC56158Rwx {
    public String A00;
    public String A01;
    public boolean A02;
    public int A03;
    public String A04;
    public final InterfaceC22201AhZ A05;
    public final C174428Ck A06;
    public final C174438Cl A07;
    public final C174448Cn A08;
    public final String A09;

    @Deprecated
    public AbstractC190608yH(InterfaceC22201AhZ interfaceC22201AhZ, String str, String str2) {
        super.A00 = new C174338Ca();
        this.A06 = new C174428Ck();
        this.A07 = new C174438Cl();
        this.A08 = new C174448Cn();
        this.A03 = 0;
        this.A05 = interfaceC22201AhZ;
        String string = UUID.randomUUID().toString();
        this.A09 = string;
        D3a(str2);
        D3Z(str);
        A05(AbstractC19630oQ.A5C, string);
    }

    public static String A02(List list) {
        if (list.size() < 1) {
            return "";
        }
        int size = list.size();
        String str = (String) C18N.A0p(list);
        return size != 1 ? AbstractC10760Rg.A0k(str, "|", C18N.A0w(list, 1)) : str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Map A03(String str, Map map) {
        String str2;
        C174448Cn c174448Cn;
        C208219ua c208219uaA00;
        boolean z;
        switch (str.hashCode()) {
            case -1771728128:
                str2 = "recording_finished";
                if (str.equals(str2)) {
                    c174448Cn = this.A08;
                    c208219uaA00 = C174448Cn.A00(c174448Cn);
                    z = false;
                    c174448Cn.A04 = z;
                    return BUA(c208219uaA00, map);
                }
                return map;
            case -1655512013:
                if (str.equals("recording_started")) {
                    c174448Cn = this.A08;
                    c208219uaA00 = C174448Cn.A00(c174448Cn);
                    z = true;
                    c174448Cn.A04 = z;
                    return BUA(c208219uaA00, map);
                }
                return map;
            case 1018730470:
                if (str.equals("media_pipeline_error")) {
                    c208219uaA00 = C174448Cn.A01(this.A08);
                    return BUA(c208219uaA00, map);
                }
                return map;
            case 1028385748:
                if (str.equals("media_pipeline_pause")) {
                    C174448Cn c174448Cn2 = this.A08;
                    c208219uaA00 = C174448Cn.A01(c174448Cn2);
                    c174448Cn2.A02.A00();
                    c174448Cn2.A01.A00();
                    return BUA(c208219uaA00, map);
                }
                return map;
            case 1219670603:
                str2 = "recording_failed";
                if (str.equals(str2)) {
                }
                return map;
            default:
                return map;
        }
    }

    public static void A04(C0Ma c0Ma, AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2) {
        c0Ma.A09(abstractC09640Lv, "base");
        c0Ma.A09(abstractC09640Lv2, "shared");
        c0Ma.Beo();
    }

    public static void A05(ReportFieldString reportFieldString, String str) {
        if (BreakpadManager.isActive()) {
            if (str == null || str.isEmpty()) {
                BreakpadManager.removeCustomData(reportFieldString.name);
            } else {
                BreakpadManager.setCustomData(reportFieldString.name, str, C18N.A1Z());
            }
        }
        if ((C19510oB.A04 == null ? C0RG.A00 : C0RG.A01) == C0RG.A01) {
            if (str == null || str.isEmpty()) {
                C19510oB.A05(reportFieldString);
                return;
            } else {
                C19510oB.A06(reportFieldString, str);
                return;
            }
        }
        C21630ry c21630ry = AbstractC19450o5.A00;
        if (c21630ry != null) {
            if (str == null || str.isEmpty()) {
                c21630ry.A00(reportFieldString);
            } else {
                c21630ry.A01(reportFieldString, str);
            }
        }
    }

    private void A06(String str) {
        if ((C19510oB.A04 == null ? C0RG.A00 : C0RG.A01) != C0RG.A01) {
            C21630ry c21630ry = AbstractC19450o5.A00;
            if (str.equals("media_pipeline_update_effects_list") && c21630ry != null && !this.A02) {
                List list = this.A06.A05;
                if (list.isEmpty()) {
                    c21630ry.A00(AbstractC19630oQ.A5D);
                } else {
                    c21630ry.A01(AbstractC19630oQ.A5D, A02(list));
                }
            }
        } else if (str.equals("media_pipeline_update_effects_list") && !this.A02) {
            List list2 = this.A06.A05;
            if (list2.isEmpty()) {
                C19510oB.A05(AbstractC19630oQ.A5D);
            } else {
                C19510oB.A06(AbstractC19630oQ.A5D, A02(list2));
            }
        }
        if (str.equals("camera_connect_requested") || str.equals("media_pipeline_start")) {
            A05(AbstractC19630oQ.A5G, this.A01);
            A05(AbstractC19630oQ.A5H, this.A00);
            A05(AbstractC19630oQ.A5C, ((C90Q) this).A01.getActiveSessionId());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A08(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, String str4, String str5, String str6, Map map, long j) {
        String str7;
        String str8;
        C56332fO c56332fO;
        C174388Cf c174388Cf = (C174388Cf) this;
        if (C174388Cf.A01(c174388Cf, abstractC52316PkX)) {
            return;
        }
        switch (str.hashCode()) {
            case -2089812162:
                str8 = "camera_connect_request_posted";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                    C174608De c174608DeA00 = C174388Cf.A00(abstractC52316PkX, c174388Cf, str2, str3, str4, str6, map, j);
                    C9BY c9by = new C9BY();
                    C174428Ck c174428Ck = c174388Cf.A06;
                    Long lA0Z = C18O.A0Z();
                    c9by.A06(Property.ICON_TEXT_FIT_WIDTH, lA0Z);
                    c9by.A06(Property.ICON_TEXT_FIT_HEIGHT, lA0Z);
                    C9BX c9bx = new C9BX();
                    c9bx.A07(TraceFieldType.AdhocEventName, str);
                    int i = c174428Ck.A00;
                    c9bx.A07("facing", i != -1 ? i != 0 ? "Back" : "Front" : "None");
                    c9bx.A07("orientation", StrictModeDI.empty);
                    c9bx.A02(c9by, AbstractC93724aA.A00(442));
                    c9bx.A07("description", str5);
                    A04(c56332fO, c174608DeA00, c9bx);
                    break;
                }
                break;
            case -1754934487:
                str8 = "init_controllers_finished";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case -1730235409:
                str8 = "initialise_camera_started";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case -1664910074:
                str8 = "preview_start_finished";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case -1336913631:
                str8 = "camera_features_prepare_started";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case -1304694995:
                str8 = "camera_open_finished";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case -1272832572:
                str8 = "connect_controllers_started";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case -1105821602:
                str8 = "camera_meta_data_handler_setup_finished";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case -962233622:
                str8 = "init_controllers_started";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case -899177627:
                str7 = "camera_update_started";
                if (str.equals(str7) && AbstractC57752iI.A00(str5, "SETTINGS")) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case -485112878:
                str8 = "camera_features_prepare_finished";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case -429571791:
                str8 = "get_surface_texture_finished";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case -279952167:
                str7 = "camera_update_failed";
                if (str.equals(str7)) {
                    break;
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case -226743326:
                str8 = "get_surface_texture_started";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case 199801358:
                str7 = "camera_update_finished";
                if (str.equals(str7)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case 206813892:
                str8 = "initialise_camera_finished";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case 369279254:
                str8 = "camera_connect_callback_started";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case 576310886:
                str8 = "camera_open_started";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case 841785709:
                str8 = "preview_start_started";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case 859820821:
                str8 = "camera_meta_data_handler_setup_started";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case 867259005:
                str8 = "camera_connect_callback_finished";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case 1310685052:
                str8 = "camera_warmup_started";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case 1487228098:
                str8 = "camera_swipe_to_open_finished";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case 1501399951:
                str8 = "connect_controllers_finished";
                if (str.equals(str8)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            case 2001457490:
                str7 = "camera_update_requested";
                if (str.equals(str7)) {
                }
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
            default:
                c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), "camera"), 20);
                if (!C0JZ.A00(c56332fO)) {
                }
                break;
        }
    }

    private void A09(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, String str4, String str5, Map map, long j) {
        C174388Cf c174388Cf = (C174388Cf) this;
        if (C174388Cf.A01(c174388Cf, abstractC52316PkX)) {
            return;
        }
        C56332fO c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), C18M.A00(961)), 11);
        if (C0JZ.A00(c56332fO)) {
            C174608De c174608DeA00 = C174388Cf.A00(abstractC52316PkX, c174388Cf, str2, str4, str5, null, map, j);
            C9BW c9bw = new C9BW();
            c9bw.A07(TraceFieldType.AdhocEventName, str);
            c9bw.A07("fba_error_code", str3);
            A04(c56332fO, c174608DeA00, c9bw);
        }
    }

    private void A0A(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, String str4, String str5, Map map, long j) {
        C174388Cf c174388Cf = (C174388Cf) this;
        if (C174388Cf.A01(c174388Cf, abstractC52316PkX)) {
            return;
        }
        C56332fO c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), AbstractC50862Ofx.A00(114)), 201);
        if (C0JZ.A00(c56332fO)) {
            C174608De c174608DeA00 = C174388Cf.A00(abstractC52316PkX, c174388Cf, str2, str4, str5, ((C90Q) c174388Cf).A01.getRecordingSessionId(), map, j);
            C193489Ba c193489Ba = new C193489Ba();
            c193489Ba.A07(TraceFieldType.AdhocEventName, str);
            c193489Ba.A07("recording_tracks_info", str3);
            A04(c56332fO, c174608DeA00, c193489Ba);
        }
    }

    private void A0B(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, String str4, Map map, long j) {
        C174388Cf c174388Cf = (C174388Cf) this;
        if (C174388Cf.A01(c174388Cf, abstractC52316PkX)) {
            return;
        }
        C56332fO c56332fO = new C56332fO(C18O.A0A(c174388Cf.A02.A00.BLc(), C18M.A00(1531)), 90);
        if (C0JZ.A00(c56332fO)) {
            C174608De c174608DeA00 = C174388Cf.A00(abstractC52316PkX, c174388Cf, str2, str3, str4, AbstractC93734aB.A17(C8Cm.A01, c174388Cf.A07.A00), map, j);
            C174618Df c174618Df = new C174618Df();
            c174618Df.A07(TraceFieldType.AdhocEventName, str);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C174428Ck c174428Ck = c174388Cf.A06;
            String str5 = c174428Ck.A02;
            if (str5 != null && c174428Ck.A03 != null) {
                C193509Bc c193509Bc = new C193509Bc();
                c193509Bc.A07("name", str5);
                c193509Bc.A07("size", c174428Ck.A03);
                arrayListA0t.add(c193509Bc);
            }
            c174618Df.A08("current_inputs", arrayListA0t);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator itA12 = AnonymousClass001.A12(c174428Ck.A09);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C193519Bd c193519Bd = new C193519Bd();
                c193519Bd.A07("name", AnonymousClass001.A0j(entryA13));
                c193519Bd.A07("size", AnonymousClass001.A0i(entryA13));
                arrayListA0t2.add(c193519Bd);
            }
            c174618Df.A08("current_outputs", arrayListA0t2);
            c174618Df.A06("open_gl_version", C18N.A0l(c174428Ck.A01));
            A04(c56332fO, c174608DeA00, c174618Df);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A07(String str, String str2, String str3, String str4, Map map, int i) {
        String str5;
        switch (str.hashCode()) {
            case 1031703104:
                str5 = "media_pipeline_start";
                if (str.equals(str5)) {
                    C174438Cl c174438Cl = this.A07;
                    C8Cm c8Cm = C8Cm.A01;
                    HashMap map2 = c174438Cl.A00;
                    if (map2.get(c8Cm) == null) {
                        AbstractC93744aC.A1M(UUID.randomUUID(), c8Cm, map2);
                        break;
                    }
                }
                break;
            case 1876082191:
                str5 = "media_pipeline_resume";
                if (str.equals(str5)) {
                }
                break;
            case 2110321614:
                if (str.equals("camera_created")) {
                    this.A06.A00 = -1;
                    break;
                }
                break;
        }
        A05(AbstractC19630oQ.A5E, str.substring(0, Math.min(str.length(), 40)));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0C(String str, String str2, Map map) {
        String str3;
        switch (str.hashCode()) {
            case -1629286812:
                str3 = "media_pipeline_stop";
                if (!str.equals(str3)) {
                    this.A07.A00.put(C8Cm.A01, null);
                    break;
                }
                break;
            case 470340763:
                if (str.equals("camera_disconnect_finished")) {
                    if (BreakpadManager.isActive()) {
                        BreakpadManager.removeCustomData("camera_core_product_id");
                        BreakpadManager.removeCustomData("camera_core_product_name");
                        BreakpadManager.removeCustomData("camera_core_effect_ids");
                        BreakpadManager.removeCustomData("camera_core_last_event");
                        BreakpadManager.setCustomData("camera_core_camera_session_id", "none", C18N.A1Z());
                    }
                    if ((C19510oB.A04 == null ? C0RG.A00 : C0RG.A01) == C0RG.A01) {
                        C19510oB.A05(AbstractC19630oQ.A5G);
                        C19510oB.A05(AbstractC19630oQ.A5H);
                        C19510oB.A05(AbstractC19630oQ.A5D);
                        C19510oB.A05(AbstractC19630oQ.A5E);
                        C19510oB.A06(AbstractC19630oQ.A5C, "none");
                    } else {
                        C21630ry c21630ry = AbstractC19450o5.A00;
                        if (c21630ry != null) {
                            c21630ry.A00(AbstractC19630oQ.A5G);
                            c21630ry.A00(AbstractC19630oQ.A5H);
                            c21630ry.A00(AbstractC19630oQ.A5D);
                            c21630ry.A00(AbstractC19630oQ.A5E);
                            c21630ry.A01(AbstractC19630oQ.A5C, "none");
                        }
                    }
                    this.A06.A00 = -1;
                    break;
                }
                break;
            case 1028385748:
                str3 = "media_pipeline_pause";
                if (!str.equals(str3)) {
                }
                break;
            case 1709153958:
                if (!str.equals("camera_disconnect_failed")) {
                }
                this.A06.A00 = -1;
                break;
        }
    }

    @Override // p000X.InterfaceC56158Rwx
    public InterfaceC22238AiI Adl() {
        return this.A06;
    }

    @Override // p000X.InterfaceC55689Rmq
    public Q6E Aut() {
        return InterfaceC56158Rwx.A00;
    }

    @Override // p000X.InterfaceC56158Rwx
    public AwakeTimeSinceBootClock B0z() {
        return this.A05.B0y();
    }

    @Override // p000X.InterfaceC56158Rwx
    public InterfaceC22122Ag4 B5E() {
        return this.A08;
    }

    @Override // p000X.InterfaceC56158Rwx
    public boolean B7e() {
        return this.A02;
    }

    @Override // p000X.InterfaceC56158Rwx
    public String B7f() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56158Rwx
    public String B7g() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56158Rwx
    public Map BUA(C208219ua c208219ua, Map map) {
        if (c208219ua != null) {
            if (map == null) {
                map = new HashMap(8);
            }
            map.put("perf_frame_count", String.valueOf(c208219ua.A0D));
            map.put("gpu_perf_frame_count", String.valueOf(c208219ua.A0E));
            map.put("delay_perf_frame_count", String.valueOf(c208219ua.A0C));
            map.put("perf_was_recording", String.valueOf(c208219ua.A0G));
            if (!this.A02) {
                map.put("perf_effect_id", String.valueOf(c208219ua.A0F));
            }
            map.put("perf_avg_render_time_ms", String.valueOf(c208219ua.A01));
            map.put("perf_stddev_render_time_ms", String.valueOf(c208219ua.A09));
            map.put("perf_avg_render_gap_time_ms", String.valueOf(c208219ua.A00));
            map.put("perf_stddev_render_gap_time_ms", String.valueOf(c208219ua.A08));
            map.put("perf_out_of_order_startend", String.valueOf(c208219ua.A0B));
            map.put("gpu_perf_avg_render_time_ms", String.valueOf(c208219ua.A05));
            map.put("gpu_perf_stddev_render_time_ms", String.valueOf(c208219ua.A07));
            map.put("gpu_perf_avg_render_gap_time_ms", String.valueOf(c208219ua.A04));
            map.put("gpu_perf_stddev_render_gap_time_ms", String.valueOf(c208219ua.A06));
            map.put("gpu_perf_out_of_order_startend", String.valueOf(c208219ua.A0A));
            map.put("delay_perf_avg_render_time_ms", String.valueOf(c208219ua.A02));
            map.put("delay_perf_stddev_render_time_ms", String.valueOf(c208219ua.A03));
        }
        return map;
    }

    @Override // p000X.InterfaceC56158Rwx
    public void BfC(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, String str4, long j) {
        String strA00 = AbstractC50862Ofx.A00(53);
        Map mapA03 = A03(str, null);
        A07(str, null, abstractC52316PkX.getMessage(), str2, mapA03, abstractC52316PkX.mErrorCode);
        A06(str);
        A09(abstractC52316PkX, str, strA00, str4, str2, str3, mapA03, j);
        A0C(str, null, mapA03);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void BfD(String str, String str2, Map map, long j) {
        Map mapA03 = A03(str, map);
        A07(str, null, null, null, mapA03, 0);
        A06(str);
        A09(null, str, str2, null, null, null, mapA03, j);
        A0C(str, null, mapA03);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void BfI(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, String str4, Map map, long j) {
        Map mapA03 = A03(str, map);
        String strA07 = A07(str, null, abstractC52316PkX.getMessage(), str3, mapA03, abstractC52316PkX.mErrorCode);
        A06(str);
        A08(abstractC52316PkX, str, str2, str3, str4, null, strA07, mapA03, j);
        A0C(str, null, mapA03);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void BfJ(String str, String str2, Map map, long j) {
        Map mapA03 = A03(str, map);
        String strA07 = A07(str, null, null, null, mapA03, 0);
        A06(str);
        A08(null, str, str2, null, null, null, strA07, mapA03, j);
        A0C(str, null, mapA03);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void BfK(AbstractC52316PkX abstractC52316PkX, String str, String str2, Map map, long j) {
        String strA07 = A07("camera_update_failed", "SWITCH", abstractC52316PkX.getMessage(), SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, map, abstractC52316PkX.mErrorCode);
        A06("camera_update_failed");
        A08(abstractC52316PkX, "camera_update_failed", str, SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, str2, "SWITCH", strA07, map, j);
        A0C("camera_update_failed", "SWITCH", map);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void BfL(String str, String str2, String str3, Map map, long j) {
        Map mapA03 = A03(str, map);
        String strA07 = A07(str, str3, null, null, mapA03, 0);
        A06(str);
        A08(null, str, str2, null, null, str3, strA07, mapA03, j);
        A0C(str, str3, mapA03);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void Bg5(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, Map map, long j) {
        Map mapA03 = A03("media_pipeline_error", map);
        A07("media_pipeline_error", null, abstractC52316PkX.getMessage(), str2, mapA03, abstractC52316PkX.mErrorCode);
        A06("media_pipeline_error");
        A0B(abstractC52316PkX, "media_pipeline_error", str, str2, str3, mapA03, j);
        A0C("media_pipeline_error", null, mapA03);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void Bg6(String str, String str2, Map map, long j) {
        Map mapA03 = A03(str, map);
        A07(str, null, null, null, mapA03, 0);
        A06(str);
        A0B(null, str, str2, null, null, mapA03, j);
        A0C(str, null, mapA03);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void Bgm(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, String str4, Map map, long j) {
        Map mapA03 = A03(str, map);
        A07(str, null, abstractC52316PkX != null ? abstractC52316PkX.getMessage() : null, "debug", map, abstractC52316PkX != null ? abstractC52316PkX.mErrorCode : 0);
        A06(str);
        A0A(abstractC52316PkX, str, str2, str3, "debug", str4, mapA03, j);
        A0C(str, null, mapA03);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void Bgo(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, String str4, String str5, long j) {
        Map mapA03 = A03(str, null);
        A07(str, null, abstractC52316PkX.getMessage(), str4, mapA03, abstractC52316PkX.mErrorCode);
        A06(str);
        A0A(abstractC52316PkX, str, str2, str3, str4, str5, mapA03, j);
        A0C(str, null, mapA03);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void Bgp(String str, String str2, String str3, Map map, long j) {
        Map mapA03 = A03(str, map);
        A07(str, null, null, null, mapA03, 0);
        A06(str);
        A0A(null, str, str2, str3, null, null, mapA03, j);
        A0C(str, null, mapA03);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void ClQ(long j, boolean z) {
        if (z) {
            C174458Co c174458Co = this.A08.A02;
            c174458Co.A00 = true;
            c174458Co.A01.A00(j);
            C174468Cp c174468Cp = c174458Co.A03;
            if (c174468Cp.A04 != 0) {
                c174468Cp.A03++;
            }
            c174468Cp.A04 = j;
        }
    }

    @Override // p000X.InterfaceC56158Rwx
    public void ClR(long j) {
        C174458Co c174458Co = this.A08.A02;
        C174468Cp c174468Cp = c174458Co.A01;
        if (c174468Cp.A04 != 0) {
            c174468Cp.A03++;
        }
        c174468Cp.A04 = j;
        if (c174458Co.A00) {
            c174458Co.A03.A00(j);
        }
    }

    @Override // p000X.InterfaceC56158Rwx
    public void Cx8(int i) {
        this.A03 = i;
    }

    @Override // p000X.InterfaceC56158Rwx
    public void Cyk(String str) {
        this.A04 = str;
    }

    @Override // p000X.InterfaceC56158Rwx
    public void D3Z(String str) {
        if (TextUtils.isEmpty(str)) {
            throw AnonymousClass001.A0L("productName cannot be empty");
        }
        this.A00 = str;
        A05(AbstractC19630oQ.A5H, str);
        String str2 = this.A00;
        InterfaceC22227Ai5 interfaceC22227Ai5 = ((C90Q) this).A01;
        if (interfaceC22227Ai5 != null) {
            interfaceC22227Ai5.onAnnotationUpdateEvent(24, str2);
        }
    }

    @Override // p000X.InterfaceC56158Rwx
    public void D3a(String str) {
        this.A01 = str;
        A05(AbstractC19630oQ.A5G, str);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void DBO(String str, Throwable th, boolean z) {
        if (str == null || th == null) {
            return;
        }
        C0NH c0nhAnz = this.A05.Anz();
        if (z) {
            c0nhAnz.DBT(str, th);
        } else {
            c0nhAnz.softReport(str, th);
        }
    }

    public AbstractC190608yH(InterfaceC56103Rvt interfaceC56103Rvt, InterfaceC22201AhZ interfaceC22201AhZ) {
        super.A00 = interfaceC56103Rvt;
        this.A06 = new C174428Ck();
        this.A07 = new C174438Cl();
        this.A08 = new C174448Cn();
        this.A03 = 0;
        this.A05 = interfaceC22201AhZ;
        String string = UUID.randomUUID().toString();
        this.A09 = string;
        D3a((String) super.A00.Afr(QWL.A03));
        QSt qSt = QWL.A02;
        Object objAfr = super.A00.Afr(qSt);
        if (objAfr != null) {
            D3Z((String) objAfr);
            this.A02 = Boolean.TRUE.equals(super.A00.Afr(QWL.A01));
            A05(AbstractC19630oQ.A5C, string);
            return;
        }
        throw AnonymousClass002.A05(qSt, AbstractC50862Ofx.A00(54), AnonymousClass001.A0k());
    }
}
