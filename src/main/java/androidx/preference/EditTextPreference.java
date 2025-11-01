package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.preference.Preference;
import com.facebook.orca.R;
import p000X.AbstractC57434SnD;
import p000X.C48760NRu;
import p000X.C58767TcL;
import p000X.T9Z;

/* loaded from: classes11.dex */
public class EditTextPreference extends DialogPreference {
    public String A00;

    /* loaded from: classes9.dex */
    public final class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator CREATOR = C48760NRu.A00(19);
        public String A00;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.A00);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EditTextPreference(Context context, AttributeSet attributeSet) {
        int iA00 = AbstractC57434SnD.A00(context, R.attr._name_removed__res_0x7f04033e, android.R.attr.editTextPreferenceStyle);
        super(context, attributeSet, iA00);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, T9Z.A03, iA00, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(0, typedArrayObtainStyledAttributes.getBoolean(0, false))) {
            C58767TcL c58767TcL = C58767TcL.A00;
            if (c58767TcL == null) {
                c58767TcL = new C58767TcL();
                C58767TcL.A00 = c58767TcL;
            }
            this.A0A = c58767TcL;
            A08();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void A0E(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.A0E(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.A0E(savedState.getSuperState());
        A0S(savedState.A00);
    }

    public void A0S(String str) {
        boolean zA0P = A0P();
        this.A00 = str;
        A0L(str);
        boolean zA0P2 = A0P();
        if (zA0P2 != zA0P) {
            A0M(zA0P2);
        }
        A08();
    }
}
