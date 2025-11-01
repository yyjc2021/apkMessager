package p000X;

/* renamed from: X.Hfo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36938Hfo extends AbstractC40087J0b {
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public C36938Hfo(Object obj, Object obj2, String str, String str2) {
        C24750yX.A0G(str2, 3);
        this.A02 = str;
        this.A00 = obj;
        this.A03 = str2;
        this.A01 = obj2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36938Hfo) {
                C36938Hfo c36938Hfo = (C36938Hfo) obj;
                if (!C24750yX.areEqual(this.A02, c36938Hfo.A02) || !C24750yX.areEqual(this.A00, c36938Hfo.A00) || !C24750yX.areEqual(this.A03, c36938Hfo.A03) || !C24750yX.areEqual(this.A01, c36938Hfo.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A03, AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A02))) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SnapshotAndVariableUpdate(dataModuleType=");
        sbA0k.append(this.A02);
        sbA0k.append(", snapshot=");
        sbA0k.append(this.A00);
        sbA0k.append(", variableIdentifier=");
        sbA0k.append(this.A03);
        sbA0k.append(", value=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
