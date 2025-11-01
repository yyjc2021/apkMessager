package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.36X, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C36X extends AbstractC54710RJq implements Serializable {
    public static final long serialVersionUID = 1;
    public AbstractC50874OgB _valueInstantiator;

    @Override // p000X.AbstractC54710RJq
    public AbstractC54710RJq A04(JsonDeserializer jsonDeserializer) {
        InterfaceC56093Rvi interfaceC56093Rvi = this._property;
        AbstractC65042x3 abstractC65042x3 = this._setter;
        AbstractC38111ku abstractC38111ku = this._type;
        AbstractC83613uS abstractC83613uS = this._keyDeserializer;
        AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
        AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
        C36X c36x = new C36X(interfaceC56093Rvi, abstractC38111ku, jsonDeserializer, abstractC83613uS, abstractC65042x3, abstractC83623uT);
        c36x._valueInstantiator = abstractC50874OgB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c36x;
    }

    @Override // p000X.AbstractC54710RJq
    public void A07(Object obj, Object obj2, Object obj3) throws IllegalAccessException, IllegalArgumentException, C79333mP {
        C57W c57w = (C57W) this._setter;
        Map map = (Map) c57w.A0B(obj);
        if (map == null) {
            AbstractC50874OgB abstractC50874OgB = this._valueInstantiator;
            if (abstractC50874OgB == null) {
                throw new C79333mP(null, String.format("Cannot create an instance of %s for use as \"any-setter\" '%s'", C38991mN.A06(this._type._class), this._property.getName()));
            }
            map = (Map) abstractC50874OgB.A0A(null);
            c57w.A0F(obj, map);
        }
        map.put(obj2, obj3);
    }
}
