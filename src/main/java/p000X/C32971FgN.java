package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.FgN */
/* loaded from: classes7.dex */
public final class C32971FgN {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;

    /* JADX WARN: Removed duplicated region for block: B:46:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final GsO A00(FOT fot, ThreadSummary threadSummary, InterfaceC36423HSd interfaceC36423HSd, ImmutableMap immutableMap, ImmutableMap immutableMap2, String str, String str2) {
        C51b c51b;
        Double dValueOf;
        C4LD c4ld;
        C24750yX.A0G(threadSummary, 0);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        String strValueOf = String.valueOf(threadKeyA0b.A15() ? threadKeyA0b.A0x() : threadKeyA0b.A0w());
        C24750yX.A0F(strValueOf);
        if (immutableMap2 != null) {
            c51b = (C51b) immutableMap2.get(strValueOf);
            if (c51b == null) {
                c51b = C51b.A0T;
            }
        } else if (threadKeyA0b.A1F()) {
            c51b = C51b.A07;
        } else if (threadKeyA0b.A1C()) {
            c51b = C51b.A0F;
        } else if (threadKeyA0b.A1H()) {
            c51b = C51b.A05;
        }
        if (immutableMap == null || (c4ld = (C4LD) immutableMap.get(strValueOf)) == null) {
            dValueOf = null;
            if (immutableMap != null) {
                immutableMap.get(strValueOf);
            }
        } else {
            float f = c4ld.A00;
            if (Float.valueOf(f) != null) {
                dValueOf = Double.valueOf(f);
            }
            immutableMap.get(strValueOf);
        }
        GsO gsO = new GsO();
        gsO.A02 = threadSummary;
        gsO.A01 = fot;
        gsO.A06 = str;
        gsO.A07 = str2;
        gsO.A00 = dValueOf == null ? 0.0d : dValueOf.doubleValue();
        gsO.A05 = interfaceC36423HSd;
        gsO.A04 = c51b;
        gsO.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gsO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ImmutableList A01(FOT fot, InterfaceC36423HSd interfaceC36423HSd, ImmutableList immutableList, ImmutableMap immutableMap, ImmutableMap immutableMap2, String str, String str2) {
        ImmutableList immutableListM410of;
        if (immutableList == null || immutableList.isEmpty()) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            int size = immutableList.size();
            for (int i = 0; i < size; i++) {
                ThreadSummary threadSummary = (ThreadSummary) immutableList.get(i);
                C24750yX.A0F(threadSummary);
                builder.add((Object) A00(fot, threadSummary, interfaceC36423HSd, immutableMap, immutableMap2, str, str2));
            }
            immutableListM410of = builder.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}
