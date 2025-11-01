package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.HCx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36055HCx implements Runnable {
    public static final String __redex_internal_original_name = "SendFailureNotifier$1";
    public final /* synthetic */ Message A00;
    public final /* synthetic */ GKY A01;

    public RunnableC36055HCx(Message message, GKY gky) {
        this.A01 = gky;
        this.A00 = message;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zEquals;
        Message message;
        C28051Cd c28051Cd;
        Integer num;
        GKY gky = this.A01;
        if (gky.A04.A0C == EnumC82853sp.A02) {
            message = this.A00;
            c28051Cd = C1DM.A2I;
            if (GKY.A01(gky, c28051Cd)) {
                return;
            } else {
                num = C0RG.A01;
            }
        } else {
            if (gky.A02.A0I()) {
                C81243pv c81243pvCfH = null;
                try {
                    c81243pvCfH = gky.A0E.CfH();
                    zEquals = AbstractC57659Ssg.A00(C0RG.A00).equals("");
                    c81243pvCfH.A07();
                } catch (Throwable th) {
                    if (c81243pvCfH != null) {
                        c81243pvCfH.A07();
                    }
                    throw th;
                }
            } else {
                zEquals = false;
            }
            message = this.A00;
            if (zEquals) {
                c28051Cd = C1DM.A2H;
                if (GKY.A01(gky, c28051Cd)) {
                    return;
                } else {
                    num = C0RG.A0C;
                }
            } else {
                if (System.currentTimeMillis() - message.A05 <= 10800000) {
                    return;
                }
                c28051Cd = C1DM.A2J;
                if (GKY.A01(gky, c28051Cd)) {
                    return;
                } else {
                    num = C0RG.A0N;
                }
            }
        }
        GKY.A00(message, gky, c28051Cd, num);
    }
}
