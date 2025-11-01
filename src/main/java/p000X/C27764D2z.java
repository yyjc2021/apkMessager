package p000X;

import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;

/* renamed from: X.D2z */
/* loaded from: classes6.dex */
public final class C27764D2z {
    public static final ImmutableSet A02;
    public final C273418w A00 = C273518x.A00(16437);
    public final C273418w A01 = C273318u.A00(49277);

    static {
        EnumC25972CLs[] enumC25972CLsArrValues = EnumC25972CLs.values();
        ArrayList arrayListA0u = AnonymousClass001.A0u(enumC25972CLsArrValues.length);
        for (EnumC25972CLs enumC25972CLs : enumC25972CLsArrValues) {
            arrayListA0u.add(enumC25972CLs.name());
        }
        ImmutableSet immutableSetA08 = ImmutableSet.A08(AbstractC12100Xa.A0x(arrayListA0u));
        C24750yX.A0C(immutableSetA08);
        A02 = immutableSetA08;
    }
}
