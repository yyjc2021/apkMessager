package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.Buj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25321Buj extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public C25321Buj() {
        super("BottomSheetComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -40421984) {
            View.OnClickListener onClickListener = (View.OnClickListener) AbstractC22354AkF.A0v(c89744Gn);
            View view = ((C4b5) obj).A00;
            C24750yX.A0G(onClickListener, 1);
            onClickListener.onClick(view);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2GI c2gi;
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        String str = this.A04;
        String str2 = this.A03;
        ImmutableList immutableList = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, str, str2);
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(immutableList, 5);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        Drawable drawableA08 = c45761zkA0K.A08(EnumC34141dR.A3D, C2JK.SIZE_36, AbstractC53852aZ.A00(migColorScheme, migColorScheme.AeB()));
        C62O c62oA0T = AbstractC22353AkE.A0T();
        c62oA0T.setShape(1);
        c62oA0T.setColor(migColorScheme.BCP());
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A1Q(c62oA0T);
        c49312FhA05.A0s(34.0f);
        c49312FhA05.A0a(57.0f);
        c49312FhA05.A0p(57.0f);
        c49312FhA05.A0Z(0.0f);
        c49312FhA05.A2S(drawableA08);
        c49312FhA05.A0G();
        c26uA012.A2P(c49312FhA05.A2N());
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        AbstractC22358AkJ.A1S(c2heA05, str);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC93744aC.A1E(c2heA05, enumC45451zD);
        AbstractC165607oQ.A1L(c26uA012, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        AbstractC22358AkJ.A1P(c2heA052, str2);
        EnumC45451zD enumC45451zDA0P = AbstractC22356AkH.A0P(migColorScheme, c2heA052);
        AbstractC93744aC.A1E(c2heA052, enumC45451zDA0P);
        AbstractC165607oQ.A1L(c26uA012, c2heA052);
        if (immutableList.isEmpty()) {
            c2gi = null;
        } else {
            C2GK c2gkA05 = C2GI.A05(c41681s6);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                C27294Cs9 c27294Cs9 = (C27294Cs9) it.next();
                int iOrdinal = c27294Cs9.A02.ordinal();
                if (iOrdinal == 0) {
                    CharSequence charSequence = c27294Cs9.A03;
                    C24750yX.A0B(charSequence);
                    View.OnClickListener onClickListener = c27294Cs9.A01;
                    C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
                    c24067BZoA05.A2T(charSequence);
                    c24067BZoA05.A2R(migColorScheme);
                    c24067BZoA05.A0K();
                    c24067BZoA05.A0X(0.0f);
                    c24067BZoA05.A1a(c41681s6.A0G(C25321Buj.class, "BottomSheetComponent", new Object[]{onClickListener}, -40421984));
                    c1gbA2N = c24067BZoA05.A2N();
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    CharSequence charSequence2 = c27294Cs9.A03;
                    C24750yX.A0B(charSequence2);
                    View.OnClickListener onClickListener2 = c27294Cs9.A01;
                    C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
                    c22765ArHA05.A2T(charSequence2);
                    c22765ArHA05.A2R(migColorScheme);
                    c22765ArHA05.A0K();
                    c22765ArHA05.A0X(0.0f);
                    c22765ArHA05.A1a(c41681s6.A0G(C25321Buj.class, "BottomSheetComponent", new Object[]{onClickListener2}, -40421984));
                    c1gbA2N = c22765ArHA05.A2N();
                }
                C24750yX.A0C(c1gbA2N);
                c2gkA05.A2P(c1gbA2N);
            }
            c2gkA05.A2O(AbstractC165607oQ.A02(enumC45451zDA0P));
            AbstractC93744aC.A1E(c2gkA05, enumC45451zD);
            c2gkA05.A0T();
            c2gkA05.A0D();
            c2gi = c2gkA05.A01;
        }
        c26uA012.A2P(c2gi);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        AbstractC93744aC.A1E(c26uA013, EnumC45451zD.A06);
        c26uA012.A2O(c26uA013);
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        AbstractC93744aC.A1D(c26uA01, EnumC45451zD.A04);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, this.A03, this.A00, this.A04};
    }
}
