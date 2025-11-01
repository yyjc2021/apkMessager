package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.IqD */
/* loaded from: classes8.dex */
public final class C39510IqD extends AbstractC40253J6q {
    public final String A00;
    public final String A01;
    public final List A02;
    public final boolean A03;

    @NeverInline
    public C39510IqD(String str, String str2, List list, boolean z) {
        C24750yX.A0G(list, 3);
        this.A01 = str;
        this.A00 = str2;
        this.A02 = list;
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39510IqD) {
                C39510IqD c39510IqD = (C39510IqD) obj;
                if (!C24750yX.areEqual(this.A01, c39510IqD.A01) || !C24750yX.areEqual(this.A00, c39510IqD.A00) || !C24750yX.areEqual(this.A02, c39510IqD.A02) || this.A03 != c39510IqD.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A02, AnonymousClass001.A04(this.A00, AbstractC93734aB.A03(this.A01))), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TopicalResultsScreen(title=");
        sbA0k.append(this.A01);
        sbA0k.append(", subtitle=");
        sbA0k.append(this.A00);
        sbA0k.append(", images=");
        sbA0k.append(this.A02);
        sbA0k.append(", showLongPressTooltip=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}
