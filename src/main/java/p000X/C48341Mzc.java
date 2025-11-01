package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Mzc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48341Mzc {
    public final /* synthetic */ NDY A00;
    public final /* synthetic */ Map A01;
    public final /* synthetic */ boolean A02;

    public C48341Mzc(NDY ndy, Map map, boolean z) {
        this.A02 = z;
        this.A00 = ndy;
        this.A01 = map;
    }

    public final void A00() {
        O6D o6d;
        if (this.A02) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00.A00), C18M.A00(2125));
            Map map = this.A01;
            if (c62112rgA0A.isSampled()) {
                Object obj = map.get("INTEGRITY_LOGGER");
                if (!(obj instanceof O6D) || (o6d = (O6D) obj) == null) {
                    return;
                }
                String str = o6d.originalUrl;
                if (str == null) {
                    str = "";
                }
                c62112rgA0A.A7f(AbstractC93724aA.A00(1467), str);
                c62112rgA0A.A7u("redirect_chain", C17700kr.A00);
                Set setUnmodifiableSet = Collections.unmodifiableSet(o6d._resourceDomains);
                C24750yX.A0C(setUnmodifiableSet);
                c62112rgA0A.A7u("request_domains", AbstractC12100Xa.A0j(setUnmodifiableSet));
                Set setUnmodifiableSet2 = Collections.unmodifiableSet(o6d._imagesUrl);
                C24750yX.A0C(setUnmodifiableSet2);
                c62112rgA0A.A7u("images_url", AbstractC12100Xa.A0j(setUnmodifiableSet2));
                c62112rgA0A.A5N("is_page_loaded", o6d.isPageLoaded);
                c62112rgA0A.A7f("sim_hash", o6d.simHash);
                c62112rgA0A.A7f("sim_hash_text", o6d.simHashText);
                c62112rgA0A.A7f("sim_hash_dom", o6d.simHashDOM);
                c62112rgA0A.A7f("ad_id", null);
                Map mapUnmodifiableMap = Collections.unmodifiableMap(o6d._imagesSizes);
                C24750yX.A0C(mapUnmodifiableMap);
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator itA12 = AnonymousClass001.A12(mapUnmodifiableMap);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    O6B o6b = (O6B) entryA13.getValue();
                    if (key != null && o6b != null) {
                        LOE loe = new LOE();
                        loe.A06(Property.ICON_TEXT_FIT_WIDTH, Long.valueOf(o6b.width));
                        loe.A06(Property.ICON_TEXT_FIT_HEIGHT, Long.valueOf(o6b.height));
                        linkedHashMapA10.put(key, loe);
                    }
                }
                c62112rgA0A.A6Z("images_sizes", linkedHashMapA10);
                Map map2 = o6d._originToSimHash;
                c62112rgA0A.A6Z("origin_to_sim_hash", map2 == null ? null : Collections.unmodifiableMap(map2));
                Map map3 = o6d._originToSimHashText;
                c62112rgA0A.A6Z("origin_to_sim_hash_text", map3 == null ? null : Collections.unmodifiableMap(map3));
                Map map4 = o6d._originToSimHashDOM;
                c62112rgA0A.A6Z("origin_to_sim_hash_dom", map4 == null ? null : Collections.unmodifiableMap(map4));
                String str2 = o6d.trackingCodes;
                if (str2 != null) {
                    c62112rgA0A.A7u("tracking_codes", C24750yX.A07(str2));
                }
                c62112rgA0A.Beo();
            }
        }
    }
}
