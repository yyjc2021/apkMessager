package p000X;

/* loaded from: classes6.dex */
public final class CHb extends AbstractC36908HfI {
    public final /* synthetic */ int A00;

    public CHb(int i) {
        this.A00 = i;
    }

    @Override // p000X.AbstractC36908HfI
    public /* bridge */ /* synthetic */ void A00(Object obj) {
        HTZ htz = (HTZ) obj;
        C24750yX.A0G(htz, 0);
        htz.A06.put(31, Integer.valueOf(this.A00));
    }

    @Override // p000X.AbstractC36908HfI
    public /* bridge */ /* synthetic */ boolean A01(Object obj) {
        HTZ htz = (HTZ) obj;
        C24750yX.A0G(htz, 0);
        return htz.getInt(31, 0) != this.A00;
    }
}
