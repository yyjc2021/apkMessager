package com.facebook.resources.impl;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.resources.impl.WaitingForStringsActivity;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Function;
import java.util.stream.Collectors;
import p000X.AbstractC061404v;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC187008qz;
import p000X.AbstractC29281Ij;
import p000X.AbstractC55142dL;
import p000X.AbstractC65092x8;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C05D;
import p000X.C061604x;
import p000X.C061704y;
import p000X.C06I;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C10E;
import p000X.C126125wc;
import p000X.C18O;
import p000X.C18P;
import p000X.C1Ct;
import p000X.C1E6;
import p000X.C1FG;
import p000X.C1FJ;
import p000X.C1OC;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28551Ff;
import p000X.C3NB;
import p000X.C40941qe;
import p000X.C45661za;
import p000X.C4DS;
import p000X.C4EB;
import p000X.C55112dI;
import p000X.C62112rg;
import p000X.C62922t0;
import p000X.C69673Gw;
import p000X.ECE;
import p000X.HT1;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC89714Gk;

/* loaded from: classes2.dex */
public class WaitingForStringsActivity extends FbFragmentActivity implements InterfaceC89714Gk {
    public static final String A0P = AbstractC10760Rg.A0Z("i18n", WaitingForStringsActivity.class.getName());
    public View A00;
    public View A01;
    public View A02;
    public View A03;
    public View A04;
    public View A05;
    public FbUserSession A06;
    public HT1 A07;
    public C1Ct A08;
    public C1OC A09;
    public C69673Gw A0A;
    public C061704y A0B;
    public Locale A0C;
    public Intent A0E;
    public C4EB A0F;
    public C126125wc A0G;
    public C40941qe A0H;
    public C06I A0I;
    public ScheduledExecutorService A0J;
    public final C0M4 A0M = C271818c.A00(16709);
    public final C0M4 A0K = C271818c.A00(65875);
    public volatile boolean A0O = false;
    public volatile boolean A0N = false;
    public boolean A0D = false;
    public final View.OnClickListener A0L = new C3NB(this, 3);

    public static void A1A(WaitingForStringsActivity waitingForStringsActivity) {
        Intent intent = waitingForStringsActivity.A0E;
        if (intent != null) {
            Intent intent2 = new Intent(intent);
            intent2.setFlags(intent2.getFlags() & (-268435457));
            if (AnonymousClass001.A1W(AnonymousClass000.A00(23), intent2) || AnonymousClass001.A1W(AnonymousClass000.A00(109), intent2) || AnonymousClass001.A1W("com.facebook.stories.ADD_TO_STORY", intent2)) {
                intent2.setFlags(intent2.getFlags() & (-2));
            }
            intent2.setExtrasClassLoader(C18O.A0Q(waitingForStringsActivity));
            try {
                Intent intent3 = waitingForStringsActivity.A0E;
                C061704y c061704yA00 = waitingForStringsActivity.A0B;
                if (c061704yA00 == null) {
                    C061604x c061604x = new C061604x();
                    c061604x.A01();
                    c061604x.A01 = AbstractC061404v.A00();
                    c061604x.A00 |= 16;
                    c061704yA00 = c061604x.A00();
                    waitingForStringsActivity.A0B = c061704yA00;
                }
                (c061704yA00.A04(waitingForStringsActivity, intent3, null) ? waitingForStringsActivity.A0I.A06() : (C10E) waitingForStringsActivity.A0I.A04.get()).A0B(waitingForStringsActivity, intent2);
            } catch (SecurityException e) {
                AnonymousClass066.A00(waitingForStringsActivity.A06);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "security_mobile_exceptions");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("error_identifier", AbstractC10760Rg.A0Z("WaitingForStringsActivity launching: ", intent2.getPackage() == null ? StrictModeDI.empty : intent2.getPackage()));
                    c62112rgA0A.A7f("exception_message", e.getMessage() == null ? "" : e.getMessage());
                    c62112rgA0A.A7u("stack_traces", (List) Arrays.stream(e.getStackTrace()).map(new Function() { // from class: X.3ak
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return obj.toString();
                        }
                    }).collect(Collectors.toList()));
                    c62112rgA0A.Beo();
                }
            }
        }
        waitingForStringsActivity.finish();
    }

    public static void A1B(WaitingForStringsActivity waitingForStringsActivity, boolean z) {
        if (waitingForStringsActivity.A0O || waitingForStringsActivity.A0N) {
            C1OC c1oc = waitingForStringsActivity.A09;
            AnonymousClass066.A00(waitingForStringsActivity.A06);
            InterfaceC12540aG interfaceC12540aGA03 = C273418w.A03(c1oc.A00);
            if (z) {
                C62112rg.A0A(interfaceC12540aGA03, "fbresources_loading_retry");
            } else {
                C62112rg.A0A(interfaceC12540aGA03, "fbresources_auto_retry_loading");
            }
            if (waitingForStringsActivity.A0O) {
                waitingForStringsActivity.A0O = false;
                C1Ct c1Ct = waitingForStringsActivity.A08;
                AnonymousClass066.A00(waitingForStringsActivity.A06);
                c1Ct.A04(z ? C0RG.A0N : C0RG.A0Y);
            }
            if (waitingForStringsActivity.A0N) {
                waitingForStringsActivity.A0N = false;
            }
            waitingForStringsActivity.A1C(z);
        }
    }

    private void A1C(boolean z) {
        boolean zA02;
        this.A01.setVisibility(0);
        this.A00.setVisibility(8);
        C69673Gw c69673Gw = this.A0A;
        Locale locale = this.A0C;
        Locale locale2 = this.A08.A0G;
        C1Ct c1Ct = this.A08;
        Integer num = c1Ct.A0E != null ? c1Ct.A0E : C0RG.A0N;
        C1Ct c1Ct2 = this.A08;
        AnonymousClass066.A00(this.A06);
        if (c1Ct2.A0G == null) {
            zA02 = false;
        } else if (((C1FG) c1Ct2.A08.get()).A01(c1Ct2.A0G)) {
            zA02 = ((C4DS) ((C55112dI) c1Ct2.A02.get()).A00.get()).A02(c1Ct2.A0G);
        } else {
            zA02 = true;
        }
        C18P.A1J(locale, num);
        C0M4 c0m4 = c69673Gw.A00.A00;
        ((LightweightQuickPerformanceLogger) c0m4.get()).markerStart(4456452);
        MarkerEditor markerEditorWithMarker = ((LightweightQuickPerformanceLogger) c0m4.get()).withMarker(4456452);
        markerEditorWithMarker.annotate("is_manual_retry", z);
        markerEditorWithMarker.annotate(ECE.A00(476), locale.toString());
        if (locale2 != null) {
            markerEditorWithMarker.annotate("requested_locale", locale2.toString());
        }
        markerEditorWithMarker.annotate("language_file_format", AbstractC55142dL.A00(num));
        markerEditorWithMarker.annotate("is_resources_in_cache", zA02);
        markerEditorWithMarker.markerEditingCompleted();
        C1FJ c1fj = new C1FJ(new C28551Ff(true, null));
        C1Ct c1Ct3 = this.A08;
        C1Ct.A01(c1Ct3, "listenForInit");
        ListenableFuture c1fj2 = c1Ct3.A0C;
        if (c1fj2 == null) {
            c1fj2 = new C1FJ(new C28551Ff(true, null));
        }
        C1E6.A0E(new C62922t0(this, 9), C1E6.A03(c1fj2, c1fj), this.A0J);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C4EB c4eb = this.A0F;
        if (c4eb != null) {
            c4eb.DGl();
            this.A0F = null;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A06 = C18O.A0C().A03(this);
        Intent intent = getIntent();
        if (intent != null) {
            Intent intent2 = (Intent) intent.getParcelableExtra("return_intent");
            this.A0E = intent2;
            if (intent2 != null) {
                this.A0E.setExtrasClassLoader(C18O.A0Q(this));
            }
        }
        setContentView(C01932._name_removed__res_0x7f1e0802);
        this.A00 = requireViewById(R.id._name_removed__res_0x7f0b0cd5);
        this.A01 = requireViewById(R.id._name_removed__res_0x7f0b0cd6);
        C1Ct c1Ct = this.A08;
        C1Ct.A01(c1Ct, "getLocale");
        Locale locale = c1Ct.A0F;
        this.A0C = locale;
        C24750yX.A0G(locale, 0);
        Locale localeA01 = C05D.A01(locale);
        String strA03 = C24750yX.A03(localeA01);
        String displayName = localeA01.getDisplayName(localeA01);
        if ("fb".equals(strA03)) {
            displayName = "FB Hash";
        } else if ("qz".equals(strA03)) {
            Locale locale2 = new Locale("my");
            String displayName2 = locale2.getDisplayName(locale2);
            displayName = AbstractC10760Rg.A0Z((displayName2 == null || displayName2.length() == 0 || displayName2.equals("\u1019\u103c\u1014\u103a\u1019\u102c")) ? "\u103b\u1019\u1014\u1039\u1019\u102c" : "\u1017\u1019\u102c", " (Zawgyi)");
        } else if ("mp".equalsIgnoreCase(strA03)) {
            displayName = "\uabc3\uabc5\uabe4\uabc4\uabe8\uabd4\uabe4";
        }
        String strA04 = AbstractC29281Ij.A04(displayName);
        C24750yX.A0C(strA04);
        HT1 ht1 = this.A07;
        ((TextView) requireViewById(R.id._name_removed__res_0x7f0b0c4b)).setText(ht1.getString(2132024581, strA04));
        ((TextView) requireViewById(R.id._name_removed__res_0x7f0b0c4a)).setText(ht1.getString(2132024580, strA04, AbstractC65092x8.A01(this, (C45661za) this.A0M.get())));
        View viewRequireViewById = requireViewById(R.id._name_removed__res_0x7f0b17f9);
        this.A04 = viewRequireViewById;
        View.OnClickListener onClickListener = this.A0L;
        viewRequireViewById.setOnClickListener(onClickListener);
        View viewRequireViewById2 = requireViewById(R.id._name_removed__res_0x7f0b17fa);
        this.A05 = viewRequireViewById2;
        viewRequireViewById2.setOnClickListener(onClickListener);
        View viewRequireViewById3 = requireViewById(R.id._name_removed__res_0x7f0b130e);
        this.A02 = viewRequireViewById3;
        viewRequireViewById3.setOnClickListener(new C3NB(this, 1));
        View viewRequireViewById4 = requireViewById(R.id._name_removed__res_0x7f0b130f);
        this.A03 = viewRequireViewById4;
        viewRequireViewById4.setOnClickListener(new C3NB(this, 2));
        A1C(false);
        this.A0F = this.A0G.A00(C0RG.A00, new Runnable() { // from class: X.3XE
            public static final String __redex_internal_original_name = "WaitingForStringsActivity$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                WaitingForStringsActivity.A1B(this.A00, false);
            }
        });
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        this.A08 = (C1Ct) C272118f.A01(65575);
        this.A0J = (ScheduledExecutorService) C272118f.A01(16426);
        this.A09 = (C1OC) C272118f.A01(67278);
        this.A0A = (C69673Gw) C272118f.A01(67279);
        this.A0I = (C06I) C272118f.A01(3);
        this.A0G = (C126125wc) C272118f.A01(65825);
        this.A0H = (C40941qe) C272118f.A01(98351);
        this.A07 = (HT1) C272118f.A01(65574);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.A07;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        Intent intentA08 = AnonymousClass001.A08("android.intent.action.MAIN");
        intentA08.addCategory(AbstractC93724aA.A00(11));
        intentA08.setFlags(268435456);
        ((C10E) this.A0I.A07.get()).A0B(this, intentA08);
    }
}
