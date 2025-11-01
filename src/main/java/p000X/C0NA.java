package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import redex.C$StoreFenceHelper;

/* renamed from: X.0NA */
/* loaded from: classes.dex */
public abstract class C0NA {
    public static final ThreadLocal A01 = new ThreadLocal();
    public static final WeakHashMap A02 = new WeakHashMap(0);
    public static final Object A00 = new Object();

    public static Typeface A01(Context context, int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceA02 = A02(context, resources, typedValue, null, i, 0, false, false);
        if (typefaceA02 == null) {
            throw new Resources.NotFoundException(AbstractC10760Rg.A0k("Font resource ID #0x", Integer.toHexString(i), " could not be retrieved."));
        }
        return typefaceA02;
    }

    public static void A04(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            } else {
                continue;
            }
            if (i <= 0) {
                return;
            }
        }
    }

    public static ColorStateList A00(Resources.Theme theme, Resources resources, int i) throws Resources.NotFoundException {
        ThreadLocal threadLocal = A01;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        ColorStateList colorStateListA01 = null;
        if (i2 >= 28 && i2 <= 31) {
            return null;
        }
        try {
            colorStateListA01 = AbstractC53815Qbq.A01(theme, resources, resources.getXml(i));
            return colorStateListA01;
        } catch (Exception e) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
            return colorStateListA01;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface A02(Context context, Resources resources, TypedValue typedValue, C0TO c0to, int i, int i2, boolean z, boolean z2) throws Resources.NotFoundException {
        StringBuilder sbA0k;
        String str;
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("Resource \"");
            sbA0k2.append(resources.getResourceName(i));
            sbA0k2.append("\" (");
            sbA0k2.append(Integer.toHexString(i));
            throw new Resources.NotFoundException(AnonymousClass001.A0Z(typedValue, ") is not a Font: ", sbA0k2));
        }
        String string = charSequence.toString();
        if (string.startsWith("res/")) {
            Typeface typefaceA02 = AbstractC51271Op5.A02(resources, string, i, typedValue.assetCookie, i2);
            if (typefaceA02 != null) {
                if (c0to != null) {
                    c0to.A02(typefaceA02);
                }
            } else if (!z2) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        InterfaceC55505RjW interfaceC55505RjWA03 = A03(resources, resources.getXml(i));
                        if (interfaceC55505RjWA03 != null) {
                            return AbstractC51271Op5.A00(context, resources, interfaceC55505RjWA03, c0to, string, i, typedValue.assetCookie, i2, z);
                        }
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        if (c0to != null) {
                            c0to.A00(-3);
                            return null;
                        }
                    } else {
                        typefaceA02 = AbstractC51271Op5.A01(context, resources, string, i, typedValue.assetCookie, i2);
                        if (c0to != null) {
                            if (typefaceA02 != null) {
                                c0to.A02(typefaceA02);
                                return typefaceA02;
                            }
                            c0to.A00(-3);
                            return typefaceA02;
                        }
                    }
                } catch (IOException e) {
                    e = e;
                    sbA0k = AnonymousClass001.A0k();
                    str = "Failed to read xml resource ";
                    sbA0k.append(str);
                    Log.e("ResourcesCompat", AnonymousClass001.A0e(string, sbA0k), e);
                    if (c0to != null) {
                    }
                    return null;
                } catch (XmlPullParserException e2) {
                    e = e2;
                    sbA0k = AnonymousClass001.A0k();
                    str = "Failed to parse xml resource ";
                    sbA0k.append(str);
                    Log.e("ResourcesCompat", AnonymousClass001.A0e(string, sbA0k), e);
                    if (c0to != null) {
                    }
                    return null;
                }
            }
            return typefaceA02;
        }
        if (c0to != null) {
            c0to.A00(-3);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    public static InterfaceC55505RjW A03(Resources resources, XmlPullParser xmlPullParser) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        C54179Qxl c54179Qxl;
        ?? A0t;
        List listEmptyList;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                xmlPullParser.require(2, null, "font-family");
                if (!xmlPullParser.getName().equals("font-family")) {
                    A04(xmlPullParser);
                    return null;
                }
                TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC11110Sx.A01);
                String string = typedArrayObtainAttributes.getString(0);
                String string2 = typedArrayObtainAttributes.getString(4);
                String string3 = typedArrayObtainAttributes.getString(5);
                int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
                int integer = typedArrayObtainAttributes.getInteger(2, 1);
                int integer2 = typedArrayObtainAttributes.getInteger(3, 500);
                String string4 = typedArrayObtainAttributes.getString(6);
                typedArrayObtainAttributes.recycle();
                if (string == null || string2 == null || string3 == null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            if (xmlPullParser.getName().equals("font")) {
                                TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC11110Sx.A02);
                                int i = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                                boolean zA1P = AnonymousClass001.A1P(1, typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0));
                                int i2 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                                String string5 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                                int i3 = typedArrayObtainAttributes2.getInt(i2, 0);
                                int i4 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                                int resourceId2 = typedArrayObtainAttributes2.getResourceId(i4, 0);
                                String string6 = typedArrayObtainAttributes2.getString(i4);
                                typedArrayObtainAttributes2.recycle();
                                while (xmlPullParser.next() != 3) {
                                    A04(xmlPullParser);
                                }
                                PrD prD = new PrD();
                                prD.A03 = string6;
                                prD.A02 = i;
                                prD.A05 = zA1P;
                                prD.A04 = string5;
                                prD.A01 = i3;
                                prD.A00 = resourceId2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(prD);
                            } else {
                                A04(xmlPullParser);
                            }
                        }
                    }
                    if (arrayListA0t.isEmpty()) {
                        return null;
                    }
                    PrD[] prDArr = (PrD[]) arrayListA0t.toArray(new PrD[0]);
                    C54179Qxl c54179Qxl2 = new C54179Qxl();
                    c54179Qxl2.A00 = prDArr;
                    c54179Qxl = c54179Qxl2;
                } else {
                    while (xmlPullParser.next() != 3) {
                        A04(xmlPullParser);
                    }
                    if (resourceId == 0) {
                        listEmptyList = Collections.emptyList();
                    } else {
                        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(resourceId);
                        try {
                            if (typedArrayObtainTypedArray.length() == 0) {
                                A0t = Collections.emptyList();
                            } else {
                                A0t = AnonymousClass001.A0t();
                                if (typedArrayObtainTypedArray.getType(0) == 1) {
                                    for (int i5 = 0; i5 < typedArrayObtainTypedArray.length(); i5++) {
                                        int resourceId3 = typedArrayObtainTypedArray.getResourceId(i5, 0);
                                        if (resourceId3 != 0) {
                                            String[] stringArray = resources.getStringArray(resourceId3);
                                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                            for (String str : stringArray) {
                                                arrayListA0t2.add(Base64.decode(str, 0));
                                            }
                                            A0t.add(arrayListA0t2);
                                        }
                                    }
                                } else {
                                    String[] stringArray2 = resources.getStringArray(resourceId);
                                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                    for (String str2 : stringArray2) {
                                        arrayListA0t3.add(Base64.decode(str2, 0));
                                    }
                                    A0t.add(arrayListA0t3);
                                }
                            }
                        } finally {
                            typedArrayObtainTypedArray.recycle();
                        }
                    }
                    QOA qoa = new QOA(string, string2, string3, listEmptyList);
                    C54180Qxm c54180Qxm = new C54180Qxm();
                    c54180Qxm.A02 = qoa;
                    c54180Qxm.A00 = integer;
                    c54180Qxm.A01 = integer2;
                    c54180Qxm.A03 = string4;
                    c54179Qxl = c54180Qxm;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54179Qxl;
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }
}
