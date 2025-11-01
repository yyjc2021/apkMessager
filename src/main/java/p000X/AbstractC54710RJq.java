package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.IOException;
import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.RJq */
/* loaded from: classes10.dex */
public abstract class AbstractC54710RJq implements Serializable {
    public static final long serialVersionUID = 1;
    public final AbstractC83613uS _keyDeserializer;
    public final InterfaceC56093Rvi _property;
    public final AbstractC65042x3 _setter;
    public final boolean _setterIsField;
    public final AbstractC38111ku _type;
    public JsonDeserializer _valueDeserializer;
    public final AbstractC83623uT _valueTypeDeserializer;

    public AbstractC54710RJq(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, AbstractC65042x3 abstractC65042x3, AbstractC83623uT abstractC83623uT) {
        this._property = interfaceC56093Rvi;
        this._setter = abstractC65042x3;
        this._type = abstractC38111ku;
        this._valueDeserializer = jsonDeserializer;
        this._valueTypeDeserializer = abstractC83623uT;
        this._keyDeserializer = abstractC83613uS;
        this._setterIsField = abstractC65042x3 instanceof C57W;
    }

    public int A01() {
        return -1;
    }

    public Object A02() {
        throw AbstractC44814L6t.A0s("Cannot call createParameterObject() on ", AnonymousClass001.A0Y(this));
    }

    public void A03(Object obj, Object obj2, Object obj3) throws Throwable {
        try {
            A07(obj, obj2, obj3);
        } catch (IOException e) {
            throw e;
        } catch (Exception e2) {
            e = e2;
            if (!(e instanceof IllegalArgumentException)) {
                C39001mO[] c39001mOArr = C38991mN.A01;
                if (e instanceof IOException) {
                    throw e;
                }
                C38991mN.A0H(e);
                while (e.getCause() != null) {
                    e = e.getCause();
                }
                throw new C79333mP(null, C38991mN.A0A(e), e);
            }
            String strA07 = C38991mN.A07(obj3);
            StringBuilder sbA0o = AnonymousClass001.A0o("Problem deserializing \"any-property\" '");
            sbA0o.append(obj2);
            sbA0o.append(AbstractC10760Rg.A0k("' of class ", C38991mN.A06(this._setter.A0A()), " (expected type: "));
            sbA0o.append(this._type);
            sbA0o.append(AbstractC93724aA.A00(560));
            sbA0o.append(strA07);
            sbA0o.append(")");
            String strA0A = C38991mN.A0A(e);
            if (strA0A != null) {
                sbA0o.append(C18M.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS));
            } else {
                strA0A = AbstractC93724aA.A00(503);
            }
            throw new C79333mP(null, AnonymousClass001.A0e(strA0A, sbA0o), e);
        }
    }

    public abstract AbstractC54710RJq A04(JsonDeserializer jsonDeserializer);

    public Object A05(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        if (abstractC78133k5.A1b(EnumC39391nP.A09)) {
            return this._valueDeserializer.B2d(c4mv);
        }
        AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        return abstractC83623uT != null ? jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT) : jsonDeserializer.A0P(abstractC78133k5, c4mv);
    }

    public void A06(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj, String str) throws Throwable {
        try {
            AbstractC83613uS abstractC83613uS = this._keyDeserializer;
            A03(obj, abstractC83613uS == null ? str : abstractC83613uS.A00(c4mv, str), A05(abstractC78133k5, c4mv));
        } catch (PDZ e) {
            if (this._valueDeserializer.A0O() == null) {
                throw new C79333mP(abstractC78133k5, "Unresolved forward reference but no identity info.", e);
            }
            Class cls = this._type._class;
            PJf pJf = new PJf();
            ((AbstractC52758Pst) pJf).A00 = e;
            ((AbstractC52758Pst) pJf).A01 = cls;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            pJf.A00 = this;
            pJf.A01 = obj;
            pJf.A02 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            e._roid.A00(pJf);
        }
    }

    public abstract void A07(Object obj, Object obj2, Object obj3);

    public Object readResolve() {
        AbstractC65042x3 abstractC65042x3 = this._setter;
        if (abstractC65042x3 == null || abstractC65042x3.A08() == null) {
            throw AnonymousClass001.A0L("Missing method/field (broken JDK (de)serialization?)");
        }
        return this;
    }

    public String toString() {
        return AbstractC10760Rg.A0k("[any property on class ", C38991mN.A06(this._setter.A0A()), "]");
    }
}
