package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.36W, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C36W extends AbstractC54710RJq implements Serializable {
    public static final long serialVersionUID = 1;

    @Override // p000X.AbstractC54710RJq
    public AbstractC54710RJq A04(JsonDeserializer jsonDeserializer) {
        return new C36W(this._property, this._type, jsonDeserializer, this._keyDeserializer, this._setter, this._valueTypeDeserializer);
    }

    @Override // p000X.AbstractC54710RJq
    public void A07(Object obj, Object obj2, Object obj3) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ((C1084557k) this._setter).A00.invoke(obj, obj2, obj3);
    }
}
