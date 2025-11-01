package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class AS7 implements Runnable {
    public static final String __redex_internal_original_name = "SidebarPresenter$mediaStreamSharedStateListener$2$1$onStreamStarted$1$1";
    public final /* synthetic */ C207909tq A00;
    public final /* synthetic */ C197389Rl A01;

    public AS7(C207909tq c207909tq, C197389Rl c197389Rl) {
        this.A01 = c197389Rl;
        this.A00 = c207909tq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C197389Rl c197389Rl = this.A01;
        if (AbstractC165627oS.A0O(c197389Rl.A0L).A0D()) {
            this.A00.A01.add(AbstractC165627oS.A0O(c197389Rl.A0L).A01);
            C197389Rl.A02(C92Q.A03.A01(), c197389Rl);
        }
        if (AbstractC165627oS.A0O(c197389Rl.A0L).A0C()) {
            EffectItem effectItem = AbstractC165627oS.A0O(c197389Rl.A0L).A00;
            if (effectItem == null || !effectItem.A04()) {
                C197389Rl.A02(C92Q.A04.A01(), c197389Rl);
            } else {
                if (((A2B) C273418w.A0D(AbstractC165627oS.A0f(c197389Rl.A0D).A0G)).A0G) {
                    this.A00.A00 = ((A2B) C273418w.A0D(AbstractC165627oS.A0f(c197389Rl.A0D).A0G)).A08;
                    ((A2B) C273418w.A0D(AbstractC165627oS.A0f(c197389Rl.A0D).A0G)).A03(null);
                }
                AbstractC165627oS.A0f(c197389Rl.A0D).A07();
            }
            this.A00.A01.add(effectItem);
        }
        if (AbstractC165627oS.A0O(c197389Rl.A0L).A0E()) {
            this.A00.A01.add(AbstractC165627oS.A0O(c197389Rl.A0L).A06);
            C197389Rl.A02(C92Q.A05.A01(), c197389Rl);
        }
        AbstractC165627oS.A0h(c197389Rl.A0N).A0I(C8JC.A08);
        C197389Rl.A05(c197389Rl, C18N.A0g());
    }
}
