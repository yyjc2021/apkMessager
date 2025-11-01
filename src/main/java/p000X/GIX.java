package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class GIX {
    public C36051h5 A00;
    public C34027G0u A01;
    public final C273418w A02 = C273518x.A00(99344);

    public static final ImmutableList A00(C36061h6 c36061h6) {
        ImmutableList immutableList = c36061h6.A08;
        ImmutableList immutableList2 = c36061h6.A03;
        ImmutableList immutableList3 = c36061h6.A07;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        arrayListA0t.addAll(AbstractC33268Fmi.A00(immutableList, hashSetA0x));
        if (C18P.A1P(66275)) {
            arrayListA0t.addAll(AbstractC33268Fmi.A00(immutableList2, hashSetA0x));
        }
        if (immutableList3 != null) {
            arrayListA0t.addAll(AbstractC33268Fmi.A00(immutableList3, hashSetA0x));
        }
        C0VB.A02(arrayListA0t, new C36131HFv(arrayListA0t));
        return C18N.A0d(arrayListA0t);
    }
}
