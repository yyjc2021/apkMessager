package p000X;

/* renamed from: X.Hrd */
/* loaded from: classes8.dex */
public final class C37485Hrd extends C4NQ {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C38992Ie8 A01;

    public C37485Hrd(C38992Ie8 c38992Ie8, int i) {
        this.A01 = c38992Ie8;
        this.A00 = i;
    }

    @Override // p000X.C4NQ
    public int A00(int i) {
        AbstractC56454S8e abstractC56454S8e = (AbstractC56454S8e) C273418w.A0D(this.A01.A06);
        if (i < 0 || i >= abstractC56454S8e.getItemCount() || !((JB8) AbstractC36437HSs.A10(abstractC56454S8e, i)).A03()) {
            return 1;
        }
        return this.A00;
    }
}
