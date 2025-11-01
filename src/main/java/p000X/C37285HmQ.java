package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* renamed from: X.HmQ */
/* loaded from: classes8.dex */
public class C37285HmQ extends Button {
    public C40873JVz A00;
    public final AnonymousClass524 A01;
    public final HVC A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37285HmQ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getResources();
        context.getResources();
        AnonymousClass524 anonymousClass524A0Y = AbstractC36438HSt.A0Y(this);
        this.A01 = anonymousClass524A0Y;
        anonymousClass524A0Y.A03(attributeSet, i);
        HVC hvc = new HVC(this);
        this.A02 = hvc;
        hvc.A07(attributeSet, i);
        hvc.A05();
        C40873JVz c40873JVz = this.A00;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(this);
            this.A00 = c40873JVz;
        }
        c40873JVz.A00(attributeSet, i);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AnonymousClass524 anonymousClass524 = this.A01;
        if (anonymousClass524 != null) {
            anonymousClass524.A00();
        }
        HVC hvc = this.A02;
        if (hvc != null) {
            hvc.A05();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        return super.getAutoSizeTextType() == 1 ? 1 : 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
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

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AnonymousClass524 anonymousClass524 = this.A01;
        if (anonymousClass524 != null) {
            anonymousClass524.A01();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AnonymousClass524 anonymousClass524 = this.A01;
        if (anonymousClass524 != null) {
            anonymousClass524.A02(i);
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
    public void setTextAppearance(Context context, int i) throws Resources.NotFoundException {
        super.setTextAppearance(context, i);
        HVC hvc = this.A02;
        if (hvc != null) {
            hvc.A06(context, i);
        }
    }
}
