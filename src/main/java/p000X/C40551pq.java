package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.1pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40551pq {
    public static volatile Integer A08;
    public static volatile InterfaceC12750aj A09;
    public static volatile InterfaceC12750aj A0A;
    public static volatile InterfaceC12750aj A0B;
    public static volatile InterfaceC12750aj A0C;
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final Integer A04;
    public final Set A05;
    public final InterfaceC12750aj A06;
    public final InterfaceC12750aj A07;

    public C40551pq(Integer num, Set set, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A00 = z;
        this.A01 = z2;
        this.A02 = z3;
        this.A03 = z4;
        this.A06 = interfaceC12750aj;
        this.A07 = interfaceC12750aj2;
        this.A04 = num;
        this.A05 = Collections.unmodifiableSet(set);
    }

    private Integer A00() {
        if (this.A05.contains("lockStrategy")) {
            return this.A04;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = C0RG.A00;
                }
            }
        }
        return A08;
    }

    private InterfaceC12750aj A01() {
        if (this.A05.contains("isAudienceExpansionEnabled")) {
            return null;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = C74253ao.A00;
                }
            }
        }
        return A09;
    }

    private InterfaceC12750aj A02() {
        if (this.A05.contains("isRingInvitedPeopleEnabled")) {
            return null;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = C74253ao.A00;
                }
            }
        }
        return A0B;
    }

    private InterfaceC12750aj A03() {
        if (this.A05.contains("isVideoEscalationEnabled")) {
            return this.A07;
        }
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    A0C = new InterfaceC12750aj() { // from class: X.3ap
                        @Override // p000X.InterfaceC12750aj
                        public /* bridge */ /* synthetic */ Object get() {
                            return AnonymousClass001.A0K();
                        }
                    };
                }
            }
        }
        return A0C;
    }

    public InterfaceC12750aj A04() {
        if (this.A05.contains("isRemoteParticipantMuteStateEnabled")) {
            return this.A06;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = C74253ao.A00;
                }
            }
        }
        return A0A;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40551pq) {
                C40551pq c40551pq = (C40551pq) obj;
                if (!C24750yX.areEqual(A01(), c40551pq.A01()) || this.A00 != c40551pq.A00 || this.A01 != c40551pq.A01 || this.A02 != c40551pq.A02 || this.A03 != c40551pq.A03 || !C24750yX.areEqual(A04(), c40551pq.A04()) || !C24750yX.areEqual(A02(), c40551pq.A02()) || !C24750yX.areEqual(A03(), c40551pq.A03()) || A00() != c40551pq.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(A03(), C2N6.A04(A02(), C2N6.A04(A04(), C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A03(A01()) * 31) + 1237, this.A00), this.A01), this.A02), this.A03))));
        Integer numA00 = A00();
        return (iA04 * 31) + (numA00 == null ? -1 : numA00.intValue());
    }
}
