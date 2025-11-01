package p000X;

import java.util.Map;

/* renamed from: X.Ohl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50965Ohl {
    public static final void A00(InterfaceC12540aG interfaceC12540aG, C51611OwH c51611OwH, C115415bo c115415bo, String str, String str2) {
        C24750yX.A0G(c115415bo, 1);
        if (c115415bo.mDebugEventEnabled) {
            C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, "media_playback_compound_debug");
            if (!c62112rgA0A.isSampled() || c51611OwH == null) {
                return;
            }
            c62112rgA0A.A7h(c51611OwH, "required_metadata");
            c62112rgA0A.A7f("log_category", str);
            c62112rgA0A.A7f("error_type", str2);
            c62112rgA0A.A7f("error_message", "");
            c62112rgA0A.Beo();
        }
    }

    public final String A01(C51611OwH c51611OwH, long j) {
        if (c51611OwH == null) {
            return "client_metadata_provider_missing";
        }
        Number numberA0Z = C18O.A0Z();
        Map map = c51611OwH.A00;
        C24750yX.A0C(map);
        if (!(map.containsKey("media_id") && (numberA0Z = (Number) map.get("media_id")) == null) && j == numberA0Z.longValue()) {
            return null;
        }
        return "client_media_id_mismatch";
    }
}
