package p000X;

/* loaded from: classes11.dex */
public final class TtT implements Runnable {
    public static final String __redex_internal_original_name = "MessageListSectionsItemAnimator$itemAnimatorFinishedRunnable$1";
    public final /* synthetic */ C56451S8b A00;

    public TtT(C56451S8b c56451S8b) {
        this.A00 = c56451S8b;
    }

    @Override // java.lang.Runnable
    public void run() {
        C56451S8b c56451S8b = this.A00;
        c56451S8b.A03.removeCallbacks(this);
        c56451S8b.A02 = false;
        C134476Sv c134476Sv = c56451S8b.A05;
        if (c134476Sv.A0V) {
            c134476Sv.A0V = false;
            c134476Sv.A0N.postOnAnimation(c134476Sv.A0s);
        }
    }
}
