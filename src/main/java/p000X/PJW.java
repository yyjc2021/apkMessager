package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.lang.reflect.Method;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PJW extends AnonymousClass581 {
    public static final long serialVersionUID = 1;
    public C1084557k _annotated;
    public Method _getter;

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
        PJW pjw = new PJW(jsonDeserializer, interfaceC89324Ep, this);
        pjw._annotated = this._annotated;
        pjw._getter = this._getter;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjw;
    }

    @Override // p000X.AnonymousClass581
    public AnonymousClass581 A08(C38981mM c38981mM) {
        PJW pjw = new PJW(c38981mM, this);
        pjw._annotated = this._annotated;
        pjw._getter = this._getter;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjw;
    }

    @Override // p000X.AnonymousClass581
    public AnonymousClass581 A09(InterfaceC89324Ep interfaceC89324Ep) {
        PJW pjw = new PJW(this._valueDeserializer, interfaceC89324Ep, this);
        pjw._annotated = this._annotated;
        pjw._getter = this._getter;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjw;
    }

    @Override // p000X.AnonymousClass581
    public Object A0G(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws Exception {
        A0O(obj, abstractC78133k5, c4mv);
        return obj;
    }

    @Override // p000X.AnonymousClass581
    public Object A0I(Object obj, Object obj2) throws Exception {
        A0P(obj, obj2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AnonymousClass581
    public void A0N(C38921mD c38921mD) {
        this._annotated.A0E(c38921mD.A09(EnumC38841m5.A0L));
    }

    @Override // p000X.AnonymousClass581
    public final void A0O(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Exception {
        AbstractC38111ku abstractC38111ku;
        Object[] objArr;
        String str;
        if (abstractC78133k5.A1b(EnumC39391nP.A09)) {
            return;
        }
        if (this._valueTypeDeserializer != null) {
            abstractC38111ku = this._type;
            objArr = new Object[]{this._propName._simpleName};
            str = "Problem deserializing 'setterless' property (\"%s\"): no way to handle typed deser with setterless yet";
        } else {
            try {
                Object objInvoke = this._getter.invoke(obj, null);
                if (objInvoke != null) {
                    this._valueDeserializer.A0R(abstractC78133k5, c4mv, objInvoke);
                    return;
                } else {
                    abstractC38111ku = this._type;
                    objArr = new Object[]{this._propName._simpleName};
                    str = "Problem deserializing 'setterless' property '%s': get method returned null";
                }
            } catch (Exception e) {
                AnonymousClass581.A00(abstractC78133k5, e);
                throw C0RU.createAndThrow();
            }
        }
        AbstractC50863Ofy.A1M(c4mv, abstractC38111ku, str, objArr);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AnonymousClass581
    public final void A0P(Object obj, Object obj2) {
        throw AnonymousClass001.A0q(AbstractC10760Rg.A0k("Should never call `set()` on setterless property ('", this._propName._simpleName, "')"));
    }

    @Override // p000X.AnonymousClass581, p000X.InterfaceC56093Rvi
    public AbstractC65042x3 Ayn() {
        return this._annotated;
    }
}
