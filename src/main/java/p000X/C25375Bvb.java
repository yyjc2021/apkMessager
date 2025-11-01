package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bvb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25375Bvb extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    public C25375Bvb() {
        super("MigInputErrorIcon");
    }

    public static BYH A05(C41681s6 c41681s6) {
        C25375Bvb c25375Bvb = new C25375Bvb();
        BYH byh = new BYH(c25375Bvb, c41681s6, 0, 0);
        byh.A03 = AbstractC22356AkH.A1a();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        byh.A02 = bitSetA1D;
        byh.A01 = c25375Bvb;
        byh.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return byh;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(migColorScheme, 2);
        return new C4A4(ImageView.ScaleType.FIT_END, EnumC34131dQ.A2x, EnumC45771zl.SIZE_32, null, EnumC45781zm.A0F, migColorScheme, C0RG.A01);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
