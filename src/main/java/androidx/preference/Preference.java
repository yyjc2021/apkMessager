package androidx.preference;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.MultiSelectListPreference;
import androidx.preference.PreferenceGroup;
import androidx.preference.TwoStatePreference;
import com.facebook.orca.R$layout.C01932;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p000X.AbstractC36437HSs;
import p000X.AbstractC56225RyY;
import p000X.AbstractC57434SnD;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0X0;
import p000X.C18N;
import p000X.C48760NRu;
import p000X.C57269Sk2;
import p000X.InterfaceC60097U7r;
import p000X.InterfaceC60098U7s;
import p000X.InterfaceC60099U7t;
import p000X.MenuItemOnMenuItemClickListenerC42183Jz2;
import p000X.S8g;
import p000X.T9Z;
import p000X.TXt;
import p000X.U9J;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class Preference implements Comparable {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public Intent A05;
    public Drawable A06;
    public Bundle A07;
    public U9J A08;
    public InterfaceC60097U7r A09;
    public InterfaceC60098U7s A0A;
    public PreferenceGroup A0B;
    public C57269Sk2 A0C;
    public CharSequence A0D;
    public Object A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public List A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public MenuItemOnMenuItemClickListenerC42183Jz2 A0T;
    public CharSequence A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public final Context A0b;
    public final View.OnClickListener A0c;

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f4 A[PHI: r1
      0x00f4: PHI (r1v15 int) = (r1v14 int), (r1v21 int) binds: [B:27:0x00ea, B:29:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Preference(Context context, AttributeSet attributeSet, int i) {
        this.A02 = Integer.MAX_VALUE;
        this.A0M = true;
        this.A0R = true;
        this.A0P = true;
        this.A0L = true;
        this.A0O = true;
        this.A0S = true;
        this.A0V = true;
        this.A0W = true;
        this.A0a = true;
        this.A0Z = true;
        this.A01 = C01932._name_removed__res_0x7f1e065e;
        this.A0c = new TXt(this, 0);
        this.A0b = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, T9Z.A06, i, 0);
        this.A00 = typedArrayObtainStyledAttributes.getResourceId(23, typedArrayObtainStyledAttributes.getResourceId(0, 0));
        this.A0H = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 26, 6);
        CharSequence text = typedArrayObtainStyledAttributes.getText(34);
        this.A0D = text == null ? typedArrayObtainStyledAttributes.getText(4) : text;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(33);
        this.A0U = text2 == null ? typedArrayObtainStyledAttributes.getText(7) : text2;
        this.A02 = typedArrayObtainStyledAttributes.getInt(28, typedArrayObtainStyledAttributes.getInt(8, Integer.MAX_VALUE));
        this.A0G = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 22, 13);
        this.A01 = typedArrayObtainStyledAttributes.getResourceId(27, typedArrayObtainStyledAttributes.getResourceId(3, C01932._name_removed__res_0x7f1e065e));
        this.A03 = typedArrayObtainStyledAttributes.getResourceId(35, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.A0M = typedArrayObtainStyledAttributes.getBoolean(21, typedArrayObtainStyledAttributes.getBoolean(2, true));
        this.A0R = typedArrayObtainStyledAttributes.getBoolean(30, typedArrayObtainStyledAttributes.getBoolean(5, true));
        this.A0P = typedArrayObtainStyledAttributes.getBoolean(29, typedArrayObtainStyledAttributes.getBoolean(1, true));
        this.A0F = AbstractC56225RyY.A0v(typedArrayObtainStyledAttributes, 19, 10);
        this.A0V = typedArrayObtainStyledAttributes.getBoolean(16, typedArrayObtainStyledAttributes.getBoolean(16, this.A0R));
        this.A0W = typedArrayObtainStyledAttributes.getBoolean(17, typedArrayObtainStyledAttributes.getBoolean(17, this.A0R));
        int i2 = 18;
        if (!typedArrayObtainStyledAttributes.hasValue(18)) {
            i2 = 11;
            if (typedArrayObtainStyledAttributes.hasValue(11)) {
                this.A0E = A07(typedArrayObtainStyledAttributes, i2);
            }
        }
        this.A0Z = typedArrayObtainStyledAttributes.getBoolean(31, typedArrayObtainStyledAttributes.getBoolean(12, true));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(32);
        this.A0X = zHasValue;
        if (zHasValue) {
            this.A0a = typedArrayObtainStyledAttributes.getBoolean(32, typedArrayObtainStyledAttributes.getBoolean(14, true));
        }
        this.A0Y = typedArrayObtainStyledAttributes.getBoolean(24, typedArrayObtainStyledAttributes.getBoolean(15, false));
        this.A0S = typedArrayObtainStyledAttributes.getBoolean(25, typedArrayObtainStyledAttributes.getBoolean(25, true));
        this.A0K = typedArrayObtainStyledAttributes.getBoolean(20, typedArrayObtainStyledAttributes.getBoolean(20, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void A01(View view, boolean z) {
        view.setEnabled(z);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                return;
            } else {
                A01(viewGroup.getChildAt(childCount), z);
            }
        }
    }

    public static void A02(Preference preference) {
        Object obj;
        if (preference.A0O() && preference.A0R) {
            preference.A0A();
            InterfaceC60097U7r interfaceC60097U7r = preference.A09;
            if (interfaceC60097U7r == null || !interfaceC60097U7r.CLa()) {
                C57269Sk2 c57269Sk2 = preference.A0C;
                if (c57269Sk2 != null && (obj = c57269Sk2.A05) != null) {
                    Fragment fragment = (Fragment) obj;
                    String str = preference.A0G;
                    if (str != null) {
                        Fragment fragment2 = fragment;
                        do {
                            fragment2 = fragment2.mParentFragment;
                        } while (fragment2 != null);
                        fragment.getContext();
                        Log.w("PreferenceFragment", "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments.");
                        C0X0 parentFragmentManager = fragment.getParentFragmentManager();
                        Bundle bundleA0G = preference.A07;
                        if (bundleA0G == null) {
                            bundleA0G = C18N.A0G();
                            preference.A07 = bundleA0G;
                        }
                        Fragment fragmentA02 = parentFragmentManager.A0c().A02(fragment.requireActivity().getClassLoader(), str);
                        fragmentA02.setArguments(bundleA0G);
                        fragmentA02.setTargetFragment(fragment, 0);
                        C0A7 c0a7 = new C0A7(parentFragmentManager);
                        c0a7.A0P(fragmentA02, ((View) fragment.requireView().getParent()).getId());
                        c0a7.A0X(null);
                        c0a7.A06();
                        return;
                    }
                }
                Intent intent = preference.A05;
                if (intent != null) {
                    preference.A0b.startActivity(intent);
                }
            }
        }
    }

    public static void A03(Preference preference) {
        C57269Sk2 c57269Sk2;
        PreferenceScreen preferenceScreen;
        Preference preferenceA0S;
        List list;
        String str = preference.A0F;
        if (str == null || (c57269Sk2 = preference.A0C) == null || (preferenceScreen = c57269Sk2.A06) == null || (preferenceA0S = preferenceScreen.A0S(str)) == null || (list = preferenceA0S.A0I) == null) {
            return;
        }
        list.remove(preference);
    }

    public long A04() {
        return this.A04;
    }

    public Parcelable A05() {
        AbsSavedState absSavedState;
        if (this instanceof TwoStatePreference) {
            TwoStatePreference twoStatePreference = (TwoStatePreference) this;
            twoStatePreference.A0J = true;
            absSavedState = AbsSavedState.EMPTY_STATE;
            if (!twoStatePreference.A0P) {
                TwoStatePreference.SavedState savedState = new TwoStatePreference.SavedState(absSavedState);
                savedState.A00 = twoStatePreference.A02;
                return savedState;
            }
        } else {
            if (this instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup = (PreferenceGroup) this;
                preferenceGroup.A0J = true;
                AbsSavedState absSavedState2 = AbsSavedState.EMPTY_STATE;
                int i = preferenceGroup.A00;
                PreferenceGroup.SavedState savedState2 = new PreferenceGroup.SavedState(absSavedState2);
                savedState2.A00 = i;
                return savedState2;
            }
            if (this instanceof MultiSelectListPreference) {
                MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) this;
                multiSelectListPreference.A0J = true;
                absSavedState = AbsSavedState.EMPTY_STATE;
                if (!multiSelectListPreference.A0P) {
                    MultiSelectListPreference.SavedState savedState3 = new MultiSelectListPreference.SavedState(absSavedState);
                    savedState3.A00 = multiSelectListPreference.A00;
                    return savedState3;
                }
            } else if (this instanceof ListPreference) {
                ListPreference listPreference = (ListPreference) this;
                listPreference.A0J = true;
                absSavedState = AbsSavedState.EMPTY_STATE;
                if (!listPreference.A0P) {
                    ListPreference.SavedState savedState4 = new ListPreference.SavedState(absSavedState);
                    savedState4.A00 = listPreference.A00;
                    return savedState4;
                }
            } else {
                if (!(this instanceof EditTextPreference)) {
                    this.A0J = true;
                    return AbsSavedState.EMPTY_STATE;
                }
                EditTextPreference editTextPreference = (EditTextPreference) this;
                editTextPreference.A0J = true;
                absSavedState = AbsSavedState.EMPTY_STATE;
                if (!editTextPreference.A0P) {
                    EditTextPreference.SavedState savedState5 = new EditTextPreference.SavedState(absSavedState);
                    savedState5.A00 = editTextPreference.A00;
                    return savedState5;
                }
            }
        }
        return absSavedState;
    }

    public CharSequence A06() {
        InterfaceC60098U7s interfaceC60098U7s = this.A0A;
        return interfaceC60098U7s != null ? interfaceC60098U7s.Cji(this) : this.A0U;
    }

    public Object A07(TypedArray typedArray, int i) {
        if (this instanceof TwoStatePreference) {
            return Boolean.valueOf(typedArray.getBoolean(i, false));
        }
        if (!(this instanceof MultiSelectListPreference)) {
            if ((this instanceof ListPreference) || (this instanceof EditTextPreference)) {
                return typedArray.getString(i);
            }
            return null;
        }
        CharSequence[] textArray = typedArray.getTextArray(i);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        for (CharSequence charSequence : textArray) {
            hashSetA0x.add(charSequence.toString());
        }
        return hashSetA0x;
    }

    public void A08() {
        U9J u9j = this.A08;
        if (u9j != null) {
            u9j.CLZ(this);
        }
    }

    public void A09() {
        PreferenceScreen preferenceScreen;
        Preference preferenceA0S;
        String str = this.A0F;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C57269Sk2 c57269Sk2 = this.A0C;
        if (c57269Sk2 == null || (preferenceScreen = c57269Sk2.A06) == null || (preferenceA0S = preferenceScreen.A0S(str)) == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Dependency \"");
            sbA0k.append(str);
            sbA0k.append("\" not found for preference \"");
            sbA0k.append(this.A0H);
            sbA0k.append("\" (title: \"");
            sbA0k.append((Object) this.A0D);
            throw AnonymousClass001.A0Q("\"", sbA0k);
        }
        List listA0t = preferenceA0S.A0I;
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
            preferenceA0S.A0I = listA0t;
        }
        listA0t.add(this);
        boolean zA0P = preferenceA0S.A0P();
        if (this.A0L == zA0P) {
            this.A0L = !zA0P;
            A0M(A0P());
            A08();
        }
    }

    public void A0A() {
        InterfaceC60099U7t interfaceC60099U7t;
        Object obj;
        if (this instanceof TwoStatePreference) {
            ((TwoStatePreference) this).A0T(!r1.A02);
            return;
        }
        if (!(this instanceof PreferenceScreen)) {
            if (!(this instanceof DialogPreference) || (interfaceC60099U7t = this.A0C.A03) == null) {
                return;
            }
            interfaceC60099U7t.C1N(this);
            return;
        }
        PreferenceGroup preferenceGroup = (PreferenceGroup) this;
        if (((Preference) preferenceGroup).A05 != null || preferenceGroup.A0G != null || preferenceGroup.A05.size() == 0 || (obj = preferenceGroup.A0C.A04) == null) {
            return;
        }
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = fragment;
        do {
            fragment2 = fragment2.mParentFragment;
        } while (fragment2 != null);
        fragment.getContext();
    }

    public void A0B() {
        if (!(this instanceof PreferenceGroup)) {
            A03(this);
            return;
        }
        PreferenceGroup preferenceGroup = (PreferenceGroup) this;
        A03(preferenceGroup);
        preferenceGroup.A01 = false;
        List list = preferenceGroup.A05;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((Preference) list.get(i)).A0B();
        }
    }

    public void A0C(Bundle bundle) {
        Parcelable parcelable;
        if (!(!TextUtils.isEmpty(this.A0H)) || (parcelable = bundle.getParcelable(this.A0H)) == null) {
            return;
        }
        this.A0J = false;
        A0E(parcelable);
        if (!this.A0J) {
            throw AnonymousClass001.A0P("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    public void A0D(Bundle bundle) {
        if (!TextUtils.isEmpty(this.A0H)) {
            this.A0J = false;
            Parcelable parcelableA05 = A05();
            if (!this.A0J) {
                throw AnonymousClass001.A0P("Derived class did not call super.onSaveInstanceState()");
            }
            if (parcelableA05 != null) {
                bundle.putParcelable(this.A0H, parcelableA05);
            }
        }
    }

    public void A0E(Parcelable parcelable) {
        this.A0J = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw AnonymousClass001.A0L("Wrong state class -- expecting Preference State");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0F(C57269Sk2 c57269Sk2) {
        Object obj;
        long j;
        this.A0C = c57269Sk2;
        if (!this.A0N) {
            synchronized (c57269Sk2) {
                j = c57269Sk2.A00;
                c57269Sk2.A00 = 1 + j;
            }
            this.A04 = j;
        }
        if (A0Q()) {
            C57269Sk2 c57269Sk22 = this.A0C;
            if ((c57269Sk22 != null ? c57269Sk22.A00() : null).contains(this.A0H)) {
                obj = null;
            }
        } else {
            obj = this.A0E;
            if (obj == null) {
                return;
            }
        }
        A0J(obj);
    }

    public void A0G(S8g s8g) {
        Integer numValueOf;
        MenuItemOnMenuItemClickListenerC42183Jz2 menuItemOnMenuItemClickListenerC42183Jz2;
        View view = s8g.A0I;
        view.setOnClickListener(this.A0c);
        view.setId(0);
        TextView textView = (TextView) s8g.A0A(R.id.summary);
        if (textView != null) {
            CharSequence charSequenceA06 = A06();
            if (TextUtils.isEmpty(charSequenceA06)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(charSequenceA06);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) s8g.A0A(R.id.title);
        if (textView2 != null) {
            CharSequence charSequence = this.A0D;
            if (TextUtils.isEmpty(charSequence)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequence);
                textView2.setVisibility(0);
                if (this.A0X) {
                    textView2.setSingleLine(this.A0a);
                }
                if (!this.A0R && A0O() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            }
        }
        ImageView imageView = (ImageView) s8g.A0A(R.id.icon);
        if (imageView != null) {
            int i = this.A00;
            if (i != 0 || this.A06 != null) {
                Drawable drawableA0U = this.A06;
                if (drawableA0U == null) {
                    drawableA0U = AbstractC36437HSs.A0U(this.A0b, i);
                    this.A06 = drawableA0U;
                }
                if (drawableA0U != null) {
                    imageView.setImageDrawable(drawableA0U);
                }
            }
            if (this.A06 != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(this.A0Y ? 4 : 8);
            }
        }
        View viewA0A = s8g.A0A(com.facebook.orca.R.id._name_removed__res_0x7f0b0a09);
        if (viewA0A != null || (viewA0A = s8g.A0A(R.id.icon_frame)) != null) {
            if (this.A06 != null) {
                viewA0A.setVisibility(0);
            } else {
                viewA0A.setVisibility(this.A0Y ? 4 : 8);
            }
        }
        if (this.A0Z) {
            A01(view, A0O());
        } else {
            A01(view, true);
        }
        boolean z = this.A0R;
        view.setFocusable(z);
        view.setClickable(z);
        s8g.A03 = this.A0V;
        s8g.A04 = this.A0W;
        boolean z2 = this.A0K;
        if (z2) {
            menuItemOnMenuItemClickListenerC42183Jz2 = this.A0T;
            if (menuItemOnMenuItemClickListenerC42183Jz2 == null) {
                menuItemOnMenuItemClickListenerC42183Jz2 = new MenuItemOnMenuItemClickListenerC42183Jz2();
                menuItemOnMenuItemClickListenerC42183Jz2.A00 = this;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0T = menuItemOnMenuItemClickListenerC42183Jz2;
            }
        } else {
            menuItemOnMenuItemClickListenerC42183Jz2 = null;
        }
        view.setOnCreateContextMenuListener(menuItemOnMenuItemClickListenerC42183Jz2);
        view.setLongClickable(z2);
        if (!z2 || z) {
            return;
        }
        view.setBackground(null);
    }

    public void A0H(CharSequence charSequence) {
        if (this.A0A != null) {
            throw AnonymousClass001.A0P("Preference already has a SummaryProvider set.");
        }
        if (TextUtils.equals(this.A0U, charSequence)) {
            return;
        }
        this.A0U = charSequence;
        A08();
    }

    public void A0I(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.A0D)) {
            return;
        }
        this.A0D = charSequence;
        A08();
    }

    public void A0J(Object obj) {
        if (this instanceof TwoStatePreference) {
            TwoStatePreference twoStatePreference = (TwoStatePreference) this;
            if (obj == null) {
                obj = C18N.A0g();
            }
            twoStatePreference.A0T(twoStatePreference.A0R(AnonymousClass001.A1U(obj)));
            return;
        }
        if (this instanceof MultiSelectListPreference) {
            MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) this;
            Set<String> stringSet = (Set) obj;
            if (multiSelectListPreference.A0Q()) {
                stringSet = multiSelectListPreference.A0C.A00().getStringSet(multiSelectListPreference.A0H, stringSet);
            }
            multiSelectListPreference.A0S(stringSet);
            return;
        }
        if (this instanceof ListPreference) {
            ListPreference listPreference = (ListPreference) this;
            String string = (String) obj;
            if (listPreference.A0Q()) {
                string = listPreference.A0C.A00().getString(listPreference.A0H, string);
            }
            listPreference.A0T(string);
            return;
        }
        if (this instanceof EditTextPreference) {
            EditTextPreference editTextPreference = (EditTextPreference) this;
            String string2 = (String) obj;
            if (editTextPreference.A0Q()) {
                string2 = editTextPreference.A0C.A00().getString(editTextPreference.A0H, string2);
            }
            editTextPreference.A0S(string2);
        }
    }

    public void A0K(String str) {
        this.A0H = str;
        if (!this.A0Q || (!TextUtils.isEmpty(str))) {
            return;
        }
        if (TextUtils.isEmpty(this.A0H)) {
            throw AnonymousClass001.A0P("Preference does not have a key assigned.");
        }
        this.A0Q = true;
    }

    public void A0L(String str) {
        if (A0Q()) {
            if (TextUtils.equals(str, A0Q() ? this.A0C.A00().getString(this.A0H, null) : null)) {
                return;
            }
            SharedPreferences.Editor editorEdit = this.A0C.A00().edit();
            editorEdit.putString(this.A0H, str);
            editorEdit.apply();
        }
    }

    public void A0M(boolean z) {
        List list = this.A0I;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Preference preference = (Preference) list.get(i);
                if (preference.A0L == z) {
                    preference.A0L = !z;
                    preference.A0M(preference.A0P());
                    preference.A08();
                }
            }
        }
    }

    public void A0N(boolean z) {
        if (!A0Q() || z == A0R(!z)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.A0C.A00().edit();
        editorEdit.putBoolean(this.A0H, z);
        editorEdit.apply();
    }

    public boolean A0O() {
        return this.A0M && this.A0L && this.A0O;
    }

    public boolean A0P() {
        if (!(this instanceof TwoStatePreference)) {
            if (!(this instanceof EditTextPreference)) {
                return !A0O();
            }
            EditTextPreference editTextPreference = (EditTextPreference) this;
            return TextUtils.isEmpty(editTextPreference.A00) || (editTextPreference.A0O() ^ true);
        }
        TwoStatePreference twoStatePreference = (TwoStatePreference) this;
        boolean z = twoStatePreference.A03;
        boolean z2 = twoStatePreference.A02;
        if (z) {
            if (z2) {
                return true;
            }
        } else if (!z2) {
            return true;
        }
        return twoStatePreference.A0O() ^ true;
    }

    public boolean A0Q() {
        return this.A0C != null && this.A0P && (TextUtils.isEmpty(this.A0H) ^ true);
    }

    public boolean A0R(boolean z) {
        return !A0Q() ? z : this.A0C.A00().getBoolean(this.A0H, z);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        Preference preference = (Preference) obj;
        int i = this.A02;
        int i2 = preference.A02;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.A0D;
        CharSequence charSequence2 = preference.A0D;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.A0D.toString());
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        CharSequence charSequence = this.A0D;
        if (!TextUtils.isEmpty(charSequence)) {
            sbA0k.append(charSequence);
            sbA0k.append(' ');
        }
        CharSequence charSequenceA06 = A06();
        if (!TextUtils.isEmpty(charSequenceA06)) {
            sbA0k.append(charSequenceA06);
            sbA0k.append(' ');
        }
        if (sbA0k.length() > 0) {
            sbA0k.setLength(sbA0k.length() - 1);
        }
        return sbA0k.toString();
    }

    /* loaded from: classes9.dex */
    public class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new C48760NRu(22);

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }

        public BaseSavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC57434SnD.A00(context, com.facebook.orca.R.attr._name_removed__res_0x7f040adc, R.attr.preferenceStyle));
    }
}
