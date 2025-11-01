package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.preference.Preference;
import com.facebook.orca.R;
import p000X.AbstractC56225RyY;
import p000X.AbstractC57434SnD;
import p000X.C48760NRu;
import p000X.C58768TcM;
import p000X.InterfaceC60098U7s;
import p000X.T9Z;

/* loaded from: classes11.dex */
public class ListPreference extends DialogPreference {
    public String A00;
    public CharSequence[] A01;
    public CharSequence[] A02;
    public String A03;
    public boolean A04;

    /* loaded from: classes9.dex */
    public final class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator CREATOR = C48760NRu.A00(20);
        public String A00;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.A00);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, T9Z.A04, i, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.A01 = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.A02 = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
        if (typedArrayObtainStyledAttributes.getBoolean(4, typedArrayObtainStyledAttributes.getBoolean(4, false))) {
            C58768TcM c58768TcM = C58768TcM.A00;
            if (c58768TcM == null) {
                c58768TcM = new C58768TcM();
                C58768TcM.A00 = c58768TcM;
            }
            this.A0A = c58768TcM;
            A08();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, T9Z.A06, i, 0);
        this.A03 = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes2, 33, 7);
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public CharSequence A06() {
        InterfaceC60098U7s interfaceC60098U7s = this.A0A;
        if (interfaceC60098U7s != null) {
            return interfaceC60098U7s.Cji(this);
        }
        CharSequence charSequenceA0S = A0S();
        CharSequence charSequenceA06 = super.A06();
        String str = this.A03;
        if (str != null) {
            if (charSequenceA0S == null) {
                charSequenceA0S = "";
            }
            String str2 = String.format(str, charSequenceA0S);
            if (!TextUtils.equals(str2, charSequenceA06)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return str2;
            }
        }
        return charSequenceA06;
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

    @Override // androidx.preference.Preference
    public void A0H(CharSequence charSequence) {
        super.A0H(charSequence);
        this.A03 = charSequence == null ? null : charSequence.toString();
    }

    public CharSequence A0S() {
        CharSequence[] charSequenceArr;
        String str = this.A00;
        if (str == null || (charSequenceArr = this.A02) == null) {
            return null;
        }
        int length = charSequenceArr.length;
        do {
            length--;
            if (length < 0) {
                return null;
            }
        } while (!TextUtils.equals(charSequenceArr[length].toString(), str));
        CharSequence[] charSequenceArr2 = this.A01;
        if (charSequenceArr2 != null) {
            return charSequenceArr2[length];
        }
        return null;
    }

    public void A0T(String str) {
        boolean zEquals = TextUtils.equals(this.A00, str);
        if (zEquals && this.A04) {
            return;
        }
        this.A00 = str;
        this.A04 = true;
        A0L(str);
        if (zEquals) {
            return;
        }
        A08();
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC57434SnD.A00(context, R.attr._name_removed__res_0x7f040304, android.R.attr.dialogPreferenceStyle));
    }
}
