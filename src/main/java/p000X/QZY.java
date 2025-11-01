package p000X;

import com.facebook.inspiration.contextualmetadata.model.InspirationContextualFeatureData;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QZY {
    public EnumC52210Pfz A00;
    public EnumC52170Pea A01;
    public InspirationContextualFeatureData A02;
    public Set A03 = AnonymousClass001.A0x();

    public static void A00(QZY qzy, String str) {
        if (qzy.A03.contains(str)) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(qzy.A03);
        qzy.A03 = hashSetA0y;
        hashSetA0y.add(str);
    }

    public void A01(EnumC52210Pfz enumC52210Pfz) {
        this.A00 = enumC52210Pfz;
        C2N6.A07(enumC52210Pfz, "featureName");
        A00(this, "featureName");
    }

    public /* bridge */ /* synthetic */ void A02(InspirationContextualFeatureData inspirationContextualFeatureData) {
        this.A02 = inspirationContextualFeatureData;
        A00(this, "featureData");
    }
}
