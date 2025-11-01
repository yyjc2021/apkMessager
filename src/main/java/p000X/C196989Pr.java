package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.9Pr */
/* loaded from: classes5.dex */
public final class C196989Pr extends AbstractC63432tz {
    public static final C9YR A05 = C9YR.A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C9YR A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C196989Pr() {
        super("MigCloseIconButton");
        this.A03 = true;
        this.A00 = A05;
    }

    public static C195349Jh A05(C41681s6 c41681s6) {
        C196989Pr c196989Pr = new C196989Pr();
        C195349Jh c195349Jh = new C195349Jh(c196989Pr, c41681s6, 0, 0);
        c195349Jh.A03 = new String[]{"colorScheme", "contentDescription"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c195349Jh.A02 = bitSetA1D;
        c195349Jh.A01 = c196989Pr;
        c195349Jh.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195349Jh;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A01;
        C9YR c9yr = this.A00;
        boolean z = this.A03;
        boolean z2 = this.A04;
        CharSequence charSequence = this.A02;
        AbstractC93764aE.A13(c41681s6, migColorScheme, c9yr);
        U9Q u9qA00 = EnumC44601xd.A09;
        C79083lw c79083lwA05 = C79073lv.A05(c41681s6);
        c79083lwA05.A2T(migColorScheme);
        C9YR c9yr2 = C9YR.A03;
        int i = C01892.messenger_button_icons_cross_24;
        if (c9yr == c9yr2) {
            i = C01892.messenger_button_icons_cross_28;
        }
        c79083lwA05.A2R(i);
        c79083lwA05.A2P(c9yr.sizeDp);
        c79083lwA05.A2M(z);
        if (z2) {
            u9qA00 = AbstractC202129iR.A00(u9qA00);
        }
        c79083lwA05.A01.A05 = u9qA00;
        c79083lwA05.A2U((charSequence == null || AbstractC18130li.A0Q(charSequence)) ? AbstractC165607oQ.A09(c41681s6).getString(2132020102) : charSequence.toString());
        return c79083lwA05.A2O();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, Boolean.valueOf(this.A03), C18N.A0g(), Boolean.valueOf(this.A04), this.A00};
    }
}
