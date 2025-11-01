package com.facebook.presence.plugins.threadlist.supplier;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC882749i;
import p000X.C02M;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C35611gH;
import p000X.C37351jN;
import p000X.C46M;

/* loaded from: classes2.dex */
public final class ThreadListPresenceSupplier {
    public final C273418w A00;
    public final C35611gH A01;
    public final FbUserSession A02;
    public final C37351jN A03;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1jN] */
    public ThreadListPresenceSupplier(FbUserSession fbUserSession, C35611gH c35611gH) {
        C24750yX.A0G(c35611gH, 2);
        this.A02 = fbUserSession;
        this.A01 = c35611gH;
        this.A00 = C273518x.A00(65608);
        this.A03 = new AbstractC882749i() { // from class: X.1jN
            @Override // p000X.AbstractC882749i
            public void A02() {
                this.A00.A01.A00("PRESENCE", "presence updates");
            }
        };
    }

    public static final ImmutableList A00() {
        C02M.A05("ThreadListPresenceSupplier.<get-inboxItems>", -1422894140);
        try {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0C(immutableListM410of);
            C02M.A00(390124130);
            return immutableListM410of;
        } catch (Throwable th) {
            C02M.A00(1368341868);
            throw th;
        }
    }

    public final void A01() {
        C02M.A05("ThreadListPresenceSupplier.onSubscribe", 157317816);
        try {
            ((C46M) this.A00.A00.get()).A7L(this.A03);
            C02M.A00(327208368);
        } catch (Throwable th) {
            C02M.A00(-509268047);
            throw th;
        }
    }

    public final void A02() {
        C02M.A05("ThreadListPresenceSupplier.onUnsubscribe", -2117058993);
        try {
            ((C46M) this.A00.A00.get()).CpP(this.A03);
            C02M.A00(2037670855);
        } catch (Throwable th) {
            C02M.A00(-1933017080);
            throw th;
        }
    }
}
