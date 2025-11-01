package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.36Y, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C36Y extends AbstractC54710RJq implements Serializable {
    public static final long serialVersionUID = 1;
    public int _parameterIndex;
    public AbstractC50874OgB _valueInstantiator;

    @Override // p000X.AbstractC54710RJq
    public int A01() {
        return this._parameterIndex;
    }

    @Override // p000X.AbstractC54710RJq
    public Object A02() {
        return AnonymousClass001.A0w();
    }

    @Override // p000X.AbstractC54710RJq
    public AbstractC54710RJq A04(JsonDeserializer jsonDeserializer) {
        InterfaceC56093Rvi interfaceC56093Rvi = this._property;
        AbstractC65042x3 abstractC65042x3 = this._setter;
        AbstractC38111ku abstractC38111ku = this._type;
        AbstractC83613uS abstractC83613uS = this._keyDeserializer;
        AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
        AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
        int i = this._parameterIndex;
        C36Y c36y = new C36Y(interfaceC56093Rvi, abstractC38111ku, jsonDeserializer, abstractC83613uS, abstractC65042x3, abstractC83623uT);
        AbstractC83773um.A00(abstractC50874OgB, "ValueInstantiator for MapParameterAnyProperty cannot be `null`");
        c36y._valueInstantiator = abstractC50874OgB;
        c36y._parameterIndex = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c36y;
    }

    @Override // p000X.AbstractC54710RJq
    public void A07(Object obj, Object obj2, Object obj3) {
        ((Map) obj).put(obj2, obj3);
    }
}
