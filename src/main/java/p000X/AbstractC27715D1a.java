package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.D1a, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27715D1a {
    public static final ImmutableList A00 = ImmutableList.m415of((Object) 897267967576865L, (Object) 618536592789437L, (Object) 472027497794908L, (Object) 945567966316770L, (Object) 1205014643680530L);

    public static final boolean A00(InterfaceC78183kB interfaceC78183kB) {
        ImmutableList immutableListBMH = interfaceC78183kB.BMH(0, 0);
        C24750yX.A0C(immutableListBMH);
        if (!(immutableListBMH instanceof Collection) || !immutableListBMH.isEmpty()) {
            Iterator<E> it = immutableListBMH.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                ImmutableList immutableList = A00;
                C24750yX.A0D(immutableList);
                if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                    Iterator<E> it2 = immutableList.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        String strA03 = C24750yX.A03(next);
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append('_');
                        sbA0k.append(next2);
                        if (AbstractC18130li.A0V(strA03, AnonymousClass001.A0g(sbA0k, '_'), false)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
