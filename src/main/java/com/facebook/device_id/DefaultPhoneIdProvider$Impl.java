package com.facebook.device_id;

import com.facebook.phoneid.DeferredInitAbstractPhoneIdProviderDelegate;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C0Z3;
import p000X.C1Fy;
import p000X.C1G8;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28601Fl;
import p000X.C65592y4;

/* loaded from: classes2.dex */
public final class DefaultPhoneIdProvider$Impl extends DeferredInitAbstractPhoneIdProviderDelegate {
    public C273418w A00;
    public final C273418w A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPhoneIdProvider$Impl(C0Z3 c0z3) {
        super(c0z3);
        C24750yX.A0G(c0z3, 1);
        this.A01 = C273518x.A00(65561);
    }

    @Override // com.facebook.phoneid.DeferredInitAbstractPhoneIdProviderDelegate
    public C1Fy A0U() {
        C273418w c273418w = this.A00;
        if (c273418w != null) {
            return (C1Fy) C273418w.A0D(c273418w);
        }
        C24750yX.A0O("errorReporterLazy");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.phoneid.DeferredInitAbstractPhoneIdProviderDelegate
    public C1G8 A0V() {
        C0M4 c0m4 = this.A01.A00;
        C273418w.A0G(((C28601Fl) c0m4.get()).A0A);
        return ((C28601Fl) c0m4.get()).A00();
    }

    @Override // com.facebook.phoneid.DeferredInitAbstractPhoneIdProviderDelegate
    public C65592y4 A0W() {
        C0M4 c0m4 = this.A01.A00;
        C273418w.A0G(((C28601Fl) c0m4.get()).A0A);
        return ((C28601Fl) c0m4.get()).A02();
    }

    @Override // com.facebook.phoneid.DeferredInitAbstractPhoneIdProviderDelegate
    public void A0X() {
        this.A00 = C273318u.A00(66750);
    }

    @Override // com.facebook.phoneid.DeferredInitAbstractPhoneIdProviderDelegate
    public boolean A0Y() {
        return ((C28601Fl) C273418w.A0D(this.A01)).A08();
    }

    @Override // com.facebook.phoneid.DeferredInitAbstractPhoneIdProviderDelegate
    public boolean A0Z() {
        return ((C28601Fl) C273418w.A0D(this.A01)).A09();
    }
}
