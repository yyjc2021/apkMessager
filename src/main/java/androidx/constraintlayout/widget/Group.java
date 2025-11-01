package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewParent;
import p000X.AbstractC125615vh;
import p000X.AnonymousClass001;
import p000X.C0DX;

/* loaded from: classes4.dex */
public class Group extends AbstractC125615vh {
    public Group(Context context) {
        super(context);
        this.A05 = new int[32];
        this.A04 = AnonymousClass001.A0w();
        this.A01 = context;
        A08(null);
    }

    @Override // p000X.AbstractC125615vh
    public void A08(AttributeSet attributeSet) {
        super.A08(attributeSet);
    }

    @Override // p000X.AbstractC125615vh, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1816887170);
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            A0A((ConstraintLayout) parent);
        }
        C0DX.A0C(1579384541, iA06);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        A0A((ConstraintLayout) parent);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        A0A((ConstraintLayout) parent);
    }

    public Group(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A05 = new int[32];
        this.A04 = AnonymousClass001.A0w();
        this.A01 = context;
        A08(attributeSet);
    }

    public Group(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A05 = new int[32];
        this.A04 = AnonymousClass001.A0w();
        this.A01 = context;
        A08(attributeSet);
    }
}
