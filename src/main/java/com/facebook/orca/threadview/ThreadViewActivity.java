package com.facebook.orca.threadview;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.composer.params.ComposerInitParams;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.publicchats.prompts.composerextension.CreatePromptExtensionExtras;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.threadview.surfaceoptions.model.CustomUpButtonConfig;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.messaging.threadview.surfaceoptions.model.UpButtonConfig;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC08940Hq;
import p000X.AbstractC136606an;
import p000X.AbstractC137886d4;
import p000X.AbstractC165597oP;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AbstractC17990lQ;
import p000X.AbstractC187008qz;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC34101dM;
import p000X.AbstractC34501e4;
import p000X.AbstractC34575Gbm;
import p000X.AbstractC40364JBh;
import p000X.AbstractC40721qH;
import p000X.AbstractC40881qX;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C05A;
import p000X.C06A;
import p000X.C0A7;
import p000X.C0A8;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C141006ie;
import p000X.C185018n1;
import p000X.C185058n6;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C21082A5y;
import p000X.C22368AkU;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C2R7;
import p000X.C30488EPt;
import p000X.C32857FdU;
import p000X.C34231dc;
import p000X.C35291fi;
import p000X.C36153HGr;
import p000X.C36453HTn;
import p000X.C36611i3;
import p000X.C36871Heg;
import p000X.C41161r5;
import p000X.C44971LEw;
import p000X.C44B;
import p000X.C48944Ndo;
import p000X.C4CF;
import p000X.C62112rg;
import p000X.C82503sC;
import p000X.ECF;
import p000X.ECG;
import p000X.ECm;
import p000X.EDJ;
import p000X.EN3;
import p000X.EN4;
import p000X.ENB;
import p000X.EnumC198449Za;
import p000X.EnumC28021Bz;
import p000X.EnumC680338f;
import p000X.GPQ;
import p000X.HBT;
import p000X.HW7;
import p000X.HXU;
import p000X.HYA;
import p000X.InterfaceC75773db;
import p000X.InterfaceC83873v4;
import p000X.InterfaceC877446q;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class ThreadViewActivity extends FbFragmentActivity implements C4CF, InterfaceC83873v4, C44B, InterfaceC75773db {
    public C02P A00;
    public ThreadKey A01;
    public EnumC28021Bz A02;
    public C34231dc A03;
    public C41161r5 A05;
    public final C0M4 A09 = C271818c.A00(65723);
    public final C82503sC A0A = (C82503sC) C272118f.A01(148438);
    public final C0M4 A08 = C271918d.A00(16396);
    public final C0M4 A06 = C271918d.A00(32769);
    public final InterfaceC877446q A07 = new EN4(this, 8);
    public boolean A04 = false;

    @NeverInline
    public static Intent A1A(Context context, ThreadKey threadKey) {
        if (context == null) {
            Preconditions.checkNotNull(context);
        } else {
            if (threadKey != null) {
                Intent intentA0E = C18N.A0E(context, ThreadViewActivity.class);
                intentA0E.setExtrasClassLoader(ThreadViewActivity.class.getClassLoader());
                intentA0E.putExtra("thread_key", threadKey);
                return intentA0E;
            }
            Preconditions.checkNotNull(threadKey);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ThreadKey A1B(Intent intent) {
        boolean z;
        if (!intent.hasExtra("thread_key")) {
            z = intent.hasExtra("thread_key_string");
        }
        String strA0Z = AnonymousClass001.A0Z(intent, "Intent has no threadKey. Intent = ", AnonymousClass001.A0k());
        if (z) {
            ThreadKey threadKey = (ThreadKey) intent.getParcelableExtra("thread_key");
            return threadKey == null ? ECG.A0T(intent.getStringExtra("thread_key_string")) : threadKey;
        }
        Preconditions.checkArgument(z, strA0Z);
        throw C0RU.createAndThrow();
    }

    private ThreadViewSurfaceOptions A3F() {
        if (!(this instanceof ThreadViewBubblesActivity) || !AbstractC40721qH.A00(this)) {
            return AbstractC34101dM.A00;
        }
        C273418w.A0G(((C32857FdU) AbstractC272018e.A07(this, 66325)).A01);
        CustomUpButtonConfig customUpButtonConfig = new CustomUpButtonConfig();
        customUpButtonConfig.A00 = 2132029581;
        customUpButtonConfig.A01 = C01892.fb_ic_app_messenger_filled_24;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new ThreadViewSurfaceOptions(null, null, new UpButtonConfig(customUpButtonConfig, null, "BUBBLES_THREAD_VIEW_UP_BUTTON_HANDLER"));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        AbstractC34501e4.A00(fragment, this.A07);
        if (fragment instanceof C34231dc) {
            C34231dc c34231dc = (C34231dc) fragment;
            this.A03 = c34231dc;
            c34231dc.A0a = new ENB(this, 3);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        C18960nH.A0E("BIZ_VC_DEBUG", "ThreadViewActivity.onActivityDestroy()");
        super.A2n();
        C41161r5 c41161r5 = this.A05;
        if (c41161r5 != null) {
            c41161r5.A06();
            this.A05 = null;
        }
        if (this.A03 == null || isChangingConfigurations()) {
            return;
        }
        this.A03.A1Y();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2z(Context context) {
        this.A00 = (C02P) AbstractC93734aB.A11();
    }

    /* JADX WARN: Type inference failed for: r3v100, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v101, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v88, types: [X.ECm, java.lang.Object] */
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws Resources.NotFoundException {
        EnumC28021Bz enumC28021BzA01;
        ThreadViewMessagesInitParams threadViewMessagesInitParamsA00;
        C141006ie c141006ie;
        Context context;
        C34231dc c34231dc;
        ?? eCm;
        HashSet hashSetA0x;
        C18960nH.A0E("BIZ_VC_DEBUG", "ThreadViewActivity.onActivityCreate()");
        super.A31(bundle);
        FbUserSession fbUserSessionA03 = C18O.A0C().A03(this);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA03;
        C18960nH.A0N("BIZ_VC_DEBUG", "ThreadViewActivity.onActivityCreate() - logged_in_user == page_id is %b", Boolean.valueOf(fbUserSessionImpl.A00.equals(fbUserSessionImpl.A02)));
        setContentView(C01932._name_removed__res_0x7f1e05c0);
        C0X0 c0x0BH4 = BH4();
        if (c0x0BH4.A0a("threadViewFragment") == null) {
            C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
            c0a7A0F.A0S(C34231dc.A05(null, A3F()), "threadViewFragment", R.id._name_removed__res_0x7f0b16e4);
            c0a7A0F.A08();
        }
        if (bundle == null && this.A00 != C02P.A0X) {
            C0A7 c0a7A0F2 = AbstractC22357AkI.A0F(this);
            c0a7A0F2.A0O(new C185058n6(), R.id._name_removed__res_0x7f0b187f);
            c0a7A0F2.A06();
        }
        Intent intent = getIntent();
        this.A01 = (bundle == null || !bundle.containsKey("thread_key")) ? A1B(intent) : AbstractC22352AkD.A0a(bundle, "thread_key");
        if (bundle == null || !bundle.containsKey("extra_thread_source")) {
            enumC28021BzA01 = (EnumC28021Bz) intent.getSerializableExtra("extra_thread_view_source");
            if (enumC28021BzA01 == null) {
                enumC28021BzA01 = AbstractC136606an.A01(EnumC28021Bz.A1r, intent.getStringExtra(C18M.A00(12)));
            }
        } else {
            enumC28021BzA01 = (EnumC28021Bz) bundle.getSerializable("extra_thread_source");
        }
        if (enumC28021BzA01 == null) {
            enumC28021BzA01 = EnumC28021Bz.A1r;
        }
        this.A02 = enumC28021BzA01;
        MessageDeepLinkInfo messageDeepLinkInfo = (MessageDeepLinkInfo) intent.getParcelableExtra("extra_thread_view_message_to_show");
        if (bundle == null) {
            ThreadViewMessagesInitParams threadViewMessagesInitParams = (ThreadViewMessagesInitParams) intent.getParcelableExtra("thread_view_messages_init_params");
            if (threadViewMessagesInitParams == null) {
                eCm = new ECm();
            } else {
                Object obj = new Object();
                eCm.A06 = threadViewMessagesInitParams.A06;
                eCm.A0G = threadViewMessagesInitParams.A0G;
                eCm.A00 = threadViewMessagesInitParams.A00;
                eCm.A09 = threadViewMessagesInitParams.A09;
                eCm.A04 = threadViewMessagesInitParams.A04;
                eCm.A03 = threadViewMessagesInitParams.A03;
                eCm.A02 = threadViewMessagesInitParams.A02;
                eCm.A0E = threadViewMessagesInitParams.A0E;
                eCm.A0F = threadViewMessagesInitParams.A0F;
                eCm.A0J = threadViewMessagesInitParams.A0J;
                eCm.A07 = threadViewMessagesInitParams.A07;
                eCm.A0B = threadViewMessagesInitParams.A0B;
                eCm.A0N = threadViewMessagesInitParams.A0N;
                eCm.A0L = threadViewMessagesInitParams.A0L;
                eCm.A0O = threadViewMessagesInitParams.A0O;
                eCm.A0K = threadViewMessagesInitParams.A0K;
                eCm.A08 = threadViewMessagesInitParams.A08;
                eCm.A0D = threadViewMessagesInitParams.A0D;
                eCm.A0C = threadViewMessagesInitParams.A0C;
                eCm.A0H = threadViewMessagesInitParams.A0H;
                eCm.A0A = threadViewMessagesInitParams.A0A;
                eCm.A01 = threadViewMessagesInitParams.A01;
                eCm.A0I = threadViewMessagesInitParams.A0I;
                eCm.A05 = threadViewMessagesInitParams.A05;
                eCm = obj;
            }
            ComposerInitParams composerInitParamsA00 = EN3.A00(intent);
            ComposerAppAttribution composerAppAttribution = null;
            boolean z = false;
            String str = null;
            boolean z2 = false;
            boolean z3 = false;
            String str2 = null;
            boolean z4 = false;
            String str3 = null;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            if (composerInitParamsA00 != null) {
                composerAppAttribution = composerInitParamsA00.A01;
                z = composerInitParamsA00.A06;
                str = composerInitParamsA00.A02;
                z2 = composerInitParamsA00.A07;
                z3 = composerInitParamsA00.A08;
                str2 = composerInitParamsA00.A03;
                z4 = composerInitParamsA00.A09;
                str3 = composerInitParamsA00.A04;
                z5 = composerInitParamsA00.A0A;
                z6 = composerInitParamsA00.A0B;
                z7 = composerInitParamsA00.A0C;
                z8 = composerInitParamsA00.A0D;
                z9 = composerInitParamsA00.A0E;
                hashSetA0x = C18N.A0y(composerInitParamsA00.A05);
            } else {
                hashSetA0x = AnonymousClass001.A0x();
            }
            eCm.A06 = new ComposerInitParams(ComposerInitParamsSpec$ComposerLaunchSource.A05, composerAppAttribution, str, str2, str3, AbstractC93764aE.A0e("composerLaunchSource", hashSetA0x, hashSetA0x), z, z2, z3, z4, z5, z6, z7, z8, z9);
            threadViewMessagesInitParamsA00 = eCm.A00();
        } else {
            threadViewMessagesInitParamsA00 = null;
        }
        Parcelable parcelableExtra = null;
        if (intent.hasExtra("entrypoint")) {
            parcelableExtra = intent.getParcelableExtra("entrypoint");
            intent.removeExtra("entrypoint");
        }
        NavigationTrigger navigationTriggerA05 = (NavigationTrigger) parcelableExtra;
        if (navigationTriggerA05 == null) {
            String stringExtra = null;
            if (intent.hasExtra("trigger")) {
                stringExtra = intent.getStringExtra("trigger");
                intent.removeExtra("trigger");
            }
            navigationTriggerA05 = NavigationTrigger.A05(stringExtra);
        }
        ThreadPreviewParams threadPreviewParams = (ThreadPreviewParams) intent.getParcelableExtra("extra_thread_preview_params");
        ThreadViewParams threadViewParams = (ThreadViewParams) intent.getParcelableExtra("extra_thread_view_params");
        C34231dc c34231dc2 = this.A03;
        if (threadViewParams != null) {
            c141006ie = new C141006ie();
            c141006ie.A01(threadViewParams);
            c141006ie.A0C = threadViewMessagesInitParamsA00;
        } else {
            c141006ie = new C141006ie();
            ThreadKey threadKey = this.A01;
            if (threadKey == null) {
                Preconditions.checkNotNull(threadKey);
                throw C0RU.createAndThrow();
            }
            c141006ie.A08 = threadKey;
            c141006ie.A02(this.A02);
            c141006ie.A0C = threadViewMessagesInitParamsA00;
            c141006ie.A09 = navigationTriggerA05;
            c141006ie.A0A = messageDeepLinkInfo;
            c141006ie.A0F = threadPreviewParams;
        }
        c34231dc2.A1b(new ThreadViewParams(c141006ie));
        if (AbstractC137886d4.A00("focus_compose", intent)) {
            this.A03.A1c(false);
        }
        if (AbstractC137886d4.A00("open_camera", intent)) {
            this.A03.A1a();
        }
        if (AbstractC137886d4.A00("create_prompt", intent)) {
            C34231dc c34231dc3 = this.A03;
            ThreadKey threadKeyA1B = A1B(intent);
            threadKeyA1B.getClass();
            c34231dc3.A0b.A1Y();
            c34231dc3.A0b.A0a.A1a.BjT(EDJ.A00(new CreatePromptExtensionExtras(threadKeyA1B)));
        }
        if (AbstractC137886d4.A00("create_poll", intent)) {
            C34231dc c34231dc4 = this.A03;
            ThreadKey threadKeyA1B2 = A1B(intent);
            threadKeyA1B2.getClass();
            PollingInputParams pollingInputParams = new PollingInputParams(EnumC198449Za.POLL_COMPOSER_ENTRY_POINT, threadKeyA1B2, null, null, null, false);
            c34231dc4.A0b.A1Y();
            c34231dc4.A0b.A0a.A1a.BjT(EDJ.A04(pollingInputParams, GPQ.A01, threadKeyA1B2));
        }
        if (AbstractC137886d4.A00("EXTRA_VOIP_START_CALL_WITH_CONFIRMATION", intent) && (c34231dc = this.A03) != null) {
            ThreadSummary threadSummaryA05 = ((C36611i3) c34231dc.A0B.get()).A05(c34231dc.A0H);
            if (threadSummaryA05 == null) {
                C18N.A0I(c34231dc.A1A).DBI("ThreadViewFragment_CallConfirmation_NoThreadSummary", "Attempted to show start call confirmation with null thread summary");
            } else {
                C185018n1 c185018n1 = (C185018n1) c34231dc.A1D.get();
                FbUserSession fbUserSession = c34231dc.A08;
                Preconditions.checkNotNull(fbUserSession);
                c185018n1.A00(c34231dc.getContext(), fbUserSession, threadSummaryA05, null);
            }
        }
        if (AbstractC137886d4.A00("open_page_pre_call_bottom_sheet", intent)) {
            String stringExtra2 = intent.getStringExtra("page_pre_call_ad_id");
            C34231dc c34231dc5 = this.A03;
            if (c34231dc5 != null && stringExtra2 != null && (context = c34231dc5.getContext()) != null) {
                Object objA05 = AbstractC272018e.A05(82849);
                FbUserSession fbUserSession2 = c34231dc5.A08;
                ThreadKey threadKey2 = c34231dc5.A0H;
                C24750yX.A0G(fbUserSession2, 0);
                if (threadKey2 == null) {
                    C21082A5y.A00();
                } else {
                    String strValueOf = String.valueOf(threadKey2.A05);
                    if (strValueOf == null) {
                        throw AnonymousClass001.A0P(AbstractC165597oP.A00(232));
                    }
                    String strA15 = AbstractC93734aB.A15(threadKey2);
                    if (strA15 == null) {
                        throw AnonymousClass001.A0P(AbstractC165597oP.A00(213));
                    }
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "camc_android_app_switch_bottom_sheet_initiated");
                    try {
                        if (c62112rgA0A.isSampled()) {
                            AbstractC93744aC.A1A(c62112rgA0A, Long.parseLong(strA15));
                            c62112rgA0A.A6X("ad_id", C18O.A0c(stringExtra2));
                            c62112rgA0A.A6X("user_id", C18O.A0c(strValueOf));
                            c62112rgA0A.A7f(AnonymousClass000.A00(43), AbstractC76793hO.A00(140));
                            c62112rgA0A.Beo();
                        }
                    } catch (NumberFormatException e) {
                        C18960nH.A0N(AbstractC165597oP.A00(290), "logCamcBottomSheetInitiatedEvent failed with exception! pageId:%s adId:%s userId:%s, Exception:%s", strA15, stringExtra2, strValueOf, e.getMessage());
                    }
                    Map mapA10 = AbstractC165637oT.A10("user_id", strValueOf, C18N.A17("ad_id", stringExtra2), C18N.A17(AbstractC165597oP.A00(667), new C36871Heg(new C36153HGr(new C22368AkU(22, context, threadKey2, objA05, fbUserSession2), 2))), C18N.A17("page_id", strA15));
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    if (AbstractC165637oT.A09(linkedHashMapA10, mapA10) < 0) {
                        throw AbstractC165607oQ.A0z();
                    }
                    LinkedHashMap linkedHashMapA102 = C18N.A10();
                    Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC34575Gbm.A00);
                    }
                    C48944Ndo c48944Ndo = new C48944Ndo(true, "com.bloks.www.screen_query.BloksPagePreCallScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true);
                    HYA hyaA00 = AbstractC40364JBh.A00(context, null, true);
                    HXU.A00(context);
                    c48944Ndo.A01(context, new C44971LEw(null, true, false, true, 40), hyaA00);
                }
            }
        }
        boolean booleanExtra = intent.getBooleanExtra("should_open_camera_instantly", false);
        MontageComposerFragmentParams montageComposerFragmentParams = (MontageComposerFragmentParams) intent.getParcelableExtra("montage_composer_fragment_params");
        C34231dc c34231dc6 = this.A03;
        c34231dc6.A0u = booleanExtra;
        c34231dc6.A0K = montageComposerFragmentParams;
        if (bundle == null) {
            c34231dc6.A1Z();
        }
        Window window = getWindow();
        Preconditions.checkNotNull(window);
        window.getDecorView().setBackgroundDrawable(new ColorDrawable(Color.rgb(255, 255, 255)));
        Window window2 = getWindow();
        if (window2 == null) {
            Preconditions.checkNotNull(window2);
            throw C0RU.createAndThrow();
        }
        window2.getDecorView().setAccessibilityDelegate(new HW7(this, 2));
        ((C36453HTn) C1C7.A04(fbUserSessionA03, 115244)).A01(this);
        this.A05 = C41161r5.A03((ViewGroup) this.A07.AVz(), BH4(), null, false);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return !(this instanceof ThreadViewBubblesActivity);
    }

    @Override // p000X.C4CF
    public boolean ADe() {
        return false;
    }

    @Override // p000X.InterfaceC83873v4
    public Map AYu() {
        ThreadKey threadKey;
        C06A c06aA0E = ECF.A0E(0);
        C34231dc c34231dc = this.A03;
        if (c34231dc != null && (threadKey = c34231dc.A0H) != null) {
            c06aA0E.put("thread_key", threadKey.toString());
        }
        return c06aA0E;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "thread";
    }

    @Override // p000X.InterfaceC75773db
    public Integer AeP() {
        return C0RG.A00;
    }

    @Override // p000X.C4CF
    public ThreadKey Ai0() {
        return this.A03.A0H;
    }

    @Override // p000X.C44B
    public Map Ail() {
        C34231dc c34231dc = this.A03;
        if (c34231dc == null || !c34231dc.isVisible()) {
            return null;
        }
        return this.A03.Ail();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C34231dc c34231dc = this.A03;
        if (c34231dc != null) {
            c34231dc.onActivityResult(i, i2, intent);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0037, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A03(), 72343475651094499L) != false) goto L47;
     */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A05;
        if (c41161r5 == null || !c41161r5.A07()) {
            if (C0A8.A01(BH4()) && !this.A03.A1e(null)) {
                if (!AbstractC40881qX.A00(this)) {
                    A2g();
                }
                if (this.A04) {
                    super.onBackPressed();
                    overridePendingTransition(R.anim._name_removed__res_0x7f010068, R.anim._name_removed__res_0x7f010069);
                    return;
                }
                return;
            }
            if (!C0A8.A01(BH4()) || this.A03.A1e(null)) {
                return;
            }
            HBT hbt = new HBT(this);
            boolean zA00 = C0A8.A00(BH4());
            Handler handlerA0I = AbstractC93734aB.A0I(this.A08);
            if (zA00) {
                handlerA0I.postDelayed(hbt, 1L);
            } else {
                handlerA0I.post(hbt);
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 4) {
            C35291fi c35291fi = (C35291fi) this.A09.get();
            if (C30488EPt.A00 == null) {
                synchronized (C30488EPt.class) {
                    if (C30488EPt.A00 == null) {
                        C30488EPt.A00 = new C30488EPt(c35291fi);
                    }
                }
            }
            C30488EPt c30488EPt = C30488EPt.A00;
            C2R7 c2r7A0H = ECF.A0H("click");
            c2r7A0H.A0E("pigeon_reserved_keyword_module", "thread");
            c2r7A0H.A0E("pigeon_reserved_keyword_obj_type", "android_button");
            c2r7A0H.A0E("pigeon_reserved_keyword_obj_id", "back");
            c30488EPt.A03(c2r7A0H);
        }
        C34231dc c34231dc = this.A03;
        if (keyEvent.getKeyCode() != 31) {
            return super.onKeyDown(i, keyEvent);
        }
        C34231dc.A0E(c34231dc);
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return (keyEvent.getKeyCode() == 82 && this.A03.A1d()) || super.onKeyUp(i, keyEvent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-841102741);
        this.A04 = false;
        C18960nH.A0E("BIZ_VC_DEBUG", "ThreadViewActivity.onPause()");
        super.onPause();
        this.A0A.A06();
        C0DX.A07(-1741123809, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1947358230);
        this.A04 = true;
        C18960nH.A0E("BIZ_VC_DEBUG", "ThreadViewActivity.onResume()");
        super.onResume();
        C0DX.A07(622001461, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        closeOptionsMenu();
        ThreadKey threadKey = this.A03.A0H;
        if (threadKey == null) {
            threadKey = this.A01;
        }
        ECF.A1K(bundle, threadKey);
        bundle.putSerializable("extra_thread_source", this.A02);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        C34231dc c34231dc = this.A03;
        if (c34231dc != null) {
            c34231dc.A0v = z;
            C34231dc.A0G(c34231dc);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        C34231dc c34231dc = this.A03;
        if (c34231dc != null) {
            Uri data = intent.getData();
            if (AbstractC17990lQ.A00(data)) {
                Preconditions.checkNotNull(data);
                if ("user".equals(data.getAuthority())) {
                    List<String> pathSegments = data.getPathSegments();
                    if (pathSegments.size() == 2 && C18N.A0w(pathSegments, 1).equals("chatcolors")) {
                        String strA0w = C18N.A0w(pathSegments, 0);
                        ThreadKey threadKey = c34231dc.A0H;
                        Preconditions.checkNotNull(threadKey);
                        if (strA0w.equals(AbstractC93734aB.A15(threadKey))) {
                            c34231dc.A0b.A0q.A09.Cfp(EnumC680338f.A03, null);
                            return;
                        }
                    }
                }
            }
            super.startActivity(intent);
        }
    }
}
