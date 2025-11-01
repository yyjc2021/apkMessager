package p000X;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Two, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59753Two implements Comparator {

    /* renamed from: $t */
    public final int f3426$t;
    public final Object A00;

    public C59753Two(Object obj, int i) {
        this.f3426$t = i;
        this.A00 = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object obj3;
        Comparable comparableValueOf;
        Comparable comparableValueOf2;
        switch (this.f3426$t) {
            case 0:
            case 1:
                obj3 = obj;
                obj = obj2;
                UBO ubo = (UBO) this.A00;
                return C06B.A00(Integer.valueOf(ubo.Ass(((TZO) ((U7O) obj3)).A0E)), Integer.valueOf(ubo.Ass(((TZO) ((U7O) obj)).A0E)));
            case 2:
            case 3:
                obj3 = obj2;
                UBO ubo2 = (UBO) this.A00;
                return C06B.A00(Integer.valueOf(ubo2.Ass(((TZO) ((U7O) obj3)).A0E)), Integer.valueOf(ubo2.Ass(((TZO) ((U7O) obj)).A0E)));
            case 4:
            case 6:
            default:
                return AnonymousClass001.A01(((Function2) this.A00).invoke(obj, obj2));
            case 5:
                int iCompare = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                comparableValueOf = Integer.valueOf(((C58572TUr) obj).A02);
                comparableValueOf2 = Integer.valueOf(((C58572TUr) obj2).A02);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 7:
                int iCompare2 = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                comparableValueOf = Integer.valueOf(((UBS) obj).B8T().BJB());
                comparableValueOf2 = Integer.valueOf(((UBS) obj2).B8T().BJB());
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 8:
                int iCompare3 = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                comparableValueOf = ((UBS) obj).B8T().BJz();
                comparableValueOf2 = ((UBS) obj2).B8T().BJz();
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 9:
                int iCompare4 = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                comparableValueOf = Double.valueOf(((UBS) obj2).B8T().BC2());
                comparableValueOf2 = Double.valueOf(((UBS) obj).B8T().BC2());
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 10:
                int iCompare5 = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                comparableValueOf = Long.valueOf(((UBS) obj2).B8T().BCR());
                comparableValueOf2 = Long.valueOf(((UBS) obj).B8T().BCR());
                return C06B.A00(comparableValueOf, comparableValueOf2);
        }
    }
}
