package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.preference.Preference;
import java.util.Collections;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0SJ;
import p000X.C48760NRu;
import p000X.C57269Sk2;
import p000X.T9Z;
import p000X.Tt0;
import p000X.U9J;

/* loaded from: classes11.dex */
public abstract class PreferenceGroup extends Preference {
    public int A00;
    public boolean A01;
    public boolean A02;
    public int A03;
    public final C0SJ A04;
    public final List A05;
    public final Handler A06;
    public final Runnable A07;

    /* loaded from: classes9.dex */
    public final class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator CREATOR = C48760NRu.A00(23);
        public int A00;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.A00);
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A04 = new C0SJ(0);
        this.A06 = AnonymousClass001.A09();
        this.A02 = true;
        this.A03 = 0;
        this.A01 = false;
        this.A00 = Integer.MAX_VALUE;
        this.A07 = new Tt0(this);
        this.A05 = AnonymousClass001.A0t();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, T9Z.A08, i, 0);
        this.A02 = typedArrayObtainStyledAttributes.getBoolean(2, typedArrayObtainStyledAttributes.getBoolean(2, true));
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            A0T(typedArrayObtainStyledAttributes.getInt(1, typedArrayObtainStyledAttributes.getInt(1, Integer.MAX_VALUE)));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void A00(Preference preference, PreferenceGroup preferenceGroup) {
        synchronized (preferenceGroup) {
            Preference.A03(preference);
            if (preference.A0B == preferenceGroup) {
                preference.A0B = null;
            }
            if (preferenceGroup.A05.remove(preference)) {
                String str = preference.A0H;
                if (str != null) {
                    preferenceGroup.A04.put(str, Long.valueOf(preference.A04()));
                    Handler handler = preferenceGroup.A06;
                    Runnable runnable = preferenceGroup.A07;
                    handler.removeCallbacks(runnable);
                    handler.post(runnable);
                }
                if (preferenceGroup.A01) {
                    preference.A0B();
                }
            }
        }
    }

    @Override // androidx.preference.Preference
    public void A09() {
        super.A09();
        this.A01 = true;
        List list = this.A05;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((Preference) list.get(i)).A09();
        }
    }

    @Override // androidx.preference.Preference
    public void A0C(Bundle bundle) {
        super.A0C(bundle);
        List list = this.A05;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((Preference) list.get(i)).A0C(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public void A0D(Bundle bundle) {
        super.A0D(bundle);
        List list = this.A05;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((Preference) list.get(i)).A0D(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public void A0E(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.A0E(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.A00 = savedState.A00;
        super.A0E(savedState.getSuperState());
    }

    @Override // androidx.preference.Preference
    public void A0M(boolean z) {
        super.A0M(z);
        List list = this.A05;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Preference preference = (Preference) list.get(i);
            if (preference.A0O == z) {
                preference.A0O = !z;
                preference.A0M(preference.A0P());
                preference.A08();
            }
        }
    }

    public Preference A0S(CharSequence charSequence) {
        if (charSequence == null) {
            throw AnonymousClass001.A0L("Key cannot be null");
        }
        if (TextUtils.equals(this.A0H, charSequence)) {
            return this;
        }
        List list = this.A05;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Preference preferenceA0S = (Preference) list.get(i);
            if (TextUtils.equals(preferenceA0S.A0H, charSequence) || ((preferenceA0S instanceof PreferenceGroup) && (preferenceA0S = ((PreferenceGroup) preferenceA0S).A0S(charSequence)) != null)) {
                return preferenceA0S;
            }
        }
        return null;
    }

    public void A0T(int i) {
        if (i != Integer.MAX_VALUE && !(!TextUtils.isEmpty(this.A0H))) {
            Log.e("PreferenceGroup", AbstractC10760Rg.A0Z(AnonymousClass001.A0X(this), " should have a key defined if it contains an expandable preference"));
        }
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0U(Preference preference) {
        long jA07;
        List list = this.A05;
        if (list.contains(preference)) {
            return;
        }
        String str = preference.A0H;
        if (str != null) {
            PreferenceGroup preferenceGroup = this;
            while (preferenceGroup.A0B != null) {
                preferenceGroup = preferenceGroup.A0B;
            }
            if (preferenceGroup.A0S(str) != null) {
                Log.e("PreferenceGroup", AbstractC10760Rg.A0k("Found duplicated key: \"", str, "\". This can cause unintended behaviour, please use unique keys for every preference."));
            }
        }
        int i = preference.A02;
        if (i == Integer.MAX_VALUE) {
            if (this.A02) {
                int i2 = this.A03;
                this.A03 = i2 + 1;
                if (i2 != i) {
                    preference.A02 = i2;
                    U9J u9j = preference.A08;
                    if (u9j != null) {
                        u9j.CLb();
                    }
                }
            }
            if (preference instanceof PreferenceGroup) {
                ((PreferenceGroup) preference).A02 = this.A02;
            }
        }
        int iBinarySearch = Collections.binarySearch(list, preference);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        boolean zA0P = A0P();
        if (preference.A0O == zA0P) {
            preference.A0O = !zA0P;
            preference.A0M(preference.A0P());
            preference.A08();
        }
        synchronized (this) {
            list.add(iBinarySearch, preference);
        }
        C57269Sk2 c57269Sk2 = this.A0C;
        String str2 = preference.A0H;
        if (str2 != null) {
            C0SJ c0sj = this.A04;
            if (c0sj.containsKey(str2)) {
                jA07 = AnonymousClass001.A07(c0sj.get(str2));
                c0sj.remove(str2);
            } else {
                synchronized (c57269Sk2) {
                    jA07 = c57269Sk2.A00;
                    c57269Sk2.A00 = 1 + jA07;
                }
            }
        }
        preference.A04 = jA07;
        preference.A0N = true;
        try {
            preference.A0F(c57269Sk2);
            preference.A0N = false;
            if (preference.A0B != null) {
                throw AnonymousClass001.A0P("This preference already has a parent. You must remove the existing parent before assigning a new one.");
            }
            preference.A0B = this;
            if (this.A01) {
                preference.A09();
            }
            U9J u9j2 = this.A08;
            if (u9j2 != null) {
                u9j2.CLb();
            }
        } catch (Throwable th) {
            preference.A0N = false;
            throw th;
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
