package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bwq */
/* loaded from: classes6.dex */
public final class C25452Bwq extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC49622Gn A04;
    public static final EnumC49622Gn A06 = EnumC49622Gn.CENTER;
    public static final U9Q A05 = EnumC45781zm.A02;

    public C25452Bwq() {
        super("MigSectionLoadingProgress");
        this.A04 = A06;
        this.A02 = A05;
        this.A00 = -1;
    }

    public static BZP A05(C41681s6 c41681s6) {
        C25452Bwq c25452Bwq = new C25452Bwq();
        BZP bzp = new BZP(c25452Bwq, c41681s6, 0, 0);
        bzp.A03 = AbstractC22356AkH.A1a();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bzp.A02 = bitSetA1D;
        bzp.A01 = c25452Bwq;
        bzp.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzp;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        MigColorScheme migColorScheme = this.A03;
        int iA00 = this.A00;
        EnumC49622Gn enumC49622Gn = this.A04;
        U9Q u9q = this.A02;
        AbstractC93754aD.A1K(c41681s6, migColorScheme);
        AbstractC93754aD.A1M(enumC49622Gn, u9q);
        Context context = c41681s6.A0C;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(EnumC45451zD.A04.sizeRes);
        if (iA00 == -1) {
            iA00 = C0CS.A00(context, 24.0f);
        }
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0L();
        c26uA00.A2Q(C28u.FLEX_START);
        c26uA00.A2S(enumC49622Gn);
        c26uA00.A2U();
        c26uA00.A20(AnonymousClass277.VERTICAL, dimensionPixelSize);
        C22876At8 c22876At8A05 = C22877At9.A05(c41681s6);
        c22876At8A05.A2Q(migColorScheme);
        C22877At9 c22877At9 = c22876At8A05.A01;
        c22877At9.A00 = iA00;
        c22877At9.A01 = u9q;
        c26uA00.A2O(c22876At8A05);
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A04, this.A02, Integer.valueOf(this.A00), AbstractC22354AkF.A0r()};
    }
}
