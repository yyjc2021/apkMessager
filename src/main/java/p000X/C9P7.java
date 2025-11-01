package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9P7 */
/* loaded from: classes5.dex */
public final class C9P7 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GroupPollingInfoProperties A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22326Ajn A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21988Adl A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AEC A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public C9P7() {
        super("PollAdminMessagePreviewComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 290377824) {
            C9P7 c9p7 = (C9P7) c89744Gn.A00.A01;
            GroupPollingInfoProperties groupPollingInfoProperties = c9p7.A02;
            InterfaceC21988Adl interfaceC21988Adl = c9p7.A04;
            C24750yX.A0J(groupPollingInfoProperties, interfaceC21988Adl);
            interfaceC21988Adl.CL9(groupPollingInfoProperties);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0481  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        boolean z;
        CharSequence charSequenceA0K;
        Resources resources;
        int i;
        Object[] objArrA1a;
        Object objValueOf;
        Object obj;
        FbUserSession fbUserSession = this.A00;
        AEC aec = this.A05;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        GroupPollingInfoProperties groupPollingInfoProperties = this.A02;
        Capabilities capabilities = this.A06;
        boolean z2 = this.A07;
        InterfaceC22326Ajn interfaceC22326Ajn = this.A03;
        InterfaceC21988Adl interfaceC21988Adl = this.A04;
        int iA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        AbstractC93764aE.A0k(2, aec, interfaceC187048r6, groupPollingInfoProperties);
        AbstractC165617oR.A1U(capabilities, 5, interfaceC21988Adl);
        C271818c c271818cA00 = C271818c.A00(16710);
        C271918d c271918dA00 = C271918d.A00(68088);
        C271818c c271818cA002 = C271818c.A00(66287);
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
        Context context = c41681s6.A0C;
        int iA04 = AbstractC165627oS.A04(context);
        boolean z3 = groupPollingInfoProperties.A05;
        boolean zIsEmpty = groupPollingInfoProperties.A0B().isEmpty();
        boolean z4 = !zIsEmpty;
        AbstractC88894Cm abstractC88894CmA06 = C179548cE.A06(c41681s6, migColorSchemeA0m, iA04);
        if (z3 && groupPollingInfoProperties.A04 && C18N.A1X(AbstractC93744aC.A0L(((C8Ya) c271918dA00.get()).A00), 36315361532257953L)) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int iA00 = C0CS.A00(context, 32.0f);
            InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) c271818cA002.get();
            String str = groupPollingInfoProperties.A03;
            C24750yX.A0B(str);
            List listAlg = interfaceC77103i2.Alg(str);
            if (listAlg.isEmpty()) {
                InterfaceC77103i2 interfaceC77103i22 = (InterfaceC77103i2) c271818cA002.get();
                char[] chars = Character.toChars(127942);
                C24750yX.A0C(chars);
                Drawable drawableAlc = interfaceC77103i22.Alc(new String(chars), iA00);
                if (drawableAlc == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                arrayListA0t.add(drawableAlc);
            }
            Iterator it = listAlg.iterator();
            while (it.hasNext()) {
                Drawable drawableAlc2 = ((InterfaceC77103i2) c271818cA002.get()).Alc(((Emoji) it.next()).A00(), iA00);
                if (drawableAlc2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                arrayListA0t.add(drawableAlc2);
            }
            C56352S2h c56352S2h = new C56352S2h(context, arrayListA0t, 40.0f, 0.7f, ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS);
            c56352S2h.A00(iA04);
            abstractC88894CmA06.A1R(c56352S2h);
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1B(2);
        c26uA01.A2O(abstractC88894CmA06);
        c26uA01.A0p(250.0f);
        C28u c28u = C28u.CENTER;
        c26uA01.A1o(c28u);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        AbstractC165617oR.A1J(c26uA01, enumC45451zD, anonymousClass277);
        c26uA01.A10(14.0f);
        String str2 = groupPollingInfoProperties.A03;
        boolean z5 = groupPollingInfoProperties.A05;
        C29T c29t = z5 ? C29T.A0D : C29T.A0C;
        C29V c29v = C29V.A09;
        int i2 = z5 ? 3 : 2;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        String strA0u = AbstractC165617oR.A0u(c41681s6, str2, 2132018100);
        C29Y c29y = C29X.A02;
        long jA0C = AbstractC165627oS.A0C();
        long jDoubleToRawLongBits = Double.doubleToRawLongBits((z4 || !(groupPollingInfoProperties.A04 || groupPollingInfoProperties.A06)) ? 0.0f : AbstractC165607oQ.A02(enumC45451zD));
        Integer num = C0RG.A0A;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA0C);
        Integer num2 = C0RG.A0D;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c26uA01.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA002, null, enumC49722Gy, c29v, null, c29t, migColorSchemeA0m, null, str2, null, strA0u, 1.0f, Float.MAX_VALUE, i2, iA0Q, false, iA0Q, false, false, false, false));
        if (zIsEmpty) {
            if (!groupPollingInfoProperties.A05 || groupPollingInfoProperties.A04 || groupPollingInfoProperties.A06) {
                z = false;
            } else {
                HashMap mapA0w = AnonymousClass001.A0w();
                ImmutableList immutableList = groupPollingInfoProperties.A01;
                C4GG it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    C200559f1 c200559f1 = (C200559f1) it2.next();
                    mapA0w.put(c200559f1.A02, c200559f1.A03);
                }
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                C4GG it3 = immutableList.iterator();
                while (it3.hasNext()) {
                    C4GG it4 = ((C200559f1) it3.next()).A01.iterator();
                    while (it4.hasNext()) {
                        Object next = it4.next();
                        if (next != null && (obj = mapA0w.get(next)) != null) {
                            linkedHashSetA1B.add(obj);
                        }
                    }
                }
                ArrayList arrayListA0v = AnonymousClass001.A0v(linkedHashSetA1B);
                LinkedHashSet linkedHashSetA1B2 = AbstractC165607oQ.A1B();
                C4GG it5 = groupPollingInfoProperties.A01.iterator();
                while (it5.hasNext()) {
                    linkedHashSetA1B2.addAll(((C200559f1) it5.next()).A01);
                }
                if (linkedHashSetA1B2.size() > arrayListA0v.size()) {
                    resources = context.getResources();
                    i = 2132018090;
                    objArrA1a = new Object[iA0Q];
                    objValueOf = Integer.valueOf(linkedHashSetA1B2.size());
                } else {
                    int size = arrayListA0v.size();
                    if (size == 0) {
                        charSequenceA0K = c41681s6.A0K(2132018092);
                        C24750yX.A0F(charSequenceA0K);
                        c26uA01.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61682qx.A00(null, num, 0, C18O.A05(EnumC45451zD.A09)), num2, 0, C18O.A05(EnumC45451zD.A07)), null, enumC49722Gy, C29V.A0B, null, C29T.A0A, migColorSchemeA0m, null, charSequenceA0K, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, iA0Q, false, iA0Q, false, false, false, false));
                        z = true;
                    } else if (size == iA0Q) {
                        resources = context.getResources();
                        i = 2132018093;
                        objArrA1a = new Object[iA0Q];
                        objValueOf = arrayListA0v.get(0);
                    } else if (size != 2) {
                        int size2 = arrayListA0v.size() - iA0Q;
                        resources = context.getResources();
                        i = 2132018091;
                        objArrA1a = AnonymousClass001.A1a(arrayListA0v.get(size2), size2);
                        charSequenceA0K = resources.getString(i, objArrA1a);
                        C24750yX.A0F(charSequenceA0K);
                        c26uA01.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61682qx.A00(null, num, 0, C18O.A05(EnumC45451zD.A09)), num2, 0, C18O.A05(EnumC45451zD.A07)), null, enumC49722Gy, C29V.A0B, null, C29T.A0A, migColorSchemeA0m, null, charSequenceA0K, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, iA0Q, false, iA0Q, false, false, false, false));
                        z = true;
                    } else {
                        resources = context.getResources();
                        i = 2132018094;
                        objArrA1a = new Object[iA0Q];
                        objValueOf = arrayListA0v.get(iA0Q);
                    }
                }
                objArrA1a[0] = objValueOf;
                charSequenceA0K = resources.getString(i, objArrA1a);
                C24750yX.A0F(charSequenceA0K);
                c26uA01.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61682qx.A00(null, num, 0, C18O.A05(EnumC45451zD.A09)), num2, 0, C18O.A05(EnumC45451zD.A07)), null, enumC49722Gy, C29V.A0B, null, C29T.A0A, migColorSchemeA0m, null, charSequenceA0K, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, iA0Q, false, iA0Q, false, false, false, false));
                z = true;
            }
            if (!z3 || groupPollingInfoProperties.A06) {
                ImmutableList immutableList2 = groupPollingInfoProperties.A01;
                int size3 = immutableList2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    C200559f1 c200559f12 = (C200559f1) immutableList2.get(i3);
                    C24750yX.A0F(c200559f12);
                    int i4 = aec.A00.A00;
                    C58H c58hA05 = C58G.A05(c41681s6);
                    String str3 = c200559f12.A04;
                    C24750yX.A0B(str3);
                    ImmutableList.m410of();
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    String str4 = c200559f12.A04;
                    C2N6.A07(str4, "optionId");
                    String str5 = c200559f12.A05;
                    C2N6.A07(str5, "optionText");
                    String str6 = c200559f12.A02;
                    ImmutableList immutableList3 = c200559f12.A01;
                    C2N6.A07(immutableList3, "voterIds");
                    PollingPublishedOption pollingPublishedOption = new PollingPublishedOption(immutableList3, immutableListM410of, str6, str4, str5, c200559f12.A00, false, false);
                    C58O c58o = new C58O();
                    c58o.A03 = str3;
                    c58o.A00 = i4;
                    c58o.A01 = interfaceC187048r6;
                    c58o.A02 = pollingPublishedOption;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c58hA05.A2P(c58o);
                    c26uA01.A2O(c58hA05);
                }
                if (!z3) {
                    int size4 = groupPollingInfoProperties.A00 - groupPollingInfoProperties.A01.size();
                    C1GB c2h1 = null;
                    if (size4 > 0) {
                        String quantityString = context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f12000a, size4, AnonymousClass001.A1Z(size4));
                        C29T c29t2 = C29T.A04;
                        C29V c29v2 = C29V.A0B;
                        if (!z3) {
                            c28u = C28u.FLEX_START;
                        }
                        c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, interfaceC90634Ku, null, AbstractC165637oT.A0O(C61692qy.A01(null, C0RG.A00, c28u, iA0Q), num2, z3 ? AbstractC165607oQ.A02(enumC45451zD) : 0.0f, 0), null, enumC49722Gy, c29v2, null, c29t2, migColorSchemeA0m, null, quantityString, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, iA0Q, false, iA0Q, false, false, false, false);
                    }
                    c26uA01.A2P(c2h1);
                    if (capabilities.A00(36)) {
                        if (!z3) {
                            int i5 = groupPollingInfoProperties.A06 ? 2132018089 : 2132018099;
                            C6GF c6gfA05 = C6GE.A05(c41681s6);
                            c6gfA05.A2P(fbUserSession);
                            C6GE c6ge = c6gfA05.A01;
                            c6ge.A05 = ((AbstractC88894Cm) c6gfA05).A02.A0C(i5);
                            c6gfA05.A02.set(2);
                            AbstractC165617oR.A1F(c6gfA05, EnumC45451zD.A04);
                            c6gfA05.A2Q(migColorSchemeA0m);
                            c6ge.A07 = z2;
                            c6gfA05.A1a(c41681s6.A0G(C9P7.class, "PollAdminMessagePreviewComponent", new Object[]{groupPollingInfoProperties.A02, EnumC198449Za.POLL_XMA_VOTE_BUTTON}, 290377824));
                            c26uA01.A2O(c6gfA05);
                        } else if (!groupPollingInfoProperties.A06 || groupPollingInfoProperties.A00 != groupPollingInfoProperties.A01.size()) {
                            if (!groupPollingInfoProperties.A06) {
                            }
                        }
                    }
                    c26uA01.A1t(anonymousClass277, 14.0f);
                    return c26uA01.A00;
                }
            } else {
                ImmutableList immutableList4 = groupPollingInfoProperties.A01;
                ArrayList arrayListA0u = AnonymousClass001.A0u(immutableList4.size());
                C4GG c4ggA0e = C18N.A0e(immutableList4);
                while (c4ggA0e.hasNext()) {
                    String str7 = ((C200559f1) c4ggA0e.next()).A02;
                    if (str7 != null) {
                        arrayListA0u.add(C18N.A0a(str7));
                    }
                }
                int i6 = groupPollingInfoProperties.A00;
                C56842ge c56842geA0m = AbstractC165607oQ.A0m(fbUserSession, c41681s6);
                c56842geA0m.A2R(52.0f);
                c56842geA0m.A1o(c28u);
                c56842geA0m.A01.A00 = i6;
                AbstractC93744aC.A1E(c56842geA0m, z ? enumC45451zD : EnumC45451zD.A03);
                AbstractC186978qw.A03(c56842geA0m, arrayListA0u);
                c56842geA0m.A2U(interfaceC187048r6.B0P());
                c26uA01.A2O(c56842geA0m);
            }
            if (groupPollingInfoProperties.A06) {
            }
            if (capabilities.A00(36)) {
            }
            c26uA01.A1t(anonymousClass277, 14.0f);
            return c26uA01.A00;
        }
        LinkedHashMap linkedHashMapA0B = groupPollingInfoProperties.A0B();
        C45761zk c45761zk = (C45761zk) c271818cA00.get();
        MigColorScheme migColorSchemeA0m2 = AbstractC93734aB.A0m(interfaceC187048r6);
        C24750yX.A0G(c45761zk, 3);
        C9OA c9oa = new C9OA();
        c9oa.A00 = fbUserSession;
        c9oa.A02 = migColorSchemeA0m2;
        c9oa.A01 = c45761zk;
        c9oa.A03 = linkedHashMapA0B;
        c9oa.A04 = iA0Q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA01.A2P(c9oa);
        c26uA01.A2R(c28u);
        c26uA01.A1a(c41681s6.A0G(C9P7.class, "PollAdminMessagePreviewComponent", new Object[]{groupPollingInfoProperties.A02, EnumC198449Za.POLL_XMA_CARD_BACKGROUND}, 290377824));
        C26T c26t = c26uA01.A00;
        C181488gO c181488gO = aec.A00;
        if (!c181488gO.A04.A02("reactionEnabled") && !C18N.A1X(AbstractC93744aC.A0L(((C8Ya) c271918dA00.get()).A00), 36311079451167401L)) {
            return c26t;
        }
        C178498aH c178498aHA06 = C178498aH.A06(fbUserSession, c26t, c41681s6, c181488gO);
        c178498aHA06.A2R(interfaceC22326Ajn);
        c178498aHA06.A01.A04 = new AEB(c41681s6, groupPollingInfoProperties, interfaceC21988Adl, aec);
        C178488aG c178488aGA2N = c178498aHA06.A2N();
        C24750yX.A0F(c178488aGA2N);
        return c178488aGA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A00, this.A05, this.A04, this.A03, this.A02, Boolean.valueOf(this.A07), this.A01};
    }
}
