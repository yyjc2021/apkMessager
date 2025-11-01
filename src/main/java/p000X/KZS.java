package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.art.EffectItem;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class KZS implements Runnable {
    public static final String __redex_internal_original_name = "MontageEffectController$applyMaskEffect$1$onEffectLoadSuccess$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ KD5 A02;
    public final /* synthetic */ EffectItem A03;
    public final /* synthetic */ C209529xi A04;
    public final /* synthetic */ boolean A05;

    public KZS(FbUserSession fbUserSession, KD5 kd5, EffectItem effectItem, C209529xi c209529xi, int i, boolean z) {
        this.A05 = z;
        this.A02 = kd5;
        this.A04 = c209529xi;
        this.A03 = effectItem;
        this.A00 = i;
        this.A01 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        boolean z = this.A05;
        KD5 kd5 = this.A02;
        QMT qmt = kd5.A09;
        C209529xi c209529xi = this.A04;
        EffectItem effectItem = this.A03;
        if (z) {
            C42349K4c c42349K4c = qmt.A00;
            CallerContext callerContext = C42349K4c.A1j;
            C53779Qay c53779Qay = c42349K4c.A1I;
            if (c53779Qay != null) {
                c53779Qay.A06(effectItem, c209529xi);
                C53779Qay c53779Qay2 = c42349K4c.A1I;
                C42349K4c.A0Q(c42349K4c, c53779Qay2.A0B, c53779Qay2.A0D);
            }
        } else {
            qmt.A00(effectItem, c209529xi, this.A00);
        }
        C41883Jr4 c41883Jr4 = (C41883Jr4) C273418w.A0D(kd5.A05);
        C42349K4c c42349K4c2 = kd5.A08.A00;
        CallerContext callerContext2 = C42349K4c.A1j;
        String str = c42349K4c2.A1b;
        if (str == null || C18P.A1Z(c41883Jr4.A03)) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41883Jr4.A02), C18M.A00(1832));
        if (c62112rgA0A.isSampled()) {
            AbstractC36437HSs.A1O(c62112rgA0A, str);
        }
    }
}
