package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.text.TextUtils;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NC6 {
    public static final Feature A00;
    public static final Feature A01;
    public static final Feature A02;
    public static final Feature A03;
    public static final Feature A04;
    public static final Feature A05;
    public static final Feature A06;
    public static final Feature A07;
    public static final Feature A08;
    public static final Feature A09;
    public static final C50206OGo A0A;
    public static final C50206OGo A0B;

    static {
        Feature featureA0X = AbstractC44810L6p.A0X("vision.barcode", 1L);
        A00 = featureA0X;
        Feature featureA0X2 = AbstractC44810L6p.A0X("vision.custom.ica", 1L);
        A01 = featureA0X2;
        Feature featureA0X3 = AbstractC44810L6p.A0X("vision.face", 1L);
        A02 = featureA0X3;
        Feature featureA0X4 = AbstractC44810L6p.A0X("vision.ica", 1L);
        A03 = featureA0X4;
        Feature featureA0X5 = AbstractC44810L6p.A0X("vision.ocr", 1L);
        A07 = featureA0X5;
        Feature featureA0X6 = AbstractC44810L6p.A0X("mlkit.langid", 1L);
        A04 = featureA0X6;
        Feature featureA0X7 = AbstractC44810L6p.A0X("mlkit.nlclassifier", 1L);
        A06 = featureA0X7;
        Feature featureA0X8 = AbstractC44810L6p.A0X("tflite_dynamite", 1L);
        A09 = featureA0X8;
        Feature featureA0X9 = AbstractC44810L6p.A0X("mlkit.barcode.ui", 1L);
        A05 = featureA0X9;
        Feature featureA0X10 = AbstractC44810L6p.A0X("mlkit.smartreply", 1L);
        A08 = featureA0X10;
        NG0 ng0 = new NG0();
        ng0.A02("barcode", featureA0X);
        ng0.A02("custom_ica", featureA0X2);
        ng0.A02("face", featureA0X3);
        ng0.A02("ica", featureA0X4);
        ng0.A02("ocr", featureA0X5);
        ng0.A02("langid", featureA0X6);
        ng0.A02("nlclassifier", featureA0X7);
        ng0.A02("tflite_dynamite", featureA0X8);
        ng0.A02("barcode_ui", featureA0X9);
        ng0.A02("smart_reply", featureA0X10);
        A0A = ng0.A01();
        NG0 ng02 = new NG0();
        ng02.A02("com.google.android.gms.vision.barcode", featureA0X);
        ng02.A02("com.google.android.gms.vision.custom.ica", featureA0X2);
        ng02.A02("com.google.android.gms.vision.face", featureA0X3);
        ng02.A02("com.google.android.gms.vision.ica", featureA0X4);
        ng02.A02("com.google.android.gms.vision.ocr", featureA0X5);
        ng02.A02("com.google.android.gms.mlkit.langid", featureA0X6);
        ng02.A02("com.google.android.gms.mlkit.nlclassifier", featureA0X7);
        ng02.A02("com.google.android.gms.tflite_dynamite", featureA0X8);
        ng02.A02("com.google.android.gms.mlkit_smartreply", featureA0X10);
        A0B = ng02.A01();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static void A00(Context context) {
        AnonymousClass416 anonymousClass416A00;
        MCo mCo = AbstractC46513MCj.A00;
        Object[] objArr = {"ocr"};
        if (objArr[0] == null) {
            throw AnonymousClass001.A0R(AbstractC10760Rg.A0V("at index ", 0));
        }
        C46512MCi c46512MCi = new C46512MCi(objArr, 1);
        if (GooglePlayServicesUtil.A00(context) < 221500000) {
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.setClassName(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
            intentA03.setAction("com.google.android.gms.vision.DEPENDENCY");
            intentA03.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, c46512MCi));
            intentA03.putExtra("requester_app_package", ((PackageItemInfo) context.getApplicationInfo()).packageName);
            context.sendBroadcast(intentA03);
            return;
        }
        C50206OGo c50206OGo = A0A;
        Feature[] featureArr = new Feature[c46512MCi.size()];
        for (int i = 0; i < c46512MCi.size(); i++) {
            Object obj = c50206OGo.get(c46512MCi.get(i));
            C1ZW.A02(obj);
            featureArr[i] = obj;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        O2I o2i = new O2I();
        o2i.A00 = featureArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0t.add(o2i);
        C1ZW.A08(!arrayListA0t.isEmpty(), "APIs must not be empty.");
        M87 m87 = new M87(context, InterfaceC33531cC.A00, M87.A00, C33561cF.A02);
        TreeSet treeSet = new TreeSet(ApiFeatureRequest.A04);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((O2I) ((OSI) it.next())).A00);
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(treeSet);
        ApiFeatureRequest apiFeatureRequest = new ApiFeatureRequest();
        apiFeatureRequest.A02 = arrayListA0v;
        apiFeatureRequest.A03 = true;
        apiFeatureRequest.A00 = null;
        apiFeatureRequest.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (arrayListA0v.isEmpty()) {
            ModuleInstallResponse moduleInstallResponse = new ModuleInstallResponse();
            moduleInstallResponse.A00 = 0;
            moduleInstallResponse.A01 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass416A00 = new AnonymousClass416();
            anonymousClass416A00.A0D(moduleInstallResponse);
        } else {
            LGG lggA00 = LGF.A00();
            lggA00.A03 = new Feature[]{AbstractC47598Ml2.A00};
            lggA00.A02 = true;
            lggA00.A00 = 27304;
            O2W o2w = new O2W();
            o2w.A01 = m87;
            o2w.A00 = apiFeatureRequest;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lggA00.A01 = o2w;
            anonymousClass416A00 = AbstractC63332tk.A00(m87, lggA00.A01(), 0);
        }
        anonymousClass416A00.A0A(C49903O3g.A00);
    }
}
