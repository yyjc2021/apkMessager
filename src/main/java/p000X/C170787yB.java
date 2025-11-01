package p000X;

import com.facebook.xapp.messaging.reactions.model.Reaction;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: X.7yB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170787yB implements Comparator {
    public final C4G6 A00;

    public C170787yB(C4G6 c4g6) {
        this.A00 = c4g6;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Reaction reaction = (Reaction) obj;
        Reaction reaction2 = (Reaction) obj2;
        C24750yX.A0I(reaction, reaction2);
        String str = reaction2.A01;
        int size = "ALL".equals(str) ? Integer.MAX_VALUE : this.A00.AWR(reaction2).size();
        String str2 = reaction.A01;
        int size2 = size - ("ALL".equals(str2) ? Integer.MAX_VALUE : this.A00.AWR(reaction).size());
        if (size2 != 0) {
            return size2;
        }
        int iCodePointAt = 0;
        Iterator it = AbstractC066207a.A09(0, str.codePointCount(0, str.length() - 1)).iterator();
        while (it.hasNext()) {
            iCodePointAt += str.codePointAt(((AbstractC09700Me) it).A00());
        }
        int iCodePointAt2 = 0;
        Iterator it2 = AbstractC066207a.A09(0, str2.codePointCount(0, str2.length() - 1)).iterator();
        while (it2.hasNext()) {
            iCodePointAt2 += str2.codePointAt(((AbstractC09700Me) it2).A00());
        }
        return iCodePointAt2 - iCodePointAt;
    }
}
