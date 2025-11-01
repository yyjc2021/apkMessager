package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.2JJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2JJ implements InterfaceC877046k {
    public C2JO A00;
    public boolean A01;
    public final String A02;
    public final Function0 A03;
    public final Object[] A04;

    public C2JJ(String str, Function0 function0, Object[] objArr) {
        C24750yX.A0G(str, 1);
        this.A04 = objArr;
        this.A03 = function0;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC877046k
    public void AAO() {
        if (this.A01) {
            throw AnonymousClass001.A0P("Attach should only be called when detached!");
        }
        this.A00 = (C2JO) this.A03.invoke();
        this.A01 = true;
    }

    @Override // p000X.InterfaceC877046k
    public void AO1() {
        if (!this.A01) {
            throw AnonymousClass001.A0P("Detach should only be called when attached!");
        }
        C2JO c2jo = this.A00;
        if (c2jo != null) {
            c2jo.A00.invoke();
        }
        this.A01 = false;
    }

    @Override // p000X.InterfaceC877046k
    public String BLr() {
        return this.A02;
    }

    @Override // p000X.InterfaceC877046k
    public boolean D93(InterfaceC877046k interfaceC877046k) {
        C24750yX.A0G(interfaceC877046k, 0);
        return !C2HV.A02(this.A04, ((C2JJ) interfaceC877046k).A04);
    }

    @Override // p000X.InterfaceC877046k
    public boolean DK0() {
        return false;
    }
}
