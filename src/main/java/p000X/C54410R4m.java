package p000X;

import java.io.InputStream;

/* renamed from: X.R4m, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54410R4m implements InterfaceC55861RrF {
    public final /* synthetic */ C4N3 A00;
    public final /* synthetic */ InterfaceC55861RrF A01;

    public C54410R4m(C4N3 c4n3, InterfaceC55861RrF interfaceC55861RrF) {
        this.A00 = c4n3;
        this.A01 = interfaceC55861RrF;
    }

    @Override // p000X.InterfaceC55861RrF
    public void BtI() {
        this.A01.BtI();
    }

    @Override // p000X.InterfaceC55861RrF
    public void CQ5(InputStream inputStream, int i) {
        this.A00.A03.Ck4("mp_resolution_code", C66P.A0Q);
        this.A01.CQ5(inputStream, i);
    }

    @Override // p000X.InterfaceC55861RrF
    public void onFailure(Throwable th) {
        C18960nH.A0E("[MP] EncryptedMediaNetworkFetcher", AnonymousClass001.A0Z(th, "Failed to fetch sticker receiver fetch ", AnonymousClass001.A0k()));
        this.A01.onFailure(th);
    }
}
