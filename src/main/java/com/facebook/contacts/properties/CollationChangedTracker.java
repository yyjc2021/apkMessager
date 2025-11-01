package com.facebook.contacts.properties;

import android.os.Build;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC103994te;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C103844tP;
import p000X.C103984td;
import p000X.C104004tf;
import p000X.C19p;
import p000X.C1C7;
import p000X.C1D3;
import p000X.C1E5;
import p000X.C1E6;
import p000X.C1EO;
import p000X.C1ER;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C30630EYp;
import p000X.C61612qq;
import p000X.InterfaceC17960lN;

/* loaded from: classes4.dex */
public final class CollationChangedTracker implements CallerContextable {
    public final C0M4 A00 = C271918d.A00(65947);

    @NeverInline
    public CollationChangedTracker() {
    }

    public void A00() {
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        C103844tP c103844tP = (C103844tP) C1C7.A04(fbUserSessionA02, 49401);
        C103984td c103984td = c103844tP.A03;
        long jA00 = c103984td.A00(AbstractC103994te.A03, -1L);
        if (jA00 != -1) {
            C104004tf c104004tf = AbstractC103994te.A01;
            C1D3 c1d3 = c103844tP.A01;
            String string = c1d3.A04().toString();
            String strA01 = c103984td.A01(c104004tf);
            if (strA01 == null) {
                strA01 = string;
            }
            if (AbstractC29281Ij.A0B(c1d3.A04().toString(), strA01)) {
                InterfaceC17960lN interfaceC17960lN = c103844tP.A02;
                long jNow = interfaceC17960lN.now() - jA00;
                if (jNow < 0) {
                    C0NH c0nh = c103844tP.A00;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(C103844tP.class);
                    c0nh.DBJ(AnonymousClass001.A0e("-lessthan0", sbA0k), AbstractC10760Rg.A0j("Full sync Interval less than 0 - now: ", ", lastFullSyncTimestamp: ", interfaceC17960lN.now(), jA00), 10);
                }
                if (jNow < 0 || jNow > 1209600000) {
                    return;
                }
                int i = -1;
                String strA012 = ((C61612qq) AbstractC272018e.A05(16926)).A00(fbUserSessionA02).A01(AbstractC103994te.A00);
                if (strA012 != null) {
                    try {
                        i = Integer.parseInt(strA012);
                    } catch (NumberFormatException unused) {
                    }
                }
                if (Build.VERSION.SDK_INT != i) {
                    C0M4 c0m4 = this.A00;
                    BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) c0m4.get();
                    Bundle bundle = new Bundle();
                    Class<?> cls = getClass();
                    C1ER c1erA01 = C1EO.A01(bundle, fbUserSessionA02, CallerContext.A06(cls), blueServiceOperationFactory, "reindex_omnistore_contacts", 1, -2021917667);
                    c1erA01.A0A = true;
                    C1ER.A00(c1erA01, true);
                    C1E6.A0E(new C30630EYp(this), C1ER.A00(C1EO.A01(new Bundle(), fbUserSessionA02, CallerContext.A06(cls), (BlueServiceOperationFactory) c0m4.get(), "reindex_contacts_names", 1, -2080810858), true), C1E5.A01);
                }
            }
        }
    }
}
