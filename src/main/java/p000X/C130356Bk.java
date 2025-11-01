package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6Bk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130356Bk {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public Capabilities A04;
    public HeterogeneousMap A05;
    public C130466Ca A06;
    public InterfaceC22186AhF A07;
    public C130586Cm A08;
    public C5W0 A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public ImmutableList A0C;
    public String A0D;
    public Throwable A0E;
    public Set A0F;
    public boolean A0G;

    /* JADX WARN: Multi-variable type inference failed */
    public C130356Bk(InterfaceC22285Aj5 interfaceC22285Aj5) {
        this.A0F = new HashSet();
        if (interfaceC22285Aj5 instanceof C130386Bn) {
            C130386Bn c130386Bn = (C130386Bn) interfaceC22285Aj5;
            this.A04 = c130386Bn.A04;
            this.A01 = c130386Bn.A01;
            this.A0D = c130386Bn.A0D;
            this.A0E = c130386Bn.A0E;
            this.A0G = c130386Bn.A0G;
            this.A02 = c130386Bn.A02;
            this.A03 = c130386Bn.A03;
            this.A07 = c130386Bn.A07;
            this.A00 = c130386Bn.A00;
            this.A06 = c130386Bn.A06;
            this.A0A = c130386Bn.A0A;
            this.A05 = c130386Bn.A05;
            this.A0B = c130386Bn.A0B;
            this.A0C = c130386Bn.A0C;
            this.A08 = c130386Bn.A08;
            this.A09 = c130386Bn.A09;
            this.A0F = new HashSet(c130386Bn.A0F);
            return;
        }
        Capabilities capabilitiesAe2 = interfaceC22285Aj5.Ae2();
        this.A04 = capabilitiesAe2;
        String str = "capabilities";
        Capabilities capabilities = capabilitiesAe2;
        if (capabilitiesAe2 != null) {
            A00(this, "capabilities");
            C130386Bn c130386Bn2 = (C130386Bn) interfaceC22285Aj5;
            this.A01 = c130386Bn2.A01;
            this.A0D = c130386Bn2.A0D;
            this.A0E = c130386Bn2.A0E;
            this.A0G = c130386Bn2.A0G;
            this.A02 = c130386Bn2.A02;
            this.A03 = c130386Bn2.A03;
            A01(interfaceC22285Aj5.Awd());
            this.A00 = c130386Bn2.A00;
            C130466Ca c130466CaAyK = interfaceC22285Aj5.AyK();
            this.A06 = c130466CaAyK;
            C2N6.A07(c130466CaAyK, "mediaBlurStatuses");
            A00(this, "mediaBlurStatuses");
            A02(c130386Bn2.A0A);
            HeterogeneousMap heterogeneousMapB06 = interfaceC22285Aj5.B06();
            this.A05 = heterogeneousMapB06;
            str = "metadata";
            capabilities = heterogeneousMapB06;
            if (heterogeneousMapB06 != null) {
                A00(this, "metadata");
                ImmutableList immutableList = c130386Bn2.A0B;
                this.A0B = immutableList;
                str = "nonParticipantSenderList";
                capabilities = immutableList;
                if (immutableList != 0) {
                    ImmutableList immutableList2 = c130386Bn2.A0C;
                    this.A0C = immutableList2;
                    str = "participants";
                    capabilities = immutableList2;
                    if (immutableList2 != 0) {
                        C130586Cm c130586CmBJ4 = interfaceC22285Aj5.BJ4();
                        this.A08 = c130586CmBJ4;
                        str = "threadReadState";
                        capabilities = c130586CmBJ4;
                        if (c130586CmBJ4 != null) {
                            A00(this, "threadReadState");
                            this.A09 = c130386Bn2.A09;
                            return;
                        }
                    }
                }
            }
        }
        C2N6.A07(capabilities, str);
        throw C0RU.createAndThrow();
    }

    public static void A00(C130356Bk c130356Bk, String str) {
        if (c130356Bk.A0F.contains(str)) {
            return;
        }
        HashSet hashSet = new HashSet(c130356Bk.A0F);
        c130356Bk.A0F = hashSet;
        hashSet.add(str);
    }

    @NeverInline
    public void A01(InterfaceC22186AhF interfaceC22186AhF) {
        this.A07 = interfaceC22186AhF;
        if (interfaceC22186AhF != null) {
            A00(this, "loadMoreData");
        } else {
            C2N6.A07(interfaceC22186AhF, "loadMoreData");
            throw C0RU.createAndThrow();
        }
    }

    public void A02(ImmutableList immutableList) {
        this.A0A = immutableList;
        if (immutableList != null) {
            return;
        }
        C2N6.A07(immutableList, "messages");
        throw C0RU.createAndThrow();
    }

    public C130356Bk() {
        this.A0F = new HashSet();
        this.A0A = ImmutableList.m410of();
        this.A0B = ImmutableList.m410of();
        this.A0C = ImmutableList.m410of();
    }
}
