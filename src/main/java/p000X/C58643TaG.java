package p000X;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TaG, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58643TaG implements UE2 {
    public final L0E A00 = new ParcelableSnapshotMutableFloatState(1.0f);

    @Override // p000X.UE2
    public float BBl() {
        return this.A00.Ap9();
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public Object fold(Object obj, Function2 function2) {
        return AbstractC56225RyY.A0u(obj, this, function2);
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public C0LZ get(C0LO c0lo) {
        return C0AQ.A00(this, c0lo);
    }

    @Override // p000X.C0LZ
    public /* synthetic */ C0LO getKey() {
        return UE2.A00;
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public InterfaceC09530Lf minusKey(C0LO c0lo) {
        return C0AQ.A01(this, c0lo);
    }

    @Override // p000X.InterfaceC09530Lf
    public InterfaceC09530Lf plus(InterfaceC09530Lf interfaceC09530Lf) {
        return C0AQ.A02(this, interfaceC09530Lf);
    }
}
