package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.Hke, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C37222Hke extends MenuInflater {
    public static final Class[] A04;
    public static final Class[] A05;
    public Context A00;
    public Object A01;
    public final Object[] A02;
    public final Object[] A03;

    static {
        Class[] clsArr = {Context.class};
        A05 = clsArr;
        A04 = clsArr;
    }

    public C37222Hke(Context context) {
        super(context);
        this.A00 = context;
        Object[] objArr = {context};
        this.A03 = objArr;
        this.A02 = objArr;
    }

    private Object A00(Object obj) {
        return ((obj instanceof Activity) || !(obj instanceof ContextWrapper)) ? obj : A00(AbstractC36435HSq.A0R(obj));
    }

    public static Constructor A01(Context context, String str, Class[] clsArr) throws NoSuchMethodException, SecurityException {
        Constructor<?> constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(clsArr);
        constructor.setAccessible(true);
        return constructor;
    }

    public static void A02(int i, Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (i >= 2) {
            if (obj instanceof K2Q) {
                K2Q k2q = (K2Q) obj;
                k2q.A03 = (k2q.A03 & (-5)) | 4;
                return;
            }
            if (obj instanceof MenuItemC37367Hoq) {
                MenuItemC37367Hoq menuItemC37367Hoq = (MenuItemC37367Hoq) obj;
                try {
                    Method declaredMethod = menuItemC37367Hoq.A01;
                    if (declaredMethod == null) {
                        declaredMethod = menuItemC37367Hoq.A00.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        menuItemC37367Hoq.A01 = declaredMethod;
                    }
                    declaredMethod.invoke(menuItemC37367Hoq.A00, true);
                } catch (Exception e) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03c8  */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A03(AttributeSet attributeSet, Menu menu, XmlPullParser xmlPullParser) throws XmlPullParserException, IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        C0U8 c0u8;
        Object objNewInstance2;
        Object objNewInstance3;
        C0U8 c0u82 = null;
        String string = null;
        int resourceId = 0;
        boolean z = false;
        int i = 0;
        char cCharAt = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z2 = false;
        CharSequence text = null;
        boolean z3 = false;
        int resourceId2 = 0;
        int resourceId3 = 0;
        String string2 = null;
        int i4 = 0;
        char cCharAt2 = 0;
        int i5 = 0;
        CharSequence text2 = null;
        CharSequence text3 = null;
        CharSequence text4 = null;
        boolean z4 = false;
        ColorStateList colorStateListA00 = null;
        PorterDuff.Mode modeA00 = null;
        int resourceId4 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        boolean z5 = true;
        boolean z6 = true;
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw AbstractC10760Rg.A06("Expecting menu, got ", name);
                }
                int next = xmlPullParser.next();
                String str = null;
                boolean z7 = false;
                boolean z8 = false;
                while (next != 1) {
                    if (next != 2) {
                        if (next == 3) {
                            String name2 = xmlPullParser.getName();
                            if (z8 && name2.equals(str)) {
                                str = null;
                                z8 = false;
                            } else if (name2.equals("group")) {
                                resourceId4 = 0;
                                i6 = 0;
                                i7 = 0;
                                i8 = 0;
                                z5 = true;
                                z6 = true;
                            } else if (name2.equals("item")) {
                                if (!z) {
                                    if (c0u82 == null || !((ActionProviderVisibilityListenerC37409Hq1) c0u82).A01.hasSubMenu()) {
                                        z = true;
                                        MenuItem menuItemAdd = menu.add(resourceId4, resourceId3, i2, text2);
                                        boolean z9 = false;
                                        menuItemAdd.setChecked(z2).setVisible(z4).setEnabled(z3).setCheckable(C18O.A1U(i3, 1)).setTitleCondensed(text3).setIcon(resourceId2);
                                        if (i5 >= 0) {
                                            menuItemAdd.setShowAsAction(i5);
                                        }
                                        if (string2 != null) {
                                            Context context = this.A00;
                                            if (context.isRestricted()) {
                                                throw AnonymousClass001.A0P("The android:onClick attribute cannot be used within a restricted context");
                                            }
                                            Object objA00 = this.A01;
                                            if (objA00 == null) {
                                                objA00 = A00(context);
                                                this.A01 = objA00;
                                            }
                                            menuItemAdd.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC42182Jz1(objA00, string2));
                                        }
                                        A02(i3, menuItemAdd);
                                        if (string != null) {
                                            try {
                                                objNewInstance2 = A01(this.A00, string, A05).newInstance(this.A03);
                                            } catch (Exception e) {
                                                Log.w("SupportMenuInflater", AbstractC10760Rg.A0Z("Cannot instantiate class: ", string), e);
                                                objNewInstance2 = null;
                                            }
                                            menuItemAdd.setActionView((View) objNewInstance2);
                                            z9 = true;
                                        }
                                        if (resourceId > 0) {
                                            if (z9) {
                                                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                                            } else {
                                                menuItemAdd.setActionView(resourceId);
                                            }
                                        }
                                        if (c0u82 != null) {
                                            A04(menuItemAdd, c0u82);
                                        }
                                        C0UX.A00(menuItemAdd, text);
                                        if (menuItemAdd instanceof C0TU) {
                                            ((C0TU) menuItemAdd).D5e(text4);
                                        } else {
                                            menuItemAdd.setTooltipText(text4);
                                        }
                                        if (menuItemAdd instanceof C0TU) {
                                            ((C0TU) menuItemAdd).setAlphabeticShortcut(cCharAt, i);
                                        } else {
                                            menuItemAdd.setAlphabeticShortcut(cCharAt, i);
                                        }
                                        if (menuItemAdd instanceof C0TU) {
                                            ((C0TU) menuItemAdd).setNumericShortcut(cCharAt2, i4);
                                        } else {
                                            menuItemAdd.setNumericShortcut(cCharAt2, i4);
                                        }
                                        if (modeA00 != null) {
                                            if (menuItemAdd instanceof C0TU) {
                                                ((C0TU) menuItemAdd).setIconTintMode(modeA00);
                                            } else {
                                                menuItemAdd.setIconTintMode(modeA00);
                                            }
                                        }
                                        if (colorStateListA00 != null) {
                                            if (menuItemAdd instanceof C0TU) {
                                                ((C0TU) menuItemAdd).setIconTintList(colorStateListA00);
                                            } else {
                                                menuItemAdd.setIconTintList(colorStateListA00);
                                            }
                                        }
                                    } else {
                                        z = true;
                                        MenuItem item = menu.addSubMenu(resourceId4, resourceId3, i2, text2).getItem();
                                        boolean z10 = false;
                                        item.setChecked(z2).setVisible(z4).setEnabled(z3).setCheckable(C18O.A1U(i3, 1)).setTitleCondensed(text3).setIcon(resourceId2);
                                        if (i5 >= 0) {
                                            item.setShowAsAction(i5);
                                        }
                                        if (string2 != null) {
                                            Context context2 = this.A00;
                                            if (context2.isRestricted()) {
                                                throw AnonymousClass001.A0P("The android:onClick attribute cannot be used within a restricted context");
                                            }
                                            Object objA002 = this.A01;
                                            if (objA002 == null) {
                                                objA002 = A00(context2);
                                                this.A01 = objA002;
                                            }
                                            item.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC42182Jz1(objA002, string2));
                                        }
                                        A02(i3, item);
                                        if (string != null) {
                                            try {
                                                objNewInstance3 = A01(this.A00, string, A05).newInstance(this.A03);
                                            } catch (Exception e2) {
                                                Log.w("SupportMenuInflater", AbstractC10760Rg.A0Z("Cannot instantiate class: ", string), e2);
                                                objNewInstance3 = null;
                                            }
                                            item.setActionView((View) objNewInstance3);
                                            z10 = true;
                                        }
                                        if (resourceId > 0) {
                                            if (z10) {
                                                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                                            } else {
                                                item.setActionView(resourceId);
                                            }
                                        }
                                        A04(item, c0u82);
                                        C0UX.A00(item, text);
                                        boolean z11 = item instanceof C0TU;
                                        if (z11) {
                                            C0TU c0tu = (C0TU) item;
                                            c0tu.D5e(text4);
                                            c0tu.setAlphabeticShortcut(cCharAt, i);
                                            c0tu.setNumericShortcut(cCharAt2, i4);
                                        } else {
                                            item.setTooltipText(text4);
                                            item.setAlphabeticShortcut(cCharAt, i);
                                            item.setNumericShortcut(cCharAt2, i4);
                                        }
                                        if (modeA00 != null) {
                                            if (z11) {
                                                ((C0TU) item).setIconTintMode(modeA00);
                                            } else {
                                                item.setIconTintMode(modeA00);
                                            }
                                        }
                                        if (colorStateListA00 != null) {
                                            if (z11) {
                                                ((C0TU) item).setIconTintList(colorStateListA00);
                                            } else {
                                                item.setIconTintList(colorStateListA00);
                                            }
                                        }
                                    }
                                }
                            } else if (name2.equals("menu")) {
                                z7 = true;
                            }
                        }
                    } else if (!z8) {
                        String name3 = xmlPullParser.getName();
                        if (name3.equals("group")) {
                            TypedArray typedArrayObtainStyledAttributes = this.A00.obtainStyledAttributes(attributeSet, AbstractC1072351x.A0F);
                            resourceId4 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                            i6 = typedArrayObtainStyledAttributes.getInt(3, 0);
                            i7 = typedArrayObtainStyledAttributes.getInt(4, 0);
                            i8 = typedArrayObtainStyledAttributes.getInt(5, 0);
                            z5 = typedArrayObtainStyledAttributes.getBoolean(2, true);
                            z6 = typedArrayObtainStyledAttributes.getBoolean(0, true);
                            typedArrayObtainStyledAttributes.recycle();
                        } else if (name3.equals("item")) {
                            Context context3 = this.A00;
                            C1072451y c1072451y = new C1072451y(context3, context3.obtainStyledAttributes(attributeSet, AbstractC1072351x.A0G));
                            TypedArray typedArray = c1072451y.A02;
                            resourceId3 = typedArray.getResourceId(2, 0);
                            i2 = (typedArray.getInt(5, i6) & (-65536)) | (typedArray.getInt(6, i7) & 65535);
                            text2 = typedArray.getText(7);
                            text3 = typedArray.getText(8);
                            resourceId2 = typedArray.getResourceId(0, 0);
                            String string3 = typedArray.getString(9);
                            cCharAt = string3 == null ? (char) 0 : string3.charAt(0);
                            i = typedArray.getInt(16, 4096);
                            String string4 = typedArray.getString(10);
                            cCharAt2 = string4 == null ? (char) 0 : string4.charAt(0);
                            i4 = typedArray.getInt(20, 4096);
                            i3 = typedArray.hasValue(11) ? typedArray.getBoolean(11, false) : i8;
                            z2 = typedArray.getBoolean(3, false);
                            z4 = typedArray.getBoolean(4, z5);
                            z3 = typedArray.getBoolean(1, z6);
                            i5 = typedArray.getInt(21, -1);
                            string2 = typedArray.getString(12);
                            resourceId = typedArray.getResourceId(13, 0);
                            string = typedArray.getString(15);
                            String string5 = typedArray.getString(14);
                            if (string5 == 0) {
                                c0u82 = null;
                                text = typedArray.getText(17);
                                text4 = typedArray.getText(22);
                                modeA00 = typedArray.hasValue(19) ? AnonymousClass521.A00(modeA00, typedArray.getInt(19, -1)) : null;
                                colorStateListA00 = typedArray.hasValue(18) ? c1072451y.A00(18) : null;
                                typedArray.recycle();
                                z = false;
                            } else if (resourceId == 0 && string == null) {
                                try {
                                    string5 = A01(context3, string5, A04).newInstance(this.A02);
                                    c0u8 = string5;
                                } catch (Exception e3) {
                                    Log.w("SupportMenuInflater", AbstractC10760Rg.A0Z("Cannot instantiate class: ", string5), e3);
                                    c0u8 = null;
                                }
                                c0u82 = c0u8;
                                text = typedArray.getText(17);
                                text4 = typedArray.getText(22);
                                if (typedArray.hasValue(19)) {
                                }
                                if (typedArray.hasValue(18)) {
                                }
                                typedArray.recycle();
                                z = false;
                            } else {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                c0u82 = null;
                                text = typedArray.getText(17);
                                text4 = typedArray.getText(22);
                                if (typedArray.hasValue(19)) {
                                }
                                if (typedArray.hasValue(18)) {
                                }
                                typedArray.recycle();
                                z = false;
                            }
                        } else if (name3.equals("menu")) {
                            z = true;
                            SubMenu subMenuAddSubMenu = menu.addSubMenu(resourceId4, resourceId3, i2, text2);
                            MenuItem item2 = subMenuAddSubMenu.getItem();
                            boolean z12 = false;
                            item2.setChecked(z2).setVisible(z4).setEnabled(z3).setCheckable(C18O.A1U(i3, 1)).setTitleCondensed(text3).setIcon(resourceId2);
                            if (i5 >= 0) {
                                item2.setShowAsAction(i5);
                            }
                            if (string2 != null) {
                                Context context4 = this.A00;
                                if (context4.isRestricted()) {
                                    throw AnonymousClass001.A0P("The android:onClick attribute cannot be used within a restricted context");
                                }
                                Object objA003 = this.A01;
                                if (objA003 == null) {
                                    objA003 = A00(context4);
                                    this.A01 = objA003;
                                }
                                item2.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC42182Jz1(objA003, string2));
                            }
                            A02(i3, item2);
                            if (string != null) {
                                try {
                                    objNewInstance = A01(this.A00, string, A05).newInstance(this.A03);
                                } catch (Exception e4) {
                                    Log.w("SupportMenuInflater", AbstractC10760Rg.A0Z("Cannot instantiate class: ", string), e4);
                                    objNewInstance = null;
                                }
                                item2.setActionView((View) objNewInstance);
                                z12 = true;
                            }
                            if (resourceId > 0) {
                                if (z12) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                                } else {
                                    item2.setActionView(resourceId);
                                }
                            }
                            if (c0u82 != null) {
                                A04(item2, c0u82);
                            }
                            C0UX.A00(item2, text);
                            if (item2 instanceof C0TU) {
                                ((C0TU) item2).D5e(text4);
                            } else {
                                item2.setTooltipText(text4);
                            }
                            if (item2 instanceof C0TU) {
                                ((C0TU) item2).setAlphabeticShortcut(cCharAt, i);
                            } else {
                                item2.setAlphabeticShortcut(cCharAt, i);
                            }
                            if (item2 instanceof C0TU) {
                                ((C0TU) item2).setNumericShortcut(cCharAt2, i4);
                            } else {
                                item2.setNumericShortcut(cCharAt2, i4);
                            }
                            if (modeA00 != null) {
                                if (item2 instanceof C0TU) {
                                    ((C0TU) item2).setIconTintMode(modeA00);
                                } else {
                                    item2.setIconTintMode(modeA00);
                                }
                            }
                            if (colorStateListA00 != null) {
                                if (item2 instanceof C0TU) {
                                    ((C0TU) item2).setIconTintList(colorStateListA00);
                                } else {
                                    item2.setIconTintList(colorStateListA00);
                                }
                            }
                            A03(attributeSet, subMenuAddSubMenu, xmlPullParser);
                        } else {
                            str = name3;
                            z8 = true;
                        }
                    }
                    next = xmlPullParser.next();
                    if (z7) {
                        return;
                    }
                }
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        throw AnonymousClass001.A0T("Unexpected end of document");
    }

    public static void A04(MenuItem menuItem, C0U8 c0u8) {
        if (menuItem instanceof C0TU) {
            ((C0TU) menuItem).D54(c0u8);
        } else {
            Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof C0TS)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.A00.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof K2O) {
                    K2O k2o = (K2O) menu;
                    if (!k2o.A0D) {
                        k2o.A07();
                        z = true;
                    }
                }
                A03(attributeSetAsAttributeSet, menu, layout);
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
            }
        } finally {
            if (z) {
                ((K2O) menu).A06();
            }
            if (layout != null) {
                layout.close();
            }
        }
    }
}
