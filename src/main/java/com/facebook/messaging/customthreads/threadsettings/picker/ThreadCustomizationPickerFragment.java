package com.facebook.messaging.customthreads.threadsettings.picker;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.litho.LithoView;
import com.facebook.messaging.customthreads.threadsettings.picker.ThreadCustomizationPickerFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC56223RyW;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.AnonymousClass330;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C113045Rr;
import p000X.C113965Wh;
import p000X.C113975Wi;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C202489j2;
import p000X.C22395Akv;
import p000X.C24750yX;
import p000X.C25185Brq;
import p000X.C25473BxB;
import p000X.C27117Cp9;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27533Cwp;
import p000X.C27596CyH;
import p000X.C28274DSu;
import p000X.C33749Fuy;
import p000X.C3IN;
import p000X.C41681s6;
import p000X.CJO;
import p000X.E9N;
import p000X.E9O;
import p000X.ECN;
import p000X.EnumC680338f;
import p000X.InterfaceC162157iH;
import p000X.InterfaceC76673fl;
import p000X.InterfaceC90234Iy;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class ThreadCustomizationPickerFragment extends SlidingSheetDialogFragment {
    public FbUserSession A00;
    public C0M4 A02;
    public LithoView A03;
    public C113965Wh A04;
    public E9O A06;
    public ThreadKey A07;
    public ThreadSummary A08;
    public C27596CyH A09;
    public MigColorScheme A0A;
    public C113975Wi A0C;
    public C33749Fuy A0D;
    public C202489j2 A0E;
    public EnumC680338f A0F;
    public final C273418w A0H = C273518x.A00(100075);
    public ImmutableList A0B = C18N.A0c();
    public CJO A05 = CJO.A04;
    public TriState A01 = TriState.NO;
    public final Handler A0G = AnonymousClass001.A09();

    public static final C1GB A06(C41681s6 c41681s6, ThreadCustomizationPickerFragment threadCustomizationPickerFragment, CJO cjo, MigColorScheme migColorScheme, ImmutableList immutableList) {
        ImmutableMap immutableMap;
        threadCustomizationPickerFragment.A05 = cjo;
        threadCustomizationPickerFragment.A0B = immutableList;
        ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) threadCustomizationPickerFragment.requireArguments().getParcelable(AbstractC93724aA.A00(1642));
        boolean z = false;
        if (threadThemeInfo != null && threadThemeInfo.A0T != -1) {
            if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
                z = true;
            } else {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    if (((ThreadThemeInfo) it.next()).A0S == threadThemeInfo.A0S) {
                        break;
                    }
                }
                z = true;
            }
        }
        ThreadSummary threadSummary = threadCustomizationPickerFragment.A08;
        if (threadSummary == null || (immutableMap = threadSummary.A1J) == null) {
            immutableMap = RegularImmutableMap.A03;
            C24750yX.A0C(immutableMap);
        }
        EnumC680338f enumC680338f = threadCustomizationPickerFragment.A0F;
        String str = "pickerType";
        if (enumC680338f != null) {
            EnumC680338f enumC680338f2 = EnumC680338f.A04;
            String strA00 = AbstractC56223RyW.A00(46);
            if (enumC680338f == enumC680338f2 || enumC680338f == EnumC680338f.A02) {
                FbUserSession fbUserSession = threadCustomizationPickerFragment.A00;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ThreadCustomization threadCustomization = (ThreadCustomization) threadCustomizationPickerFragment.requireArguments().getParcelable(strA00);
                C27596CyH c27596CyH = threadCustomizationPickerFragment.A09;
                E9O e9o = threadCustomizationPickerFragment.A06;
                EnumC680338f enumC680338f3 = threadCustomizationPickerFragment.A0F;
                if (enumC680338f3 != null) {
                    boolean zA1W = C18O.A1W(enumC680338f3, EnumC680338f.A02);
                    TriState triState = threadCustomizationPickerFragment.A01;
                    C24750yX.A0G(triState, 9);
                    C25185Brq c25185Brq = new C25185Brq();
                    c25185Brq.A02 = c41681s6;
                    c25185Brq.A00 = fbUserSession;
                    c25185Brq.A06 = migColorScheme;
                    c25185Brq.A07 = threadThemeInfo;
                    c25185Brq.A04 = threadCustomization;
                    c25185Brq.A05 = c27596CyH;
                    c25185Brq.A03 = e9o;
                    c25185Brq.A08 = zA1W;
                    c25185Brq.A01 = triState;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c25185Brq;
                }
            } else {
                C25473BxB c25473BxB = new C25473BxB();
                AnonymousClass330 anonymousClass330 = new AnonymousClass330(c25473BxB, c41681s6, 0, 0);
                anonymousClass330.A03 = new String[]{"colorList", "colorScheme", "colorsLoadingState", "fbUserSession", "isCurrentThemeExpired", "listener", "themePayloadMap", "threadCustomization", "threadThemeInfo"};
                BitSet bitSet = new BitSet(9);
                anonymousClass330.A02 = bitSet;
                anonymousClass330.A01 = c25473BxB;
                anonymousClass330.A00 = c41681s6;
                bitSet.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25473BxB.A02 = cjo;
                bitSet.set(2);
                c25473BxB.A07 = immutableList;
                bitSet.set(0);
                c25473BxB.A05 = migColorScheme;
                bitSet.set(1);
                FbUserSession fbUserSession2 = threadCustomizationPickerFragment.A00;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c25473BxB.A00 = fbUserSession2;
                bitSet.set(3);
                c25473BxB.A01 = new C27533Cwp(threadCustomizationPickerFragment, migColorScheme, threadThemeInfo, z);
                bitSet.set(5);
                ThreadCustomization threadCustomization2 = (ThreadCustomization) threadCustomizationPickerFragment.requireArguments().getParcelable(strA00);
                C25473BxB c25473BxB2 = anonymousClass330.A01;
                c25473BxB2.A04 = threadCustomization2;
                BitSet bitSet2 = anonymousClass330.A02;
                bitSet2.set(7);
                c25473BxB2.A06 = threadThemeInfo;
                bitSet2.set(8);
                c25473BxB2.A09 = z;
                bitSet2.set(4);
                EnumC680338f enumC680338f4 = threadCustomizationPickerFragment.A0F;
                if (enumC680338f4 != null) {
                    c25473BxB2.A03 = enumC680338f4;
                    c25473BxB2.A08 = immutableMap;
                    bitSet2.set(6);
                    C0M4 c0m4 = threadCustomizationPickerFragment.A02;
                    if (c0m4 != null) {
                        c0m4.get();
                        anonymousClass330.A01.A0A = true;
                        AbstractC88894Cm.A05(anonymousClass330.A02, anonymousClass330.A03, 9);
                        anonymousClass330.A0D();
                        C25473BxB c25473BxB3 = anonymousClass330.A01;
                        C24750yX.A0F(c25473BxB3);
                        return c25473BxB3;
                    }
                    str = "customThemesGatingUtil";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A08(C41681s6 c41681s6, ThreadCustomizationPickerFragment threadCustomizationPickerFragment) {
        C272118f.A01(67424);
        if (threadCustomizationPickerFragment.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (!C18N.A1X(C1CO.A08(), 36315885526002014L)) {
            C0M4 c0m4 = threadCustomizationPickerFragment.A02;
            if (c0m4 == null) {
                C24750yX.A0O("customThemesGatingUtil");
                throw C0RU.createAndThrow();
            }
            c0m4.get();
        }
        C3IN c3in = (C3IN) C18N.A0n(threadCustomizationPickerFragment.requireContext(), 82600);
        FbUserSession fbUserSession = threadCustomizationPickerFragment.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C27117Cp9 c27117Cp9 = new C27117Cp9(c41681s6, threadCustomizationPickerFragment);
        ThreadKey threadKey = threadCustomizationPickerFragment.A07;
        InterfaceC76673fl interfaceC76673fl = c3in.A00.A00.A00;
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession2 = C19p.A07;
        ((C113045Rr) AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A06((InterfaceC90234Iy) c271918d.get()), 66234)).A01(new C28274DSu(fbUserSession, c27117Cp9, threadKey, c3in));
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        MigColorScheme migColorSchemeA0T;
        ThreadKey threadKey;
        int iA02 = C0DX.A02(-64864844);
        super.onCreate(bundle);
        this.A0E = (C202489j2) AbstractC272018e.A05(67881);
        this.A0D = (C33749Fuy) AbstractC272018e.A05(100325);
        this.A04 = (C113965Wh) AbstractC272018e.A05(67373);
        this.A02 = C273518x.A00(66149);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A0C = (C113975Wi) AbstractC29061Hl.A06(fbUserSessionA0L, 67754);
        this.A00 = fbUserSessionA0L;
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (migColorSchemeA0T = (MigColorScheme) bundle2.getParcelable(AbstractC93724aA.A00(70))) == null) {
            migColorSchemeA0T = C18P.A0T(requireContext());
        }
        this.A0A = migColorSchemeA0T;
        Bundle bundle3 = this.mArguments;
        if (bundle3 == null || (threadKey = (ThreadKey) bundle3.getParcelable("thread_key")) == null) {
            threadKey = null;
        } else {
            ((E9N) C272118f.A01(65894)).AU7(threadKey).observe(this, new ECN(new C22395Akv(this, 3), 0));
        }
        this.A07 = threadKey;
        C0DX.A08(-2002702702, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        Window window;
        int iA02 = C0DX.A02(1695623469);
        C24750yX.A0G(layoutInflater, 0);
        if (this.mArguments == null) {
            IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("Please use newInstance() to create");
            C0DX.A08(-250575175, iA02);
            throw illegalStateExceptionA0P;
        }
        this.A0F = ((bundle == null || (string = bundle.getString("picker_type")) == null) && (string = requireArguments().getString("picker_type")) == null) ? EnumC680338f.A03 : EnumC680338f.valueOf(string);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        C113975Wi c113975Wi = this.A0C;
        String str = "avatarHotLikeController";
        if (c113975Wi != null) {
            if (c113975Wi.A01()) {
                this.A01 = TriState.UNSET;
            }
            final C41681s6 c41681s6 = new C41681s6(layoutInflater.getContext());
            LithoView lithoView = new LithoView(c41681s6, (AttributeSet) null);
            CJO cjo = CJO.A04;
            ImmutableList immutableListA0c = C18N.A0c();
            MigColorScheme migColorScheme = this.A0A;
            if (migColorScheme == null) {
                str = "colorScheme";
            } else {
                lithoView.A10(A06(c41681s6, this, cjo, migColorScheme, immutableListA0c));
                this.A03 = lithoView;
                C113975Wi c113975Wi2 = this.A0C;
                if (c113975Wi2 != null) {
                    if (c113975Wi2.A01()) {
                        FbUserSession fbUserSession = this.A00;
                        if (fbUserSession == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ((AvatarConfigRepository) C1C7.A05(fbUserSession, 67685)).A02(new InterfaceC162157iH() { // from class: X.3Pt
                            @Override // p000X.InterfaceC162157iH
                            public void CYE(boolean z) {
                                final ThreadCustomizationPickerFragment threadCustomizationPickerFragment = this;
                                threadCustomizationPickerFragment.A01 = TriState.valueOf(z);
                                Handler handler = threadCustomizationPickerFragment.A0G;
                                final C41681s6 c41681s62 = c41681s6;
                                handler.post(new Runnable() { // from class: X.3Xw
                                    public static final String __redex_internal_original_name = "ThreadCustomizationPickerFragment$fetchAvatarStatus$1$onSuccess$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ThreadCustomizationPickerFragment.A08(c41681s62, threadCustomizationPickerFragment);
                                    }
                                });
                            }
                        });
                    } else {
                        A08(c41681s6, this);
                    }
                    LithoView lithoView2 = this.A03;
                    C0DX.A08(411294496, iA02);
                    return lithoView2;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        EnumC680338f enumC680338f = this.A0F;
        if (enumC680338f == null) {
            C24750yX.A0O("pickerType");
            throw C0RU.createAndThrow();
        }
        bundle.putString("picker_type", enumC680338f.name());
    }
}
