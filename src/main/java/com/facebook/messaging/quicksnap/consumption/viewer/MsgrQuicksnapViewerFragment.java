package com.facebook.messaging.quicksnap.consumption.viewer;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.consumption.p060ui.util.MsgrQuicksnapSwipeDetectorOverlay;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AJ6;
import p000X.AbstractC12100Xa;
import p000X.AbstractC147176tm;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC18180ln;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC272018e;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC56454S8e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BSi;
import p000X.C0B9;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C137236bs;
import p000X.C146356sR;
import p000X.C146756t5;
import p000X.C146836tE;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C18P;
import p000X.C22411AlB;
import p000X.C22615AoZ;
import p000X.C22690Apq;
import p000X.C23073Awe;
import p000X.C23083Awo;
import p000X.C23179AyX;
import p000X.C23880BPh;
import p000X.C23934BRl;
import p000X.C24410BfL;
import p000X.C24750yX;
import p000X.C25068Bpx;
import p000X.C26982Cmk;
import p000X.C26983Cml;
import p000X.C26984Cmm;
import p000X.C26989Cmr;
import p000X.C26990Cms;
import p000X.C27161Cps;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27542Cx3;
import p000X.C27788D4f;
import p000X.C27844D9j;
import p000X.C29445Dsk;
import p000X.C29672DwR;
import p000X.C29931Lm;
import p000X.C35811gf;
import p000X.C41681s6;
import p000X.C49332Fj;
import p000X.C4MP;
import p000X.C90W;
import p000X.C93774aF;
import p000X.C93814aK;
import p000X.CJ1;
import p000X.CNa;
import p000X.CW0;
import p000X.D2V;
import p000X.DG1;
import p000X.DW7;
import p000X.DXC;
import p000X.De6;
import p000X.De7;
import p000X.De8;
import p000X.E19;
import p000X.E1A;
import p000X.E53;
import p000X.E55;
import p000X.EnumC26015CNp;
import p000X.EnumC26021CNv;
import p000X.HTL;
import p000X.HU6;
import p000X.InterfaceC44526Ky8;
import p000X.RunnableC28755DgG;
import p000X.S3Y;
import p000X.TNG;
import p000X.UAz;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC27931DFe;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MsgrQuicksnapViewerFragment extends SlidingSheetFullScreenDialogFragment implements InterfaceC44526Ky8 {
    public int A00;
    public LithoView A01;
    public LithoView A02;
    public C27542Cx3 A03;
    public C23179AyX A04;
    public C27161Cps A05;
    public S3Y A06;
    public FbFrameLayout A07;
    public HU6 A08;
    public LithoView A09;
    public MsgrQuicksnapSwipeDetectorOverlay A0A;
    public String A0B;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C26983Cml A0N;
    public final C0K4 A0P;
    public final C0K4 A0O = AnonymousClass016.A01(C29445Dsk.A00);
    public final C273418w A0D = AbstractC22354AkF.A0V(this);
    public final C273418w A0E = AbstractC22354AkF.A0W(this);
    public final C273418w A0H = C273318u.A00(49152);
    public final FbUserSession A0C = C18P.A0L(this);

    public MsgrQuicksnapViewerFragment() {
        C29672DwR c29672DwRA00 = C29672DwR.A00(this, 36);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C29672DwR.A00(C29672DwR.A00(this, 39), 40));
        this.A0P = AbstractC22352AkD.A0C(C29672DwR.A00(c0k4A00, 41), c29672DwRA00, new C90W(0, null, c0k4A00), AbstractC93734aB.A1G(C23083Awo.class));
        this.A0J = C273318u.A00(621);
        this.A0F = C273318u.A02(this, 65696);
        this.A0I = C273318u.A00(616);
        this.A0G = C273318u.A00(82751);
        this.A0L = C273318u.A00(82755);
        this.A0B = "";
        this.A0K = C273318u.A00(82754);
        this.A0M = C273318u.A00(65538);
        this.A00 = -1;
        this.A0N = new C26983Cml(this);
    }

    public static final C24410BfL A06(MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment, boolean z) {
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(msgrQuicksnapViewerFragment.A0E);
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(msgrQuicksnapViewerFragment, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        C22690Apq c22690ApqA01 = C22690Apq.A01(msgrQuicksnapViewerFragment, 24);
        C24750yX.A0G(migColorSchemeA0o, 1);
        C24410BfL c24410BfL = new C24410BfL();
        c24410BfL.A00 = migColorSchemeA0o;
        c24410BfL.A01 = c22615AoZA0w;
        c24410BfL.A02 = c22690ApqA01;
        c24410BfL.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24410BfL;
    }

    public static final C23880BPh A08(C23934BRl c23934BRl) throws NumberFormatException {
        MsgrQuicksnapMedia msgrQuicksnapMedia;
        String str;
        String str2 = c23934BRl.A04;
        long j = Long.parseLong(str2);
        BSi bSi = (BSi) AbstractC12100Xa.A0V(c23934BRl.A06);
        if (bSi != null && (msgrQuicksnapMedia = (MsgrQuicksnapMedia) bSi.A01) != null && (str = msgrQuicksnapMedia.A02) != null) {
            Long.parseLong(str);
        }
        C24750yX.A0G(str2, 3);
        C23880BPh c23880BPh = new C23880BPh();
        c23880BPh.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23880BPh;
    }

    public static final void A09(ViewPager2 viewPager2, MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment) {
        int i = viewPager2.A00 + 1;
        C23179AyX c23179AyX = msgrQuicksnapViewerFragment.A04;
        if (c23179AyX != null) {
            if (i >= c23179AyX.getItemCount() || !viewPager2.A0B) {
                return;
            }
            C23179AyX c23179AyX2 = msgrQuicksnapViewerFragment.A04;
            if (c23179AyX2 != null) {
                C23934BRl c23934BRl = (C23934BRl) ((AbstractC56454S8e) c23179AyX2).A00.A02.get(viewPager2.A00);
                C27844D9j c27844D9j = (C27844D9j) C273418w.A0D(msgrQuicksnapViewerFragment.A0K);
                C24750yX.A0F(c23934BRl);
                C27844D9j.A02(null, CNa.QUICKSNAP_VIEWER, EnumC26021CNv.QUICKSNAP_VIEWER, EnumC26015CNp.QUICKSNAP, c27844D9j, A08(c23934BRl));
                viewPager2.A04(i, true);
                return;
            }
        }
        C24750yX.A0O("adapter");
        throw C0RU.createAndThrow();
    }

    public static final void A0A(MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment, C23934BRl c23934BRl) {
        String str;
        C0K4 c0k4 = msgrQuicksnapViewerFragment.A0P;
        C23083Awo c23083Awo = (C23083Awo) c0k4.getValue();
        C24750yX.A0G(c23934BRl, 0);
        Iterator it = c23934BRl.A06.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = "";
                break;
            }
            str = ((BSi) it.next()).A03;
            C24750yX.A0G(str, 0);
            if (!c23083Awo.A0A.contains(str)) {
                break;
            }
        }
        Object obj = ((C23083Awo) c0k4.getValue()).A09;
        if (obj == null) {
            List list = D2V.A00;
            obj = list.get(Math.abs(str.hashCode()) % list.size());
        }
        LithoView lithoView = msgrQuicksnapViewerFragment.A09;
        if (lithoView != null) {
            String str2 = c23934BRl.A04;
            CJ1 cj1 = c23934BRl.A01;
            Map mapA10 = AbstractC165637oT.A10("emoji_placeholder_4", obj, C18N.A17("emoji_placeholder_1", "\u1f602"), C18N.A17("emoji_placeholder_2", "\u2764\ufe0f"), C18N.A17("emoji_placeholder_3", "\u1f60d"));
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(msgrQuicksnapViewerFragment.A0E);
            E55 e55 = new E55(5, c23934BRl, msgrQuicksnapViewerFragment);
            E53 e53 = new E53(1, c23934BRl, msgrQuicksnapViewerFragment);
            C29672DwR c29672DwRA00 = C29672DwR.A00(msgrQuicksnapViewerFragment, 42);
            C24750yX.A0H(cj1, 1, str2);
            C24750yX.A0G(migColorSchemeA0o, 5);
            C25068Bpx c25068Bpx = new C25068Bpx();
            c25068Bpx.A00 = cj1;
            c25068Bpx.A02 = str2;
            c25068Bpx.A03 = str;
            c25068Bpx.A04 = mapA10;
            c25068Bpx.A01 = migColorSchemeA0o;
            c25068Bpx.A07 = e55;
            c25068Bpx.A06 = e53;
            c25068Bpx.A05 = c29672DwRA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c25068Bpx);
        }
    }

    public static final void A0B(MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment, C23934BRl c23934BRl) {
        String str;
        String str2;
        View view;
        HU6 hu6 = msgrQuicksnapViewerFragment.A08;
        if (hu6 == null) {
            C24750yX.A0O("softKeyboardStateHelper");
            throw C0RU.createAndThrow();
        }
        if (hu6.A00.get() && (view = msgrQuicksnapViewerFragment.mView) != null) {
            AbstractC22363AkO.A10(view);
        }
        String str3 = c23934BRl.A04;
        msgrQuicksnapViewerFragment.A0B = str3;
        if (str3.length() == 0) {
            LithoView lithoView = msgrQuicksnapViewerFragment.A02;
            if (lithoView != null) {
                lithoView.setVisibility(4);
                return;
            }
            return;
        }
        C23083Awo c23083Awo = (C23083Awo) msgrQuicksnapViewerFragment.A0P.getValue();
        List list = c23934BRl.A06;
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                BSi bSi = (BSi) it.next();
                str2 = bSi.A03;
                C24750yX.A0G(str2, 0);
                if (!c23083Awo.A0A.contains(str2)) {
                    str = ((MsgrQuicksnapMedia) bSi.A01).A03;
                    String str4 = ((MsgrQuicksnapMedia) ((BSi) AbstractC12100Xa.A0U(list)).A01).A02;
                    if (str4 != null) {
                        AbstractC18180ln.A0g(str4);
                    }
                }
            } else {
                LithoView lithoView2 = msgrQuicksnapViewerFragment.A02;
                if (lithoView2 != null) {
                    lithoView2.setVisibility(4);
                }
                str = "";
                str2 = "";
            }
        }
        LithoView lithoView3 = msgrQuicksnapViewerFragment.A02;
        if (lithoView3 != null) {
            ThreadKey threadKey = c23934BRl.A00;
            lithoView3.setVisibility(threadKey != null ? 0 : 4);
            FbUserSession fbUserSession = msgrQuicksnapViewerFragment.A0C;
            Context contextRequireContext = msgrQuicksnapViewerFragment.requireContext();
            C137236bs c137236bs = new C137236bs(msgrQuicksnapViewerFragment.requireContext());
            String str5 = msgrQuicksnapViewerFragment.A0B;
            String str6 = c23934BRl.A05;
            C27844D9j c27844D9j = (C27844D9j) C273418w.A0D(msgrQuicksnapViewerFragment.A0K);
            C26984Cmm c26984Cmm = new C26984Cmm(msgrQuicksnapViewerFragment);
            C29672DwR c29672DwRA00 = C29672DwR.A00(msgrQuicksnapViewerFragment, 43);
            C24750yX.A0G(fbUserSession, 1);
            AbstractC93764aE.A14(str5, str, str2);
            AbstractC165617oR.A1V(str6, 10, c27844D9j);
            CW0 cw0 = new CW0();
            cw0.A01 = fbUserSession;
            cw0.A00 = contextRequireContext;
            cw0.A07 = c137236bs;
            cw0.A03 = lithoView3;
            cw0.A08 = str5;
            cw0.A06 = c27844D9j;
            cw0.A04 = threadKey;
            cw0.A05 = c26984Cmm;
            cw0.A09 = c29672DwRA00;
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C22690Apq.A01(cw0, 21));
            cw0.A02 = c49332FjA0b;
            if (threadKey != null) {
                C146836tE c146836tEA0p = AbstractC22354AkF.A0p(c137236bs);
                DXC dxc = new DXC();
                dxc.A01 = fbUserSession;
                dxc.A00 = contextRequireContext;
                dxc.A05 = lithoView3;
                dxc.A06 = threadKey;
                dxc.A04 = c49332FjA0b;
                dxc.A0C = str;
                dxc.A0D = str2;
                dxc.A0B = str3;
                dxc.A0E = str6;
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextRequireContext);
                dxc.A03 = c41681s6A0L;
                C146356sR c146356sR = new C146356sR(c41681s6A0L);
                dxc.A09 = c146356sR;
                C146756t5 c146756t5 = (C146756t5) C273418w.A0D(C273318u.A01(contextRequireContext, 81960));
                Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                dxc.A0A = AbstractC147176tm.A00(c146756t5.AWX(C35811gf.A02(), null, null, null, 1, 0));
                dxc.A02 = C273318u.A01(contextRequireContext, 82801);
                dxc.A07 = Capabilities.A02;
                AJ6 aj6 = new AJ6();
                aj6.A00 = fbUserSession;
                aj6.A02 = lithoView3;
                aj6.A03 = c146356sR;
                aj6.A01 = c49332FjA0b;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                dxc.A08 = aj6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c146836tEA0p.A02 = dxc;
                c146836tEA0p.A00(contextRequireContext);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
    }

    public static final void A0C(MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment, boolean z) {
        ViewPager2 viewPager2;
        ViewGroup viewGroup;
        long j;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        Iterator it = ((C26990Cms) C273418w.A0D(msgrQuicksnapViewerFragment.A0L)).A00.iterator();
        if (z) {
            while (it.hasNext()) {
                ((C26982Cmk) it.next()).A00.A05(E1A.A00);
            }
        } else {
            while (it.hasNext()) {
                ((C26982Cmk) it.next()).A00.A05(E19.A00);
            }
        }
        View view = msgrQuicksnapViewerFragment.mView;
        if (view != null) {
            viewPager2 = (ViewPager2) view.findViewById(R.id._name_removed__res_0x7f0b1284);
            if (viewPager2 != null) {
                viewPager2.A0B = !z;
                viewPager2.A09.A00();
            }
        } else {
            viewPager2 = null;
        }
        View view2 = msgrQuicksnapViewerFragment.mView;
        View viewFindViewById = view2 != null ? view2.findViewById(R.id._name_removed__res_0x7f0b14b7) : null;
        View view3 = msgrQuicksnapViewerFragment.mView;
        View viewFindViewById2 = view3 != null ? view3.findViewById(R.id._name_removed__res_0x7f0b1292) : null;
        if (viewPager2 != null) {
            View childAt = viewPager2.getChildAt(0);
            if (!(childAt instanceof RecyclerView) || (viewGroup = (ViewGroup) childAt) == null) {
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = viewGroup.getChildAt(i);
                int iA04 = RecyclerView.A04(childAt2);
                if (iA04 != -1) {
                    Iterator itA0z = AbstractC22356AkH.A0z(new View[]{viewFindViewById, viewFindViewById2});
                    if (z) {
                        while (itA0z.hasNext()) {
                            View view4 = (View) itA0z.next();
                            if (view4 != null && (viewPropertyAnimatorAnimate = view4.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration2 = viewPropertyAnimatorAlpha.setDuration(1L)) != null && (viewPropertyAnimatorWithEndAction = duration2.withEndAction(new De6(view4))) != null) {
                                viewPropertyAnimatorWithEndAction.start();
                            }
                        }
                    } else {
                        while (itA0z.hasNext()) {
                            View view5 = (View) itA0z.next();
                            if (view5 != null) {
                                view5.setVisibility(0);
                                view5.setAlpha(0.0f);
                                AbstractC22354AkF.A16(view5.animate().alpha(1.0f).setDuration(800L), new De7(view5));
                            }
                            childAt2.requestLayout();
                        }
                    }
                    if (iA04 == viewPager2.A00) {
                        j = 800;
                        childAt2.setVisibility(0);
                        childAt2.setAlpha(1.0f);
                        if (z) {
                        }
                    } else if (z) {
                        duration = childAt2.animate().alpha(0.0f).setDuration(800L).withEndAction(new De8(childAt2));
                        duration.start();
                    } else {
                        j = 800;
                        childAt2.setVisibility(0);
                        childAt2.setAlpha(0.0f);
                    }
                    duration = childAt2.animate().alpha(1.0f).setDuration(j);
                    duration.start();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0D(MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment, boolean z) {
        boolean z2;
        if (msgrQuicksnapViewerFragment.isAdded()) {
            z2 = AbstractC165607oQ.A1a(AbstractC22353AkE.A11(msgrQuicksnapViewerFragment.getChildFragmentManager())) ? false : true;
        }
        if (!z && !z2) {
            Iterator it = ((C26989Cmr) C273418w.A0D(msgrQuicksnapViewerFragment.A0G)).A00.iterator();
            while (it.hasNext()) {
                ((TNG) it.next()).A03();
            }
            return;
        }
        for (TNG tng : ((C26989Cmr) C273418w.A0D(msgrQuicksnapViewerFragment.A0G)).A00) {
            UAz uAz = tng.A06;
            if (uAz.isRunning()) {
                tng.A00 = false;
                uAz.pause();
            }
        }
    }

    @Override // p000X.AbstractC48312Ay
    public boolean A1O() {
        return true;
    }

    @Override // p000X.AbstractC48312Ay
    public boolean A1P() {
        return true;
    }

    @Override // p000X.AbstractC48312Ay
    public boolean A1Q() {
        return true;
    }

    @Override // p000X.InterfaceC44526Ky8
    public void CYw() {
        HU6 hu6 = this.A08;
        if (hu6 == null) {
            C24750yX.A0O("softKeyboardStateHelper");
            throw C0RU.createAndThrow();
        }
        if (!hu6.A00.get()) {
            A0z();
            return;
        }
        View view = this.mView;
        if (view != null) {
            AbstractC22363AkO.A10(view);
        }
    }

    @Override // p000X.InterfaceC44526Ky8
    public void CYy() {
        ViewPager2 viewPager2;
        Context context;
        View view = this.mView;
        Object systemService = null;
        if (view == null || (viewPager2 = (ViewPager2) view.findViewById(R.id._name_removed__res_0x7f0b1284)) == null) {
            return;
        }
        C23179AyX c23179AyX = this.A04;
        if (c23179AyX == null) {
            C24750yX.A0O("adapter");
            throw C0RU.createAndThrow();
        }
        if (((C23934BRl) ((AbstractC56454S8e) c23179AyX).A00.A02.get(viewPager2.A00)).A00 != null) {
            View view2 = this.mView;
            if (view2 != null && (context = view2.getContext()) != null) {
                systemService = context.getSystemService("input_method");
            }
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            LithoView lithoView = this.A02;
            if (lithoView != null) {
                lithoView.requestFocus();
            }
            LithoView lithoView2 = this.A02;
            if (lithoView2 != null) {
                lithoView2.post(new RunnableC28755DgG(inputMethodManager, this));
            }
            A0C(this, true);
        }
    }

    @Override // p000X.InterfaceC44526Ky8
    public void CZC() {
        View view;
        HU6 hu6 = this.A08;
        if (hu6 == null) {
            C24750yX.A0O("softKeyboardStateHelper");
            throw C0RU.createAndThrow();
        }
        if (!hu6.A00.get() || (view = this.mView) == null) {
            return;
        }
        AbstractC22363AkO.A10(view);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-2040329016);
        super.onCreate(bundle);
        C0K4 c0k4 = this.A0P;
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(c0k4);
        AbstractC42681u7.A02(null, null, new C22411AlB(viewModelA0J, null, 3), ViewModelKt.getViewModelScope(viewModelA0J), 3);
        C23083Awo c23083Awo = (C23083Awo) c0k4.getValue();
        C273418w.A0G(c23083Awo.A05);
        FbUserSession fbUserSession = c23083Awo.A00;
        C24750yX.A0G(fbUserSession, 1);
        ((C27788D4f) AbstractC93734aB.A0L(fbUserSession, 82734).get()).A02();
        getChildFragmentManager().A1I(new C23073Awe(this, 9), false);
        C0DX.A08(-705003133, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Window window2;
        int iA02 = C0DX.A02(1568514639);
        C24750yX.A0G(layoutInflater, 0);
        C93814aK c93814aKA00 = ((C186188pa) C273418w.A0D(this.A0M)).A00(requireContext());
        this.A00 = c93814aKA00.A01();
        c93814aKA00.A05(1);
        c93814aKA00.A02();
        Dialog dialog = this.mDialog;
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.addFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        }
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e04f2, viewGroup, false);
        this.A01 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b1507);
        View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b1344);
        C0M4 c0m4 = this.A0E.A00;
        AbstractC22364AkP.A0q(viewFindViewById, c0m4);
        Dialog dialog2 = this.mDialog;
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            ((C93774aF) C273418w.A0D(this.A0H)).A02(window, AbstractC22354AkF.A0i(c0m4));
        }
        MsgrQuicksnapSwipeDetectorOverlay msgrQuicksnapSwipeDetectorOverlay = (MsgrQuicksnapSwipeDetectorOverlay) viewInflate.findViewById(R.id._name_removed__res_0x7f0b15f6);
        this.A0A = msgrQuicksnapSwipeDetectorOverlay;
        if (msgrQuicksnapSwipeDetectorOverlay != null) {
            msgrQuicksnapSwipeDetectorOverlay.A00 = this;
        }
        AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0051).A11(A06(this, false));
        this.A09 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b1292);
        this.A07 = (FbFrameLayout) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1290);
        this.A02 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b12e2);
        S3Y s3y = new S3Y(requireContext());
        this.A06 = s3y;
        FbFrameLayout fbFrameLayout = this.A07;
        if (fbFrameLayout != null) {
            fbFrameLayout.addView(s3y);
        }
        this.A05 = ((HTL) C273418w.A0D(this.A0I)).A0s(this.A06);
        S3Y s3y2 = this.A06;
        if (s3y2 != null) {
            s3y2.A03(false);
        }
        C0DX.A08(-1463072332, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1400703453);
        super.onDestroy();
        C27542Cx3 c27542Cx3 = this.A03;
        if (c27542Cx3 != null) {
            c27542Cx3.A00 = false;
        }
        this.A0A = null;
        this.A03 = null;
        this.A09 = null;
        this.A07 = null;
        this.A05 = null;
        this.A02 = null;
        this.A01 = null;
        HU6 hu6 = this.A08;
        if (hu6 == null) {
            C24750yX.A0O("softKeyboardStateHelper");
            throw C0RU.createAndThrow();
        }
        hu6.A03();
        C23083Awo c23083Awo = (C23083Awo) this.A0P.getValue();
        FbUserSession fbUserSession = this.A0C;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC272018e.A0F((C4MP) C273418w.A0D(c23083Awo.A07));
        try {
            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 82734);
            AbstractC272018e.A0D();
            Object obj = c29931LmA0L.get();
            Integer num = C0RG.A00;
            C22411AlB.A0G(obj, null, AbstractC43031uk.A06(num), 15);
            AbstractC272018e.A0F((C4MP) C273418w.A0D(c23083Awo.A08));
            C29931Lm c29931Lm = new C29931Lm(fbUserSession, 82734);
            AbstractC272018e.A0D();
            C22411AlB.A0G(c29931Lm.get(), null, AbstractC43031uk.A06(num), 16);
            C0DX.A08(-79686926, iA02);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Window window;
        int iA02 = C0DX.A02(1123497901);
        super.onDestroyView();
        C93814aK c93814aKA00 = ((C186188pa) C273418w.A0D(this.A0M)).A00(requireContext());
        c93814aKA00.A05(this.A00);
        c93814aKA00.A05(-1);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.clearFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        }
        C0DX.A08(1932458731, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-581872395);
        super.onPause();
        A0D(this, true);
        C0DX.A08(-1360388461, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1729742704);
        super.onResume();
        A0D(this, false);
        C0DX.A08(-1472174828, iA02);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View viewFindViewById;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        MsgrQuicksnapSwipeDetectorOverlay msgrQuicksnapSwipeDetectorOverlay = this.A0A;
        if (msgrQuicksnapSwipeDetectorOverlay == null) {
            throw AnonymousClass001.A0O();
        }
        C0B9.A00(msgrQuicksnapSwipeDetectorOverlay, new DG1(this, 5));
        View view2 = this.mView;
        if (view2 == null || (viewFindViewById = view2.findViewById(R.id._name_removed__res_0x7f0b0277)) == null) {
            throw AnonymousClass001.A0O();
        }
        viewFindViewById.setBackgroundColor(AbstractC165627oS.A0o(this.A0D).Aqa());
        HU6 hu6 = new HU6(view);
        this.A08 = hu6;
        DW7.A00(hu6, this, 6);
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC27931DFe(view, this, 2));
    }
}
