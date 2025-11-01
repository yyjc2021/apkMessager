package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25426BwQ extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C57162hE A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC25891CIl A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27437Cv5 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public E6N A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CommunityCategory A09;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Long A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0G;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0I;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0J;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0K;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0L;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0M;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0N;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0O;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Q;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0R;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0S;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0T;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0U;

    public C25426BwQ() {
        super("ChannelEditingLayout");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List A05(C41681s6 c41681s6, C27437Cv5 c27437Cv5, MigColorScheme migColorScheme, String str, String str2, String str3, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = true;
        boolean z5 = str3.length() <= 200;
        C27566Cxk c27566Cxk = (C27566Cxk) AbstractC272018e.A05(82396);
        AbstractC165637oT.A12(c41681s6.A0C);
        if (c27566Cxk.A01(str2)) {
            z3 = z5;
        }
        if (!z2 ? !z3 || !z : !z3) {
            z4 = false;
        }
        int i = AbstractC93944aY.A00;
        LightColorScheme.A00();
        return C24750yX.A07(new C93954aZ(null, DSI.A01(c27437Cv5, 35), migColorScheme, str, "create_button", str, null, z4));
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String str;
        String str2;
        String str3;
        ThreadKey threadKeyA09;
        String str4;
        C23337B4h c23337B4h;
        switch (c89744Gn.A01) {
            case -1214087611:
                C27437Cv5 c27437Cv5 = ((C25426BwQ) c89744Gn.A00.A01).A04;
                C24750yX.A0G(c27437Cv5, 1);
                c27437Cv5.A00();
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -316617661:
                C27437Cv5 c27437Cv52 = ((C25426BwQ) c89744Gn.A00.A01).A04;
                C24750yX.A0G(c27437Cv52, 1);
                C23337B4h c23337B4h2 = c27437Cv52.A00;
                int i = C23337B4h.A0i;
                LithoView lithoView = c23337B4h2.A02;
                if (lithoView != null) {
                    lithoView.clearFocus();
                    return null;
                }
                str = "lithoView";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 185501895:
                C4AQ c4aq = c89744Gn.A00.A01;
                String str5 = ((C27484Cvt) obj).A01;
                C27437Cv5 c27437Cv53 = ((C25426BwQ) c4aq).A04;
                C18P.A1I(c27437Cv53, str5);
                c23337B4h = c27437Cv53.A00;
                c23337B4h.A0D = str5;
                C23337B4h.A08(c23337B4h);
                return null;
            case 1620391348:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                String str6 = ((C27484Cvt) obj).A01;
                C27437Cv5 c27437Cv54 = ((C25426BwQ) c4aq2).A04;
                C18P.A1I(c27437Cv54, str6);
                c23337B4h = c27437Cv54.A00;
                c23337B4h.A0F = str6;
                C23337B4h.A08(c23337B4h);
                return null;
            case 2096462442:
                C27437Cv5 c27437Cv55 = ((C25426BwQ) c89744Gn.A00.A01).A04;
                C24750yX.A0G(c27437Cv55, 1);
                C23337B4h c23337B4h3 = c27437Cv55.A00;
                int i2 = C23337B4h.A0i;
                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(c23337B4h3.A0d);
                String strValueOf = String.valueOf(c23337B4h3.A0A);
                String str7 = c23337B4h3.A0G;
                String str8 = c23337B4h3.A0E;
                str = "channelEditingVersion";
                if (str8 != null) {
                    if (str8.equals("CHAT_SUGGESTION")) {
                        str2 = "suggest_chat_sheet";
                        str3 = "chat_suggest_button";
                    } else {
                        str2 = "chat_editing_sheet";
                        str3 = "chat_edit_button";
                    }
                    c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, str7, null, null, str3, str2, "category_selection_field_clicked", c23337B4h3.A0K, null, null));
                    LithoView lithoView2 = c23337B4h3.A02;
                    if (lithoView2 != null) {
                        lithoView2.clearFocus();
                        ThreadSummary threadSummary = c23337B4h3.A06;
                        if (threadSummary != null) {
                            threadKeyA09 = threadSummary.A0g;
                            if (threadKeyA09 == null) {
                            }
                            str4 = c23337B4h3.A0G;
                            if (threadKeyA09 != null || str4 == null) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("groupId or communityId was not set ");
                                sbA0k.append(str4);
                                sbA0k.append(" / ");
                                C18960nH.A0G(C23337B4h.__redex_internal_original_name, AnonymousClass001.A0b(c23337B4h3.A0A, sbA0k));
                                return null;
                            }
                            boolean zA0B = C23337B4h.A0B(c23337B4h3);
                            CommunityCategory communityCategory = c23337B4h3.A07;
                            Boolean boolValueOf = Boolean.valueOf(zA0B);
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putParcelable("folder_thread_key", threadKeyA09);
                            bundleA0G.putParcelable("selected_category", communityCategory);
                            bundleA0G.putString("group_id", str4);
                            if (boolValueOf != null) {
                                bundleA0G.putBoolean("hide_add_category_button", zA0B);
                            }
                            B4E b4e = new B4E();
                            b4e.setArguments(bundleA0G);
                            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c23337B4h3);
                            c0a7A0L.A0O(b4e, C23337B4h.A0i);
                            c0a7A0L.A0X(null);
                            c0a7A0L.A06();
                            return null;
                        }
                        threadKeyA09 = null;
                        Long l = c23337B4h3.A0A;
                        if (l != null) {
                            threadKeyA09 = ThreadKey.A09(l.longValue());
                        }
                        str4 = c23337B4h3.A0G;
                        if (threadKeyA09 != null) {
                        }
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        sbA0k2.append("groupId or communityId was not set ");
                        sbA0k2.append(str4);
                        sbA0k2.append(" / ");
                        C18960nH.A0G(C23337B4h.__redex_internal_original_name, AnonymousClass001.A0b(c23337B4h3.A0A, sbA0k2));
                        return null;
                    }
                    str = "lithoView";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Object objA05;
        CharSequence charSequenceA0K;
        C1GB c1gbA00;
        MigColorScheme migColorScheme = this.A06;
        int i = this.A00;
        String str = this.A0H;
        String str2 = this.A0C;
        InterfaceC36401HRb interfaceC36401HRb = this.A07;
        C27437Cv5 c27437Cv5 = this.A04;
        CommunityCategory communityCategory = this.A09;
        boolean z = this.A0J;
        boolean z2 = this.A0T;
        boolean z3 = this.A0U;
        boolean z4 = this.A0S;
        InterfaceC78183kB interfaceC78183kB = this.A08;
        boolean z5 = this.A0L;
        String str3 = this.A0E;
        String str4 = this.A0D;
        boolean z6 = this.A0K;
        String str5 = this.A0G;
        Long l = this.A0B;
        boolean z7 = this.A0O;
        EnumC25891CIl enumC25891CIl = this.A03;
        String str6 = this.A0F;
        ImmutableList immutableList = this.A0A;
        E6N e6n = this.A05;
        FbUserSession fbUserSession = this.A01;
        boolean z8 = this.A0Q;
        boolean z9 = this.A0R;
        boolean z10 = this.A0P;
        boolean z11 = this.A0N;
        boolean z12 = this.A0M;
        String str7 = this.A0I;
        C57162hE c57162hE = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0k(1, migColorScheme, str, str2);
        C24750yX.A0G(interfaceC36401HRb, 5);
        C24750yX.A0G(c27437Cv5, 6);
        AbstractC165617oR.A1X(str3, 14, str4);
        AbstractC22357AkI.A1S(enumC25891CIl, 20, immutableList);
        AbstractC22360AkL.A1S(e6n, fbUserSession);
        int iOrdinal = enumC25891CIl.ordinal();
        if (iOrdinal == 0) {
            objA05 = AbstractC272018e.A05(82398);
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            AbstractC272018e.A05(82397);
            C28074DKt c28074DKt = new C28074DKt();
            c28074DKt.A01 = str5;
            c28074DKt.A00 = l;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA05 = c28074DKt;
        }
        EBL ebl = (EBL) objA05;
        if (!z2 && !z4) {
            C18960nH.A01(6, "ChannelEditingLayoutSpec", "Showing an empty edit-channel screen");
        }
        boolean z13 = true;
        List listA05 = A05(c41681s6, c27437Cv5, migColorScheme, str2, str3, str4, z, z5);
        int i2 = z2 ? i : 2132019816;
        C26u c26uA00 = C26D.A00(c41681s6);
        if (z7 && z11 && str7 != null) {
            C26u c26uA002 = C26D.A00(c41681s6);
            c26uA002.A27("zero_chat_suggestion_description");
            c26uA002.A0T();
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
            AbstractC165617oR.A1H(c2heA0n, EnumC45451zD.A03);
            String strA0f = C18O.A0f(c41681s6.A0C, str7, 2132035679);
            if (strA0f == null) {
                strA0f = "";
            }
            AbstractC22358AkJ.A1P(c2heA0n, Html.fromHtml(strA0f));
            AbstractC165607oQ.A1L(c26uA002, c2heA0n);
            AbstractC22352AkD.A1G(c26uA002, c26uA00);
        }
        if (z3) {
            if (interfaceC78183kB != null) {
                C53292Zf c53292Zf = AbstractC53282Ze.A00;
                C24750yX.A0D(c53292Zf);
                C29Y c29y = C29X.A02;
                C29X c29xA0K = AbstractC22363AkO.A0K(C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A01, "android.widget.ImageView", 0)), C0RG.A00, C28u.CENTER, 1), EnumC45451zD.A06, 0);
                EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
                c1gbA00 = new C53312Zh(fbUserSession, c29xA0K, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme, interfaceC78183kB, null, null, null);
            } else if (z7 || z6) {
                c1gbA00 = AbstractC26306CbF.A00(fbUserSession, c41681s6, e6n, migColorScheme, immutableList, str6);
            }
            c26uA00.A2P(c1gbA00);
            C22978Aup c22978AupA05 = C22977Auo.A05(c41681s6);
            c22978AupA05.A2Q(migColorScheme);
            c22978AupA05.A2S(AbstractC165607oQ.A09(c41681s6).getString(2132019866));
            c22978AupA05.A01.A00 = DFG.A00(c27437Cv5, 45);
            c22978AupA05.A0G();
            AbstractC93744aC.A1E(c22978AupA05, EnumC45451zD.A06);
            c26uA00.A2P(c22978AupA05.A2N());
            if (z6) {
                z13 = false;
            }
        } else if (z6 && !z5) {
            z13 = false;
        }
        if (z2) {
            c26uA00.A2P(ebl.ALB(fbUserSession, c41681s6, c27437Cv5, migColorScheme, str, str3, str7, z13, z12));
            if (z13) {
                c26uA00.A2P(ebl.AK4(fbUserSession, c41681s6, c57162hE, migColorScheme, str4, z7, z11, z12));
            }
        }
        if (z4 && (!z6 || z5)) {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A27("category_selection");
            c26uA01.A0T();
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            AbstractC165617oR.A1D(c26uA01, enumC45451zD);
            C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
            AbstractC165617oR.A1H(c2heA0n2, enumC45451zD);
            AbstractC22356AkH.A1O(c2heA0n2, 2132020119);
            AbstractC165607oQ.A1M(c2heA0n2);
            AbstractC165607oQ.A1L(c26uA01, c2heA0n2);
            C2HE c2heA0n3 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
            AbstractC165617oR.A1H(c2heA0n3, enumC45451zD);
            if (communityCategory == null || (charSequenceA0K = communityCategory.A01) == null) {
                charSequenceA0K = c41681s6.A0K(2132020121);
            }
            AbstractC22358AkJ.A1P(c2heA0n3, charSequenceA0K);
            AbstractC165607oQ.A1L(c26uA01, c2heA0n3);
            AbstractC22354AkF.A1H(c26uA01, c41681s6, C25426BwQ.class, "ChannelEditingLayout", 2096462442);
            c26uA01.A2H(true);
            AbstractC22352AkD.A1G(c26uA01, c26uA00);
        }
        if (z9) {
            C58H c58hA05 = C58G.A05(c41681s6);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A00 = 1415389605L;
            c1083656wA0c.A08(c41681s6.A0P(2132031681));
            AbstractC22743Aqr.A02(c1083656wA0c, c41681s6.A0P(z10 ? 2132031678 : 2132031677));
            AbstractC22355AkG.A1S(c1083656wA0c, D12.A00(migColorScheme, "request_to_join_toggle_id", "", z10));
            c1083656wA0c.A05(migColorScheme);
            c1083656wA0c.A0A = c41681s6.A0P(z10 ? 2132031680 : 2132031679);
            c26uA00.A2P(AbstractC22360AkL.A0Y(c58hA05, new DRE(2, c27437Cv5, z10), c1083656wA0c));
        }
        if (z8) {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C58H c58hA052 = C58G.A05(c41681s6);
            c58hA052.A0Y(1.0f);
            c58hA052.A0Z(1.0f);
            DAl dAlA01 = DAl.A01();
            dAlA01.A00 = 27L;
            dAlA01.A07 = migColorScheme;
            dAlA01.A08(c41681s6.A0P(2132034136));
            Context contextA00 = C41681s6.A00(c41681s6);
            int iA01 = c45761zkA0O.A01();
            int iAjl = migColorScheme.Ajl();
            Drawable drawable = contextA00.getDrawable(iA01);
            C24750yX.A0F(drawable);
            dAlA01.A03 = C158027b5.A00(drawable, "", iAjl, iA01);
            dAlA01.A06 = CJ8.DESTRUCTIVE;
            DAl.A04(dAlA01, c27437Cv5, 38);
            c26uA00.A2P(DAl.A00(c58hA052, dAlA01));
        }
        C26u c26uA003 = C26D.A00(c41681s6);
        C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s6, migColorScheme);
        c93934aXA0l.A2S(i2);
        c93934aXA0l.A2P();
        c93934aXA0l.A2Y(listA05);
        c93934aXA0l.A2V(interfaceC36401HRb);
        c93934aXA0l.A2a(false);
        AbstractC22355AkG.A1E(c26uA003, c93934aXA0l);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A2Q(c26uA00);
        c26uA003.A2O(c22826AsKA05);
        return c26uA003.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[31];
        System.arraycopy(new Object[]{this.A03, Integer.valueOf(this.A00), this.A07, this.A0I}, C18O.A1X(new Object[]{this.A0C, this.A09, this.A0D, this.A0E, this.A06, this.A0B, this.A05, this.A02, this.A0F, this.A01, this.A0A, this.A0G, Boolean.valueOf(this.A0J), Boolean.valueOf(this.A0K), Boolean.valueOf(this.A0L), Boolean.valueOf(this.A0M), Boolean.valueOf(this.A0N), Boolean.valueOf(this.A0O), Boolean.valueOf(this.A0P), this.A04, this.A0H, Boolean.valueOf(this.A0Q), Boolean.valueOf(this.A0R), Boolean.valueOf(this.A0S), Boolean.valueOf(this.A0T), Boolean.valueOf(this.A0U), this.A08}, objArr) ? 1 : 0, objArr, 27, 4);
        return objArr;
    }
}
