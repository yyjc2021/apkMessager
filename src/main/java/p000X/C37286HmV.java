package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* renamed from: X.HmV */
/* loaded from: classes8.dex */
public final class C37286HmV extends CheckedTextView {
    public AnonymousClass524 A00;
    public C40143J2h A01;
    public C40873JVz A02;
    public HVC A03;

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        HVC hvc = this.A03;
        if (hvc != null) {
            hvc.A05();
        }
        AnonymousClass524 anonymousClass524 = this.A00;
        if (anonymousClass524 != null) {
            anonymousClass524.A00();
        }
        C40143J2h c40143J2h = this.A01;
        if (c40143J2h != null) {
            c40143J2h.A00.getCheckMarkDrawable();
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
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        C40873JVz c40873JVz = this.A02;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(this);
            this.A02 = c40873JVz;
        }
        c40873JVz.A00.A00.A01(z);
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C40143J2h c40143J2h = this.A01;
        if (c40143J2h != null) {
            if (c40143J2h.A01) {
                c40143J2h.A01 = false;
            } else {
                c40143J2h.A01 = true;
                c40143J2h.A00.getCheckMarkDrawable();
            }
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        HVC hvc = this.A03;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        HVC hvc = this.A03;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) throws Resources.NotFoundException {
        super.setTextAppearance(context, i);
        HVC hvc = this.A03;
        if (hvc != null) {
            hvc.A06(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(AbstractC36437HSs.A0U(getContext(), i));
    }
}
