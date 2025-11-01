package p000X;

import android.view.Surface;

/* renamed from: X.OtT, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51446OtT extends C51436OtJ {
    public final boolean isSurfaceValid;
    public final int surfaceIdentityHashCode;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C51446OtT(Surface surface, C116975eZ c116975eZ, Throwable th) {
        boolean z;
        super(c116975eZ, th);
        this.surfaceIdentityHashCode = System.identityHashCode(surface);
        if (surface != null) {
            z = surface.isValid();
        }
        this.isSurfaceValid = z;
    }
}
