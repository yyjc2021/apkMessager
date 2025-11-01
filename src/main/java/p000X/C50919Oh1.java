package p000X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oh1, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50919Oh1 implements InterfaceC165067nH {
    public final WeakReference A00;

    public C50919Oh1(C118835ih c118835ih) {
        this.A00 = AbstractC93734aB.A1C(c118835ih);
    }

    public static C118835ih A00(C50919Oh1 c50919Oh1) {
        return (C118835ih) c50919Oh1.A00.get();
    }

    public static C118835ih A01(C50919Oh1 c50919Oh1) {
        return (C118835ih) c50919Oh1.A00.get();
    }

    @Override // p000X.InterfaceC165067nH
    public void Bq5(int i) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            AtomicLong atomicLong = C118835ih.A0h;
            c118835ihA01.A0I.Bq5(i);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void BqF(C6PD c6pd) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            AtomicLong atomicLong = C118835ih.A0h;
            if (c6pd != null) {
                C118835ih.A0A(c118835ihA01, "onAudioInputFormatChanged Channels: %d, SampleRate: %d", AnonymousClass001.A1a(Integer.valueOf(c6pd.audioChannels), c6pd.audioSamplingRate));
            }
            c118835ihA01.A0I.BqF(c6pd);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void BsD(C6JQ c6jq, C6JP c6jp, boolean z) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A07(c118835ihA01, c6jp, false);
            C118835ih.A0A(c118835ihA01, "onBufferingStarted", new Object[0]);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean zA1S = AbstractC93754aD.A1S(((jElapsedRealtime - c118835ihA01.A0Z) > c118835ihA01.A08.stallFromSeekThresholdMs ? 1 : ((jElapsedRealtime - c118835ihA01.A0Z) == c118835ihA01.A08.stallFromSeekThresholdMs ? 0 : -1)));
            long j = c118835ihA01.A01;
            long j2 = j != -1 ? jElapsedRealtime - j : -1L;
            C50914Ogu c50914Ogu = c118835ihA01.A02;
            if (c50914Ogu != null && C50914Ogu.A0I(c50914Ogu, c6jq, 1)) {
                C50914Ogu.A08(c50914Ogu, c6jq, c6jp);
            }
            c118835ihA01.A0I.CVq(c6jq, c6jp, c118835ihA01.A09, j2, z, zA1S);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void BsE(C6JP c6jp, boolean z) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A07(c118835ihA01, c6jp, z);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void BtN(C6JP c6jp, String str, String str2, String str3, String str4, long j, boolean z) {
        CL4(c6jp);
        C118835ih c118835ihA00 = A00(this);
        if (c118835ihA00 != null) {
            C118835ih.A0A(c118835ihA00, "onCancelled", C18N.A1Z());
            C50914Ogu c50914Ogu = c118835ihA00.A02;
            if (c50914Ogu != null) {
                C6JQ c6jqA0c = AbstractC50864Ofz.A0c(c118835ihA00);
                C18P.A1I(c6jqA0c, str4);
                if (c50914Ogu.A0E.mEnableMoveOffListenerDispatcher) {
                    C50914Ogu.A09(c50914Ogu, c6jqA0c, c6jp, str4);
                }
            }
            c118835ihA00.A0I.CdM((C6JQ) c118835ihA00.A0O.get(), c6jp, str, str2, str3, str4, j, z);
            c118835ihA00.A05.A01("onCancelled");
            c118835ihA00.A03.BgI(AbstractC165617oR.A0v(c118835ihA00), c118835ihA00.A0W, String.valueOf(C50950OhW.A01(c118835ihA00.A0H)));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Bw5(String str, boolean z) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            AtomicLong atomicLong = C118835ih.A0h;
            C118835ih.A0A(c118835ihA01, "onCodecInitStart name: %s, isVideo %s", str, Boolean.valueOf(z));
            c118835ihA01.A0I.Bw5(str, z);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Bwm(C6JP c6jp, String str, String str2, String str3, boolean z) {
        C118835ih c118835ihA00 = A00(this);
        if (c118835ihA00 != null) {
            C118835ih.A07(c118835ihA00, c6jp, false);
            C118835ih.A0A(c118835ihA00, "onCompletion", new Object[0]);
            QXJ qxjA01 = C118835ih.A01(c118835ihA00);
            Integer numA00 = AbstractC132046Ji.A00(c6jp.A0e);
            if (c6jp.A01()) {
                c6jp.A0h = false;
                c6jp.A0N = -1L;
                c6jp.A0O = -1L;
            }
            C50914Ogu c50914Ogu = c118835ihA00.A02;
            if (c50914Ogu != null) {
                C6JQ c6jqA0c = AbstractC50864Ofz.A0c(c118835ihA00);
                boolean z2 = c118835ihA00.A0b;
                C18O.A1L(c6jqA0c, 1, str3);
                if (c50914Ogu.A0E.mEnableMoveOffListenerDispatcher) {
                    C50914Ogu.A0C(c50914Ogu, c6jqA0c, c6jp, str3, z2);
                }
            }
            c118835ihA00.A0I.CdT(qxjA01, (C6JQ) c118835ihA00.A0O.get(), c6jp, numA00, str, str2, str3, z, c118835ihA00.A0b);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Bz2(List list) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "onCues", C18N.A1Z());
            c118835ihA01.A0I.Bz2(list);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Bzc(long j, String str, boolean z) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            AtomicLong atomicLong = C118835ih.A0h;
            C118835ih.A0A(c118835ihA01, "onDecoderInitialized name: %s, isVideo %s, duration: %d", str, Boolean.valueOf(z), Long.valueOf(j));
            c118835ihA01.A0I.Bzc(j, str, z);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C1p(C6PD c6pd, String str, List list, boolean z) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            AtomicLong atomicLong = C118835ih.A0h;
            long jA0E = c118835ihA01.A0E();
            if (c6pd != null) {
                C118835ih.A0A(c118835ihA01, "onDownStreamFormatChanged Format: %s, bitrate: %d kbps, w: %d, h: %d", c6pd.mimeType, Integer.valueOf(c6pd.bitrate / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), Integer.valueOf(c6pd.width), Integer.valueOf(c6pd.height));
            }
            C118835ih.A0A(c118835ihA01, "onDownStreamFormatChanged customQualities: %s", list != null ? TextUtils.join(", ", list) : "<none>");
            C50914Ogu c50914Ogu = c118835ihA01.A02;
            if (c50914Ogu != null && c6pd != null && C50914Ogu.A0I(c50914Ogu, str, 1)) {
                C50914Ogu.A0D(c50914Ogu, c6pd, str);
            }
            c118835ihA01.A0I.C1s(c6pd, str, list, jA0E, z);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C29() {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "onDrawnToSurface", C18N.A1Z());
            c118835ihA01.A0I.C29();
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C2o(String str, String str2) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            AtomicLong atomicLong = C118835ih.A0h;
            c118835ihA01.A0I.CdY(str, str2);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C3R(String str, String str2, String str3, String str4, String str5) {
        EnumC51121OkR enumC51121OkRValueOf;
        EnumC51000OiK enumC51000OiKValueOf;
        C118835ih c118835ihA00 = A00(this);
        if (c118835ihA00 != null) {
            try {
                enumC51121OkRValueOf = EnumC51121OkR.valueOf(str);
            } catch (IllegalArgumentException | NullPointerException unused) {
                enumC51121OkRValueOf = EnumC51121OkR.A0Z;
            }
            try {
                enumC51000OiKValueOf = EnumC51000OiK.valueOf(str2);
            } catch (IllegalArgumentException | NullPointerException unused2) {
                enumC51000OiKValueOf = EnumC51000OiK.A1Z;
            }
            C118835ih.A0A(c118835ihA00, "onError", C18N.A1Z());
            if (enumC51000OiKValueOf == EnumC51000OiK.A1C) {
                AbstractC50863Ofy.A1I(c118835ihA00.A0F, c118835ihA00, new String[]{enumC51121OkRValueOf.name(), "RESPONSE_CODE_410", str3, str4, str5}, 17);
            } else {
                QXJ qxjA01 = c118835ihA00.A08.logStallOnPauseOnError ? C118835ih.A01(c118835ihA00) : null;
                C50914Ogu c50914Ogu = c118835ihA00.A02;
                if (c50914Ogu != null) {
                    c50914Ogu.A0M(new C53860QhX(enumC51000OiKValueOf, enumC51121OkRValueOf, str3, str4), AbstractC50864Ofz.A0c(c118835ihA00), AbstractC50864Ofz.A0d(c118835ihA00), str5);
                }
                c118835ihA00.A0I.CKY(qxjA01, new C53860QhX(enumC51000OiKValueOf, enumC51121OkRValueOf, str3, str4), (C6JQ) c118835ihA00.A0O.get(), (C6JP) c118835ihA00.A0P.get(), str5);
                c118835ihA00.A05.A01("onError");
            }
            c118835ihA00.A03.BgJ(AbstractC165617oR.A0v(c118835ihA00), c118835ihA00.A0W, String.valueOf(C50950OhW.A01(c118835ihA00.A0H)));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C3Y(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        EnumC51121OkR enumC51121OkRValueOf;
        EnumC51000OiK enumC51000OiKValueOf;
        C118835ih c118835ihA00 = A00(this);
        if (c118835ihA00 != null) {
            try {
                enumC51121OkRValueOf = EnumC51121OkR.valueOf(str);
            } catch (IllegalArgumentException | NullPointerException unused) {
                enumC51121OkRValueOf = EnumC51121OkR.A0Z;
            }
            try {
                enumC51000OiKValueOf = EnumC51000OiK.valueOf(str2);
            } catch (IllegalArgumentException | NullPointerException unused2) {
                enumC51000OiKValueOf = EnumC51000OiK.A1Z;
            }
            AtomicLong atomicLong = C118835ih.A0h;
            long jA0E = c118835ihA00.A0E();
            C118835ih.A0A(c118835ihA00, "onErrorRecoveryAttempt reason: %s", str6);
            C50914Ogu c50914Ogu = c118835ihA00.A02;
            if (c50914Ogu != null) {
                C53860QhX c53860QhX = new C53860QhX(enumC51000OiKValueOf, enumC51121OkRValueOf, str3, str4);
                if (C50914Ogu.A0I(c50914Ogu, str7, 1)) {
                    Pie pie = Pie.UNKNOWN;
                    C9ZU c9zu = C9ZU.UNKNOWN;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C50914Ogu.A04(pie, c9zu, c50914Ogu, c53860QhX, str7, null);
                }
            }
            c118835ihA00.A0I.C3Z(new C53860QhX(enumC51000OiKValueOf, enumC51121OkRValueOf, str3, str4), str5, str6, str7, jA0E);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C6v(String str, long j) {
        C118835ih c118835ih = (C118835ih) this.A00.get();
        if (c118835ih != null) {
            AtomicLong atomicLong = C118835ih.A0h;
            c118835ih.A0I.C6v(str, j);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C93(String str, byte[] bArr, long j) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "onImfEventEmsgReceived", C18N.A1Z());
            c118835ihA01.A0I.C93(str, bArr, j);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C9A(String str, Map map) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            try {
                EnumC51121OkR.valueOf(str);
            } catch (IllegalArgumentException | NullPointerException unused) {
            }
            C118835ih.A0A(c118835ihA01, "onInfo", C18N.A1Z());
            C50921Oh3 c50921Oh3 = c118835ihA01.A0I;
            C53407QFy c53407QFy = new C53407QFy();
            c53407QFy.A00 = map;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c50921Oh3.C99(c53407QFy);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CBO(String str, long j, long j2, long j3, long j4) {
        C118835ih c118835ihA00 = A00(this);
        if (c118835ihA00 != null) {
            C118835ih.A0A(c118835ihA00, "onLatencyJump", C18N.A1Z());
            c118835ihA00.A01 = SystemClock.elapsedRealtime();
            c118835ihA00.A09 = str;
            c118835ihA00.A0I.CBO(str, j, j2, j3, j4);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CBn(boolean z) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "onLiveBroadcastInterruptStatusChanged", C18N.A1Z());
            C50914Ogu c50914Ogu = c118835ihA01.A02;
            if (c50914Ogu != null && c50914Ogu.A0E.mEnableMoveOffListenerDispatcher) {
                C6Jh c6Jh = new C6Jh();
                c6Jh.A03(AbstractC93724aA.A00(369), Boolean.valueOf(z));
                c50914Ogu.A0K(c6Jh);
            }
            c118835ihA01.A0I.CBn(z);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CBp(String str, byte[] bArr, long j) {
        C118835ih c118835ihA00 = A00(this);
        if (c118835ihA00 != null) {
            C118835ih.A0A(c118835ihA00, "onLiveEmsg", C18N.A1Z());
            c118835ihA00.A0I.CBo(str, bArr, j, 0L);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CBr(C6JQ c6jq) {
        int i;
        C50921Oh3 c50921Oh3;
        boolean z;
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            AtomicLong atomicLong = C118835ih.A0h;
            C118835ih c118835ih = c118835ihA01.A0H.A0E;
            AtomicReference atomicReference = c118835ih.A0O;
            synchronized (atomicReference) {
                C6JQ c6jq2 = (C6JQ) atomicReference.get();
                TreeMap treeMap = c118835ih.A0N;
                if (treeMap.isEmpty() || (i = c6jq.A00) != c6jq2.A00) {
                    Long lValueOf = Long.valueOf(c6jq.A09);
                    i = c6jq.A00;
                    AnonymousClass001.A1E(lValueOf, treeMap, i);
                }
                if (c6jq2.A09 <= c6jq.A09) {
                    atomicReference.set(c6jq);
                }
                int i2 = c118835ih.A08.staleManifestThreshold;
                int i3 = c6jq2.A00;
                if (i3 < i2 && i >= i2) {
                    c50921Oh3 = c118835ih.A0I;
                    z = true;
                } else if (i3 >= i2 && i < i2) {
                    c50921Oh3 = c118835ih.A0I;
                    z = false;
                }
                c50921Oh3.CXM(z);
            }
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CBt(C52648Pqw c52648Pqw) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            AtomicLong atomicLong = C118835ih.A0h;
            synchronized (c118835ihA01.A0J) {
                c118835ihA01.A0A.add(c52648Pqw);
            }
            synchronized (c118835ihA01.A0L) {
                C50914Ogu c50914Ogu = c118835ihA01.A02;
                if (c50914Ogu != null && C50914Ogu.A0I(c50914Ogu, c52648Pqw, 0)) {
                    c50914Ogu.A0F.offer(c52648Pqw);
                }
            }
            c118835ihA01.A0I.CBt(c52648Pqw);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CFU(Object obj) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "onMetadataMsg", C18N.A1Z());
            c118835ihA01.A0I.CFU(obj);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CHB(byte[] bArr, long j) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "onNewAudioData", C18N.A1Z());
            c118835ihA01.A0I.CHB(bArr, j);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CHI(byte[] bArr) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "onNewPCMBuffer", C18N.A1Z());
            c118835ihA01.A0I.CHI(bArr);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CJU(C6JP c6jp, String str, String str2, String str3, String str4, String str5, long j, boolean z) {
        C118835ih c118835ihA00 = A00(this);
        if (c118835ihA00 != null) {
            AtomicLong atomicLong = C118835ih.A0h;
            HeroPlayerSetting heroPlayerSetting = c118835ihA00.A08;
            long jA00 = heroPlayerSetting.logPausedSeekPositionBeforeSettingState ? c6jp.A00() : 0L;
            C118835ih.A07(c118835ihA00, c6jp, false);
            if (!heroPlayerSetting.logPausedSeekPositionBeforeSettingState) {
                jA00 = c6jp.A00();
            }
            C118835ih.A0A(c118835ihA00, "onPaused", new Object[0]);
            C50950OhW c50950OhW = c118835ihA00.A0H;
            c50950OhW.A0C = true;
            QXJ qxjA01 = C118835ih.A01(c118835ihA00);
            C50914Ogu c50914Ogu = c118835ihA00.A02;
            if (c50914Ogu != null) {
                C6JQ c6jq = (C6JQ) c118835ihA00.A0O.get();
                C18O.A1L(c6jq, 1, str5);
                if (c50914Ogu.A0E.mEnableMoveOffListenerDispatcher) {
                    C50914Ogu.A0B(c50914Ogu, c6jq, c6jp, str5, jA00);
                }
            }
            c118835ihA00.A0I.Cdf(qxjA01, (C6JQ) c118835ihA00.A0O.get(), c6jp, AbstractC132046Ji.A00(c6jp.A0e), str, str2, str3, str4, str5, jA00, j, z);
            c118835ihA00.A05.A01("onPaused");
            c118835ihA00.A03.BgK(AbstractC165617oR.A0v(c118835ihA00), c118835ihA00.A0W, String.valueOf(C50950OhW.A01(c50950OhW)));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CJb(String str, String str2) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            AtomicLong atomicLong = C118835ih.A0h;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            c118835ihA01.A04.BiR(str, str2);
            c118835ihA01.A0I.CJb(str, str2);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CKU() {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "onPlaybackAboutToFinish", C18N.A1Z());
            c118835ihA01.A0I.CKU();
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CKg(EnumC116725e8 enumC116725e8) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "onPlaybackPositionReached", C18N.A1Z());
            c118835ihA01.A0I.CKg(enumC116725e8);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CKm(float f) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "onPlaybackSpeedChanged", C18N.A1Z());
            long jA0E = c118835ihA01.A0E();
            C50914Ogu c50914Ogu = c118835ihA01.A02;
            if (c50914Ogu != null && c50914Ogu.A0E.mEnableMoveOffListenerDispatcher) {
                C6Jh c6Jh = new C6Jh();
                c6Jh.A04("playback_speed", Double.valueOf(f));
                c50914Ogu.A0K(c6Jh);
            }
            c118835ihA01.A0I.CKn(AbstractC50864Ofz.A0d(c118835ihA01), f, jA0E);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CL4(C6JP c6jp) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A07(c118835ihA01, c6jp, false);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CM2(C6JP c6jp, String str) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A07(c118835ihA01, c6jp, false);
            long jA00 = c6jp.A00();
            C118835ih.A0A(c118835ihA01, "onPrepared", new Object[0]);
            c118835ihA01.A0I.CLy(jA00, str);
            c118835ihA01.A05.A01("onPrepared");
            c118835ihA01.A03.BgL(AbstractC165617oR.A0v(c118835ihA01), c118835ihA01.A0W, String.valueOf(C50950OhW.A01(c118835ihA01.A0H)));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void COn(boolean z, boolean z2) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 == null || !c118835ihA01.A0W()) {
            return;
        }
        Object[] objArr = {z ? "evicted" : "released"};
        if (c118835ihA01.A0B) {
            C118835ih.A0A(c118835ihA01, "Service player was %s", objArr);
        }
        AbstractC50863Ofy.A1I(c118835ihA01.A0F, c118835ihA01, new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2)}, 12);
    }

    @Override // p000X.InterfaceC165067nH
    public void CSk(C6JP c6jp, String str, long j) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A07(c118835ihA01, c6jp, false);
            C118835ih.A0A(c118835ihA01, "onSeeking", new Object[0]);
            C50914Ogu c50914Ogu = c118835ihA01.A02;
            if (c50914Ogu != null && C50914Ogu.A0I(c50914Ogu, str, 1)) {
                C50914Ogu.A0G(c50914Ogu, str);
            }
            c118835ihA01.A0I.CSj(j, str);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CTe(long j) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "setRebindServicePlayerListener: message not sent to internal player", C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CWE(C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, boolean z2) {
        C118835ih c118835ihA00 = A00(this);
        if (c118835ihA00 != null) {
            C118835ih.A07(c118835ihA00, c6jp, false);
            C118835ih.A0A(c118835ihA00, "onStartedPlaying", new Object[0]);
            C50950OhW c50950OhW = c118835ihA00.A0H;
            c50950OhW.A0D = false;
            C50914Ogu c50914Ogu = c118835ihA00.A02;
            if (c50914Ogu != null) {
                C6JQ c6jqA0c = AbstractC50864Ofz.A0c(c118835ihA00);
                if (C50914Ogu.A0I(c50914Ogu, c6jqA0c, 1)) {
                    C50914Ogu.A0A(c50914Ogu, c6jqA0c, c6jp, str4);
                }
            }
            c118835ihA00.A0I.Cdw((C6JQ) c118835ihA00.A0O.get(), c6jp, str, str2, str3, str4, str5, str6, str7, j, z, z2);
            c118835ihA00.A05.A01("onStartedPlaying");
            c118835ihA00.A03.BgM(AbstractC165617oR.A0v(c118835ihA00), c118835ihA00.A0W, String.valueOf(C50950OhW.A01(c50950OhW)));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CX6() {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "onStopped", C18N.A1Z());
            c118835ihA01.A0I.CX8(C118835ih.A01(c118835ihA01));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CaF(List list) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            C118835ih.A0A(c118835ihA01, "onWarn", C18N.A1Z());
            c118835ihA01.A0I.CaF(list);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Cb4(C6PD c6pd, C6PD c6pd2, String str, String str2, String str3, String str4, String str5, String str6, List list) {
        EnumC51121OkR enumC51121OkRValueOf;
        EnumC51000OiK enumC51000OiKValueOf;
        C118835ih c118835ihA00 = A00(this);
        if (c118835ihA00 != null) {
            try {
                enumC51121OkRValueOf = EnumC51121OkR.valueOf(str3);
            } catch (IllegalArgumentException | NullPointerException unused) {
                enumC51121OkRValueOf = EnumC51121OkR.A0Z;
            }
            try {
                enumC51000OiKValueOf = EnumC51000OiK.valueOf(str4);
            } catch (IllegalArgumentException | NullPointerException unused2) {
                enumC51000OiKValueOf = EnumC51000OiK.A1Z;
            }
            AtomicLong atomicLong = C118835ih.A0h;
            long jA0E = c118835ihA00.A0E();
            if (c6pd != null && c6pd2 != null) {
                C118835ih.A0A(c118835ihA00, "onTrackSelectionFallback MimeType: %s, QualityLabel: %s, nextQualityLabel: %s, reason: %s, error: %s", c6pd.mimeType, c6pd.fbQualityLabel, c6pd2.fbQualityLabel, str2, str5);
            }
            C118835ih.A0A(c118835ihA00, "onTrackSelectionFallback customQualities: %s", list != null ? TextUtils.join(", ", list) : "<none>");
            c118835ihA00.A0I.Cb2(new C53860QhX(enumC51000OiKValueOf, enumC51121OkRValueOf, str5, str6), c6pd, c6pd2, str, str2, list, jA0E);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Cdo(int i, int i2, float f) {
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            AtomicLong atomicLong = C118835ih.A0h;
            C118835ih.A0A(c118835ihA01, "onVideoSizeChanged: w=%d, h=%d", AbstractC44813L6s.A1b(i, i2));
            C50914Ogu c50914Ogu = c118835ihA01.A02;
            if (c50914Ogu != null && c50914Ogu.A0E.mEnableMoveOffListenerDispatcher) {
                C6Jh c6Jh = new C6Jh();
                c6Jh.A06("video_width", C18N.A0l(i));
                c6Jh.A06("video_height", C18N.A0l(i2));
                c50914Ogu.A0K(c6Jh);
            }
            c118835ihA01.A0I.Cdo(i, i2, f);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Cej(String str, String str2, String str3) {
        EnumC51121OkR enumC51121OkRValueOf;
        EnumC51000OiK enumC51000OiKValueOf;
        C118835ih c118835ihA01 = A01(this);
        if (c118835ihA01 != null) {
            try {
                enumC51121OkRValueOf = EnumC51121OkR.valueOf(str);
            } catch (IllegalArgumentException | NullPointerException unused) {
                enumC51121OkRValueOf = EnumC51121OkR.A0Z;
            }
            try {
                enumC51000OiKValueOf = EnumC51000OiK.valueOf(str2);
            } catch (IllegalArgumentException | NullPointerException unused2) {
                enumC51000OiKValueOf = EnumC51000OiK.A1Z;
            }
            C118835ih.A05(c118835ihA01, enumC51000OiKValueOf, enumC51121OkRValueOf, str3);
        }
    }
}
