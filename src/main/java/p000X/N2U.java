package p000X;

import android.content.Context;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.inject.FbInjector;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N2U {
    public boolean A03;
    public final C0M4 A04;
    public final C273418w A06 = C273518x.A00(131990);
    public final C273418w A05 = AbstractC93754aD.A0Q(132832);
    public final Map A07 = AnonymousClass001.A0w();
    public String A01 = "";
    public C48122Mu7 A00 = C48122Mu7.A04;
    public String A02 = "";

    public N2U() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0F(contextA00);
        this.A04 = C27791Ba.A00(contextA00, 115562);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(C45564Lg0 c45564Lg0) {
        C48122Mu7 c48122Mu7;
        if (c45564Lg0 != null) {
            TreeJNI treeJNIA0L = c45564Lg0.A0L(-966253391, C45563Lfz.class, 2059124808);
            TreeJNI treeJNIA0L2 = c45564Lg0.A0L(-1699597560, C45562Lfy.class, 1091828663);
            if (treeJNIA0L == null || treeJNIA0L2 == null) {
                c48122Mu7 = C48122Mu7.A04;
            } else {
                double doubleValue = treeJNIA0L.getDoubleValue(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                double doubleValue2 = treeJNIA0L.getDoubleValue(121);
                double doubleValue3 = treeJNIA0L2.getDoubleValue(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                float f = (float) doubleValue2;
                float doubleValue4 = (float) treeJNIA0L2.getDoubleValue(121);
                c48122Mu7 = new C48122Mu7();
                c48122Mu7.A02 = (float) doubleValue;
                c48122Mu7.A03 = f;
                c48122Mu7.A00 = (float) doubleValue3;
                c48122Mu7.A01 = doubleValue4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        this.A00 = c48122Mu7;
    }

    public final void A01(boolean z) {
        this.A03 = z;
        boolean z2 = !z;
        ((C42028Ju8) this.A04.get()).A08 = z2;
        ((C6XW) C273418w.A0D(this.A05)).A01(z2);
    }
}
