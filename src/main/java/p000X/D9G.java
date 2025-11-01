package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;

/* loaded from: classes6.dex */
public final class D9G {
    public Long A00;
    public final C273418w A01 = AbstractC22354AkF.A0B();

    public static final UserFlowLogger A00(D9G d9g) {
        return AbstractC93744aC.A0O(d9g.A01);
    }

    public static void A01(D9G d9g, Number number, String str) {
        long jLongValue = number.longValue();
        A00(d9g).flowAnnotate(jLongValue, "RESULT", str);
        A00(d9g).flowEndSuccess(jLongValue);
        d9g.A00 = null;
    }

    public final void A02() {
        Long l = this.A00;
        if (l != null) {
            AbstractC93744aC.A0O(this.A01).flowMarkPoint(l.longValue(), "FETCH_RESTORE_OPTIONS_END");
        }
    }

    public final void A03(C21n c21n) {
        Long l = this.A00;
        if (l != null) {
            long jLongValue = l.longValue();
            AbstractC93744aC.A0O(this.A01).flowMarkPoint(jLongValue, "FETCH_BACKUP_STATUS_END");
            AbstractC93744aC.A0O(this.A01).flowAnnotate(jLongValue, "FETCHED_BACKUP_STATUS", c21n.toString());
        }
    }

    public final void A04(String str) {
        Long l = this.A00;
        if (l != null) {
            long jLongValue = l.longValue();
            AbstractC93744aC.A0O(this.A01).flowMarkPoint(jLongValue, "AUTOBACKUP_RESTORE_END");
            AbstractC93744aC.A0O(this.A01).flowAnnotate(jLongValue, "AUTOBACKUP_RESTORE_STATUS", str);
        }
    }

    public final void A05(String str) {
        Long l = this.A00;
        if (l != null) {
            long jLongValue = l.longValue();
            AbstractC93744aC.A0O(this.A01).flowMarkPoint(jLongValue, "BLOCKSTORE_RESTORE_END");
            AbstractC93744aC.A0O(this.A01).flowAnnotate(jLongValue, "BLOCKSTORE_RESTORE_STATUS", str);
        }
    }

    public final void A06(String str) {
        Long l = this.A00;
        if (l != null) {
            long jLongValue = l.longValue();
            AbstractC93744aC.A0O(this.A01).flowAnnotate(jLongValue, "RESULT", str);
            AbstractC93744aC.A0O(this.A01).flowEndFail(jLongValue, str, null, null);
            this.A00 = null;
        }
    }
}
