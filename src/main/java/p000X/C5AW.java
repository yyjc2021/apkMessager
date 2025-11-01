package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5AW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5AW extends C0JW implements InterfaceC163557ke {
    public BTM A00;
    public BTM A01;
    public EAX A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;
    public String A06;
    public InterfaceC60216UDy A07;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C5AW)) {
            return false;
        }
        C5AW c5aw = (C5AW) interfaceC163557ke;
        return getId() == c5aw.getId() && C24750yX.areEqual(this.A06, c5aw.A06) && C24750yX.areEqual(this.A05, c5aw.A05) && this.A00.equals(c5aw.A00) && this.A01.equals(c5aw.A01) && C24750yX.areEqual(this.A03, c5aw.A03);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5AW) {
                C5AW c5aw = (C5AW) obj;
                if (!C24750yX.areEqual(this.A06, c5aw.A06) || !C24750yX.areEqual(this.A05, c5aw.A05) || !C24750yX.areEqual(this.A07, c5aw.A07) || !C24750yX.areEqual(this.A04, c5aw.A04) || !C24750yX.areEqual(this.A00, c5aw.A00) || !C24750yX.areEqual(this.A01, c5aw.A01) || !C24750yX.areEqual(this.A02, c5aw.A02) || !C24750yX.areEqual(this.A03, c5aw.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return AbstractC93744aC.A03(this.A06, this.A05);
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A00, (((AnonymousClass001.A04(this.A05, AbstractC93734aB.A03(this.A06)) + AnonymousClass001.A00(this.A07)) * 31) + AbstractC93734aB.A04(this.A04)) * 31))));
    }
}
