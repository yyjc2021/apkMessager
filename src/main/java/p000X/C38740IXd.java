package p000X;

import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.IXd */
/* loaded from: classes8.dex */
public final class C38740IXd extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JO9 A01;
    public C118825ig A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A03;

    public C38740IXd() {
        super("NTGroupSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == 239257522) {
            return AbstractC42003Jtb.A01((Pair) ((C2QO) obj).A01, (C44101wk) c89744Gn.A00.A00);
        }
        if (i != 1171108835) {
            return null;
        }
        C2QD c2qd = (C2QD) obj;
        return Boolean.valueOf(AnonymousClass001.A1P(((L02) ((Pair) c2qd.A01).first).Aeo(), ((L02) ((Pair) c2qd.A00).first).Aeo()));
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0S(AbstractC874845h abstractC874845h) {
        return ((C38740IXd) abstractC874845h).A02;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        IWW iww = (IWW) abstractC64162vT;
        IWW iww2 = (IWW) abstractC64162vT2;
        iww2.A00 = iww.A00;
        iww2.A01 = iww.A01;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        JO9 jo9 = this.A01;
        if (jo9 != null) {
            C37777HxI c37777HxI = jo9.A00;
            C0M4 c0m4 = c37777HxI.A06;
            ((C40905JXi) c0m4.get()).A00(c37777HxI.A01, "FINAL_RENDER_END");
            ((C40905JXi) c0m4.get()).A01(c37777HxI.A01, (short) 2);
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Y(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        ((C38740IXd) abstractC874845h2).A02 = ((C38740IXd) abstractC874845h).A02;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        IWW iww = (IWW) super.A03;
        List listA00 = null;
        KEY key = null;
        C118825ig c118825ig = this.A03;
        if (c118825ig != null) {
            try {
                listA00 = C40992JaM.A00(c118825ig);
            } catch (Exception e) {
                AbstractC41934Js0.A00(c118825ig, e);
            }
            key = new KEY();
            key.A00 = c44101wk;
        }
        iww.A01 = listA00;
        iww.A00 = key;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0b(C44101wk c44101wk) {
        this.A02 = this.A03;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        IWW iww = (IWW) super.A03;
        C118825ig c118825ig = this.A03;
        List list = iww.A01;
        KEY key = iww.A00;
        AbstractC41934Js0.A03(c118825ig, "NTGroup.createChildren");
        ArrayList arrayListA02 = AbstractC42003Jtb.A02(c118825ig, list);
        key.A00 = c44101wk;
        if (AbstractC42032JuC.A02(c118825ig).A02 == null) {
            AbstractC42032JuC.A02(c118825ig).A02 = key;
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, arrayListA02);
        c2q1A0U.A05(AbstractC90174Ip.A0C(c44101wk, C38740IXd.class, "NTGroupSection"));
        c2q1A0U.A04(AbstractC90174Ip.A08(c44101wk, C38740IXd.class, "NTGroupSection"));
        c45131yYA0W.A00(c2q1A0U);
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new IWW();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new IWW();
        }
        return abstractC874845hA0k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L42;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C38740IXd c38740IXd = (C38740IXd) abstractC874845h;
                C118825ig c118825ig = this.A03;
                C118825ig c118825ig2 = c38740IXd.A03;
                if (c118825ig == null) {
                    if (c118825ig2 != null) {
                        return false;
                    }
                }
                JO9 jo9 = this.A01;
                JO9 jo92 = c38740IXd.A01;
                if (jo9 != null) {
                    if (!jo9.equals(jo92)) {
                        return false;
                    }
                } else if (jo92 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c38740IXd.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
