package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* loaded from: classes8.dex */
public class HVD extends AutoCompleteTextView {
    public static final int[] A03 = {R.attr.popupBackground};
    public final AnonymousClass524 A00;
    public final C40923JYc A01;
    public final HVC A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HVD(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getResources();
        context.getResources();
        Context context2 = getContext();
        AnonymousClass523.A03(context2, this);
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context2, attributeSet, A03, i, 0);
        TypedArray typedArray = c1072451yA0b.A02;
        if (typedArray.hasValue(0)) {
            setDropDownBackgroundDrawable(c1072451yA0b.A01(0));
        }
        typedArray.recycle();
        AnonymousClass524 anonymousClass524 = new AnonymousClass524(this);
        this.A00 = anonymousClass524;
        anonymousClass524.A03(attributeSet, i);
        HVC hvc = new HVC(this);
        this.A02 = hvc;
        hvc.A07(attributeSet, i);
        hvc.A05();
        C40923JYc c40923JYc = new C40923JYc(this);
        this.A01 = c40923JYc;
        c40923JYc.A02(attributeSet, i);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerA00 = c40923JYc.A00(keyListener);
            if (keyListenerA00 != keyListener) {
                super.setKeyListener(keyListenerA00);
                super.setRawInputType(inputType);
                super.setFocusable(zIsFocusable);
                super.setClickable(zIsClickable);
                super.setLongClickable(zIsLongClickable);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AnonymousClass524 anonymousClass524 = this.A00;
        if (anonymousClass524 != null) {
            anonymousClass524.A00();
        }
        HVC hvc = this.A02;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        JBE.A00(this, editorInfo, inputConnectionOnCreateInputConnection);
        return this.A01.A01(editorInfo, inputConnectionOnCreateInputConnection);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AnonymousClass524 anonymousClass524 = this.A00;
        if (anonymousClass524 != null) {
            anonymousClass524.A01();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AnonymousClass524 anonymousClass524 = this.A00;
        if (anonymousClass524 != null) {
            anonymousClass524.A02(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        HVC hvc = this.A02;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        HVC hvc = this.A02;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(AbstractC36437HSs.A0U(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.A01.A00(keyListener));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) throws Resources.NotFoundException {
        super.setTextAppearance(context, i);
        HVC hvc = this.A02;
        if (hvc != null) {
            hvc.A06(context, i);
        }
    }
}
