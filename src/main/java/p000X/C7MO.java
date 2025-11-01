package p000X;

/* renamed from: X.7MO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7MO extends AbstractC52758Pst {
    public C4MV A00;
    public AnonymousClass581 A01;
    public Object A02;

    @Override // p000X.AbstractC52758Pst
    public void A00(Object obj, Object obj2) throws Exception {
        Object obj3 = this.A02;
        if (obj3 != null) {
            this.A01.A0P(obj3, obj2);
            return;
        }
        C4MV c4mv = this.A00;
        AnonymousClass581 anonymousClass581 = this.A01;
        c4mv.A0b(anonymousClass581, "Cannot resolve ObjectId forward reference using property '%s' (of type %s): Bean not yet resolved", anonymousClass581._propName._simpleName, anonymousClass581.A0D().getName());
        throw C0RU.createAndThrow();
    }
}
