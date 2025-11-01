package p000X;

/* renamed from: X.IRp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38598IRp extends AbstractC63432tz {
    public C1GB A00;
    public JO8 A01;

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38598IRp c38598IRp = (C38598IRp) c1gb;
                if (this.mId == c38598IRp.mId || (this.A00.isEquivalentTo(c38598IRp.A00) && this.A01.equals(c38598IRp.A01))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public C1GB makeShallowCopy() {
        C38598IRp c38598IRp = (C38598IRp) super.makeShallowCopy();
        c38598IRp.A00 = c38598IRp.A00.makeShallowCopy();
        return c38598IRp;
    }

    @Override // p000X.AbstractC63432tz, p000X.C1GB
    public C2G3 resolve(C466623n c466623n, AnonymousClass260 anonymousClass260, int i, int i2) throws Exception {
        C29G c29gA02;
        C41681s6 c41681s6 = anonymousClass260.A05;
        C1GB c1gb = this.A00;
        if (c1gb == null) {
            c29gA02 = null;
        } else {
            JO8 jo8 = this.A01;
            int i3 = c1gb.mId;
            C118825ig c118825ig = jo8.A00;
            AbstractC42032JuC.A06(c118825ig).ASO(103, i3);
            AbstractC42032JuC.A06(c118825ig).ASI(103, i3, "logging_id", AbstractC42032JuC.A09(c118825ig));
            try {
                c29gA02 = C472525w.A02(this.A00, c41681s6, c466623n);
                AbstractC42032JuC.A06(jo8.A00).ASM(103, this.A00.mId);
            } catch (Exception e) {
                AbstractC42032JuC.A06(jo8.A00).ASL(103, this.A00.mId);
                throw e;
            }
        }
        return new C2G3(super.A00, c29gA02);
    }
}
