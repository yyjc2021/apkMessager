package p000X;

import com.facebook.messaging.magicwords.model.MagicWord;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.Fkd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33140Fkd {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImmutableMap A00(C31076Egf c31076Egf) {
        int i;
        if (c31076Egf == null) {
            ImmutableMap immutableMap = RegularImmutableMap.A03;
            C24750yX.A0C(immutableMap);
            return immutableMap;
        }
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c31076Egf, C31075Ege.class, 1442738583, 1392755561);
        ImmutableMap.Builder builderA15 = ECF.A15();
        C4GG c4ggA0e = C18N.A0e(immutableListA0x);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
            String strA0t = ht4A0V.A0t(1570560604);
            if (strA0t == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String strA0t2 = ht4A0V.A0t(1590012271);
            if (strA0t2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            long j = Long.parseLong(strA0t2);
            String strA0t3 = ht4A0V.A0t(96632902);
            if (strA0t3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            EnumC32475FLs enumC32475FLs = (EnumC32475FLs) ht4A0V.A0h(EnumC32475FLs.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2126647795);
            if (enumC32475FLs != null) {
                int iOrdinal = enumC32475FLs.ordinal();
                i = 1;
                if (iOrdinal == 4) {
                    i = 0;
                } else if (iOrdinal != 3) {
                    i = 3;
                    if (iOrdinal == 1) {
                        i = 2;
                    } else if (iOrdinal != 2) {
                        i = -2;
                    }
                }
            }
            builderA15.put(strA0t, new MagicWord(j, strA0t3, i, strA0t));
        }
        return AbstractC93744aC.A0R(builderA15);
    }
}
