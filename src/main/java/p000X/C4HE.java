package p000X;

import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import redex.C$StoreFenceHelper;

/* renamed from: X.4HE */
/* loaded from: classes3.dex */
public abstract class C4HE {
    public static String A00(String str, String str2, Object[] objArr) {
        return objArr.length > 0 ? String.format(str, objArr) : str2;
    }

    public static void A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv, StdDeserializer stdDeserializer) {
        c4mv.A0W(abstractC78133k5, stdDeserializer.A0f(c4mv));
        throw C0RU.createAndThrow();
    }

    public C4XP A06(C3LL c3ll) {
        return ((C4XP) C38991mN.A03(c3ll.A01, (this instanceof AbstractC90784Lo ? ((AbstractC90784Lo) this)._config : ((C4MV) this)._config).A07())).A00(c3ll.A03);
    }

    public InterfaceC55557RkQ A07(C3LL c3ll) {
        return (InterfaceC55557RkQ) C38991mN.A03(c3ll.A02, (this instanceof AbstractC90784Lo ? ((AbstractC90784Lo) this)._config : ((C4MV) this)._config).A07());
    }

    public PK8 A08(AbstractC38111ku abstractC38111ku, String str, String str2) {
        if (this instanceof AbstractC90784Lo) {
            String strA0k = String.format("Could not resolve type id '%s' as a subtype of %s", str, C38991mN.A04(abstractC38111ku));
            if (str2 != null) {
                strA0k = AbstractC10760Rg.A0k(strA0k, ": ", str2);
            }
            return new PK8(null, abstractC38111ku, strA0k, str);
        }
        String strA0k2 = String.format("Could not resolve type id '%s' as a subtype of %s", str, C38991mN.A04(abstractC38111ku));
        AbstractC78133k5 abstractC78133k5 = ((C4MV) this).A00;
        if (str2 != null) {
            strA0k2 = AbstractC10760Rg.A0k(strA0k2, ": ", str2);
        }
        return new PK8(abstractC78133k5, abstractC38111ku, strA0k2, str);
    }

    public C38101kt A09() {
        return (this instanceof C4MV ? ((C4MV) this)._config : ((AbstractC90784Lo) this)._config)._base._typeFactory;
    }

    public InterfaceC55881Rrc A0A(Object obj) {
        if (obj instanceof InterfaceC55881Rrc) {
            return (InterfaceC55881Rrc) obj;
        }
        if (!(obj instanceof Class)) {
            throw C18O.A0X(C18M.A00(675), AnonymousClass001.A0Y(obj), C18M.A00(669));
        }
        Class cls = (Class) obj;
        if (cls == AbstractC72453Ul.class || C38991mN.A0K(cls)) {
            return null;
        }
        if (InterfaceC55881Rrc.class.isAssignableFrom(cls)) {
            return (InterfaceC55881Rrc) C38991mN.A03(cls, (this instanceof AbstractC90784Lo ? ((AbstractC90784Lo) this)._config : ((C4MV) this)._config).A07());
        }
        throw C18O.A0X("AnnotationIntrospector returned Class ", cls.getName(), C18M.A00(668));
    }

    public String A0B(String str) {
        if (str == null) {
            return "[N/A]";
        }
        int length = str.length();
        if (length > 500) {
            str = AbstractC10760Rg.A0k(str.substring(0, 500), "]...[", str.substring(length - 500));
        }
        return String.format("\"%s\"", str);
    }

    public void A0C(AbstractC38111ku abstractC38111ku, String str) {
        if (!(this instanceof AbstractC90784Lo)) {
            throw C4R5.A00(((C4MV) this).A00, abstractC38111ku, str);
        }
        C4R5 c4r5 = new C4R5(((C4N8) ((AbstractC90784Lo) this)).A00, str);
        c4r5._type = abstractC38111ku;
        c4r5.A00 = null;
        c4r5.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        throw c4r5;
    }

    public void A0D(String str, Class cls) {
        A0C(cls == null ? null : A09().A0A(cls), str);
        throw C0RU.createAndThrow();
    }
}
