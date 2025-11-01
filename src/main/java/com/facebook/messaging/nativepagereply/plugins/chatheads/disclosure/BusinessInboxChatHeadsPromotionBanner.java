package com.facebook.messaging.nativepagereply.plugins.chatheads.disclosure;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C23A;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.InterfaceC88964Cw;

/* loaded from: classes2.dex */
public final class BusinessInboxChatHeadsPromotionBanner {
    public static final C28051Cd A08;
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final InterfaceC88964Cw A07;

    static {
        C28051Cd c28051Cd = (C28051Cd) C23A.A0U.A06("chat_heads_qp_shown");
        C24750yX.A0C(c28051Cd);
        A08 = c28051Cd;
    }

    public BusinessInboxChatHeadsPromotionBanner(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC88964Cw interfaceC88964Cw) {
        C18O.A1M(c0x0, 3, interfaceC88964Cw);
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A01 = c0x0;
        this.A07 = interfaceC88964Cw;
        this.A04 = C18N.A0L();
        this.A03 = C273518x.A00(67856);
        this.A06 = C273518x.A00(65777);
        this.A05 = C273318u.A00(101351);
    }
}
