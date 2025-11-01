package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.2fU */
/* loaded from: classes2.dex */
public final class C56372fU {
    public ListenableFuture A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Map A03;

    public C56372fU(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = C273518x.A00(16436);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65741);
        this.A03 = new HashMap();
    }

    public static final Map A00(C56372fU c56372fU, List list) {
        Map map = c56372fU.A03;
        if (map.isEmpty()) {
            return C05A.A0E();
        }
        int iA00 = C03S.A00(AnonymousClass177.A1Q(list, 10));
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        for (Object obj : list) {
            Object obj2 = map.get(Long.valueOf(((Number) obj).longValue()));
            if (obj2 == null) {
                throw C18N.A0j();
            }
            linkedHashMap.put(obj, obj2);
        }
        if (c56372fU.A00 == null) {
            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(map);
            map.clear();
            immutableMapCopyOf.size();
            AnonymousClass443 anonymousClass443 = (AnonymousClass443) c56372fU.A01.A00.get();
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) immutableMapCopyOf.keySet());
            C24750yX.A0C(immutableListCopyOf);
            ListenableFuture listenableFutureBeD = anonymousClass443.BeD(immutableListCopyOf);
            c56372fU.A00 = listenableFutureBeD;
            C1E6.A0E(new C4LW(c56372fU) { // from class: X.2fZ
                public final /* synthetic */ C56372fU A00;
                public final /* synthetic */ ImmutableMap A01;

                public C56422fZ(C56372fU c56372fU2, ImmutableMap immutableMapCopyOf2) {
                    immutableMap = immutableMapCopyOf2;
                    this.A00 = c56372fU2;
                }

                @Override // p000X.C4LW
                public void onFailure(Throwable th) {
                    C24750yX.A0G(th, 0);
                    Iterator it = immutableMap.entrySet().iterator();
                    while (it.hasNext()) {
                        ((AbstractC62992t9) C18P.A0g(it)).setException(th);
                    }
                    C56372fU c56372fU2 = this.A00;
                    synchronized (c56372fU2.A03) {
                        c56372fU2.A00 = null;
                        C56372fU.A00(c56372fU2, C17700kr.A00);
                    }
                }

                @Override // p000X.C4LW
                public /* bridge */ /* synthetic */ void onSuccess(Object obj3) {
                    ImmutableMap immutableMap = (ImmutableMap) obj3;
                    Iterator it = immutableMap.entrySet().iterator();
                    while (true) {
                        Object obj4 = null;
                        if (!it.hasNext()) {
                            C56372fU c56372fU2 = this.A00;
                            synchronized (c56372fU2.A03) {
                                c56372fU2.A00 = null;
                                C56372fU.A00(c56372fU2, C17700kr.A00);
                            }
                            return;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        if (immutableMap != null) {
                            obj4 = immutableMap.get(entry.getKey());
                        }
                        ((AbstractC62992t9) entry.getValue()).set(obj4);
                    }
                }
            }, listenableFutureBeD, (Executor) c56372fU2.A02.A00.get());
        }
        return linkedHashMap;
    }
}
