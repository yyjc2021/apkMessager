package p000X;

import java.util.List;

/* renamed from: X.S5i, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56414S5i extends AbstractC58722TbZ implements UCW {
    public TS9 A00;

    @Override // p000X.UCW
    public void APU(UCD ucd) {
        List list = this.A00.A04;
        if (0 < list.size()) {
            list.get(0);
            throw AnonymousClass001.A0R("getLayer");
        }
        ucd.APe();
    }

    @Override // p000X.UCW
    public /* synthetic */ void CDs() {
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C56414S5i) && C24750yX.areEqual(this.A00, ((C56414S5i) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DisplayingDisappearingItemsNode(animator=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
