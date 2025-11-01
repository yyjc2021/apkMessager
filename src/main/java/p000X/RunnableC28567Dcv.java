package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.ondevicenudity.odml.inferencing.MessengerNudityProtectionODMLInferencing;

/* renamed from: X.Dcv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28567Dcv implements Runnable {
    public static final String __redex_internal_original_name = "OnDeviceNudityInferencingWorker";
    public FbUserSession A00;
    public C2D2 A01;
    public String A02;

    @Override // java.lang.Runnable
    public void run() {
        C2D2 c2d2;
        C4LQ c4lq;
        try {
            try {
                c2d2 = this.A01;
                c4lq = (C4LQ) c2d2.A09();
            } catch (Exception e) {
                C18960nH.A0H(__redex_internal_original_name, "Error running on device nudity inference", e);
            }
            if (c4lq == null) {
                c2d2.close();
                return;
            }
            C03G c03gA0x = AbstractC22352AkD.A0x();
            if (c4lq instanceof C2D5) {
                c03gA0x.element = ((C2D5) c4lq).A04;
            }
            if (c03gA0x.element != null) {
                AbstractC102924rJ.A00(C0AR.A00, new C22471AmB(new MessengerNudityProtectionODMLInferencing(this.A00), c03gA0x, this, null, 17));
            }
        } finally {
            C2D2.A04(this.A01);
        }
    }
}
