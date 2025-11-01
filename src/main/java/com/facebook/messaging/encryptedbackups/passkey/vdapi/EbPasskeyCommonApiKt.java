package com.facebook.messaging.encryptedbackups.passkey.vdapi;

import com.facebook.messaging.encryptedbackups.passkey.util.EbApiResultExtensionsKt;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22352AkD;
import p000X.AnonymousClass001;
import p000X.C072509z;
import p000X.C09O;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0MR;
import p000X.C22A;
import p000X.C22I;
import p000X.C22W;
import p000X.C22X;
import p000X.C24750yX;
import p000X.C26063CQg;
import p000X.C27583Cy1;
import p000X.C29006Dkw;
import p000X.C29840DzL;
import p000X.InterfaceC09350Kg;
import p000X.NER;

/* loaded from: classes6.dex */
public abstract class EbPasskeyCommonApiKt {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C22A c22a, C27583Cy1 c27583Cy1, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(25, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(25, interfaceC09350Kg);
            }
        }
        Object objA00 = c29006Dkw.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (c27583Cy1 != null) {
                c27583Cy1.A00("FETCH_VD_METADATA_START");
            }
            C22I c22iA07 = c22a.A07();
            c29006Dkw.A01 = c27583Cy1;
            c29006Dkw.A00 = 1;
            objA00 = EbApiResultExtensionsKt.A00(c22iA07, c29006Dkw);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c27583Cy1 = (C27583Cy1) c29006Dkw.A01;
            C0AX.A01(objA00);
        }
        if ((objA00 instanceof C22W) && c27583Cy1 != null) {
            c27583Cy1.A00("FETCH_VD_METADATA_FAIL");
        }
        if ((objA00 instanceof C22X) && c27583Cy1 != null) {
            c27583Cy1.A00("FETCH_VD_METADATA_SUCCESS");
        }
        return objA00;
    }

    public static final C0MR A01(C26063CQg c26063CQg) {
        C24750yX.A0G(c26063CQg, 0);
        return C09O.A06(C09O.A0A(AbstractC22352AkD.A0v(NER.A00, 37), C09O.A06(C09O.A0A(new C072509z() { // from class: X.E58
            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
            public Object get(Object obj) {
                return ((CZH) obj).A03;
            }
        }, C09O.A05(C29840DzL.A00, AbstractC12100Xa.A0H(c26063CQg.A00))))));
    }
}
