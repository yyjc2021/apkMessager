package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.NGv */
/* loaded from: classes9.dex */
public abstract class AbstractC48678NGv {
    public static void A00(Bundle bundle, AbstractC48678NGv abstractC48678NGv) {
        abstractC48678NGv.A05(new C47959MrA(bundle, C0RG.A00));
    }

    public static void A01(AbstractC48678NGv abstractC48678NGv) {
        abstractC48678NGv.A05(new C47959MrA(null, C0RG.A00));
    }

    public void A02(Intent intent) {
        throw AnonymousClass001.A0q("Not needed in simple callback!");
    }

    public void A03(Intent intent) {
        throw AnonymousClass001.A0q("Not needed in simple callback!");
    }

    public abstract void A04(Intent intent, int i);

    public abstract void A05(C47959MrA c47959MrA);

    public void A06(AbstractC48312Ay abstractC48312Ay) {
        throw AnonymousClass001.A0q("Not needed in simple callback!");
    }

    public void A07(ListenableFuture listenableFuture) {
        throw AnonymousClass001.A0q("Not needed in simple callback!");
    }
}
