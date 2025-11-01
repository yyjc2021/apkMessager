package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9Qd */
/* loaded from: classes5.dex */
public final class C197109Qd extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 6)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A02;

    public C197109Qd() {
        super("HScrollAttachmentSection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 != 239257522) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        int i = ((C2QO) obj).A00;
        C197109Qd c197109Qd = (C197109Qd) c4aq;
        ImmutableList immutableList = c197109Qd.A01;
        int i2 = c197109Qd.A00;
        C24750yX.A0I(c41681s6, immutableList);
        C2Q5 c2q5 = new C2Q5();
        C2GO c2goA00 = C2GL.A00(c41681s6);
        c2goA00.A2P((C1GB) immutableList.get(i));
        c2goA00.A19(i2);
        c2q5.A03(c2goA00);
        return new C2Q6(c2q5);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A02;
        C24750yX.A0I(c44101wk, immutableList);
        C45131yY c45131yY = new C45131yY();
        C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
        c2q1A00.A06(immutableList);
        c2q1A00.A05(AbstractC90174Ip.A0C(c44101wk, C197109Qd.class, "HScrollAttachmentSection"));
        c45131yY.A00(c2q1A00);
        C45141yZ c45141yZ = c45131yY.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C197109Qd c197109Qd = (C197109Qd) abstractC874845h;
                if (this.A00 == c197109Qd.A00) {
                    ImmutableList immutableList = this.A01;
                    ImmutableList immutableList2 = c197109Qd.A01;
                    if (immutableList != null) {
                        if (immutableList2 != null && immutableList.size() == c197109Qd.A01.size()) {
                            C4GG it = this.A01.iterator();
                            C4GG it2 = c197109Qd.A01.iterator();
                            while (it.hasNext() && it2.hasNext()) {
                                if (!((C1GB) it.next()).isEquivalentTo((C1GB) it2.next())) {
                                }
                            }
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    ImmutableList immutableList3 = this.A02;
                    ImmutableList immutableList4 = c197109Qd.A02;
                    if (immutableList3 != null) {
                        if (!immutableList3.equals(immutableList4)) {
                            return false;
                        }
                    } else if (immutableList4 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
