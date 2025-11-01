package com.facebook.cameracore.mediapipeline.services.multipeer.implementation;

import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import p000X.C201189gd;
import p000X.C209919ym;
import p000X.C21136A9s;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.Rk0;

/* loaded from: classes5.dex */
public final class MultipeerServiceDelegateBridge {
    public Rk0 delegate;

    public final void sendBinaryMessage(String str, byte[] bArr, boolean z) {
        Rk0 rk0 = this.delegate;
        if (rk0 != null) {
            boolean zBooleanValue = Boolean.valueOf(z).booleanValue();
            C24750yX.A0I(str, bArr);
            C201189gd c201189gd = ((C21136A9s) rk0).A02;
            if (c201189gd.A06 != null) {
                C273418w.A0G(c201189gd.A04);
                VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
                if (videoEffectCommunicationApiA00 != null) {
                    videoEffectCommunicationApiA00.sendMultipeerBinaryMessage(str, bArr, zBooleanValue);
                }
            }
        }
    }

    public final void sendMessage(String str, String str2, boolean z) {
        Rk0 rk0 = this.delegate;
        if (rk0 != null) {
            C24750yX.A0I(str, str2);
            C201189gd c201189gd = ((C21136A9s) rk0).A02;
            if (c201189gd.A06 != null) {
                C273418w.A0G(c201189gd.A04);
                VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
                if (videoEffectCommunicationApiA00 != null) {
                    videoEffectCommunicationApiA00.sendMultipeerMessage(str, str2, z);
                }
            }
        }
    }

    public final void setBinaryMessageTopicHandler(String str, Object obj) {
        Rk0 rk0 = this.delegate;
        if (rk0 != null) {
            C24750yX.A0I(str, obj);
            ((C21136A9s) rk0).A00.put(str, obj);
        }
    }

    public final void setTopicHandler(String str, Object obj) {
        Rk0 rk0 = this.delegate;
        if (rk0 != null) {
            C24750yX.A0I(str, obj);
            ((C21136A9s) rk0).A01.put(str, obj);
        }
    }
}
