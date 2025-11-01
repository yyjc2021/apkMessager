package com.facebook.messaging.groups.plugins.core.creategroupwithmenuitem;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.user.model.User;
import p000X.AbstractC165637oT;
import p000X.AbstractC22359AkK;
import p000X.AbstractC33234FmA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C34420GQm;
import p000X.C78643l3;
import p000X.EnumC34131dQ;
import p000X.FLD;
import p000X.FNk;
import p000X.FO5;
import p000X.G2C;
import p000X.GRU;
import p000X.GSZ;
import p000X.HRX;

/* loaded from: classes7.dex */
public final class CreateGroupWithMenuItemImplementation {
    public final C273418w A01 = C273318u.A00(99862);
    public final C273418w A00 = C273318u.A00(99865);

    public final C34420GQm A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        AbstractC93764aE.A0j(0, context, threadSummary, fbUserSession);
        if (user == null) {
            throw AnonymousClass001.A0O();
        }
        String str = user.A0C() ? user.A0a.displayName : user.A0a.firstName;
        String string = (str == null || str.length() == 0) ? context.getString(2132034331) : C18O.A0f(context, str, 2132034332);
        C24750yX.A0C(string);
        GSZ gsz = new GSZ();
        gsz.A00 = 38;
        gsz.A05(C18N.A1X(AbstractC165637oT.A0d(), 36318990781856553L) ? EnumC34131dQ.A3e : EnumC34131dQ.A47);
        gsz.A06(string);
        gsz.A07(string);
        gsz.A05 = "create_group_with";
        gsz.A02 = new G2C(fbUserSession, this, threadSummary);
        return new C34420GQm(gsz);
    }

    public final void A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        AbstractC93764aE.A0j(0, context, threadSummary, fbUserSession);
        if (user == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = threadSummary.A0i;
        boolean zA12 = threadKey.A12();
        C273418w.A0G(this.A01);
        M4OmnipickerParam m4OmnipickerParam = new M4OmnipickerParam(GRU.A00(zA12 ? 1 : 0));
        Intent intentB3A = ((HRX) C273418w.A0D(this.A00)).B3A(context, m4OmnipickerParam, AbstractC93734aB.A0y(user));
        C78643l3 c78643l3 = (C78643l3) C1C7.A02(null, fbUserSession, 99855);
        FNk fNk = FNk.START_GROUP_CREATION;
        FO5 fo5 = FO5.INBOX_LONG_PRESS_MENU;
        FLD fld = m4OmnipickerParam.A01;
        C24750yX.A0C(fld);
        c78643l3.A06(AbstractC33234FmA.A00(fld), fo5, fNk, threadKey, null, null);
        AbstractC22359AkK.A16(context, intentB3A);
    }
}
