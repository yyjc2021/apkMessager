package p000X;

import android.os.Process;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: X.QoX */
/* loaded from: classes10.dex */
public final class C54090QoX {
    public static final C53878Qhp A0L = new C53878Qhp();
    public static final boolean A0M = C18960nH.A01.BYv(3);
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public C1Ae A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public InterfaceC12750aj A0I;
    public InterfaceC12750aj A0J;
    public long A0K;

    public static int A00(C62112rg c62112rg, C54090QoX c54090QoX, InterfaceC56018RuO interfaceC56018RuO) {
        c62112rg.A7f("creation_session_id", c54090QoX.A0E);
        c62112rg.A6X("media_attachment_count", Long.valueOf(interfaceC56018RuO.AZl()));
        return interfaceC56018RuO.BKM();
    }

    public static final C0Js A01(C54090QoX c54090QoX) {
        return (C0Js) C273418w.A0D(c54090QoX.A0A);
    }

    private final QOV A02(Integer num, String str, String str2, String str3, int i) {
        Object obj = this.A0I.get();
        C24750yX.A0C(obj);
        return new QOV(num, str, (String) obj, str2, str3, null, i);
    }

    public static String A03(C62112rg c62112rg, C54090QoX c54090QoX, QOV qov) {
        c62112rg.A7f("reachability_status", ((FbNetworkManager) c54090QoX.A0B.A00.get()).A0F());
        c62112rg.A7f(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, qov.A06);
        c62112rg.A7f("media_type", qov.A07);
        c62112rg.A7f("source_type", qov.A04);
        c62112rg.A7f("is_native_resizing", qov.A05);
        return ((C1GO) c54090QoX.A07.A00.get()).A0I() ? "background" : "foreground";
    }

    public static final HashMap A04(C54090QoX c54090QoX, Integer num, String str, int i) {
        return c54090QoX.A02(num, "2.0", str, null, i).A00();
    }

    public static void A05(C62112rg c62112rg, C54090QoX c54090QoX) {
        String str = c54090QoX.A0G;
        if (str == null || str.length() == 0) {
            return;
        }
        c62112rg.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str);
    }

    public static void A06(C62112rg c62112rg, C54090QoX c54090QoX) {
        String str = c54090QoX.A0H;
        if (str == null || str.length() == 0) {
            return;
        }
        c62112rg.A7f("custom_tags", str);
    }

    public static void A07(C62112rg c62112rg, InterfaceC56018RuO interfaceC56018RuO) {
        c62112rg.A7f("interrupted_count", String.valueOf(interfaceC56018RuO.BKR()));
        c62112rg.A7f("current_auto_retry_count", String.valueOf(interfaceC56018RuO.AaN()));
        c62112rg.A7f("extra_hasfailed_retrymightwork", String.valueOf(interfaceC56018RuO.BRM()));
        c62112rg.A7f("extra_op_may_auto_retry", String.valueOf(interfaceC56018RuO.AyD()));
        c62112rg.A7f("extra_hasfailed_network_error", String.valueOf(interfaceC56018RuO.BRN()));
        c62112rg.A7f("extra_hasfailed_nonnetwork_error", String.valueOf(interfaceC56018RuO.BRO()));
        c62112rg.A7f("extra_nonnetwork_error_count", String.valueOf(interfaceC56018RuO.B2E()));
        c62112rg.A7f("extra_last_user_attempt_time", String.valueOf(interfaceC56018RuO.Ave()));
        c62112rg.A7f("extra_last_auto_retry_attempt_time", String.valueOf(interfaceC56018RuO.AvO()));
        String strBHz = interfaceC56018RuO.BHz();
        if (strBHz.length() > 0) {
            c62112rg.A7f("target_type", strBHz);
        }
    }

    public static void A08(C62112rg c62112rg, InterfaceC56018RuO interfaceC56018RuO, int i) {
        int iAxp = interfaceC56018RuO.Axp();
        if (i != 1) {
            c62112rg.A7f("manual_retry_count", String.valueOf(iAxp));
        } else {
            c62112rg.A6X(AnonymousClass000.A00(42), Long.valueOf(iAxp));
        }
    }

    public static void A09(C62112rg c62112rg, QOV qov) {
        String strA00 = AbstractC53191Q6i.A00(qov.A02);
        if (C24750yX.areEqual(strA00, AbstractC53191Q6i.A00(C0RG.A00))) {
            return;
        }
        c62112rg.A7f("upload_method", strA00);
    }

    public static void A0A(C62112rg c62112rg, String str, String str2) {
        c62112rg.A7f(str, str2);
        c62112rg.A7f("process_id", String.valueOf(Process.myPid()));
    }

    public static final void A0B(C54090QoX c54090QoX, InterfaceC56018RuO interfaceC56018RuO, HashMap map) {
        String strBHz = interfaceC56018RuO.BHz();
        if (strBHz.length() > 0) {
            map.put("target_type", strBHz);
        }
        String strAth = interfaceC56018RuO.Ath();
        if (strAth != null && strAth.length() != 0) {
            map.put("inspiration_type", strAth);
        }
        map.put("media_attachment_count", String.valueOf(interfaceC56018RuO.AZl()));
        map.put("auto_retry_count", String.valueOf(interfaceC56018RuO.BKM()));
        map.put("interrupted_count", String.valueOf(interfaceC56018RuO.BKR()));
        map.put("current_auto_retry_count", String.valueOf(interfaceC56018RuO.AaN()));
        map.put("extra_hasfailed_retrymightwork", String.valueOf(interfaceC56018RuO.BRM()));
        map.put("extra_op_may_auto_retry", String.valueOf(interfaceC56018RuO.AyD()));
        map.put("extra_hasfailed_network_error", String.valueOf(interfaceC56018RuO.BRN()));
        map.put("extra_hasfailed_nonnetwork_error", String.valueOf(interfaceC56018RuO.BRO()));
        map.put("extra_nonnetwork_error_count", String.valueOf(interfaceC56018RuO.B2E()));
        map.put("extra_last_user_attempt_time", String.valueOf(interfaceC56018RuO.Ave()));
        map.put("extra_last_auto_retry_attempt_time", String.valueOf(interfaceC56018RuO.AvO()));
        int iBMC = interfaceC56018RuO.BMC();
        map.put(iBMC == 1 ? AnonymousClass000.A00(42) : "manual_retry_count", String.valueOf(interfaceC56018RuO.Axp()));
        String strB4V = interfaceC56018RuO.B4V();
        if (strB4V != null) {
            map.put("parent_op", strB4V);
        }
        A0D(c54090QoX, map);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    public static final void A0C(C54090QoX c54090QoX, Integer num, Map map) {
        C53470QIu c53470QIu;
        String str = c54090QoX.A0E;
        ?? A0Q = C24750yX.A0Q(0, num, map);
        C2R7 c2r7 = new C2R7(C24750yX.A04(AbstractC53192Q6j.A00(num)));
        c2r7.A0E("pigeon_reserved_keyword_module", "composer");
        String str2 = c54090QoX.A0F;
        if (str2 != null) {
            map.put("client_media_id", str2);
        }
        map.put("reachability_status", ((FbNetworkManager) C273418w.A0D(c54090QoX.A0B)).A0F());
        String str3 = c54090QoX.A0H;
        if (str3 != null && str3.length() > 0) {
            map.put("custom_tags", str3);
        }
        String str4 = c54090QoX.A0G;
        if (str4 != null && str4.length() > 0) {
            map.put(Property.SYMBOL_Z_ORDER_SOURCE, str4);
        }
        map.put("process_id", String.valueOf(Process.myPid()));
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c2r7.A0E(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        if (str != null && str.length() != 0) {
            c2r7.A0E(C18M.A00(15), str);
        }
        if (A0M) {
            Iterator itA122 = AnonymousClass001.A12(map);
            while (itA122.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                entryA132.getKey();
                entryA132.getValue();
            }
        }
        c2r7.A0G("funnel_event_enabled", false);
        C35291fi c35291fi = (C35291fi) C273418w.A0D(c54090QoX.A0C);
        if (C51578Ovk.A00 == null) {
            synchronized (C51578Ovk.class) {
                if (C51578Ovk.A00 == null) {
                    C51578Ovk.A00 = new C51578Ovk(c35291fi);
                }
            }
        }
        C51578Ovk.A00.A03(c2r7);
        if (num.intValue() > 5 || str == null) {
            return;
        }
        QHk qHk = (QHk) C273418w.A0D(c54090QoX.A08);
        synchronized (qHk) {
            LinkedList linkedListA11 = qHk.A00;
            if (linkedListA11 == null) {
                linkedListA11 = C18N.A11();
                qHk.A00 = linkedListA11;
            }
            if (linkedListA11.size() < A0Q || !C24750yX.areEqual(((C53470QIu) linkedListA11.getLast()).A00, str)) {
                c53470QIu = new C53470QIu(qHk, str);
                linkedListA11.addLast(c53470QIu);
                if (linkedListA11.size() > 5) {
                    linkedListA11.removeFirst();
                }
            } else {
                c53470QIu = (C53470QIu) linkedListA11.getLast();
            }
            LinkedList linkedList = c53470QIu.A01;
            linkedList.addLast(new C53478QJd(qHk, num, map));
            if (linkedList.size() > 5) {
                linkedList.removeFirst();
            }
        }
    }

    public static final void A0D(C54090QoX c54090QoX, HashMap map) {
        map.put("app_state", ((C1GO) C273418w.A0D(c54090QoX.A07)).A0I() ? "background" : "foreground");
    }

    public static final void A0E(C54090QoX c54090QoX, HashMap map, long j) {
        C53878Qhp.A01(A01(c54090QoX).now() - j, map);
    }

    public QOV A0F() {
        return A02(C0RG.A00, "2.0", "", null, 0);
    }

    public QOV A0G(Integer num, String str, String str2) {
        C24750yX.A0G(num, 1);
        return A02(num, "2.1", str, str2, 1);
    }

    public void A0H(InterfaceC55956RtC interfaceC55956RtC, InterfaceC56018RuO interfaceC56018RuO, QOV qov, int i, int i2) {
        C24750yX.A0G(interfaceC55956RtC, 5);
        HashMap mapA00 = qov.A00();
        A0B(this, interfaceC56018RuO, mapA00);
        AbstractC44810L6p.A1M("multi_success", mapA00, i);
        AbstractC44810L6p.A1M("multi_fail", mapA00, i2);
        A0L.A02(interfaceC55956RtC, mapA00);
        A0E(this, mapA00, this.A0K);
        A0C(this, C0RG.A0z, mapA00);
    }

    public void A0I(InterfaceC55956RtC interfaceC55956RtC, InterfaceC56018RuO interfaceC56018RuO, QOV qov, int i, int i2, boolean z) {
        C24750yX.A0G(interfaceC55956RtC, 6);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A09), "media_upload_attempt_failure");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("app_state", A03(c62112rgA0A, this, qov));
            c62112rgA0A.A7f("multi_success", String.valueOf(i));
            c62112rgA0A.A7f("multi_fail", String.valueOf(i2));
            c62112rgA0A.A7f(AbstractC22351AkC.A00(196), String.valueOf(z));
            A0A(c62112rgA0A, "dt", String.valueOf(C53878Qhp.A00(A01(this).now() - this.A01)));
            c62112rgA0A.A6X("auto_retry_count", C18N.A0l(A00(c62112rgA0A, this, interfaceC56018RuO)));
            A07(c62112rgA0A, interfaceC56018RuO);
            String strAth = interfaceC56018RuO.Ath();
            if (strAth != null && strAth.length() != 0) {
                c62112rgA0A.A7f("inspiration_type", strAth);
            }
            A08(c62112rgA0A, interfaceC56018RuO, interfaceC56018RuO.BMC());
            String strAn6 = interfaceC55956RtC.An6();
            if (strAn6 != null && strAn6.length() != 0) {
                c62112rgA0A.A7f("ex_type", interfaceC55956RtC.An6());
            }
            int iAmb = interfaceC55956RtC.Amb();
            if (iAmb != -1) {
                c62112rgA0A.A6X("ex_code", C18N.A0l(iAmb));
            }
            int iAry = interfaceC55956RtC.Ary();
            if (iAry != -1) {
                c62112rgA0A.A7f("http_status_code", String.valueOf(iAry));
            }
            String strAuB = interfaceC55956RtC.AuB();
            if (strAuB != null && strAuB.length() != 0) {
                c62112rgA0A.A7f("error_type", interfaceC55956RtC.AuB());
            }
            A09(c62112rgA0A, qov);
            A06(c62112rgA0A, this);
            A05(c62112rgA0A, this);
            c62112rgA0A.Beo();
        }
    }

    public void A0J(InterfaceC55956RtC interfaceC55956RtC, InterfaceC56018RuO interfaceC56018RuO, Integer num, String str, int i, long j) {
        C24750yX.A0G(num, 2);
        C53878Qhp c53878Qhp = A0L;
        HashMap mapA04 = A04(this, num, interfaceC56018RuO.BEz(), i);
        mapA04.put("multi_success", ConstantsKt.CAMERA_ID_FRONT);
        mapA04.put("action_source", str);
        A0B(this, interfaceC56018RuO, mapA04);
        c53878Qhp.A02(interfaceC55956RtC, mapA04);
        C53878Qhp.A01(j, mapA04);
        A0C(this, C0RG.A15, mapA04);
    }

    public void A0K(InterfaceC55956RtC interfaceC55956RtC, C53557QNx c53557QNx, QOV qov) {
        HashMap mapA00 = qov.A00();
        c53557QNx.A01(mapA00);
        A0L.A02(interfaceC55956RtC, mapA00);
        A0E(this, mapA00, this.A03);
        A0C(this, C0RG.A16, mapA00);
    }

    public void A0L(InterfaceC55956RtC interfaceC55956RtC, QOV qov) {
        C24750yX.A0G(interfaceC55956RtC, 2);
        HashMap mapA00 = qov.A00();
        A0D(this, mapA00);
        A0L.A02(interfaceC55956RtC, mapA00);
        A0E(this, mapA00, this.A02);
        A0C(this, C0RG.A0R, mapA00);
    }

    public void A0M(InterfaceC55956RtC interfaceC55956RtC, QOV qov, String str) {
        C24750yX.A0G(interfaceC55956RtC, 1);
        HashMap mapA00 = qov.A00();
        A0L.A02(interfaceC55956RtC, mapA00);
        A0E(this, mapA00, this.A05);
        if (str != null && str.length() != 0) {
            mapA00.put("projection_type", str);
        }
        A0C(this, C0RG.A0s, mapA00);
    }

    public void A0N(InterfaceC56018RuO interfaceC56018RuO, QOV qov) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A09), "media_upload_batch_start");
        if (c62112rgA0A.isSampled()) {
            A0A(c62112rgA0A, "app_state", A03(c62112rgA0A, this, qov));
            c62112rgA0A.A0E("funnel_event_enabled");
            c62112rgA0A.A7f("auto_retry_count", String.valueOf(A00(c62112rgA0A, this, interfaceC56018RuO)));
            A07(c62112rgA0A, interfaceC56018RuO);
            String strAth = interfaceC56018RuO.Ath();
            if (strAth != null && strAth.length() != 0) {
                c62112rgA0A.A7f("inspiration_type", strAth);
            }
            A08(c62112rgA0A, interfaceC56018RuO, interfaceC56018RuO.BMC());
            A09(c62112rgA0A, qov);
            A06(c62112rgA0A, this);
            A05(c62112rgA0A, this);
            c62112rgA0A.Beo();
        }
        this.A0K = A01(this).now();
    }

    public void A0O(InterfaceC56018RuO interfaceC56018RuO, QOV qov) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A09), "media_upload_batch_success");
        if (c62112rgA0A.isSampled()) {
            A0A(c62112rgA0A, "app_state", A03(c62112rgA0A, this, qov));
            c62112rgA0A.A7f("dt", String.valueOf(C53878Qhp.A00(A01(this).now() - this.A05)));
            c62112rgA0A.A0E("funnel_event_enabled");
            c62112rgA0A.A7f("auto_retry_count", String.valueOf(A00(c62112rgA0A, this, interfaceC56018RuO)));
            A07(c62112rgA0A, interfaceC56018RuO);
            String strAth = interfaceC56018RuO.Ath();
            if (strAth != null && strAth.length() != 0) {
                c62112rgA0A.A7f("inspiration_type", strAth);
            }
            A08(c62112rgA0A, interfaceC56018RuO, interfaceC56018RuO.BMC());
            A09(c62112rgA0A, qov);
            A06(c62112rgA0A, this);
            A05(c62112rgA0A, this);
            c62112rgA0A.Beo();
        }
    }

    public void A0P(InterfaceC56018RuO interfaceC56018RuO, QOV qov, int i) {
        HashMap mapA00 = qov.A00();
        A0B(this, interfaceC56018RuO, mapA00);
        AbstractC44810L6p.A1M("multi_success", mapA00, i);
        A0E(this, mapA00, this.A0K);
        A0C(this, C0RG.A10, mapA00);
    }

    public void A0Q(C53557QNx c53557QNx, QOV qov) {
        HashMap mapA00 = qov.A00();
        c53557QNx.A01(mapA00);
        A0E(this, mapA00, this.A03);
        A0C(this, C0RG.A13, mapA00);
    }

    public void A0R(C53557QNx c53557QNx, QOV qov) {
        HashMap mapA00 = qov.A00();
        c53557QNx.A01(mapA00);
        A0E(this, mapA00, this.A03);
        A0C(this, C0RG.A12, mapA00);
    }

    public void A0S(C53557QNx c53557QNx, QOV qov) {
        HashMap mapA00 = qov.A00();
        c53557QNx.A01(mapA00);
        A0C(this, C0RG.A11, mapA00);
        this.A03 = A01(this).now();
    }

    public void A0T(C53557QNx c53557QNx, QOV qov) {
        HashMap mapA00 = qov.A00();
        c53557QNx.A01(mapA00);
        A0E(this, mapA00, this.A03);
        A0C(this, C0RG.A14, mapA00);
    }

    public void A0U(QOV qov, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A09), "media_upload_cancel");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, qov.A06);
            c62112rgA0A.A7f("media_type", qov.A07);
            c62112rgA0A.A7f("source_type", qov.A04);
            c62112rgA0A.A7f("is_native_resizing", qov.A05);
            c62112rgA0A.A7f("asset_id", qov.A03);
            c62112rgA0A.A7f("dt", String.valueOf(C53878Qhp.A00(A01(this).now() - this.A05)));
            A0A(c62112rgA0A, "reachability_status", ((FbNetworkManager) C273418w.A0D(this.A0B)).A0F());
            c62112rgA0A.A0E("funnel_event_enabled");
            c62112rgA0A.A7f("creation_session_id", this.A0E);
            if (str != null && str.length() != 0) {
                c62112rgA0A.A7f("projection_type", str);
            }
            A09(c62112rgA0A, qov);
            A06(c62112rgA0A, this);
            A05(c62112rgA0A, this);
            c62112rgA0A.Beo();
        }
    }
}
