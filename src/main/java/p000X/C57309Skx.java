package p000X;

/* renamed from: X.Skx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57309Skx {
    public AbstractC57330SlU A00;
    public U7H A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57309Skx) {
                C57309Skx c57309Skx = (C57309Skx) obj;
                if (!C24750yX.areEqual(this.A00, c57309Skx.A00) || !C24750yX.areEqual(this.A01, c57309Skx.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VectorizedKeyframeSpecElementInfo(vectorValue=");
        sbA0k.append(this.A00);
        sbA0k.append(", easing=");
        sbA0k.append(this.A01);
        sbA0k.append(", arcMode=");
        sbA0k.append((Object) AbstractC10760Rg.A0R("ArcMode(value=", ')', 0));
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
