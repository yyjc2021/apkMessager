package p000X;

import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class DLV implements InterfaceC22102Afk {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C2JG A02;

    @NeverInline
    public DLV(C2JG c2jg, C2JG c2jg2, C2JG c2jg3) {
        this.A00 = c2jg;
        this.A02 = c2jg2;
        this.A01 = c2jg3;
    }

    @Override // p000X.InterfaceC22102Afk
    public void CLA(ArrayList arrayList) {
        this.A01.A03(arrayList);
    }

    @Override // p000X.InterfaceC22102Afk
    public void CT5(AvatarAudioMessagePose avatarAudioMessagePose, boolean z) {
        this.A00.A03(avatarAudioMessagePose);
        this.A02.A01();
    }
}
