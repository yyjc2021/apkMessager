package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.os.Binder;
import android.os.IInterface;
import com.google.android.gms.internal.p136authapi.zbb;
import p000X.AbstractC10760Rg;
import p000X.AbstractC47421Mhr;
import p000X.C0DX;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class zbt extends zbb implements IInterface {
    public Context A00;

    public zbt() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
        C0DX.A09(-808983721, C0DX.A03(144710946));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final void A00(zbt zbtVar) {
        int iA03 = C0DX.A03(-618800924);
        if (AbstractC47421Mhr.A00(zbtVar.A00, Binder.getCallingUid())) {
            C0DX.A09(1404781098, iA03);
        } else {
            SecurityException securityException = new SecurityException(AbstractC10760Rg.A0i("Calling UID ", " is not Google Play services.", Binder.getCallingUid()));
            C0DX.A09(-1834771666, iA03);
            throw securityException;
        }
    }
}
