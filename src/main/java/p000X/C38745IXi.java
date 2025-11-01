package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* renamed from: X.IXi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38745IXi extends AbstractC874845h {
    public static final C40835JUm A03 = new C40835JUm();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ENZ A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Integer A02;

    public C38745IXi() {
        super("DogfoodingAssistantBottomSheetSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 != 1935729872) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C38745IXi c38745IXi = (C38745IXi) c4aq;
        return A03.A00((C44101wk) c1gf.A00, c38745IXi.A00, c38745IXi.A01, c38745IXi.A02, ((C38700IVp) this.A03).A00);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C38700IVp) abstractC64162vT2).A00 = ((C38700IVp) abstractC64162vT).A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0K;
        HT4 ht4A0J2;
        C38700IVp c38700IVp = (C38700IVp) this.A03;
        ENZ enz = this.A01;
        C24750yX.A0G(enz, 2);
        GraphQLResult graphQLResult = enz.A02;
        ImmutableList immutableListA0p = (graphQLResult == null || (ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03) == null || (ht4A0J = C18N.A0J(ht4, C37980I2z.class, -993080230, 529437944)) == null || (ht4A0K = AbstractC165647oU.A0K(ht4A0J, C37977I2w.class, -1390327732, -87543132)) == null || (ht4A0J2 = C18N.A0J(ht4A0K, C37976I2v.class, -1249574770, 514477624)) == null) ? null : AbstractC22353AkE.A0p(ht4A0J2, C37975I2u.class, -316513771);
        int i = 0;
        if (immutableListA0p != null) {
            int size = immutableListA0p.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                if (((TreeJNI) immutableListA0p.get(i2)).getBooleanValue(-1249853396)) {
                    i = i2;
                    break;
                }
                i2++;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf != null) {
            c38700IVp.A00 = numValueOf.intValue();
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C38700IVp c38700IVp = (C38700IVp) this.A03;
        C40835JUm c40835JUm = A03;
        FbUserSession fbUserSession = this.A00;
        ENZ enz = this.A01;
        Integer num = this.A02;
        int i = c38700IVp.A00;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(fbUserSession, enz, num);
        return c40835JUm.A00(c44101wk, fbUserSession, enz, num, i);
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C38700IVp();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C38700IVp();
        }
        return abstractC874845hA0k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C38745IXi c38745IXi = (C38745IXi) abstractC874845h;
                Integer num = this.A02;
                Integer num2 = c38745IXi.A02;
                if (num == null) {
                    if (num2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c38745IXi.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                ENZ enz = this.A01;
                ENZ enz2 = c38745IXi.A01;
                if (enz != null) {
                    if (!enz.equals(enz2)) {
                        return false;
                    }
                } else if (enz2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
