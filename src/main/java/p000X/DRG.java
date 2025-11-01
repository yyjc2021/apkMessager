package p000X;

import android.view.View;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class DRG implements UBW {

    /* renamed from: $t */
    public final int f1283$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public DRG(int i, Object obj, Object obj2, boolean z) {
        this.f1283$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = z;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        C0WC c0wc;
        C22456Alw c22456AlwA0Y;
        C22454Alu c22454Alu;
        Object value;
        Object value2;
        switch (this.f1283$t) {
            case 0:
                AbstractC27651CzM abstractC27651CzM = ((C24318Bdr) this.A01).A01;
                Object obj = this.A00;
                boolean z = !this.A02;
                C24750yX.A0G(obj, 0);
                AiBotCreationViewModel aiBotCreationViewModel = ((C0C) abstractC27651CzM).A0A;
                if (aiBotCreationViewModel != null && (c22456AlwA0Y = AbstractC22353AkE.A0Y((c0wc = aiBotCreationViewModel.A0G))) != null && (c22454Alu = c22456AlwA0Y.A04) != null) {
                    ArrayList arrayListA0r = AbstractC22352AkD.A0r(c22454Alu.A01);
                    Iterator it = arrayListA0r.iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            int i2 = i + 1;
                            C23949BSm c23949BSm = (C23949BSm) it.next();
                            CMC cmc = (CMC) c23949BSm.A00;
                            if (cmc == obj) {
                                String str = c23949BSm.A02;
                                String str2 = c23949BSm.A01;
                                C24750yX.A0G(str, 0);
                                arrayListA0r.set(i, new C23949BSm(cmc, str, str2, z));
                            } else {
                                i = i2;
                            }
                        }
                    }
                    C22454Alu c22454AluA00 = C22454Alu.A00(c22454Alu, null, null, null, null, null, AbstractC12100Xa.A0m(arrayListA0r), null, 479);
                    do {
                        value = c0wc.getValue();
                    } while (!c0wc.AH4(value, AbstractC22360AkL.A0Z(c22454AluA00, value)));
                }
                break;
            case 1:
                AbstractC27651CzM abstractC27651CzM2 = ((C25199BsA) this.A01).A03;
                Object obj2 = this.A00;
                boolean z2 = !this.A02;
                AiBotCreationViewModel aiBotCreationViewModel2 = ((C0C) abstractC27651CzM2).A0A;
                if (aiBotCreationViewModel2 != null) {
                    C0WC c0wc2 = aiBotCreationViewModel2.A0F;
                    ArrayList arrayListA0r2 = AbstractC22352AkD.A0r(AbstractC22353AkE.A0P(c0wc2).A00);
                    Iterator it2 = arrayListA0r2.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            int i4 = i3 + 1;
                            C23949BSm c23949BSm2 = (C23949BSm) it2.next();
                            CMC cmc2 = (CMC) c23949BSm2.A00;
                            if (cmc2 == obj2) {
                                String str3 = c23949BSm2.A02;
                                String str4 = c23949BSm2.A01;
                                C24750yX.A0G(str3, 0);
                                arrayListA0r2.set(i3, new C23949BSm(cmc2, str3, str4, z2));
                            } else {
                                i3 = i4;
                            }
                        }
                    }
                    do {
                        value2 = c0wc2.getValue();
                    } while (!c0wc2.AH4(value2, C22455Alv.A00((C22455Alv) value2, null, null, null, null, null, AbstractC12100Xa.A0m(arrayListA0r2), 31)));
                }
                break;
            case 2:
                AbstractC22354AkF.A1Y(this.A00, (Function2) this.A01, !this.A02);
                break;
            case 3:
                C2JG c2jg = (C2JG) this.A00;
                boolean z3 = !this.A02;
                AbstractC22355AkG.A1P(c2jg, z3);
                ((C25167BrY) this.A01).A01.A01.A08 = z3;
                break;
        }
    }
}
