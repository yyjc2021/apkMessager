package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class ARW implements Runnable {
    public static final String __redex_internal_original_name = "EffectSharedStateImpl$mediaStreamSharedStateListener$2$1$onStreamStarted$1$1";
    public final /* synthetic */ C8Hn A00;
    public final /* synthetic */ C8HU A01;

    public ARW(C8Hn c8Hn, C8HU c8hu) {
        this.A01 = c8hu;
        this.A00 = c8Hn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8HU c8hu = this.A01;
        if (c8hu.A0D()) {
            this.A00.A00.add(c8hu.A01);
            C8HU.A01(c8hu, C92Q.A03.A01());
        }
        if (c8hu.A0C()) {
            EffectItem effectItem = c8hu.A00;
            C8HU.A01(c8hu, C92Q.A04.A01());
            this.A00.A00.add(effectItem);
        }
        if (c8hu.A0E()) {
            this.A00.A00.add(c8hu.A06);
            C8HU.A01(c8hu, C92Q.A05.A01());
        }
    }
}
