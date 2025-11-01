package com.google.mlkit.vision.text.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import p000X.AbstractC46518MCz;
import p000X.AbstractC56225RyY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C32541aD;
import p000X.C32551aE;
import p000X.C46516MCx;
import p000X.C57111See;
import p000X.C59405Tnm;
import p000X.C59406Tnn;
import p000X.MD5;
import p000X.MEG;
import p000X.Sfu;
import p000X.TS2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class TextRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        int i = 0;
        C32551aE c32551aEA0s = AbstractC56225RyY.A0s(MEG.class);
        AbstractC56225RyY.A1F(c32551aEA0s, TS2.class, 1);
        C32541aD c32541aDA0t = AbstractC56225RyY.A0t(c32551aEA0s, C59405Tnm.A00);
        C32551aE c32551aEA0s2 = AbstractC56225RyY.A0s(Sfu.class);
        AbstractC56225RyY.A1F(c32551aEA0s2, MEG.class, 1);
        AbstractC56225RyY.A1F(c32551aEA0s2, C57111See.class, 1);
        C32541aD c32541aDA0t2 = AbstractC56225RyY.A0t(c32551aEA0s2, C59406Tnn.A00);
        MD5 md5 = AbstractC46518MCz.A00;
        Object[] objArr = {c32541aDA0t, c32541aDA0t2};
        while (objArr[i] != null) {
            i++;
            if (i >= 2) {
                C46516MCx c46516MCx = new C46516MCx();
                c46516MCx.A01 = objArr;
                c46516MCx.A00 = 2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c46516MCx;
            }
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(20);
        sbA0l.append("at index ");
        throw AnonymousClass001.A0R(AbstractC93734aB.A1A(sbA0l, i));
    }
}
