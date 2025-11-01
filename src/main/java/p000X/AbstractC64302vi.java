package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.LruCache;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.nts.TasosInterface;
import com.facebook.traffic.nts.tasos.bwemanager.BWEManagerV2;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.2vi */
/* loaded from: classes2.dex */
public abstract class AbstractC64302vi implements InterfaceC44428KwW {
    public final LruCache A00;
    public final InterfaceC76083eT A01;
    public final InterfaceC165027nD A02;
    public final C2FM A03 = (C2FM) C272118f.A01(66019);
    public final AbstractC1519879f A04;
    public final InterfaceC163357kK A05;
    public final C54Y A06;

    public AbstractC64302vi(LruCache lruCache, AbstractC1519879f abstractC1519879f) {
        this.A00 = lruCache;
        this.A02 = abstractC1519879f;
        this.A04 = abstractC1519879f;
        this.A06 = abstractC1519879f.B8H();
        C54X c54x = (C54X) abstractC1519879f;
        this.A01 = (InterfaceC76083eT) C273418w.A0D(c54x.A01);
        this.A05 = (InterfaceC163357kK) C273418w.A0D(c54x.A04);
    }

    private final void A00(C5M5 c5m5, String str) {
        if (!this.A02.Awu() || str == null) {
            return;
        }
        Object obj = this.A00.get(str);
        c5m5.A01("previousSuccessfulLoadCount", ((Number) (obj != null ? obj : 0L)).longValue());
    }

    public final Integer A07(int i) {
        InterfaceC165027nD interfaceC165027nD = this.A02;
        return (interfaceC165027nD.BV4(i) || this.A06.A00.sampleRateForMarker(i) > 0) ? C0RG.A0C : interfaceC165027nD.BcM() ? C0RG.A01 : C0RG.A00;
    }

    public final String A08(C111725Lp c111725Lp) {
        if (c111725Lp == null) {
            return null;
        }
        if (!this.A02.DJx()) {
            Uri uriA00 = C5M6.A00(c111725Lp);
            if (uriA00 == null) {
                return null;
            }
            return C5M8.A00(C0CU.A00(uriA00).toString());
        }
        Map map = c111725Lp.A0E;
        Object obj = (map == null && (map = c111725Lp.A0F) == null && (map = c111725Lp.A0G) == null) ? null : map.get("custom_uri_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x027b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A09(C111725Lp c111725Lp, AbstractC1519879f abstractC1519879f, C5M5 c5m5, String str) {
        Map map;
        Object obj;
        Map map2;
        Object obj2;
        Map map3;
        TasosInterface tasosInterface;
        BWEManagerV2 bWEManager;
        Long bandwidthEstimate;
        InterfaceC162197iL interfaceC162197iL;
        String string;
        String string2;
        Object obj3;
        Object obj4;
        InterfaceC84623wX interfaceC84623wX;
        AnonymousClass432 anonymousClass432;
        String str2;
        String path;
        Map map4;
        Uri uriA00;
        if (c111725Lp != null) {
            C5M6 c5m6 = C5M6.A00;
            c5m5.A00("viewWidth", c111725Lp.A01);
            c5m5.A00("viewHeight", c111725Lp.A00);
            Object obj5 = c111725Lp.A08;
            String strAjd = obj5 instanceof InterfaceC84623wX ? ((InterfaceC84623wX) obj5).Ajd() : String.valueOf(obj5);
            C24750yX.A0E(strAjd);
            c5m5.A03("scaleType", strAjd);
            if (c111725Lp.A04 != null) {
                c5m5.A00.annotate("fpX", r0.floatValue());
            }
            if (c111725Lp.A05 != null) {
                c5m5.A00.annotate("fpY", r0.floatValue());
            }
            c5m6.A09(c111725Lp, this.A05, c5m5, abstractC1519879f.A02());
            c5m6.A0A(c111725Lp, c5m5);
            if (str != null) {
                InterfaceC165027nD interfaceC165027nD = this.A02;
                if (interfaceC165027nD.AZ9()) {
                    boolean zA0C = c5m6.A0C(c111725Lp);
                    String str3 = TraceFieldType.Uri;
                    if (!zA0C) {
                        C2FM c2fm = this.A03;
                        Map map5 = c111725Lp.A0E;
                        if (map5 != null) {
                            Object obj6 = map5.get("image_source_extras");
                            if (!(obj6 instanceof Map) || (map4 = (Map) obj6) == null) {
                                map4 = c111725Lp.A0G;
                            }
                            if (c2fm.A01(map4)) {
                                c5m5.A03(TraceFieldType.Uri, c2fm.A00(C5M6.A00(c111725Lp)));
                                Uri uri = c111725Lp.A03;
                                if (uri != null) {
                                    c5m5.A03("smartOriginalUrl", c2fm.A00(uri));
                                }
                                if (interfaceC165027nD.Awy() && (uriA00 = C5M6.A00(c111725Lp)) != null && (string = uriA00.getHost()) != null) {
                                    str3 = ConstantsKt.DEVICE_ID_HOST;
                                    c5m5.A03(str3, string);
                                }
                            } else if (interfaceC165027nD.AZA()) {
                                Uri uriA002 = C5M6.A00(c111725Lp);
                                String string3 = uriA002 != null ? C18O.A0Y(uriA002).toString() : null;
                                c5m5.A03(str3, string3);
                            }
                        }
                    }
                }
                A00(c5m5, str);
                Uri uriA003 = C5M6.A00(c111725Lp);
                boolean z = false;
                if (uriA003 != null && (path = uriA003.getPath()) != null && C24750yX.A0W("/v/t", 1, path)) {
                    z = true;
                }
                c5m5.A04("isInternalCdnUrl", z);
            }
            InterfaceC165027nD interfaceC165027nD2 = this.A02;
            if (interfaceC165027nD2.Awt()) {
                c5m5.A04("encrypted-data", c5m6.A0C(c111725Lp));
            }
            Map map6 = c111725Lp.A0F;
            if (map6 != null) {
                c5m5.A03("format", C18O.A0m("image_format", map6));
                c5m5.A03("bitmapConfig", C18O.A0m("bitmap_config", map6));
                c5m5.A03("encodedSize", C18O.A0m("encoded_size", map6));
                c5m5.A03("encodedWidth", C18O.A0m("encoded_width", map6));
                c5m5.A03("encodedHeight", C18O.A0m("encoded_height", map6));
                Iterator itA12 = AnonymousClass001.A12(map6);
                while (itA12.hasNext()) {
                    Map.Entry entry = (Map.Entry) itA12.next();
                    String str4 = (String) entry.getKey();
                    Object value = entry.getValue();
                    int iHashCode = str4.hashCode();
                    if (iHashCode != -1179799999) {
                        if (iHashCode != 1173385771) {
                            if (iHashCode == 2139751201 && str4.equals("stored_image_has_gain_map")) {
                                str2 = "stored-image-has-gain-map";
                                c5m5.A03(str2, value.toString());
                            }
                        } else if (str4.equals("fetched_image_has_gain_map")) {
                            str2 = "fetched-image-has-gain-map";
                            c5m5.A03(str2, value.toString());
                        }
                    } else if (str4.equals("is_HDR")) {
                        str2 = "is-hdr";
                        c5m5.A03(str2, value.toString());
                    }
                }
            }
            boolean zBfx = interfaceC165027nD2.Bfx();
            Object obj7 = c111725Lp.A0A;
            Object obj8 = null;
            if (obj7 instanceof InterfaceC161407h4) {
                obj8 = obj7;
                if (obj7 != null) {
                    c5m5.A03("smartFetchStrategy", obj7.toString());
                }
            }
            Object obj9 = c111725Lp.A0B;
            if (obj9 != null) {
                c5m5.A03("smartModResult", obj9.toString());
            }
            if (zBfx) {
                if (obj8 instanceof EnumC1076753u) {
                    int i = c111725Lp.A01;
                    int i2 = c111725Lp.A00;
                    Uri uriA004 = C5M6.A00(c111725Lp);
                    Object obj10 = c111725Lp.A08;
                    if ((obj10 instanceof InterfaceC84623wX) && (interfaceC84623wX = (InterfaceC84623wX) obj10) != null) {
                        Object obj11 = c111725Lp.A09;
                        if (!(obj11 instanceof AnonymousClass432) || (anonymousClass432 = (AnonymousClass432) obj11) == null) {
                            anonymousClass432 = AnonymousClass432.A02;
                        }
                        c5m5.A04("smartIsBestSizeUrl", C24750yX.areEqual(uriA004, C2CW.A00.AD7(uriA004, new C1075553i(interfaceC84623wX, anonymousClass432, i, i2))));
                    }
                } else if (!(obj8 instanceof C1076853v) && !(obj8 instanceof EnumC1076653t) && obj8 != null) {
                    throw C18N.A16();
                }
            }
            Object obj12 = c111725Lp.A09;
            if (!(obj12 instanceof AnonymousClass432) || obj12 == null) {
                obj12 = AnonymousClass432.A02;
            }
            c5m5.A03("smartSizingHint", obj12.toString());
            Map map7 = c111725Lp.A0E;
            if (map7 != null && (obj4 = map7.get("smart_adaptive")) != null) {
                c5m5.A03("smartAdaptive", obj4.toString());
            }
            Map map8 = c111725Lp.A0E;
            if (map8 != null && (obj3 = map8.get("smart_variation")) != null) {
                c5m5.A03("smartVariation", obj3.toString());
            }
            Map map9 = c111725Lp.A0E;
            if (((map9 != null && (obj = map9.get("smart_query")) != null) || ((map = c111725Lp.A0F) != null && (obj = map.get("smart_query")) != null)) && (string2 = obj.toString()) != null) {
                c5m5.A03("smartQuery", string2);
            }
            Map map10 = c111725Lp.A0E;
            if (((map10 != null && (obj2 = map10.get("smart_aiq")) != null) || ((map2 = c111725Lp.A0F) != null && (obj2 = map2.get("smart_aiq")) != null)) && (string = obj2.toString()) != null) {
                c5m5.A03("smartAiq", string);
            }
            Map map11 = c111725Lp.A0E;
            if (map11 != null) {
                Object obj13 = map11.get("image_source_extras");
                if (!(obj13 instanceof Map) || (map3 = (Map) obj13) == null) {
                    map3 = c111725Lp.A0G;
                }
            }
            if (map3 != null) {
                Iterator it = C6F2.A00.iterator();
                while (it.hasNext()) {
                    C5M6.A07(c5m5, (String) it.next(), map3);
                }
                if (interfaceC165027nD2.Awx()) {
                    C5M6.A07(c5m5, "thread_fbid", map3);
                    C5M6.A07(c5m5, "consistent_thread_fbid", map3);
                }
                Object obj14 = c111725Lp.A07;
                String strAei = null;
                if ((obj14 instanceof InterfaceC162197iL) && (interfaceC162197iL = (InterfaceC162197iL) obj14) != null) {
                    strAei = interfaceC162197iL.Aei();
                }
                c5m5.A03("imageSourceType", strAei);
                InterfaceC76083eT interfaceC76083eT = this.A01;
                if (interfaceC76083eT != null) {
                    interfaceC76083eT.A8g(c5m5, map3);
                }
            }
            if (!interfaceC165027nD2.D7M() || (tasosInterface = TasosInterface.Companion._instance) == null || (bWEManager = tasosInterface.getBWEManager()) == null || (bandwidthEstimate = bWEManager.getFbImageEstimateSnapshot().getBandwidthEstimate()) == null) {
                return;
            }
            c5m5.A01("bwe", bandwidthEstimate.longValue());
        }
    }

    public final void A0A(C111815Ly c111815Ly, AbstractC1519879f abstractC1519879f, C5M5 c5m5) {
        C111725Lp c111725Lp = c111815Ly.A07;
        if (c111725Lp != null) {
            C5M6.A00.A09(c111725Lp, this.A05, c5m5, abstractC1519879f.A02());
            c5m5.A00("viewWidth", c111725Lp.A01);
            c5m5.A00("viewHeight", c111725Lp.A00);
            A00(c5m5, A08(c111725Lp));
        }
    }

    public final void A0B(C111815Ly c111815Ly, C5M5 c5m5) {
        Integer num;
        if (!this.A02.Awq() || (num = c111815Ly.A08) == null) {
            return;
        }
        c5m5.A00("screenDensity", num.intValue());
    }

    public final void A0C(C5M5 c5m5) {
        DisplayMetrics displayMetrics;
        if (this.A02.Awq()) {
            Context contextA0H = C18P.A0H();
            C24750yX.A0C(contextA0H);
            Resources resources = contextA0H.getResources();
            if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
                return;
            }
            c5m5.A00("screenWidth", displayMetrics.widthPixels);
            c5m5.A00("screenHeight", displayMetrics.heightPixels);
            c5m5.A00("screenDensity", displayMetrics.densityDpi);
        }
    }

    public final void A0D(String str) {
        LruCache lruCache = this.A00;
        Object objA0Z = C18O.A0Z();
        Object obj = lruCache.get(str);
        if (obj != null) {
            objA0Z = obj;
        }
        lruCache.put(str, Long.valueOf(AnonymousClass001.A07(objA0Z) + 1));
    }

    public final boolean A0E(C111815Ly c111815Ly) {
        C111725Lp c111725Lp;
        return this.A02.BZ0() && (c111725Lp = c111815Ly.A07) != null && c111725Lp.A0I;
    }
}
