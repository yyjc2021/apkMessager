package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.model.NuxFollowUpAction;

/* renamed from: X.Mts, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48108Mts {
    public Context A00;
    public FbUserSession A01;
    public MXM A02;
    public C32936FfS A03;

    public static void A00(FbUserSession fbUserSession, NuxFollowUpAction nuxFollowUpAction, C48108Mts c48108Mts, int i, int i2) {
        if (!nuxFollowUpAction.A01) {
            c48108Mts.A02.A00(nuxFollowUpAction);
            return;
        }
        C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(c48108Mts.A00);
        c37893HzjA0T.A03(i);
        c37893HzjA0T.A02(i2);
        c37893HzjA0T.A0D(new DialogInterfaceOnClickListenerC48741NQe(4, fbUserSession, nuxFollowUpAction, c48108Mts), 2132021612);
        DialogC37024HhJ dialogC37024HhJA00 = c37893HzjA0T.A00();
        dialogC37024HhJA00.setOnCancelListener(new NQU(5, fbUserSession, nuxFollowUpAction, c48108Mts));
        dialogC37024HhJA00.show();
    }
}
