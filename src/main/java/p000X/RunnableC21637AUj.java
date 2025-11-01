package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.EffectImplementation;

/* renamed from: X.AUj, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21637AUj implements Runnable {
    public static final String __redex_internal_original_name = "EffectImplementation$remoteEffectSharedStateListener$1$onPeerSharedMultipeerEffect$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ EffectImplementation A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public RunnableC21637AUj(EffectImplementation effectImplementation, String str, String str2, long j) {
        this.A01 = effectImplementation;
        this.A00 = j;
        this.A03 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((C175468Ha) C273418w.A0D(this.A01.A0C)).A03(this.A00, this.A03, C0RG.A1G, this.A02);
    }
}
