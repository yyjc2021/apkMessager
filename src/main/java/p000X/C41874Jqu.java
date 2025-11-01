package p000X;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.ArrayAdapter;
import android.widget.PopupWindow;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.google.android.material.theme.MaterialComponentsViewInflater;
import java.lang.reflect.Constructor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jqu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C41874Jqu {
    public final Object[] A00 = new Object[2];
    public static final Class[] A07 = {Context.class, AttributeSet.class};
    public static final int[] A03 = {R.attr.onClick};
    public static final int[] A01 = {R.attr.accessibilityHeading};
    public static final int[] A02 = {R.attr.accessibilityPaneTitle};
    public static final int[] A04 = {R.attr.screenReaderFocusable};
    public static final String[] A05 = {"android.widget.", "android.view.", "android.webkit."};
    public static final C0SJ A06 = new C0SJ(0);

    private View A00(Context context, String str, String str2) throws NoSuchMethodException, SecurityException {
        String strA0Z;
        C0SJ c0sj = A06;
        Constructor constructor = (Constructor) c0sj.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strA0Z = AbstractC10760Rg.A0Z(str2, str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strA0Z = str;
            }
            constructor = Class.forName(strA0Z, false, context.getClassLoader()).asSubclass(View.class).getConstructor(A07);
            c0sj.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.A00);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0395 A[Catch: all -> 0x045c, TryCatch #6 {all -> 0x045c, blocks: (B:113:0x0367, B:115:0x036d, B:117:0x0373, B:123:0x038e, B:125:0x0395, B:126:0x039c, B:128:0x03a3, B:118:0x037b, B:120:0x0381, B:122:0x0387), top: B:195:0x0367 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03a3 A[Catch: all -> 0x045c, TRY_LEAVE, TryCatch #6 {all -> 0x045c, blocks: (B:113:0x0367, B:115:0x036d, B:117:0x0373, B:123:0x038e, B:125:0x0395, B:126:0x039c, B:128:0x03a3, B:118:0x037b, B:120:0x0381, B:122:0x0387), top: B:195:0x0367 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0499  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v12, types: [X.HoX, android.view.View, android.widget.TextView, android.widget.ToggleButton] */
    /* JADX WARN: Type inference failed for: r11v13, types: [androidx.appcompat.widget.AppCompatImageView] */
    /* JADX WARN: Type inference failed for: r11v14, types: [X.HVD] */
    /* JADX WARN: Type inference failed for: r11v15, types: [X.HVD, X.How, android.view.View, android.widget.AutoCompleteTextView, android.widget.TextView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17, types: [androidx.appcompat.widget.AppCompatCheckBox] */
    /* JADX WARN: Type inference failed for: r11v19, types: [X.Hme] */
    /* JADX WARN: Type inference failed for: r11v2, types: [X.Ho5] */
    /* JADX WARN: Type inference failed for: r11v20, types: [X.HmQ] */
    /* JADX WARN: Type inference failed for: r11v21, types: [com.google.android.material.button.MaterialButton] */
    /* JADX WARN: Type inference failed for: r11v22, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r11v23, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3, types: [X.HZO] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v4, types: [X.HZO, android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r11v5, types: [X.HnK] */
    /* JADX WARN: Type inference failed for: r11v6, types: [androidx.appcompat.widget.AppCompatSeekBar] */
    /* JADX WARN: Type inference failed for: r11v8, types: [X.HoD] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View A01(String str, Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int i;
        int resourceId;
        C40873JVz c40873JVz;
        int resourceId2;
        ?? c37337Ho5;
        TypedArray typedArrayA00;
        C37286HmV c37286HmV;
        Context context2;
        String string;
        String attributeValue = str;
        Context c5z2 = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1072351x.A0P, 0, 0);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId3 != 0 && (!(context instanceof C5Z2) || ((C5Z2) context).A00 != resourceId3)) {
            c5z2 = new C5Z2(context, resourceId3);
        }
        switch (attributeValue.hashCode()) {
            case -1946472170:
                if (attributeValue.equals("RatingBar")) {
                    C37341HoF c37341HoF = new C37341HoF(c5z2, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f040b31);
                    AnonymousClass523.A03(c37341HoF.getContext(), c37341HoF);
                    C41669JlS c41669JlS = new C41669JlS();
                    c41669JlS.A01 = c37341HoF;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c37341HoF.A00 = c41669JlS;
                    c41669JlS.A02(attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f040b31);
                    c37337Ho5 = c37341HoF;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    context2 = c37337Ho5.getContext();
                    if ((context2 instanceof ContextWrapper) && c37337Ho5.hasOnClickListeners()) {
                        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, A03);
                        string = typedArrayObtainStyledAttributes2.getString(0);
                        if (string != null) {
                            ViewOnClickListenerC42194JzD viewOnClickListenerC42194JzD = new ViewOnClickListenerC42194JzD();
                            viewOnClickListenerC42194JzD.A01 = c37337Ho5;
                            viewOnClickListenerC42194JzD.A02 = string;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c37337Ho5.setOnClickListener(viewOnClickListenerC42194JzD);
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                    }
                    if (Build.VERSION.SDK_INT <= 28) {
                        TypedArray typedArrayObtainStyledAttributes3 = c5z2.obtainStyledAttributes(attributeSet, A01);
                        if (typedArrayObtainStyledAttributes3.hasValue(0)) {
                            C0AH.A0I(c37337Ho5, typedArrayObtainStyledAttributes3.getBoolean(0, false));
                        }
                        typedArrayObtainStyledAttributes3.recycle();
                        TypedArray typedArrayObtainStyledAttributes4 = c5z2.obtainStyledAttributes(attributeSet, A02);
                        if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                            C0AH.A0F(c37337Ho5, typedArrayObtainStyledAttributes4.getString(0));
                        }
                        typedArrayObtainStyledAttributes4.recycle();
                        TypedArray typedArrayObtainStyledAttributes5 = c5z2.obtainStyledAttributes(attributeSet, A04);
                        if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                            C0AH.A0J(c37337Ho5, typedArrayObtainStyledAttributes5.getBoolean(0, false));
                        }
                        typedArrayObtainStyledAttributes5.recycle();
                        return c37337Ho5;
                    }
                    return c37337Ho5;
                }
                c37337Ho5 = 0;
                c37337Ho5 = 0;
                c37337Ho5 = 0;
                if (context != c5z2) {
                    if (attributeValue.equals("view")) {
                        attributeValue = attributeSet.getAttributeValue(null, "class");
                    }
                    try {
                        Object[] objArr = this.A00;
                        objArr[0] = c5z2;
                        objArr[1] = attributeSet;
                        if (-1 == attributeValue.indexOf(46)) {
                            int i2 = 0;
                            while (true) {
                                String[] strArr = A05;
                                if (i2 < 3) {
                                    View viewA00 = A00(c5z2, attributeValue, strArr[i2]);
                                    if (viewA00 != null) {
                                        objArr[0] = null;
                                        objArr[1] = null;
                                        c37337Ho5 = viewA00;
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                }
                            }
                        } else {
                            View viewA002 = A00(c5z2, attributeValue, null);
                            objArr[0] = null;
                            objArr[1] = null;
                            c37337Ho5 = viewA002;
                        }
                    } catch (Exception unused) {
                        Object[] objArr2 = this.A00;
                        objArr2[0] = null;
                        objArr2[1] = null;
                    } catch (Throwable th) {
                        Object[] objArr3 = this.A00;
                        objArr3[0] = null;
                        objArr3[1] = null;
                        throw th;
                    }
                    if (c37337Ho5 != 0) {
                        context2 = c37337Ho5.getContext();
                        if (context2 instanceof ContextWrapper) {
                            TypedArray typedArrayObtainStyledAttributes22 = context2.obtainStyledAttributes(attributeSet, A03);
                            string = typedArrayObtainStyledAttributes22.getString(0);
                            if (string != null) {
                            }
                            typedArrayObtainStyledAttributes22.recycle();
                        }
                        if (Build.VERSION.SDK_INT <= 28) {
                        }
                    }
                }
                return c37337Ho5;
            case -1455429095:
                if (attributeValue.equals("CheckedTextView")) {
                    i = com.facebook.orca.R.attr._name_removed__res_0x7f0401f8;
                    c5z2.getResources();
                    c5z2.getResources();
                    C37286HmV c37286HmV2 = new C37286HmV(c5z2, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f0401f8);
                    Context context3 = c37286HmV2.getContext();
                    AnonymousClass523.A03(context3, c37286HmV2);
                    HVC hvc = new HVC(c37286HmV2);
                    c37286HmV2.A03 = hvc;
                    hvc.A07(attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f0401f8);
                    hvc.A05();
                    AnonymousClass524 anonymousClass524 = new AnonymousClass524(c37286HmV2);
                    c37286HmV2.A00 = anonymousClass524;
                    anonymousClass524.A03(attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f0401f8);
                    C40143J2h c40143J2h = new C40143J2h();
                    c40143J2h.A00 = c37286HmV2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c37286HmV2.A01 = c40143J2h;
                    int[] iArr = AbstractC1072351x.A0B;
                    C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context3, attributeSet, iArr, com.facebook.orca.R.attr._name_removed__res_0x7f0401f8, 0);
                    TypedArray typedArray = c1072451yA0b.A02;
                    C0AH.A07(context3, typedArray, attributeSet, c37286HmV2, iArr, com.facebook.orca.R.attr._name_removed__res_0x7f0401f8, 0);
                    try {
                        if (!typedArray.hasValue(1) || (resourceId2 = typedArray.getResourceId(1, 0)) == 0) {
                            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                                c37286HmV2.setCheckMarkDrawable(AbstractC36437HSs.A0U(context3, resourceId));
                            }
                            if (typedArray.hasValue(2)) {
                                c37286HmV2.setCheckMarkTintList(c1072451yA0b.A00(2));
                            }
                            if (typedArray.hasValue(3)) {
                                c37286HmV2.setCheckMarkTintMode(AnonymousClass521.A00(null, typedArray.getInt(3, -1)));
                            }
                            typedArray.recycle();
                            c40873JVz = c37286HmV2.A02;
                            c37286HmV = c37286HmV2;
                            if (c40873JVz == null) {
                                c40873JVz = new C40873JVz(c37286HmV2);
                                c37286HmV2.A02 = c40873JVz;
                                c37286HmV = c37286HmV2;
                            }
                            c40873JVz.A00(attributeSet, i);
                            c37337Ho5 = c37286HmV;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            context2 = c37337Ho5.getContext();
                            if (context2 instanceof ContextWrapper) {
                            }
                            if (Build.VERSION.SDK_INT <= 28) {
                            }
                        } else {
                            try {
                                c37286HmV2.setCheckMarkDrawable(AbstractC36437HSs.A0U(context3, resourceId2));
                            } catch (Resources.NotFoundException unused2) {
                            }
                            if (typedArray.hasValue(2)) {
                            }
                            if (typedArray.hasValue(3)) {
                            }
                            typedArray.recycle();
                            c40873JVz = c37286HmV2.A02;
                            c37286HmV = c37286HmV2;
                            if (c40873JVz == null) {
                            }
                            c40873JVz.A00(attributeSet, i);
                            c37337Ho5 = c37286HmV;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            context2 = c37337Ho5.getContext();
                            if (context2 instanceof ContextWrapper) {
                            }
                            if (Build.VERSION.SDK_INT <= 28) {
                            }
                        }
                        return c37337Ho5;
                    } catch (Throwable th2) {
                        typedArray.recycle();
                        throw th2;
                    }
                }
                c37337Ho5 = 0;
                c37337Ho5 = 0;
                c37337Ho5 = 0;
                if (context != c5z2) {
                }
                return c37337Ho5;
            case -1346021293:
                if (!attributeValue.equals("MultiAutoCompleteTextView")) {
                    c37337Ho5 = 0;
                    c37337Ho5 = 0;
                    c37337Ho5 = 0;
                    if (context != c5z2) {
                    }
                    return c37337Ho5;
                }
                c37337Ho5 = new C37337Ho5(c5z2, attributeSet);
                context2 = c37337Ho5.getContext();
                if (context2 instanceof ContextWrapper) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                return c37337Ho5;
            case -938935918:
                if (attributeValue.equals("TextView")) {
                    if (this instanceof MaterialComponentsViewInflater) {
                        c37337Ho5 = new MaterialTextView(C5Z1.A00(c5z2, attributeSet, R.attr.textViewStyle, 0), attributeSet, R.attr.textViewStyle);
                        Context context4 = c37337Ho5.getContext();
                        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
                        if (!context4.getTheme().resolveAttribute(com.facebook.orca.R.attr._name_removed__res_0x7f040d35, typedValueA0g, true) || typedValueA0g.type != 18 || typedValueA0g.data != 0) {
                            Resources.Theme theme = context4.getTheme();
                            int[] iArr2 = C5Z3.A0H;
                            TypedArray typedArrayObtainStyledAttributes6 = theme.obtainStyledAttributes(attributeSet, iArr2, R.attr.textViewStyle, 0);
                            int iA00 = MaterialTextView.A00(context4, typedArrayObtainStyledAttributes6, 1, 2);
                            typedArrayObtainStyledAttributes6.recycle();
                            if (iA00 == -1) {
                                TypedArray typedArrayObtainStyledAttributes7 = theme.obtainStyledAttributes(attributeSet, iArr2, R.attr.textViewStyle, 0);
                                int resourceId4 = typedArrayObtainStyledAttributes7.getResourceId(0, -1);
                                typedArrayObtainStyledAttributes7.recycle();
                                if (resourceId4 != -1) {
                                    TypedArray typedArrayObtainStyledAttributes8 = theme.obtainStyledAttributes(resourceId4, C5Z3.A0G);
                                    int iA002 = MaterialTextView.A00(context4, typedArrayObtainStyledAttributes8, 1, 2);
                                    typedArrayObtainStyledAttributes8.recycle();
                                    if (iA002 >= 0) {
                                        c37337Ho5.setLineHeight(iA002);
                                    }
                                }
                            }
                        }
                    } else {
                        c37337Ho5 = new HZO(c5z2, attributeSet, R.attr.textViewStyle);
                    }
                }
                context2 = c37337Ho5.getContext();
                if (context2 instanceof ContextWrapper) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                return c37337Ho5;
            case -937446323:
                if (attributeValue.equals("ImageButton")) {
                    c37337Ho5 = new C37314HnK(c5z2, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f0407e0);
                }
                context2 = c37337Ho5.getContext();
                if (context2 instanceof ContextWrapper) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                return c37337Ho5;
            case -658531749:
                if (attributeValue.equals("SeekBar")) {
                    c37337Ho5 = new AppCompatSeekBar(c5z2, attributeSet);
                }
                context2 = c37337Ho5.getContext();
                if (context2 instanceof ContextWrapper) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                return c37337Ho5;
            case -339785223:
                if (attributeValue.equals("Spinner")) {
                    int i3 = -1;
                    C37347HoQ c37347HoQ = new C37347HoQ(c5z2, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f040c5d);
                    c37347HoQ.A02 = AbstractC36435HSq.A0Y();
                    AnonymousClass523.A03(c37347HoQ.getContext(), c37347HoQ);
                    int[] iArr3 = AbstractC1072351x.A0L;
                    C1072451y c1072451yA0b2 = AbstractC36437HSs.A0b(c5z2, attributeSet, iArr3, com.facebook.orca.R.attr._name_removed__res_0x7f040c5d, 0);
                    c37347HoQ.A04 = new AnonymousClass524(c37347HoQ);
                    TypedArray typedArray2 = c1072451yA0b2.A02;
                    int resourceId5 = typedArray2.getResourceId(4, 0);
                    if (resourceId5 != 0) {
                        c37347HoQ.A01 = new C5Z2(c5z2, resourceId5);
                    } else {
                        c37347HoQ.A01 = c5z2;
                    }
                    try {
                        TypedArray typedArrayObtainStyledAttributes9 = c5z2.obtainStyledAttributes(attributeSet, C37347HoQ.A08, com.facebook.orca.R.attr._name_removed__res_0x7f040c5d, 0);
                        try {
                            if (typedArrayObtainStyledAttributes9.hasValue(0)) {
                                i3 = typedArrayObtainStyledAttributes9.getInt(0, 0);
                            }
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes9 != null) {
                            }
                        } catch (Throwable th3) {
                            if (typedArrayObtainStyledAttributes9 != null) {
                                typedArrayObtainStyledAttributes9.recycle();
                            }
                            throw th3;
                        }
                        typedArrayObtainStyledAttributes9.recycle();
                    } catch (Exception unused4) {
                    }
                    if (i3 == 0) {
                        DialogInterfaceOnClickListenerC42098JvR dialogInterfaceOnClickListenerC42098JvR = new DialogInterfaceOnClickListenerC42098JvR(c37347HoQ);
                        c37347HoQ.A05 = dialogInterfaceOnClickListenerC42098JvR;
                        dialogInterfaceOnClickListenerC42098JvR.A01 = typedArray2.getString(2);
                    } else if (i3 == 1) {
                        C37389HpR c37389HpR = new C37389HpR(c37347HoQ.A01, attributeSet, c37347HoQ);
                        C1072451y c1072451yA0b3 = AbstractC36437HSs.A0b(c37347HoQ.A01, attributeSet, iArr3, com.facebook.orca.R.attr._name_removed__res_0x7f040c5d, 0);
                        TypedArray typedArray3 = c1072451yA0b3.A02;
                        c37347HoQ.A00 = typedArray3.getLayoutDimension(3, -2);
                        c37389HpR.Cwb(c1072451yA0b3.A01(1));
                        c37389HpR.A02 = typedArray2.getString(2);
                        typedArray3.recycle();
                        c37347HoQ.A05 = c37389HpR;
                        c37347HoQ.A06 = new C37387HpN(c37347HoQ, c37389HpR, c37347HoQ);
                    }
                    CharSequence[] textArray = typedArray2.getTextArray(0);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(c5z2, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(C01932._name_removed__res_0x7f1e0775);
                        c37347HoQ.setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    typedArray2.recycle();
                    c37347HoQ.A07 = true;
                    SpinnerAdapter spinnerAdapter = c37347HoQ.A03;
                    if (spinnerAdapter != null) {
                        c37347HoQ.setAdapter(spinnerAdapter);
                        c37347HoQ.A03 = null;
                    }
                    c37347HoQ.A04.A03(attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f040c5d);
                    c37337Ho5 = c37347HoQ;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    context2 = c37337Ho5.getContext();
                    if (context2 instanceof ContextWrapper) {
                    }
                    if (Build.VERSION.SDK_INT <= 28) {
                    }
                    return c37337Ho5;
                }
                c37337Ho5 = 0;
                c37337Ho5 = 0;
                c37337Ho5 = 0;
                if (context != c5z2) {
                }
                return c37337Ho5;
            case 776382189:
                if (attributeValue.equals(AbstractC22351AkC.A00(117))) {
                    if (this instanceof MaterialComponentsViewInflater) {
                        C37378HpB c37378HpB = new C37378HpB(C5Z1.A00(c5z2, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f040b23, C01942._name_removed__res_0x7f1f05fa), attributeSet);
                        Context context5 = c37378HpB.getContext();
                        typedArrayA00 = C5Z4.A00(context5, attributeSet, C5Z3.A0E, new int[0], com.facebook.orca.R.attr._name_removed__res_0x7f040b23, C01942._name_removed__res_0x7f1f05fa);
                        if (typedArrayA00.hasValue(0)) {
                            c37378HpB.setButtonTintList(AbstractC41822JoF.A00(context5, typedArrayA00, 0));
                        }
                        c37378HpB.A01 = typedArrayA00.getBoolean(1, false);
                        c37337Ho5 = c37378HpB;
                        typedArrayA00.recycle();
                    } else {
                        c37337Ho5 = new C37340HoD(c5z2, attributeSet);
                    }
                }
                context2 = c37337Ho5.getContext();
                if (context2 instanceof ContextWrapper) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                return c37337Ho5;
            case 799298502:
                if (attributeValue.equals(AbstractC22351AkC.A00(419))) {
                    i = R.attr.buttonStyleToggle;
                    ?? c37350HoX = new C37350HoX(c5z2, attributeSet, R.attr.buttonStyleToggle);
                    AnonymousClass524 anonymousClass524A0Y = AbstractC36438HSt.A0Y(c37350HoX);
                    c37350HoX.A00 = anonymousClass524A0Y;
                    anonymousClass524A0Y.A03(attributeSet, R.attr.buttonStyleToggle);
                    HVC hvc2 = new HVC(c37350HoX);
                    c37350HoX.A02 = hvc2;
                    hvc2.A07(attributeSet, R.attr.buttonStyleToggle);
                    c40873JVz = c37350HoX.A01;
                    c37286HmV = c37350HoX;
                    if (c40873JVz == null) {
                        c40873JVz = new C40873JVz(c37350HoX);
                        c37350HoX.A01 = c40873JVz;
                        c37286HmV = c37350HoX;
                    }
                    c40873JVz.A00(attributeSet, i);
                    c37337Ho5 = c37286HmV;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    context2 = c37337Ho5.getContext();
                    if (context2 instanceof ContextWrapper) {
                    }
                    if (Build.VERSION.SDK_INT <= 28) {
                    }
                    return c37337Ho5;
                }
                c37337Ho5 = 0;
                c37337Ho5 = 0;
                c37337Ho5 = 0;
                if (context != c5z2) {
                }
                return c37337Ho5;
            case 1125864064:
                if (attributeValue.equals("ImageView")) {
                    c37337Ho5 = new AppCompatImageView(c5z2, attributeSet);
                }
                context2 = c37337Ho5.getContext();
                if (context2 instanceof ContextWrapper) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                return c37337Ho5;
            case 1413872058:
                if (attributeValue.equals("AutoCompleteTextView")) {
                    if (this instanceof MaterialComponentsViewInflater) {
                        c37337Ho5 = new C37373How(C5Z1.A00(c5z2, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f04008b, 0), attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f04008b);
                        c37337Ho5.A00 = AbstractC36435HSq.A0Y();
                        Context context6 = c37337Ho5.getContext();
                        TypedArray typedArrayA002 = C5Z4.A00(context6, attributeSet, C5Z3.A08, new int[0], com.facebook.orca.R.attr._name_removed__res_0x7f04008b, C01942._name_removed__res_0x7f1f0560);
                        if (typedArrayA002.hasValue(0) && typedArrayA002.getInt(0, 0) == 0) {
                            c37337Ho5.setKeyListener(null);
                        }
                        c37337Ho5.A01 = (AccessibilityManager) context6.getSystemService("accessibility");
                        K24 k24 = new K24(context6, null, com.facebook.orca.R.attr._name_removed__res_0x7f0408c9, 0);
                        c37337Ho5.A02 = k24;
                        k24.A0D = true;
                        PopupWindow popupWindow = k24.A09;
                        popupWindow.setFocusable(true);
                        k24.A06 = c37337Ho5;
                        popupWindow.setInputMethodMode(2);
                        k24.Cw0(c37337Ho5.getAdapter());
                        k24.A07 = new K1H(c37337Ho5, 4);
                        typedArrayA002.recycle();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        c37337Ho5 = new HVD(c5z2, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f04008b);
                    }
                }
                context2 = c37337Ho5.getContext();
                if (context2 instanceof ContextWrapper) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                return c37337Ho5;
            case 1601505219:
                if (attributeValue.equals("CheckBox")) {
                    if (this instanceof MaterialComponentsViewInflater) {
                        C37374Hox c37374Hox = new C37374Hox(C5Z1.A00(c5z2, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f0401e8, C01942._name_removed__res_0x7f1f05f9), attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f0401e8);
                        Context context7 = c37374Hox.getContext();
                        typedArrayA00 = C5Z4.A00(context7, attributeSet, C5Z3.A0D, new int[0], com.facebook.orca.R.attr._name_removed__res_0x7f0401e8, C01942._name_removed__res_0x7f1f05f9);
                        if (typedArrayA00.hasValue(0)) {
                            c37374Hox.setButtonTintList(AbstractC41822JoF.A00(context7, typedArrayA00, 0));
                        }
                        c37374Hox.A01 = typedArrayA00.getBoolean(1, false);
                        c37337Ho5 = c37374Hox;
                        typedArrayA00.recycle();
                    } else {
                        c37337Ho5 = new AppCompatCheckBox(c5z2, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f0401e8);
                    }
                }
                context2 = c37337Ho5.getContext();
                if (context2 instanceof ContextWrapper) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                return c37337Ho5;
            case 1666676343:
                if (attributeValue.equals("EditText")) {
                    c37337Ho5 = new C37292Hme(c5z2, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f040340);
                }
                context2 = c37337Ho5.getContext();
                if (context2 instanceof ContextWrapper) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                return c37337Ho5;
            case 2001146706:
                if (attributeValue.equals("Button")) {
                    c37337Ho5 = this instanceof MaterialComponentsViewInflater ? new MaterialButton(c5z2, attributeSet) : new C37285HmQ(c5z2, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f040147);
                }
                context2 = c37337Ho5.getContext();
                if (context2 instanceof ContextWrapper) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                return c37337Ho5;
        }
    }
}
