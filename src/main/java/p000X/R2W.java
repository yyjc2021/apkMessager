package p000X;

import android.content.Context;
import com.facebook.cameracore.ardelivery.model.ModelPathsHolder;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.cameracore.mediapipeline.featureconfig.ProductFeatureConfig;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class R2W implements InterfaceC55627Rlp {
    public final Context A00;
    public final InterfaceC55856Rr9 A01;
    public final K4F A02;
    public final String A03;

    public R2W(Context context, InterfaceC55856Rr9 interfaceC55856Rr9, K4F k4f, String str) {
        AbstractC22363AkO.A1U(context, interfaceC55856Rr9, str, k4f);
        this.A00 = context;
        this.A01 = interfaceC55856Rr9;
        this.A03 = str;
        this.A02 = k4f;
    }

    @Override // p000X.InterfaceC55627Rlp
    public AHP AIJ(C52788PtO c52788PtO) {
        String[] strArr;
        String modelPath;
        C52635Pqh c52635Pqh = (C52635Pqh) AbstractC93744aC.A0g(c52788PtO.A06, 0);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(c52788PtO.A01.A00);
        C24750yX.A0C(immutableMapCopyOf);
        NjK njKAlC = this.A01.AlC();
        A2S a2s = new A2S();
        Context context = this.A00;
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
            String[] strArr2 = (String[]) mapA00.keySet().toArray(new String[0]);
            int length = strArr2.length;
            if (length == 0) {
                strArr = new String[length];
            } else {
                ArrayList arrayListA0u = AnonymousClass001.A0u(length);
                int i = 0;
                do {
                    arrayListA0u.add(mapA00.get(strArr2[i]));
                    i++;
                } while (i < length);
                strArr = (String[]) arrayListA0u.toArray(new String[0]);
            }
            ModelPathsHolder modelPathsHolder2 = (ModelPathsHolder) map.get(VersionedCapability.FaceExpressionFitting);
            if (modelPathsHolder2 != null) {
                a2s.A02(modelPathsHolder2);
                modelPath = modelPathsHolder2.getModelPath(C9ZA.A08);
            } else {
                modelPath = null;
            }
            a2s.A01((ModelPathsHolder) map.get(VersionedCapability.FaceWave));
            qYqA00.A00 = new C53496QKf(null, C0RG.A00, null, null, modelPath, strArr2, strArr, false);
        }
        boolean z = c52788PtO.A02.A00;
        qYqA00.A04 = new ProductFeatureConfig(0, false, z, z, false, true);
        AbstractC53982QkK.A01(qYqA00);
        AbstractC53982QkK.A00(C51692OyK.A01, qYqA00, new C51692OyK(new C58795Tcn(context, C0RG.A00, 0, true)));
        qYqA00.A00(C51698OyQ.A02, (AbstractC53982QkK) this.A02.A01.getValue());
        AbstractC53982QkK.A03(qYqA00, immutableMapCopyOf);
        AbstractC53982QkK.A02(qYqA00);
        C53710QYr c53710QYr = new C53710QYr(qYqA00);
        a2s.A0E = c52788PtO.A00();
        a2s.A05(c52635Pqh.A02);
        a2s.A06(c52635Pqh.A03);
        a2s.A0R = c52635Pqh.A04;
        a2s.A09 = this.A03;
        a2s.A0A = "nullableAttributionId";
        a2s.A0D = c52788PtO.A04;
        a2s.A0F = c52788PtO.A05;
        a2s.A04 = c53710QYr;
        C24750yX.A0F(njKAlC);
        a2s.A03 = new Ni9(njKAlC);
        return new AHP(new C209529xi(a2s), null);
    }
}
