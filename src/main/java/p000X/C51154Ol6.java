package p000X;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.Ol6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51154Ol6 implements Function {

    /* renamed from: $t */
    public final int f3083$t;

    public C51154Ol6(int i) {
        this.f3083$t = i;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        switch (this.f3083$t) {
            case 0:
                return new C6LO((InterfaceC111315Jt) obj);
            case 1:
                return ImmutableList.copyOf((Collection) AbstractC29301Ir.A04(new C51154Ol6(2), ((InterfaceC165217nY) obj).BKe().A02));
            case 2:
                C6M2 c6m2 = C6M2.A03;
                return Integer.valueOf(((C6M3) obj).A02);
            case 3:
                return Long.valueOf(((QJT) obj).A02);
            case 4:
                return Long.valueOf(((QJT) obj).A00);
            case 5:
                long j = ((QJT) obj).A02;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 6:
                C4AK c4ak = (C4AK) obj;
                if (c4ak != null) {
                    return c4ak.BF5();
                }
                Preconditions.checkNotNull(c4ak);
                throw C0RU.createAndThrow();
            case 7:
                return ImmutableList.m411of((Object) Integer.valueOf(((C54301Qzv) obj).A01));
            case 8:
                return AnonymousClass001.A0X(obj);
            case 9:
                return obj;
            default:
                return null;
        }
    }
}
