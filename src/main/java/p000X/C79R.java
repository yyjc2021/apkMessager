package p000X;

import com.facebook.broadcastflow.mca.MailboxBroadcastFlowJNI;
import com.facebook.fbmessagingsharewithyou.mca.MailboxFBMessagingShareWithYouJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.search.mca.MailboxSearchJNI;
import com.facebook.shim.mca.MailboxShimJNI;

/* renamed from: X.79R, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C79R implements MailboxFeature.DbConnectionResolutionCallback {

    /* renamed from: $t */
    public final int f390$t;
    public final Object A00;

    public C79R(Object obj, int i) {
        this.f390$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    @Override // com.facebook.msys.mca.MailboxFeature.DbConnectionResolutionCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object anonymousClass537;
        switch (this.f390$t) {
            case 0:
                C52Z c52z = (C52Z) this.A00;
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxBroadcastFlowJNI.dispatchCqlOOOOOOOOOOOOOOOOO(5, c52z.A07, c52z.A0G, c52z.A0C, c52z.A06, c52z.A0A, c52z.A03, c52z.A0F, c52z.A0E, c52z.A0H, c52z.A0D, c52z.A04, c52z.A05, c52z.A09, c52z.A0B, c52z.A08, sqliteHolder);
                anonymousClass537 = cQLResultSet != null ? new AnonymousClass537(cQLResultSet) : null;
                return new MailboxNullable(anonymousClass537);
            case 1:
                C6FF c6ff = (C6FF) this.A00;
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxFBMessagingShareWithYouJNI.dispatchCqlOIJOOZZZ(2, c6ff.A00, c6ff.A01, c6ff.A04, sqliteHolder, c6ff.A05, c6ff.A06, true);
                if (cQLResultSet2 != null) {
                    anonymousClass537 = new C6FH(cQLResultSet2);
                }
                return new MailboxNullable(anonymousClass537);
            case 2:
                C122945qc c122945qc = (C122945qc) this.A00;
                int i = c122945qc.A01;
                AbstractC1070851f.A03(i);
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOIOOOZ(11, c122945qc.A00, c122945qc.A05, c122945qc.A04, sqliteHolder, c122945qc.A06);
                AbstractC1070851f.A02(i);
                if (cQLResultSet3 != null) {
                    anonymousClass537 = new C123065qp(cQLResultSet3);
                }
                return new MailboxNullable(anonymousClass537);
            case 3:
                C122985qg c122985qg = (C122985qg) this.A00;
                int i2 = c122985qg.A01;
                AbstractC1070851f.A03(i2);
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOOZZZZZZ(17, c122985qg.A04, sqliteHolder, c122985qg.A06, c122985qg.A0A, c122985qg.A09, c122985qg.A08, c122985qg.A07, c122985qg.A05);
                AbstractC1070851f.A02(i2);
                if (cQLResultSet4 != null) {
                    anonymousClass537 = new C123235rA(cQLResultSet4);
                }
                return new MailboxNullable(anonymousClass537);
            case 4:
                C122965qe c122965qe = (C122965qe) this.A00;
                int i3 = c122965qe.A01;
                AbstractC1070851f.A03(i3);
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOOZZZ(19, c122965qe.A04, sqliteHolder, c122965qe.A07, c122965qe.A05, c122965qe.A06);
                AbstractC1070851f.A02(i3);
                if (cQLResultSet5 != null) {
                    anonymousClass537 = new C123055qo(cQLResultSet5);
                }
                return new MailboxNullable(anonymousClass537);
            default:
                C5Q1 c5q1 = (C5Q1) this.A00;
                return MailboxShimJNI.dispatchCqlOOOOZ(70, c5q1.A02, c5q1.A03, sqliteHolder, c5q1.A04);
        }
    }
}
