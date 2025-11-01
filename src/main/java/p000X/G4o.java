package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class G4o {
    public long A00;
    public C182788iw A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public static final void A00(G4o g4o, HashMap map, InterfaceC068108b interfaceC068108b) {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "720070872537015");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        C182788iw c182788iw = g4o.A01;
        interfaceC068108b.BUe(privacyContextNewPrivacyContextNative, null, null, Long.valueOf(c182788iw.now()), g4o.A05, Long.valueOf(c182788iw.now()), g4o.A02, null, map, Long.valueOf(g4o.A00), null, g4o.A04, g4o.A03, null);
    }
}
