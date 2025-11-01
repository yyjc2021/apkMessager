package p000X;

import android.text.Layout;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVD extends AbstractC63432tz {
    public static final Layout.Alignment A03 = Layout.Alignment.ALIGN_CENTER;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Runnable A02;

    public IVD() {
        super(AbstractC22351AkC.A00(295));
        this.A00 = A03;
    }

    public static C38354IId A05(C41681s6 c41681s6) {
        IVD ivd = new IVD();
        C38354IId c38354IId = new C38354IId(ivd, c41681s6, 0, 0);
        c38354IId.A03 = new String[]{"message"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c38354IId.A02 = bitSetA1D;
        c38354IId.A01 = ivd;
        c38354IId.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38354IId;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            Runnable runnable = ((IVD) c89744Gn.A00.A01).A02;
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
        CharSequence charSequence = this.A01;
        Layout.Alignment alignment = this.A00;
        C26u c26uA0g = AbstractC36436HSr.A0g(c41681s6, 0);
        c26uA0g.A0L();
        c26uA0g.A2Q(C28u.FLEX_START);
        c26uA0g.A2V();
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A36(false);
        c2imA05.A34(charSequence);
        c2imA05.A2t(C01882._name_removed__res_0x7f19007e);
        c2imA05.A2o(0);
        c2imA05.A2w(alignment);
        c2imA05.A0L();
        c2imA05.A0G();
        c2imA05.A1P(C01882._name_removed__res_0x7f19000e);
        c26uA0g.A2O(c2imA05);
        return c26uA0g.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, null, false, this.A00, 0};
    }
}
