package p000X;

import java.util.List;

/* renamed from: X.SHp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56558SHp extends C0JW implements U9T {
    public final EnumC37081iu A00 = EnumC37081iu.A05;
    public final List A01;

    public C56558SHp(List list) {
        this.A01 = list;
    }

    @Override // p000X.U9T
    public List AiS() {
        return this.A01;
    }

    @Override // p000X.U9T
    public EnumC37081iu Awe() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C56558SHp) && C24750yX.areEqual(this.A01, ((C56558SHp) obj).A01));
    }

    public int hashCode() {
        return C18N.A06(this.A01);
    }
}
