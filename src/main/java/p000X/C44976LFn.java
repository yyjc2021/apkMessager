package p000X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.facebook.orca.R;
import kotlin.jvm.functions.Function1;

/* renamed from: X.LFn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44976LFn implements InterfaceC50568OZd, EBX, E9C {
    public Context A00;
    public LifecycleRegistry A01;
    public LER A02;
    public C36590Ha1 A03;
    public C36602HaD A04;
    public EnumC46564MFr A05;
    public C36809Hdd A06;
    public String A07;
    public String A08;
    public /* synthetic */ C22974Aul A09;

    @Override // p000X.InterfaceC50568OZd
    public boolean A8F() {
        return false;
    }

    @Override // p000X.InterfaceC50568OZd
    public void ANz() {
        C36602HaD c36602HaD;
        stop();
        C36768Hcy.A00(this.A02.A02);
        C36809Hdd c36809Hdd = this.A06;
        if (c36809Hdd != null && (c36602HaD = this.A04) != null) {
            c36809Hdd.A05.A00.remove(c36602HaD);
            c36809Hdd.A06.A00.remove(c36602HaD);
            this.A04 = null;
        }
        this.A06 = null;
    }

    @Override // p000X.InterfaceC50568OZd
    public String AYv() {
        return this.A07;
    }

    @Override // p000X.InterfaceC50568OZd
    public String Abw() {
        return this.A08;
    }

    @Override // p000X.InterfaceC50568OZd
    public View AgT(Context context) {
        LER ler = this.A02;
        Context context2 = ler.A00;
        C36768Hcy c36768Hcy = ler.A02;
        C24750yX.A0I(context2, c36768Hcy);
        C36783HdD c36783HdD = new C36783HdD(context2);
        AbstractC22359AkK.A19(c36783HdD);
        c36768Hcy.A04(c36783HdD);
        return c36783HdD;
    }

    @Override // p000X.InterfaceC50568OZd
    public /* bridge */ /* synthetic */ View ArK() {
        return this.A03;
    }

    @Override // p000X.InterfaceC50568OZd
    public EnumC46564MFr B5v() {
        return this.A05;
    }

    @Override // p000X.InterfaceC50568OZd
    public View BO0(Context context) {
        LER ler = this.A02;
        Context context2 = ler.A00;
        C36768Hcy c36768Hcy = ler.A02;
        C24750yX.A0I(context2, c36768Hcy);
        C36783HdD c36783HdD = new C36783HdD(context2);
        AbstractC22359AkK.A19(c36783HdD);
        c36768Hcy.A04(c36783HdD);
        return c36783HdD;
    }

    @Override // p000X.E9C
    public InterfaceC44614KzY Bda(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, HTZ htz2, int i, int i2) {
        return this.A09.Bda(c49632Go, abstractC89014Dc, htz, htz2, i, i2);
    }

    @Override // p000X.InterfaceC50568OZd
    public void Bts() {
    }

    @Override // p000X.EBX
    public /* bridge */ /* synthetic */ void BxE(InterfaceC50500OVr interfaceC50500OVr) {
        LG5 lg5 = (LG5) interfaceC50500OVr;
        C24750yX.A0G(lg5, 0);
        C2IB c2ib = (C2IB) lg5.A01;
        if (c2ib != null) {
            this.A03.D40(c2ib);
        }
        Function1 function1 = ((LG4) lg5.A00).A04;
        if (!C07260Aa.A06(1, function1) || function1 == null) {
            return;
        }
        C49955O5s c49955O5s = new C49955O5s(this, function1, 1);
        Context context = this.A02.Abs().A00;
        C24750yX.A0C(context);
        NP3.A05(context, c49955O5s);
    }

    @Override // p000X.InterfaceC50568OZd
    public void C33() {
        this.A02.A00();
    }

    @Override // p000X.InterfaceC50568OZd
    public void C3x(boolean z) {
        this.A02.A02(z ? C0RG.A0C : C0RG.A01);
    }

    @Override // p000X.InterfaceC50568OZd
    public void Ce8(C36809Hdd c36809Hdd) {
        this.A01.setCurrentState(Lifecycle.State.RESUMED);
        C36602HaD c36602HaD = (C36602HaD) this.A02.Abs().A00(R.id._name_removed__res_0x7f0b0242);
        if (c36602HaD == null || c36809Hdd == null) {
            return;
        }
        this.A06 = c36809Hdd;
        this.A04 = c36602HaD;
        c36809Hdd.A05.A00.add(c36602HaD);
        c36809Hdd.A06.A00.add(c36602HaD);
    }

    @Override // p000X.InterfaceC50568OZd
    public boolean Clf(Context context, int i) {
        return false;
    }

    @Override // p000X.InterfaceC50568OZd
    public void Clp() {
    }

    @Override // p000X.EBX
    public void D1i(N04 n04) {
        this.A02.A01(n04);
    }

    @Override // p000X.E9C
    public boolean D94(C118825ig c118825ig, HTZ htz, HTZ htz2, Object obj, Object obj2) {
        return this.A09.D94(c118825ig, htz, htz2, obj, obj2);
    }

    @Override // p000X.InterfaceC50568OZd
    public void DHo(int i) {
    }

    @Override // p000X.InterfaceC50568OZd
    public void destroy() {
        this.A01.setCurrentState(Lifecycle.State.DESTROYED);
    }

    @Override // p000X.InterfaceC50568OZd
    public Context getContext() {
        return this.A00;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public /* bridge */ /* synthetic */ Lifecycle getLifecycle() {
        return this.A01;
    }

    @Override // p000X.InterfaceC50568OZd
    public void stop() {
        this.A01.setCurrentState(Lifecycle.State.CREATED);
    }
}
