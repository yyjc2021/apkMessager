package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.groupedmessages.GroupedMessageForwardMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.7eK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159757eK implements InterfaceC163237k7 {
    public FbUserSession A00;
    public C273418w A01;

    public static final boolean A00(InterfaceC164647mX interfaceC164647mX) {
        if (!(interfaceC164647mX instanceof C5WZ)) {
            return false;
        }
        C5WZ c5wz = (C5WZ) interfaceC164647mX;
        ImmutableList immutableList = c5wz.A01;
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                if (((Photo) it.next()).A0K) {
                    return false;
                }
            }
        }
        return c5wz.B09(C1298169g.A00) == null && c5wz.B09(C1298369i.A00) == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163237k7
    public ImmutableList Ciy(ImmutableList immutableList) {
        int i;
        Object objA0g;
        C24750yX.A0G(immutableList, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i2 = 0; i2 < immutableList.size(); i2 = i) {
            if (A00((InterfaceC164647mX) AbstractC93744aC.A0g(immutableList, i2))) {
                ArrayList arrayListA1E = AbstractC16250gj.A1E(((AbstractC187088rA) ((InterfaceC164647mX) immutableList.get(i2))).A08);
                ArrayList arrayListA1E2 = AbstractC16250gj.A1E(Long.valueOf(((AbstractC187088rA) ((InterfaceC164647mX) immutableList.get(i2))).A02));
                E e = immutableList.get(i2);
                C24750yX.A0K(e, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.photo.PhotoMessage");
                ArrayList arrayListA0g = AbstractC12100Xa.A0g(((C5WZ) e).A01);
                InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) immutableList.get(i2);
                C69P c69p = C69P.A00;
                InterfaceC118405he interfaceC118405heB09 = interfaceC164647mX.B09(c69p);
                i = i2 + 1;
                objA0g = (InterfaceC164647mX) immutableList.get(i2);
                while (i < immutableList.size()) {
                    C24750yX.A0F(objA0g);
                    InterfaceC164647mX interfaceC164647mX2 = (InterfaceC164647mX) AbstractC93744aC.A0g(immutableList, i);
                    if (!A00(interfaceC164647mX2)) {
                        break;
                    }
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX2;
                    AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) objA0g;
                    if (!C24750yX.areEqual(abstractC187088rA.A05.A06, abstractC187088rA2.A05.A06) || abstractC187088rA2.A02 - abstractC187088rA.A02 >= C18N.A0B(C1CO.A08(), 36602170858281104L)) {
                        break;
                    }
                    C273418w.A0G(this.A01);
                    arrayListA1E.add(((AbstractC187088rA) ((InterfaceC164647mX) immutableList.get(i))).A08);
                    C18N.A1R(arrayListA1E2, ((AbstractC187088rA) ((InterfaceC164647mX) immutableList.get(i))).A02);
                    InterfaceC118405he interfaceC118405heB092 = ((InterfaceC164647mX) immutableList.get(i)).B09(c69p);
                    if (interfaceC118405heB092 != null) {
                        interfaceC118405heB09 = interfaceC118405heB092;
                    }
                    E e2 = immutableList.get(i);
                    C24750yX.A0K(e2, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.photo.PhotoMessage");
                    arrayListA0g.addAll(((C5WZ) e2).A01);
                    i++;
                }
                if (arrayListA1E.size() != 1 || !C24750yX.areEqual(arrayListA1E.get(0), ((AbstractC187088rA) objA0g).A08)) {
                    C24750yX.A0K(objA0g, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.photo.PhotoMessage");
                    C5WZ c5wz = (C5WZ) objA0g;
                    C24750yX.A0G(c5wz, 0);
                    C118365ha c118365ha = new C118365ha(c5wz);
                    c118365ha.A02 = AnonymousClass001.A07(AbstractC12100Xa.A0W(arrayListA1E2));
                    c118365ha.A03((String) AbstractC12100Xa.A0W(arrayListA1E));
                    c118365ha.A00 = AbstractC07670Bu.A00(AbstractC12100Xa.A0k(arrayListA0g));
                    c118365ha.A01(C130796Dj.A00, new GroupedMessageForwardMetadata(null, AbstractC07670Bu.A00(AbstractC12100Xa.A0k(arrayListA1E)), AbstractC07670Bu.A00(AbstractC12100Xa.A0k(arrayListA1E2))));
                    c118365ha.A01(c69p, interfaceC118405heB09);
                    objA0g = new C5WZ(c118365ha);
                }
            } else {
                i = i2 + 1;
                objA0g = AbstractC93744aC.A0g(immutableList, i2);
            }
            arrayListA0t.add(objA0g);
        }
        if (arrayListA0t.size() == immutableList.size()) {
            return immutableList;
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) arrayListA0t);
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }
}
