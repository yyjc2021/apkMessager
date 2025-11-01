package p000X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IS8 extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnFocusChangeListener A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextView.OnEditorActionListener A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44411KwF A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A0B;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0C;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0D;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0E;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0F;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0G;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A0J;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A0K;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0L;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0M;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0N;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0O;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Q;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0R;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0S;

    public IS8() {
        super("MessengerGenericSearchBar");
        this.A03 = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x009c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        C2GF c2gfA0E;
        AnonymousClass271 anonymousClass271A0S;
        C1GB c1gbA0E;
        C1GB c1gbA0P;
        FbUserSession fbUserSession = this.A0B;
        MigColorScheme migColorScheme = this.A0H;
        String str = this.A0L;
        boolean z2 = this.A0P;
        InterfaceC44411KwF interfaceC44411KwF = this.A0A;
        int iIntValue = this.A02;
        Drawable drawable = this.A05;
        Drawable drawable2 = this.A06;
        String str2 = this.A0K;
        int i = this.A01;
        View.OnFocusChangeListener onFocusChangeListener = this.A08;
        Integer num = this.A0I;
        TextView.OnEditorActionListener onEditorActionListener = this.A09;
        int i2 = this.A03;
        boolean z3 = this.A0O;
        boolean z4 = this.A0Q;
        boolean z5 = this.A0R;
        boolean z6 = this.A0S;
        Drawable drawable3 = this.A07;
        Integer num2 = this.A0J;
        C89744Gn c89744Gn = this.A0C;
        C89744Gn c89744Gn2 = this.A0D;
        C89744Gn c89744Gn3 = this.A0F;
        C89744Gn c89744Gn4 = this.A0G;
        C89744Gn c89744Gn5 = this.A0E;
        boolean z7 = this.A0M;
        boolean z8 = this.A0N;
        int i3 = this.A04;
        float f = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, migColorScheme, str);
        C24750yX.A0G(interfaceC44411KwF, 5);
        AbstractC22362AkN.A1U(drawable, drawable2, str2);
        C24750yX.A0G(onFocusChangeListener, 11);
        C24750yX.A0G(drawable3, 19);
        if (!AbstractC18130li.A0Q(str)) {
            z = z4 ? false : true;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        Context context = c41681s6.A0C;
        anonymousClass273A01.A1s(anonymousClass277, AbstractC36437HSs.A09(context, 2132344832));
        C24100BaL c24100BaL = new C24100BaL();
        c24100BaL.A00 = fbUserSession;
        c24100BaL.A01 = c89744Gn3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass271 anonymousClass271A0S2 = AbstractC22352AkD.A0S(c24100BaL, anonymousClass273A01);
        AbstractC272018e.A05(68221);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
        anonymousClass273A012.A1s(anonymousClass2772, AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f190008));
        AnonymousClass271 anonymousClass271A0S3 = AbstractC22352AkD.A0S(new C76883hb(fbUserSession, null, new C4MB(new C42602KDw(c89744Gn4), 19)), anonymousClass273A012);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A013.A0K();
        if (!z3) {
            anonymousClass271A0S2 = null;
        }
        anonymousClass273A013.A2P(anonymousClass271A0S2);
        C38679IUu c38679IUu = new C38679IUu();
        C38326IHb c38326IHb = new C38326IHb(c38679IUu, c41681s6, 0, 0);
        c38326IHb.A03 = new String[]{"colorScheme", "hintText", "hintTextColor", "imeOptions", "onFocusChangeListener", "onQueryTextListener", "query"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        c38326IHb.A02 = bitSetA1D;
        c38326IHb.A01 = c38679IUu;
        c38326IHb.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38679IUu.A07 = str;
        bitSetA1D.set(6);
        c38679IUu.A06 = str2;
        bitSetA1D.set(1);
        c38679IUu.A04 = interfaceC44411KwF;
        bitSetA1D.set(5);
        c38679IUu.A02 = onFocusChangeListener;
        bitSetA1D.set(4);
        c38679IUu.A03 = onEditorActionListener;
        c38679IUu.A00 = i;
        bitSetA1D.set(2);
        c38679IUu.A01 = i2;
        bitSetA1D.set(3);
        c38679IUu.A05 = migColorScheme;
        bitSetA1D.set(0);
        c38326IHb.A0K();
        c38326IHb.A27("messenger_search_bar_tag");
        AbstractC88894Cm.A05(c38326IHb.A02, c38326IHb.A03, 7);
        c38326IHb.A0D();
        C38679IUu c38679IUu2 = c38326IHb.A01;
        C24750yX.A0C(c38679IUu2);
        anonymousClass273A013.A2P(c38679IUu2);
        if (z) {
            int iIntValue2 = num != null ? num.intValue() : iIntValue;
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2T(drawable2);
            c2ggA05.A2P(iIntValue2);
            c2ggA05.A2H(true);
            c2ggA05.A14(R.attr._name_removed__res_0x7f040bcc);
            c2ggA05.A1a(c89744Gn2);
            c2ggA05.A1s(anonymousClass2772, z8 ? 0.0f : AbstractC165607oQ.A02(EnumC45451zD.A05));
            AbstractC93744aC.A1D(c2ggA05, EnumC45451zD.A05);
            c2ggA05.A17(R.string._name_removed__res_0x7f140217);
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
            C24750yX.A0C(c2gfA0E);
        } else {
            c2gfA0E = null;
        }
        anonymousClass273A013.A2P(c2gfA0E);
        AnonymousClass271 anonymousClass271 = null;
        if (z5) {
            anonymousClass271 = anonymousClass271A0S3;
        }
        anonymousClass273A013.A2P(anonymousClass271);
        if (z6) {
            AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A014.A1s(anonymousClass2772, AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f190008));
            anonymousClass271A0S = AbstractC22352AkD.A0S(new C77133i5(fbUserSession, migColorScheme), anonymousClass273A014);
        } else {
            anonymousClass271A0S = null;
        }
        AnonymousClass271 anonymousClass271A0S4 = AbstractC22352AkD.A0S(anonymousClass271A0S, anonymousClass273A013);
        if (z8) {
            Matrix matrix = C111655Li.A03;
            HVG hvg = new HVG(AbstractC22352AkD.A06(i3));
            hvg.D3p(AbstractC81593qX.A02(f));
            hvg.A04(C0RG.A01);
            AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A015.A0K();
            anonymousClass273A015.A1Q(hvg);
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            anonymousClass273A015.A0v(AbstractC165607oQ.A02(enumC45451zD));
            if (!z2) {
                enumC45451zD = EnumC45451zD.A04;
            }
            AbstractC165617oR.A1J(anonymousClass273A015, enumC45451zD, anonymousClass277);
            anonymousClass273A015.A1s(anonymousClass2772, z4 ? 0 : EnumC45451zD.A04.A00());
            anonymousClass271A0S4 = AbstractC22352AkD.A0S(anonymousClass271A0S4, anonymousClass273A015);
        }
        AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A016.A2F(false);
        anonymousClass273A016.A2S(EnumC49622Gn.FLEX_START);
        if (z2) {
            C2GG c2ggA052 = C2GF.A05(c41681s6);
            c2ggA052.A2O();
            c2ggA052.A1J(drawable.getIntrinsicWidth());
            c2ggA052.A19(drawable.getIntrinsicHeight());
            c2ggA052.A0G();
            c2ggA052.A2T(drawable);
            c2ggA052.A2H(true);
            c2ggA052.A2P(iIntValue);
            c2ggA052.A14(R.attr._name_removed__res_0x7f040bca);
            c2ggA052.A17(2132029012);
            AbstractC165607oQ.A1M(c2ggA052);
            c2ggA052.A1a(c89744Gn);
            c1gbA0E = AbstractC22352AkD.A0E(c2ggA052);
            C24750yX.A0C(c1gbA0E);
        } else {
            AnonymousClass273 anonymousClass273A017 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A017.A10(EnumC45451zD.A04.A00() + EnumC45451zD.A03.A00());
            c1gbA0E = anonymousClass273A017.A00;
        }
        anonymousClass273A016.A2P(c1gbA0E);
        anonymousClass273A016.A2P(anonymousClass271A0S4);
        if (z4) {
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            int i4 = C01882._name_removed__res_0x7f19000b;
            if (z8) {
                i4 = C01882._name_removed__res_0x7f190015;
            }
            int iA09 = AbstractC36437HSs.A09(context, i4);
            C2GG c2ggA053 = C2GF.A05(c41681s6);
            c2ggA053.A2T(drawable3);
            c2ggA053.A2P(iIntValue);
            c2ggA053.A1a(c89744Gn5);
            c2ggA053.A2U(ImageView.ScaleType.FIT_CENTER);
            c2ggA053.A1J((z8 ? 0 : EnumC45451zD.A08.A00()) + iA09);
            c2ggA053.A19(iA09);
            c2ggA053.A0G();
            AbstractC165617oR.A1J(c2ggA053, EnumC45451zD.A07, anonymousClass2772);
            c2ggA053.A1s(anonymousClass277, z8 ? AbstractC165607oQ.A02(EnumC45451zD.A05) : 0.0f);
            c2ggA053.A10(z8 ? 0.0f : AbstractC165607oQ.A02(EnumC45451zD.A05));
            c2ggA053.A17(2132026713);
            AbstractC165607oQ.A1M(c2ggA053);
            c1gbA0P = AbstractC22352AkD.A0E(c2ggA053);
            C24750yX.A0C(c1gbA0P);
        } else {
            c1gbA0P = AbstractC22352AkD.A0P();
        }
        anonymousClass273A016.A2P(c1gbA0P);
        C18O.A13(anonymousClass273A016, EnumC45451zD.A04, anonymousClass277);
        C18O.A13(anonymousClass273A016, EnumC45451zD.A05, anonymousClass2772);
        anonymousClass273A016.A15(z7 ? 0 : migColorScheme.BHB());
        return anonymousClass273A016.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[29];
        System.arraycopy(AbstractC36436HSr.A1b(Boolean.valueOf(this.A0R), this.A0S), C18O.A1X(new Object[]{this.A0C, this.A05, this.A06, this.A0I, this.A0D, this.A0H, Boolean.valueOf(this.A0M), Boolean.valueOf(this.A0N), this.A0B, this.A0E, this.A0F, this.A0G, this.A0K, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A07, this.A0J, this.A09, this.A08, this.A0A, this.A0L, Integer.valueOf(this.A04), Float.valueOf(this.A00), Boolean.valueOf(this.A0O), Boolean.valueOf(this.A0P), Boolean.valueOf(this.A0Q)}, objArr) ? 1 : 0, objArr, 27, 2);
        return objArr;
    }
}
