package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.List;

/* renamed from: X.6I9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6I9 implements L6Q {
    public C6J9 A00;
    public final C6I5 A01;

    public C6I9(C6I5 c6i5) {
        this.A01 = c6i5;
    }

    @Override // p000X.L6Q
    public int AWo() {
        C167327sI c167327sIA05;
        C6I5 c6i5 = this.A01;
        if (c6i5.A02 == null) {
            return 0;
        }
        AnonymousClass899 anonymousClass899A02 = c6i5.A02();
        String str = c6i5.A06;
        PlayerOrigin playerOrigin = c6i5.A02;
        C24750yX.A0F(playerOrigin);
        if (!anonymousClass899A02.A01.get() || (c167327sIA05 = anonymousClass899A02.A05(playerOrigin, str)) == null) {
            return 0;
        }
        return c167327sIA05.A0z();
    }

    @Override // p000X.L6Q
    public List Aah() {
        AnonymousClass899 anonymousClass899A02 = this.A01.A02();
        C6J9 c6j9 = this.A00;
        return anonymousClass899A02.A08(B6J(), c6j9 != null ? c6j9.A03() : null);
    }

    @Override // p000X.InterfaceC44592KzC
    public int Ahp() {
        C6I5 c6i5 = this.A01;
        return c6i5.A02().A02(c6i5.A02, c6i5.A06);
    }

    @Override // p000X.L6Q
    public int Ava() {
        C167327sI c167327sIA05;
        C6I5 c6i5 = this.A01;
        AnonymousClass899 anonymousClass899A02 = c6i5.A02();
        String str = c6i5.A06;
        PlayerOrigin playerOrigin = c6i5.A02;
        if (str == null || playerOrigin == null || (c167327sIA05 = anonymousClass899A02.A05(playerOrigin, str)) == null) {
            return 0;
        }
        return c167327sIA05.A10();
    }

    @Override // p000X.InterfaceC44592KzC
    public PlayerOrigin B6J() {
        PlayerOrigin playerOrigin = this.A01.A02;
        return playerOrigin == null ? PlayerOrigin.A0m : playerOrigin;
    }

    @Override // p000X.InterfaceC44592KzC
    public C6IX B6L() {
        C167327sI c167327sIA04;
        C167227rv c167227rvA00 = C6I5.A00(this.A01);
        return (c167227rvA00 == null || (c167327sIA04 = c167227rvA00.A04()) == null) ? C6IX.A0C : c167327sIA04.B6L();
    }

    @Override // p000X.InterfaceC44592KzC
    public C6I3 B6N() {
        return this.A01.A01;
    }

    @Override // p000X.InterfaceC44592KzC
    public int BND() {
        C6I5 c6i5 = this.A01;
        return c6i5.A02().A03(c6i5.A02, c6i5.A06);
    }

    @Override // p000X.L6Q
    public int BNG() {
        return 0;
    }

    @Override // p000X.L6Q
    public InterfaceC56173RxD BNQ() {
        return null;
    }

    @Override // p000X.L6Q
    public VideoPlayerParams BNR() {
        C6J9 c6j9 = this.A00;
        if (c6j9 != null) {
            return c6j9.A03;
        }
        return null;
    }

    @Override // p000X.L6Q
    public int BNS() {
        return 0;
    }

    @Override // p000X.L6Q
    public Integer BNU() {
        return null;
    }

    @Override // p000X.L6Q
    public int BNm() {
        return 0;
    }

    @Override // p000X.L6Q
    public boolean BYm() {
        C6I5 c6i5 = this.A01;
        return c6i5.A02().A09(c6i5.A02, c6i5.A06);
    }

    @Override // p000X.L6Q
    public boolean Ba0() {
        return false;
    }

    @Override // p000X.L6Q
    public boolean BaE() {
        C6I5 c6i5 = this.A01;
        return c6i5.A02().A0C(c6i5.A02, c6i5.A06);
    }

    @Override // p000X.L6Q
    public boolean Bbd() {
        return false;
    }

    @Override // p000X.L6Q
    public boolean Bbl() {
        C6I5 c6i5 = this.A01;
        return c6i5.A02().A0D(c6i5.A02, c6i5.A06);
    }

    @Override // p000X.L6T
    public void Cgd(EnumC105054wK enumC105054wK) {
        C6IC c6icA07;
        C24750yX.A0G(enumC105054wK, 0);
        C167227rv c167227rvA00 = C6I5.A00(this.A01);
        if (c167227rvA00 == null || (c6icA07 = c167227rvA00.A07()) == null) {
            return;
        }
        c6icA07.A0A(new C6IF(enumC105054wK));
    }

    @Override // p000X.L6T
    public void ChJ(EnumC105054wK enumC105054wK) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.L6T
    public void Cub(EnumC105054wK enumC105054wK, int i) {
        C6IC c6icA07;
        C24750yX.A0G(enumC105054wK, 1);
        C167227rv c167227rvA00 = C6I5.A00(this.A01);
        if (c167227rvA00 == null || (c6icA07 = c167227rvA00.A07()) == null) {
            return;
        }
        c6icA07.A0A(new C6JV(enumC105054wK, i));
    }

    @Override // p000X.L6Q
    public void D0L(EnumC105054wK enumC105054wK, boolean z) {
    }

    @Override // p000X.L6Q
    public void D3z(AbstractC51089Ojq abstractC51089Ojq) {
    }

    @Override // p000X.InterfaceC44592KzC
    public boolean isPlaying() {
        C6I5 c6i5 = this.A01;
        return c6i5.A02().A0B(c6i5.A02, c6i5.A06);
    }
}
