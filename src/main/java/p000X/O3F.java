package p000X;

import com.google.android.gms.internal.mlkit_vision_text_common.zznr;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final /* synthetic */ class O3F implements OVR {
    @Override // p000X.OVR
    public final Object DNY(Object obj) {
        zznr zznrVar = (zznr) obj;
        String str = zznrVar.A01;
        MEJ mej = new MEJ(zznrVar.A00, str, zznrVar.A02, zznrVar.A03);
        List list = zznrVar.A04;
        O3H o3h = new O3H();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mej.A00 = AbstractC47430Mi0.A00(o3h, list);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mej;
    }
}
