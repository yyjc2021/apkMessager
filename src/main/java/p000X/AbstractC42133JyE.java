package p000X;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.Month;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;

/* renamed from: X.JyE */
/* loaded from: classes8.dex */
public abstract class AbstractC42133JyE implements TextWatcher {
    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this instanceof C39313Imm) {
            C39313Imm c39313Imm = (C39313Imm) this;
            C39325Imz c39325Imz = c39313Imm.A00;
            EditText editText = ((JSG) c39325Imz).A02.A0V;
            if (!(editText instanceof AutoCompleteTextView)) {
                throw AnonymousClass001.A0T("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            }
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (c39325Imz.A06.isTouchExplorationEnabled() && autoCompleteTextView.getKeyListener() != null && !((JSG) c39325Imz).A01.hasFocus()) {
                autoCompleteTextView.dismissDropDown();
            }
            autoCompleteTextView.post(new RunnableC43029KVd(autoCompleteTextView, c39313Imm));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001a  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        if (this instanceof C39314Imn) {
            C39323Imx c39323Imx = ((C39314Imn) this).A00;
            CheckableImageButton checkableImageButton = ((JSG) c39323Imx).A01;
            EditText editText = ((JSG) c39323Imx).A02.A0V;
            if (editText != null) {
                z = editText.getTransformationMethod() instanceof PasswordTransformationMethod;
            }
            checkableImageButton.setChecked(!z);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws ParseException {
        if (this instanceof C39315Imo) {
            C39315Imo c39315Imo = (C39315Imo) this;
            TextInputLayout textInputLayout = c39315Imo.A02;
            Runnable runnable = c39315Imo.A03;
            textInputLayout.removeCallbacks(runnable);
            textInputLayout.removeCallbacks(c39315Imo.A00);
            textInputLayout.A0Y(null);
            SingleDateSelector singleDateSelector = c39315Imo.A07;
            singleDateSelector.A00 = null;
            AbstractC40278J7x abstractC40278J7x = c39315Imo.A06;
            abstractC40278J7x.A01(null);
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            try {
                Date date = c39315Imo.A05.parse(charSequence.toString());
                textInputLayout.A0Y(null);
                long time = date.getTime();
                CalendarConstraints calendarConstraints = c39315Imo.A01;
                if (calendarConstraints.A03.BcR(time)) {
                    Calendar calendarA01 = AbstractC41945JsE.A01(calendarConstraints.A05.A06);
                    calendarA01.set(5, 1);
                    if (calendarA01.getTimeInMillis() <= time) {
                        Month month = calendarConstraints.A04;
                        int i4 = month.A01;
                        Calendar calendarA012 = AbstractC41945JsE.A01(month.A06);
                        calendarA012.set(5, i4);
                        if (time <= calendarA012.getTimeInMillis()) {
                            Long lValueOf = Long.valueOf(date.getTime());
                            if (lValueOf == null) {
                                lValueOf = null;
                            }
                            singleDateSelector.A00 = lValueOf;
                            abstractC40278J7x.A01(lValueOf);
                            return;
                        }
                    }
                }
                RunnableC43026KVa runnableC43026KVa = new RunnableC43026KVa(c39315Imo, time);
                c39315Imo.A00 = runnableC43026KVa;
                textInputLayout.postDelayed(runnableC43026KVa, 1000L);
            } catch (ParseException unused) {
                textInputLayout.postDelayed(runnable, 1000L);
            }
        }
    }
}
