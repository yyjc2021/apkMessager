package p000X;

/* renamed from: X.TGe, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58445TGe {
    public static final U9A A02 = C58632Ta5.A00(new C59839TyV(29), 63);
    public long A00;
    public C59557TsM A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58445TGe) {
                C58445TGe c58445TGe = (C58445TGe) obj;
                if (this.A00 != c58445TGe.A00 || !C24750yX.areEqual(this.A01, c58445TGe.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC22364AkP.A00(this.A00, C18N.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextFieldValue(text='");
        sbA0k.append((Object) this.A01);
        sbA0k.append("', selection=");
        long j = this.A00;
        sbA0k.append((Object) AbstractC10760Rg.A0g("TextRange(", ", ", ')', AbstractC56224RyX.A0A(j), AbstractC36437HSs.A07(j)));
        AbstractC36440HSv.A1R(sbA0k, ", composition=");
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
