package p000X;

import android.provider.MediaStore;

/* renamed from: X.0Rt, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0Rt {
    public static final int A00() {
        if (AbstractC10870Rv.A01()) {
            return MediaStore.getPickImagesMaxLimit();
        }
        return Integer.MAX_VALUE;
    }
}
