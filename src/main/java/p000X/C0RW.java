package p000X;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.savedstate.SavedStateRegistry;
import com.facebook.orca.R;

/* renamed from: X.0RW, reason: invalid class name */
/* loaded from: classes.dex */
public class C0RW extends Dialog implements LifecycleOwner, InterfaceC09720Mh, InterfaceC09440Ks {
    public LifecycleRegistry A00;
    public final C08B A01;
    public final AnonymousClass076 A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RW(Context context, int i) {
        super(context, i);
        C24750yX.A0G(context, 1);
        this.A02 = AnonymousClass075.A00(this);
        this.A01 = new C08B(new Runnable() { // from class: X.0RV
            public static final String __redex_internal_original_name = "ComponentDialog$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C0RW.A00(this.A00);
            }
        });
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C24750yX.A0G(view, 0);
        A04();
        super.addContentView(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C24750yX.A0G(view, 0);
        A04();
        super.setContentView(view, layoutParams);
    }

    @Override // p000X.InterfaceC09440Ks
    public final C08B B3B() {
        return this.A01;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        LifecycleRegistry lifecycleRegistry = this.A00;
        if (lifecycleRegistry != null) {
            return lifecycleRegistry;
        }
        LifecycleRegistry lifecycleRegistry2 = new LifecycleRegistry(this, true);
        this.A00 = lifecycleRegistry2;
        return lifecycleRegistry2;
    }

    @Override // p000X.InterfaceC09720Mh
    public SavedStateRegistry getSavedStateRegistry() {
        return this.A02.A00;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.A01.A03();
    }

    @Override // android.app.Dialog
    public void onStop() {
        LifecycleRegistry lifecycleRegistry = this.A00;
        if (lifecycleRegistry == null) {
            lifecycleRegistry = new LifecycleRegistry(this, true);
            this.A00 = lifecycleRegistry;
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.A00 = null;
        super.onStop();
    }

    public void A04() {
        Window window = getWindow();
        if (window != null) {
            View decorView = window.getDecorView();
            C24750yX.A0C(decorView);
            decorView.setTag(R.id._name_removed__res_0x7f0b1872, this);
            Window window2 = getWindow();
            if (window2 != null) {
                View decorView2 = window2.getDecorView();
                C24750yX.A0C(decorView2);
                decorView2.setTag(R.id._name_removed__res_0x7f0b1873, this);
                Window window3 = getWindow();
                if (window3 != null) {
                    View decorView3 = window3.getDecorView();
                    C24750yX.A0C(decorView3);
                    decorView3.setTag(R.id._name_removed__res_0x7f0b1874, this);
                    return;
                }
            }
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            C08B c08b = this.A01;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            C24750yX.A0C(onBackInvokedDispatcher);
            c08b.A04(onBackInvokedDispatcher);
        }
        this.A02.A01(bundle);
        LifecycleRegistry lifecycleRegistry = this.A00;
        if (lifecycleRegistry == null) {
            lifecycleRegistry = new LifecycleRegistry(this, true);
            this.A00 = lifecycleRegistry;
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        C24750yX.A0C(bundleOnSaveInstanceState);
        this.A02.A02(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        LifecycleRegistry lifecycleRegistry = this.A00;
        if (lifecycleRegistry == null) {
            lifecycleRegistry = new LifecycleRegistry(this, true);
            this.A00 = lifecycleRegistry;
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    public static final void A00(C0RW c0rw) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        C24750yX.A0G(view, 0);
        A04();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        A04();
        super.setContentView(i);
    }
}
