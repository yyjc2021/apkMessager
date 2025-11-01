package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost;
import com.facebook.cameracore.mediapipeline.dataproviders.framebrightness.interfaces.FrameBrightnessDataProviderConfig;
import com.facebook.cameracore.mediapipeline.standalonetracking.ARTrackingController;
import com.facebook.cameracore.mediapipeline.standalonetracking.ManifestBuilder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.QIw */
/* loaded from: classes10.dex */
public final class C53472QIw {
    public final C52587Ppu A00;
    public final C0K4 A01 = AnonymousClass016.A00(C0RG.A0C, C55288Ren.A00);
    public final FbUserSession A02;

    /* JADX WARN: Multi-variable type inference failed */
    public C53472QIw(Context context, Map map) {
        C273418w c273418wA01 = C273318u.A01(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(c273418wA01);
        this.A02 = fbUserSessionA04;
        String[] strArr = new String[map.size()];
        String[] strArr2 = new String[map.size()];
        Iterator itA12 = AnonymousClass001.A12(map);
        int i = 0;
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            Object value = entryA13.getValue();
            strArr[i] = key;
            strArr2[i] = value;
            i++;
        }
        QYq qYqA00 = C53710QYr.A00(context);
        qYqA00.A00 = new C53496QKf(R33.A00, C0RG.A00, null, null, null, strArr, strArr2, true);
        new C53710QYr(qYqA00);
        this.A01.getValue();
        C24750yX.A0G(fbUserSessionA04, 0);
        C271918d c271918dA00 = C271918d.A00(68403);
        C8Ea c8Ea = (C8Ea) C273418w.A0D(((C8EV) c271918dA00.get()).A03);
        c271918dA00.get();
        C174888Ek c174888Ek = new C174888Ek(C8EV.A00(), C8EV.A01((C8EV) c271918dA00.get(), 0, true, false), new FrameBrightnessDataProviderConfig(0, 0, 0, 7, null), null, c8Ea, C273418w.A06(((C8EV) c271918dA00.get()).A02), "smart_capture", null);
        C52587Ppu c52587Ppu = new C52587Ppu();
        c52587Ppu.A02 = c174888Ek;
        c52587Ppu.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C53710QYr c53710QYr = new C53710QYr(qYqA00);
        ManifestBuilder manifestBuilder = new ManifestBuilder();
        manifestBuilder.withFaceTracking3D(1);
        EffectServiceHost effectServiceHostA00 = c52587Ppu.A01;
        if (effectServiceHostA00 == null) {
            effectServiceHostA00 = c52587Ppu.A02.A00(c52587Ppu.A00);
            c52587Ppu.A01 = effectServiceHostA00;
        }
        List listCreateServiceConfigurations = effectServiceHostA00.createServiceConfigurations(c53710QYr);
        ARTrackingController aRTrackingController = new ARTrackingController();
        aRTrackingController.mEffectServiceHost = effectServiceHostA00;
        QU5.A00();
        aRTrackingController.mHybridData = ARTrackingController.initHybrid(effectServiceHostA00, manifestBuilder, listCreateServiceConfigurations, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c52587Ppu.A03 = aRTrackingController;
        this.A00 = c52587Ppu;
    }
}
