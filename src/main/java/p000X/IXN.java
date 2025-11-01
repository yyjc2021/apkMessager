package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.DexStore;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IXN extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function1 A02;

    public IXN() {
        super("FDSSubNavigationBarSection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A01;
        Function1 function1 = this.A02;
        int i = this.A00;
        C24750yX.A0G(c44101wk, 0);
        if (immutableList == null) {
            return null;
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        int size = immutableList.size();
        int i2 = 0;
        while (i2 < size) {
            C40952JZh c40952JZh = (C40952JZh) immutableList.get(i2);
            if (c40952JZh != null) {
                FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c44101wk);
                C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                C38685IVa c38685IVa = new C38685IVa();
                IGX igx = new IGX(c38685IVa, c44101wk, 0, 0);
                igx.A03 = new String[]{DexStore.CONFIG_FILENAME, "fbUserSession", "isLastItemInList"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                igx.A02 = bitSetA1D;
                igx.A00 = c38685IVa;
                igx.A01 = c44101wk;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38685IVa.A02 = fbUserSessionA09;
                bitSetA1D.set(1);
                boolean zA1P = AnonymousClass001.A1P(i2, immutableList.size() - 1);
                C38685IVa c38685IVa2 = igx.A00;
                c38685IVa2.A06 = zA1P;
                BitSet bitSet = igx.A02;
                bitSet.set(2);
                c38685IVa2.A03 = c40952JZh;
                bitSet.set(0);
                AbstractC165607oQ.A1M(igx);
                igx.A2D(false);
                igx.A27(c40952JZh.A01);
                boolean z = i2 == i;
                C38685IVa c38685IVa3 = igx.A00;
                c38685IVa3.A05 = z;
                c38685IVa3.A00 = i2 + 1;
                int size2 = immutableList.size();
                C38685IVa c38685IVa4 = igx.A00;
                c38685IVa4.A01 = size2;
                c38685IVa4.A04 = new C22457Alx(i2, 0, function1);
                AbstractC88894Cm.A05(igx.A02, igx.A03, 3);
                igx.A0D();
                c51502PvA00.A05(igx.A00);
                c45131yYA0W.A01(c51502PvA00.A01());
            }
            i2++;
        }
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXN ixn = (IXN) abstractC874845h;
                ImmutableList immutableList = this.A01;
                ImmutableList immutableList2 = ixn.A01;
                if (immutableList != null) {
                    if (immutableList.equals(immutableList2)) {
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
                if (this.A00 == ixn.A00) {
                    Function1 function1 = this.A02;
                    Function1 function12 = ixn.A02;
                    if (function1 != null) {
                        if (!function1.equals(function12)) {
                            return false;
                        }
                    } else if (function12 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
