package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O1C implements OX7 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48065Msz A01;
    public final /* synthetic */ C47989Mre A02;

    public O1C(FbUserSession fbUserSession, C48065Msz c48065Msz, C47989Mre c47989Mre) {
        this.A02 = c47989Mre;
        this.A01 = c48065Msz;
        this.A00 = fbUserSession;
    }

    @Override // p000X.OX7
    public void C4t() {
        C48065Msz c48065Msz = this.A01;
        U8U u8u = c48065Msz.A00;
        C56660SNr c56660SNr = new C56660SNr((SN7) c48065Msz.A02);
        c56660SNr.A00 = null;
        c56660SNr.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        u8u.AOu(c56660SNr);
    }

    @Override // p000X.OX7
    public void CY4(C45853LlI c45853LlI) {
        C45851LlG c45851LlG;
        TBI tbi;
        U8U u8u;
        boolean z;
        C56660SNr c56660SNr;
        C48065Msz c48065Msz;
        if (c45853LlI != null) {
            try {
                if (((C45852LlH) c45853LlI.A0O(C45852LlH.class, 1426042692)) == null || (c45851LlG = (C45851LlG) ((C45852LlH) c45853LlI.A0O(C45852LlH.class, 1426042692)).A0L(-1384270571, C45851LlG.class, -912773242)) == null) {
                    c48065Msz = this.A01;
                    tbi = new TBI(new C30441Nv());
                    u8u = c48065Msz.A00;
                    z = true;
                    c56660SNr = new C56660SNr((SN7) c48065Msz.A02);
                } else {
                    C47989Mre c47989Mre = this.A02;
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c45851LlG, C45850LlF.class, 660173473, 893373100);
                    C30441Nv c30441Nv = new C30441Nv();
                    Iterator<E> it = immutableListA0x.iterator();
                    while (it.hasNext()) {
                        C45850LlF c45850LlF = (C45850LlF) it.next();
                        if (c45850LlF.A0t(106079) == null || c45850LlF.A0o() == null) {
                            C18N.A0I(c47989Mre.A01).DBI("CarrierSignalConfigFetcherHandlerImpl", AbstractC93724aA.A00(1015));
                        } else {
                            String strA0t = c45850LlF.A0t(106079);
                            String strA0o = c45850LlF.A0o();
                            long intValue = c45850LlF.getIntValue(-546109589);
                            Sh0 sh0 = new Sh0();
                            sh0.A01 = strA0t;
                            sh0.A02 = strA0o;
                            sh0.A00 = intValue;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c30441Nv.A00(sh0);
                        }
                    }
                    tbi = new TBI(c30441Nv);
                    C48065Msz c48065Msz2 = this.A01;
                    u8u = c48065Msz2.A00;
                    z = true;
                    c56660SNr = new C56660SNr((SN7) c48065Msz2.A02);
                }
            } catch (Throwable unused) {
                C48065Msz c48065Msz3 = this.A01;
                U8U u8u2 = c48065Msz3.A00;
                C56660SNr c56660SNr2 = new C56660SNr((SN7) c48065Msz3.A02);
                c56660SNr2.A00 = null;
                c56660SNr2.A01 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                u8u2.AOu(c56660SNr2);
                return;
            }
        } else {
            c48065Msz = this.A01;
            tbi = new TBI(new C30441Nv());
            u8u = c48065Msz.A00;
            z = true;
            c56660SNr = new C56660SNr((SN7) c48065Msz.A02);
        }
        c56660SNr.A00 = tbi;
        c56660SNr.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        u8u.AOu(c56660SNr);
    }
}
