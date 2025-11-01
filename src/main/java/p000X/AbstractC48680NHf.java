package p000X;

import android.net.NetworkRequest;
import android.os.Build;
import java.util.ArrayList;

/* renamed from: X.NHf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48680NHf {
    public static final int[] A00 = {13, 15, 14};

    public static final int[] A00(NetworkRequest networkRequest) {
        C24750yX.A0G(networkRequest, 0);
        if (Build.VERSION.SDK_INT >= 31) {
            return N4C.A00(networkRequest);
        }
        int[] iArr = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        do {
            int i2 = iArr[i];
            if (networkRequest.hasCapability(i2)) {
                AnonymousClass001.A1J(arrayListA0t, i2);
            }
            i++;
        } while (i < 30);
        return AbstractC12100Xa.A18(arrayListA0t);
    }

    public static final int[] A01(NetworkRequest networkRequest) {
        C24750yX.A0G(networkRequest, 0);
        if (Build.VERSION.SDK_INT >= 31) {
            return N4C.A01(networkRequest);
        }
        int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        do {
            int i2 = iArr[i];
            if (networkRequest.hasTransport(i2)) {
                AnonymousClass001.A1J(arrayListA0t, i2);
            }
            i++;
        } while (i < 10);
        return AbstractC12100Xa.A18(arrayListA0t);
    }
}
