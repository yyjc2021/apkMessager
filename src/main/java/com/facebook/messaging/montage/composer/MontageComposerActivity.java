package com.facebook.messaging.montage.composer;

import android.R;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.capturebutton.CaptureButton;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.composer.plugins.fbhomebase.impl.MontageFbHomebaseLauncherImpl;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC08260Ek;
import p000X.AbstractC08940Hq;
import p000X.AbstractC105624xc;
import p000X.AbstractC147896v0;
import p000X.AbstractC165597oP;
import p000X.AbstractC22351AkC;
import p000X.AbstractC272018e;
import p000X.AbstractC36548HYb;
import p000X.AbstractC41979JtA;
import p000X.AbstractC43401vU;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0M4;
import p000X.C0X0;
import p000X.C147906v1;
import p000X.C157857ak;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C197179Qq;
import p000X.C1C7;
import p000X.C1E6;
import p000X.C1O9;
import p000X.C1YE;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27801Bb;
import p000X.C32781Fbd;
import p000X.C32861FdZ;
import p000X.C34354GJp;
import p000X.C34442GSc;
import p000X.C34700Gds;
import p000X.C35960H8y;
import p000X.C36821iQ;
import p000X.C40761JRg;
import p000X.C40913JXq;
import p000X.C41733Jme;
import p000X.C41976Jt4;
import p000X.C42349K4c;
import p000X.C42357K4l;
import p000X.C43411vV;
import p000X.C4MP;
import p000X.C4NI;
import p000X.C4ZD;
import p000X.C51155Ol7;
import p000X.C51p;
import p000X.C5RF;
import p000X.C64352vo;
import p000X.C6F3;
import p000X.C6HU;
import p000X.C6HV;
import p000X.C6HW;
import p000X.C6HY;
import p000X.C6HZ;
import p000X.C6Ht;
import p000X.C7XX;
import p000X.C81463qK;
import p000X.C81553qT;
import p000X.C84793wt;
import p000X.C85303yD;
import p000X.C92144Sn;
import p000X.C92154So;
import p000X.C92384Tq;
import p000X.C9Ue;
import p000X.EnumC131566Hd;
import p000X.EnumC39741IuA;
import p000X.G9a;
import p000X.GM1;
import p000X.GmK;
import p000X.HTL;
import p000X.IFA;
import p000X.IZN;
import p000X.InterfaceC09250Jq;
import p000X.InterfaceC161467hA;
import p000X.InterfaceC165107nL;
import p000X.InterfaceC93334Yt;
import p000X.J7G;
import p000X.JNF;
import p000X.JQ9;
import p000X.JTD;
import p000X.L77;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public class MontageComposerActivity extends FbFragmentActivity implements C4ZD {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A03;
    public C0M4 A04;
    public MontageComposerFragment A05;
    public C32861FdZ A06;
    public C32781Fbd A07;
    public MontageComposerFragmentParams A08;
    public NavigationTrigger A09;
    public InterfaceC165107nL A0A;
    public boolean A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A02 = C271918d.A00(100994);
    public final C0M4 A0E = C271918d.A00(83179);
    public final C0M4 A0G = C271918d.A00(66055);
    public final C0M4 A0L = C271918d.A00(577);
    public final C0M4 A0K = C271918d.A00(576);
    public final C0M4 A0H = C271918d.A00(67367);
    public final C0M4 A0I = C271818c.A00(16421);
    public final C0M4 A0F = C271918d.A00(100813);
    public final C0M4 A0J = C271918d.A00(114868);
    public final C0M4 A0M = C271818c.A00(65777);

    public static Intent A1A(Context context, MontageComposerFragmentParams montageComposerFragmentParams, NavigationTrigger navigationTrigger) {
        Intent intent = new Intent(context, (Class<?>) MontageComposerActivity.class);
        intent.setExtrasClassLoader(MontageComposerActivity.class.getClassLoader());
        intent.putExtra("trigger2", navigationTrigger);
        intent.putExtra("fragment_thread_key_param", montageComposerFragmentParams.A05);
        intent.putExtra("fragment_params", new OpaqueParcelable(montageComposerFragmentParams));
        intent.setFlags(montageComposerFragmentParams.A0V ? 335544320 : 67108864);
        return intent;
    }

    public static void A1B(MontageComposerActivity montageComposerActivity) {
        C6HV c6hv = C6HV.A0S;
        C6HV c6hv2 = montageComposerActivity.A08.A0E;
        if (!c6hv.equals(c6hv2) && !C6HV.A0Q.equals(c6hv2) && !C6HV.A0R.equals(c6hv2) && !C6HV.A05.equals(c6hv2) && !C6HV.A0x.equals(c6hv2) && !C6HW.A04(c6hv2)) {
            montageComposerActivity.setResult(0);
        }
        A1D(montageComposerActivity);
        montageComposerActivity.finish();
        C0M4 c0m4 = montageComposerActivity.A02;
        if (c0m4 == null || montageComposerActivity.A00 == null) {
            return;
        }
        ((C34354GJp) c0m4.get()).A00(montageComposerActivity, montageComposerActivity.A00);
    }

    /* JADX WARN: Finally extract failed */
    public static void A1C(final MontageComposerActivity montageComposerActivity) {
        C0M4 c0m4;
        if (((C81463qK) montageComposerActivity.A0E.get()).A06() && montageComposerActivity.A08.A0I.contains(C6HZ.A02)) {
            montageComposerActivity.setRequestedOrientation(1);
        }
        if (montageComposerActivity.A0B) {
            String stringExtra = montageComposerActivity.getIntent().getStringExtra("art_picker_section_id");
            long longExtra = montageComposerActivity.getIntent().getLongExtra("composition_id", 0L);
            if (stringExtra != null && !Objects.equal(stringExtra, ConstantsKt.CAMERA_ID_FRONT) && longExtra != 0 && (c0m4 = montageComposerActivity.A01) != null && montageComposerActivity.A00 != null) {
                ((C34700Gds) c0m4.get()).A01 = new C36821iQ() { // from class: X.4Pe
                    @Override // p000X.C36821iQ, p000X.C4G2
                    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
                        ArtItem artItem = (ArtItem) obj2;
                        MontageComposerFragment montageComposerFragment = this.A00.A05;
                        if (montageComposerFragment != null) {
                            montageComposerFragment.A1U(artItem, true);
                        }
                    }
                };
                C34700Gds c34700Gds = (C34700Gds) montageComposerActivity.A01.get();
                FbUserSession fbUserSession = montageComposerActivity.A00;
                C24750yX.A0G(fbUserSession, 3);
                C92154So c92154So = new C92154So();
                c92154So.A02 = stringExtra;
                c92154So.A00 = longExtra;
                c92154So.A01 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c34700Gds.A01 == null) {
                    throw AnonymousClass001.A0P("Must call setCallback() first");
                }
                C64352vo c64352vo = new C64352vo(59);
                c64352vo.A08("sectionId", c92154So.A02);
                c64352vo.A08("compositionId", String.valueOf(c92154So.A00));
                c64352vo.A04(C34700Gds.A08, AbstractC165597oP.A00(224));
                C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
                long j = C34700Gds.A07;
                c84793wtA00.A0C(j);
                c84793wtA00.A0B(j);
                C85303yD c85303yDA03 = C1O9.A02(c92154So.A01).A03(c84793wtA00);
                c34700Gds.A06 = c85303yDA03;
                C273418w.A0J(c34700Gds.A03, new C35960H8y(c92154So, c34700Gds, 1), c85303yDA03);
            }
        }
        String stringExtra2 = montageComposerActivity.getIntent().getStringExtra("montage_media_effect_id");
        if (stringExtra2 != null) {
            C92384Tq c92384Tq = new C92384Tq(montageComposerActivity);
            C92144Sn c92144Sn = new C92144Sn();
            c92144Sn.A00 = montageComposerActivity;
            c92144Sn.A01 = C271818c.A00(16421);
            c92144Sn.A02 = c92384Tq;
            C271918d c271918dA00 = C271918d.A00(502);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession2 = montageComposerActivity.A00;
            if (fbUserSession2 != null) {
                C197179Qq c197179QqA0j = ((HTL) c271918dA00.get()).A0j(c92144Sn.A00, fbUserSession2);
                C41733Jme c41733Jme = (C41733Jme) AbstractC272018e.A05(100770);
                ((AbstractC36548HYb) c197179QqA0j).A00 = new C42357K4l(fbUserSession2, c92144Sn);
                c197179QqA0j.A0A(c41733Jme.A02(ImmutableList.m411of((Object) stringExtra2)));
            }
        }
        C0X0 c0x0BH4 = montageComposerActivity.BH4();
        String strA00 = AbstractC93724aA.A00(182);
        MontageComposerFragment montageComposerFragment = (MontageComposerFragment) c0x0BH4.A0a(strA00);
        montageComposerActivity.A05 = montageComposerFragment;
        if (montageComposerFragment == null) {
            NavigationTrigger navigationTriggerA03 = montageComposerActivity.A09;
            if (navigationTriggerA03 == null) {
                navigationTriggerA03 = NavigationTrigger.A03(XplatRemoteAsset.UNKNOWN);
            }
            montageComposerActivity.A05 = MontageComposerFragment.A06(montageComposerActivity.A08, navigationTriggerA03);
            C0A7 c0a7 = new C0A7(c0x0BH4);
            c0a7.A0T(montageComposerActivity.A05, strA00, R.id.content);
            c0a7.A02(true, true);
        }
        MontageComposerFragment montageComposerFragment2 = montageComposerActivity.A05;
        montageComposerFragment2.A06 = new InterfaceC161467hA() { // from class: X.4Wh
        };
        montageComposerFragment2.A07 = new GmK(montageComposerActivity, montageComposerActivity.A08, montageComposerActivity.A0B);
        C4MP c4mp = (C4MP) montageComposerActivity.A0L.get();
        Resources resources = montageComposerActivity.getResources();
        MontageComposerFragmentParams montageComposerFragmentParams = montageComposerActivity.A08;
        AbstractC272018e.A0F(c4mp);
        try {
            C32781Fbd c32781Fbd = new C32781Fbd();
            c32781Fbd.A04 = C271818c.A00(16426);
            c32781Fbd.A00 = montageComposerActivity;
            c32781Fbd.A02 = new C271918d(montageComposerActivity, 100595);
            c32781Fbd.A03 = new C27801Bb(montageComposerActivity, 49494);
            c32781Fbd.A01 = resources;
            c32781Fbd.A05 = montageComposerFragmentParams;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            montageComposerActivity.A07 = c32781Fbd;
            C4MP c4mp2 = (C4MP) montageComposerActivity.A0K.get();
            NavigationTrigger navigationTriggerA032 = montageComposerActivity.A09;
            if (navigationTriggerA032 == null) {
                navigationTriggerA032 = NavigationTrigger.A03(XplatRemoteAsset.UNKNOWN);
            }
            AbstractC272018e.A0F(c4mp2);
            C32861FdZ c32861FdZ = new C32861FdZ();
            c32861FdZ.A00 = montageComposerActivity;
            c32861FdZ.A01 = navigationTriggerA032;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            montageComposerActivity.A06 = c32861FdZ;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static void A1D(MontageComposerActivity montageComposerActivity) {
        C0M4 c0m4;
        MontageComposerFragmentParams montageComposerFragmentParams = montageComposerActivity.A08;
        if (!montageComposerFragmentParams.A0V || montageComposerFragmentParams.A06 == null || (c0m4 = montageComposerActivity.A0C) == null) {
            return;
        }
        C34442GSc c34442GSc = (C34442GSc) c0m4.get();
        FbUserSession fbUserSession = montageComposerActivity.A00;
        Preconditions.checkNotNull(fbUserSession);
        C1E6.A0D(new C4NI(montageComposerActivity, 2), c34442GSc.A06(montageComposerActivity, fbUserSession, montageComposerActivity.A08.A06));
    }

    public static boolean A1E(Context context, MontageComposerActivity montageComposerActivity) {
        Uri uri;
        Intent intent = montageComposerActivity.getIntent();
        String strA00 = AnonymousClass000.A00(1);
        if (intent.hasExtra(strA00) && (uri = (Uri) montageComposerActivity.getIntent().getParcelableExtra(strA00)) != null && Build.VERSION.SDK_INT >= 34) {
            ContentResolver contentResolver = context.getContentResolver();
            C24750yX.A0G(contentResolver, 1);
            if (((C186188pa) AbstractC272018e.A05(135)).A0C(montageComposerActivity).BRh(AbstractC22351AkC.A00(0))) {
                try {
                    LinkedHashSet linkedHashSetA01 = GM1.A01(contentResolver);
                    ArrayList arrayListA00 = GM1.A00(contentResolver, uri);
                    if ((arrayListA00 instanceof Collection) && arrayListA00.isEmpty()) {
                        return true;
                    }
                    Iterator it = arrayListA00.iterator();
                    while (it.hasNext()) {
                        if (!linkedHashSetA01.contains(Long.valueOf(AnonymousClass001.A07(it.next())))) {
                            return false;
                        }
                    }
                    return true;
                } catch (Exception e) {
                    InterfaceC09250Jq interfaceC09250JqA01 = ((C51155Ol7) C272118f.A01(99493)).A01("exception_checking_media_permission", "PartialMediaPermissions");
                    if (interfaceC09250JqA01 != null) {
                        interfaceC09250JqA01.A8c(TraceFieldType.Uri, uri.toString());
                        interfaceC09250JqA01.CxF(e);
                        interfaceC09250JqA01.report();
                    }
                }
            }
        }
        return false;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        MontageComposerFragment montageComposerFragment = this.A05;
        if (montageComposerFragment != null) {
            montageComposerFragment.A07 = null;
        }
        C0M4 c0m4 = this.A01;
        if (c0m4 != null && c0m4.get() != null) {
            ((C34700Gds) this.A01.get()).AEA();
        }
        C0M4 c0m42 = this.A0D;
        if (c0m42 != null) {
            ((G9a) c0m42.get()).A00 = new IFA("", false, false, false, false);
        }
        super.A2n();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        boolean z;
        super.A31(bundle);
        this.A00 = C18O.A0C().A03(this);
        ((C5RF) C272118f.A01(69035)).A09(this.A00, this);
        this.A09 = (NavigationTrigger) getIntent().getParcelableExtra("trigger2");
        MontageComposerFragmentParams montageComposerFragmentParams = (MontageComposerFragmentParams) AbstractC08260Ek.A01(MontageComposerFragmentParams.CREATOR, getIntent().getParcelableExtra("fragment_params"), MontageComposerFragmentParams.class);
        if (montageComposerFragmentParams == null) {
            FbUserSession fbUserSession = this.A00;
            C6HY c6hy = C6HY.A02;
            C6HV c6hv = C6HV.A18;
            C81463qK c81463qK = (C81463qK) this.A0E.get();
            C24750yX.A0G(fbUserSession, 0);
            C24750yX.A0G(c81463qK, 3);
            J7G j7g = (J7G) C1C7.A05(fbUserSession, 101167);
            MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
            builder.A0D = c6hy;
            builder.A0E = c6hv;
            builder.A04(AbstractC147896v0.A06(fbUserSession, c81463qK, j7g, c6hv));
            builder.A0A = C6HZ.A02;
            builder.A03(AbstractC147896v0.A05(fbUserSession, c81463qK, j7g, c6hv));
            C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
            c147906v1.A0O = true;
            c147906v1.A0L = true;
            builder.A02 = new MediaPickerEnvironment(c147906v1);
            EnumC131566Hd enumC131566HdA01 = AbstractC147896v0.A01(this, fbUserSession, c6hv);
            C24750yX.A0G(enumC131566HdA01, 0);
            builder.A09 = enumC131566HdA01;
            MontageComposerFragmentParams montageComposerFragmentParamsA00 = builder.A00();
            this.A08 = montageComposerFragmentParamsA00;
            montageComposerFragmentParamsA00.A05 = (ThreadKey) getIntent().getParcelableExtra("fragment_thread_key_param");
        } else {
            this.A08 = montageComposerFragmentParams;
        }
        if (getIntent().getBooleanExtra("camera_force_back_facing", false)) {
            this.A08.A0B = C6HU.A02;
        }
        C6HY c6hy2 = this.A08.A0D;
        if (c6hy2 == C6HY.A02 || c6hy2 == C6HY.A06) {
            z = true;
        } else {
            z = false;
            if (c6hy2 == C6HY.A07) {
            }
        }
        Preconditions.checkState(z);
        this.A0B = getIntent().getBooleanExtra("from_notification", false);
        String[] strArrA01 = AbstractC105624xc.A01(getBaseContext(), new String[]{AnonymousClass000.A00(40), AnonymousClass000.A00(113)}, false);
        if (this.A08.A0c) {
            overridePendingTransition(com.facebook.orca.R.anim._name_removed__res_0x7f01002f, com.facebook.orca.R.anim._name_removed__res_0x7f01002f);
        }
        if (this.A08.A0E != C6HV.A0q || ((L77) this.A0M.get()).A09(strArrA01)) {
            A1C(this);
            return;
        }
        C0M4 c0m4 = this.A04;
        if (c0m4 != null) {
            if (this.A0A == null) {
                this.A0A = ((C51p) c0m4.get()).A00(this);
            }
            C6F3 c6f3 = new C6F3();
            c6f3.A00(getResources().getString(2132026323));
            c6f3.A00 = 2;
            c6f3.A05 = true;
            RequestPermissionsConfig requestPermissionsConfig = new RequestPermissionsConfig(c6f3);
            final Context baseContext = getBaseContext();
            this.A0A.AHe(requestPermissionsConfig, new C9Ue() { // from class: X.4Qg
                @Override // p000X.C9Ue
                public void A00() {
                    MontageComposerActivity montageComposerActivity = this;
                    if (MontageComposerActivity.A1E(baseContext, montageComposerActivity)) {
                        MontageComposerActivity.A1C(montageComposerActivity);
                    } else {
                        montageComposerActivity.setResult(0);
                        montageComposerActivity.finish();
                    }
                }

                @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
                public void onPermissionsGranted() {
                    MontageComposerActivity.A1C(this);
                }
            }, strArrA01);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        this.A01 = new C271918d(this, 100776);
        this.A02 = C271918d.A00(100994);
        this.A03 = new C271918d(this, 100983);
        this.A0C = new C271918d(this, 100091);
        this.A04 = C271918d.A00(49243);
        this.A0D = C271818c.A00(100185);
    }

    @Override // p000X.C4ZD
    public void AUj() {
        C40913JXq c40913JXq = (C40913JXq) this.A0J.get();
        MontageComposerFragmentParams montageComposerFragmentParams = this.A08;
        c40913JXq.A00(montageComposerFragmentParams.A0E, montageComposerFragmentParams.A0Q, "exit_montage");
        A1B(this);
    }

    @Override // p000X.C4ZD
    public void BdQ(Object obj, int i) {
        MontageComposerFragment montageComposerFragment = this.A05;
        if (montageComposerFragment != null) {
            C42349K4c c42349K4c = montageComposerFragment.A04;
            long j = c42349K4c.A00;
            long jA0D = C18P.A0D(c42349K4c.A0D);
            c42349K4c.A00 = jA0D;
            if (jA0D - j > 500) {
                C7XX c7xx = c42349K4c.A1Q;
                if (c7xx == null) {
                    throw AnonymousClass001.A0P("An FB homebase handler must be defined.");
                }
                Context context = c42349K4c.A01;
                C41976Jt4 c41976Jt4 = c42349K4c.A1B;
                JTD jtd = c7xx.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = jtd.A03;
                c1ye.A05(AbstractC93724aA.A00(406), "handleFbHomebaseCallback");
                try {
                    if (JTD.A00(jtd)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04(AbstractC93724aA.A00(175), "handleFbHomebaseCallback");
                        try {
                            try {
                                MontageFbHomebaseLauncherImpl montageFbHomebaseLauncherImpl = jtd.A02;
                                C24750yX.A0H(context, 0, c41976Jt4);
                                ((InterfaceC93334Yt) AbstractC272018e.A05(212997)).BQI(context, montageFbHomebaseLauncherImpl.A00, c41976Jt4, obj, i);
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    }
                } finally {
                    c1ye.A00();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0012  */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        super.onActivityResult(i, i2, intent);
        MontageComposerFragment montageComposerFragment = this.A05;
        if (montageComposerFragment != null) {
            z = C6HV.A04.equals(montageComposerFragment.A0A);
        }
        if (z && i == 1) {
            if (intent == null || intent.getExtras() == null || !intent.getBooleanExtra("extra_bcf_media_shared", false)) {
                return;
            }
        } else if (i == 1) {
            if (i2 != -1) {
                return;
            }
        } else {
            if (i != 7379) {
                return;
            }
            if (i2 != -1 && i2 != 0) {
                return;
            }
        }
        setResult(-1);
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        MontageComposerFragment montageComposerFragment = this.A05;
        if (montageComposerFragment == null || !montageComposerFragment.Bqr()) {
            A1D(this);
            super.onBackPressed();
            C0M4 c0m4 = this.A02;
            if (c0m4 == null || this.A00 == null) {
                return;
            }
            ((C34354GJp) c0m4.get()).A00(this, this.A00);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        MontageComposerFragment montageComposerFragment = this.A05;
        if (montageComposerFragment == null || !montageComposerFragment.A1V(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00a5  */
    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        C42349K4c c42349K4c;
        IZN izn;
        int keyCode;
        MontageComposerFragment montageComposerFragment = this.A05;
        if (montageComposerFragment != null && (c42349K4c = montageComposerFragment.A04) != null) {
            MontageComposerFragment montageComposerFragment2 = c42349K4c.A16.A01;
            if (montageComposerFragment2.A0F) {
                EnumC39741IuA enumC39741IuAA1R = montageComposerFragment2.A1R();
                if (enumC39741IuAA1R == null) {
                    enumC39741IuAA1R = EnumC39741IuA.A03;
                }
                if (enumC39741IuAA1R == EnumC39741IuA.A02 && c42349K4c.A1G.A04() == C6HZ.A02 && !c42349K4c.A1L.BYH() && (izn = c42349K4c.A18.A03) != null) {
                    FbUserSession fbUserSession = izn.A01;
                    IZN.A00(((AbstractC41979JtA) izn).A04, fbUserSession, izn);
                    CaptureButton captureButton = izn.A0B;
                    if (captureButton != null) {
                        C24750yX.A0G(fbUserSession, 0);
                        C24750yX.A0G(keyEvent, 1);
                        C157857ak c157857ak = (C157857ak) C273418w.A0D(captureButton.A0P);
                        if (keyEvent.getAction() == 1 && (((keyCode = keyEvent.getKeyCode()) == 25 || keyCode == 24) && ((c157857ak.A03 || c157857ak.A04) && c157857ak.A01 != null))) {
                            C157857ak.A00(keyEvent, c157857ak);
                            if (c157857ak.A03 || c157857ak.A04) {
                                return true;
                            }
                            JNF jnf = c157857ak.A01;
                            if (jnf == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            CaptureButton.A01(jnf.A00);
                            if (!c157857ak.A02) {
                                JNF jnf2 = c157857ak.A01;
                                if (jnf2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                CaptureButton captureButton2 = jnf2.A00;
                                JQ9 jq9 = captureButton2.A06;
                                if (jq9 != null) {
                                    C40761JRg c40761JRg = jq9.A01.A0B;
                                    if (!c40761JRg.A00 || !c40761JRg.A01) {
                                        captureButton2.A08();
                                    }
                                }
                            }
                            c157857ak.A03 = false;
                            c157857ak.A04 = false;
                            c157857ak.A02 = false;
                            return true;
                        }
                    }
                }
            }
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        A1B(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        if (Build.VERSION.SDK_INT >= 35 && getApplicationInfo().targetSdkVersion >= 35 && getWindow() != null) {
            C43411vV.A02(getWindow(), -16777216);
            AbstractC43401vU.A03(getWindow(), -16777216);
        }
        if (this.A00 != null) {
            C6Ht.A00(getApplicationContext(), AbstractC93724aA.A00(318), ((C81553qT) this.A0G.get()).A00(this.A00));
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("fragment_params", AbstractC08260Ek.A00(this.A08));
        super.onSaveInstanceState(bundle);
    }
}
