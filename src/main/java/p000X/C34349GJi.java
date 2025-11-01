package p000X;

import com.google.common.collect.ImmutableList;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.GJi */
/* loaded from: classes7.dex */
public final class C34349GJi {
    public static final Function1 A02 = C36248HKy.A00;
    public static final Function1 A03 = C36249HKz.A00;
    public static final Function1 A00 = C36246HKw.A00;
    public static final Function1 A01 = C36247HKx.A00;

    public final ImmutableList A00(ImmutableList immutableList, boolean z) {
        ImmutableList immutableListM410of;
        ImmutableList immutableListA02;
        if (z) {
            immutableListA02 = !immutableList.isEmpty() ? ImmutableList.copyOf((Collection) AbstractC29301Ir.A06(immutableList, 1)) : ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            Function1 function1 = A02;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                ECJ.A1H(arrayListA0t, it, function1);
            }
            if (arrayListA0t.isEmpty()) {
                immutableListM410of = ImmutableList.m410of();
            } else {
                int size = arrayListA0t.size();
                RoundingMode roundingMode = RoundingMode.CEILING;
                immutableListM410of = ImmutableList.copyOf((Collection) AbstractC29301Ir.A06(arrayListA0t, AbstractC29171Hy.A02(roundingMode, size, AbstractC29171Hy.A02(roundingMode, size, 30))));
            }
            C24750yX.A0C(immutableListM410of);
            builder.addAll(immutableListM410of);
            Function1 function12 = A03;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator<E> it2 = immutableList.iterator();
            while (it2.hasNext()) {
                ECJ.A1H(arrayListA0t2, it2, function12);
            }
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            Iterator it3 = arrayListA0t2.iterator();
            while (it3.hasNext()) {
                builderA0x.add((Object) ImmutableList.m411of(it3.next()));
            }
            builder.addAll(C1C4.A01(builderA0x));
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            C272118f.A01(67424);
            Function1 function13 = A00;
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            Iterator<E> it4 = immutableList.iterator();
            while (it4.hasNext()) {
                ECJ.A1H(arrayListA0t3, it4, function13);
            }
            Iterator it5 = arrayListA0t3.iterator();
            while (it5.hasNext()) {
                builderA0x2.add((Object) ImmutableList.m411of(it5.next()));
            }
            builder.addAll(C1C4.A01(builderA0x2));
            ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
            C272118f.A01(67424);
            Function1 function14 = A01;
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            Iterator<E> it6 = immutableList.iterator();
            while (it6.hasNext()) {
                ECJ.A1H(arrayListA0t4, it6, function14);
            }
            Iterator it7 = arrayListA0t4.iterator();
            while (it7.hasNext()) {
                builderA0x3.add((Object) ImmutableList.m411of(it7.next()));
            }
            immutableListA02 = C1C4.A02(builder, C1C4.A01(builderA0x3));
        }
        C24750yX.A0C(immutableListA02);
        return immutableListA02;
    }
}
