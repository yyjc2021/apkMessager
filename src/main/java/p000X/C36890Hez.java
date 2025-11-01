package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Hez, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36890Hez extends AbstractC36891Hf0 {
    public final C36924Hfa A00;
    public final String A01;
    public final boolean A02;
    public final C36884Het A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C36890Hez(C36924Hfa c36924Hfa, C36884Het c36884Het, String str, boolean z) {
        super(c36884Het, str, z);
        C18Q.A0W(str, c36924Hfa, c36884Het);
        this.A01 = str;
        this.A00 = c36924Hfa;
        this.A03 = c36884Het;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36890Hez) {
                C36890Hez c36890Hez = (C36890Hez) obj;
                if (!C24750yX.areEqual(this.A01, c36890Hez.A01) || !C24750yX.areEqual(this.A00, c36890Hez.A00) || !C24750yX.areEqual(this.A03, c36890Hez.A03) || this.A02 != c36890Hez.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A01))), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ParseResult(key=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC50862Ofx.A00(52));
        sbA0k.append(this.A00);
        sbA0k.append(", summary=");
        sbA0k.append(this.A03);
        sbA0k.append(", isCompleteResponse=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
