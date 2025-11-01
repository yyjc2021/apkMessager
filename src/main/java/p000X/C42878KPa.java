package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.KPa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42878KPa implements InterfaceC44627Kzl {
    public String A00;

    public C42878KPa(String str) {
        this.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC44627Kzl
    public String BIU() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C42878KPa) && C24750yX.areEqual(this.A00, ((C42878KPa) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("UserDefinedPrompt(text=", this.A00);
    }
}
