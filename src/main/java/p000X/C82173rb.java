package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.UUID;

/* renamed from: X.3rb */
/* loaded from: classes3.dex */
public final class C82173rb {
    public final C17340kF A00;
    public final long A01;
    public final InterfaceC17960lN A02;

    public C82173rb() {
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        this.A02 = interfaceC17960lN;
        this.A01 = interfaceC17960lN.now();
        this.A00 = new C17340kF(250);
    }

    public static final String A00(C82173rb c82173rb, String str, String str2) {
        long jNow = c82173rb.A02.now() - c82173rb.A01;
        byte[] bytes = str2.getBytes(AnonymousClass062.A05);
        C24750yX.A0C(bytes);
        String string = UUID.nameUUIDFromBytes(bytes).toString();
        C24750yX.A0C(string);
        return AbstractC10760Rg.A0Y(string, jNow / LocationComponentOptions.STALE_STATE_DELAY_MS, str);
    }
}
