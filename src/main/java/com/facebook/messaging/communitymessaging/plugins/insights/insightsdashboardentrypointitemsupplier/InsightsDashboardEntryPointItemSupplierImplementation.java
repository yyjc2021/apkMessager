package com.facebook.messaging.communitymessaging.plugins.insights.insightsdashboardentrypointitemsupplier;

import android.content.Context;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC22354AkF;
import p000X.AbstractC35771gZ;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C1CO;
import p000X.C23919BQw;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C35611gH;
import p000X.C35641gK;
import p000X.C4A5;
import p000X.C4N;
import p000X.DGJ;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class InsightsDashboardEntryPointItemSupplierImplementation {
    public final Context A00;
    public final Observer A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C35611gH A07;
    public final C35641gK A08;
    public final C4A5 A09;
    public final AtomicReference A0A;

    public InsightsDashboardEntryPointItemSupplierImplementation(Context context, FbUserSession fbUserSession, C35611gH c35611gH, C35641gK c35641gK) {
        C24750yX.A0G(c35611gH, 4);
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A08 = c35641gK;
        this.A07 = c35611gH;
        this.A05 = C273318u.A00(82400);
        this.A0A = new AtomicReference(null);
        this.A04 = AbstractC22354AkF.A0J();
        this.A06 = C273318u.A00(16396);
        this.A03 = C273518x.A00(16437);
        this.A09 = C1CO.A03();
        this.A01 = new DGJ(this, 13);
    }

    public final ImmutableList A00() throws NumberFormatException {
        ImmutableList immutableListM411of;
        C23919BQw c23919BQw = (C23919BQw) this.A0A.get();
        if (c23919BQw != null) {
            C35641gK c35641gK = this.A08;
            ThreadKey threadKey = c35641gK.A02;
            if (threadKey == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            long jA0w = threadKey.A0w();
            String str = c35641gK.A05;
            if (str != null) {
                long j = Long.parseLong(str);
                if (Long.valueOf(j) != null) {
                    StaticUnitConfig staticUnitConfig = new StaticUnitConfig(C0RG.A01, "1553637598292592", AbstractC35771gZ.A00("1553637598292592"), false);
                    C4N c4n = new C4N(null, staticUnitConfig);
                    c4n.A00 = jA0w;
                    c4n.A01 = j;
                    c4n.A02 = c23919BQw;
                    c4n.A03 = staticUnitConfig;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    immutableListM411of = ImmutableList.m411of((Object) c4n);
                }
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        immutableListM411of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM411of);
        return immutableListM411of;
    }
}
