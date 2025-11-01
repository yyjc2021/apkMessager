package p000X;

import android.content.res.Configuration;

/* loaded from: classes8.dex */
public abstract class JCP {
    public static final int A00(Configuration configuration, int i) {
        int iCeil;
        if (i != Integer.MAX_VALUE) {
            if (configuration.fontScale > 1.0f && (iCeil = (int) Math.ceil(i * r1)) > i) {
                return iCeil;
            }
        }
        return i;
    }
}
