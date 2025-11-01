package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BzU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25616BzU extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2YN A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function0 A03;

    public C25616BzU() {
        super("ThreadSettingsRowsSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean zEquals;
        int i = c89744Gn.A01;
        if (i == -680621655) {
            C82803sj c82803sj = (C82803sj) obj;
            Object obj2 = c82803sj.A01;
            Object obj3 = c82803sj.A00;
            C18P.A1I(obj2, obj3);
            zEquals = obj2.equals(obj3);
        } else {
            if (i == 239257522) {
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                Object obj4 = ((C2QO) obj).A01;
                C2YN c2yn = ((C25616BzU) c4aq).A01;
                AbstractC93764aE.A13(c41681s6, obj4, c2yn);
                return AbstractC22354AkF.A0d(C2YR.A00(c41681s6, c2yn, obj4, null), AbstractC22352AkD.A0X());
            }
            if (i != 1171108835) {
                return null;
            }
            C2QD c2qd = (C2QD) obj;
            E92 e92 = (E92) c2qd.A01;
            E92 e922 = (E92) c2qd.A00;
            C18P.A1I(e92, e922);
            zEquals = C24750yX.areEqual(e92.BF6(), e922.BF6());
        }
        return Boolean.valueOf(zEquals);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        Function0 function0 = this.A03;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list = this.A02;
        AbstractC93754aD.A1K(c44101wk, list);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        AbstractC22363AkO.A1L(c45131yYA0W, c44101wk, AbstractC22353AkE.A0U(c44101wk, list), C25616BzU.class, "ThreadSettingsRowsSection");
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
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
                C25616BzU c25616BzU = (C25616BzU) abstractC874845h;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25616BzU.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                Function0 function0 = this.A03;
                Function0 function02 = c25616BzU.A03;
                if (function0 != null) {
                    if (!function0.equals(function02)) {
                        return false;
                    }
                } else if (function02 != null) {
                    return false;
                }
                C2YN c2yn = this.A01;
                C2YN c2yn2 = c25616BzU.A01;
                if (c2yn != null) {
                    if (!c2yn.equals(c2yn2)) {
                        return false;
                    }
                } else if (c2yn2 != null) {
                    return false;
                }
                List list = this.A02;
                List list2 = c25616BzU.A02;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
