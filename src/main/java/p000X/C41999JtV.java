package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.media.picker.MediaPickerTitleView;
import com.facebook.messaging.permissions.PermissionRequestIconView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.JtV */
/* loaded from: classes8.dex */
public final class C41999JtV {
    public int A00;
    public Context A01;
    public ContentObserver A02;
    public ViewGroup A03;
    public ProgressBar A04;
    public TextView A05;
    public RecyclerView A06;
    public FbUserSession A07;
    public DialogC37024HhJ A08;
    public DialogC37024HhJ A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public LithoView A0N;
    public MediaPickerEnvironment A0O;
    public JXR A0P;
    public InterfaceC44521Ky3 A0Q;
    public InterfaceC44615KzZ A0R;
    public JXS A0S;
    public MediaPickerTitleView A0T;
    public C6HV A0U;
    public MigColorScheme A0V;
    public FbImageButton A0W;
    public FbImageButton A0X;
    public C43961wV A0Y;
    public C43961wV A0Z;
    public C43961wV A0a;
    public String A0b;
    public boolean A0c;
    public View A0d;
    public InterfaceC165107nL A0e;
    public boolean A0f;

    private void A00() {
        C0M4 c0m4 = this.A0G;
        C41709JmE c41709JmE = (C41709JmE) c0m4.get();
        c0m4.get();
        String[] strArrA01 = AbstractC105624xc.A01(this.A03.getContext(), new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, true);
        boolean z = false;
        C24750yX.A0G(strArrA01, 0);
        if (c41709JmE.A01() && !C41709JmE.A00(c41709JmE, strArrA01)) {
            z = true;
        }
        LithoView lithoView = this.A0N;
        if (lithoView == null || !z) {
            return;
        }
        lithoView.setVisibility(0);
    }

    public static void A01(C41999JtV c41999JtV) {
        Context context;
        float f;
        View view = c41999JtV.A0d;
        if (view != null) {
            MediaPickerEnvironment mediaPickerEnvironment = c41999JtV.A0O;
            if (!mediaPickerEnvironment.A0K) {
                if (!mediaPickerEnvironment.A06 || mediaPickerEnvironment.A0F) {
                    context = view.getContext();
                    f = 56.0f;
                } else if (c41999JtV.A0P == null || c41999JtV.A0f) {
                    context = view.getContext();
                    f = 38.0f;
                }
                view.setPadding(0, C0CS.A00(context, f), 0, 0);
                return;
            }
            view.setPadding(0, 0, 0, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C41999JtV c41999JtV) {
        boolean z;
        JXS jxs = c41999JtV.A0S;
        if (jxs != null) {
            MediaPickerEnvironment mediaPickerEnvironment = jxs.A0A;
            if (mediaPickerEnvironment.A0C) {
                C147906v1 c147906v1 = new C147906v1(mediaPickerEnvironment);
                c147906v1.A0L = !jxs.A0A.A0E;
                MediaPickerEnvironment mediaPickerEnvironment2 = new MediaPickerEnvironment(c147906v1);
                jxs.A0A = mediaPickerEnvironment2;
                C40296J8r c40296J8rA00 = JXS.A00(mediaPickerEnvironment2, !mediaPickerEnvironment2.A0E, false);
                C37520HsF c37520HsF = jxs.A0G;
                if (c37520HsF != null) {
                    c37520HsF.A0F = c40296J8rA00;
                    c37520HsF.A0K.clear();
                    c37520HsF.A0B(0, c37520HsF.getItemCount(), new C41613JkT(false, true, true));
                    jxs.A0G.A07();
                }
            }
        }
        FbImageButton fbImageButton = c41999JtV.A0X;
        if (fbImageButton != null) {
            JXS jxs2 = c41999JtV.A0S;
            if (jxs2 != null) {
                boolean z2 = jxs2.A0A.A0E;
                fbImageButton.setSelected(!z2);
            }
        }
        JXS jxs3 = c41999JtV.A0S;
        if (jxs3 != null) {
            z = jxs3.A0A.A0E;
        }
        c41999JtV.A04(z);
    }

    public static void A03(C41999JtV c41999JtV, RequestPermissionsConfig requestPermissionsConfig) {
        C39008Ieg c39008Ieg = new C39008Ieg(c41999JtV);
        c41999JtV.A0G.get();
        String[] strArrA01 = AbstractC105624xc.A01(c41999JtV.A03.getContext(), new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, true);
        InterfaceC165107nL interfaceC165107nL = c41999JtV.A0e;
        if (interfaceC165107nL != null) {
            if (requestPermissionsConfig == null) {
                interfaceC165107nL.AHf(c39008Ieg, strArrA01);
            } else {
                interfaceC165107nL.AHe(requestPermissionsConfig, c39008Ieg, strArrA01);
            }
        }
        InterfaceC44615KzZ interfaceC44615KzZ = c41999JtV.A0R;
        if (interfaceC44615KzZ != null) {
            interfaceC44615KzZ.AHg(c39008Ieg, strArrA01);
        }
    }

    private void A04(boolean z) {
        FbImageButton fbImageButton = this.A0X;
        if (fbImageButton != null) {
            JXS jxs = this.A0S;
            if (jxs == null || !jxs.A0A.A0C) {
                fbImageButton.setVisibility(8);
                return;
            }
            boolean z2 = this.A0O.A0F;
            float f = 0.5f;
            boolean zA0B = A0B();
            if (!z2 ? zA0B || !z : !zA0B && z) {
                f = 1.0f;
            }
            fbImageButton.setAlpha(f);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    public void A05() {
        C42553KBz c42553KBzA0c;
        C40260J7a c40260J7a;
        ViewGroup viewGroup = this.A03;
        this.A04 = (ProgressBar) viewGroup.findViewById(R.id._name_removed__res_0x7f0b0ccc);
        this.A06 = (RecyclerView) viewGroup.requireViewById(R.id._name_removed__res_0x7f0b1144);
        this.A0N = AbstractC22352AkD.A0R(viewGroup, R.id._name_removed__res_0x7f0b0d89);
        this.A0d = viewGroup.findViewById(R.id._name_removed__res_0x7f0b0d87);
        this.A0Y = AbstractC22364AkP.A0a(viewGroup, R.id._name_removed__res_0x7f0b07dc);
        MediaPickerEnvironment mediaPickerEnvironment = this.A0O;
        MigColorScheme migColorSchemeA0v = ECF.A0v(mediaPickerEnvironment.A07 ? this.A0A : this.A0M);
        this.A0V = migColorSchemeA0v;
        this.A00 = migColorSchemeA0v.BCT();
        this.A0b = viewGroup.getResources().getString(2132027161);
        this.A02 = new C37037HhW(AnonymousClass001.A09(), this, 2);
        Context context = this.A01;
        context.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, this.A02);
        context.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, this.A02);
        if (!this.A0O.A0F || C6HW.A04(this.A0U)) {
            C43961wV c43961wVA0a = AbstractC22364AkP.A0a(viewGroup, R.id._name_removed__res_0x7f0b12f5);
            this.A0Z = c43961wVA0a;
            c43961wVA0a.A02 = new KHW(this, 4);
        }
        C43961wV c43961wVA0a2 = AbstractC22364AkP.A0a(viewGroup, R.id._name_removed__res_0x7f0b15a4);
        this.A0a = c43961wVA0a2;
        c43961wVA0a2.A02 = new KHW(this, 5);
        if (mediaPickerEnvironment.A0F) {
            AbstractC22355AkG.A16(AbstractC165607oQ.A0B(viewGroup, R.id._name_removed__res_0x7f0b15a5), this.A0V);
            TextView textViewA0B = AbstractC165607oQ.A0B(viewGroup.requireViewById(R.id._name_removed__res_0x7f0b0ee1), R.id._name_removed__res_0x7f0b00eb);
            this.A05 = textViewA0B;
            AbstractC22355AkG.A16(textViewA0B, this.A0V);
        }
        C4MP c4mpA0t = AbstractC36435HSq.A0t(this.A0B);
        MigColorScheme migColorScheme = this.A0V;
        AbstractC272018e.A0F(c4mpA0t);
        try {
            JXR jxr = new JXR();
            jxr.A02 = C271918d.A00(515);
            jxr.A03 = C271918d.A00(516);
            jxr.A05 = AbstractC36436HSr.A0a();
            jxr.A0I = AnonymousClass001.A0t();
            jxr.A0H = AnonymousClass001.A0t();
            jxr.A0G = C0RG.A00;
            jxr.A00 = viewGroup.getContext();
            jxr.A04 = C271918d.A00(517);
            jxr.A01 = viewGroup;
            jxr.A07 = mediaPickerEnvironment;
            jxr.A0E = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A0P = jxr;
            FbUserSession fbUserSession = this.A07;
            ViewGroup viewGroup2 = jxr.A01;
            MediaPickerTitleView mediaPickerTitleView = (MediaPickerTitleView) viewGroup2.requireViewById(R.id._name_removed__res_0x7f0b1148);
            jxr.A0F = (FbImageButton) viewGroup2.findViewById(R.id._name_removed__res_0x7f0b1727);
            MediaPickerEnvironment mediaPickerEnvironment2 = jxr.A07;
            C45761zk c45761zkA0q = AbstractC36435HSq.A0q(jxr.A05);
            MigColorScheme migColorScheme2 = jxr.A0E;
            C40260J7a c40260J7a2 = new C40260J7a();
            c40260J7a2.A03 = mediaPickerTitleView;
            c40260J7a2.A02 = mediaPickerEnvironment2;
            c40260J7a2.A01 = c45761zkA0q;
            c40260J7a2.A04 = migColorScheme2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mediaPickerTitleView.getLayoutParams();
            if (layoutParams != null) {
                MediaPickerEnvironment mediaPickerEnvironment3 = c40260J7a2.A02;
                if (mediaPickerEnvironment3.A0H) {
                    MigColorScheme migColorScheme3 = c40260J7a2.A04;
                    AbstractC22355AkG.A16(mediaPickerTitleView, migColorScheme3);
                    mediaPickerTitleView.A05(migColorScheme3.B7S());
                }
                if (mediaPickerEnvironment3.A0F) {
                    Context context2 = mediaPickerTitleView.getContext();
                    DisplayMetrics displayMetricsA08 = C18O.A08(context2);
                    int iMin = Math.min(displayMetricsA08.widthPixels, displayMetricsA08.heightPixels);
                    if (mediaPickerEnvironment3.A0C) {
                        int i = (int) (iMin * 0.3f);
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i;
                        layoutParams.setMarginStart(i);
                    } else {
                        int i2 = (int) (iMin * 0.05f);
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i2;
                        layoutParams.setMarginEnd(i2);
                        layoutParams.gravity = 8388613;
                    }
                    MigColorScheme migColorScheme4 = c40260J7a2.A04;
                    C18P.A11(mediaPickerTitleView, migColorScheme4);
                    AbstractC22355AkG.A16(mediaPickerTitleView, migColorScheme4);
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 8;
                    mediaPickerTitleView.setText("");
                    AbstractC36437HSs.A1H(c40260J7a2.A01.A0A(EnumC34131dQ.A5f, migColorScheme4.B7S()), mediaPickerTitleView);
                    AbstractC165607oQ.A1E(context2, mediaPickerTitleView, 2132025403);
                } else if (mediaPickerEnvironment3.A06 || mediaPickerEnvironment3.A0K) {
                    Context context3 = mediaPickerTitleView.getContext();
                    int iA00 = C0CS.A00(context3, 16.0f);
                    int iA002 = C0CS.A00(context3, 10.0f);
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = iA00;
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = iA00;
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iA002;
                    layoutParams.gravity = 8388611;
                    ((ViewGroup.LayoutParams) layoutParams).height = -2;
                    mediaPickerTitleView.setTextAppearance(context3, C01942._name_removed__res_0x7f1f025b);
                    mediaPickerTitleView.setPaddingRelative(0, 0, 0, 0);
                    mediaPickerTitleView.setClickable(false);
                    mediaPickerTitleView.A04(false);
                    mediaPickerTitleView.setText("");
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = mediaPickerTitleView.getCompoundPaddingRight() / 2;
                }
                mediaPickerTitleView.setLayoutParams(layoutParams);
                Drawable drawable = c40260J7a2.A03.A05;
                if (c40260J7a2.A00 == null && drawable != null) {
                    ValueAnimator duration = ValueAnimator.ofInt(0, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS).setDuration(100L);
                    c40260J7a2.A00 = duration;
                    AbstractC36437HSs.A1A(duration);
                    c40260J7a2.A00.addUpdateListener(new C42055Jug(drawable, c40260J7a2));
                }
                AbstractC36435HSq.A1S(mediaPickerTitleView);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            jxr.A0C = c40260J7a2;
            if (mediaPickerEnvironment2.A0D) {
                C4MP c4mpA0t2 = AbstractC36435HSq.A0t(jxr.A03);
                Context context4 = jxr.A00;
                AbstractC272018e.A0F(c4mpA0t2);
                C42552KBy c42552KBy = new C42552KBy();
                c42552KBy.A06 = C271918d.A00(514);
                c42552KBy.A04 = fbUserSession;
                c42552KBy.A01 = context4;
                c42552KBy.A05 = AbstractC22352AkD.A0J(context4, 66204);
                c42552KBy.A02 = viewGroup2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c42553KBzA0c = c42552KBy;
            } else {
                c42553KBzA0c = ((HTL) jxr.A02.get()).A0c(viewGroup2, fbUserSession);
            }
            jxr.A08 = c42553KBzA0c;
            c42553KBzA0c.D0i(new C42551KBx(fbUserSession, jxr));
            c42553KBzA0c.Cxj(AbstractC36437HSs.A0X(viewGroup2).heightPixels - AbstractC36437HSs.A0S(viewGroup2).getDimensionPixelSize(C01882._name_removed__res_0x7f190039));
            jxr.A08.D1N(migColorScheme2);
            C4MP c4mpA0t3 = AbstractC36435HSq.A0t(jxr.A04);
            Context context5 = jxr.A00;
            AbstractC272018e.A0F(c4mpA0t3);
            J6H j6h = new J6H();
            j6h.A01 = fbUserSession;
            j6h.A00 = context5;
            j6h.A02 = AbstractC22352AkD.A0J(context5, 99388);
            j6h.A04 = mediaPickerEnvironment2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            jxr.A0B = j6h;
            j6h.A06 = new C40730JPz(fbUserSession, jxr);
            j6h.A05 = new JM0(jxr);
            JXR jxr2 = this.A0P;
            jxr2.A09 = new JM1(this);
            jxr2.A0A = new JM2(this);
            if ((mediaPickerEnvironment.A06 || mediaPickerEnvironment.A0K) && (c40260J7a = jxr2.A0C) != null) {
                MediaPickerTitleView mediaPickerTitleView2 = c40260J7a.A03;
                mediaPickerTitleView2.A04(false);
                mediaPickerTitleView2.setClickable(false);
            }
            C4MP c4mpA0t4 = AbstractC36435HSq.A0t(this.A0I);
            RecyclerView recyclerView = this.A06;
            C6HV c6hv = this.A0U;
            AbstractC272018e.A0F(c4mpA0t4);
            JXS jxs = new JXS();
            HTL htlA0s = AbstractC36435HSq.A0s(115488);
            jxs.A05 = htlA0s;
            HTL htlA0s2 = AbstractC36435HSq.A0s(525);
            jxs.A08 = htlA0s2;
            jxs.A04 = AbstractC36435HSq.A0s(526);
            jxs.A06 = AbstractC36435HSq.A0s(527);
            jxs.A07 = AbstractC36435HSq.A0s(528);
            jxs.A09 = C271918d.A00(66050);
            jxs.A0H = (JQC) C272118f.A01(114869);
            jxs.A01 = fbUserSession;
            jxs.A00 = recyclerView;
            jxs.A0A = mediaPickerEnvironment;
            jxs.A0I = c6hv;
            Context context6 = recyclerView.getContext();
            C36477HUt c36477HUtA08 = htlA0s.A08(context6, "android_messenger_media_picker_scroll_perf");
            jxs.A02 = c36477HUtA08;
            c36477HUtA08.A0L = new JM6(jxs);
            AbstractC272018e.A0F(htlA0s2);
            try {
                K5E k5e = new K5E();
                k5e.A0E = AnonymousClass001.A0t();
                k5e.A0D = new RunnableC42911KQp(k5e);
                k5e.A04 = 0L;
                k5e.A03 = 0L;
                k5e.A06 = fbUserSession;
                k5e.A05 = context6;
                C271818c c271818cA00 = C271818c.A00(131128);
                C36474HUq c36474HUq = (C36474HUq) C272118f.A01(114888);
                C51832Rj c51832Rj = (C51832Rj) C272118f.A01(16792);
                C27801Bb c27801BbA0U = ECF.A0U(context6, 49668);
                C40379JBw c40379JBw = (C40379JBw) C272118f.A01(114887);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                k5e.A0B = c271818cA00;
                C58443TFz c58443TFz = (C58443TFz) AbstractC272018e.A05(164006);
                k5e.A09 = c58443TFz;
                c58443TFz.A02 = k5e;
                k5e.A08 = c36474HUq;
                k5e.A0A = c51832Rj;
                k5e.A0C = c27801BbA0U;
                k5e.A07 = c40379JBw;
                k5e.A02 = 5505194;
                k5e.A0I = C18N.A1X(interfaceC90164IoA08, 36314584142914114L);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                jxs.A03 = k5e;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A0S = jxs;
                RecyclerView recyclerView2 = jxs.A00;
                recyclerView2.A1D(null);
                Context context7 = recyclerView2.getContext();
                GridLayoutManager gridLayoutManager = new GridLayoutManager(context7, 3);
                gridLayoutManager.A1y(1);
                MediaPickerEnvironment mediaPickerEnvironment4 = jxs.A0A;
                if (mediaPickerEnvironment4.A0F && !mediaPickerEnvironment4.A08 && !((J7G) C1C7.A04(jxs.A01, 101167)).A00(fbUserSession, jxs.A0I)) {
                    gridLayoutManager.A03 = new C36975HgP(jxs, 2);
                }
                recyclerView2.A1G(gridLayoutManager);
                recyclerView2.A1J(new C37552Hsl(fbUserSession, jxs));
                int iA07 = context7 == null ? 4 : AbstractC36436HSr.A07(context7.getResources());
                C37531HsQ c37531HsQ = new C37531HsQ();
                c37531HsQ.A00 = iA07;
                recyclerView2.A1E(c37531HsQ);
                HTL htl = jxs.A07;
                MediaPickerEnvironment mediaPickerEnvironment5 = jxs.A0A;
                C37520HsF c37520HsFA0f = htl.A0f(context7, fbUserSession, JXS.A00(mediaPickerEnvironment5, !mediaPickerEnvironment5.A0E, false), jxs.A0I, AbstractC22353AkE.A0q(mediaPickerEnvironment5.A0O), mediaPickerEnvironment5.A02);
                jxs.A0G = c37520HsFA0f;
                c37520HsFA0f.A0D(true);
                c37520HsFA0f.A0C = new KC8(fbUserSession, jxs);
                recyclerView2.A19(c37520HsFA0f);
                if (jxs.A0B == null) {
                    HTL htl2 = jxs.A04;
                    RecyclerView recyclerView3 = jxs.A00;
                    Context context8 = recyclerView3.getContext();
                    AbstractC272018e.A0F(htl2);
                    C40287J8i c40287J8i = new C40287J8i();
                    c40287J8i.A00 = context8;
                    c40287J8i.A02 = recyclerView3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    jxs.A0B = c40287J8i;
                    if (c40287J8i.A01 == null && c40287J8i.A05 == null) {
                        RecyclerView recyclerView4 = c40287J8i.A02;
                        AbstractC882949k abstractC882949k = recyclerView4.A0K;
                        if (abstractC882949k instanceof GridLayoutManager) {
                            C4K7 c4k7 = recyclerView4.A0H;
                            if (c4k7 instanceof C37520HsF) {
                                c40287J8i.A01 = (GridLayoutManager) abstractC882949k;
                                c40287J8i.A05 = (C37520HsF) c4k7;
                                ViewTreeObserverOnGlobalLayoutListenerC42264K0v viewTreeObserverOnGlobalLayoutListenerC42264K0v = new ViewTreeObserverOnGlobalLayoutListenerC42264K0v(fbUserSession, c40287J8i);
                                c40287J8i.A03 = viewTreeObserverOnGlobalLayoutListenerC42264K0v;
                                RecyclerView recyclerView5 = viewTreeObserverOnGlobalLayoutListenerC42264K0v.A01.A02;
                                if (recyclerView5 != null && recyclerView5.getViewTreeObserver() != null) {
                                    recyclerView5.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC42264K0v);
                                }
                            }
                        }
                    }
                }
                jxs.A0F = new JQ2(fbUserSession, jxs);
                ((C131646Hq) jxs.A09.get()).A00(fbUserSession, jxs.A0A.A01).A6L(jxs.A0F);
                HTL htl3 = jxs.A06;
                MediaPickerEnvironment mediaPickerEnvironment6 = jxs.A0A;
                AbstractC272018e.A0F(htl3);
                JUS jus = new JUS();
                jus.A07 = (JQC) C272118f.A01(114869);
                jus.A02 = C271918d.A00(69239);
                jus.A01 = fbUserSession;
                jus.A00 = context7;
                jus.A03 = (C34698Gdq) AbstractC272018e.A07(context7, 100939);
                jus.A04 = mediaPickerEnvironment6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                jxs.A0E = jus;
                jus.A05 = new JM7(jxs);
                jus.A06 = new JM8(jxs);
                JXS jxs2 = this.A0S;
                jxs2.A0C = new JM3(this);
                jxs2.A0D = new JQ0(fbUserSession, this);
                this.A0X = (FbImageButton) viewGroup.findViewById(R.id._name_removed__res_0x7f0b1727);
                FbImageButton fbImageButton = (FbImageButton) viewGroup.findViewById(R.id._name_removed__res_0x7f0b1726);
                this.A0W = fbImageButton;
                if (fbImageButton != null) {
                    fbImageButton.setOnClickListener(new K09(this, 74));
                }
                boolean z = mediaPickerEnvironment.A0C;
                FbImageButton fbImageButton2 = this.A0X;
                if (z) {
                    if (fbImageButton2 != null) {
                        K0A.A02(fbImageButton2, fbUserSession, this, 37);
                        FbImageButton fbImageButton3 = this.A0X;
                        C0M4 c0m4 = this.A0E;
                        AbstractC36436HSr.A1G(fbImageButton3, EnumC34131dQ.A5f, AbstractC36435HSq.A0q(c0m4));
                        Drawable drawable2 = this.A0X.getDrawable();
                        Preconditions.checkNotNull(drawable2);
                        drawable2.setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
                        if (this.A0O.A0F) {
                            AbstractC36436HSr.A1H(this.A0X, EnumC34131dQ.A1p, AbstractC36435HSq.A0q(c0m4), this.A0V.B7S());
                        }
                    }
                    A04(true);
                } else if (fbImageButton2 != null) {
                    fbImageButton2.setVisibility(8);
                    this.A0X = null;
                }
                this.A0T = (MediaPickerTitleView) viewGroup.findViewById(R.id._name_removed__res_0x7f0b1148);
                A01(this);
                LithoView lithoView = this.A0N;
                if (lithoView != null) {
                    MigColorScheme migColorScheme5 = this.A0V;
                    lithoView.A11(new C24921Bna(migColorScheme5, new C28923Diy(this, 4), migColorScheme5.BHB()));
                }
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        } catch (Throwable th2) {
            AbstractC272018e.A0D();
            throw th2;
        }
    }

    public void A06() {
        JXR jxr = this.A0P;
        if (jxr != null) {
            InterfaceC44604KzO interfaceC44604KzO = jxr.A08;
            if (interfaceC44604KzO != null) {
                interfaceC44604KzO.D9M();
            }
            this.A0f = true;
            InterfaceC44615KzZ interfaceC44615KzZ = this.A0R;
            if (interfaceC44615KzZ != null) {
                interfaceC44615KzZ.C6c();
            }
        }
    }

    public void A07(FbUserSession fbUserSession) {
        C37520HsF c37520HsF;
        JXR jxr = this.A0P;
        if (jxr != null && jxr.A0C != null) {
            boolean zIsEmpty = jxr.A0I.isEmpty();
            MediaPickerTitleView mediaPickerTitleView = jxr.A0C.A03;
            boolean z = zIsEmpty ? false : true;
            mediaPickerTitleView.A04(z);
            mediaPickerTitleView.setClickable(z);
        }
        JXS jxs = this.A0S;
        if (jxs != null && (c37520HsF = jxs.A0G) != null) {
            c37520HsF.A0F = JXS.A00(jxs.A0A, !r1.A0E, false);
            c37520HsF.A0K.clear();
            c37520HsF.A0B(0, c37520HsF.getItemCount(), new C41613JkT(false, true, true));
            C40287J8i c40287J8i = jxs.A0B;
            if (c40287J8i != null) {
                c40287J8i.A01(fbUserSession);
            }
        }
        InterfaceC44615KzZ interfaceC44615KzZ = this.A0R;
        if (interfaceC44615KzZ != null) {
            interfaceC44615KzZ.CTE();
        }
    }

    public void A08(FbUserSession fbUserSession) {
        C40974Ja4 c40974Ja4 = (C40974Ja4) AbstractC272018e.A05(115652);
        J7G j7g = (J7G) C1C7.A04(fbUserSession, 101167);
        boolean z = false;
        try {
            if (((C45611zV) C273418w.A0D(j7g.A01)).A0H()) {
                if (AnonymousClass001.A1U(j7g.A02.get(3L, TimeUnit.SECONDS))) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        c40974Ja4.A03(C2KN.A0T, z ? C2KO.A15 : C2KO.A14, C2KS.A0v, this.A0U);
        InterfaceC44521Ky3 interfaceC44521Ky3 = this.A0Q;
        if (interfaceC44521Ky3 == null || !interfaceC44521Ky3.BW4()) {
            return;
        }
        C0M4 c0m4 = this.A0G;
        C41709JmE c41709JmE = (C41709JmE) c0m4.get();
        c0m4.get();
        if (!c41709JmE.A02(AbstractC105624xc.A01(this.A03.getContext(), new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, true))) {
            A09(fbUserSession, C0RG.A0Y);
            return;
        }
        JXS jxs = this.A0S;
        if (jxs != null) {
            jxs.A01(this.A0c);
            this.A0c = false;
        }
        JXR jxr = this.A0P;
        if (jxr != null) {
            jxr.A01();
        }
    }

    public void A09(FbUserSession fbUserSession, Integer num) {
        C40260J7a c40260J7a;
        C32951Fft c32951Fft = (C32951Fft) this.A0K.get();
        C32951Fft.A0L = 8;
        FbTextView fbTextView = c32951Fft.A0K;
        if (fbTextView != null) {
            fbTextView.setVisibility(8);
        }
        C43961wV c43961wV = this.A0Y;
        if (c43961wV != null) {
            c43961wV.A03();
        }
        ProgressBar progressBar = this.A04;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        JXS jxs = this.A0S;
        if (jxs != null) {
            jxs.A00.setVisibility(8);
        }
        C43961wV c43961wV2 = this.A0Z;
        if (c43961wV2 != null) {
            c43961wV2.A03();
        }
        C43961wV c43961wV3 = this.A0a;
        if (c43961wV3 != null) {
            c43961wV3.A03();
        }
        LithoView lithoView = this.A0N;
        if (lithoView != null) {
            lithoView.setVisibility(8);
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            ProgressBar progressBar2 = this.A04;
            if (progressBar2 != null) {
                progressBar2.setVisibility(0);
                return;
            }
            return;
        }
        if (iIntValue == 1) {
            if (this.A0O.A0F) {
                JXS jxs2 = this.A0S;
                if (jxs2 != null) {
                    jxs2.A00.setVisibility(0);
                }
                A00();
            }
            C32951Fft c32951Fft2 = (C32951Fft) this.A0K.get();
            C32951Fft.A0L = 0;
            FbTextView fbTextView2 = c32951Fft2.A0K;
            if (fbTextView2 != null) {
                fbTextView2.setVisibility(0);
            }
            FbImageButton fbImageButton = this.A0X;
            if (fbImageButton != null) {
                fbImageButton.setVisibility(8);
            }
        } else {
            if (iIntValue == 2) {
                C43961wV c43961wV4 = this.A0Y;
                if (c43961wV4 != null) {
                    c43961wV4.A04();
                    return;
                }
                return;
            }
            if (iIntValue != 3) {
                JXR jxr = this.A0P;
                if (jxr != null && (c40260J7a = jxr.A0C) != null) {
                    MediaPickerTitleView mediaPickerTitleView = c40260J7a.A03;
                    mediaPickerTitleView.A04(false);
                    mediaPickerTitleView.setClickable(false);
                }
                if (!this.A0O.A0F || C6HW.A04(this.A0U)) {
                    C43961wV c43961wV5 = this.A0Z;
                    if (c43961wV5 != null) {
                        c43961wV5.A04();
                    }
                    C43961wV c43961wV6 = this.A0Z;
                    if (c43961wV6 != null) {
                        PermissionRequestIconView permissionRequestIconView = (PermissionRequestIconView) c43961wV6.A01();
                        K09 k09 = new K09(this, 75);
                        BetterTextView betterTextView = permissionRequestIconView.A01;
                        if (betterTextView != null) {
                            betterTextView.setOnClickListener(k09);
                        }
                        int i = this.A00;
                        GlyphView glyphView = permissionRequestIconView.A00;
                        if (glyphView != null) {
                            glyphView.A00(i);
                        }
                        permissionRequestIconView.setTextColor(this.A00);
                        return;
                    }
                    return;
                }
                C43961wV c43961wV7 = this.A0a;
                if (c43961wV7 != null) {
                    c43961wV7.A04();
                    C43961wV c43961wV8 = this.A0a;
                    if (c43961wV8 == null || c43961wV8.A01() == null) {
                        return;
                    }
                    View viewA01 = this.A0a.A01();
                    ((C32951Fft) this.A0K.get()).A00(viewA01, fbUserSession, new KC5(this), this.A0U);
                    PermissionRequestIconView permissionRequestIconView2 = (PermissionRequestIconView) viewA01.requireViewById(R.id._name_removed__res_0x7f0b15a3);
                    C18P.A11(permissionRequestIconView2, this.A0V);
                    int iBCT = this.A0V.BCT();
                    GlyphView glyphView2 = permissionRequestIconView2.A00;
                    if (glyphView2 != null) {
                        glyphView2.A00(iBCT);
                    }
                    permissionRequestIconView2.setTextColor(this.A0V.BCT());
                    K09 k092 = new K09(this, 73);
                    BetterTextView betterTextView2 = permissionRequestIconView2.A01;
                    if (betterTextView2 != null) {
                        betterTextView2.setOnClickListener(k092);
                    }
                    FbImageButton fbImageButton2 = this.A0X;
                    if (fbImageButton2 != null) {
                        fbImageButton2.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            }
            JXS jxs3 = this.A0S;
            if (jxs3 != null) {
                jxs3.A00.setVisibility(0);
            }
            FbImageButton fbImageButton3 = this.A0X;
            if (fbImageButton3 != null && A0B()) {
                fbImageButton3.setVisibility(0);
            }
        }
        A00();
    }

    public void A0A(InterfaceC165107nL interfaceC165107nL) {
        this.A0e = interfaceC165107nL;
        C0M4 c0m4 = this.A0G;
        C41709JmE c41709JmE = (C41709JmE) c0m4.get();
        c0m4.get();
        boolean zA02 = c41709JmE.A02(AbstractC105624xc.A01(this.A03.getContext(), new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, true));
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("page", AbstractC93724aA.A00(1314));
        mapA0w.put("component", "photo");
        mapA0w.put("state", Boolean.toString(zA02));
        this.A0F.get();
    }

    public boolean A0B() {
        C37520HsF c37520HsF;
        JXS jxs = this.A0S;
        return (jxs == null || (c37520HsF = jxs.A0G) == null || !c37520HsF.A0F.A0A) ? false : true;
    }
}
