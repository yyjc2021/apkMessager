package com.facebook.messaging.marketplace.plugins.threadsettings.threadsettingsaction;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import p000X.AbstractC56223RyW;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2ZR;
import p000X.C31732ErX;
import p000X.C33901cz;
import p000X.ECF;
import p000X.EnumC34141dR;
import p000X.HRZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ViewListingThreadSettingsAction {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public ThreadKey A03;
    public HRZ A04;
    public C33901cz A05;

    public static final C31732ErX A00() {
        C2ZR c2zr = new C2ZR(EnumC34141dR.A3W);
        String strA00 = AbstractC56223RyW.A00(234);
        HeterogeneousMap heterogeneousMapA12 = ECF.A12();
        C24750yX.A0G(heterogeneousMapA12, 6);
        C31732ErX c31732ErX = new C31732ErX();
        c31732ErX.A04 = strA00;
        c31732ErX.A02 = c2zr;
        c31732ErX.A01 = 2132034410;
        c31732ErX.A00 = 2132034410;
        c31732ErX.A03 = heterogeneousMapA12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31732ErX;
    }
}
