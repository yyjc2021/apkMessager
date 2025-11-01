package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC46513MCj;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.C32541aD;
import p000X.C32551aE;
import p000X.C32631aO;
import p000X.C46512MCi;
import p000X.C47881Mpq;
import p000X.C57109Sec;
import p000X.C57110Sed;
import p000X.C57111See;
import p000X.C58415TEf;
import p000X.C59395Tnc;
import p000X.C59396Tnd;
import p000X.C59397Tne;
import p000X.C59398Tnf;
import p000X.C59399Tng;
import p000X.C59400Tnh;
import p000X.C59401Tni;
import p000X.C59402Tnj;
import p000X.MCo;
import p000X.PMS;
import p000X.Sfs;
import p000X.Sft;
import p000X.TCG;
import p000X.TS2;

/* loaded from: classes11.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        C32541aD c32541aD = C58415TEf.A01;
        C32551aE c32551aEA0s = AbstractC56225RyY.A0s(C47881Mpq.class);
        AbstractC56225RyY.A1F(c32551aEA0s, TS2.class, 1);
        C32541aD c32541aDA0t = AbstractC56225RyY.A0t(c32551aEA0s, C59395Tnc.A00);
        C32541aD c32541aDA0t2 = AbstractC56225RyY.A0t(AbstractC56225RyY.A0s(PMS.class), C59396Tnd.A00);
        C32551aE c32551aEA0s2 = AbstractC56225RyY.A0s(C57109Sec.class);
        AbstractC56225RyY.A1F(c32551aEA0s2, Sft.class, 2);
        C32541aD c32541aDA0t3 = AbstractC56225RyY.A0t(c32551aEA0s2, C59397Tne.A00);
        C32551aE c32551aEA0s3 = AbstractC56225RyY.A0s(C57111See.class);
        c32551aEA0s3.A02(new C32631aO(PMS.class, 1, 1));
        C32541aD c32541aDA0t4 = AbstractC56225RyY.A0t(c32551aEA0s3, C59398Tnf.A00);
        C32541aD c32541aDA0t5 = AbstractC56225RyY.A0t(AbstractC56225RyY.A0s(TCG.class), C59399Tng.A00);
        C32551aE c32551aEA0s4 = AbstractC56225RyY.A0s(C57110Sed.class);
        AbstractC56225RyY.A1F(c32551aEA0s4, TCG.class, 1);
        C32541aD c32541aDA0t6 = AbstractC56225RyY.A0t(c32551aEA0s4, C59400Tnh.A00);
        C32551aE c32551aEA0s5 = AbstractC56225RyY.A0s(Sfs.class);
        AbstractC56225RyY.A1F(c32551aEA0s5, TS2.class, 1);
        C32541aD c32541aDA0t7 = AbstractC56225RyY.A0t(c32551aEA0s5, C59401Tni.A00);
        C32551aE c32551aEA0s6 = AbstractC56225RyY.A0s(Sft.class);
        c32551aEA0s6.A01 = 1;
        c32551aEA0s6.A02(new C32631aO(Sfs.class, 1, 1));
        C32541aD c32541aDA0t8 = AbstractC56225RyY.A0t(c32551aEA0s6, C59402Tnj.A00);
        MCo mCo = AbstractC46513MCj.A00;
        Object[] objArr = {c32541aD, c32541aDA0t, c32541aDA0t2, c32541aDA0t3, c32541aDA0t4, c32541aDA0t5, c32541aDA0t6, c32541aDA0t7, c32541aDA0t8};
        int i = 0;
        while (objArr[i] != null) {
            i++;
            if (i >= 9) {
                return new C46512MCi(objArr, 9);
            }
        }
        throw AnonymousClass001.A0R(AbstractC10760Rg.A0V("at index ", i));
    }
}
