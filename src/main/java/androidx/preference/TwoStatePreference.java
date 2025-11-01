package androidx.preference;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.Preference;
import p000X.C48760NRu;

/* loaded from: classes11.dex */
public abstract class TwoStatePreference extends Preference {
    public CharSequence A00;
    public CharSequence A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    /* loaded from: classes9.dex */
    public final class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator CREATOR = C48760NRu.A00(25);
        public boolean A00;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.A00 ? 1 : 0);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    @Override // androidx.preference.Preference
    public void A0E(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.A0E(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.A0E(savedState.getSuperState());
        A0T(savedState.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0S(View view) {
        CharSequence charSequenceA06;
        int i;
        if (!(view instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) view;
        if (this.A02 && !TextUtils.isEmpty(this.A01)) {
            charSequenceA06 = this.A01;
        } else {
            if (this.A02 || TextUtils.isEmpty(this.A00)) {
                charSequenceA06 = A06();
                i = TextUtils.isEmpty(charSequenceA06) ? 8 : 0;
                if (i == textView.getVisibility()) {
                    textView.setVisibility(i);
                    return;
                }
                return;
            }
            charSequenceA06 = this.A00;
        }
        textView.setText(charSequenceA06);
        if (i == textView.getVisibility()) {
        }
    }

    public void A0T(boolean z) {
        boolean z2 = true;
        if (this.A02 == z) {
            z2 = false;
            if (this.A04) {
                return;
            }
        }
        this.A02 = z;
        this.A04 = true;
        A0N(z);
        if (z2) {
            A0M(A0P());
            A08();
        }
    }
}
