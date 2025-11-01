package p000X;

/* renamed from: X.Df9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28686Df9 implements Runnable {
    public static final String __redex_internal_original_name = "BKBloksComponentsVideoBinderUtil$VideoEventSubscriber$createRichVideoPlayerRecurringTask$1$onPlaybackTimeUpdated$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ CFT A01;

    public RunnableC28686Df9(CFT cft, int i) {
        this.A01 = cft;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CFT cft = this.A01;
        HTZ htz = cft.A05;
        C118825ig c118825ig = cft.A04;
        Integer numValueOf = Integer.valueOf(this.A00);
        InterfaceC44543KyP interfaceC44543KyP = cft.A06;
        if (interfaceC44543KyP != null) {
            C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(numValueOf);
            c36443HSzA0k.A03(c118825ig);
            AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0k, interfaceC44543KyP);
        }
    }
}
