package p000X;

/* renamed from: X.In7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39329In7 extends AbstractC882449f {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC39332InD A01;

    public C39329In7(final AbstractC39332InD this$0, final int val$index) {
        this.A00 = val$index;
        this.A01 = this$0;
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public Object getKey() {
        AbstractC39332InD abstractC39332InD = this.A01;
        return abstractC39332InD.A00.keySet().asList().get(this.A00);
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public Object getValue() {
        AbstractC39332InD abstractC39332InD = this.A01;
        int i = this.A00;
        if (abstractC39332InD instanceof C39331InB) {
            return new C39330InA(((C39331InB) abstractC39332InD).A00, i);
        }
        C39330InA c39330InA = (C39330InA) abstractC39332InD;
        return AbstractC41802Jnr.A00(c39330InA.A01, c39330InA.A00, i)[i];
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public Object setValue(Object value) {
        AbstractC39332InD abstractC39332InD = this.A01;
        int i = this.A00;
        if (abstractC39332InD instanceof C39331InB) {
            throw AnonymousClass001.A0p();
        }
        C39330InA c39330InA = (C39330InA) abstractC39332InD;
        Object[] objArrA00 = AbstractC41802Jnr.A00(c39330InA.A01, c39330InA.A00, i);
        Object obj = objArrA00[i];
        objArrA00[i] = value;
        return obj;
    }
}
