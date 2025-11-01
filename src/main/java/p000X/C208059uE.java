package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;

/* renamed from: X.9uE */
/* loaded from: classes5.dex */
public final class C208059uE {
    public FbUserSession A00;
    public C21137A9t A01;
    public AbstractC1919993c A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C1917191o A06;
    public Long A07;

    public static final void A00(C208059uE c208059uE) {
        C273418w.A0G(c208059uE.A05);
        VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
        if (videoEffectCommunicationApiA00 != null) {
            videoEffectCommunicationApiA00.participantModuleReset();
        }
        C21137A9t c21137A9t = c208059uE.A01;
        if (c21137A9t != null) {
            c21137A9t.A00 = null;
            c21137A9t.A02.clear();
            c21137A9t.A01 = C17700kr.A00;
        }
        c208059uE.A01 = null;
    }
}
