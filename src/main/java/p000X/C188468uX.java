package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.p099qp.mca.MailboxQPJNI;
import com.facebook.proactivewarnings.mca.MailboxProactiveWarningsJNI;
import com.facebook.topbanners.mca.MailboxTopBannersJNI;

/* renamed from: X.8uX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188468uX implements MailboxFeature.DbConnectionResolutionCallback {

    /* renamed from: $t */
    public final int f565$t;
    public final Object A00;

    public C188468uX(Object obj, int i) {
        this.f565$t = i;
        this.A00 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxFeature.DbConnectionResolutionCallback
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        switch (this.f565$t) {
            case 0:
                C168647uZ c168647uZ = (C168647uZ) this.A00;
                return MailboxProactiveWarningsJNI.dispatchDasmOJOOO(0, c168647uZ.A00, c168647uZ.A05, c168647uZ.A04, sqliteHolder);
            case 1:
                C171657zl c171657zl = (C171657zl) this.A00;
                return MailboxQPJNI.dispatchCqlOIIOOO(12, c171657zl.A00, c171657zl.A01, c171657zl.A04, null, sqliteHolder);
            default:
                C82d c82d = (C82d) this.A00;
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxTopBannersJNI.dispatchCqlOIJOOOO(15, 0, c82d.A00, c82d.A03, c82d.A05, c82d.A04, sqliteHolder);
                return new MailboxNullable(cQLResultSet == null ? null : new C140416hc(cQLResultSet));
        }
    }
}
