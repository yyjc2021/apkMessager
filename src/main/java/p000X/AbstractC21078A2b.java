package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.A2b, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC21078A2b {
    /* JADX WARN: Removed duplicated region for block: B:100:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x09c6  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0a8e  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0aa0 A[PHI: r8
      0x0aa0: PHI (r8v17 boolean) = (r8v9 boolean), (r8v23 boolean) binds: [B:390:0x0df2, B:296:0x0a9f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0aaa  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0b5a  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0b62  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0bee  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0c82  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0cce  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0df1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x046a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C26T A00(AbstractC10740Re abstractC10740Re, C0X0 c0x0, C0X0 c0x02, C1YA c1ya, FbUserSession fbUserSession, C8VH c8vh, C41681s6 c41681s6, C8VC c8vc, C8V7 c8v7, C8VD c8vd, InterfaceC182638if interfaceC182638if, C177408Us c177408Us, AA2 aa2, InterfaceC187048r6 interfaceC187048r6, C8VE c8ve, EnumC28011By enumC28011By, final ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC30148EAi interfaceC30148EAi, final C8VJ c8vj, C8VI c8vi, MigColorScheme migColorScheme, User user, InterfaceC78183kB interfaceC78183kB, Capabilities capabilities, CharSequence charSequence, String str, final int i, boolean z, boolean z2) {
        CharSequence charSequenceA0P;
        boolean z3;
        boolean zA00;
        boolean booleanValue;
        int i2;
        boolean zA0q;
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        C9KM c9km;
        boolean z4;
        HT4 ht4A0J;
        String strA0t;
        String strA0t2;
        C9ZY c9zy;
        EnumC34141dR enumC34141dR;
        int i3;
        int i4;
        A8A a8a;
        C200169dS c200169dSA00;
        ImmutableList immutableList;
        C194259Er c194259ErA01;
        String strA0t3;
        C194259Er c194259ErA012;
        C200169dS c200169dSA002;
        C85T c85t;
        C194259Er c194259ErA013;
        String strA0t4;
        C194259Er c194259ErA014;
        ImmutableList immutableListM410of;
        C194259Er c194259ErA015;
        String strA0t5;
        C194259Er c194259ErA016;
        C194259Er c194259ErA017;
        String str2;
        C1GB c1gb = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA01.A2R(c28u);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass277);
        c26uA01.A1a(c177408Us == null ? null : c41681s6.A0E(C8V9.class, "ContextBannerComponentImpl", -907723685));
        c26uA01.A1d(c41681s6.A0E(C8V9.class, "ContextBannerComponentImpl", 2032563062));
        c26uA01.A2D(true);
        c26uA01.A28("android.view.View");
        if (!z2) {
            C0M4 c0m4 = C8V9.A0J.A00;
            MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m4.get()).markerStart(5521028);
            int iA00 = EnumC45451zD.A04.A00();
            if (user != null && user.A0D() && interfaceC78183kB.BJY() == EnumC51172Oe.A01) {
                C8VF.A00(fbUserSession, C0RG.A0Y, user.A17);
            }
            C53292Zf c53292Zf = AbstractC53282Ze.A00;
            C24750yX.A0D(c53292Zf);
            C29Y c29y = C29X.A02;
            C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, null, EnumC51922Rv.GLOBAL, "tile");
            if (user == null || !user.A0D()) {
                c29xA0X = C61682qx.A00(c29xA0X, C0RG.A0I, 0, Double.doubleToRawLongBits(iA00));
            }
            EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
            C1GB c53312Zh = new C53312Zh(fbUserSession, c29xA0X, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme, interfaceC78183kB, null, null, null);
            if (user != null && user.A0D()) {
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A2P(c53312Zh);
                anonymousClass273A01.A1s(anonymousClass277, iA00);
                C1287564u c1287564u = new C1287564u(c41681s6);
                c1287564u.A07(anonymousClass277, 0.5f);
                c1287564u.A08(anonymousClass277, migColorScheme.Aw9());
                c1287564u.A02(60.0f);
                anonymousClass273A01.A1U(c1287564u.A01());
                c53312Zh = anonymousClass273A01.A00;
            }
            if (interfaceC182638if != null && (interfaceC182638if instanceof C8VK) && (str2 = ((C8VK) interfaceC182638if).A01) != null) {
                C9P6 c9p6 = new C9P6();
                C195089If c195089If = new C195089If(c9p6, c41681s6, 0, 0);
                c195089If.A03 = new String[]{"badgeSizeDip", "bottomMarginDip", "childProfileComponent", "colorScheme", "fbUserSession", "parentProfilePictureUri"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(6);
                c195089If.A02 = bitSetA1D;
                c195089If.A01 = c9p6;
                c195089If.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c9p6.A02 = fbUserSession;
                bitSetA1D.set(4);
                c9p6.A03 = AbstractC165627oS.A0U(c53312Zh);
                BitSet bitSet = c195089If.A02;
                bitSet.set(2);
                C9P6 c9p62 = c195089If.A01;
                c9p62.A05 = str2;
                bitSet.set(5);
                c9p62.A00 = 48;
                bitSet.set(0);
                c9p62.A04 = migColorScheme;
                bitSet.set(3);
                c9p62.A01 = iA00;
                bitSet.set(1);
                AbstractC88894Cm.A05(bitSet, c195089If.A03, 6);
                c195089If.A0D();
                c53312Zh = c195089If.A01;
                C24750yX.A0F(c53312Zh);
            }
            c26uA01.A2P(c53312Zh);
            MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m4.get()).markerEnd(5521028, (short) 2);
        }
        C271918d c271918dA00 = C271918d.A00(67750);
        if (!capabilities.A00(63)) {
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o.A1l(c41681s6.A0E(C8V9.class, "ContextBannerComponentImpl", -1131012487));
            c2heA0o.A1f(c41681s6.A0E(C8V9.class, "ContextBannerComponentImpl", 253069300));
            c2heA0o.A0n(0.5f);
            c2heA0o.A2a();
            c2heA0o.A2U();
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A2g(threadKey.A1H() ? 3 : 2);
            c271918dA00.get();
            AbstractC165607oQ.A1O(c41681s6);
            c2heA0o.A2q(charSequence);
            c2heA0o.A2Q();
            AbstractC165617oR.A1G(c2heA0o, EnumC45451zD.A09);
            c2heA0o.A2C("name");
            c2heA0o.A0S();
            AbstractC165607oQ.A1L(c26uA01, c2heA0o);
        }
        C0M4 c0m42 = C8V9.A0J.A00;
        MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m42.get()).markerStart(5519484);
        String strValueOf = (interfaceC182638if == null || !(interfaceC182638if instanceof C85T) || (c194259ErA017 = A01((C85T) interfaceC182638if)) == null || c194259ErA017.getDoubleValue(4786450) == 0.0d) ? null : String.valueOf(c194259ErA017.getDoubleValue(4786450));
        String strValueOf2 = (interfaceC182638if == null || !(interfaceC182638if instanceof C85T) || (c194259ErA016 = A01((C85T) interfaceC182638if)) == null || c194259ErA016.getIntValue(1569859490) == 0) ? null : String.valueOf(c194259ErA016.getIntValue(1569859490));
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A2Q(c28u);
        anonymousClass273A012.A2R(c28u);
        if (strValueOf != null && strValueOf2 != null) {
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            c26uA012.A15(migColorScheme.AbC());
            c26uA012.A2Q(c28u);
            c26uA012.A2R(c28u);
            C18O.A13(c26uA012, EnumC45451zD.A05, anonymousClass277);
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A013.A2R(c28u);
            anonymousClass273A013.A2Q(c28u);
            C17340kF c17340kF = AbstractC41831JpM.A00;
            I1T i1t = new I1T(c41681s6);
            i1t.A0s(SY2.AIQ);
            i1t.A0r();
            i1t.A0t(EnumC40079Izt.SIZE_12);
            ((I13) i1t).A00 = migColorScheme.B7P();
            anonymousClass273A013.A2P(i1t.A0T(C8V9.A0I));
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2b();
            c2heA05.A2U();
            c2heA05.A2p(migColorScheme);
            c2heA05.A2q(c41681s6.A0Q(2132020834, strValueOf, strValueOf2));
            c2heA05.A2Q();
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A09;
            AbstractC165617oR.A1I(c2heA05, enumC45451zD2);
            AbstractC165617oR.A1J(c2heA05, enumC45451zD2, AnonymousClass277.LEFT);
            AbstractC165617oR.A1J(c2heA05, enumC45451zD2, AnonymousClass277.RIGHT);
            AbstractC165617oR.A1E(c2heA05, enumC45451zD2);
            anonymousClass273A013.A2P(A02(c41681s6, c2heA05, "rating_context_item"));
            c26uA012.A2O(anonymousClass273A013);
            anonymousClass273A012.A2P(c26uA012.A00);
        }
        if (interfaceC182638if == null || !(interfaceC182638if instanceof C85T) || (c194259ErA015 = A01((C85T) interfaceC182638if)) == null || (strA0t5 = c194259ErA015.A0t(1151113486)) == null) {
            if (strValueOf != null && strValueOf2 != null) {
            }
            MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m42.get()).markerEnd(5519484, (short) 2);
            MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m42.get()).markerStart(5511694);
            if (interfaceC182638if != null && (interfaceC182638if instanceof C85T) && (c194259ErA013 = A01((c85t = (C85T) interfaceC182638if))) != null && (strA0t4 = c194259ErA013.A0t(-221485122)) != null) {
                C2HE c2heA052 = C2H9.A05(c41681s6, 0);
                EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
                AbstractC93744aC.A1E(c2heA052, enumC45451zD3);
                c2heA052.A2v(true);
                c2heA052.A2b();
                c2heA052.A2U();
                AbstractC165627oS.A1N(migColorScheme, c2heA052, strA0t4);
                c26uA01.A2P(A02(c41681s6, c2heA052, "total_likes_context_item"));
                c194259ErA014 = A01(c85t);
                if (c194259ErA014 != null || AbstractC165607oQ.A0x(c194259ErA014, C194249Eq.class, 872773068, 2007634362).isEmpty()) {
                    immutableListM410of = ImmutableList.m410of();
                } else {
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    int size = AbstractC165607oQ.A0x(c194259ErA014, C194249Eq.class, 872773068, 2007634362).size();
                    for (int i5 = 0; i5 < size; i5++) {
                        HT4 ht4 = (HT4) AbstractC93744aC.A0g(AbstractC165607oQ.A0x(c194259ErA014, C194249Eq.class, 872773068, 2007634362), i5);
                        if (ht4.A0t(715085080) != null) {
                            builderA0x.add((Object) ht4.A0t(715085080));
                        }
                    }
                    immutableListM410of = builderA0x.build();
                }
                C24750yX.A0C(immutableListM410of);
                if (!immutableListM410of.isEmpty()) {
                    C56842ge c56842geA0m = AbstractC165607oQ.A0m(fbUserSession, c41681s6);
                    AbstractC93744aC.A1E(c56842geA0m, enumC45451zD3);
                    AbstractC165617oR.A1G(c56842geA0m, EnumC45451zD.A09);
                    c56842geA0m.A2S(5);
                    c56842geA0m.A2W(true);
                    c56842geA0m.A2R(28.0f);
                    c56842geA0m.A2P(3.0f);
                    c56842geA0m.A1o(c28u);
                    c56842geA0m.A2V(new C56812gb(immutableListM410of, null));
                    c56842geA0m.A2C("friends_who_likes_page");
                    c56842geA0m.A0S();
                    c56842geA0m.A2U(migColorScheme);
                    c26uA01.A2P(c56842geA0m.A2N());
                }
            }
            charSequenceA0P = null;
            if (interfaceC182638if != null) {
                C273418w.A0G(c8v7.A02);
                if (!(interfaceC182638if instanceof C8V8) || (c200169dSA002 = ((C8V8) interfaceC182638if).A00(CKU.A0D)) == null || !C0DB.A00(c200169dSA002.A01)) {
                    charSequenceA0P = interfaceC182638if.Axk();
                }
            }
            if (str == null && str.length() != 0) {
                charSequenceA0P = str;
            } else if (z) {
                charSequenceA0P = c41681s6.A0P(2132029075);
            }
            if (user == null && user.A03) {
                z3 = true;
                C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o2.A2b();
                c2heA0o2.A2U();
                c2heA0o2.A2p(migColorScheme);
                AbstractC165607oQ.A1P(c41681s6, c2heA0o2, 2132018297);
                c2heA0o2.A2Q();
                c26uA01.A2P(A02(c41681s6, c2heA0o2, "ai_page_label"));
            } else {
                z3 = false;
            }
            zA00 = threadSummary == null ? C8V7.A00(threadSummary, user) : false;
            if (interfaceC182638if == null) {
                booleanValue = false;
                if (interfaceC182638if instanceof C85T) {
                    booleanValue = ((C85T) interfaceC182638if).A00.getBooleanValue(241172942);
                } else if (interfaceC182638if instanceof C8V8) {
                    booleanValue = ((C8V8) interfaceC182638if).A04;
                }
            } else {
                booleanValue = false;
            }
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (zA00 && booleanValue && C18N.A1X(interfaceC90164IoA08, 36322581372619901L)) {
                C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o3.A2b();
                c2heA0o3.A2n(C29V.A07);
                c2heA0o3.A2p(migColorScheme);
                Context context = c41681s6.A0C;
                String str3 = user == null ? user.A17 : null;
                C85F c85f = (C85F) C273418w.A0D(c8v7.A04);
                C24750yX.A0F(context);
                c2heA0o3.A2q(c85f.A00(context, fbUserSession, str3, i));
                c2heA0o3.A2Q();
                c2heA0o3.A2C("meta_verified_label");
                c2heA0o3.A0S();
                c2heA0o3.A1d(c41681s6.A0G(C8V9.class, "ContextBannerComponentImpl", new Object[]{user}, 1840809157));
                AbstractC165607oQ.A1L(c26uA01, c2heA0o3);
            }
            if (charSequenceA0P != null) {
                if (!charSequenceA0P.equals((interfaceC182638if == null || !(interfaceC182638if instanceof C85T) || (c194259ErA012 = A01((C85T) interfaceC182638if)) == null) ? null : c194259ErA012.A0t(-221485122))) {
                    C2HE c2heA0o4 = AbstractC165607oQ.A0o(c41681s6, false);
                    c2heA0o4.A2b();
                    c2heA0o4.A2n(z3 ? C29V.A0B : C29V.A09);
                    AbstractC165627oS.A1N(migColorScheme, c2heA0o4, charSequenceA0P);
                    c26uA01.A2P(A02(c41681s6, c2heA0o4, "main_context_item"));
                }
            }
            MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m42.get()).markerEnd(5511694, (short) 2);
            if (interfaceC182638if != null && (interfaceC182638if instanceof C85T)) {
                C85T c85t2 = (C85T) interfaceC182638if;
                c85t2.A00.A0t(190792385);
                c85t2.A00.A0t(-1279865016);
                c194259ErA01 = A01(c85t2);
                if (c194259ErA01 != null && (strA0t3 = c194259ErA01.A0t(-2030726444)) != null) {
                    C2HE c2heA053 = C2H9.A05(c41681s6, 0);
                    AbstractC93744aC.A1E(c2heA053, EnumC45451zD.A05);
                    EnumC45451zD enumC45451zD4 = EnumC45451zD.A09;
                    AbstractC165617oR.A1I(c2heA053, enumC45451zD4);
                    AbstractC165617oR.A1E(c2heA053, enumC45451zD4);
                    c2heA053.A2b();
                    c2heA053.A2V();
                    c2heA053.A2p(migColorScheme);
                    AbstractC165607oQ.A1P(c41681s6, c2heA053, 2132031466);
                    c2heA053.A2Q();
                    c26uA01.A2P(A02(c41681s6, c2heA053, "recent_review_context_item"));
                    C2HE c2heA054 = C2H9.A05(c41681s6, 0);
                    AbstractC165617oR.A1I(c2heA054, enumC45451zD4);
                    AbstractC165617oR.A1E(c2heA054, enumC45451zD4);
                    AbstractC165617oR.A1G(c2heA054, enumC45451zD4);
                    c2heA054.A2b();
                    c2heA054.A2V();
                    c2heA054.A2p(migColorScheme);
                    c2heA054.A2q(strA0t3);
                    c2heA054.A2g(2);
                    c2heA054.A2Q();
                    c26uA01.A2P(A02(c41681s6, c2heA054, "most_helpful_review_context_item"));
                }
            }
            if (user == null) {
                i2 = !user.A0C() ? 3 : 4;
            }
            if (interfaceC182638if != null) {
                int i6 = 0;
                while (interfaceC182638if.AnY().size() > i6 && i2 > i6) {
                    CharSequence charSequence2 = (CharSequence) interfaceC182638if.AnY().get(i6);
                    C2HE c2heA055 = C2H9.A05(c41681s6, 0);
                    c2heA055.A2b();
                    c2heA055.A2V();
                    c2heA055.A2g(4);
                    c2heA055.A2p(migColorScheme);
                    C24750yX.A0G(c8vj, 4);
                    SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(charSequence2);
                    if (ThreadKey.A0k(threadKey) && !AbstractC40721qH.A00(c41681s6.A0C)) {
                        final String strA0P = c41681s6.A0P(2132020831);
                        spannableStringBuilderA0A.append((CharSequence) " ");
                        spannableStringBuilderA0A.append((CharSequence) strA0P);
                        int iA08 = AbstractC18130li.A08(C24750yX.A03(spannableStringBuilderA0A), strA0P, 0, false);
                        AbstractC165607oQ.A1H(spannableStringBuilderA0A, new AbstractC30254EFd(strA0P) { // from class: X.9W6
                            @Override // android.text.style.ClickableSpan
                            public void onClick(View view) {
                                C24750yX.A0G(view, 0);
                                Object systemService = view.getContext().getSystemService("input_method");
                                C24750yX.A0K(systemService, AbstractC22351AkC.A00(3));
                                InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                                if (view.getWindowToken() != null) {
                                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                                }
                            }

                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public void updateDrawState(TextPaint textPaint) {
                                C24750yX.A0G(textPaint, 0);
                                super.updateDrawState(textPaint);
                                textPaint.setColor(i);
                                textPaint.setUnderlineText(false);
                            }
                        }, iA08, AbstractC165627oS.A06(spannableStringBuilderA0A, new StyleSpan(1), iA08));
                    }
                    c2heA055.A2q(spannableStringBuilderA0A);
                    c2heA055.A2Q();
                    c2heA055.A2C(AbstractC10760Rg.A0V("secondary_context_item", i6));
                    c2heA055.A0S();
                    c2heA055.A2v(true);
                    c2heA055.A1d(((charSequenceA0P == null || charSequenceA0P.length() == 0) && i6 == 0) ? c41681s6.A0E(C8V9.class, "ContextBannerComponentImpl", -1263183385) : null);
                    AbstractC165607oQ.A1L(c26uA01, c2heA055);
                    i6++;
                }
            }
            C272118f.A01(68133);
            zA0q = ThreadKey.A0q(threadKey);
            if (zA0q && user != null && user.A0D() && !C51682Qq.A00(C18O.A0g(threadKey)) && (C18N.A1X(C1CO.A08(), 36322624322620598L) || C18N.A1X(C1CO.A08(), 36322624322227376L))) {
                C2HE c2heA056 = C2H9.A05(c41681s6, 0);
                c2heA056.A2b();
                c2heA056.A2n(C29V.A07);
                c2heA056.A2g(4);
                c2heA056.A2p(migColorScheme);
                AbstractC165607oQ.A1P(c41681s6, c2heA056, 2132019533);
                c2heA056.A2Q();
                c2heA056.A2C(null);
                c2heA056.A0S();
                c2heA056.A2v(false);
                c2heA056.A1a(c41681s6.A0E(C8V9.class, "ContextBannerComponentImpl", -656345590));
                c2heA056.A1d(c41681s6.A0E(C8V9.class, "ContextBannerComponentImpl", -951491897));
                AbstractC165607oQ.A1L(c26uA01, c2heA056);
            }
            if ((interfaceC182638if instanceof C8V8) && (c200169dSA00 = ((C8V8) interfaceC182638if).A00(CKU.A0D)) != null) {
                immutableList = c200169dSA00.A01;
                if (C0DB.A00(immutableList)) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C4GG c4ggA0e = C18N.A0e(immutableList);
                    while (c4ggA0e.hasNext()) {
                        arrayListA0t.add(C18N.A0a(AnonymousClass001.A0h(c4ggA0e)));
                    }
                    AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
                    EnumC45451zD enumC45451zD5 = EnumC45451zD.A05;
                    AbstractC93744aC.A1E(anonymousClass273A014, enumC45451zD5);
                    anonymousClass273A014.A1s(AnonymousClass277.LEFT, 48.0f);
                    AnonymousClass277 anonymousClass2772 = AnonymousClass277.RIGHT;
                    anonymousClass273A014.A1s(anonymousClass2772, 48.0f);
                    C56842ge c56842geA0m2 = AbstractC165607oQ.A0m(fbUserSession, c41681s6);
                    c56842geA0m2.A2S(2);
                    c56842geA0m2.A2R(24.0f);
                    c56842geA0m2.A1o(c28u);
                    AbstractC186978qw.A03(c56842geA0m2, arrayListA0t);
                    AbstractC165617oR.A1J(c56842geA0m2, enumC45451zD5, anonymousClass2772);
                    c56842geA0m2.A2U(migColorScheme);
                    anonymousClass273A014.A2P(c56842geA0m2.A2N());
                    C2HE c2heA0o5 = AbstractC165607oQ.A0o(c41681s6, false);
                    c2heA0o5.A2W();
                    c2heA0o5.A2V();
                    c2heA0o5.A2p(migColorScheme);
                    c2heA0o5.A2q(c200169dSA00.A02);
                    c2heA0o5.A1o(c28u);
                    c2heA0o5.A2O(Layout.Alignment.ALIGN_NORMAL);
                    anonymousClass273A014.A2P(c2heA0o5.A2N());
                    c26uA01.A2O(anonymousClass273A014);
                }
            }
            mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            if (mobileConfigUnsafeContext.Ac4(2342163400152924471L)) {
                c9km = null;
            } else {
                Object objA05 = AbstractC272018e.A05(68107);
                Context contextA00 = C41681s6.A00(c41681s6);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                if (zA0q && (interfaceC182638if instanceof C85T)) {
                    if (threadSummary == null || threadSummary.A1p == null) {
                        C85T c85t3 = (C85T) interfaceC182638if;
                        C85S c85s = c85t3.A00;
                        EnumC198309Yl enumC198309Yl = EnumC198309Yl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                        EnumC198309Yl enumC198309Yl2 = (EnumC198309Yl) c85s.A0h(enumC198309Yl, -1695123733);
                        if (enumC198309Yl2 == null) {
                            enumC198309Yl2 = enumC198309Yl;
                        }
                        if (enumC198309Yl2 == null) {
                            enumC198309Yl2 = enumC198309Yl;
                        }
                        if (enumC198309Yl2.equals(EnumC198309Yl.GET_QUOTE)) {
                            c9zy = C9ZY.LEAD_FORM_GET_QUOTE;
                            enumC34141dR = EnumC34141dR.A1G;
                            i3 = 2132029364;
                            i4 = 2132029363;
                            a8a = new A8A(contextA00, enumC198309Yl2, fbUserSession, threadKey, 2);
                        } else {
                            if (enumC198309Yl2.equals(EnumC198309Yl.BOOK_NOW)) {
                                c9zy = C9ZY.LEAD_FORM_BOOK_NOW;
                            } else {
                                C85S c85s2 = c85t3.A00;
                                if (c85s2.hasFieldValue(2057852070) && c85s2.getBooleanValue(2057852070)) {
                                    c9zy = C9ZY.APPOINTMENT_REQUEST;
                                }
                            }
                            enumC34141dR = EnumC34141dR.A0h;
                            i3 = 2132029375;
                            i4 = 2132029374;
                            a8a = new A8A(contextA00, enumC198309Yl2, fbUserSession, threadKey, 3);
                        }
                        arrayListA0t2.add(new C194889Hd(a8a, c9zy, enumC34141dR, i3, i4));
                    }
                    String strA00 = ((C85T) interfaceC182638if).A00();
                    if (strA00 != null) {
                        arrayListA0t2.add(new C194889Hd(new ViewOnClickListenerC34485GaI(contextA00, fbUserSession, threadKey, objA05, strA00, 2), C9ZY.PUBLIC_BROADCAST_CHANNEL, EnumC34141dR.A0d, 2132029355, 2132029356));
                    }
                    if (capabilities.A00(23)) {
                        arrayListA0t2.add(new C194889Hd(new A7t(2, fbUserSession, contextA00, threadKey), C9ZY.VIEW_PROFILE, EnumC34141dR.A1s, 2132029366, 2132029365));
                    }
                }
                if (arrayListA0t2.size() < 2 || !C18N.A1X(C1CO.A08(), 36320390938706229L)) {
                    c9km = null;
                } else {
                    Iterator it = arrayListA0t2.iterator();
                    while (it.hasNext()) {
                        C9ZY c9zy2 = (C9ZY) ((C194889Hd) it.next()).A02;
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC22351AkC.A00(74));
                        if (c62112rgA0A.isSampled()) {
                            AbstractC93754aD.A19(c62112rgA0A, threadKey);
                            AbstractC93744aC.A1A(c62112rgA0A, threadKey.A02);
                            c62112rgA0A.A5q(C8VN.A00, "entrypoint");
                            c62112rgA0A.A5q(c9zy2, "action_type");
                            c62112rgA0A.Beo();
                        }
                        if (c9zy2 == C9ZY.PUBLIC_BROADCAST_CHANNEL) {
                            long jA0w = threadKey.A0w();
                            C272118f.A01(68126);
                            C118315hS.A09(2, jA0w);
                        }
                    }
                    c9km = new C9KM();
                    c9km.A00 = fbUserSession;
                    c9km.A01 = migColorScheme;
                    c9km.A02 = arrayListA0t2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c26uA01.A2P(c9km);
                }
            }
            MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m42.get()).markerStart(5507579);
            if (interfaceC182638if != null && (interfaceC182638if instanceof C85T) && (ht4A0J = C18N.A0J(((C85T) interfaceC182638if).A00, C194319Ex.class, -704430508, 1863632873)) != null && ht4A0J.getBooleanValue(-109284052) && (strA0t = ht4A0J.A0t(-1902590954)) != null && strA0t.length() != 0 && (strA0t2 = ht4A0J.A0t(-1902590954)) != null && !mobileConfigUnsafeContext.Ac4(36324093200454846L)) {
                AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
                AbstractC93744aC.A1E(anonymousClass273A015, EnumC45451zD.A05);
                C2HE c2heA057 = C2H9.A05(c41681s6, 0);
                c2heA057.A2v(true);
                c2heA057.A2b();
                c2heA057.A2V();
                AbstractC165627oS.A1N(migColorScheme, c2heA057, strA0t2);
                anonymousClass273A015.A2P(A02(c41681s6, c2heA057, "secondary_context_item"));
                c26uA01.A2O(anonymousClass273A015);
            }
            MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m42.get()).markerEnd(5507579, (short) 2);
            if (!c1ya.A00() || ThreadKey.A0k(threadKey) || threadSummary == null) {
                if (user != null) {
                    C1CQ c1cq = user.A0e;
                    boolean zA1W = C18O.A1W(c1cq, C1CQ.ARE_FRIENDS);
                    if (z4) {
                        boolean zA1N = AnonymousClass001.A1N(c8ve.A00(fbUserSession, user) ? 1 : 0);
                        if (C8V9.A0K.contains(c1cq) && zA1N && !user.A0r.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1) && !user.A05 && !zA1W) {
                            C196949Pn c196949Pn = new C196949Pn();
                            C195079Ie c195079Ie = new C195079Ie(c196949Pn, c41681s6, 0, 0);
                            c195079Ie.A03 = new String[]{"colorScheme", "fbUserSession", "fragmentManager", "friendRequestSentListener", "launchContextualProfileHelper", "otherUser", "threadKey", "threadSettingsExperimentSettingsHandler", "threadSummary", "xavFriendingEventsLogger"};
                            BitSet bitSetA1D2 = AbstractC93734aB.A1D(10);
                            c195079Ie.A02 = bitSetA1D2;
                            c195079Ie.A01 = c196949Pn;
                            c195079Ie.A00 = c41681s6;
                            bitSetA1D2.clear();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c196949Pn.A01 = fbUserSession;
                            bitSetA1D2.set(1);
                            c196949Pn.A08 = migColorScheme;
                            bitSetA1D2.set(0);
                            c196949Pn.A00 = c0x0;
                            bitSetA1D2.set(2);
                            c196949Pn.A06 = interfaceC30148EAi;
                            bitSetA1D2.set(3);
                            c196949Pn.A07 = c8vi;
                            bitSetA1D2.set(4);
                            c196949Pn.A09 = user;
                            bitSetA1D2.set(5);
                            c196949Pn.A04 = threadKey;
                            bitSetA1D2.set(6);
                            c196949Pn.A03 = c8vc;
                            bitSetA1D2.set(7);
                            c196949Pn.A05 = threadSummary;
                            bitSetA1D2.set(8);
                            c196949Pn.A02 = c8vh;
                            bitSetA1D2.set(9);
                            c26uA01.A2O(c195079Ie);
                        } else if (C8VP.A00.A00() && capabilities.A00(8)) {
                            if (A1M.A00.A00(fbUserSession, threadSummary, user, capabilities)) {
                                C8V9.A06(fbUserSession, c26uA01, c41681s6, migColorScheme);
                            }
                        } else if (!user.A05) {
                            C8V9.A06(fbUserSession, c26uA01, c41681s6, migColorScheme);
                        }
                        C24750yX.A0C(user.A17);
                    }
                }
                if (threadSummary == null) {
                    if (threadSummary.A0A == 0) {
                        if (zA0q && user != null && user.A0D() && !mobileConfigUnsafeContext.Ac4(36325643683846826L) && mobileConfigUnsafeContext.Ac4(36320816140403584L)) {
                            C208989wW c208989wW = (C208989wW) AbstractC165607oQ.A13(c41681s6.A0C, 69063);
                            SpannableString spannableStringA01 = (!C18N.A1X(C1CO.A08(), 36317702289437459L) || interfaceC182638if == null || !(interfaceC182638if instanceof C85T) || ((C85T) interfaceC182638if).A01) ? c208989wW.A01(fbUserSession, StringLocaleUtil.A00(c41681s6.A0P(2132029368), user.A0a.displayName)) : C208989wW.A00(c0x0, fbUserSession, c208989wW, user.A0a.displayName, null);
                            if (spannableStringA01 != null) {
                                C2HE c2heA058 = C2H9.A05(c41681s6, 0);
                                c2heA058.A2q(spannableStringA01);
                                c2heA058.A2s(true);
                                c2heA058.A01.A0J = C29V.A07;
                                c2heA058.A2Z();
                                c2heA058.A2S();
                                c2heA058.A2V();
                                AbstractC93744aC.A1E(c2heA058, EnumC45451zD.A05);
                                c2heA058.A2p(migColorScheme);
                                c26uA01.A2O(c2heA058);
                            }
                        }
                    }
                }
            } else {
                boolean zA1X = threadSummary.A0i.A1X();
                if (zA1X || user == null || (!C8VD.A00(c8vd, threadSummary, user) && !user.A0C())) {
                    if (!zA1X) {
                        if (user != null) {
                            if (C8VD.A00(c8vd, threadSummary, user)) {
                                z4 = c9km == null || !mobileConfigUnsafeContext.AcD(C1DO.A0A, 36320390939296056L);
                                C1CQ c1cq2 = user.A0e;
                                boolean zA1W2 = C18O.A1W(c1cq2, C1CQ.ARE_FRIENDS);
                                if (z4) {
                                }
                                if (threadSummary == null) {
                                }
                            }
                        }
                        if (threadSummary.A0A == 0) {
                        }
                    }
                    if (user != null) {
                    }
                    if (threadSummary == null) {
                    }
                }
            }
            if (C24750yX.areEqual(C18O.A0g(threadKey), "272444046603812")) {
                C2HE c2heA059 = C2H9.A05(c41681s6, 0);
                AbstractC165607oQ.A1P(c41681s6, c2heA059, 2132019966);
                c2heA059.A2c();
                c2heA059.A2S();
                c2heA059.A2V();
                AbstractC93744aC.A1E(c2heA059, EnumC45451zD.A07);
                c2heA059.A2p(migColorScheme);
                c26uA01.A2O(c2heA059);
                C2HE c2heA0510 = C2H9.A05(c41681s6, 0);
                int iAwF = migColorScheme.AwF();
                Context contextA0D = C18N.A0D();
                String strA0t6 = C18N.A0t(contextA0D, 2132019968);
                String strA14 = AbstractC165627oS.A14(contextA0D, strA0t6, 2132019967);
                int iA082 = AbstractC18130li.A08(strA14, strA0t6, 0, true);
                SpannableString spannableString = new SpannableString(strA14);
                int length = strA0t6.length() + iA082;
                if (iA082 != -1 && length < spannableString.length()) {
                    spannableString.setSpan(new ForegroundColorSpan(iAwF), iA082, length, 17);
                    spannableString.setSpan(new StyleSpan(1), iA082, length, 17);
                }
                CharSequence charSequenceSubSequence = spannableString.subSequence(0, spannableString.length());
                C24750yX.A0C(charSequenceSubSequence);
                c2heA0510.A2q(charSequenceSubSequence);
                c2heA0510.A2s(true);
                c2heA0510.A01.A0J = C29V.A07;
                c2heA0510.A2Z();
                c2heA0510.A2S();
                c2heA0510.A2V();
                AbstractC93744aC.A1E(c2heA0510, enumC45451zD);
                c2heA0510.A2p(migColorScheme);
                c26uA01.A2O(c2heA0510);
            }
            if (aa2 != null) {
                Context contextA002 = C41681s6.A00(c41681s6);
                AbstractC272018e.A07(contextA002, 66203);
                if (!enumC28011By.A03() && ((ThreadKey.A0n(threadKey) || ThreadKey.A0a(threadKey)) && (C2TH.A07(threadSummary) || (threadSummary != null && threadSummary.A29)))) {
                    AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c41681s6, null);
                    EnumC45451zD enumC45451zD6 = EnumC45451zD.A04;
                    AbstractC93744aC.A1D(anonymousClass273A016, enumC45451zD6);
                    AbstractC93744aC.A1E(anonymousClass273A016, enumC45451zD6);
                    if (threadSummary != null) {
                        boolean z5 = ThreadKey.A0a(threadSummary.A0i);
                        String str4 = z5 ? "CommunityChat" : C2TH.A04(threadSummary) ? "Public_Chat" : "Core";
                        C200699ff c200699ff = new C200699ff();
                        c200699ff.A09 = str4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c200699ff.A04 = fbUserSession;
                        c200699ff.A00 = contextA002;
                        c200699ff.A08 = capabilities;
                        c200699ff.A06 = threadKey;
                        c200699ff.A03 = c0x0;
                        c200699ff.A02 = c0x02;
                        c200699ff.A05 = interfaceC187048r6;
                        c200699ff.A07 = threadSummary;
                        c200699ff.A01 = abstractC10740Re;
                        InterfaceC22223Ai0 interfaceC22223Ai0 = ((C97Y) C1Y5.A00("com_facebook_messaging_contextbanner_plugins_interfaces_grouppromptaccessory_GroupPromptContextBannerAccessoryInterfaceSpec", str4, new Object[]{fbUserSession, contextA002, capabilities, threadKey, c0x0, c0x02, interfaceC187048r6, threadSummary, abstractC10740Re})).A00;
                        C09U c09uA00 = C09T.A00(interfaceC22223Ai0.B1f());
                        while (c09uA00.hasNext()) {
                            String str5 = (String) c09uA00.next();
                            if (interfaceC22223Ai0.B0O(str5) != null && interfaceC22223Ai0.B3E(str5) != null) {
                                C190168xV c190168xV = new C190168xV(c41681s6, new C190158xU());
                                C190158xU c190158xU = c190168xV.A01;
                                c190158xU.A04 = fbUserSession;
                                BitSet bitSet2 = c190168xV.A02;
                                bitSet2.set(2);
                                EnumC34141dR enumC34141dRB0O = interfaceC22223Ai0.B0O(str5);
                                C24750yX.A0F(enumC34141dRB0O);
                                c190168xV.A2Q(enumC34141dRB0O);
                                c190168xV.A2O(interfaceC22223Ai0.AX1(str5));
                                c190168xV.A2A(interfaceC22223Ai0.BIP(str5));
                                c190168xV.A2P(interfaceC22223Ai0.AvH(str5));
                                c190158xU.A06 = migColorScheme;
                                bitSet2.set(1);
                                View.OnClickListener onClickListenerB3E = interfaceC22223Ai0.B3E(str5);
                                C24750yX.A0F(onClickListenerB3E);
                                c190158xU.A03 = onClickListenerB3E;
                                bitSet2.set(3);
                                anonymousClass273A016.A2O(c190168xV);
                            }
                        }
                        c1gb = anonymousClass273A016.A00;
                    }
                }
                c26uA01.A2P(c1gb);
            }
            return c26uA01.A00;
        }
        if (strValueOf2 != null && strValueOf != null) {
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            c26uA013.A0N();
            c26uA013.A15(migColorScheme.BHB());
            EnumC45451zD enumC45451zD7 = EnumC45451zD.A05;
            AbstractC165617oR.A1D(c26uA013, enumC45451zD7);
            AbstractC165617oR.A1B(c26uA013, enumC45451zD7);
            AnonymousClass277 anonymousClass2773 = AnonymousClass277.START;
            EnumC45451zD enumC45451zD8 = EnumC45451zD.A07;
            C18O.A13(c26uA013, enumC45451zD8, anonymousClass2773);
            C18O.A13(c26uA013, enumC45451zD8, AnonymousClass277.LEFT);
            C18O.A13(c26uA013, enumC45451zD8, AnonymousClass277.END);
            C18O.A13(c26uA013, enumC45451zD8, AnonymousClass277.RIGHT);
            c26uA013.A2R(c28u);
            anonymousClass273A012.A2O(c26uA013);
        }
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        c26uA014.A15(migColorScheme.AbC());
        c26uA014.A2Q(c28u);
        EnumC45451zD enumC45451zD9 = EnumC45451zD.A05;
        C18O.A13(c26uA014, enumC45451zD9, anonymousClass277);
        AnonymousClass273 anonymousClass273A017 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A017.A2R(c28u);
        anonymousClass273A017.A2Q(c28u);
        C17340kF c17340kF2 = AbstractC41831JpM.A00;
        I1T i1t2 = new I1T(c41681s6);
        i1t2.A0s(SY2.A0f);
        i1t2.A0r();
        i1t2.A0t(EnumC40079Izt.SIZE_12);
        ((I13) i1t2).A00 = migColorScheme.B7P();
        AnonymousClass277 anonymousClass2774 = AnonymousClass277.END;
        EnumC45451zD enumC45451zD10 = EnumC45451zD.A09;
        i1t2.A0e(anonymousClass2774, AbstractC165607oQ.A02(enumC45451zD10));
        i1t2.A0e(AnonymousClass277.RIGHT, AbstractC165607oQ.A02(enumC45451zD10));
        anonymousClass273A017.A2P(i1t2.A0T(C8V9.A0I));
        C2HE c2heA0511 = C2H9.A05(c41681s6, 0);
        c2heA0511.A2b();
        c2heA0511.A2U();
        AbstractC165627oS.A1N(migColorScheme, c2heA0511, strA0t5);
        C18O.A13(c2heA0511, enumC45451zD9, anonymousClass2774);
        anonymousClass273A017.A2P(A02(c41681s6, c2heA0511, "fb_tenure_context_item"));
        c26uA014.A2O(anonymousClass273A017);
        anonymousClass273A012.A2O(c26uA014);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A012);
        MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m42.get()).markerEnd(5519484, (short) 2);
        MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m42.get()).markerStart(5511694);
        if (interfaceC182638if != null) {
            C2HE c2heA0522 = C2H9.A05(c41681s6, 0);
            EnumC45451zD enumC45451zD32 = EnumC45451zD.A05;
            AbstractC93744aC.A1E(c2heA0522, enumC45451zD32);
            c2heA0522.A2v(true);
            c2heA0522.A2b();
            c2heA0522.A2U();
            AbstractC165627oS.A1N(migColorScheme, c2heA0522, strA0t4);
            c26uA01.A2P(A02(c41681s6, c2heA0522, "total_likes_context_item"));
            c194259ErA014 = A01(c85t);
            if (c194259ErA014 != null) {
                immutableListM410of = ImmutableList.m410of();
                C24750yX.A0C(immutableListM410of);
                if (!immutableListM410of.isEmpty()) {
                }
            }
        }
        charSequenceA0P = null;
        if (interfaceC182638if != null) {
        }
        if (str == null) {
            if (z) {
            }
        }
        if (user == null) {
            z3 = false;
        }
        if (threadSummary == null) {
        }
        if (interfaceC182638if == null) {
        }
        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
        if (zA00) {
            C2HE c2heA0o32 = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o32.A2b();
            c2heA0o32.A2n(C29V.A07);
            c2heA0o32.A2p(migColorScheme);
            Context context2 = c41681s6.A0C;
            if (user == null) {
            }
            C85F c85f2 = (C85F) C273418w.A0D(c8v7.A04);
            C24750yX.A0F(context2);
            c2heA0o32.A2q(c85f2.A00(context2, fbUserSession, str3, i));
            c2heA0o32.A2Q();
            c2heA0o32.A2C("meta_verified_label");
            c2heA0o32.A0S();
            c2heA0o32.A1d(c41681s6.A0G(C8V9.class, "ContextBannerComponentImpl", new Object[]{user}, 1840809157));
            AbstractC165607oQ.A1L(c26uA01, c2heA0o32);
        }
        if (charSequenceA0P != null) {
        }
        MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m42.get()).markerEnd(5511694, (short) 2);
        if (interfaceC182638if != null) {
            C85T c85t22 = (C85T) interfaceC182638if;
            c85t22.A00.A0t(190792385);
            c85t22.A00.A0t(-1279865016);
            c194259ErA01 = A01(c85t22);
            if (c194259ErA01 != null) {
                C2HE c2heA0532 = C2H9.A05(c41681s6, 0);
                AbstractC93744aC.A1E(c2heA0532, EnumC45451zD.A05);
                EnumC45451zD enumC45451zD42 = EnumC45451zD.A09;
                AbstractC165617oR.A1I(c2heA0532, enumC45451zD42);
                AbstractC165617oR.A1E(c2heA0532, enumC45451zD42);
                c2heA0532.A2b();
                c2heA0532.A2V();
                c2heA0532.A2p(migColorScheme);
                AbstractC165607oQ.A1P(c41681s6, c2heA0532, 2132031466);
                c2heA0532.A2Q();
                c26uA01.A2P(A02(c41681s6, c2heA0532, "recent_review_context_item"));
                C2HE c2heA0542 = C2H9.A05(c41681s6, 0);
                AbstractC165617oR.A1I(c2heA0542, enumC45451zD42);
                AbstractC165617oR.A1E(c2heA0542, enumC45451zD42);
                AbstractC165617oR.A1G(c2heA0542, enumC45451zD42);
                c2heA0542.A2b();
                c2heA0542.A2V();
                c2heA0542.A2p(migColorScheme);
                c2heA0542.A2q(strA0t3);
                c2heA0542.A2g(2);
                c2heA0542.A2Q();
                c26uA01.A2P(A02(c41681s6, c2heA0542, "most_helpful_review_context_item"));
            }
        }
        if (user == null) {
        }
        if (interfaceC182638if != null) {
        }
        C272118f.A01(68133);
        zA0q = ThreadKey.A0q(threadKey);
        if (zA0q) {
            C2HE c2heA0562 = C2H9.A05(c41681s6, 0);
            c2heA0562.A2b();
            c2heA0562.A2n(C29V.A07);
            c2heA0562.A2g(4);
            c2heA0562.A2p(migColorScheme);
            AbstractC165607oQ.A1P(c41681s6, c2heA0562, 2132019533);
            c2heA0562.A2Q();
            c2heA0562.A2C(null);
            c2heA0562.A0S();
            c2heA0562.A2v(false);
            c2heA0562.A1a(c41681s6.A0E(C8V9.class, "ContextBannerComponentImpl", -656345590));
            c2heA0562.A1d(c41681s6.A0E(C8V9.class, "ContextBannerComponentImpl", -951491897));
            AbstractC165607oQ.A1L(c26uA01, c2heA0562);
        }
        if (interfaceC182638if instanceof C8V8) {
            immutableList = c200169dSA00.A01;
            if (C0DB.A00(immutableList)) {
            }
        }
        mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA082;
        if (mobileConfigUnsafeContext.Ac4(2342163400152924471L)) {
        }
        MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m42.get()).markerStart(5507579);
        if (interfaceC182638if != null) {
            AnonymousClass273 anonymousClass273A0152 = AbstractC474926y.A01(c41681s6, null);
            AbstractC93744aC.A1E(anonymousClass273A0152, EnumC45451zD.A05);
            C2HE c2heA0572 = C2H9.A05(c41681s6, 0);
            c2heA0572.A2v(true);
            c2heA0572.A2b();
            c2heA0572.A2V();
            AbstractC165627oS.A1N(migColorScheme, c2heA0572, strA0t2);
            anonymousClass273A0152.A2P(A02(c41681s6, c2heA0572, "secondary_context_item"));
            c26uA01.A2O(anonymousClass273A0152);
        }
        MessagingPerformanceLogger.A09((MessagingPerformanceLogger) c0m42.get()).markerEnd(5507579, (short) 2);
        if (c1ya.A00()) {
            if (user != null) {
            }
            if (threadSummary == null) {
            }
        }
        if (C24750yX.areEqual(C18O.A0g(threadKey), "272444046603812")) {
        }
        if (aa2 != null) {
        }
        return c26uA01.A00;
    }

    public static C194259Er A01(C85T c85t) {
        return (C194259Er) c85t.A00.A0w().A0L(-1705553182, C194259Er.class, 369784460);
    }

    public static C2H9 A02(C41681s6 c41681s6, C2HE c2he, String str) {
        c2he.A2C(str);
        c2he.A0S();
        c2he.A1d(c41681s6.A0E(C8V9.class, "ContextBannerComponentImpl", -1263183385));
        return c2he.A2N();
    }
}
