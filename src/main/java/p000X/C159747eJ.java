package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.7eJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159747eJ implements InterfaceC163237k7 {
    public FbUserSession A00;

    @Override // p000X.InterfaceC163237k7
    public ImmutableList Ciy(ImmutableList immutableList) {
        if (C18N.A1V(C1DO.A0A, C1CO.A0A(immutableList), 36319136811334635L)) {
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) next;
                if (!(interfaceC164647mX instanceof C113955Wf) || !C24750yX.areEqual(((C113955Wf) interfaceC164647mX).A0A, "GROWTH_INITIAL_REACHOUT")) {
                    builder.add(next);
                }
            }
            ImmutableList immutableListA01 = C1C4.A01(builder);
            if (immutableListA01.size() != immutableList.size()) {
                return immutableListA01;
            }
        }
        return immutableList;
    }
}
