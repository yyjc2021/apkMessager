package p000X;

import android.os.Handler;
import android.os.SystemClock;
import android.util.LruCache;
import android.view.Surface;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.HashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oi3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50983Oi3 implements InterfaceC56032Rue {
    public final /* synthetic */ C50905Ogl A00;

    public C50983Oi3(C50905Ogl c50905Ogl) {
        this.A00 = c50905Ogl;
    }

    public static C50905Ogl A00(C50983Oi3 c50983Oi3, Object obj) {
        C24750yX.A0G(obj, 0);
        return c50983Oi3.A00;
    }

    private final void A01(String str) {
        C50905Ogl c50905Ogl = this.A00;
        if (c50905Ogl.A0W.smartGcEnabled) {
            InterfaceC56087Rvc interfaceC56087Rvc = c50905Ogl.A0R;
            AbstractC103564sq.A02("GrootPlayer", AbstractC10760Rg.A0Z(str, ":Not as Bad time to do GC"), C18N.A1Z());
            interfaceC56087Rvc.notAsBadTimeToDoGc();
        }
    }

    private final void A02(String str) {
        int iBSA;
        C50905Ogl c50905Ogl = this.A00;
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD == null || !c50905Ogl.A0a.get() || (iBSA = c50993OiD.A02.BSA()) <= 0) {
            return;
        }
        c50993OiD.A01("clean up to start");
        InterfaceC22337Ajy interfaceC22337Ajy = c50993OiD.A01;
        interfaceC22337Ajy.Ahp();
        AbstractC103564sq.A02("GrootPlayerLogger", "PlayerId %d Start heartbeat for vid %s, reason: %s", AbstractC50864Ofz.A0s(interfaceC22337Ajy), c50993OiD.A04, str);
        Handler handler = c50993OiD.A00;
        handler.sendMessageDelayed(handler.obtainMessage(1, str), iBSA);
    }

    @Override // p000X.InterfaceC56032Rue
    public synchronized void Bq5(int i) {
        C50905Ogl c50905Ogl = this.A00;
        c50905Ogl.A0m += i;
        c50905Ogl.A0l++;
    }

    @Override // p000X.InterfaceC56032Rue
    public void BqF(C6PD c6pd) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bw5(String str, boolean z) {
        C50993OiD c50993OiD = A00(this, str).A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RunnableC54791RNj(c50993OiD));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bz2(List list) {
        A00(this, list).A0Q.Bz2(list);
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bzc(long j, String str, boolean z) {
        C50905Ogl c50905OglA00 = A00(this, str);
        if (z) {
            c50905OglA00.A0e.set(str);
            c50905OglA00.A0P.D6D(str);
            c50905OglA00.A0U.BiR(C50905Ogl.A00(c50905OglA00), "on_video_decoder_initialized");
            c50905OglA00.A03 = j;
        } else {
            c50905OglA00.A0d.set(str);
            c50905OglA00.A0P.CwO(str);
            c50905OglA00.A0U.BiR(C50905Ogl.A00(c50905OglA00), "on_audio_decoder_initialized");
            c50905OglA00.A00 = j;
        }
        c50905OglA00.A0Q.Bzd(str, z);
        C50993OiD c50993OiD = c50905OglA00.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RunnableC54792RNk(c50993OiD));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void C1s(C6PD c6pd, String str, List list, long j, boolean z) {
        AbstractC93754aD.A1K(c6pd, str);
        C50905Ogl c50905Ogl = this.A00;
        c50905Ogl.A0Q.C1t(c6pd, list, z);
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RunnableC54988RVv(c50993OiD, c6pd, str, list, (int) j, c50905Ogl.BN6(), c50905Ogl.AwS()));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void C29() {
        C50905Ogl c50905Ogl = this.A00;
        c50905Ogl.A0U.BiR(C50905Ogl.A00(c50905Ogl), "on_drawn_to_surface");
        c50905Ogl.A0Q.C29();
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RunnableC54793RNl(c50993OiD));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void C3Z(C53860QhX c53860QhX, String str, String str2, String str3, long j) {
        AbstractC93764aE.A0k(1, str, str2, str3);
        C50905Ogl c50905Ogl = this.A00;
        c50905Ogl.A0Q.C3a(c53860QhX, str2);
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RW3(c50993OiD, c53860QhX, str, str2, str3, j, (int) (c50905Ogl.A0B.A0W() ? AbstractC50864Ofz.A0d(r1).A0F : 0L), c50905Ogl.AwS()));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void C6f() {
        C50905Ogl.A0o.post(new RunnableC54787RNf(this.A00));
    }

    @Override // p000X.InterfaceC56032Rue
    public void C6v(String str, long j) {
        A00(this, str).A0Q.C6w(str);
    }

    @Override // p000X.InterfaceC56032Rue
    public void C93(String str, byte[] bArr, long j) {
        C24750yX.A0I(bArr, str);
        this.A00.A0Q.C93(str, bArr, j);
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C99(C53407QFy c53407QFy) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CAC(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBO(String str, long j, long j2, long j3, long j4) {
        C24750yX.A0G(str, 4);
        C50993OiD c50993OiD = this.A00.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RunnableC54973RVf(c50993OiD, str, j, j2, j3, j4));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBn(boolean z) {
        C50905Ogl c50905Ogl = this.A00;
        c50905Ogl.A0Q.CBn(z);
        c50905Ogl.A0G = z;
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RunnableC54794RNm(c50993OiD));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBo(String str, byte[] bArr, long j, long j2) {
        LruCache lruCache;
        C24750yX.A0I(bArr, str);
        if (!AbstractC93724aA.A00(490).equals(str) && str.length() > 0) {
            C50905Ogl c50905Ogl = this.A00;
            if (c50905Ogl.A0W.enableDeduplicateImfEmsgAtPlayer) {
                HashMap map = c50905Ogl.A0Y;
                if (map.containsKey(str) && (lruCache = (LruCache) map.get(str)) != null && lruCache.get(Long.valueOf(j)) != null) {
                    return;
                }
                if (!map.containsKey(str)) {
                    map.put(str, new LruCache(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
                }
                LruCache lruCache2 = (LruCache) map.get(str);
                if (lruCache2 != null) {
                    lruCache2.put(Long.valueOf(j), Long.valueOf(j2));
                }
                HashMap map2 = c50905Ogl.A0X;
                C52384PmQ c52384PmQ = new C52384PmQ();
                c52384PmQ.A00 = bArr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map2.put(str, c52384PmQ);
            }
        }
        this.A00.A0Q.CBo(str, bArr, j, j2);
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CBt(C52648Pqw c52648Pqw) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CFU(Object obj) {
        A00(this, obj).A0Q.CFU(obj);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CHB(byte[] bArr, long j) {
        C24750yX.A0G(bArr, 0);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CHI(byte[] bArr) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CJb(String str, String str2) {
        C50993OiD c50993OiD = this.A00.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RunnableC50998OiI(c50993OiD));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKU() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKY(QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str) {
        String str2;
        C24750yX.A0G(c6jp, 0);
        AbstractC93764aE.A0k(1, c6jq, c53860QhX, str);
        C50905Ogl c50905Ogl = this.A00;
        HeroPlayerSetting heroPlayerSetting = c50905Ogl.A0W;
        if (heroPlayerSetting.smartGcEnabled) {
            A01("onPlaybackError");
        }
        if (heroPlayerSetting.gen.enable_prioritize_codec_fallback_recovery && c53860QhX.A01 == EnumC51121OkR.A0D && c53860QhX.A00 == EnumC51000OiK.A0Y && (str2 = c53860QhX.A02) != null) {
            AbstractC18130li.A0V(str2, AbstractC93724aA.A00(262), false);
        }
        if (c50905Ogl.A0g && c50905Ogl.A0D != null) {
            c50905Ogl.A0c.addAndGet(1);
        }
        if (!heroPlayerSetting.gen.move_groot_error_state) {
            c50905Ogl.A0b.set(true);
        }
        C50905Ogl.A05(c50905Ogl, true);
        c50905Ogl.A0Q.CKZ(qxj, c53860QhX, c6jq, c6jp);
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            if (c50905Ogl.A0H) {
                C50993OiD.A00(c50993OiD, new RRV(c50993OiD, c53860QhX));
            } else {
                c50993OiD.A01("error");
                C50993OiD.A00(c50993OiD, new RunnableC54987RVu(c50993OiD, qxj, c53860QhX, c6jq, c6jp, str, c50905Ogl.A0G));
                if (heroPlayerSetting.gen.move_groot_error_state) {
                    c50905Ogl.A0b.set(true);
                }
            }
        }
        c50905Ogl.A0U.BiN(C50905Ogl.A00(c50905Ogl), c53860QhX.A02);
        c50905Ogl.A0H = false;
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKg(EnumC116725e8 enumC116725e8) {
        A00(this, enumC116725e8).A0Q.CKg(enumC116725e8);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKn(C6JP c6jp, float f, long j) {
        C24750yX.A0G(c6jp, 2);
        C50993OiD c50993OiD = this.A00.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RUt(c50993OiD, c6jp, f, j));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CLy(long j, String str) {
        C24750yX.A0G(str, 1);
        C50905Ogl c50905Ogl = this.A00;
        c50905Ogl.A0U.BiR(C50905Ogl.A00(c50905Ogl), "prepare_player_end");
        c50905Ogl.A0Q.CM4(str);
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RunnableC54796RNo(c50993OiD));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CM7() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CSj(long j, String str) {
        C50905Ogl c50905Ogl = this.A00;
        c50905Ogl.A0Q.CSl();
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RunnableC54795RNn(c50993OiD));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CVq(C6JQ c6jq, C6JP c6jp, String str, long j, boolean z, boolean z2) {
        C24750yX.A0I(c6jp, c6jq);
        C24750yX.A0G(str, 5);
        C50905Ogl c50905Ogl = this.A00;
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            if (c50905Ogl.A0W.cleanUpHeartbeatMessagesOnStall) {
                c50993OiD.A01("stalling");
            }
            C50993OiD.A00(c50993OiD, new RW4(c50993OiD, c6jq, c6jp, str, (int) c50905Ogl.A0B.A0E(), j, z, z2));
        }
        c50905Ogl.A0U.BiR(C50905Ogl.A00(c50905Ogl), "buffering_start");
        c50905Ogl.A0Q.CVr();
    }

    @Override // p000X.InterfaceC56032Rue
    public void CWy(C6JP c6jp, long j, long j2, boolean z, boolean z2, boolean z3) {
        C50905Ogl c50905OglA00 = A00(this, c6jp);
        c50905OglA00.A0Q.CWz();
        A02("buffering ends");
        C50993OiD c50993OiD = c50905OglA00.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RWA(c50993OiD, c50905OglA00.A0C, c6jp, (int) c50905OglA00.A0B.A0E(), j2, c50905OglA00.BN6(), c50905OglA00.AwS(), z, z2));
        }
        c50905OglA00.A0U.BiR(C50905Ogl.A00(c50905OglA00), "buffering_end");
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CX8(QXJ qxj) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CXM(boolean z) {
        this.A00.A0Q.CXM(z);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CaF(List list) {
        A00(this, list).A0Q.CaF(list);
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cb2(C53860QhX c53860QhX, C6PD c6pd, C6PD c6pd2, String str, String str2, List list, long j) {
        C24750yX.A0I(c6pd, c6pd2);
        C24750yX.A0G(str, 3);
        AbstractC93754aD.A1M(str2, c53860QhX);
        C50905Ogl c50905Ogl = this.A00;
        c50905Ogl.A0Q.Cb3(list);
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RW5(c50993OiD, c53860QhX, c6pd, c6pd2, str, str2, list, j));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdM(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, long j, boolean z) {
        boolean zA0V = C24750yX.A0V(c6jp, c6jq);
        C18O.A1M(str, 2, str3);
        C24750yX.A0G(str4, 7);
        C50905Ogl c50905Ogl = this.A00;
        if (c50905Ogl.A0W.smartGcEnabled) {
            A01("onVideoCancelled");
        }
        c50905Ogl.A0Q.CdL();
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RWE(c50993OiD, c6jq, c6jp, str, str2, str3, str4, (int) (SystemClock.elapsedRealtime() - c50905Ogl.A02), j, z, c50905Ogl.A0G));
        }
        C50905Ogl.A02(c50905Ogl, C50905Ogl.A00(c50905Ogl), str, j, SystemClock.elapsedRealtime() - c50905Ogl.A02);
        c50905Ogl.A0U.BiM(C50905Ogl.A00(c50905Ogl));
        C50905Ogl.A05(c50905Ogl, zA0V);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdT(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, boolean z, boolean z2) {
        AbstractC93764aE.A0k(0, c6jp, c6jq, qxj);
        AbstractC165617oR.A1U(num, 5, str3);
        C50905Ogl c50905Ogl = this.A00;
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            c50993OiD.A01("onCompletion");
            C50993OiD.A00(c50993OiD, new RW2(c50993OiD, qxj, c6jq, c6jp, num, str3, c50993OiD.A01.Apv(), z));
        }
        C50905Ogl.A05(c50905Ogl, true);
        InterfaceC56030Ruc interfaceC56030Ruc = c50905Ogl.A0Q;
        c6jp.A00();
        interfaceC56030Ruc.CdU();
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdY(String str, String str2) {
        C24750yX.A0I(str, str2);
        C50993OiD c50993OiD = this.A00.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RunnableC54797RNp(c50993OiD));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdf(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z) {
        AbstractC93764aE.A0k(0, c6jp, c6jq, qxj);
        AbstractC165617oR.A1U(num, 6, str3);
        C24750yX.A0G(str5, 11);
        if (z) {
            this.A00.A0Q.Cdg(j, z);
        }
        C50905Ogl c50905Ogl = this.A00;
        c50905Ogl.A01 = j2;
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            if (c50905Ogl.A0W.cleanUpHeartbeatMessagesOnPause) {
                c50993OiD.A01("paused");
            }
            int i = (int) j;
            C50993OiD.A00(c50993OiD, new RWI(c50993OiD, qxj, c6jq, c6jp, num, c50905Ogl.BHL(), c50905Ogl.BNd(), str3, str4, str5, c50993OiD.A01.Apv(), i, c50905Ogl.A0l > 0 ? ((int) c50905Ogl.A0m) / c50905Ogl.A0l : -1, c50905Ogl.A0l, j2, c50905Ogl.A0G));
        }
        C50905Ogl.A04(c50905Ogl, false);
        HandlerC50988Oi8 handlerC50988Oi8 = c50905Ogl.A08;
        if (handlerC50988Oi8 != null) {
            HandlerC50988Oi8.A00(handlerC50988Oi8);
            handlerC50988Oi8.removeMessages(2);
            handlerC50988Oi8.A03 = 0;
            handlerC50988Oi8.A01.set(EnumC51005OiP.A04);
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdm(C6JP c6jp) {
        C50905Ogl c50905Ogl = this.A00;
        C50993OiD c50993OiD = c50905Ogl.A0n;
        c50905Ogl.A02 = SystemClock.elapsedRealtime();
        if (c50993OiD != null) {
            if (c50905Ogl.A0W.smartGcEnabled) {
                InterfaceC56087Rvc interfaceC56087Rvc = c50905Ogl.A0R;
                AbstractC103564sq.A02("GrootPlayer", "onVideoRequestedPlaying:Bad time to do GC", C18N.A1Z());
                interfaceC56087Rvc.AAl();
            }
            int iA0E = (int) c50905Ogl.A0B.A0E();
            long jBN6 = c50905Ogl.BN6();
            long jAwS = c50905Ogl.AwS();
            String str = c50905Ogl.A0F;
            C24750yX.A0G(str, 4);
            C50993OiD.A00(c50993OiD, new RunnableC54974RVg(c50993OiD, c6jp, str, iA0E, jBN6, jAwS));
        }
        c50905Ogl.A0Q.Cdl();
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdn() {
        C50993OiD c50993OiD = this.A00.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RunnableC54798RNq(c50993OiD));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdo(int i, int i2, float f) {
        if (i == 0 && i2 == 0) {
            return;
        }
        C50905Ogl c50905Ogl = this.A00;
        if (c50905Ogl.A0O.A04) {
            C50905Ogl.A0o.post(new RunnableC54930RTj(c50905Ogl, i, i2));
        } else {
            c50905Ogl.A0E.Cdp(i, i2);
        }
        c50905Ogl.A0Q.Cdq(i, i2, f);
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RunnableC54799RNr(c50993OiD));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdw(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, boolean z2) {
        String string;
        AbstractC93754aD.A1L(c6jp, c6jq);
        AbstractC165617oR.A1V(str3, 6, str7);
        C50905Ogl c50905Ogl = this.A00;
        c6jp.A0M = c50905Ogl.A02;
        if (c50905Ogl.A0a.get() || c50905Ogl.A0W.enableGrootAlwaysSendPlayStarted) {
            c50905Ogl.A0Q.Cdx(c6jp, str5, str6, z);
        }
        C50993OiD c50993OiD = c50905Ogl.A0n;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - c50905Ogl.A02;
        if (c50993OiD != null) {
            int i = (int) c50905Ogl.A03;
            int i2 = (int) c50905Ogl.A00;
            String str8 = c50905Ogl.A0F;
            C24750yX.A0G(str8, 15);
            C50993OiD.A00(c50993OiD, new RWH(c50993OiD, c6jq, c6jp, str3, str4, str5, str6, str7, str8, (int) jElapsedRealtime, i, i2, j, z, z2));
        }
        C50905Ogl.A02(c50905Ogl, C50905Ogl.A00(c50905Ogl), str3, j, jElapsedRealtime);
        c50905Ogl.A0U.BiP(C50905Ogl.A00(c50905Ogl));
        HandlerC50988Oi8 handlerC50988Oi8 = c50905Ogl.A08;
        if (handlerC50988Oi8 != null) {
            handlerC50988Oi8.A03 = (int) c6jp.A00();
            handlerC50988Oi8.A01.set(EnumC51005OiP.A03);
            AbstractC50865Og0.A1L(handlerC50988Oi8);
        }
        A02("start playing");
        HeroPlayerSetting heroPlayerSetting = c50905Ogl.A0W;
        if (heroPlayerSetting.enabledViewManagementInGroot) {
            Surface surfaceAqd = c50905Ogl.A0E.Aqd();
            if (surfaceAqd == null || (string = Boolean.valueOf(surfaceAqd.isValid()).toString()) == null) {
                string = StrictModeDI.empty;
            }
            String strA0Z = AbstractC10760Rg.A0Z("SurfaceValid: ", string);
            C50918Oh0 c50918Oh0Aqe = c50905Ogl.A0E.Aqe();
            if (c50918Oh0Aqe != null) {
                c50918Oh0Aqe.A00("PLAY", strA0Z);
            }
            C50905Ogl.A04(c50905Ogl, true);
        }
        if (heroPlayerSetting.smartGcEnabled) {
            A01("onVideoStartedPlaying");
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdy(C6JP c6jp) {
        C24750yX.A0G(c6jp, 0);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CeX(boolean z, boolean z2) {
        C50990OiA c50990OiA = this.A00.A07;
        if (c50990OiA != null) {
            synchronized (c50990OiA) {
                if (c50990OiA.A02.enableBlackscreenDetector) {
                    c50990OiA.A04 = z ? SystemClock.elapsedRealtime() : -1L;
                }
            }
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cei(C53860QhX c53860QhX) {
        C50905Ogl c50905OglA00 = A00(this, c53860QhX);
        c50905OglA00.A0Q.Cei(c53860QhX);
        C50993OiD c50993OiD = c50905OglA00.A0n;
        if (c50993OiD != null) {
            C50993OiD.A00(c50993OiD, new RRV(c50993OiD, c53860QhX));
        }
    }
}
