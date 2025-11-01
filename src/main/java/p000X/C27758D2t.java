package p000X;

import com.facebook.messaging.magicwords.model.MagicWord;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.D2t */
/* loaded from: classes6.dex */
public final class C27758D2t {
    public final C273418w A00 = C273518x.A00(67916);
    public final ImmutableMap A01;

    public C27758D2t() {
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        Iterator itA12 = AnonymousClass001.A12(C3FE.A00);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            String strA0i = AnonymousClass001.A0i(entryA13);
            if (strA0i != null) {
                String strA0j = AnonymousClass001.A0j(entryA13);
                if (strA0j != null) {
                    builder.put(key, new MagicWord(1L, strA0i, -3, strA0j));
                } else {
                    C2N6.A07(strA0j, "keyword");
                }
            } else {
                C2N6.A07(strA0i, "emojiString");
            }
            throw C0RU.createAndThrow();
        }
        this.A01 = AbstractC93744aC.A0R(builder);
    }

    public static final ImmutableMap A00(C27758D2t c27758D2t) {
        C066307b c066307b = new C066307b(1, C18N.A08(C273418w.A09(c27758D2t.A00), 36596574516874690L));
        ArrayList arrayListA1R = AnonymousClass177.A1R(c066307b);
        Iterator it = c066307b.iterator();
        while (it.hasNext()) {
            int iA03 = AbstractC22352AkD.A03(it);
            String strA0V = AbstractC10760Rg.A0V("magic_word_", iA03);
            String strA0V2 = AbstractC10760Rg.A0V("magic_word_", iA03);
            if (strA0V2 == null) {
                C2N6.A07(strA0V2, "keyword");
                throw C0RU.createAndThrow();
            }
            AbstractC22356AkH.A1V(strA0V, new MagicWord(-1L, "", -1, strA0V2), arrayListA1R);
        }
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(C05A.A08(arrayListA1R));
        C24750yX.A0C(immutableMapCopyOf);
        return immutableMapCopyOf;
    }
}
