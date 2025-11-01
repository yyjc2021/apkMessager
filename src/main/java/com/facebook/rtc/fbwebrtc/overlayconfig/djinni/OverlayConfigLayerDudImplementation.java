package com.facebook.rtc.fbwebrtc.overlayconfig.djinni;

import com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface;
import java.util.Arrays;
import p000X.AbstractC177278Rx;
import p000X.C0RG;

/* loaded from: classes5.dex */
public final class OverlayConfigLayerDudImplementation implements OverlayConfigLayerInterface {
    public int fillValue;
    public final int[] mlayerArray;

    public OverlayConfigLayerDudImplementation(int i) {
        this.fillValue = i;
        int[] iArr = new int[5549];
        this.mlayerArray = iArr;
        Arrays.fill(iArr, i);
    }

    public boolean equals(Object obj) {
        return (obj instanceof OverlayConfigLayerDudImplementation) && this.fillValue == ((OverlayConfigLayerDudImplementation) obj).fillValue;
    }

    @Override // com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface
    public int getLayerSource() {
        return AbstractC177278Rx.A00(C0RG.A0j);
    }

    @Override // com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface
    public /* synthetic */ int[] getUpdatedValues() {
        return new int[0];
    }

    @Override // com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface
    public int[] getValues() {
        return this.mlayerArray;
    }

    public int hashCode() {
        return 527 + this.fillValue;
    }

    @Override // com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface
    public void logExposure(int i) {
    }
}
