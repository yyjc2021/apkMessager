package com.facebook.zero.optin.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.StyleSpan;
import android.text.util.Linkify;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.facepile.FacepileView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10200Or;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36441HSw;
import p000X.AbstractC41912Jrb;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0C4;
import p000X.C0CS;
import p000X.C0DK;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C271818c;
import p000X.C28231Dh;
import p000X.C39299Ild;
import p000X.C42169Jyo;
import p000X.C48c;
import p000X.C49Y;
import p000X.C62112rg;
import p000X.HQV;
import p000X.J7R;
import p000X.K07;
import p000X.K0A;
import p000X.KIR;
import p000X.RunnableC42974KTa;

/* loaded from: classes8.dex */
public class ZeroOptinInterstitialActivity extends FbFragmentActivity implements CallerContextable {
    public static final CallerContext A0f = CallerContext.A08(ZeroOptinInterstitialActivity.class, "zero_optin_interstitial");
    public Uri A00;
    public Uri A01;
    public ViewGroup A02;
    public LinearLayout A03;
    public ProgressBar A04;
    public ScrollView A05;
    public C49Y A06;
    public C49Y A07;
    public FbDraweeView A08;
    public FacepileView A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public FbButton A0E;
    public FbButton A0F;
    public FbTextView A0G;
    public FbTextView A0H;
    public FbTextView A0I;
    public FbTextView A0J;
    public ImmutableList A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public boolean A0Q;
    public boolean A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public final C0M4 A0d = C271818c.A00(16702);
    public final C0M4 A0e = C271818c.A00(101306);
    public final C0M4 A0c = C271818c.A00(66526);

    public static void A1A(Bundle bundle, ZeroOptinInterstitialActivity zeroOptinInterstitialActivity, String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return;
        }
        Intent intentAu1 = ((HQV) zeroOptinInterstitialActivity.A0e.get()).Au1(zeroOptinInterstitialActivity.getApplicationContext(), str);
        if (intentAu1 == null) {
            intentAu1 = new Intent();
            AbstractC36436HSr.A12(intentAu1, str);
        }
        if (bundle != null) {
            intentAu1.putExtras(bundle);
        }
        intentAu1.setFlags(335544320);
        AbstractC10200Or.A09(zeroOptinInterstitialActivity.getApplicationContext(), intentAu1);
    }

    private void A1B(Bundle bundle, String str, String str2, String str3, String str4) {
        int iA0D = AbstractC36437HSs.A0D(this.A03);
        ViewGroup viewGroup = this.A02;
        if (viewGroup != null) {
            viewGroup.setVisibility(iA0D);
        }
        ScrollView scrollView = this.A05;
        if (scrollView != null) {
            scrollView.setVisibility(iA0D);
        }
        this.A04.setVisibility(0);
        ((J7R) this.A0D.get()).A03.add(new KIR(bundle, this, str4, str3));
        J7R j7r = (J7R) this.A0D.get();
        A2g();
        j7r.A00(C0CS.A07(getResources()), str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x01df, code lost:
    
        if (r1 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0220, code lost:
    
        if (r1 != false) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e1 A[PHI: r5
      0x00e1: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:104:0x02d7, B:26:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0278  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A1C(ZeroOptinInterstitialActivity zeroOptinInterstitialActivity) {
        int i;
        LinearLayout linearLayout;
        boolean zA0q;
        FbTextView fbTextView;
        DialtoneOptinInterstitialActivity dialtoneOptinInterstitialActivity;
        ScrollView scrollView;
        LinearLayout linearLayout2;
        int i2;
        boolean z;
        FbDraweeView fbDraweeView;
        Uri uri;
        View view;
        zeroOptinInterstitialActivity.A04.setVisibility(8);
        boolean z2 = zeroOptinInterstitialActivity instanceof LightswitchOptinInterstitialActivity;
        if (z2) {
            LightswitchOptinInterstitialActivity lightswitchOptinInterstitialActivity = (LightswitchOptinInterstitialActivity) zeroOptinInterstitialActivity;
            lightswitchOptinInterstitialActivity.A00.setVisibility(8);
            if (!AbstractC29281Ij.A0A(lightswitchOptinInterstitialActivity.A0L)) {
                lightswitchOptinInterstitialActivity.A00.setVisibility(0);
                if (AbstractC22358AkJ.A04(lightswitchOptinInterstitialActivity) == 2) {
                    ViewGroup.LayoutParams layoutParams = lightswitchOptinInterstitialActivity.A00.getLayoutParams();
                    layoutParams.height = C0CS.A03(lightswitchOptinInterstitialActivity.getResources(), 70.0f);
                    lightswitchOptinInterstitialActivity.A00.setLayoutParams(layoutParams);
                }
            }
        }
        zeroOptinInterstitialActivity.A3F();
        if (!z2) {
            boolean z3 = zeroOptinInterstitialActivity instanceof DialtoneOptinInterstitialActivity;
            ScrollView scrollView2 = zeroOptinInterstitialActivity.A05;
            if (z3) {
                scrollView2.setVisibility(8);
                zeroOptinInterstitialActivity.A0H.setVisibility(8);
                i2 = 0;
                if (AbstractC29281Ij.A0A(zeroOptinInterstitialActivity.A0M) || AbstractC29281Ij.A0A(zeroOptinInterstitialActivity.A0L)) {
                    z = false;
                } else {
                    FbTextView fbTextView2 = zeroOptinInterstitialActivity.A0H;
                    C0DK c0dk = new C0DK(zeroOptinInterstitialActivity.getResources());
                    c0dk.A03(zeroOptinInterstitialActivity.A0M);
                    c0dk.A03(" ");
                    c0dk.A05(new StyleSpan(1), 33);
                    c0dk.A03(zeroOptinInterstitialActivity.A0L);
                    c0dk.A01();
                    fbTextView2.setText(c0dk.A00());
                    zeroOptinInterstitialActivity.A0H.setContentDescription(zeroOptinInterstitialActivity.A0M);
                    K07.A01(zeroOptinInterstitialActivity.A0H, zeroOptinInterstitialActivity, 78);
                    zeroOptinInterstitialActivity.A0H.setVisibility(0);
                    z = true;
                }
                zeroOptinInterstitialActivity.A08.setVisibility(8);
                Uri uri2 = zeroOptinInterstitialActivity.A01;
                if (uri2 != null && !AbstractC29281Ij.A0A(uri2.toString())) {
                    zeroOptinInterstitialActivity.A08.A08(zeroOptinInterstitialActivity.A01, DialtoneOptinInterstitialActivity.A02);
                    zeroOptinInterstitialActivity.A08.setVisibility(0);
                    z = true;
                }
                zeroOptinInterstitialActivity.A09.setVisibility(8);
                if (!zeroOptinInterstitialActivity.A0K.isEmpty()) {
                    zeroOptinInterstitialActivity.A09.A06(zeroOptinInterstitialActivity.A0K);
                    view = zeroOptinInterstitialActivity.A09;
                    view.setVisibility(i2);
                    zeroOptinInterstitialActivity.A05.setVisibility(i2);
                }
                if (z) {
                    zeroOptinInterstitialActivity.A05.setVisibility(i2);
                }
            } else {
                scrollView2.setVisibility(8);
                zeroOptinInterstitialActivity.A08.setVisibility(8);
                i2 = 0;
                if (!AbstractC29281Ij.A0A(zeroOptinInterstitialActivity.A01.toString())) {
                    fbDraweeView = zeroOptinInterstitialActivity.A08;
                    uri = zeroOptinInterstitialActivity.A01;
                } else if (zeroOptinInterstitialActivity.A0R) {
                    fbDraweeView = zeroOptinInterstitialActivity.A08;
                    uri = null;
                } else {
                    z = false;
                    zeroOptinInterstitialActivity.A0H.setVisibility(8);
                    if (!AbstractC29281Ij.A0A(zeroOptinInterstitialActivity.A0M)) {
                        zeroOptinInterstitialActivity.A0H.setText(zeroOptinInterstitialActivity.A0M);
                        zeroOptinInterstitialActivity.A0H.setContentDescription(zeroOptinInterstitialActivity.A0M);
                        zeroOptinInterstitialActivity.A0H.setVisibility(0);
                        z = true;
                    }
                    zeroOptinInterstitialActivity.A09.setVisibility(8);
                    if (!zeroOptinInterstitialActivity.A0K.isEmpty()) {
                        zeroOptinInterstitialActivity.A09.A06(zeroOptinInterstitialActivity.A0K);
                        zeroOptinInterstitialActivity.A09.setVisibility(0);
                        z = true;
                    }
                    zeroOptinInterstitialActivity.A0G.setVisibility(8);
                    if (!AbstractC29281Ij.A0A(zeroOptinInterstitialActivity.A0P) && !AbstractC29281Ij.A0A(zeroOptinInterstitialActivity.A0L)) {
                        zeroOptinInterstitialActivity.A0G.setText(zeroOptinInterstitialActivity.A0P);
                        zeroOptinInterstitialActivity.A0G.setContentDescription(zeroOptinInterstitialActivity.A0P);
                        C42169Jyo c42169Jyo = new C42169Jyo(zeroOptinInterstitialActivity);
                        zeroOptinInterstitialActivity.A0c.get();
                        try {
                            Linkify.addLinks(zeroOptinInterstitialActivity.A0G, Pattern.compile(Pattern.quote(zeroOptinInterstitialActivity.A0L)), (String) null, (Linkify.MatchFilter) null, c42169Jyo);
                        } catch (RuntimeException e) {
                            e.getMessage();
                        }
                        view = zeroOptinInterstitialActivity.A0G;
                        view.setVisibility(i2);
                        zeroOptinInterstitialActivity.A05.setVisibility(i2);
                    }
                    if (z) {
                    }
                }
                fbDraweeView.A08(uri, A0f);
                zeroOptinInterstitialActivity.A08.setVisibility(0);
                z = true;
                zeroOptinInterstitialActivity.A0H.setVisibility(8);
                if (!AbstractC29281Ij.A0A(zeroOptinInterstitialActivity.A0M)) {
                }
                zeroOptinInterstitialActivity.A09.setVisibility(8);
                if (!zeroOptinInterstitialActivity.A0K.isEmpty()) {
                }
                zeroOptinInterstitialActivity.A0G.setVisibility(8);
                if (!AbstractC29281Ij.A0A(zeroOptinInterstitialActivity.A0P)) {
                    zeroOptinInterstitialActivity.A0G.setText(zeroOptinInterstitialActivity.A0P);
                    zeroOptinInterstitialActivity.A0G.setContentDescription(zeroOptinInterstitialActivity.A0P);
                    C42169Jyo c42169Jyo2 = new C42169Jyo(zeroOptinInterstitialActivity);
                    zeroOptinInterstitialActivity.A0c.get();
                    Linkify.addLinks(zeroOptinInterstitialActivity.A0G, Pattern.compile(Pattern.quote(zeroOptinInterstitialActivity.A0L)), (String) null, (Linkify.MatchFilter) null, c42169Jyo2);
                    view = zeroOptinInterstitialActivity.A0G;
                    view.setVisibility(i2);
                    zeroOptinInterstitialActivity.A05.setVisibility(i2);
                }
                if (z) {
                }
            }
        }
        if (z2) {
            LightswitchOptinInterstitialActivity lightswitchOptinInterstitialActivity2 = (LightswitchOptinInterstitialActivity) zeroOptinInterstitialActivity;
            lightswitchOptinInterstitialActivity2.A03.setVisibility(8);
            lightswitchOptinInterstitialActivity2.A0E.setVisibility(8);
            i = 0;
            zA0q = AbstractC36441HSw.A0q(lightswitchOptinInterstitialActivity2, AbstractC29281Ij.A0A(lightswitchOptinInterstitialActivity2.A0N) ? 1 : 0);
            lightswitchOptinInterstitialActivity2.A01.setVisibility(8);
            boolean zA0A = AbstractC29281Ij.A0A(lightswitchOptinInterstitialActivity2.A0O);
            dialtoneOptinInterstitialActivity = lightswitchOptinInterstitialActivity2;
            if (!zA0A) {
                lightswitchOptinInterstitialActivity2.A01.setText(lightswitchOptinInterstitialActivity2.A0O);
                lightswitchOptinInterstitialActivity2.A01.setContentDescription(lightswitchOptinInterstitialActivity2.A0O);
                K07.A01(lightswitchOptinInterstitialActivity2.A01, lightswitchOptinInterstitialActivity2, 84);
                fbTextView = lightswitchOptinInterstitialActivity2.A01;
                dialtoneOptinInterstitialActivity = lightswitchOptinInterstitialActivity2;
                fbTextView.setVisibility(i);
                linearLayout = dialtoneOptinInterstitialActivity.A03;
            }
        } else if (zeroOptinInterstitialActivity instanceof DialtoneOptinInterstitialActivity) {
            DialtoneOptinInterstitialActivity dialtoneOptinInterstitialActivity2 = (DialtoneOptinInterstitialActivity) zeroOptinInterstitialActivity;
            dialtoneOptinInterstitialActivity2.A03.setVisibility(8);
            dialtoneOptinInterstitialActivity2.A0E.setVisibility(8);
            i = 0;
            zA0q = AbstractC36441HSw.A0q(dialtoneOptinInterstitialActivity2, AbstractC29281Ij.A0A(dialtoneOptinInterstitialActivity2.A0N) ? 1 : 0);
            dialtoneOptinInterstitialActivity2.A00.setVisibility(8);
            boolean zA0A2 = AbstractC29281Ij.A0A(dialtoneOptinInterstitialActivity2.A0O);
            dialtoneOptinInterstitialActivity = dialtoneOptinInterstitialActivity2;
            if (!zA0A2) {
                dialtoneOptinInterstitialActivity2.A00.setText(dialtoneOptinInterstitialActivity2.A0O);
                dialtoneOptinInterstitialActivity2.A00.setContentDescription(dialtoneOptinInterstitialActivity2.A0O);
                K07.A01(dialtoneOptinInterstitialActivity2.A00, dialtoneOptinInterstitialActivity2, 79);
                fbTextView = dialtoneOptinInterstitialActivity2.A00;
                dialtoneOptinInterstitialActivity = dialtoneOptinInterstitialActivity2;
                fbTextView.setVisibility(i);
                linearLayout = dialtoneOptinInterstitialActivity.A03;
            }
        } else {
            zeroOptinInterstitialActivity.A03.setVisibility(8);
            zeroOptinInterstitialActivity.A0E.setVisibility(8);
            i = 0;
            boolean zA0q2 = AbstractC36441HSw.A0q(zeroOptinInterstitialActivity, AbstractC29281Ij.A0A(zeroOptinInterstitialActivity.A0N) ? 1 : 0);
            zeroOptinInterstitialActivity.A0F.setVisibility(8);
            if (!AbstractC29281Ij.A0A(zeroOptinInterstitialActivity.A0O) && !zeroOptinInterstitialActivity.A0Q) {
                zeroOptinInterstitialActivity.A0F.setText(zeroOptinInterstitialActivity.A0O);
                zeroOptinInterstitialActivity.A0F.setContentDescription(zeroOptinInterstitialActivity.A0O);
                zeroOptinInterstitialActivity.A0F.setVisibility(0);
            }
            linearLayout = zeroOptinInterstitialActivity.A03;
        }
        linearLayout.setVisibility(i);
        ViewGroup viewGroup = zeroOptinInterstitialActivity.A02;
        if (((viewGroup != null && viewGroup.getVisibility() == 8) || zeroOptinInterstitialActivity.A02 == null) && ((((scrollView = zeroOptinInterstitialActivity.A05) != null && scrollView.getVisibility() == 8) || zeroOptinInterstitialActivity.A05 == null) && (((linearLayout2 = zeroOptinInterstitialActivity.A03) != null && linearLayout2.getVisibility() == 8) || zeroOptinInterstitialActivity.A03 == null))) {
            C48c c48cA0V = C18P.A0V(zeroOptinInterstitialActivity.A0A);
            c48cA0V.Cph(C18N.A0T(C18O.A0N().A0D));
            c48cA0V.commit();
            zeroOptinInterstitialActivity.finish();
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(zeroOptinInterstitialActivity.A0B), "iorg_optin_interstitial_shown");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("caller_context", (z2 ? LightswitchOptinInterstitialActivity.A02 : zeroOptinInterstitialActivity instanceof DialtoneOptinInterstitialActivity ? DialtoneOptinInterstitialActivity.A02 : A0f).toString());
            c62112rgA0A.Beo();
        }
    }

    public static void A1D(ZeroOptinInterstitialActivity zeroOptinInterstitialActivity, C39299Ild c39299Ild) {
        zeroOptinInterstitialActivity.A0b = c39299Ild.A0D;
        zeroOptinInterstitialActivity.A0a = c39299Ild.A08;
        zeroOptinInterstitialActivity.A0T = ((AbstractC41912Jrb) c39299Ild).A06;
        zeroOptinInterstitialActivity.A01 = C0C4.A04(c39299Ild.A03);
        zeroOptinInterstitialActivity.A0R = c39299Ild.A0A;
        zeroOptinInterstitialActivity.A0M = c39299Ild.A02;
        zeroOptinInterstitialActivity.A0K = c39299Ild.A01;
        zeroOptinInterstitialActivity.A0P = c39299Ild.A0C;
        zeroOptinInterstitialActivity.A0L = ((AbstractC41912Jrb) c39299Ild).A04;
        zeroOptinInterstitialActivity.A00 = C0C4.A04(((AbstractC41912Jrb) c39299Ild).A05);
        zeroOptinInterstitialActivity.A0N = ((AbstractC41912Jrb) c39299Ild).A09;
        zeroOptinInterstitialActivity.A0W = c39299Ild.A05;
        zeroOptinInterstitialActivity.A0U = c39299Ild.A04;
        zeroOptinInterstitialActivity.A0V = ((AbstractC41912Jrb) c39299Ild).A08;
        zeroOptinInterstitialActivity.A0O = c39299Ild.A0B;
        zeroOptinInterstitialActivity.A0Z = c39299Ild.A07;
        zeroOptinInterstitialActivity.A0X = c39299Ild.A06;
        zeroOptinInterstitialActivity.A0Y = ((AbstractC41912Jrb) c39299Ild).A0A;
        zeroOptinInterstitialActivity.A0Q = c39299Ild.A09;
        zeroOptinInterstitialActivity.A0S = ((AbstractC41912Jrb) c39299Ild).A03;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A06 = (C49Y) C28231Dh.A01(this, 65622);
        this.A07 = (C49Y) C28231Dh.A01(this, 65619);
        this.A0C = C271818c.A00(16429);
        this.A0D = AbstractC22352AkD.A0J(this, 115185);
        this.A0A = AbstractC93744aC.A0F();
        this.A0B = AbstractC36436HSr.A0Y();
        if (this instanceof LightswitchOptinInterstitialActivity) {
            LightswitchOptinInterstitialActivity lightswitchOptinInterstitialActivity = (LightswitchOptinInterstitialActivity) this;
            lightswitchOptinInterstitialActivity.setTheme(C01942._name_removed__res_0x7f1f04b2);
            lightswitchOptinInterstitialActivity.setContentView(C01932._name_removed__res_0x7f1e0387);
            lightswitchOptinInterstitialActivity.A04 = (ProgressBar) lightswitchOptinInterstitialActivity.A2e(R.id._name_removed__res_0x7f0b1003);
            lightswitchOptinInterstitialActivity.A00 = (ImageView) lightswitchOptinInterstitialActivity.A2e(R.id._name_removed__res_0x7f0b054d);
            AbstractC36441HSw.A0h(lightswitchOptinInterstitialActivity);
            lightswitchOptinInterstitialActivity.A0I = AbstractC36439HSu.A0Z(lightswitchOptinInterstitialActivity, R.id._name_removed__res_0x7f0b0ff9);
            LinearLayout linearLayout = (LinearLayout) lightswitchOptinInterstitialActivity.A2e(R.id._name_removed__res_0x7f0b0ff3);
            lightswitchOptinInterstitialActivity.A03 = linearLayout;
            linearLayout.setVisibility(8);
            lightswitchOptinInterstitialActivity.A0E = (FbButton) lightswitchOptinInterstitialActivity.A2e(R.id._name_removed__res_0x7f0b1002);
            K0A.A02(lightswitchOptinInterstitialActivity.A0E, AbstractC36440HSv.A0E(), lightswitchOptinInterstitialActivity, 86);
            lightswitchOptinInterstitialActivity.A01 = AbstractC36439HSu.A0Z(lightswitchOptinInterstitialActivity, R.id._name_removed__res_0x7f0b1005);
        } else if (this instanceof DialtoneOptinInterstitialActivity) {
            DialtoneOptinInterstitialActivity dialtoneOptinInterstitialActivity = (DialtoneOptinInterstitialActivity) this;
            dialtoneOptinInterstitialActivity.setTheme(C01942._name_removed__res_0x7f1f04b2);
            dialtoneOptinInterstitialActivity.setContentView(C01932._name_removed__res_0x7f1e01a4);
            dialtoneOptinInterstitialActivity.A04 = (ProgressBar) dialtoneOptinInterstitialActivity.A2e(R.id._name_removed__res_0x7f0b1003);
            AbstractC36441HSw.A0h(dialtoneOptinInterstitialActivity);
            dialtoneOptinInterstitialActivity.A01 = AbstractC36439HSu.A0Z(dialtoneOptinInterstitialActivity, R.id._name_removed__res_0x7f0b1006);
            dialtoneOptinInterstitialActivity.A0I = AbstractC36439HSu.A0Z(dialtoneOptinInterstitialActivity, R.id._name_removed__res_0x7f0b0ff9);
            dialtoneOptinInterstitialActivity.A05 = (ScrollView) dialtoneOptinInterstitialActivity.A2e(R.id._name_removed__res_0x7f0b0ff8);
            dialtoneOptinInterstitialActivity.A0H = AbstractC36439HSu.A0Z(dialtoneOptinInterstitialActivity, R.id._name_removed__res_0x7f0b0ffb);
            dialtoneOptinInterstitialActivity.A09 = (FacepileView) dialtoneOptinInterstitialActivity.A2e(R.id._name_removed__res_0x7f0b0ffc);
            dialtoneOptinInterstitialActivity.A08 = (FbDraweeView) dialtoneOptinInterstitialActivity.A2e(R.id._name_removed__res_0x7f0b0fff);
            dialtoneOptinInterstitialActivity.A03 = (LinearLayout) dialtoneOptinInterstitialActivity.A2e(R.id._name_removed__res_0x7f0b0ff3);
            dialtoneOptinInterstitialActivity.A0E = (FbButton) dialtoneOptinInterstitialActivity.A2e(R.id._name_removed__res_0x7f0b1002);
            K0A.A02(dialtoneOptinInterstitialActivity.A0E, AbstractC36440HSv.A0E(), dialtoneOptinInterstitialActivity, 85);
            dialtoneOptinInterstitialActivity.A00 = AbstractC36439HSu.A0Z(dialtoneOptinInterstitialActivity, R.id._name_removed__res_0x7f0b1005);
        } else {
            setTheme(C01942._name_removed__res_0x7f1f04b2);
            setContentView(C01932._name_removed__res_0x7f1e082e);
            this.A04 = (ProgressBar) A2e(R.id._name_removed__res_0x7f0b1003);
            AbstractC36441HSw.A0h(this);
            this.A0I = AbstractC36439HSu.A0Z(this, R.id._name_removed__res_0x7f0b0ff9);
            this.A05 = (ScrollView) A2e(R.id._name_removed__res_0x7f0b0ff8);
            this.A08 = (FbDraweeView) A2e(R.id._name_removed__res_0x7f0b0fff);
            this.A0H = AbstractC36439HSu.A0Z(this, R.id._name_removed__res_0x7f0b0ffb);
            this.A09 = (FacepileView) A2e(R.id._name_removed__res_0x7f0b0ffc);
            this.A0G = AbstractC36439HSu.A0Z(this, R.id._name_removed__res_0x7f0b0ff5);
            this.A03 = (LinearLayout) A2e(R.id._name_removed__res_0x7f0b0ff3);
            FbButton fbButton = (FbButton) A2e(R.id._name_removed__res_0x7f0b1004);
            this.A0F = fbButton;
            K07.A01(fbButton, this, 93);
            FbButton fbButton2 = (FbButton) A2e(R.id._name_removed__res_0x7f0b1002);
            this.A0E = fbButton2;
            K07.A01(fbButton2, this, 94);
        }
        A2g();
        if (!C18N.A1X(C1CO.A08(), 36323938589299690L)) {
            A1B(null, ConstantsKt.CAMERA_ID_FRONT, "", null, null);
        } else {
            A1D(this, C39299Ild.A00(this, C18N.A0Q(this.A0A)));
            A1C(this);
        }
    }

    public void A3F() {
        boolean z;
        this.A02.setVisibility(8);
        this.A0J.setVisibility(8);
        if (AbstractC29281Ij.A0A(this.A0b)) {
            z = false;
        } else {
            this.A0J.setText(this.A0b);
            this.A0J.setContentDescription(this.A0b);
            this.A0J.setVisibility(0);
            z = true;
        }
        this.A0I.setVisibility(8);
        if (!AbstractC29281Ij.A0A(this.A0T)) {
            this.A0I.setText(this.A0T);
            this.A0I.setContentDescription(this.A0T);
            this.A0I.setVisibility(0);
        } else if (!z) {
            return;
        }
        this.A02.setVisibility(0);
    }

    public final void A3G() {
        A1B(null, this.A0Z, this.A0X, this.A0Y, this.A0S);
    }

    public final void A3H(Bundle bundle) {
        A1B(bundle, this.A0W, this.A0U, this.A0V, this.A0S);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        C0M4 c0m4 = this.A0C;
        if (c0m4 == null || c0m4.get() != null) {
            ((ScheduledExecutorService) this.A0C.get()).schedule(new RunnableC42974KTa(this), 10000L, TimeUnit.MILLISECONDS);
        }
        super.finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        CallerContext callerContext = this instanceof LightswitchOptinInterstitialActivity ? LightswitchOptinInterstitialActivity.A02 : this instanceof DialtoneOptinInterstitialActivity ? DialtoneOptinInterstitialActivity.A02 : A0f;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A0B), "optin_interstitial_back_pressed");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("caller_context", callerContext.toString());
            c62112rgA0A.Beo();
        }
        FbButton fbButton = this.A0F;
        if ((fbButton == null || fbButton.getVisibility() != 0) && !this.A0Q) {
            finish();
        } else {
            A3G();
        }
    }
}
