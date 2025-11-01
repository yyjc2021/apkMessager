package p000X;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ohu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50974Ohu {
    public static final Comparator A07 = new C50913Ogt(14);
    public final long A00;
    public final Queue A01;
    public final AtomicInteger A02;
    public final C51611OwH A03;
    public final C50935OhH A04;
    public final InterfaceC56046Ruu A05;
    public final C115415bo A06;
    public final InterfaceC55705Rn6 videoLoggerHandler;

    public C50974Ohu(C51611OwH c51611OwH, C50935OhH c50935OhH, InterfaceC56046Ruu interfaceC56046Ruu, InterfaceC55705Rn6 interfaceC55705Rn6, C115415bo c115415bo, long j) {
        this.videoLoggerHandler = interfaceC55705Rn6;
        this.A00 = j;
        this.A05 = interfaceC56046Ruu;
        this.A03 = c51611OwH;
        this.A06 = c115415bo;
        this.A04 = c50935OhH;
        this.A01 = c115415bo.mEnableSortEventsByClientTimestamp ? new PriorityBlockingQueue(5, A07) : new ConcurrentLinkedQueue();
        this.A02 = AbstractC50863Ofy.A18(0);
    }

    public static final void A00(C51608OwE c51608OwE, C50974Ohu c50974Ohu, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Long l, Long l2, Long l3, Long l4, Long l5, String str, String str2, String str3, String str4, String str5, String str6, long j, long j2, long j3, boolean z) {
        QLD qld = new QLD();
        qld.A0G = str;
        qld.A01 = j3;
        qld.A00 = j3 + c50974Ohu.A02.getAndIncrement();
        qld.A03 = j;
        qld.A02 = j2;
        qld.A0L = z;
        qld.A05 = null;
        qld.A0J = str2;
        qld.A0K = str3;
        qld.A0E = l;
        qld.A0H = str6;
        qld.A0F = str4;
        qld.A0I = str5;
        qld.A04 = c51608OwE;
        qld.A06 = bool;
        qld.A08 = bool2;
        qld.A0A = l2;
        qld.A0D = l3;
        qld.A0B = l4;
        qld.A0C = l5;
        qld.A07 = bool3;
        qld.A09 = bool4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Queue queue = c50974Ohu.A01;
        queue.offer(qld);
        new ArrayList(queue);
    }

    public static final void A01(C51608OwE c51608OwE, C50974Ohu c50974Ohu, Boolean bool, Long l, Long l2, String str, String str2, String str3, long j, long j2, long j3, boolean z) {
        A00(c51608OwE, c50974Ohu, null, null, null, bool, l, l2, null, null, null, str, str2, null, null, null, str3, j, j2, j3, z);
    }

    public static final void A02(C51608OwE c51608OwE, C50974Ohu c50974Ohu, String str, String str2, long j, long j2, long j3) {
        A00(c51608OwE, c50974Ohu, null, null, null, null, null, null, null, null, null, str, str2, null, null, null, null, j, j2, j3, false);
    }

    public static final void A03(C50974Ohu c50974Ohu, String str, String str2, long j, long j2, long j3, boolean z) {
        A00(null, c50974Ohu, null, null, null, null, null, null, null, null, null, str, str2, null, null, null, null, j, j2, j3, z);
    }

    public final void A04() {
        QLD qld;
        String str;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        do {
            Queue queue = this.A01;
            if (!queue.isEmpty() && (qld = (QLD) queue.poll()) != null) {
                arrayListA0t.add(qld);
                str = qld.A0G;
                if (C24750yX.areEqual(str, "completed")) {
                    break;
                }
            } else {
                break;
            }
        } while (!C24750yX.areEqual(str, "paused"));
        this.A02.set(0);
        C50935OhH c50935OhH = this.A04;
        if (c50935OhH == null || !this.A06.mEnableBackgroundLogging) {
            this.videoLoggerHandler.Cr4(arrayListA0t, this.A00);
        } else {
            c50935OhH.A00(new RRX(this, arrayListA0t), 0L);
        }
    }
}
