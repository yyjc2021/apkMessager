package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.7dH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159217dH implements InterfaceC60200UDf {
    public long A00;
    public long A01;
    public C118065gu A02;
    public String A03;
    public String A04;

    @Override // p000X.InterfaceC873244m
    public boolean BYb(int i) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60200UDf
    public boolean Bav(String str) {
        long j = this.A00;
        return j > 0 && (this.A01 + ((long) str.hashCode())) % j == 0;
    }

    @Override // p000X.InterfaceC60200UDf
    public void Bz6(String str, Integer num, String str2) {
        C24750yX.A0G(num, 1);
        if (Bav(str)) {
            C118065gu c118065gu = this.A02;
            c118065gu.A04.execute(new RunnableC59700Tvm(new C58398TDa(num, this.A03, this.A04, str, str2, 2), c118065gu, this.A01));
        }
    }

    @Override // p000X.InterfaceC873244m
    public void C7n(String str, int i) {
        if (Bav(str)) {
            C118065gu c118065gu = this.A02;
            c118065gu.A04.execute(new RunnableC59700Tvm(new C58398TDa(C0RG.A00, this.A03, this.A04, str, "", i), c118065gu, this.A01));
        }
    }

    @Override // p000X.InterfaceC873244m
    public void C9b(String str, int i) {
        if (Bav(str)) {
            String str2 = (i & 8) == 8 ? "refresh" : "";
            C118065gu c118065gu = this.A02;
            c118065gu.A04.execute(new RunnableC59700Tvm(new C58398TDa(C0RG.A01, this.A03, this.A04, str, str2, i), c118065gu, this.A01));
        }
    }

    @Override // p000X.InterfaceC873244m
    public void CP3(int i, int i2, String str) {
        if (Bav(str)) {
            String str2 = i != 0 ? i != 2 ? i != 3 ? XplatRemoteAsset.UNKNOWN : "evicted" : "stale" : "user";
            C118065gu c118065gu = this.A02;
            c118065gu.A04.execute(new RunnableC59700Tvm(new C58398TDa(C0RG.A0C, this.A03, this.A04, str, str2, i2), c118065gu, this.A01));
        }
    }
}
