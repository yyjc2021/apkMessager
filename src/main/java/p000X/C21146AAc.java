package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import java.util.Iterator;

/* renamed from: X.AAc, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21146AAc implements InterfaceC44421KwP {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C175468Ha A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C21146AAc(C175468Ha c175468Ha, Integer num, String str, String str2, long j) {
        this.A01 = c175468Ha;
        this.A03 = str;
        this.A02 = num;
        this.A04 = str2;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC44421KwP
    public void CCN(String str, Throwable th) {
        long j = this.A00;
        C175468Ha c175468Ha = this.A01;
        C273418w.A0G(c175468Ha.A0F);
        VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
        if (videoEffectCommunicationApiA00 != null) {
            videoEffectCommunicationApiA00.setGroupEffectStatus(Long.valueOf(j), 4);
        }
        Iterator it = c175468Ha.A0K.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // p000X.InterfaceC44421KwP
    public void CCq(EffectItem effectItem) {
        C24750yX.A0G(effectItem, 0);
        C175468Ha c175468Ha = this.A01;
        AbstractC93754aD.A0I(c175468Ha.A0E).post(new AV2(c175468Ha, effectItem, this.A02, this.A03, this.A04));
    }
}
