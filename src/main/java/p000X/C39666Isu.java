package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Isu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39666Isu extends KL1 {
    public AnonymousClass473 A00;
    public KOb A01;
    public String A02;
    public Function0 A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39666Isu) {
                C39666Isu c39666Isu = (C39666Isu) obj;
                if (!C24750yX.areEqual(this.A00, c39666Isu.A00) || !C24750yX.areEqual(this.A01, c39666Isu.A01) || !C24750yX.areEqual(this.A02, c39666Isu.A02) || !C24750yX.areEqual(this.A03, c39666Isu.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass001.A04(this.A02, AnonymousClass002.A03(this.A01, C18N.A06(this.A00))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIP13nTransparencyArgs(foaUserSession=");
        sbA0k.append(this.A00);
        sbA0k.append(", content=");
        sbA0k.append(this.A01);
        sbA0k.append(", responseId=");
        sbA0k.append(this.A02);
        sbA0k.append(", onEditMemoryClicked=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
