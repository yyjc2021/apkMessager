package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentState;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.orca.R;
import java.util.HashMap;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.08q */
/* loaded from: classes.dex */
public final class C069408q {
    public final Fragment A02;
    public final C07N A03;
    public final C07L A04;
    public boolean A01 = false;
    public int A00 = -1;

    private void A00() {
        View view;
        Fragment fragment = this.A02;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        fragment.performDestroyView();
        this.A03.A0D(fragment, false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.setValue(null);
        fragment.mInLayout = false;
    }

    private void A01() {
        Fragment fragment = this.A02;
        View view = fragment.mView;
        if (view != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            view.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                fragment.mSavedViewState = sparseArray;
            }
            Bundle bundle = new Bundle();
            fragment.mViewLifecycleOwner.A02(bundle);
            if (bundle.isEmpty()) {
                return;
            }
            fragment.mSavedViewRegistryState = bundle;
        }
    }

    public Bundle A02() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.A02;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(fragment));
        if (fragment.mState > -1) {
            Bundle bundle3 = new Bundle();
            fragment.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.A03.A04(bundle3, fragment, false);
            Bundle bundle4 = new Bundle();
            fragment.mSavedStateRegistryController.A02(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleA0U = fragment.mChildFragmentManager.A0U();
            if (!bundleA0U.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleA0U);
            }
            if (fragment.mView != null) {
                A01();
            }
            SparseArray<? extends Parcelable> sparseArray = fragment.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = fragment.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = fragment.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public Fragment.SavedState A03() {
        if (this.A02.mState <= -1) {
            return null;
        }
        Bundle bundleA02 = A02();
        Fragment.SavedState savedState = new Fragment.SavedState();
        savedState.A00 = bundleA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return savedState;
    }

    public Fragment A04() {
        return this.A02;
    }

    public void A05() {
        Fragment fragment = this.A02;
        Fragment fragmentA03 = C0X0.A03(fragment.mContainer);
        Fragment parentFragment = fragment.getParentFragment();
        if (fragmentA03 != null && !fragmentA03.equals(parentFragment)) {
            C09V.A08(fragment, fragmentA03, fragment.mContainerId);
        }
        fragment.mContainer.addView(fragment.mView, this.A04.A01(fragment));
    }

    public void A06() {
        Fragment fragment = this.A02;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            Bundle bundle = fragment.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            fragment.performCreateView(fragment.performGetLayoutInflater(bundle2), null, bundle2);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R.id._name_removed__res_0x7f0b08f8, fragment);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.performViewCreated();
                this.A03.A00(bundle2, fragment.mView, fragment, false);
                fragment.mState = 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:597:0x001e, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:366:0x00e6 A[Catch: all -> 0x049f, TryCatch #1 {all -> 0x049f, blocks: (B:319:0x0007, B:320:0x000a, B:322:0x0010, B:323:0x0012, B:326:0x0019, B:327:0x001b, B:329:0x0020, B:331:0x002b, B:333:0x0039, B:334:0x0041, B:335:0x0044, B:553:0x03ea, B:558:0x043e, B:336:0x005c, B:338:0x0060, B:340:0x006c, B:341:0x0081, B:343:0x0085, B:344:0x008b, B:346:0x008f, B:348:0x009d, B:349:0x00a4, B:351:0x00a8, B:352:0x00ae, B:354:0x00ba, B:355:0x00c4, B:357:0x00ca, B:359:0x00ce, B:361:0x00d4, B:363:0x00d8, B:364:0x00dd, B:366:0x00e6, B:367:0x00eb, B:368:0x0108, B:370:0x010f, B:372:0x0114, B:373:0x011a, B:392:0x014b, B:394:0x0154, B:396:0x0161, B:397:0x0164, B:399:0x0168, B:400:0x016f, B:402:0x0179, B:403:0x017c, B:408:0x01a5, B:410:0x01ad, B:411:0x01b0, B:406:0x019a, B:483:0x02fa, B:378:0x0127, B:382:0x012e, B:384:0x013a, B:386:0x013e, B:554:0x03fe, B:557:0x041e, B:389:0x0144, B:391:0x0148, B:555:0x0409, B:412:0x01b8, B:414:0x01bc, B:416:0x01c0, B:485:0x02ff, B:419:0x01e0, B:420:0x01e1, B:422:0x01e6, B:424:0x01fc, B:426:0x0202, B:427:0x0207, B:430:0x0214, B:431:0x021e, B:432:0x0228, B:433:0x022f, B:435:0x0233, B:437:0x0241, B:438:0x024a, B:440:0x024f, B:456:0x027b, B:458:0x027f, B:459:0x0288, B:461:0x028e, B:466:0x02a9, B:469:0x02af, B:470:0x02b8, B:471:0x02ca, B:473:0x02d0, B:475:0x02d8, B:477:0x02e4, B:478:0x02e9, B:480:0x02ed, B:481:0x02f3, B:462:0x0299, B:464:0x029f, B:446:0x025b, B:448:0x0267, B:450:0x026b, B:452:0x0271, B:454:0x0275, B:455:0x0277, B:482:0x02f8, B:486:0x0303, B:488:0x0307, B:489:0x0314, B:491:0x0318, B:493:0x031c, B:494:0x032b, B:495:0x032f, B:497:0x0333, B:499:0x0337, B:562:0x0444, B:564:0x0448, B:566:0x044e, B:568:0x0452, B:569:0x0461, B:571:0x0465, B:573:0x0469, B:575:0x046d, B:577:0x0479, B:582:0x0494, B:578:0x0480, B:580:0x0484, B:581:0x0487, B:500:0x033b, B:505:0x0351, B:508:0x0360, B:506:0x0356, B:507:0x035b, B:509:0x0364, B:511:0x0368, B:513:0x036c, B:515:0x0374, B:517:0x037a, B:551:0x03e2, B:552:0x03e5, B:518:0x037e, B:520:0x0382, B:522:0x0386, B:523:0x038a, B:525:0x038e, B:526:0x0392, B:528:0x0396, B:529:0x03a2, B:531:0x03a6, B:532:0x03ab, B:534:0x03af, B:536:0x03b3, B:537:0x03b7, B:539:0x03bb, B:540:0x03c1, B:542:0x03c5, B:543:0x03ca, B:545:0x03ce, B:547:0x03d4, B:548:0x03d9), top: B:591:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0256  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07() {
        int iMin;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        int i;
        Fragment fragmentA03;
        ViewGroup viewGroup3;
        String resourceName;
        C069408q c069408q;
        if (this.A01) {
            return;
        }
        try {
            this.A01 = true;
            boolean z = false;
            while (true) {
                Fragment fragment = this.A02;
                if (fragment.mFragmentManager == null) {
                    iMin = fragment.mState;
                } else {
                    iMin = this.A00;
                    int iOrdinal = fragment.mMaxState.ordinal();
                    int i2 = 2;
                    if (iOrdinal != 4) {
                        iMin = iOrdinal != 3 ? iOrdinal != 2 ? iOrdinal != 1 ? Math.min(iMin, -1) : Math.min(iMin, 0) : Math.min(iMin, 1) : Math.min(iMin, 5);
                    }
                    if (fragment.mFromLayout) {
                        if (fragment.mInLayout) {
                            iMin = Math.max(iMin, 2);
                            View view = fragment.mView;
                            if (view != null && view.getParent() == null) {
                                iMin = Math.min(iMin, i2);
                            }
                        } else if (iMin < 4) {
                            i2 = fragment.mState;
                            iMin = Math.min(iMin, i2);
                        } else {
                            iMin = Math.min(iMin, 1);
                        }
                    }
                    if (fragment.mInDynamicContainer && fragment.mContainer == null) {
                        iMin = Math.min(iMin, 4);
                    }
                    if (!fragment.mAdded) {
                        iMin = Math.min(iMin, 1);
                    }
                    ViewGroup viewGroup4 = fragment.mContainer;
                    Integer numA08 = viewGroup4 != null ? AbstractC07570Bk.A02(viewGroup4, fragment.getParentFragmentManager()).A08(this) : null;
                    if (numA08 == C0RG.A01) {
                        iMin = Math.min(iMin, 6);
                    } else if (numA08 == C0RG.A0C) {
                        iMin = Math.max(iMin, 3);
                    } else if (fragment.mRemoving) {
                        iMin = fragment.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
                    }
                    if (fragment.mDeferStart && fragment.mState < 5) {
                        iMin = Math.min(iMin, 4);
                    }
                    if (fragment.mTransitioning) {
                        iMin = Math.max(iMin, 3);
                    }
                }
                int i3 = fragment.mState;
                if (iMin == i3) {
                    if (!z && i3 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !fragment.mBeingSaved) {
                        C07L c07l = this.A04;
                        c07l.A06().A08(fragment, true);
                        c07l.A0H(this);
                        fragment.initState();
                    }
                    if (fragment.mHiddenChanged) {
                        if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                            AbstractC07570Bk abstractC07570BkA02 = AbstractC07570Bk.A02(viewGroup, fragment.getParentFragmentManager());
                            if (fragment.mHidden) {
                                AbstractC07570Bk.A04(this, abstractC07570BkA02, C0RG.A0C, C0RG.A00);
                            } else {
                                AbstractC07570Bk.A04(this, abstractC07570BkA02, C0RG.A01, C0RG.A00);
                            }
                        }
                        C0X0 c0x0 = fragment.mFragmentManager;
                        if (c0x0 != null) {
                            c0x0.A18(fragment);
                        }
                        fragment.mHiddenChanged = false;
                        fragment.onHiddenChanged(fragment.mHidden);
                        fragment.mChildFragmentManager.A0n();
                    }
                    return;
                }
                if (iMin > i3) {
                    switch (i3 + 1) {
                        case 0:
                            Fragment fragment2 = fragment.mTarget;
                            if (fragment2 == null) {
                                String str = fragment.mTargetWho;
                                if (str != null) {
                                    c069408q = (C069408q) this.A04.A01.get(str);
                                    if (c069408q == null) {
                                        StringBuilder sbA0n = AnonymousClass001.A0n("Fragment ");
                                        sbA0n.append(fragment);
                                        sbA0n.append(" declared target fragment ");
                                        sbA0n.append(fragment.mTargetWho);
                                        throw AnonymousClass001.A0Q(" that does not belong to this FragmentManager!", sbA0n);
                                    }
                                }
                                C0X0 c0x02 = fragment.mFragmentManager;
                                fragment.mHost = c0x02.A05;
                                fragment.mParentFragment = c0x02.A0W();
                                C07N c07n = this.A03;
                                c07n.A05(fragment);
                                fragment.performAttach();
                                c07n.A06(fragment, false);
                                break;
                            } else {
                                c069408q = (C069408q) this.A04.A01.get(fragment2.mWho);
                                if (c069408q == null) {
                                    StringBuilder sbA0n2 = AnonymousClass001.A0n("Fragment ");
                                    sbA0n2.append(fragment);
                                    sbA0n2.append(" declared target fragment ");
                                    sbA0n2.append(fragment.mTarget);
                                    throw AnonymousClass001.A0Q(" that does not belong to this FragmentManager!", sbA0n2);
                                }
                                fragment.mTargetWho = fragment.mTarget.mWho;
                                fragment.mTarget = null;
                            }
                            c069408q.A07();
                            C0X0 c0x022 = fragment.mFragmentManager;
                            fragment.mHost = c0x022.A05;
                            fragment.mParentFragment = c0x022.A0W();
                            C07N c07n2 = this.A03;
                            c07n2.A05(fragment);
                            fragment.performAttach();
                            c07n2.A06(fragment, false);
                        case 1:
                            Bundle bundle = fragment.mSavedFragmentState;
                            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
                            if (fragment.mIsCreated) {
                                fragment.mState = 1;
                                fragment.restoreChildFragmentState();
                                break;
                            } else {
                                C07N c07n3 = this.A03;
                                c07n3.A03(bundle2, fragment, false);
                                fragment.performCreate(bundle2);
                                c07n3.A02(bundle2, fragment, false);
                                break;
                            }
                        case 2:
                            A06();
                            if (!fragment.mFromLayout) {
                                Bundle bundle3 = fragment.mSavedFragmentState;
                                ViewGroup viewGroup5 = null;
                                Bundle bundle4 = bundle3 != null ? bundle3.getBundle("savedInstanceState") : null;
                                LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(bundle4);
                                ViewGroup viewGroup6 = fragment.mContainer;
                                if (viewGroup6 != null) {
                                    viewGroup5 = viewGroup6;
                                } else {
                                    int i4 = fragment.mContainerId;
                                    if (i4 != 0) {
                                        if (i4 == -1) {
                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                            sbA0k.append("Cannot create fragment ");
                                            sbA0k.append(fragment);
                                            throw AnonymousClass001.A0M(" for a container view with no id", sbA0k);
                                        }
                                        viewGroup5 = (ViewGroup) fragment.mFragmentManager.A03.A01(i4);
                                        if (viewGroup5 == null) {
                                            if (!fragment.mRestored && !fragment.mInDynamicContainer) {
                                                try {
                                                    resourceName = fragment.getResources().getResourceName(fragment.mContainerId);
                                                } catch (Resources.NotFoundException unused) {
                                                    resourceName = XplatRemoteAsset.UNKNOWN;
                                                }
                                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                                sbA0k2.append("No view found for id 0x");
                                                sbA0k2.append(Integer.toHexString(fragment.mContainerId));
                                                sbA0k2.append(" (");
                                                sbA0k2.append(resourceName);
                                                throw AnonymousClass002.A05(fragment, ") for fragment ", sbA0k2);
                                            }
                                        } else if (!(viewGroup5 instanceof FragmentContainerView)) {
                                            C09V.A02(viewGroup5, fragment);
                                        }
                                    }
                                }
                                fragment.mContainer = viewGroup5;
                                fragment.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup5, bundle4);
                                View view2 = fragment.mView;
                                if (view2 != null) {
                                    view2.setSaveFromParentEnabled(false);
                                    fragment.mView.setTag(R.id._name_removed__res_0x7f0b08f8, fragment);
                                    if (viewGroup5 != null) {
                                        A05();
                                    }
                                    if (fragment.mHidden) {
                                        fragment.mView.setVisibility(8);
                                    }
                                    boolean zIsAttachedToWindow = fragment.mView.isAttachedToWindow();
                                    View view3 = fragment.mView;
                                    if (zIsAttachedToWindow) {
                                        view3.requestApplyInsets();
                                    } else {
                                        view3.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC269717g(view3, this, 1));
                                    }
                                    fragment.performViewCreated();
                                    this.A03.A00(bundle4, fragment.mView, fragment, false);
                                    int visibility = fragment.mView.getVisibility();
                                    fragment.setPostOnViewCreatedAlpha(fragment.mView.getAlpha());
                                    if (fragment.mContainer != null && visibility == 0) {
                                        View viewFindFocus = fragment.mView.findFocus();
                                        if (viewFindFocus != null) {
                                            fragment.setFocusedView(viewFindFocus);
                                        }
                                        fragment.mView.setAlpha(0.0f);
                                    }
                                }
                                fragment.mState = 2;
                                break;
                            } else {
                                continue;
                            }
                            break;
                        case 3:
                            Bundle bundle5 = fragment.mSavedFragmentState;
                            Bundle bundle6 = bundle5 != null ? bundle5.getBundle("savedInstanceState") : null;
                            fragment.performActivityCreated(bundle6);
                            this.A03.A01(bundle6, fragment);
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                AbstractC07570Bk abstractC07570BkA022 = AbstractC07570Bk.A02(viewGroup3, fragment.getParentFragmentManager());
                                Integer numA00 = C07600Bn.A00(fragment.mView.getVisibility());
                                C24750yX.A0G(numA00, 0);
                                AbstractC07570Bk.A04(this, abstractC07570BkA022, numA00, C0RG.A01);
                            }
                            i = 4;
                            fragment.mState = i;
                            break;
                        case 5:
                            fragment.performStart();
                            this.A03.A0B(fragment, false);
                            break;
                        case 6:
                            i = 6;
                            fragment.mState = i;
                            break;
                        case 7:
                            View focusedView = fragment.getFocusedView();
                            if (focusedView != null) {
                                if (focusedView != fragment.mView) {
                                    for (ViewParent parent = focusedView.getParent(); parent != null; parent = parent.getParent()) {
                                        if (parent == fragment.mView) {
                                            focusedView.requestFocus();
                                            if (C0X0.A0N(2)) {
                                                fragment.mView.findFocus();
                                            }
                                        }
                                    }
                                } else {
                                    focusedView.requestFocus();
                                    if (C0X0.A0N(2)) {
                                    }
                                }
                            }
                            fragment.setFocusedView(null);
                            fragment.performResume();
                            this.A03.A0A(fragment, false);
                            this.A04.A02.remove(fragment.mWho);
                            fragment.mSavedFragmentState = null;
                            fragment.mSavedViewState = null;
                            fragment.mSavedViewRegistryState = null;
                            break;
                    }
                } else {
                    switch (i3 - 1) {
                        case -1:
                            fragment.performDetach();
                            this.A03.A08(fragment, false);
                            fragment.mState = -1;
                            fragment.mHost = null;
                            fragment.mParentFragment = null;
                            fragment.mFragmentManager = null;
                            if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.A04.A06().A0C(fragment)) {
                                break;
                            } else {
                                fragment.initState();
                                break;
                            }
                            break;
                        case 0:
                            if (fragment.mBeingSaved) {
                                C07L c07l2 = this.A04;
                                String str2 = fragment.mWho;
                                HashMap map = c07l2.A02;
                                if (((Bundle) map.get(str2)) == null) {
                                    map.put(fragment.mWho, A02());
                                }
                            }
                            boolean zA0B = true;
                            if (fragment.mRemoving) {
                                boolean z2 = fragment.isInBackStack() ? false : true;
                                if (!z2) {
                                    C07L c07l3 = this.A04;
                                    if (!c07l3.A06().A0C(fragment)) {
                                        String str3 = fragment.mTargetWho;
                                        if (str3 != null && (fragmentA03 = c07l3.A03(str3)) != null && fragmentA03.mRetainInstance) {
                                            fragment.mTarget = fragmentA03;
                                        }
                                        fragment.mState = 0;
                                        break;
                                    }
                                } else if (!fragment.mBeingSaved) {
                                    this.A04.A02.remove(fragment.mWho);
                                }
                                AbstractC11930Wj abstractC11930Wj = fragment.mHost;
                                if (abstractC11930Wj instanceof ViewModelStoreOwner) {
                                    zA0B = this.A04.A06().A0B();
                                } else {
                                    Context context = abstractC11930Wj.A01;
                                    if (context instanceof Activity) {
                                        zA0B = !((Activity) context).isChangingConfigurations();
                                    }
                                }
                                if ((z2 && !fragment.mBeingSaved) || zA0B) {
                                    this.A04.A06().A08(fragment, false);
                                }
                                fragment.performDestroy();
                                this.A03.A07(fragment, false);
                                C07L c07l4 = this.A04;
                                Iterator it = c07l4.A07().iterator();
                                while (it.hasNext()) {
                                    C069408q c069408q2 = (C069408q) it.next();
                                    if (c069408q2 != null) {
                                        Fragment fragment3 = c069408q2.A02;
                                        if (fragment.mWho.equals(fragment3.mTargetWho)) {
                                            fragment3.mTarget = fragment;
                                            fragment3.mTargetWho = null;
                                        }
                                    }
                                }
                                String str4 = fragment.mTargetWho;
                                if (str4 != null) {
                                    fragment.mTarget = c07l4.A03(str4);
                                }
                                c07l4.A0H(this);
                                break;
                            }
                            break;
                        case 1:
                            A00();
                            fragment.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (fragment.mBeingSaved) {
                                this.A04.A02.put(fragment.mWho, A02());
                            } else if (fragment.mView != null && fragment.mSavedViewState == null) {
                                A01();
                            }
                            if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                AbstractC07570Bk.A04(this, AbstractC07570Bk.A02(viewGroup2, fragment.getParentFragmentManager()), C0RG.A00, C0RG.A0C);
                            }
                            fragment.mState = 3;
                            break;
                        case 4:
                            fragment.performStop();
                            this.A03.A0C(fragment, false);
                            break;
                        case 5:
                            i = 5;
                            fragment.mState = i;
                            break;
                        case 6:
                            fragment.performPause();
                            this.A03.A09(fragment, false);
                            break;
                    }
                }
                z = true;
            }
        } finally {
            this.A01 = false;
        }
    }

    public void A08(ClassLoader classLoader) {
        Fragment fragment = this.A02;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (fragment.mSavedFragmentState.getBundle("savedInstanceState") == null) {
                fragment.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
            }
            try {
                fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
                fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("viewRegistryState");
                FragmentState fragmentState = (FragmentState) fragment.mSavedFragmentState.getParcelable("state");
                if (fragmentState != null) {
                    fragment.mTargetWho = fragmentState.A05;
                    fragment.mTargetRequestCode = fragmentState.A03;
                    Boolean bool = fragment.mSavedUserVisibleHint;
                    if (bool != null) {
                        fragment.mUserVisibleHint = bool.booleanValue();
                        fragment.mSavedUserVisibleHint = null;
                    } else {
                        fragment.mUserVisibleHint = fragmentState.A0C;
                    }
                }
                if (fragment.mUserVisibleHint) {
                    return;
                }
                fragment.mDeferStart = true;
            } catch (BadParcelableException e) {
                throw new IllegalStateException(AnonymousClass001.A0Z(fragment, "Failed to restore view hierarchy state for fragment ", AnonymousClass001.A0k()), e);
            }
        }
    }

    public C069408q(Fragment fragment, C07N c07n, C07L c07l) {
        this.A03 = c07n;
        this.A04 = c07l;
        this.A02 = fragment;
    }

    public C069408q(Bundle bundle, Fragment fragment, C07N c07n, C07L c07l) {
        String str;
        this.A03 = c07n;
        this.A04 = c07l;
        this.A02 = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        if (fragment2 != null) {
            str = fragment2.mWho;
        } else {
            str = null;
        }
        fragment.mTargetWho = str;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }

    public C069408q(Bundle bundle, AbstractC11970Wn abstractC11970Wn, C07N c07n, C07L c07l, ClassLoader classLoader) {
        this.A03 = c07n;
        this.A04 = c07l;
        Fragment fragmentA00 = ((FragmentState) bundle.getParcelable("state")).A00(abstractC11970Wn, classLoader);
        this.A02 = fragmentA00;
        fragmentA00.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentA00.setArguments(bundle2);
    }
}
