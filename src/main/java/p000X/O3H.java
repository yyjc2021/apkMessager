package p000X;

import com.google.android.gms.internal.mlkit_vision_text_common.zznv;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final /* synthetic */ class O3H implements OVR {
    @Override // p000X.OVR
    public final Object DNY(Object obj) {
        zznv zznvVar = (zznv) obj;
        String str = zznvVar.A01;
        MEI mei = new MEI(zznvVar.A00, str, zznvVar.A02, zznvVar.A03);
        List list = zznvVar.A04;
        O3G o3g = new O3G();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mei.A00 = AbstractC47430Mi0.A00(o3g, list);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mei;
    }
}
