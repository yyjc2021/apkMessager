package com.facebook.orcaslim.mca;

import com.facebook.msys.mci.CQLResultSet;
import java.util.Set;
import p000X.C2JS;
import p000X.C2JT;
import p000X.C2JU;

/* loaded from: classes3.dex */
public abstract class MailboxOrcaSlim$ThreadListObserverCallback {
    private void callbackJNI(CQLResultSet cQLResultSet, CQLResultSet cQLResultSet2, CQLResultSet cQLResultSet3, Set set, boolean z, int i, String str) {
        callback(cQLResultSet == null ? null : new C2JS(cQLResultSet), cQLResultSet2 == null ? null : new C2JT(cQLResultSet2), cQLResultSet3 != null ? new C2JU(cQLResultSet3) : null, set, z, i, str);
    }

    public abstract void callback(C2JS c2js, C2JT c2jt, C2JU c2ju, Set set, boolean z, int i, String str);
}
