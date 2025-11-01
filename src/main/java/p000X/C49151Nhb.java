package p000X;

import com.google.common.collect.RegularImmutableSet;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;

/* renamed from: X.Nhb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49151Nhb implements InterfaceC163477kW {
    public int A00;
    public Boolean A01;
    public Boolean A02;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public final C273418w A09 = C273518x.A00(131190);
    public Integer A03 = C0RG.A00;

    @Override // p000X.InterfaceC163477kW
    public C7YZ AXp(NE8 ne8) {
        String str;
        HashMap mapA0w = AnonymousClass001.A0w();
        String str2 = this.A06;
        if (str2 != null) {
            mapA0w.put("game_id", str2);
        }
        String str3 = this.A04;
        if (str3 != null) {
            mapA0w.put("entrypoint", str3);
        }
        String str4 = this.A07;
        if (str4 != null) {
            mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, str4);
        }
        Boolean bool = this.A02;
        if (bool != null) {
            mapA0w.put("is_cloud_initially", String.valueOf(bool.booleanValue()));
        }
        Boolean bool2 = this.A01;
        if (bool2 != null) {
            mapA0w.put("is_cloud_after_fetch", String.valueOf(bool2.booleanValue()));
        }
        String str5 = this.A05;
        if (str5 != null) {
            mapA0w.put("games_funnel_instance_id", str5);
        }
        switch (this.A03.intValue()) {
            case 0:
                str = "initial";
                break;
            case 1:
                str = "loading";
                break;
            case 2:
                str = "ready";
                break;
            default:
                str = "playing";
                break;
        }
        mapA0w.put("game_state", str);
        mapA0w.put("game_loading_percentage", String.valueOf(this.A00 / 100.0d));
        return new C7YZ(RegularImmutableSet.A05, null, mapA0w);
    }

    @Override // p000X.InterfaceC163477kW
    public String getName() {
        return "INSTANT_GAME_PLAYER";
    }
}
