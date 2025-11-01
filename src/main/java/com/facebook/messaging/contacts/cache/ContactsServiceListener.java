package com.facebook.messaging.contacts.cache;

import android.content.Context;
import com.facebook.inject.FbInjector;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28231Dh;
import p000X.C30201ECu;
import p000X.C49Y;
import p000X.C4BJ;
import p000X.C4EB;
import p000X.InterfaceC09450Kv;

/* loaded from: classes4.dex */
public final class ContactsServiceListener {
    public Context A00;
    public C4EB A01;
    public final C4BJ A02 = (C4BJ) C272118f.A01(66262);
    public final C49Y A03;
    public final C273418w A04;
    public final InterfaceC09450Kv A05;

    public ContactsServiceListener() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        C24750yX.A0B(contextA00);
        this.A03 = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A04 = C273518x.A00(99637);
        this.A05 = new C30201ECu(this, 2);
    }
}
