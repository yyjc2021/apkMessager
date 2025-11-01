package p000X;

import com.facebook.maps.ttrc.common.MapboxTTRC;

/* renamed from: X.Phi */
/* loaded from: classes10.dex */
public enum EnumC52238Phi {
    UNKNOWN("unknown_request"),
    STYLE("style_request"),
    SOURCE("source_request"),
    TILE("tile_url_request"),
    FONT("font_request"),
    SPRITE_JSON("sprite_image_request"),
    SPRITE_IMAGE("sprite_json_request"),
    /* JADX INFO: Fake field, exist only in values array */
    IMAGE("image_request");

    public static EnumC52238Phi[] A00 = values();
    public String markerName;

    /* renamed from: EF93 */
    EnumC52238Phi IMAGE;

    EnumC52238Phi(String str) {
        this.markerName = str;
    }

    public static EnumC52238Phi A00(int i) {
        if (i >= 0 && i < values().length) {
            return A00[i];
        }
        MapboxTTRC.sFbErrorReporter.DBR("MapboxTTRC", AbstractC10760Rg.A0i("Invalid URLCategory ordinal ", ". Do the Mapbox Resource Kind enums match URLCategory?", i));
        return UNKNOWN;
    }
}
