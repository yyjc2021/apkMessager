package p000X;

/* renamed from: X.TmX */
/* loaded from: classes11.dex */
public final class C59335TmX implements U8c {

    /* renamed from: $t */
    public final int f3418$t;
    public final Object A00;
    public final Object A01;

    public C59335TmX(Object obj, Object obj2, int i) {
        this.f3418$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.U8c
    public boolean BYc(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f3418$t) {
            case 0:
                return ((Class) this.A01).isAssignableFrom(obj.getClass());
            case 1:
                AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
                if (!((Class) this.A01).isAssignableFrom(abstractC57240SjS.getClass())) {
                    return false;
                }
                obj2 = ((AbstractC56666SNx) abstractC57240SjS).A00;
                obj3 = ((C59329TmM) this.A00).A01;
                break;
            default:
                AbstractC57240SjS abstractC57240SjS2 = (AbstractC57240SjS) obj;
                if (!C46465M2x.class.isAssignableFrom(abstractC57240SjS2.getClass())) {
                    return false;
                }
                obj2 = ((AbstractC56666SNx) abstractC57240SjS2).A00;
                obj3 = this.A01;
                break;
        }
        return obj2 == obj3;
    }
}
