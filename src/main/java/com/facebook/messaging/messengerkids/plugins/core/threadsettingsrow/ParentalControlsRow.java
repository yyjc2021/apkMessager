package com.facebook.messaging.messengerkids.plugins.core.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import java.util.Map;
import p000X.AbstractC069208n;
import p000X.AnonymousClass001;
import p000X.C08O;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C35533Gtw;
import p000X.FND;
import p000X.GS9;
import p000X.ViewOnClickListenerC48817NbU;

/* loaded from: classes9.dex */
public final class ParentalControlsRow {
    public static final long A02;
    public FbUserSession A00;
    public C273418w A01;

    static {
        Map map = C08O.A03;
        A02 = AbstractC069208n.A01(ParentalControlsRow.class) != null ? r0.hashCode() : 0;
    }

    public final C35533Gtw A00(Context context, User user) {
        C24750yX.A0G(context, 0);
        if (user == null) {
            throw AnonymousClass001.A0O();
        }
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132026252);
        GS9 gs9A04 = gs9A00.A04(FND.A2s);
        gs9A04.A00 = A02;
        return C35533Gtw.A00(new ViewOnClickListenerC48817NbU(14, user, context, this), gs9A04);
    }
}
