package p000X;

import android.content.Context;
import com.facebook.cameracore.mediapipeline.featureconfig.ProductFeatureConfig;
import com.facebook.cameracore.mediapipeline.services.networking.interfaces.NetworkPolicyConfiguration;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.QYr */
/* loaded from: classes10.dex */
public final class C53710QYr {
    public Map A00;
    public final C53496QKf A01;
    public final C52331Pkm A02;
    public final C47681MmR A03;
    public final AbstractC53490QJx A04;
    public final ProductFeatureConfig A05;
    public final C207839te A06;
    public final NetworkPolicyConfiguration A07;
    public final HashMap A08;

    public C53710QYr(QYq qYq) {
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A08 = mapA0w;
        mapA0w.putAll(qYq.A08);
        this.A01 = qYq.A00;
        this.A00 = qYq.A07;
        this.A04 = qYq.A03;
        this.A02 = qYq.A01;
        this.A05 = qYq.A04;
        this.A03 = qYq.A02;
        this.A06 = qYq.A05;
        this.A07 = qYq.A06;
    }

    public static QYq A00(Context context) {
        QYq qYq = new QYq();
        qYq.A05 = new C207839te(context, null, false);
        return qYq;
    }

    public AbstractC53982QkK A01(C48619NCr c48619NCr) {
        AbstractC53982QkK abstractC53982QkK = (AbstractC53982QkK) this.A08.get(c48619NCr);
        if (abstractC53982QkK != null) {
            return abstractC53982QkK;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC44809L6o.A00(239));
        sbA0k.append(c48619NCr);
        throw AnonymousClass001.A0M(" Please use hasConfiguration() to check if the configuration is available.", sbA0k);
    }
}
