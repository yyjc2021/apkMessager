package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6Bj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC130346Bj {
    public static final ImmutableList A00;

    static {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        A00 = immutableListM410of;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0091 A[PHI: r9
      0x0091: PHI (r9v5 boolean) = (r9v1 boolean), (r9v6 boolean) binds: [B:20:0x008f, B:18:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec A[PHI: r9
      0x00ec: PHI (r9v2 boolean) = (r9v1 boolean), (r9v5 boolean), (r9v5 boolean) binds: [B:20:0x008f, B:21:0x0091, B:23:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C130386Bn A00(C112265Nr c112265Nr, Capabilities capabilities, C5W0 c5w0, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, List list, boolean z) {
        boolean z2;
        long jIntValue;
        boolean z3;
        boolean z4;
        long j;
        int i;
        Integer nullableInteger;
        Object obj = c112265Nr.A04;
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        C5O7 c5o7 = (C5O7) obj;
        InterfaceC162797jO interfaceC162797jO = c5o7.A04;
        ECS ecs = (ECS) interfaceC162797jO;
        int i2 = 0;
        boolean z5 = ecs.mResultSet.getCount() != 0;
        String str = c5o7.A0A;
        long j2 = 0;
        long j3 = z5 ? ecs.mResultSet.getLong(0, 12) : 0L;
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C35821gg c35821ggA00 = C35811gf.A00();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC164037lT interfaceC164037lT = (InterfaceC164037lT) it.next();
            c35821ggA00.A02(interfaceC164037lT.Auy(), interfaceC164037lT.B0D(interfaceC162797jO));
        }
        HeterogeneousMap heterogeneousMapA00 = c35821ggA00.A00();
        C130356Bk c130356Bk = new C130356Bk();
        c130356Bk.A04 = capabilities;
        C130356Bk.A00(c130356Bk, "capabilities");
        c130356Bk.A0C = immutableList2;
        c130356Bk.A09 = c5w0;
        c130356Bk.A02(immutableList);
        c130356Bk.A0E = c112265Nr.A05;
        c130356Bk.A00 = c112265Nr.A02;
        c130356Bk.A0G = z;
        c130356Bk.A05 = heterogeneousMapA00;
        C130356Bk.A00(c130356Bk, "metadata");
        c130356Bk.A0B = immutableList3;
        if (z5) {
            z2 = true;
            if (!ecs.mResultSet.getBoolean(0, 13)) {
                z2 = false;
                if (z5) {
                    jIntValue = (interfaceC162797jO == 0 || (nullableInteger = ecs.mResultSet.getNullableInteger(0, 18)) == null) ? 0L : nullableInteger.intValue() * 1000;
                }
            }
        }
        c130356Bk.A08 = new C130586Cm(z2, jIntValue);
        C130356Bk.A00(c130356Bk, "threadReadState");
        c130356Bk.A02 = j3;
        c130356Bk.A03 = j3;
        C112415Ol c112415Ol = c5o7.A06;
        if (c112415Ol != null) {
            z3 = c112415Ol.A01 == 4;
        }
        boolean z6 = !z3;
        if (c112415Ol != null) {
            z4 = c112415Ol.A00 == 4;
        }
        boolean z7 = !z4;
        if (c112415Ol != null) {
            j = c112415Ol.A03;
            j2 = c112415Ol.A02;
            i = c112415Ol.A01;
            i2 = c112415Ol.A00;
        } else {
            j = 0;
            i = 0;
        }
        c130356Bk.A01(new C130376Bm(0, i2, i, j2, j, z7, z6));
        c130356Bk.A0D = str;
        return new C130386Bn(c130356Bk);
    }
}
