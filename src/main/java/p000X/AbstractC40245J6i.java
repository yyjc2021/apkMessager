package p000X;

import com.facebook.locationsharing.core.models.LocationSharingPresenterState;

/* renamed from: X.J6i */
/* loaded from: classes8.dex */
public abstract class AbstractC40245J6i {
    public final Object A00(Object obj) {
        Object locationSharingPresenterState;
        if (this instanceof C37741Hvt) {
            JYM jym = (JYM) obj;
            C24750yX.A0G(jym, 0);
            double d = jym.A00;
            double d2 = jym.A01;
            int i = jym.A04;
            String str = jym.A08;
            boolean z = jym.A0B;
            double d3 = jym.A02;
            double d4 = jym.A03;
            locationSharingPresenterState = new JYM(jym.A06, jym.A07, str, jym.A09, jym.A0A, d, d2, d3, d4, i, jym.A05, z);
        } else {
            LocationSharingPresenterState locationSharingPresenterState2 = (LocationSharingPresenterState) obj;
            C24750yX.A0G(locationSharingPresenterState2, 0);
            locationSharingPresenterState = new LocationSharingPresenterState(new C41638Jku(locationSharingPresenterState2));
        }
        return (locationSharingPresenterState == obj || !locationSharingPresenterState.equals(obj)) ? obj : locationSharingPresenterState;
    }
}
