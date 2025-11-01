package com.facebook.quickpromotion.filterextensions.impl;

import com.facebook.proxygen.LigerSamplePolicy;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C119215jh;
import p000X.C119245jk;
import p000X.C119255jl;
import p000X.C119285jo;
import p000X.C186458q2;
import p000X.C186468q3;
import p000X.C22689App;
import p000X.C27048Cnz;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2C4;
import p000X.C5U2;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC119305js;
import p000X.InterfaceC162757jJ;

/* loaded from: classes4.dex */
public final class PostLoadInitializer {
    public final C273418w A00 = C273518x.A00(65727);
    public final C119215jh A01;

    public PostLoadInitializer(C119215jh c119215jh) {
        this.A01 = c119215jh;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(PostLoadInitializer postLoadInitializer, C119255jl c119255jl, InterfaceC09350Kg interfaceC09350Kg) {
        C186458q2 c186458q2;
        Object c0ak;
        InterfaceC162757jJ interfaceC162757jJ;
        if (C186458q2.A00(7, interfaceC09350Kg)) {
            c186458q2 = (C186458q2) interfaceC09350Kg;
            int i = c186458q2.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186458q2.A00 = i - Integer.MIN_VALUE;
            } else {
                c186458q2 = new C186458q2(postLoadInitializer, interfaceC09350Kg, 7);
            }
        }
        Object obj = c186458q2.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c186458q2.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                C119285jo c119285joA00 = postLoadInitializer.A01.A00(c119255jl);
                if (c119285joA00 == null) {
                    c119285joA00 = null;
                }
                if (c119285joA00 == null) {
                    return C0Es.A00;
                }
                Object obj2 = c119285joA00.A00;
                InterfaceC119305js interfaceC119305js = obj2 instanceof InterfaceC119305js ? (InterfaceC119305js) obj2 : null;
                if (interfaceC119305js != null && (interfaceC162757jJ = (InterfaceC162757jJ) interfaceC119305js) != null) {
                    C2C4 c2c4 = new C2C4();
                    interfaceC162757jJ.BTv(new C27048Cnz(c2c4));
                    C22689App c22689App = new C22689App(c2c4, null, 23);
                    c186458q2.A01 = postLoadInitializer;
                    c186458q2.A02 = c119255jl;
                    c186458q2.A00 = 1;
                    if (C5U2.A00(c186458q2, c22689App, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            }
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c119255jl = (C119255jl) c186458q2.A02;
            postLoadInitializer = (PostLoadInitializer) c186458q2.A01;
            C0AX.A01(obj);
            c0ak = C0Es.A00;
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 != null) {
            C273418w.A06(postLoadInitializer.A00).softReport("PostLoadInitializer", AbstractC10760Rg.A0Z("Error initializing ", c119255jl.A00.type.name()), thA00);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(PostLoadInitializer postLoadInitializer, C119245jk c119245jk, InterfaceC09350Kg interfaceC09350Kg) {
        C186468q3 c186468q3;
        Iterator it;
        Iterator it2;
        if (C186468q3.A00(4, interfaceC09350Kg)) {
            c186468q3 = (C186468q3) interfaceC09350Kg;
            int i = c186468q3.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186468q3.A00 = i - Integer.MIN_VALUE;
            } else {
                c186468q3 = new C186468q3(postLoadInitializer, interfaceC09350Kg, 4);
            }
        }
        Object obj = c186468q3.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c186468q3.A00;
        if (i2 == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            it = ((List) c119245jk.A02.getValue()).iterator();
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                it2 = (Iterator) c186468q3.A02;
                postLoadInitializer = (PostLoadInitializer) c186468q3.A01;
                C0AX.A01(obj);
                while (it2.hasNext()) {
                    C119245jk c119245jk2 = (C119245jk) it2.next();
                    c186468q3.A01 = postLoadInitializer;
                    c186468q3.A02 = it2;
                    c186468q3.A03 = null;
                    c186468q3.A00 = 2;
                    if (A01(postLoadInitializer, c119245jk2, c186468q3) == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            }
            it = (Iterator) c186468q3.A03;
            c119245jk = (C119245jk) c186468q3.A02;
            postLoadInitializer = (PostLoadInitializer) c186468q3.A01;
            C0AX.A01(obj);
        }
        while (it.hasNext()) {
            C119255jl c119255jl = (C119255jl) it.next();
            c186468q3.A01 = postLoadInitializer;
            c186468q3.A02 = c119245jk;
            c186468q3.A03 = it;
            c186468q3.A00 = 1;
            if (A00(postLoadInitializer, c119255jl, c186468q3) == c0ay) {
                return c0ay;
            }
        }
        it2 = ((List) c119245jk.A01.getValue()).iterator();
        while (it2.hasNext()) {
        }
        return C0Es.A00;
    }
}
