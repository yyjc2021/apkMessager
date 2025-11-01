package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox2.activenow.model.Entity;
import com.facebook.messaging.inbox2.activenow.model.GroupPresenceInfo;
import com.facebook.user.model.User;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class EKG implements Function {

    /* renamed from: $t */
    public final int f1676$t;
    public final Object A00;
    public final boolean A01;

    public EKG(int i, Object obj, boolean z) {
        this.f1676$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.facebook.messaging.inbox2.activenow.model.GroupPresenceInfo] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.facebook.user.model.User] */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        EK1 ek1;
        Object obj2;
        ListenableFuture listenableFutureA02;
        List listA07;
        List listA072;
        switch (this.f1676$t) {
            case 0:
                EDR edr = (EDR) this.A00;
                boolean z = this.A01;
                C32663FUl c32663FUl = (C32663FUl) obj;
                EKF ekf = c32663FUl.A00;
                EKM ekm = c32663FUl.A01;
                try {
                    C34068G3d c34068G3d = (C34068G3d) edr.A04.get();
                    FbUserSession fbUserSession = edr.A01;
                    Object objA03 = C1C7.A03(c34068G3d.A00, fbUserSession, 99383);
                    C33779Fva c33779Fva = (C33779Fva) objA03;
                    synchronized (objA03) {
                        try {
                            listenableFutureA02 = c33779Fva.A00;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (listenableFutureA02 == null || (!z && listenableFutureA02.isDone())) {
                        C34646Gcy c34646Gcy = c34068G3d.A02;
                        listenableFutureA02 = C18N.A1X(ECG.A0d(67424), 36320124650668045L) ? C1FJ.A01 : C2AA.A02(new C30351EJj(c34646Gcy, fbUserSession, 2), ((C114285Ys) C1C7.A03(c34646Gcy.A01, fbUserSession, 49289)).A01(C18N.A08(C1CO.A08(), 36595213011192474L), false), c34646Gcy.A02);
                        synchronized (objA03) {
                            try {
                                c33779Fva.A00 = listenableFutureA02;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    C30351EJj c30351EJj = new C30351EJj(c34068G3d, fbUserSession, 4);
                    Executor executor = c34068G3d.A03;
                    ek1 = (EK1) C2AA.A02(new C30351EJj(c34068G3d, fbUserSession, 3), C2AA.A02(c30351EJj, listenableFutureA02, executor), executor).get();
                } catch (Exception e) {
                    boolean z2 = e instanceof CancellationException;
                    if (!(e.getCause() instanceof FQI) && !z2) {
                        C18N.A0I(edr.A03).softReport("ActiveNowLoader", e);
                    }
                    ek1 = EK1.A02;
                }
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                builderA0x.addAll(ekf.A00);
                builderA0x.addAll(ekm.A00);
                G2E g2e = (G2E) edr.A05.get();
                FbUserSession fbUserSession2 = edr.A01;
                ImmutableList immutableListBuild = builderA0x.build();
                C18O.A12(g2e.A01);
                AnonymousClass649 anonymousClass649 = (AnonymousClass649) g2e.A02.get();
                AbstractC877746t abstractC877746t = AbstractC48232An.A00;
                g2e.A00.get();
                C36171hI c36171hIA00 = AnonymousClass649.A00(fbUserSession2, abstractC877746t, anonymousClass649, EnumC36231hP.A0B, null, immutableListBuild);
                ImmutableList immutableList = c36171hIA00.A00;
                String str = c36171hIA00.A02;
                ImmutableMap immutableMap = ekm.A01;
                C4GG it = immutableList.iterator();
                C4GG it2 = ek1.A00.iterator();
                ImmutableList.Builder builder = ImmutableList.builder();
                while (true) {
                    if (!it.hasNext() && !it2.hasNext()) {
                        EDS eds = EDS.A03;
                        ImmutableList immutableListBuild2 = builder.build();
                        if (str == null) {
                            str = ek1.A01;
                        }
                        return new EK0(new EDS(immutableListBuild2, immutableMap, str), true);
                    }
                    int i = 0;
                    while (it.hasNext()) {
                        obj2 = (User) it.next();
                        if (obj2 != 0) {
                            builder.add((Object) new Entity(EnumC82923sw.USER, null, obj2));
                            i++;
                            if (i >= 2) {
                                if (it2.hasNext()) {
                                    obj2 = (GroupPresenceInfo) it2.next();
                                    if (obj2 != 0) {
                                        builder.add((Object) new Entity(EnumC82923sw.GROUP, obj2, null));
                                    }
                                }
                            }
                        }
                    }
                    if (it2.hasNext()) {
                    }
                }
                Preconditions.checkNotNull(obj2);
                throw C0RU.createAndThrow();
            case 1:
                Collection collection = (Collection) obj;
                boolean z3 = this.A01;
                C34677GdV c34677GdV = ((C32743Fag) this.A00).A04;
                if (z3) {
                    listA07 = C24750yX.A07(EnumC32449FKr.A02);
                    listA072 = AbstractC16250gj.A1H(EnumC32449FKr.A04, EnumC32449FKr.A03);
                } else {
                    listA07 = C24750yX.A07(EnumC32449FKr.A03);
                    listA072 = C24750yX.A07(EnumC32449FKr.A05);
                }
                c34677GdV.A00.A01();
                HashSet hashSetA0x = collection == null ? AnonymousClass001.A0x() : C18N.A0y(collection);
                Iterator itA12 = AnonymousClass001.A12(c34677GdV.A05);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Collection<?> collection2 = (Collection) entryA13.getKey();
                    EnumC32449FKr enumC32449FKr = ((FUw) entryA13.getValue()).A01;
                    if (listA07.contains(enumC32449FKr)) {
                        hashSetA0x.addAll(collection2);
                    } else if (listA072.contains(enumC32449FKr)) {
                        hashSetA0x.removeAll(collection2);
                    }
                }
                return AnonymousClass001.A0v(hashSetA0x);
            default:
                return null;
        }
    }
}
