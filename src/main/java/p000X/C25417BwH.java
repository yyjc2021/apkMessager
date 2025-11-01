package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25417BwH extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C25417BwH() {
        super("MigListRadioButton");
        this.A04 = true;
        this.A06 = true;
    }

    public static C24055BZc A05(C41681s6 c41681s6) {
        C25417BwH c25417BwH = new C25417BwH();
        C24055BZc c24055BZc = new C24055BZc(c25417BwH, c41681s6, 0, 0);
        c24055BZc.A03 = new String[]{"checked", "colorScheme", "fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c24055BZc.A02 = bitSetA1D;
        c24055BZc.A01 = c25417BwH;
        c24055BZc.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24055BZc;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1904285062) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C27090Coh) obj).A00;
            View.OnClickListener onClickListener = ((C25417BwH) c4aq).A00;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A03;
        boolean z = this.A05;
        boolean z2 = this.A06;
        boolean z3 = this.A04;
        U9Q u9q = this.A02;
        View.OnClickListener onClickListener = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(migColorScheme, 2);
        if (u9q == null) {
            u9q = EnumC45781zm.A02;
        }
        BZK bzkA05 = C25467Bx5.A05(c41681s6);
        C25467Bx5 c25467Bx5 = bzkA05.A01;
        c25467Bx5.A03 = fbUserSession;
        BitSet bitSet = bzkA05.A02;
        bitSet.set(3);
        c25467Bx5.A07 = migColorScheme;
        bitSet.set(2);
        c25467Bx5.A08 = Boolean.valueOf(z);
        bzkA05.A01.A04 = onClickListener != null ? c41681s6.A0E(C25417BwH.class, "MigListRadioButton", -1904285062) : null;
        bzkA05.A2O(C01892.mig_radio_btn_on);
        bzkA05.A2P(C01892.mig_radio_btn_off);
        C25467Bx5 c25467Bx52 = bzkA05.A01;
        c25467Bx52.A05 = u9q;
        bzkA05.A02.set(0);
        c25467Bx52.A0C = zA0Q;
        bzkA05.A01.A00 = AbstractC22352AkD.A01(bzkA05, 24.0f);
        bzkA05.A02.set(4);
        bzkA05.A2M(z2);
        bzkA05.A01.A09 = z3;
        AbstractC22355AkG.A1F(bzkA05, EnumC45451zD.A07);
        AbstractC165617oR.A1K(bzkA05, bzkA05.A02, bzkA05.A03);
        C25467Bx5 c25467Bx53 = bzkA05.A01;
        C24750yX.A0C(c25467Bx53);
        return c25467Bx53;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A04), Boolean.valueOf(this.A05), this.A00, this.A02, this.A03, Boolean.valueOf(this.A06), this.A01};
    }
}
