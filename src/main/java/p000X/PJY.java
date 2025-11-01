package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PJY extends AnonymousClass581 {
    public static final long serialVersionUID = 1;
    public AnonymousClass581 _forward;

    public PJY(AnonymousClass581 anonymousClass581, C3LL c3ll) {
        super(anonymousClass581);
        this._forward = anonymousClass581;
        this._objectIdInfo = c3ll;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AnonymousClass581
    public int A05() {
        return this._forward.A05();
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
        PJY pjy = new PJY(jsonDeserializer, interfaceC89324Ep, this);
        pjy._forward = this._forward;
        pjy._objectIdInfo = this._objectIdInfo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjy;
    }

    @Override // p000X.AnonymousClass581
    public AnonymousClass581 A08(C38981mM c38981mM) {
        PJY pjy = new PJY(c38981mM, this);
        pjy._forward = this._forward;
        pjy._objectIdInfo = this._objectIdInfo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjy;
    }

    @Override // p000X.AnonymousClass581
    public AnonymousClass581 A09(InterfaceC89324Ep interfaceC89324Ep) {
        PJY pjy = new PJY(this._valueDeserializer, interfaceC89324Ep, this);
        pjy._forward = this._forward;
        pjy._objectIdInfo = this._objectIdInfo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjy;
    }

    @Override // p000X.AnonymousClass581
    public Object A0G(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws C79333mP {
        try {
            return this._forward.A0I(obj, A0F(abstractC78133k5, c4mv));
        } catch (PDZ e) {
            if (this._objectIdInfo == null && this._valueDeserializer.A0O() == null) {
                throw new C79333mP(abstractC78133k5, "Unresolved forward reference but no identity info", e);
            }
            C52866Pum c52866Pum = e._roid;
            Class cls = this._type._class;
            PJe pJe = new PJe();
            ((AbstractC52758Pst) pJe).A00 = e;
            ((AbstractC52758Pst) pJe).A01 = cls;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            pJe.A00 = this;
            pJe.A01 = obj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52866Pum.A00(pJe);
            return null;
        }
    }

    @Override // p000X.AnonymousClass581
    public Object A0I(Object obj, Object obj2) {
        return this._forward.A0I(obj, obj2);
    }

    @Override // p000X.AnonymousClass581
    public void A0N(C38921mD c38921mD) {
        AnonymousClass581 anonymousClass581 = this._forward;
        if (anonymousClass581 != null) {
            anonymousClass581.A0N(c38921mD);
        }
    }

    @Override // p000X.AnonymousClass581
    public void A0O(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Exception {
        A0G(abstractC78133k5, c4mv, obj);
    }

    @Override // p000X.AnonymousClass581
    public void A0P(Object obj, Object obj2) throws Exception {
        this._forward.A0P(obj, obj2);
    }

    @Override // p000X.AnonymousClass581, p000X.InterfaceC56093Rvi
    public AbstractC65042x3 Ayn() {
        return this._forward.Ayn();
    }
}
