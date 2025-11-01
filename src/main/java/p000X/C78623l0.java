package p000X;

import java.util.Set;

/* renamed from: X.3l0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78623l0 implements C48v {
    public final Set A00;

    public C78623l0(Integer num) {
        C24750yX.A0G(num, 1);
        C1VX c1vx = new C1VX();
        c1vx.A00 = num;
        Integer num2 = C0RG.A01;
        c1vx.A04(num2);
        String str = c1vx.A02().A01;
        C1VX c1vx2 = new C1VX();
        c1vx2.A00 = num;
        Integer num3 = C0RG.A00;
        c1vx2.A04(num3);
        c1vx2.A03(num3);
        String str2 = c1vx2.A02().A01;
        C1VX c1vx3 = new C1VX();
        c1vx3.A00 = num;
        c1vx3.A04(num3);
        c1vx3.A03(num2);
        String str3 = c1vx3.A02().A01;
        C1VX c1vx4 = new C1VX();
        c1vx4.A00 = num;
        c1vx4.A04(num3);
        c1vx4.A03(C0RG.A0C);
        this.A00 = AbstractC061004r.A0G(new String[]{str, str2, str3, c1vx4.A02().A01});
    }

    @Override // p000X.C48v
    public Set B6U() {
        return this.A00;
    }

    @Override // p000X.C48v
    public /* synthetic */ Set B8N() {
        return C18170lm.A00;
    }

    @Override // p000X.C48v
    public /* synthetic */ Set BKn() {
        return C18170lm.A00;
    }

    @Override // p000X.C48v
    public /* synthetic */ Set BKo() {
        return C18170lm.A00;
    }

    @Override // p000X.C48v
    public String getTag() {
        return "StartupMarkerAudit";
    }
}
