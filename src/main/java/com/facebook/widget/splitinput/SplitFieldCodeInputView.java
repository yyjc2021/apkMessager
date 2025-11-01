package com.facebook.widget.splitinput;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.DigitEditText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC07540Bh;
import p000X.AbstractC29301Ir;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C37157Hjb;
import p000X.C40190J4e;
import p000X.C40867JVt;
import p000X.C42146JyR;
import p000X.HTS;
import p000X.InterfaceC44349KvC;
import p000X.K07;
import p000X.K0E;
import p000X.K0Q;

/* loaded from: classes8.dex */
public class SplitFieldCodeInputView extends HTS {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public LayoutInflater A04;
    public InputMethodManager A05;
    public PopupWindow A06;
    public InterfaceC44349KvC A07;
    public C40190J4e A08;
    public C40190J4e A09;
    public ArrayList A0A;
    public List A0B;
    public ExecutorService A0C;
    public boolean A0D;

    public SplitFieldCodeInputView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A01 = C01932._name_removed__res_0x7f1e0744;
        A00(attributeSet, true);
    }

    private void A00(AttributeSet attributeSet, boolean z) {
        Context context = getContext();
        this.A04 = (LayoutInflater) C28231Dh.A01(context, 131212);
        this.A05 = (InputMethodManager) C28231Dh.A01(context, 131209);
        this.A0C = (ExecutorService) C272118f.A01(16421);
        setContentView(this.A01);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2C, 0, 0);
        try {
            try {
                this.A02 = typedArrayObtainStyledAttributes.getInteger(0, 6);
            } catch (RuntimeException unused) {
                this.A02 = 6;
            }
            typedArrayObtainStyledAttributes.recycle();
            this.A0D = z;
            this.A0B = AnonymousClass001.A0t();
            A01(this, this.A02, z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(SplitFieldCodeInputView splitFieldCodeInputView, int i, boolean z) {
        boolean z2;
        splitFieldCodeInputView.A02 = i;
        if (i <= 8) {
            z2 = i > 0;
        }
        if (!z2) {
            throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("Number of input digits must lie between 1 and %d", (Object) 8));
        }
        ArrayList arrayListA03 = AbstractC29301Ir.A03((DigitEditText) AbstractC07540Bh.A02(splitFieldCodeInputView, R.id._name_removed__res_0x7f0b0490), (DigitEditText) AbstractC07540Bh.A02(splitFieldCodeInputView, R.id._name_removed__res_0x7f0b0491), (DigitEditText) AbstractC07540Bh.A02(splitFieldCodeInputView, R.id._name_removed__res_0x7f0b0492), (DigitEditText) AbstractC07540Bh.A02(splitFieldCodeInputView, R.id._name_removed__res_0x7f0b0493), (DigitEditText) AbstractC07540Bh.A02(splitFieldCodeInputView, R.id._name_removed__res_0x7f0b0494), (DigitEditText) AbstractC07540Bh.A02(splitFieldCodeInputView, R.id._name_removed__res_0x7f0b0495), (DigitEditText) AbstractC07540Bh.A02(splitFieldCodeInputView, R.id._name_removed__res_0x7f0b0496), (DigitEditText) AbstractC07540Bh.A02(splitFieldCodeInputView, R.id._name_removed__res_0x7f0b0497));
        splitFieldCodeInputView.A0A = arrayListA03;
        ((View) arrayListA03.get(0)).setFocusableInTouchMode(true);
        int i2 = 0;
        do {
            ((View) splitFieldCodeInputView.A0A.get(i2)).setVisibility(i2 >= splitFieldCodeInputView.A02 ? 8 : 0);
            i2++;
        } while (i2 < 8);
        if (z) {
            for (int i3 = 0; i3 < splitFieldCodeInputView.A02; i3++) {
                DigitEditText digitEditText = (DigitEditText) splitFieldCodeInputView.A0A.get(i3);
                digitEditText.setOnLongClickListener(new K0Q(splitFieldCodeInputView, 6));
                K07.A01(digitEditText, splitFieldCodeInputView, 66);
                digitEditText.A00 = new C40867JVt(splitFieldCodeInputView);
            }
            int i4 = 0;
            InputFilter[] inputFilterArr = {new C37157Hjb(splitFieldCodeInputView), new InputFilter.LengthFilter(1)};
            while (i4 < splitFieldCodeInputView.A02) {
                EditText editText = (EditText) splitFieldCodeInputView.A0A.get(i4);
                editText.setFilters(inputFilterArr);
                if (i4 != 0) {
                    editText.setOnKeyListener(new K0E(splitFieldCodeInputView));
                }
                C42146JyR c42146JyR = new C42146JyR(i4 != splitFieldCodeInputView.A02 - 1 ? (EditText) splitFieldCodeInputView.A0A.get(i4 + 1) : null, editText, splitFieldCodeInputView);
                int size = splitFieldCodeInputView.A0B.size();
                List list = splitFieldCodeInputView.A0B;
                if (i4 >= size) {
                    list.add(c42146JyR);
                } else {
                    editText.removeTextChangedListener((TextWatcher) list.get(i4));
                    splitFieldCodeInputView.A0B.set(i4, c42146JyR);
                }
                editText.addTextChangedListener(c42146JyR);
                i4++;
            }
        }
    }

    public void A02() {
        for (int i = 0; i < this.A02; i++) {
            TextView textView = (TextView) this.A0A.get(i);
            textView.setText("");
            textView.setEnabled(true);
        }
        int size = this.A00;
        ArrayList arrayList = this.A0A;
        if (size >= arrayList.size()) {
            size = arrayList.size() - 1;
        } else if (size < 0) {
            size = 0;
        }
        ((View) arrayList.get(size)).setFocusableInTouchMode(false);
        ((View) this.A0A.get(0)).setFocusableInTouchMode(true);
        this.A00 = 0;
        if (hasFocus()) {
            ((View) this.A0A.get(0)).requestFocus();
        }
    }

    public void A03(String str) {
        if (str.length() != this.A02) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = this.A02;
            if (i >= i2) {
                this.A00 = i2 - 1;
                return;
            } else {
                ((TextView) this.A0A.get(i)).setText(str.substring(0, 1));
                str = str.substring(1);
                i++;
            }
        }
    }

    public void setTextColor(int i) {
        Iterator it = this.A0A.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setTextColor(i);
        }
    }

    public SplitFieldCodeInputView(Context context) {
        super(context);
        this.A01 = C01932._name_removed__res_0x7f1e0744;
        A00(null, true);
    }

    public SplitFieldCodeInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = C01932._name_removed__res_0x7f1e0744;
        A00(attributeSet, true);
    }

    public SplitFieldCodeInputView(Context context, boolean z) {
        super(context);
        this.A01 = C01932._name_removed__res_0x7f1e0744;
        A00(null, z);
    }
}
