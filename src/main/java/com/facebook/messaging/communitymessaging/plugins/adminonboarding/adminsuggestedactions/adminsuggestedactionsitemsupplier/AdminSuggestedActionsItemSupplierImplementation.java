package com.facebook.messaging.communitymessaging.plugins.adminonboarding.adminsuggestedactions.adminsuggestedactionsitemsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.AbstractC35771gZ;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.BSe;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29L;
import p000X.C35611gH;
import p000X.C35641gK;
import p000X.C4O;
import p000X.EnumC25914CJm;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AdminSuggestedActionsItemSupplierImplementation {
    public List A00;
    public final long A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C35611gH A05;
    public final Context A06;
    public final C35641gK A07;
    public final String A08;

    public AdminSuggestedActionsItemSupplierImplementation(Context context, FbUserSession fbUserSession, C35611gH c35611gH, C35641gK c35641gK) {
        AbstractC93764aE.A0k(1, context, c35611gH, fbUserSession);
        this.A06 = context;
        this.A07 = c35641gK;
        this.A05 = c35611gH;
        this.A02 = fbUserSession;
        this.A04 = C273518x.A00(16414);
        this.A00 = AbstractC93734aB.A0y(new BSe(EnumC25914CJm.A04, C0RG.A00, "", "", "", "", "", "", "", 0, 5, 0, false));
        ThreadKey threadKey = c35641gK.A02;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = threadKey.A0w();
        this.A08 = c35641gK.A05;
        this.A03 = C273318u.A01(context, 49455);
    }

    public final ImmutableList A00() {
        ImmutableList immutableListM410of;
        if (this.A00.isEmpty() || ((BSe) this.A00.get(0)).A09.length() == 0) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            List list = this.A00;
            StaticUnitConfig staticUnitConfig = new StaticUnitConfig(C0RG.A01, "1553637598292592", AbstractC35771gZ.A00("1553637598292592"), false);
            long j = this.A01;
            String str = this.A08;
            C4O c4o = new C4O(null, staticUnitConfig);
            c4o.A04 = list;
            c4o.A02 = staticUnitConfig;
            c4o.A00 = j;
            c4o.A03 = str;
            c4o.A01 = C29L.A0E;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            immutableListM410of = ImmutableList.m411of((Object) c4o);
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}
