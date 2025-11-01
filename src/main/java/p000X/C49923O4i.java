package p000X;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* renamed from: X.O4i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49923O4i implements C4LW {
    public final /* synthetic */ C136166Zx A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public C49923O4i(C136166Zx c136166Zx, String str, String str2, String str3) {
        this.A01 = str;
        this.A03 = str2;
        this.A02 = str3;
        this.A00 = c136166Zx;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        C18960nH.A07(C136166Zx.class, message, th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        AdvertisingIdClient.Info info = (AdvertisingIdClient.Info) obj;
        C2R7 c2r7A0H = ECF.A0H(AbstractC165597oP.A00(764));
        c2r7A0H.A0E("app_id", this.A01);
        c2r7A0H.A0E("message_id", this.A03);
        c2r7A0H.A0E("button", this.A02);
        if (info != null) {
            c2r7A0H.A0E("ADID", info.A00);
        }
        C45070LNn.A00(ECH.A08(this.A00.A03)).A03(c2r7A0H);
    }
}
