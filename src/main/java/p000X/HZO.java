package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* loaded from: classes8.dex */
public class HZO extends TextView {
    public C40873JVz A00;
    public InterfaceC44201Ksj A01;
    public boolean A02;
    public final AnonymousClass524 A03;
    public final C40111J1a A04;
    public final HVC A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HZO(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getResources();
        context.getResources();
        this.A02 = false;
        this.A01 = null;
        AnonymousClass524 anonymousClass524A0Y = AbstractC36438HSt.A0Y(this);
        this.A03 = anonymousClass524A0Y;
        anonymousClass524A0Y.A03(attributeSet, i);
        HVC hvc = new HVC(this);
        this.A05 = hvc;
        hvc.A07(attributeSet, i);
        hvc.A05();
        C40111J1a c40111J1a = new C40111J1a();
        c40111J1a.A00 = this;
        this.A04 = c40111J1a;
        C40873JVz c40873JVz = this.A00;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(this);
            this.A00 = c40873JVz;
        }
        c40873JVz.A00(attributeSet, i);
    }

    private InterfaceC44201Ksj A00() {
        InterfaceC44201Ksj c37381HpE = this.A01;
        if (c37381HpE == null) {
            c37381HpE = Build.VERSION.SDK_INT >= 34 ? new C37381HpE(this) : new C37382HpF(this);
            this.A01 = c37381HpE;
        }
        return c37381HpE;
    }

    public static HZO A01(HZO hzo) {
        return ((K26) hzo.A00()).A00;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AnonymousClass524 anonymousClass524 = this.A03;
        if (anonymousClass524 != null) {
            anonymousClass524.A00();
        }
        HVC hvc = this.A05;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        return super.getAutoSizeMaxTextSize();
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        return super.getAutoSizeMinTextSize();
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        return super.getAutoSizeStepGranularity();
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        return super.getAutoSizeTextAvailableSizes();
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        return super.getAutoSizeTextType() == 1 ? 1 : 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return super.getTextClassifier();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        HVC.A04(editorInfo, inputConnectionOnCreateInputConnection, this);
        JBE.A00(this, editorInfo, inputConnectionOnCreateInputConnection);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(2110330815);
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i < 33 && onCheckIsTextEditor()) {
            ((InputMethodManager) AbstractC36438HSt.A0q(this)).isActive(this);
        }
        C0DX.A0C(1160798384, iA06);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int iA06 = C0DX.A06(-499772914);
        super.onMeasure(i, i2);
        C0DX.A0C(1993939460, iA06);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        C40873JVz c40873JVz = this.A00;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(this);
            this.A00 = c40873JVz;
        }
        c40873JVz.A00.A00.A01(z);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        super.setAutoSizeTextTypeWithDefaults(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AnonymousClass524 anonymousClass524 = this.A03;
        if (anonymousClass524 != null) {
            anonymousClass524.A01();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AnonymousClass524 anonymousClass524 = this.A03;
        if (anonymousClass524 != null) {
            anonymousClass524.A02(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        HVC hvc = this.A05;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        HVC hvc = this.A05;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? AbstractC36437HSs.A0U(context, i) : null, i2 != 0 ? AbstractC36437HSs.A0U(context, i2) : null, i3 != 0 ? AbstractC36437HSs.A0U(context, i3) : null, i4 != 0 ? AbstractC36437HSs.A0U(context, i4) : null);
        HVC hvc = this.A05;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? AbstractC36437HSs.A0U(context, i) : null, i2 != 0 ? AbstractC36437HSs.A0U(context, i2) : null, i3 != 0 ? AbstractC36437HSs.A0U(context, i3) : null, i4 != 0 ? AbstractC36437HSs.A0U(context, i4) : null);
        HVC hvc = this.A05;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        C40873JVz c40873JVz = this.A00;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(this);
            this.A00 = c40873JVz;
        }
        super.setFilters(c40873JVz.A00.A00.A03(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        super.setFirstBaselineToTopHeight(i);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        super.setLastBaselineToBottomHeight(i);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i, float f) {
        if (Build.VERSION.SDK_INT >= 34) {
            A00().D0d(i, f);
        } else {
            AbstractC41003Jaa.A00(this, f, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) throws Resources.NotFoundException {
        super.setTextAppearance(context, i);
        HVC hvc = this.A05;
        if (hvc != null) {
            hvc.A06(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        super.setTextClassifier(textClassifier);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        Typeface typefaceCreate;
        if (this.A02) {
            return;
        }
        if (typeface == null || i <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            C0SS c0ss = AbstractC51271Op5.A01;
            if (context == null) {
                throw AnonymousClass001.A0L("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i);
        }
        this.A02 = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.A02 = false;
        }
    }

    public HZO(Context context) {
        this(context, null, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        HVC hvc = this.A05;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        HVC hvc = this.A05;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        AbstractC41003Jaa.A01(this, i);
    }
}
