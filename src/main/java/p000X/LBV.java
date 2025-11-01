package p000X;

import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class LBV implements InterfaceC44376Kve {
    public final LBU A00;
    public final LBW A01;

    public LBV(LBU lbu, LBW lbw) {
        this.A00 = lbu;
        this.A01 = lbw;
    }

    @Override // p000X.InterfaceC44376Kve
    public void ATb(LEF lef, C36934Hfk c36934Hfk, String str, Map map, Executor executor) {
        boolean zIsEmpty = map.isEmpty();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Unexpected found non empty params map when attempting to fetch prepackaged cdn payload, ignoring.. [");
        sbA0k.append(map);
        String strA0p = C18P.A0p(sbA0k);
        if (!zIsEmpty) {
            AbstractC36971HgL.A02("BloksPrepackagedBundleFetcher", strA0p);
        }
        LBY lbyA01 = this.A00.A01(str);
        if (lbyA01 == null) {
            c36934Hfk.A02(new C39365Inm(), new Exception(AbstractC10760Rg.A0k("Attempting to fetch a bundle for appId: ", str, " but found no prepackaged config")));
        } else {
            this.A01.A00(new C48004Mrv(this, c36934Hfk, lbyA01), lbyA01.A02, executor);
        }
    }
}
