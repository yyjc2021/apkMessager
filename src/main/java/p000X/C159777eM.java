package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.7eM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159777eM implements InterfaceC163237k7 {
    public static final C159777eM A00 = new C159777eM();

    @Override // p000X.InterfaceC163237k7
    public ImmutableList Ciy(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!(next instanceof C6EX)) {
                break;
            }
            arrayListA0t.add(next);
        }
        if (arrayListA0t.size() <= 1) {
            return immutableList;
        }
        Object obj = arrayListA0t.get(0);
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.presence.PresenceMessage");
        C6EX c6ex = (C6EX) obj;
        C24750yX.A0G(c6ex, 0);
        C1520979q c1520979q = new C1520979q(c6ex);
        c1520979q.A01 = C17700kr.A00;
        c1520979q.A00 = -1;
        c1520979q.A02 = c6ex.A02;
        c1520979q.A01 = c6ex.A01;
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            arrayListA1R.add(((AbstractC187088rA) ((InterfaceC164647mX) it2.next())).A05);
        }
        c1520979q.A01 = arrayListA1R;
        C6EX c6ex2 = new C6EX(c1520979q);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) c6ex2);
        builder.addAll(immutableList.subList(arrayListA0t.size(), immutableList.size()));
        return C1C4.A01(builder);
    }
}
