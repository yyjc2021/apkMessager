package p000X;

import android.os.Bundle;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.sync.analytics.FullRefreshReason;
import com.google.common.base.Preconditions;
import java.util.concurrent.ExecutorService;

/* renamed from: X.5RR */
/* loaded from: classes4.dex */
public final class C5RR extends GE1 {
    public C35261ff A00;
    public FbUserSession A01;
    public C49Y A02;
    public C0NH A03;
    public BlueServiceOperationFactory A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C101084nm A0B;
    public C35718Gzm A0C;
    public N2G A0D;
    public C35719Gzn A0E;
    public GC5 A0F;
    public C5R8 A0G;
    public C5R6 A0H;
    public C96554fg A0I;
    public C112885Qy A0J;
    public ExecutorService A0K;

    @Override // p000X.GE1
    public C47g A01(Bundle bundle, CallerContext callerContext) {
        N2G n2g = this.A0D;
        C1ER c1erA00 = C1EO.A00(bundle, this.A01, callerContext, this.A04, "ensure_sync", 1277555120);
        c1erA00.A0A = true;
        return n2g.A01(c1erA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0018  */
    @Override // p000X.GE1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A03(CallerContext callerContext, FullRefreshReason fullRefreshReason) {
        int i;
        String strA00 = ECE.A00(345);
        FLA fla = FullRefreshReason.A06.A00;
        FLA fla2 = fullRefreshReason.A00;
        if (fla != fla2) {
            i = FullRefreshReason.A05.A00 == fla2 ? 61 : 60;
        }
        if (FullRefreshReason.A03.A00 != fla2) {
            this.A0G.A01(i, 122);
        }
        C5R6 c5r6 = this.A0H;
        FbUserSession fbUserSession = this.A01;
        FLP flp = FLP.MESSAGES_QUEUE_TYPE;
        c5r6.A01(fullRefreshReason, flp);
        ((C70453Lb) this.A07.get()).A03(fullRefreshReason.A00.name(), -1L, fullRefreshReason.A01, "reportFullRefresh", true);
        this.A0B.A0E("doFullRefresh");
        String str = ((FbUserSessionImpl) fbUserSession).A02;
        H02 h02 = new H02(callerContext, this, fullRefreshReason);
        C5R7 c5r7 = (C5R7) this.A06.get();
        InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(this.A01, 0);
        C1DO c1do = C1DO.A0A;
        Long l = (Long) c5r7.A00(h02, C18N.A0A(c1do, interfaceC90164IoA0B, 36594792104528347L), C18N.A0A(c1do, C1CO.A08(), 36594792104462810L)).A00();
        if (l == null) {
            C18960nH.A0F(strA00, "Failed to fetch initial sequence id from the server. ");
            this.A0G.A01(i, 85);
            return OperationResult.A03(EnumC37701k2.API_ERROR, "Failed to fetch initial sequence id from the server. ");
        }
        long jLongValue = l.longValue();
        C32985Fgi c32985FgiA00 = ((C5R7) this.A06.get()).A00(new H01(this, str, jLongValue), C18N.A0A(c1do, C1CO.A0B(this.A01, 0), 36594792104331736L), C18N.A0A(c1do, C1CO.A08(), 36594792104266199L));
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(new C1Dq((C4DX) this.A02), new C30203ECw(this, c32985FgiA00, 7), "com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
        c28301DrA0N.Cm1();
        try {
            GKF gkf = (GKF) c32985FgiA00.A00();
            Preconditions.checkNotNull(gkf);
            if (!gkf.A04) {
                C18960nH.A0O(strA00, "Failed to create queue with sequenceId %d, entityFbid %s", l, str);
                this.A0G.A01(i, 85);
                return gkf.A02();
            }
            FYM fym = (FYM) gkf.A03;
            Preconditions.checkNotNull(fym);
            String str2 = fym.A01;
            if (str2 == null) {
                this.A03.DBI("messaging_sync_null_sync_token", AbstractC10760Rg.A0Z("null token, errorCode=", fym.A00));
            }
            if (fla == fla2) {
                this.A00.A01("NO_EXISTING_SYNC_TOKEN");
            }
            C35718Gzm c35718Gzm = this.A0C;
            c35718Gzm.A01.A03(AbstractC101554oX.A08, str2);
            c35718Gzm.A03.A01(jLongValue);
            c35718Gzm.D0X(C18P.A0D(this.A0J.A00));
            c35718Gzm.D57(FullRefreshReason.A04, false);
            this.A0I.A02(GDR.A00(flp, str), gkf.A00);
            this.A0K.execute(new HD8(callerContext, this));
            C5R8 c5r8 = this.A0G;
            c5r8.A01(i, MinidumpReader.MODULE_FULL_SIZE);
            c5r8.A01(i, 84);
            return OperationResult.A00;
        } finally {
            if (c28301DrA0N.BaV()) {
                c28301DrA0N.DGl();
            }
        }
    }

    @Override // p000X.GE1
    public void A04(CallerContext callerContext, long j, boolean z) {
        C101084nm c101084nm = this.A0B;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("succeed: ");
        sbA0k.append(z);
        sbA0k.append(", lastSeqId: ");
        sbA0k.append(j);
        c101084nm.A0B(null, "get_diffs", AnonymousClass001.A0Z(callerContext, ", ", sbA0k));
        C141546jk c141546jk = (C141546jk) this.A0A.get();
        synchronized (c141546jk) {
            long jA00 = C273418w.A00(c141546jk.A02);
            c141546jk.A00 = jA00;
            C48c c48cA0A = C273418w.A0A(c141546jk.A01);
            c48cA0A.CkB(C141546jk.A03, jA00);
            c48cA0A.commit();
        }
    }
}
