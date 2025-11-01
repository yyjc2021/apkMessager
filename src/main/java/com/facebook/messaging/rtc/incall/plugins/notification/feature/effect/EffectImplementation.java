package com.facebook.messaging.rtc.incall.plugins.notification.feature.effect;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC165607oQ;
import p000X.AbstractC1919993c;
import p000X.AbstractC199529br;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass932;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1919192j;
import p000X.C1919292o;
import p000X.C193749Cl;
import p000X.C194939Hi;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C8BU;
import p000X.C8KB;
import p000X.C9Z8;
import p000X.EnumC45771zl;

/* loaded from: classes5.dex */
public final class EffectImplementation extends AbstractC199529br {
    public final long A00;
    public final Context A01;
    public final FbUserSession A02;
    public final AnonymousClass932 A03;
    public final AbstractC1919993c A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C1919292o A0H;
    public final C1919192j A0I;

    public EffectImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 66472);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 66018);
        this.A0D = AbstractC165607oQ.A0T(fbUserSession);
        this.A07 = C273318u.A00(67187);
        this.A06 = C273318u.A01(context, 66397);
        this.A0E = C273318u.A01(context, 67106);
        this.A0G = C273318u.A01(context, 69106);
        this.A08 = C273318u.A01(context, 66977);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 66495);
        this.A0F = C273518x.A00(66506);
        this.A0B = C273318u.A00(114839);
        this.A0A = C18N.A0L();
        this.A00 = TimeUnit.SECONDS.toMillis(6L);
        this.A0H = new C1919292o(this);
        this.A04 = new C193749Cl(this, 7);
        this.A03 = new AnonymousClass932(this, 1);
        this.A0I = new C1919192j(this);
    }

    public static final User A00(EffectImplementation effectImplementation, String str) {
        if (str == null) {
            return null;
        }
        return ((C8BU) C273418w.A0D(effectImplementation.A0F)).A00(effectImplementation.A02, C18N.A0a(str));
    }

    public static final void A01(EffectImplementation effectImplementation, User user) {
        String str;
        C8KB c8kb = ((AbstractC199529br) effectImplementation).A00;
        if (c8kb != null) {
            C9Z8 c9z8 = C9Z8.A0U;
            String string = (user == null || (str = user.A0a.firstName) == null || str.length() == 0) ? effectImplementation.A01.getString(2132032107) : C18O.A0f(effectImplementation.A01, str, 2132032108);
            C24750yX.A0F(string);
            c8kb.A03(new C194939Hi(null, null, null, EnumC45771zl.SIZE_32, null, null, c9z8, string, null, C17700kr.A00, 0, 0, 3000L, true));
        }
    }
}
