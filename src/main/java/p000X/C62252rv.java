package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.orcacontactlist.mca.MailboxOrcaContactListJNI;
import com.facebook.p099qp.mca.MailboxQPJNI;
import com.facebook.recentmessages.mca.MailboxRecentMessagesJNI;
import com.facebook.stories.mca.MailboxStoriesJNI;
import com.facebook.threadactionsystemlist.mca.MailboxThreadActionSystemListJNI;

/* renamed from: X.2rv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62252rv implements MailboxFeature.DbConnectionResolutionCallback {

    /* renamed from: $t */
    public final int f145$t;
    public final Object A00;

    public C62252rv(Object obj, int i) {
        this.f145$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d4  */
    @Override // com.facebook.msys.mca.MailboxFeature.DbConnectionResolutionCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object c2ju;
        switch (this.f145$t) {
            case 0:
                C478328p c478328p = (C478328p) this.A00;
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxOrcaContactListJNI.dispatchCqlOIIOOOOOOOOZZZZZZZZZZZ(1, c478328p.A01, c478328p.A00, c478328p.A09, c478328p.A0A, c478328p.A0B, c478328p.A05, c478328p.A06, c478328p.A08, c478328p.A07, sqliteHolder, true, c478328p.A0D, c478328p.A0H, c478328p.A0I, c478328p.A0G, c478328p.A0F, false, false, c478328p.A0E, false, c478328p.A0C);
                if (cQLResultSet == null) {
                    c2ju = null;
                    break;
                } else {
                    c2ju = new C2JU(cQLResultSet);
                    break;
                }
            case 1:
                C479729f c479729f = (C479729f) this.A00;
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxQPJNI.dispatchCqlOIOOO(1, c479729f.A00, c479729f.A03, c479729f.A04, sqliteHolder);
                if (cQLResultSet2 != null) {
                    c2ju = new C86253zw(cQLResultSet2);
                    break;
                }
                break;
            case 2:
                C2R3 c2r3 = (C2R3) this.A00;
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxRecentMessagesJNI.dispatchCqlOJOZ(2, c2r3.A00, sqliteHolder, c2r3.A03);
                if (cQLResultSet3 != null) {
                    c2ju = new C56652gG(cQLResultSet3);
                    break;
                }
                break;
            case 3:
                C56412fY c56412fY = (C56412fY) this.A00;
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxStoriesJNI.dispatchCqlOIOOOOZZ(0, c56412fY.A00, c56412fY.A03, c56412fY.A05, c56412fY.A04, sqliteHolder, c56412fY.A07, c56412fY.A06);
                if (cQLResultSet4 != null) {
                    c2ju = new C56562g1(cQLResultSet4);
                    break;
                }
                break;
            default:
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxThreadActionSystemListJNI.dispatchCqlOOO(0, ((C59812na) this.A00).A02, sqliteHolder);
                if (cQLResultSet5 != null) {
                    c2ju = new C59822nc(cQLResultSet5);
                    break;
                }
                break;
        }
        return new MailboxNullable(c2ju);
    }
}
