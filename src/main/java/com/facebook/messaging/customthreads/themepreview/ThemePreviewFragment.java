package com.facebook.messaging.customthreads.themepreview;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import p000X.AbstractC069908w;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC43401vU;
import p000X.AbstractC48312Ay;
import p000X.AbstractC55342df;
import p000X.AnonymousClass001;
import p000X.C09Z;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C144736pJ;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27397CuK;
import p000X.C27713D0y;
import p000X.C28261DSh;
import p000X.C41681s6;
import p000X.C43411vV;
import p000X.C52082Sn;
import p000X.C93784aG;
import p000X.C9MT;
import p000X.CXQ;
import p000X.D0J;
import p000X.DF2;
import p000X.DG9;
import p000X.InterfaceC36401HRb;
import p000X.ViewOnClickListenerC27923DEw;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ThemePreviewFragment extends SlidingSheetDialogFragment {
    public static final C27397CuK A0C = new C27397CuK();
    public FbUserSession A00;
    public boolean A01;
    public View.OnClickListener A02;
    public LithoView A03;
    public boolean A04;
    public final C273418w A06 = AbstractC22354AkF.A0V(this);
    public final InterfaceC36401HRb A0B = C28261DSh.A00(this, 76);
    public final C273418w A07 = C273518x.A00(100075);
    public final C273418w A05 = C273518x.A00(82593);
    public final C273418w A08 = C273318u.A00(82604);
    public final C93784aG A0A = AbstractC22358AkJ.A0l();
    public final C273418w A09 = C273518x.A00(69525);

    public static final void A06(ThemePreviewFragment themePreviewFragment, ThreadKey threadKey, ThreadThemeInfo threadThemeInfo, String str, String str2, boolean z) {
        FbUserSession fbUserSessionA0L = C18P.A0L(themePreviewFragment);
        CXQ cxq = (CXQ) AbstractC165617oR.A0l(themePreviewFragment, 82602);
        Fragment fragment = themePreviewFragment.mParentFragment;
        if (fragment == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C0X0 parentFragmentManager = fragment.getParentFragmentManager();
        Context contextRequireContext = themePreviewFragment.requireContext();
        if (threadThemeInfo == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        cxq.A00(contextRequireContext, parentFragmentManager, fbUserSessionA0L, threadKey, threadThemeInfo, str, str2, z);
        themePreviewFragment.A10();
        if (themePreviewFragment.A04) {
            Context contextRequireContext2 = themePreviewFragment.requireContext();
            AbstractC22359AkK.A17(contextRequireContext2, fragment.requireView(), AbstractC165627oS.A0o(themePreviewFragment.A06), AbstractC22359AkK.A0g(contextRequireContext2), 2132034013);
        }
        if (fragment instanceof SlidingSheetDialogFragment) {
            AbstractC22352AkD.A1S(fragment);
        } else {
            if (!(fragment instanceof AbstractC48312Ay)) {
                return;
            }
            C09Z c09z = (C09Z) fragment;
            c09z.A10();
            Fragment fragment2 = c09z.mParentFragment;
            if (!(fragment2 instanceof SlidingSheetDialogFragment)) {
                return;
            }
            C09Z c09z2 = (C09Z) fragment2;
            c09z2.A10();
            fragment = c09z2.mParentFragment;
        }
        if (themePreviewFragment.A01) {
            C273418w.A0G(themePreviewFragment.A09);
            C27713D0y.A00(fragment);
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-907838768);
        super.onActivityCreated(bundle);
        Activity activityA1J = A1J();
        if (activityA1J == null || !activityA1J.isInMultiWindowMode()) {
            AbstractC55342df.A00(A1J(), 1);
        }
        C0DX.A08(1711902789, iA02);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(236089565);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(-1914394538, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        Window window;
        Window window2;
        int iA02 = C0DX.A02(-660263510);
        C24750yX.A0G(layoutInflater, 0);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setBackgroundDrawable(AbstractC22352AkD.A06(0));
        }
        Dialog dialog2 = this.mDialog;
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        this.A03 = AbstractC22360AkL.A0Q(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) bundle2.getParcelable("thread_theme_info");
            Bundle bundle3 = this.mArguments;
            if (bundle3 != null) {
                ThreadThemeInfo threadThemeInfo2 = (ThreadThemeInfo) bundle3.getParcelable("current_thread_theme_info");
                Bundle bundle4 = this.mArguments;
                if (bundle4 != null) {
                    ThreadKey threadKey = (ThreadKey) bundle4.getParcelable("thread_key");
                    Bundle bundle5 = this.mArguments;
                    if (bundle5 != null) {
                        ThreadSummary threadSummary = (ThreadSummary) bundle5.getParcelable("thread_summary");
                        Bundle bundle6 = this.mArguments;
                        if (bundle6 != null) {
                            boolean z = bundle6.getBoolean("enable_custom_theme_layout");
                            Bundle bundle7 = this.mArguments;
                            if (bundle7 != null) {
                                boolean z2 = bundle7.getBoolean("is_current_theme_deprecated");
                                Bundle bundle8 = this.mArguments;
                                if (bundle8 != null) {
                                    boolean z3 = bundle8.getBoolean("is_from_generated_theme_creation");
                                    Bundle bundle9 = this.mArguments;
                                    if (bundle9 != null) {
                                        boolean z4 = bundle9.getBoolean("has_available_ai_generated_theme");
                                        Bundle bundle10 = this.mArguments;
                                        if (bundle10 != null) {
                                            boolean z5 = bundle10.getBoolean("is_in_account_theme_picker_mode");
                                            Bundle bundle11 = this.mArguments;
                                            if (bundle11 != null) {
                                                String string = bundle11.getString("account_theme_picker_entrypoint");
                                                Bundle bundle12 = this.mArguments;
                                                if (bundle12 != null) {
                                                    boolean z6 = bundle12.getBoolean("is_animated_themes_enabled");
                                                    Bundle bundle13 = this.mArguments;
                                                    if (bundle13 != null) {
                                                        this.A01 = bundle13.getBoolean("should_also_close_parent_fragment");
                                                        Bundle bundle14 = this.mArguments;
                                                        if (bundle14 != null) {
                                                            this.A04 = bundle14.getBoolean("should_show_selection_toast");
                                                            this.A02 = new DF2(this, threadKey, threadSummary, threadThemeInfo, threadThemeInfo2, string, z5, z2, z3, z4);
                                                            ViewOnClickListenerC27923DEw viewOnClickListenerC27923DEw = new ViewOnClickListenerC27923DEw(threadThemeInfo, this, string, 0, z5);
                                                            Lifecycle lifecycle = getLifecycle();
                                                            FbUserSession fbUserSession = this.A00;
                                                            if (fbUserSession != null) {
                                                                DG9 dg9 = new DG9();
                                                                dg9.A00 = fbUserSession;
                                                                dg9.A02 = "theme_preview_player_id";
                                                                dg9.A01 = C273518x.A00(82605);
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                lifecycle.addObserver(dg9);
                                                                LithoView lithoView = this.A03;
                                                                String str = "lithoView";
                                                                if (lithoView != null) {
                                                                    FbUserSession fbUserSession2 = this.A00;
                                                                    if (fbUserSession2 != null) {
                                                                        C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
                                                                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A06);
                                                                        if (threadThemeInfo != null) {
                                                                            InterfaceC36401HRb interfaceC36401HRb = this.A0B;
                                                                            View.OnClickListener onClickListener = this.A02;
                                                                            if (onClickListener == null) {
                                                                                str = "onSelectedListener";
                                                                            } else {
                                                                                C18O.A1N(migColorSchemeA0o, 3, interfaceC36401HRb);
                                                                                C9MT c9mt = new C9MT();
                                                                                c9mt.A02 = fbUserSession2;
                                                                                c9mt.A03 = c41681s6A0O;
                                                                                c9mt.A05 = migColorSchemeA0o;
                                                                                c9mt.A08 = threadThemeInfo;
                                                                                c9mt.A06 = interfaceC36401HRb;
                                                                                c9mt.A01 = onClickListener;
                                                                                c9mt.A00 = viewOnClickListenerC27923DEw;
                                                                                c9mt.A0A = z;
                                                                                c9mt.A0C = z3;
                                                                                c9mt.A0B = z6;
                                                                                c9mt.A09 = "theme_preview_player_id";
                                                                                C52082Sn c52082Sn = new C52082Sn();
                                                                                c9mt.A04 = c52082Sn;
                                                                                c9mt.A07 = new C144736pJ(c52082Sn, 1);
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                lithoView.A11(c9mt);
                                                                                FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
                                                                                LithoView lithoView2 = this.A03;
                                                                                if (lithoView2 != null) {
                                                                                    frameLayoutA0K.addView(lithoView2);
                                                                                    C0DX.A08(-1860085500, iA02);
                                                                                    return frameLayoutA0K;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                                            i = -1506555204;
                                                                        }
                                                                    }
                                                                    C24750yX.A0O("fbUserSession");
                                                                }
                                                                C24750yX.A0O(str);
                                                            } else {
                                                                C24750yX.A0O("fbUserSession");
                                                            }
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                        i = -878337477;
                                                    } else {
                                                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                        i = 487793552;
                                                    }
                                                } else {
                                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                    i = 1434193659;
                                                }
                                            } else {
                                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                i = 807230657;
                                            }
                                        } else {
                                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                            i = -440948423;
                                        }
                                    } else {
                                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                        i = 1902062824;
                                    }
                                } else {
                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                    i = 1728081161;
                                }
                            } else {
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                i = 1938312936;
                            }
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i = 23090420;
                        }
                    } else {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i = -1953253364;
                    }
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 1823517356;
                }
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 157599855;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1949142053;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1419168159);
        super.onDestroy();
        Activity activityA1J = A1J();
        if (activityA1J == null || !activityA1J.isInMultiWindowMode()) {
            AbstractC55342df.A00(A1J(), 2);
        }
        C0DX.A08(366300165, iA02);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        String string;
        Long lValueOf;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) AbstractC069908w.A01(bundle2, ThreadThemeInfo.class, "thread_theme_info");
        Bundle bundle3 = this.mArguments;
        if (bundle3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        boolean z = bundle3.getBoolean("is_in_account_theme_picker_mode");
        Bundle bundle4 = this.mArguments;
        if (bundle4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String string2 = bundle4.getString("account_theme_picker_entrypoint");
        if (z) {
            AbstractC272018e.A05(69529);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            if (threadThemeInfo == null || (lValueOf = Long.valueOf(threadThemeInfo.A0S)) == null || (string = lValueOf.toString()) == null) {
                string = ConstantsKt.CAMERA_ID_FRONT;
            }
            D0J.A00(fbUserSession, "branded_chat_theme_preview", "impression", "theme", string2, C18O.A0x("theme", string));
        }
        Dialog dialog = this.mDialog;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        if (threadThemeInfo == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int i = threadThemeInfo.A0O;
        AbstractC43401vU.A03(window, i);
        C43411vV.A02(window, i);
    }
}
