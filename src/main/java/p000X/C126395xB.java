package p000X;

import com.facebook.common.util.TriState;
import com.facebook.push.constants.PushProperty;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;

/* renamed from: X.5xB */
/* loaded from: classes4.dex */
public final class C126395xB {
    public final EnumC89274Ei A00(C1GO c1go, C40351pV c40351pV, PushProperty pushProperty) {
        C24750yX.A0G(c1go, 2);
        C24750yX.A0G(c40351pV, 3);
        if (!c1go.A0J()) {
            return EnumC89274Ei.A05;
        }
        if (!c1go.A0M(10000L)) {
            return c1go.A0M(LocationComponentOptions.STALE_STATE_DELAY_MS) ? EnumC89274Ei.A03 : EnumC89274Ei.A04;
        }
        EnumC89274Ei enumC89274Ei = EnumC89274Ei.A02;
        return (c1go.A09() >= 4000 || c1go.A0E() == TriState.NO) ? enumC89274Ei : (EnumC110885Ia.A0M == pushProperty.A04 && C18N.A1X(C1CO.A08(), 36314073043247174L)) ? enumC89274Ei : EnumC89274Ei.A06;
    }
}
