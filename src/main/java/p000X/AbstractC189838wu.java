package p000X;

import com.facebook.rtc.fbwebrtc.overlayconfig.mobileconfigoverlayconfig.MobileConfigOverlayConfigLayer;
import com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface;

/* renamed from: X.8wu */
/* loaded from: classes5.dex */
public abstract class AbstractC189838wu implements OverlayConfigLayerInterface {
    public int[] cachedConfig;

    private int[] getNonCachedValues() {
        int i;
        Long[] lArr = AbstractC177058Qv.A01;
        int[] iArr = new int[5549];
        int i2 = 0;
        do {
            Long l = lArr[i2];
            if (l != null) {
                MobileConfigOverlayConfigLayer mobileConfigOverlayConfigLayer = (MobileConfigOverlayConfigLayer) this;
                long jFetchMC = mobileConfigOverlayConfigLayer.fetchMC(l.longValue());
                InterfaceC21887Ac6 interfaceC21887Ac6 = mobileConfigOverlayConfigLayer._reporter;
                i = (int) jFetchMC;
                if (i != jFetchMC) {
                    if (interfaceC21887Ac6 != null) {
                        String strA0W = AbstractC10760Rg.A0W("Value out of range: ", jFetchMC);
                        C24750yX.A0G(strA0W, 1);
                        C273418w.A06(((C177038Qt) interfaceC21887Ac6).A00.errorReporter$delegate).DBR("MobileConfigOverlayConfigUtils", strA0W);
                    }
                    i = -1;
                }
            } else {
                i = -1;
            }
            iArr[i2] = i;
            i2++;
        } while (i2 < 5549);
        return iArr;
    }

    public final long fetchMC(C28471Ev c28471Ev) {
        return ((MobileConfigOverlayConfigLayer) this).fetchMC(c28471Ev.A00);
    }

    public abstract long fetchMC(Long l);

    @Override // com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface
    public int getLayerSource() {
        return AbstractC177278Rx.A00(C0RG.A0C);
    }

    public abstract InterfaceC21887Ac6 getReporter();

    public abstract String getSoftErrorCategory();

    @Override // com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface
    public int[] getUpdatedValues() {
        return getNonCachedValues();
    }

    @Override // com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface
    public synchronized int[] getValues() {
        int[] nonCachedValues;
        nonCachedValues = this.cachedConfig;
        if (nonCachedValues == null) {
            nonCachedValues = getNonCachedValues();
            this.cachedConfig = nonCachedValues;
        }
        return nonCachedValues;
    }

    @Override // com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface
    public void logExposure(int i) {
        Long l = AbstractC177058Qv.A01[i];
        if (l != null) {
            logMCExposure(l);
            return;
        }
        String strA0V = AbstractC10760Rg.A0V("Invalid id for logExposureForIds: ", i);
        C177038Qt c177038Qt = (C177038Qt) ((MobileConfigOverlayConfigLayer) this)._reporter;
        C24750yX.A0G(strA0V, 1);
        C273418w.A06(c177038Qt.A00.errorReporter$delegate).DBR(MobileConfigOverlayConfigLayer.SOFTERROR_CATEGORY, strA0V);
    }

    public abstract void logMCExposure(Long l);
}
