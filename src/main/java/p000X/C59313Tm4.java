package p000X;

import com.facebook.common.dextricks.DexStore;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: X.Tm4, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59313Tm4 implements U8a {
    public C30471Nz A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SNB) {
            SNB snb = (SNB) abstractC57240SjS;
            try {
                C30471Nz c30471Nz = this.A00;
                TD6 td6 = snb.A00;
                C3LH c3lh = C3LH.A01;
                C3Jz c3Jz = new C3Jz();
                TBI tbi = td6.A00;
                if (tbi != null) {
                    C3Jz c3Jz2 = new C3Jz();
                    C30441Nv c30441Nv = tbi.A00;
                    C30441Nv c30441Nv2 = new C30441Nv();
                    Iterator it = c30441Nv.iterator();
                    while (it.hasNext()) {
                        Sh0 sh0 = (Sh0) it.next();
                        C3J0 c3j0 = c3lh.A00;
                        C3Jz c3Jz3 = new C3Jz();
                        String str = sh0.A01;
                        if (str != null) {
                            c3Jz3.A05("key", str);
                        }
                        String str2 = sh0.A02;
                        if (str2 != null) {
                            c3Jz3.A05("url", str2);
                        }
                        c3Jz3.A03(Long.valueOf(sh0.A00), "cooldownSec");
                        c30441Nv2.A00(c3j0.A00(c3Jz3.A00()));
                    }
                    c3Jz2.A02(c30441Nv2, "urlConfigs");
                    c3Jz.A01(c3Jz2.A00(), DexStore.CONFIG_FILENAME);
                }
                C1O1 c1o1 = td6.A01;
                if (c1o1 != null) {
                    C3Jz c3Jz4 = new C3Jz();
                    Iterator itA00 = C59351Tmn.A00(c1o1);
                    while (itA00.hasNext()) {
                        Sfj sfj = (Sfj) itA00.next();
                        c3Jz4.A03((Long) sfj.A01, (String) sfj.A00);
                    }
                    c3Jz.A01(c3Jz4.A00(), "lastPingStartTimeMap");
                }
                c3Jz.A04("carrierSignalEnabled", Boolean.valueOf(td6.A02));
                c3Jz.A04("periodicPingActionNotPersisted", Boolean.valueOf(td6.A03));
                c30471Nz.A01("cs_key", C24750yX.A03(c3Jz.A00().nodeInner));
            } catch (IOException unused) {
            }
        }
    }
}
