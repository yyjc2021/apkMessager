package p000X;

import java.util.function.Predicate;

/* renamed from: X.3al */
/* loaded from: classes2.dex */
public final class C74223al implements Predicate {

    /* renamed from: $t */
    public final int f332$t;

    public C74223al(int i) {
        this.f332$t = i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0005 A[ORIG_RETURN, RETURN] */
    @Override // java.util.function.Predicate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean test(Object obj) {
        switch (this.f332$t) {
            case 0:
                C3BC c3bc = (C3BC) obj;
                AbstractC65052x4 abstractC65052x4 = (AbstractC65052x4) c3bc.A00;
                return (abstractC65052x4.A0F() == 1 && abstractC65052x4.A0I(0) == String.class && c3bc.A01 != EnumC1085057r.PROPERTIES) ? false : true;
            case 1:
                AbstractC65082x7 abstractC65082x7 = (AbstractC65082x7) obj;
                C39091mY c39091mY = C39091mY.A00;
                if (!abstractC65082x7.A0O() && !abstractC65082x7.A0S()) {
                    return true;
                }
                break;
        }
    }
}
