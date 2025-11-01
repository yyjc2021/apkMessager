package p000X;

/* renamed from: X.4WA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4WA implements C4ZU {
    @Override // p000X.C4ZU
    public C101184nw[] Af9(int i) {
        if (i == 0) {
            return InterfaceC93474Zh.A00;
        }
        if (i == 1) {
            return InterfaceC93484Zi.A00;
        }
        throw AbstractC10760Rg.A03("tableIndex=", i);
    }

    @Override // p000X.C4ZU
    public C47Y Aih() {
        return new C47Y("location_sharing.db", "3b5dcd93f5e7177914a5563a91f2383481c797df-53f769b8cd72a898ebbf56276cf53c61b5826d95-");
    }

    @Override // p000X.C4ZU
    public C101194nx[] Asv(int i) {
        if (i == 0) {
            return InterfaceC93474Zh.A01;
        }
        if (i == 1) {
            return InterfaceC93484Zi.A01;
        }
        throw AbstractC10760Rg.A03("tableIndex=", i);
    }

    @Override // p000X.C4ZU
    public C101214nz[] BHi() {
        return new C101214nz[]{new C101214nz("live_location_sessions", "3b5dcd93f5e7177914a5563a91f2383481c797df", "abed35df76b8d1f1350e076f2e4d833f2ca775f7"), new C101214nz("live_location_sharers", "53f769b8cd72a898ebbf56276cf53c61b5826d95", "abed35df76b8d1f1350e076f2e4d833f2ca775f7")};
    }
}
