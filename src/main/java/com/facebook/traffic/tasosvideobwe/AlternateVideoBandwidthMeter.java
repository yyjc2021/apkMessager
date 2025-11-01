package com.facebook.traffic.tasosvideobwe;

import android.os.Handler;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import p000X.C116035cz;
import p000X.C116045d2;
import p000X.C18P;
import p000X.C24750yX;
import p000X.InterfaceC161807hi;
import p000X.InterfaceC164157lg;
import p000X.InterfaceC165187nV;
import p000X.InterfaceC165427nw;
import p000X.InterfaceC55897Rrz;
import p000X.InterfaceC56114RwE;

/* loaded from: classes10.dex */
public final class AlternateVideoBandwidthMeter implements InterfaceC56114RwE {
    public final C116035cz clientBandwidthMeter;

    public AlternateVideoBandwidthMeter(InterfaceC165427nw interfaceC165427nw, AbrContextAwareConfiguration abrContextAwareConfiguration) {
        C18P.A1I(interfaceC165427nw, abrContextAwareConfiguration);
        this.clientBandwidthMeter = new C116035cz(interfaceC165427nw, abrContextAwareConfiguration);
    }

    @Override // p000X.C5Jz
    public void addEventListener(Handler handler, InterfaceC161807hi interfaceC161807hi) {
        C24750yX.A0I(handler, interfaceC161807hi);
    }

    @Override // p000X.InterfaceC56114RwE
    public int getAvailableSamples() {
        return this.clientBandwidthMeter.getAvailableSamples();
    }

    @Override // p000X.InterfaceC56114RwE
    public InterfaceC164157lg getBandwidthEstimate() {
        return this.clientBandwidthMeter.getBandwidthEstimate();
    }

    @Override // p000X.C5Jz
    public long getBitrateEstimate() {
        return this.clientBandwidthMeter.getBitrateEstimate();
    }

    @Override // p000X.InterfaceC56114RwE
    public C116045d2 getInbandBandwidthEstimate(String str, String str2) {
        C24750yX.A0G(str2, 1);
        return this.clientBandwidthMeter.getInbandBandwidthEstimate(str, str2);
    }

    public final long getLastResponseSizeInBytes() {
        return this.clientBandwidthMeter.A00();
    }

    public final long getLastResponseTTLBInMs() {
        return this.clientBandwidthMeter.A01();
    }

    public /* synthetic */ long getTimeToFirstByteEstimateUs() {
        return -9223372036854775807L;
    }

    @Override // p000X.C5Jz
    public InterfaceC165187nV getTransferListener() {
        return this.clientBandwidthMeter.A02;
    }

    @Override // p000X.C5Jz
    public void removeEventListener(InterfaceC161807hi interfaceC161807hi) {
        C24750yX.A0G(interfaceC161807hi, 0);
    }

    public final void setEventListener(InterfaceC161807hi interfaceC161807hi) {
        C24750yX.A0G(interfaceC161807hi, 0);
        this.clientBandwidthMeter.A01 = interfaceC161807hi;
    }

    @Override // p000X.C5Jz
    public /* bridge */ /* synthetic */ InterfaceC55897Rrz getTransferListener() {
        return this.clientBandwidthMeter.A02;
    }
}
