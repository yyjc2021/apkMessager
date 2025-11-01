package p000X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.HXr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36538HXr {
    public C40752JQw A00;
    public final C0K4 A01;
    public final Function0 A02;

    public C36538HXr(Function0 function0) {
        this.A02 = function0;
        this.A01 = AnonymousClass016.A01(HYW.A00);
    }

    private final C40752JQw A00() {
        Object objPutIfAbsent;
        long id = Thread.currentThread().getId();
        if (id == HYV.A00) {
            C40752JQw c40752JQw = this.A00;
            if (c40752JQw != null) {
                return c40752JQw;
            }
            C40752JQw c40752JQw2 = new C40752JQw();
            this.A00 = c40752JQw2;
            return c40752JQw2;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.A01.getValue();
        Long lValueOf = Long.valueOf(id);
        Object c40752JQw3 = concurrentHashMap.get(lValueOf);
        if (c40752JQw3 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (c40752JQw3 = new C40752JQw()))) != null) {
            c40752JQw3 = objPutIfAbsent;
        }
        return (C40752JQw) c40752JQw3;
    }

    public final Object A01() {
        C40752JQw c40752JQwA00 = A00();
        if (!c40752JQwA00.A01) {
            c40752JQwA00.A00 = this.A02.invoke();
            c40752JQwA00.A01 = true;
        }
        return c40752JQwA00.A00;
    }

    public final void A02(Object obj) {
        C40752JQw c40752JQwA00 = A00();
        c40752JQwA00.A00 = obj;
        c40752JQwA00.A01 = true;
    }

    public C36538HXr() {
        this(HYV.A01);
    }
}
