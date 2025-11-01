package org.webrtc.legacy;

import android.media.MediaFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC50864Ofz;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class ExtendedSettings {
    public final HashMap mIntegerSettings = AnonymousClass001.A0w();
    public boolean mIsResolutionOverriden = false;

    public boolean GetOverrideResolution() {
        return this.mIsResolutionOverriden;
    }

    public void SetDecodeOrder(boolean z) {
        this.mIntegerSettings.put("vendor.qti-ext-dec-picture-order.enable", Integer.valueOf(z ? 1 : 0));
    }

    public void SetDecoderInputBufferSize(int i) {
        AnonymousClass001.A1E("vendor.qti-ext-dec-custom-bufferSize.value", this.mIntegerSettings, i);
    }

    public void SetKeyFrameSizePreset(int i) {
        AnonymousClass001.A1E("vendor.qti-ext-enc-iframe-size.iframesize", this.mIntegerSettings, i);
    }

    public void SetOverrideResolution(boolean z) {
        this.mIsResolutionOverriden = z;
    }

    public void applySettingsTo(MediaFormat mediaFormat) {
        Iterator itA10 = AnonymousClass001.A10(this.mIntegerSettings);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            mediaFormat.setInteger(AnonymousClass001.A0j(entryA13), AbstractC50864Ofz.A0F(entryA13));
        }
    }
}
