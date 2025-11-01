package p000X;

import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GqA, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35328GqA implements HNY {
    public Predicate A00;

    @Override // p000X.HNY
    public ImmutableList Bkr(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        int size = immutableList.size();
        int size2 = immutableList.size();
        for (int i = 0; i < size2; i++) {
            Object obj = immutableList.get(i);
            Object obj2 = size > i + 1 ? immutableList.get(i + 1) : null;
            Predicate predicate = this.A00;
            if (predicate.apply(obj) && (obj2 == null || predicate.apply(obj2))) {
                ImmutableList.Builder builder = ImmutableList.builder();
                int size3 = immutableList.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    Object obj3 = immutableList.get(i2);
                    Object obj4 = size3 > i2 + 1 ? immutableList.get(i2 + 1) : null;
                    Predicate predicate2 = this.A00;
                    if (!predicate2.apply(obj3) || (obj4 != null && !predicate2.apply(obj4))) {
                        builder.add(obj3);
                    }
                }
                return C1C4.A01(builder);
            }
        }
        return immutableList;
    }
}
