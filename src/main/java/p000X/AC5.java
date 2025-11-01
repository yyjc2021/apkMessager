package p000X;

import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationSharedEffectInfo;
import com.facebook.user.model.User;

/* loaded from: classes5.dex */
public final class AC5 implements InterfaceC75793dd {
    public final /* synthetic */ C201189gd A00;
    public final /* synthetic */ EffectItem A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public AC5(C201189gd c201189gd, EffectItem effectItem, String str, String str2, boolean z, boolean z2) {
        this.A00 = c201189gd;
        this.A01 = effectItem;
        this.A03 = str;
        this.A02 = str2;
        this.A04 = z;
        this.A05 = z2;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        C273418w.A0G(this.A00.A04);
        VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
        if (videoEffectCommunicationApiA00 != null) {
            EffectItem effectItem = this.A01;
            String str = ((BaseItem) effectItem).A09;
            C24750yX.A0F(str);
            videoEffectCommunicationApiA00.sendGroupEffect(new VideoEffectCommunicationSharedEffectInfo(Long.parseLong(str), effectItem.A03(), String.valueOf(((BaseItem) effectItem).A02), this.A03, user != null ? user.A0a.firstName : null, this.A02, false, this.A04, this.A05, 1, null));
        }
    }
}
