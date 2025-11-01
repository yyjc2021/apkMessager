package p000X;

/* renamed from: X.2CV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2CV extends C4IM {
    public final Integer A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2CV(String str, Integer num) {
        super(AbstractC10760Rg.A0a("Unmodified(reason='", str, '\''));
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = num;
    }

    public static C2CV A00(Integer num, String str) {
        return new C2CV(str, num);
    }

    @Override // p000X.C4IM
    public Integer A01() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2CV) {
                C2CV c2cv = (C2CV) obj;
                if (!C24750yX.areEqual(this.A01, c2cv.A01) || !C24750yX.areEqual(this.A00, c2cv.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01.hashCode() * 31) + AnonymousClass001.A00(this.A00);
    }

    @Override // p000X.C4IM
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Unmodified(reason=");
        sb.append(this.A01);
        sb.append(", bestAllowlistedSize=");
        sb.append(this.A00);
        sb.append(')');
        return sb.toString();
    }
}
