package p000X;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.EnumMap;
import java.util.EnumSet;

/* loaded from: classes10.dex */
public class PKR extends RDG implements Serializable {
    public static final long serialVersionUID = 1;
    public AbstractC54709RJo _subTypeValidator;

    private String A00(C38101kt c38101kt, Class cls, Object obj) {
        Class declaringClass;
        C4F1 c4f1A0D;
        Class declaringClass2;
        C39001mO[] c39001mOArr = C38991mN.A01;
        if (Enum.class.isAssignableFrom(cls) && !cls.isEnum()) {
            cls = cls.getSuperclass();
        }
        String name = cls.getName();
        if (name.startsWith("java.util.")) {
            if (obj instanceof EnumSet) {
                AbstractCollection abstractCollection = (AbstractCollection) obj;
                if (abstractCollection.isEmpty()) {
                    C53864Qhb c53864Qhb = C53864Qhb.A04;
                    Field field = c53864Qhb.A03;
                    if (field == null) {
                        throw C18O.A0W("Cannot figure out type parameter for `EnumSet` (odd JDK platform?), problem: ", c53864Qhb.A01);
                    }
                    try {
                        declaringClass2 = (Class) field.get(abstractCollection);
                    } catch (Exception e) {
                        throw new IllegalArgumentException(e);
                    }
                } else {
                    declaringClass2 = ((Enum) abstractCollection.iterator().next()).getDeclaringClass();
                }
                c4f1A0D = c38101kt.A0B(c38101kt.A08(null, C38101kt.A07, declaringClass2), EnumSet.class);
            } else if (obj instanceof EnumMap) {
                AbstractMap abstractMap = (AbstractMap) obj;
                if (abstractMap.isEmpty()) {
                    C53864Qhb c53864Qhb2 = C53864Qhb.A04;
                    Field field2 = c53864Qhb2.A02;
                    if (field2 == null) {
                        throw C18O.A0W("Cannot figure out type parameter for `EnumMap` (odd JDK platform?), problem: ", c53864Qhb2.A00);
                    }
                    try {
                        declaringClass = (Class) field2.get(abstractMap);
                    } catch (Exception e2) {
                        throw new IllegalArgumentException(e2);
                    }
                } else {
                    declaringClass = ((Enum) C18O.A0t(abstractMap).next()).getDeclaringClass();
                }
                c4f1A0D = c38101kt.A0D(EnumMap.class, declaringClass, Object.class);
            }
            return c4f1A0D.A0e();
        }
        if (name.indexOf(36) >= 0 && C38991mN.A00(cls) != null && C38991mN.A00(this._baseType._class) == null) {
            return this._baseType._class.getName();
        }
        return name;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r4.A01() != r1) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC38111ku A01(C4HE c4he, String str) throws PK8 {
        AbstractC38111ku abstractC38111kuA07;
        Class<?> clsA0F;
        Class cls;
        AbstractC38111ku abstractC38111ku = this._baseType;
        AbstractC54709RJo abstractC54709RJo = this._subTypeValidator;
        int iIndexOf = str.indexOf(60);
        AbstractC63372to abstractC63372to = c4he instanceof AbstractC90784Lo ? ((AbstractC90784Lo) c4he)._config : ((C4MV) c4he)._config;
        if (iIndexOf > 0) {
            str.substring(0, iIndexOf);
            Integer numA00 = abstractC54709RJo.A00();
            abstractC38111kuA07 = c4he.A09().A09(str);
            if (abstractC38111kuA07.A0d(abstractC38111ku._class)) {
                Integer num = C0RG.A00;
                if (numA00 != num) {
                }
                return abstractC38111kuA07;
            }
            throw c4he.A08(abstractC38111ku, str, "Not a subtype");
        }
        Integer numA002 = abstractC54709RJo.A00();
        try {
            clsA0F = c4he.A09().A0F(str);
            cls = abstractC38111ku._class;
        } catch (ClassNotFoundException unused) {
            abstractC38111kuA07 = null;
        } catch (Exception e) {
            throw c4he.A08(abstractC38111ku, str, String.format("problem: (%s) %s", AnonymousClass001.A0Y(e), C38991mN.A0A(e)));
        }
        if (cls == clsA0F || cls.isAssignableFrom(clsA0F)) {
            abstractC38111kuA07 = abstractC63372to._base._typeFactory.A07(abstractC38111ku, clsA0F, false);
            if (numA002 != C0RG.A0C || abstractC54709RJo.A01() == C0RG.A00) {
                if (abstractC38111kuA07 == null) {
                    if (c4he instanceof C4MV) {
                        C4MV c4mv = (C4MV) c4he;
                        AbstractC38111ku abstractC38111ku2 = this._baseType;
                        if (c4mv._config._problemHandlers != null) {
                            throw AnonymousClass001.A0R("handleUnknownTypeId");
                        }
                        if (c4mv.A0r(EnumC38931mE.A07)) {
                            throw c4mv.A08(abstractC38111ku2, str, "no such class found");
                        }
                        return null;
                    }
                }
                return abstractC38111kuA07;
            }
            throw c4he.A08(abstractC38111ku, str, AbstractC10760Rg.A0k("Configured `PolymorphicTypeValidator` (of type ", C38991mN.A07(abstractC54709RJo), ") denied resolution"));
        }
        throw c4he.A08(abstractC38111ku, str, "Not a subtype");
    }

    @Override // p000X.InterfaceC55923RsT
    public String AjZ() {
        return "class name used as type id";
    }

    @Override // p000X.InterfaceC55923RsT
    public String BSr(Object obj) {
        if (!(this instanceof PKO)) {
            return A00(this._typeFactory, obj.getClass(), obj);
        }
        String strA0Y = AnonymousClass001.A0Y(obj);
        return strA0Y.startsWith(((PKO) this)._basePackagePrefix) ? strA0Y.substring(r1.length() - 1) : strA0Y;
    }

    @Override // p000X.InterfaceC55923RsT
    public String BSs(Class cls, Object obj) {
        return A00(this._typeFactory, cls, obj);
    }

    @Override // p000X.InterfaceC55923RsT
    public AbstractC38111ku DGD(C4HE c4he, String str) {
        return A01(c4he, str);
    }
}
