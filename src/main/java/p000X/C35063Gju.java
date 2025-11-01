package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Gju, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35063Gju implements HOs {
    public final /* synthetic */ C32839Fd6 A00;
    public final /* synthetic */ Function1 A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ int[] A05;

    public C35063Gju(C32839Fd6 c32839Fd6, Function1 function1, int[] iArr, boolean z, boolean z2, boolean z3) {
        this.A00 = c32839Fd6;
        this.A04 = z;
        this.A05 = iArr;
        this.A02 = z2;
        this.A03 = z3;
        this.A01 = function1;
    }

    @Override // p000X.HOs
    public void ATV() {
    }

    @Override // p000X.HOs
    public void CH9(ImmutableList immutableList) {
        int i;
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(immutableList, 0);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            E6T e6t = (E6T) next;
            if (e6t instanceof C30433EMw) {
                ThreadSummary threadSummary = ((C30433EMw) e6t).A00;
                if (AbstractC52392Tx.A01(threadSummary) || (ECF.A1b(threadSummary) && threadSummary.A1K.contains(EnumC22728AqY.A03))) {
                }
            }
            arrayListA0v.add(next);
        }
        if (!this.A04) {
            arrayListA0v = AnonymousClass001.A0t();
            for (Object obj : arrayListA0v) {
                E6T e6t2 = (E6T) obj;
                if (!(e6t2 instanceof C30433EMw) || ((C30433EMw) e6t2).A00.A2W) {
                    arrayListA0v.add(obj);
                }
            }
        }
        int[] iArr = this.A05;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj2 : arrayListA0v) {
            E6T e6t3 = (E6T) obj2;
            if (e6t3 instanceof C30433EMw) {
                Capabilities capabilities = ((C30433EMw) e6t3).A00.A13;
                if (capabilities == null) {
                    throw AnonymousClass001.A0O();
                }
                int length = iArr.length;
                while (i < length) {
                    i = capabilities.A00(iArr[i]) ? i + 1 : 0;
                }
            }
            arrayListA0t.add(obj2);
        }
        if (!this.A02) {
            arrayListA0t = AnonymousClass001.A0t();
            for (Object obj3 : arrayListA0t) {
                if (!(obj3 instanceof BVI)) {
                    arrayListA0t.add(obj3);
                }
            }
        } else if (!this.A03) {
            arrayListA0t = AnonymousClass001.A0t();
            int i2 = 0;
            for (Object obj4 : arrayListA0t) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                if (!(obj4 instanceof BVI) || (i2 != arrayListA0t.size() - 1 && !(arrayListA0t.get(i2 + 1) instanceof BVI))) {
                    arrayListA0t.add(obj4);
                }
                i2 = i3;
            }
        }
        this.A01.invoke(C18N.A0d(arrayListA0t));
    }
}
