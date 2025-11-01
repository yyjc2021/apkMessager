package p000X;

import android.text.Layout;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bx8 */
/* loaded from: classes6.dex */
public final class C25470Bx8 extends AbstractC63432tz {
    public static final Layout.Alignment A05 = Layout.Alignment.ALIGN_CENTER;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Runnable A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C25470Bx8() {
        super("DefaultEmptyComponent");
        this.A01 = A05;
    }

    public static BZ3 A05(C41681s6 c41681s6) {
        C25470Bx8 c25470Bx8 = new C25470Bx8();
        BZ3 bz3 = new BZ3(c25470Bx8, c41681s6, 0, 0);
        bz3.A03 = new String[]{"message"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        bz3.A02 = bitSetA1D;
        bz3.A01 = c25470Bx8;
        bz3.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bz3;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(262644498145293L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            Runnable runnable = ((C25470Bx8) c89744Gn.A00.A01).A03;
            if (runnable != null) {
                runnable.run();
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence = this.A02;
        boolean z = this.A04;
        Layout.Alignment alignment = this.A01;
        int i = this.A00;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0L();
        c26uA01.A2Q(C28u.FLEX_START);
        c26uA01.A2V();
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A36(false);
        c2imA05.A34(charSequence);
        c2imA05.A2t(C01882._name_removed__res_0x7f19007e);
        c2imA05.A2o(i);
        c2imA05.A2w(alignment);
        c2imA05.A0L();
        c2imA05.A0G();
        c2imA05.A1P(C01882._name_removed__res_0x7f19000e);
        c26uA01.A2O(c2imA05);
        if (z) {
            C2IM c2imA052 = C2IK.A05(c41681s6, 0);
            c2imA052.A36(false);
            c2imA052.A34(c41681s6.A0C.getString(2132023206));
            c2imA052.A2t(C01882._name_removed__res_0x7f1900c6);
            c2imA052.A2p(R.attr._name_removed__res_0x7f040526);
            c2imA052.A0L();
            AbstractC165607oQ.A1N(c2imA052, c41681s6, C25470Bx8.class, "DefaultEmptyComponent");
            c2imA052.A0G();
            c26uA01.A2O(c2imA052);
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, null, Boolean.valueOf(this.A04), this.A01, Integer.valueOf(this.A00)};
    }
}
