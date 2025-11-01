package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.page.customcommand.AiPageCustomCommand;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.composer.triggers.mentions.MentionsSearchResultsView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.6cY */
/* loaded from: classes4.dex */
public final class C137606cY {
    public int A00;
    public int A01;
    public Context A02;
    public C0X0 A03;
    public FbUserSession A04;
    public C137776cp A05;
    public C866241k A06;
    public C180208df A07;
    public EBB A08;
    public C137666ce A09;
    public C137696ch A0A;
    public C137756cn A0B;
    public InterfaceC187048r6 A0C;
    public C137726ck A0D;
    public C137726ck A0E;
    public C137726ck A0F;
    public ThreadKey A0G;
    public ThreadSummary A0H;
    public ThreadViewColorScheme A0I;
    public C113475Ty A0J;
    public C43961wV A0K;
    public C4LW A0N;
    public ListenableFuture A0O;
    public String A0P;
    public String A0Q;
    public BreakIterator A0R;
    public List A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public final AbstractC90674Kz A0g;
    public static final C865641e A0l = C865641e.A02(16.0d, 2.0d);
    public static final Pattern A0m = Pattern.compile("(\\@+)([^\\s]+)*");
    public static final Pattern A0o = Pattern.compile("(\\/+)([^\\s]+)*");
    public static final Pattern A0p = Pattern.compile("(\\s+)(\\/+)([^\\s]+)*");
    public static final Pattern A0n = Pattern.compile("([^\\s]+$)");
    public Capabilities A0L = AbstractC137616cZ.A00;
    public final Object A0k = new Object();
    public ImmutableList A0M = ImmutableList.m410of();
    public final C0M4 A0X = new C271818c(16424);
    public final C0M4 A0d = new C271818c(16398);
    public final C0M4 A0Z = new C271818c(16406);
    public final C113465Tw A0f = (C113465Tw) AbstractC272018e.A05(49282);
    public final C137626ca A0e = (C137626ca) C272118f.A01(68000);
    public final C137636cb A0i = (C137636cb) AbstractC272018e.A05(67998);
    public final C137646cc A0j = (C137646cc) AbstractC272018e.A05(67999);
    public final C1D3 A0W = (C1D3) C272118f.A01(16469);
    public final C0M4 A0a = new C271918d(67878);
    public final C0M4 A0b = new C271818c(101072);
    public final C0M4 A0h = new C271918d(65903);
    public final C0M4 A0c = new C271918d(147550);
    public final C0M4 A0Y = new C271918d(67858);

    public C137606cY(AbstractC90674Kz abstractC90674Kz) {
        this.A0g = abstractC90674Kz;
    }

    @NeverInline
    public static int A00(C137606cY c137606cY, String str) {
        int iLast;
        synchronized (c137606cY.A0k) {
            c137606cY.A0R.setText(str);
            iLast = c137606cY.A0R.last();
        }
        return iLast;
    }

    @NeverInline
    public static C37509Hs4 A01(C137606cY c137606cY) {
        C37509Hs4 c37509Hs4 = ((MentionsSearchResultsView) c137606cY.A0K.A01()).A00;
        Preconditions.checkNotNull(c37509Hs4);
        return c37509Hs4;
    }

    public static ImmutableList.Builder A02(C137606cY c137606cY, C137726ck c137726ck, String str, Locale locale) {
        ImmutableList.Builder builder = ImmutableList.builder();
        int selectionStart = c137606cY.A06.A02.getSelectionStart() - str.length();
        EnumC39796Iv3 enumC39796Iv3A00 = AbstractC157967ay.A00(str);
        C24750yX.A0G(enumC39796Iv3A00, 1);
        if (enumC39796Iv3A00 != EnumC39796Iv3.A03) {
            str = AbstractC93734aB.A18(str, 1);
        }
        c137726ck.A00.A00.A6h(new IFF(enumC39796Iv3A00, str, locale, selectionStart), builder);
        return builder;
    }

    private Integer A03(CharSequence charSequence) {
        String strA0E;
        if (charSequence == null || (strA0E = A0E(charSequence.toString())) == null) {
            return null;
        }
        if (strA0E.indexOf(64) >= 0) {
            return C0RG.A00;
        }
        if (strA0E.indexOf(47) >= 0) {
            return C0RG.A01;
        }
        int iA00 = A00(this, strA0E);
        if (iA00 < 3) {
            return null;
        }
        if (Character.isUpperCase(strA0E.codePointAt(0)) || iA00 >= 4) {
            return C0RG.A0C;
        }
        return null;
    }

    public static String A04(C137606cY c137606cY, String str) {
        EnumC39796Iv3 enumC39796Iv3A00 = AbstractC157967ay.A00(str.toLowerCase(c137606cY.A0W.A04()));
        C24750yX.A0G(enumC39796Iv3A00, 0);
        int iOrdinal = enumC39796Iv3A00.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? "name text entry" : "/ text entry" : "@ text entry";
    }

    public static List A05(C137606cY c137606cY, ThreadKey threadKey) {
        List<AiPageCustomCommand> listA00 = C866941r.A00((C866941r) C1C7.A04(c137606cY.A04, 82269), C18O.A0g(threadKey), true);
        if (listA00 == null) {
            return null;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA00);
        for (AiPageCustomCommand aiPageCustomCommand : listA00) {
            String str = aiPageCustomCommand.A04;
            String str2 = aiPageCustomCommand.A03;
            Integer num = C0RG.A03;
            ImmutableList immutableListM412of = ImmutableList.m412of((Object) EnumC39796Iv3.A05, (Object) EnumC39796Iv3.A03);
            C24750yX.A0C(immutableListM412of);
            String strValueOf = String.valueOf(aiPageCustomCommand.A01);
            Integer num2 = C0RG.A1O;
            boolean z = aiPageCustomCommand.A06;
            C18O.A1L(str, 1, num);
            C24750yX.A0G(num2, 7);
            C7L5 c7l5 = new C7L5();
            c7l5.A08 = str;
            c7l5.A07 = str2;
            c7l5.A03 = num;
            c7l5.A01 = immutableListM412of;
            c7l5.A05 = str;
            c7l5.A06 = strValueOf;
            c7l5.A04 = num2;
            c7l5.A09 = z;
            c7l5.A02 = null;
            c7l5.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(c7l5);
        }
        return arrayListA1R;
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(AbstractC40273J7s abstractC40273J7s, C137606cY c137606cY) {
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        String str;
        String str2;
        InterfaceC162337iZ interfaceC162337iZ;
        int iA0C;
        String strA0N;
        String str3;
        Integer num;
        String strA00;
        String strA0p = AbstractC93754aD.A0p(c137606cY);
        int iA0D = c137606cY.A0D(strA0p);
        if (iA0D >= 0 || (abstractC40273J7s instanceof C7L5)) {
            synchronized (c137606cY) {
                threadSummary = c137606cY.A0H;
                threadKey = c137606cY.A0G;
            }
            if (threadKey != null) {
                C8Ug c8Ug = (C8Ug) C1C7.A04(c137606cY.A04, 67976);
                boolean zA03 = C5T5.A03(threadSummary);
                InterfaceC12540aG interfaceC12540aGA03 = C273418w.A03(c8Ug.A00);
                String strA002 = C18M.A00(1858);
                C1OD c1od = C1OD.A02;
                C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aGA03, c1od, strA002);
                if (c62112rgA00.isSampled()) {
                    c62112rgA00.A5N("is_xac_thread", Boolean.valueOf(zA03));
                    c62112rgA00.A5N("is_group_thread", Boolean.valueOf(threadKey.A1L()));
                    C152907Db c152907Db = new C152907Db();
                    AbstractC93764aE.A0r(c152907Db, threadKey);
                    AbstractC93744aC.A19(c152907Db, c62112rgA00);
                }
                if (abstractC40273J7s.A00() == C0RG.A15) {
                    c137606cY.A0Y.get();
                    C209739yU.A00(threadKey, "tap_composer_recipient_options_meta_ai");
                }
                String strA0E = c137606cY.A0E(c137606cY.A0P);
                if (strA0E != null) {
                    String strA04 = A04(c137606cY, strA0E);
                    FbUserSession fbUserSession = c137606cY.A04;
                    String strA01 = AbstractC157317Zn.A01(abstractC40273J7s.A00());
                    C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, C18P.A0J(fbUserSession), C18M.A00(1601));
                    if (c62112rgA0K.isSampled()) {
                        C7D4 c7d4 = new C7D4();
                        AbstractC93764aE.A0r(c7d4, threadKey);
                        AbstractC93734aB.A1M(c62112rgA0K, strA04);
                        c62112rgA0K.A7f("command", strA01);
                        AbstractC93744aC.A19(c7d4, c62112rgA0K);
                    }
                    C7RZ c7rz = c137606cY.A0e.A00;
                    if (c7rz != null) {
                        c7rz.A02++;
                        c137606cY.A0h.get();
                    }
                }
            }
            if (abstractC40273J7s instanceof IYH) {
                IYH iyh = (IYH) abstractC40273J7s;
                User user = iyh.A00;
                if (user.A0C()) {
                    strA00 = user.A0a.A00();
                    String str4 = user.A1S;
                    Preconditions.checkNotNull(str4);
                    C24750yX.A0G(str4, 0);
                    strA0N = AbstractC10760Rg.A0Z("@", str4);
                    C24750yX.A0C(strA0N);
                } else {
                    String strA0E2 = c137606cY.A0E(strA0p);
                    if (strA0E2 == null) {
                        C18960nH.A0G("MentionsSearchController", "fullMentionedName should not be null");
                    } else {
                        boolean zA0a = ThreadKey.A0a(c137606cY.A0G);
                        synchronized (c137606cY) {
                            C89824Gw c89824Gw = (C89824Gw) C1C7.A04(c137606cY.A04, 100456);
                            ThreadSummary threadSummary2 = c137606cY.A0H;
                            UserKey userKey = user.A0n;
                            C24750yX.A0G(userKey, 1);
                            String strA0E3 = ((C2NJ) C273418w.A0D(c89824Gw.A02)).A0E(threadSummary2, userKey.f3830id);
                            strA0N = strA0E3 == null ? null : AbstractC10760Rg.A0N(strA0E3, '@');
                            if (zA0a) {
                                String str5 = user.A1b;
                                strA0N = str5 == null ? null : AbstractC10760Rg.A0N(str5, '@');
                            }
                        }
                        Locale localeA04 = c137606cY.A0W.A04();
                        if (C24750yX.A0W("@", 1, strA0E2)) {
                            strA0E2 = AbstractC93734aB.A18(strA0E2, 1);
                        }
                        String lowerCase = strA0E2.toLowerCase(localeA04);
                        if (user.A02() != C2MA.NOT_BLOCKED) {
                            boolean z = ((GLG) c137606cY.A0b.get()).A01();
                            if (strA0N == null || (!zA0a && AbstractC157967ay.A01(user, lowerCase, localeA04, z))) {
                                String strA003 = user.A0a.A00();
                                C24750yX.A0G(strA003, 0);
                                strA0N = AbstractC10760Rg.A0Z("@", strA003);
                                C24750yX.A0C(strA0N);
                            }
                            strA00 = null;
                        }
                    }
                }
                iA0C = c137606cY.A0C(iA0D, strA0N, strA00, strA0p);
                str3 = iyh.A04;
                num = iyh.A03;
                c137606cY.A0F(strA0N, str3, iA0D, iA0C, num);
            } else {
                if (abstractC40273J7s instanceof IYF) {
                    IYF iyf = (IYF) abstractC40273J7s;
                    strA0N = iyf.A03;
                    iA0C = c137606cY.A0C(iA0D, strA0N, null, strA0p);
                    str3 = iyf.A04;
                    num = iyf.A02;
                } else {
                    if (abstractC40273J7s instanceof C7L5) {
                        C7L5 c7l5 = (C7L5) abstractC40273J7s;
                        iA0C = 0;
                        if (c7l5.A09) {
                            c137606cY.A0V = false;
                            A08(c137606cY);
                            C137776cp c137776cp = c137606cY.A05;
                            if (c137776cp != null) {
                                C136646ar.A0M(((C136726b0) c137776cp.A01).A00);
                            }
                        } else {
                            interfaceC162337iZ = c7l5.A00;
                            if (interfaceC162337iZ == null) {
                                strA0N = c7l5.A05;
                                if (iA0D >= 0) {
                                    iA0C = c137606cY.A0C(iA0D, strA0N, null, strA0p);
                                } else {
                                    iA0D = 0;
                                }
                                str3 = c7l5.A06;
                                num = c7l5.A04;
                            }
                        }
                    } else if (abstractC40273J7s instanceof IYE) {
                        interfaceC162337iZ = ((IYE) abstractC40273J7s).A01;
                    } else {
                        str = "MentionsSearchController";
                        str2 = "Non supported row item";
                    }
                    interfaceC162337iZ.Buj(c137606cY.A0B);
                }
                c137606cY.A0F(strA0N, str3, iA0D, iA0C, num);
            }
            c137606cY.A0V = false;
            A08(c137606cY);
            return;
        }
        str = "MentionsSearchController";
        str2 = "@ symbol or partial match was not found when mentions typeahead was clicked.";
        C18960nH.A0G(str, str2);
    }

    public static void A07(C137606cY c137606cY) {
        Context context = c137606cY.A02;
        FbUserSession fbUserSession = c137606cY.A04;
        EBB ebb = c137606cY.A08;
        ThreadKey threadKey = c137606cY.A0G;
        Capabilities capabilities = c137606cY.A0L;
        C0X0 c0x0 = c137606cY.A03;
        InterfaceC187048r6 interfaceC187048r6 = c137606cY.A0C;
        ThreadSummary threadSummary = c137606cY.A0H;
        c137606cY.A0E = new C137726ck((C137706ci) C1Y5.A00("com_facebook_messaging_mentions_plugins_interfaces_composer_MentionRowSupplierSpec", "BOTTOM", new Object[]{context, fbUserSession, ebb, threadKey, capabilities, c0x0, interfaceC187048r6, threadSummary}));
        c137606cY.A0F = new C137726ck((C137706ci) C1Y5.A00("com_facebook_messaging_mentions_plugins_interfaces_composer_MentionRowSupplierSpec", "TOP", new Object[]{context, fbUserSession, ebb, threadKey, capabilities, c0x0, interfaceC187048r6, threadSummary}));
        c137606cY.A0D = new C137726ck((C137706ci) C1Y5.A00("com_facebook_messaging_mentions_plugins_interfaces_composer_MentionRowSupplierSpec", "AI", new Object[]{context, fbUserSession, ebb, threadKey, capabilities, c0x0, interfaceC187048r6, threadSummary}));
    }

    public static void A08(C137606cY c137606cY) {
        C7n9 c7n9;
        ThreadKey threadKey;
        ThreadSummary threadSummary;
        ((C1CI) c137606cY.A0X.get()).A01();
        if (!c137606cY.A0V || !c137606cY.A0T) {
            c137606cY.A0P = null;
            ListenableFuture listenableFuture = c137606cY.A0O;
            if (listenableFuture != null) {
                listenableFuture.cancel(true);
                c137606cY.A0O = null;
            }
            c137606cY.A09.A00();
            C1C7.A04(c137606cY.A04, 67886);
            c137606cY.A0h.get();
            c137606cY.A0N = null;
            c137606cY.A0J.A07(0.0d);
            C137776cp c137776cp = c137606cY.A05;
            if (c137776cp != null) {
                OneLineComposerView oneLineComposerView = c137776cp.A00;
                Set set = OneLineComposerView.A1Z;
                C137276c1 c137276c1 = oneLineComposerView.A0e;
                if (c137276c1 != null && c137276c1.A01 != null) {
                    C43961wV c43961wV = c137276c1.A0B;
                    if (c43961wV.A05()) {
                        c43961wV.A04();
                    }
                }
                C137526cQ c137526cQ = oneLineComposerView.A0S;
                if (c137526cQ != null && (c7n9 = c137526cQ.A00.A0G) != null) {
                    c7n9.CEe(false);
                }
                oneLineComposerView.A0Z.A05();
                return;
            }
            return;
        }
        synchronized (c137606cY) {
            threadKey = c137606cY.A0G;
            threadSummary = c137606cY.A0H;
        }
        if (c137606cY.A0J.A01 == 0.0d) {
            c137606cY.A0A(threadKey, threadSummary);
        }
        C113475Ty c113475Ty = c137606cY.A0J;
        int i = c137606cY.A00;
        C37509Hs4 c37509Hs4A01 = A01(c137606cY);
        int dimensionPixelSize = 0;
        for (int i2 = 0; i2 < c37509Hs4A01.A08.size(); i2++) {
            (c37509Hs4A01.A08.get(i2) instanceof IYH ? C0RG.A01 : C0RG.A00).intValue();
            dimensionPixelSize += c37509Hs4A01.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039);
        }
        c113475Ty.A07(Math.min(i, dimensionPixelSize));
        C137776cp c137776cp2 = c137606cY.A05;
        if (c137776cp2 != null) {
            OneLineComposerView oneLineComposerView2 = c137776cp2.A00;
            Set set2 = OneLineComposerView.A1Z;
            C137276c1 c137276c12 = oneLineComposerView2.A0e;
            if (c137276c12 != null && c137276c12.A01 != null) {
                C43961wV c43961wV2 = c137276c12.A0B;
                if (c43961wV2.A05()) {
                    c43961wV2.A03();
                }
            }
            C137526cQ c137526cQ2 = oneLineComposerView2.A0S;
            if (c137526cQ2 != null) {
                C136646ar c136646ar = c137526cQ2.A00;
                C7n9 c7n92 = c136646ar.A0G;
                if (c7n92 != null) {
                    c7n92.CEe(true);
                }
                AbstractC93744aC.A0J(c136646ar).A02();
            }
            oneLineComposerView2.A0Z.A0N.A09.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A09(final C137606cY c137606cY, CharSequence charSequence) {
        ThreadSummary threadSummary;
        ThreadSummary threadSummary2;
        ThreadKey threadKey;
        if (!AbstractC29281Ij.A09(charSequence) && c137606cY.A03(charSequence) != null) {
            String strA0p = AbstractC93754aD.A0p(c137606cY);
            int selectionStart = c137606cY.A06.A02.getSelectionStart();
            if (strA0p.length() > 0) {
                int i = selectionStart - 1;
                if (strA0p.charAt(i) == ' ') {
                    selectionStart = i;
                }
            }
            if (((C7C2[]) c137606cY.A06.A0A(Math.max(0, selectionStart - 1), selectionStart, C7C2.class)).length <= 0) {
                C0M4 c0m4 = c137606cY.A0X;
                ((C1CI) c0m4.get()).A01();
                String string = charSequence.toString();
                Preconditions.checkArgument(!AbstractC29281Ij.A09(string));
                if (AbstractC29281Ij.A0B(string, c137606cY.A0P)) {
                    return;
                }
                c137606cY.A0U = true;
                c137606cY.A0P = null;
                ListenableFuture listenableFuture = c137606cY.A0O;
                if (listenableFuture != null) {
                    listenableFuture.cancel(true);
                    c137606cY.A0O = null;
                }
                c137606cY.A09.A00();
                C1C7.A04(c137606cY.A04, 67886);
                c137606cY.A0P = string;
                synchronized (c137606cY) {
                    threadSummary = c137606cY.A0H;
                }
                if ((threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A1H()) && !C2TH.A05(threadSummary)) {
                    ((C1CI) c0m4.get()).A01();
                    if (c137606cY.A0N == null) {
                        final FbUserSession fbUserSession = c137606cY.A04;
                        c137606cY.A0N = new C4LW(fbUserSession, c137606cY) { // from class: X.4XD
                            public final FbUserSession A00;
                            public final /* synthetic */ C137606cY A01;

                            {
                                this.A01 = c137606cY;
                                this.A00 = fbUserSession;
                            }

                            @Override // p000X.C4LW
                            public void onFailure(Throwable th) {
                                C18960nH.A0H(AbstractC93724aA.A00(783), "Failed to load search result", th);
                                C137606cY c137606cY2 = this.A01;
                                if (C137606cY.A0B(c137606cY2)) {
                                    return;
                                }
                                c137606cY2.A0V = false;
                                C137606cY.A08(c137606cY2);
                            }

                            @Override // p000X.C4LW
                            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                                ImmutableList immutableList = (ImmutableList) obj;
                                C137606cY c137606cY2 = this.A01;
                                if (!AbstractC29281Ij.A0B(c137606cY2.A06.A01().A00, c137606cY2.A0P)) {
                                    return;
                                }
                                if (immutableList != null) {
                                    immutableList.size();
                                }
                                C37509Hs4 c37509Hs4A01 = C137606cY.A01(c137606cY2);
                                c137606cY2.A0G(immutableList);
                                synchronized (c137606cY2) {
                                    c137606cY2.A0V = C137606cY.A0B(c137606cY2) || c37509Hs4A01.A08.size() != 0;
                                    C137606cY.A08(c137606cY2);
                                }
                            }
                        };
                    }
                    try {
                        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) c137606cY.A0Z.get()).submit(new CallableC187768sW(c137606cY, 3));
                        c137606cY.A0O = listenableFutureSubmit;
                        C1E6.A0C(c137606cY.A0d, c137606cY.A0N, listenableFutureSubmit);
                    } catch (RejectedExecutionException unused) {
                    }
                } else {
                    synchronized (c137606cY) {
                        threadSummary2 = c137606cY.A0H;
                    }
                    C137666ce c137666ce = c137606cY.A09;
                    String str = c137606cY.A0P;
                    Locale localeA04 = c137606cY.A0W.A04();
                    ((C1CI) c137666ce.A02.get()).A01();
                    if (threadSummary2 == null) {
                        c137666ce.A00();
                    } else {
                        ThreadKey threadKey2 = threadSummary2.A0i;
                        c137666ce.A00();
                        boolean zA05 = C2TH.A05(threadSummary2);
                        long j = threadSummary2.A06;
                        String string2 = j != 0 ? Long.toString(j) : null;
                        ThreadKey threadKey3 = threadSummary2.A0g;
                        Long lValueOf = threadKey3 != null ? Long.valueOf(threadKey3.A0w()) : null;
                        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(c137666ce.A01, 65552));
                        C52712Wn c52712Wn = (C52712Wn) C1C7.A04(fbUserSessionA08, 67855);
                        if (lValueOf != null) {
                            long jLongValue = lValueOf.longValue();
                            C24750yX.A0G(c52712Wn, 1);
                            boolean z = c52712Wn.A00(3, jLongValue) ^ true;
                            if (string2 != null || z || zA05) {
                                C137656cd c137656cd = c137666ce.A06;
                                String strA0E = c137656cd.A00.A0E(str);
                                if (strA0E == null) {
                                    c137656cd.A00(false);
                                } else {
                                    String lowerCase = strA0E.toLowerCase(localeA04);
                                    C24750yX.A0G(lowerCase, 0);
                                    String strA18 = C24750yX.A0W("@", 1, lowerCase) ? AbstractC93734aB.A18(lowerCase, 1) : lowerCase;
                                    String string3 = Long.toString(C1289065j.A00(j, lValueOf));
                                    ListenableFuture listenableFutureA09 = (!ThreadKey.A0m(threadKey2) ? !(string3 == null || threadKey2 == null) : zA05) ? C1E6.A09(ImmutableList.m410of()) : ((GKZ) C1C7.A04(fbUserSessionA08, 99410)).A01(threadKey2, string3, strA18);
                                    c137666ce.A00 = listenableFutureA09;
                                    C1E6.A0C(c137666ce.A05, new C35939H8d(fbUserSessionA08, localeA04, listenableFutureA09, threadSummary2, c137666ce, lowerCase, 0), listenableFutureA09);
                                }
                            }
                        }
                    }
                    c137666ce.A06.A00(false);
                }
                c137606cY.A0U = false;
                return;
            }
        }
        c137606cY.A09.A00();
        c137606cY.A0V = false;
        A08(c137606cY);
    }

    private void A0A(ThreadKey threadKey, ThreadSummary threadSummary) {
        ThreadKey threadKey2;
        if (threadKey != null) {
            C8Ug c8Ug = (C8Ug) C1C7.A04(this.A04, 67976);
            boolean zA03 = C5T5.A03(threadSummary);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c8Ug.A00), C18M.A00(1859));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A5N("is_xac_thread", Boolean.valueOf(zA03));
                c62112rgA0A.A5N("is_group_thread", Boolean.valueOf(threadKey.A1L()));
                C152917Dc c152917Dc = new C152917Dc();
                AbstractC93764aE.A0r(c152917Dc, threadKey);
                AbstractC93744aC.A19(c152917Dc, c62112rgA0A);
            }
        }
        this.A0h.get();
        C137626ca c137626ca = this.A0e;
        C7RZ c7rz = c137626ca.A00;
        if (c7rz != null) {
            c7rz.A03++;
            return;
        }
        Integer numA03 = A03(A0E(AbstractC93754aD.A0p(this)));
        if (numA03 == null) {
            C18960nH.A0G("MentionsSearchController", "triggerText did not contain @ or partial match");
        }
        String strA0E = A0E(this.A0P);
        if (this.A0G != null && strA0E != null) {
            String strA04 = A04(this, strA0E);
            FbUserSession fbUserSession = this.A04;
            ThreadKey threadKey3 = this.A0G;
            AbstractC93754aD.A1K(fbUserSession, threadKey3);
            C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1603));
            if (c62112rgA0A2.isSampled()) {
                C7D6 c7d6 = new C7D6();
                AbstractC93764aE.A0r(c7d6, threadKey3);
                AbstractC93734aB.A1M(c62112rgA0A2, strA04);
                c62112rgA0A2.A7f("command", null);
                AbstractC93744aC.A19(c7d6, c62112rgA0A2);
            }
        }
        int size = ((threadSummary == null || (threadKey2 = threadSummary.A0i) == null || !threadKey2.A1H()) && !C2TH.A05(threadSummary)) ? C1072752b.A01((C1072752b) C1C7.A04(this.A04, 49244), this.A0H, true).size() : -1;
        if (numA03 != null) {
            C7RZ c7rz2 = new C7RZ();
            c7rz2.A01 = size;
            c7rz2.A04 = numA03;
            c7rz2.A03 = 1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c137626ca.A00 = c7rz2;
        }
    }

    public static boolean A0B(C137606cY c137606cY) {
        if (c137606cY.A0U) {
            return true;
        }
        ListenableFuture listenableFuture = c137606cY.A0O;
        if (listenableFuture != null && !listenableFuture.isDone()) {
            ListenableFuture listenableFuture2 = c137606cY.A0O;
            if (!listenableFuture2.isDone() || AbstractC85763z2.A00(listenableFuture2) != null) {
                return true;
            }
        }
        C137666ce c137666ce = c137606cY.A09;
        ListenableFuture listenableFuture3 = c137666ce.A00;
        if (listenableFuture3 == null || listenableFuture3.isDone()) {
            return false;
        }
        ListenableFuture listenableFuture4 = c137666ce.A00;
        return (listenableFuture4.isDone() && AbstractC85763z2.A00(listenableFuture4) == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A0C(int i, String str, String str2, String str3) {
        int i2;
        C1D3 c1d3 = this.A0W;
        Locale localeA04 = c1d3.A04();
        String lowerCase = str.toLowerCase(localeA04);
        EnumC39796Iv3 enumC39796Iv3A00 = AbstractC157967ay.A00(lowerCase);
        boolean zA0Q = C24750yX.A0Q(0, lowerCase, enumC39796Iv3A00);
        EnumC39796Iv3 enumC39796Iv3 = EnumC39796Iv3.A03;
        if (enumC39796Iv3A00 != enumC39796Iv3) {
            lowerCase = AbstractC93734aB.A18(lowerCase, zA0Q ? 1 : 0);
        }
        String strSubstring = str3.toLowerCase(localeA04).substring(i);
        EnumC39796Iv3 enumC39796Iv3A002 = AbstractC157967ay.A00(strSubstring);
        C24750yX.A0G(strSubstring, 0);
        C24750yX.A0G(enumC39796Iv3A002, zA0Q ? 1 : 0);
        if (enumC39796Iv3A002 != enumC39796Iv3) {
            strSubstring = AbstractC93734aB.A18(strSubstring, zA0Q ? 1 : 0);
        }
        int iMax = 0;
        if (str3.charAt(i) != '@') {
            i2 = str3.charAt(i) == '/' ? 1 : 0;
        }
        if (strSubstring.isEmpty()) {
            return i + i2;
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(c1d3.A04());
        Preconditions.checkNotNull(wordInstance);
        wordInstance.setText(strSubstring);
        wordInstance.first();
        wordInstance.next();
        BreakIterator lineInstance = BreakIterator.getLineInstance(c1d3.A04());
        Preconditions.checkNotNull(lineInstance);
        lineInstance.setText(lowerCase);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iFirst = lineInstance.first();
        while (true) {
            int next = lineInstance.next();
            int i3 = iFirst;
            iFirst = next;
            if (next == -1) {
                break;
            }
            arrayListA0t.add(lowerCase.substring(i3, next).trim());
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(arrayListA0t);
        if (str2 != null) {
            String lowerCase2 = str2.toLowerCase(localeA04);
            lineInstance.setText(lowerCase2);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            int iFirst2 = lineInstance.first();
            while (true) {
                int next2 = lineInstance.next();
                int i4 = iFirst2;
                iFirst2 = next2;
                if (next2 == -1) {
                    break;
                }
                arrayListA0t2.add(lowerCase2.substring(i4, next2).trim());
            }
            arrayListA0v.addAll(arrayListA0t2);
        }
        Iterator it = arrayListA0v.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            int i5 = i + i2;
            int iMin = Math.min(strA0h.length(), strSubstring.length());
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (i6 < iMin && i7 < iMin) {
                int i9 = i6 + 1;
                int i10 = i7 + 1;
                if (strA0h.codePointAt(i6) == strSubstring.codePointAt(i7)) {
                    i8++;
                    i6 = i9;
                    i7 = i10;
                }
            }
            iMax = Math.max(iMax, i5 + i8);
        }
        return iMax;
    }

    public int A0D(String str) {
        if (this.A06.A02.getSelectionStart() < 0) {
            return -1;
        }
        String strA0d = AnonymousClass001.A0d(str, Math.min(this.A06.A02.getSelectionStart(), str.length()));
        int iLastIndexOf = strA0d.lastIndexOf(64);
        int iLastIndexOf2 = strA0d.lastIndexOf(47);
        Pattern pattern = A0m;
        if (iLastIndexOf2 > iLastIndexOf) {
            pattern = A0o;
            iLastIndexOf = iLastIndexOf2;
        }
        if (A00(this, strA0d) >= 3 && !TextUtils.isEmpty(strA0d.replaceAll("^@+$", ""))) {
            Matcher matcher = pattern.matcher(strA0d);
            while (matcher.find()) {
                iLastIndexOf = ((C7C2[]) this.A06.A0A(matcher.start(), matcher.start() + 1, C7C2.class)).length > 0 ? -1 : matcher.start();
            }
        }
        if (A00(this, strA0d) < 3) {
            return iLastIndexOf;
        }
        Matcher matcher2 = A0n.matcher(strA0d);
        int iStart = 0;
        while (matcher2.find()) {
            iStart = matcher2.start();
        }
        return (iLastIndexOf >= iStart || (iLastIndexOf != -1)) ? iLastIndexOf : iStart;
    }

    @NeverInline
    public String A0E(String str) {
        int iA0D;
        if (str == null || (iA0D = A0D(str)) < 0) {
            return null;
        }
        return str.substring(iA0D, Math.min(this.A06.A02.getSelectionStart(), str.length()));
    }

    public void A0F(String str, String str2, int i, int i2, Integer num) {
        this.A0c.get();
        int i3 = this.A01;
        AbstractC93764aE.A13(str, str2, num);
        SpannableStringBuilder spannableStringBuilderA00 = AbstractC202609jH.A00(num, str, str2, i3);
        spannableStringBuilderA00.append(' ');
        this.A06.A06(spannableStringBuilderA00, i, i2);
        this.A06.A03(i + spannableStringBuilderA00.length());
    }

    public void A0G(List list) {
        this.A0S = list;
        if (A0B(this)) {
            return;
        }
        C37509Hs4 c37509Hs4A01 = A01(this);
        List listM410of = this.A0S;
        if (listM410of == null) {
            listM410of = ImmutableList.m410of();
        }
        c37509Hs4A01.A08 = listM410of;
        c37509Hs4A01.A07();
        A0E(this.A0P);
    }

    public boolean A0H(Integer num, String str, String str2, int i, int i2) {
        for (C200209db c200209db : (C200209db[]) this.A06.A0A(0, AbstractC93754aD.A0p(this).length(), C200209db.class)) {
            if (c200209db.A00 == num) {
                return false;
            }
        }
        A0F(str, str2, i, i2, num);
        return true;
    }
}
