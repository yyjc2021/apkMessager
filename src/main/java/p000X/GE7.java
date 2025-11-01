package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.analytics.search.perf.events.common.SearchResultClick;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GE7 {
    public Context A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C29T A09;
    public C6VF A0A;
    public C30417EMf A0B;
    public GLF A0C;
    public FZs A0D;
    public HQF A0E;
    public F3I A0F;
    public F3J A0G;
    public EWF A0H;
    public InterfaceC36401HRb A0I;

    public static void A00(ThreadKey threadKey, ThreadSummary threadSummary, C30417EMf c30417EMf, C27650CzL c27650CzL) {
        c27650CzL.A00 = threadKey.A0w();
        EMC emc = c30417EMf.A04;
        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
        C24750yX.A0D(c53292Zf);
        c27650CzL.A01(EMC.A05(emc, c53292Zf, EMC.A03(threadSummary, emc)));
        InterfaceC162287iU interfaceC162287iUA0B = emc.A0B(threadSummary);
        Preconditions.checkNotNull(interfaceC162287iUA0B);
        c27650CzL.A01 = interfaceC162287iUA0B;
    }

    public C1H4 A01(C41681s6 c41681s6, Boolean bool, Integer num, Integer num2) {
        EFW efwA0p = AbstractC165627oS.A0p();
        Context context = c41681s6.A0C;
        AbstractC30254EFd abstractC30254EFdA01 = efwA0p.A01(context, new GaD(20, this, num, num2), (MigColorScheme) AbstractC272018e.A07(this.A00, 66203), C0RG.A00);
        Context context2 = this.A00;
        boolean zA0V = C24750yX.A0V(num, context2);
        Integer num3 = C0RG.A01;
        String strA0v = AbstractC22353AkE.A0v(context2, num == num3 ? 2132033842 : 2132034876);
        C24750yX.A0G(strA0v, zA0V ? 1 : 0);
        C0DK c0dkA0H = AbstractC165637oT.A0H(context2);
        AbstractC165617oR.A15(c0dkA0H, strA0v, abstractC30254EFdA01, 33);
        SpannableString spannableStringA00 = c0dkA0H.A00();
        if (num != num3 || !bool.booleanValue()) {
            FbUserSession fbUserSession = this.A02;
            Context context3 = this.A00;
            C24750yX.A0G(context3, zA0V ? 1 : 0);
            return new C24999Boq(null, fbUserSession, (MigColorScheme) AbstractC272018e.A07(this.A00, 66203), spannableStringA00, AbstractC22353AkE.A0v(context3, num == num3 ? 2132033843 : 2132034877));
        }
        C0DK c0dk = new C0DK(context.getResources());
        c0dk.A03(context.getResources().getString(2132033844));
        c0dk.A03(spannableStringA00);
        c0dk.A07("restore-now", "");
        return new C24956Bo9(null, this.A02, (MigColorScheme) AbstractC272018e.A07(this.A00, 66203), c0dk.A00());
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x018b, code lost:
    
        if (r0 != null) goto L116;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC163557ke A02(C41681s6 c41681s6, final ThreadSummary threadSummary, final MessageSearchMessageModel messageSearchMessageModel, final Integer num, final String str) throws Resources.NotFoundException {
        Uri uriA04;
        C6VF c6vf;
        C31752Erz c31752Erz;
        C30417EMf c30417EMf;
        boolean z;
        EnumC51172Oe enumC51172OeA05;
        AnonymousClass573 anonymousClass573A05;
        InterfaceC162287iU interfaceC162287iUA00;
        C51332Ox c51332OxA0K;
        C06D.A02(threadSummary);
        String str2 = messageSearchMessageModel.A0C;
        if (str2 == null) {
            str2 = "";
        }
        UserKey userKeyA0a = C18N.A0a(str2);
        String strA0u = messageSearchMessageModel.A0I ? AbstractC165617oR.A0u(c41681s6, messageSearchMessageModel.A0D, 2132032882) : messageSearchMessageModel.A0D;
        String str3 = messageSearchMessageModel.A0A;
        String str4 = messageSearchMessageModel.A0B;
        if (str3 != null) {
            uriA04 = C0C4.A04(str3);
        } else if (str4 != null) {
            uriA04 = C0C4.A04(str4);
        } else {
            uriA04 = null;
            String str5 = messageSearchMessageModel.A08;
            final ImmutableList immutableList = messageSearchMessageModel.A03;
            String str6 = str5;
            if (!messageSearchMessageModel.A0I) {
                SpannableString spannableString = new SpannableString(AbstractC165607oQ.A09(c41681s6).getString(2132019296));
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                str6 = spannableString;
            } else if (immutableList != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str5);
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    MessageSearchMatchRangesModel messageSearchMatchRangesModel = (MessageSearchMatchRangesModel) it.next();
                    try {
                        String string = str5.toString();
                        Charset charset = StandardCharsets.UTF_8;
                        byte[] bytes = string.getBytes(charset);
                        int i = messageSearchMatchRangesModel.A01;
                        int length = new String(bytes, 0, i, charset).length();
                        int length2 = new String(bytes, i, messageSearchMatchRangesModel.A00, charset).length() + length;
                        spannableStringBuilder.setSpan(new StyleSpan(C2I4.A02.A00(c41681s6.A0C).getStyle()), length, length2, 33);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(ECH.A0V(this.A00).B7S()), length, length2, 33);
                    } catch (IndexOutOfBoundsException unused) {
                    }
                }
                str6 = spannableStringBuilder;
            }
            C2VJ c2vj = (C2VJ) this.A04.get();
            long j = messageSearchMessageModel.A00;
            String strA03 = c2vj.A03(j * 1000);
            c6vf = this.A0A;
            if (c6vf == null && c6vf.A01 == null) {
                c31752Erz = new C31752Erz(threadSummary, C0RG.A01, null, null, Long.valueOf(j), messageSearchMessageModel.A09, str);
                c6vf.A03(c31752Erz);
            } else {
                c31752Erz = null;
            }
            c30417EMf = this.A0B;
            if (((FbUserSessionImpl) this.A02).A00.equals(userKeyA0a.f3830id)) {
                z = threadSummary.A0i.A13();
            }
            C24750yX.A0G(str6, 4);
            C27650CzL c27650CzL = new C27650CzL();
            c27650CzL.A03(c30417EMf.A05);
            c27650CzL.A00 = AbstractC165607oQ.A06(str6);
            EMC emc = c30417EMf.A04;
            C53292Zf c53292Zf = AbstractC53282Ze.A0A;
            C24750yX.A0D(c53292Zf);
            EMC.A08(emc);
            boolean zA1X = C18N.A1X(C1CO.A08(), 36313403027365016L);
            C36571hz c36571hz = (C36571hz) C273418w.A0D(emc.A0F);
            if (uriA04 != null) {
                if (zA1X) {
                    C51282Os c51282Os = (C51282Os) C273418w.A0D(emc.A0G);
                    boolean z2 = !emc.A00;
                    EMC.A08(emc);
                    c51332OxA0K = c36571hz.A0L(userKeyA0a, c51282Os.A05(userKeyA0a, C18N.A08(C1CO.A08(), 36594878004267531L), z2, true));
                } else {
                    c51332OxA0K = c36571hz.A0K(userKeyA0a);
                }
                C24750yX.A0F(c51332OxA0K);
                anonymousClass573A05 = EMC.A05(emc, c53292Zf, c51332OxA0K);
            } else {
                if (zA1X) {
                    C51282Os c51282Os2 = (C51282Os) C273418w.A0D(emc.A0G);
                    boolean z3 = !emc.A00;
                    EMC.A08(emc);
                    enumC51172OeA05 = c51282Os2.A05(userKeyA0a, C18N.A08(C1CO.A08(), 36594878004267531L), z3, true);
                } else {
                    enumC51172OeA05 = ((C51282Os) c36571hz.A0B.get()).A05(userKeyA0a, 0, false, true);
                }
                C51162Od c51162Od = new C51162Od();
                c51162Od.A07 = ImmutableList.m411of((Object) userKeyA0a);
                c51162Od.A01(enumC51172OeA05);
                c51162Od.A01 = uriA04;
                C51332Ox c51332OxA00 = c51162Od.A00();
                C24750yX.A0F(c51332OxA00);
                anonymousClass573A05 = EMC.A05(emc, c53292Zf, c51332OxA00);
            }
            c27650CzL.A01(anonymousClass573A05);
            if (strA0u != null || AbstractC18130li.A0Q(strA0u)) {
                strA0u = C18N.A0t(c30417EMf.A00, 2132026132);
            }
            if (!z) {
                C1083956z c1083956zA00 = AbstractC1083856y.A00(strA0u);
                Drawable drawableA00 = EMC.A00(emc);
                int iA00 = EnumC45451zD.A09.A00();
                String string2 = EMC.A06(emc).getString(2132034506);
                if (c1083956zA00 != null) {
                    interfaceC162287iUA00 = new C5DU(drawableA00, c1083956zA00, string2, 20.0f, 20.0f, iA00);
                    c27650CzL.A01 = interfaceC162287iUA00;
                    c27650CzL.A03 = C7UQ.A00(C29V.A0B, C29T.A04, str6, strA03, 3, false);
                    final C31752Erz c31752Erz2 = c31752Erz;
                    c27650CzL.A05 = new UBW() { // from class: X.Guv
                        @Override // p000X.UBW
                        public final void onClick(View view) {
                            GE7 ge7 = this;
                            ThreadSummary threadSummary2 = threadSummary;
                            Integer num2 = num;
                            MessageSearchMessageModel messageSearchMessageModel2 = messageSearchMessageModel;
                            String str7 = str;
                            ImmutableList immutableList2 = immutableList;
                            C31752Erz c31752Erz3 = c31752Erz2;
                            ge7.A05.get();
                            ThreadKey threadKey = threadSummary2.A0i;
                            Integer num3 = C0RG.A0C;
                            String str8 = messageSearchMessageModel2.A09;
                            Boolean bool = messageSearchMessageModel2.A04;
                            C144996pk.A00(new SearchResultClick(threadKey, bool, Boolean.valueOf(threadSummary2.A2L), num3, num2, str8, ((C126125wc) ge7.A06.get()).A00.A0R()));
                            if (!threadKey.A15() || bool.booleanValue()) {
                                ge7.A04(threadSummary2, str7);
                            }
                            ge7.A0C.A01(threadSummary2, immutableList2, messageSearchMessageModel2.A05, str7, str8, false);
                            C5TV c5tv = (C5TV) C1C7.A04(ge7.A02, 49281);
                            C113275Td c113275Td = c5tv.A0G;
                            if (c113275Td.A03) {
                                ECF.A0f(ge7.A08).A04(threadSummary2);
                                C51b c51bA01 = C1070551c.A01(threadSummary2);
                                ImmutableList immutableList3 = threadSummary2.A1B;
                                ImmutableList.Builder builder = ImmutableList.builder();
                                C4GG it2 = immutableList3.iterator();
                                while (it2.hasNext()) {
                                    String strA11 = ECI.A11(it2);
                                    if (strA11 != null) {
                                        builder.add((Object) strA11);
                                    }
                                }
                                ImmutableList immutableListBuild = builder.build();
                                if (c113275Td.A02 != null) {
                                    ((EFF) c5tv.A0F.get()).A03(c51bA01, immutableListBuild, null);
                                }
                                c5tv.A07();
                            }
                            C6VF c6vf2 = ge7.A0A;
                            if (c6vf2 != null) {
                                if (c31752Erz3 == null) {
                                    if (c6vf2.A01 == null) {
                                        return;
                                    } else {
                                        c31752Erz3 = new C31752Erz(threadSummary2, C0RG.A01, null, null, null, null, str7);
                                    }
                                }
                                c6vf2.A04(c31752Erz3);
                            }
                        }
                    };
                    return c27650CzL.A00();
                }
                throw AnonymousClass001.A0O();
            }
            interfaceC162287iUA00 = AbstractC1083856y.A00(strA0u);
        }
        String str52 = messageSearchMessageModel.A08;
        final ImmutableList immutableList2 = messageSearchMessageModel.A03;
        String str62 = str52;
        if (!messageSearchMessageModel.A0I) {
        }
        C2VJ c2vj2 = (C2VJ) this.A04.get();
        long j2 = messageSearchMessageModel.A00;
        String strA032 = c2vj2.A03(j2 * 1000);
        c6vf = this.A0A;
        if (c6vf == null) {
            c31752Erz = null;
        }
        c30417EMf = this.A0B;
        if (((FbUserSessionImpl) this.A02).A00.equals(userKeyA0a.f3830id)) {
        }
        C24750yX.A0G(str62, 4);
        C27650CzL c27650CzL2 = new C27650CzL();
        c27650CzL2.A03(c30417EMf.A05);
        c27650CzL2.A00 = AbstractC165607oQ.A06(str62);
        EMC emc2 = c30417EMf.A04;
        C53292Zf c53292Zf2 = AbstractC53282Ze.A0A;
        C24750yX.A0D(c53292Zf2);
        EMC.A08(emc2);
        boolean zA1X2 = C18N.A1X(C1CO.A08(), 36313403027365016L);
        C36571hz c36571hz2 = (C36571hz) C273418w.A0D(emc2.A0F);
        if (uriA04 != null) {
        }
        c27650CzL2.A01(anonymousClass573A05);
        if (strA0u != null) {
            strA0u = C18N.A0t(c30417EMf.A00, 2132026132);
        }
        if (!z) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d1  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v2, types: [X.0DK] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AnonymousClass575 A03(C44811xz c44811xz, final MessageSearchThreadModel messageSearchThreadModel, final Integer num, final String str, final int i) {
        C27650CzL c27650CzL;
        InterfaceC162297iV interfaceC162297iVA00;
        boolean z = (messageSearchThreadModel.A00 != 1 || AbstractC29281Ij.A09(messageSearchThreadModel.A09) || messageSearchThreadModel.A04 == null || messageSearchThreadModel.A0B == null) ? false : true;
        C30417EMf c30417EMf = this.A0B;
        if (z) {
            Context context = c30417EMf.A00;
            C2VJ c2vj = (C2VJ) AbstractC93744aC.A0c(context, 1, 68519);
            String str2 = messageSearchThreadModel.A09;
            ImmutableList immutableList = messageSearchThreadModel.A04;
            MigColorScheme migColorScheme = c30417EMf.A05;
            ?? spannableStringBuilder = str2;
            if (str2 == null) {
                spannableStringBuilder = "";
            } else if (immutableList != null) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    ECJ.A0r(context, spannableStringBuilder, migColorScheme, c4ggA0e);
                }
            }
            FbUserSession fbUserSession = c30417EMf.A01;
            ThreadSummary threadSummary = messageSearchThreadModel.A02;
            ThreadKey threadKey = threadSummary.A0i;
            String str3 = messageSearchThreadModel.A0B;
            String string = messageSearchThreadModel.A0D;
            String str4 = messageSearchThreadModel.A0C;
            if (threadKey == null) {
                string = null;
            } else {
                boolean zA1Z = AbstractC22355AkG.A1Z(fbUserSession, str3);
                if (ThreadKey.A0q(threadKey)) {
                    string = !zA1Z ? "" : context.getResources().getString(2132025952);
                } else if (!zA1Z) {
                    if (string == null || string.length() == 0) {
                        string = str4;
                    }
                }
            }
            if (string != null && string.length() != 0) {
                ?? A0H = AbstractC165637oT.A0H(c30417EMf.A00);
                A0H.A02(2132025953);
                A0H.A07("%1$s", string);
                A0H.A04(spannableStringBuilder, "%2$s", new Object[0], 33);
                spannableStringBuilder = A0H.A00();
            }
            String strA03 = c2vj.A03(messageSearchThreadModel.A01 * 1000);
            c27650CzL = new C27650CzL();
            c27650CzL.A03(migColorScheme);
            A00(threadKey, threadSummary, c30417EMf, c27650CzL);
            C24750yX.A0G(spannableStringBuilder, 0);
            interfaceC162297iVA00 = C7UQ.A00(C29V.A0B, C29T.A04, spannableStringBuilder, strA03, 1, false);
        } else {
            ThreadSummary threadSummary2 = messageSearchThreadModel.A02;
            int i2 = messageSearchThreadModel.A00;
            C24750yX.A0G(threadSummary2, 0);
            c27650CzL = new C27650CzL();
            c27650CzL.A03(c30417EMf.A05);
            A00(threadSummary2.A0i, threadSummary2, c30417EMf, c27650CzL);
            String strA0r = AbstractC22360AkL.A0r(c30417EMf.A00.getResources(), i2, R.plurals._name_removed__res_0x7f12007f);
            C24750yX.A0C(strA0r);
            interfaceC162297iVA00 = AnonymousClass570.A00(strA0r);
        }
        c27650CzL.A03 = interfaceC162297iVA00;
        c27650CzL.A05 = new UBW() { // from class: X.Guk
            @Override // p000X.UBW
            public final void onClick(View view) {
                GE7 ge7 = this;
                String str5 = str;
                MessageSearchThreadModel messageSearchThreadModel2 = messageSearchThreadModel;
                int i3 = i;
                Integer num2 = num;
                if (str5 == null) {
                    str5 = "";
                }
                C6VF c6vf = ge7.A0A;
                if (c6vf != null) {
                    c6vf.A05(messageSearchThreadModel2.A02);
                }
                ge7.A05(messageSearchThreadModel2, str5);
                C5TV c5tv = (C5TV) C1C7.A04(ge7.A02, 49281);
                C1072752b c1072752bA0f = ECF.A0f(ge7.A08);
                ThreadSummary threadSummary3 = messageSearchThreadModel2.A02;
                boolean zA04 = c1072752bA0f.A04(threadSummary3);
                C113275Td c113275Td = c5tv.A0G;
                if (c113275Td.A03) {
                    String str6 = c113275Td.A04 ? "message_search_see_more" : "message_search";
                    C51b c51b = messageSearchThreadModel2.A03;
                    String strA0g = C18O.A0g(threadSummary3.A0i);
                    ELV elv = new ELV(str6);
                    ImmutableList immutableList2 = threadSummary3.A1B;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG it = immutableList2.iterator();
                    while (it.hasNext()) {
                        String strA11 = ECI.A11(it);
                        if (strA11 != null) {
                            builder.add((Object) strA11);
                        }
                    }
                    ImmutableList immutableListBuild = builder.build();
                    if (c113275Td.A02 != null) {
                        ((C5UK) c5tv.A0E.get()).A0B(null, c5tv.A09, null, null, c51b, null, elv, null, null, immutableListBuild, C0RG.A00, null, null, strA0g, str5, AbstractC93724aA.A00(1451), null, null, null, null, i3, i3, c5tv.A00, 0, zA04, false, false);
                        ((EFF) c5tv.A0F.get()).A03(c51b, immutableListBuild, null);
                    }
                }
                int i4 = messageSearchThreadModel2.A00;
                if (i4 != 1) {
                    ge7.A0C.A02(threadSummary3, str5, i4);
                    if (c113275Td.A04 && ECF.A0u(ge7.A07).A0C(ge7.A02)) {
                        c5tv.A07();
                        return;
                    }
                    return;
                }
                String str7 = messageSearchThreadModel2.A0A;
                Long l = messageSearchThreadModel2.A07;
                ImmutableList immutableList3 = messageSearchThreadModel2.A04;
                ThreadKey threadKey2 = threadSummary3.A0i;
                if (!threadKey2.A15() || str7 == null || l == null || immutableList3 == null) {
                    FZs fZs = ge7.A0D;
                    C24750yX.A0G(num2, 2);
                    C34703Gdv c34703Gdv = fZs.A02;
                    c34703Gdv.A01 = new C34693Gdl(threadSummary3, fZs, num2, str5);
                    c34703Gdv.A00(new G4B(str5, 1, C18O.A0g(threadKey2), null, true));
                } else {
                    ge7.A05.get();
                    C144996pk.A00(new SearchResultClick(threadKey2, null, Boolean.valueOf(threadSummary3.A2L), C0RG.A0C, num2, str7, ((C126125wc) ge7.A06.get()).A00.A0R()));
                    ge7.A0C.A01(threadSummary3, immutableList3, l, str5, str7, false);
                }
                if (c113275Td.A03) {
                    c5tv.A07();
                }
                if (c6vf == null || c6vf.A01 == null) {
                    return;
                }
                c6vf.A04(new C31752Erz(threadSummary3, C0RG.A00, null, null, null, null, str5));
            }
        };
        InterfaceC163557ke interfaceC163557keA00 = c27650CzL.A00();
        FbUserSession fbUserSession2 = this.A02;
        C5EG c5eg = new C5EG(interfaceC163557keA00, H7P.A00, messageSearchThreadModel);
        AnonymousClass575 anonymousClass575 = new AnonymousClass575(interfaceC163557keA00, c5eg);
        C5E8 c5e8A00 = C5E8.A01.A00(fbUserSession2, c44811xz, c5eg);
        return c5e8A00 == null ? anonymousClass575 : new AnonymousClass575(anonymousClass575, c5e8A00);
    }

    public void A04(ThreadSummary threadSummary, String str) {
        HQF hqf;
        C6VF c6vf = this.A0A;
        if (c6vf == null || (hqf = this.A0E) == null || c6vf.A01 == null) {
            return;
        }
        ImmutableList immutableListBkr = this.A0F.Bkr(hqf.Asg());
        new ArrayList(immutableListBkr.size());
        C4GG it = immutableListBkr.iterator();
        while (it.hasNext()) {
            C32855FdS c32855FdS = (C32855FdS) it.next();
            c6vf.A03(new C31752Erz(threadSummary, C0RG.A01, null, null, Long.valueOf(c32855FdS.A00), c32855FdS.A01, str));
        }
    }

    public void A05(MessageSearchThreadModel messageSearchThreadModel, String str) {
        EWF ewf = this.A0H;
        if (ewf != null) {
            ewf.A1X();
            ImmutableList immutableListBkr = this.A0G.Bkr(this.A0H.A1X());
            if (immutableListBkr.isEmpty()) {
                return;
            }
            C5TV c5tv = (C5TV) C1C7.A04(this.A02, 49281);
            if (c5tv.A0G.A03) {
                ELV elv = new ELV("message_search");
                C5UK c5uk = (C5UK) c5tv.A0E.get();
                FbUserSession fbUserSession = c5tv.A09;
                if (c5uk.A04 == null) {
                    c5uk.A04 = fbUserSession;
                }
                C1072752b c1072752b = (C1072752b) C1C7.A03(c5uk.A05, fbUserSession, 49244);
                C4GG it = immutableListBkr.iterator();
                while (it.hasNext()) {
                    C32897FeH c32897FeH = (C32897FeH) it.next();
                    ThreadSummary threadSummary = c32897FeH.A01;
                    c1072752b.A04(threadSummary);
                    String strA0g = messageSearchThreadModel != null ? C18O.A0g(messageSearchThreadModel.A02.A0i) : null;
                    ThreadKey threadKey = threadSummary.A0i;
                    String strA0g2 = C18O.A0g(threadKey);
                    C51b c51bA01 = C1070551c.A01(threadSummary);
                    String str2 = (threadKey.A15() ? C0RG.A0C : C0RG.A00).intValue() != 0 ? "ARMADILLO" : "OPEN";
                    Integer num = c32897FeH.A02;
                    C5UK.A09(c5uk, null, ClientDataSourceIdentifier.A0i, c51bA01, null, elv, elv, null, null, null, null, str, strA0g, strA0g2, str2, null, null, null, null, null, num == null ? 0 : num.intValue(), num == null ? 0 : num.intValue(), 0, false, false, true);
                }
            }
            C6VF c6vf = this.A0A;
            if (c6vf == null || c6vf.A01 == null) {
                return;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(immutableListBkr.size());
            C4GG it2 = immutableListBkr.iterator();
            while (it2.hasNext()) {
                C32897FeH c32897FeH2 = (C32897FeH) it2.next();
                arrayListA0u.add(new C31752Erz(c32897FeH2.A01, C0RG.A00, null, null, null, c32897FeH2.A03, str));
            }
            Iterator it3 = arrayListA0u.iterator();
            while (it3.hasNext()) {
                C31752Erz c31752Erz = (C31752Erz) it3.next();
                String str3 = c31752Erz.A05;
                if (str3 != null) {
                    c6vf.A05.put(str3, c31752Erz);
                }
            }
        }
    }
}
