package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Bz4 */
/* loaded from: classes6.dex */
public final class C25590Bz4 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "items")
    public List A01;

    public C25590Bz4() {
        super("ListItemSection");
        this.A01 = Collections.emptyList();
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        List<ImmutableList> list = this.A01;
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C51542Pz c51542PzA05 = C51532Py.A05(c44101wk);
        int i = 0;
        c51542PzA05.A2R(0);
        c51542PzA05.A2Q(0);
        c51542PzA05.A00.A02 = 1;
        c51502PvA00.A04(c51542PzA05);
        c45131yYA0W.A00(c51502PvA00);
        for (ImmutableList immutableList : list) {
            C22599AoI c22599AoI = new C22599AoI();
            c22599AoI.A00 = fbUserSession;
            c22599AoI.A01 = immutableList;
            c22599AoI.A07 = Integer.toString(i);
            c45131yYA0W.A01(c22599AoI);
            i++;
        }
        return c45131yYA0W.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L35;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25590Bz4 c25590Bz4 = (C25590Bz4) abstractC874845h;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25590Bz4.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                List list = this.A01;
                List list2 = c25590Bz4.A01;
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
