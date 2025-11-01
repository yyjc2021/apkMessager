package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bloks.components.bkcomponentsfoaavatareditorautogencameraview.C0064xe04209eb;
import com.facebook.avatar.autogen.download.MsgrModelDownloader;
import com.facebook.avatar.autogen.facetracker.AEFaceTrackerManager;
import com.facebook.avatar.autogen.flow.AESelfieCaptureConfig;
import com.facebook.common.dextricks.Constants;
import com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider;
import java.io.File;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MEK extends AbstractC22836AsU {
    public C47889Mpz A00;
    public C0064xe04209eb A01;
    public C49306Nll A02;
    public N3K A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        C24750yX.A0G(context, 0);
        return new FrameLayout(context);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) throws IOException {
        Object objA0u;
        Application application;
        FrameLayout frameLayout = (FrameLayout) view;
        boolean zA0V = C24750yX.A0V(frameLayout, c118825ig);
        File fileA0F = AnonymousClass001.A0F(AbstractC44812L6r.A0q().A01(AbstractC36939Hfp.A00(c118825ig), 456305453), String.valueOf(System.currentTimeMillis()));
        if (!fileA0F.exists()) {
            fileA0F.mkdirs();
        }
        File fileA0F2 = AnonymousClass001.A0F(fileA0F, "TEMP_SELFIE.jpg");
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        MsgrModelDownloader msgrModelDownloader = new MsgrModelDownloader();
        msgrModelDownloader.A00 = context;
        msgrModelDownloader.A01 = AbstractC36436HSr.A0f(context);
        msgrModelDownloader.A02 = AbstractC93734aB.A1F(16436);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String canonicalPath = fileA0F2.getCanonicalPath();
        Boolean boolValueOf = Boolean.valueOf(this.A05);
        Boolean boolValueOf2 = Boolean.valueOf(this.A04);
        AESelfieCaptureConfig aESelfieCaptureConfig = new AESelfieCaptureConfig();
        aESelfieCaptureConfig.A02 = boolValueOf2;
        aESelfieCaptureConfig.A00 = msgrModelDownloader;
        aESelfieCaptureConfig.A03 = null;
        aESelfieCaptureConfig.A01 = null;
        aESelfieCaptureConfig.A04 = boolValueOf;
        aESelfieCaptureConfig.A05 = canonicalPath;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C47889Mpz c47889Mpz = this.A00;
        N7I n7i = N7I.A00;
        C24750yX.A0G(c47889Mpz, 3);
        C24750yX.A0G(n7i, 4);
        N3K n3k = new N3K();
        n3k.A00 = context;
        n3k.A04 = aESelfieCaptureConfig;
        n3k.A02 = c47889Mpz;
        n3k.A03 = n7i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = n3k;
        n3k.A01 = frameLayout;
        R7L r7lA00 = n3k.A07;
        if (r7lA00 == null) {
            r7lA00 = AbstractC52935Pvx.A00(context, new C49179Nie(n3k), null, false);
            R7L.A00(r7lA00).D6Q(921600);
            R7L.A00(r7lA00).D2n(Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
            r7lA00.A08(921600);
            r7lA00.A0D(false);
            R7L.A00(r7lA00).D2K(zA0V);
            n3k.A07 = r7lA00;
        }
        try {
            r7lA00.A07(zA0V ? 1 : 0);
            objA0u = C0Es.A00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            C18960nH.A0H("AESelfieViewProvider", "Unable to set initial camera facing", thA00);
        }
        Context context2 = n3k.A00;
        View viewA04 = r7lA00.A04();
        FrameLayout frameLayout2 = n3k.A01;
        if (frameLayout2 != null) {
            frameLayout2.addView(viewA04);
        }
        AESelfieCaptureConfig aESelfieCaptureConfig2 = n3k.A04;
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        C24750yX.A0G(context2, zA0V ? 1 : 0);
        C24750yX.A0G(abstractC63382tr, 4);
        C49176Nib c49176Nib = new C49176Nib();
        c49176Nib.A01 = aESelfieCaptureConfig2;
        c49176Nib.A03 = n3k;
        c49176Nib.A04 = abstractC63382tr;
        FaceTrackerModelsProvider faceTrackerModelsProvider = aESelfieCaptureConfig2 != null ? aESelfieCaptureConfig2.A00 : null;
        AEFaceTrackerManager aEFaceTrackerManager = AEFaceTrackerManager.faceTrackerManager;
        if (aEFaceTrackerManager == null) {
            Context contextA08 = AbstractC22353AkE.A08(context2);
            aEFaceTrackerManager = new AEFaceTrackerManager();
            aEFaceTrackerManager.context = contextA08;
            aEFaceTrackerManager.faceTrackerModelsProvider = faceTrackerModelsProvider;
            C43081up c43081upA02 = AbstractC42831uN.A02(C8RU.A01);
            aEFaceTrackerManager.coroutineScope = c43081upA02;
            C44832L7p.A01(aEFaceTrackerManager, c43081upA02, 36);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        AEFaceTrackerManager.faceTrackerManager = aEFaceTrackerManager;
        AEFaceTrackerManager.delegate = c49176Nib;
        c49176Nib.A00 = aEFaceTrackerManager;
        c49176Nib.A06 = AbstractC07270Ab.A00(null);
        c49176Nib.A07 = zA0V;
        C43081up c43081upA022 = AbstractC42831uN.A02(C0AQ.A02(abstractC63382tr, new C42451tj(null)));
        c49176Nib.A05 = c43081upA022;
        C44832L7p.A01(c49176Nib, c43081upA022, 39);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        n3k.A05 = c49176Nib;
        n3k.A06 = c49176Nib.A00;
        r7lA00.resume();
        C44832L7p.A01(N3K.A00(context2, n3k), AbstractC42831uN.A02(AbstractC42631u1.A00), 41);
        C49306Nll c49306Nll = this.A02;
        N3K n3k2 = this.A03;
        if (n3k2 == null) {
            C24750yX.A0O("selfieViewProvider");
            throw C0RU.createAndThrow();
        }
        c49306Nll.A00 = n3k2;
        ((C476427v) C273418w.A0D(c49306Nll.A01)).A01(c49306Nll);
        Context applicationContext = context.getApplicationContext();
        if (!(applicationContext instanceof Application) || (application = (Application) applicationContext) == null) {
            return null;
        }
        application.registerActivityLifecycleCallbacks(this.A01);
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        Application application;
        ViewGroup viewGroup = (ViewGroup) view;
        C24750yX.A0I(viewGroup, c118825ig);
        N3K n3k = this.A03;
        if (n3k == null) {
            C24750yX.A0O("selfieViewProvider");
            throw C0RU.createAndThrow();
        }
        R7L r7l = n3k.A07;
        if (r7l != null) {
            r7l.destroy();
        }
        Activity activityA00 = N3K.A00(n3k.A00, n3k);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        C44832L7p.A01(activityA00, AbstractC42831uN.A02(AbstractC42631u1.A00), 40);
        n3k.A07 = null;
        C49176Nib c49176Nib = n3k.A05;
        if (c49176Nib != null) {
            AbstractC42831uN.A04(null, c49176Nib.A05);
            c49176Nib.A00.destroy();
        }
        n3k.A05 = null;
        viewGroup.removeAllViews();
        C49306Nll c49306Nll = this.A02;
        ((C476427v) C273418w.A0D(c49306Nll.A01)).A02(c49306Nll);
        Context applicationContext = c118825ig.A00.getApplicationContext();
        if (!(applicationContext instanceof Application) || (application = (Application) applicationContext) == null) {
            return;
        }
        application.unregisterActivityLifecycleCallbacks(this.A01);
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        C24750yX.A0G(context, 0);
        return new FrameLayout(context);
    }
}
