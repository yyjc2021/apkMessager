package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Txp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59797Txp implements InterfaceC12750aj {
    public InterfaceC12750aj A00;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        InterfaceC60115U8q interfaceC60115U8q = (InterfaceC60115U8q) this.A00.get();
        HashMap mapA0w = AnonymousClass001.A0w();
        SU6 su6 = SU6.DEFAULT;
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            throw AnonymousClass001.A0R("Null flags");
        }
        if (!"".isEmpty()) {
            throw C18O.A0W("Missing required properties:", "");
        }
        SRE sre = new SRE();
        sre.A00 = LocationComponentOptions.STALE_STATE_DELAY_MS;
        sre.A01 = 86400000L;
        sre.A02 = setEmptySet;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapA0w.put(su6, sre);
        SU6 su62 = SU6.HIGHEST;
        Set setEmptySet2 = Collections.emptySet();
        if (setEmptySet2 == null) {
            throw AnonymousClass001.A0R("Null flags");
        }
        SRE sre2 = new SRE();
        sre2.A00 = 1000L;
        sre2.A01 = 86400000L;
        sre2.A02 = setEmptySet2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapA0w.put(su62, sre2);
        SU6 su63 = SU6.VERY_LOW;
        if (Collections.emptySet() == null) {
            throw AnonymousClass001.A0R("Null flags");
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(AnonymousClass001.A0y(new SU7[]{SU7.NETWORK_UNMETERED, SU7.DEVICE_IDLE}));
        if (setUnmodifiableSet == null) {
            throw AnonymousClass001.A0R("Null flags");
        }
        SRE sre3 = new SRE();
        sre3.A00 = 86400000L;
        sre3.A01 = 86400000L;
        sre3.A02 = setUnmodifiableSet;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapA0w.put(su63, sre3);
        if (interfaceC60115U8q == null) {
            throw AnonymousClass001.A0R("missing required property: clock");
        }
        if (mapA0w.keySet().size() < SU6.values().length) {
            throw AnonymousClass001.A0P("Not all priorities have been configured");
        }
        SRF srf = new SRF();
        srf.A00 = interfaceC60115U8q;
        srf.A01 = mapA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return srf;
    }
}
