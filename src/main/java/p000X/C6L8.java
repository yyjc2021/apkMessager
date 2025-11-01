package p000X;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;

/* renamed from: X.6L8 */
/* loaded from: classes4.dex */
public final class C6L8 implements InterfaceC164887mv {
    public InterfaceC164887mv A00;
    public C118845ii A01;
    public HeroPlayerSetting A02;
    public Integer A03;
    public volatile boolean A04;

    @Override // p000X.InterfaceC164887mv
    public InterfaceC163387kN AYe() {
        return this.A00.AYe();
    }

    @Override // p000X.InterfaceC164887mv
    public long Aan(C6M5 c6m5) {
        return this.A00.Aan(c6m5);
    }

    @Override // p000X.InterfaceC164887mv
    public void CLz(C6M5 c6m5) {
        this.A04 = false;
        this.A00.CLz(c6m5);
    }

    @Override // p000X.InterfaceC164887mv
    public void COu(C6M5 c6m5) {
        this.A00.COu(c6m5);
    }

    @Override // p000X.InterfaceC164887mv
    public void CX7(C6M5 c6m5) {
        this.A04 = true;
        this.A00.CX7(c6m5);
        if (this.A02.gen.enable_exo_player_reuse) {
            C118845ii c118845ii = this.A01;
            C0T6.A01("HeroServicePlayer.refreshPlayerState", -1124959958);
            try {
                C118845ii.A0E(c118845ii.A0B.obtainMessage(56), c118845ii);
                C0T6.A00(-746329334);
            } catch (Throwable th) {
                C0T6.A00(2000865974);
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC164887mv
    public void Cb8(C6O7 c6o7, C6M2 c6m2, InterfaceC132646Lr[] interfaceC132646LrArr) {
        this.A00.Cb8(c6o7, c6m2, interfaceC132646LrArr);
    }

    @Override // p000X.InterfaceC164887mv
    public boolean Csf(C6M5 c6m5) {
        return this.A00.Csf(c6m5);
    }

    @Override // p000X.InterfaceC164887mv
    public boolean D7a(C6O7 c6o7) {
        return this.A00.D7a(c6o7);
    }

    @Override // p000X.InterfaceC164887mv
    public boolean D8u(C6O7 c6o7) {
        if (!this.A00.D8u(c6o7)) {
            this.A03 = C0RG.A0u;
        }
        return this.A00.D8u(c6o7);
    }
}
