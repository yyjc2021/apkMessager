package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;

/* loaded from: classes10.dex */
public abstract /* synthetic */ class PxD {
    public static int A00(C8DN c8dn, int i) {
        if (c8dn != null) {
            int i2 = c8dn.A00;
            if ((i2 & 4096) != 0) {
                return i | 4096;
            }
            if ((i2 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                return i | EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
            }
            if ((i2 & 512) != 0) {
                return i | 512;
            }
            if ((i2 & 1024) != 0) {
                return i | 1024;
            }
            if ((i2 & 256) != 0) {
                return i | 256;
            }
        }
        return i;
    }
}
