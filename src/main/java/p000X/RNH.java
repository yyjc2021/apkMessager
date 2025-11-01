package p000X;

import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class RNH implements Runnable {
    public static final String __redex_internal_original_name = "NoFaceTrackerChallenge$challengeStepsIteration$1";
    public final /* synthetic */ C53481QJg A00;

    public RNH(C53481QJg c53481QJg) {
        this.A00 = c53481QJg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EnumC39886IwV enumC39886IwV;
        C53481QJg c53481QJg = this.A00;
        R2L r2l = c53481QJg.A02;
        if (r2l.A08()) {
            r2l.A06();
            return;
        }
        Q7X.A00(c53481QJg.A00, false);
        InterfaceC55915RsI interfaceC55915RsI = c53481QJg.A03;
        EnumC39886IwV enumC39886IwVA04 = r2l.A04();
        if (r2l.A08()) {
            enumC39886IwV = null;
        } else {
            List listUnmodifiableList = Collections.unmodifiableList(r2l.A0A.A03);
            C24750yX.A0C(listUnmodifiableList);
            enumC39886IwV = (EnumC39886IwV) listUnmodifiableList.get(r2l.A03 + 1);
        }
        interfaceC55915RsI.CWL(enumC39886IwVA04, enumC39886IwV, new RNG(c53481QJg));
    }
}
