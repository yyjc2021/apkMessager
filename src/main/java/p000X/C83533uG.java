package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.lang.reflect.Array;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.3uG */
/* loaded from: classes3.dex */
public final class C83533uG {
    public static boolean A07;
    public final C0M4 A00;
    public static C0HY A03 = new C0HX().A00();
    public static C0HY A04 = new C0HX().A00();
    public static C0HY A05 = new C0HX().A00();
    public static C0HY A06 = new C0HX().A00();
    public static final String[] A08 = {"attribution_id_v2", "entrypoint", "extra_entry_point_.*", "extra_launch_uri", "extra_thread_deeplink_back_navigation", "fb_messaging_attribution_logging_entrypoint", "fb_messaging_entrypoint", "fb_messaging_initiating_app_id", "fb_messaging_surface.*", "inbox_count", "is_diode", "is_from_fb4a", "is_from_messenger_button", "prefer_.*", "send_as_message_entry_point", "send_as_message_share_source", "share_return_to_fb4a", ".*trigger.*", "referrer_app_version", "app_switch_id", "product_type", "is_from_messenger_e2ee_thread", "application_link_type"};
    public final C273418w A02 = C273518x.A00(65727);
    public final C0M4 A01 = C273518x.A00(131090);

    public C83533uG() {
        C273418w c273418wA00 = C273518x.A00(131091);
        C273418w c273418wA002 = C273518x.A00(131089);
        this.A00 = c273418wA002;
        C0HX c0hx = new C0HX();
        String[] strArr = A08;
        c0hx.A03 = true;
        String[][] strArr2 = (String[][]) Array.newInstance((Class<?>) String.class, 23, 3);
        int i = 0;
        do {
            strArr2[i] = new String[]{strArr[i], ".*", ".*"};
            i++;
        } while (i < 23);
        c0hx.A03(strArr2);
        A03 = c0hx.A00();
        A04 = A00(false, false);
        InterfaceC88924Cq interfaceC88924Cq = (InterfaceC88924Cq) c273418wA00.A00.get();
        C1DO c1do = C1DO.A0A;
        if (((MobileConfigUnsafeContext) interfaceC88924Cq).AcD(c1do, 36318741672442013L)) {
            A05 = A00(true, false);
        }
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c273418wA002.A00.get())).AcD(c1do, 72339318124643383L)) {
            A06 = A00(false, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x01bb A[LOOP:6: B:163:0x01b9->B:164:0x01bb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C0HY A00(boolean z, boolean z2) {
        List listA0p;
        List listA0p2;
        List listA0p3;
        List listA04;
        ListIterator listIterator;
        List listA0p4;
        List listA0p5;
        boolean z3;
        C0M4 c0m4 = this.A01;
        String strBGD = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).BGD(18861138427183676L);
        C24750yX.A0C(strBGD);
        List listA042 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strBGD, 0);
        if (listA042.isEmpty()) {
            listA0p = C17700kr.A00;
        } else {
            ListIterator listIterator2 = listA042.listIterator(listA042.size());
            while (listIterator2.hasPrevious()) {
                if (((String) listIterator2.previous()).length() != 0) {
                    listA0p = AbstractC12100Xa.A0p(listA042, listIterator2.nextIndex() + 1);
                    break;
                }
            }
            listA0p = C17700kr.A00;
        }
        String[] strArr = (String[]) listA0p.toArray(new String[0]);
        String strBGD2 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).BGD(18861138427052602L);
        C24750yX.A0C(strBGD2);
        List listA043 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strBGD2, 0);
        if (listA043.isEmpty()) {
            listA0p2 = C17700kr.A00;
        } else {
            ListIterator listIterator3 = listA043.listIterator(listA043.size());
            while (listIterator3.hasPrevious()) {
                if (((String) listIterator3.previous()).length() != 0) {
                    listA0p2 = AbstractC12100Xa.A0p(listA043, listIterator3.nextIndex() + 1);
                    break;
                }
            }
            listA0p2 = C17700kr.A00;
        }
        String[] strArr2 = (String[]) listA0p2.toArray(new String[0]);
        String strBGD3 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).BGD(18861138427118139L);
        C24750yX.A0C(strBGD3);
        List listA044 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strBGD3, 0);
        if (listA044.isEmpty()) {
            listA0p3 = C17700kr.A00;
        } else {
            ListIterator listIterator4 = listA044.listIterator(listA044.size());
            while (listIterator4.hasPrevious()) {
                if (((String) listIterator4.previous()).length() != 0) {
                    listA0p3 = AbstractC12100Xa.A0p(listA044, listIterator4.nextIndex() + 1);
                    break;
                }
            }
            listA0p3 = C17700kr.A00;
        }
        String[] strArr3 = (String[]) listA0p3.toArray(new String[0]);
        if (z2 && ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A00.get())).Ac4(72339318124643383L)) {
            String strBGD4 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).BGD(18861138427445824L);
            C24750yX.A0C(strBGD4);
            listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strBGD4, 0);
            if (!listA04.isEmpty()) {
                listIterator = listA04.listIterator(listA04.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listA0p5 = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            listA0p5 = C17700kr.A00;
        } else {
            String strBGD5 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).BGD(18861138427249213L);
            if (z) {
                C24750yX.A0C(strBGD5);
                String strBGD6 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).BGD(18861138427380287L);
                C24750yX.A0C(strBGD6);
                List listA045 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strBGD6, 0);
                if (listA045.isEmpty()) {
                    listA0p4 = C17700kr.A00;
                    while (i < r9) {
                    }
                    listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strBGD5, 0);
                    if (!listA04.isEmpty()) {
                    }
                    listA0p5 = C17700kr.A00;
                } else {
                    ListIterator listIterator5 = listA045.listIterator(listA045.size());
                    while (listIterator5.hasPrevious()) {
                        if (((String) listIterator5.previous()).length() != 0) {
                            listA0p4 = AbstractC12100Xa.A0p(listA045, listIterator5.nextIndex() + 1);
                            break;
                        }
                    }
                    listA0p4 = C17700kr.A00;
                    for (String str : (String[]) listA0p4.toArray(new String[0])) {
                        strBGD5 = AbstractC18140lj.A0Y(strBGD5, AbstractC10760Rg.A0M(str, ','), "");
                    }
                    listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strBGD5, 0);
                    if (!listA04.isEmpty()) {
                        listIterator = listA04.listIterator(listA04.size());
                        while (listIterator.hasPrevious()) {
                            if (((String) listIterator.previous()).length() != 0) {
                                listA0p5 = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                    }
                    listA0p5 = C17700kr.A00;
                }
            } else {
                C24750yX.A0C(strBGD5);
                listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strBGD5, 0);
                if (!listA04.isEmpty()) {
                    listIterator = listA04.listIterator(listA04.size());
                    while (listIterator.hasPrevious()) {
                        if (((String) listIterator.previous()).length() != 0) {
                            listA0p5 = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                }
                listA0p5 = C17700kr.A00;
            }
        }
        String[] strArr4 = (String[]) listA0p5.toArray(new String[0]);
        int length = strArr.length;
        int length2 = strArr2.length;
        int i = 0;
        if (length == length2) {
            z3 = length2 == strArr3.length;
        }
        C0HX c0hx = new C0HX();
        c0hx.A04 = true;
        c0hx.A02(strArr4);
        if (length != 0 && z3) {
            c0hx.A02 = true;
            do {
                c0hx.A01(strArr[i], strArr2[i], strArr3[i]);
                i++;
            } while (i < length);
        }
        return c0hx.A00();
    }
}
