package p000X;

import com.facebook.cameracore.mediapipeline.featureconfig.ProductFeatureConfig;
import com.facebook.cameracore.mediapipeline.services.networking.interfaces.NetworkPolicyConfiguration;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QYq {
    public C53496QKf A00;
    public C52331Pkm A01;
    public C47681MmR A02;
    public AbstractC53490QJx A03;
    public ProductFeatureConfig A04;
    public C207839te A05;
    public NetworkPolicyConfiguration A06;
    public Map A07;
    public final HashMap A08;

    public QYq(C53710QYr c53710QYr) {
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A08 = mapA0w;
        this.A07 = AnonymousClass001.A0w();
        mapA0w.putAll(c53710QYr.A08);
        this.A00 = c53710QYr.A01;
        this.A07 = c53710QYr.A00;
        this.A03 = c53710QYr.A04;
        this.A01 = c53710QYr.A02;
        this.A04 = c53710QYr.A05;
        this.A02 = c53710QYr.A03;
        this.A05 = c53710QYr.A06;
        this.A06 = c53710QYr.A07;
    }

    public void A00(C48619NCr c48619NCr, AbstractC53982QkK abstractC53982QkK) {
        HashMap map = this.A08;
        if (abstractC53982QkK == null) {
            map.remove(c48619NCr);
        } else {
            map.put(c48619NCr, abstractC53982QkK);
        }
    }

    public QYq() {
        this.A08 = AnonymousClass001.A0w();
        this.A07 = AnonymousClass001.A0w();
    }
}
