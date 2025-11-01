package p000X;

import android.os.Debug;
import com.facebook.common.dextricks.OdexSchemeArtXdex;

/* renamed from: X.507, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass507 implements InterfaceC161997i1 {
    @Override // p000X.InterfaceC161997i1
    public /* bridge */ /* synthetic */ C7N1 B0N() {
        Runtime runtime = Runtime.getRuntime();
        AnonymousClass506 anonymousClass506 = new AnonymousClass506();
        anonymousClass506.A01 = runtime.maxMemory() / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
        anonymousClass506.A00 = (runtime.totalMemory() - runtime.freeMemory()) / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
        anonymousClass506.A03 = Debug.getNativeHeapSize() / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
        anonymousClass506.A02 = Debug.getNativeHeapAllocatedSize() / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
        return anonymousClass506;
    }
}
