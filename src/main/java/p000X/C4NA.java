package p000X;

import com.google.common.collect.ImmutableSortedMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Comparator;
import java.util.Map;

/* renamed from: X.4NA */
/* loaded from: classes3.dex */
public final class C4NA implements Comparator {

    /* renamed from: $t */
    public final int f358$t;
    public final Object A00;

    @NeverInline
    public C4NA(Object obj, int i) {
        this.f358$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00a2 A[PHI: r3 r6
      0x00a2: PHI (r3v1 java.lang.Integer) = (r3v0 java.lang.Integer), (r3v2 java.lang.Integer) binds: [B:58:0x0093, B:51:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r6v3 X.1eb) = (r6v2 X.1eb), (r6v4 X.1eb) binds: [B:58:0x0093, B:51:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Integer numValueOf;
        EnumC34711eb enumC34711eb;
        int iA00;
        switch (this.f358$t) {
            case 0:
                return ((C84343w1) obj).A01 - ((C84343w1) obj2).A01;
            case 1:
                EnumC34711eb enumC34711eb2 = (EnumC34711eb) obj;
                Object obj3 = this.A00;
                Boolean boolA0K = AnonymousClass001.A0K();
                numValueOf = Integer.valueOf(C24750yX.areEqual(obj3, boolA0K) ? C79273mJ.A04(enumC34711eb2) : C79273mJ.A00(enumC34711eb2));
                enumC34711eb = (EnumC34711eb) obj2;
                iA00 = !C24750yX.areEqual(obj3, boolA0K) ? C79273mJ.A00(enumC34711eb) : C79273mJ.A04(enumC34711eb);
                return C06B.A00(numValueOf, Integer.valueOf(iA00));
            case 2:
                EnumC34711eb enumC34711eb3 = (EnumC34711eb) obj;
                Object obj4 = this.A00;
                Boolean boolA0K2 = AnonymousClass001.A0K();
                numValueOf = Integer.valueOf(C24750yX.areEqual(obj4, boolA0K2) ? C79273mJ.A04(enumC34711eb3) : C79273mJ.A01(enumC34711eb3));
                enumC34711eb = (EnumC34711eb) obj2;
                if (!C24750yX.areEqual(obj4, boolA0K2)) {
                    iA00 = C79273mJ.A01(enumC34711eb);
                }
                return C06B.A00(numValueOf, Integer.valueOf(iA00));
            case 3:
                EnumC34711eb enumC34711eb4 = (EnumC34711eb) obj;
                Object obj5 = this.A00;
                Boolean boolA0K3 = AnonymousClass001.A0K();
                numValueOf = Integer.valueOf(C24750yX.areEqual(obj5, boolA0K3) ? C79273mJ.A03(enumC34711eb4) : C79273mJ.A02(enumC34711eb4));
                EnumC34711eb enumC34711eb5 = (EnumC34711eb) obj2;
                iA00 = C24750yX.areEqual(obj5, boolA0K3) ? C79273mJ.A03(enumC34711eb5) : C79273mJ.A02(enumC34711eb5);
                return C06B.A00(numValueOf, Integer.valueOf(iA00));
            default:
                Comparator comparator = (Comparator) this.A00;
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                ImmutableSortedMap immutableSortedMap = ImmutableSortedMap.A03;
                entry.getClass();
                entry2.getClass();
                return comparator.compare(entry.getKey(), entry2.getKey());
        }
    }
}
