package p000X;

import com.android.billingclient.api.SkuDetails;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ndi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48938Ndi implements InterfaceC50437OSq {
    public final /* synthetic */ C47947Mqy A00;

    public C48938Ndi(C47947Mqy c47947Mqy) {
        this.A00 = c47947Mqy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC50437OSq
    public final void CUr(NEj nEj, List list) {
        C24750yX.A0G(nEj, 0);
        Nv2 nv2 = new Nv2(nEj);
        C47947Mqy c47947Mqy = this.A00;
        Function2 function2 = c47947Mqy.A01;
        if (list == null) {
            list = C17700kr.A00;
        }
        List list2 = c47947Mqy.A00;
        C24750yX.A0G(list, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (SkuDetails skuDetails : list) {
            BTO bto = null;
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (C24750yX.areEqual(((BTO) next).A02, skuDetails.A01.optString("productId"))) {
                        bto = next;
                        break;
                    }
                }
                bto = bto;
            }
            C24750yX.A0G(skuDetails, 0);
            LxK lxK = new LxK();
            lxK.A00 = skuDetails;
            lxK.A01 = bto;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(lxK);
        }
        function2.invoke(nv2, arrayListA1R);
    }
}
