package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.tigon.iface.TigonRequest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.3zf */
/* loaded from: classes3.dex */
public final class C86123zf implements InterfaceC75963eF {
    public static final long A00(Map map, String str, long j) throws NumberFormatException {
        try {
            String strA0c = AnonymousClass001.A0c(str, map);
            if (strA0c == null) {
                return j;
            }
            j = Long.parseLong(strA0c);
            return j;
        } catch (NumberFormatException e) {
            AbstractC19000nL.A04("CommonUtils", "Failed to parse long field value", e);
            return j;
        }
    }

    @Override // p000X.InterfaceC75963eF
    public void Bh3(C86043zX c86043zX) throws NumberFormatException {
        long j;
        long j2;
        long j3;
        Map map;
        Object obj;
        C86133zg c86133zg = C86133zg.A04;
        AtomicBoolean atomicBoolean = c86133zg.A03;
        if (atomicBoolean.get()) {
            long jLongValue = -1;
            long jLongValue2 = -1;
            C86033zW c86033zW = c86043zX.A01;
            if (c86033zW != null) {
                jLongValue = c86033zW.A0F.longValue();
                jLongValue2 = c86033zW.A0E.longValue();
            }
            String str = c86043zX.A07;
            C85983zP c85983zP = c86043zX.A04;
            TigonRequest tigonRequest = c86043zX.A05;
            C18O.A1K(c85983zP, 0, tigonRequest);
            C85943zL c85943zL = (C85943zL) c85983zP.A00(AbstractC86003zR.A03);
            if (c85943zL == null) {
                synchronized (C86133zg.class) {
                    c86133zg.A00++;
                }
                return;
            }
            C85933zK c85933zK = (C85933zK) c85983zP.A00(AbstractC86003zR.A0C);
            if (c85933zK != null) {
                j = c85933zK.A03;
                j2 = c85933zK.A04;
                j3 = c85933zK.A02;
            } else {
                j = -1;
                j2 = -1;
                j3 = -1;
            }
            Map map2 = c85943zL.A01;
            int iA00 = C4MJ.A00(map2, TraceFieldType.StatusCode, -1);
            String strA0c = AnonymousClass001.A0c(AbstractC93724aA.A00(9), map2);
            HashMap mapA0w = null;
            if (str != null) {
                strA0c = strA0c == null ? str : AbstractC10760Rg.A0b(strA0c, str, ';');
            }
            C61622qr c61622qr = (C61622qr) tigonRequest.getLayerInformation(AbstractC61222q5.A02);
            if (c61622qr != null && (map = (Map) c61622qr.A00) != null && !map.isEmpty()) {
                mapA0w = AnonymousClass001.A0w();
                Iterator itA12 = AnonymousClass001.A12(C86133zg.A05);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    Object value = entryA13.getValue();
                    if (map.containsKey(key)) {
                        obj = map.get(key);
                    } else if (map.containsKey(value)) {
                        obj = map.get(value);
                    }
                    mapA0w.put(value, obj);
                }
            }
            long jA00 = A00(map2, AbstractC56223RyW.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), 0L);
            long jA002 = A00(map2, TraceFieldType.TTFB, 0L);
            long jA003 = A00(map2, TraceFieldType.TTLB, 0L);
            int iA002 = C4MJ.A00(map2, TraceFieldType.LocalPort, 0);
            String strUrl = tigonRequest.url();
            String strA0c2 = AnonymousClass001.A0c("request_friendly_name", map2);
            String strA0c3 = AnonymousClass001.A0c(TraceFieldType.RangeRequest, map2);
            int iA003 = C4MJ.A00(map2, TraceFieldType.ReqHeaderCompSize, 0);
            int iA004 = C4MJ.A00(map2, TraceFieldType.ReqBodySize, 0);
            int iA005 = C4MJ.A00(map2, TraceFieldType.RspHeaderCompSize, 0);
            int iA006 = C4MJ.A00(map2, TraceFieldType.RspBodyCompSize, 0);
            boolean zBooleanValue = false;
            String strA0c4 = AnonymousClass001.A0c(TraceFieldType.NewSession, map2);
            if (strA0c4 != null) {
                Boolean boolValueOf = Boolean.valueOf(strA0c4);
                C24750yX.A0C(boolValueOf);
                zBooleanValue = boolValueOf.booleanValue();
            }
            long jA004 = A00(map2, TraceFieldType.ServerRtx, 0L);
            long jA005 = A00(map2, TraceFieldType.ServerUpstreamLatency, 0L);
            long jA006 = A00(map2, AbstractC56223RyW.A00(145), 0L);
            long jA007 = A00(map2, AbstractC56223RyW.A00(169), 0L);
            String strA0c5 = AnonymousClass001.A0c(TraceFieldType.TransportType, map2);
            String strA0c6 = AnonymousClass001.A0c(TraceFieldType.QuicServerCID, map2);
            String strA0c7 = AnonymousClass001.A0c(TraceFieldType.QuicClientCID, map2);
            boolean zBooleanValue2 = false;
            String strA0c8 = AnonymousClass001.A0c(AbstractC56223RyW.A00(166), map2);
            if (strA0c8 != null) {
                Boolean boolValueOf2 = Boolean.valueOf(strA0c8);
                C24750yX.A0C(boolValueOf2);
                zBooleanValue2 = boolValueOf2.booleanValue();
            }
            TE3 te3 = new TE3(strA0c, strUrl, strA0c2, strA0c3, strA0c5, strA0c6, strA0c7, mapA0w, iA002, iA003, iA004, iA005, iA006, iA00, j, j, jA00, jA002, jA003, j2, j3, jA004, jA005, jA006, jA007, jLongValue, jLongValue2, A00(map2, AbstractC56223RyW.A00(159), -1L), zBooleanValue, zBooleanValue2);
            synchronized (C86133zg.class) {
                c86133zg.A01.add(te3);
                if (atomicBoolean.get()) {
                    Iterator it = c86133zg.A02.iterator();
                    if (it.hasNext()) {
                        it.next();
                        throw AnonymousClass001.A0R("requestResponseInfoAdded");
                    }
                }
            }
        }
    }
}
