package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.9Pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197009Pt extends AbstractC63432tz {
    public static final Layout.Alignment A09 = Layout.Alignment.ALIGN_NORMAL;
    public static final TextUtils.TruncateAt A0A = TextUtils.TruncateAt.END;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextUtils.TruncateAt A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29V A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29T A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A08;

    public C197009Pt() {
        super("MigXmaText");
        this.A02 = A09;
        this.A03 = A0A;
        this.A01 = Integer.MAX_VALUE;
    }

    public static C195359Ji A05(C41681s6 c41681s6) {
        C197009Pt c197009Pt = new C197009Pt();
        C195359Ji c195359Ji = new C195359Ji(c197009Pt, c41681s6, 0, 0);
        c195359Ji.A03 = new String[]{"colorScheme", "fbUserSession", "text", "textColor", "textStyle"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c195359Ji.A02 = bitSetA1D;
        c195359Ji.A01 = c197009Pt;
        c195359Ji.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195359Ji;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence = this.A08;
        C29T c29t = this.A06;
        C29V c29v = this.A05;
        MigColorScheme migColorScheme = this.A07;
        Layout.Alignment alignment = this.A02;
        int i = this.A01;
        float f = this.A00;
        TextUtils.TruncateAt truncateAt = this.A03;
        C18O.A1O(c41681s6, 0, alignment);
        C24750yX.A0G(truncateAt, 10);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2O(alignment);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2v(false);
        c2heA05.A2q(charSequence);
        c2heA05.A2o(c29t);
        c2heA05.A2n(c29v);
        c2heA05.A2g(i);
        c2heA05.A2i(truncateAt);
        c2heA05.A01.A00 = f;
        return c2heA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A07, this.A03, Float.valueOf(this.A00), this.A04, Integer.valueOf(this.A01), C18N.A0g(), this.A08, this.A05, this.A06};
    }
}
