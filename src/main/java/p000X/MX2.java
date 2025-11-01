package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.runtimepermissions.devicepermissionkit.katana.location.DPKDetectFromBackgroundActivity;

/* loaded from: classes9.dex */
public final class MX2 {
    public C1Ae A00;
    public C273418w A01;

    public void A00(Activity activity, InterfaceC50480OUr interfaceC50480OUr, Integer num) {
        C24750yX.A0G(num, 1);
        ND5 nd5 = (ND5) C28231Dh.A01(activity, 131450);
        L77 l77 = (L77) C273418w.A0D(this.A01);
        C24750yX.A0G(l77, 0);
        C48059Mst c48059Mst = new C48059Mst(l77, nd5, num);
        DPKDetectFromBackgroundActivity.A01 = interfaceC50480OUr;
        DPKDetectFromBackgroundActivity.A00 = c48059Mst;
        Context context = nd5.A00;
        AbstractC10200Or.A09(context, C18N.A0E(context, DPKDetectFromBackgroundActivity.class));
    }
}
