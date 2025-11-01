package p000X;

/* renamed from: X.3Nt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70853Nt implements InterfaceC14920eO {
    public C1MV A00;
    public C63082tI A01;

    @Override // p000X.InterfaceC14920eO
    public void A51(String str, double d) {
        C63082tI c63082tI = this.A01;
        if (c63082tI == null) {
            throw AnonymousClass001.A0O();
        }
        c63082tI.A0C(str, Double.valueOf(d));
    }

    @Override // p000X.InterfaceC14920eO
    public void A52(String str, int i) {
        C63082tI c63082tI = this.A01;
        if (c63082tI == null) {
            throw AnonymousClass001.A0O();
        }
        c63082tI.A0C(str, Integer.valueOf(i));
    }

    @Override // p000X.InterfaceC14920eO
    public void A53(String str, long j) {
        C63082tI c63082tI = this.A01;
        if (c63082tI == null) {
            throw AnonymousClass001.A0O();
        }
        c63082tI.A0C(str, Long.valueOf(j));
    }

    @Override // p000X.InterfaceC14920eO
    public void A55(String str, String str2) {
        C24750yX.A0G(str2, 1);
        C63082tI c63082tI = this.A01;
        if (c63082tI == null) {
            throw AnonymousClass001.A0O();
        }
        c63082tI.A0D(str, str2);
    }

    @Override // p000X.InterfaceC14920eO
    public void Bf7() {
        C63082tI c63082tI = this.A01;
        if (c63082tI == null) {
            throw AnonymousClass001.A0O();
        }
        c63082tI.A09();
    }
}
