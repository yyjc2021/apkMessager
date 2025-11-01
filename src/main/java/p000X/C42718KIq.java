package p000X;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextWatcher;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.facebook.orca.R;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: X.KIq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42718KIq implements InterfaceC44366KvU {
    public final /* synthetic */ C39325Imz A00;

    public C42718KIq(C39325Imz c39325Imz) {
        this.A00 = c39325Imz;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c8  */
    @Override // p000X.InterfaceC44366KvU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C2N(TextInputLayout textInputLayout) {
        Drawable drawable;
        EditText editText;
        Drawable rippleDrawable;
        EditText editText2 = textInputLayout.A0V;
        if (!(editText2 instanceof AutoCompleteTextView)) {
            throw AnonymousClass001.A0T("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText2;
        C39325Imz c39325Imz = this.A00;
        TextInputLayout textInputLayout2 = ((JSG) c39325Imz).A02;
        int i = textInputLayout2.A01;
        if (i != 2) {
            if (i == 1) {
                drawable = c39325Imz.A03;
            }
            if (autoCompleteTextView.getKeyListener() == null) {
                int i2 = textInputLayout2.A01;
                if (i2 != 1 && i2 != 2) {
                    throw new IllegalStateException();
                }
                C125895wF c125895wF = textInputLayout2.A0Y;
                int iA01 = AbstractC41120JcV.A01(autoCompleteTextView, R.attr._name_removed__res_0x7f04023e);
                int[][] iArr = {AbstractC36435HSq.A1a(android.R.attr.state_pressed), new int[0]};
                if (i2 == 2) {
                    int iA012 = AbstractC41120JcV.A01(autoCompleteTextView, R.attr._name_removed__res_0x7f04024f);
                    C125895wF c125895wF2 = new C125895wF(c125895wF.A00.A0K);
                    int iA00 = AbstractC135836Yl.A00(0.1f, iA01, iA012);
                    c125895wF2.A0A(AbstractC36438HSt.A0O(iArr, iA00, 0));
                    c125895wF2.setTint(iA012);
                    ColorStateList colorStateListA0O = AbstractC36438HSt.A0O(iArr, iA00, iA012);
                    C125895wF c125895wF3 = new C125895wF(c125895wF.A00.A0K);
                    c125895wF3.setTint(-1);
                    rippleDrawable = AbstractC22358AkJ.A0F(new RippleDrawable(colorStateListA0O, c125895wF2, c125895wF3), c125895wF);
                } else {
                    int i3 = textInputLayout2.A00;
                    rippleDrawable = new RippleDrawable(AbstractC36438HSt.A0O(iArr, AbstractC135836Yl.A00(0.1f, iA01, i3), i3), c125895wF, c125895wF);
                }
                autoCompleteTextView.setBackground(rippleDrawable);
            }
            autoCompleteTextView.setOnTouchListener(new ViewOnTouchListenerC42246K0d(c39325Imz, autoCompleteTextView, 2));
            autoCompleteTextView.setOnFocusChangeListener(c39325Imz.A05);
            autoCompleteTextView.setOnDismissListener(new K1N(c39325Imz));
            autoCompleteTextView.setThreshold(0);
            TextWatcher textWatcher = c39325Imz.A04;
            autoCompleteTextView.removeTextChangedListener(textWatcher);
            autoCompleteTextView.addTextChangedListener(textWatcher);
            textInputLayout.A0c(true);
            textInputLayout.A1C.setImageDrawable(null);
            TextInputLayout.A0J(textInputLayout, false);
            if (autoCompleteTextView.getKeyListener() == null) {
                ((JSG) c39325Imz).A01.setImportantForAccessibility(2);
            }
            C37399Hpr c37399Hpr = c39325Imz.A08;
            editText = textInputLayout.A0V;
            if (editText != null) {
                C0AH.A0B(editText, c37399Hpr);
            }
            textInputLayout.A0d(true);
        }
        drawable = c39325Imz.A07;
        autoCompleteTextView.setDropDownBackgroundDrawable(drawable);
        if (autoCompleteTextView.getKeyListener() == null) {
        }
        autoCompleteTextView.setOnTouchListener(new ViewOnTouchListenerC42246K0d(c39325Imz, autoCompleteTextView, 2));
        autoCompleteTextView.setOnFocusChangeListener(c39325Imz.A05);
        autoCompleteTextView.setOnDismissListener(new K1N(c39325Imz));
        autoCompleteTextView.setThreshold(0);
        TextWatcher textWatcher2 = c39325Imz.A04;
        autoCompleteTextView.removeTextChangedListener(textWatcher2);
        autoCompleteTextView.addTextChangedListener(textWatcher2);
        textInputLayout.A0c(true);
        textInputLayout.A1C.setImageDrawable(null);
        TextInputLayout.A0J(textInputLayout, false);
        if (autoCompleteTextView.getKeyListener() == null) {
        }
        C37399Hpr c37399Hpr2 = c39325Imz.A08;
        editText = textInputLayout.A0V;
        if (editText != null) {
        }
        textInputLayout.A0d(true);
    }
}
