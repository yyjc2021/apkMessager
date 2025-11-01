package p000X;

import org.json.JSONObject;

/* renamed from: X.3Iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70053Iz {
    public final C1S6 A00(JSONObject jSONObject) {
        C24750yX.A0G(jSONObject, 0);
        C50692Lg c50692LgA00 = C50692Lg.A00();
        long jOptLong = jSONObject.optLong("max_size", 0L);
        long jOptLong2 = jSONObject.optLong("max_size_low_space_bytes", 0L);
        long jOptLong3 = jSONObject.optLong("max_size_very_low_space_bytes", 0L);
        if (jOptLong <= 0 && jOptLong2 <= 0 && jOptLong3 <= 0) {
            return null;
        }
        c50692LgA00.A00 = jOptLong;
        c50692LgA00.A01 = jOptLong2;
        c50692LgA00.A02 = jOptLong3;
        c50692LgA00.A03 = jSONObject.optBoolean("delete_only_on_init", false);
        c50692LgA00.A04 = jSONObject.optBoolean("is_itemized", false);
        return c50692LgA00.A01();
    }
}
