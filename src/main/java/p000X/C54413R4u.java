package p000X;

import com.facebook.iorg.common.upsell.model.PromoDataModel;

/* renamed from: X.R4u, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54413R4u implements InterfaceC55665RmS {
    public final C40691qE A00 = (C40691qE) C272118f.A01(16691);

    @Override // p000X.InterfaceC55665RmS
    public C09Z Aju(C5UP c5up, Object obj, String str) {
        if (this.A00.A02()) {
            return C51755P0n.A07(EnumC52191Pew.ZERO_BALANCE_SPINNER, PfB.NO_UPSELL, new PromoDataModel(), obj, str);
        }
        String str2 = c5up.A05;
        String str3 = c5up.A03;
        PfB pfB = PfB.NO_UPSELL;
        C51754P0m c51754P0m = new C51754P0m();
        c51754P0m.setArguments(AbstractC51756P0o.A08(pfB, obj, str, str2, str3));
        return c51754P0m;
    }
}
