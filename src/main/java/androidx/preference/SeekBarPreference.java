package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.preference.Preference;
import com.facebook.orca.R;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C48760NRu;
import p000X.K0F;
import p000X.K1Y;
import p000X.S8g;
import p000X.T9Z;

/* loaded from: classes8.dex */
public class SeekBarPreference extends Preference {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public SeekBar A04;
    public TextView A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final View.OnKeyListener A0A;
    public final SeekBar.OnSeekBarChangeListener A0B;

    /* loaded from: classes9.dex */
    public final class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator CREATOR = C48760NRu.A00(24);
        public int A00;
        public int A01;
        public int A02;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.A02);
            parcel.writeInt(this.A01);
            parcel.writeInt(this.A00);
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr._name_removed__res_0x7f040bbe);
        this.A0B = new K1Y(this, 0);
        this.A0A = new K0F(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, T9Z.A0A, R.attr._name_removed__res_0x7f040bbe, 0);
        this.A01 = typedArrayObtainStyledAttributes.getInt(3, 0);
        int i = typedArrayObtainStyledAttributes.getInt(1, 100);
        int i2 = this.A01;
        i = i < i2 ? i2 : i;
        if (i != this.A00) {
            this.A00 = i;
            A08();
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i3 != this.A02) {
            this.A02 = Math.min(this.A00 - this.A01, Math.abs(i3));
            A08();
        }
        this.A06 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.A07 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.A09 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void A00(SeekBarPreference seekBarPreference, int i, boolean z) {
        int i2 = seekBarPreference.A01;
        if (i < i2) {
            i = i2;
        }
        int i3 = seekBarPreference.A00;
        if (i > i3) {
            i = i3;
        }
        if (i != seekBarPreference.A03) {
            seekBarPreference.A03 = i;
            TextView textView = seekBarPreference.A05;
            if (textView != null) {
                textView.setText(String.valueOf(i));
            }
            if (seekBarPreference.A0Q()) {
                int i4 = i ^ (-1);
                if (seekBarPreference.A0Q()) {
                    i4 = seekBarPreference.A0C.A00().getInt(seekBarPreference.A0H, i4);
                }
                if (i != i4) {
                    SharedPreferences.Editor editorEdit = seekBarPreference.A0C.A00().edit();
                    editorEdit.putInt(seekBarPreference.A0H, i);
                    editorEdit.apply();
                }
            }
            if (z) {
                seekBarPreference.A08();
            }
        }
    }

    @Override // androidx.preference.Preference
    public Parcelable A05() {
        this.A0J = true;
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.A0P) {
            return absSavedState;
        }
        SavedState savedState = new SavedState(absSavedState);
        savedState.A02 = this.A03;
        savedState.A01 = this.A01;
        savedState.A00 = this.A00;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public Object A07(TypedArray typedArray, int i) {
        return AbstractC36440HSv.A0c(typedArray, i, 0);
    }

    @Override // androidx.preference.Preference
    public void A0E(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.A0E(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.A0E(savedState.getSuperState());
        this.A03 = savedState.A02;
        this.A01 = savedState.A01;
        this.A00 = savedState.A00;
        A08();
    }

    @Override // androidx.preference.Preference
    public void A0G(S8g s8g) {
        super.A0G(s8g);
        s8g.A0I.setOnKeyListener(this.A0A);
        this.A04 = (SeekBar) s8g.A0A(R.id._name_removed__res_0x7f0b1411);
        TextView textView = (TextView) s8g.A0A(R.id._name_removed__res_0x7f0b1413);
        this.A05 = textView;
        if (this.A07) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.A05 = null;
        }
        SeekBar seekBar = this.A04;
        if (seekBar == null) {
            Log.e("SeekBarPreference", "SeekBar view is null in onBindViewHolder.");
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.A0B);
        this.A04.setMax(this.A00 - this.A01);
        int i = this.A02;
        SeekBar seekBar2 = this.A04;
        if (i != 0) {
            seekBar2.setKeyProgressIncrement(i);
        } else {
            this.A02 = seekBar2.getKeyProgressIncrement();
        }
        this.A04.setProgress(this.A03 - this.A01);
        int i2 = this.A03;
        TextView textView2 = this.A05;
        if (textView2 != null) {
            textView2.setText(String.valueOf(i2));
        }
        this.A04.setEnabled(A0O());
    }

    @Override // androidx.preference.Preference
    public void A0J(Object obj) {
        if (obj == null) {
            obj = AbstractC93734aB.A10();
        }
        int iA01 = AnonymousClass001.A01(obj);
        if (A0Q()) {
            iA01 = this.A0C.A00().getInt(this.A0H, iA01);
        }
        A00(this, iA01, true);
    }
}
