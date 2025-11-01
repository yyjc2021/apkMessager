package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageCard;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.HEc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36086HEc implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerUploadStatusController$updateView$2$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MontageCard A01;
    public final /* synthetic */ C30311EHq A02;
    public final /* synthetic */ String A03;

    public RunnableC36086HEc(Context context, MontageCard montageCard, C30311EHq c30311EHq, String str) {
        this.A02 = c30311EHq;
        this.A01 = montageCard;
        this.A00 = context;
        this.A03 = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        C30311EHq c30311EHq = this.A02;
        C30344EJb c30344EJb = (C30344EJb) C273418w.A0D(c30311EHq.A06);
        C868442g c868442g = c30311EHq.A0B;
        FbUserSession fbUserSession = c30311EHq.A04;
        ThreadKey threadKeyA00 = c868442g.A00(fbUserSession);
        MontageCard montageCard = this.A01;
        Context context = this.A00;
        C24750yX.A0F(context);
        if (c30344EJb.A00(fbUserSession, threadKeyA00, montageCard) == C0RG.A01) {
            EHM ehm = c30311EHq.A00;
            if (ehm != null) {
                ehm.A00();
                return;
            }
            return;
        }
        G9d g9d = (G9d) C273418w.A0D(c30311EHq.A08);
        C24750yX.A0F(context);
        C1F6 c1f6A17 = ECF.A17();
        c1f6A17.A08(this.A03);
        ImmutableSet immutableSetBuild = c1f6A17.build();
        C24750yX.A0C(immutableSetBuild);
        g9d.A00(context, fbUserSession, immutableSetBuild);
        EHM ehm2 = c30311EHq.A00;
        if (ehm2 != null) {
            ehm2.A01();
        }
    }
}
