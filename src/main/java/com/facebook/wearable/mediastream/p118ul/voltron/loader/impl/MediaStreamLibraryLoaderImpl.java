package com.facebook.wearable.mediastream.p118ul.voltron.loader.impl;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165607oQ;
import p000X.AbstractC95744e2;
import p000X.AnonymousClass001;
import p000X.C02A;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28999Dkp;
import p000X.C29008Dky;
import p000X.C42911uX;
import p000X.C48M;
import p000X.C60942pY;
import p000X.C60962pa;
import p000X.C95754e3;
import p000X.GT0;
import p000X.HDR;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC36364HPp;
import p000X.QZV;

/* loaded from: classes7.dex */
public final class MediaStreamLibraryLoaderImpl {
    public final C273418w A00 = C273518x.A00(98308);
    public final C273418w A02 = C273518x.A00(99112);
    public final C273418w A01 = AbstractC165607oQ.A0K();
    public final List A03 = AnonymousClass001.A0t();
    public final C48M A04 = new C42911uX();

    /* JADX WARN: Removed duplicated region for block: B:68:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, C60942pY c60942pY, MediaStreamLibraryLoaderImpl mediaStreamLibraryLoaderImpl, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        C48M c48m;
        Object obj;
        C60962pa c60962pa;
        if (C29008Dky.A02(25, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(mediaStreamLibraryLoaderImpl, interfaceC09350Kg, 25);
            }
        }
        Object obj2 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(obj2);
            c48m = mediaStreamLibraryLoaderImpl.A04;
            c29008Dky.A01 = mediaStreamLibraryLoaderImpl;
            c29008Dky.A02 = fbUserSession;
            c29008Dky.A03 = c60942pY;
            c29008Dky.A04 = c48m;
            c29008Dky.A00 = 1;
            obj = fbUserSession;
            if (c48m.Bej(c29008Dky) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c48m = (C48M) c29008Dky.A04;
            c60942pY = (C60942pY) c29008Dky.A03;
            Object obj3 = c29008Dky.A02;
            mediaStreamLibraryLoaderImpl = (MediaStreamLibraryLoaderImpl) c29008Dky.A01;
            C0AX.A01(obj2);
            obj = obj3;
        }
        try {
            if (c60942pY.A09() && (c60962pa = (C60962pa) c60942pY.A04()) != null && c60962pa.A04) {
                C95754e3 c95754e3 = AbstractC95744e2.A01;
                c95754e3.A00("sup:MediaStreamLibraryLoader", "Successfully Loaded supmediastreamcontroller.  Initialize and execute on success callbacks.");
                C0M4 c0m4 = mediaStreamLibraryLoaderImpl.A02.A00;
                GT0 gt0 = (GT0) c0m4.get();
                C24750yX.A0G(obj, 0);
                QZV qzvB1q = gt0.A00;
                if (qzvB1q == null) {
                    qzvB1q = ((InterfaceC36364HPp) C272118f.A01(245760)).B1q();
                }
                gt0.A00 = qzvB1q;
                if (AnonymousClass001.A1N(GT0.A07(gt0) ? 1 : 0)) {
                    if (((GT0) c0m4.get()).A01 != null) {
                        List list = mediaStreamLibraryLoaderImpl.A03;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            it.next();
                        }
                        Iterator it2 = arrayListA0t.iterator();
                        if (it2.hasNext()) {
                            it2.next();
                            throw AnonymousClass001.A0R("onSuccess");
                        }
                    }
                    QZV qzv = ((GT0) c0m4.get()).A00;
                    if (qzv != null) {
                        C273418w.A0E(mediaStreamLibraryLoaderImpl.A01).execute(new HDR(qzv, mediaStreamLibraryLoaderImpl));
                    }
                    c95754e3.A00("sup:MediaStreamLibraryLoader", "Module supmediastreamcontroller successfully loaded and initialized");
                    return C0Es.A00;
                }
            }
            AbstractC95744e2.A01.A02("sup:MediaStreamLibraryLoader", "Failure to load and initialize supmediastreamcontroller.  Execute on failure callbacks.", null);
            Iterator it3 = mediaStreamLibraryLoaderImpl.A03.iterator();
            if (!it3.hasNext()) {
                return C0Es.A00;
            }
            it3.next();
            throw AnonymousClass001.A0R("onFailure");
        } finally {
            c48m.DGa(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(MediaStreamLibraryLoaderImpl mediaStreamLibraryLoaderImpl, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C28999Dkp c28999Dkp;
        C48M c48m;
        if (C28999Dkp.A00(5, interfaceC09350Kg)) {
            c28999Dkp = (C28999Dkp) interfaceC09350Kg;
            int i = c28999Dkp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28999Dkp.A00 = i - Integer.MIN_VALUE;
            } else {
                c28999Dkp = new C28999Dkp(mediaStreamLibraryLoaderImpl, interfaceC09350Kg, 5);
            }
        }
        Object obj = c28999Dkp.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c28999Dkp.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c48m = mediaStreamLibraryLoaderImpl.A04;
            c28999Dkp.A01 = mediaStreamLibraryLoaderImpl;
            c28999Dkp.A02 = null;
            c28999Dkp.A03 = c48m;
            c28999Dkp.A05 = z;
            c28999Dkp.A00 = 1;
            if (c48m.Bej(c28999Dkp) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            z = c28999Dkp.A05;
            c48m = (C48M) c28999Dkp.A03;
            mediaStreamLibraryLoaderImpl = (MediaStreamLibraryLoaderImpl) c28999Dkp.A01;
            C0AX.A01(obj);
        }
        try {
            C02A c02aA00 = C02A.A03.A00();
            boolean z2 = false;
            if (c02aA00.A07("supmediastreamcontroller") || c02aA00.A06("supmediastreamcontroller")) {
                GT0 gt0 = (GT0) C273418w.A0D(mediaStreamLibraryLoaderImpl.A02);
                if (gt0.A01 != null && gt0.A00 != null) {
                    z2 = true;
                }
            }
            if (z2) {
                C0Es c0Es = C0Es.A00;
                c48m.DGa(null);
                AbstractC95744e2.A01.A01("sup:MediaStreamLibraryLoader", "supmediastreamcontroller already loaded.  Execute callback immediately");
                return c0Es;
            }
            AbstractC95744e2.A01.A00("sup:MediaStreamLibraryLoader", "supmediastreamcontroller not yet loaded.  Add callback to list");
            if (z) {
                mediaStreamLibraryLoaderImpl.A03.add(0, null);
            } else {
                mediaStreamLibraryLoaderImpl.A03.add(null);
            }
            return C0Es.A00;
        } finally {
            c48m.DGa(null);
        }
    }
}
