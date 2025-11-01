package com.facebook.messaging.msys.thread.fragment;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.util.Either;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.bubbles.activity.StaxThreadViewBubblesActivity;
import com.facebook.messaging.msys.thread.composer.plugin.extensions.events.ActivateExtension;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.publicchats.prompts.composerextension.CreatePromptExtensionExtras;
import com.facebook.xapp.messaging.composer.camera.event.ActivateCameraEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.AllowFocusOnTextFieldShowingEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.RegularImmutableMap;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import p000X.AbstractC08260Ek;
import p000X.AbstractC08940Hq;
import p000X.AbstractC136606an;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC29061Hl;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0NX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C143516nI;
import p000X.C185998pF;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C19p;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C34251de;
import p000X.C34810Gfh;
import p000X.C41161r5;
import p000X.C44B;
import p000X.C47E;
import p000X.C4CF;
import p000X.C4H5;
import p000X.C55322dd;
import p000X.ECF;
import p000X.ECI;
import p000X.EDJ;
import p000X.EGA;
import p000X.EN4;
import p000X.EnumC198449Za;
import p000X.EnumC28021Bz;
import p000X.GJS;
import p000X.GPQ;
import p000X.GnL;
import p000X.GnP;
import p000X.HNH;
import p000X.InterfaceC78143k6;
import p000X.InterfaceC83873v4;
import p000X.InterfaceC877446q;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class MsysThreadViewActivity extends FbFragmentActivity implements C4H5, C4CF, InterfaceC83873v4, C44B, C47E {
    public static final GJS A00 = new GJS();
    public C41161r5 contentViewManager;
    public ThreadKey threadKey;
    public EnumC28021Bz threadViewSource;
    public final InterfaceC78143k6 handleNoMoreContentViews = new C34810Gfh(this, 3);
    public final C273418w analyticsDataProvider$delegate = C273318u.A00(98366);
    public final C273418w unexpectedEventReporter$delegate = C273318u.A00(66216);
    public final C273418w mobileConfig$delegate = AbstractC93734aB.A0b();
    public HeterogeneousMap threadInitParamsMetadata = ECF.A12();
    public final InterfaceC877446q cvmViewProvider = new EN4(this, 2);
    public final C273418w fbUserSessionManager$delegate = AbstractC22354AkF.A0C();
    public final HNH optimisticSyncResponder = new GnP(this);

    public static final void A1A(Intent intent, ThreadKey threadKey, MsysThreadViewActivity msysThreadViewActivity) {
        Either eitherA00;
        long longExtra = intent.getLongExtra("anchored_message_pk", -1L);
        long longExtra2 = intent.getLongExtra(C18M.A00(156), -1L);
        String stringExtra = intent.getStringExtra("anchored_message_id");
        Serializable serializableExtra = intent.getSerializableExtra("matched_range");
        ArrayList arrayList = serializableExtra instanceof ArrayList ? (ArrayList) serializableExtra : null;
        if (arrayList == null) {
            eitherA00 = null;
        } else if (longExtra > 0) {
            Long lValueOf = Long.valueOf(longExtra);
            eitherA00 = new Either();
            eitherA00.A00 = null;
            eitherA00.A01 = lValueOf;
            eitherA00.A02 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            if (stringExtra == null) {
                throw AnonymousClass001.A0L("Matched ranges provided for anchored message but no message ID or PK");
            }
            eitherA00 = Either.A00(stringExtra);
        }
        EnumC28021Bz enumC28021Bz = msysThreadViewActivity.threadViewSource;
        HeterogeneousMap heterogeneousMap = msysThreadViewActivity.threadInitParamsMetadata;
        Long lValueOf2 = Long.valueOf(longExtra2);
        if (longExtra2 <= 0) {
            lValueOf2 = null;
        }
        C34251de c34251deA00 = C143516nI.A00(eitherA00, threadKey, enumC28021Bz, heterogeneousMap, lValueOf2, null, arrayList, R.id.content, false);
        if (intent.getBooleanExtra(AbstractC76793hO.A00(155), false)) {
            c34251deA00.ARf(new ActivateCameraEvent(false));
        }
        if (intent.getBooleanExtra("open_camera", false)) {
            c34251deA00.ARf(new ActivateCameraEvent(false));
        }
        if (intent.getBooleanExtra("focus_compose", false)) {
            c34251deA00.ARf(AllowFocusOnTextFieldShowingEvent.A03);
        }
        if (intent.getBooleanExtra("create_prompt", false)) {
            c34251deA00.ARf(new ActivateExtension(EDJ.A00(new CreatePromptExtensionExtras(threadKey))));
        }
        if (intent.getBooleanExtra("create_poll", false)) {
            c34251deA00.ARf(new ActivateExtension(EDJ.A04(new PollingInputParams(EnumC198449Za.POLL_COMPOSER_ENTRY_POINT, threadKey, null, null, null, false), GPQ.A01, threadKey)));
        }
        if (intent.getBooleanExtra("EXTRA_VOIP_START_CALL_WITH_CONFIRMATION", false)) {
            Bundle bundleA0G = c34251deA00.mArguments;
            if (bundleA0G == null) {
                bundleA0G = C18N.A0G();
            }
            bundleA0G.putBoolean("EXTRA_VOIP_START_CALL_WITH_CONFIRMATION", true);
            c34251deA00.setArguments(bundleA0G);
        }
        if (msysThreadViewActivity instanceof StaxThreadViewBubblesActivity) {
            StaxThreadViewBubblesActivity staxThreadViewBubblesActivity = (StaxThreadViewBubblesActivity) msysThreadViewActivity;
            c34251deA00.dismissibleFragmentDelegate = staxThreadViewBubblesActivity.dismissibleFragmentDelegate;
            c34251deA00.threadViewFragmentListener = new GnL(staxThreadViewBubblesActivity, 0);
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(staxThreadViewBubblesActivity);
            c0a7A0F.A0O(c34251deA00, R.id.content);
            c0a7A0F.A08();
            return;
        }
        try {
            C41161r5 c41161r5 = msysThreadViewActivity.contentViewManager;
            if (c41161r5 == null) {
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            }
            c41161r5.CqH(c34251deA00, C0RG.A00, C18M.A00(219));
        } catch (IllegalStateException e) {
            C18960nH.A0H("MsysThreadViewActivity", "Fragment update error: ", e);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C34251de c34251de;
        C24750yX.A0G(fragment, 0);
        if ((fragment instanceof C34251de) && (c34251de = (C34251de) fragment) != null) {
            c34251de.optimisticSyncResponder = this.optimisticSyncResponder;
        }
        super.A2d(fragment);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41161r5 c41161r5 = this.contentViewManager;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.A06();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws Resources.NotFoundException {
        super.A31(bundle);
        C0X0 c0x0BH4 = BH4();
        View viewAVz = this.cvmViewProvider.AVz();
        C24750yX.A0K(viewAVz, "null cannot be cast to non-null type android.view.ViewGroup");
        this.contentViewManager = C41161r5.A03((ViewGroup) viewAVz, BH4(), this.handleNoMoreContentViews, false);
        if (c0x0BH4.A0X(R.id.content) == null) {
            if (C18N.A1X(AbstractC93744aC.A0L(this.mobileConfig$delegate), 36319261365779606L) && this.threadKey == null) {
                C18960nH.A0E("MsysThreadViewActivity", "Exiting because MTV activity launched without thread key");
                ((C0NX) C273418w.A0D(this.unexpectedEventReporter$delegate)).ACl("no thread key", 408162302).report();
                Context contextA08 = AbstractC22353AkE.A08(this);
                String strA0k = AbstractC93744aC.A0k(contextA08.getResources(), 2132034828);
                new C55322dd(contextA08).A02();
                AbstractC165607oQ.A1G(contextA08, strA0k, 1);
            } else {
                ThreadKey threadKey = this.threadKey;
                if (threadKey == null) {
                    throw AnonymousClass001.A0P("No ThreadKey available from intent nor saved state");
                }
                Intent intent = getIntent();
                if (threadKey.A01 != -1 || !ThreadKey.A0c(threadKey)) {
                    A1A(intent, threadKey, this);
                    return;
                } else if (C18N.A1X(AbstractC93744aC.A0L(this.mobileConfig$delegate), 36316881967066958L)) {
                    AbstractC29061Hl.A06(((C19p) C273418w.A0D(this.fbUserSessionManager$delegate)).A03(this), 147492);
                    C1E6.A0E(new EGA(21, threadKey, this, intent), AbstractC165617oR.A0h(AnonymousClass001.A0T("getThreadPkForThreadId not implemented")), ((C185998pF) C273418w.A0D(C273518x.A00(66716))).A01);
                    return;
                }
            }
            this.handleNoMoreContentViews.CHg();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) throws Exception {
        EnumC28021Bz enumC28021BzA01;
        HeterogeneousMap heterogeneousMapA12;
        ThreadKey threadKey;
        super.A32(bundle);
        Intent intent = getIntent();
        ThreadKey threadKeyA0Q = (ThreadKey) intent.getParcelableExtra("thread_key");
        if (threadKeyA0Q == null) {
            threadKeyA0Q = ThreadKey.A0Q(intent.getStringExtra("thread_key_string"), false);
        }
        if (C18N.A1X(AbstractC93744aC.A0L(this.mobileConfig$delegate), 36319261365648533L)) {
            if (bundle == null) {
                threadKey = null;
            } else {
                Parcelable parcelable = bundle.getParcelable("thread_key");
                Parcelable.Creator creator = ThreadKey.CREATOR;
                C24750yX.A0D(creator);
                threadKey = (ThreadKey) AbstractC08260Ek.A01(creator, parcelable, ThreadKey.class);
            }
            if (threadKeyA0Q == null) {
                threadKeyA0Q = threadKey;
            }
        }
        this.threadKey = threadKeyA0Q;
        Serializable serializableExtra = intent.getSerializableExtra("extra_thread_view_source");
        if (!(serializableExtra instanceof EnumC28021Bz) || (enumC28021BzA01 = (EnumC28021Bz) serializableExtra) == null) {
            enumC28021BzA01 = AbstractC136606an.A01(EnumC28021Bz.A1r, intent.getStringExtra(C18M.A00(12)));
        }
        this.threadViewSource = enumC28021BzA01;
        try {
            heterogeneousMapA12 = (HeterogeneousMap) intent.getParcelableExtra("thread_int_params_metadata");
        } catch (NullPointerException e) {
            C18P.A0O().softReport("npe_when_get_threadInitParamsMetadata_from_parcelable_in_MsysThreadViewActivity", e);
        }
        if (heterogeneousMapA12 == null) {
            heterogeneousMapA12 = ECF.A12();
        }
        this.threadInitParamsMetadata = heterogeneousMapA12;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return !(this instanceof StaxThreadViewBubblesActivity);
    }

    public final C34251de A3F() {
        Fragment fragmentA0X = BH4().A0X(R.id.content);
        if (fragmentA0X instanceof C34251de) {
            return (C34251de) fragmentA0X;
        }
        return null;
    }

    @Override // p000X.C4CF
    public boolean ADe() {
        return false;
    }

    @Override // p000X.C4H5
    public void ARf(ComposerEvent composerEvent) {
        C24750yX.A0G(composerEvent, 0);
        C34251de c34251deA3F = A3F();
        if (c34251deA3F != null) {
            c34251deA3F.ARf(composerEvent);
        }
    }

    @Override // p000X.InterfaceC83873v4
    public Map AYu() {
        C34251de c34251deA3F = A3F();
        if (c34251deA3F != null) {
            return c34251deA3F.AYu();
        }
        C273418w.A0G(this.analyticsDataProvider$delegate);
        ThreadKey threadKey = this.threadKey;
        return threadKey != null ? ECI.A15("thread_key", threadKey.toString()) : AnonymousClass001.A0w();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        C34251de c34251deA3F = A3F();
        return c34251deA3F != null ? c34251deA3F.AYw() : "thread";
    }

    @Override // p000X.C4CF
    public ThreadKey Ai0() {
        return this.threadKey;
    }

    @Override // p000X.C44B
    public Map Ail() {
        C34251de c34251de;
        Fragment fragmentA0X = BH4().A0X(R.id.content);
        return ((fragmentA0X instanceof C34251de) && (c34251de = (C34251de) fragmentA0X) != null && c34251de.isVisible()) ? c34251de.Ail() : RegularImmutableMap.A03;
    }

    @Override // p000X.C47E
    public int BEh() {
        C34251de c34251deA3F = A3F();
        if (c34251deA3F == null) {
            return 0;
        }
        return c34251deA3F.BEh();
    }

    @Override // p000X.C47E
    public boolean BYe() {
        C34251de c34251deA3F = A3F();
        return c34251deA3F != null && c34251deA3F.BYe();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C34251de c34251deA3F = A3F();
        if (c34251deA3F != null) {
            c34251deA3F.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.contentViewManager;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        if (c41161r5.A07()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        if (C18N.A1X(AbstractC93744aC.A0L(this.mobileConfig$delegate), 36319261365648533L)) {
            ECF.A1K(bundle, AbstractC08260Ek.A00(this.threadKey));
        }
        super.onSaveInstanceState(bundle);
    }
}
