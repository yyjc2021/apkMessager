package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.1gX */
/* loaded from: classes2.dex */
public final class C35751gX extends C48U {
    public static final StaticUnitConfig A09 = new StaticUnitConfig(C0RG.A0Y, "128950834329188", AbstractC35771gZ.A00("128950834329188"), true);
    public final C78063jw A00;
    public final C35801gd A01;
    public final C78073jx A02;
    public final HeterogeneousMap A03;
    public final ImmutableList A04;
    public final ImmutableList A05;
    public final ImmutableList A06;
    public final ImmutableList A07;
    public final boolean A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35751gX(StaticUnitConfig staticUnitConfig, C78063jw c78063jw, C35801gd c35801gd, C78073jx c78073jx, HeterogeneousMap heterogeneousMap, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, boolean z) {
        super(null, staticUnitConfig);
        C24750yX.A0G(staticUnitConfig, 1);
        this.A01 = c35801gd;
        this.A00 = c78063jw;
        this.A02 = c78073jx;
        this.A03 = heterogeneousMap;
        this.A08 = z;
        if (immutableList == null) {
            immutableList = ImmutableList.m410of();
            C24750yX.A0C(immutableList);
        }
        this.A04 = immutableList;
        if (immutableList2 == null) {
            immutableList2 = ImmutableList.m410of();
            C24750yX.A0C(immutableList2);
        }
        this.A05 = immutableList2;
        if (immutableList3 == null) {
            immutableList3 = ImmutableList.m410of();
            C24750yX.A0C(immutableList3);
        }
        this.A07 = immutableList3;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A06 = immutableListM410of;
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0l;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "MONTAGE_AND_ACTIVE_NOW";
    }

    @Override // p000X.AbstractC877946x, p000X.InterfaceC877646s
    public boolean BRH() {
        return !this.A04.isEmpty();
    }

    @Override // p000X.AbstractC877946x, p000X.InterfaceC877646s
    public void BTk(int i) {
        super.BTk(i);
        C4GG it = this.A04.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ((AbstractC877946x) it.next()).BTk(i);
        }
    }

    @Override // p000X.AbstractC877946x, p000X.InterfaceC877646s
    public void BTp(int i) {
        super.BTp(i);
        C35801gd c35801gd = this.A01;
        if (c35801gd != null) {
            c35801gd.BTp(i);
        }
        C4GG it = this.A04.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ((AbstractC877946x) it.next()).BTp(i);
        }
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!this.A08 && C24750yX.areEqual(interfaceC877646s.getClass(), C35751gX.class)) {
            C35751gX c35751gX = (C35751gX) interfaceC877646s;
            ImmutableList immutableList = this.A04;
            ImmutableList immutableList2 = c35751gX.A04;
            C24750yX.A0G(immutableList, 0);
            C24750yX.A0G(immutableList2, 1);
            if (immutableList.size() == immutableList2.size()) {
                Iterable iterableA09 = AbstractC066207a.A09(0, immutableList.size());
                if (!(iterableA09 instanceof Collection) || !((Collection) iterableA09).isEmpty()) {
                    Iterator it = iterableA09.iterator();
                    while (it.hasNext()) {
                        int iA00 = ((AbstractC09700Me) it).A00();
                        InterfaceC877646s interfaceC877646s2 = (InterfaceC877646s) immutableList.get(iA00);
                        E e = immutableList2.get(iA00);
                        C24750yX.A0C(e);
                        if (!interfaceC877646s2.Baq((InterfaceC877646s) e)) {
                            break;
                        }
                    }
                    if (C24750yX.areEqual(this.A05, c35751gX.A05) || !C24750yX.areEqual(this.A01, c35751gX.A01) || !C24750yX.areEqual(this.A03, c35751gX.A03)) {
                        break;
                    }
                    return true;
                }
                if (C24750yX.areEqual(this.A05, c35751gX.A05)) {
                }
            }
        }
        return false;
    }
}
