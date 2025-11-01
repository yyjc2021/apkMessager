package p000X;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Tjf */
/* loaded from: classes11.dex */
public final class C59177Tjf implements InterfaceC164817mo {
    public final C4CM A00;
    public final List A01;
    public final AtomicBoolean A02;
    public final AtomicInteger A03 = AbstractC36437HSs.A16();
    public final InterfaceC163837l8 A04;
    public final InterfaceC164817mo A05;
    public volatile InterfaceC22249AiT A06;
    public volatile Runnable A07;

    public C59177Tjf(InterfaceC164817mo interfaceC164817mo) {
        this.A05 = interfaceC164817mo;
        List listSynchronizedList = Collections.synchronizedList(AnonymousClass001.A0t());
        C24750yX.A0C(listSynchronizedList);
        this.A01 = listSynchronizedList;
        this.A00 = AbstractC29461Jl.A02();
        this.A02 = new AtomicBoolean(true);
        this.A04 = new C59175Tjd(this);
    }

    @Override // p000X.InterfaceC164817mo
    public boolean ATL(int i) {
        return this.A05.ATL(i);
    }

    @Override // p000X.InterfaceC164817mo
    public C1279360w AiV() {
        return this.A05.AiV();
    }

    @Override // p000X.InterfaceC164817mo
    public void CoH() {
        this.A01.clear();
        this.A05.CoH();
    }

    @Override // p000X.InterfaceC164817mo
    public void Cp7(InterfaceC163837l8 interfaceC163837l8) {
        C24750yX.A0G(interfaceC163837l8, 0);
        List list = this.A01;
        boolean zIsEmpty = list.isEmpty();
        list.remove(interfaceC163837l8);
        if (!list.isEmpty() || zIsEmpty) {
            return;
        }
        this.A05.Cp7(this.A04);
    }

    @Override // p000X.InterfaceC164817mo
    public void D1s(InterfaceC163837l8 interfaceC163837l8) {
        if (interfaceC163837l8 != null) {
            List list = this.A01;
            if (!list.isEmpty()) {
                list.add(interfaceC163837l8);
            } else {
                list.add(interfaceC163837l8);
                this.A05.D1s(this.A04);
            }
        }
    }

    @Override // p000X.InterfaceC164817mo
    public boolean DHm(String str, Object obj) {
        return this.A05.DHm(str, obj);
    }

    @Override // p000X.InterfaceC164817mo
    public void destroy() {
        this.A05.destroy();
    }
}
