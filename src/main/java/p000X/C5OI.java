package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5OI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5OI extends C7M2 {
    public boolean A00;
    public boolean A01;
    public final ImmutableList A02;

    public C5OI(List list) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC165477o2 interfaceC165477o2 = (InterfaceC165477o2) it.next();
            C24750yX.A0G(interfaceC165477o2, 0);
            builder.add((Object) new C1281161p(this, interfaceC165477o2));
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        this.A02 = immutableListBuild;
    }

    public static final void A00(C5OI c5oi) {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C35821gg c35821ggA00 = C35811gf.A00();
        Iterator<E> it = c5oi.A02.iterator();
        while (it.hasNext()) {
            C1281161p c1281161p = (C1281161p) it.next();
            AnonymousClass289 anonymousClass289Auy = c1281161p.A00.Auy();
            if (anonymousClass289Auy == null) {
                C24750yX.A0K(anonymousClass289Auy, "null cannot be cast to non-null type com.facebook.xapp.messaging.map.HeterogeneousMap.Key<T of com.facebook.xapp.messaging.datafetch.common.MemoizedObservableDataSource>");
                throw C0RU.createAndThrow();
            }
            Object obj = c1281161p.A03.get();
            if (obj != null) {
                Object objCast = anonymousClass289Auy.A00.cast(obj);
                if (objCast == null) {
                    throw AnonymousClass001.A0O();
                }
                c35821ggA00.A01(anonymousClass289Auy, objCast);
            }
        }
        c5oi.A09(c35821ggA00.A00());
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        synchronized (this) {
            this.A01 = true;
        }
        Iterator<E> it = this.A02.iterator();
        while (it.hasNext()) {
            InterfaceC165477o2 interfaceC165477o2 = ((C1281161p) it.next()).A00;
            if (interfaceC165477o2 instanceof InterfaceC163107ju) {
                ((InterfaceC163107ju) interfaceC165477o2).CrH(i);
            }
        }
        synchronized (this) {
            this.A01 = false;
        }
        A00(this);
    }
}
