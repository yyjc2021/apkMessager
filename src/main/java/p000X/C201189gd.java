package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;

/* renamed from: X.9gd */
/* loaded from: classes5.dex */
public final class C201189gd {
    public FbUserSession A00;
    public C21136A9s A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C206299qV A05;
    public Long A06;

    public final void A00(Integer num) {
        if (this.A06 != null && num != C0RG.A15) {
            C273418w.A0G(this.A04);
            VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
            if (videoEffectCommunicationApiA00 != null) {
                videoEffectCommunicationApiA00.setGroupEffectStatus(this.A06, 5);
            }
        }
        C273418w.A0G(this.A04);
        VideoEffectCommunicationApi videoEffectCommunicationApiA002 = C209919ym.A00();
        if (videoEffectCommunicationApiA002 != null) {
            videoEffectCommunicationApiA002.multipeerStopListening();
        }
        C21136A9s c21136A9s = this.A01;
        if (c21136A9s != null) {
            c21136A9s.A01.clear();
            c21136A9s.A00.clear();
        }
        this.A06 = null;
        this.A01 = null;
    }
}
