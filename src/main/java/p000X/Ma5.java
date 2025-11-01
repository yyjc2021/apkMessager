package p000X;

import android.net.NetworkRequest;
import android.util.Log;

/* loaded from: classes9.dex */
public abstract class Ma5 {
    public static final NetworkRequest A00(int[] iArr, int[] iArr2) {
        C24750yX.A0I(iArr, iArr2);
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i : iArr) {
            try {
                builder.addCapability(i);
            } catch (IllegalArgumentException e) {
                C101804pE.A01();
                Log.w(C101794pD.A01, AbstractC10760Rg.A0R("Ignoring adding capability '", '\'', i), e);
            }
        }
        int[] iArr3 = AbstractC48680NHf.A00;
        for (int i2 = 0; i2 < 3; i2++) {
            int i3 = iArr3[i2];
            if (!AbstractC061004r.A0J(iArr, i3)) {
                try {
                    builder.removeCapability(i3);
                } catch (IllegalArgumentException e2) {
                    C101804pE.A01();
                    Log.w(C101794pD.A01, AbstractC10760Rg.A0R("Ignoring removing default capability '", '\'', i3), e2);
                }
            }
        }
        for (int i4 : iArr2) {
            builder.addTransportType(i4);
        }
        NetworkRequest networkRequestBuild = builder.build();
        C24750yX.A0C(networkRequestBuild);
        return networkRequestBuild;
    }
}
