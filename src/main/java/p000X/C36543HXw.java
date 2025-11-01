package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.orca.R;
import com.facebook.primitive.textinput.TextInputView;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.HXw */
/* loaded from: classes8.dex */
public final class C36543HXw {
    public static final C36543HXw A00 = new C36543HXw();

    @NeverInline
    public static final J7N A00(C118825ig c118825ig) {
        J7N j7n = new J7N();
        j7n.A02 = c118825ig;
        j7n.A01 = C273318u.A00(115396);
        j7n.A00 = C273318u.A00(147456);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j7n;
    }

    public static final C42138JyJ A01(HTZ htz) {
        String strA0E = htz.A0E();
        if (strA0E == null || strA0E.length() <= 0) {
            return null;
        }
        C42138JyJ c42138JyJ = new C42138JyJ();
        c42138JyJ.A01 = strA0E;
        c42138JyJ.A02 = AnonymousClass001.A0t();
        int length = c42138JyJ.A01.length();
        for (int i = 0; i < length; i++) {
            if (c42138JyJ.A01.charAt(i) != '#') {
                AnonymousClass001.A1J(c42138JyJ.A02, i);
            }
        }
        c42138JyJ.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c42138JyJ;
    }

    @NeverInline
    public static final C42136JyH A02(HTZ htz) {
        if (htz.A0E() == null) {
            return null;
        }
        String strA0E = htz.A0E();
        AbstractC22357AkI.A1P(strA0E);
        C42136JyH c42136JyH = new C42136JyH();
        c42136JyH.A00 = strA0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c42136JyH;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(View view, C118825ig c118825ig, HTZ htz, HTZ htz2) {
        boolean z;
        EditText editText;
        int i;
        TextWatcher textWatcher;
        Object objA06;
        String strA0Z;
        C24750yX.A0G(view, 0);
        JTC jtc = (JTC) HYL.A07(htz, c118825ig);
        Locale locale = AbstractC165617oR.A0A(c118825ig.A00).locale;
        String strA0E = htz.A0E();
        try {
            C24750yX.A0F(locale);
            Currency currency = Currency.getInstance(strA0E);
            C24750yX.A0C(currency);
            NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
            currencyInstance.setCurrency(currency);
            DecimalFormat decimalFormat = (DecimalFormat) currencyInstance;
            DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
            if (decimalFormatSymbols.getGroupingSeparator() == '\u202f') {
                decimalFormatSymbols.setGroupingSeparator(' ');
                z = true;
            } else {
                z = false;
            }
            if (decimalFormatSymbols.getDecimalSeparator() != '\u202f') {
                if (z) {
                }
                decimalFormat.setMaximumFractionDigits(0);
                jtc.A04 = currencyInstance;
                editText = (EditText) view;
                if (editText.getHint() == null) {
                    editText.setHint(currencyInstance.format(0L));
                }
                if (editText.getText() != null) {
                    String strA01 = AbstractC22352AkD.A0y("\\D").A01(AbstractC22356AkH.A0p(editText), "");
                    if (!AbstractC29281Ij.A09(strA01)) {
                        editText.setText(currencyInstance.format(Double.parseDouble(strA01)));
                        int iA0J = AbstractC36437HSs.A0J(editText);
                        jtc.A01 = iA0J;
                        jtc.A00 = iA0J;
                    }
                }
                i = jtc.A01;
                if (i == -1) {
                    editText.setSelection(i, jtc.A00);
                } else if (editText.getText() != null) {
                    AbstractC36438HSt.A1E(editText);
                }
                textWatcher = jtc.A02;
                if (textWatcher != null) {
                    editText.removeTextChangedListener(textWatcher);
                }
                C42139JyK c42139JyK = new C42139JyK();
                c42139JyK.A01 = (JTC) HYL.A07(htz, c118825ig);
                c42139JyK.A02 = "";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                jtc.A03 = editText;
                objA06 = HYL.A06(htz2, c118825ig);
                if (objA06 instanceof C36894Hf4) {
                    if (objA06 != null) {
                        Class<?> cls = objA06.getClass();
                        Map map = C08O.A03;
                        C24750yX.A0G(cls, 1);
                        strA0Z = AbstractC10760Rg.A0Z("Unrecognized controller type: ", AbstractC069208n.A01(cls));
                    } else {
                        strA0Z = "Missing text input controller";
                    }
                    AbstractC36971HgL.A00(c118825ig, "TextInputCurrencyFormatterExtensionBinderUtils", strA0Z, null);
                } else {
                    ((C36894Hf4) objA06).A04(c42139JyK);
                }
                jtc.A02 = c42139JyK;
            }
            decimalFormatSymbols.setDecimalSeparator(' ');
            decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
            decimalFormat.setMaximumFractionDigits(0);
            jtc.A04 = currencyInstance;
            editText = (EditText) view;
            if (editText.getHint() == null) {
            }
            if (editText.getText() != null) {
            }
            i = jtc.A01;
            if (i == -1) {
            }
            textWatcher = jtc.A02;
            if (textWatcher != null) {
            }
            C42139JyK c42139JyK2 = new C42139JyK();
            c42139JyK2.A01 = (JTC) HYL.A07(htz, c118825ig);
            c42139JyK2.A02 = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            jtc.A03 = editText;
            objA06 = HYL.A06(htz2, c118825ig);
            if (objA06 instanceof C36894Hf4) {
            }
            jtc.A02 = c42139JyK2;
        } catch (IllegalArgumentException e) {
            AbstractC36971HgL.A00(c118825ig, "TextInputCurrencyFormatterExtensionBinderUtils", AbstractC10760Rg.A0Z("Invalid currency code: ", strA0E), e);
        }
    }

    public static void A04(View view, C118825ig c118825ig, HTZ htz, HTZ htz2, int i) {
        C42141JyM c42141JyM;
        EditText editText;
        C42138JyJ c42138JyJ;
        Editable editableText;
        switch (i) {
            case 13337:
                C24750yX.A0G(view, 0);
                if (!(view instanceof EditText) || (editText = (EditText) view) == null || (c42138JyJ = (C42138JyJ) HYL.A06(htz2, c118825ig)) == null) {
                    return;
                }
                c42138JyJ.A00 = editText;
                String strA0E = htz2.A0E();
                if (strA0E == null) {
                    throw C18N.A0j();
                }
                if (!C24750yX.areEqual(c42138JyJ.A01, strA0E)) {
                    c42138JyJ.A01 = strA0E;
                    int length = strA0E.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        if (c42138JyJ.A01.charAt(i2) != '#') {
                            AnonymousClass001.A1J(c42138JyJ.A02, i2);
                        }
                    }
                    EditText editText2 = c42138JyJ.A00;
                    if (editText2 != null && (editableText = editText2.getEditableText()) != null) {
                        c42138JyJ.afterTextChanged(editableText);
                    }
                }
                C36894Hf4 c36894Hf4 = (C36894Hf4) HYL.A06(htz, c118825ig);
                if (c36894Hf4 != null) {
                    c36894Hf4.A04(c42138JyJ);
                    return;
                }
                return;
            case 13712:
                view.setOnTouchListener(new ViewOnTouchListenerC42249K0g(((AbstractC36523HXa) c118825ig.A02).A01(), c118825ig, htz2, htz));
                return;
            case 13762:
                C24750yX.A0G(view, 0);
                if (htz.A05 != 13323) {
                    Log.e("invalid_extension_used", "bk.components.AvatarImageExtension should only be used for image components");
                    return;
                }
                float fAp7 = htz2.Ap7(35, 1.0f);
                float fAp72 = htz2.Ap7(38, 0.0f);
                view.setScaleX(fAp7);
                view.setScaleY(fAp7);
                view.setTranslationY(AbstractC36435HSq.A05(view) * fAp72 * fAp7);
                K0J k0j = new K0J(fAp7, fAp72);
                view.addOnLayoutChangeListener(k0j);
                C24750yX.A0F(c118825ig);
                JKC jkc = (JKC) HYL.A06(htz2, c118825ig);
                if (jkc != null) {
                    jkc.A00 = k0j;
                    return;
                }
                return;
            case 15833:
                AbstractC58485TIy.A00(view, c118825ig, htz2, htz);
                return;
            case 16172:
                String strA0E2 = htz2.A0E();
                if (strA0E2 != null) {
                    C42136JyH c42136JyH = new C42136JyH();
                    c42136JyH.A00 = strA0E2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C24750yX.A0F(c118825ig);
                    C24750yX.A0F(htz);
                    C28537DcR c28537DcR = (C28537DcR) HYL.A06(htz, c118825ig);
                    if (c28537DcR == null || (c42141JyM = c28537DcR.A00) == null) {
                        return;
                    }
                    c42141JyM.A00 = c42136JyH;
                    return;
                }
                return;
            case 16807:
                J7N j7n = (J7N) HYL.A06(htz2, c118825ig);
                if (j7n != null) {
                    j7n.A00(htz2.getBoolean(35, false));
                    return;
                }
                return;
            case 16913:
                A05(c118825ig, htz, htz2, view);
                return;
            case 23426:
                C24750yX.A0G(view, 0);
                InterfaceC44543KyP interfaceC44543KyPA0B = htz2.A0B();
                if (interfaceC44543KyPA0B != null) {
                    K08.A00(view, c118825ig, interfaceC44543KyPA0B, htz, 0);
                    return;
                }
                return;
            default:
                throw AbstractC22362AkN.A0v(i);
        }
    }

    public static void A05(C118825ig c118825ig, HTZ htz, HTZ htz2, Object obj) {
        InterfaceC44543KyP interfaceC44543KyPA0A;
        int iHashCode;
        C24750yX.A0G(obj, 0);
        if (htz2.getBoolean(38, true) && (obj instanceof InterfaceC44124KrU) && (interfaceC44543KyPA0A = htz2.A0A()) != null) {
            InterfaceC44124KrU interfaceC44124KrU = (InterfaceC44124KrU) obj;
            String strA0E = htz2.A0E();
            String[] strArr = {"image/*"};
            if (strA0E != null && (iHashCode = strA0E.hashCode()) != 96673) {
                if (iHashCode != 102340) {
                    if (iHashCode == 100313435 && strA0E.equals("image")) {
                        strArr = new String[]{"image/png", "image/jpeg", "image/webp"};
                    }
                } else if (strA0E.equals("gif")) {
                    strArr = new String[]{"image/gif"};
                }
            }
            TextInputView textInputView = (TextInputView) interfaceC44124KrU;
            textInputView.A01 = strArr;
            textInputView.A00 = new JRE(c118825ig, htz, interfaceC44543KyPA0A);
        }
    }

    public static void A06(C118825ig c118825ig, HTZ htz, HTZ htz2, Object obj) {
        if (!(obj instanceof EditText)) {
            throw C18O.A0V("TextInputTextBackgroundExtension attached to non-text-input component with style ID: ", htz.A05);
        }
        HTZ htzA08 = htz2.A08();
        if (htzA08 != null) {
            C42152JyX c42152JyX = (C42152JyX) HYL.A06(htz2, c118825ig);
            if (c42152JyX == null) {
                AbstractC36971HgL.A02("TextInputTextBackgroundExtensionUtils", "Unexpected 'null' BgSpanTextWatcher in TextInputTextBackgroundExtension");
                return;
            }
            C36894Hf4 c36894Hf4 = (C36894Hf4) HYL.A06(htz, c118825ig);
            if (c36894Hf4 != null) {
                EditText editText = (EditText) obj;
                int iA00 = AbstractC36660Hb9.A00(c118825ig, htzA08, 0);
                float fA00 = AbstractC36540HXt.A00(htz2, 0.0f, 38);
                float fA002 = AbstractC36540HXt.A00(htz2, fA00, 41);
                float fA003 = AbstractC36540HXt.A00(htz2, fA00, 40);
                float fA004 = AbstractC36540HXt.A00(htz2, 0.0f, 36);
                c42152JyX.A04 = editText;
                c42152JyX.A03 = iA00;
                c42152JyX.A01 = fA003;
                c42152JyX.A02 = fA002;
                c42152JyX.A00 = fA004;
                c36894Hf4.A04(c42152JyX);
                Editable text = editText.getText();
                if (text != null) {
                    c42152JyX.afterTextChanged(text);
                }
            }
        }
    }

    public static final void A07(C118825ig c118825ig, HTZ htz, List list) {
        View viewA05;
        C24750yX.A0G(list, 2);
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            HTZ htzA01 = AbstractC36967HgH.A01(htz, new C36941Hfr(next == null ? null : next instanceof String ? (String) next : next.toString()), 0);
            if (htzA01 == null || (viewA05 = htzA01.A05(c118825ig)) == null) {
                return;
            } else {
                viewA05.setAccessibilityTraversalAfter(-1);
            }
        }
    }

    @NeverInline
    public static final void A08(C118825ig c118825ig, HTZ htz, List list) {
        C24750yX.A0G(list, 2);
        if (list.isEmpty()) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw AnonymousClass001.A0O();
        }
        new Handler(looperMyLooper).post(new RunnableC36882Her(c118825ig, htz, list));
    }

    public static boolean A09(int i) {
        switch (i) {
            case 13313:
            case 13337:
            case 13538:
            case 13566:
            case 13615:
            case 13656:
            case 13688:
            case 13712:
            case 13762:
            case 13768:
            case 13774:
            case 13914:
            case 13981:
            case 14001:
            case 15833:
            case 16172:
            case 16310:
            case 16332:
            case 16515:
            case 16529:
            case 16807:
            case 16913:
            case 23426:
                return true;
            default:
                return false;
        }
    }

    public Object A0A(C118825ig c118825ig, HTZ htz) {
        int i = htz.A05;
        if (!A09(i)) {
            return null;
        }
        switch (i) {
            case 13313:
                return new JRF();
            case 13337:
                return A01(htz);
            case 13538:
                return AbstractC36789HdJ.A00.getValue();
            case 13566:
                return null;
            case 13615:
                return new JTC();
            case 13656:
                return null;
            case 13688:
                C36701Hbo c36701Hbo = new C36701Hbo();
                c36701Hbo.A00(htz);
                return c36701Hbo;
            case 13712:
                return null;
            case 13762:
                return new JKC();
            case 13768:
                return new C42150JyV();
            case 13774:
                return new C36899Hf9();
            case 13914:
                JKE jke = new JKE();
                jke.A00 = false;
                return jke;
            case 13981:
                return new C36702Hbp();
            case 14001:
                return new C40824JUb();
            case 15833:
                return new C58778TcW();
            case 16172:
                return A02(htz);
            case 16310:
                return new C36839He8(c118825ig, htz);
            case 16332:
                return new C42152JyX();
            case 16515:
                return null;
            case 16529:
                return new JPQ();
            case 16807:
                return A00(c118825ig);
            case 16913:
                return null;
            case 23426:
                return null;
            default:
                throw AbstractC22362AkN.A0v(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:428:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x04c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0B(final C118825ig c118825ig, HTZ htz, final HTZ htz2, Object obj) {
        View.OnKeyListener viewOnKeyListenerC36677HbQ;
        boolean z;
        Integer numValueOf;
        Runnable runnable;
        C36509HWk c36509HWk;
        int i;
        Object objA0E;
        String str;
        String str2;
        boolean z2;
        int i2 = htz.A05;
        if (A09(i2)) {
            final View view = (View) obj;
            switch (i2) {
                case 13313:
                    C24750yX.A0G(view, 0);
                    JRF jrf = (JRF) HYL.A06(htz, c118825ig);
                    if (jrf != null) {
                        jrf.A00 = Integer.valueOf(view.getImportantForAccessibility());
                        jrf.A01 = view.isFocusable();
                        if (htz.getBoolean(35, true)) {
                            z2 = true;
                        } else {
                            view.setImportantForAccessibility(2);
                            z2 = false;
                        }
                        String string = htz.getString(36);
                        String string2 = htz.getString(38);
                        if (string != null || string2 != null || z2) {
                            view.setImportantForAccessibility(1);
                            view.setFocusable(true);
                            if (jrf.A02) {
                                view.requestFocus();
                            }
                        }
                        C0AH.A0B(view, new C36806Hda(htz));
                        C24750yX.A0F(htz2);
                        List listAwH = htz.AwH(45);
                        C24750yX.A0C(listAwH);
                        A08(c118825ig, htz2, listAwH);
                        return;
                    }
                    return;
                case 13538:
                    C0K4 c0k4 = AbstractC36789HdJ.A00;
                    C24750yX.A0G(view, 0);
                    C36779Hd9 c36779Hd9 = (C36779Hd9) HYL.A06(htz, c118825ig);
                    if (c36779Hd9 == null) {
                        throw AnonymousClass001.A0P("Null controller for MSGVisibilityExtension");
                    }
                    AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) c118825ig.A02;
                    boolean z3 = !abstractC36523HXa.A09;
                    int i3 = htz2.A04;
                    C1071251k c1071251k = abstractC36523HXa.A08;
                    LinkedHashMap linkedHashMap = c1071251k.A04;
                    synchronized (linkedHashMap) {
                        numValueOf = Integer.valueOf(i3);
                        runnable = (Runnable) linkedHashMap.get(numValueOf);
                        linkedHashMap.remove(numValueOf);
                    }
                    if (runnable != null) {
                        runnable.run();
                    }
                    SparseArray sparseArray = c36779Hd9.A01;
                    Set hashSet = (Set) sparseArray.get(i3);
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        sparseArray.append(i3, hashSet);
                        if (z3) {
                            ViewOnAttachStateChangeListenerC39386Io7 viewOnAttachStateChangeListenerC39386Io7 = new ViewOnAttachStateChangeListenerC39386Io7(view);
                            c36779Hd9.A00.append(i3, viewOnAttachStateChangeListenerC39386Io7);
                            c1071251k.A05(view, viewOnAttachStateChangeListenerC39386Io7);
                        }
                        C191108z8 c191108z8A00 = AnonymousClass998.A00(view);
                        HXA hxa = c1071251k.A01;
                        if (hxa != null) {
                            HX9 hx9 = hxa.A01;
                            synchronized (hx9) {
                                C24750yX.A0G(c191108z8A00, 0);
                                c36509HWk = (C36509HWk) hx9.A02.get(c191108z8A00);
                                if (c36509HWk == null) {
                                    c36509HWk = C36509HWk.A07;
                                    C24750yX.A0D(c36509HWk);
                                }
                            }
                            if (c36509HWk.equals(C36509HWk.A07)) {
                                c1071251k.A04(view, C36779Hd9.A00(c36779Hd9, c118825ig, i3));
                            } else {
                                KYC kyc = new KYC(view, c36779Hd9, c118825ig, c1071251k, i3);
                                synchronized (linkedHashMap) {
                                    linkedHashMap.put(numValueOf, kyc);
                                }
                            }
                        }
                    }
                    hashSet.add(htz);
                    return;
                case 13566:
                    i = R.id._name_removed__res_0x7f0b167f;
                    objA0E = htz.A0E();
                    view.setTag(i, objA0E);
                    return;
                case 13615:
                    A03(view, c118825ig, htz, htz2);
                    return;
                case 13656:
                    C24750yX.A0G(view, 0);
                    SparseArray sparseArray2 = c118825ig.A01;
                    RunnableC36770Hd0 runnableC36770Hd0 = new RunnableC36770Hd0(new KYD(view, c118825ig, htz2, htz, (Runnable) sparseArray2.get(R.id._name_removed__res_0x7f0b026d)));
                    HYI hyi = (HYI) sparseArray2.get(R.id._name_removed__res_0x7f0b024b);
                    if (hyi != null && C2IO.A03() && !hyi.A00 && !hyi.A01) {
                        ArrayList arrayList = hyi.A04;
                        arrayList.isEmpty();
                        arrayList.add(runnableC36770Hd0);
                    }
                    view.setTag(R.id._name_removed__res_0x7f0b12e1, runnableC36770Hd0);
                    return;
                case 13688:
                    C24750yX.A0G(view, 0);
                    C36701Hbo c36701Hbo = (C36701Hbo) HYL.A06(htz, c118825ig);
                    if (c36701Hbo == null) {
                        str = "ViewTransformsExtensionBinderUtils";
                        str2 = "Null controller while binding ViewTransformsExtension";
                        AbstractC36971HgL.A02(str, str2);
                        return;
                    }
                    if (HYL.A0A(c118825ig)) {
                        c36701Hbo.A00(htz);
                    }
                    c36701Hbo.A0B = view;
                    view.setAlpha(c36701Hbo.A00);
                    view.setRotation(c36701Hbo.A04);
                    view.setRotationX(c36701Hbo.A05);
                    view.setRotationY(c36701Hbo.A06);
                    Context context = c118825ig.A00;
                    C24750yX.A0C(context);
                    float f = c36701Hbo.A01;
                    if (f == 0.0f) {
                        f = 2.1474836E9f;
                    }
                    float f2 = context.getResources().getDisplayMetrics().density;
                    view.setCameraDistance(f2 * f2 * (-f) * AbstractC36741HcT.A00);
                    view.setScaleX(c36701Hbo.A07);
                    view.setScaleY(c36701Hbo.A08);
                    c36701Hbo.A0D = true;
                    ViewTreeObserverOnPreDrawListenerC36678HbR viewTreeObserverOnPreDrawListenerC36678HbR = new ViewTreeObserverOnPreDrawListenerC36678HbR(view, c36701Hbo);
                    View view2 = viewTreeObserverOnPreDrawListenerC36678HbR.A01;
                    view2.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC36678HbR);
                    view2.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC36678HbR);
                    viewTreeObserverOnPreDrawListenerC36678HbR.A00 = view2.getViewTreeObserver();
                    c36701Hbo.A0C = viewTreeObserverOnPreDrawListenerC36678HbR;
                    return;
                case 13768:
                    if (!(view instanceof EditText)) {
                        throw C18O.A0V("Text Input Formatter extension attached to non-text-input component with style ID: ", htz2.A05);
                    }
                    C36894Hf4 c36894Hf4 = (C36894Hf4) HYL.A06(htz2, c118825ig);
                    InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
                    if (interfaceC44543KyPA0A != null) {
                        C42150JyV c42150JyV = (C42150JyV) HYL.A06(htz, c118825ig);
                        if (c42150JyV == null) {
                            str = "BKBloksComponentsBKSTextInputFormatterBinderUtil";
                            str2 = "Unexpected null ExpressionMask in TextInputFormatterExtension";
                            AbstractC36971HgL.A02(str, str2);
                            return;
                        }
                        c42150JyV.A01 = htz2;
                        c42150JyV.A00 = (EditText) view;
                        c42150JyV.A03 = interfaceC44543KyPA0A;
                        c42150JyV.A02 = c118825ig;
                        if (c36894Hf4 != null) {
                            c36894Hf4.A05(c42150JyV);
                            c36894Hf4.A04(c42150JyV);
                            return;
                        }
                        return;
                    }
                    return;
                case 13774:
                    C36899Hf9 c36899Hf9 = (C36899Hf9) HYL.A06(htz, c118825ig);
                    if (c36899Hf9 != null && c36899Hf9.A00 == null) {
                        Context context2 = c118825ig.A00;
                        Activity activityA00 = LBN.A00(context2);
                        ViewTreeObserverOnGlobalLayoutListenerC36897Hf7 viewTreeObserverOnGlobalLayoutListenerC36897Hf7 = new ViewTreeObserverOnGlobalLayoutListenerC36897Hf7(activityA00 != null ? activityA00.findViewById(android.R.id.content) : view.getRootView(), c36899Hf9.A01);
                        viewTreeObserverOnGlobalLayoutListenerC36897Hf7.A03.add(new C36898Hf8(context2, c118825ig, htz, htz2));
                        c36899Hf9.A00 = viewTreeObserverOnGlobalLayoutListenerC36897Hf7;
                    }
                    final InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(53);
                    final InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(54);
                    if (interfaceC44543KyPAnO == null && interfaceC44543KyPAnO2 == null) {
                        return;
                    }
                    viewOnKeyListenerC36677HbQ = new View.OnKeyListener() { // from class: X.K0G
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view3, int i4, KeyEvent keyEvent) {
                            boolean zA1U;
                            InterfaceC44543KyP interfaceC44543KyP = interfaceC44543KyPAnO;
                            HTZ htz3 = htz2;
                            C118825ig c118825ig2 = c118825ig;
                            InterfaceC44543KyP interfaceC44543KyP2 = interfaceC44543KyPAnO2;
                            if (keyEvent == null || keyEvent.getAction() != 0 || interfaceC44543KyP == null) {
                                zA1U = false;
                                if (keyEvent != null) {
                                }
                                return zA1U;
                            }
                            C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz3);
                            c36443HSzA0k.A04(Integer.valueOf(i4), 1);
                            zA1U = AnonymousClass001.A1U(AbstractC36766Hcw.A01(htz3, c118825ig2, C36443HSz.A00(c36443HSzA0k), interfaceC44543KyP));
                            if (keyEvent.getAction() == 1 && interfaceC44543KyP2 != null) {
                                C36443HSz c36443HSzA0k2 = AbstractC22355AkG.A0k(htz3);
                                c36443HSzA0k2.A04(Integer.valueOf(i4), 1);
                                return AnonymousClass001.A1U(AbstractC36766Hcw.A01(htz3, c118825ig2, C36443HSz.A00(c36443HSzA0k2), interfaceC44543KyP2));
                            }
                            return zA1U;
                        }
                    };
                    view.setOnKeyListener(viewOnKeyListenerC36677HbQ);
                    return;
                case 13914:
                    JKE jke = (JKE) HYL.A07(htz, c118825ig);
                    if (!jke.A00) {
                        jke.A00 = true;
                        InterfaceC44543KyP interfaceC44543KyPAnO3 = htz.AnO(41);
                        if (interfaceC44543KyPAnO3 != null) {
                            C36443HSz c36443HSz = new C36443HSz();
                            c36443HSz.A04(htz2, 0);
                            c36443HSz.A04(c118825ig, 1);
                            AbstractC36766Hcw.A01(htz, c118825ig, new C44871L9k(c36443HSz.A00), interfaceC44543KyPAnO3);
                        }
                    }
                    InterfaceC44543KyP interfaceC44543KyPAnO4 = htz.AnO(42);
                    if (interfaceC44543KyPAnO4 != null) {
                        C36443HSz c36443HSz2 = new C36443HSz();
                        c36443HSz2.A04(htz2, 0);
                        c36443HSz2.A04(c118825ig, 1);
                        AbstractC36766Hcw.A01(htz, c118825ig, new C44871L9k(c36443HSz2.A00), interfaceC44543KyPAnO4);
                        return;
                    }
                    return;
                case 13981:
                    view.setOnTouchListener(new ViewOnTouchListenerC36676HbP(htz, htz2, c118825ig));
                    viewOnKeyListenerC36677HbQ = new ViewOnKeyListenerC36677HbQ((InterfaceC44207Ksp) HYL.A07(htz, c118825ig));
                    view.setOnKeyListener(viewOnKeyListenerC36677HbQ);
                    return;
                case 14001:
                    C40824JUb c40824JUb = (C40824JUb) HYL.A06(htz, c118825ig);
                    if (c40824JUb != null) {
                        c40824JUb.A04 = (String) view.getContentDescription();
                        c40824JUb.A01 = Integer.valueOf(view.getImportantForAccessibility());
                        c40824JUb.A02 = Integer.valueOf(view.getAccessibilityLiveRegion());
                        c40824JUb.A09 = view.isSelected();
                        c40824JUb.A05 = view.isEnabled();
                        c40824JUb.A06 = C0AH.A0K(view);
                        c40824JUb.A08 = C0AH.A0L(view);
                        c40824JUb.A07 = view.isKeyboardNavigationCluster();
                        final C36805HdZ c36805HdZ = new C36805HdZ(htz, htz2, c118825ig);
                        C0AH.A0B(view, c36805HdZ);
                        String strA11 = AbstractC22357AkI.A11(htz, c40824JUb.A04, 35);
                        Number numberA0m = C18N.A0m(htz.getString(42), AbstractC51324Oqc.A00);
                        Number numberA0m2 = C18N.A0m(htz.getString(44), AbstractC51324Oqc.A01);
                        boolean z4 = htz.getBoolean(49, c40824JUb.A09);
                        boolean z5 = htz.getBoolean(38, c40824JUb.A05);
                        boolean z6 = htz.getBoolean(41, c40824JUb.A06);
                        boolean z7 = htz.getBoolean(48, c40824JUb.A08);
                        boolean z8 = htz.getBoolean(69, c40824JUb.A07);
                        Object objA01 = HTZ.A01(htz, 43);
                        List<HTZ> listAwH2 = htz.AwH(55);
                        if (listAwH2 != null && !listAwH2.isEmpty()) {
                            for (HTZ htz3 : listAwH2) {
                                String string3 = htz3.getString(35);
                                InterfaceC44543KyP interfaceC44543KyPA0C = htz3.A0C();
                                if (string3 != null) {
                                    Map map = C36805HdZ.A05;
                                    if (map.containsKey(string3)) {
                                        int iA01 = AnonymousClass001.A01(map.get(string3));
                                        Object obj2 = map.get("click");
                                        C0OO.A00(obj2);
                                        int iA012 = AnonymousClass001.A01(obj2);
                                        Object obj3 = map.get("long_click");
                                        C0OO.A00(obj3);
                                        final int iA013 = AnonymousClass001.A01(obj3);
                                        if (iA01 != iA012 && iA01 == iA013 && interfaceC44543KyPA0C != null) {
                                            c40824JUb.A0B = true;
                                            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: X.K0N
                                                @Override // android.view.View.OnLongClickListener
                                                public final boolean onLongClick(View view3) {
                                                    return c36805HdZ.A0W(view, iA013, null);
                                                }
                                            });
                                        }
                                    }
                                }
                            }
                        }
                        InterfaceC44543KyP interfaceC44543KyPAnO5 = htz.AnO(70);
                        if (interfaceC44543KyPAnO5 != null) {
                            c40824JUb.A0A = true;
                            view.setOnFocusChangeListener(new K0D(0, htz2, c118825ig, interfaceC44543KyPAnO5));
                        }
                        String str3 = c40824JUb.A03;
                        view.setContentDescription(strA11);
                        c40824JUb.A03 = strA11;
                        if ((numberA0m2 == null || numberA0m2.intValue() == 0) && !TextUtils.isEmpty(strA11) && !TextUtils.isEmpty(str3) && !strA11.equals(str3) && view.isAccessibilityFocused()) {
                            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                            accessibilityEventObtain.setEventType(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                            accessibilityEventObtain.setContentChangeTypes(4);
                            accessibilityEventObtain.setContentDescription(strA11);
                            view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                        }
                        if (numberA0m == null) {
                            numberA0m = c40824JUb.A01;
                        }
                        view.setImportantForAccessibility(numberA0m.intValue());
                        if (numberA0m2 == null) {
                            numberA0m2 = c40824JUb.A02;
                        }
                        view.setAccessibilityLiveRegion(numberA0m2.intValue());
                        Boolean boolA00 = HXV.A00(HTZ.A01(htz, 40));
                        if (boolA00 != null) {
                            c40824JUb.A00 = Integer.valueOf(view.getFocusable());
                            view.setFocusable(boolA00.booleanValue());
                        }
                        if (objA01 != null) {
                            Looper looperMyLooper = Looper.myLooper();
                            if (looperMyLooper == null) {
                                throw AnonymousClass001.A0O();
                            }
                            new Handler(looperMyLooper).post(new RunnableC43044KVs(view, c118825ig, objA01));
                        }
                        view.setSelected(z4);
                        view.setEnabled(z5);
                        C0AH.A0I(view, z6);
                        C0AH.A0J(view, z7);
                        view.setKeyboardNavigationCluster(z8);
                        A08(c118825ig, htz2, htz.AwH(56));
                        if (htz.getBoolean(68, false) && c40824JUb.A0C && !view.isFocused() && view.isFocusable()) {
                            view.requestFocus();
                            return;
                        }
                        return;
                    }
                    return;
                case 16310:
                    C36839He8 c36839He8 = (C36839He8) HYL.A07(htz, c118825ig);
                    AbstractC36843HeD.A00.removeCallbacks(c36839He8.A02);
                    Object objA012 = HTZ.A01(htz, 41);
                    boolean z9 = htz.getBoolean(42, true);
                    if (!c36839He8.A01) {
                        z = z9;
                    }
                    WeakReference weakReference = c36839He8.A00;
                    Object obj4 = weakReference != null ? weakReference.get() : null;
                    if (z && !AbstractC36679HbS.A00(objA012, obj4)) {
                        c36839He8.A00();
                        InterfaceC44543KyP interfaceC44543KyPAnO6 = htz.AnO(35);
                        if (interfaceC44543KyPAnO6 != null) {
                            C36443HSz c36443HSz3 = new C36443HSz();
                            c36443HSz3.A04(c118825ig, 0);
                            WeakReference weakReference2 = c36839He8.A00;
                            c36443HSz3.A04(weakReference2 != null ? weakReference2.get() : null, 1);
                            c36443HSz3.A04(objA012, 2);
                            AbstractC36766Hcw.A01(htz, c118825ig, new C44871L9k(c36443HSz3.A00), interfaceC44543KyPAnO6);
                        }
                    }
                    c36839He8.A00 = new WeakReference(objA012);
                    c36839He8.A01 = true;
                    return;
                case 16332:
                    A06(c118825ig, htz2, htz, view);
                    return;
                case 16515:
                    C24750yX.A0G(view, 0);
                    int i4 = htz.getInt(35, Integer.MIN_VALUE);
                    if (i4 == Integer.MIN_VALUE) {
                        str = "BloksViewTagExtension";
                        str2 = "ViewTagExtension is used, but no actual tag value is provided or FALLBACK_INT_TAG is found. This redundantly forces parent component for have a View";
                        AbstractC36971HgL.A02(str, str2);
                        return;
                    } else {
                        i = R.id._name_removed__res_0x7f0b0254;
                        objA0E = Integer.valueOf(i4);
                        view.setTag(i, objA0E);
                        return;
                    }
                case 16529:
                    SparseArray sparseArray3 = c118825ig.A01;
                    Runnable runnable2 = (Runnable) sparseArray3.get(R.id._name_removed__res_0x7f0b026d);
                    JPQ jpq = (JPQ) HYL.A07(htz, c118825ig);
                    RunnableC36770Hd0 runnableC36770Hd02 = new RunnableC36770Hd0(new RunnableC36769Hcz(jpq, c118825ig, htz, htz2, runnable2));
                    HYI hyi2 = (HYI) sparseArray3.get(R.id._name_removed__res_0x7f0b024b);
                    if (hyi2 != null && C2IO.A03() && !hyi2.A00 && !hyi2.A01) {
                        ArrayList arrayList2 = hyi2.A04;
                        arrayList2.isEmpty();
                        arrayList2.add(runnableC36770Hd02);
                    }
                    jpq.A00 = runnableC36770Hd02;
                    return;
                default:
                    A04(view, c118825ig, htz2, htz, i2);
                    return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0C(C118825ig c118825ig, HTZ htz, HTZ htz2, Object obj) {
        String strA0Z;
        RunnableC36770Hd0 runnableC36770Hd0;
        C42141JyM c42141JyM;
        RunnableC36770Hd0 runnableC36770Hd02;
        Handler handler;
        Runnable runnable;
        int i;
        int i2 = htz.A05;
        if (A09(i2)) {
            View view = (View) obj;
            switch (i2) {
                case 13313:
                    C24750yX.A0G(view, 0);
                    JRF jrf = (JRF) HYL.A06(htz, c118825ig);
                    if (jrf != null) {
                        jrf.A02 = view.isFocused();
                        C0AH.A0B(view, null);
                        Integer num = jrf.A00;
                        C24750yX.A0F(num);
                        view.setImportantForAccessibility(num.intValue());
                        view.setFocusable(jrf.A01);
                        C24750yX.A0F(htz2);
                        List listAwH = htz.AwH(45);
                        C24750yX.A0C(listAwH);
                        A07(c118825ig, htz2, listAwH);
                        return;
                    }
                    return;
                case 13337:
                    C42138JyJ c42138JyJ = (C42138JyJ) HYL.A06(htz, c118825ig);
                    if (c42138JyJ != null) {
                        c42138JyJ.A00 = null;
                        C36894Hf4 c36894Hf4 = (C36894Hf4) HYL.A06(htz2, c118825ig);
                        if (c36894Hf4 != null) {
                            c36894Hf4.A05(c42138JyJ);
                            return;
                        }
                        return;
                    }
                    return;
                case 13538:
                    C0K4 c0k4 = AbstractC36789HdJ.A00;
                    C24750yX.A0G(view, 0);
                    C36779Hd9 c36779Hd9 = (C36779Hd9) HYL.A06(htz, c118825ig);
                    if (c36779Hd9 == null) {
                        throw AnonymousClass001.A0P("Null controller for MSGVisibilityExtension");
                    }
                    int i3 = htz2.A04;
                    SparseArray sparseArray = c36779Hd9.A01;
                    Set set = (Set) sparseArray.get(i3);
                    if (set != null) {
                        SparseArray sparseArray2 = c36779Hd9.A00;
                        ViewOnAttachStateChangeListenerC39386Io7 viewOnAttachStateChangeListenerC39386Io7 = (ViewOnAttachStateChangeListenerC39386Io7) sparseArray2.get(i3);
                        if (viewOnAttachStateChangeListenerC39386Io7 != null) {
                            viewOnAttachStateChangeListenerC39386Io7.A00.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC39386Io7);
                            sparseArray2.remove(i3);
                        }
                        if (set.size() != 1) {
                            set.remove(htz);
                            return;
                        }
                        C1071251k c1071251k = ((AbstractC36523HXa) c118825ig.A02).A08;
                        HXA hxa = c1071251k.A01;
                        if (hxa == null || !hxa.A02.A01) {
                            c1071251k.A04(view, C36509HWk.A07);
                            set.remove(htz);
                            sparseArray.remove(i3);
                            return;
                        } else {
                            RunnableC36842HeC runnableC36842HeC = new RunnableC36842HeC(view, c36779Hd9, htz, c1071251k, set, i3);
                            LinkedHashMap linkedHashMap = c1071251k.A04;
                            synchronized (linkedHashMap) {
                                linkedHashMap.put(Integer.valueOf(i3), runnableC36842HeC);
                            }
                            return;
                        }
                    }
                    return;
                case 13566:
                    i = R.id._name_removed__res_0x7f0b167f;
                    view.setTag(i, null);
                    return;
                case 13615:
                    JTC jtc = (JTC) HYL.A06(htz, c118825ig);
                    if (jtc == null) {
                        throw AnonymousClass001.A0T("TextInputCurrencyFormatterExtensionBinder defines a controller but none was found");
                    }
                    TextWatcher textWatcher = jtc.A02;
                    if (textWatcher != null) {
                        Object objA06 = HYL.A06(htz2, c118825ig);
                        if (objA06 instanceof C36894Hf4) {
                            ((C36894Hf4) objA06).A05(textWatcher);
                        } else {
                            if (objA06 != null) {
                                Class<?> cls = objA06.getClass();
                                Map map = C08O.A03;
                                C24750yX.A0G(cls, 1);
                                strA0Z = AbstractC10760Rg.A0Z("Unrecognized controller type: ", AbstractC069208n.A01(cls));
                            } else {
                                strA0Z = "Missing text input controller";
                            }
                            AbstractC36971HgL.A00(c118825ig, "TextInputCurrencyFormatterExtensionBinderUtils", strA0Z, null);
                        }
                    }
                    jtc.A03 = null;
                    jtc.A04 = null;
                    return;
                case 13656:
                    C24750yX.A0G(view, 0);
                    Runnable runnable2 = (Runnable) view.getTag(R.id._name_removed__res_0x7f0b12e1);
                    if (!(runnable2 instanceof RunnableC36770Hd0) || (runnableC36770Hd0 = (RunnableC36770Hd0) runnable2) == null) {
                        return;
                    }
                    runnableC36770Hd0.A00 = true;
                    return;
                case 13688:
                    C24750yX.A0G(view, 0);
                    C36701Hbo c36701Hbo = (C36701Hbo) HYL.A06(htz, c118825ig);
                    if (c36701Hbo == null) {
                        AbstractC36971HgL.A02("ViewTransformsExtensionBinderUtils", "Null controller while binding ViewTransformsExtension");
                        return;
                    }
                    c36701Hbo.A0D = false;
                    ViewTreeObserverOnPreDrawListenerC36678HbR viewTreeObserverOnPreDrawListenerC36678HbR = c36701Hbo.A0C;
                    if (viewTreeObserverOnPreDrawListenerC36678HbR != null) {
                        View view2 = viewTreeObserverOnPreDrawListenerC36678HbR.A01;
                        view2.removeOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC36678HbR);
                        ViewTreeObserver viewTreeObserver = viewTreeObserverOnPreDrawListenerC36678HbR.A00;
                        if (viewTreeObserver != null || (viewTreeObserver = view2.getViewTreeObserver()) != null) {
                            viewTreeObserver.removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC36678HbR);
                        }
                        viewTreeObserverOnPreDrawListenerC36678HbR.A00 = null;
                    }
                    c36701Hbo.A0C = null;
                    c36701Hbo.A0B = null;
                    view.setAlpha(1.0f);
                    view.setRotation(0.0f);
                    view.setRotationX(0.0f);
                    view.setRotationY(0.0f);
                    Context context = c118825ig.A00;
                    C24750yX.A0C(context);
                    float f = context.getResources().getDisplayMetrics().density;
                    view.setCameraDistance(f * f * (-1280.0f) * AbstractC36741HcT.A00);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    if (c36701Hbo.A0E) {
                        view.resetPivot();
                        return;
                    }
                    return;
                case 13712:
                    view.setOnTouchListener(null);
                    return;
                case 13762:
                    C24750yX.A0G(view, 0);
                    JKC jkc = (JKC) HYL.A06(htz, c118825ig);
                    if (jkc != null) {
                        view.removeOnLayoutChangeListener(jkc.A00);
                        view.setScaleX(1.0f);
                        view.setScaleY(1.0f);
                        view.setTranslationY(0.0f);
                        return;
                    }
                    return;
                case 13768:
                    C42150JyV c42150JyV = (C42150JyV) HYL.A06(htz, c118825ig);
                    if (c42150JyV != null) {
                        C36894Hf4 c36894Hf42 = (C36894Hf4) HYL.A06(htz2, c118825ig);
                        if (c36894Hf42 != null) {
                            c36894Hf42.A05(c42150JyV);
                        }
                        c42150JyV.A01 = null;
                        c42150JyV.A00 = null;
                        c42150JyV.A03 = null;
                        c42150JyV.A02 = null;
                        return;
                    }
                    return;
                case 13774:
                    C36899Hf9 c36899Hf9 = (C36899Hf9) HYL.A06(htz, c118825ig);
                    if (c36899Hf9 != null) {
                        ViewTreeObserverOnGlobalLayoutListenerC36897Hf7 viewTreeObserverOnGlobalLayoutListenerC36897Hf7 = c36899Hf9.A00;
                        if (viewTreeObserverOnGlobalLayoutListenerC36897Hf7 == null) {
                            c36899Hf9.A01 = false;
                            return;
                        }
                        c36899Hf9.A01 = viewTreeObserverOnGlobalLayoutListenerC36897Hf7.A00;
                        viewTreeObserverOnGlobalLayoutListenerC36897Hf7.A03.clear();
                        ViewTreeObserver viewTreeObserver2 = viewTreeObserverOnGlobalLayoutListenerC36897Hf7.A02.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            viewTreeObserver2.removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC36897Hf7);
                        }
                        c36899Hf9.A00 = null;
                    }
                    view.setOnKeyListener(null);
                    return;
                case 13914:
                    InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(43);
                    if (interfaceC44543KyPAnO != null) {
                        AbstractC36766Hcw.A03(htz, c118825ig, AbstractC22355AkG.A0k(htz2), interfaceC44543KyPAnO);
                        return;
                    }
                    return;
                case 13981:
                    view.setOnTouchListener(null);
                    view.setOnKeyListener(null);
                    return;
                case 14001:
                    C40824JUb c40824JUb = (C40824JUb) HYL.A06(htz, c118825ig);
                    if (c40824JUb != null) {
                        c40824JUb.A0C = view.isFocused();
                        C0AH.A0B(view, null);
                        view.setContentDescription(c40824JUb.A04);
                        view.setImportantForAccessibility(c40824JUb.A01.intValue());
                        view.setAccessibilityLiveRegion(c40824JUb.A02.intValue());
                        Integer num2 = c40824JUb.A00;
                        if (num2 != null) {
                            view.setFocusable(num2.intValue());
                        }
                        view.setSelected(c40824JUb.A09);
                        view.setEnabled(c40824JUb.A05);
                        C0AH.A0I(view, c40824JUb.A06);
                        C0AH.A0J(view, c40824JUb.A08);
                        view.setKeyboardNavigationCluster(c40824JUb.A07);
                        if (c40824JUb.A0B) {
                            view.setOnLongClickListener(null);
                        }
                        if (c40824JUb.A0A) {
                            view.setOnFocusChangeListener(null);
                        }
                        A07(c118825ig, htz2, htz.AwH(56));
                        view.setLabelFor(-1);
                        return;
                    }
                    return;
                case 15833:
                    view.setOnTouchListener(null);
                    view.setOnKeyListener(null);
                    C58778TcW c58778TcW = (C58778TcW) HYL.A07(htz, c118825ig);
                    S3P s3p = c58778TcW.A01;
                    if (s3p != null) {
                        s3p.A01 = null;
                    }
                    handler = AbstractC58485TIy.A00;
                    runnable = c58778TcW.A03;
                    handler.post(runnable);
                    return;
                case 16172:
                    if (htz.A0E() != null) {
                        C24750yX.A0F(c118825ig);
                        C24750yX.A0F(htz2);
                        C28537DcR c28537DcR = (C28537DcR) HYL.A06(htz2, c118825ig);
                        if (c28537DcR == null || (c42141JyM = c28537DcR.A00) == null) {
                            return;
                        }
                        c42141JyM.A00 = null;
                        return;
                    }
                    return;
                case 16310:
                    C36839He8 c36839He8 = (C36839He8) HYL.A07(htz, c118825ig);
                    handler = AbstractC36843HeD.A00;
                    runnable = c36839He8.A02;
                    handler.post(runnable);
                    return;
                case 16332:
                    C42152JyX c42152JyX = (C42152JyX) HYL.A06(htz, c118825ig);
                    if (c42152JyX != null) {
                        C24750yX.A0F(htz2);
                        C36894Hf4 c36894Hf43 = (C36894Hf4) HYL.A06(htz2, c118825ig);
                        if (c36894Hf43 != null) {
                            c36894Hf43.A05(c42152JyX);
                        }
                        c42152JyX.A04 = null;
                        return;
                    }
                    return;
                case 16515:
                    C24750yX.A0G(view, 0);
                    i = R.id._name_removed__res_0x7f0b0254;
                    view.setTag(i, null);
                    return;
                case 16529:
                    Runnable runnable3 = ((JPQ) HYL.A07(htz, c118825ig)).A00;
                    if (!(runnable3 instanceof RunnableC36770Hd0) || (runnableC36770Hd02 = (RunnableC36770Hd0) runnable3) == null) {
                        return;
                    }
                    runnableC36770Hd02.A00 = true;
                    return;
                case 16807:
                    return;
                case 16913:
                    C24750yX.A0G(view, 0);
                    if (htz.getBoolean(38, true) && (view instanceof InterfaceC44124KrU)) {
                        TextInputView textInputView = (TextInputView) ((InterfaceC44124KrU) view);
                        textInputView.A01 = null;
                        textInputView.A00 = null;
                        return;
                    }
                    return;
                case 23426:
                    C24750yX.A0G(view, 0);
                    view.setOnClickListener(null);
                    return;
                default:
                    throw AbstractC22362AkN.A0v(i2);
            }
        }
    }
}
