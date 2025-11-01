package p000X;

/* loaded from: classes8.dex */
public final class K91 implements C4ZM {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // p000X.C4ZM
    public String clientDocIdForQuery(String str) {
        C24750yX.A0G(str, 0);
        String str2 = this.A00;
        if (str2 == null || !C24750yX.areEqual(this.A02, str)) {
            return null;
        }
        return str2;
    }

    @Override // p000X.C4ZM
    public String persistIdForQuery(String str) {
        String str2 = this.A01;
        if (str2 == null || !C24750yX.areEqual(this.A02, str)) {
            return null;
        }
        return str2;
    }

    @Override // p000X.C4ZM
    public String schemaForQuery(String str) {
        String str2 = this.A03;
        if (str2 == null || !C24750yX.areEqual(this.A02, str)) {
            return null;
        }
        return str2;
    }
}
