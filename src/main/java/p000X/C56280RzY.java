package p000X;

import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.RzY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56280RzY {
    public boolean A00 = true;
    public final HTL A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final AbstractC56291Rzj A04;
    public final Queue A05;

    public C56280RzY() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.A05 = linkedBlockingQueue;
        this.A04 = new C56305Rzx(linkedBlockingQueue);
        this.A01 = AbstractC36435HSq.A0s(254);
        this.A03 = C271918d.A00(66216);
        this.A02 = C273518x.A00(131089);
    }

    public static void A00(C56280RzY c56280RzY) {
        STT stt = new STT(c56280RzY.A04);
        S01 s01 = AbstractC56306Rzy.A03;
        if (s01 == null) {
            throw AnonymousClass001.A0R("scheduler is null");
        }
        C56284Rzc c56284Rzc = new C56284Rzc(new C56283Rzb(stt, s01), new C56282Rza(c56280RzY), C0RG.A00);
        C56286Rze c56286Rze = new C56286Rze(c56280RzY);
        TEL tel = S0I.A01;
        new C56285Rzd(c56284Rzc, c56286Rze, S0I.A00, tel, tel).A00(new C56289Rzh(new C56287Rzf(c56280RzY)));
    }
}
