package com.facebook.messaging.avatar.plugins.dataload.messagerowdata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C177998Yg;
import p000X.C178008Yh;
import p000X.C181248fy;
import p000X.C181298g4;
import p000X.C195019Hy;
import p000X.C207329sh;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C30454ENx;
import p000X.C32649FTj;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AvatarMessageRowData {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final Message A04;
    public final C181248fy A05;
    public final C181298g4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final Context A09;

    public AvatarMessageRowData(Context context, FbUserSession fbUserSession, Message message, C181248fy c181248fy, C181298g4 c181298g4) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(message, 2);
        C24750yX.A0G(c181248fy, 3);
        C24750yX.A0G(c181298g4, 4);
        C24750yX.A0G(fbUserSession, 5);
        this.A09 = context;
        this.A04 = message;
        this.A05 = c181248fy;
        this.A06 = c181298g4;
        this.A00 = fbUserSession;
        this.A02 = C273318u.A00(82486);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66868);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 69083);
        this.A08 = AnonymousClass016.A01(C177998Yg.A00);
        this.A07 = AnonymousClass016.A01(C178008Yh.A00);
    }

    public static final boolean A00(AvatarMessageRowData avatarMessageRowData) {
        C195019Hy c195019Hy = (C195019Hy) avatarMessageRowData.A05.A05.A05.A02("avatarStickerJudgedEvent", null);
        if (c195019Hy != null && C24750yX.areEqual(c195019Hy.A00, avatarMessageRowData.A04.A1w)) {
            return c195019Hy.A01;
        }
        C207329sh c207329sh = (C207329sh) C273418w.A0D(avatarMessageRowData.A03);
        String str = avatarMessageRowData.A04.A1w;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        synchronized (c207329sh) {
            C0M4 c0m4 = c207329sh.A01.A00;
            ((C30454ENx) c0m4.get()).AEA();
            ((C30454ENx) c0m4.get()).A01 = c207329sh.A02;
            C30454ENx c30454ENx = (C30454ENx) c0m4.get();
            C32649FTj c32649FTj = new C32649FTj();
            c32649FTj.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c30454ENx.A00(c32649FTj);
        }
        return false;
    }
}
