package com.facebook.orca.mca;

import com.facebook.msys.mci.CQLResultSet;
import p000X.C112335Oa;
import p000X.C112345Ob;
import p000X.C112355Oc;
import p000X.C112365Od;
import p000X.C112375Oe;
import p000X.C112385Of;
import p000X.C112395Og;
import p000X.C180768er;
import p000X.C5SJ;
import p000X.C5Xf;

/* loaded from: classes4.dex */
public abstract class MailboxOrca$ThreadViewDataObserverCallback {
    private void callbackJNI(CQLResultSet cQLResultSet, CQLResultSet cQLResultSet2, CQLResultSet cQLResultSet3, CQLResultSet cQLResultSet4, CQLResultSet cQLResultSet5, CQLResultSet cQLResultSet6, long j, long j2, int i, int i2, CQLResultSet cQLResultSet7, CQLResultSet cQLResultSet8, CQLResultSet cQLResultSet9, CQLResultSet cQLResultSet10, Number number, Number number2, Number number3, String str) {
        C112335Oa c112335Oa = new C112335Oa(cQLResultSet);
        C112345Ob c112345Ob = new C112345Ob(cQLResultSet2);
        C112355Oc c112355Oc = new C112355Oc(cQLResultSet3);
        C112365Od c112365Od = new C112365Od(cQLResultSet4);
        C112375Oe c112375Oe = cQLResultSet5 == null ? null : new C112375Oe(cQLResultSet5);
        C112385Of c112385Of = cQLResultSet6 == null ? null : new C112385Of(cQLResultSet6);
        C5SJ c5sj = cQLResultSet7 == null ? null : new C5SJ(cQLResultSet7);
        C5Xf c5Xf = cQLResultSet8 == null ? null : new C5Xf(cQLResultSet8);
        C5SJ c5sj2 = c5sj;
        callback(c112335Oa, c112345Ob, c112355Oc, c112365Od, c112375Oe, c112385Of, j, j2, i, i2, c5sj2, c5Xf, cQLResultSet9 == null ? null : new C112395Og(cQLResultSet9), cQLResultSet10 != null ? new C180768er(cQLResultSet10) : null, number, number2, number3, str);
    }

    public abstract void callback(C112335Oa c112335Oa, C112345Ob c112345Ob, C112355Oc c112355Oc, C112365Od c112365Od, C112375Oe c112375Oe, C112385Of c112385Of, long j, long j2, int i, int i2, C5SJ c5sj, C5Xf c5Xf, C112395Og c112395Og, C180768er c180768er, Number number, Number number2, Number number3, String str);
}
