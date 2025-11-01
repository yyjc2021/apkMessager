package com.facebook.messenger.app.preload;

import android.content.Context;
import android.os.Looper;
import com.facebook.inject.FbInjector;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.C056902k;
import p000X.C0NJ;
import p000X.C0RG;
import p000X.C16320gt;
import p000X.C16390h0;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC056402f;
import p000X.InterfaceC88614Az;
import p000X.RunnableC72923Ws;

/* loaded from: classes3.dex */
public final class MessengerLightSharedPreferencesCache implements C0NJ {
    public InterfaceC056402f A00;
    public final C16390h0 A01;
    public final C273418w A02 = C273518x.A00(147528);
    public final Set A03 = new CopyOnWriteArraySet();
    public final AtomicBoolean A05 = new AtomicBoolean(false);
    public final AtomicBoolean A04 = new AtomicBoolean(false);

    public MessengerLightSharedPreferencesCache() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = C16320gt.A01(contextA00);
    }

    @Override // p000X.C0NJ
    public void Ced(InterfaceC056402f interfaceC056402f) {
        C16390h0 c16390h0 = this.A01;
        if ((c16390h0.A4X || (c16390h0.A4Y && C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper()))) && this.A03.add(((C056902k) interfaceC056402f).A05) && this.A05.compareAndSet(false, true) && this.A04.get()) {
            ((InterfaceC88614Az) C273418w.A0D(this.A02)).DDo(C0RG.A0C, C0RG.A01, new RunnableC72923Ws(this), "Flush shared preferences cache");
        }
    }
}
