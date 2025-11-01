package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PJa extends AnonymousClass581 {
    public static final long serialVersionUID = 1;
    public C1085257t _annotated;
    public int _creatorIndex;
    public AnonymousClass581 _fallbackSetter;
    public boolean _ignorable;
    public C72703Vw _injectableValue;

    public PJa(JsonDeserializer jsonDeserializer, PJa pJa, InterfaceC89324Ep interfaceC89324Ep) {
        super(jsonDeserializer, interfaceC89324Ep, pJa);
        this._annotated = pJa._annotated;
        this._injectableValue = pJa._injectableValue;
        this._fallbackSetter = pJa._fallbackSetter;
        this._creatorIndex = pJa._creatorIndex;
        this._ignorable = pJa._ignorable;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private final void A03() throws C4R5 {
        if (this._fallbackSetter == null) {
            C1085257t c1085257t = this._annotated;
            String strA00 = c1085257t == null ? AbstractC76793hO.A00(345) : C38991mN.A08(c1085257t._owner.A0A());
            String str = this._propName._simpleName;
            C39001mO[] c39001mOArr = C38991mN.A01;
            throw C4R5.A00(null, this._type, String.format("No fallback setter/field defined for creator property %s (of %s)", str == null ? "[null]" : C38991mN.A09(str), strA00));
        }
    }

    @Override // p000X.AnonymousClass581
    public int A05() {
        return this._creatorIndex;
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
        return new PJa(jsonDeserializer, this, interfaceC89324Ep);
    }

    @Override // p000X.AnonymousClass581
    public AnonymousClass581 A08(C38981mM c38981mM) {
        PJa pJa = new PJa(c38981mM, this);
        pJa._annotated = this._annotated;
        pJa._injectableValue = this._injectableValue;
        pJa._fallbackSetter = this._fallbackSetter;
        pJa._creatorIndex = this._creatorIndex;
        pJa._ignorable = this._ignorable;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pJa;
    }

    @Override // p000X.AnonymousClass581
    public AnonymousClass581 A09(InterfaceC89324Ep interfaceC89324Ep) {
        return new PJa(this._valueDeserializer, this, interfaceC89324Ep);
    }

    @Override // p000X.AnonymousClass581
    public Object A0E() {
        C72703Vw c72703Vw = this._injectableValue;
        if (c72703Vw == null) {
            return null;
        }
        return c72703Vw._id;
    }

    @Override // p000X.AnonymousClass581
    public Object A0G(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws C4R5 {
        A03();
        return this._fallbackSetter.A0I(obj, A0F(abstractC78133k5, c4mv));
    }

    @Override // p000X.AnonymousClass581
    public Object A0I(Object obj, Object obj2) throws C4R5 {
        A03();
        return this._fallbackSetter.A0I(obj, obj2);
    }

    @Override // p000X.AnonymousClass581
    public void A0K() {
        this._ignorable = true;
    }

    @Override // p000X.AnonymousClass581
    public void A0N(C38921mD c38921mD) {
        AnonymousClass581 anonymousClass581 = this._fallbackSetter;
        if (anonymousClass581 != null) {
            anonymousClass581.A0N(c38921mD);
        }
    }

    @Override // p000X.AnonymousClass581
    public void A0O(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Exception {
        A03();
        this._fallbackSetter.A0P(obj, A0F(abstractC78133k5, c4mv));
    }

    @Override // p000X.AnonymousClass581
    public void A0P(Object obj, Object obj2) throws Exception {
        A03();
        this._fallbackSetter.A0P(obj, obj2);
    }

    @Override // p000X.AnonymousClass581
    public boolean A0T() {
        return this._ignorable;
    }

    @Override // p000X.AnonymousClass581
    public boolean A0U() {
        Boolean bool;
        C72703Vw c72703Vw = this._injectableValue;
        return (c72703Vw == null || (bool = c72703Vw._useInput) == null || bool.booleanValue()) ? false : true;
    }

    @Override // p000X.AnonymousClass581, p000X.InterfaceC56093Rvi
    public AbstractC65042x3 Ayn() {
        return this._annotated;
    }

    @Override // p000X.AbstractC51172OlW, p000X.InterfaceC56093Rvi
    public C57z B0A() {
        C57z c57z = this._metadata;
        AnonymousClass581 anonymousClass581 = this._fallbackSetter;
        return anonymousClass581 != null ? c57z.A02(anonymousClass581.B0A().A00) : c57z;
    }

    @Override // p000X.AnonymousClass581
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[creator property, name ");
        String str = this._propName._simpleName;
        C39001mO[] c39001mOArr = C38991mN.A01;
        sbA0k.append(str == null ? "[null]" : C38991mN.A09(str));
        sbA0k.append("; inject id '");
        sbA0k.append(A0E());
        return AnonymousClass001.A0e("']", sbA0k);
    }
}
