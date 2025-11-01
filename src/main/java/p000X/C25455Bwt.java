package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bwt */
/* loaded from: classes6.dex */
public final class C25455Bwt extends AbstractC63432tz {
    public static final Layout.Alignment A07 = Layout.Alignment.ALIGN_NORMAL;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C25455Bwt() {
        super("MigInputHelperText");
        this.A00 = A07;
    }

    public static BZX A05(C41681s6 c41681s6) {
        C25455Bwt c25455Bwt = new C25455Bwt();
        BZX bzx = new BZX(c25455Bwt, c41681s6, 0, 0);
        bzx.A03 = new String[]{"colorScheme", "errorMessage", "fbUserSession", "hasError", "helperText"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        bzx.A02 = bitSetA1D;
        bzx.A01 = c25455Bwt;
        bzx.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzx;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence;
        MigColorScheme migColorScheme = this.A02;
        CharSequence charSequence2 = this.A04;
        boolean z = this.A05;
        CharSequence charSequence3 = this.A03;
        Layout.Alignment alignment = this.A00;
        boolean z2 = this.A06;
        C24750yX.A0H(c41681s6, 0, migColorScheme);
        C24750yX.A0G(alignment, 6);
        if ((charSequence2 == null || charSequence2.length() == 0) && !z) {
            return null;
        }
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A1t(AnonymousClass277.START, 16.0f);
        c2heA05.A1t(AnonymousClass277.END, z2 ? 12.0f : 16.0f);
        c2heA05.A2O(alignment);
        c2heA05.A0s(4.0f);
        c2heA05.A2p(migColorScheme);
        if (z) {
            if (charSequence3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            charSequence = charSequence3;
        } else {
            if (charSequence2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            charSequence = charSequence2;
        }
        c2heA05.A2q(charSequence);
        if (z) {
            if (charSequence3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            charSequence2 = charSequence3;
        } else if (charSequence2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c2heA05.A2L(charSequence2);
        c2heA05.A2W();
        c2heA05.A2n(z ? C29V.A06 : C29V.A0B);
        return c2heA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A03, this.A01, Boolean.valueOf(this.A05), this.A04, Boolean.valueOf(this.A06)};
    }
}
