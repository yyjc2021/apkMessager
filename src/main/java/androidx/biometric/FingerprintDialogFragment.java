package androidx.biometric;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.io.IOException;
import p000X.AbstractC22352AkD;
import p000X.AnonymousClass001;
import p000X.C09Z;
import p000X.C0DX;
import p000X.C46883MUi;
import p000X.C56255Rz7;
import p000X.DialogInterfaceC37358Hog;
import p000X.HT8;
import p000X.N46;
import p000X.RunnableC59586Tst;
import p000X.S8P;
import p000X.TWU;

/* loaded from: classes11.dex */
public final class FingerprintDialogFragment extends C09Z {
    public int A00;
    public int A01;
    public ImageView A02;
    public TextView A03;
    public S8P A04;
    public final Handler A05 = AnonymousClass001.A09();
    public final Runnable A06 = new RunnableC59586Tst(this);

    private int A05(int i) throws Resources.NotFoundException {
        Context context = getContext();
        FragmentActivity activity = getActivity();
        if (context == null || activity == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        CharSequence string;
        HT8 ht8 = new HT8(requireContext());
        C46883MUi c46883MUi = this.A04.A06;
        ht8.A0P(c46883MUi != null ? c46883MUi.A04 : null);
        View viewInflate = LayoutInflater.from(ht8.A00.A03).inflate(C01932._name_removed__res_0x7f1e0228, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b088e);
        if (textView != null) {
            C46883MUi c46883MUi2 = this.A04.A06;
            CharSequence charSequence = c46883MUi2 != null ? c46883MUi2.A03 : null;
            if (TextUtils.isEmpty(charSequence)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequence);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0888);
        if (textView2 != null) {
            C46883MUi c46883MUi3 = this.A04.A06;
            CharSequence charSequence2 = c46883MUi3 != null ? c46883MUi3.A01 : null;
            if (TextUtils.isEmpty(charSequence2)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequence2);
            }
        }
        this.A02 = (ImageView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b088d);
        this.A03 = (TextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0889);
        S8P s8p = this.A04;
        C46883MUi c46883MUi4 = s8p.A06;
        if (c46883MUi4 == null || (N46.A00(s8p.A05, c46883MUi4) & Constants.LOAD_RESULT_PGO) == 0) {
            string = s8p.A0G;
            if (string == null) {
                if (c46883MUi4 != null) {
                    string = c46883MUi4.A02;
                    if (string == null) {
                        string = "";
                    }
                } else {
                    string = null;
                }
            }
        } else {
            string = getString(2132020691);
        }
        ht8.A0E(new TWU(this, 0), string);
        ht8.A0I(viewInflate);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = ht8.A0L();
        dialogInterfaceC37358HogA0L.setCanceledOnTouchOutside(false);
        return dialogInterfaceC37358HogA0L;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        S8P s8p = this.A04;
        MutableLiveData mutableLiveDataA0A = s8p.A0E;
        if (mutableLiveDataA0A == null) {
            mutableLiveDataA0A = AbstractC22352AkD.A0A();
            s8p.A0E = mutableLiveDataA0A;
        }
        S8P.A00(mutableLiveDataA0A, true);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(1792436741);
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            S8P s8p = (S8P) new ViewModelProvider(activity).get(S8P.class);
            this.A04 = s8p;
            MutableLiveData mutableLiveDataA0A = s8p.A0C;
            if (mutableLiveDataA0A == null) {
                mutableLiveDataA0A = AbstractC22352AkD.A0A();
                s8p.A0C = mutableLiveDataA0A;
            }
            C56255Rz7.A00(this, mutableLiveDataA0A, 6);
            S8P s8p2 = this.A04;
            MutableLiveData mutableLiveDataA0A2 = s8p2.A0B;
            if (mutableLiveDataA0A2 == null) {
                mutableLiveDataA0A2 = AbstractC22352AkD.A0A();
                s8p2.A0B = mutableLiveDataA0A2;
            }
            C56255Rz7.A00(this, mutableLiveDataA0A2, 7);
        }
        this.A00 = A05(R.attr._name_removed__res_0x7f040240);
        this.A01 = A05(android.R.attr.textColorSecondary);
        C0DX.A08(-1212182408, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-227822491);
        super.onPause();
        this.A05.removeCallbacksAndMessages(null);
        C0DX.A08(1872654175, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-267701365);
        super.onResume();
        S8P s8p = this.A04;
        s8p.A01 = 0;
        s8p.A01(1);
        this.A04.A02(getString(2132022777));
        C0DX.A08(2131559532, iA02);
    }
}
