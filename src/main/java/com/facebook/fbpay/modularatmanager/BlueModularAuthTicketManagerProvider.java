package com.facebook.fbpay.modularatmanager;

import android.content.Context;
import com.facebook.auth.viewercontext.ViewerContext;
import p000X.AbstractC272018e;
import p000X.C24750yX;
import p000X.C48655NEu;
import p000X.NEt;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class BlueModularAuthTicketManagerProvider {
    public static C48655NEu A00(Context context) {
        C24750yX.A0G(context, 0);
        String str = ((ViewerContext) AbstractC272018e.A07(context, 66264)).mUserId;
        C24750yX.A0C(str);
        NEt nEt = new NEt(context);
        C48655NEu c48655NEu = new C48655NEu();
        c48655NEu.A01 = str;
        c48655NEu.A00 = nEt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48655NEu;
    }
}
