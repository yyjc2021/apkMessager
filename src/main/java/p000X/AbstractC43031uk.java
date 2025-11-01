package p000X;

/* renamed from: X.1uk */
/* loaded from: classes2.dex */
public abstract class AbstractC43031uk {
    public static final AbstractC63382tr A00() {
        return A05(false);
    }

    public static final AbstractC63382tr A01() {
        return (AbstractC63382tr) ((C43041ul) C272118f.A01(65636)).A08.A00.get();
    }

    public static final AbstractC63382tr A02(Integer num) {
        C24750yX.A0G(num, 0);
        C43041ul c43041ul = (C43041ul) C272118f.A01(65636);
        int iIntValue = num.intValue();
        return (AbstractC63382tr) (iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? c43041ul.A04 : c43041ul.A03 : c43041ul.A05 : c43041ul.A02).A00.get();
    }

    public static final AbstractC63382tr A03(Integer num) {
        C24750yX.A0G(num, 0);
        return (AbstractC63382tr) C273418w.A0D(((C43041ul) C272118f.A01(65636)).A00);
    }

    public static final AbstractC63382tr A04(boolean z) {
        C43041ul c43041ul = (C43041ul) C272118f.A01(65636);
        return (AbstractC63382tr) (z ? c43041ul.A01 : c43041ul.A02).A00.get();
    }

    public static final AbstractC63382tr A05(boolean z) {
        C43041ul c43041ul = (C43041ul) C272118f.A01(65636);
        return (AbstractC63382tr) (z ? c43041ul.A07 : c43041ul.A06).A00.get();
    }

    public static C43081up A06(Integer num) {
        return AbstractC43061un.A01(A02(num));
    }
}
