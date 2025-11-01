package p000X;

/* loaded from: classes11.dex */
public final class TFU {
    public final C59899TzY A00 = new C59899TzY(AbstractC57769Sur.A00);

    public final void A00(C58734Tbl c58734Tbl) {
        if (c58734Tbl.A0F != null) {
            this.A00.remove(c58734Tbl);
        } else {
            AbstractC58463THh.A01("DepthSortedSet.remove called on an unattached node");
            throw C0RU.createAndThrow();
        }
    }

    public String toString() {
        return this.A00.toString();
    }
}
