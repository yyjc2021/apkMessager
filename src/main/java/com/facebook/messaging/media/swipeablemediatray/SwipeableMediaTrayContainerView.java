package com.facebook.messaging.media.swipeablemediatray;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.text.ImageWithTextView;
import com.facebook.fury.context.ReqContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.media.folder.Folder;
import com.facebook.messaging.media.folder.LoadFolderParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.FbImageView;
import com.facebook.widget.text.BetterTextView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC07540Bh;
import p000X.AbstractC105624xc;
import p000X.AbstractC131636Hp;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC31971Xk;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C03H;
import p000X.C0GM;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C125465vQ;
import p000X.C131626Ho;
import p000X.C183858kx;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1c5;
import p000X.C22554AnZ;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27647CzI;
import p000X.C2KC;
import p000X.C2O6;
import p000X.C34331dm;
import p000X.C34698Gdq;
import p000X.C34781ei;
import p000X.C37524HsJ;
import p000X.C37536HsV;
import p000X.C37826HyL;
import p000X.C37833HyS;
import p000X.C37893Hzj;
import p000X.C39195Iiq;
import p000X.C40193J4h;
import p000X.C40261J7b;
import p000X.C40268J7n;
import p000X.C40631JLz;
import p000X.C40880JWj;
import p000X.C40926JYf;
import p000X.C41706Jm9;
import p000X.C41709JmE;
import p000X.C41804Jnv;
import p000X.C42550KBw;
import p000X.C42553KBz;
import p000X.C43961wV;
import p000X.C45761zk;
import p000X.C48332Ba;
import p000X.C48Q;
import p000X.C4GG;
import p000X.C5TM;
import p000X.C5TN;
import p000X.C5VO;
import p000X.C62112rg;
import p000X.C7ZY;
import p000X.C84583wT;
import p000X.C8Uf;
import p000X.C93784aG;
import p000X.DialogC37024HhJ;
import p000X.DialogInterfaceC37358Hog;
import p000X.DialogInterfaceOnClickListenerC42079Jv8;
import p000X.DialogInterfaceOnClickListenerC42096JvP;
import p000X.ECG;
import p000X.EXp;
import p000X.EnumC34131dQ;
import p000X.EnumC44601xd;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC44523Ky5;
import p000X.InterfaceC44607KzR;
import p000X.InterfaceC90234Iy;
import p000X.J3H;
import p000X.J4I;
import p000X.J6S;
import p000X.JFP;
import p000X.JMC;
import p000X.JMD;
import p000X.JME;
import p000X.JQ3;
import p000X.JQ4;
import p000X.K09;
import p000X.K0A;
import p000X.KHX;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class SwipeableMediaTrayContainerView extends CustomFrameLayout {
    public int A00;
    public C0X0 A01;
    public ComposerInitParamsSpec$ComposerLaunchSource A02;
    public InterfaceC187048r6 A03;
    public InterfaceC44523Ky5 A04;
    public J6S A05;
    public C41706Jm9 A06;
    public InterfaceC44607KzR A07;
    public C39195Iiq A08;
    public C37524HsJ A09;
    public ThreadKey A0A;
    public String A0B;
    public int A0C;
    public ViewGroup A0D;
    public MigColorScheme A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeableMediaTrayContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0G = C273518x.A00(114892);
        this.A0H = C273318u.A00(67372);
        this.A0F = C273318u.A00(69240);
        this.A0E = LightColorScheme.A00();
        this.A02 = ComposerInitParamsSpec$ComposerLaunchSource.A06;
        A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00() {
        boolean z;
        Context context = getContext();
        this.A09 = (C37524HsJ) AbstractC165607oQ.A13(context, 114951);
        AbstractC272018e.A05(114950);
        A0T(C01932._name_removed__res_0x7f1e0778);
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        C24750yX.A0G(fbUserSessionA0G, 1);
        C41706Jm9 c41706Jm9 = new C41706Jm9();
        c41706Jm9.A04 = fbUserSessionA0G;
        c41706Jm9.A06 = C273318u.A00(66391);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1607);
        c41706Jm9.A02 = viewA02;
        c41706Jm9.A0A = LightColorScheme.A00();
        c41706Jm9.A05 = C273518x.A00(16710);
        c41706Jm9.A01 = context;
        c41706Jm9.A0I = C18N.A0t(context, 2132033806);
        Integer num = C0RG.A00;
        c41706Jm9.A0H = num;
        C131626Ho c131626Ho = (C131626Ho) C272118f.A01(69506);
        c41706Jm9.A08 = c131626Ho;
        if (c131626Ho.A00(fbUserSessionA0G)) {
            z = AbstractC131636Hp.A01();
        }
        c41706Jm9.A0J = z;
        viewA02.setVisibility(0);
        c41706Jm9.A03 = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1609);
        c41706Jm9.A0F = (BetterTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b160a);
        c41706Jm9.A0E = (BetterTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1608);
        c41706Jm9.A0C = (FbImageButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1604);
        C45761zk c45761zkA0D = AbstractC165617oR.A0D(c41706Jm9.A05);
        FbImageButton fbImageButton = c41706Jm9.A0C;
        fbImageButton.setImageResource(c45761zkA0D.A00());
        K09.A01(fbImageButton, c41706Jm9, 79);
        AbstractC36436HSr.A13(context.getResources(), fbImageButton, 2132033803);
        Integer num2 = C0RG.A01;
        C2KC.A01(fbImageButton, num2);
        c41706Jm9.A0B = (FbImageButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b15fc);
        C45761zk c45761zkA0D2 = AbstractC165617oR.A0D(c41706Jm9.A05);
        FbImageButton fbImageButton2 = c41706Jm9.A0B;
        AbstractC36436HSr.A1F(fbImageButton2, EnumC34131dQ.A1c, c45761zkA0D2);
        K09.A01(fbImageButton2, c41706Jm9, 78);
        C2KC.A01(fbImageButton2, num2);
        c41706Jm9.A0D = (FbImageButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1606);
        LithoView lithoView = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b146e);
        c41706Jm9.A07 = lithoView;
        lithoView.setVisibility(8);
        MigColorScheme migColorScheme = c41706Jm9.A0A;
        C24750yX.A0G(migColorScheme, 0);
        c41706Jm9.A0A = migColorScheme;
        AbstractC22355AkG.A16(c41706Jm9.A0F, migColorScheme);
        ECG.A1B(c41706Jm9.A0E, c41706Jm9.A0A);
        C18P.A11(c41706Jm9.A02, c41706Jm9.A0A);
        c41706Jm9.A00 = c41706Jm9.A0A.B7P();
        FbImageButton fbImageButton3 = c41706Jm9.A0D;
        K09.A01(fbImageButton3, c41706Jm9, 80);
        C2KC.A01(fbImageButton3, num2);
        C41706Jm9.A00(c41706Jm9);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = c41706Jm9;
        String str = "swipeableMediaTrayHeaderController";
        c41706Jm9.A09 = new JMD(this);
        ((C1c5) C272118f.A01(66025)).A00();
        this.A0E = (MigColorScheme) AbstractC272018e.A07(context, 66203);
        AbstractC272018e.A05(114949);
        J6S j6s = new J6S();
        j6s.A01 = fbUserSessionA0G;
        j6s.A00 = context;
        j6s.A02 = C273318u.A01(context, 114952);
        j6s.A03 = C273518x.A00(16710);
        j6s.A04 = C273318u.A00(147835);
        C42553KBz c42553KBzA0c = AbstractC22355AkG.A0H(515).A0c(this, fbUserSessionA0G);
        j6s.A05 = c42553KBzA0c;
        j6s.A07 = LightColorScheme.A00();
        c42553KBzA0c.A06 = new C42550KBw(j6s);
        FbImageButton fbImageButton4 = (FbImageButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1619);
        j6s.A08 = fbImageButton4;
        AbstractC36436HSr.A1F(fbImageButton4, EnumC34131dQ.A1r, AbstractC165617oR.A0D(j6s.A03));
        K09.A01(fbImageButton4, j6s, 77);
        ((J4I) C273418w.A0D(j6s.A02)).A02 = new JME(j6s);
        MigColorScheme migColorScheme2 = j6s.A07;
        C24750yX.A0G(migColorScheme2, 0);
        j6s.A07 = migColorScheme2;
        C42553KBz c42553KBz = j6s.A05;
        if (c42553KBz != null) {
            c42553KBz.A08 = migColorScheme2;
        }
        j6s.A09 = (FbImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1605);
        if (C18N.A1X(C273418w.A09(j6s.A04), 36315056590169505L)) {
            j6s.A09.setVisibility(0);
            Context context2 = j6s.A09.getContext();
            if (context2.getPackageManager() != null) {
                PackageManager packageManager = context2.getPackageManager();
                C24750yX.A0C(packageManager);
                C40880JWj c40880JWj = new C40880JWj(context2, packageManager, false, C18N.A1X(C273418w.A09(j6s.A04), 36315056590235042L));
                if (!c40880JWj.A00().isEmpty()) {
                    j6s.A09.setImageDrawable(((C40193J4h) c40880JWj.A00().get(0)).A01);
                    K0A.A02(j6s.A09, j6s, c40880JWj, 39);
                }
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = j6s;
        j6s.A06 = new JMC(this);
        this.A0D = AbstractC36436HSr.A0O(this, R.id._name_removed__res_0x7f0b160b);
        JQ3 jq3 = new JQ3(fbUserSessionA0G, this);
        C37524HsJ c37524HsJ = this.A09;
        if (c37524HsJ != null) {
            C41706Jm9 c41706Jm92 = this.A06;
            if (c41706Jm92 != null) {
                J6S j6s2 = this.A05;
                if (j6s2 == null) {
                    str = "folderController";
                } else {
                    final C39195Iiq c39195Iiq = new C39195Iiq(context);
                    c39195Iiq.A0H = C273518x.A00(65777);
                    c39195Iiq.A0M = C273318u.A00(147835);
                    c39195Iiq.A08 = C273518x.A00(67762);
                    c39195Iiq.A09 = C273518x.A00(69541);
                    Context contextA0B = AbstractC93734aB.A0B(c39195Iiq);
                    c39195Iiq.A0K = C273318u.A01(contextA0B, 68195);
                    c39195Iiq.A0G = C273318u.A00(69239);
                    c39195Iiq.A0L = C273318u.A00(83174);
                    c39195Iiq.A0C = C273318u.A00(164086);
                    c39195Iiq.A0A = C273518x.A00(131187);
                    c39195Iiq.A0O = C273318u.A00(67372);
                    c39195Iiq.A0B = C273318u.A00(69240);
                    c39195Iiq.A0E = C273518x.A00(16710);
                    c39195Iiq.A0T = (C34698Gdq) AbstractC272018e.A07(contextA0B, 100939);
                    c39195Iiq.A0F = C273518x.A00(114892);
                    c39195Iiq.A0D = C273318u.A00(68401);
                    c39195Iiq.A07 = C273518x.A00(67365);
                    c39195Iiq.A0I = C273318u.A01(contextA0B, 81979);
                    c39195Iiq.A0J = C273318u.A01(contextA0B, 83162);
                    c39195Iiq.A0R = ComposerInitParamsSpec$ComposerLaunchSource.A06;
                    c39195Iiq.A0N = C273318u.A00(147837);
                    c39195Iiq.A0i = num;
                    c39195Iiq.A0a = c37524HsJ;
                    c39195Iiq.A0X = c41706Jm92;
                    c39195Iiq.A0W = j6s2;
                    c39195Iiq.A0V = jq3;
                    c39195Iiq.A0f = (MigColorScheme) AbstractC272018e.A07(contextA0B, 66203);
                    C273418w.A0G(c39195Iiq.A0F);
                    String[] strArrA01 = AbstractC105624xc.A01(contextA0B, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, true);
                    if (strArrA01 == null) {
                        strArrA01 = new String[0];
                    }
                    c39195Iiq.A0p = strArrA01;
                    c39195Iiq.A0T(C01932._name_removed__res_0x7f1e0779);
                    RecyclerView recyclerView = (RecyclerView) AbstractC07540Bh.A02(c39195Iiq, R.id._name_removed__res_0x7f0b1144);
                    c39195Iiq.A03 = recyclerView;
                    String str2 = "recyclerView";
                    if (recyclerView != null) {
                        final Context context3 = recyclerView.getContext();
                        GridLayoutManager gridLayoutManager = new GridLayoutManager(context3) { // from class: com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayPhotoGalleryView$init$1
                            @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
                            public boolean A1o() {
                                return !c39195Iiq.A0m;
                            }
                        };
                        c39195Iiq.A02 = gridLayoutManager;
                        gridLayoutManager.A1y(1);
                        RecyclerView recyclerView2 = c39195Iiq.A03;
                        if (recyclerView2 != null) {
                            GridLayoutManager gridLayoutManager2 = c39195Iiq.A02;
                            if (gridLayoutManager2 == null) {
                                str2 = "layoutManager";
                            } else {
                                recyclerView2.A1G(gridLayoutManager2);
                                RecyclerView recyclerView3 = c39195Iiq.A03;
                                if (recyclerView3 != null) {
                                    recyclerView3.A1E(new C37536HsV());
                                    FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(contextA0B, 65552));
                                    C37524HsJ c37524HsJ2 = c39195Iiq.A0a;
                                    c37524HsJ2.A0F = new JQ4(fbUserSessionA06, c39195Iiq);
                                    RecyclerView recyclerView4 = c39195Iiq.A03;
                                    if (recyclerView4 != null) {
                                        recyclerView4.A19(c37524HsJ2);
                                        c39195Iiq.A0P = (LithoView) AbstractC07540Bh.A02(c39195Iiq, R.id._name_removed__res_0x7f0b1601);
                                        C273418w.A0G(c39195Iiq.A0C);
                                        LithoView lithoView2 = c39195Iiq.A0P;
                                        if (lithoView2 == null) {
                                            str2 = "gridOverlayView";
                                        } else {
                                            C24750yX.A0G(fbUserSessionA06, 1);
                                            J3H j3h = new J3H();
                                            j3h.A00 = fbUserSessionA06;
                                            C271918d.A00(164085).get();
                                            C40268J7n c40268J7n = new C40268J7n();
                                            c40268J7n.A05 = fbUserSessionA06;
                                            c40268J7n.A09 = lithoView2;
                                            c40268J7n.A01 = contextA0B;
                                            c40268J7n.A07 = AbstractC36436HSr.A0e();
                                            c40268J7n.A06 = C273518x.A00(69541);
                                            c40268J7n.A08 = C273318u.A00(98641);
                                            c40268J7n.A0H = C18N.A0t(contextA0B, 2132033814);
                                            c40268J7n.A0G = C18N.A0t(contextA0B, 2132033799);
                                            c40268J7n.A0F = C18N.A0t(contextA0B, 2132033800);
                                            c40268J7n.A0E = LightColorScheme.A00();
                                            c40268J7n.A0A = EnumC44601xd.A06;
                                            c40268J7n.A04 = K09.A00(c40268J7n, 84);
                                            c40268J7n.A03 = K09.A00(c40268J7n, 83);
                                            c40268J7n.A02 = K09.A00(c40268J7n, 82);
                                            int i = c40268J7n.A00;
                                            if (i != 0) {
                                                c40268J7n.A0A = new C2O6(i, i);
                                            }
                                            c40268J7n.A00(C18N.A0c(), false, false, false, false);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            j3h.A01 = c40268J7n;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c39195Iiq.A0b = j3h;
                                            c40268J7n.A0B = new C40926JYf(fbUserSessionA06, c39195Iiq);
                                            c39195Iiq.A05 = (ImageWithTextView) AbstractC07540Bh.A02(c39195Iiq, R.id._name_removed__res_0x7f0b1602);
                                            c39195Iiq.A00 = AbstractC07540Bh.A02(c39195Iiq, R.id._name_removed__res_0x7f0b1615);
                                            c39195Iiq.A06 = (ImageWithTextView) AbstractC07540Bh.A02(c39195Iiq, R.id._name_removed__res_0x7f0b1616);
                                            C43961wV c43961wVA0e = AbstractC93754aD.A0e(c39195Iiq, R.id._name_removed__res_0x7f0b1618);
                                            c39195Iiq.A0g = c43961wVA0e;
                                            c43961wVA0e.A02 = new KHX(fbUserSessionA06, c39195Iiq, 0);
                                            c39195Iiq.A0Q = (LithoView) AbstractC07540Bh.A02(c39195Iiq, R.id._name_removed__res_0x7f0b1617);
                                            C39195Iiq.A00(fbUserSessionA06, c39195Iiq);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A08 = c39195Iiq;
                                            ViewGroup viewGroup = this.A0D;
                                            if (viewGroup == null) {
                                                str = "swipeableMediaTrayMediaGalleryContainer";
                                            } else {
                                                viewGroup.addView(A0U(), 0);
                                                A01(fbUserSessionA0G, this);
                                                C41706Jm9 c41706Jm93 = this.A06;
                                                if (c41706Jm93 != null) {
                                                    c41706Jm93.A02(context.getResources().getString(2132033806));
                                                    A04(this, this.A0E);
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str2);
                }
            }
            throw C0RU.createAndThrow();
        }
        str = "swipeableMediaTrayPickerGridAdapter";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, SwipeableMediaTrayContainerView swipeableMediaTrayContainerView) {
        boolean z;
        boolean z2;
        boolean z3;
        C41709JmE c41709JmE;
        String str;
        C37524HsJ c37524HsJ = swipeableMediaTrayContainerView.A09;
        if (c37524HsJ == null) {
            str = "swipeableMediaTrayPickerGridAdapter";
        } else {
            ImmutableList immutableListA0d = C18N.A0d(c37524HsJ.A0K);
            C39195Iiq c39195IiqA0U = swipeableMediaTrayContainerView.A0U();
            C24750yX.A0G(fbUserSession, 0);
            ImmutableList immutableListA0d2 = C18N.A0d(c39195IiqA0U.A0a.A0K);
            ThreadKey threadKey = c39195IiqA0U.A0d;
            if (threadKey != null) {
                ((C27647CzI) C273418w.A0D(c39195IiqA0U.A0I)).A05(threadKey, new C22554AnZ(c39195IiqA0U, 33));
            }
            C41706Jm9 c41706Jm9 = c39195IiqA0U.A0X;
            ThreadKey threadKey2 = c39195IiqA0U.A0d;
            C4GG c4ggA0e = C18N.A0e(immutableListA0d2);
            while (true) {
                z = true;
                if (!c4ggA0e.hasNext()) {
                    z2 = false;
                    break;
                } else if (AbstractC93734aB.A0q(c4ggA0e).A0R == C5VO.A0I) {
                    z2 = true;
                    break;
                }
            }
            if (c41706Jm9.A0L == z2) {
                c41706Jm9.A0J = AbstractC131636Hp.A01();
            }
            if (z2 && (threadKey2 == null || !c41706Jm9.A08.A02(c41706Jm9.A04, threadKey2))) {
                z = false;
            }
            c41706Jm9.A0L = z;
            C41706Jm9.A00(c41706Jm9);
            J3H j3h = c39195IiqA0U.A0b;
            if (j3h == null) {
                str = "gridOverlayController";
            } else {
                Integer num = c39195IiqA0U.A0i;
                Integer num2 = C0RG.A01;
                boolean zA1W = C18O.A1W(num, num2);
                if (num == num2) {
                    z3 = true;
                    j3h.A01.A00(immutableListA0d2, zA1W, z3, c39195IiqA0U.A0l, c39195IiqA0U.A0n);
                    int size = immutableListA0d.size();
                    C0M4 c0m4 = swipeableMediaTrayContainerView.A0G.A00;
                    c41709JmE = (C41709JmE) c0m4.get();
                    c0m4.get();
                    if (!c41709JmE.A02(AbstractC105624xc.A01(swipeableMediaTrayContainerView.getContext(), new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, true))) {
                        return;
                    }
                    J6S j6s = swipeableMediaTrayContainerView.A05;
                    if (j6s != null) {
                        boolean zA1O = AnonymousClass001.A1O(size);
                        FbImageButton fbImageButton = j6s.A08;
                        int i = zA1O ? 0 : 4;
                        fbImageButton.setVisibility(i);
                        j6s.A09.setVisibility(i);
                        return;
                    }
                    str = "folderController";
                } else {
                    if (c39195IiqA0U.A0d != null) {
                        C183858kx c183858kx = (C183858kx) C273418w.A0D(c39195IiqA0U.A0K);
                        ThreadKey threadKey3 = c39195IiqA0U.A0d;
                        if (threadKey3 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (c183858kx.A00(fbUserSession, threadKey3, c39195IiqA0U.A0e)) {
                        }
                        j3h.A01.A00(immutableListA0d2, zA1W, z3, c39195IiqA0U.A0l, c39195IiqA0U.A0n);
                        int size2 = immutableListA0d.size();
                        C0M4 c0m42 = swipeableMediaTrayContainerView.A0G.A00;
                        c41709JmE = (C41709JmE) c0m42.get();
                        c0m42.get();
                        if (!c41709JmE.A02(AbstractC105624xc.A01(swipeableMediaTrayContainerView.getContext(), new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, true))) {
                        }
                    }
                    z3 = false;
                    j3h.A01.A00(immutableListA0d2, zA1W, z3, c39195IiqA0U.A0l, c39195IiqA0U.A0n);
                    int size22 = immutableListA0d.size();
                    C0M4 c0m422 = swipeableMediaTrayContainerView.A0G.A00;
                    c41709JmE = (C41709JmE) c0m422.get();
                    c0m422.get();
                    if (!c41709JmE.A02(AbstractC105624xc.A01(swipeableMediaTrayContainerView.getContext(), new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, true))) {
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A02(Folder folder, SwipeableMediaTrayContainerView swipeableMediaTrayContainerView, boolean z) throws Resources.NotFoundException {
        C39195Iiq c39195IiqA0U = swipeableMediaTrayContainerView.A0U();
        if (!C24750yX.areEqual(c39195IiqA0U.A0S, folder)) {
            c39195IiqA0U.A0S = folder;
            if (z) {
                c39195IiqA0U.A0U();
            }
        }
        J6S j6s = c39195IiqA0U.A0W;
        if (j6s != null) {
            j6s.A05.Bws();
        }
        RecyclerView recyclerView = c39195IiqA0U.A03;
        if (recyclerView == null) {
            C24750yX.A0O("recyclerView");
            throw C0RU.createAndThrow();
        }
        recyclerView.A0z(0);
    }

    public static final void A03(SwipeableMediaTrayContainerView swipeableMediaTrayContainerView) {
        String str;
        int i;
        if (swipeableMediaTrayContainerView.A0A != null) {
            InterfaceC187048r6 interfaceC187048r6 = swipeableMediaTrayContainerView.A03;
            ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r6 != null ? interfaceC187048r6.BIk() : null;
            int iA04 = ((C84583wT) C273418w.A0D(swipeableMediaTrayContainerView.A0H)).A04(swipeableMediaTrayContainerView.A0E, threadThemeInfoBIk);
            C41706Jm9 c41706Jm9 = swipeableMediaTrayContainerView.A06;
            if (c41706Jm9 == null) {
                str = "swipeableMediaTrayHeaderController";
            } else {
                c41706Jm9.A0C.setColorFilter(iA04);
                c41706Jm9.A0B.setColorFilter(iA04);
                c41706Jm9.A00 = iA04;
                J6S j6s = swipeableMediaTrayContainerView.A05;
                if (j6s == null) {
                    str = "folderController";
                } else {
                    j6s.A08.setColorFilter(iA04);
                    C39195Iiq c39195IiqA0U = swipeableMediaTrayContainerView.A0U();
                    C84583wT c84583wT = (C84583wT) C273418w.A0D(c39195IiqA0U.A0O);
                    MigColorScheme migColorScheme = c39195IiqA0U.A0f;
                    if (migColorScheme == null) {
                        str = "colorScheme";
                    } else {
                        int iA03 = c84583wT.A03(migColorScheme, threadThemeInfoBIk);
                        ImageWithTextView imageWithTextView = c39195IiqA0U.A06;
                        str = "noMediaView";
                        if (imageWithTextView != null) {
                            imageWithTextView.setTextColor(iA03);
                            ImageWithTextView imageWithTextView2 = c39195IiqA0U.A06;
                            if (imageWithTextView2 != null) {
                                Drawable drawable = imageWithTextView2.A05;
                                if (drawable != null) {
                                    drawable.setColorFilter(iA03, PorterDuff.Mode.SRC_IN);
                                }
                                C273418w.A0G(c39195IiqA0U.A0O);
                                if (threadThemeInfoBIk != null && (i = threadThemeInfoBIk.A0K) != 0) {
                                    iA03 = i;
                                }
                                c39195IiqA0U.A0a.A0J = Integer.valueOf(iA03);
                                J3H j3h = c39195IiqA0U.A0b;
                                if (j3h != null) {
                                    C40268J7n c40268J7n = j3h.A01;
                                    c40268J7n.A00 = iA03;
                                    if (iA03 != 0) {
                                        c40268J7n.A0A = new C2O6(iA03, iA03);
                                        return;
                                    }
                                    return;
                                }
                                str = "gridOverlayController";
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(SwipeableMediaTrayContainerView swipeableMediaTrayContainerView, MigColorScheme migColorScheme) {
        String str;
        ImageWithTextView imageWithTextView;
        C24750yX.A0G(migColorScheme, 1);
        swipeableMediaTrayContainerView.A0E = migColorScheme;
        C39195Iiq c39195IiqA0U = swipeableMediaTrayContainerView.A0U();
        c39195IiqA0U.A0f = migColorScheme;
        c39195IiqA0U.A0a.A0G = migColorScheme;
        int iBHB = migColorScheme.BHB();
        RecyclerView recyclerView = c39195IiqA0U.A03;
        if (recyclerView != null) {
            AbstractC165617oR.A11(recyclerView, iBHB);
            ImageWithTextView imageWithTextView2 = c39195IiqA0U.A05;
            String str2 = "errorView";
            if (imageWithTextView2 != null) {
                AbstractC165617oR.A11(imageWithTextView2, iBHB);
                ImageWithTextView imageWithTextView3 = c39195IiqA0U.A06;
                str = "noMediaView";
                if (imageWithTextView3 != null) {
                    AbstractC165617oR.A11(imageWithTextView3, iBHB);
                    MigColorScheme migColorScheme2 = c39195IiqA0U.A0f;
                    if (migColorScheme2 != null) {
                        int iB7S = migColorScheme2.B7S();
                        ImageWithTextView imageWithTextView4 = c39195IiqA0U.A05;
                        if (imageWithTextView4 != null) {
                            imageWithTextView4.setTextColor(iB7S);
                            ImageWithTextView imageWithTextView5 = c39195IiqA0U.A06;
                            if (imageWithTextView5 != null) {
                                imageWithTextView5.setTextColor(iB7S);
                                Context context = c39195IiqA0U.getContext();
                                FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
                                boolean zA03 = ((C34331dm) C273418w.A0D(c39195IiqA0U.A07)).A03(fbUserSessionA0G, 37);
                                if (zA03) {
                                    imageWithTextView = c39195IiqA0U.A05;
                                    if (imageWithTextView != null) {
                                        MigColorScheme migColorScheme3 = c39195IiqA0U.A0f;
                                        if (migColorScheme3 != null) {
                                            imageWithTextView.setTextColor(migColorScheme3.BOc());
                                            View view = c39195IiqA0U.A00;
                                            if (view == null) {
                                                str2 = "loadingView";
                                            } else {
                                                MigColorScheme migColorScheme4 = c39195IiqA0U.A0f;
                                                if (migColorScheme4 != null) {
                                                    AbstractC165617oR.A11(view, migColorScheme4.BCk());
                                                    ImageWithTextView imageWithTextView6 = c39195IiqA0U.A06;
                                                    if (imageWithTextView6 != null) {
                                                        AbstractC36437HSs.A1H(AbstractC165617oR.A0D(c39195IiqA0U.A0E).A0A(zA03 ? EnumC34131dQ.A1c : EnumC34131dQ.A5e, iB7S), imageWithTextView6);
                                                        J3H j3h = c39195IiqA0U.A0b;
                                                        if (j3h == null) {
                                                            str = "gridOverlayController";
                                                        } else {
                                                            MigColorScheme migColorScheme5 = c39195IiqA0U.A0f;
                                                            if (migColorScheme5 != null) {
                                                                j3h.A01.A0E = migColorScheme5;
                                                                C39195Iiq.A00(fbUserSessionA0G, c39195IiqA0U);
                                                                J6S j6s = swipeableMediaTrayContainerView.A05;
                                                                if (j6s == null) {
                                                                    str2 = "folderController";
                                                                } else {
                                                                    MigColorScheme migColorScheme6 = swipeableMediaTrayContainerView.A0E;
                                                                    C24750yX.A0G(migColorScheme6, 0);
                                                                    j6s.A07 = migColorScheme6;
                                                                    C42553KBz c42553KBz = j6s.A05;
                                                                    if (c42553KBz != null) {
                                                                        c42553KBz.A08 = migColorScheme6;
                                                                    }
                                                                    C41706Jm9 c41706Jm9 = swipeableMediaTrayContainerView.A06;
                                                                    if (c41706Jm9 != null) {
                                                                        MigColorScheme migColorScheme7 = swipeableMediaTrayContainerView.A0E;
                                                                        C24750yX.A0G(migColorScheme7, 0);
                                                                        c41706Jm9.A0A = migColorScheme7;
                                                                        AbstractC22355AkG.A16(c41706Jm9.A0F, migColorScheme7);
                                                                        ECG.A1B(c41706Jm9.A0E, c41706Jm9.A0A);
                                                                        C18P.A11(c41706Jm9.A02, c41706Jm9.A0A);
                                                                        return;
                                                                    }
                                                                    str2 = "swipeableMediaTrayHeaderController";
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    ImageWithTextView imageWithTextView7 = c39195IiqA0U.A06;
                                    if (imageWithTextView7 != null) {
                                        AbstractC36436HSr.A14(context.getResources(), imageWithTextView7, 2132033811);
                                        imageWithTextView = c39195IiqA0U.A05;
                                        if (imageWithTextView != null) {
                                        }
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str2);
                    }
                    C24750yX.A0O("colorScheme");
                }
            } else {
                C24750yX.A0O(str2);
            }
            throw C0RU.createAndThrow();
        }
        str = "recyclerView";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final C39195Iiq A0U() {
        C39195Iiq c39195Iiq = this.A08;
        if (c39195Iiq != null) {
            return c39195Iiq;
        }
        C24750yX.A0O("photoGalleryView");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0V() {
        Context context = getContext();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        ReqContext reqContextA04 = C03H.A04("SwipeableMediaTrayContainerView", 0);
        try {
            if (this.A0B == null) {
                this.A0B = C18P.A0i();
                C7ZY c7zy = (C7ZY) C273418w.A0D(this.A0F);
                String str = this.A0B;
                if (str == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c7zy.A01(this.A02, this.A0A, str, AbstractC31971Xk.A00(context));
                C39195Iiq c39195IiqA0U = A0U();
                String str2 = this.A0B;
                if (str2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c39195IiqA0U.A0k = str2;
            }
            C39195Iiq c39195IiqA0U2 = A0U();
            C34698Gdq c34698Gdq = c39195IiqA0U2.A0T;
            c34698Gdq.A00 = new C37833HyS(c39195IiqA0U2, 1);
            c34698Gdq.A06 = new C40631JLz(Math.max(100, c39195IiqA0U2.A0a.A00 + 1));
            Capabilities capabilities = c39195IiqA0U2.A0h;
            if (capabilities != null) {
                C37524HsJ c37524HsJ = c39195IiqA0U2.A0a;
                if (C8Uf.A00(capabilities)) {
                    C273418w.A0G(c39195IiqA0U2.A08);
                    boolean z = C34781ei.A0W(AbstractC93734aB.A0B(c39195IiqA0U2), c39195IiqA0U2.A0d);
                    c37524HsJ.A0L = z;
                }
            }
            c39195IiqA0U2.A0U();
            Context contextA0B = AbstractC93734aB.A0B(c39195IiqA0U2);
            FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(contextA0B, 65552));
            J6S j6s = c39195IiqA0U2.A0W;
            if (j6s != null) {
                C24750yX.A0G(fbUserSessionA06, 0);
                J4I j4i = (J4I) C273418w.A0D(j6s.A02);
                ((C48Q) ((EXp) C273418w.A0D(j4i.A01))).A01 = new C37826HyL(fbUserSessionA06, j4i);
                EXp eXp = (EXp) C273418w.A0D(j4i.A01);
                LoadFolderParams loadFolderParams = new LoadFolderParams();
                loadFolderParams.A00 = false;
                loadFolderParams.A01 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                eXp.DCN(loadFolderParams);
                j6s.A08.setVisibility(4);
                j6s.A09.setVisibility(4);
            }
            String str3 = "swipeableMediatrayPermissionRequestViewStubHolder";
            C41709JmE c41709JmE = (C41709JmE) C273418w.A0D(c39195IiqA0U2.A0F);
            String[] strArr = c39195IiqA0U2.A0p;
            if (strArr != null) {
                if (c41709JmE.A02(strArr)) {
                    View view = c39195IiqA0U2.A00;
                    if (view != null) {
                        view.setImportantForAccessibility(0);
                        ImageWithTextView imageWithTextView = c39195IiqA0U2.A05;
                        if (imageWithTextView != null) {
                            imageWithTextView.setImportantForAccessibility(0);
                            A01(fbUserSessionA0G, this);
                            if (reqContextA04 == null) {
                            }
                        }
                        C24750yX.A0O("errorView");
                    }
                    C24750yX.A0O("loadingView");
                } else {
                    ImageWithTextView imageWithTextView2 = c39195IiqA0U2.A05;
                    if (imageWithTextView2 != null) {
                        imageWithTextView2.setImportantForAccessibility(4);
                        View view2 = c39195IiqA0U2.A00;
                        if (view2 != null) {
                            view2.setImportantForAccessibility(4);
                            C43961wV c43961wV = c39195IiqA0U2.A0g;
                            if (c43961wV != null) {
                                c43961wV.A04();
                                View view3 = c39195IiqA0U2.A00;
                                if (view3 != null) {
                                    view3.setVisibility(8);
                                    C39195Iiq.A04(c39195IiqA0U2, false);
                                    J6S j6s2 = c39195IiqA0U2.A0W;
                                    if (j6s2 != null) {
                                        j6s2.A08.setVisibility(4);
                                        j6s2.A09.setVisibility(4);
                                    }
                                    if (!C39195Iiq.A0q && !AbstractC31971Xk.A00(contextA0B)) {
                                        C39195Iiq.A0q = true;
                                        C39195Iiq.A02(c39195IiqA0U2, null);
                                    }
                                    A01(fbUserSessionA0G, this);
                                    if (reqContextA04 == null) {
                                        reqContextA04.close();
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        C24750yX.A0O("loadingView");
                    }
                    C24750yX.A0O("errorView");
                }
            }
            str3 = "storagePermissions";
            C24750yX.A0O(str3);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }

    public final void A0W(C0X0 c0x0) {
        this.A01 = c0x0;
        C39195Iiq c39195IiqA0U = A0U();
        Context context = c39195IiqA0U.getContext();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        C273418w.A0G(c39195IiqA0U.A0N);
        C24750yX.A0G(fbUserSessionA0G, 1);
        C40261J7b c40261J7b = new C40261J7b();
        c40261J7b.A02 = fbUserSessionA0G;
        c40261J7b.A00 = context;
        c40261J7b.A01 = c0x0;
        c40261J7b.A03 = C273318u.A01(context, 83179);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39195IiqA0U.A0c = c40261J7b;
        ThreadKey threadKey = c39195IiqA0U.A0d;
        if (threadKey != null) {
            ThreadSummary threadSummary = c39195IiqA0U.A0e;
            c40261J7b.A04 = threadKey;
            c40261J7b.A05 = threadSummary;
        }
        c39195IiqA0U.A01 = c0x0;
    }

    public final void A0X(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        ReqContext reqContextA04 = C03H.A04("SwipeableMediaTrayContainerView", 0);
        try {
            C39195Iiq c39195IiqA0U = A0U();
            c39195IiqA0U.A0T.AEA();
            C39195Iiq.A04(c39195IiqA0U, false);
            C37524HsJ c37524HsJ = c39195IiqA0U.A0a;
            c37524HsJ.A0J();
            DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c37524HsJ.A02;
            if (dialogInterfaceC37358Hog != null) {
                dialogInterfaceC37358Hog.dismiss();
            }
            RecyclerView recyclerView = c39195IiqA0U.A03;
            if (recyclerView == null) {
                C24750yX.A0O("recyclerView");
                throw C0RU.createAndThrow();
            }
            recyclerView.A0z(0);
            DialogC37024HhJ dialogC37024HhJ = c39195IiqA0U.A04;
            if (dialogC37024HhJ != null) {
                dialogC37024HhJ.dismiss();
            }
            J6S j6s = c39195IiqA0U.A0W;
            if (j6s != null) {
                j6s.A05.Bws();
            }
            c39195IiqA0U.A0V(C0RG.A00);
            A01(fbUserSession, this);
            A02(null, this, false);
            String str = this.A0B;
            if (str != null) {
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C7ZY) C273418w.A0D(this.A0F)).A00), "msg_media_picker_did_close");
                if (c62112rgA0A.isSampled()) {
                    AbstractC36437HSs.A1O(c62112rgA0A, str);
                }
                this.A0B = null;
                A0U().A0k = null;
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00bd A[PHI: r2
      0x00bd: PHI (r2v1 X.5TN) = (r2v0 X.5TN), (r2v9 X.5TN) binds: [B:64:0x001f, B:66:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0Y(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary) {
        Context context;
        if (!threadKey.equals(this.A0A)) {
            this.A0A = threadKey;
        }
        C41706Jm9 c41706Jm9 = this.A06;
        if (c41706Jm9 == null) {
            C24750yX.A0O("swipeableMediaTrayHeaderController");
        } else {
            C5TN c5tnA04 = ((C5TM) AbstractC29061Hl.A04(c41706Jm9.A01, fbUserSession, 65584)).A04(threadSummary);
            if (c5tnA04 == null) {
                c5tnA04 = C5TM.A03(((C48332Ba) C1C7.A05(fbUserSession, 65744)).A00(ThreadKey.A0R(threadKey)));
                String strA01 = c5tnA04 == null ? null : ((C125465vQ) C273418w.A0D(c41706Jm9.A06)).A01(c5tnA04, -1);
                boolean zA15 = threadKey.A15();
                c41706Jm9.A0K = zA15;
                String strA0l = (strA01 == null || (context = c41706Jm9.A01) == null) ? null : AbstractC93744aC.A0l(context.getResources(), strA01, 2132033804);
                c41706Jm9.A0G = strA0l;
                BetterTextView betterTextView = c41706Jm9.A0E;
                betterTextView.setText(strA0l);
                betterTextView.setVisibility(strA0l == null ? 8 : 0);
                C41706Jm9 c41706Jm92 = this.A06;
                if (c41706Jm92 != null) {
                    C272118f.A01(69506);
                    boolean z = c41706Jm92.A0L;
                    if (!zA15) {
                        boolean z2 = threadKey.A1S();
                        c41706Jm92.A0L = z2;
                        if (z != z2) {
                            C41706Jm9.A00(c41706Jm92);
                        }
                        C41706Jm9 c41706Jm93 = this.A06;
                        if (c41706Jm93 != null) {
                            if (c41706Jm93.A08.A00(fbUserSession)) {
                                c41706Jm93.A0J = AbstractC131636Hp.A01();
                            }
                            if (this.A06 != null) {
                                C39195Iiq c39195IiqA0U = A0U();
                                c39195IiqA0U.A0e = threadSummary;
                                if (!threadKey.equals(c39195IiqA0U.A0d)) {
                                    c39195IiqA0U.A0d = threadKey;
                                    c39195IiqA0U.A0S = null;
                                }
                                C40261J7b c40261J7b = c39195IiqA0U.A0c;
                                if (c40261J7b != null) {
                                    c40261J7b.A04 = threadKey;
                                    c40261J7b.A05 = threadSummary;
                                }
                                J3H j3h = c39195IiqA0U.A0b;
                                if (j3h != null) {
                                    C40268J7n c40268J7n = j3h.A01;
                                    c40268J7n.A0C = threadKey;
                                    if (threadSummary != null) {
                                        c40268J7n.A0D = threadSummary;
                                    }
                                    A03(this);
                                    return;
                                }
                                C24750yX.A0O("gridOverlayController");
                            }
                        }
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    public final boolean A0Z(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC44523Ky5 interfaceC44523Ky5 = this.A04;
        if (interfaceC44523Ky5 == null || !interfaceC44523Ky5.ADQ()) {
            return false;
        }
        C39195Iiq c39195IiqA0U = A0U();
        if (C18N.A0d(c39195IiqA0U.A0a.A0K).isEmpty()) {
            A0U().A0V(C0RG.A00);
            interfaceC44523Ky5.A8K();
            C41706Jm9 c41706Jm9 = this.A06;
            if (c41706Jm9 == null) {
                C24750yX.A0O("swipeableMediaTrayHeaderController");
                throw C0RU.createAndThrow();
            }
            if (!c41706Jm9.A08.A00(fbUserSession)) {
                return true;
            }
            c41706Jm9.A0J = AbstractC131636Hp.A01();
            return true;
        }
        C37893Hzj c37893HzjA05 = ((C93784aG) C273418w.A0D(c39195IiqA0U.A0D)).A05(AbstractC93734aB.A0B(c39195IiqA0U));
        c37893HzjA05.A03(2132033798);
        c37893HzjA05.A02(2132033797);
        c37893HzjA05.A04(new DialogInterfaceOnClickListenerC42079Jv8(0), 2132033795);
        c37893HzjA05.A05(DialogInterfaceOnClickListenerC42096JvP.A00(c39195IiqA0U, 13), 2132033796);
        ((C41804Jnv) c37893HzjA05).A01.A0I = true;
        DialogC37024HhJ dialogC37024HhJA00 = c37893HzjA05.A00();
        c39195IiqA0U.A04 = dialogC37024HhJA00;
        JFP.A00(dialogC37024HhJA00);
        return true;
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getSize(i) != this.A00) {
            this.A00 = View.MeasureSpec.getSize(i);
        }
        if (View.MeasureSpec.getSize(i2) != this.A0C) {
            this.A0C = View.MeasureSpec.getSize(i2);
        }
        C39195Iiq c39195IiqA0U = A0U();
        int dimensionPixelSize = this.A00 / AbstractC36437HSs.A0S(this).getDimensionPixelSize(2132344937);
        if (dimensionPixelSize <= 0) {
            dimensionPixelSize = 3;
        }
        GridLayoutManager gridLayoutManager = c39195IiqA0U.A02;
        if (gridLayoutManager == null) {
            C24750yX.A0O("layoutManager");
            throw C0RU.createAndThrow();
        }
        gridLayoutManager.A25(dimensionPixelSize);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeableMediaTrayContainerView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A0G = C273518x.A00(114892);
        this.A0H = C273318u.A00(67372);
        this.A0F = C273318u.A00(69240);
        this.A0E = LightColorScheme.A00();
        this.A02 = ComposerInitParamsSpec$ComposerLaunchSource.A06;
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeableMediaTrayContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A0G = C273518x.A00(114892);
        this.A0H = C273318u.A00(67372);
        this.A0F = C273318u.A00(69240);
        this.A0E = LightColorScheme.A00();
        this.A02 = ComposerInitParamsSpec$ComposerLaunchSource.A06;
        A00();
    }
}
