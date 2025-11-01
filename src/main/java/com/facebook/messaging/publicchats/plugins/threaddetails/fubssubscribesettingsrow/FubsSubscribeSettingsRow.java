package com.facebook.messaging.publicchats.plugins.threaddetails.fubssubscribesettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C273418w;
import p000X.C33901cz;
import p000X.C62112rg;
import p000X.EnumC46660MKm;
import p000X.EnumC52255PjA;

/* loaded from: classes9.dex */
public final class FubsSubscribeSettingsRow {
    public static final EnumC52255PjA A04 = EnumC52255PjA.A01;
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C33901cz A03;

    public static final void A00(EnumC46660MKm enumC46660MKm, String str) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "fubs_client_profilish_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(enumC46660MKm, "name");
            c62112rgA0A.A6X("creator_profilish_id", C18O.A0c(str));
            c62112rgA0A.A5q(A04, AbstractC93724aA.A00(147));
            c62112rgA0A.Beo();
        }
    }
}
