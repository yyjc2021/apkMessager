package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.GuavaOptionalDeserializer;
import com.google.common.base.Optional;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC38111ku;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50874OgB;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.C38921mD;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;

/* loaded from: classes10.dex */
public abstract class ReferenceTypeDeserializer extends StdDeserializer implements InterfaceC882849j {
    public static final long serialVersionUID = 2;
    public final AbstractC38111ku _fullType;
    public final JsonDeserializer _valueDeserializer;
    public final AbstractC50874OgB _valueInstantiator;
    public final AbstractC83623uT _valueTypeDeserializer;

    @NeverInline
    public ReferenceTypeDeserializer(AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, AbstractC50874OgB abstractC50874OgB, AbstractC83623uT abstractC83623uT) {
        super(abstractC38111ku);
        this._valueInstantiator = abstractC50874OgB;
        this._fullType = abstractC38111ku;
        this._valueDeserializer = jsonDeserializer;
        this._valueTypeDeserializer = abstractC83623uT;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
        if (abstractC50874OgB != null) {
            return A0R(abstractC78133k5, c4mv, abstractC50874OgB.A0A(c4mv));
        }
        AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        Object objA0P = abstractC83623uT == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
        return this instanceof GuavaOptionalDeserializer ? Optional.fromNullable(objA0P) : AbstractC50863Ofy.A19(objA0P);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        if (abstractC78133k5.A1b(EnumC39391nP.A09)) {
            return B2d(c4mv);
        }
        AbstractC83623uT abstractC83623uT2 = this._valueTypeDeserializer;
        if (abstractC83623uT2 == null) {
            return A0P(abstractC78133k5, c4mv);
        }
        Object objA05 = abstractC83623uT2.A05(abstractC78133k5, c4mv);
        return this instanceof GuavaOptionalDeserializer ? Optional.fromNullable(objA05) : AbstractC50863Ofy.A19(objA05);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        Object objA0P;
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        if (jsonDeserializer.A0W(c4mv._config).equals(Boolean.FALSE) || this._valueTypeDeserializer != null) {
            AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
            objA0P = abstractC83623uT == null ? jsonDeserializer.A0P(abstractC78133k5, c4mv) : jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
        } else {
            boolean z = this instanceof GuavaOptionalDeserializer;
            Object obj2 = z ? ((Optional) obj).get() : ((AtomicReference) obj).get();
            if (obj2 == null) {
                AbstractC83623uT abstractC83623uT2 = this._valueTypeDeserializer;
                JsonDeserializer jsonDeserializer2 = this._valueDeserializer;
                Object objA0P2 = abstractC83623uT2 == null ? jsonDeserializer2.A0P(abstractC78133k5, c4mv) : jsonDeserializer2.A0Q(abstractC78133k5, c4mv, abstractC83623uT2);
                return z ? Optional.fromNullable(objA0P2) : AbstractC50863Ofy.A19(objA0P2);
            }
            objA0P = this._valueDeserializer.A0R(abstractC78133k5, c4mv, obj2);
        }
        if (this instanceof GuavaOptionalDeserializer) {
            return Optional.fromNullable(objA0P);
        }
        AtomicReference atomicReference = (AtomicReference) obj;
        atomicReference.set(objA0P);
        return atomicReference;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        if (jsonDeserializer != null) {
            return jsonDeserializer.A0V();
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        if (this instanceof AtomicReferenceDeserializer) {
            return Boolean.TRUE;
        }
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        if (jsonDeserializer == null) {
            return null;
        }
        return jsonDeserializer.A0W(c38921mD);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    public AbstractC38111ku A0e() {
        return this._fullType;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    public AbstractC50874OgB A0l() {
        return this._valueInstantiator;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        JsonDeserializer jsonDeserializerA09 = StdDeserializer.A09(interfaceC56093Rvi, c4mv, this._valueDeserializer);
        AbstractC38111ku abstractC38111kuA09 = this._fullType.A09();
        JsonDeserializer jsonDeserializerA0F = jsonDeserializerA09 == null ? c4mv.A0F(interfaceC56093Rvi, abstractC38111kuA09) : c4mv.A0H(interfaceC56093Rvi, abstractC38111kuA09, jsonDeserializerA09);
        AbstractC83623uT abstractC83623uTA04 = this._valueTypeDeserializer;
        if (abstractC83623uTA04 != null) {
            abstractC83623uTA04 = abstractC83623uTA04.A04(interfaceC56093Rvi);
        }
        if (jsonDeserializerA0F == this._valueDeserializer && abstractC83623uTA04 == abstractC83623uTA04) {
            return this;
        }
        boolean z = this instanceof GuavaOptionalDeserializer;
        AbstractC38111ku abstractC38111ku = this._fullType;
        AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
        return z ? new GuavaOptionalDeserializer(abstractC38111ku, jsonDeserializerA0F, abstractC50874OgB, abstractC83623uTA04) : new AtomicReferenceDeserializer(abstractC38111ku, jsonDeserializerA0F, abstractC50874OgB, abstractC83623uTA04);
    }
}
