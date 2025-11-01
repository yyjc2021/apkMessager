package p000X;

import android.content.res.Resources;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bvr */
/* loaded from: classes6.dex */
public final class C25391Bvr extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C25391Bvr() {
        super("MigCharacterCountText");
    }

    public static BYG A05(C41681s6 c41681s6) {
        C25391Bvr c25391Bvr = new C25391Bvr();
        BYG byg = new BYG(c25391Bvr, c41681s6, 0, 0);
        byg.A03 = new String[]{"colorScheme", "currentCharacterCount", "fbUserSession", "maxCharacterCount"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        byg.A02 = bitSetA1D;
        byg.A01 = c25391Bvr;
        byg.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return byg;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0095 A[PHI: r9
      0x0095: PHI (r9v1 boolean) = (r9v0 boolean), (r9v4 boolean) binds: [B:21:0x0014, B:23:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String strLocaleSafe;
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A03;
        int i = this.A01;
        int i2 = this.A00;
        boolean z = this.A04;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, fbUserSession, migColorScheme);
        boolean z2 = true;
        if (i2 <= i) {
            z2 = false;
            if (i == Integer.MAX_VALUE) {
                strLocaleSafe = String.valueOf(i2);
            } else {
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s/%s", Integer.valueOf(i2), Integer.valueOf(i));
                C24750yX.A0C(strLocaleSafe);
            }
        }
        C29T c29t = C29T.A04;
        C29V c29v = z2 ? C29V.A06 : C29V.A0B;
        C29Y c29y = C29X.A02;
        String string = AbstractC165607oQ.A09(c41681s6).getString(2132026882, AnonymousClass001.A1a(Integer.valueOf(i2), i));
        C24750yX.A0C(string);
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0T(AbstractC22362AkN.A0U(AbstractC165637oT.A0U(null, string, 0), AbstractC22353AkE.A0l(0, AbstractC165627oS.A0F()), 0, AbstractC165617oR.A06()), AbstractC165607oQ.A0t(C0RG.A00, z ? C28u.FLEX_START : C28u.FLEX_END, zA1a ? 1 : 0), zA1a ? 1 : 0), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strLocaleSafe, null, null, 1.0f, Float.MAX_VALUE, zA1a ? 1 : 0, zA1a, false, zA1a, false, false, false, false);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, Integer.valueOf(this.A00), this.A02, Integer.valueOf(this.A01), Boolean.valueOf(this.A04)};
    }
}
