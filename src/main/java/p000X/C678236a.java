package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;

/* renamed from: X.36a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C678236a extends AbstractC54710RJq implements Serializable {
    public static final long serialVersionUID = 1;
    public C38941mF _nodeFactory;

    private void A00(AbstractC38141kx abstractC38141kx, Object obj, String str) throws IllegalAccessException, IllegalArgumentException, C79333mP {
        C2L6 c2l6;
        C57W c57w = (C57W) this._setter;
        Object objA0B = c57w.A0B(obj);
        if (objA0B == null) {
            c2l6 = new C2L6(this._nodeFactory);
            c57w.A0F(obj, c2l6);
        } else {
            if (!(objA0B instanceof C2L6)) {
                throw new C79333mP(null, String.format("Value \"any-setter\" '%s' not `ObjectNode` but %s", this._property.getName(), C38991mN.A06(objA0B.getClass())));
            }
            c2l6 = (C2L6) objA0B;
        }
        if (abstractC38141kx == null) {
            abstractC38141kx = C105504xM.A00;
        }
        c2l6._children.put(str, abstractC38141kx);
    }

    @Override // p000X.AbstractC54710RJq
    public AbstractC54710RJq A04(JsonDeserializer jsonDeserializer) {
        return this;
    }

    @Override // p000X.AbstractC54710RJq
    public Object A05(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return this._valueDeserializer.A0P(abstractC78133k5, c4mv);
    }

    @Override // p000X.AbstractC54710RJq
    public void A06(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj, String str) throws IllegalAccessException, IllegalArgumentException, C79333mP {
        A00((AbstractC38141kx) this._valueDeserializer.A0P(abstractC78133k5, c4mv), obj, str);
    }

    @Override // p000X.AbstractC54710RJq
    public void A07(Object obj, Object obj2, Object obj3) throws IllegalAccessException, IllegalArgumentException, C79333mP {
        A00((AbstractC38141kx) obj3, obj, (String) obj2);
    }
}
