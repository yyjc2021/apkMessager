package p000X;

import com.facebook.common.dextricks.DexStore;
import com.facebook.zero.sdk.json.JSONObjectImpl;
import java.io.IOException;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tme, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59342Tme implements InterfaceC60130U9u {
    public final C30471Nz A00;
    public final TRn A01;
    public final C47989Mre A02;
    public final ND7 A03;

    public C59342Tme(C30471Nz c30471Nz, TRn tRn, C47989Mre c47989Mre, ND7 nd7) {
        this.A02 = c47989Mre;
        this.A00 = c30471Nz;
        this.A01 = tRn;
        this.A03 = nd7;
    }

    public TD6 A00() {
        C30441Nv c30441NvA02;
        JSONObjectImpl jSONObjectImplA00;
        boolean zA05;
        String strA04;
        long jLongValue;
        String strA00 = this.A00.A00("cs_key");
        if (strA00 == null) {
            return new TD6(new TBI(new C30441Nv()), new C1O1(), false, false);
        }
        try {
            JSONObjectImpl jSONObjectImplA002 = C3LH.A01.A00(strA00);
            try {
                c30441NvA02 = jSONObjectImplA002.A00(DexStore.CONFIG_FILENAME).A02("urlConfigs");
            } catch (IOException unused) {
                c30441NvA02 = null;
            }
            C30441Nv c30441Nv = new C30441Nv();
            if (c30441NvA02 != null) {
                Iterator it = c30441NvA02.iterator();
                while (it.hasNext()) {
                    JSONObjectImpl jSONObjectImplA003 = ((C3CX) it.next()).A00();
                    String strA042 = null;
                    try {
                        strA04 = jSONObjectImplA003.A04("key");
                    } catch (IOException unused2) {
                        strA04 = null;
                    }
                    try {
                        strA042 = jSONObjectImplA003.A04("url");
                    } catch (IOException unused3) {
                    }
                    try {
                        jLongValue = jSONObjectImplA003.A03("cooldownSec").longValue();
                    } catch (IOException unused4) {
                        jLongValue = 0;
                    }
                    Sh0 sh0 = new Sh0();
                    sh0.A01 = strA04;
                    sh0.A02 = strA042;
                    sh0.A00 = jLongValue;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c30441Nv.A00(sh0);
                }
            }
            TBI tbi = new TBI(c30441Nv);
            try {
                jSONObjectImplA00 = jSONObjectImplA002.A00("lastPingStartTimeMap");
            } catch (IOException unused5) {
                jSONObjectImplA00 = null;
            }
            C1O1 c1o1 = new C1O1();
            if (jSONObjectImplA00 != null) {
                Iterator it2 = jSONObjectImplA00.A01().iterator();
                while (it2.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it2);
                    C24750yX.A0G(strA0h, 0);
                    AbstractC38141kx abstractC38141kxA0G = jSONObjectImplA00.nodeInner.A0G(strA0h);
                    if (abstractC38141kxA0G == null) {
                        throw new IOException(AbstractC10760Rg.A0Z(strA0h, " not found"));
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (!abstractC38141kxA0G.A0W()) {
                        throw new IOException("node is not numeric");
                    }
                    AbstractC56224RyX.A1F(c1o1, strA0h, Long.valueOf(abstractC38141kxA0G.A0A()));
                }
            }
            boolean zA052 = false;
            try {
                zA05 = jSONObjectImplA002.A05("carrierSignalEnabled");
            } catch (IOException unused6) {
                zA05 = false;
            }
            try {
                zA052 = jSONObjectImplA002.A05("periodicPingActionNotPersisted");
            } catch (IOException unused7) {
            }
            return new TD6(tbi, c1o1, zA05, zA052);
        } catch (IOException unused8) {
            return new TD6(new TBI(new C30441Nv()), new C1O1(), false, false);
        }
    }

    @Override // p000X.InterfaceC60130U9u
    public C30441Nv Atv() {
        C30441Nv c30441Nv = new C30441Nv();
        ND7 nd7 = this.A03;
        O1E o1e = new O1E();
        o1e.A00 = nd7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(o1e);
        C47989Mre c47989Mre = this.A02;
        O1D o1d = new O1D();
        o1d.A00 = c47989Mre;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(o1d);
        C30471Nz c30471Nz = this.A00;
        C59313Tm4 c59313Tm4 = new C59313Tm4();
        c59313Tm4.A00 = c30471Nz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(c59313Tm4);
        TRn tRn = this.A01;
        C59312Tm3 c59312Tm3 = new C59312Tm3();
        c59312Tm3.A00 = tRn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(c59312Tm3);
        return c30441Nv;
    }

    @Override // p000X.InterfaceC60130U9u
    public C30441Nv BBX() {
        C30441Nv c30441Nv = new C30441Nv();
        c30441Nv.A00(new SO8());
        c30441Nv.A00(new SOW());
        c30441Nv.A00(new SOX());
        c30441Nv.A00(new SOE());
        c30441Nv.A00(new SOB());
        return c30441Nv;
    }
}
