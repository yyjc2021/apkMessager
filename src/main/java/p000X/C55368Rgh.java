package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Rgh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55368Rgh extends C0RQ implements Function2 {
    public static final C55368Rgh A00 = new C55368Rgh();

    public C55368Rgh() {
        super(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        long j = ((C53778Qax) obj).A00;
        long j2 = ((C53778Qax) obj2).A00;
        return Integer.valueOf((int) (j < j2 ? -1 : C18O.A1T((j > j2 ? 1 : (j == j2 ? 0 : -1)))));
    }
}
