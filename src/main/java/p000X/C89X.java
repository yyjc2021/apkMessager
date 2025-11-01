package p000X;

import java.util.Map;

/* renamed from: X.89X, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C89X extends AbstractC32126EzQ {
    public C142996mO A00;
    public String A01;
    public Map A02;

    @Override // p000X.AbstractC32126EzQ, p000X.AbstractC32131EzV
    public void A07(AbstractC21115A8x abstractC21115A8x) {
        C24750yX.A0G(abstractC21115A8x, 0);
        Map map = this.A02;
        if (map.get(abstractC21115A8x) == null) {
            map.put(abstractC21115A8x, new C1737689l(abstractC21115A8x, this));
        }
        Object obj = map.get(abstractC21115A8x);
        if (obj == null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.architecture.viper.NullableTransactionListener<com.facebook.locationsharing.core.models.LiveLocationSession>");
            throw C0RU.createAndThrow();
        }
        super.A07((AbstractC21115A8x) obj);
    }

    @Override // p000X.EGB
    /* renamed from: A08, reason: merged with bridge method [inline-methods] */
    public void A06(AbstractC21115A8x abstractC21115A8x) {
        C24750yX.A0G(abstractC21115A8x, 0);
        Map map = this.A02;
        if (map.get(abstractC21115A8x) == null) {
            map.put(abstractC21115A8x, new C1737689l(abstractC21115A8x, this));
        }
        Object obj = map.get(abstractC21115A8x);
        if (obj == null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.architecture.viper.NullableTransactionListener<com.facebook.locationsharing.core.models.LiveLocationSession>");
            throw C0RU.createAndThrow();
        }
        super.A06((AbstractC21115A8x) obj);
        this.A02.remove(abstractC21115A8x);
    }
}
