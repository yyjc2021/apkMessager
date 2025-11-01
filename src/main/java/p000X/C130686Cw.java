package p000X;

import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: X.6Cw */
/* loaded from: classes4.dex */
public final class C130686Cw implements InterfaceC142656lo {
    public static volatile Capabilities A0D;
    public static volatile HeterogeneousMap A0E;
    public static volatile InterfaceC22186AhF A0F;
    public static volatile C130586Cm A0G;
    public static volatile C130566Ck A0H;
    public final int A00;
    public final long A01;
    public final long A02;
    public final ThreadKey A03;
    public final C5OA A04;
    public final Capabilities A05;
    public final HeterogeneousMap A06;
    public final InterfaceC22186AhF A07;
    public final C130586Cm A08;
    public final C130566Ck A09;
    public final Throwable A0A;
    public final List A0B;
    public final Set A0C;

    public C130686Cw(C130556Cj c130556Cj) {
        this.A09 = c130556Cj.A09;
        this.A05 = c130556Cj.A05;
        this.A0A = c130556Cj.A0A;
        this.A01 = c130556Cj.A01;
        this.A02 = c130556Cj.A02;
        this.A07 = c130556Cj.A07;
        this.A00 = c130556Cj.A00;
        this.A06 = c130556Cj.A06;
        this.A0B = c130556Cj.A0B;
        this.A04 = c130556Cj.A04;
        this.A03 = c130556Cj.A03;
        this.A08 = c130556Cj.A08;
        this.A0C = Collections.unmodifiableSet(c130556Cj.A0C);
    }

    public C130686Cw(ThreadKey threadKey, C5OA c5oa, Capabilities capabilities, HeterogeneousMap heterogeneousMap, InterfaceC22186AhF interfaceC22186AhF, C130586Cm c130586Cm, C130566Ck c130566Ck, Throwable th, List list, Set set, int i, long j, long j2) {
        this.A09 = c130566Ck;
        this.A05 = capabilities;
        this.A0A = th;
        this.A01 = j;
        this.A02 = j2;
        this.A07 = interfaceC22186AhF;
        this.A00 = i;
        this.A06 = heterogeneousMap;
        this.A0B = list;
        this.A04 = c5oa;
        this.A03 = threadKey;
        this.A08 = c130586Cm;
        this.A0C = Collections.unmodifiableSet(set);
    }

    @Override // p000X.InterfaceC142656lo, p000X.InterfaceC22249AiT
    public C130566Ck AZ0() {
        if (this.A0C.contains("anchoredMessageParams")) {
            return this.A09;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = C130566Ck.A03;
                }
            }
        }
        return A0H;
    }

    @Override // p000X.InterfaceC142656lo, p000X.InterfaceC22249AiT
    public Capabilities Ae2() {
        if (this.A0C.contains("capabilities")) {
            return this.A05;
        }
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    A0D = Capabilities.A02;
                }
            }
        }
        return A0D;
    }

    @Override // p000X.InterfaceC22249AiT
    public Throwable AmZ() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC22249AiT
    public long At2() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22249AiT
    public long Avj() {
        return this.A02;
    }

    @Override // p000X.InterfaceC142656lo, p000X.InterfaceC22249AiT
    public InterfaceC22186AhF Awd() {
        if (this.A0C.contains("loadMoreData")) {
            return this.A07;
        }
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = C81L.A00;
                }
            }
        }
        return A0F;
    }

    @Override // p000X.InterfaceC22249AiT
    public int Awf() {
        return this.A00;
    }

    @Override // p000X.InterfaceC142656lo, p000X.InterfaceC22249AiT
    public HeterogeneousMap B06() {
        if (this.A0C.contains("metadata")) {
            return this.A06;
        }
        if (A0E == null) {
            synchronized (this) {
                if (A0E == null) {
                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                    A0E = C35811gf.A02();
                }
            }
        }
        return A0E;
    }

    @Override // p000X.InterfaceC22249AiT
    public List B9h() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC22249AiT
    public C5OA B9r() {
        return this.A04;
    }

    @Override // p000X.InterfaceC22249AiT
    public ThreadKey BIw() {
        return this.A03;
    }

    @Override // p000X.InterfaceC142656lo, p000X.InterfaceC22249AiT
    public C130586Cm BJ4() {
        if (this.A0C.contains("threadReadState")) {
            return this.A08;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = AbstractC130576Cl.A00;
                }
            }
        }
        return A0G;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C130686Cw) {
                C130686Cw c130686Cw = (C130686Cw) obj;
                if (!C24750yX.areEqual(AZ0(), c130686Cw.AZ0()) || !C24750yX.areEqual(Ae2(), c130686Cw.Ae2()) || !C24750yX.areEqual(this.A0A, c130686Cw.A0A) || this.A01 != c130686Cw.A01 || this.A02 != c130686Cw.A02 || !C24750yX.areEqual(Awd(), c130686Cw.Awd()) || this.A00 != c130686Cw.A00 || !C24750yX.areEqual(B06(), c130686Cw.B06()) || !C24750yX.areEqual(this.A0B, c130686Cw.A0B) || !C24750yX.areEqual(this.A04, c130686Cw.A04) || !C24750yX.areEqual(this.A03, c130686Cw.A03) || !C24750yX.areEqual(BJ4(), c130686Cw.BJ4())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(BJ4(), C2N6.A04(this.A03, C2N6.A04(this.A04, C2N6.A04(this.A0B, C2N6.A04(B06(), (C2N6.A04(Awd(), C2N6.A01(C2N6.A01(C2N6.A04(this.A0A, C2N6.A04(Ae2(), C2N6.A03(AZ0()))), this.A01), this.A02)) * 31) + this.A00)))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ProcessedMessagesStreamImpl{anchoredMessageParams=");
        sbA0k.append(AZ0());
        sbA0k.append(C18M.A00(117));
        sbA0k.append(Ae2());
        sbA0k.append(AbstractC36434HSp.A00(63));
        sbA0k.append(this.A0A);
        sbA0k.append(", initialLastReadWatermarkTimeStampMs=");
        sbA0k.append(this.A01);
        sbA0k.append(", latestLastReadWatermarkTimeStampMs=");
        sbA0k.append(this.A02);
        sbA0k.append(", loadMoreData=");
        sbA0k.append(Awd());
        sbA0k.append(", loadingState=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC36434HSp.A00(4));
        sbA0k.append(B06());
        sbA0k.append(", renderableMessages=");
        sbA0k.append(this.A0B);
        sbA0k.append(", renderingConfigurationParams=");
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC165597oP.A00(30));
        sbA0k.append(this.A03);
        sbA0k.append(", threadReadState=");
        sbA0k.append(BJ4());
        return C18O.A0n(sbA0k);
    }
}
