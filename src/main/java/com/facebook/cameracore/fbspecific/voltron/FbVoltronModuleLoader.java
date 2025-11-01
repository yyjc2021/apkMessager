package com.facebook.cameracore.fbspecific.voltron;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC165607oQ;
import p000X.AbstractC47486Miv;
import p000X.AnonymousClass001;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C46945MXm;
import p000X.C60842pM;
import p000X.ECF;
import p000X.ECH;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FbVoltronModuleLoader {
    public final C273418w A02 = AbstractC165607oQ.A0O();
    public final C273418w A00 = C273518x.A00(16880);
    public final C273418w A01 = ECF.A0Z();
    public final Map A03 = AnonymousClass001.A0w();

    public final synchronized C46945MXm A00(String str) {
        C46945MXm c46945MXm;
        Map map = this.A03;
        c46945MXm = (C46945MXm) map.get(str);
        if (c46945MXm == null) {
            C60842pM c60842pM = (C60842pM) C273418w.A0D(this.A00);
            C273418w.A0G(this.A02);
            ExecutorService executorServiceA18 = ECH.A18(this.A01);
            c46945MXm = new C46945MXm();
            c46945MXm.A00 = AbstractC47486Miv.A00;
            c46945MXm.A02 = str;
            c46945MXm.A01 = c60842pM;
            c46945MXm.A03 = executorServiceA18;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(str, c46945MXm);
        }
        return c46945MXm;
    }
}
