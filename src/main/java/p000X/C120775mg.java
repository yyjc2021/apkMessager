package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* renamed from: X.5mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120775mg extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34131dQ A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public C120775mg() {
        super("MigSegmentedControlTextTabComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C49302Fg c49302FgA2N;
        FbUserSession fbUserSession = this.A00;
        CharSequence charSequence = this.A03;
        boolean z = this.A04;
        MigColorScheme migColorScheme = this.A02;
        EnumC34131dQ enumC34131dQ = this.A01;
        boolean z2 = this.A05;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(charSequence, 2);
        C24750yX.A0G(migColorScheme, 4);
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        C2GK c2gkA05 = C2GI.A05(c41681s6);
        if (enumC34131dQ == null) {
            c49302FgA2N = null;
        } else {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(c45761zk.A0A(enumC34131dQ, z ? migColorScheme.B7P() : migColorScheme.BCP()));
            c49312FhA05.A0a(28.0f);
            c49302FgA2N = c49312FhA05.A2N();
        }
        c2gkA05.A2P(c49302FgA2N);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2q(charSequence);
        c2heA05.A2o(C29T.A0E);
        c2heA05.A2n(z ? z2 ? C29V.A07 : C29V.A0E : C29V.A0F);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2O(Layout.Alignment.ALIGN_CENTER);
        c2heA05.A1x(AnonymousClass277.ALL, EnumC45451zD.A03.A00());
        c2heA05.A2J(z);
        c2heA05.A2g(1);
        c2gkA05.A2P(c2heA05.A2N());
        c2gkA05.A2O(EnumC45451zD.A07.A00());
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c2gkA05.A0D();
        }
        C2GI c2gi = c2gkA05.A01;
        C24750yX.A0C(c2gi);
        return c2gi;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, Boolean.valueOf(this.A04), Boolean.valueOf(this.A05), this.A01, this.A03};
    }
}
