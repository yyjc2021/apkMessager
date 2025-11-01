package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.model.ModelPathsHolder;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.cameracore.mediapipeline.featureconfig.ProductFeatureConfig;
import com.facebook.cameracore.mediapipeline.services.avatars.AvatarsNativeInputDelegate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QOQ {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C52944Pw6 A02;
    public final /* synthetic */ C51698OyQ A03;
    public final /* synthetic */ R3I A04;
    public final /* synthetic */ AbstractC201739hl A05;
    public final /* synthetic */ String A06;

    public QOQ(Context context, FbUserSession fbUserSession, C52944Pw6 c52944Pw6, C51698OyQ c51698OyQ, R3I r3i, AbstractC201739hl abstractC201739hl, String str) {
        this.A02 = c52944Pw6;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A05 = abstractC201739hl;
        this.A04 = r3i;
        this.A03 = c51698OyQ;
        this.A06 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AHP A00(C52788PtO c52788PtO) {
        String modelPath;
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        AbstractC201739hl abstractC201739hl = this.A05;
        R3I r3i = this.A04;
        C51698OyQ c51698OyQ = this.A03;
        String str = this.A06;
        C52635Pqh c52635Pqh = (C52635Pqh) AbstractC93744aC.A0g(c52788PtO.A06, 0);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(c52788PtO.A01.A00);
        C24750yX.A0C(immutableMapCopyOf);
        String str2 = C1CL.A02(fbUserSession).mAuthToken;
        String str3 = ((FbUserSessionImpl) fbUserSession).A02;
        NjK njKAlC = ((NiS) C1C7.A02(null, fbUserSession, 131779)).AlC();
        C24750yX.A0C(njKAlC);
        A2S a2s = new A2S();
        QYq qYqA00 = C53710QYr.A00(context);
        C48303Myv c48303Myv = c52788PtO.A00;
        C24750yX.A0C(c48303Myv);
        a2s.A0j = C18O.A1W(c52788PtO.A03, C0RG.A01);
        VersionedCapability versionedCapability = VersionedCapability.Facetracker;
        Map map = c48303Myv.A00;
        ModelPathsHolder modelPathsHolder = (ModelPathsHolder) map.get(versionedCapability);
        if (modelPathsHolder != null) {
            a2s.A00(modelPathsHolder);
            HashMap mapA00 = AbstractC201829hx.A00(modelPathsHolder);
            String[] strArr = (String[]) mapA00.keySet().toArray(new String[0]);
            int length = strArr.length;
            String[] strArr2 = new String[length];
            int i = 0;
            if (length != 0) {
                do {
                    strArr2[i] = mapA00.get(strArr[i]);
                    i++;
                } while (i < length);
            }
            ModelPathsHolder modelPathsHolder2 = (ModelPathsHolder) map.get(VersionedCapability.FaceExpressionFitting);
            if (modelPathsHolder2 != null) {
                a2s.A02(modelPathsHolder2);
                modelPath = modelPathsHolder2.getModelPath(C9ZA.A08);
            } else {
                modelPath = null;
            }
            a2s.A01((ModelPathsHolder) map.get(VersionedCapability.FaceWave));
            qYqA00.A00 = new C53496QKf(null, C0RG.A00, null, null, modelPath, strArr, strArr2, false);
        }
        qYqA00.A04 = new ProductFeatureConfig(0, true, false, false, false, true);
        AbstractC53982QkK.A01(qYqA00);
        C48619NCr c48619NCr = C51692OyK.A01;
        Integer num = C0RG.A00;
        AbstractC53982QkK.A00(c48619NCr, qYqA00, new C51692OyK(new C58795Tcn(context, num, 0, true)));
        qYqA00.A00(C51698OyQ.A02, c51698OyQ);
        AbstractC53982QkK.A03(qYqA00, immutableMapCopyOf);
        C48619NCr c48619NCr2 = C51701OyT.A05;
        AvatarsNativeInputDelegate avatarsNativeInputDelegate = r3i.A00;
        C51701OyT c51701OyT = new C51701OyT();
        c51701OyT.A04 = str3;
        c51701OyT.A03 = str2;
        c51701OyT.A02 = num;
        c51701OyT.A00 = r3i;
        c51701OyT.A01 = avatarsNativeInputDelegate;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qYqA00.A00(c48619NCr2, c51701OyT);
        AbstractC53982QkK.A02(qYqA00);
        C53710QYr c53710QYr = new C53710QYr(qYqA00);
        a2s.A0E = c52788PtO.A00();
        a2s.A05(c52635Pqh.A02);
        a2s.A06(c52635Pqh.A03);
        ImmutableList immutableList = ((C52635Pqh) c52788PtO.A06.get(0)).A00;
        a2s.A0d = immutableList != null ? AnonymousClass001.A0v(immutableList) : null;
        a2s.A0R = c52635Pqh.A04;
        a2s.A09 = str;
        a2s.A0A = "nullableAttributionId";
        a2s.A0D = c52788PtO.A04;
        a2s.A0F = c52788PtO.A05;
        a2s.A04 = c53710QYr;
        a2s.A03 = new Ni9(njKAlC);
        return new AHP(new C209529xi(a2s), abstractC201739hl);
    }
}
