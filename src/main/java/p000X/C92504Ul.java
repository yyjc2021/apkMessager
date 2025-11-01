package p000X;

/* renamed from: X.4Ul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C92504Ul {
    public static void A00(Object obj, boolean z) {
        if (obj != null) {
            if (!(obj instanceof Class)) {
                throw C18O.A0T("AnnotationIntrospector returned EnumNamingStrategy definition of type %s; expected type `Class<EnumNamingStrategy>` instead", new Object[]{C38991mN.A07(obj)});
            }
            Class cls = (Class) obj;
            if (cls != InterfaceC93184Ye.class) {
                if (!InterfaceC93184Ye.class.isAssignableFrom(cls)) {
                    throw C18O.A0T("Problem with AnnotationIntrospector returned Class %s; expected `Class<EnumNamingStrategy>`", new Object[]{C38991mN.A07(cls)});
                }
                C38991mN.A03(cls, z);
            }
        }
    }
}
