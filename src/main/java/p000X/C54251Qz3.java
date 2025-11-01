package p000X;

import androidx.media3.common.util.Util;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.Qz3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54251Qz3 implements InterfaceC164887mv {
    public int A00;
    public boolean A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final C6L5 A06;

    public C54251Qz3() {
        C6L5 c6l5 = new C6L5();
        AbstractC10760Rg.A0k("bufferForPlaybackMs", " cannot be less than ", ConstantsKt.CAMERA_ID_FRONT);
        AbstractC10760Rg.A0k("bufferForPlaybackAfterRebufferMs", " cannot be less than ", ConstantsKt.CAMERA_ID_FRONT);
        AbstractC10760Rg.A0k("minBufferMs", " cannot be less than ", "bufferForPlaybackMs");
        AbstractC10760Rg.A0k("minBufferMs", " cannot be less than ", "bufferForPlaybackAfterRebufferMs");
        AbstractC10760Rg.A0k("maxBufferMs", " cannot be less than ", "minBufferMs");
        AbstractC10760Rg.A0k("backBufferDurationMs", " cannot be less than ", ConstantsKt.CAMERA_ID_FRONT);
        this.A06 = c6l5;
        this.A05 = 50000000L;
        this.A04 = 50000000L;
        this.A03 = 2500000L;
        this.A02 = 5000000L;
        this.A00 = 13107200;
    }

    @Override // p000X.InterfaceC164887mv
    public InterfaceC163387kN AYe() {
        return this.A06;
    }

    @Override // p000X.InterfaceC164887mv
    public long Aan(C6M5 c6m5) {
        return 0L;
    }

    @Override // p000X.InterfaceC164887mv
    public void CLz(C6M5 c6m5) {
        this.A00 = 13107200;
        this.A01 = false;
    }

    @Override // p000X.InterfaceC164887mv
    public void COu(C6M5 c6m5) {
        this.A00 = 13107200;
        this.A01 = false;
        this.A06.A00();
    }

    @Override // p000X.InterfaceC164887mv
    public void CX7(C6M5 c6m5) {
        this.A00 = 13107200;
        this.A01 = false;
        this.A06.A00();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC164887mv
    public void Cb8(C6O7 c6o7, C6M2 c6m2, InterfaceC132646Lr[] interfaceC132646LrArr) {
        int i = 0;
        for (InterfaceC132646Lr interfaceC132646Lr : interfaceC132646LrArr) {
            if (interfaceC132646Lr != null) {
                int i2 = interfaceC132646Lr.BKd().A02;
                int i3 = 131072;
                switch (i2) {
                    case -1:
                        throw AbstractC50863Ofy.A0f();
                    case 0:
                    default:
                        i += i3;
                        break;
                    case 1:
                        i3 = 13107200;
                        i += i3;
                        break;
                    case 2:
                        i3 = 131072000;
                        i += i3;
                        break;
                }
            }
        }
        int iMax = Math.max(13107200, i);
        this.A00 = iMax;
        this.A06.A01(iMax);
    }

    @Override // p000X.InterfaceC164887mv
    public boolean Csf(C6M5 c6m5) {
        return false;
    }

    @Override // p000X.InterfaceC164887mv
    public boolean D7a(C6O7 c6o7) {
        boolean zA1U = C18O.A1U(this.A06.BKO(), this.A00);
        float f = c6o7.A00;
        long jMax = Math.max(f > 1.0f ? Math.min(Util.A08(f, 50000000L), 50000000L) : 50000000L, 500000L);
        long j = c6o7.A01;
        if (j < jMax) {
            boolean z = zA1U ? false : true;
            this.A01 = z;
            if (!z && j < 500000) {
                AbstractC116545dq.A04("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j >= 50000000 || zA1U) {
            this.A01 = false;
        }
        return this.A01;
    }

    @Override // p000X.InterfaceC164887mv
    public boolean D8u(C6O7 c6o7) {
        long j = c6o7.A01;
        float f = c6o7.A00;
        boolean z = c6o7.A09;
        long j2 = c6o7.A04;
        long jA09 = Util.A09(f, j);
        long jMin = z ? 5000000L : 2500000L;
        if (j2 != -9223372036854775807L) {
            jMin = Math.min(j2 / 2, jMin);
        }
        return jMin <= 0 || jA09 >= jMin || this.A06.BKO() >= this.A00;
    }
}
