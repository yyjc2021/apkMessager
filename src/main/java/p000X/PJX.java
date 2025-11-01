package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PJX extends AnonymousClass581 {
    public static final long serialVersionUID = 1;
    public C54706RJl _objectIdReader;

    public PJX(C57z c57z, C54706RJl c54706RJl) {
        super(c54706RJl._idType, c54706RJl._deserializer, c57z, c54706RJl.propertyName);
        this._objectIdReader = c54706RJl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AnonymousClass581
    public AnonymousClass581 A07(JsonDeserializer jsonDeserializer) {
        JsonDeserializer jsonDeserializer2 = this._valueDeserializer;
        if (jsonDeserializer2 == jsonDeserializer) {
            return this;
        }
        InterfaceC89324Ep interfaceC89324Ep = this._nullProvider;
        if (jsonDeserializer2 == interfaceC89324Ep) {
            interfaceC89324Ep = jsonDeserializer;
        }
        PJX pjx = new PJX(jsonDeserializer, interfaceC89324Ep, this);
        pjx._objectIdReader = this._objectIdReader;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjx;
    }

    @Override // p000X.AnonymousClass581
    public AnonymousClass581 A08(C38981mM c38981mM) {
        PJX pjx = new PJX(c38981mM, this);
        pjx._objectIdReader = this._objectIdReader;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjx;
    }

    @Override // p000X.AnonymousClass581
    public AnonymousClass581 A09(InterfaceC89324Ep interfaceC89324Ep) {
        PJX pjx = new PJX(this._valueDeserializer, interfaceC89324Ep, this);
        pjx._objectIdReader = this._objectIdReader;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjx;
    }

    @Override // p000X.AnonymousClass581
    public Object A0G(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        if (abstractC78133k5.A1b(EnumC39391nP.A09)) {
            return null;
        }
        Object objA0P = this._valueDeserializer.A0P(abstractC78133k5, c4mv);
        C54706RJl c54706RJl = this._objectIdReader;
        c4mv.A0P(c54706RJl.generator, c54706RJl.resolver, objA0P).A01(obj);
        AnonymousClass581 anonymousClass581 = this._objectIdReader.idProperty;
        return anonymousClass581 != null ? anonymousClass581.A0I(obj, objA0P) : obj;
    }

    @Override // p000X.AnonymousClass581
    public Object A0I(Object obj, Object obj2) {
        AnonymousClass581 anonymousClass581 = this._objectIdReader.idProperty;
        if (anonymousClass581 != null) {
            return anonymousClass581.A0I(obj, obj2);
        }
        throw AnonymousClass001.A0q("Should not call set() on ObjectIdProperty that has no SettableBeanProperty");
    }

    @Override // p000X.AnonymousClass581
    public void A0O(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Exception {
        A0G(abstractC78133k5, c4mv, obj);
    }

    @Override // p000X.AnonymousClass581
    public void A0P(Object obj, Object obj2) throws Exception {
        A0I(obj, obj2);
    }

    @Override // p000X.AnonymousClass581, p000X.InterfaceC56093Rvi
    public AbstractC65042x3 Ayn() {
        return null;
    }
}
