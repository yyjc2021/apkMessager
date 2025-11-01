package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.model.ModelPathsHolder;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.cameracore.mediapipeline.featureconfig.ProductFeatureConfig;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class R2V implements InterfaceC55627Rlp {
    public final /* synthetic */ P2S A00;

    public R2V(P2S p2s) {
        this.A00 = p2s;
    }

    @Override // p000X.InterfaceC55627Rlp
    public final AHP AIJ(C52788PtO c52788PtO) {
        C52635Pqh c52635Pqh;
        P2S p2s = this.A00;
        C53599QQx c53599QQx = ((P2X) ((InterfaceC56132RwX) p2s.A0D(QV8.A00))).A01;
        if (c53599QQx == null) {
            C24750yX.A0O("audioProcessorController");
            throw C0RU.createAndThrow();
        }
        AudioGraphClientProvider audioGraphClientProvider = c53599QQx.A03.getAudioGraphClientProvider();
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(p2s.A01);
        C52679PrX c52679PrX = (C52679PrX) p2s.A02.getValue();
        C24750yX.A0F(c52788PtO);
        C9YP c9yp = C9YP.USER_INTERACTION;
        C24750yX.A0G(fbUserSessionA04, 0);
        List list = c52788PtO.A06;
        if (AbstractC50863Ofy.A0F(list) != 1 || (c52635Pqh = (C52635Pqh) list.get(0)) == null || !(!TextUtils.isEmpty(c52635Pqh.A01))) {
            return new AHP(null, null);
        }
        C52635Pqh c52635Pqh2 = (C52635Pqh) AbstractC93744aC.A0g(list, 0);
        A2S a2s = new A2S();
        Context context = c52679PrX.A00;
        QYq qYqA00 = C53710QYr.A00(context);
        C52436PnH c52436PnH = c52788PtO.A01;
        C24750yX.A0C(c52436PnH);
        C48303Myv c48303Myv = c52788PtO.A00;
        C24750yX.A0C(c48303Myv);
        String str = c52635Pqh2.A02;
        a2s.A05(str);
        a2s.A0R = c52635Pqh2.A04;
        a2s.A0d = ((C52635Pqh) c52788PtO.A06.get(0)).A00;
        a2s.A0e = ImmutableMap.copyOf(c52436PnH.A00);
        a2s.A09 = c52679PrX.A06;
        a2s.A0n = c52436PnH.A01;
        a2s.A03 = new Ni9(c52679PrX.A01);
        a2s.A0E = c52635Pqh2.A01;
        a2s.A0D = c52788PtO.A04;
        a2s.A0F = c52788PtO.A05;
        a2s.A05 = c9yp;
        a2s.A0j = C18O.A1W(c52788PtO.A03, C0RG.A01);
        VersionedCapability versionedCapability = VersionedCapability.Facetracker;
        Map map = c48303Myv.A00;
        a2s.A00((ModelPathsHolder) map.get(versionedCapability));
        a2s.A02((ModelPathsHolder) map.get(VersionedCapability.FaceExpressionFitting));
        ModelPathsHolder modelPathsHolder = (ModelPathsHolder) map.get(VersionedCapability.FaceExpressionFittingRTRRetargeting);
        if (modelPathsHolder != null) {
            a2s.A0X = modelPathsHolder.getModelPath(C9ZA.A0h);
        }
        a2s.A01((ModelPathsHolder) map.get(VersionedCapability.FaceWave));
        a2s.A04((ModelPathsHolder) map.get(VersionedCapability.Segmentation));
        a2s.A03((ModelPathsHolder) map.get(VersionedCapability.HairSegmentation));
        String str2 = c52635Pqh2.A03;
        if (str2 != null) {
            a2s.A06(str2);
        }
        G7O g7o = (G7O) AbstractC272018e.A05(98659);
        N2M n2m = (N2M) C1C7.A05(fbUserSessionA04, 131774);
        qYqA00.A00(C51702OyU.A05, new C51702OyU(new C51711Oyf(C273418w.A0B(c52679PrX.A02), C18O.A0K(g7o.A00(), str)), new C51710Oye(), new C51710Oye(), new R3Q(str, n2m.A01(), n2m.A02(), (AndroidAsyncExecutorFactory) C273418w.A0D(c52679PrX.A04)), new C51710Oye()));
        qYqA00.A04 = new ProductFeatureConfig(0, false, false, false, false, false);
        qYqA00.A00(C51695OyN.A01, new C51695OyN((R3M) C1C7.A02(null, fbUserSessionA04, 148557)));
        AbstractC53982QkK.A01(qYqA00);
        AbstractC53982QkK.A02(qYqA00);
        qYqA00.A00(AbstractC51709Oyc.A02, (AbstractC53982QkK) C273418w.A0D(c52679PrX.A03));
        if (audioGraphClientProvider != null) {
            qYqA00.A05 = new C207839te(context, audioGraphClientProvider, true);
        }
        qYqA00.A00(C51701OyT.A05, new C51701OyT(null, C0RG.A00, ((FbUserSessionImpl) fbUserSessionA04).A02, C1CL.A02(fbUserSessionA04).mAuthToken));
        a2s.A04 = new C53710QYr(qYqA00);
        return new AHP(new C209529xi(a2s), c52679PrX.A05);
    }
}
