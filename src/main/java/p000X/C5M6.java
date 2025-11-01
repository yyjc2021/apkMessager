package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.5M6 */
/* loaded from: classes4.dex */
public final class C5M6 {
    public static final C5M6 A00 = new C5M6();

    public static final Uri A00(C111725Lp c111725Lp) {
        Map map = c111725Lp.A0E;
        Object obj = (map == null && (map = c111725Lp.A0F) == null && (map = c111725Lp.A0G) == null) ? null : map.get("uri_source");
        if (obj instanceof Uri) {
            return (Uri) obj;
        }
        return null;
    }

    public static final CallerContext A01(C111815Ly c111815Ly) {
        Object obj = c111815Ly.A0E;
        if (obj instanceof CallerContext) {
            return (CallerContext) obj;
        }
        return null;
    }

    public static final String A02(C111725Lp c111725Lp) {
        Map map;
        Object obj;
        String string;
        return (c111725Lp == null || (map = c111725Lp.A0E) == null || (obj = map.get("origin")) == null || (string = obj.toString()) == null) ? "memory_bitmap" : string;
    }

    public static final void A03(C111815Ly c111815Ly, C5M5 c5m5) {
        String str;
        c5m5.A00("schema_ver", 111);
        c5m5.A03("cid", c111815Ly.A0J);
        C111725Lp c111725Lp = c111815Ly.A07;
        if (c111725Lp != null && (str = c111725Lp.A0C) != null) {
            c5m5.A03("uiFramework", str);
        }
        if (c111815Ly.A0A != C0RG.A00) {
            c5m5.A04("vito_cfg_sf", false);
            c5m5.A04("vito_cfg_fallback", false);
        } else {
            HTa hTaA00 = C1075053c.A00();
            c5m5.A04("vito_cfg_sf", hTaA00.A0E());
            c5m5.A04("vito_cfg_fallback", hTaA00.A0F());
        }
    }

    public static final void A04(C111815Ly c111815Ly, C5M5 c5m5) {
        C4LF c4lf;
        Object obj = c111815Ly.A0F;
        if (!(obj instanceof C4LF) || (c4lf = (C4LF) obj) == null) {
            return;
        }
        c5m5.A00("imageWidth", c4lf.getWidth());
        c5m5.A00("imageHeight", c4lf.getHeight());
    }

    public static final void A05(C111815Ly c111815Ly, C5M5 c5m5) {
        String str = c111815Ly.A0K;
        if (str != null) {
            c5m5.A03("failureThrowable", str);
        }
        String str2 = c111815Ly.A0L;
        if (str2 != null) {
            c5m5.A03("failureStacktrace", str2);
        }
        Integer num = c111815Ly.A09;
        if (num != null) {
            c5m5.A00("failureStatusCode", num.intValue());
        }
    }

    public static final void A06(C5M5 c5m5, Long l, String str, String str2) {
        if (str != null) {
            c5m5.A03("mountSurface", str);
        }
        if (str2 != null) {
            c5m5.A03("mountSubsurface", str2);
        }
        if (l != null) {
            c5m5.A01("msSinceLastNavigation", l.longValue());
        }
    }

    public static final void A07(C5M5 c5m5, String str, Map map) {
        C24750yX.A0G(str, 2);
        Object obj = map.get(str);
        if (obj != null) {
            c5m5.A03(str, obj.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A08(String str) {
        int i;
        if (str.endsWith("tam-attachment")) {
            int iHashCode = str.hashCode();
            if (iHashCode != -955837427) {
                if (iHashCode != -450419724) {
                    i = iHashCode == 282575778 ? 1154 : 1160;
                }
                if (str.equals(C18M.A00(i))) {
                    return true;
                }
            } else if (str.equals(C18M.A00(1132))) {
            }
        }
        return false;
    }

    public final void A09(C111725Lp c111725Lp, InterfaceC163357kK interfaceC163357kK, C5M5 c5m5, String str) {
        String host;
        Map map = c111725Lp.A0E;
        if (map != null) {
            str = C18O.A0m("origin_sub", map);
        }
        c5m5.A03("origin", A02(c111725Lp));
        c5m5.A03("originSub", str);
        Uri uriA00 = A00(c111725Lp);
        if (uriA00 != null) {
            Uri uri = C0CP.A00;
            if (AnonymousClass001.A1Q(uriA00, DGWRegionHintManager.SERVICE_KEY_MSYS) && (host = uriA00.getHost()) != null && A08(host) && C24750yX.areEqual(uriA00.getQueryParameter("is_decouple_tam"), "true")) {
                c5m5.A04("is_decouple_tam", true);
                if (interfaceC163357kK != null) {
                    interfaceC163357kK.BjQ(A00(c111725Lp), c5m5);
                }
            }
        }
    }

    public final void A0A(C111725Lp c111725Lp, C5M5 c5m5) {
        Map map = c111725Lp.A0E;
        if (map != null) {
            c5m5.A03("muxPrefetched", String.valueOf(map.get("started_as_prefetch")));
            c5m5.A03("muxEncodedCount", String.valueOf(map.get("multiplex_enc_cnt")));
            c5m5.A03("muxBitmapCount", String.valueOf(map.get("multiplex_bmp_cnt")));
            String strValueOf = String.valueOf(map.get("last_scan_num"));
            if (!ConstantsKt.CAMERA_ID_FRONT.equals(strValueOf)) {
                c5m5.A03("lastScanNum", strValueOf);
            }
            c5m5.A03("target-scan", String.valueOf(map.get("target_scan")));
            c5m5.A03("mp_resolution_code", String.valueOf(map.get("mp_resolution_code")));
            Object obj = map.get("mp_media_metadata");
            if (obj instanceof Map) {
                Iterator itA12 = AnonymousClass001.A12((Map) obj);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    c5m5.A03(AnonymousClass001.A0Z(entryA13.getKey(), "mp_", AnonymousClass001.A0k()), String.valueOf(entryA13.getValue()));
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void A0B(C111725Lp c111725Lp, C5M5 c5m5) {
        String str;
        if (c111725Lp != null) {
            A0A(c111725Lp, c5m5);
            Map map = c111725Lp.A0D;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    switch (str2.hashCode()) {
                        case -732121899:
                            if (str2.equals("is_carousel")) {
                                str = "is-carousel";
                                c5m5.A03(str, value.toString());
                                break;
                            } else {
                                break;
                            }
                        case -553259998:
                            if (str2.equals("cache_key")) {
                                str = "cache-key";
                                c5m5.A03(str, value.toString());
                                break;
                            } else {
                                break;
                            }
                        case -275128216:
                            if (str2.equals("bandwidth_kbps")) {
                                str = "bandwidth-kbps";
                                c5m5.A03(str, value.toString());
                                break;
                            } else {
                                break;
                            }
                        case -176996514:
                            if (str2.equals("is_video_cover")) {
                                str = "is-video-cover";
                                c5m5.A03(str, value.toString());
                                break;
                            } else {
                                break;
                            }
                        case 100490072:
                            if (str2.equals("is_ad")) {
                                str = "is-ad";
                                c5m5.A03(str, value.toString());
                                break;
                            } else {
                                break;
                            }
                        case 379539986:
                            if (str2.equals("cdn_content_type")) {
                                str = "cdn-content-type";
                                c5m5.A03(str, value.toString());
                                break;
                            } else {
                                break;
                            }
                        case 1158370304:
                            if (str2.equals("disk_cache_key")) {
                                str = "disk-cache-key";
                                c5m5.A03(str, value.toString());
                                break;
                            } else {
                                break;
                            }
                        case 1706771800:
                            if (str2.equals("component_tag")) {
                                str = FalcoACSProvider.TAG;
                                c5m5.A03(str, value.toString());
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
        }
    }

    public final boolean A0C(C111725Lp c111725Lp) {
        String host;
        Map map;
        Object obj;
        Uri uriA00 = A00(c111725Lp);
        if (uriA00 == null || (host = uriA00.getHost()) == null) {
            return false;
        }
        if (C0CP.A02(uriA00) || DGWRegionHintManager.SERVICE_KEY_MSYS.equals(uriA00.getScheme())) {
            return A08(host) || ((map = c111725Lp.A0G) != null && (obj = map.get("encrypted_thread")) != null && (obj instanceof Boolean) && AnonymousClass001.A1U(obj));
        }
        return false;
    }
}
