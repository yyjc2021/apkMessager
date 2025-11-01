package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.preference.Preference;
import com.facebook.orca.R;
import java.util.Set;
import p000X.AbstractC44811L6q;
import p000X.AbstractC57434SnD;
import p000X.AnonymousClass001;
import p000X.C48760NRu;
import p000X.T9Z;

/* loaded from: classes11.dex */
public class MultiSelectListPreference extends DialogPreference {
    public Set A00;
    public CharSequence[] A01;
    public CharSequence[] A02;

    /* loaded from: classes9.dex */
    public final class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator CREATOR = C48760NRu.A00(21);
        public Set A00;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.A00.size());
            Set set = this.A00;
            parcel.writeStringArray(AbstractC44811L6q.A1b(set, set.size()));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        int iA00 = AbstractC57434SnD.A00(context, R.attr._name_removed__res_0x7f040304, android.R.attr.dialogPreferenceStyle);
        super(context, attributeSet, iA00);
        this.A00 = AnonymousClass001.A0x();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, T9Z.A05, iA00, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.A01 = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.A02 = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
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

    public void A0S(Set set) {
        Set set2 = this.A00;
        set2.clear();
        set2.addAll(set);
        if (A0Q()) {
            if (!set.equals(A0Q() ? this.A0C.A00().getStringSet(this.A0H, null) : null)) {
                SharedPreferences.Editor editorEdit = this.A0C.A00().edit();
                editorEdit.putStringSet(this.A0H, set);
                editorEdit.apply();
            }
        }
        A08();
    }
}
