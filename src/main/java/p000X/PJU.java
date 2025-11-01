package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PJU extends C58A {
    public static final long serialVersionUID = 1;
    public AbstractC65042x3 _accessor;

    public PJU(AnonymousClass581 anonymousClass581, AbstractC65042x3 abstractC65042x3) {
        super(anonymousClass581);
        this.delegate = anonymousClass581;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this._accessor = abstractC65042x3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AnonymousClass581
    public Object A0G(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        Object objA0B = this._accessor.A0B(obj);
        AnonymousClass581 anonymousClass581 = this.delegate;
        Object objA0F = objA0B == null ? anonymousClass581.A0F(abstractC78133k5, c4mv) : anonymousClass581.A0H(abstractC78133k5, c4mv, objA0B);
        return (objA0F == objA0B || objA0F == null) ? obj : this.delegate.A0I(obj, objA0F);
    }

    @Override // p000X.AnonymousClass581
    public Object A0I(Object obj, Object obj2) {
        return obj2 != null ? this.delegate.A0I(obj, obj2) : obj;
    }

    @Override // p000X.AnonymousClass581
    public void A0O(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Exception {
        Object objA0B = this._accessor.A0B(obj);
        AnonymousClass581 anonymousClass581 = this.delegate;
        Object objA0F = objA0B == null ? anonymousClass581.A0F(abstractC78133k5, c4mv) : anonymousClass581.A0H(abstractC78133k5, c4mv, objA0B);
        if (objA0F != objA0B) {
            this.delegate.A0P(obj, objA0F);
        }
    }

    @Override // p000X.AnonymousClass581
    public void A0P(Object obj, Object obj2) throws Exception {
        if (obj2 != null) {
            this.delegate.A0P(obj, obj2);
        }
    }

    @Override // p000X.C58A
    public AnonymousClass581 A0W(AnonymousClass581 anonymousClass581) {
        AbstractC65042x3 abstractC65042x3 = this._accessor;
        PJU pju = new PJU(anonymousClass581);
        pju.delegate = anonymousClass581;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        pju._accessor = abstractC65042x3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pju;
    }
}
