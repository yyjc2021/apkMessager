package p000X;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bso, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25237Bso extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final View A03;
    public final Fragment A04;
    public final FbUserSession A05;
    public final EnumC25882CIc A06;
    public final InterfaceC118555i8 A07;
    public final StickerSuggestionsController A08;
    public final ThreadKey A09;
    public final C146606sq A0A;
    public final C146426sY A0B;
    public final EmojiSet A0C;
    public final InterfaceC22548AnS A0D;
    public final Capabilities A0E;
    public final C4H5 A0F;
    public final InterfaceC30135E9v A0G;
    public final EAP A0H;
    public final InterfaceC163967lM A0I;
    public final InterfaceC30112E8y A0J;
    public final InterfaceC30112E8y A0K;
    public final InterfaceC30112E8y A0L;
    public final InterfaceC30112E8y A0M;
    public final InterfaceC30112E8y A0N;
    public final InterfaceC30112E8y A0O;
    public final C71W A0P;
    public final C6XG A0Q;
    public final Boolean A0R;
    public final Integer A0S;
    public final String A0T;
    public final String A0U;
    public final String A0V;
    public final List A0W;
    public final Function1 A0X;
    public final Function1 A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final boolean A0e;
    public final boolean A0f;
    public final boolean A0g;
    public final boolean A0h;
    public final boolean A0i;
    public final boolean A0j;
    public final boolean A0k;
    public final boolean A0l;
    public final boolean A0m;
    public final boolean A0n;
    public final boolean A0o;
    public final boolean A0p;
    public final boolean A0q;
    public final boolean A0r;
    public final boolean A0s;
    public final boolean A0t;
    public final boolean A0u;
    public final int A0v;
    public final int A0w;
    public final ColorStateList A0x;
    public final ColorStateList A0y;
    public final AbstractC89334Eq A0z;
    public final C29X A10;
    public final String A11;
    public final boolean A12;

    public C25237Bso(ColorStateList colorStateList, ColorStateList colorStateList2, View view, Fragment fragment, AbstractC89334Eq abstractC89334Eq, FbUserSession fbUserSession, EnumC25882CIc enumC25882CIc, C29X c29x, InterfaceC118555i8 interfaceC118555i8, StickerSuggestionsController stickerSuggestionsController, ThreadKey threadKey, C146606sq c146606sq, C146426sY c146426sY, EmojiSet emojiSet, InterfaceC22548AnS interfaceC22548AnS, Capabilities capabilities, C4H5 c4h5, InterfaceC30135E9v interfaceC30135E9v, EAP eap, InterfaceC163967lM interfaceC163967lM, InterfaceC30112E8y interfaceC30112E8y, InterfaceC30112E8y interfaceC30112E8y2, InterfaceC30112E8y interfaceC30112E8y3, InterfaceC30112E8y interfaceC30112E8y4, InterfaceC30112E8y interfaceC30112E8y5, InterfaceC30112E8y interfaceC30112E8y6, C71W c71w, C6XG c6xg, Boolean bool, Integer num, String str, String str2, String str3, List list, Function1 function1, Function1 function12, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22) {
        C24750yX.A0G(c146606sq, 18);
        AbstractC22357AkI.A1S(interfaceC30112E8y, 20, interfaceC30112E8y3);
        C24750yX.A0G(str, 25);
        C24750yX.A0G(c71w, 26);
        this.A0D = interfaceC22548AnS;
        this.A0b = z;
        this.A0E = capabilities;
        this.A0G = interfaceC30135E9v;
        this.A0v = i;
        this.A0x = colorStateList;
        this.A11 = "";
        this.A0y = colorStateList2;
        this.A02 = i2;
        this.A0w = -16776961;
        this.A00 = i3;
        this.A0I = interfaceC163967lM;
        this.A10 = c29x;
        this.A0i = z2;
        this.A0a = z3;
        this.A0s = z4;
        this.A0t = z5;
        this.A0A = c146606sq;
        this.A0q = z6;
        this.A0O = interfaceC30112E8y;
        this.A0M = interfaceC30112E8y2;
        this.A0N = interfaceC30112E8y3;
        this.A0K = interfaceC30112E8y4;
        this.A0F = c4h5;
        this.A0T = str;
        this.A0P = c71w;
        this.A0d = z7;
        this.A0Z = z8;
        this.A0h = z9;
        this.A0C = emojiSet;
        this.A0f = z10;
        this.A01 = i4;
        this.A0L = interfaceC30112E8y5;
        this.A0j = z11;
        this.A0J = interfaceC30112E8y6;
        this.A0l = true;
        this.A09 = threadKey;
        this.A0U = str2;
        this.A0S = num;
        this.A0V = str3;
        this.A0k = z12;
        this.A0W = list;
        this.A07 = interfaceC118555i8;
        this.A06 = enumC25882CIc;
        this.A0g = z13;
        this.A12 = z14;
        this.A03 = view;
        this.A04 = fragment;
        this.A0B = c146426sY;
        this.A0R = bool;
        this.A0e = z15;
        this.A0m = z16;
        this.A0u = z17;
        this.A0X = function1;
        this.A0Y = function12;
        this.A08 = stickerSuggestionsController;
        this.A0z = abstractC89334Eq;
        this.A05 = fbUserSession;
        this.A0H = eap;
        this.A0p = z18;
        this.A0o = z19;
        this.A0n = z20;
        this.A0Q = c6xg;
        this.A0r = z21;
        this.A0c = z22;
    }

    private final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, String str) {
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA0K = AbstractC165637oT.A0K(C61682qx.A00(null, C0RG.A1G, 0, jA06), AbstractC22353AkE.A0l(0, AbstractC22356AkH.A05()), 0, AbstractC165627oS.A0G());
        if (str != null) {
            c29xA0K = AbstractC165637oT.A0U(c29xA0K, str, 0);
        }
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0T(c29xA0K, C0RG.A0u, true), C0RG.A00, true, 0);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        long jA0C = AbstractC165627oS.A0C();
        int i = this.A02;
        C29W c29w = C29W.A08;
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, str, 0, i);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 1, jA0C);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(c29w);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, false);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA01);
    }

    private final AnonymousClass271 A06(InterfaceC881248q interfaceC881248q, String str, Function0 function0, int i, boolean z) {
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        long jA06 = AbstractC22357AkI.A06();
        long jA0G = AbstractC165627oS.A0G();
        long jA05 = AbstractC22356AkH.A05();
        Integer num = C0RG.A1G;
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(num, 0, jA06), 0, jA05), AbstractC165607oQ.A0s(C0RG.A02, 0, jA06), 0, jA0G);
        String strA0C = AbstractC480329m.A01(interfaceC881248q).A0C(i);
        if (strA0C != null) {
            c29xA0K = AbstractC165637oT.A0U(c29xA0K, strA0C, 0);
        }
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(c29xA0K, C0RG.A0u, true, 2), C0RG.A00, true, 0);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C24750yX.A0G(c41681s6AgU, 1);
        C41731sB c41731sB = c41681s6AgU.A0E;
        C24750yX.A0C(c41731sB);
        String strA0C2 = c41731sB.A0C(i);
        long jA0C = AbstractC165627oS.A0C();
        int i2 = this.A02;
        C29W c29w = C29W.A08;
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6AgU, strA0C2, 0, i2);
        AbstractC165627oS.A1M(c2imA0Y, c41731sB, 1, jA0C);
        AbstractC165647oU.A0t(typeface, c2imA0Y, c41731sB, jA04);
        c2imA0Y.A30(c29w);
        AbstractC165647oU.A18(c2imA0Y, false);
        c2imA0Y.A32(null);
        AbstractC165647oU.A17(c2imA0Y, C2H6.A00(c41731sB, jA04), true, false);
        arrayListA0t.add(AbstractC165607oQ.A0i(null, c2imA0Y));
        if (str.length() > 0) {
            C29X c29xA012 = C61692qy.A01(null, num, new C22405Al5(function0, 39), 2);
            String strA0C3 = c41731sB.A0C(2132033661);
            if (!z) {
                i2 = this.A0w;
            }
            C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s6AgU, strA0C3, 0, i2);
            AbstractC165627oS.A1M(c2imA0Y2, c41731sB, 1, jA0C);
            AbstractC165647oU.A0t(typeface, c2imA0Y2, c41731sB, jA04);
            c2imA0Y2.A30(c29w);
            AbstractC165647oU.A18(c2imA0Y2, false);
            c2imA0Y2.A32(null);
            AbstractC165647oU.A17(c2imA0Y2, C2H6.A00(c41731sB, jA04), true, false);
            arrayListA0t.add(AbstractC165627oS.A0Z(c29xA012, c2imA0Y2));
        }
        AnonymousClass271 anonymousClass271 = new AnonymousClass271(null, null, enumC49622Gn, null, null, arrayListA0t, false);
        c29xA01.A01(anonymousClass271.A0J(), c41681s6AgU);
        return anonymousClass271;
    }

    private final C25187Brs A07() {
        C146606sq c146606sq = (C146606sq) C272118f.A01(68452);
        InterfaceC22548AnS interfaceC22548AnS = this.A0D;
        return new C25187Brs(c146606sq.A02() ? EnumC34141dR.A1i : EnumC34141dR.A3P, null, interfaceC22548AnS, C28u.CENTER, c146606sq.A02() ? null : 2132023151, null, new C22461Am1(this, 38), 78.0f, 2132018330);
    }

    @NeverInline
    public static final boolean A08(C25237Bso c25237Bso) {
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        C28061Ce c28061CeA0a = AbstractC22356AkH.A0a(C28061Ce.A01, C28081Cg.A02(AbstractC28041Cc.A0B, "airbender/").A06("user_has_avatar"), c25237Bso.A05);
        if (fbSharedPreferencesA0W.BRj(c28061CeA0a)) {
            return fbSharedPreferencesA0W.Ac7(c28061CeA0a, false);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0365 A[PHI: r3
      0x0365: PHI (r3v50 X.Brs) = (r3v48 X.Brs), (r3v51 X.Brs) binds: [B:92:0x0398, B:87:0x0363] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        Cloneable cloneableA0H;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C25187Brs c25187Brs;
        C25187Brs c25187Brs2;
        ThreadKey threadKey;
        List list;
        InterfaceC30112E8y interfaceC30112E8y;
        C25187Brs c25187Brs3;
        AnonymousClass271 anonymousClass271A05;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29606DvN.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29602DvJ.A00);
        LiveData liveData = (LiveData) C2J4.A00(c479229a, new C187248rS(this, 16), new Object[0]);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29604DvL.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29603DvK.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C29605DvM.A00);
        C272118f.A01(148138);
        FbUserSession fbUserSession = this.A05;
        boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72340086922023124L);
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new E4F(0, 200L, c2jgA002, this, c1075453gA00, c2jgA003, liveData));
        AbstractC272018e.A05(68981);
        CIO cio = C18N.A1X(C1CO.A03(), 72342633837831137L) ? CIO.A03 : CIO.A02;
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(cio instanceof C25852CGu ? ((C25852CGu) cio).sectionOrder : ((C25853CGv) cio).sectionOrder);
        C272118f.A01(68494);
        CLP clp = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341302397770455L) ? CLP.A08 : C18N.A1X(C1CO.A03(), 72341302397704918L) ? CLP.A0C : CLP.A0B;
        if (clp != CLP.A0B) {
            CLP clp2 = CLP.A07;
            arrayListA0g.remove(arrayListA0g.indexOf(clp2));
            arrayListA0g.add(arrayListA0g.indexOf(clp) + 1, clp2);
            CLP clp3 = CLP.A06;
            arrayListA0g.remove(arrayListA0g.indexOf(clp3));
            arrayListA0g.add(arrayListA0g.indexOf(clp) + 1, clp3);
        }
        List<CLP> listA0m = AbstractC12100Xa.A0m(arrayListA0g);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        boolean z5 = this.A0t;
        if (z5) {
            C29Y c29y = C29X.A02;
            C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22360AkL.A0T(null, 0, AbstractC22352AkD.A05(C8t6.A00(C0RG.A00))), AbstractC22353AkE.A0l(0, C8t6.A02(C0RG.A0Y)), 0, C8t6.A02(C0RG.A0C));
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            InterfaceC22548AnS interfaceC22548AnS = this.A0D;
            boolean z6 = this.A0b;
            arrayListA0t.add(AbstractC165617oR.A0J(new C25116Bqj(this.A0x, this.A0y, interfaceC22548AnS, this.A0G, Boolean.valueOf(C18O.A1Y(this.A0R, true) && z6), this.A11, function2A02, this.A0v, 384, z6), c41681s6, c2h4A0V, c29xA0K));
        }
        C273418w c273418wA00 = C273518x.A00(115606);
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        String strA03 = C24750yX.A03(num.intValue() != 1 ? EnumC56727STk.A01 : EnumC56727STk.A00);
        if (AbstractC165627oS.A1Y(c2jgA004)) {
            ((D90) C273418w.A0D(c273418wA00)).A02(strA03);
            c2jgA004.A03(false);
        }
        C2JI.A00(c479229a, new C22410AlA(strA03, c273418wA00, 46), AbstractC22352AkD.A1a());
        Capabilities capabilities = this.A0E;
        String str = (String) c2jgA002.A00();
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0m);
        for (CLP clp4 : listA0m) {
            if (capabilities.A00(clp4.requiredCapability)) {
                int iOrdinal = clp4.ordinal();
                switch (iOrdinal) {
                    case 0:
                        z2 = this.A0h;
                        if (z2) {
                            switch (iOrdinal) {
                                case 0:
                                    if (str.length() <= 0 || (interfaceC30112E8y = this.A0K) == null) {
                                        EmojiSet emojiSet = this.A0C;
                                        if (emojiSet != null && (list = emojiSet.A03.A01) != null && AbstractC165607oQ.A1b(list)) {
                                            List listA0p = AbstractC12100Xa.A0p(list, 20);
                                            boolean z7 = this.A0f;
                                            int i = this.A01;
                                            InterfaceC22548AnS interfaceC22548AnS2 = this.A0D;
                                            C4H5 c4h5 = this.A0F;
                                            C24750yX.A0H(fbUserSession, 1, listA0p);
                                            AbstractC93754aD.A1M(interfaceC22548AnS2, c4h5);
                                            C24655BjI c24655BjI = new C24655BjI();
                                            c24655BjI.A01 = fbUserSession;
                                            c24655BjI.A04 = listA0p;
                                            c24655BjI.A05 = z7;
                                            c24655BjI.A00 = i;
                                            c24655BjI.A02 = interfaceC22548AnS2;
                                            c24655BjI.A03 = c4h5;
                                            cloneableA0H = c24655BjI;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            break;
                                        }
                                        cloneableA0H = null;
                                        break;
                                    } else {
                                        C41681s6 c41681s62 = c479229a.A06;
                                        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                                        InterfaceC22548AnS interfaceC22548AnS3 = this.A0D;
                                        C24750yX.A0G(interfaceC22548AnS3, 1);
                                        C24091BaC c24091BaC = new C24091BaC();
                                        c24091BaC.A00 = interfaceC22548AnS3;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c2h4A0V2.A00(c24091BaC);
                                        cloneableA0H = AbstractC165617oR.A0H(new C25141Br8(null, null, AbstractC165607oQ.A0b(C29955E2w.A00), null, C22405Al5.A00(this, 38), null, this.A07, interfaceC30112E8y, str, "emoji_search_container_key", "emoji_search_loader_key", null, 2132344837, C01882._name_removed__res_0x7f190063, this.A0g, false), c41681s62, c2h4A0V2);
                                        break;
                                    }
                                    break;
                                case 1:
                                    C41681s6 c41681s63 = c479229a.A06;
                                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                                    DJI dji = new DJI(c2jgA00);
                                    c2h4A0V3.A00(A06(c2h4A0V3, str, new C43376KeO(c2h4A0V3, this, str, 17), 2132033672, AbstractC165627oS.A1Y(c2jgA00)));
                                    InterfaceC30112E8y interfaceC30112E8y2 = this.A0L;
                                    if (interfaceC30112E8y2 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    C49332Fj c49332FjA0T = AbstractC22358AkJ.A0T(this, 62);
                                    C49332Fj c49332FjA0T2 = AbstractC22358AkJ.A0T(this, 63);
                                    C49332Fj c49332FjA00 = C22393Akt.A00(c2h4A0V3, this, 22);
                                    boolean z8 = this.A0g;
                                    int iCsH = this.A0D.CsH(num);
                                    int dimensionPixelSize = AbstractC165607oQ.A09(c2h4A0V3.A00).getDimensionPixelSize(C01882._name_removed__res_0x7f19004c);
                                    C24896BnB c24896BnB = new C24896BnB();
                                    c24896BnB.A00 = iCsH;
                                    c24896BnB.A01 = dimensionPixelSize;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    cloneableA0H = AbstractC165617oR.A0H(new C25141Br8(c24896BnB, null, c49332FjA0T, c49332FjA0T2, c49332FjA00, dji, null, interfaceC30112E8y2, null, "generated_suggested_sticker_results_container_key", "generated_suggested_sticker_search_loader_key", null, C01882._name_removed__res_0x7f19000d, C01882._name_removed__res_0x7f19004c, z8, true), c41681s63, c2h4A0V3);
                                    break;
                                case 2:
                                    C41681s6 c41681s64 = c479229a.A06;
                                    C25187Brs c25187BrsA07 = null;
                                    C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
                                    O15 o15 = (O15) AbstractC29061Hl.A06(fbUserSession, 131313);
                                    boolean z9 = this.A0m;
                                    if (z9) {
                                        int i2 = this.A0u ? 2132033673 : 2132033672;
                                        c2h4A0V4.A00(A06(c2h4A0V4, "", C29601DvI.A00, i2, false));
                                        InterfaceC30112E8y interfaceC30112E8y3 = this.A0J;
                                        if (interfaceC30112E8y3 == null || !z9 || !this.A0u) {
                                            interfaceC30112E8y3 = o15;
                                        }
                                        boolean z10 = this.A0p;
                                        String str2 = z10 ? "trending_stickers_rerender_container_key" : "trending_stickers_initial_container_key";
                                        String str3 = z10 ? "trending_stickers_rerender_loader_key" : "trending_stickers_initial_loader_key";
                                        C49332Fj c49332FjA0T3 = AbstractC22358AkJ.A0T(this, 68);
                                        C49332Fj c49332Fj = new C49332Fj(AbstractC22352AkD.A0v(this, 69));
                                        C49332Fj c49332FjA002 = C22405Al5.A00(this, 41);
                                        C49332Fj c49332FjA003 = C22393Akt.A00(c2h4A0V4, this, 25);
                                        boolean z11 = this.A0g;
                                        if (z9 && this.A0u) {
                                            c25187Brs3 = new C25187Brs(this.A0n ? EnumC34141dR.A2n : EnumC34141dR.A3Q, null, this.A0D, C28u.CENTER, null, null, new C22461Am1(this, 40), 78.0f, 2132018330);
                                        } else {
                                            c25187Brs3 = null;
                                            if (!z9) {
                                                c25187BrsA07 = A07();
                                                cloneableA0H = AbstractC165617oR.A0H(new C25141Br8(null, c49332FjA002, c49332FjA0T3, c49332Fj, c49332FjA003, null, null, interfaceC30112E8y3, null, str2, str3, AbstractC93734aB.A1E(new C1H4[]{c25187Brs3, c25187BrsA07}), C01882._name_removed__res_0x7f19000d, C01882._name_removed__res_0x7f19004c, z11, true), c41681s64, c2h4A0V4);
                                                break;
                                            }
                                        }
                                        if (!this.A0n) {
                                        }
                                        cloneableA0H = AbstractC165617oR.A0H(new C25141Br8(null, c49332FjA002, c49332FjA0T3, c49332Fj, c49332FjA003, null, null, interfaceC30112E8y3, null, str2, str3, AbstractC93734aB.A1E(new C1H4[]{c25187Brs3, c25187BrsA07}), C01882._name_removed__res_0x7f19000d, C01882._name_removed__res_0x7f19004c, z11, true), c41681s64, c2h4A0V4);
                                    }
                                    break;
                                case 3:
                                    StickerSuggestionsController stickerSuggestionsController = this.A08;
                                    if (stickerSuggestionsController != null && !AbstractC22353AkE.A1a(stickerSuggestionsController.A01.A01)) {
                                        List list2 = (List) stickerSuggestionsController.A01.A01;
                                        int i3 = this.A02;
                                        C4H5 c4h52 = this.A0F;
                                        C18O.A1L(list2, 1, c4h52);
                                        C24308Bdh c24308Bdh = new C24308Bdh();
                                        c24308Bdh.A02 = list2;
                                        c24308Bdh.A00 = i3;
                                        c24308Bdh.A01 = c4h52;
                                        cloneableA0H = c24308Bdh;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        break;
                                    }
                                    cloneableA0H = null;
                                    break;
                                case 4:
                                    String str4 = this.A0T;
                                    C4H5 c4h53 = this.A0F;
                                    int i4 = this.A02;
                                    C71W c71w = this.A0P;
                                    AbstractC165637oT.A11(1, str4, c4h53, c71w);
                                    C24750yX.A0G(fbUserSession, 5);
                                    C9LX c9lx = new C9LX();
                                    c9lx.A04 = str4;
                                    c9lx.A02 = c4h53;
                                    c9lx.A00 = i4;
                                    c9lx.A03 = c71w;
                                    c9lx.A01 = fbUserSession;
                                    cloneableA0H = c9lx;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    break;
                                case 5:
                                    cloneableA0H = A05(c479229a, AbstractC480329m.A01(c479229a).A0C(2132033678));
                                    break;
                                case 6:
                                    int i5 = this.A00;
                                    String str5 = this.A0T;
                                    C4H5 c4h54 = this.A0F;
                                    C71W c71w2 = this.A0P;
                                    AbstractC93764aE.A0k(1, fbUserSession, str5, c4h54);
                                    C24750yX.A0G(c71w2, 5);
                                    C9NI c9ni = new C9NI();
                                    c9ni.A01 = fbUserSession;
                                    c9ni.A00 = i5;
                                    c9ni.A04 = str5;
                                    c9ni.A02 = c4h54;
                                    c9ni.A03 = c71w2;
                                    cloneableA0H = c9ni;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    break;
                                case 7:
                                    ThreadKey threadKey2 = this.A09;
                                    C0X0 childFragmentManager = null;
                                    if (threadKey2 == null) {
                                        cloneableA0H = null;
                                        break;
                                    } else {
                                        Fragment fragment = this.A04;
                                        if (fragment != null && fragment.isAdded()) {
                                            childFragmentManager = fragment.getChildFragmentManager();
                                        }
                                        cloneableA0H = new IR9(null, null, this.A03, fragment, childFragmentManager, liveData, fbUserSession, this.A06, threadKey2, this.A0B, this.A0D, C9Y7.A02, this.A0F, this.A0G, this.A0S, C17700kr.A00, z5, this.A0b, this.A0g);
                                        break;
                                    }
                                case 8:
                                    List list3 = this.A0W;
                                    if (str.length() > 0) {
                                        cloneableA0H = null;
                                        break;
                                    } else {
                                        C41681s6 c41681s65 = c479229a.A06;
                                        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
                                        c2h4A0V5.A00(A05(c2h4A0V5, AbstractC480329m.A01(c2h4A0V5).A0C(2132033675)));
                                        C4H5 c4h55 = this.A0F;
                                        boolean z12 = this.A0g;
                                        List list4 = C24932Bnl.A04;
                                        C24750yX.A0H(c4h55, 1, list3);
                                        C24932Bnl c24932Bnl = new C24932Bnl();
                                        c24932Bnl.A00 = c4h55;
                                        c24932Bnl.A01 = list3;
                                        c24932Bnl.A02 = z12;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        cloneableA0H = AbstractC165617oR.A0H(c24932Bnl, c41681s65, c2h4A0V5);
                                        break;
                                    }
                                case 9:
                                    String str6 = str;
                                    if (this.A0k && AbstractC18130li.A0Q(str)) {
                                        str6 = this.A0V;
                                    }
                                    if (!AbstractC18130li.A0Q(str6)) {
                                        boolean z13 = this.A0i;
                                        boolean zA0Q = AbstractC18130li.A0Q(str6);
                                        if (!zA0Q) {
                                            boolean z14 = z13;
                                            C146606sq c146606sq = (C146606sq) C272118f.A01(68452);
                                            C41681s6 c41681s66 = c479229a.A06;
                                            C25187Brs c25187BrsA072 = null;
                                            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s66);
                                            if (z14) {
                                                c2h4A0V6.A00(A05(c2h4A0V6, AbstractC480329m.A01(c2h4A0V6).A0C(2132033679)));
                                            }
                                            if (z13) {
                                                c2h4A0V6.A00(new C25141Br8(null, null, AbstractC22358AkJ.A0T(this, 64), new C49332Fj(AbstractC22352AkD.A0v(this, 65)), C22393Akt.A00(c2h4A0V6, this, 23), null, this.A07, this.A0O, new C195009Hp(this.A09, false, str6), "suggested_sticker_results_container_key", "suggested_sticker_search_loader_key", null, C01882._name_removed__res_0x7f19000d, C01882._name_removed__res_0x7f19004c, this.A0g, false));
                                            }
                                            if (zA0Q) {
                                                boolean z15 = this.A0d;
                                                if (z15 && c146606sq.A02() && this.A0u) {
                                                    z3 = true;
                                                    if (this.A0o) {
                                                    }
                                                    InterfaceC30112E8y interfaceC30112E8y4 = this.A0N;
                                                    boolean z16 = this.A0p;
                                                    if (!z16) {
                                                    }
                                                    if (!z16) {
                                                    }
                                                    C49332Fj c49332FjA0T4 = AbstractC22358AkJ.A0T(this, 66);
                                                    C49332Fj c49332Fj2 = new C49332Fj(AbstractC22352AkD.A0v(this, 67));
                                                    C49332Fj c49332FjA004 = C22405Al5.A00(this, 40);
                                                    C49332Fj c49332FjA005 = C22393Akt.A00(c2h4A0V6, this, 24);
                                                    InterfaceC118555i8 interfaceC118555i8 = this.A07;
                                                    boolean z17 = this.A0g;
                                                    z4 = this.A0m;
                                                    if (z4) {
                                                        c25187Brs = null;
                                                        c25187Brs2 = null;
                                                        if (this.A0Y != null) {
                                                            threadKey = this.A09;
                                                            if ((threadKey == null ? threadKey.A06 : null) == C2M9.A02) {
                                                                c25187Brs2 = new C25187Brs(EnumC34141dR.A2U, null, this.A0D, C28u.CENTER, null, new C29099Dn8(this), new C29981E3w(this), 100.0f, 2132028947);
                                                            }
                                                        }
                                                        if (z15) {
                                                            c25187BrsA072 = A07();
                                                        }
                                                        c2h4A0V6.A00(new C25141Br8(null, c49332FjA004, c49332FjA0T4, c49332Fj2, c49332FjA005, null, interfaceC118555i8, interfaceC30112E8y4, null, str, str, AbstractC93734aB.A1E(new C1H4[]{c25187Brs, c25187Brs2, c25187BrsA072}), C01882._name_removed__res_0x7f19000d, C01882._name_removed__res_0x7f19004c, z17, false));
                                                    }
                                                } else {
                                                    z3 = false;
                                                    InterfaceC30112E8y interfaceC30112E8y42 = this.A0N;
                                                    boolean z162 = this.A0p;
                                                    String str7 = !z162 ? "suggested_sticker_rerender_container_key" : "suggested_sticker_initial_results_container_key";
                                                    String str8 = !z162 ? "suggested_sticker_rerender_loader_key" : "suggested_sticker_initial_loader_key";
                                                    C49332Fj c49332FjA0T42 = AbstractC22358AkJ.A0T(this, 66);
                                                    C49332Fj c49332Fj22 = new C49332Fj(AbstractC22352AkD.A0v(this, 67));
                                                    C49332Fj c49332FjA0042 = C22405Al5.A00(this, 40);
                                                    C49332Fj c49332FjA0052 = C22393Akt.A00(c2h4A0V6, this, 24);
                                                    InterfaceC118555i8 interfaceC118555i82 = this.A07;
                                                    boolean z172 = this.A0g;
                                                    z4 = this.A0m;
                                                    if (z4 || z3) {
                                                        c25187Brs = null;
                                                    } else {
                                                        C29Y c29y2 = C29X.A02;
                                                        c25187Brs = new C25187Brs(this.A0n ? EnumC34141dR.A2n : EnumC34141dR.A3Q, AbstractC22361AkM.A0N(C61682qx.A00(null, C0RG.A00, 0, AbstractC480029j.A05(c2h4A0V6, C01882._name_removed__res_0x7f19004c)), c2h4A0V6, num, C01882._name_removed__res_0x7f19004c, 0), this.A0D, C28u.CENTER, null, null, new C22461Am1(this, 39), 78.0f, 2132018330);
                                                    }
                                                    c25187Brs2 = null;
                                                    if (this.A0Y != null && capabilities.A00(295)) {
                                                        threadKey = this.A09;
                                                        if ((threadKey == null ? threadKey.A06 : null) == C2M9.A02 && C18N.A1X(C1CO.A03(), 72343286672598829L)) {
                                                            c25187Brs2 = new C25187Brs(EnumC34141dR.A2U, null, this.A0D, C28u.CENTER, null, new C29099Dn8(this), new C29981E3w(this), 100.0f, 2132028947);
                                                        }
                                                    }
                                                    if (z15 && this.A0e && (!c146606sq.A02() || (this.A0o && (!this.A0n || !z4)))) {
                                                        c25187BrsA072 = A07();
                                                    }
                                                    c2h4A0V6.A00(new C25141Br8(null, c49332FjA0042, c49332FjA0T42, c49332Fj22, c49332FjA0052, null, interfaceC118555i82, interfaceC30112E8y42, null, str7, str8, AbstractC93734aB.A1E(new C1H4[]{c25187Brs, c25187Brs2, c25187BrsA072}), C01882._name_removed__res_0x7f19000d, C01882._name_removed__res_0x7f19004c, z172, false));
                                                }
                                            }
                                            cloneableA0H = C2H5.A03(c41681s66, c2h4A0V6);
                                            break;
                                        }
                                    }
                                    break;
                                case 10:
                                    C41681s6 c41681s67 = c479229a.A06;
                                    C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s67);
                                    c2h4A0V7.A00(A05(c2h4A0V7, AbstractC480329m.A01(c2h4A0V7).A0C(2132033674)));
                                    InterfaceC30112E8y interfaceC30112E8y5 = this.A0M;
                                    C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29956E2x.A00);
                                    C49332Fj c49332FjA0b2 = AbstractC165607oQ.A0b(C29957E2y.A00);
                                    C49332Fj c49332FjA0b3 = AbstractC165607oQ.A0b(new C29730DxN(c2h4A0V7, this, str, 2, zA1X));
                                    InterfaceC118555i8 interfaceC118555i83 = this.A07;
                                    boolean z18 = this.A0g;
                                    boolean z19 = this.A0r;
                                    int i6 = C01882._name_removed__res_0x7f19004c;
                                    if (z19) {
                                        i6 = 2132344937;
                                    }
                                    cloneableA0H = AbstractC165617oR.A0H(new C25141Br8(null, null, c49332FjA0b, c49332FjA0b2, c49332FjA0b3, null, interfaceC118555i83, interfaceC30112E8y5, str, "suggested_gif_results_container_key", "suggested_gif_search_loader_key", null, 2132344837, i6, z18, false), c41681s67, c2h4A0V7);
                                    break;
                                default:
                                    InterfaceC22548AnS interfaceC22548AnS4 = this.A0D;
                                    C41681s6 c41681s68 = c479229a.A06;
                                    AbstractC165607oQ.A1O(c41681s68);
                                    if (A08(this) && C18N.A1X(C1CO.A08(), 36326468317437044L)) {
                                        String strA0C = AbstractC480329m.A01(c479229a).A0C(2132019011);
                                        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
                                        C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s68);
                                        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(A05(c2h4A0V8, strA0C), c2h4A0V8);
                                        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6A0M, 66203);
                                        String strA0C2 = AbstractC480329m.A01(c2h4A0V8).A0C(2132022578);
                                        C29V c29v = C29V.A07;
                                        C29T c29t = C29T.A0D;
                                        C29Y c29y3 = C29X.A02;
                                        c2h4A0V8.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22360AkL.A0V(C61692qy.A01(C61692qy.A01(AbstractC22361AkM.A0K(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0r(0, AbstractC165617oR.A06()), 0, AbstractC22356AkH.A05()), 0), C0RG.A1G, new C22393Akt(26, c41681s6A0M, fbUserSession), 2), C0RG.A08, "view_avatar", 2), new C22394Aku(22, c41681s6A0M, this, fbUserSession)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorSchemeA0d, null, strA0C2, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
                                        anonymousClass271A05 = C2H5.A0p(c41681s68, c2h4A0V8, enumC49622Gn);
                                    } else {
                                        anonymousClass271A05 = A05(c479229a, AbstractC480329m.A01(c479229a).A0C(2132019011));
                                    }
                                    cloneableA0H = new C25052Bph(fbUserSession, anonymousClass271A05, interfaceC22548AnS4, num, C29954E2v.A00, 5, true);
                                    break;
                            }
                        } else {
                            cloneableA0H = null;
                            break;
                        }
                        break;
                    case 1:
                        if (!this.A0d || this.A0L == null || Cg0.A00(str) == null) {
                        }
                        break;
                    case 2:
                        if (this.A0d && Cg0.A00(str) == null && this.A0A.A02()) {
                            z = this.A0o;
                            if (z) {
                            }
                        }
                        cloneableA0H = null;
                        break;
                    case 3:
                        break;
                    case 4:
                        z2 = this.A0q;
                        if (z2) {
                        }
                        break;
                    case 5:
                    case 6:
                        z2 = this.A0s;
                        if (z2) {
                        }
                        break;
                    case 7:
                        z2 = this.A0j;
                        if (z2) {
                        }
                        break;
                    case 8:
                        z2 = this.A0k;
                        if (z2) {
                        }
                        break;
                    case 9:
                        z2 = this.A0l;
                        if (z2) {
                        }
                        break;
                    case 10:
                        z = this.A0c;
                        if (z) {
                        }
                        break;
                    case 11:
                        z2 = this.A0a;
                        if (z2) {
                        }
                        break;
                    default:
                        throw C18N.A16();
                }
            }
            arrayListA1R.add(cloneableA0H);
        }
        for (Object obj : arrayListA1R) {
            if (obj != null) {
                arrayListA0t.add(obj);
            }
        }
        if (!this.A12) {
            C29X c29x = this.A10;
            C41681s6 c41681s69 = c479229a.A06;
            C2H4 c2h4A0V9 = AbstractC165627oS.A0V(c41681s69);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                AbstractC22357AkI.A1J(c2h4A0V9, it);
            }
            return C2H5.A0F(c41681s69, c2h4A0V9, c29x);
        }
        C29X c29x2 = this.A10;
        AbstractC89334Eq abstractC89334Eq = this.A0z;
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s610 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s610.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z20 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s610);
        AnonymousClass655.A02(anonymousClass655A0Y, arrayListA0t, C29958E2z.A00, C29994E4j.A00);
        return new C120995n2(c4fk, null, null, abstractC89334Eq, null, c29x2, null, AnonymousClass657.A06(c41681s610, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z20), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
