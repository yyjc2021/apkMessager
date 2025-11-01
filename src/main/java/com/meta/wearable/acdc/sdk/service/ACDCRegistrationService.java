package com.meta.wearable.acdc.sdk.service;

import android.content.Context;
import android.os.IBinder;
import java.util.Set;
import p000X.AbstractC061004r;
import p000X.AbstractC061304u;
import p000X.AbstractC36434HSp;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C061604x;
import p000X.C0DR;
import p000X.C0DX;
import p000X.C0FX;
import p000X.C0n7;
import p000X.C16V;
import p000X.C18N;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C42886KPl;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class ACDCRegistrationService extends C16V {
    @Override // p000X.AbstractServiceC267716m
    public IBinder A01() {
        C20050pB.A06(getBaseContext(), null, 0);
        Context baseContext = getBaseContext();
        C24750yX.A0C(baseContext);
        C42886KPl c42886KPl = new C42886KPl(baseContext);
        ACDCRegistrationServiceBinder aCDCRegistrationServiceBinder = new ACDCRegistrationServiceBinder();
        int iA03 = C0DX.A03(-1875828372);
        aCDCRegistrationServiceBinder.A00 = c42886KPl;
        aCDCRegistrationServiceBinder.A01 = AnonymousClass001.A0S();
        aCDCRegistrationServiceBinder.A02 = AnonymousClass001.A0S();
        C0DX.A09(-1099784083, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aCDCRegistrationServiceBinder;
    }

    @Override // p000X.AbstractServiceC267716m
    public void A04() throws C0FX {
        C0n7 c0n7A00 = C0n7.A00();
        Set setA0G = C0DR.A03(this) ? AbstractC061004r.A0G(new String[]{"com.facebook.stella", AnonymousClass000.A00(19), AbstractC36434HSp.A00(292)}) : C18N.A13("com.facebook.stella");
        C061604x c061604x = new C061604x();
        c061604x.A03(AbstractC061304u.A26, setA0G);
        c061604x.A00().A03(this, c0n7A00);
    }
}
