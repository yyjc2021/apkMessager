package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC07570Bk;
import p000X.AbstractC09160Jf;
import p000X.AbstractC10740Re;
import p000X.AbstractC10760Rg;
import p000X.AbstractC10790Rk;
import p000X.AbstractC11870Wc;
import p000X.AbstractC11930Wj;
import p000X.AbstractC11970Wn;
import p000X.AbstractC63202tV;
import p000X.AnonymousClass001;
import p000X.AnonymousClass075;
import p000X.AnonymousClass076;
import p000X.C07560Bj;
import p000X.C07K;
import p000X.C09920Nk;
import p000X.C09V;
import p000X.C0AC;
import p000X.C0DX;
import p000X.C0L8;
import p000X.C0NP;
import p000X.C0RN;
import p000X.C0X0;
import p000X.C0YO;
import p000X.C12130Xd;
import p000X.C23070uU;
import p000X.C24750yX;
import p000X.C33831cq;
import p000X.InterfaceC09510Lb;
import p000X.InterfaceC09720Mh;
import p000X.SZ7;

/* loaded from: classes.dex */
public class Fragment implements LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, InterfaceC09720Mh, InterfaceC09510Lb, ComponentCallbacks, View.OnCreateContextMenuListener {
    public static final int ACTIVITY_CREATED = 4;
    public static final int ATTACHED = 0;
    public static final int AWAITING_ENTER_EFFECTS = 6;
    public static final int AWAITING_EXIT_EFFECTS = 3;
    public static final int CREATED = 1;
    public static final int INITIALIZING = -1;
    public static final int RESUMED = 7;
    public static final int STARTED = 5;
    public static final Object USE_DEFAULT_TRANSITION = new Object();
    public static final int VIEW_CREATED = 2;
    public boolean mAdded;
    public C07560Bj mAnimationInfo;
    public Bundle mArguments;
    public int mBackStackNesting;
    public boolean mBeingSaved;
    public boolean mCalled;
    public C0X0 mChildFragmentManager;
    public ViewGroup mContainer;
    public int mContainerId;
    public int mContentLayoutId;
    public ViewModelProvider.Factory mDefaultFactory;
    public boolean mDeferStart;
    public boolean mDetached;
    public int mFragmentId;
    public C0X0 mFragmentManager;
    public boolean mFromLayout;
    public boolean mHasMenu;
    public boolean mHidden;
    public boolean mHiddenChanged;
    public AbstractC11930Wj mHost;
    public boolean mInDynamicContainer;
    public boolean mInLayout;
    public boolean mIsCreated;
    public Boolean mIsPrimaryNavigationFragment;
    public LayoutInflater mLayoutInflater;
    public LifecycleRegistry mLifecycleRegistry;
    public Lifecycle.State mMaxState;
    public boolean mMenuVisible;
    public final AtomicInteger mNextLocalRequestCode;
    public final ArrayList mOnPreAttachedListeners;
    public Fragment mParentFragment;
    public boolean mPerformedCreateView;
    public Runnable mPostponedDurationRunnable;
    public Handler mPostponedHandler;
    public String mPreviousWho;
    public boolean mRemoving;
    public boolean mRestored;
    public boolean mRetainInstance;
    public boolean mRetainInstanceChangedWhileDetached;
    public Bundle mSavedFragmentState;
    public final AbstractC11870Wc mSavedStateAttachListener;
    public AnonymousClass076 mSavedStateRegistryController;
    public Boolean mSavedUserVisibleHint;
    public Bundle mSavedViewRegistryState;
    public SparseArray mSavedViewState;
    public int mState;
    public String mTag;
    public Fragment mTarget;
    public int mTargetRequestCode;
    public String mTargetWho;
    public boolean mTransitioning;
    public boolean mUserVisibleHint;
    public View mView;
    public C0AC mViewLifecycleOwner;
    public MutableLiveData mViewLifecycleOwnerLiveData;
    public String mWho;

    public final class SavedState implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C23070uU(1);
        public Bundle A00;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.A00);
        }
    }

    private void initLifecycle() {
        this.mLifecycleRegistry = new LifecycleRegistry(this, true);
        this.mSavedStateRegistryController = AnonymousClass075.A00(this);
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        registerOnPreAttachListener(this.mSavedStateAttachListener);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.09l.<init>(X.0NP, X.0Rk, X.0L8, androidx.fragment.app.Fragment, java.util.concurrent.atomic.AtomicReference):void, class status: NOT_LOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    private p000X.AbstractC10740Re prepareCallInternal(p000X.AbstractC10790Rk r7, p000X.C0L8 r8, p000X.C0NP r9) {
        /*
            r6 = this;
            r4 = r6
            int r1 = r6.mState
            r0 = 1
            if (r1 > r0) goto L1c
            java.util.concurrent.atomic.AtomicReference r5 = new java.util.concurrent.atomic.AtomicReference
            r5.<init>()
            X.09l r0 = new X.09l
            r2 = r7
            r3 = r8
            r1 = r9
            r0.<init>()
            r6.registerOnPreAttachListener(r0)
            X.09o r0 = new X.09o
            r0.<init>()
            return r0
        L1c:
            java.lang.StringBuilder r1 = p000X.AnonymousClass001.A0m(r6)
            java.lang.String r0 = " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."
            java.lang.IllegalStateException r0 = p000X.AnonymousClass001.A0Q(r0, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.Fragment.prepareCallInternal(X.0Rk, X.0L8, X.0NP):X.0Re");
    }

    public void onAttach(Context context) {
        Activity activity;
        this.mCalled = true;
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj == null || (activity = abstractC11930Wj.A00) == null) {
            return;
        }
        this.mCalled = false;
        onAttach(activity);
    }

    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj == null || abstractC11930Wj.A00 == null) {
            return;
        }
        this.mCalled = false;
        this.mCalled = true;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw A00(" did not call through to super.onDetach()", AnonymousClass001.A0m(this));
        }
        C0X0 c0x0 = this.mChildFragmentManager;
        if (c0x0.A0B) {
            return;
        }
        c0x0.A0m();
        this.mChildFragmentManager = new C07K();
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.mHost != null) {
            getParentFragmentManager().A0x(intent, intentSender, bundle, this, i, i2, i3, i4);
        } else {
            StringBuilder sbA0n = AnonymousClass001.A0n("Fragment ");
            sbA0n.append(this);
            throw AnonymousClass001.A0Q(" not attached to Activity", sbA0n);
        }
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    private C07560Bj ensureAnimationInfo() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj != null) {
            return c07560Bj;
        }
        C07560Bj c07560Bj2 = new C07560Bj();
        this.mAnimationInfo = c07560Bj2;
        return c07560Bj2;
    }

    private int getMinimumMaxLifecycleState() {
        Fragment fragment;
        Lifecycle.State state = this.mMaxState;
        return (state == Lifecycle.State.INITIALIZED || (fragment = this.mParentFragment) == null) ? state.ordinal() : Math.min(state.ordinal(), fragment.getMinimumMaxLifecycleState());
    }

    private Fragment getTargetFragment(boolean z) {
        String str;
        if (z) {
            C09V.A05(this);
        }
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        C0X0 c0x0 = this.mFragmentManager;
        if (c0x0 == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return c0x0.A0Z(str);
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) AbstractC11970Wn.A00(str, context.getClassLoader()).getConstructor(null).newInstance(null);
            if (bundle != null) {
                bundle.setClassLoader(fragment.getClass().getClassLoader());
                fragment.setArguments(bundle);
            }
            return fragment;
        } catch (IllegalAccessException e) {
            throw AbstractC10760Rg.A00(str, ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (InstantiationException e2) {
            throw AbstractC10760Rg.A00(str, ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (NoSuchMethodException e3) {
            throw AbstractC10760Rg.A00(str, ": could not find Fragment constructor", e3);
        } catch (InvocationTargetException e4) {
            throw AbstractC10760Rg.A00(str, ": calling Fragment constructor caused an exception", e4);
        }
    }

    private void registerOnPreAttachListener(AbstractC11870Wc abstractC11870Wc) {
        if (this.mState >= 0) {
            abstractC11870Wc.A00();
        } else {
            this.mOnPreAttachedListeners.add(abstractC11870Wc);
        }
    }

    public void callStartTransitionListener(boolean z) {
        ViewGroup viewGroup;
        C0X0 c0x0;
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj != null) {
            c07560Bj.A0J = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (c0x0 = this.mFragmentManager) == null) {
            return;
        }
        final AbstractC07570Bk abstractC07570BkA02 = AbstractC07570Bk.A02(viewGroup, c0x0);
        abstractC07570BkA02.A0B();
        if (z) {
            this.mHost.A02.post(new Runnable() { // from class: X.0We
                public static final String __redex_internal_original_name = "Fragment$4";

                @Override // java.lang.Runnable
                public void run() {
                    AbstractC07570Bk abstractC07570Bk = abstractC07570BkA02;
                    if (!abstractC07570Bk.A04.isEmpty()) {
                        abstractC07570Bk.A09();
                    }
                }
            });
        } else {
            abstractC07570BkA02.A09();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    public AbstractC09160Jf createFragmentContainer() {
        return new AbstractC09160Jf() { // from class: X.096
            public AnonymousClass096() {
            }

            @Override // p000X.AbstractC09160Jf
            public View A01(int i) {
                Fragment fragment = this.A00;
                View view = fragment.mView;
                if (view != null) {
                    return view.findViewById(i);
                }
                throw AnonymousClass001.A0Q(" does not have a view", AnonymousClass001.A0m(fragment));
            }

            @Override // p000X.AbstractC09160Jf
            public boolean A02() {
                return this.A00.mView != null;
            }
        };
    }

    public Fragment findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.A0b(str);
    }

    public String generateActivityResultKey() {
        return AbstractC10760Rg.A0H(this.mNextLocalRequestCode.getAndIncrement(), "fragment_", this.mWho, "_rq#");
    }

    public final FragmentActivity getActivity() {
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj == null) {
            return null;
        }
        return (FragmentActivity) abstractC11930Wj.A00;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null || (bool = c07560Bj.A09) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null || (bool = c07560Bj.A0A) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final C0X0 getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw AnonymousClass001.A0Q(" has not been attached yet.", AnonymousClass001.A0m(this));
    }

    public Context getContext() {
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj == null) {
            return null;
        }
        return abstractC11930Wj.A01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0021, code lost:
    
        if (p000X.C0X0.A0N(3) == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0023, code lost:
    
        requireContext().getApplicationContext();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager == null) {
            throw AnonymousClass001.A0P("Can't access ViewModels from detached fragment");
        }
        ViewModelProvider.Factory factory = this.mDefaultFactory;
        if (factory != null) {
            return factory;
        }
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                if (application == null) {
                    break;
                }
            } else {
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
        }
        SavedStateViewModelFactory savedStateViewModelFactory = new SavedStateViewModelFactory(application, this, this.mArguments);
        this.mDefaultFactory = savedStateViewModelFactory;
        return savedStateViewModelFactory;
    }

    public int getEnterAnim() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return 0;
        }
        return c07560Bj.A01;
    }

    public Object getEnterTransition() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return null;
        }
        return c07560Bj.A0B;
    }

    public SZ7 getEnterTransitionCallback() {
        return null;
    }

    public int getExitAnim() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return 0;
        }
        return c07560Bj.A02;
    }

    public Object getExitTransition() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return null;
        }
        return c07560Bj.A0C;
    }

    public SZ7 getExitTransitionCallback() {
        return null;
    }

    public View getFocusedView() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return null;
        }
        return c07560Bj.A06;
    }

    @Deprecated
    public final C0X0 getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj == null) {
            return null;
        }
        return abstractC11930Wj.A04();
    }

    public final int getId() {
        return this.mFragmentId;
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj == null) {
            throw AnonymousClass001.A0P("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterA03 = abstractC11930Wj.A03();
        layoutInflaterA03.setFactory2(this.mChildFragmentManager.A0S);
        return layoutInflaterA03;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public int getNextTransition() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return 0;
        }
        return c07560Bj.A03;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final C0X0 getParentFragmentManager() {
        C0X0 c0x0 = this.mFragmentManager;
        if (c0x0 != null) {
            return c0x0;
        }
        throw AnonymousClass001.A0Q(" not associated with a fragment manager.", AnonymousClass001.A0m(this));
    }

    public boolean getPopDirection() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return false;
        }
        return c07560Bj.A0K;
    }

    public int getPopEnterAnim() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return 0;
        }
        return c07560Bj.A04;
    }

    public int getPopExitAnim() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return 0;
        }
        return c07560Bj.A05;
    }

    public float getPostOnViewCreatedAlpha() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return 1.0f;
        }
        return c07560Bj.A00;
    }

    public Object getReenterTransition() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return null;
        }
        Object obj = c07560Bj.A0D;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public Object getReturnTransition() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return null;
        }
        Object obj = c07560Bj.A0E;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // p000X.InterfaceC09720Mh
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.mSavedStateRegistryController.A00;
    }

    public Object getSharedElementEnterTransition() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return null;
        }
        return c07560Bj.A0F;
    }

    public Object getSharedElementReturnTransition() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return null;
        }
        Object obj = c07560Bj.A0G;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList getSharedElementSourceNames() {
        ArrayList arrayList;
        C07560Bj c07560Bj = this.mAnimationInfo;
        return (c07560Bj == null || (arrayList = c07560Bj.A0H) == null) ? AnonymousClass001.A0t() : arrayList;
    }

    public ArrayList getSharedElementTargetNames() {
        ArrayList arrayList;
        C07560Bj c07560Bj = this.mAnimationInfo;
        return (c07560Bj == null || (arrayList = c07560Bj.A0I) == null) ? AnonymousClass001.A0t() : arrayList;
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public LifecycleOwner getViewLifecycleOwner() {
        C0AC c0ac = this.mViewLifecycleOwner;
        if (c0ac != null) {
            return c0ac;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Can't access the Fragment View's LifecycleOwner for ");
        sbA0k.append(this);
        throw AnonymousClass001.A0Q(" when getView() is null i.e., before onCreateView() or after onDestroyView()", sbA0k);
    }

    public LiveData getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        C0X0 c0x0 = this.mFragmentManager;
        if (c0x0 == null) {
            throw AnonymousClass001.A0P("Can't access ViewModels from detached fragment");
        }
        if (getMinimumMaxLifecycleState() != 1) {
            return c0x0.A0h(this);
        }
        throw AnonymousClass001.A0P("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        return this.mFragmentManager != null && C0X0.A0O(this.mParentFragment);
    }

    @NeverInline
    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (this.mMenuVisible) {
            return this.mFragmentManager == null || C0X0.A0P(this.mParentFragment);
        }
        return false;
    }

    public boolean isPostponed() {
        C07560Bj c07560Bj = this.mAnimationInfo;
        if (c07560Bj == null) {
            return false;
        }
        return c07560Bj.A0J;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    @NeverInline
    public final boolean isStateSaved() {
        C0X0 c0x0 = this.mFragmentManager;
        if (c0x0 == null) {
            return false;
        }
        return c0x0.A1S();
    }

    /* renamed from: lambda$performCreateView$0$androidx-fragment-app-Fragment */
    public /* synthetic */ void m541lambda$performCreateView$0$androidxfragmentappFragment() {
        this.mViewLifecycleOwner.A01(this.mSavedViewRegistryState);
        this.mSavedViewRegistryState = null;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.A0u();
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.A0u();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw A00(" did not call through to super.onActivityCreated()", AnonymousClass001.A0m(this));
        }
        restoreViewState();
        this.mChildFragmentManager.A0j();
    }

    public void performAttach() throws IOException {
        Iterator it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            ((AbstractC11870Wc) it.next()).A00();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.A1C(this, createFragmentContainer(), this.mHost);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.A01);
        if (!this.mCalled) {
            throw A00(" did not call through to super.onAttach()", AnonymousClass001.A0m(this));
        }
        this.mFragmentManager.A16(this);
        this.mChildFragmentManager.A0k();
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.A1W(menuItem);
    }

    public void performCreate(Bundle bundle) throws IOException {
        this.mChildFragmentManager.A0u();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.addObserver(new LifecycleEventObserver() { // from class: X.0Wf
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                View view;
                if (event != Lifecycle.Event.ON_STOP || (view = this.A00.mView) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw A00(" did not call through to super.onCreate()", AnonymousClass001.A0m(this));
        }
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            z = true;
        }
        return z | this.mChildFragmentManager.A1V(menu, menuInflater);
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.A0u();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new C0AC(this, getViewModelStore(), new Runnable() { // from class: X.0AB
            public static final String __redex_internal_original_name = "Fragment$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.m541lambda$performCreateView$0$androidxfragmentappFragment();
            }

            public /* synthetic */ C0AB() {
            }
        });
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        C0AC c0ac = this.mViewLifecycleOwner;
        if (viewOnCreateView == null) {
            if (c0ac.A05()) {
                throw AnonymousClass001.A0P("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        c0ac.A00();
        View view = this.mView;
        C0AC c0ac2 = this.mViewLifecycleOwner;
        C24750yX.A0G(view, 0);
        view.setTag(R.id._name_removed__res_0x7f0b1872, c0ac2);
        View view2 = this.mView;
        C0AC c0ac3 = this.mViewLifecycleOwner;
        C24750yX.A0G(view2, 0);
        view2.setTag(R.id._name_removed__res_0x7f0b1875, c0ac3);
        View view3 = this.mView;
        C0AC c0ac4 = this.mViewLifecycleOwner;
        C24750yX.A0G(view3, 0);
        view3.setTag(R.id._name_removed__res_0x7f0b1874, c0ac4);
        this.mViewLifecycleOwnerLiveData.setValue(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.A0m();
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw A00(" did not call through to super.onDestroy()", AnonymousClass001.A0m(this));
        }
    }

    public void performDestroyView() {
        C0X0.A0I(this.mChildFragmentManager, 1);
        if (this.mView != null && this.mViewLifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            this.mViewLifecycleOwner.A03(Lifecycle.Event.ON_DESTROY);
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw A00(" did not call through to super.onDestroyView()", AnonymousClass001.A0m(this));
        }
        C09920Nk.A00(getViewModelStore()).A03();
        this.mPerformedCreateView = false;
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.A1X(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        this.mChildFragmentManager.A11(menu);
    }

    public void performPause() {
        C0X0.A0I(this.mChildFragmentManager, 5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.A03(Lifecycle.Event.ON_PAUSE);
        }
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw A00(" did not call through to super.onPause()", AnonymousClass001.A0m(this));
        }
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            z = true;
        }
        return z | this.mChildFragmentManager.A1U(menu);
    }

    public void performPrimaryNavigationFragmentChanged() {
        boolean zA1Y = this.mFragmentManager.A1Y(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zA1Y) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zA1Y);
            this.mChildFragmentManager.A0o();
        }
    }

    public void performResume() {
        this.mChildFragmentManager.A0u();
        this.mChildFragmentManager.A1R(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw A00(" did not call through to super.onResume()", AnonymousClass001.A0m(this));
        }
        LifecycleRegistry lifecycleRegistry = this.mLifecycleRegistry;
        Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
        lifecycleRegistry.handleLifecycleEvent(event);
        if (this.mView != null) {
            this.mViewLifecycleOwner.A03(event);
        }
        this.mChildFragmentManager.A0p();
    }

    public void performStart() {
        this.mChildFragmentManager.A0u();
        this.mChildFragmentManager.A1R(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw A00(" did not call through to super.onStart()", AnonymousClass001.A0m(this));
        }
        LifecycleRegistry lifecycleRegistry = this.mLifecycleRegistry;
        Lifecycle.Event event = Lifecycle.Event.ON_START;
        lifecycleRegistry.handleLifecycleEvent(event);
        if (this.mView != null) {
            this.mViewLifecycleOwner.A03(event);
        }
        this.mChildFragmentManager.A0q();
    }

    public void performStop() {
        this.mChildFragmentManager.A0r();
        if (this.mView != null) {
            this.mViewLifecycleOwner.A03(Lifecycle.Event.ON_STOP);
        }
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw A00(" did not call through to super.onStop()", AnonymousClass001.A0m(this));
        }
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        C0X0.A0I(this.mChildFragmentManager, 2);
    }

    public final AbstractC10740Re registerForActivityResult(AbstractC10790Rk abstractC10790Rk, final C0RN c0rn, C0NP c0np) {
        return prepareCallInternal(abstractC10790Rk, new C0L8() { // from class: X.0Wg
            @Override // p000X.C0L8
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                return c0rn;
            }
        }, c0np);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i) {
        if (this.mHost == null) {
            throw AnonymousClass001.A0Q(" not attached to Activity", AnonymousClass001.A0m(this));
        }
        getParentFragmentManager().A1F(this, strArr, i);
    }

    public final Bundle requireArguments() {
        Bundle bundle = this.mArguments;
        if (bundle != null) {
            return bundle;
        }
        throw AnonymousClass001.A0Q(" does not have any arguments.", AnonymousClass001.A0m(this));
    }

    public final Fragment requireParentFragment() {
        Fragment fragment = this.mParentFragment;
        if (fragment != null) {
            return fragment;
        }
        Context context = getContext();
        StringBuilder sbA0n = AnonymousClass001.A0n("Fragment ");
        if (context == null) {
            sbA0n.append(this);
            throw AnonymousClass001.A0Q(" is not attached to any Fragment or host", sbA0n);
        }
        sbA0n.append(this);
        sbA0n.append(" is not a child Fragment, it is directly attached to ");
        throw AnonymousClass001.A0P(AnonymousClass001.A0b(getContext(), sbA0n));
    }

    public final View requireView() {
        View view = this.mView;
        if (view != null) {
            return view;
        }
        throw AnonymousClass001.A0Q(" did not return a View from onCreateView() or this was called before onCreateView().", AnonymousClass001.A0m(this));
    }

    public void restoreChildFragmentState() throws IOException {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.A10(bundle);
        this.mChildFragmentManager.A0l();
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw A00(" did not call through to super.onViewStateRestored()", AnonymousClass001.A0m(this));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.A03(Lifecycle.Event.ON_CREATE);
        }
    }

    public void setAnimations(int i, int i2, int i3, int i4) {
        if (this.mAnimationInfo == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        ensureAnimationInfo().A01 = i;
        ensureAnimationInfo().A02 = i2;
        ensureAnimationInfo().A04 = i3;
        ensureAnimationInfo().A05 = i4;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw AnonymousClass001.A0P("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z) {
        if (this.mHasMenu != z) {
            this.mHasMenu = z;
            if (!isAdded() || isHidden()) {
                return;
            }
            this.mHost.A05();
        }
    }

    public void setInitialSavedState(SavedState savedState) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw AnonymousClass001.A0P("Fragment already added");
        }
        if (savedState == null || (bundle = savedState.A00) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z) {
        if (this.mMenuVisible != z) {
            this.mMenuVisible = z;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                this.mHost.A05();
            }
        }
    }

    public void setNextTransition(int i) {
        if (this.mAnimationInfo == null && i == 0) {
            return;
        }
        ensureAnimationInfo();
        this.mAnimationInfo.A03 = i;
    }

    public void setPopDirection(boolean z) {
        if (this.mAnimationInfo != null) {
            ensureAnimationInfo().A0K = z;
        }
    }

    @Deprecated
    public void setTargetFragment(Fragment fragment, int i) {
        if (fragment != null) {
            C09V.A07(this, fragment, i);
        }
        C0X0 c0x0 = this.mFragmentManager;
        C0X0 c0x02 = fragment != null ? fragment.mFragmentManager : null;
        if (c0x0 != null && c0x02 != null && c0x0 != c0x02) {
            throw AnonymousClass001.A0M(" must share the same FragmentManager to be set as a target fragment", AnonymousClass001.A0m(fragment));
        }
        for (Fragment targetFragment = fragment; targetFragment != null; targetFragment = targetFragment.getTargetFragment(false)) {
            if (targetFragment.equals(this)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Setting ");
                sbA0k.append(fragment);
                sbA0k.append(" as the target of ");
                sbA0k.append(this);
                throw AnonymousClass001.A0M(" would create a target cycle", sbA0k);
            }
        }
        if (fragment == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || fragment.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = fragment;
        } else {
            this.mTargetWho = fragment.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i;
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj != null) {
            return abstractC11930Wj.A08(str);
        }
        return false;
    }

    public void startActivity(Intent intent, Bundle bundle) {
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj == null) {
            throw AnonymousClass001.A0Q(" not attached to Activity", AnonymousClass001.A0m(this));
        }
        abstractC11930Wj.A06(intent, -1, bundle);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (this.mHost == null) {
            throw AnonymousClass001.A0Q(" not attached to Activity", AnonymousClass001.A0m(this));
        }
        getParentFragmentManager().A0y(intent, bundle, this, i);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !ensureAnimationInfo().A0J) {
            return;
        }
        if (this.mHost == null) {
            ensureAnimationInfo().A0J = false;
        } else if (Looper.myLooper() != this.mHost.A02.getLooper()) {
            this.mHost.A02.postAtFrontOfQueue(new Runnable() { // from class: X.0Wd
                public static final String __redex_internal_original_name = "Fragment$3";

                @Override // java.lang.Runnable
                public void run() {
                    this.A00.callStartTransitionListener(false);
                }
            });
        } else {
            callStartTransitionListener(true);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.mWho);
        int i = this.mFragmentId;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.mTag;
        if (str != null) {
            sb.append(" tag=");
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    public Fragment(int i) {
        this();
        this.mContentLayoutId = i;
    }

    public static C12130Xd A00(String str, StringBuilder sb) {
        sb.append(str);
        return new C12130Xd(sb.toString());
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        AnonymousClass001.A19(printWriter, this.mFragmentId);
        printWriter.print(" mContainerId=#");
        AnonymousClass001.A19(printWriter, this.mContainerId);
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        Fragment targetFragment = getTargetFragment(false);
        if (targetFragment != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(targetFragment);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getContext() != null) {
            C09920Nk.A00(getViewModelStore()).A06(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Child ");
        sbA0k.append(this.mChildFragmentManager);
        printWriter.println(AnonymousClass001.A0e(":", sbA0k));
        this.mChildFragmentManager.A1Q(AbstractC10760Rg.A0Z(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0017, code lost:
    
        if (p000X.C0X0.A0N(3) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0019, code lost:
    
        requireContext().getApplicationContext();
     */
    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC63202tV getDefaultViewModelCreationExtras() {
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                applicationContext = null;
                break;
            }
            if (!(applicationContext instanceof Application)) {
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else if (applicationContext == null) {
                break;
            }
        }
        C33831cq c33831cq = new C33831cq();
        if (applicationContext != null) {
            c33831cq.A01(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY, applicationContext);
        }
        c33831cq.A01(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, this);
        c33831cq.A01(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, this);
        Bundle bundle = this.mArguments;
        if (bundle != null) {
            c33831cq.A01(SavedStateHandleSupport.DEFAULT_ARGS_KEY, bundle);
        }
        return c33831cq;
    }

    @Deprecated
    public C0YO getLoaderManager() {
        final ViewModelStore viewModelStore = getViewModelStore();
        return new C0YO(this, viewModelStore) { // from class: X.0YS
            public final LifecycleOwner A00;
            public final C09920Nk A01;

            public String toString() {
                StringBuilder sbA0l = AnonymousClass001.A0l(128);
                AnonymousClass001.A1C(this, "LoaderManager{", sbA0l);
                sbA0l.append(" in ");
                Class<?> cls = this.A00.getClass();
                sbA0l.append(cls.getSimpleName());
                AnonymousClass001.A1C(cls, "{", sbA0l);
                return AnonymousClass001.A0e("}}", sbA0l);
            }

            {
                this.A00 = this;
                this.A01 = C09920Nk.A00(viewModelStore);
            }
        };
    }

    @NeverInline
    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        C09V.A03(this);
        return this.mRetainInstance;
    }

    public final String getString(int i, Object... objArr) {
        return requireContext().getResources().getString(i, objArr);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        C09V.A04(this);
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i) {
        return requireContext().getResources().getText(i);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        initLifecycle();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new C07K();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-1986149221);
        this.mCalled = true;
        C0DX.A08(1469501862, iA02);
    }

    @Deprecated
    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(412399288);
        this.mCalled = true;
        restoreChildFragmentState();
        C0X0 c0x0 = this.mChildFragmentManager;
        if (c0x0.A00 < 1) {
            c0x0.A0l();
        }
        C0DX.A08(1111400336, iA02);
    }

    public Animation onCreateAnimation(int i, boolean z, int i2) {
        return null;
    }

    public Animator onCreateAnimator(int i, boolean z, int i2) {
        return null;
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1027310901);
        int i = this.mContentLayoutId;
        if (i == 0) {
            C0DX.A08(1196706451, iA02);
            return null;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, false);
        C0DX.A08(1445078932, iA02);
        return viewInflate;
    }

    public void onDestroy() {
        int iA02 = C0DX.A02(1429640738);
        this.mCalled = true;
        C0DX.A08(55621516, iA02);
    }

    public void onDestroyView() {
        int iA02 = C0DX.A02(-961299403);
        this.mCalled = true;
        C0DX.A08(223467279, iA02);
    }

    public void onDetach() {
        int iA02 = C0DX.A02(1887423784);
        this.mCalled = true;
        C0DX.A08(1766004772, iA02);
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onPause() {
        int iA02 = C0DX.A02(-741365511);
        this.mCalled = true;
        C0DX.A08(257018534, iA02);
    }

    @Deprecated
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }

    public void onResume() {
        int iA02 = C0DX.A02(339993235);
        this.mCalled = true;
        C0DX.A08(-70928354, iA02);
    }

    public void onStart() {
        int iA02 = C0DX.A02(-179177744);
        this.mCalled = true;
        C0DX.A08(84446793, iA02);
    }

    public void onStop() {
        int iA02 = C0DX.A02(1602857852);
        this.mCalled = true;
        C0DX.A08(1867857833, iA02);
    }

    public void onViewStateRestored(Bundle bundle) {
        int iA02 = C0DX.A02(865006028);
        this.mCalled = true;
        C0DX.A08(881477546, iA02);
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    public final void postponeEnterTransition(long j, TimeUnit timeUnit) {
        ensureAnimationInfo().A0J = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        C0X0 c0x0 = this.mFragmentManager;
        Handler handlerA09 = c0x0 != null ? c0x0.A05.A02 : AnonymousClass001.A09();
        this.mPostponedHandler = handlerA09;
        handlerA09.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j));
    }

    public final FragmentActivity requireActivity() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw AnonymousClass001.A0Q(" not attached to an activity.", AnonymousClass001.A0m(this));
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw AnonymousClass001.A0Q(" not attached to a context.", AnonymousClass001.A0m(this));
    }

    @Deprecated
    public final C0X0 requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw AnonymousClass001.A0Q(" not attached to a host.", AnonymousClass001.A0m(this));
    }

    public void setAllowEnterTransitionOverlap(boolean z) {
        ensureAnimationInfo().A09 = Boolean.valueOf(z);
    }

    public void setAllowReturnTransitionOverlap(boolean z) {
        ensureAnimationInfo().A0A = Boolean.valueOf(z);
    }

    public void setEnterSharedElementCallback(SZ7 sz7) {
        ensureAnimationInfo().A07 = sz7;
    }

    public void setEnterTransition(Object obj) {
        ensureAnimationInfo().A0B = obj;
    }

    public void setExitSharedElementCallback(SZ7 sz7) {
        ensureAnimationInfo().A08 = sz7;
    }

    public void setExitTransition(Object obj) {
        ensureAnimationInfo().A0C = obj;
    }

    public void setFocusedView(View view) {
        ensureAnimationInfo().A06 = view;
    }

    public void setPostOnViewCreatedAlpha(float f) {
        ensureAnimationInfo().A00 = f;
    }

    public void setReenterTransition(Object obj) {
        ensureAnimationInfo().A0D = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z) {
        C09V.A06(this);
        this.mRetainInstance = z;
        C0X0 c0x0 = this.mFragmentManager;
        if (c0x0 == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z) {
            c0x0.A13(this);
        } else {
            c0x0.A1A(this);
        }
    }

    public void setReturnTransition(Object obj) {
        ensureAnimationInfo().A0E = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        ensureAnimationInfo().A0F = obj;
    }

    public void setSharedElementNames(ArrayList arrayList, ArrayList arrayList2) {
        ensureAnimationInfo();
        C07560Bj c07560Bj = this.mAnimationInfo;
        c07560Bj.A0H = arrayList;
        c07560Bj.A0I = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        ensureAnimationInfo().A0G = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x002c  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setUserVisibleHint(boolean z) {
        boolean z2;
        C0X0 c0x0;
        C09V.A0A(this, z);
        if (!this.mUserVisibleHint && z && this.mState < 5 && (c0x0 = this.mFragmentManager) != null && isAdded() && this.mIsCreated) {
            c0x0.A1N(c0x0.A0f(this));
        }
        this.mUserVisibleHint = z;
        if (this.mState < 5) {
            z2 = z ? false : true;
        }
        this.mDeferStart = z2;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z);
        }
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public void onHiddenChanged(boolean z) {
    }

    public void onMultiWindowModeChanged(boolean z) {
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPictureInPictureModeChanged(boolean z) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z) {
    }

    public void performPictureInPictureModeChanged(boolean z) {
        onPictureInPictureModeChanged(z);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    public Fragment() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new C07K();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new Runnable() { // from class: X.08r
            public static final String __redex_internal_original_name = "Fragment$1";

            public RunnableC069508r() {
            }

            @Override // java.lang.Runnable
            public void run() {
                this.A00.startPostponedEnterTransition();
            }
        };
        this.mMaxState = Lifecycle.State.RESUMED;
        this.mViewLifecycleOwnerLiveData = new MutableLiveData();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList();
        this.mSavedStateAttachListener = new AbstractC11870Wc() { // from class: X.08s
            public C069608s() {
            }

            @Override // p000X.AbstractC11870Wc
            public void A00() {
                Fragment fragment = this.A00;
                fragment.mSavedStateRegistryController.A00();
                SavedStateHandleSupport.enableSavedStateHandles(fragment);
                Bundle bundle = fragment.mSavedFragmentState;
                fragment.mSavedStateRegistryController.A01(bundle != null ? bundle.getBundle("registryState") : null);
            }
        };
        initLifecycle();
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    private void restoreViewState() {
        Bundle bundle;
        if (this.mView != null) {
            Bundle bundle2 = this.mSavedFragmentState;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            restoreViewState(bundle);
        }
        this.mSavedFragmentState = null;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        if (layoutInflater == null) {
            LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(null);
            this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
            return layoutInflaterOnGetLayoutInflater;
        }
        return layoutInflater;
    }

    public final String getString(int i) {
        return requireContext().getResources().getString(i);
    }

    @Deprecated
    public final Fragment getTargetFragment() {
        return getTargetFragment(true);
    }

    @Deprecated
    public void onAttach(Activity activity) {
        int iA02 = C0DX.A02(894618012);
        this.mCalled = true;
        C0DX.A08(-1276121473, iA02);
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().A0J = true;
    }

    @Override // p000X.InterfaceC09510Lb
    public final AbstractC10740Re registerForActivityResult(AbstractC10790Rk abstractC10790Rk, C0NP c0np) {
        return prepareCallInternal(abstractC10790Rk, new C0L8() { // from class: X.09k
            public C071109k() {
            }

            @Override // p000X.C0L8
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                Fragment fragment = this.A00;
                Object obj2 = fragment.mHost;
                return obj2 instanceof C0NW ? ((C0NW) obj2).AXZ() : fragment.requireActivity().AXZ();
            }
        }, c0np);
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i) {
        startActivityForResult(intent, i, null);
    }
}
