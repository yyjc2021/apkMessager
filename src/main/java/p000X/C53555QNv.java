package p000X;

import android.util.SparseArray;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterChain;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterGroup;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.QNv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53555QNv {
    public final SparseArray A00 = AbstractC36435HSq.A0f();
    public final FilterChain A01 = new FilterChain();
    public final ValueMapFilterModel A02 = AbstractC41810Jo3.A02(false);
    public final FilterGroup A03;

    public C53555QNv() {
        FilterGroup filterGroup = new FilterGroup();
        filterGroup.A00.put(0, AbstractC41810Jo3.A02(false));
        this.A03 = filterGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00() {
        FilterChain filterChainA01;
        FilterChain filterChain = this.A01;
        SparseArray sparseArray = filterChain.A04;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            if (this.A00.get(iKeyAt) == null) {
                filterChain.A00(null, iKeyAt);
            }
        }
        SparseArray sparseArray2 = this.A00;
        if (sparseArray2.size() == 0) {
            filterChain.A00(this.A02, 0);
        } else {
            int size2 = sparseArray2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iKeyAt2 = sparseArray2.keyAt(i2);
                R70 r70 = (R70) sparseArray2.valueAt(i2);
                if (r70 != null) {
                    C53773Qam c53773Qam = r70.A05;
                    c53773Qam.A04("group_passthrough_filter");
                    SparseArray sparseArray3 = r70.A02;
                    int size3 = sparseArray3.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        int iKeyAt3 = sparseArray3.keyAt(i3);
                        R71 r71 = (R71) sparseArray3.valueAt(i3);
                        if (r71 != null) {
                            QR3 qr3 = r70.A06.A05;
                            r71.A01(qr3.A03, qr3.A02, qr3.A00, qr3.A01, 3, qr3.A04, qr3.A05);
                            c53773Qam.A03(r71.A00(), C0RG.A0C, Integer.valueOf(iKeyAt3), AbstractC10760Rg.A0V("element_", iKeyAt3));
                        }
                    }
                    filterChainA01 = c53773Qam.A01(null, null, r70.A06, r70.A00, true, r70.A01);
                    FilterGroup filterGroup = r70.A04;
                    if (filterGroup != 0) {
                        filterGroup.A00.put(0, filterChainA01);
                        filterChainA01 = filterGroup;
                    }
                    filterChainA01.setEnabled(r70.A01);
                    filterChainA01.setOverlay(false);
                } else {
                    filterChainA01 = null;
                }
                filterChain.A00(filterChainA01, iKeyAt2);
            }
        }
        filterChain.A00(null, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
    }
}
