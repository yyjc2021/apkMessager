package p000X;

import android.util.Pair;
import com.facebook.hyperthrift.HyperThriftBase;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class ENU {
    public static final HashMap A07 = AnonymousClass001.A0w();
    public String A00;
    public final C273418w A02 = C273518x.A00(131140);
    public final C273418w A01 = C273318u.A00(100713);
    public final C273418w A03 = C273318u.A00(98420);
    public final C273418w A04 = C273318u.A00(69058);
    public final C273418w A05 = C273318u.A00(100750);
    public final C273418w A06 = C273318u.A00(100712);

    public final void A00(AbstractC38141kx abstractC38141kx) {
        HashMap mapA0w;
        String str;
        String str2;
        byte[] bArrA02;
        Object objA00;
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("log_voip_msg_type"), null);
        boolean zEquals = "RING".equals(strA0J);
        if (zEquals || "DISMISS".equals(strA0J)) {
            AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("call_metadata");
            String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "trace_info", null);
            C0M4 c0m4 = this.A05.A00;
            AbstractC38141kx abstractC38141kxA00 = ((ENL) c0m4.get()).A00(abstractC38141kx, null, strA0q);
            if (abstractC38141kxA00 == null || (bArrA02 = ((ENL) c0m4.get()).A02(abstractC38141kxA00, strA0q)) == null) {
                mapA0w = AnonymousClass001.A0w();
            } else {
                mapA0w = AnonymousClass001.A0w();
                C44923LCq c44923LCq = ((ENR) C273418w.A0D(this.A06)).A00;
                String strA00 = AbstractC56223RyW.A00(9);
                String strA002 = AbstractC56223RyW.A00(33);
                C58982lI c58982lI = C58972lH.A02;
                C59112li c59112li = new C59112li(new C58972lH(new ByteArrayInputStream(bArrA02)), -1L, -1L);
                C51281OpF c51281OpF = c44923LCq.A00;
                Pair pair = new Pair(c51281OpF.A00(c59112li, strA00), c51281OpF.A00(c59112li, strA002));
                HyperThriftBase hyperThriftBase = (HyperThriftBase) pair.first;
                HyperThriftBase hyperThriftBase2 = (HyperThriftBase) pair.second;
                if (hyperThriftBase != null) {
                    Object objA002 = hyperThriftBase.A00(16);
                    if (objA002 != null) {
                        mapA0w.put("id", objA002);
                    }
                    Object objA003 = hyperThriftBase.A00(4);
                    if (objA003 != null) {
                        mapA0w.put("call_id", objA003);
                    }
                }
                if (hyperThriftBase2 != null) {
                    HyperThriftBase hyperThriftBase3 = (HyperThriftBase) hyperThriftBase2.A00(6);
                    if ((hyperThriftBase3 != null ? hyperThriftBase3.A00(0) : null) != null) {
                        mapA0w.put(TraceFieldType.MsgType, "RING");
                        HyperThriftBase hyperThriftBase4 = (HyperThriftBase) hyperThriftBase2.A00(6);
                        if (hyperThriftBase4 != null && (objA00 = hyperThriftBase4.A00(0)) != null) {
                            mapA0w.put("caller_id", objA00);
                        }
                    } else if (hyperThriftBase2.A00(8) != null) {
                        mapA0w.put(TraceFieldType.MsgType, "DISMISS");
                    }
                }
            }
            String str3 = (String) mapA0w.get("id");
            mapA0w.get("caller_id");
            ENS ens = (ENS) C273418w.A0D(this.A01);
            if (str3 == null || str3.length() == 0) {
                str = null;
            } else {
                Iterator itA14 = ECH.A14((InterfaceC36412HRm) C273418w.A0D(ens.A00));
                while (itA14.hasNext()) {
                    MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) itA14.next();
                    if (messengerAccountInfo.A0D && str3.equals(messengerAccountInfo.A0A)) {
                        str = messengerAccountInfo.A05;
                        break;
                    }
                }
                str = null;
            }
            Object obj = mapA0w.get("call_id");
            if (zEquals) {
                String str4 = this.A00;
                if (str4 != null && str4.equals(obj)) {
                    return;
                } else {
                    this.A00 = (String) obj;
                }
            }
            if (abstractC38141kxA0G != null) {
                try {
                    AbstractC38141kx abstractC38141kxA0F = ((C47P) C273418w.A0D(this.A03)).A0F(abstractC38141kxA0G.A0L());
                    C0FA.A0J(abstractC38141kxA0F.A0G("caller_name"), null);
                    C0FA.A0J(abstractC38141kxA0F.A0G("caller_profile"), null);
                } catch (IOException e) {
                    C18960nH.A0J("PageRtcDataHandler", "Ignoring invalid metadata payload.", e);
                }
            }
            if (str == null || str.length() == 0 || str3 == null || str3.length() == 0) {
                return;
            }
            String str5 = (String) obj;
            Integer num = ((C02S) C273418w.A0D(this.A02)).A02 != C02P.A0Q ? C0RG.A00 : C0RG.A0u;
            C187478rr c187478rr = (C187478rr) C273418w.A0D(this.A04);
            if (C187478rr.A01(c187478rr)) {
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c187478rr.A00), C18M.A00(1972));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("page_id", str3);
                    c62112rgA0A.A7f("call_id", C187478rr.A00(c187478rr, str5));
                    switch (num.intValue()) {
                        case 0:
                            str2 = "NOT_MESSENGER";
                            break;
                        case 1:
                        case 3:
                        default:
                            str2 = "GI_EXPERIMENT";
                            break;
                        case 2:
                            str2 = "LOGGED_IN_AS_PAGE";
                            break;
                        case 4:
                            str2 = "DEVICE_NOTIFICATION_DISABLED";
                            break;
                    }
                    c62112rgA0A.A7f("notification_blocked_reason", str2);
                    c62112rgA0A.A7f("action", strA0J);
                    c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, "push_mws");
                    c62112rgA0A.Beo();
                }
            }
        }
    }
}
