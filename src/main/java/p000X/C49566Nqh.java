package p000X;

import com.facebook.http.protocol.ApiErrorResult;

/* renamed from: X.Nqh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49566Nqh implements OTt {
    public final /* synthetic */ ApiErrorResult A00;
    public final /* synthetic */ C46210LtO A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public C49566Nqh(ApiErrorResult apiErrorResult, C46210LtO c46210LtO, String str, String str2) {
        this.A01 = c46210LtO;
        this.A00 = apiErrorResult;
        this.A03 = str;
        this.A02 = str2;
    }

    @Override // p000X.OTt
    public void CWA() {
        OY4 oy4 = this.A01.A00;
        if (oy4 != null) {
            oy4.BuJ(this.A00.A03(), this.A03, this.A02);
        }
    }
}
