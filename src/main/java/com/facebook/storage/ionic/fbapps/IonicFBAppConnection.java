package com.facebook.storage.ionic.fbapps;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import p000X.AbstractC38251l8;
import p000X.AbstractC89874Hd;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C103354sR;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2OT;
import p000X.InterfaceC88924Cq;
import p000X.OCJ;

/* loaded from: classes4.dex */
public final class IonicFBAppConnection {
    public long A00;
    public boolean A01;
    public final C103354sR A06;
    public final List A07;
    public final List A08;
    public final C273418w A02 = C273518x.A00(65728);
    public final C273418w A04 = C273518x.A00(68470);
    public final C273418w A03 = C273518x.A00(65727);
    public final C273418w A05 = C273518x.A00(16518);

    public IonicFBAppConnection() {
        long jA0B;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A07 = new ArrayList();
        this.A08 = new ArrayList();
        if (contextA00 == null) {
            C24750yX.A0F(contextA00);
        }
        this.A06 = new C103354sR(contextA00);
        C0M4 c0m4 = ((C2OT) this.A04.A00.get()).A00;
        boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36313686494813751L);
        long jAxI = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AxI(36595161471650451L);
        if (zAc4 && jAxI > 0 && new Random().nextInt() % jAxI == 0) {
            this.A01 = true;
            jA0B = C18N.A0B(C18N.A0N(c0m4), 36595161471453842L);
        } else {
            this.A01 = false;
            jA0B = 0;
        }
        this.A00 = jA0B;
    }

    public static final void A00(IonicFBAppConnection ionicFBAppConnection) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = ionicFBAppConnection.A08;
        synchronized (list) {
            arrayListA0t.addAll(list);
            list.clear();
        }
        List list2 = ionicFBAppConnection.A07;
        synchronized (list2) {
            arrayListA0t.addAll(list2);
            list2.clear();
        }
        if (arrayListA0t.size() > 0) {
            ((AbstractC89874Hd) C273418w.A0D(ionicFBAppConnection.A02)).execute(new OCJ(ionicFBAppConnection, arrayListA0t));
        }
    }

    public final void onAppForeground() {
        if (this.A01) {
            AbstractC38251l8.A02 = C18N.A0B(C18N.A0N(((C2OT) C273418w.A0D(this.A04)).A00), 36595161471715988L);
            AbstractC38251l8.A00 = this;
            AbstractC38251l8.A03 = true;
            A00(this);
        }
    }
}
