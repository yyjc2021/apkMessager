package p000X;

import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function0;

/* renamed from: X.TDi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58403TDi {
    public long A00;
    public long A01;
    public AbstractC57330SlU A02;
    public final long A03;
    public final InterfaceC60042U5c A04;
    public final MutableState A05;
    public final MutableState A06;
    public final Function0 A07;
    public final Object A08;

    public C58403TDi(AbstractC57330SlU abstractC57330SlU, InterfaceC60042U5c interfaceC60042U5c, Object obj, Object obj2, Function0 function0, long j, long j2) {
        this.A04 = interfaceC60042U5c;
        this.A08 = obj2;
        this.A03 = j2;
        this.A07 = function0;
        C58616TZp c58616TZp = C58616TZp.A00;
        this.A06 = AbstractC58634Ta7.A02(c58616TZp, obj, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        this.A02 = THY.A00(abstractC57330SlU);
        this.A01 = j;
        this.A00 = Long.MIN_VALUE;
        this.A05 = AbstractC58634Ta7.A02(c58616TZp, true, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
    }
}
