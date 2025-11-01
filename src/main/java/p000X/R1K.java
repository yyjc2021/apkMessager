package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R1K implements InterfaceC161927hu {
    public Integer A00;
    public boolean A01;

    @Override // p000X.InterfaceC161927hu
    public InterfaceC163437kS DF3(C111875Me c111875Me, C5MC c5mc, AbstractC50929OhB abstractC50929OhB) {
        if (!c5mc.A0N) {
            QSc.A00("Animation contains merge paths but they are disabled.");
            return null;
        }
        R16 r16 = new R16();
        r16.A00 = AbstractC36435HSq.A0W();
        r16.A02 = AbstractC36435HSq.A0W();
        r16.A01 = AbstractC36435HSq.A0W();
        r16.A04 = AnonymousClass001.A0t();
        r16.A03 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r16;
    }

    public String toString() {
        String str;
        Integer num = this.A00;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "ADD";
                    break;
                case 2:
                    str = "SUBTRACT";
                    break;
                case 3:
                    str = "INTERSECT";
                    break;
                case 4:
                    str = "EXCLUDE_INTERSECTIONS";
                    break;
                default:
                    str = "MERGE";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        return AbstractC10760Rg.A0a("MergePaths{mode=", str, '}');
    }
}
