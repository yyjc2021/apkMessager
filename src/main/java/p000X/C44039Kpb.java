package p000X;

import android.animation.AnimatorSet;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kpb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44039Kpb extends C0RQ implements Function2 {
    public static final C44039Kpb A00 = new C44039Kpb();

    public C44039Kpb() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C37300Hmo c37300Hmo = (C37300Hmo) obj2;
        C24750yX.A0G(c37300Hmo, 1);
        List listA00 = C37300Hmo.A00(c37300Hmo.A0C, c37300Hmo, 0);
        List listA002 = C37300Hmo.A00(c37300Hmo.A0D, c37300Hmo, 1);
        List listA003 = C37300Hmo.A00(c37300Hmo.A0B, c37300Hmo, 2);
        AnimatorSet animatorSet = c37300Hmo.A00;
        animatorSet.playTogether(AbstractC12100Xa.A0e(listA002, AbstractC12100Xa.A0e(listA003, listA00)));
        C36896Hf6.A00(animatorSet, c37300Hmo, 37);
        c37300Hmo.A0E = true;
        C0ID.A00(animatorSet);
        return new C2K7(C43746KkU.A00(c37300Hmo, 21));
    }
}
