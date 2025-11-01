package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayNonJoinerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Brw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25191Brw extends C1H4 {
    public static final CallerContext A0A = CallerContext.A0C("CoplayNonJoinerView", "CoplayNonJoinerView");
    public FbUserSession A00;
    public BOE A01;
    public C194739Gn A02;
    public C176248Ks A03;
    public CoplayNonJoinerView A04;
    public MigColorScheme A05;
    public Integer A06;
    public List A07;
    public boolean A08;
    public boolean A09;

    public static final void A05(InterfaceC881248q interfaceC881248q, C22539AnJ c22539AnJ, C22709Aq9 c22709Aq9, C25191Brw c25191Brw) {
        BOD bodA0w;
        C23863BOq c23863BOqA0w;
        BOE boe = c25191Brw.A01;
        if (boe == null || (bodA0w = boe.A0w()) == null || (c23863BOqA0w = bodA0w.A0w()) == null || !c23863BOqA0w.getBooleanValue(1103879431)) {
            c25191Brw.A03.A0b();
        } else {
            ((C27614Cyd) AbstractC93744aC.A0c(AbstractC480329m.A00(interfaceC881248q), 1, 82423)).A0A = new C187138rF(c25191Brw, 6);
            D89.A01(CO3.A0J, c25191Brw.A00, interfaceC881248q.AgU(), c22539AnJ, boe, c22709Aq9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0376  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String strA0t;
        C194339Ez c194339EzA0x;
        String strA0m;
        String str;
        String strA0l;
        BOE boe;
        SpannableString spannableString;
        C26T c26tA0Y;
        C26T c26tA0Y2;
        C26T c26tA0H;
        Integer num;
        List<C21311AGr> list;
        C56832gd c56832gdA2N;
        Long l;
        int i;
        Object[] objArr;
        Object objValueOf;
        String str2;
        CallParticipant callParticipantA02;
        UserProfile userProfile;
        EnumC94054aj enumC94054aj;
        BOD bodA0w;
        C194669Gg c194669GgA0w;
        BOE boeA0w;
        String strA0l2;
        C194669Gg c194669GgA0w2;
        BOE boeA0w2;
        BOD bodA0w2;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29463Dt2.A00);
        FbUserSession fbUserSession = this.A00;
        C8IE c8ie = (C8IE) AbstractC29061Hl.A06(fbUserSession, 67894);
        C06I c06iA0q = AbstractC22359AkK.A0q();
        String str3 = ((FbUserSessionImpl) fbUserSession).A00;
        C273418w c273418wA00 = C273518x.A00(67301);
        C22709Aq9 c22709Aq9 = (C22709Aq9) C1C7.A02(null, fbUserSession, 69040);
        BOE boe2 = this.A01;
        if (boe2 != null) {
            if (c8ie.A0L) {
                AbstractC165627oS.A0N().A06(new RunnableC28757DgI(c273418wA00, this));
            } else {
                this.A04.A00((C113595Um) C273418w.A0D(c273418wA00), boe2);
            }
        }
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            return new C24888Bn3(fbUserSession, new C22687Apn(4, c2jgA00, this, c22709Aq9, c479229a));
        }
        C28u c28u = C28u.STRETCH;
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A01;
        C29X c29xA0P = AbstractC165637oT.A0P(null, num2, 0);
        C22819AsD c22819AsD = new C22819AsD(this, 29);
        Integer num3 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA0P, num3, c22819AsD);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0Q = AbstractC22362AkN.A0Q(C61682qx.A00(AbstractC22363AkO.A0P(null, num2, 1.0f), num3, 1, AbstractC22356AkH.A07()), 16.0d, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C194739Gn c194739Gn = this.A02;
        if (c194739Gn == null || (c194669GgA0w2 = c194739Gn.A0w()) == null || (boeA0w2 = c194669GgA0w2.A0w()) == null || (bodA0w2 = boeA0w2.A0w()) == null || (strA0t = bodA0w2.A0t(-737588058)) == null) {
            strA0t = "";
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(strA0t);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C53E c53eA06 = C53C.A06(c41681s63);
        c53eA06.A2T(A0A);
        c53eA06.A2P(uriA04);
        c53eA06.A17(2132021008);
        c53eA06.A0a(80.0f);
        c53eA06.A0p(80.0f);
        c53eA06.A0r(13.0f);
        C53G c53gA0F = AbstractC22364AkP.A0F();
        AbstractC22352AkD.A1F(c53gA0F);
        AbstractC165617oR.A18(c53eA06, c53gA0F);
        c53eA06.A1o(C28u.CENTER);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V2);
        C194739Gn c194739Gn2 = this.A02;
        if (c194739Gn2 != null) {
            c194339EzA0x = c194739Gn2.A0x();
            strA0m = c194339EzA0x != null ? c194339EzA0x.A0m() : null;
            str = "";
            String strA0A = "";
            if (!C24750yX.areEqual(strA0m, str3)) {
                strA0l = AbstractC480029j.A08(c2h4A0V2, 2132021017);
            } else if (c194339EzA0x == null || (strA0l = c194339EzA0x.A0l()) == null) {
                strA0l = "";
            }
            if (c194739Gn2 != null && (c194669GgA0w = c194739Gn2.A0w()) != null && (boeA0w = c194669GgA0w.A0w()) != null && (strA0l2 = boeA0w.A0l()) != null) {
                str = strA0l2;
            }
            boe = this.A01;
            if (boe == null && (bodA0w = boe.A0w()) != null && bodA0w.getBooleanValue(296874887)) {
                C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s63.A0C);
                c0dkA0H.A03(AbstractC22356AkH.A0t(c2h4A0V2, strA0l, str, 2132021014));
                Drawable drawable = AbstractC480329m.A00(c2h4A0V2).getDrawable(C01892.fb_ic_bolt_circle_filled_16);
                if (drawable != null) {
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                    drawable.setColorFilter(EnumC41571rt.A1O.lightModeFallBackColorInt, PorterDuff.Mode.SRC_IN);
                    c0dkA0H.A04(" ", "[icon]", new Object[]{Build.VERSION.SDK_INT >= 29 ? new ImageSpan(drawable, 2) : new ImageSpan(drawable)}, 33);
                    spannableString = c0dkA0H.A00();
                }
            } else {
                spannableString = new SpannableString(AbstractC22356AkH.A0t(c2h4A0V2, strA0l, str, 2132021013));
            }
            MigColorScheme migColorScheme = this.A05;
            C29V c29v = C29V.A0G;
            C29T c29t = C29T.A08;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
            EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
            c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, spannableString, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
            if (boe2 == null && c22709Aq9.A03(boe2)) {
                C29X c29xA0Y2 = AbstractC165627oS.A0Y(null, num3, new C22819AsD(this, 30));
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                BXK bxkA05 = C25436Bwa.A05(c2h4A0V3.A00);
                C25436Bwa c25436Bwa = bxkA05.A01;
                c25436Bwa.A01 = fbUserSession;
                BitSet bitSet = bxkA05.A02;
                bitSet.set(1);
                c25436Bwa.A03 = boe2;
                bitSet.set(0);
                c25436Bwa.A02 = C29V.A09;
                bitSet.set(3);
                c25436Bwa.A00 = EnumC26023CNx.A0A;
                bitSet.set(2);
                AbstractC88894Cm.A02(bitSet, bxkA05.A03);
                bxkA05.A0D();
                c26tA0Y = AbstractC165607oQ.A0Y(bxkA05.A01, c41681s63, c2h4A0V3, c29xA0Y2);
            } else {
                c26tA0Y = null;
            }
            c2h4A0V2.A00(c26tA0Y);
            if (boe2 == null && AbstractC22361AkM.A1S()) {
                C29X c29xA0Y3 = AbstractC165627oS.A0Y(null, num3, new C22819AsD(this, 31));
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
                c26tA0Y2 = AbstractC165607oQ.A0Y(D89.A00(fbUserSession, c2h4A0V4.A00, C29V.A09, c8ie, boe2, this.A05, c06iA0q), c41681s63, c2h4A0V4, c29xA0Y3);
            } else {
                c26tA0Y2 = null;
            }
            c2h4A0V2.A00(c26tA0Y2);
            if (boe2 == null && c8ie.A01() && !c22709Aq9.A03(boe2)) {
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
                C29V c29v2 = C29V.A09;
                EnumC26023CNx enumC26023CNx = EnumC26023CNx.A0A;
                C18P.A1J(fbUserSession, c06iA0q);
                C24595BiK c24595BiK = new C24595BiK();
                c24595BiK.A01 = fbUserSession;
                c24595BiK.A03 = c29v2;
                c24595BiK.A04 = c06iA0q;
                c24595BiK.A05 = true;
                c24595BiK.A00 = enumC26023CNx;
                c24595BiK.A02 = c29y;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c26tA0H = AbstractC165617oR.A0H(c24595BiK, c41681s63, c2h4A0V5);
            } else {
                c26tA0H = null;
            }
            c2h4A0V2.A00(c26tA0H);
            C29X c29xA0K = AbstractC22362AkN.A0K(null, 20.0d, 0);
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s63);
            C22824AsI c22824AsIA05 = C22825AsJ.A05(c2h4A0V6.A00);
            c22824AsIA05.A2R(this.A05);
            c22824AsIA05.A2L(strA0A);
            c22824AsIA05.A2T(AbstractC480029j.A08(c2h4A0V6, 2132021016));
            AbstractC165617oR.A1L(c22824AsIA05, new C22419AlJ(29, this, c8ie, c22709Aq9, c2jgA00, c2h4A0V6));
            if (AbstractC22361AkM.A1S()) {
                c22824AsIA05.A2P(C01892.fb_ic_app_facebook_circle_filled_20);
                C22825AsJ c22825AsJ = c22824AsIA05.A01;
                c22825AsJ.A01 = 18;
                c22825AsJ.A00 = 2132344837;
            }
            num = this.A06;
            if (num == null) {
                c22824AsIA05.A01.A05 = EnumC94054aj.A02;
                c22824AsIA05.A2M(true);
            } else {
                int iIntValue = num.intValue();
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        enumC94054aj = EnumC94054aj.A02;
                    }
                    c22824AsIA05.A01.A05 = EnumC94054aj.A02;
                    c22824AsIA05.A2M(true);
                } else {
                    enumC94054aj = EnumC94054aj.A03;
                }
                c22824AsIA05.A01.A05 = enumC94054aj;
                c22824AsIA05.A2M(false);
            }
            AbstractC165627oS.A1H(c22824AsIA05.A2N(), c41681s63, c2h4A0V6, c2h4A0V2, c29xA0K);
            c2h4A0V.A00(C2H5.A0C(c41681s62, c2h4A0V2, c29xA0Q));
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
            C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s64 = c2h4A0V7.A00;
            list = this.A07;
            if (list != null) {
                c56832gdA2N = null;
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (C21311AGr c21311AGr : list) {
                    if (c21311AGr != null && (l = c21311AGr.userId) != null && l.longValue() != 0) {
                        arrayListA0t.add(UserKey.A00(l));
                    }
                }
                C56842ge c56842geA05 = C56832gd.A05(c41681s64);
                c56842geA05.A2T(this.A00);
                c56842geA05.A2U(this.A05);
                c56842geA05.A2R(32.0f);
                c56842geA05.A2S(3);
                c56842geA05.A2W(true);
                AbstractC22356AkH.A1M(c56842geA05, null, ImmutableList.copyOf((Collection) arrayListA0t));
                c56842geA05.A0r(8.0f);
                c56832gdA2N = c56842geA05.A2N();
            }
            c2h4A0V7.A00(c56832gdA2N);
            C2H1 c2h1 = null;
            if (list != null) {
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                AbstractC186988qx abstractC186988qxA01 = ((C40561pr) AbstractC29061Hl.A06(this.A00, 68177)).A01();
                InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String string = ((C21311AGr) it.next()).userId.toString();
                    C24750yX.A0G(string, 1);
                    if (callModel == null || (callParticipantA02 = C8R2.A02(callModel, string)) == null || (userProfile = callParticipantA02.userProfile) == null || (str2 = userProfile.name) == null) {
                        str2 = strA0A;
                    }
                    arrayListA0t2.add(str2);
                }
                MigColorScheme migColorScheme2 = this.A05;
                if (arrayListA0t2.size() == 1) {
                    strA0A = AbstractC480029j.A09(c2h4A0V7, arrayListA0t2.get(0), 2132021010);
                } else {
                    if (arrayListA0t2.size() == 2) {
                        i = 2132021015;
                        objArr = new Object[]{arrayListA0t2.get(0), arrayListA0t2.get(1)};
                    } else {
                        if (arrayListA0t2.size() == 3) {
                            i = 2132021011;
                            objArr = new Object[3];
                            objArr[0] = arrayListA0t2.get(0);
                            objArr[1] = arrayListA0t2.get(1);
                            objValueOf = arrayListA0t2.get(2);
                        } else if (arrayListA0t2.size() > 3) {
                            i = 2132021012;
                            objArr = new Object[3];
                            objArr[0] = arrayListA0t2.get(0);
                            objArr[1] = arrayListA0t2.get(1);
                            objValueOf = Integer.valueOf(arrayListA0t2.size() - 2);
                        }
                        objArr[2] = objValueOf;
                    }
                    strA0A = AbstractC480029j.A0A(c2h4A0V7, objArr, i);
                }
                c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0G(null, 14.0d, 0), null, enumC49722Gy, c29v, null, C29T.A02, migColorScheme2, null, strA0A, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
            }
            c2h4A0V.A00(AbstractC22354AkF.A0Z(c2h1, c41681s62, c2h4A0V7, null, enumC49622Gn));
            return C2H5.A0I(c41681s6, c2h4A0V, c29xA0Y, c28u);
        }
        c194339EzA0x = null;
        str = "";
        String strA0A2 = "";
        if (!C24750yX.areEqual(strA0m, str3)) {
        }
        if (c194739Gn2 != null) {
            str = strA0l2;
        }
        boe = this.A01;
        if (boe == null) {
            spannableString = new SpannableString(AbstractC22356AkH.A0t(c2h4A0V2, strA0l, str, 2132021013));
        }
        MigColorScheme migColorScheme3 = this.A05;
        C29V c29v3 = C29V.A0G;
        C29T c29t2 = C29T.A08;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku2 = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy2 = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment2, truncateAt2, interfaceC90634Ku2, null, null, null, enumC49722Gy2, c29v3, null, c29t2, migColorScheme3, null, spannableString, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        if (boe2 == null) {
            c26tA0Y = null;
        }
        c2h4A0V2.A00(c26tA0Y);
        if (boe2 == null) {
            c26tA0Y2 = null;
        }
        c2h4A0V2.A00(c26tA0Y2);
        if (boe2 == null) {
            c26tA0H = null;
        }
        c2h4A0V2.A00(c26tA0H);
        C29X c29xA0K2 = AbstractC22362AkN.A0K(null, 20.0d, 0);
        C2H4 c2h4A0V62 = AbstractC165627oS.A0V(c41681s63);
        C22824AsI c22824AsIA052 = C22825AsJ.A05(c2h4A0V62.A00);
        c22824AsIA052.A2R(this.A05);
        c22824AsIA052.A2L(strA0A2);
        c22824AsIA052.A2T(AbstractC480029j.A08(c2h4A0V62, 2132021016));
        AbstractC165617oR.A1L(c22824AsIA052, new C22419AlJ(29, this, c8ie, c22709Aq9, c2jgA00, c2h4A0V62));
        if (AbstractC22361AkM.A1S()) {
        }
        num = this.A06;
        if (num == null) {
        }
        AbstractC165627oS.A1H(c22824AsIA052.A2N(), c41681s63, c2h4A0V62, c2h4A0V2, c29xA0K2);
        c2h4A0V.A00(C2H5.A0C(c41681s62, c2h4A0V2, c29xA0Q));
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_END;
        C2H4 c2h4A0V72 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s642 = c2h4A0V72.A00;
        list = this.A07;
        if (list != null) {
        }
        c2h4A0V72.A00(c56832gdA2N);
        C2H1 c2h12 = null;
        if (list != null) {
        }
        c2h4A0V.A00(AbstractC22354AkF.A0Z(c2h12, c41681s62, c2h4A0V72, null, enumC49622Gn2));
        return C2H5.A0I(c41681s6, c2h4A0V, c29xA0Y, c28u);
    }
}
