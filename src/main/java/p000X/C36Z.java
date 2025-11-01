package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;

/* renamed from: X.36Z, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C36Z extends AbstractC54710RJq implements Serializable {
    public static final long serialVersionUID = 1;
    public C38941mF _nodeFactory;
    public int _parameterIndex;

    @Override // p000X.AbstractC54710RJq
    public int A01() {
        return this._parameterIndex;
    }

    @Override // p000X.AbstractC54710RJq
    public Object A02() {
        return new C2L6(this._nodeFactory);
    }

    @Override // p000X.AbstractC54710RJq
    public AbstractC54710RJq A04(JsonDeserializer jsonDeserializer) {
        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Cannot call withValueDeserializer() on ", AnonymousClass001.A0Y(this)));
    }

    @Override // p000X.AbstractC54710RJq
    public Object A05(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return this._valueDeserializer.A0P(abstractC78133k5, c4mv);
    }

    @Override // p000X.AbstractC54710RJq
    public void A07(Object obj, Object obj2, Object obj3) {
        C2L6 c2l6 = (C2L6) obj;
        if (obj3 == null) {
            obj3 = C105504xM.A00;
        }
        c2l6._children.put(obj2, obj3);
    }
}
