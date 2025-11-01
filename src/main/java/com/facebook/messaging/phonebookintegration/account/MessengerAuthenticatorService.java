package com.facebook.messaging.phonebookintegration.account;

import android.content.Intent;
import android.os.IBinder;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C4KB;
import p000X.LGW;

/* loaded from: classes9.dex */
public final class MessengerAuthenticatorService extends C4KB {
    public LGW A00;

    @Override // p000X.AbstractServiceC09550Lh
    public IBinder A10(Intent intent) {
        C24750yX.A0G(intent, 0);
        if (!AnonymousClass001.A1W("android.accounts.AccountAuthenticator", intent)) {
            return null;
        }
        LGW lgw = this.A00;
        if (lgw != null) {
            return lgw.getIBinder();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.C4KB
    public void A12() {
        int iA04 = C0DX.A04(1973936627);
        this.A00 = (LGW) AbstractC272018e.A07(this, 131481);
        C0DX.A0A(896284138, iA04);
    }
}
