package p000X;

import android.net.NetworkInfo;

/* renamed from: X.SnY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57452SnY {
    public static Integer A00(NetworkInfo networkInfo) {
        if (networkInfo != null) {
            boolean zIsConnected = networkInfo.isConnected();
            int type = networkInfo.getType();
            if (zIsConnected) {
                if (type != 0) {
                    if (type == 1) {
                        return C0RG.A01;
                    }
                    if (type != 6) {
                        return C0RG.A0N;
                    }
                }
                return C0RG.A0C;
            }
        }
        return C0RG.A00;
    }
}
