package p000X;

import com.facebook.base.activity.FbFragmentActivity;
import kotlin.jvm.functions.Function1;

/* renamed from: X.K5a */
/* loaded from: classes8.dex */
public final class C42372K5a implements InterfaceC44223Kt5 {

    /* renamed from: $t */
    public final int f2367$t;
    public final Object A00;

    public C42372K5a(Object obj, int i) {
        this.f2367$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44223Kt5
    public final void Bt3(Integer num) {
        EnumC39815IvM enumC39815IvM;
        switch (this.f2367$t) {
            case 0:
                C24750yX.A0G(num, 0);
                Function1 function1 = (Function1) this.A00;
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    enumC39815IvM = EnumC39815IvM.A05;
                } else if (iIntValue == 1) {
                    enumC39815IvM = EnumC39815IvM.A03;
                } else if (iIntValue == 2) {
                    enumC39815IvM = EnumC39815IvM.A06;
                } else if (iIntValue == 3) {
                    enumC39815IvM = EnumC39815IvM.A02;
                } else {
                    if (iIntValue != 4) {
                        throw C18N.A16();
                    }
                    enumC39815IvM = EnumC39815IvM.A04;
                }
                function1.invoke(enumC39815IvM);
                return;
            case 1:
                ((FbFragmentActivity) this.A00).finish();
                return;
            case 2:
                return;
            default:
                C8JM.A06((C8JM) this.A00, "rooms_lobby_call_details_bottom_sheet_hidden");
                return;
        }
    }
}
