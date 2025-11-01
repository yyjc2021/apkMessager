package com.facebook.smartcapture.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.camera.DialogTexts;
import com.facebook.smartcapture.camera.sizesetter.FixedSizes;
import com.facebook.smartcapture.docauth.CaptureState;
import com.facebook.smartcapture.docauth.DocAuthManager;
import com.facebook.smartcapture.docauth.DocumentType;
import com.facebook.smartcapture.flow.IdCaptureConfig;
import com.facebook.smartcapture.logging.CancelReason;
import com.facebook.smartcapture.logging.IdCaptureLogger;
import com.facebook.smartcapture.logging.IdCaptureStep;
import com.facebook.smartcapture.logging.InMemoryLogger;
import com.facebook.smartcapture.p109ui.DefaultIdCaptureUi;
import com.facebook.smartcapture.p109ui.PhotoRequirementsView;
import java.lang.ref.WeakReference;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import javax.crypto.NoSuchPaddingException;
import p000X.AbstractC08940Hq;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC63382tr;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0OL;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C37260Hm1;
import p000X.C37302Hmr;
import p000X.C39017Iep;
import p000X.C3EW;
import p000X.C51374Oru;
import p000X.C51408Osg;
import p000X.C51409Osh;
import p000X.C53397QFo;
import p000X.C53515QLi;
import p000X.C53689QWx;
import p000X.C53725QZo;
import p000X.C53992Qki;
import p000X.C54504R8m;
import p000X.C54505R8n;
import p000X.C54506R8o;
import p000X.C8RU;
import p000X.EnumC52163Pdr;
import p000X.EnumC52175Pef;
import p000X.InterfaceC44339Kv0;
import p000X.InterfaceC55807Rq1;
import p000X.InterfaceC55868RrM;
import p000X.InterfaceC55939Rsq;
import p000X.InterfaceC55967RtP;
import p000X.Js3;
import p000X.KVB;
import p000X.P4d;
import p000X.Pf7;
import p000X.QFn;
import p000X.R8C;
import p000X.RNR;
import p000X.RRI;
import p000X.RunnableC54925RTe;
import p000X.TDJ;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class IdCaptureActivity extends IdCaptureBaseActivity implements InterfaceC55807Rq1, InterfaceC55868RrM, InterfaceC44339Kv0 {
    public static final C53515QLi A07 = new C53515QLi();
    public Uri A00;
    public FrameLayout A01;
    public InterfaceC55967RtP A02;
    public R8C A03;
    public P4d A04;
    public boolean A05;
    public boolean A06;

    private final String A00(String str) {
        Map mapAsD = AsD();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(mapAsD);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (str.equals(entryA13.getValue())) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        return linkedHashMapA10.isEmpty() ? "" : AbstractC93744aC.A0k(getResources(), AnonymousClass001.A01(AbstractC12100Xa.A0N(linkedHashMapA10.keySet())));
    }

    @Override // p000X.InterfaceC44339Kv0
    public void Btb() {
        A2f().logFlowCancel(CancelReason.CAPTURE_STEP_BACK_BUTTON);
        super.onBackPressed();
    }

    @Override // p000X.InterfaceC55807Rq1
    public void C3o(Exception exc) {
        C24750yX.A0G(exc, 0);
        A2f().logError("Camera initialization error", exc);
    }

    @Override // p000X.InterfaceC55807Rq1
    public void C9I(C53689QWx c53689QWx) {
        InterfaceC55967RtP interfaceC55967RtP = this.A02;
        C53992Qki c53992QkiB77 = interfaceC55967RtP != null ? interfaceC55967RtP.B77() : null;
        InterfaceC55967RtP interfaceC55967RtP2 = this.A02;
        C53992Qki c53992QkiB5Z = interfaceC55967RtP2 != null ? interfaceC55967RtP2.B5Z() : null;
        if (c53992QkiB77 == null || c53992QkiB5Z == null) {
            return;
        }
        IdCaptureLogger idCaptureLoggerA2f = A2f();
        int i = c53992QkiB77.A02;
        int i2 = c53992QkiB77.A01;
        int i3 = c53992QkiB5Z.A02;
        int i4 = c53992QkiB5Z.A01;
        FrameLayout frameLayout = this.A01;
        C24750yX.A0F(frameLayout);
        int width = frameLayout.getWidth();
        FrameLayout frameLayout2 = this.A01;
        C24750yX.A0F(frameLayout2);
        idCaptureLoggerA2f.logCameraInitialize(i, i2, i3, i4, width, frameLayout2.getHeight());
    }

    @Override // p000X.InterfaceC55868RrM
    public void CyX(boolean z) {
        P4d p4d = this.A04;
        C24750yX.A0F(p4d);
        C39017Iep c39017Iep = (C39017Iep) p4d;
        ProgressBar progressBar = c39017Iep.A06;
        C24750yX.A0F(progressBar);
        progressBar.post(new RRI(c39017Iep, z));
    }

    @Override // p000X.InterfaceC55868RrM
    public void D4h(boolean z, boolean z2) {
        P4d p4d = this.A04;
        C24750yX.A0F(p4d);
        C39017Iep c39017Iep = (C39017Iep) p4d;
        FragmentActivity activity = c39017Iep.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new RunnableC54925RTe(c39017Iep, z, z2));
        }
    }

    @Override // p000X.InterfaceC55868RrM
    public void D4i(boolean z) {
        P4d p4d = this.A04;
        C24750yX.A0F(p4d);
        C39017Iep c39017Iep = (C39017Iep) p4d;
        ProgressBar progressBar = c39017Iep.A08;
        C24750yX.A0F(progressBar);
        progressBar.post(new KVB(c39017Iep, z));
    }

    @Override // com.facebook.smartcapture.view.IdCaptureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            if (intent != null) {
                this.A00 = intent.getData();
            }
            R8C r8c = this.A03;
            if (r8c == null) {
                AbstractC165607oQ.A1C();
                throw C0RU.createAndThrow();
            }
            r8c.A04();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getWindow().addFlags(128);
    }

    @Override // com.facebook.smartcapture.view.IdCaptureBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        Fragment fragmentA0X = BH4().A0X(R.id._name_removed__res_0x7f0b03f4);
        if (fragmentA0X instanceof C39017Iep) {
            C39017Iep c39017Iep = (C39017Iep) fragmentA0X;
            PhotoRequirementsView photoRequirementsView = c39017Iep.A0C;
            C24750yX.A0F(photoRequirementsView);
            if (photoRequirementsView.A02) {
                PhotoRequirementsView photoRequirementsView2 = c39017Iep.A0C;
                C24750yX.A0F(photoRequirementsView2);
                C37302Hmr c37302Hmr = photoRequirementsView2.A01;
                if (c37302Hmr != null) {
                    c37302Hmr.A00();
                    photoRequirementsView2.A01 = null;
                }
                photoRequirementsView2.A02 = false;
                return;
            }
        }
        A2f().logFlowCancel(CancelReason.SYSTEM_BACK_BUTTON);
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00d1  */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.Osh] */
    @Override // com.facebook.smartcapture.view.IdCaptureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        boolean z;
        Bundle bundleA0G;
        C51408Osg c51408Osg;
        int iA00 = C0DX.A00(2107200659);
        super.onCreate(bundle);
        setContentView(C01932._name_removed__res_0x7f1e00fd);
        FrameLayout frameLayout = (FrameLayout) findViewById(android.R.id.content).requireViewById(R.id._name_removed__res_0x7f0b03c3);
        this.A01 = frameLayout;
        if (frameLayout != null) {
            frameLayout.setOutlineProvider(new C37260Hm1(frameLayout, this, 1));
            frameLayout.setClipToOutline(true);
        }
        IdCaptureConfig idCaptureConfigA2e = A2e();
        InterfaceC55939Rsq interfaceC55939Rsq = super.A02;
        DocumentType documentType = super.A01;
        DocAuthManager docAuthManager = new DocAuthManager(this, A2e(), A2f());
        IdCaptureLogger idCaptureLoggerA2f = A2f();
        C24750yX.A0G(documentType, 5);
        R8C r8c = new R8C();
        r8c.A09 = idCaptureConfigA2e;
        r8c.A0H = AbstractC93734aB.A1C(this);
        r8c.A07 = documentType;
        r8c.A0I = AbstractC93734aB.A1C(this);
        r8c.A05 = docAuthManager;
        CaptureState captureState = CaptureState.INITIAL;
        r8c.A04 = captureState;
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        r8c.A0K = C8RU.A01;
        r8c.A0L = AbstractC42631u1.A00;
        r8c.A0E = new QFn(r8c);
        C53397QFo c53397QFo = new C53397QFo(r8c);
        r8c.A0F = c53397QFo;
        docAuthManager.setDelegate(r8c);
        r8c.A0A = idCaptureLoggerA2f;
        r8c.A0G = UUID.randomUUID().toString();
        r8c.A0B = new InMemoryLogger(idCaptureLoggerA2f);
        r8c.A0J = AnonymousClass001.A0w();
        r8c.A03 = EnumC52163Pdr.A03;
        r8c.A04 = captureState;
        boolean z2 = idCaptureConfigA2e.A0M;
        if (z2 || idCaptureConfigA2e.A0P || idCaptureConfigA2e.A01().level < Pf7.A03.level) {
            r8c.A0C = null;
        } else {
            r8c.A0C = new TDJ();
        }
        r8c.A0D = new C51374Oru(this, r8c);
        boolean z3 = true;
        if (!z2) {
            z = idCaptureConfigA2e.A0P;
        }
        C53725QZo c53725QZo = new C53725QZo();
        c53725QZo.A05 = idCaptureLoggerA2f;
        c53725QZo.A06 = AbstractC93734aB.A1C(this);
        c53725QZo.A09 = new EnumMap(EnumC52175Pef.class);
        c53725QZo.A08 = new EnumMap(EnumC52175Pef.class);
        c53725QZo.A07 = AbstractC93734aB.A1C(c53397QFo);
        EnumC52175Pef enumC52175Pef = EnumC52175Pef.A03;
        c53725QZo.A02 = new C54506R8o(enumC52175Pef, c53725QZo);
        EnumC52175Pef enumC52175Pef2 = EnumC52175Pef.A02;
        c53725QZo.A01 = new C54506R8o(enumC52175Pef2, c53725QZo);
        c53725QZo.A03 = new C54504R8m(c53725QZo);
        c53725QZo.A04 = new C54505R8n(c53725QZo);
        c53725QZo.A0A = z ? EnumSet.of(EnumC52175Pef.A04, enumC52175Pef2, EnumC52175Pef.A06, EnumC52175Pef.A07, EnumC52175Pef.A05) : EnumSet.of(enumC52175Pef, EnumC52175Pef.A04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r8c.A08 = c53725QZo;
        if (interfaceC55939Rsq != null) {
            interfaceC55939Rsq.BbH();
            interfaceC55939Rsq.BXv();
            String str = idCaptureConfigA2e.A0H;
            C24750yX.A0C(str);
            if (!interfaceC55939Rsq.BaL(str)) {
                if (!z2 && !idCaptureConfigA2e.A0P) {
                    z3 = false;
                }
            }
        }
        r8c.A0N = z3;
        if (z3) {
            c53725QZo.A00 = idCaptureConfigA2e.A07;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = r8c;
        AbstractC22355AkG.A0B(this).post(new RNR(this));
        if (super.A06 == IdCaptureStep.INITIAL) {
            A2f().logFlowStart();
        }
        if (this.A08 == null) {
            A2f().logError("IdCaptureUi is null", null);
        } else {
            try {
                if (A2e().A0Q) {
                    DialogTexts dialogTexts = new DialogTexts(A00("__external__permissions_title"), A00("__external__id_permissions_explanation"), AbstractC93744aC.A0k(getResources(), android.R.string.ok), AbstractC93744aC.A0k(getResources(), android.R.string.cancel), A00("__external__permissions_title"), A00("__external__id_permissions_in_settings_explanation"), A00("__external__id_permissions_in_settings_ok_button"), AbstractC93744aC.A0k(getResources(), android.R.string.cancel));
                    ?? c51409Osh = new C51409Osh();
                    FixedSizes fixedSizes = A2e().A04;
                    bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("fixed_photo_size", fixedSizes);
                    bundleA0G.putParcelable("texts", dialogTexts);
                    c51408Osg = c51409Osh;
                } else {
                    C51408Osg c51408Osg2 = new C51408Osg();
                    FixedSizes fixedSizes2 = A2e().A04;
                    bundleA0G = C18N.A0G();
                    bundleA0G.putInt("initial_camera_facing", 0);
                    bundleA0G.putParcelable("fixed_photo_size", fixedSizes2);
                    c51408Osg = c51408Osg2;
                }
                c51408Osg.setArguments(bundleA0G);
                R8C r8c2 = this.A03;
                if (r8c2 == null) {
                    AbstractC165607oQ.A1C();
                    throw C0RU.createAndThrow();
                }
                c51408Osg.Cwy(r8c2.A05);
                c51408Osg.D24(this);
                DefaultIdCaptureUi defaultIdCaptureUi = this.A08;
                C24750yX.A0F(defaultIdCaptureUi);
                P4d p4d = (P4d) defaultIdCaptureUi.A00().newInstance();
                C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                c0a7A0F.A0P(c51408Osg, R.id._name_removed__res_0x7f0b03c3);
                c0a7A0F.A0P(p4d, R.id._name_removed__res_0x7f0b03f4);
                c0a7A0F.A06();
                this.A02 = c51408Osg;
                this.A04 = p4d;
            } catch (IllegalAccessException | InstantiationException e) {
                IdCaptureLogger idCaptureLoggerA2f2 = A2f();
                String message = e.getMessage();
                C24750yX.A0F(message);
                idCaptureLoggerA2f2.logError(message, e);
            }
        }
        this.A06 = A2e().A0R;
        this.A05 = A2e().A0L;
        Resources resources = super.A00;
        C24750yX.A0F(this.A04);
        List listA1H = AbstractC16250gj.A1H(Integer.valueOf(R.string._name_removed__res_0x7f140090), Integer.valueOf(R.string._name_removed__res_0x7f14007a), Integer.valueOf(R.string._name_removed__res_0x7f1400f5));
        if (resources != null) {
            try {
                if (C3EW.A00(resources)) {
                    Configuration configuration = new Configuration(AbstractC165617oR.A0A(this));
                    configuration.setLocale(Locale.ENGLISH);
                    Resources resourcesA0F = C18N.A0F(createConfigurationContext(configuration));
                    Iterator it = listA1H.iterator();
                    while (it.hasNext()) {
                        int iA08 = C18P.A08(it);
                        String strA0k = AbstractC93744aC.A0k(resources, iA08);
                        String strA0k2 = AbstractC93744aC.A0k(resourcesA0F, iA08);
                        if (strA0k.equals(strA0k2)) {
                            String language = resources.getConfiguration().locale.getLanguage();
                            C24750yX.A0C(language);
                            HashMap mapA0w = AnonymousClass001.A0w();
                            mapA0w.put("str", strA0k2);
                            mapA0w.put("lang", language);
                            A2f().logEvent("locale_mismatch", mapA0w);
                        }
                    }
                }
            } catch (Throwable th) {
                Log.e("SCPUtil", th.toString());
            }
        }
        Js3.A01(this, getColor(android.R.color.black), getColor(android.R.color.black));
        if (Js3.A03(this)) {
            getWindow().setStatusBarColor(getColor(android.R.color.transparent));
            getWindow().setNavigationBarColor(getColor(android.R.color.transparent));
            AbstractC22355AkG.A0B(this).setSystemUiVisibility(9472);
        }
        C0DX.A07(-1074289496, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-507326034);
        super.onPause();
        R8C r8c = this.A03;
        if (r8c == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        r8c.A05.cleanupJNI();
        TDJ tdj = r8c.A0C;
        if (tdj != null) {
            SensorManager sensorManager = tdj.A00;
            if (sensorManager != null) {
                C0OL.A00(tdj.A03, sensorManager);
            }
            WeakReference weakReference = tdj.A01;
            if (weakReference != null) {
                weakReference.clear();
            }
            tdj.A00 = null;
            tdj.A01 = null;
        }
        r8c.A0D.disable();
        r8c.A0A.logCaptureSessionEnd(r8c.A0B.toString());
        C0DX.A07(-1931083044, iA00);
    }

    @Override // com.facebook.smartcapture.view.IdCaptureBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Map mapUnmodifiableMap;
        int iA00 = C0DX.A00(1082468860);
        super.onResume();
        R8C r8c = this.A03;
        if (r8c == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        InMemoryLogger inMemoryLogger = r8c.A0B;
        inMemoryLogger.clear();
        inMemoryLogger.addEntry(CaptureState.INITIAL.getText()).submit();
        C53725QZo c53725QZo = r8c.A08;
        if (c53725QZo.A03() || !r8c.A0N) {
            DocAuthManager docAuthManager = r8c.A05;
            boolean z = r8c.A0N;
            synchronized (c53725QZo) {
                mapUnmodifiableMap = Collections.unmodifiableMap(c53725QZo.A08);
                C24750yX.A0C(mapUnmodifiableMap);
            }
            docAuthManager.initJNI(false, z, mapUnmodifiableMap);
        }
        r8c.A05();
        r8c.A0D.enable();
        Context context = (Context) r8c.A0H.get();
        TDJ tdj = r8c.A0C;
        if (tdj != null && context != null) {
            QFn qFn = r8c.A0E;
            C24750yX.A0G(qFn, 1);
            Object systemService = context.getSystemService("sensor");
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            SensorManager sensorManager = (SensorManager) systemService;
            tdj.A00 = sensorManager;
            C24750yX.A0F(sensorManager);
            SensorEventListener sensorEventListener = tdj.A03;
            SensorManager sensorManager2 = tdj.A00;
            C24750yX.A0F(sensorManager2);
            C0OL.A01(sensorManager2.getDefaultSensor(1), sensorEventListener, sensorManager, 2);
            tdj.A01 = AbstractC93734aB.A1C(qFn);
            tdj.A02 = true;
        }
        C0DX.A07(946695725, iA00);
    }
}
