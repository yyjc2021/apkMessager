package p000X;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.QyX */
/* loaded from: classes10.dex */
public final class C54219QyX implements InterfaceC56100Rvq {

    /* renamed from: $t */
    public final int f3153$t;
    public final int A00;
    public final long A01;
    public final Object A02;

    public C54219QyX(Object obj, int i, int i2, long j) {
        this.f3153$t = i2;
        this.A02 = obj;
        this.A01 = j;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC56100Rvq
    public final void accept(Object obj) {
        int i = this.f3153$t;
        Object obj2 = this.A02;
        if (i != 0) {
            RIZ riz = (RIZ) obj2;
            long j = this.A01;
            int i2 = this.A00;
            C53488QJr c53488QJr = (C53488QJr) obj;
            AbstractC116205dI.A02(riz.A02);
            byte[] bArrA00 = AbstractC53287QAo.A00(c53488QJr.A03, c53488QJr.A00);
            C6OJ c6oj = riz.A03;
            int length = bArrA00.length;
            c6oj.A0Z(bArrA00, length);
            InterfaceC56102Rvs interfaceC56102Rvs = riz.A04;
            interfaceC56102Rvs.CtJ(c6oj, length);
            long j2 = c53488QJr.A02;
            C132756Mc c132756Mc = riz.A02;
            if (j2 == -9223372036854775807L) {
                AbstractC116205dI.A06(AnonymousClass001.A1O((c132756Mc.A0R > Long.MAX_VALUE ? 1 : (c132756Mc.A0R == Long.MAX_VALUE ? 0 : -1))));
            } else {
                long j3 = c132756Mc.A0R;
                j = j3 == Long.MAX_VALUE ? j + j2 : j2 + j3;
            }
            interfaceC56102Rvs.CtU(null, i2 | 1, length, 0, j);
            return;
        }
        C54311R0f c54311R0f = (C54311R0f) obj2;
        long j4 = this.A01;
        int i3 = this.A00;
        QJT qjt = (QJT) obj;
        AbstractC116205dI.A02(c54311R0f.A02);
        ImmutableList immutableList = qjt.A03;
        long j5 = qjt.A00;
        ArrayList<? extends Parcelable> arrayListA0r = C18O.A0r(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            arrayListA0r.add(AbstractC54616RDy.A00(it.next()));
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelableArrayList("c", arrayListA0r);
        bundleA0G.putLong("d", j5);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundleA0G);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        C6OJ c6oj2 = c54311R0f.A03;
        int length2 = bArrMarshall.length;
        c6oj2.A0Z(bArrMarshall, length2);
        InterfaceC55965RtN interfaceC55965RtN = c54311R0f.A04;
        interfaceC55965RtN.CtJ(c6oj2, length2);
        long j6 = qjt.A02;
        C132756Mc c132756Mc2 = c54311R0f.A02;
        if (j6 == -9223372036854775807L) {
            AbstractC116205dI.A06(AnonymousClass001.A1O((c132756Mc2.A0R > Long.MAX_VALUE ? 1 : (c132756Mc2.A0R == Long.MAX_VALUE ? 0 : -1))));
        } else {
            long j7 = c132756Mc2.A0R;
            j4 = j7 == Long.MAX_VALUE ? j4 + j6 : j6 + j7;
        }
        interfaceC55965RtN.CtS(null, i3 | 1, length2, 0, j4);
    }
}
