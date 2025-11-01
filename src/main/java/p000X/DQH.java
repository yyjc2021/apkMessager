package p000X;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DQH implements E89 {

    /* renamed from: $t */
    public final int f1272$t;
    public final Object A00;
    public final Object A01;

    public DQH(Object obj, Object obj2, int i) {
        this.f1272$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.E89
    public final void CIg(View view, Object obj) {
        switch (this.f1272$t) {
            case 0:
                C24750yX.A0G(obj, 1);
                if (obj instanceof EnumC144606p6) {
                    C144596p5 c144596p5 = (C144596p5) AbstractC165617oR.A0o(this.A00);
                    EnumC144606p6 enumC144606p6 = (EnumC144606p6) obj;
                    C24750yX.A0G(enumC144606p6, 0);
                    C48c c48cEdit = C18P.A0W().edit();
                    c48cEdit.Ck8(c144596p5.A00, enumC144606p6.value);
                    c48cEdit.commit();
                    AbstractC22352AkD.A1U(this.A01, obj);
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(obj, 1);
                C41681s6 c41681s6 = (C41681s6) this.A00;
                String str = (String) obj;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22352AkD.A0U(new Object[]{str}, 4), "updateState:MuteMemberOptionsLayout.updateSelectedMuteLengthIndex");
                }
                C26779CjQ c26779CjQ = (C26779CjQ) this.A01;
                C24750yX.A0G(str, 0);
                c26779CjQ.A00.A0A = str;
                break;
            default:
                C24750yX.A0G(obj, 1);
                AbstractC22352AkD.A1U(this.A00, obj);
                C24485BgY c24485BgY = (C24485BgY) this.A01;
                Function1 function1 = c24485BgY.A02.A00;
                if (function1 != null) {
                    function1.invoke(obj);
                }
                c24485BgY.A04.invoke();
                break;
        }
    }
}
