package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.EffectImplementation;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;

/* loaded from: classes5.dex */
public final class AV2 implements Runnable {
    public static final String __redex_internal_original_name = "RemoteEffectSharedStateImpl$downloadAndApplyPeerSharedEffect$1$1$onLoadSuccess$1";
    public final /* synthetic */ C175468Ha A00;
    public final /* synthetic */ EffectItem A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public AV2(C175468Ha c175468Ha, EffectItem effectItem, Integer num, String str, String str2) {
        this.A00 = c175468Ha;
        this.A01 = effectItem;
        this.A03 = str;
        this.A02 = num;
        this.A04 = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0015  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        C175468Ha c175468Ha = this.A00;
        C8HU c8huA0O = AbstractC165627oS.A0O(c175468Ha.A06);
        EffectItem effectItem = this.A01;
        String str = this.A03;
        if (str != null) {
            z = str.length() == 0;
        }
        c8huA0O.A0B(effectItem, !z);
        Integer num = this.A02;
        String str2 = this.A04;
        C175468Ha.A01(c175468Ha, effectItem, num, str, str2);
        for (C9a7 c9a7 : c175468Ha.A0K) {
            if (c9a7 instanceof C1919192j) {
                EffectImplementation effectImplementation = ((C1919192j) c9a7).A00;
                if (((C41753Jmy) C273418w.A0D(effectImplementation.A0B)).A03(effectItem)) {
                    EffectImplementation.A01(effectImplementation, EffectImplementation.A00(effectImplementation, str2));
                }
            } else if (c9a7 instanceof C8HZ) {
                C8HY c8hy = ((C8HZ) c9a7).A00;
                if (((C41753Jmy) C273418w.A0D(c8hy.A05)).A03(effectItem) && str2 != null) {
                    C273418w.A0G(c8hy.A08);
                    VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
                    if (videoEffectCommunicationApiA00 != null) {
                        videoEffectCommunicationApiA00.setGroupEffectStatus(AbstractC165617oR.A0k(effectItem), 4);
                    }
                }
            }
        }
    }
}
