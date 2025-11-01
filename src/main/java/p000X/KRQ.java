package p000X;

/* loaded from: classes8.dex */
public final class KRQ implements Runnable {
    public static final String __redex_internal_original_name = "KeyRepeaterTouchListener$1";
    public final /* synthetic */ ViewOnTouchListenerC42245K0c A00;

    public KRQ(ViewOnTouchListenerC42245K0c viewOnTouchListenerC42245K0c) {
        this.A00 = viewOnTouchListenerC42245K0c;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewOnTouchListenerC42245K0c viewOnTouchListenerC42245K0c = this.A00;
        C40612JLd c40612JLd = viewOnTouchListenerC42245K0c.A00;
        if (c40612JLd != null) {
            C39224Ijo.A01(c40612JLd.A00);
        }
        viewOnTouchListenerC42245K0c.A01.postDelayed(this, 100L);
    }
}
