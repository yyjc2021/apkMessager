package p000X;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.HaP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36614HaP implements InterfaceC50490OVc {
    public static final Object A0F = AnonymousClass001.A0S();
    public HYN A00;
    public final C36601HaC A01;
    public final C36615HaQ A02;
    public final C36615HaQ A03;
    public final C36704Hbr A04;
    public final Map A09;
    public final Map A0A;
    public final Set A0B;
    public final InterfaceC44380Kvi A0C;
    public final String A0D;
    public final ArrayList A05 = AnonymousClass001.A0t();
    public final HashMap A08 = AnonymousClass001.A0w();
    public final HashMap A07 = AnonymousClass001.A0w();
    public final HashMap A0E = AnonymousClass001.A0w();
    public final ArrayList A06 = AnonymousClass001.A0t();

    public C36614HaP(HYN hyn, C36601HaC c36601HaC, C36651Hb0 c36651Hb0, C36704Hbr c36704Hbr, InterfaceC44380Kvi interfaceC44380Kvi, String str, Map map) {
        this.A0C = interfaceC44380Kvi;
        this.A09 = map;
        this.A00 = hyn;
        this.A01 = c36601HaC;
        this.A04 = c36704Hbr;
        this.A0D = str;
        if (c36651Hb0 == null) {
            this.A03 = new C36615HaQ(null);
            this.A02 = new C36615HaQ(null);
            this.A0A = C05A.A0E();
            return;
        }
        C36615HaQ c36615HaQ = c36651Hb0.A00;
        this.A03 = new C36615HaQ(c36615HaQ);
        this.A02 = c36615HaQ;
        this.A0A = c36651Hb0.A07;
        this.A0B = AnonymousClass001.A0x();
        Iterator itA12 = AnonymousClass001.A12(c36651Hb0.A06);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            boolean zAreEqual = C24750yX.areEqual(value, A0F);
            Map map2 = this.A00.A09;
            if (zAreEqual) {
                if (map2.containsKey(key)) {
                    ((AbstractCollection) this.A0B).add(key);
                }
            } else if (!AbstractC36679HbS.A00(value, map2.get(key))) {
                ((AbstractCollection) this.A0B).add(key);
            }
        }
    }

    public final C36624HaZ A00(HTZ htz, InterfaceC44483KxP interfaceC44483KxP, InterfaceC44543KyP interfaceC44543KyP) {
        List list = htz.A0A;
        HashMap map = this.A08;
        HYN hyn = this.A00;
        HashMap map2 = this.A0E;
        InterfaceC44380Kvi interfaceC44380Kvi = this.A0C;
        String str = this.A0D;
        return new C36624HaZ(null, null, null, hyn, this, interfaceC44483KxP, C44871L9k.A01, interfaceC44380Kvi, interfaceC44543KyP, C0RG.A00, str, null, list, map, map2, false);
    }

    @Override // p000X.InterfaceC50490OVc
    public Object AnJ(String str) {
        return this.A08.get(str);
    }
}
