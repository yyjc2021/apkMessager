package com.facebook.widget.checkedimagebutton;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import com.facebook.resources.p103ui.FbImageButton;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.InterfaceC44347KvA;

/* loaded from: classes8.dex */
public class CheckedImageButton extends FbImageButton implements Checkable {
    public static final int[] A05 = {R.attr.state_checked};
    public InterfaceC44347KvA A00;
    public CharSequence A01;
    public CharSequence A02;
    public boolean A03;
    public boolean A04;

    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR = C36455HTq.A00(16);
        public boolean A00;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.A00 ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckedImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00(context, attributeSet);
    }

    private final void A00(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A0H);
            setChecked(typedArrayA0H.getBoolean(0, false));
            int resourceId = typedArrayA0H.getResourceId(1, 0);
            int resourceId2 = typedArrayA0H.getResourceId(2, 0);
            if (resourceId != 0) {
                this.A01 = context.getText(resourceId);
            }
            if (resourceId2 != 0) {
                this.A02 = context.getText(resourceId2);
            }
            typedArrayA0H.recycle();
            setContentDescription(this.A03 ? this.A01 : this.A02);
        }
        setClickable(true);
        setFocusable(true);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.A03;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, A05);
        }
        if (iArrOnCreateDrawableState == null) {
            C24750yX.A0F(iArrOnCreateDrawableState);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        C24750yX.A0G(parcelable, 0);
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setChecked(savedState.A00);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.A00 = isChecked();
        return savedState;
    }

    @Override // android.view.View
    public boolean performClick() {
        if (!this.A04) {
            toggle();
        }
        boolean zPerformClick = super.performClick();
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        return zPerformClick;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (isChecked() != z) {
            this.A03 = z;
            setContentDescription(z ? this.A01 : this.A02);
            refreshDrawableState();
            InterfaceC44347KvA interfaceC44347KvA = this.A00;
            if (interfaceC44347KvA != null) {
                interfaceC44347KvA.BuF(this, this.A03);
            }
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (0 == 0) {
            setChecked(!this.A03);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckedImageButton(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        setClickable(true);
        setFocusable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckedImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00(context, attributeSet);
    }
}
