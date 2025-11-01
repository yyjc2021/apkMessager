package com.facebook.messaging.msys.thread.customization.theme.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.composer.theme.customization.model.ThemeCustomizationPickerParams;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC27672Czh;
import p000X.AbstractC29061Hl;
import p000X.AbstractC31971Xk;
import p000X.AbstractC50172Iv;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass856;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C147606uW;
import p000X.C150636zf;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C24035BYi;
import p000X.C24750yX;
import p000X.C24981BoY;
import p000X.C25126Bqt;
import p000X.C25346Bv8;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27644CzF;
import p000X.C27772D3i;
import p000X.C28260DSg;
import p000X.C28525DcF;
import p000X.C28533DcN;
import p000X.C2HE;
import p000X.C31351Sk;
import p000X.C41681s6;
import p000X.CXl;
import p000X.CaB;
import p000X.D0J;
import p000X.DFI;
import p000X.DXR;
import p000X.DZY;
import p000X.EnumC34121dP;
import p000X.EnumC45451zD;
import p000X.EnumC45781zm;
import p000X.EnumC49622Gn;
import p000X.EnumC93924aW;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ThemeCustomizationPickerFragment extends SlidingSheetDialogFragment {
    public LithoView A00;
    public MigColorScheme A01;
    public boolean A02;
    public FbUserSession A03;
    public CaB A04;
    public C147606uW A05;
    public DZY A06;
    public C150636zf A07;
    public ThemeCustomizationPickerParams A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public final C273418w A0J = C273518x.A00(68201);
    public final C273418w A0L = AbstractC165607oQ.A0J();
    public final C273418w A0H = AbstractC22354AkF.A0A();
    public final C273418w A0I = C273518x.A00(69525);
    public final C273418w A0K = C273518x.A00(82601);

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0027, code lost:
    
        r24 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0382 A[PHI: r5
      0x0382: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v0 java.lang.String), (r5v2 java.lang.String), (r5v2 java.lang.String) binds: [B:107:0x003c, B:114:0x0055, B:141:0x00bc, B:145:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C25346Bv8 A06(C41681s6 c41681s6, ThemeCustomizationPickerFragment themeCustomizationPickerFragment, ThreadThemeInfo threadThemeInfo, ImmutableList immutableList, long j) throws Resources.NotFoundException {
        boolean z;
        String str;
        C1GB c1gbA0P;
        Object next;
        ThreadThemeInfo threadThemeInfo2 = threadThemeInfo;
        boolean z2 = false;
        if (j != -1) {
            Iterator<E> it = immutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                if (((ThreadThemeInfo) next2).A0S == j) {
                    if (next2 == null) {
                        break;
                    }
                }
            }
        }
        boolean z3 = false;
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it2 = immutableList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (C24750yX.areEqual(AnonymousClass856.A00(C0RG.A15), ((ThreadThemeInfo) it2.next()).BLV())) {
                    z3 = true;
                    break;
                }
            }
        }
        C147606uW c147606uW = themeCustomizationPickerFragment.A05;
        String str2 = "threadThemesGating";
        if (c147606uW == null) {
            C24750yX.A0O(str2);
        } else if (!c147606uW.A02) {
            boolean z4 = C18N.A1X(c147606uW.A01, 72342281650184742L);
            C147606uW c147606uW2 = themeCustomizationPickerFragment.A05;
            if (c147606uW2 != null) {
                if (AbstractC31971Xk.A00(themeCustomizationPickerFragment.requireContext()) || c147606uW2.A02) {
                    z = false;
                    if (themeCustomizationPickerFragment.A04 != null) {
                        str = "metaVerifiedAccountThemeGatingUtils";
                    } else {
                        if (themeCustomizationPickerFragment.A03 != null) {
                            boolean zA1X = C18N.A1X(C1CO.A08(), 36319793940020910L);
                            if (threadThemeInfo == null) {
                                Iterator<E> it3 = immutableList.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it3.next();
                                    if (((ThreadThemeInfo) next).A0S == j) {
                                        break;
                                    }
                                }
                                threadThemeInfo2 = (ThreadThemeInfo) next;
                            }
                            FbUserSession fbUserSession = themeCustomizationPickerFragment.A03;
                            if (fbUserSession != null) {
                                MigColorScheme migColorScheme = themeCustomizationPickerFragment.A01;
                                str2 = "colorScheme";
                                if (migColorScheme != null) {
                                    ThemeCustomizationPickerParams themeCustomizationPickerParams = themeCustomizationPickerFragment.A08;
                                    str = "params";
                                    if (themeCustomizationPickerParams != null) {
                                        ThreadKey threadKey = themeCustomizationPickerParams.A01;
                                        boolean z5 = themeCustomizationPickerFragment.A0C;
                                        boolean z6 = themeCustomizationPickerFragment.A0E;
                                        String str3 = themeCustomizationPickerFragment.A09;
                                        Context contextA00 = C41681s6.A00(c41681s6);
                                        MigColorScheme migColorScheme2 = themeCustomizationPickerFragment.A01;
                                        if (migColorScheme2 != null) {
                                            FbUserSession fbUserSession2 = themeCustomizationPickerFragment.A03;
                                            if (fbUserSession2 != null) {
                                                C0X0 childFragmentManager = themeCustomizationPickerFragment.getChildFragmentManager();
                                                boolean z7 = themeCustomizationPickerFragment.A0E;
                                                String str4 = themeCustomizationPickerFragment.A09;
                                                ThemeCustomizationPickerParams themeCustomizationPickerParams2 = themeCustomizationPickerFragment.A08;
                                                if (themeCustomizationPickerParams2 != null) {
                                                    ThreadKey threadKey2 = themeCustomizationPickerParams2.A01;
                                                    String str5 = themeCustomizationPickerFragment.A0A;
                                                    boolean z8 = themeCustomizationPickerFragment.A02;
                                                    boolean z9 = themeCustomizationPickerFragment.A0G;
                                                    DXR dxr = new DXR();
                                                    dxr.A00 = AbstractC93734aB.A1C(themeCustomizationPickerFragment);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    C27644CzF c27644CzF = new C27644CzF();
                                                    c27644CzF.A00 = contextA00;
                                                    c27644CzF.A0B = migColorScheme2;
                                                    c27644CzF.A02 = fbUserSession2;
                                                    c27644CzF.A01 = childFragmentManager;
                                                    c27644CzF.A0G = z2;
                                                    c27644CzF.A0H = z3;
                                                    c27644CzF.A0I = z7;
                                                    c27644CzF.A0E = str4;
                                                    c27644CzF.A0D = threadThemeInfo2;
                                                    c27644CzF.A08 = threadKey2;
                                                    c27644CzF.A0F = str5;
                                                    c27644CzF.A0J = z8;
                                                    c27644CzF.A0K = z9;
                                                    c27644CzF.A0C = dxr;
                                                    c27644CzF.A05 = C273518x.A00(100075);
                                                    c27644CzF.A03 = C273518x.A00(82593);
                                                    c27644CzF.A06 = C273518x.A00(82594);
                                                    c27644CzF.A0A = AbstractC22358AkJ.A0l();
                                                    c27644CzF.A07 = C273318u.A01(contextA00, 82602);
                                                    c27644CzF.A04 = C273518x.A00(82595);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    C0X0 c0x0A0C = AbstractC22355AkG.A0C(themeCustomizationPickerFragment);
                                                    boolean z10 = themeCustomizationPickerFragment.A0E;
                                                    String str6 = themeCustomizationPickerFragment.A09;
                                                    boolean z11 = themeCustomizationPickerFragment.A02;
                                                    boolean z12 = themeCustomizationPickerFragment.A0G;
                                                    CXl cXl = new CXl();
                                                    cXl.A00 = c0x0A0C;
                                                    cXl.A08 = z2;
                                                    cXl.A06 = z3;
                                                    cXl.A09 = z10;
                                                    cXl.A07 = z4;
                                                    cXl.A05 = str6;
                                                    cXl.A04 = threadThemeInfo2;
                                                    cXl.A0A = z11;
                                                    cXl.A0B = z12;
                                                    cXl.A03 = C273518x.A00(100075);
                                                    cXl.A01 = C273518x.A00(82593);
                                                    cXl.A02 = C273518x.A00(66149);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    boolean z13 = themeCustomizationPickerFragment.A0B;
                                                    DXR dxr2 = new DXR();
                                                    dxr2.A00 = AbstractC93734aB.A1C(themeCustomizationPickerFragment);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    int dimensionPixelSize = contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
                                                    C25346Bv8 c25346Bv8 = new C25346Bv8();
                                                    C24035BYi c24035BYi = new C24035BYi(c25346Bv8, c41681s6, 0, 0);
                                                    c24035BYi.A03 = new String[]{"accountThemePickerEntryPoint", "closeButtonComponent", "currentTheme", "customThemeItemMenuLauncher", "fbUserSession", "isCurrentThemeDeprecated", "isCustomThemePickerLayoutEnabled", "isGeneratedThemeCreationEnabled", "isInAccountThemePickerMode", "optionIconBackground", "optionalHeaderComponent", "pickerBackground", "selectedOptionIconBackground", "themePickerProps", "themePreviewLauncher", "themesList", "threadKey", "titleComponent"};
                                                    BitSet bitSetA1D = AbstractC93734aB.A1D(18);
                                                    c24035BYi.A02 = bitSetA1D;
                                                    c24035BYi.A01 = c25346Bv8;
                                                    c24035BYi.A00 = c41681s6;
                                                    bitSetA1D.clear();
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c25346Bv8.A03 = fbUserSession;
                                                    bitSetA1D.set(4);
                                                    c24035BYi.A01.A04 = AbstractC22352AkD.A0P().makeShallowCopy();
                                                    BitSet bitSet = c24035BYi.A02;
                                                    bitSet.set(1);
                                                    C25346Bv8 c25346Bv82 = c24035BYi.A01;
                                                    c25346Bv82.A0B = threadThemeInfo2;
                                                    bitSet.set(2);
                                                    c25346Bv82.A0A = cXl;
                                                    bitSet.set(14);
                                                    float f = dimensionPixelSize;
                                                    c24035BYi.A01.A00 = AbstractC50172Iv.A03(f, 0, migColorScheme.B7V());
                                                    c24035BYi.A02.set(9);
                                                    c24035BYi.A01.A01 = AbstractC50172Iv.A05(r9.getDimensionPixelSize(C01882._name_removed__res_0x7f19000a), migColorScheme.AlR());
                                                    c24035BYi.A02.set(11);
                                                    ShapeDrawable shapeDrawableA05 = AbstractC50172Iv.A05(f, migColorScheme.BCk());
                                                    C25346Bv8 c25346Bv83 = c24035BYi.A01;
                                                    c25346Bv83.A02 = shapeDrawableA05;
                                                    BitSet bitSet2 = c24035BYi.A02;
                                                    bitSet2.set(12);
                                                    c25346Bv83.A0C = immutableList;
                                                    bitSet2.set(15);
                                                    C27772D3i c27772D3i = new C27772D3i(contextA00, migColorScheme);
                                                    C25346Bv8 c25346Bv84 = c24035BYi.A01;
                                                    c25346Bv84.A07 = c27772D3i;
                                                    BitSet bitSet3 = c24035BYi.A02;
                                                    bitSet3.set(13);
                                                    c25346Bv84.A08 = threadKey;
                                                    bitSet3.set(16);
                                                    c24035BYi.A01.A06 = (z13 ? AbstractC22352AkD.A0P() : new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, C28260DSg.A00(dxr2, 4), null, c41681s6.A0E.A0C(2132021260), null, 0, false, false, false, true)).makeShallowCopy();
                                                    c24035BYi.A02.set(17);
                                                    if (!z2 || threadThemeInfo2 == null) {
                                                        c1gbA0P = (!zA1X || z6) ? AbstractC22352AkD.A0P() : AbstractC27672Czh.A00(c41681s6, migColorScheme, AbstractC22352AkD.A0h(contextA00, DFI.A01(c41681s6, dxr2, 44), migColorScheme, AbstractC165627oS.A0p()));
                                                    } else {
                                                        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
                                                        AbstractC165627oS.A1O(c2heA0o, AbstractC165617oR.A0u(c41681s6, threadThemeInfo2.A0f, 2132021289));
                                                        c2heA0o.A2p(migColorScheme);
                                                        c2heA0o.A0r(30.0f);
                                                        AbstractC165617oR.A1H(c2heA0o, EnumC45451zD.A03);
                                                        c2heA0o.A2A("theme_picker_deprecated_theme_text");
                                                        c1gbA0P = c2heA0o.A2N();
                                                    }
                                                    c24035BYi.A01.A05 = c1gbA0P.makeShallowCopy();
                                                    BitSet bitSet4 = c24035BYi.A02;
                                                    bitSet4.set(10);
                                                    C25346Bv8 c25346Bv85 = c24035BYi.A01;
                                                    c25346Bv85.A0I = z;
                                                    c25346Bv85.A0H = true;
                                                    bitSet4.set(6);
                                                    c25346Bv85.A0J = z5;
                                                    bitSet4.set(7);
                                                    c25346Bv85.A09 = c27644CzF;
                                                    bitSet4.set(3);
                                                    c25346Bv85.A0G = z2;
                                                    bitSet4.set(5);
                                                    c25346Bv85.A0K = z6;
                                                    bitSet4.set(8);
                                                    c25346Bv85.A0D = str3;
                                                    bitSet4.set(0);
                                                    c25346Bv85.A0F = z4;
                                                    c25346Bv85.A0E = z13;
                                                    AbstractC88894Cm.A05(bitSet4, c24035BYi.A03, 18);
                                                    c24035BYi.A0D();
                                                    C25346Bv8 c25346Bv86 = c24035BYi.A01;
                                                    C24750yX.A0C(c25346Bv86);
                                                    return c25346Bv86;
                                                }
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O(str2);
                            }
                        }
                        C24750yX.A0O("fbUserSession");
                    }
                    C24750yX.A0O(str);
                } else {
                    z = true;
                    if (!C18N.A1X(c147606uW2.A01, 72342281650643499L)) {
                    }
                    if (themeCustomizationPickerFragment.A04 != null) {
                    }
                    C24750yX.A0O(str);
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    private final void A08(C41681s6 c41681s6, ThreadThemeInfo threadThemeInfo, ImmutableList immutableList, long j, boolean z) {
        C31351Sk c31351Sk = (C31351Sk) C273418w.A0D(this.A0J);
        FbUserSession fbUserSession = this.A03;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            if (!c31351Sk.A09(fbUserSession)) {
                return;
            }
            DZY dzy = this.A06;
            if (dzy == null) {
                str = "graphqlCustomizeThreadThemeFetcher";
            } else {
                FbUserSession fbUserSession2 = this.A03;
                if (fbUserSession2 != null) {
                    ThemeCustomizationPickerParams themeCustomizationPickerParams = this.A08;
                    if (themeCustomizationPickerParams != null) {
                        ListenableFuture listenableFutureATP = dzy.ATP(fbUserSession2, themeCustomizationPickerParams.A01, j);
                        C273418w.A0J(this.A0H, new C28525DcF(c41681s6, this, threadThemeInfo, immutableList, j, z), listenableFutureATP);
                        return;
                    }
                    str = "params";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x016d  */
    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(1567939966);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        ThemeCustomizationPickerParams themeCustomizationPickerParams = bundle2 != null ? (ThemeCustomizationPickerParams) bundle2.getParcelable("args_picker_params_model") : null;
        if (themeCustomizationPickerParams != null) {
            this.A08 = themeCustomizationPickerParams;
            Bundle bundle3 = this.mArguments;
            if (bundle3 != null) {
                boolean z = bundle3.getBoolean("is_generated_theme_creation_enabled");
                if (Boolean.valueOf(z) != null) {
                    this.A0C = z;
                    Bundle bundle4 = this.mArguments;
                    if (bundle4 != null) {
                        boolean z2 = bundle4.getBoolean("is_in_account_theme_picker_mode");
                        if (Boolean.valueOf(z2) != null) {
                            this.A0E = z2;
                            Bundle bundle5 = this.mArguments;
                            this.A09 = bundle5 != null ? bundle5.getString("account_theme_picker_entry_point") : null;
                            Bundle bundle6 = this.mArguments;
                            if (bundle6 != null) {
                                boolean z3 = bundle6.getBoolean("should_finish_activity_on_dismiss");
                                if (Boolean.valueOf(z3) != null) {
                                    this.A0F = z3;
                                    Bundle bundle7 = this.mArguments;
                                    this.A0A = bundle7 != null ? bundle7.getString("thread_session_id") : null;
                                    Bundle bundle8 = this.mArguments;
                                    if (bundle8 != null) {
                                        boolean z4 = bundle8.getBoolean("is_generated_theme_fetch_enabled");
                                        if (Boolean.valueOf(z4) != null) {
                                            this.A0D = z4;
                                            Bundle bundle9 = this.mArguments;
                                            if (bundle9 != null) {
                                                boolean z5 = bundle9.getBoolean("hide_title_bar_and_background");
                                                if (Boolean.valueOf(z5) != null) {
                                                    this.A0B = z5;
                                                    Bundle bundle10 = this.mArguments;
                                                    if (bundle10 != null) {
                                                        boolean z6 = bundle10.getBoolean("should_also_close_parent_fragment");
                                                        if (Boolean.valueOf(z6) != null) {
                                                            this.A02 = z6;
                                                            Bundle bundle11 = this.mArguments;
                                                            if (bundle11 != null) {
                                                                boolean z7 = bundle11.getBoolean("should_show_selection_toast");
                                                                if (Boolean.valueOf(z7) != null) {
                                                                    this.A0G = z7;
                                                                    this.A03 = C18P.A0L(this);
                                                                    this.A01 = AbstractC22361AkM.A0V(this);
                                                                    FbUserSession fbUserSession = this.A03;
                                                                    String str = "fbUserSession";
                                                                    if (fbUserSession != null) {
                                                                        this.A05 = (C147606uW) C1C7.A02(null, fbUserSession, 68023);
                                                                        Context contextRequireContext = requireContext();
                                                                        FbUserSession fbUserSession2 = this.A03;
                                                                        if (fbUserSession2 != null) {
                                                                            this.A07 = new C150636zf(contextRequireContext, fbUserSession2, this.A0D);
                                                                            Context contextRequireContext2 = requireContext();
                                                                            FbUserSession fbUserSession3 = this.A03;
                                                                            if (fbUserSession3 != null) {
                                                                                MigColorScheme migColorScheme = this.A01;
                                                                                if (migColorScheme != null) {
                                                                                    boolean z8 = this.A0D;
                                                                                    DZY dzy = new DZY();
                                                                                    dzy.A00 = contextRequireContext2;
                                                                                    dzy.A01 = fbUserSession3;
                                                                                    dzy.A04 = migColorScheme;
                                                                                    dzy.A05 = z8;
                                                                                    dzy.A03 = AbstractC22354AkF.A0A();
                                                                                    dzy.A02 = AbstractC29061Hl.A02(fbUserSession3, 66406);
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    this.A06 = dzy;
                                                                                    this.A04 = (CaB) AbstractC272018e.A05(82592);
                                                                                    C0DX.A08(-1122664081, iA02);
                                                                                    return;
                                                                                }
                                                                                str = "colorScheme";
                                                                            }
                                                                        }
                                                                    }
                                                                    C24750yX.A0O(str);
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                            }
                                                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                            i = 1377619079;
                                                        } else {
                                                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                            i = 1835865472;
                                                        }
                                                    }
                                                } else {
                                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                    i = -2060606022;
                                                }
                                            }
                                        } else {
                                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                            i = 1142808785;
                                        }
                                    }
                                } else {
                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                    i = 2144809902;
                                }
                            }
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i = 500329574;
                        }
                    }
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = -804807981;
                }
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -235585820;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ImmutableList immutableList;
        long j;
        ThreadThemeInfo threadThemeInfo;
        Window window;
        int iA02 = C0DX.A02(-9343372);
        C24750yX.A0G(layoutInflater, 0);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(AbstractC22352AkD.A06(0));
        }
        if (!this.A0E) {
            C272118f.A01(66149);
        }
        boolean z = true;
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        LithoView lithoView = new LithoView(c41681s6A0I);
        ThemeCustomizationPickerParams themeCustomizationPickerParams = this.A08;
        String str = "params";
        if (themeCustomizationPickerParams == null) {
            C24750yX.A0O(str);
        } else if (AbstractC165607oQ.A1a(themeCustomizationPickerParams.A03)) {
            MigColorScheme migColorScheme = this.A01;
            if (migColorScheme == null) {
                str = "colorScheme";
            } else {
                lithoView.A10(new C24981BoY(null, EnumC45781zm.A02, migColorScheme, EnumC49622Gn.CENTER, null));
                C31351Sk c31351Sk = (C31351Sk) C273418w.A0D(this.A0J);
                FbUserSession fbUserSession = this.A03;
                if (fbUserSession != null) {
                    if (c31351Sk.A09(fbUserSession)) {
                        ThemeCustomizationPickerParams themeCustomizationPickerParams2 = this.A08;
                        if (themeCustomizationPickerParams2 != null) {
                            long j2 = themeCustomizationPickerParams2.A00;
                            ThreadThemeInfo threadThemeInfo2 = themeCustomizationPickerParams2.A02;
                            ImmutableList immutableList2 = themeCustomizationPickerParams2.A03;
                            C24750yX.A0C(immutableList2);
                            immutableList = immutableList2;
                            j = j2;
                            threadThemeInfo = threadThemeInfo2;
                            A08(c41681s6A0I, threadThemeInfo, immutableList, j, z);
                            this.A00 = lithoView;
                            FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
                            frameLayoutA0K.addView(lithoView);
                            C0DX.A08(401303596, iA02);
                            return frameLayoutA0K;
                        }
                    } else {
                        C150636zf c150636zf = this.A07;
                        if (c150636zf == null) {
                            str = "msysCustomizeThreadThemeFetcher";
                        } else {
                            FbUserSession fbUserSession2 = this.A03;
                            if (fbUserSession2 != null) {
                                ThemeCustomizationPickerParams themeCustomizationPickerParams3 = this.A08;
                                if (themeCustomizationPickerParams3 != null) {
                                    C273418w.A0J(this.A0L, new C28533DcN(c41681s6A0I, this, 22), c150636zf.ATP(fbUserSession2, themeCustomizationPickerParams3.A01, themeCustomizationPickerParams3.A00));
                                    this.A00 = lithoView;
                                    FrameLayout frameLayoutA0K2 = AbstractC22358AkJ.A0K(this);
                                    frameLayoutA0K2.addView(lithoView);
                                    C0DX.A08(401303596, iA02);
                                    return frameLayoutA0K2;
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O("fbUserSession");
            }
            C24750yX.A0O(str);
        } else {
            ThemeCustomizationPickerParams themeCustomizationPickerParams4 = this.A08;
            if (themeCustomizationPickerParams4 != null) {
                long j3 = themeCustomizationPickerParams4.A00;
                ThreadThemeInfo threadThemeInfo3 = themeCustomizationPickerParams4.A02;
                ImmutableList immutableList3 = themeCustomizationPickerParams4.A03;
                C24750yX.A0C(immutableList3);
                lithoView.A10(A06(c41681s6A0I, this, threadThemeInfo3, immutableList3, j3));
                ThemeCustomizationPickerParams themeCustomizationPickerParams5 = this.A08;
                if (themeCustomizationPickerParams5 != null) {
                    long j4 = themeCustomizationPickerParams5.A00;
                    ThreadThemeInfo threadThemeInfo4 = themeCustomizationPickerParams5.A02;
                    ImmutableList immutableList4 = themeCustomizationPickerParams5.A03;
                    C24750yX.A0C(immutableList4);
                    immutableList = immutableList4;
                    j = j4;
                    z = false;
                    threadThemeInfo = threadThemeInfo4;
                    A08(c41681s6A0I, threadThemeInfo, immutableList, j, z);
                    this.A00 = lithoView;
                    FrameLayout frameLayoutA0K22 = AbstractC22358AkJ.A0K(this);
                    frameLayoutA0K22.addView(lithoView);
                    C0DX.A08(401303596, iA02);
                    return frameLayoutA0K22;
                }
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1679221975);
        super.onDestroyView();
        LithoView lithoView = this.A00;
        if (lithoView != null) {
            lithoView.A0y();
        }
        this.A00 = null;
        C0DX.A08(794528625, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        FragmentActivity activity;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        if (!this.A0F || (activity = getActivity()) == null) {
            return;
        }
        AbstractC27672Czh.A01(activity);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (this.A0E) {
            AbstractC272018e.A05(69529);
            FbUserSession fbUserSession = this.A03;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            D0J.A00(fbUserSession, "branded_chat_theme_picker", "impression", "theme", this.A09, null);
        }
    }
}
