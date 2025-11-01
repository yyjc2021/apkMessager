package p000X;

import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2rN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61932rN extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f125$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61932rN(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f125$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (this.f125$t != 0) {
            ImmutableMap immutableMap = (ImmutableMap) obj;
            C51442Pk c51442Pk = (C51442Pk) this.A02;
            if (immutableMap == null) {
                throw C18N.A0j();
            }
            List list = (List) this.A00;
            for (Map.Entry entry : immutableMap.entrySet()) {
                ConcurrentMap concurrentMap = c51442Pk.A06;
                C24750yX.A0B(concurrentMap);
                concurrentMap.put(entry.getKey(), Optional.m407of(entry.getValue()));
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c51442Pk.A06.putIfAbsent(Long.valueOf(((Number) it.next()).longValue()), Absent.INSTANCE);
            }
            return C51442Pk.A00(c51442Pk, (ImmutableList) this.A01);
        }
        ImmutableList immutableListCopyOf = (ImmutableList) obj;
        ImmutableList immutableList = (ImmutableList) this.A01;
        if (immutableList == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        if (immutableListCopyOf != null) {
            if (!immutableList.isEmpty()) {
                int iA00 = C03S.A00(AnonymousClass177.A1Q(immutableListCopyOf, 10));
                if (iA00 < 16) {
                    iA00 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
                Iterator<E> it2 = immutableListCopyOf.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    linkedHashMap.put(((User) next).A17, next);
                }
                ArrayList arrayList = new ArrayList();
                Iterator<E> it3 = immutableList.iterator();
                while (it3.hasNext()) {
                    Object obj2 = linkedHashMap.get(((UserKey) it3.next()).f3830id);
                    if (obj2 != null) {
                        arrayList.add(obj2);
                    }
                }
                immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
            }
            return new C2C1(immutableListCopyOf);
        }
        immutableListCopyOf = ImmutableList.m410of();
        C24750yX.A0C(immutableListCopyOf);
        return new C2C1(immutableListCopyOf);
    }
}
