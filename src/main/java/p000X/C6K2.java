package p000X;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.util.Util;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6K2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6K2 implements InterfaceC164977n4, InterfaceC55599RlM, InterfaceC164757mi, InterfaceC161257gp, InterfaceC116245dM {
    public int A00;
    public int A01;
    public int A02;
    public EnumC51000OiK A03;
    public C132016Je A04;
    public C54245Qyx A05;
    public IOException A06;
    public IOException A07;
    public String A08 = "";
    public final InterfaceC56023RuT A09;
    public final QP8 A0A;
    public final R4E A0B;
    public final HeroPlayerSetting A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public static final AtomicInteger A0K = new AtomicInteger(0);
    public static final C6JR A0J = new C6JR();

    public C6K2(InterfaceC56023RuT interfaceC56023RuT, QP8 qp8, R4E r4e, HeroPlayerSetting heroPlayerSetting, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A09 = interfaceC56023RuT;
        this.A0B = r4e;
        this.A0A = qp8;
        this.A02 = i <= 0 ? 5 : i;
        this.A0F = z;
        this.A0E = z2;
        this.A0G = z4;
        this.A0H = z3;
        this.A0I = z5;
        this.A0D = z6;
        this.A0C = heroPlayerSetting;
    }

    public static C6PD A00(C132756Mc c132756Mc) {
        C6PB c6pbA00 = C6PB.A00(c132756Mc);
        if (c132756Mc == null) {
            return null;
        }
        String str = c132756Mc.A0Y;
        String str2 = c132756Mc.A0b;
        int i = c132756Mc.A0Q;
        int i2 = c132756Mc.A0D;
        float f = c132756Mc.A01;
        int i3 = c132756Mc.A06;
        int i4 = c132756Mc.A0L;
        int i5 = c132756Mc.A05;
        String str3 = c132756Mc.A0a;
        String str4 = c132756Mc.A0W;
        String str5 = c6pbA00.A07;
        String str6 = c6pbA00.A05;
        String str7 = c6pbA00.A06;
        String str8 = c6pbA00.A04;
        String str9 = c6pbA00.A08;
        String str10 = c6pbA00.A02;
        boolean z = c6pbA00.A0J;
        boolean z2 = c6pbA00.A0K;
        boolean z3 = c6pbA00.A0G;
        boolean z4 = c6pbA00.A0F;
        boolean z5 = c6pbA00.A0E;
        boolean z6 = c6pbA00.A0D;
        boolean z7 = c6pbA00.A0C;
        boolean z8 = c6pbA00.A0B;
        boolean z9 = c6pbA00.A0L;
        boolean z10 = c6pbA00.A0I;
        int i6 = c6pbA00.A01;
        return new C6PD(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, c132756Mc.A0X, c6pbA00.A09, f, i, i2, i3, i4, i5, i6, c132756Mc.A0J, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
    }

    @Override // p000X.InterfaceC55599RlM
    public void BPy(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.limit() - byteBuffer.position());
        byteBufferAllocate.put(byteBuffer);
        byteBufferAllocate.flip();
        this.A09.BDJ().CHI(byteBufferAllocate.array());
    }

    @Override // p000X.InterfaceC164977n4
    public /* synthetic */ void Bq4(Exception exc) {
    }

    @Override // p000X.InterfaceC164977n4
    public void Bq7(String str, long j) {
        InterfaceC56023RuT interfaceC56023RuT = this.A09;
        interfaceC56023RuT.BDJ().Bzc(j, str, false);
        interfaceC56023RuT.CyK(false, str);
    }

    @Override // p000X.InterfaceC164977n4
    public /* synthetic */ void Bq9() {
    }

    @Override // p000X.InterfaceC164977n4
    public void BqA(C6P2 c6p2) {
    }

    @Override // p000X.InterfaceC164977n4
    public void BqB(C6P2 c6p2) {
    }

    @Override // p000X.InterfaceC164977n4
    public void BqE(C132756Mc c132756Mc, C53583QPp c53583QPp) {
        this.A09.BDJ().BqF(A00(c132756Mc));
    }

    @Override // p000X.InterfaceC164977n4
    public /* synthetic */ void BqJ() {
    }

    @Override // p000X.InterfaceC164977n4
    public /* synthetic */ void BqL(Exception exc) {
    }

    @Override // p000X.InterfaceC164977n4
    public void BqP() {
        A0K.incrementAndGet();
    }

    @Override // p000X.InterfaceC164977n4
    public void BqR() {
        if (this.A0C.gen.audio_track_retry_by_player_eviction_retry_count > 0) {
            A0J.A03();
        }
        A0K.decrementAndGet();
    }

    @Override // p000X.InterfaceC164977n4
    public void BqT() {
    }

    @Override // p000X.InterfaceC164757mi
    public void C1q(C6O3 c6o3, C132726Lz c132726Lz, int i) {
        String str;
        C131986Jb c131986Jb;
        Uri uri;
        C132756Mc c132756Mc = c6o3.A05;
        C6PD c6pdA00 = A00(c132756Mc);
        C132016Je c132016Je = this.A04;
        String string = (c132016Je == null || (c131986Jb = c132016Je.A0R) == null || (uri = c131986Jb.A06) == null) ? "" : uri.toString();
        InterfaceC56023RuT interfaceC56023RuT = this.A09;
        C116065d4 c116065d4AiJ = interfaceC56023RuT.AiJ();
        ArrayList arrayListA03 = c116065d4AiJ != null ? c116065d4AiJ.A03() : AnonymousClass001.A0t();
        if (c132756Mc != null && (str = c132756Mc.A0b) != null && str.contains("video/")) {
            if (!TextUtils.isEmpty(this.A08) && !this.A08.equals(str)) {
                interfaceC56023RuT.D6C();
                if (this.A0C.enableMixeCodecManifestVideoCodecSwitchedLogging) {
                    interfaceC56023RuT.BDJ().Cej("MIXED_CODEC_MANIFEST", "MIXED_CODEC_MANIFEST", AbstractC10760Rg.A0x("Video codec switched from ", this.A08, " to ", str));
                }
            }
            this.A08 = str;
        }
        interfaceC56023RuT.C1n(c132756Mc);
        interfaceC56023RuT.BDJ().C1p(c6pdA00, string, arrayListA03, interfaceC56023RuT.BNA());
    }

    @Override // p000X.InterfaceC164757mi
    public void CC1(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i) {
    }

    @Override // p000X.InterfaceC164757mi
    public void CC7(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i) {
    }

    @Override // p000X.InterfaceC164757mi
    public void CCD(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, IOException iOException, int i, boolean z) throws NumberFormatException, UnsupportedEncodingException {
        int i2 = c6o3.A00;
        if (i2 == 4) {
            this.A07 = iOException;
            C54245Qyx c54245Qyx = this.A05;
            if (c54245Qyx != null) {
                c54245Qyx.A01.CbE(iOException);
                InterfaceC165187nV interfaceC165187nV = c54245Qyx.A02;
                if (interfaceC165187nV != null) {
                    interfaceC165187nV.CbE(iOException);
                }
            }
            if (C155127Mi.A00(iOException) && this.A0I) {
                this.A09.Cqd(Ot0.A01(iOException, 2000), EnumC51121OkR.A0E);
            }
        } else {
            this.A06 = iOException;
        }
        if (this.A0F && c6o3.A02 == 3 && i2 == 1 && (iOException instanceof C127345zI) && ((C127345zI) iOException).responseCode == 404) {
            this.A09.AQg();
        }
        if (this.A0H && c6o3.A02 == 3 && i2 == 1 && (iOException instanceof C127345zI) && ((C127345zI) iOException).responseCode >= 500) {
            this.A09.AQg();
        }
        if (this.A0E && c6o3.A02 == 3 && i2 == 2 && (iOException instanceof C127345zI) && ((C127345zI) iOException).responseCode == 404) {
            this.A09.AQg();
        }
        if (this.A0G && c6o3.A02 == 3 && i2 == 2 && (iOException instanceof C127345zI) && ((C127345zI) iOException).responseCode >= 500) {
            this.A09.AQg();
        }
    }

    @Override // p000X.InterfaceC164757mi
    public void CCe(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i) throws UnsupportedEncodingException {
        C54245Qyx c54245Qyx;
        if (c6o3.A00 != 4 || (c54245Qyx = this.A05) == null) {
            return;
        }
        C6OB c6ob = c6o1.A01;
        C139576g7 c139576g7 = c54245Qyx.A01;
        EnumC139586g8 enumC139586g8 = EnumC139586g8.NOT_CACHED;
        c139576g7.CbJ(c6ob, enumC139586g8);
        InterfaceC165187nV interfaceC165187nV = c54245Qyx.A02;
        if (interfaceC165187nV != null) {
            interfaceC165187nV.CbJ(c6ob, enumC139586g8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[PHI: r3
      0x0034: PHI (r3v9 boolean) = (r3v0 boolean), (r3v10 boolean) binds: [B:16:0x0032, B:14:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0136 A[PHI: r3
      0x0136: PHI (r3v1 boolean) = (r3v0 boolean), (r3v9 boolean) binds: [B:16:0x0032, B:18:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC164757mi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CCf(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i, int i2) throws UnsupportedEncodingException {
        boolean z;
        boolean z2;
        C6OB c6ob;
        Uri uri;
        C54245Qyx c54245Qyx;
        if (i2 == 0 && c6o3.A00 == 4 && (c54245Qyx = this.A05) != null) {
            C6OB c6ob2 = c6o1.A01;
            C139576g7 c139576g7 = c54245Qyx.A01;
            EnumC139586g8 enumC139586g8 = EnumC139586g8.NOT_CACHED;
            c139576g7.CbJ(c6ob2, enumC139586g8);
            InterfaceC165187nV interfaceC165187nV = c54245Qyx.A02;
            if (interfaceC165187nV != null) {
                interfaceC165187nV.CbJ(c6ob2, enumC139586g8);
            }
        }
        boolean zA01 = this.A04.A01();
        if (zA01) {
            z = true;
            if (!this.A0C.enableLoaderRetryLoggingForManifest) {
                z = false;
                if (zA01) {
                    z2 = this.A0C.enableLoaderRetryLoggingForMedia;
                }
            }
        }
        int i3 = c6o3.A00;
        if ((i3 != 4 || z) && z2 && i2 > 0) {
            IOException iOExceptionA0H = i3 == 4 ? this.A07 : this.A06;
            if (iOExceptionA0H == null) {
                iOExceptionA0H = AnonymousClass001.A0H("Unspecific playback error that happened prior to retry");
            }
            String str = StrictModeDI.empty;
            if (this.A0C.disableTextEraLoggingOnLoadRetry && c6o3.A02 == 3) {
                return;
            }
            C53860QhX c53860QhX = new C53860QhX();
            String strLocaleSafe = "";
            try {
                InterfaceC56023RuT interfaceC56023RuT = this.A09;
                c53860QhX = interfaceC56023RuT.AIR(Ot0.A01(iOExceptionA0H, 2000), EnumC51121OkR.A0E);
                EnumC51000OiK enumC51000OiK = c53860QhX.A00;
                if (enumC51000OiK != this.A03) {
                    this.A03 = enumC51000OiK;
                    this.A00 = 0;
                }
                int i4 = this.A00;
                int i5 = this.A02;
                if (i4 % i5 == 0) {
                    String string = (c6o1 == null || (c6ob = c6o1.A01) == null || (uri = c6ob.A06) == null) ? StrictModeDI.empty : uri.toString();
                    Integer numValueOf = Integer.valueOf(this.A00);
                    Integer numValueOf2 = Integer.valueOf(this.A01);
                    Integer numValueOf3 = Integer.valueOf(i5);
                    Integer numValueOf4 = Integer.valueOf(i3);
                    Integer numValueOf5 = Integer.valueOf(c6o3.A02);
                    C132756Mc c132756Mc = c6o3.A05;
                    if (c132756Mc != null) {
                        str = C6PB.A00(c132756Mc).A07;
                    }
                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s:[%d;%d;%d][%d;%d;%s]", "LoaderRetry", numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, str);
                    interfaceC56023RuT.BDJ().C3Y(c53860QhX.A01.value, enumC51000OiK.name(), c53860QhX.A02, c53860QhX.A03, string, strLocaleSafe, "");
                }
                this.A00++;
                this.A01++;
            } catch (Exception e) {
                String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("onLoadRetry: caught exception, reason=%s, loadEventInfo=%s, mediaLoadData=%s, trackFormat=%s, errorCode=%s, errorDomain=%s, errorMsg=%s, IOException=%s", strLocaleSafe, String.valueOf(c6o1), String.valueOf(c6o3), String.valueOf(c6o3.A05), c53860QhX.A00, c53860QhX.A01, c53860QhX.A02, iOExceptionA0H.getMessage());
                AbstractC116665e2.A00(this.A09, strLocaleSafe2, e, new Object[0]);
                InterfaceC162887jY interfaceC162887jY = C157817af.A02.A00;
                if (interfaceC162887jY != null) {
                    interfaceC162887jY.C3V(EnumC51121OkR.A0T.value, "HERO_SERVICE_ERROR", AbstractC10760Rg.A0Z("Hero2EventListener.", strLocaleSafe2), e, null);
                }
            }
        }
    }

    @Override // p000X.InterfaceC164977n4
    public /* synthetic */ void CUo(boolean z) {
    }

    @Override // p000X.InterfaceC116245dM
    public void Cb0(int i, long j) {
        long jA0C = Util.A0C(j);
        if (2 == i) {
            this.A09.DJe(jA0C);
        } else if (1 == i) {
            this.A09.DHa(jA0C);
        }
    }

    @Override // p000X.InterfaceC164757mi
    public void Ccm(C6O3 c6o3, C132726Lz c132726Lz, int i) {
    }
}
