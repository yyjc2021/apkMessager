package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.6Cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130556Cj {
    public int A00;
    public long A01;
    public long A02;
    public ThreadKey A03;
    public C5OA A04;
    public Capabilities A05;
    public HeterogeneousMap A06;
    public InterfaceC22186AhF A07;
    public C130586Cm A08;
    public C130566Ck A09;
    public Throwable A0A;
    public List A0B;
    public Set A0C;

    public C130556Cj(InterfaceC142656lo interfaceC142656lo) {
        this.A0C = new HashSet();
        C2N6.A06(interfaceC142656lo);
        if (interfaceC142656lo instanceof C130686Cw) {
            C130686Cw c130686Cw = (C130686Cw) interfaceC142656lo;
            this.A09 = c130686Cw.A09;
            this.A05 = c130686Cw.A05;
            this.A0A = c130686Cw.A0A;
            this.A01 = c130686Cw.A01;
            this.A02 = c130686Cw.A02;
            this.A07 = c130686Cw.A07;
            this.A00 = c130686Cw.A00;
            this.A06 = c130686Cw.A06;
            this.A0B = c130686Cw.A0B;
            this.A04 = c130686Cw.A04;
            this.A03 = c130686Cw.A03;
            this.A08 = c130686Cw.A08;
            this.A0C = new HashSet(c130686Cw.A0C);
            return;
        }
        C130566Ck c130566CkAZ0 = interfaceC142656lo.AZ0();
        this.A09 = c130566CkAZ0;
        String str = "anchoredMessageParams";
        C130566Ck c130566Ck = c130566CkAZ0;
        if (c130566CkAZ0 != null) {
            A00(this, "anchoredMessageParams");
            Capabilities capabilitiesAe2 = interfaceC142656lo.Ae2();
            this.A05 = capabilitiesAe2;
            str = "capabilities";
            c130566Ck = capabilitiesAe2;
            if (capabilitiesAe2 != null) {
                A00(this, "capabilities");
                C130686Cw c130686Cw2 = (C130686Cw) interfaceC142656lo;
                this.A0A = c130686Cw2.A0A;
                this.A01 = c130686Cw2.A01;
                this.A02 = c130686Cw2.A02;
                InterfaceC22186AhF interfaceC22186AhFAwd = interfaceC142656lo.Awd();
                this.A07 = interfaceC22186AhFAwd;
                str = "loadMoreData";
                c130566Ck = interfaceC22186AhFAwd;
                if (interfaceC22186AhFAwd != null) {
                    A00(this, "loadMoreData");
                    this.A00 = c130686Cw2.A00;
                    HeterogeneousMap heterogeneousMapB06 = interfaceC142656lo.B06();
                    this.A06 = heterogeneousMapB06;
                    str = "metadata";
                    c130566Ck = heterogeneousMapB06;
                    if (heterogeneousMapB06 != null) {
                        A00(this, "metadata");
                        this.A0B = c130686Cw2.A0B;
                        this.A04 = c130686Cw2.A04;
                        this.A03 = c130686Cw2.A03;
                        C130586Cm c130586CmBJ4 = interfaceC142656lo.BJ4();
                        this.A08 = c130586CmBJ4;
                        str = "threadReadState";
                        c130566Ck = c130586CmBJ4;
                        if (c130586CmBJ4 != null) {
                            A00(this, "threadReadState");
                            return;
                        }
                    }
                }
            }
        }
        C2N6.A07(c130566Ck, str);
        throw C0RU.createAndThrow();
    }

    public static void A00(C130556Cj c130556Cj, String str) {
        if (c130556Cj.A0C.contains(str)) {
            return;
        }
        HashSet hashSet = new HashSet(c130556Cj.A0C);
        c130556Cj.A0C = hashSet;
        hashSet.add(str);
    }

    public C130556Cj() {
        this.A0C = new HashSet();
    }
}
