package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.messaging.analytics.navigation.NavigationLogs;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class N3U {
    public C0M4 A00;
    public NQE A01;

    public static void A00(N3U n3u, String str, Map map) {
        if (map == null) {
            map = AnonymousClass001.A0w();
        }
        NQE nqe = n3u.A01;
        Class cls = nqe.A09;
        String strA0c = cls == null ? null : AnonymousClass001.A0c(cls, NQE.A0D);
        if (Platform.stringIsNullOrEmpty(strA0c)) {
            strA0c = XplatRemoteAsset.UNKNOWN;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1735));
        if (c62112rgA0A.isSampled()) {
            LO8 lo8 = null;
            if (!map.isEmpty()) {
                LO8 lo82 = new LO8();
                lo82.A07("step", AnonymousClass001.A0c("step", map));
                lo82.A07(Property.SYMBOL_Z_ORDER_SOURCE, AnonymousClass001.A0c(Property.SYMBOL_Z_ORDER_SOURCE, map));
                lo82.A07(TraceFieldType.ErrorCode, AnonymousClass001.A0c(TraceFieldType.ErrorCode, map));
                lo82.A07("success", AnonymousClass001.A0c("success", map));
                lo82.A07("info", AnonymousClass001.A0c("info", map));
                String strA0c2 = AnonymousClass001.A0c("finished_nux_version", map);
                if (strA0c2 != null) {
                    try {
                        lo82.A06("finished_nux_version", C18O.A0c(strA0c2));
                    } catch (NumberFormatException unused) {
                        lo82.A06("finished_nux_version", null);
                    }
                }
                lo8 = lo82;
            }
            AbstractC22352AkD.A1D(c62112rgA0A, str);
            c62112rgA0A.A7f("milestone", strA0c);
            c62112rgA0A.A7f("flow", nqe.A0A);
            c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, nqe.A0C);
            c62112rgA0A.A7f("qp_id", nqe.A0B);
            c62112rgA0A.A7h(lo8, AbstractC93724aA.A00(289));
            c62112rgA0A.Beo();
        }
    }

    public void A01(FbUserSession fbUserSession, NavigationLogs navigationLogs) {
        ImmutableMap immutableMap = navigationLogs.A00;
        HashMap map = immutableMap != null ? new HashMap(immutableMap) : AnonymousClass001.A0w();
        NQE nqe = this.A01;
        map.put("flow", nqe.A0A);
        Class cls = nqe.A09;
        map.put("milestone", cls == null ? null : NQE.A0D.get(cls));
        ((C1SJ) this.A00.get()).A08(null, fbUserSession, "neue_nux", null, "neue", map);
    }

    public void A02(ServiceException serviceException, String str, Map map) {
        ApiErrorResult apiErrorResultA0A;
        if (map == null) {
            map = AnonymousClass001.A0w();
        } else if (map instanceof ImmutableMap) {
            map = new HashMap(map);
        }
        map.put("success", Boolean.toString(false));
        map.put(TraceFieldType.ErrorCode, serviceException.errorCode.toString());
        if (serviceException.errorCode == EnumC37701k2.API_ERROR && (apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException)) != null) {
            map.put("api_error_code", Integer.toString(apiErrorResultA0A.A00()));
        }
        A00(this, str, map);
    }

    public void A03(String str) {
        A00(this, str, null);
    }

    public void A04(String str, Map map) {
        if (map instanceof ImmutableMap) {
            map = new HashMap(map);
        }
        map.put("success", Boolean.toString(true));
        A00(this, str, map);
    }
}
