package p000X;

import android.content.Intent;

/* loaded from: classes9.dex */
public final class O1F implements U8a {
    public C47859MpU A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        if (obj instanceof SOU) {
            C47859MpU c47859MpU = this.A00;
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.addFlags(268435456);
            intentA03.setAction("android.intent.action.VIEW");
            AbstractC36436HSr.A12(intentA03, AbstractC10760Rg.A0Z(C33651cP.A1C, "mobile_center_after_hping"));
            AbstractC10200Or.A09(c47859MpU.A00, intentA03);
        }
    }
}
