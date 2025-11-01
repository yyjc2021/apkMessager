package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.6Jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132086Jm implements InterfaceC165067nH {
    public volatile InterfaceC165067nH A00;
    public volatile InterfaceC56023RuT A01;

    @Override // p000X.InterfaceC165067nH
    public void Bq5(int i) {
        try {
            this.A00.Bq5(i);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onAudioDataSummaryUpdated callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void BqF(C6PD c6pd) {
        try {
            this.A00.BqF(c6pd);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send audio input format change", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void BsD(C6JQ c6jq, C6JP c6jp, boolean z) {
        try {
            this.A00.BsD(c6jq, c6jp, z);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onBufferingStarted(isPlaying = %s) callback", e, AbstractC93744aC.A1a(c6jp.A0k));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void BsE(C6JP c6jp, boolean z) {
        try {
            this.A00.BsE(c6jp, z);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onBufferingStopped(isPlaying = %s) callback", e, AbstractC93744aC.A1a(c6jp.A0k));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void BtN(C6JP c6jp, String str, String str2, String str3, String str4, long j, boolean z) {
        try {
            this.A00.BtN(c6jp, str, str2, str3, str4, j, z);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed send onCancelled() callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Bw5(String str, boolean z) {
        try {
            this.A00.Bw5(str, z);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send codec init start callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Bwm(C6JP c6jp, String str, String str2, String str3, boolean z) {
        try {
            this.A00.Bwm(c6jp, str, str2, str3, z);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onCompletion(isPlaying = %s) callback", e, AbstractC93744aC.A1a(c6jp.A0k));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Bz2(List list) {
        try {
            this.A00.Bz2(list);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed send onCues(list = %s) callback", e, list);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Bzc(long j, String str, boolean z) {
        try {
            this.A00.Bzc(j, str, z);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send decoder initialized callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C1p(C6PD c6pd, String str, List list, boolean z) {
        try {
            this.A00.C1p(c6pd, str, list, z);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed send onDownstreamFormatChanged() callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C29() {
        try {
            this.A00.C29();
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onDrawnToSurface callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C2o(String str, String str2) {
        try {
            this.A00.C2o(str, str2);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed send onEncodedFrameDataReceived() callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C3R(String str, String str2, String str3, String str4, String str5) {
        try {
            this.A00.C3R(str, str2, str3, str4, str5);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onError(errorCode = %s) callback", e, str2);
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C3Y(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        try {
            this.A00.C3Y(str, str2, str3, str4, str5, str6, str7);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed send onErrorRecoveryAttempt() callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void C6v(String str, long j) {
        this.A00.C6v(str, j);
    }

    @Override // p000X.InterfaceC165067nH
    public void C93(String str, byte[] bArr, long j) {
        try {
            this.A00.C93(str, bArr, j);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onImfEventEmsgReceived callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public /* synthetic */ void C9A(String str, Map map) {
    }

    @Override // p000X.InterfaceC165067nH
    public void CBO(String str, long j, long j2, long j3, long j4) {
        try {
            this.A00.CBO(str, j, j2, j3, j4);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onLatencyJump callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CBn(boolean z) {
        try {
            this.A00.CBn(z);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onLiveInterrupt callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CBp(String str, byte[] bArr, long j) {
        try {
            this.A00.CBp(str, bArr, j);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onliveEmsg callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CBr(C6JQ c6jq) {
        try {
            this.A00.CBr(c6jq);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send live state update", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CBt(C52648Pqw c52648Pqw) {
        try {
            this.A00.CBt(c52648Pqw);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onLiveTraceFrameEvent callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CFU(Object obj) {
        try {
            this.A00.CFU(obj);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onMetadataMsg callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CHB(byte[] bArr, long j) {
        try {
            this.A00.CHB(bArr, j);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onNewAudioData callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CHI(byte[] bArr) {
        try {
            this.A00.CHI(bArr);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onNewPCMBuffer callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CJU(C6JP c6jp, String str, String str2, String str3, String str4, String str5, long j, boolean z) {
        try {
            this.A00.CJU(c6jp, str, str2, str3, str4, str5, j, z);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onPaused(isPlaying = %s) callback", e, AbstractC93744aC.A1a(c6jp.A0k));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CJb(String str, String str2) {
        this.A00.CJb(str, str2);
    }

    @Override // p000X.InterfaceC165067nH
    public void CKU() {
        try {
            this.A00.CKU();
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onPlaybackAboutToFinish callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CKg(EnumC116725e8 enumC116725e8) {
        try {
            this.A00.CKg(enumC116725e8);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onPlaybackPositionReached callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CKm(float f) {
        try {
            this.A00.CKm(f);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onLiveTraceFrameEvent callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CL4(C6JP c6jp) {
        try {
            this.A00.CL4(c6jp);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onPlayerStateUpdate(isPlaying = %s) callback", e, AbstractC93744aC.A1a(c6jp.A0k));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CM2(C6JP c6jp, String str) {
        try {
            this.A00.CM2(c6jp, str);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onPrepared callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void COn(boolean z, boolean z2) {
        try {
            this.A00.COn(z, z2);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onRelease(isEvicted = %s) callback", e, AbstractC93744aC.A1a(z));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CSk(C6JP c6jp, String str, long j) {
        try {
            this.A00.CSk(c6jp, str, j);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onSeeking callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CTe(long j) {
        try {
            this.A00.CTe(j);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed send onServicePlayerListenerDetached() callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CWE(C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, boolean z2) {
        try {
            this.A00.CWE(c6jp, str, str2, str3, str4, str5, str6, str7, j, z, z2);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onStartedPlaying(isPlaying = %s) callback", e, AbstractC93744aC.A1a(c6jp.A0k));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void CX6() {
        this.A00.CX6();
    }

    @Override // p000X.InterfaceC165067nH
    public void CaF(List list) {
        try {
            this.A00.CaF(list);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send gaps changed callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Cb4(C6PD c6pd, C6PD c6pd2, String str, String str2, String str3, String str4, String str5, String str6, List list) {
        try {
            this.A00.Cb4(c6pd, c6pd2, str, str2, str3, str4, str5, str6, list);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed send onTrackSelectionFallback() callback", e, C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Cdo(int i, int i2, float f) {
        try {
            this.A00.Cdo(i, i2, f);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onVideoSizeChanged(width = %d, height = %d) callback", e, AnonymousClass001.A1a(Integer.valueOf(i), i2));
        }
    }

    @Override // p000X.InterfaceC165067nH
    public void Cej(String str, String str2, String str3) {
        try {
            this.A00.Cej(str, str2, str3);
        } catch (IllegalStateException e) {
            AbstractC116665e2.A00(this.A01, "Failed to send onWarn callback", e, C18N.A1Z());
        }
    }
}
