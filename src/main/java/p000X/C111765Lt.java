package p000X;

import android.util.LruCache;

/* renamed from: X.5Lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111765Lt implements InterfaceC165027nD, InterfaceC44428KwW {
    public final C0K4 A00;
    public final C111775Lu A01;
    public final C111805Lx A02;
    public final C111795Lw A03;
    public final /* synthetic */ AbstractC1519879f A04;

    public C111765Lt(AbstractC1519879f abstractC1519879f) {
        C24750yX.A0G(abstractC1519879f, 1);
        this.A04 = abstractC1519879f;
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A01, new C186528qB(abstractC1519879f, 43));
        this.A00 = c0k4A00;
        this.A01 = new C111775Lu((LruCache) c0k4A00.getValue(), abstractC1519879f);
        this.A03 = new C111795Lw((LruCache) this.A00.getValue(), abstractC1519879f);
        this.A02 = new C111805Lx((LruCache) this.A00.getValue(), abstractC1519879f);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AQe() {
        return this.A04.AQe();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean ARN(String str) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean ARO(String str) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AYj() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AZ9() {
        return this.A04.AZ9();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AZA() {
        return this.A04.AZA();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Ak3() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Alv() {
        return this.A04.Alv();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AmD() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AmE() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public int An8() {
        return this.A04.An8();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awq() {
        return this.A04.Awq();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awt() {
        return this.A04.Awt();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awu() {
        return this.A04.Awu();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awv() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awx() {
        return this.A04.Awx();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awy() {
        return this.A04.Awy();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Ax7() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public int Axt() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public int Axu() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BFC() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BFx() {
        return this.A04.BFx();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BML() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BV4(int i) {
        return this.A04.BV4(i);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BZ0() {
        return this.A04.BZ0();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BcM() {
        return this.A04.BcM();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Bfx() {
        return this.A04.Bfx();
    }

    @Override // p000X.InterfaceC44428KwW
    public void C8s(C111815Ly c111815Ly, Integer num) {
        C24750yX.A0G(c111815Ly, 0);
        C24750yX.A0G(num, 1);
        Integer num2 = c111815Ly.A0A;
        Integer num3 = C0RG.A00;
        if (num2 == num3 && this.A04.BFx()) {
            this.A02.C8s(c111815Ly, num);
        } else if (num2 == num3 && this.A04.AQe()) {
            this.A03.C8s(c111815Ly, num);
        } else {
            this.A01.C8s(c111815Ly, num);
        }
    }

    @Override // p000X.InterfaceC44428KwW
    public void C90(C111815Ly c111815Ly, Integer num) {
        C24750yX.A0G(c111815Ly, 0);
        C24750yX.A0G(num, 1);
        Integer num2 = c111815Ly.A0A;
        Integer num3 = C0RG.A00;
        if (num2 == num3 && this.A04.BFx()) {
            this.A02.C90(c111815Ly, num);
        } else if (num2 == num3 && this.A04.AQe()) {
            this.A03.C90(c111815Ly, num);
        } else {
            this.A01.C90(c111815Ly, num);
        }
    }

    @Override // p000X.InterfaceC165027nD
    public boolean D7M() {
        return this.A04.D7M();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean DJx() {
        return this.A04.DJx();
    }

    @Override // p000X.InterfaceC165027nD
    public int getMarkerId() {
        throw C0RU.createAndThrow();
    }
}
