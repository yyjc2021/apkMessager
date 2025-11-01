package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.impl.FailingDeserializer;
import java.io.IOException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.581 */
/* loaded from: classes4.dex */
public abstract class AnonymousClass581 extends AbstractC51172OlW implements Serializable {
    public static final JsonDeserializer A01 = new FailingDeserializer();
    public final transient C4EZ A00;
    public String _managedReferenceName;
    public final InterfaceC89324Ep _nullProvider;
    public C3LL _objectIdInfo;
    public final C38981mM _propName;
    public int _propertyIndex;
    public final AbstractC38111ku _type;
    public final JsonDeserializer _valueDeserializer;
    public final AbstractC83623uT _valueTypeDeserializer;
    public TsK _viewMatcher;
    public final C38981mM _wrapperName;

    public AnonymousClass581(AnonymousClass581 anonymousClass581) {
        super(anonymousClass581);
        this._propertyIndex = -1;
        this._propName = anonymousClass581._propName;
        this._type = anonymousClass581._type;
        this._wrapperName = anonymousClass581._wrapperName;
        this.A00 = anonymousClass581.A00;
        this._valueDeserializer = anonymousClass581._valueDeserializer;
        this._valueTypeDeserializer = anonymousClass581._valueTypeDeserializer;
        this._managedReferenceName = anonymousClass581._managedReferenceName;
        this._propertyIndex = anonymousClass581._propertyIndex;
        this._viewMatcher = anonymousClass581._viewMatcher;
        this._objectIdInfo = anonymousClass581._objectIdInfo;
        this._nullProvider = anonymousClass581._nullProvider;
    }

    public static void A00(AbstractC78133k5 abstractC78133k5, Exception exc) throws Exception {
        C39001mO[] c39001mOArr = C38991mN.A01;
        if (exc instanceof IOException) {
            throw exc;
        }
        C38991mN.A0H(exc);
        Exception cause = exc;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        throw new C79333mP(abstractC78133k5, C38991mN.A0A(cause), cause);
    }

    public int A05() {
        if (this instanceof C58A) {
            return ((C58A) this).delegate.A05();
        }
        throw AnonymousClass001.A0P(String.format("Internal error: no creator index for property '%s' (of type %s)", this._propName._simpleName, AnonymousClass001.A0Y(this)));
    }

    public JsonDeserializer A06() {
        if (this instanceof C58A) {
            return ((C58A) this).delegate.A06();
        }
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        if (jsonDeserializer == A01) {
            return null;
        }
        return jsonDeserializer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass581 A07(JsonDeserializer jsonDeserializer) {
        C58A c58a;
        if (this instanceof AnonymousClass585) {
            AnonymousClass585 anonymousClass585 = (AnonymousClass585) this;
            JsonDeserializer jsonDeserializer2 = anonymousClass585._valueDeserializer;
            c58a = anonymousClass585;
            if (jsonDeserializer2 != jsonDeserializer) {
                InterfaceC89324Ep interfaceC89324Ep = anonymousClass585._nullProvider;
                if (jsonDeserializer2 == interfaceC89324Ep) {
                    interfaceC89324Ep = jsonDeserializer;
                }
                return new AnonymousClass585(jsonDeserializer, interfaceC89324Ep, anonymousClass585);
            }
        } else {
            C58A c58a2 = (C58A) this;
            AnonymousClass581 anonymousClass581A07 = c58a2.delegate.A07(jsonDeserializer);
            AnonymousClass581 anonymousClass581 = c58a2.delegate;
            c58a = c58a2;
            if (anonymousClass581A07 != anonymousClass581) {
                return c58a2.A0W(anonymousClass581A07);
            }
        }
        return c58a;
    }

    public AnonymousClass581 A08(C38981mM c38981mM) {
        if (this instanceof AnonymousClass585) {
            return new AnonymousClass585(c38981mM, (AnonymousClass585) this);
        }
        C58A c58a = (C58A) this;
        AnonymousClass581 anonymousClass581A08 = c58a.delegate.A08(c38981mM);
        return anonymousClass581A08 == c58a.delegate ? c58a : c58a.A0W(anonymousClass581A08);
    }

    public AnonymousClass581 A09(InterfaceC89324Ep interfaceC89324Ep) {
        if (this instanceof AnonymousClass585) {
            AnonymousClass585 anonymousClass585 = (AnonymousClass585) this;
            return new AnonymousClass585(anonymousClass585._valueDeserializer, interfaceC89324Ep, anonymousClass585);
        }
        C58A c58a = (C58A) this;
        AnonymousClass581 anonymousClass581A09 = c58a.delegate.A09(interfaceC89324Ep);
        return anonymousClass581A09 == c58a.delegate ? c58a : c58a.A0W(anonymousClass581A09);
    }

    public AnonymousClass581 A0A(String str) {
        C38981mM c38981mM;
        C38981mM c38981mM2 = this._propName;
        if (c38981mM2 == null) {
            c38981mM = new C38981mM(str, null);
        } else {
            if (str == null) {
                str = "";
            }
            c38981mM = str.equals(c38981mM2._simpleName) ? c38981mM2 : new C38981mM(str, c38981mM2._namespace);
            if (c38981mM == c38981mM2) {
                return this;
            }
        }
        return A08(c38981mM);
    }

    public C3LL A0B() {
        return this instanceof C58A ? ((C58A) this).delegate.A0B() : this._objectIdInfo;
    }

    public AbstractC83623uT A0C() {
        return this instanceof C58A ? ((C58A) this).delegate.A0C() : this._valueTypeDeserializer;
    }

    public Class A0D() {
        return this instanceof C58A ? ((C58A) this).delegate.A0D() : Ayn().A0A();
    }

    public Object A0E() {
        if (this instanceof C58A) {
            return ((C58A) this).delegate.A0E();
        }
        return null;
    }

    public final Object A0F(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        if (!abstractC78133k5.A1b(EnumC39391nP.A09)) {
            AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
            JsonDeserializer jsonDeserializer = this._valueDeserializer;
            if (abstractC83623uT != null) {
                return jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
            }
            Object objA0P = jsonDeserializer.A0P(abstractC78133k5, c4mv);
            if (objA0P != null) {
                return objA0P;
            }
        }
        return this._nullProvider.B2d(c4mv);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0G(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws Exception {
        Object objB2d;
        if (this instanceof C58C) {
            return A0I(obj, A0F(abstractC78133k5, c4mv));
        }
        AnonymousClass585 anonymousClass585 = (AnonymousClass585) this;
        if (!abstractC78133k5.A1b(EnumC39391nP.A09)) {
            AbstractC83623uT abstractC83623uT = anonymousClass585._valueTypeDeserializer;
            JsonDeserializer jsonDeserializer = anonymousClass585._valueDeserializer;
            if (abstractC83623uT == null) {
                objB2d = jsonDeserializer.A0P(abstractC78133k5, c4mv);
                if (objB2d == null) {
                    if (!anonymousClass585._skipNulls) {
                        objB2d = anonymousClass585._nullProvider.B2d(c4mv);
                    }
                }
            } else {
                objB2d = jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
            }
            try {
                anonymousClass585.A00.set(obj, objB2d);
            } catch (Exception e) {
                anonymousClass585.A0M(abstractC78133k5, e, objB2d);
                throw C0RU.createAndThrow();
            }
        }
        return obj;
    }

    public final Object A0H(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        if (!abstractC78133k5.A1b(EnumC39391nP.A09)) {
            if (this._valueTypeDeserializer != null) {
                return c4mv.A0F(this, c4mv.A09().A0A(obj.getClass())).A0R(abstractC78133k5, c4mv, obj);
            }
            Object objA0R = this._valueDeserializer.A0R(abstractC78133k5, c4mv, obj);
            if (objA0R != null) {
                return objA0R;
            }
        }
        InterfaceC89324Ep interfaceC89324Ep = this._nullProvider;
        return interfaceC89324Ep == C83723uf.A01 ? obj : interfaceC89324Ep.B2d(c4mv);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.58A] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.58A] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.58C] */
    public Object A0I(Object obj, Object obj2) throws Exception {
        if (this instanceof AnonymousClass585) {
            AnonymousClass585 anonymousClass585 = (AnonymousClass585) this;
            if (obj2 == null && anonymousClass585._skipNulls) {
                return obj;
            }
            try {
                anonymousClass585.A00.set(obj, obj2);
                return obj;
            } catch (Exception e) {
                anonymousClass585.A0M(null, e, obj2);
                throw C0RU.createAndThrow();
            }
        }
        ?? r5 = (C58A) this;
        if (r5 instanceof C58C) {
            r5 = (C58C) r5;
            if (obj2 != null) {
                if (!r5._isContainer) {
                    r5._backProperty.A0P(obj2, obj);
                } else if (obj2 instanceof Object[]) {
                    for (Object obj3 : (Object[]) obj2) {
                        if (obj3 != null) {
                            r5._backProperty.A0P(obj3, obj);
                        }
                    }
                } else if (obj2 instanceof Collection) {
                    for (Object obj4 : (Collection) obj2) {
                        if (obj4 != null) {
                            r5._backProperty.A0P(obj4, obj);
                        }
                    }
                } else {
                    if (!(obj2 instanceof Map)) {
                        throw AnonymousClass001.A0P(AbstractC10760Rg.A12("Unsupported container type (", AnonymousClass001.A0Y(obj2), ") when resolving reference '", r5._referenceName, "'"));
                    }
                    Iterator itA0u = C18O.A0u((Map) obj2);
                    while (itA0u.hasNext()) {
                        Object next = itA0u.next();
                        if (next != null) {
                            r5._backProperty.A0P(next, obj);
                        }
                    }
                }
            }
        }
        return r5.delegate.A0I(obj, obj2);
    }

    public String A0J() {
        return this instanceof C58A ? ((C58A) this).delegate.A0J() : this._managedReferenceName;
    }

    public void A0K() {
    }

    public void A0L(int i) {
        if (this instanceof C58A) {
            ((C58A) this).delegate.A0L(i);
            return;
        }
        int i2 = this._propertyIndex;
        if (i2 == -1) {
            this._propertyIndex = i;
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Property '");
        sbA0k.append(this._propName._simpleName);
        sbA0k.append("' already had index (");
        sbA0k.append(i2);
        sbA0k.append("), trying to assign ");
        throw AnonymousClass001.A0P(AbstractC93734aB.A1A(sbA0k, i));
    }

    public void A0M(AbstractC78133k5 abstractC78133k5, Exception exc, Object obj) throws Exception {
        if (!(exc instanceof IllegalArgumentException)) {
            A00(abstractC78133k5, exc);
            throw C0RU.createAndThrow();
        }
        String strA07 = C38991mN.A07(obj);
        StringBuilder sbA0o = AnonymousClass001.A0o("Problem deserializing property '");
        sbA0o.append(this._propName._simpleName);
        sbA0o.append("' (expected type: ");
        sbA0o.append(this._type);
        sbA0o.append("; actual type: ");
        sbA0o.append(strA07);
        sbA0o.append(")");
        String strA0A = C38991mN.A0A(exc);
        if (strA0A != null) {
            sbA0o.append(C18M.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS));
        } else {
            strA0A = " (no error message provided)";
        }
        throw new C79333mP(abstractC78133k5, AnonymousClass001.A0e(strA0A, sbA0o), exc);
    }

    public void A0N(C38921mD c38921mD) {
        AnonymousClass581 anonymousClass581;
        if (this instanceof AnonymousClass585) {
            C38991mN.A0J(((AnonymousClass585) this).A00, c38921mD.A09(EnumC38841m5.A0L));
            return;
        }
        if (this instanceof C58A) {
            C58A c58a = (C58A) this;
            if (c58a instanceof C58C) {
                C58C c58c = (C58C) c58a;
                c58c.delegate.A0N(c38921mD);
                anonymousClass581 = c58c._backProperty;
            } else {
                anonymousClass581 = c58a.delegate;
            }
            anonymousClass581.A0N(c38921mD);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0O(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Exception {
        Object objB2d;
        if (!(this instanceof AnonymousClass585)) {
            C58A c58a = (C58A) this;
            c58a.A0I(obj, c58a.delegate.A0F(abstractC78133k5, c4mv));
            return;
        }
        AnonymousClass585 anonymousClass585 = (AnonymousClass585) this;
        if (!abstractC78133k5.A1b(EnumC39391nP.A09)) {
            AbstractC83623uT abstractC83623uT = anonymousClass585._valueTypeDeserializer;
            JsonDeserializer jsonDeserializer = anonymousClass585._valueDeserializer;
            if (abstractC83623uT == null) {
                objB2d = jsonDeserializer.A0P(abstractC78133k5, c4mv);
                if (objB2d == null) {
                    if (anonymousClass585._skipNulls) {
                        return;
                    } else {
                        objB2d = anonymousClass585._nullProvider.B2d(c4mv);
                    }
                }
            } else {
                objB2d = jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
            }
        }
        try {
            anonymousClass585.A00.set(obj, objB2d);
        } catch (Exception e) {
            anonymousClass585.A0M(abstractC78133k5, e, objB2d);
            throw C0RU.createAndThrow();
        }
    }

    public void A0P(Object obj, Object obj2) throws Exception {
        if (!(this instanceof AnonymousClass585)) {
            C58A c58a = (C58A) this;
            if (c58a instanceof C58C) {
                c58a.A0I(obj, obj2);
                return;
            } else {
                c58a.delegate.A0P(obj, obj2);
                return;
            }
        }
        AnonymousClass585 anonymousClass585 = (AnonymousClass585) this;
        if (obj2 == null && anonymousClass585._skipNulls) {
            return;
        }
        try {
            anonymousClass585.A00.set(obj, obj2);
        } catch (Exception e) {
            anonymousClass585.A0M(null, e, obj2);
            throw C0RU.createAndThrow();
        }
    }

    public boolean A0Q() {
        if (this instanceof C58A) {
            return ((C58A) this).delegate.A0Q();
        }
        JsonDeserializer jsonDeserializer = this._valueDeserializer;
        return (jsonDeserializer == null || jsonDeserializer == A01) ? false : true;
    }

    public boolean A0R() {
        return this instanceof C58A ? ((C58A) this).delegate.A0R() : this._valueTypeDeserializer != null;
    }

    public boolean A0S() {
        return this instanceof C58A ? ((C58A) this).delegate.A0S() : this._viewMatcher != null;
    }

    public boolean A0T() {
        return false;
    }

    public boolean A0U() {
        if (this instanceof C58A) {
            return ((C58A) this).delegate.A0U();
        }
        return false;
    }

    public boolean A0V(Class cls) {
        if (this instanceof C58A) {
            return ((C58A) this).delegate.A0V(cls);
        }
        TsK tsK = this._viewMatcher;
        return tsK == null || tsK.A01(cls);
    }

    @Override // p000X.InterfaceC56093Rvi
    public C38981mM Aq1() {
        return this._propName;
    }

    @Override // p000X.InterfaceC56093Rvi
    public AbstractC65042x3 Ayn() {
        return this instanceof AnonymousClass585 ? ((AnonymousClass585) this)._annotated : ((C58A) this).delegate.Ayn();
    }

    @Override // p000X.InterfaceC56093Rvi
    public AbstractC38111ku BLU() {
        return this._type;
    }

    @Override // p000X.InterfaceC56093Rvi
    public final String getName() {
        return this._propName._simpleName;
    }

    public String toString() {
        return AbstractC10760Rg.A0k("[property '", this._propName._simpleName, "']");
    }

    public AnonymousClass581(JsonDeserializer jsonDeserializer, InterfaceC89324Ep interfaceC89324Ep, AnonymousClass581 anonymousClass581) {
        super(anonymousClass581);
        this._propertyIndex = -1;
        this._propName = anonymousClass581._propName;
        this._type = anonymousClass581._type;
        this._wrapperName = anonymousClass581._wrapperName;
        this.A00 = anonymousClass581.A00;
        this._valueTypeDeserializer = anonymousClass581._valueTypeDeserializer;
        this._managedReferenceName = anonymousClass581._managedReferenceName;
        this._propertyIndex = anonymousClass581._propertyIndex;
        jsonDeserializer = jsonDeserializer == null ? A01 : jsonDeserializer;
        this._valueDeserializer = jsonDeserializer;
        this._viewMatcher = anonymousClass581._viewMatcher;
        this._objectIdInfo = anonymousClass581._objectIdInfo;
        this._nullProvider = interfaceC89324Ep == A01 ? jsonDeserializer : interfaceC89324Ep;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnonymousClass581(AbstractC38111ku abstractC38111ku, AbstractC65082x7 abstractC65082x7, AbstractC83623uT abstractC83623uT, C4EZ c4ez) {
        C38981mM c38981mMA0E = abstractC65082x7.A0E();
        abstractC65082x7.A0F();
        this(abstractC38111ku, abstractC65082x7.A0D(), c38981mMA0E, abstractC83623uT, c4ez);
    }

    public AnonymousClass581(AbstractC38111ku abstractC38111ku, C57z c57z, C38981mM c38981mM, AbstractC83623uT abstractC83623uT, C4EZ c4ez) {
        String strA00;
        super(c57z);
        this._propertyIndex = -1;
        if (c38981mM == null) {
            c38981mM = C38981mM.A00;
        } else {
            String str = c38981mM._simpleName;
            if (!str.isEmpty() && (strA00 = C39471nj.A00.A00(str)) != c38981mM._simpleName) {
                c38981mM = new C38981mM(strA00, c38981mM._namespace);
            }
        }
        this._propName = c38981mM;
        this._type = abstractC38111ku;
        this._wrapperName = null;
        this.A00 = c4ez;
        this._viewMatcher = null;
        this._valueTypeDeserializer = abstractC83623uT != null ? abstractC83623uT.A04(this) : abstractC83623uT;
        JsonDeserializer jsonDeserializer = A01;
        this._valueDeserializer = jsonDeserializer;
        this._nullProvider = jsonDeserializer;
    }

    public AnonymousClass581(AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, C57z c57z, C38981mM c38981mM) {
        String strA00;
        super(c57z);
        this._propertyIndex = -1;
        if (c38981mM == null) {
            c38981mM = C38981mM.A00;
        } else {
            String str = c38981mM._simpleName;
            if (!str.isEmpty() && (strA00 = C39471nj.A00.A00(str)) != c38981mM._simpleName) {
                c38981mM = new C38981mM(strA00, c38981mM._namespace);
            }
        }
        this._propName = c38981mM;
        this._type = abstractC38111ku;
        this._wrapperName = null;
        this.A00 = null;
        this._viewMatcher = null;
        this._valueTypeDeserializer = null;
        this._valueDeserializer = jsonDeserializer;
        this._nullProvider = jsonDeserializer;
    }

    public AnonymousClass581(C38981mM c38981mM, AnonymousClass581 anonymousClass581) {
        super(anonymousClass581);
        this._propertyIndex = -1;
        this._propName = c38981mM;
        this._type = anonymousClass581._type;
        this._wrapperName = anonymousClass581._wrapperName;
        this.A00 = anonymousClass581.A00;
        this._valueDeserializer = anonymousClass581._valueDeserializer;
        this._valueTypeDeserializer = anonymousClass581._valueTypeDeserializer;
        this._managedReferenceName = anonymousClass581._managedReferenceName;
        this._propertyIndex = anonymousClass581._propertyIndex;
        this._viewMatcher = anonymousClass581._viewMatcher;
        this._objectIdInfo = anonymousClass581._objectIdInfo;
        this._nullProvider = anonymousClass581._nullProvider;
    }
}
