package p000X;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KEv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42626KEv implements InterfaceC55699Rn0 {
    public int A00;

    @Override // p000X.InterfaceC55699Rn0
    public int[] B70(List list) {
        C24750yX.A0G(list, 1);
        Object objMin = Collections.min(list, new C36851HeM((Function2) new HTW(this, 22), 2));
        C24750yX.A0C(objMin);
        return (int[]) objMin;
    }
}
