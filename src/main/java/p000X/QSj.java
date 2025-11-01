package p000X;

import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes10.dex */
public abstract class QSj {
    public static final void A00(EnumC52201Pfj enumC52201Pfj, String str, String str2, String str3) {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C272118f.A01(16518), "fb_wearable_attribution_metrics");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "attribute_impression");
            c62112rgA0A.A5q(enumC52201Pfj.foaSurface, "surface");
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f("wearable_media_id", str);
            if (str2 == null) {
                str2 = "";
            }
            c62112rgA0A.A7f("surface_content_id", str2);
            if (str3 == null) {
                str3 = "";
            }
            c62112rgA0A.A7f("surface_content_author_id", str3);
            c62112rgA0A.A0E("is_enhanced");
            c62112rgA0A.Beo();
        }
    }

    public static final void A01(EnumC52201Pfj enumC52201Pfj, String str, String str2, String str3, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C272118f.A01(16518), "fb_wearable_attribution_metrics");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "attribute_click");
            c62112rgA0A.A5q(enumC52201Pfj.foaSurface, "surface");
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f("wearable_media_id", str);
            if (str2 == null) {
                str2 = "";
            }
            c62112rgA0A.A7f("surface_content_id", str2);
            if (str3 == null) {
                str3 = "";
            }
            c62112rgA0A.A7f("surface_content_author_id", str3);
            c62112rgA0A.A5N("is_enhanced", Boolean.valueOf(z));
            c62112rgA0A.Beo();
        }
    }
}
