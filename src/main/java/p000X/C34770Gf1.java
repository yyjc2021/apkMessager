package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.Gf1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34770Gf1 implements HMM {
    public final /* synthetic */ EXr A00;

    public C34770Gf1(EXr eXr) {
        this.A00 = eXr;
    }

    @Override // p000X.HMM
    public Intent ACc(Context context, Bundle bundle) {
        Integer num;
        C24750yX.A0G(bundle, 1);
        String string = bundle.getString("action");
        if (string == null) {
            num = C0RG.A01;
        } else {
            try {
                String strA0t = AbstractC93754aD.A0t(string);
                if (strA0t.equals("INSTALL_APP")) {
                    num = C0RG.A00;
                } else {
                    if (!strA0t.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                        throw AnonymousClass001.A0L(strA0t);
                    }
                    num = C0RG.A01;
                }
            } catch (IllegalArgumentException unused) {
                num = C0RG.A01;
            }
        }
        String string2 = bundle.getString("data");
        if (num.intValue() != 0) {
            return AbstractC76803hP.A03();
        }
        C111455Kn c111455Kn = (C111455Kn) C273418w.A0D(this.A00.A00);
        if (string2 != null) {
            return C111455Kn.A01(c111455Kn, string2, null, null, null, false);
        }
        throw C18N.A0j();
    }
}
