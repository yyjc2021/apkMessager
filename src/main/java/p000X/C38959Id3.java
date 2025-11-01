package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.Id3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38959Id3 extends N3y {
    public SettableFuture A00;
    public Boolean A01 = null;
    public Context A02;
    public P2pPaymentData A03;
    public ListenableFuture A04;
    public final NjN A05;
    public final Executor A06;

    public C38959Id3() {
        NjN njN = (NjN) C272118f.A01(132068);
        Executor executorA17 = ECH.A17();
        this.A05 = njN;
        this.A06 = executorA17;
    }

    public static void A00(C38959Id3 c38959Id3, Boolean bool) {
        if (bool.booleanValue()) {
            c38959Id3.A00.set(AnonymousClass001.A0K());
            return;
        }
        C37893Hzj c37893Hzj = new C37893Hzj(c38959Id3.A02);
        c37893Hzj.A03(2132030275);
        c37893Hzj.A02(2132030234);
        c37893Hzj.A0C(false);
        c37893Hzj.A0D(DialogInterfaceOnClickListenerC42096JvP.A00(c38959Id3, 27), 2132021612);
        c37893Hzj.A00().show();
    }

    @Override // p000X.N3y
    public ListenableFuture A0E(FbUserSession fbUserSession) {
        if (this.A03.A06.size() != 1) {
            return new C1FJ(true);
        }
        this.A00 = C18N.A0f();
        Boolean bool = this.A01;
        if (bool != null) {
            A00(this, bool);
        } else {
            NjN njN = this.A05;
            ImmutableList immutableList = this.A03.A06;
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                builderA0x.add((Object) ((User) it.next()).A17);
            }
            String strConcat = immutableList.toString().concat(Boolean.toString(true));
            if (!AbstractC85763z2.A02(njN.A02) || !strConcat.equals(njN.A03)) {
                njN.A03 = strConcat;
                C64352vo c64352voA00 = C64352vo.A00(95);
                c64352voA00.A06("allow_exception", true);
                ImmutableList immutableListBuild = builderA0x.build();
                String strA00 = C18M.A00(253);
                C24750yX.A0G(immutableListBuild, 0);
                c64352voA00.A04(immutableListBuild, strA00);
                njN.A02 = ECG.A0A(fbUserSession, C84793wt.A00(c64352voA00));
            }
            C2AH c2ahA01 = C2AA.A01(new C30351EJj(njN, immutableList, 10), njN.A02);
            this.A04 = c2ahA01;
            C1E6.A0E(new KJI(fbUserSession, this, 12), c2ahA01, this.A06);
        }
        return this.A00;
    }

    @Override // p000X.N3y
    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        super.A00 = true;
        this.A02 = context;
        this.A03 = p2pPaymentData;
        if (bundle == null || !bundle.containsKey("KEY_P2P_SEND_ELIGIBILITY_RESULT")) {
            return;
        }
        this.A01 = Boolean.valueOf(bundle.getBoolean("KEY_P2P_SEND_ELIGIBILITY_RESULT"));
    }

    @Override // p000X.N3y
    public void A0H(P2pPaymentData p2pPaymentData) {
        this.A03 = p2pPaymentData;
    }
}
