package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C07J;
import p000X.C07S;
import p000X.C09920Nk;
import p000X.C0AC;
import p000X.C0DX;
import p000X.C0KU;
import p000X.C0U1;
import p000X.C0X0;
import p000X.C0mO;

/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity {
    public boolean mCreated;
    public boolean mResumed;
    public final C07S mFragments = new C07S(new C07J(this));
    public final LifecycleRegistry mFragmentLifecycleRegistry = new LifecycleRegistry(this, true);
    public boolean mStopped = true;

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.mFragments.A00.A03.A0S.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }

    public static boolean A00(C0X0 c0x0, Lifecycle.State state) {
        boolean zA00 = false;
        for (Fragment fragment : c0x0.A0U.A0B()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zA00 |= A00(fragment.getChildFragmentManager(), state);
                }
                C0AC c0ac = fragment.mViewLifecycleOwner;
                if (c0ac != null && c0ac.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.mViewLifecycleOwner.A04(state);
                    zA00 = true;
                }
                if (fragment.mLifecycleRegistry.state.isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.mLifecycleRegistry.setCurrentState(state);
                    zA00 = true;
                }
            }
        }
        return zA00;
    }

    public void A2Z() {
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        this.mFragments.A00.A03.A0p();
    }

    public /* synthetic */ void A2a() {
        this.mFragments.A00.A03.A0u();
    }

    public /* synthetic */ void A2b() {
        this.mFragments.A00.A03.A0u();
    }

    public /* synthetic */ void A2c() {
        this.mFragments.A01();
    }

    public C0X0 BH4() {
        return this.mFragments.A00.A03;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.A00.A03.A0u();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.A00.A03.A0u();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.A00.A03.A0u();
    }

    public FragmentActivity() {
        final int i = 1;
        getSavedStateRegistry().A01(new C0mO(this, 1), "android:support:lifecycle");
        final int i2 = 0;
        A6t(new C0U1(this, i2) { // from class: X.17r

            /* renamed from: $t */
            public final int f57$t;
            public final Object A00;

            {
                this.f57$t = i2;
                this.A00 = this;
            }

            @Override // p000X.C0U1
            public final void accept(Object obj) {
                int i3 = this.f57$t;
                FragmentActivity fragmentActivity = (FragmentActivity) this.A00;
                if (i3 != 0) {
                    fragmentActivity.A2b();
                } else {
                    fragmentActivity.A2a();
                }
            }
        });
        A2X(new C0U1(this, i) { // from class: X.17r

            /* renamed from: $t */
            public final int f57$t;
            public final Object A00;

            {
                this.f57$t = i;
                this.A00 = this;
            }

            @Override // p000X.C0U1
            public final void accept(Object obj) {
                int i3 = this.f57$t;
                FragmentActivity fragmentActivity = (FragmentActivity) this.A00;
                if (i3 != 0) {
                    fragmentActivity.A2b();
                } else {
                    fragmentActivity.A2a();
                }
            }
        });
        A2W(new C0KU() { // from class: X.07T
            @Override // p000X.C0KU
            public final void By6() {
                this.A00.A2c();
            }

            public /* synthetic */ C07T() {
            }
        });
    }

    public /* synthetic */ Bundle A2Y() {
        while (A00(BH4(), Lifecycle.State.CREATED)) {
        }
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        return new Bundle();
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (!androidx.core.app.ComponentActivity.A0B(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            AnonymousClass001.A19(printWriter, System.identityHashCode(this));
            printWriter.println(" State:");
            String strA0Z = AbstractC10760Rg.A0Z(str, "  ");
            printWriter.print(strA0Z);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                C09920Nk.A00(getViewModelStore()).A06(strA0Z, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.A00.A03.A1Q(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int iA00 = C0DX.A00(-1607969077);
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        this.mFragments.A00.A03.A0l();
        C0DX.A07(-31364971, iA00);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(-657998352);
        super.onDestroy();
        this.mFragments.A00.A03.A0m();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        C0DX.A07(878966625, iA00);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.mFragments.A00.A03.A1W(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(1017292864);
        super.onPause();
        this.mResumed = false;
        C0X0.A0I(this.mFragments.A00.A03, 5);
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        C0DX.A07(1576098307, iA00);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        A2Z();
    }

    @Override // android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(561736250);
        this.mFragments.A00.A03.A0u();
        super.onResume();
        this.mResumed = true;
        this.mFragments.A00.A03.A1R(true);
        C0DX.A07(-1018825767, iA00);
    }

    @Override // android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(1455024966);
        this.mFragments.A00.A03.A0u();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.A00.A03.A0j();
        }
        this.mFragments.A00.A03.A1R(true);
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
        this.mFragments.A00.A03.A0q();
        C0DX.A07(-2036869785, iA00);
    }

    @Override // android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(1355157239);
        super.onStop();
        this.mStopped = true;
        while (A00(BH4(), Lifecycle.State.CREATED)) {
        }
        this.mFragments.A00.A03.A0r();
        this.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        C0DX.A07(853652186, iA00);
    }

    @Deprecated
    public void A2d(Fragment fragment) {
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.mFragments.A00.A03.A0S.onCreateView(view, str, context, attributeSet);
        if (viewOnCreateView == null) {
            return super.onCreateView(view, str, context, attributeSet);
        }
        return viewOnCreateView;
    }
}
