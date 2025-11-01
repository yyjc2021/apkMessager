package p000X;

import android.util.Base64;

/* renamed from: X.SjF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57228SjF {
    public final String toString() {
        SRC src = (SRC) this;
        String str = src.A01;
        SU6 su6 = src.A00;
        byte[] bArr = src.A02;
        return String.format("TransportContext(%s, %s, %s)", str, su6, bArr == null ? "" : Base64.encodeToString(bArr, 2));
    }
}
