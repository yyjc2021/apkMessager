package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Qlu {
    public static final ThreadLocal A02 = new ThreadLocal();
    public Context A00;
    public QZP A01;

    /* JADX WARN: Removed duplicated region for block: B:124:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C52863Puj A00(Resources resources, TypedArray typedArray, int i) throws XmlPullParserException, Resources.NotFoundException, ClassNotFoundException, NumberFormatException {
        AbstractC53932QjC c51525Ouk;
        Object objA02;
        Object obj = null;
        int i2 = 0;
        boolean z = typedArray.getBoolean(3, false);
        ThreadLocal threadLocal = A02;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = typedArray.getString(2);
        if (string != null) {
            AbstractC53932QjC abstractC53932QjC = AbstractC53932QjC.A01;
            String resourcePackageName = resources.getResourcePackageName(i);
            c51525Ouk = AbstractC53932QjC.A09;
            if (!A03(c51525Ouk, string)) {
                c51525Ouk = AbstractC53932QjC.A07;
                if (!A03(c51525Ouk, string)) {
                    c51525Ouk = AbstractC53932QjC.A08;
                    if (!A03(c51525Ouk, string)) {
                        c51525Ouk = AbstractC53932QjC.A0C;
                        if (!A03(c51525Ouk, string)) {
                            c51525Ouk = AbstractC53932QjC.A0A;
                            if (!A03(c51525Ouk, string)) {
                                c51525Ouk = AbstractC53932QjC.A0B;
                                if (!A03(c51525Ouk, string)) {
                                    c51525Ouk = AbstractC53932QjC.A03;
                                    if (!A03(c51525Ouk, string)) {
                                        c51525Ouk = AbstractC53932QjC.A01;
                                        if (!A03(c51525Ouk, string)) {
                                            c51525Ouk = AbstractC53932QjC.A02;
                                            if (!A03(c51525Ouk, string)) {
                                                c51525Ouk = AbstractC53932QjC.A0G;
                                                AbstractC53932QjC c51524Ouj = c51525Ouk;
                                                if (!A03(c51525Ouk, string)) {
                                                    c51525Ouk = AbstractC53932QjC.A0E;
                                                    if (!A03(c51525Ouk, string)) {
                                                        c51525Ouk = AbstractC53932QjC.A0F;
                                                        if (!A03(c51525Ouk, string)) {
                                                            c51525Ouk = AbstractC53932QjC.A06;
                                                            if (!A03(c51525Ouk, string)) {
                                                                c51525Ouk = AbstractC53932QjC.A04;
                                                                if (!A03(c51525Ouk, string)) {
                                                                    c51525Ouk = AbstractC53932QjC.A05;
                                                                    if (!A03(c51525Ouk, string)) {
                                                                        c51525Ouk = AbstractC53932QjC.A0D;
                                                                        if (!A03(c51525Ouk, string)) {
                                                                            if (string.length() != 0) {
                                                                                try {
                                                                                    String strA0Z = (!C24750yX.A0W(".", 1, string) || resourcePackageName == null) ? string : AbstractC10760Rg.A0Z(resourcePackageName, string);
                                                                                    boolean zA1a = AbstractC44810L6p.A1a("[]", string);
                                                                                    if (zA1a) {
                                                                                        strA0Z = C24750yX.A05(strA0Z, 0, AbstractC44810L6p.A03(strA0Z, 2));
                                                                                    }
                                                                                    Class<?> cls = Class.forName(strA0Z);
                                                                                    C24750yX.A0F(cls);
                                                                                    C24750yX.A0G(cls, 0);
                                                                                    if (Parcelable.class.isAssignableFrom(cls)) {
                                                                                        c51524Ouj = zA1a ? new C51522Ouh(cls) : new C51523Oui(cls);
                                                                                    } else if (Enum.class.isAssignableFrom(cls) && !zA1a) {
                                                                                        c51524Ouj = new C51514OuZ(cls);
                                                                                    } else {
                                                                                        if (!Serializable.class.isAssignableFrom(cls)) {
                                                                                            throw AbstractC10760Rg.A04(strA0Z, " is not Serializable or Parcelable.");
                                                                                        }
                                                                                        c51524Ouj = zA1a ? new C51524Ouj(cls) : new C51525Ouk(cls);
                                                                                    }
                                                                                } catch (ClassNotFoundException e) {
                                                                                    throw AnonymousClass001.A0U(e);
                                                                                }
                                                                            }
                                                                            c51525Ouk = c51524Ouj;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            c51525Ouk = null;
        }
        if (typedArray.getValue(1, typedValue)) {
            AbstractC53932QjC abstractC53932QjC2 = AbstractC53932QjC.A0D;
            int i3 = typedValue.resourceId;
            if (c51525Ouk == abstractC53932QjC2) {
                if (i3 != 0) {
                    objA02 = Integer.valueOf(i3);
                } else {
                    if (typedValue.type != 16 || typedValue.data != 0) {
                        StringBuilder sbA0n = AnonymousClass001.A0n("unsupported value '");
                        sbA0n.append((Object) typedValue.string);
                        sbA0n.append("' for ");
                        sbA0n.append(c51525Ouk.A03());
                        throw new XmlPullParserException(AnonymousClass001.A0e(". Must be a reference to a resource.", sbA0n));
                    }
                    objA02 = 0;
                    obj = objA02;
                    i2 = 1;
                }
            } else if (i3 == 0) {
                AbstractC53932QjC abstractC53932QjC3 = AbstractC53932QjC.A0G;
                if (c51525Ouk == abstractC53932QjC3) {
                    objA02 = typedArray.getString(1);
                } else {
                    int i4 = typedValue.type;
                    if (i4 == 3) {
                        String string2 = typedValue.string.toString();
                        if (c51525Ouk == null) {
                            C24750yX.A0G(string2, 0);
                            try {
                                try {
                                    try {
                                        try {
                                            c51525Ouk = AbstractC53932QjC.A09;
                                            c51525Ouk.A02(string2);
                                        } catch (IllegalArgumentException unused) {
                                            c51525Ouk = AbstractC53932QjC.A06;
                                            c51525Ouk.A02(string2);
                                        }
                                    } catch (IllegalArgumentException unused2) {
                                        c51525Ouk = AbstractC53932QjC.A03;
                                        c51525Ouk.A02(string2);
                                    }
                                } catch (IllegalArgumentException unused3) {
                                    c51525Ouk = AbstractC53932QjC.A0C;
                                    c51525Ouk.A02(string2);
                                }
                            } catch (IllegalArgumentException unused4) {
                                C24750yX.A0K(abstractC53932QjC3, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                                c51525Ouk = abstractC53932QjC3;
                            }
                        }
                        objA02 = c51525Ouk.A02(string2);
                    } else if (i4 == 4) {
                        c51525Ouk = A02(typedValue, c51525Ouk, AbstractC53932QjC.A06, string, "float");
                        objA02 = Float.valueOf(typedValue.getFloat());
                    } else if (i4 == 5) {
                        c51525Ouk = A02(typedValue, c51525Ouk, AbstractC53932QjC.A09, string, "dimension");
                        objA02 = Integer.valueOf((int) typedValue.getDimension(resources.getDisplayMetrics()));
                    } else if (i4 == 18) {
                        c51525Ouk = A02(typedValue, c51525Ouk, AbstractC53932QjC.A03, string, "boolean");
                        objA02 = Boolean.valueOf(typedValue.data != 0);
                    } else {
                        if (i4 < 16 || i4 > 31) {
                            throw new XmlPullParserException(AbstractC10760Rg.A0V("unsupported argument type ", i4));
                        }
                        AbstractC53932QjC abstractC53932QjC4 = AbstractC53932QjC.A06;
                        if (c51525Ouk == abstractC53932QjC4) {
                            c51525Ouk = A02(typedValue, c51525Ouk, abstractC53932QjC4, string, "float");
                            objA02 = Float.valueOf(typedValue.data);
                        } else {
                            c51525Ouk = A02(typedValue, c51525Ouk, AbstractC53932QjC.A09, string, "integer");
                            objA02 = Integer.valueOf(typedValue.data);
                        }
                    }
                }
            } else {
                if (c51525Ouk != null) {
                    StringBuilder sbA0n2 = AnonymousClass001.A0n("unsupported value '");
                    sbA0n2.append((Object) typedValue.string);
                    sbA0n2.append("' for ");
                    sbA0n2.append(c51525Ouk.A03());
                    sbA0n2.append(". You must use a \"");
                    sbA0n2.append(abstractC53932QjC2.A03());
                    throw new XmlPullParserException(AnonymousClass001.A0e("\" type to reference other resources.", sbA0n2));
                }
                c51525Ouk = abstractC53932QjC2;
                objA02 = Integer.valueOf(i3);
            }
            if (objA02 != null) {
                obj = objA02;
                i2 = 1;
            }
        }
        if (c51525Ouk == null) {
            AbstractC53932QjC abstractC53932QjC5 = AbstractC53932QjC.A01;
            if (obj instanceof Integer) {
                c51525Ouk = AbstractC53932QjC.A09;
            } else if (obj instanceof int[]) {
                c51525Ouk = AbstractC53932QjC.A07;
            } else if (obj instanceof Long) {
                c51525Ouk = AbstractC53932QjC.A0C;
            } else if (obj instanceof long[]) {
                c51525Ouk = AbstractC53932QjC.A0A;
            } else if (obj instanceof Float) {
                c51525Ouk = AbstractC53932QjC.A06;
            } else if (obj instanceof float[]) {
                c51525Ouk = AbstractC53932QjC.A04;
            } else if (obj instanceof Boolean) {
                c51525Ouk = AbstractC53932QjC.A03;
            } else if (obj instanceof boolean[]) {
                c51525Ouk = AbstractC53932QjC.A01;
            } else if ((obj instanceof String) || obj == null) {
                c51525Ouk = AbstractC53932QjC.A0G;
            } else {
                if ((obj instanceof Object[]) && (obj instanceof String[])) {
                    c51525Ouk = AbstractC53932QjC.A0E;
                    C24750yX.A0K(c51525Ouk, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                } else {
                    Class<?> cls2 = obj.getClass();
                    if (cls2.isArray()) {
                        Class<?> componentType = cls2.getComponentType();
                        C24750yX.A0F(componentType);
                        if (Parcelable.class.isAssignableFrom(componentType)) {
                            Class<?> componentType2 = cls2.getComponentType();
                            C24750yX.A0K(componentType2, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                            c51525Ouk = new C51522Ouh(componentType2);
                        } else if (cls2.isArray()) {
                            Class<?> componentType3 = cls2.getComponentType();
                            C24750yX.A0F(componentType3);
                            if (Serializable.class.isAssignableFrom(componentType3)) {
                                Class<?> componentType4 = cls2.getComponentType();
                                C24750yX.A0K(componentType4, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                                c51525Ouk = new C51524Ouj(componentType4);
                            } else if (obj instanceof Parcelable) {
                                c51525Ouk = new C51523Oui(cls2);
                            } else if (obj instanceof Enum) {
                                c51525Ouk = new C51514OuZ(cls2);
                            } else {
                                if (!(obj instanceof Serializable)) {
                                    throw C18O.A0S("Object of type ", cls2.getName(), " is not supported for navigation arguments.");
                                }
                                c51525Ouk = new C51525Ouk(cls2);
                            }
                        }
                    }
                }
                C24750yX.A0K(c51525Ouk, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
            }
            C24750yX.A0K(c51525Ouk, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
            C24750yX.A0K(c51525Ouk, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
        }
        C52863Puj c52863Puj = new C52863Puj();
        if (c51525Ouk.A00) {
            if (!z) {
            }
            c52863Puj.A00 = c51525Ouk;
            c52863Puj.A03 = z;
            c52863Puj.A01 = obj;
            c52863Puj.A02 = AbstractC50864Ofz.A1X(i2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c52863Puj;
        }
        if (z) {
            throw AbstractC10760Rg.A04(c51525Ouk.A03(), " does not allow nullable values");
        }
        if (i2 != 0 && obj == null) {
            throw C18O.A0S("Argument with type ", c51525Ouk.A03(), " has null value but is not nullable.");
        }
        c52863Puj.A00 = c51525Ouk;
        c52863Puj.A03 = z;
        c52863Puj.A01 = obj;
        c52863Puj.A02 = AbstractC50864Ofz.A1X(i2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52863Puj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x02a4, code lost:
    
        throw p000X.AnonymousClass001.A0L("Cannot have an action with actionId 0");
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02a5, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01c9, code lost:
    
        if (r2.isEmpty() != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01cb, code lost:
    
        r4.A01 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01cf, code lost:
    
        if ((r8 instanceof p000X.C51511OuW) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01d1, code lost:
    
        r1 = p000X.AnonymousClass001.A0k();
        r1.append("Cannot add action ");
        r1.append(r5);
        r1.append(" to ");
        r1.append(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01ef, code lost:
    
        throw p000X.AnonymousClass001.A0q(p000X.AnonymousClass001.A0e(" as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.", r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01f0, code lost:
    
        if (r5 == 0) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01f2, code lost:
    
        r8.A02.A08(r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0295, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final AbstractC53780Qb1 A01(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i) throws XmlPullParserException, Resources.NotFoundException, IOException, ClassNotFoundException, NumberFormatException {
        AbstractC53780Qb1 c51511OuW;
        int depth;
        TypedArray typedArrayObtainAttributes;
        int depth2;
        Object obj;
        QZP qzp = this.A01;
        String name = xmlResourceParser.getName();
        C24750yX.A0C(name);
        AbstractC53762QaX abstractC53762QaXA00 = qzp.A00(name);
        if (abstractC53762QaXA00 instanceof C51529Ouo) {
            c51511OuW = new C51510OuV(abstractC53762QaXA00);
        } else if (abstractC53762QaXA00 instanceof C51528Oun) {
            c51511OuW = new C51512OuX(abstractC53762QaXA00);
        } else if (abstractC53762QaXA00 instanceof C51526Oul) {
            C51513OuY c51513OuY = new C51513OuY(abstractC53762QaXA00);
            C52824Pu3 c52824Pu3 = new C52824Pu3();
            c52824Pu3.A02 = c51513OuY;
            c52824Pu3.A01 = new C0AF(10);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51513OuY.A00 = c52824Pu3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51511OuW = c51513OuY;
        } else {
            c51511OuW = new C51511OuW(abstractC53762QaXA00);
        }
        c51511OuW.A03(this.A00, attributeSet);
        int depth3 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth3 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth3) {
                String name2 = xmlResourceParser.getName();
                if ("argument".equals(name2)) {
                    typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, QDZ.A01);
                    C24750yX.A0C(typedArrayObtainAttributes);
                    String string = typedArrayObtainAttributes.getString(0);
                    if (string == null) {
                        throw new XmlPullParserException("Arguments must have a name");
                    }
                    c51511OuW.A03.A05.put(string, A00(resources, typedArrayObtainAttributes, i));
                } else if ("deepLink".equals(name2)) {
                    typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, QDZ.A02);
                    C24750yX.A0C(typedArrayObtainAttributes);
                    String string2 = typedArrayObtainAttributes.getString(3);
                    String string3 = typedArrayObtainAttributes.getString(1);
                    String string4 = typedArrayObtainAttributes.getString(2);
                    if ((string2 == null || string2.length() == 0) && ((string3 == null || string3.length() == 0) && (string4 == null || string4.length() == 0))) {
                        break;
                    }
                    String strA0o = null;
                    String strA0o2 = string2 != null ? AbstractC50866Og1.A0o(this.A00, string2) : null;
                    if (string3 != null && string3.length() != 0) {
                        strA0o = AbstractC50866Og1.A0o(this.A00, string3);
                        if (strA0o.length() <= 0) {
                            throw AnonymousClass001.A0L("The NavDeepLink cannot have an empty action.");
                        }
                    }
                    C54050Qn6 c54050Qn6 = new C54050Qn6(strA0o2, strA0o, string4 != null ? AbstractC50866Og1.A0o(this.A00, string4) : null);
                    C52677PrV c52677PrV = c51511OuW.A03;
                    List listA00 = AbstractC52906PvU.A00(c52677PrV.A05, new C55046RYj(c54050Qn6, 4));
                    if (!listA00.isEmpty()) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Deep link ");
                        sbA0k.append(c54050Qn6.A06);
                        sbA0k.append(" can't be used to open destination ");
                        sbA0k.append(c52677PrV.A01);
                        throw AnonymousClass002.A05(listA00, ".\nFollowing required arguments are missing: ", sbA0k);
                    }
                    c52677PrV.A04.add(c54050Qn6);
                } else if ("action".equals(name2)) {
                    Context context = this.A00;
                    int[] iArr = QDZ.A00;
                    C24750yX.A0D(iArr);
                    typedArrayObtainAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                    int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    C53593QQi c53593QQi = new C53593QQi();
                    c53593QQi.A00 = resourceId2;
                    c53593QQi.A02 = null;
                    c53593QQi.A01 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    boolean z = typedArrayObtainAttributes.getBoolean(4, false);
                    boolean z2 = typedArrayObtainAttributes.getBoolean(10, false);
                    int resourceId3 = typedArrayObtainAttributes.getResourceId(7, -1);
                    boolean z3 = typedArrayObtainAttributes.getBoolean(8, false);
                    boolean z4 = typedArrayObtainAttributes.getBoolean(9, false);
                    int resourceId4 = typedArrayObtainAttributes.getResourceId(2, -1);
                    int resourceId5 = typedArrayObtainAttributes.getResourceId(3, -1);
                    int resourceId6 = typedArrayObtainAttributes.getResourceId(5, -1);
                    int resourceId7 = typedArrayObtainAttributes.getResourceId(6, -1);
                    C52875Puv c52875Puv = new C52875Puv();
                    c52875Puv.A08 = z;
                    c52875Puv.A07 = z2;
                    c52875Puv.A04 = resourceId3;
                    c52875Puv.A05 = z3;
                    c52875Puv.A06 = z4;
                    c52875Puv.A00 = resourceId4;
                    c52875Puv.A01 = resourceId5;
                    c52875Puv.A02 = resourceId6;
                    c52875Puv.A03 = resourceId7;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c53593QQi.A02 = c52875Puv;
                    Bundle bundleA0O = AbstractC50865Og0.A0O(0);
                    int depth4 = xmlResourceParser.getDepth() + 1;
                    while (true) {
                        int next2 = xmlResourceParser.next();
                        if (next2 == 1 || ((depth2 = xmlResourceParser.getDepth()) < depth4 && next2 == 3)) {
                            break;
                        }
                        if (next2 == 2 && depth2 <= depth4 && "argument".equals(xmlResourceParser.getName())) {
                            TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, QDZ.A01);
                            C24750yX.A0C(typedArrayObtainAttributes2);
                            String string5 = typedArrayObtainAttributes2.getString(0);
                            if (string5 == null) {
                                throw new XmlPullParserException("Arguments must have a name");
                            }
                            C52863Puj c52863PujA00 = A00(resources, typedArrayObtainAttributes2, i);
                            if (c52863PujA00.A02 && (obj = c52863PujA00.A01) != null) {
                                c52863PujA00.A00.A04(bundleA0O, obj, string5);
                            }
                            typedArrayObtainAttributes2.recycle();
                        }
                    }
                } else if ("include".equals(name2) && (c51511OuW instanceof C51513OuY)) {
                    typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, QD5.A02);
                    C24750yX.A0C(typedArrayObtainAttributes);
                    ((C51513OuY) c51511OuW).A06(A04(typedArrayObtainAttributes.getResourceId(0, 0)));
                } else if (c51511OuW instanceof C51513OuY) {
                    ((C51513OuY) c51511OuW).A06(A01(resources, xmlResourceParser, attributeSet, i));
                }
                typedArrayObtainAttributes.recycle();
            }
        }
    }

    public static final AbstractC53932QjC A02(TypedValue typedValue, AbstractC53932QjC abstractC53932QjC, AbstractC53932QjC abstractC53932QjC2, String str, String str2) throws XmlPullParserException {
        if (abstractC53932QjC == null) {
            return abstractC53932QjC2;
        }
        if (abstractC53932QjC == abstractC53932QjC2) {
            return abstractC53932QjC;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Type is ");
        sbA0k.append(str);
        sbA0k.append(AbstractC44809L6o.A00(73));
        sbA0k.append(str2);
        sbA0k.append(": ");
        throw new XmlPullParserException(AbstractC93734aB.A1A(sbA0k, typedValue.data));
    }

    public static boolean A03(AbstractC53932QjC abstractC53932QjC, Object obj) {
        return C24750yX.areEqual(abstractC53932QjC.A03(), obj);
    }

    public final C51513OuY A04(int i) throws Resources.NotFoundException {
        int next;
        Resources resources = this.A00.getResources();
        XmlResourceParser xml = resources.getXml(i);
        C24750yX.A0C(xml);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        String name = xml.getName();
                        C24750yX.A0F(attributeSetAsAttributeSet);
                        AbstractC53780Qb1 abstractC53780Qb1A01 = A01(resources, xml, attributeSetAsAttributeSet, i);
                        if (abstractC53780Qb1A01 instanceof C51513OuY) {
                            return (C51513OuY) abstractC53780Qb1A01;
                        }
                        throw C18O.A0S("Root element <", name, "> did not inflate into a NavGraph");
                    }
                } catch (Exception e) {
                    throw C18N.A0r(AbstractC10760Rg.A0H(xml.getLineNumber(), "Exception inflating ", resources.getResourceName(i), " line "), e);
                }
            } finally {
                xml.close();
            }
        } while (next != 1);
        throw new XmlPullParserException(AnonymousClass000.A00(52));
    }
}
