package p000X;

import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GqM */
/* loaded from: classes7.dex */
public final class C35340GqM implements HNY {
    public static final C35328GqA A02;
    public static final Predicate A03;
    public static final C35340GqM A01 = new C35340GqM();
    public static final InterfaceC36382HQh A00 = new C30243EEq(5);

    static {
        C35919H7j c35919H7j = new C35919H7j(2);
        A03 = c35919H7j;
        C35328GqA c35328GqA = new C35328GqA();
        c35328GqA.A00 = c35919H7j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c35328GqA;
    }

    @Override // p000X.HNY
    public ImmutableList Bkr(ImmutableList immutableList) {
        return A02.Bkr(immutableList);
    }

    public String toString() {
        return "RemoveEmptyHeaderItemsMutateFunction";
    }
}
