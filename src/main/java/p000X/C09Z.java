package p000X;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import java.io.IOException;

/* renamed from: X.09Z */
/* loaded from: classes.dex */
public class C09Z extends Fragment implements DialogInterface.OnDismissListener, DialogInterface.OnCancelListener {
    public static final String __redex_internal_original_name = "DialogFragment";
    public boolean mCreatingDialog;
    public Dialog mDialog;
    public boolean mDismissed;
    public Handler mHandler;
    public boolean mShownByMe;
    public boolean mViewDestroyed;
    public Runnable mDismissRunnable = new Runnable() { // from class: X.0Ov
        public static final String __redex_internal_original_name = "DialogFragment$1";

        @Override // java.lang.Runnable
        public void run() {
            C09Z c09z = this.A00;
            c09z.mOnDismissListener.onDismiss(c09z.mDialog);
        }
    };
    public DialogInterface.OnCancelListener mOnCancelListener = new DialogInterface.OnCancelListener() { // from class: X.0Ow
        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C09Z c09z = this.A00;
            Dialog dialog = c09z.mDialog;
            if (dialog != null) {
                c09z.onCancel(dialog);
            }
        }
    };
    public DialogInterface.OnDismissListener mOnDismissListener = new DialogInterface.OnDismissListener() { // from class: X.0Ox
        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            C09Z c09z = this.A00;
            Dialog dialog = c09z.mDialog;
            if (dialog != null) {
                c09z.onDismiss(dialog);
            }
        }
    };
    public int mStyle = 0;
    public int mTheme = 0;
    public boolean mCancelable = true;
    public boolean mShowsDialog = true;
    public int mBackStackId = -1;
    public Observer mObserver = new Observer() { // from class: X.0L3
        @Override // androidx.lifecycle.Observer
        public /* bridge */ /* synthetic */ void onChanged(Object obj) {
            if (obj != null) {
                C09Z c09z = this.A00;
                if (c09z.mShowsDialog) {
                    View viewRequireView = c09z.requireView();
                    if (viewRequireView.getParent() != null) {
                        throw AnonymousClass001.A0P("DialogFragment can not be attached to a container view");
                    }
                    Dialog dialog = c09z.mDialog;
                    if (dialog != null) {
                        dialog.setContentView(viewRequireView);
                    }
                }
            }
        }
    };
    public boolean mDialogCreated = false;

    public void A0q(int i, int i2) {
        this.mStyle = i;
        if (i == 2) {
            this.mTheme = R.style.Theme.Panel;
        }
        if (i2 != 0) {
            this.mTheme = i2;
        }
    }

    public void A0r(int i, Dialog dialog) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void A0s(C0A7 c0a7, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        c0a7.A0R(this, str);
        this.mViewDestroyed = false;
        this.mBackStackId = c0a7.A02(false, true);
    }

    public void A0t(C0X0 c0x0, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        C0A7 c0a7 = new C0A7(c0x0);
        c0a7.A0G = true;
        c0a7.A0R(this, str);
        c0a7.A08();
    }

    public void A0x(C0X0 c0x0, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        C0A7 c0a7 = new C0A7(c0x0);
        c0a7.A0G = true;
        c0a7.A0R(this, str);
        c0a7.A06();
    }

    public void A0z() {
        A03(this, false, false, false);
    }

    public void A10() {
        A03(this, true, false, false);
    }

    public static void A03(C09Z c09z, boolean z, boolean z2, boolean z3) {
        if (c09z.mDismissed) {
            return;
        }
        c09z.mDismissed = true;
        c09z.mShownByMe = false;
        Dialog dialog = c09z.mDialog;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            c09z.mDialog.dismiss();
            if (!z2) {
                if (Looper.myLooper() == c09z.mHandler.getLooper()) {
                    c09z.onDismiss(c09z.mDialog);
                } else {
                    c09z.mHandler.post(c09z.mDismissRunnable);
                }
            }
        }
        c09z.mViewDestroyed = true;
        if (c09z.mBackStackId >= 0) {
            if (z3) {
                C0X0 parentFragmentManager = c09z.getParentFragmentManager();
                int i = c09z.mBackStackId;
                if (i < 0) {
                    throw AbstractC10760Rg.A03("Bad id: ", i);
                }
                C0X0.A0S(parentFragmentManager, null, i, 1);
            } else {
                c09z.getParentFragmentManager().A0w(c09z.mBackStackId, z);
            }
            c09z.mBackStackId = -1;
            return;
        }
        C0A7 c0a7 = new C0A7(c09z.getParentFragmentManager());
        c0a7.A0G = true;
        c0a7.A0L(c09z);
        if (z3) {
            c0a7.A08();
        } else if (z) {
            c0a7.A02(true, true);
        } else {
            c0a7.A06();
        }
    }

    public final Dialog A0o() {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            return dialog;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DialogFragment ");
        sbA0k.append(this);
        throw AnonymousClass001.A0Q(" does not have a Dialog.", sbA0k);
    }

    public View A0p(int i) {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    public void A0u(boolean z) {
        this.mCancelable = z;
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    public boolean A0v() {
        return this.mDialogCreated;
    }

    public int A0w() {
        return this.mTheme;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.mViewDestroyed) {
            return;
        }
        A03(this, true, true, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.mStyle;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.mTheme;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.mCancelable;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.mShowsDialog;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.mBackStackId;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    public Dialog A0y(Bundle bundle) {
        return new C0RW(requireContext(), A0w());
    }

    @Override // androidx.fragment.app.Fragment
    public AbstractC09160Jf createFragmentContainer() {
        final AbstractC09160Jf abstractC09160JfCreateFragmentContainer = super.createFragmentContainer();
        return new AbstractC09160Jf() { // from class: X.0L2
            @Override // p000X.AbstractC09160Jf
            public View A01(int i) {
                AbstractC09160Jf abstractC09160Jf = abstractC09160JfCreateFragmentContainer;
                return abstractC09160Jf.A02() ? abstractC09160Jf.A01(i) : this.A00.A0p(i);
            }

            @Override // p000X.AbstractC09160Jf
            public boolean A02() {
                return abstractC09160JfCreateFragmentContainer.A02() || this.A00.A0v();
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(1684930327);
        super.onActivityCreated(bundle);
        C0DX.A08(1880406405, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        getViewLifecycleOwnerLiveData().observeForever(this.mObserver);
        if (this.mShownByMe) {
            return;
        }
        this.mDismissed = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(1208297191);
        super.onCreate(bundle);
        this.mHandler = new Handler();
        this.mShowsDialog = this.mContainerId == 0;
        if (bundle != null) {
            this.mStyle = bundle.getInt("android:style", 0);
            this.mTheme = bundle.getInt("android:theme", 0);
            this.mCancelable = bundle.getBoolean("android:cancelable", true);
            this.mShowsDialog = bundle.getBoolean("android:showsDialog", this.mShowsDialog);
            this.mBackStackId = bundle.getInt("android:backStackId", -1);
        }
        C0DX.A08(-441591193, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-563155941);
        super.onDestroyView();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            this.mViewDestroyed = true;
            dialog.setOnDismissListener(null);
            this.mDialog.dismiss();
            if (!this.mDismissed) {
                onDismiss(this.mDialog);
            }
            this.mDialog = null;
            this.mDialogCreated = false;
        }
        C0DX.A08(618176553, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(-1242039940);
        super.onDetach();
        if (!this.mShownByMe && !this.mDismissed) {
            this.mDismissed = true;
        }
        getViewLifecycleOwnerLiveData().removeObserver(this.mObserver);
        C0DX.A08(336420265, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        if (this.mShowsDialog && !this.mCreatingDialog) {
            if (!this.mDialogCreated) {
                try {
                    this.mCreatingDialog = true;
                    Dialog dialogA0y = A0y(bundle);
                    this.mDialog = dialogA0y;
                    if (this.mShowsDialog) {
                        A0r(this.mStyle, dialogA0y);
                        Context context = getContext();
                        if (context instanceof Activity) {
                            this.mDialog.setOwnerActivity((Activity) context);
                        }
                        this.mDialog.setCancelable(this.mCancelable);
                        this.mDialog.setOnCancelListener(this.mOnCancelListener);
                        this.mDialog.setOnDismissListener(this.mOnDismissListener);
                        this.mDialogCreated = true;
                    } else {
                        this.mDialog = null;
                    }
                } finally {
                    this.mCreatingDialog = false;
                }
            }
            Dialog dialog = this.mDialog;
            if (dialog != null) {
                return layoutInflaterOnGetLayoutInflater.cloneInContext(dialog.getContext());
            }
        }
        return layoutInflaterOnGetLayoutInflater;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-105500898);
        super.onStart();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            this.mViewDestroyed = false;
            dialog.show();
            View decorView = this.mDialog.getWindow().getDecorView();
            C24750yX.A0G(decorView, 0);
            decorView.setTag(com.facebook.orca.R.id._name_removed__res_0x7f0b1872, this);
            decorView.setTag(com.facebook.orca.R.id._name_removed__res_0x7f0b1875, this);
            decorView.setTag(com.facebook.orca.R.id._name_removed__res_0x7f0b1874, this);
        }
        C0DX.A08(-212315428, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(88987751);
        super.onStop();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.hide();
        }
        C0DX.A08(969999624, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        int iA02 = C0DX.A02(-1307846882);
        super.onViewStateRestored(bundle);
        if (this.mDialog != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.mDialog.onRestoreInstanceState(bundle2);
        }
        C0DX.A08(1368637645, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView != null || this.mDialog == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.mDialog.onRestoreInstanceState(bundle2);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
