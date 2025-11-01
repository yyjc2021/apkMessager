package p000X;

/* renamed from: X.3uS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC83613uS {
    public Object A00(C4MV c4mv, String str) throws Throwable {
        Class cls;
        Object[] objArr;
        String str2;
        Object objA0P;
        if (!(this instanceof C90954Ml)) {
            C4RC c4rc = (C4RC) this;
            if (str == null) {
                return null;
            }
            C39121mv c39121mv = new C39121mv(c4mv.A00);
            c39121mv.A1A(str);
            try {
                C105484xK c105484xKA00 = C39121mv.A00(c39121mv.A02, c39121mv);
                c105484xKA00.A22();
                objA0P = c4rc._delegate.A0P(c105484xKA00, c4mv);
                if (objA0P == null) {
                    c4mv.A0l(c4rc._keyClass, str, "not a valid representation", new Object[0]);
                    throw C0RU.createAndThrow();
                }
                return objA0P;
            } catch (Exception e) {
                cls = c4rc._keyClass;
                objArr = new Object[]{e.getMessage()};
                str2 = "not a valid representation: %s";
                c4mv.A0l(cls, str, str2, objArr);
                throw C0RU.createAndThrow();
            }
        }
        C90954Ml c90954Ml = (C90954Ml) this;
        if (c90954Ml instanceof C83783un) {
            return str;
        }
        if (str == null) {
            return null;
        }
        try {
            objA0P = c90954Ml.A01(c4mv, str);
            if (objA0P == null) {
                Class cls2 = c90954Ml._keyClass;
                C39001mO[] c39001mOArr = C38991mN.A01;
                if (Enum.class.isAssignableFrom(cls2) && c4mv._config.A0G(EnumC38931mE.A0J)) {
                    return null;
                }
                c4mv.A0l(c90954Ml._keyClass, str, "not a valid representation", new Object[0]);
            }
            return objA0P;
        } catch (Exception e2) {
            cls = c90954Ml._keyClass;
            objArr = new Object[]{AnonymousClass001.A0Y(e2), C38991mN.A0A(e2)};
            str2 = "not a valid representation, problem: (%s) %s";
            c4mv.A0l(cls, str, str2, objArr);
            throw C0RU.createAndThrow();
        }
        throw C0RU.createAndThrow();
    }
}
