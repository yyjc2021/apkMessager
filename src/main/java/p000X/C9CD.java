package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.nio.ByteBuffer;
import org.webrtc.legacy.SurfaceTextureHelper;
import org.webrtc.legacy.videoengine.ARGBBuffer;
import org.webrtc.legacy.videoengine.NV21Buffer;
import org.webrtc.legacy.videoengine.YUV420888Buffer;

/* renamed from: X.9CD */
/* loaded from: classes5.dex */
public final class C9CD extends AbstractC190668yN implements InterfaceC55821RqH, InterfaceC22299AjM, InterfaceC21931Acq {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public long A08;
    public C0NH A09;
    public InterfaceC22235AiE A0B;
    public Integer A0E;
    public boolean A0G;

    @Deprecated
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public SurfaceTexture A0K;
    public Surface A0L;
    public InterfaceC22088AfV A0M;
    public SurfaceTextureHelper A0N;
    public final C0Js A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public volatile int A0S;
    public final int[] A0R = new int[1];
    public ByteBuffer A0F = null;
    public InterfaceC22205Ahf A0A = null;
    public Integer A0D = null;
    public Integer A0C = null;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C9CD(C0NH c0nh, C0Js c0Js, InterfaceC22235AiE interfaceC22235AiE, Integer num, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3) {
        boolean z4;
        this.A07 = i;
        this.A06 = i2;
        this.A0B = interfaceC22235AiE;
        boolean z5 = interfaceC22235AiE != null && interfaceC22235AiE.hasSharedGlContext();
        this.A0Q = z5;
        if (z) {
            z4 = z5 ? false : true;
        }
        this.A0J = z4;
        this.A0E = this.A0B != null ? C0RG.A01 : C0RG.A00;
        this.A0P = z3;
        this.A0E = num;
        this.A08 = -1L;
        this.A03 = -1;
        this.A02 = -1;
        this.A0S = 0;
        this.A05 = -1;
        this.A04 = 0;
        this.A09 = c0nh;
        this.A0H = z2;
        if (i <= 0) {
            c0nh.DBI("EncodingVideoOutput", AbstractC10760Rg.A0V("Invalid frame width: ", i));
        }
        if (i2 <= 0) {
            this.A09.DBI("EncodingVideoOutput", AbstractC10760Rg.A0V("Invalid frame height: ", i2));
        }
        this.A0O = c0Js;
        this.A05 = i3;
        this.A03 = i4;
        this.A02 = i5;
    }

    private void A00() {
        Integer num;
        int iIntValue;
        Integer num2 = this.A0D;
        if (num2 == null || (num = this.A0C) == null) {
            return;
        }
        int iIntValue2 = num2.intValue();
        if (iIntValue2 == this.A07 || (iIntValue = num.intValue()) == this.A06) {
            this.A0D = null;
            this.A0C = null;
            return;
        }
        this.A07 = iIntValue2;
        this.A06 = iIntValue;
        this.A0D = null;
        this.A0C = null;
        SurfaceTextureHelper surfaceTextureHelper = this.A0N;
        SurfaceTexture surfaceTexture = surfaceTextureHelper != null ? surfaceTextureHelper.surfaceTexture : this.A0K;
        C06D.A02(surfaceTexture);
        surfaceTexture.setDefaultBufferSize(this.A07, this.A06);
    }

    public static void A01(C9CD c9cd, boolean z) {
        InterfaceC22205Ahf interfaceC22205Ahf = c9cd.A0A;
        if (interfaceC22205Ahf != null) {
            synchronized (interfaceC22205Ahf) {
                if (z) {
                    c9cd.A0A.CmM(c9cd, C8F8.A0P);
                    c9cd.A0A.CmM(c9cd, C8F8.A0L);
                    c9cd.A0A.CmM(c9cd, C8F8.A0N);
                    c9cd.A0A.CmM(c9cd, C8F8.A0K);
                } else {
                    c9cd.A0A.DGv(c9cd, C8F8.A0P);
                    c9cd.A0A.DGv(c9cd, C8F8.A0L);
                    c9cd.A0A.DGv(c9cd, C8F8.A0N);
                    c9cd.A0A.DGv(c9cd, C8F8.A0K);
                }
            }
        }
    }

    private boolean A03() {
        if (this.A0S <= 0) {
            if (!this.A0H && this.A05 >= 1) {
                long jNow = this.A0O.now();
                long j = this.A08;
                if (j < 0) {
                    this.A08 = jNow;
                    j = jNow;
                }
                if (jNow >= j) {
                    long j2 = jNow - j;
                    long j3 = this.A05;
                    if (j2 <= j3) {
                        jNow = j + j3;
                    }
                    this.A08 = jNow;
                }
            }
            return false;
        }
        this.A0S--;
        return true;
    }

    public void A02(QXQ qxq) {
        byte[] bArr = qxq.A0A;
        int i = this.A03;
        int i2 = this.A02;
        boolean z = this.A0G;
        int i3 = this.A01;
        int i4 = this.A00;
        int i5 = i3 + i4;
        if (!z) {
            i5 = (i3 - i4) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        }
        int i6 = i5 % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        int i7 = qxq.A03;
        if (i7 == 17) {
            C06D.A02(bArr);
            NV21Buffer nV21Buffer = new NV21Buffer(bArr, i, i2, this.A07, this.A06, i6, false, this.A0P, false);
            InterfaceC22235AiE interfaceC22235AiE = this.A0B;
            C06D.A02(interfaceC22235AiE);
            interfaceC22235AiE.onCapturedFrameNV21(nV21Buffer);
            return;
        }
        if (i7 != 35) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Unsupported preview format (%d)", Integer.valueOf(i7));
            C78343kV.A03.A06("EncodingVideoOutput", "%s: %s", strLocaleSafe, "");
            this.A09.DBI("EncodingVideoOutput", strLocaleSafe);
            return;
        }
        C207259sZ[] c207259sZArr = qxq.A0C;
        C06D.A02(c207259sZArr);
        C207259sZ c207259sZ = c207259sZArr[0];
        ByteBuffer byteBuffer = c207259sZ.A02;
        int i8 = c207259sZ.A01;
        C207259sZ c207259sZ2 = c207259sZArr[1];
        ByteBuffer byteBuffer2 = c207259sZ2.A02;
        int i9 = c207259sZ2.A01;
        C207259sZ c207259sZ3 = c207259sZArr[2];
        YUV420888Buffer yUV420888Buffer = new YUV420888Buffer(byteBuffer, i8, byteBuffer2, i9, c207259sZ3.A02, c207259sZ3.A01, c207259sZ2.A00, i, i2, this.A07, this.A06, i6, false, this.A0P, false);
        InterfaceC22235AiE interfaceC22235AiE2 = this.A0B;
        C06D.A02(interfaceC22235AiE2);
        interfaceC22235AiE2.onCapturedFrameYUV(yUV420888Buffer);
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public boolean ADS(long j, long j2) {
        return (!super.ADS(j, j2) || this.A0J || A03()) ? false : true;
    }

    @Override // p000X.InterfaceC22299AjM
    public Integer ApZ() {
        Integer num = this.A0E;
        Integer num2 = C0RG.A01;
        return num == num2 ? C0RG.A00 : num2;
    }

    @Override // p000X.InterfaceC22252AiY
    public EnumC52169Pdz AtI() {
        return null;
    }

    @Override // p000X.InterfaceC22252AiY
    public String Ax5() {
        return "EncodingVideoOutput";
    }

    @Override // p000X.InterfaceC22299AjM
    public int BBr() {
        boolean zA1W = C18O.A1W(this.A0E, C0RG.A00);
        return this.A0G ? (zA1W ? 1 : 0) | 2 : zA1W ? 1 : 0;
    }

    @Override // p000X.InterfaceC22252AiY
    public C8DT BNO() {
        return this.A0I ? C8DT.A05 : C8DT.A06;
    }

    @Override // p000X.InterfaceC22252AiY
    public void BTL(InterfaceC22088AfV interfaceC22088AfV, InterfaceC55638Rm1 interfaceC55638Rm1) {
        int i = 0;
        if (this.A0E == C0RG.A01) {
            do {
                InterfaceC22235AiE interfaceC22235AiE = this.A0B;
                C06D.A02(interfaceC22235AiE);
                SurfaceTextureHelper surfaceTextureHelper = interfaceC22235AiE.getSurfaceTextureHelper();
                this.A0N = surfaceTextureHelper;
                if (surfaceTextureHelper == null) {
                    i++;
                } else {
                    SurfaceTexture surfaceTexture = surfaceTextureHelper.surfaceTexture;
                    surfaceTexture.setDefaultBufferSize(this.A07, this.A06);
                    this.A0L = new Surface(surfaceTexture);
                    this.A0N.startListening(new AWG(this, interfaceC22235AiE));
                }
            } while (i < 2);
            this.A0E = C0RG.A00;
            BTL(interfaceC22088AfV, interfaceC55638Rm1);
            return;
        }
        int[] iArr = this.A0R;
        GLES20.glGenTextures(1, iArr, 0);
        SurfaceTexture surfaceTexture2 = new SurfaceTexture(iArr[0]);
        this.A0K = surfaceTexture2;
        surfaceTexture2.setDefaultBufferSize(this.A07, this.A06);
        this.A0L = new Surface(this.A0K);
        this.A0M = interfaceC22088AfV;
        interfaceC22088AfV.DEL(this.A0L, this);
        A01(this, this.A0J);
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public boolean Bi3() {
        if (!this.A0H || this.A05 < 1) {
            return super.Bi3();
        }
        long jNow = this.A0O.now();
        if (jNow <= this.A08) {
            return false;
        }
        this.A08 = jNow + this.A05;
        return super.Bi3();
    }

    @Override // p000X.InterfaceC55821RqH
    public void CPH(InterfaceC55820RqG interfaceC55820RqG) {
        if (this.A0J) {
            AbstractC203769lx abstractC203769lx = AbstractC203769lx.$redex_init_class;
            int iOrdinal = interfaceC55820RqG.BLR().ordinal();
            if (iOrdinal != 3) {
                if (iOrdinal == 7) {
                    AHS ahs = (AHS) interfaceC55820RqG;
                    this.A00 = ahs.A00 * 90;
                    this.A01 = ahs.A01;
                    return;
                } else {
                    if (iOrdinal != 5) {
                        if (iOrdinal != 6) {
                            throw AnonymousClass001.A0P("Received unknown message");
                        }
                        this.A0G = C18O.A1W(((AHQ) interfaceC55820RqG).A00, C0RG.A00);
                        return;
                    }
                    return;
                }
            }
            AHN ahn = (AHN) interfaceC55820RqG;
            if (A03()) {
                return;
            }
            try {
                if (!this.A0H || this.A05 < 1) {
                    C21139A9v c21139A9v = ahn.A00;
                    C06D.A02(c21139A9v);
                    A02((QXQ) c21139A9v.get());
                } else {
                    long jNow = this.A0O.now();
                    if (jNow > this.A08) {
                        this.A08 = jNow + this.A05;
                        C21139A9v c21139A9v2 = ahn.A00;
                        C06D.A02(c21139A9v2);
                        A02((QXQ) c21139A9v2.get());
                    }
                }
                A00();
            } catch (Exception e) {
                C78343kV.A03.A06("EncodingVideoOutput", "%s: %s", "Exception handling camera preview buffer", e.getMessage());
                this.A09.softReport("com.facebook.rtc.videooutput.OffscreenCpuDataOutput", "Exception handling camera preview buffer", e);
            }
        }
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public void CYg() {
        super.CYg();
        try {
            if (!this.A0J && this.A0E != C0RG.A01) {
                try {
                    int i = this.A07;
                    int i2 = this.A06;
                    int i3 = i * i2 * 4;
                    ByteBuffer byteBuffer = this.A0F;
                    if (byteBuffer == null || byteBuffer.capacity() != i3) {
                        this.A0F = this.A0B != null ? ByteBuffer.allocateDirect(i3) : ByteBuffer.allocate(i3);
                    }
                    this.A0F.rewind();
                    ByteBuffer byteBuffer2 = this.A0F;
                    C0CT.A01(32L, "getByteArrayFromGL", -620543215);
                    GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, byteBuffer2);
                    C0CT.A00(32L, -1850559570);
                    InterfaceC22235AiE interfaceC22235AiE = this.A0B;
                    C06D.A02(interfaceC22235AiE);
                    interfaceC22235AiE.onCapturedFrameARGB(new ARGBBuffer(byteBuffer2, i, i2, AnonymousClass001.A1N(this.A0P ? 1 : 0)), 1111970369, this.A04);
                } catch (Exception e) {
                    C78343kV.A03.A06("EncodingVideoOutput", "%s: %s", "onSurfaceDrawn threw an exception", e.getMessage());
                    this.A09.softReport("com.facebook.rtc.videooutput.OffscreenCpuDataOutput", "onSurfaceDrawn threw an exception", e);
                }
            }
        } finally {
            A00();
        }
    }

    @Override // p000X.InterfaceC55821RqH
    public void D42(InterfaceC22205Ahf interfaceC22205Ahf) {
        this.A0A = interfaceC22205Ahf;
        A01(this, this.A0J);
    }

    @Override // p000X.InterfaceC22252AiY
    public void destroy() {
        release();
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public int getHeight() {
        return this.A06;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public int getWidth() {
        return this.A07;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public void release() {
        A01(this, false);
        SurfaceTextureHelper surfaceTextureHelper = this.A0N;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.stopListening();
        }
        if (this.A0E == C0RG.A00) {
            GLES20.glDeleteTextures(1, this.A0R, 0);
            this.A0F = null;
        }
        SurfaceTexture surfaceTexture = this.A0K;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.A0K = null;
        }
        Surface surface = this.A0L;
        if (surface != null) {
            surface.release();
            this.A0L = null;
        }
        InterfaceC22088AfV interfaceC22088AfV = this.A0M;
        if (interfaceC22088AfV != null) {
            interfaceC22088AfV.DEM(this);
        }
        this.A0M = null;
        super.release();
    }
}
