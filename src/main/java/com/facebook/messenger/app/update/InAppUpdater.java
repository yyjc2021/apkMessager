package com.facebook.messenger.app.update;

import android.content.Context;
import com.facebook.inject.FbInjector;
import p000X.AbstractC93734aB;
import p000X.C159857eU;
import p000X.C159867eV;
import p000X.C159877eW;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C46772MPe;
import p000X.C49909O3r;
import p000X.C49910O3s;
import p000X.C49911O3t;
import p000X.C49912O3u;
import p000X.C49913O3v;
import p000X.C7NG;
import p000X.C95794e9;
import p000X.InterfaceC161647hS;
import p000X.OVV;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class InAppUpdater {
    public boolean A00;
    public final OVV A01;
    public static final C95794e9 A04 = new C95794e9();
    public static final C273418w A03 = C273518x.A00(65673);
    public static final C273418w A02 = AbstractC93734aB.A0d();

    public InAppUpdater() {
        InterfaceC161647hS interfaceC161647hS;
        Context context = FbInjector.A02;
        synchronized (C7NG.class) {
            InterfaceC161647hS interfaceC161647hS2 = C7NG.A00;
            interfaceC161647hS = interfaceC161647hS2;
            if (interfaceC161647hS2 == null) {
                Context applicationContext = context.getApplicationContext();
                context = applicationContext != null ? applicationContext : context;
                C46772MPe c46772MPe = new C46772MPe();
                c46772MPe.A00 = context;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C159877eW c159877eW = new C159877eW();
                c159877eW.A06 = c159877eW;
                C49910O3s c49910O3s = new C49910O3s();
                c49910O3s.A00 = c46772MPe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c159877eW.A00 = c49910O3s;
                C49911O3t c49911O3t = new C49911O3t();
                c49911O3t.A00 = c49910O3s;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C159867eV c159867eV = new C159867eV();
                Object obj = C159867eV.A02;
                c159867eV.A01 = obj;
                c159867eV.A00 = c49911O3t;
                c159877eW.A01 = c159867eV;
                C49912O3u c49912O3u = new C49912O3u();
                c49912O3u.A00 = c49910O3s;
                c49912O3u.A01 = c159867eV;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C159867eV c159867eV2 = new C159867eV();
                c159867eV2.A01 = obj;
                c159867eV2.A00 = c49912O3u;
                c159877eW.A02 = c159867eV2;
                C49909O3r c49909O3r = new C49909O3r();
                c49909O3r.A00 = c49910O3s;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C159867eV c159867eV3 = new C159867eV();
                c159867eV3.A01 = obj;
                c159867eV3.A00 = c49909O3r;
                c159877eW.A03 = c159867eV3;
                C49913O3v c49913O3v = new C49913O3v();
                c49913O3v.A00 = c159867eV2;
                c49913O3v.A01 = c159867eV3;
                c49913O3v.A02 = c49910O3s;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C159867eV c159867eV4 = new C159867eV();
                c159867eV4.A01 = obj;
                c159867eV4.A00 = c49913O3v;
                c159877eW.A04 = c159867eV4;
                C159857eU c159857eU = new C159857eU();
                c159857eU.A00 = c159867eV4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C159867eV c159867eV5 = new C159867eV();
                c159867eV5.A01 = obj;
                c159867eV5.A00 = c159857eU;
                c159877eW.A05 = c159867eV5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C7NG.A00 = c159877eW;
                interfaceC161647hS = c159877eW;
            }
        }
        this.A01 = (OVV) ((C159877eW) interfaceC161647hS).A05.DNX();
    }
}
