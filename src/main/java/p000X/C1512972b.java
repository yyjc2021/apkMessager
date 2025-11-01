package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.stickers.model.Sticker;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.stickersuggestions.event.StickerSuggestionsHintClickEvent;
import com.facebook.xapp.messaging.composer.stickersuggestions.event.StickerSuggestionsHintImpressionEvent;
import com.facebook.xapp.messaging.profiledirectory.model.ProfileDirectorySummary;
import com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutStart;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.72b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1512972b extends C1H4 {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final C70K A02;
    public final InterfaceC164877mu A03;
    public final EB6 A04;
    public final C137236bs A05;
    public final C1509270l A06;
    public final C72W A07;
    public final C70B A08;
    public final C70H A09;
    public final AnonymousClass705 A0A;
    public final C146356sR A0B;
    public final C147186tn A0C;
    public final boolean A0D;
    public final Fragment A0E;
    public final BTM A0F;
    public final C52052Sj A0G;
    public final C52052Sj A0H;
    public final C52052Sj A0I;
    public final C29X A0J;
    public final C70J A0K;
    public final AnonymousClass714 A0L;
    public final C72X A0M;
    public final C141166iz A0N;
    public final AnonymousClass710 A0O;
    public final C72Z A0P;
    public final C72Y A0Q;
    public final C6BA A0R;
    public final Emoji A0S;
    public final Capabilities A0T;
    public final C70O A0U;
    public final C1509670p A0V;
    public final C72C A0W;
    public final C70x A0X;
    public final C70I A0Y;
    public final C1509870t A0Z;
    public final C1508870h A0a;
    public final C72A A0b;
    public final C70D A0c;
    public final C1509470n A0d;
    public final C70F A0e;
    public final C70E A0f;
    public final C70C A0g;
    public final C70L A0h;
    public final C70M A0i;
    public final C1509170k A0j;
    public final C1509570o A0k;
    public final AnonymousClass716 A0l;
    public final C70N A0m;
    public final AnonymousClass704 A0n;
    public final C1510070w A0o;
    public final C1509770r A0p;
    public final C72B A0q;
    public final Integer A0r;
    public final List A0s;
    public final C0K4 A0t;
    public final C0K4 A0u;
    public final boolean A0v;
    public final boolean A0w;
    public final boolean A0x;
    public final boolean A0y;
    public final boolean A0z;
    public final boolean A10;
    public final boolean A11;
    public final boolean A12;
    public final boolean A13;
    public final boolean A14;

    public C1512972b(Fragment fragment, FbUserSession fbUserSession, BTM btm, C52052Sj c52052Sj, C52052Sj c52052Sj2, C52052Sj c52052Sj3, C29X c29x, C70J c70j, ThreadKey threadKey, AnonymousClass714 anonymousClass714, C72X c72x, C141166iz c141166iz, AnonymousClass710 anonymousClass710, C72Z c72z, C72Y c72y, C6BA c6ba, Emoji emoji, Capabilities capabilities, C70O c70o, C1509670p c1509670p, C72C c72c, C70x c70x, C70K c70k, InterfaceC164877mu interfaceC164877mu, C70I c70i, C1509870t c1509870t, EB6 eb6, C137236bs c137236bs, C1508870h c1508870h, C1509270l c1509270l, C72A c72a, C70D c70d, C1509470n c1509470n, C70F c70f, C70E c70e, C70C c70c, C70L c70l, C72W c72w, C70M c70m, C1509170k c1509170k, C1509570o c1509570o, AnonymousClass716 anonymousClass716, C70N c70n, AnonymousClass704 anonymousClass704, C70B c70b, C70H c70h, C1510070w c1510070w, C1509770r c1509770r, AnonymousClass705 anonymousClass705, C146356sR c146356sR, C147186tn c147186tn, C72B c72b, Integer num, List list, C0K4 c0k4, C0K4 c0k42, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        C24750yX.A0G(c70o, 4);
        AbstractC93764aE.A14(c70k, c70n, c147186tn);
        C18O.A1Q(c1508870h, 8, c70d);
        AbstractC93764aE.A15(c70e, c1509770r, c70f);
        C24750yX.A0G(c70c, 13);
        C24750yX.A0G(c70l, 14);
        AbstractC93764aE.A0l(15, c70m, c1509170k, c1509270l);
        C24750yX.A0G(c1509470n, 18);
        C24750yX.A0G(anonymousClass704, 19);
        C24750yX.A0G(c70b, 20);
        C24750yX.A0G(c70h, 21);
        C24750yX.A0G(c70i, 22);
        C24750yX.A0G(anonymousClass705, 23);
        C24750yX.A0G(c1509870t, 24);
        C24750yX.A0G(c1510070w, 25);
        C24750yX.A0G(c1509570o, 26);
        C24750yX.A0G(c1509670p, 27);
        C24750yX.A0G(c52052Sj, 29);
        C24750yX.A0G(c52052Sj3, 31);
        C24750yX.A0G(list, 34);
        this.A00 = fbUserSession;
        this.A0R = c6ba;
        this.A05 = c137236bs;
        this.A0U = c70o;
        this.A02 = c70k;
        this.A0m = c70n;
        this.A0C = c147186tn;
        this.A0a = c1508870h;
        this.A0c = c70d;
        this.A0f = c70e;
        this.A0p = c1509770r;
        this.A0e = c70f;
        this.A0g = c70c;
        this.A0h = c70l;
        this.A0i = c70m;
        this.A0j = c1509170k;
        this.A06 = c1509270l;
        this.A0d = c1509470n;
        this.A0n = anonymousClass704;
        this.A08 = c70b;
        this.A09 = c70h;
        this.A0Y = c70i;
        this.A0A = anonymousClass705;
        this.A0Z = c1509870t;
        this.A0o = c1510070w;
        this.A0k = c1509570o;
        this.A0V = c1509670p;
        this.A0B = c146356sR;
        this.A0G = c52052Sj;
        this.A0H = c52052Sj2;
        this.A0I = c52052Sj3;
        this.A01 = threadKey;
        this.A0T = capabilities;
        this.A0s = list;
        this.A04 = eb6;
        this.A0D = z;
        this.A0S = emoji;
        this.A0N = c141166iz;
        this.A11 = z2;
        this.A0b = c72a;
        this.A0l = anonymousClass716;
        this.A0X = c70x;
        this.A0O = anonymousClass710;
        this.A0L = anonymousClass714;
        this.A0q = c72b;
        this.A0W = c72c;
        this.A10 = z3;
        this.A13 = z4;
        this.A03 = interfaceC164877mu;
        this.A0v = z5;
        this.A0w = z6;
        this.A0y = z7;
        this.A0r = num;
        this.A0E = fragment;
        this.A0z = z8;
        this.A14 = z9;
        this.A12 = z10;
        this.A07 = c72w;
        this.A0M = c72x;
        this.A0Q = c72y;
        this.A0P = c72z;
        this.A0K = c70j;
        this.A0F = btm;
        this.A0x = z11;
        this.A0J = c29x;
        this.A0t = c0k4;
        this.A0u = c0k42;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C1H4 A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C141166iz c141166iz, C5NW c5nw, C72C c72c, C137236bs c137236bs, int i) {
        int i2;
        int i3;
        int i4;
        boolean z = C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323964355236919L) || C18N.A1X(C1CO.A03(), 72341950942421011L);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        if (!z) {
            C29X c29xA01 = C61692qy.A01(new C29X(null, new C61672qw(num, 0.0f, 1)), C0RG.A00, AbstractC168877uz.A00(AbstractC480329m.A00(interfaceC881248q)), 2);
            long jA05 = C18O.A05(EnumC45451zD.A07);
            C41681s6 c41681s6AgU = interfaceC881248q.AgU();
            if (c141166iz != null) {
                boolean zA0B = A0B();
                i2 = C01882._name_removed__res_0x7f19002c;
                if (!zA0B) {
                    i2 = C01882._name_removed__res_0x7f19000d;
                }
            }
            C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A06, 0, jA05), C0RG.A07, 0, AbstractC480029j.A05(new C479229a(c41681s6AgU), i2));
            if (c72c == null || !c72c.A01) {
                return new C25113Bqg(null, fbUserSession, C61682qx.A00(c29xA00, C0RG.A0B, 0, Double.doubleToRawLongBits(4.0d)), C29T.A0C, c5nw.A00, new C22450Alq(c137236bs, 43), new C22450Alq(c137236bs, 44), i, C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341332462476080L), false, false);
            }
            C22450Alq c22450Alq = new C22450Alq(c137236bs, 42);
            C24180Bbd c24180Bbd = new C24180Bbd();
            c24180Bbd.A00 = fbUserSession;
            c24180Bbd.A01 = c29xA00;
            c24180Bbd.A02 = c22450Alq;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c24180Bbd;
        }
        C29X c29xA002 = C61672qw.A00(new C29X(null, new C61672qw(num, 0.0f, 1)), C0RG.A0Y, 1.0f, 1);
        boolean z2 = false;
        if (c72c != null && c72c.A01) {
            z2 = true;
        }
        C25113Bqg c25113Bqg = new C25113Bqg(ImageView.ScaleType.CENTER, fbUserSession, c29xA002, C29T.A03, c5nw.A00, new C22450Alq(c137236bs, 46), new C22450Alq(c137236bs, 47), c5nw.CsH(C0RG.A0l), false, true, z2);
        int iCsH = z2 ? c5nw.CsH(C0RG.A0K) : c5nw.CsH(C0RG.A0L);
        long jA052 = C18O.A05(EnumC45451zD.A04);
        long jA053 = C18O.A05(EnumC45451zD.A05);
        C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
        if (c141166iz != null) {
            boolean zA0B2 = A0B();
            i3 = C01882._name_removed__res_0x7f190058;
            if (!zA0B2) {
                i3 = C01882._name_removed__res_0x7f190004;
            }
        }
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, C0RG.A0H, 0, AbstractC480029j.A05(new C479229a(c41681s6AgU2), i3)), C0RG.A09, 0, jA052), C0RG.A0B, 0, jA053), C0RG.A1G, 0, Double.doubleToRawLongBits(6.0d)), C0RG.A02, 0, Double.doubleToRawLongBits(10.0d));
        Integer numValueOf = Integer.valueOf(iCsH);
        if (c141166iz != null) {
            boolean zA0B3 = A0B();
            i4 = C01882._name_removed__res_0x7f190091;
            if (!zA0B3) {
                i4 = C01882._name_removed__res_0x7f190015;
            }
        }
        return new C24949Bo2(c25113Bqg, c29xA003, numValueOf, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C29X A06(InterfaceC881248q interfaceC881248q, C70z c70z) {
        InterfaceC75743dY c61682qx;
        int iOrdinal = c70z.ordinal();
        C29X c29xA00 = null;
        if (iOrdinal == 6 || iOrdinal == 7) {
            C29Y c29y = C29X.A02;
            C29X c29xA002 = C61672qw.A00(C61692qy.A01(null, C0RG.A00, AbstractC168877uz.A00(AbstractC480329m.A00(interfaceC881248q)), 2), C0RG.A0C, 0.0f, 1);
            long jA05 = C18O.A05(EnumC45451zD.A07);
            C41681s6 c41681s6AgU = interfaceC881248q.AgU();
            if (this.A0N != null) {
                boolean zA0B = A0B();
                int i = C01882._name_removed__res_0x7f19002c;
                if (!zA0B) {
                    i = C01882._name_removed__res_0x7f19000d;
                }
                long jA052 = AbstractC480029j.A05(new C479229a(c41681s6AgU), i);
                c29xA00 = C61682qx.A00(c29xA002, C0RG.A06, 0, jA05);
                c61682qx = new C61682qx(C0RG.A07, 0, jA052);
            }
        } else {
            C29Y c29y2 = C29X.A02;
            c61682qx = new C61692qy(C0RG.A00, AbstractC168877uz.A00(AbstractC480329m.A00(interfaceC881248q)), 2);
        }
        return new C29X(c29xA00, c61682qx);
    }

    private final C9OX A07(InterfaceC881248q interfaceC881248q, C168837uv c168837uv, boolean z) {
        C186398pv c186398pv;
        AnonymousClass716 anonymousClass716 = this.A0l;
        if (anonymousClass716 != null && (c186398pv = anonymousClass716.A00) != null) {
            ThreadKey threadKey = this.A01;
            if (threadKey.A18()) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                List list = (List) c186398pv.A00;
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator it = list.iterator();
                if (z) {
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (C24750yX.areEqual(((C9HX) next).A09, AbstractC165597oP.A00(500))) {
                            arrayListA0t2.add(next);
                        }
                    }
                } else {
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        if (((C9HX) next2).A07 != null) {
                            arrayListA0t2.add(next2);
                        }
                    }
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.addAll(arrayListA0t2);
                arrayListA0t.addAll(C1C4.A01(builder));
                FbUserSession fbUserSession = this.A00;
                C147186tn c147186tn = this.A0C;
                InterfaceC22548AnS interfaceC22548AnS = c147186tn.A03;
                C24750yX.A0C(interfaceC22548AnS);
                return new C9OX(fbUserSession, C9YD.A02, c168837uv.A01(AbstractC480329m.A00(interfaceC881248q), fbUserSession, threadKey, c147186tn, null, arrayListA0t, false, false), interfaceC22548AnS, null, threadKey.A16() ? null : C51R.A8m, (C139736gO) C273418w.A0D(((C205509oy) AbstractC272018e.A05(66301)).A00), null, c168837uv.A02(fbUserSession, threadKey, arrayListA0t), anonymousClass716.A01, arrayListA0t2, new C22399Akz(this, 24), false, false, false, false, false, false, false);
            }
        }
        return null;
    }

    private final C9HI A08(InterfaceC881248q interfaceC881248q, MigColorScheme migColorScheme, boolean z) {
        int iAp2 = migColorScheme.Ap2();
        boolean z2 = migColorScheme instanceof DarkColorScheme;
        Context contextA00 = AbstractC480329m.A00(interfaceC881248q);
        int i = C01903.background;
        if (z2) {
            i = C01903.background_dark;
        }
        Drawable drawable = contextA00.getDrawable(i);
        int iB7S = migColorScheme.B7S();
        Typeface typefaceA00 = AbstractC49822Hj.A04(C29T.A03).A00(AbstractC480329m.A00(interfaceC881248q));
        int iB7S2 = migColorScheme.B7S();
        C29T c29t = C29T.A02;
        long jFloatToRawIntBits = Float.floatToRawIntBits(AbstractC49822Hj.A03(c29t).textSizeSp) | 9221683186994511872L;
        Typeface typefaceA002 = AbstractC49822Hj.A04(c29t).A00(AbstractC480329m.A00(interfaceC881248q));
        long jA05 = C18O.A05(EnumC45451zD.A07);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        long jA052 = C18O.A05(enumC45451zD);
        int iBCT = migColorScheme.BCT();
        long jFloatToRawIntBits2 = Float.floatToRawIntBits(AbstractC49822Hj.A03(c29t).textSizeSp) | 9221683186994511872L;
        Typeface typefaceA003 = AbstractC49822Hj.A04(c29t).A00(AbstractC480329m.A00(interfaceC881248q));
        C195349Jh c195349JhA05 = C196989Pr.A05(interfaceC881248q.AgU());
        c195349JhA05.A28("android.widget.Button");
        c195349JhA05.A2P(migColorScheme);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c195349JhA05, new C29X(null, new C61692qy(C0RG.A00, C28u.FLEX_END, 1)));
        c195349JhA05.A17(2132035599);
        c195349JhA05.A0L();
        c195349JhA05.A01.A04 = false;
        c195349JhA05.A0t(enumC45451zD.A00());
        c195349JhA05.A01.A00 = C9YR.A04;
        C196989Pr c196989PrA2N = c195349JhA05.A2N();
        C24750yX.A0C(c196989PrA2N);
        int iBHB = migColorScheme.BHB();
        int iB7P = migColorScheme.B7P();
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
        long jA053 = C18O.A05(enumC45451zD);
        C18O.A1Q(typefaceA00, 6, typefaceA002);
        C9HI c9hi = new C9HI();
        c9hi.A0K = z;
        c9hi.A01 = iAp2;
        c9hi.A0I = drawable;
        c9hi.A06 = iB7S;
        c9hi.A0E = Float.floatToRawIntBits(AbstractC49822Hj.A03(r1).textSizeSp) | 9221683186994511872L;
        c9hi.A0H = typefaceA00;
        c9hi.A03 = iB7S2;
        c9hi.A0C = jFloatToRawIntBits;
        c9hi.A0G = typefaceA002;
        c9hi.A09 = jA05;
        c9hi.A0A = jA052;
        c9hi.A02 = iBCT;
        c9hi.A07 = jFloatToRawIntBits2;
        c9hi.A0F = typefaceA003;
        c9hi.A0J = c196989PrA2N;
        c9hi.A04 = iBHB;
        c9hi.A05 = iB7P;
        c9hi.A0D = jDoubleToRawLongBits;
        c9hi.A08 = jA053;
        c9hi.A0B = jDoubleToRawLongBits;
        c9hi.A00 = 70.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9hi;
    }

    public static final C196479Nq A09(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, InterfaceC22548AnS interfaceC22548AnS, C4H5 c4h5, EnumC134246Ry enumC134246Ry, Integer num, Integer num2, int i, boolean z) {
        if (!z) {
            return null;
        }
        int iCsH = interfaceC22548AnS.CsH(C0RG.A0c);
        int iCsH2 = interfaceC22548AnS.CsH(C0RG.A0e);
        Integer num3 = C0RG.A0Q;
        return new C196479Nq(c45761zk.A0A(enumC34131dQ, interfaceC22548AnS.CsH(num3)), null, c4h5, enumC134246Ry, num, num2, i, iCsH, iCsH2, interfaceC22548AnS.CsH(num3), interfaceC22548AnS.CsH(C0RG.A0H), true);
    }

    public static final void A0A(C1512972b c1512972b, EnumC25928CKa enumC25928CKa, C166767qn c166767qn, C168847uw c168847uw, EnumC170477xf enumC170477xf, Function0 function0) {
        int iOrdinal = enumC170477xf.ordinal();
        C2ON c2on = iOrdinal != 6 ? iOrdinal != 7 ? C2ON.A0c : C2ON.A0a : C2ON.A0b;
        Fragment fragment = c1512972b.A0E;
        if (fragment != null) {
            Context context = c1512972b.A05.A00;
            C0X0 childFragmentManager = fragment.getChildFragmentManager();
            C24750yX.A0C(childFragmentManager);
            c166767qn.A01(context, childFragmentManager, c2on, enumC25928CKa, c1512972b.A01, enumC170477xf, C160327fK.A00, C160337fL.A00, new L8D(28, c168847uw, fragment, c1512972b), new C22399Akz(function0, 30), false);
        }
    }

    public static boolean A0B() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
    }

    public static boolean A0C(C2JG c2jg) {
        return ((Boolean) c2jg.A00()).booleanValue();
    }

    public static final boolean A0D(C1509270l c1509270l, AnonymousClass704 anonymousClass704) {
        if (c1509270l.A03) {
            return false;
        }
        ImmutableList immutableList = anonymousClass704.A01;
        C24750yX.A0C(immutableList);
        return !immutableList.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x044a A[PHI: r103
      0x044a: PHI (r103v10 int) = (r103v0 int), (r103v11 int) binds: [B:931:0x2225, B:133:0x0448] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x09e6  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0a00  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0acb  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0c00  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0c40  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0d1d  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0f0d  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0f6f  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x1001  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x1007  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x100a  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x100d  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x1010  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x10b0  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x10b3  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x10b5  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x1185  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x118a A[PHI: r111
      0x118a: PHI (r111v9 int) = (r111v6 int), (r111v10 int) binds: [B:498:0x1188, B:496:0x1183] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x1193 A[PHI: r111
      0x1193: PHI (r111v8 int) = (r111v6 int), (r111v9 int) binds: [B:498:0x1188, B:500:0x1191] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:504:0x123a  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x1303  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x13b3  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x145b  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x14ea  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x1529  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x154e  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x15b7  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x15bf  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x15c2  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x1609  */
    /* JADX WARN: Removed duplicated region for block: B:604:0x161d  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x166b  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x1673  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x1696  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x169b A[PHI: r112
      0x169b: PHI (r112v6 int) = (r112v1 int), (r112v7 int) binds: [B:629:0x1699, B:627:0x1694] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:632:0x16af A[PHI: r112
      0x16af: PHI (r112v5 int) = (r112v1 int), (r112v6 int) binds: [B:629:0x1699, B:631:0x16ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:634:0x16b4 A[PHI: r111 r112
      0x16b4: PHI (r111v1 int) = (r111v4 int), (r111v5 int) binds: [B:633:0x16b2, B:631:0x16ad] A[DONT_GENERATE, DONT_INLINE]
      0x16b4: PHI (r112v2 int) = (r112v5 int), (r112v6 int) binds: [B:633:0x16b2, B:631:0x16ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:636:0x16c8 A[PHI: r111 r112
      0x16c8: PHI (r111v3 int) = (r111v1 int), (r111v4 int) binds: [B:635:0x16c6, B:633:0x16b2] A[DONT_GENERATE, DONT_INLINE]
      0x16c8: PHI (r112v4 int) = (r112v2 int), (r112v5 int) binds: [B:635:0x16c6, B:633:0x16b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:644:0x17a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x18cc  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x1955  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x19ce  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x1a1a  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x1ab3  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x1ada  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x1af9  */
    /* JADX WARN: Removed duplicated region for block: B:726:0x1afc  */
    /* JADX WARN: Removed duplicated region for block: B:727:0x1aff  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x1b02  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x1b05  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x1b0b  */
    /* JADX WARN: Removed duplicated region for block: B:732:0x1b1e  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x1b81  */
    /* JADX WARN: Removed duplicated region for block: B:746:0x1b94  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x1b98 A[PHI: r101
      0x1b98: PHI (r101v9 boolean) = (r101v5 boolean), (r101v10 boolean) binds: [B:747:0x1b96, B:745:0x1b92] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:752:0x1baf A[PHI: r101
      0x1baf: PHI (r101v8 boolean) = (r101v6 boolean), (r101v9 boolean) binds: [B:773:0x1c51, B:751:0x1bad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:760:0x1bd3  */
    /* JADX WARN: Removed duplicated region for block: B:762:0x1bd7  */
    /* JADX WARN: Removed duplicated region for block: B:765:0x1bdf  */
    /* JADX WARN: Removed duplicated region for block: B:767:0x1be5  */
    /* JADX WARN: Removed duplicated region for block: B:769:0x1c3f  */
    /* JADX WARN: Removed duplicated region for block: B:771:0x1c44 A[PHI: r101
      0x1c44: PHI (r101v6 boolean) = (r101v5 boolean), (r101v9 boolean), (r101v9 boolean) binds: [B:747:0x1b96, B:749:0x1ba7, B:751:0x1bad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:776:0x1c59  */
    /* JADX WARN: Removed duplicated region for block: B:841:0x1ec9  */
    /* JADX WARN: Removed duplicated region for block: B:851:0x1f2c  */
    /* JADX WARN: Removed duplicated region for block: B:868:0x1ffd  */
    /* JADX WARN: Removed duplicated region for block: B:879:0x207a  */
    /* JADX WARN: Removed duplicated region for block: B:881:0x208f  */
    /* JADX WARN: Removed duplicated region for block: B:886:0x209a  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x209d  */
    /* JADX WARN: Removed duplicated region for block: B:890:0x20a0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:901:0x20f0  */
    /* JADX WARN: Removed duplicated region for block: B:923:0x21c9  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int i2;
        boolean z5;
        int i3;
        C70z c70z;
        boolean z6;
        float f;
        boolean z7;
        int iIntValue;
        int i4;
        C03R c03r;
        C1GB c168887v0;
        boolean z8;
        C25464Bx2 c25464Bx2;
        C197039Pw c197039Pw;
        C9Q9 c9q9A2N;
        C9NX c9nx;
        String strA08;
        MigColorScheme migColorScheme;
        C186738qX c186738qX;
        Function0 c186788qc;
        Function0 c186688qS;
        C9N3 c9n3;
        C9NQ c9nq;
        AnonymousClass271 anonymousClass271A0g;
        C72B c72b;
        C196409Nj c196409Nj;
        C168897v2 c168897v2;
        C168937v6 c168937v6;
        AnonymousClass271 anonymousClass271A0g2;
        C1GB c1gbA00;
        AnonymousClass271 anonymousClass271A0g3;
        ActionModeCallbackC168917v4 actionModeCallbackC168917v4A00;
        ActionModeCallbackC168917v4 actionModeCallbackC168917v4A002;
        boolean z9;
        int i5;
        C70x c70x;
        boolean z10;
        C24157BbG c24157BbGA02;
        int i6;
        int i7;
        ActionModeCallbackC168917v4 actionModeCallbackC168917v4A003;
        C196509Nt c196509Nt;
        C25101BqU c25101BqU;
        C72X c72x;
        C25101BqU c25101BqU2;
        C70D c70d;
        C25472BxA c25472BxAA2N;
        C70H c70h;
        C25430BwU c25430BwUA2N;
        C26T c26tA0H;
        C1508870h c1508870h;
        C9OJ c9oj;
        ProfileDirectorySummary profileDirectorySummary;
        C72C c72c;
        C72B c72b2;
        List listBuild;
        boolean zA16;
        boolean z11;
        boolean z12;
        C196479Nq c196479Nq;
        C196479Nq c196479NqA09;
        C22537AnH c22537AnH;
        long jA0w;
        String str;
        String str2;
        long jA0w2;
        String str3;
        String str4;
        long jA0w3;
        String str5;
        String str6;
        C72B c72b3;
        AnonymousClass710 anonymousClass710;
        C72Y c72y;
        C72Z c72z;
        C70J c70j;
        C186398pv c186398pv;
        C70x c70x2;
        AnonymousClass710 anonymousClass7102;
        AnonymousClass710 anonymousClass7103;
        int i8 = 0;
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C168727uk.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C168747um.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C160367fO.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C168757un.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C160377fP.A00);
        C2JG c2jgA005 = C2JB.A00(c479229a, C168767uo.A00);
        C2JG c2jgA006 = C2JB.A00(c479229a, C160357fN.A00);
        C2JG c2jgA007 = C2JB.A00(c479229a, C160347fM.A00);
        C2JG c2jgA008 = C2JB.A00(c479229a, C168777up.A00);
        FbUserSession fbUserSession = this.A00;
        C137236bs c137236bs = this.A05;
        C4H5 c4h5 = (C4H5) C2J4.A00(c479229a, new C186568qF(this, 21), new Object[]{fbUserSession, c137236bs});
        InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) C2J4.A00(c479229a, new C186568qF(this, 25), new Object[]{c137236bs});
        InterfaceC12750aj interfaceC12750aj2 = (InterfaceC12750aj) C2J4.A00(c479229a, new C186568qF(this, 23), new Object[]{c137236bs});
        Function0 function0 = (Function0) C2J4.A00(c479229a, new C186568qF(this, 24), new Object[]{c137236bs});
        Object objA00 = C2J4.A00(c479229a, new C186568qF(this, 20), new Object[]{fbUserSession, c137236bs});
        C271818c c271818c = new C271818c(66287);
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        C271918d c271918d = new C271918d(67371);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        AbstractC272018e.A05(68485);
        C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
        C168827uu c168827uu = (C168827uu) C272118f.A01(68506);
        ThreadKey threadKey = this.A01;
        boolean zA13 = threadKey.A13();
        if (zA13 || !C5WA.A00(this.A0B.getText())) {
            z = false;
        } else {
            C24750yX.A0G(fbUserSession, 0);
            z = true;
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052384249030L)) {
            }
        }
        C141166iz c141166iz = this.A0N;
        if (c141166iz != null) {
            z2 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163374889941L);
        }
        AbstractC272018e.A05(68511);
        C168837uv c168837uv = (C168837uv) C272118f.A01(68056);
        C272118f.A01(68070);
        C146316sN c146316sN = (C146316sN) C272118f.A01(69541);
        C147916v2 c147916v2 = (C147916v2) AbstractC29061Hl.A06(fbUserSession, 65996);
        Object objA06 = AbstractC29061Hl.A06(fbUserSession, 68006);
        Object objA05 = AbstractC272018e.A05(66052);
        C40501pk c40501pk = (C40501pk) C272118f.A01(67782);
        C1GB c1gb = null;
        C25W.A01(null, new ComposerOnCreateLayoutStart(threadKey.A0z().hashCode()));
        C147186tn c147186tn = this.A0C;
        InterfaceC22548AnS interfaceC22548AnS = c147186tn.A03;
        C24750yX.A0C(interfaceC22548AnS);
        C5NW c5nw = (C5NW) interfaceC22548AnS;
        C70N c70n = this.A0m;
        C142566lf c142566lf = c70n.A01;
        C9OX c9ox = null;
        if (c142566lf != null) {
            AbstractC272018e.A05(69385);
            C41681s6 c41681s6 = c479229a.A06;
            Context context = c41681s6.A0C;
            C24750yX.A0C(context);
            boolean z13 = threadKey.A1J() && (GQO.A00(context, fbUserSession) || C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36318990789196648L));
            C9OX c9oxA07 = A07(c479229a, c168837uv, false);
            C29Y c29y = C29X.A02;
            C29X c29x = new C29X(null, new C50192Ix(C0RG.A00, new C29709Dx2(c9oxA07, c1075453gA00, this, z13)));
            C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
            if (c9oxA07 != null && z13) {
                c9ox = c9oxA07;
            }
            c2h4.A00(c9ox);
            C195339Jg c195339JgA06 = C9Q5.A06(c2h4.A00);
            c195339JgA06.A2Q(fbUserSession);
            c195339JgA06.A01.A02 = new C49332Fj(new C186608qJ(this, 10));
            c195339JgA06.A2P(c70n.A00);
            c195339JgA06.A2R(c5nw);
            c195339JgA06.A2T(c147186tn);
            c195339JgA06.A2S(c142566lf);
            AbstractC49322Fi.A00(c195339JgA06, this.A0J);
            c2h4.A00(c195339JgA06.A2N());
            return C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
        }
        AnonymousClass705 anonymousClass705 = this.A0A;
        boolean z14 = anonymousClass705.A05;
        int i9 = c147186tn.A00;
        Integer num = C0RG.A0R;
        int iCsH = c5nw.CsH(num);
        Integer num2 = c147186tn.A04;
        int iIntValue2 = num2 != null ? num2.intValue() : c5nw.CsH(C0RG.A0u);
        Integer num3 = C0RG.A00;
        int iCsH2 = c5nw.CsH(num3);
        boolean z15 = this.A0e.A06;
        boolean z16 = z15 || this.A02.A05 || this.A0n.A02 || ((anonymousClass7103 = this.A0O) != null && anonymousClass7103.A04);
        int i10 = (z15 || this.A0n.A02 || ((anonymousClass7102 = this.A0O) != null && anonymousClass7102.A04)) ? iCsH : i9;
        C70L c70l = this.A0h;
        Integer num4 = C0RG.A01;
        C24750yX.A0G(c70l, 0);
        C24750yX.A0G(num4, 1);
        boolean z17 = c70l.A01 > 0;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36314927742919778L);
        boolean z18 = mobileConfigUnsafeContext.AxI(36596402721000705L) == 1;
        C41681s6 c41681s62 = c479229a.A06;
        Context context2 = c41681s62.A0C;
        Resources resources = context2.getResources();
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        int dimensionPixelOffset = resources.getDimensionPixelOffset(enumC45451zD.sizeRes);
        C70B c70b = this.A08;
        int i11 = c70b.A00;
        int dimensionPixelOffset2 = i11;
        if (context2.getResources().getConfiguration().orientation == 2) {
            dimensionPixelOffset2 = i11 - (context2.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190020) + (dimensionPixelOffset * 2));
        }
        C142566lf c142566lf2 = this.A0U.A00;
        C1509170k c1509170k = this.A0j;
        C87V c87v = c1509170k.A00;
        C1509270l c1509270l = this.A06;
        InterfaceC164647mX interfaceC164647mX = c1509270l.A00;
        C7JN c7jn = this.A0d.A00;
        C70K c70k = this.A02;
        boolean z19 = c70k.A05;
        if (!z19) {
            z3 = z14 ? false : true;
        }
        boolean z20 = anonymousClass705.A03;
        boolean z21 = z20 || z19 || ((c70x2 = this.A0X) != null && (c70x2.A01.isEmpty() ^ true));
        boolean zA15 = threadKey.A15();
        C137926d9 c137926d9 = new C137926d9(zA15);
        AnonymousClass716 anonymousClass716 = this.A0l;
        List list = (anonymousClass716 == null || (c186398pv = anonymousClass716.A00) == null) ? null : (List) c186398pv.A00;
        if (this.A0v) {
            z4 = false;
        } else {
            if (!z15) {
                C70H c70h2 = this.A09;
                if ((!c70h2.A05 || !c70h2.A06) && !this.A0f.A00 && !this.A0Y.A00) {
                    C70D c70d2 = this.A0c;
                    if ((!c70d2.A03 || !c70d2.A04) && !this.A0p.A01 && (((anonymousClass710 = this.A0O) == null || !anonymousClass710.A04) && (((c72y = this.A0Q) == null || !c72y.A03) && (((c72z = this.A0P) == null || !c72z.A00) && ((c70j = this.A0K) == null || !c70j.A06))))) {
                    }
                }
            }
            z4 = true;
        }
        if (z15 && this.A14) {
            C29X c29x2 = this.A0J;
            C2GO c2goA00 = C2GL.A00(c41681s62);
            c2goA00.A2P(new C479929i());
            AbstractC49322Fi.A00(c2goA00, c29x2);
            return c2goA00.A2N();
        }
        AnonymousClass710 anonymousClass7104 = this.A0O;
        AnonymousClass704 anonymousClass704 = this.A0n;
        int i12 = i9;
        int i13 = 5;
        C24750yX.A0G(anonymousClass704, 5);
        int i14 = i9;
        if (z16) {
            i14 = iCsH;
        }
        if (anonymousClass7104 == null || !anonymousClass7104.A04) {
            i = iCsH;
            if (!z16) {
                i = i9;
                i2 = i9;
                if (z16) {
                    i2 = iCsH;
                }
            }
        }
        boolean z22 = anonymousClass704.A02;
        if (!z22 && z16) {
            i12 = iCsH;
        }
        C167597sn c167597sn = (C167597sn) AbstractC272018e.A05(68072);
        C146356sR c146356sR = this.A0B;
        String string = c146356sR.getText().toString();
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(string, 1);
        C70z c70z2 = c167597sn.A03(fbUserSession, threadKey, null, string) ? C70z.A09 : C70z.A08;
        C1GB c1719880y = !((C167597sn) AbstractC272018e.A05(68072)).A05(anonymousClass7104, c70z2, c1509270l, c146356sR.getText().toString(), z14) ? null : (anonymousClass7104 == null || !anonymousClass7104.A08) ? new C1719880y(fbUserSession, A06(c479229a, c70z2), c70z2.name(), new L8D(27, c137236bs, c146356sR, c70z2), new C22532AnB(21, c137236bs, c70z2), i) : new C9N2(A06(c479229a, c70z2), new C22450Alq(c137236bs, 40), new C22450Alq(c137236bs, 41), i2);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322976510004815L)) {
            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36325300086659328L)) {
                AnonymousClass714 anonymousClass714 = this.A0L;
                C1510070w c1510070w = this.A0o;
                boolean z23 = this.A11;
                z5 = this.A0w;
                i3 = iIntValue2;
                C271918d c271918d2 = new C271918d(67870);
                C168867uy c168867uy = (C168867uy) AbstractC272018e.A05(66724);
                Sticker sticker = c1510070w.A00;
                C03R c03rA00 = c168867uy.A00(sticker);
                Uri uri = (Uri) c03rA00.first;
                boolean zBooleanValue = ((Boolean) c03rA00.second).booleanValue();
                ArrayList arrayList = new ArrayList();
                C167597sn c167597sn2 = (C167597sn) AbstractC272018e.A05(68072);
                String string2 = c146356sR.getText().toString();
                C24750yX.A0G(string2, 0);
                if (c167597sn2.A03(fbUserSession, threadKey, null, string2)) {
                    C167597sn.A00(c167597sn2);
                    if (C146706t0.A02(threadKey, false)) {
                        c70z = C70z.A03;
                    } else {
                        C167597sn.A00(c167597sn2);
                        if (!zA15) {
                            c70z = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36322976511250012L) ? C70z.A04 : C70z.A02;
                        }
                    }
                    Cloneable c1719880y2 = !((C167597sn) AbstractC272018e.A05(68072)).A05(anonymousClass7104, c70z, c1509270l, c146356sR.getText().toString(), z14) ? null : (anonymousClass7104 == null || !anonymousClass7104.A08) ? new C1719880y(fbUserSession, A06(c479229a, c70z), c70z.name(), new L8D(27, c137236bs, c146356sR, c70z), new C22532AnB(21, c137236bs, c70z), i) : new C9N2(A06(c479229a, c70z), new C22450Alq(c137236bs, 40), new C22450Alq(c137236bs, 41), i2);
                    boolean z24 = c1509270l.A03;
                    z6 = z24;
                    f = 0.0f;
                    if (!z24 && anonymousClass714 != null && anonymousClass714.A01) {
                        C29Y c29y2 = C29X.A02;
                        arrayList.add(new C24950Bo3(fbUserSession, new C29X(new C29X(null, new C61672qw(C0RG.A0C, 0.0f, 1)), new C61692qy(num3, AbstractC168877uz.A00(AbstractC480329m.A00(c479229a)), 2)), new C22450Alq(c137236bs, 45), i14));
                    } else if (c1719880y2 != null) {
                        arrayList.add(c1719880y2);
                    }
                    if (!z14) {
                        boolean z25 = arrayList.isEmpty() ? false : true;
                        if (!A0D(c1509270l, anonymousClass704) || z25 || uri == null || sticker == null) {
                            if (A0D(c1509270l, anonymousClass704)) {
                                C49332Fj c49332Fj = new C49332Fj(new C22399Akz(c137236bs, 28));
                                int iA05 = c45761zk.A05((z20 && z23) ? EnumC34131dQ.A6e : z2 ? EnumC34131dQ.A7E : EnumC34131dQ.A34, EnumC45771zl.SIZE_32);
                                C29Y c29y3 = C29X.A02;
                                arrayList.add(new C168887v0(fbUserSession, c49332Fj, new C29X(new C29X(null, new C61692qy(num3, AbstractC168877uz.A00(AbstractC480329m.A00(c479229a)), 2)), new C61672qw(C0RG.A0C, 0.0f, 1)), iA05, i12));
                            }
                            if (!arrayList.isEmpty()) {
                                c03r = new C03R(null, 0);
                            } else if (anonymousClass7104 == null || !anonymousClass7104.A03) {
                                z7 = false;
                                if (z14) {
                                    final boolean z26 = z7 ? false : true;
                                    final C22403Al3 c22403Al3 = new C22403Al3(5, anonymousClass7104, anonymousClass704);
                                    if (arrayList.size() > 1) {
                                        C0VB.A02(arrayList, new Comparator() { // from class: X.80z
                                            /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
                                            @Override // java.util.Comparator
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final int compare(Object obj, Object obj2) {
                                                int i15;
                                                Function1 function1 = c22403Al3;
                                                if (AbstractC165627oS.A1Z(obj, function1)) {
                                                    i15 = z26 ? 1 : 0;
                                                }
                                                return C06B.A00(Integer.valueOf(i15), Integer.valueOf((AbstractC165627oS.A1Z(obj2, function1) && z26) ? 1 : 0));
                                            }
                                        });
                                    }
                                    if (z) {
                                        iIntValue = 0;
                                        i4 = 0;
                                    } else {
                                        iIntValue = num2 != null ? num2.intValue() : interfaceC22548AnS.CsH(C0RG.A0u);
                                        i4 = c147186tn.A01;
                                    }
                                    c03r = new C03R(new C7v1(arrayList, null, iIntValue, i4, z26), Integer.valueOf(arrayList.size()));
                                }
                            } else {
                                z7 = true;
                                if (c1719880y2 == null) {
                                }
                                if (z14) {
                                }
                            }
                            c168887v0 = (C1GB) c03r.first;
                        } else {
                            c271918d2.get();
                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343522895865854L)) {
                                C49332Fj c49332Fj2 = new C49332Fj(new C22399Akz(c137236bs, 27));
                                StickerSuggestionsHintClickEvent stickerSuggestionsHintClickEvent = new StickerSuggestionsHintClickEvent(sticker);
                                StickerSuggestionsHintImpressionEvent stickerSuggestionsHintImpressionEvent = new StickerSuggestionsHintImpressionEvent(sticker);
                                C29Y c29y4 = C29X.A02;
                                arrayList.add(new C25031BpM(uri, c49332Fj2, new C29X(new C29X(null, new C61692qy(num3, AbstractC168877uz.A00(AbstractC480329m.A00(c479229a)), 2)), new C61672qw(C0RG.A0C, 0.0f, 1)), stickerSuggestionsHintClickEvent, stickerSuggestionsHintImpressionEvent, zBooleanValue));
                            }
                            if (!arrayList.isEmpty()) {
                            }
                            c168887v0 = (C1GB) c03r.first;
                        }
                    }
                }
            } else {
                i3 = iIntValue2;
                AnonymousClass714 anonymousClass7142 = this.A0L;
                C1510070w c1510070w2 = this.A0o;
                boolean z27 = this.A11;
                z5 = this.A0w;
                boolean zAc42 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322976510660181L);
                C271918d c271918d3 = new C271918d(67870);
                C168867uy c168867uy2 = (C168867uy) AbstractC272018e.A05(66724);
                Sticker sticker2 = c1510070w2.A00;
                C03R c03rA002 = c168867uy2.A00(sticker2);
                Uri uri2 = (Uri) c03rA002.first;
                boolean zBooleanValue2 = ((Boolean) c03rA002.second).booleanValue();
                boolean z28 = c1509270l.A03;
                z6 = z28;
                f = 0.0f;
                c168887v0 = null;
                if (!z28 && anonymousClass7142 != null && anonymousClass7142.A01) {
                    C29Y c29y5 = C29X.A02;
                    c168887v0 = new C24950Bo3(fbUserSession, C61692qy.A01(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), num3, AbstractC168877uz.A00(AbstractC480329m.A00(c479229a)), 2), new C22450Alq(c137236bs, 48), i14);
                } else if (anonymousClass7104 != null && anonymousClass7104.A09) {
                    C29Y c29y6 = C29X.A02;
                    c168887v0 = new C1719880y(fbUserSession, C61692qy.A01(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), num3, AbstractC168877uz.A00(AbstractC480329m.A00(c479229a)), 2), null, new C22431AlV(3, c137236bs, c146356sR, zAc42), new C22450Alq(c137236bs, 49), i);
                } else if (A0D(c1509270l, anonymousClass704) && uri2 != null && sticker2 != null) {
                    c271918d3.get();
                    if (C18N.A1X(C1CO.A03(), 72343522895865854L)) {
                        C49332Fj c49332Fj3 = new C49332Fj(new C22399Akz(c137236bs, 29));
                        StickerSuggestionsHintClickEvent stickerSuggestionsHintClickEvent2 = new StickerSuggestionsHintClickEvent(sticker2);
                        StickerSuggestionsHintImpressionEvent stickerSuggestionsHintImpressionEvent2 = new StickerSuggestionsHintImpressionEvent(sticker2);
                        C29Y c29y7 = C29X.A02;
                        c168887v0 = new C25031BpM(uri2, c49332Fj3, C61672qw.A00(C61692qy.A01(null, num3, AbstractC168877uz.A00(AbstractC480329m.A00(c479229a)), 2), C0RG.A0C, 0.0f, 1), stickerSuggestionsHintClickEvent2, stickerSuggestionsHintImpressionEvent2, zBooleanValue2);
                    }
                } else if (A0D(c1509270l, anonymousClass704)) {
                    C49332Fj c49332Fj4 = new C49332Fj(new C186608qJ(c137236bs, 9));
                    int iA052 = c45761zk.A05((z20 && z27) ? EnumC34131dQ.A6e : z2 ? EnumC34131dQ.A7E : EnumC34131dQ.A34, EnumC45771zl.SIZE_32);
                    C29Y c29y8 = C29X.A02;
                    c168887v0 = new C168887v0(fbUserSession, c49332Fj4, new C29X(new C29X(null, new C61692qy(num3, AbstractC168877uz.A00(AbstractC480329m.A00(c479229a)), 2)), new C61672qw(C0RG.A0C, 0.0f, 1)), iA052, i12);
                }
            }
        }
        boolean zA1J = threadKey.A1J();
        if (!zA1J || (c72b3 = this.A0q) == null || c72b3.A00) {
            z8 = false;
        } else {
            z8 = true;
            if (!mobileConfigUnsafeContext.Ac4(36318990789065575L)) {
            }
        }
        boolean zA1P = threadKey.A1P();
        if (zA1P) {
            C72W c72w = this.A07;
            boolean zA1Z = false;
            boolean z29 = ((long) (c72w != null ? c72w.A00 : 0)) <= C18N.A0B(C1CO.A08(), 36608024898511186L);
            if (c72w != null) {
                if (c72w.A0A && !c72w.A0B && A0C(c2jgA006) && !A0C(c2jgA005)) {
                    jA0w3 = threadKey.A0w();
                    str5 = c72w.A06;
                    str6 = "dismissed_on_typing";
                } else if (c72w.A0G && C24750yX.areEqual(String.valueOf(c72w.A02), ((FbUserSessionImpl) fbUserSession).A00) && z29 && A0C(c2jgA006) && !A0C(c2jgA005)) {
                    c2jgA007.A05(C160567fi.A00);
                    jA0w3 = threadKey.A0w();
                    str5 = c72w.A06;
                    str6 = "dismissed_on_message_update";
                }
                C168827uu.A00(c168827uu, str5, str6, jA0w3, 6L, 1L, false);
            }
            Long l = c72w != null ? c72w.A03 : null;
            boolean z30 = false;
            if (l != null) {
                if (l.longValue() >= System.currentTimeMillis() - (C18N.A0B(C1CO.A08(), 36608024898707795L) * 86400000)) {
                    z30 = true;
                }
            }
            boolean z31 = false;
            if ((c72w != null ? c72w.A01 : null) != null && r7.intValue() >= C18N.A0B(C1CO.A08(), 36608024898773332L)) {
                z31 = true;
            }
            if (!AnonymousClass001.A1S(c142566lf2) && !A0C(c2jgA005) && c72w != null && !c72w.A0A && !c72w.A0C && !c72w.A0F && !c72w.A0D && !C24750yX.areEqual(String.valueOf(c72w.A02), ((FbUserSessionImpl) fbUserSession).A00) && z29 && z30 && z31) {
                zA1Z = AbstractC93754aD.A1Z(C1CO.A08(), 36326549921750164L);
            }
            c2jgA006.A03(Boolean.valueOf(zA1Z));
            C4A5 c4a5A03 = C1CO.A03();
            C1DO c1do = C1DO.A0A;
            boolean zAcD = ((MobileConfigUnsafeContext) c4a5A03).AcD(c1do, 72343595910441024L);
            boolean zA1Z2 = false;
            long j = c72w != null ? c72w.A00 : 0;
            if (j >= C18N.A0A(c1do, C1CO.A03(), 72625070886946550L)) {
                boolean z32 = j <= C18N.A0A(c1do, C1CO.A03(), 72625070887274231L);
                if (C18N.A1V(c1do, C1CO.A03(), 72343595910178878L) && c72w != null) {
                    if (c72w.A0A && !c72w.A0B && A0C(c2jgA002) && !A0C(c2jgA00)) {
                        jA0w2 = threadKey.A0w();
                        str3 = c72w.A06;
                        str4 = "dismissed_on_typing";
                    } else if (c72w.A0G && C24750yX.areEqual(String.valueOf(c72w.A02), ((FbUserSessionImpl) fbUserSession).A00) && z32 && A0C(c2jgA002) && !A0C(c2jgA00)) {
                        jA0w2 = threadKey.A0w();
                        str3 = c72w.A06;
                        str4 = "dismissed_on_message_update";
                    }
                    C168827uu.A00(c168827uu, str3, str4, jA0w2, 6L, 3L, true);
                }
                if (!A0C(c2jgA00) && c72w != null && !c72w.A0A && c72w.A0C && !c72w.A0F && !C24750yX.areEqual(String.valueOf(c72w.A02), ((FbUserSessionImpl) fbUserSession).A00) && z32) {
                    if (zAcD) {
                        String strBGU = ((MobileConfigUnsafeContext) C1CO.A03()).BGU(c1do, 72906545863787049L);
                        C24750yX.A0C(strBGU);
                        if (AbstractC12100Xa.A15(C18O.A0w(strBGU, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0), c72w.A04)) {
                            zA1Z2 = AbstractC93754aD.A1Z(C1CO.A03(), 72343595910178878L);
                        }
                    }
                }
                c2jgA002.A03(Boolean.valueOf(zA1Z2));
                boolean zA1Z3 = false;
                long j2 = c72w != null ? c72w.A00 : 0;
                if (j2 >= C18N.A0A(c1do, C1CO.A03(), 72625066592175860L)) {
                    boolean z33 = j2 <= C18N.A0A(c1do, C1CO.A03(), 72625066592241397L);
                    if (C18N.A1V(c1do, C1CO.A03(), 72343591615211577L) && c72w != null) {
                        if (c72w.A0A && !c72w.A0B && A0C(c2jgA004) && !A0C(c2jgA003)) {
                            jA0w = threadKey.A0w();
                            str = c72w.A06;
                            str2 = "dismissed_on_typing";
                        } else if (c72w.A0G && z33 && A0C(c2jgA004) && !A0C(c2jgA003)) {
                            jA0w = threadKey.A0w();
                            str = c72w.A06;
                            str2 = "dismissed_on_message_update";
                        }
                        C168827uu.A00(c168827uu, str, str2, jA0w, 6L, 3L, true);
                    }
                    if (!A0C(c2jgA003) && c72w != null && !c72w.A0A && !c72w.A0F && !c72w.A09 && z33) {
                        String strBGU2 = ((MobileConfigUnsafeContext) C1CO.A03()).BGU(c1do, 72906541569081896L);
                        C24750yX.A0C(strBGU2);
                        List listA0w = C18O.A0w(strBGU2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                        if (!(listA0w instanceof Collection) || !listA0w.isEmpty()) {
                            Iterator it = listA0w.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                if (c72w.A08.contains(AbstractC93754aD.A0t(AnonymousClass001.A0h(it)))) {
                                    zA1Z3 = AbstractC93754aD.A1Z(C1CO.A03(), 72343591615211577L);
                                    break;
                                }
                            }
                        }
                    }
                    c2jgA004.A03(Boolean.valueOf(zA1Z3));
                }
            }
        }
        C29Y c29y9 = C29X.A02;
        C29X c29x3 = new C29X(null, new C61692qy(num3, new C480229l(iIntValue2), 2));
        boolean z34 = c70k.A06;
        C186758qZ c186758qZ = new C186758qZ(0, this, c479229a, objA00, c2jgA008);
        Integer num5 = C0RG.A04;
        if (!z34) {
            c186758qZ = null;
        }
        C29X c29xA00 = new C29X(new C29X(c29x3, new C61692qy(num5, c186758qZ, 2)), new C50192Ix(num3, new C186658qP(0, this, z8))).A00(this.A0J);
        C2H4 c2h42 = new C2H4(c41681s62, new ArrayList());
        BTM btm = this.A0F;
        if (btm != null) {
            BXF bxfA05 = C25464Bx2.A05(c2h42.A00);
            C25464Bx2 c25464Bx22 = bxfA05.A01;
            c25464Bx22.A03 = fbUserSession;
            BitSet bitSet = bxfA05.A02;
            bitSet.set(0);
            c25464Bx22.A04 = c5nw.A00;
            bitSet.set(1);
            bxfA05.A1t(AnonymousClass277.HORIZONTAL, EnumC45451zD.A04.A00());
            String str7 = btm.A03;
            C25464Bx2 c25464Bx23 = bxfA05.A01;
            c25464Bx23.A07 = str7;
            c25464Bx23.A06 = btm.A02;
            c25464Bx23.A05 = btm.A01;
            c25464Bx23.A02 = new ViewOnClickListenerC27912DEl(c4h5, 0);
            AbstractC88894Cm.A05(bxfA05.A02, bxfA05.A03, 2);
            bxfA05.A0D();
            c25464Bx2 = bxfA05.A01;
        } else {
            c25464Bx2 = null;
        }
        c2h42.A00(c25464Bx2);
        c2h42.A00(z8 ? A07(c2h42, c168837uv, true) : null);
        C70M c70m = this.A0i;
        boolean z35 = c70m.A02;
        if (z35 && c142566lf2 == null && !(z6 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342162502504365408L))) {
            C41681s6 c41681s63 = c2h42.A00;
            C9JI c9jiA05 = C197039Pw.A05(c41681s63);
            C49332Fj c49332Fj5 = new C49332Fj(new C186608qJ(this, 26));
            C197039Pw c197039Pw2 = c9jiA05.A01;
            c197039Pw2.A04 = c49332Fj5;
            c197039Pw2.A05 = c70m;
            c9jiA05.A02.set(0);
            Integer num6 = C0RG.A0c;
            c9jiA05.A01.A02 = c5nw.CsH(num6);
            Integer num7 = C0RG.A0e;
            c9jiA05.A01.A01 = c5nw.CsH(num7);
            Capabilities capabilities = this.A0T;
            C24750yX.A0G(interfaceC22548AnS, 2);
            C24750yX.A0G(c45761zk, 3);
            C24750yX.A0G(c4h5, 4);
            C24750yX.A0G(c34781ei, 5);
            C24750yX.A0G(capabilities, 6);
            GGV ggvA00 = C30426EMp.A00((C30425EMo) C1Y5.A00("com_facebook_messaging_aibot_plugins_interfaces_common_intf_AiBotResourceProviderPluginSpec", "AiBotResourcePluginImplementations", new Object[0]));
            C271818c c271818c2 = new C271818c(67656);
            AbstractC272018e.A05(67999);
            C196479Nq c196479NqA092 = null;
            if (ggvA00 != null) {
                boolean z36 = !((C1YA) c271818c2.get()).A00() && ((threadKey.A1T() && c34781ei.A1R(capabilities)) || ((zA15 && capabilities.A00(183) && c34781ei.A0s() && !z17) || (threadKey.A1H() && capabilities.A00(183) && c34781ei.A0r())));
                EnumC134246Ry enumC134246Ry = EnumC134246Ry.A03;
                C50202Iy c50202Iy = C50202Iy.A01;
                C24750yX.A0C(c50202Iy);
                Drawable drawableA04 = c50202Iy.A04(C41681s6.A00(c41681s63), fbUserSession, C2J0.A0B);
                if (C18N.A1X(C1CO.A08(), 36321052384314567L)) {
                    C24070BZr c24070BZrA05 = C22537AnH.A05(c41681s63);
                    c24070BZrA05.A2O(c50202Iy.A03(C0RG.A08));
                    AbstractC49322Fi.A00(c24070BZrA05, C61682qx.A00(C61692qy.A01(C61682qx.A00(C61682qx.A00(null, num3, 0, AbstractC480029j.A05(new C479229a(c41681s63), C01882._name_removed__res_0x7f19001a)), C0RG.A0C, 0, AbstractC480029j.A05(new C479229a(c41681s63), C01882._name_removed__res_0x7f19001a)), num3, C28u.FLEX_END, 1), C0RG.A0B, 0, AbstractC480029j.A00(new C479229a(c41681s63))));
                    c24070BZrA05.A2P(new C23877BPe());
                    c24070BZrA05.A29("META_AI_RING_ANIMATION_ThreadComposerComponentSpec");
                    c24070BZrA05.A0D();
                    c22537AnH = c24070BZrA05.A00;
                } else {
                    c22537AnH = null;
                }
                c196479Nq = z36 ? new C196479Nq(drawableA04, c22537AnH, c4h5, enumC134246Ry, 2132025654, 0, 2132025656, interfaceC22548AnS.CsH(num6), interfaceC22548AnS.CsH(num7), interfaceC22548AnS.CsH(C0RG.A0Q), interfaceC22548AnS.CsH(C0RG.A0H), false) : null;
            } else {
                c196479Nq = null;
            }
            List listA1E = AbstractC93734aB.A1E(new C196479Nq[]{c196479Nq, A09(EnumC34131dQ.A6q, c45761zk, interfaceC22548AnS, c4h5, EnumC134246Ry.A02, 2132026013, null, 2132026014, C18N.A1X(C1CO.A08(), 36322113220528720L))});
            boolean zA1S = threadKey.A1S();
            if (!zA1S || threadKey.A1F()) {
                boolean z37 = threadKey.A11();
                C196479Nq c196479NqA093 = A09(EnumC34131dQ.A47, c45761zk, interfaceC22548AnS, c4h5, EnumC134246Ry.A09, 2132026019, null, 2132026020, z37);
                if (!zA1S) {
                    boolean z38 = zA15;
                    C196479Nq c196479NqA094 = A09(EnumC34131dQ.A15, c45761zk, interfaceC22548AnS, c4h5, EnumC134246Ry.A08, 2132026029, 0, 2132026030, z38);
                    if (ggvA00 != null) {
                        c196479NqA09 = A09(EnumC34131dQ.A5k, c45761zk, interfaceC22548AnS, c4h5, EnumC134246Ry.A04, 2132023731, 0, 2132023732, c34781ei.A1O(threadKey, capabilities, ((C1YA) c271818c2.get()).A00(), z17));
                        c196479NqA092 = A09(EnumC34131dQ.A4Y, c45761zk, interfaceC22548AnS, c4h5, EnumC134246Ry.A05, 2132023735, 0, 2132023736, c34781ei.A1N(threadKey, capabilities));
                    } else {
                        c196479NqA09 = null;
                    }
                    c9jiA05.A01.A03 = new BTS(listA1E, AbstractC93734aB.A1E(new C196479Nq[]{c196479NqA093, c196479NqA094, c196479NqA09, c196479NqA092}), 44);
                    AbstractC88894Cm.A05(c9jiA05.A02, c9jiA05.A03, 1);
                    c9jiA05.A0D();
                    c197039Pw = c9jiA05.A01;
                }
            }
        } else {
            c197039Pw = null;
        }
        c2h42.A00(c197039Pw);
        if (c142566lf2 != null) {
            C9JW c9jwA05 = C9Q9.A05(c2h42.A00);
            C9Q9 c9q9 = c9jwA05.A01;
            c9q9.A00 = fbUserSession;
            BitSet bitSet2 = c9jwA05.A02;
            bitSet2.set(2);
            c9q9.A03 = c5nw.A00;
            bitSet2.set(1);
            c9q9.A05 = num2;
            if (c70b.A03 || this.A0c.A03 || this.A0f.A00 || this.A09.A05 || this.A0Y.A00 || z15) {
                z12 = false;
                c9q9.A06 = z12;
                bitSet2.set(3);
                c9q9.A04 = c142566lf2;
                bitSet2.set(0);
                C49332Fj c49332Fj6 = new C49332Fj(new C186608qJ(this, 27));
                C9Q9 c9q92 = c9jwA05.A01;
                c9q92.A01 = c49332Fj6;
                c9q92.A02 = threadKey;
                c9q9A2N = c9jwA05.A2N();
            } else {
                z12 = true;
                if (this.A0p.A01) {
                }
                c9q9.A06 = z12;
                bitSet2.set(3);
                c9q9.A04 = c142566lf2;
                bitSet2.set(0);
                C49332Fj c49332Fj62 = new C49332Fj(new C186608qJ(this, 27));
                C9Q9 c9q922 = c9jwA05.A01;
                c9q922.A01 = c49332Fj62;
                c9q922.A02 = threadKey;
                c9q9A2N = c9jwA05.A2N();
            }
        } else {
            c9q9A2N = null;
        }
        c2h42.A00(c9q9A2N);
        if (((Boolean) c2jgA006.A00()).booleanValue()) {
            strA08 = AbstractC480029j.A08(c2h42, 2132025217);
            migColorScheme = c5nw.A00;
            c186738qX = new C186738qX(1, c2jgA005, this, c168827uu);
            c186788qc = new C186778qb(0, objA06, this, c2h42, c168827uu, objA05);
            c186688qS = new C186768qa(0, c168827uu, this, c2h42, c2jgA007);
        } else {
            if (!((Boolean) c2jgA002.A00()).booleanValue()) {
                if (((Boolean) c2jgA004.A00()).booleanValue()) {
                    c9nx = new C9NX(fbUserSession, c5nw.A00, AbstractC480029j.A08(c2h42, 2132025263), new C186738qX(0, c2jgA003, this, c168827uu), new C186788qc(0, c168827uu, objA06, this, objA05, c2h42, c2jgA003), new C186688qS(12, c168827uu, this), ((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72343591615735869L));
                    c2h42.A00(c9nx);
                }
                if (list != null && !list.isEmpty() && !zA1J && ((threadKey.A1G() || threadKey.A16() || ((C9HX) AbstractC12100Xa.A0U(list)).A04 == C9YZ.A07 || !c70b.A03) && (((c72c = this.A0W) == null || !c72c.A01) && !((Boolean) c2jgA006.A00()).booleanValue() && !((Boolean) c2jgA007.A00()).booleanValue()))) {
                    c72b2 = this.A0q;
                    if (c72b2 == null && c72b2.A00) {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        builder.add((Object) new C9HX(null, null, C9YZ.A04, null, AbstractC480029j.A08(c2h42, 2132018738), null, null, null, null, null, -1, 0L));
                        builder.addAll(list);
                        listBuild = builder.build();
                        C24750yX.A0C(listBuild);
                    } else {
                        listBuild = list;
                    }
                    C24750yX.A0C(interfaceC22548AnS);
                    zA16 = threadKey.A16();
                    if (!zA16) {
                        boolean z39 = true;
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052367340632L)) {
                            z39 = false;
                            if (zA16) {
                                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052367275095L) || C34781ei.A0J()) {
                                    C9YD c9yd = (!zA1P || mobileConfigUnsafeContext.Ac4(36319136811072489L)) ? C9YD.A02 : C9YD.A04;
                                    Integer numA02 = c168837uv.A02(fbUserSession, threadKey, list);
                                    String str8 = anonymousClass716.A02;
                                    if (zA1P) {
                                        C9HX c9hx = (C9HX) AbstractC12100Xa.A0V(list);
                                        z11 = true;
                                        if ((c9hx != null ? c9hx.A04 : null) != C9YZ.A08) {
                                        }
                                        if (!zA16) {
                                        }
                                        Context contextA00 = AbstractC480329m.A00(c2h42);
                                        if (c72b2 == null) {
                                        }
                                    } else {
                                        z11 = false;
                                        C51R c51r = !zA16 ? null : C51R.A8m;
                                        Context contextA002 = AbstractC480329m.A00(c2h42);
                                        if (c72b2 == null) {
                                            boolean z40 = c72b2.A00;
                                            c2h42.A00(new C9OX(fbUserSession, c9yd, c168837uv.A01(contextA002, fbUserSession, threadKey, c147186tn, null, list, z40, false), interfaceC22548AnS, null, c51r, (C139736gO) ((C205509oy) AbstractC272018e.A05(66301)).A00.A00.get(), str8, numA02, anonymousClass716.A01, listBuild, new C186608qJ(this, 11), z39, zA1P, z11, false, c34781ei.A1Q(threadKey, true), false, false));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                c2h42.A00((c87v == null && !z35 && c142566lf2 == null) ? new C9OP(this.A0E, fbUserSession, this.A0R, c5nw.A00, c4h5, c87v, c147916v2.A00(threadKey), null, null, this.A0t, this.A0u, i9, AbstractC148016vC.A01(fbUserSession, threadKey)) : !c1509170k.A04 ? new C196309Mz(fbUserSession, c5nw.A00, c4h5, C31481Sx.A01()) : null);
                c2h42.A00((interfaceC164647mX == null && c142566lf2 == null) ? new C9O7(fbUserSession, new C49332Fj(new C186608qJ(this, 12)), c5nw.A00) : null);
                if (c7jn != null || !z20 || z6 || this.A0k.A01) {
                    c9n3 = null;
                } else {
                    C24750yX.A0G(this.A0V, 0);
                    c9n3 = new C9N3(fbUserSession, c7jn, c4h5, A08(c2h42, c5nw.A00, c87v == null));
                }
                c2h42.A00(c9n3);
                if (c142566lf2 != null) {
                    C1509570o c1509570o = this.A0k;
                    c9nq = (!c1509570o.A01 || (profileDirectorySummary = c1509570o.A00) == null || profileDirectorySummary.A03.length() <= 0 || profileDirectorySummary.A07.length() <= 0 || profileDirectorySummary.A00.length() <= 0) ? null : new C9NQ(fbUserSession, threadKey, c5nw.A00, c4h5, profileDirectorySummary, c5nw.BWL());
                }
                c2h42.A00(c9nq);
                if (c142566lf2 == null) {
                    C24750yX.A0G(this.A0V, 0);
                }
                if (z19 || !z34) {
                    anonymousClass271A0g = null;
                } else {
                    C29X c29x4 = new C29X(new C29X(null, new C61692qy(num3, C28u.CENTER, 1)), new C61682qx(C0RG.A07, 0, Double.doubleToRawLongBits(enumC45451zD.A00())));
                    C41681s6 c41681s64 = c2h42.A00;
                    C2H4 c2h43 = new C2H4(c41681s64, new ArrayList());
                    c2h43.A00(new C196079Mc((EnumC168787uq) c2jgA008.A00()));
                    anonymousClass271A0g = C2H5.A0g(c41681s64, c2h43, c29x4, null, null, null, null, null, false);
                }
                c2h42.A00(anonymousClass271A0g);
                c72b = this.A0q;
                if (c72b == null && c72b.A00) {
                    anonymousClass271A0g3 = null;
                } else if (z6) {
                    C28u c28u = C28u.FLEX_END;
                    Integer num8 = C0RG.A0C;
                    C29X c29x5 = new C29X(new C29X(null, new C61672qw(num8, f, 1)), new C61692qy(num3, C28u.STRETCH, 1));
                    List<C72O> list2 = this.A0s;
                    long jDoubleToRawLongBits = Double.doubleToRawLongBits(list2.isEmpty() ? EnumC45451zD.A04.A00() : 0.0f);
                    Integer num9 = C0RG.A1G;
                    C29X c29x6 = new C29X(new C29X(c29x5, new C61682qx(num9, 0, jDoubleToRawLongBits)), new C61682qx(C0RG.A0u, 0, AbstractC480029j.A05(c2h42, C01882._name_removed__res_0x7f190043)));
                    C41681s6 c41681s65 = c2h42.A00;
                    C2H4 c2h44 = new C2H4(c41681s65, new ArrayList());
                    C80H c80h = null;
                    if (z14 && !list2.isEmpty()) {
                        C49332Fj c49332Fj7 = new C49332Fj(new C186608qJ(this, 8));
                        int iA053 = c45761zk.A05(EnumC34131dQ.A1u, EnumC45771zl.SIZE_32);
                        C29X c29x7 = new C29X(new C29X(null, new C61692qy(num3, AbstractC168877uz.A00(AbstractC480329m.A00(c2h44)), 2)), new C61672qw(num8, f, 1));
                        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(EnumC45451zD.A07.A00());
                        C41681s6 c41681s66 = c2h44.A00;
                        if (c141166iz != null) {
                            boolean zAc43 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                            int i15 = C01882._name_removed__res_0x7f19002c;
                            if (!zAc43) {
                                i15 = C01882._name_removed__res_0x7f19000d;
                            }
                            c80h = new C80H(c49332Fj7, new C29X(new C29X(c29x7, new C61682qx(C0RG.A06, 0, jDoubleToRawLongBits2)), new C61682qx(C0RG.A07, 0, AbstractC480029j.A05(new C479229a(c41681s66), i15))), i9, iA053);
                        }
                    }
                    c2h44.A00(c80h);
                    if (c1719880y != null) {
                        c2h44.A00(c1719880y);
                    }
                    if (z19) {
                        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A7h;
                        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
                        int iA054 = c45761zk.A05(enumC34131dQ, enumC45771zl);
                        boolean z41 = c2jgA008.A00() == EnumC168787uq.A02;
                        int iCsH3 = c5nw.CsH(C0RG.A0V);
                        int iA055 = c45761zk.A05(enumC34131dQ, enumC45771zl);
                        int i16 = i9;
                        if (z16) {
                            i16 = iCsH;
                        }
                        C49332Fj c49332Fj8 = new C49332Fj(new C186608qJ(this, 13));
                        C29X c29x8 = new C29X(new C29X(null, new C61692qy(num3, AbstractC168877uz.A00(AbstractC480329m.A00(c2h44)), 2)), new C61672qw(num8, f, 1));
                        long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(EnumC45451zD.A07.A00());
                        if (c141166iz != null) {
                            boolean zAc44 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                            int i17 = C01882._name_removed__res_0x7f19002c;
                            if (!zAc44) {
                                i17 = C01882._name_removed__res_0x7f19000d;
                            }
                            c196409Nj = new C196409Nj(c49332Fj8, new C29X(new C29X(c29x8, new C61682qx(C0RG.A06, 0, jDoubleToRawLongBits3)), new C61682qx(C0RG.A07, 0, AbstractC480029j.A05(c2h44, i17))), c70k, i9, i16, iCsH3, iA054, iA055, z41);
                        }
                    } else {
                        c196409Nj = null;
                    }
                    c2h44.A00(c196409Nj);
                    if (!z14) {
                        C1508870h c1508870h2 = this.A0a;
                        if (c1508870h2.A00.isEmpty() || z19) {
                            c168897v2 = null;
                        } else {
                            C49332Fj c49332Fj9 = new C49332Fj(new C186608qJ(this, 14));
                            boolean z42 = this.A12;
                            int iA056 = c45761zk.A05(z42 ? EnumC34131dQ.A5o : EnumC34131dQ.A2z, EnumC45771zl.SIZE_32);
                            int i18 = i9;
                            if (z16) {
                                i18 = iCsH;
                            }
                            boolean z43 = c1508870h2.A01;
                            C29X c29x9 = new C29X(new C29X(null, new C61692qy(num3, AbstractC168877uz.A00(AbstractC480329m.A00(c2h44)), 2)), new C61672qw(num8, f, 1));
                            long jDoubleToRawLongBits4 = Double.doubleToRawLongBits(EnumC45451zD.A07.A00());
                            C41681s6 c41681s67 = c2h44.A00;
                            if (c141166iz != null) {
                                boolean zAc45 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                                int i19 = C01882._name_removed__res_0x7f19002c;
                                if (!zAc45) {
                                    i19 = C01882._name_removed__res_0x7f19000d;
                                }
                                c168897v2 = new C168897v2(fbUserSession, c49332Fj9, new C29X(new C29X(c29x9, new C61682qx(C0RG.A06, 0, jDoubleToRawLongBits4)), new C61682qx(C0RG.A07, 0, AbstractC480029j.A05(new C479229a(c41681s67), i19))), i18, iA056, z43, z42);
                            }
                        }
                        c2h44.A00(c168897v2);
                        if (z3) {
                            for (C72O c72o : list2) {
                                C29X c29x10 = new C29X(new C29X(null, new C61672qw(num8, f, 1)), new C61692qy(num3, AbstractC168877uz.A00(AbstractC480329m.A00(c2h44)), 2));
                                long jDoubleToRawLongBits5 = Double.doubleToRawLongBits(EnumC45451zD.A07.A00());
                                C41681s6 c41681s68 = c2h44.A00;
                                if (c141166iz != null) {
                                    boolean zAc46 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                                    i6 = C01882._name_removed__res_0x7f19002c;
                                    if (!zAc46) {
                                        i6 = C01882._name_removed__res_0x7f19000d;
                                    }
                                }
                                C29X c29x11 = new C29X(new C29X(new C29X(c29x10, new C61682qx(C0RG.A06, 0, jDoubleToRawLongBits5)), new C61682qx(C0RG.A07, 0, AbstractC480029j.A05(new C479229a(c41681s68), i6))), new C61692qy(C0RG.A15, new C186608qJ(c72o, 15), 0));
                                if (z16) {
                                    i7 = iCsH;
                                    if (c72o.A07) {
                                        i7 = i9;
                                    }
                                }
                                c2h44.A00(new C168907v3(c29x11, c72o, c4h5, new C2ZT(AbstractC480329m.A00(c2h44), EnumC45771zl.SIZE_32, null), i7));
                            }
                        }
                        if (z19) {
                            c168937v6 = null;
                        } else {
                            C26T c26tA0F = null;
                            if (z && Build.VERSION.SDK_INT >= 33) {
                                C29X c29xA002 = AbstractC120875mq.A00(C61682qx.A00(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), num4, 1, Double.doubleToRawLongBits(0.0d)), 0.2f);
                                C41681s6 c41681s69 = c2h44.A00;
                                C2H4 c2h4A00 = C1GB.A00(c41681s69);
                                c2h4A00.A00(new C25261BtH());
                                c26tA0F = C2H5.A0F(c41681s69, c2h4A00, c29xA002);
                            }
                            C41681s6 c41681s610 = c2h44.A00;
                            C49332Fj c49332Fj10 = new C49332Fj(new C186608qJ(this, 16));
                            C72A c72a = this.A0b;
                            if (c72a != null) {
                                boolean zA162 = threadKey.A16();
                                actionModeCallbackC168917v4A00 = c72a.A00(true, zA162);
                                actionModeCallbackC168917v4A002 = c72a.A00(false, zA162);
                            } else {
                                actionModeCallbackC168917v4A00 = null;
                                actionModeCallbackC168917v4A002 = null;
                            }
                            C72C c72c2 = this.A0W;
                            if (c72c2 != null) {
                                boolean z44 = c72c2.A01;
                                if (z17 && zAc4) {
                                    z9 = true;
                                    if (!z18) {
                                    }
                                    if (!z44) {
                                    }
                                    String strA0P = c41681s610.A0P(((C168927v5) c271918d.get()).A00(fbUserSession, threadKey, i5, z44));
                                    int i20 = C01882._name_removed__res_0x7f190062;
                                    c70x = this.A0X;
                                    z10 = false;
                                    if (c70x != null) {
                                        z10 = true;
                                    }
                                    c24157BbGA02 = null;
                                    if (z10) {
                                        Collection collectionValues = c70x.A01.values();
                                        C24750yX.A0C(collectionValues);
                                        c24157BbGA02 = C27837D8x.A00.A02(AbstractC12100Xa.A0m(collectionValues), function0);
                                    }
                                    if (c141166iz == null) {
                                    }
                                } else {
                                    z9 = false;
                                    if (!z44) {
                                        i5 = 2132029668;
                                    } else if (z14) {
                                        i5 = 2132029673;
                                        if (z9) {
                                            i5 = 2132029672;
                                        }
                                    } else {
                                        i5 = 2132029674;
                                        if (z9) {
                                            i5 = 2132029671;
                                        }
                                    }
                                    String strA0P2 = c41681s610.A0P(((C168927v5) c271918d.get()).A00(fbUserSession, threadKey, i5, z44));
                                    int i202 = C01882._name_removed__res_0x7f190062;
                                    c70x = this.A0X;
                                    z10 = false;
                                    if (c70x != null && (!c70x.A01.isEmpty())) {
                                        z10 = true;
                                    }
                                    c24157BbGA02 = null;
                                    if (z10 && !z14 && c70x != null) {
                                        Collection collectionValues2 = c70x.A01.values();
                                        C24750yX.A0C(collectionValues2);
                                        c24157BbGA02 = C27837D8x.A00.A02(AbstractC12100Xa.A0m(collectionValues2), function0);
                                    }
                                    if (c141166iz == null) {
                                        boolean zAc47 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                                        int i21 = C01882._name_removed__res_0x7f190091;
                                        if (!zAc47) {
                                            i21 = C01882._name_removed__res_0x7f190015;
                                        }
                                        boolean z45 = false;
                                        if (c70x != null && (!c70x.A01.isEmpty())) {
                                            z45 = true;
                                        }
                                        C24306Bdf c24306BdfA01 = null;
                                        if (z45 && z14 && c70x != null) {
                                            Collection collectionValues3 = c70x.A01.values();
                                            C24750yX.A0C(collectionValues3);
                                            List listA0m = AbstractC12100Xa.A0m(collectionValues3);
                                            C27837D8x c27837D8x = C27837D8x.A00;
                                            Object obj = interfaceC12750aj2.get();
                                            C24750yX.A0C(obj);
                                            Object obj2 = interfaceC12750aj.get();
                                            C24750yX.A0C(obj2);
                                            c24306BdfA01 = c27837D8x.A01(listA0m, (Function1) obj, (Function1) obj2);
                                        }
                                        if (!c146316sN.A00(fbUserSession, threadKey)) {
                                            boolean z46 = c26tA0F != null;
                                            if (z17) {
                                                boolean z47 = zAc4;
                                                boolean zA00 = this.A0T.A00(293);
                                                int i22 = C01882._name_removed__res_0x7f19001b;
                                                if (c141166iz != null) {
                                                    boolean zAc48 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                                                    int i23 = C01882._name_removed__res_0x7f19001f;
                                                    if (!zAc48) {
                                                        i23 = C01882._name_removed__res_0x7f190008;
                                                        if (c141166iz != null) {
                                                            boolean zAc49 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                                                            int i24 = C01882._name_removed__res_0x7f19001f;
                                                            if (!zAc49) {
                                                                i24 = C01882._name_removed__res_0x7f190008;
                                                                if (c141166iz != null) {
                                                                    boolean zAc410 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                                                                    int i25 = C01882._name_removed__res_0x7f190058;
                                                                    if (!zAc410) {
                                                                        i25 = C01882._name_removed__res_0x7f190004;
                                                                    }
                                                                    c168937v6 = new C168937v6(actionModeCallbackC168917v4A00, actionModeCallbackC168917v4A002, fbUserSession, c24157BbGA02, c168887v0, c24306BdfA01, c26tA0F, c41681s610, c49332Fj10, false ? 1 : 0, false ? 1 : 0, c137236bs, anonymousClass705, c146356sR, c147186tn, false ? 1 : 0, false ? 1 : 0, strA0P2, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, i202, i24, i23, false ? 1 : 0, i22, false ? 1 : 0, i25, false ? 1 : 0, false ? 1 : 0, i21, -1196900352, i13, z46, z47, zA00);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        c2h44.A00(c168937v6);
                        if (z19) {
                            C29X c29x12 = new C29X(new C29X(new C29X(new C29X(null, new C61692qy(num3, C28u.CENTER, 1)), new C61672qw(num4, 1.0f, 1)), new C61672qw(num8, 1.0f, 1)), new C61682qx(num3, 1, Double.doubleToRawLongBits(1.0d)));
                            C41681s6 c41681s611 = c2h44.A00;
                            C2H4 c2h45 = new C2H4(c41681s611, new ArrayList());
                            C9JZ c9jzA05 = C8tN.A05(c2h45.A00);
                            c9jzA05.A01.A00 = fbUserSession;
                            c9jzA05.A02.set(1);
                            c9jzA05.A0q(100.0f);
                            c9jzA05.A1G(C01882._name_removed__res_0x7f190015);
                            C52052Sj c52052Sj = this.A0G;
                            C8tN c8tN = c9jzA05.A01;
                            c8tN.A02 = c52052Sj;
                            c8tN.A03 = this.A0H;
                            c8tN.A04 = this.A0I;
                            c9jzA05.A01.A01 = new C49332Fj(new C186608qJ(this, 17));
                            c9jzA05.A29("AudioWaveformComposer");
                            C8tN c8tN2 = c9jzA05.A01;
                            c8tN2.A05 = c5nw;
                            BitSet bitSet3 = c9jzA05.A02;
                            bitSet3.set(2);
                            c8tN2.A06 = c147186tn;
                            bitSet3.set(0);
                            if (!z34) {
                                boolean z48 = c137926d9.A02(threadKey);
                                C8tN c8tN3 = c9jzA05.A01;
                                c8tN3.A07 = z48;
                                c8tN3.A08 = z34;
                                c2h45.A00(c9jzA05.A2N());
                                c2h45.A00((z34 || !c137926d9.A02(threadKey)) ? null : new C9O3(new C49332Fj(new C186608qJ(this, 18)), c147186tn));
                                anonymousClass271A0g2 = C2H5.A0g(c41681s611, c2h45, c29x12, null, null, null, null, null, false);
                            }
                        } else {
                            anonymousClass271A0g2 = null;
                        }
                        c2h44.A00(anonymousClass271A0g2);
                        C29X c29x13 = new C29X(new C29X(null, new C61692qy(C0RG.A0A, null, 2)), new C61672qw(num8, f, 1));
                        C41681s6 c41681s612 = c2h44.A00;
                        C2H4 c2h46 = new C2H4(c41681s612, new ArrayList());
                        if (z34) {
                            C29X c29x14 = new C29X(null, new C61682qx(C0RG.A06, 0, Double.doubleToRawLongBits(EnumC45451zD.A07.A00())));
                            C41681s6 c41681s613 = c2h46.A00;
                            c1gbA00 = C2H5.A0g(c41681s613, new C2H4(c41681s613, new ArrayList()), c29x14, null, null, null, null, null, false);
                        } else if (z21 || this.A10) {
                            C41681s6 c41681s614 = c2h46.A00;
                            int i26 = c147186tn.A02;
                            boolean zA163 = threadKey.A16();
                            boolean z49 = false;
                            if (this.A0X != null && (!r2.A01.isEmpty())) {
                                z49 = true;
                            }
                            boolean z50 = btm != null;
                            C49332Fj c49332Fj11 = new C49332Fj(new C186608qJ(this, 19));
                            boolean z51 = this.A0y;
                            if (c141166iz != null) {
                                boolean z52 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                                c1gbA00 = C80T.A00(null, null, fbUserSession, c41681s614, c49332Fj11, null, null, i10, i26, 122880, z19, z21, zA163, z49, z50, z52, z51, false);
                            }
                        } else if (this.A13) {
                            C29X c29x15 = new C29X(null, new C61672qw(num8, f, 1));
                            long jDoubleToRawLongBits6 = Double.doubleToRawLongBits(EnumC45451zD.A07.A00());
                            long jDoubleToRawLongBits7 = Double.doubleToRawLongBits(enumC45451zD.A00());
                            C41681s6 c41681s615 = c2h46.A00;
                            if (c141166iz != null) {
                                boolean zAc411 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                                int i27 = C01882._name_removed__res_0x7f19002c;
                                if (!zAc411) {
                                    i27 = C01882._name_removed__res_0x7f19000d;
                                }
                                c1gbA00 = new C9N6(fbUserSession, new C29X(new C29X(new C29X(new C29X(c29x15, new C61682qx(C0RG.A07, 0, AbstractC480029j.A05(new C479229a(c41681s615), i27))), new C61682qx(num9, 0, jDoubleToRawLongBits6)), new C61682qx(C0RG.A02, 0, jDoubleToRawLongBits7)), new C80U(num9, Double.doubleToRawLongBits(enumC45451zD.A00()))), c4h5, i9);
                            }
                        } else {
                            C1509870t c1509870t = this.A0Z;
                            Sticker sticker3 = c1509870t.A00;
                            if (sticker3 != null && !this.A0x) {
                                C168957v8 c168957v8 = C168957v8.A00;
                                C41681s6 c41681s616 = c2h46.A00;
                                String str9 = c1509870t.A02;
                                String str10 = c1509870t.A01;
                                C34631eO c34631eO = new C34631eO(mobileConfigUnsafeContext.AxI(36603532362914700L));
                                if (c141166iz != null) {
                                    boolean z53 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                                    c1gbA00 = c168957v8.A00(c34631eO, c41681s616, sticker3, c4h5, str9, str10, z53, false);
                                }
                            } else if (zA13 && !z5 && c40501pk.A0A(fbUserSession, C18O.A0g(threadKey))) {
                                c1gbA00 = A05(fbUserSession, c2h46, c141166iz, c5nw, this.A0W, c137236bs, i9);
                            } else {
                                AbstractC168947v7.A00();
                                if (this.A0z && !this.A0x) {
                                    C168957v8 c168957v82 = C168957v8.A00;
                                    C41681s6 c41681s617 = c2h46.A00;
                                    C70C c70c = this.A0g;
                                    Emoji emoji = c70c.A01;
                                    Drawable drawable = c70c.A00;
                                    C24750yX.A0C(drawable);
                                    C49332Fj c49332Fj12 = new C49332Fj(new C186608qJ(this, 20));
                                    Emoji emoji2 = this.A0S;
                                    if (c141166iz != null) {
                                        boolean z54 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                                        c1gbA00 = c168957v82.A01(drawable, c41681s617, c49332Fj12, emoji, emoji2, i10, z54, false, true);
                                    }
                                } else if (this.A0x) {
                                    c1gbA00 = C2H5.A0g(c2h46.A00, null, new C29X(null, new C61682qx(num3, 0, Double.doubleToRawLongBits(EnumC45451zD.A04.A00()))), null, null, null, null, null, false);
                                } else {
                                    C168957v8 c168957v83 = C168957v8.A00;
                                    C41681s6 c41681s618 = c2h46.A00;
                                    C70C c70c2 = this.A0g;
                                    Emoji emoji3 = c70c2.A01;
                                    Drawable drawable2 = c70c2.A00;
                                    C24750yX.A0C(drawable2);
                                    C49332Fj c49332Fj13 = new C49332Fj(new C186608qJ(this, 21));
                                    Emoji emoji4 = this.A0S;
                                    if (c141166iz != null) {
                                        boolean z55 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375021015L);
                                        c1gbA00 = c168957v83.A02(drawable2, c41681s618, c49332Fj13, emoji3, emoji4, i10, z55, mobileConfigUnsafeContext.Ac4(36319493290933604L), false, true);
                                    }
                                }
                            }
                        }
                        c2h46.A00(c1gbA00);
                        c2h44.A00(C2H5.A0g(c41681s612, c2h46, c29x13, null, null, null, null, null, false));
                        anonymousClass271A0g3 = C2H5.A0g(c41681s65, c2h44, c29x6, null, null, c28u, null, null, false);
                    }
                } else {
                    C72A c72a2 = this.A0b;
                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322976510201425L)) {
                        if (!C18N.A1V(C1DO.A0A, C1CO.A08(), 36325300086855939L)) {
                            c168887v0 = null;
                        }
                    }
                    C29X c29x16 = new C29X(new C29X(new C29X(null, new C61672qw(C0RG.A0C, f, 1)), new C61692qy(num3, C28u.STRETCH, 1)), new C61682qx(C0RG.A0u, 0, AbstractC480029j.A05(c2h42, C01882._name_removed__res_0x7f190043)));
                    EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
                    C29X c29x17 = new C29X(new C29X(c29x16, new C61682qx(C0RG.A1G, 0, Double.doubleToRawLongBits(enumC45451zD2.A00()))), new C61682qx(C0RG.A02, 0, Double.doubleToRawLongBits(enumC45451zD.A00())));
                    C41681s6 c41681s619 = c2h42.A00;
                    C2H4 c2h47 = new C2H4(c41681s619, new ArrayList());
                    C41681s6 c41681s620 = c2h47.A00;
                    ActionModeCallbackC168917v4 actionModeCallbackC168917v4A004 = null;
                    C49332Fj c49332Fj14 = new C49332Fj(new C22399Akz(c137236bs, 25));
                    if (c72a2 != null) {
                        boolean zA164 = threadKey.A16();
                        actionModeCallbackC168917v4A003 = c72a2.A00(true, zA164);
                        actionModeCallbackC168917v4A004 = c72a2.A00(false, zA164);
                    } else {
                        actionModeCallbackC168917v4A003 = null;
                    }
                    String strA0P3 = c41681s620.A0P(((C168927v5) c271918d.get()).A00(fbUserSession, threadKey, 2132029673, false));
                    int i28 = C01882._name_removed__res_0x7f19001b;
                    if (c141166iz != null) {
                        boolean zA0B = A0B();
                        int i29 = C01882._name_removed__res_0x7f19001f;
                        if (!zA0B) {
                            i29 = C01882._name_removed__res_0x7f190008;
                            if (c141166iz != null) {
                                boolean zA0B2 = A0B();
                                int i30 = C01882._name_removed__res_0x7f19001f;
                                if (!zA0B2) {
                                    i30 = C01882._name_removed__res_0x7f190008;
                                }
                                c2h47.A00(new C168937v6(actionModeCallbackC168917v4A003, actionModeCallbackC168917v4A004, fbUserSession, c1gb, c168887v0, false ? 1 : 0, false ? 1 : 0, c41681s620, c49332Fj14, false ? 1 : 0, false ? 1 : 0, c137236bs, anonymousClass705, c146356sR, c147186tn, false ? 1 : 0, false ? 1 : 0, strA0P3, false ? 1 : 0, false ? 1 : 0, i8, false ? 1 : 0, i29, i30, false ? 1 : 0, i28, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, -1455616, 7, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0));
                                C80W c80wA05 = C80V.A05(c41681s620);
                                c80wA05.A2R(fbUserSession);
                                C80V c80v = c80wA05.A01;
                                c80v.A00 = i9;
                                c80v.A0F = true;
                                c80wA05.A1Q(AbstractC168877uz.A00(AbstractC480329m.A00(c2h47)));
                                c80v.A06 = new C49332Fj(new C22399Akz(c137236bs, 26));
                                c80wA05.A2Q(c45761zk.A04(EnumC34131dQ.A1p));
                                c80wA05.A0Z(f);
                                c80wA05.A2S(c1509270l.A02);
                                C18O.A13(c80wA05, enumC45451zD2, AnonymousClass277.START);
                                c80wA05.A2P(enumC45451zD.A00());
                                c2h47.A00(c80wA05.A2N());
                                anonymousClass271A0g3 = C2H5.A0W(c41681s619, c2h47, c29x17);
                            }
                        }
                    }
                }
                c2h42.A00(anonymousClass271A0g3);
                if (z14 || anonymousClass7104 == null || !anonymousClass7104.A09 || !anonymousClass7104.A0A) {
                    c196509Nt = null;
                } else {
                    MigColorScheme migColorScheme2 = c5nw.A00;
                    COD cod = COD.A04;
                    c196509Nt = new C196509Nt(fbUserSession, migColorScheme2, AbstractC26462Cdw.A00(fbUserSession), new C186568qF(this, 22), new C186598qI(c4h5, 0), enumC45451zD.A00(), EnumC45451zD.A04.A00(), i9, c147186tn.A01, anonymousClass7104.A06, true, anonymousClass7104.A07, true, false);
                }
                c2h42.A00(c196509Nt);
                if (z22 || (c141166iz != null && c141166iz.A00())) {
                    c25101BqU = null;
                } else {
                    ImmutableList immutableList = anonymousClass704.A01;
                    C24750yX.A0C(immutableList);
                    c25101BqU = new C25101BqU(fbUserSession, new C29X(new C29X(new C29X(new C29X(new C29X(null, new C61692qy(num3, new C480229l(iCsH2), 2)), new C61682qx(C0RG.A06, 0, AbstractC480029j.A05(new C479229a(c2h42.A00), EnumC45451zD.A06.sizeRes))), new C61682qx(C0RG.A07, 0, dimensionPixelOffset | 9221401712017801216L)), new C50192Ix(num3, new C186668qQ(2, c2h42, this))), new C50192Ix(num4, new C186668qQ(3, c2h42, this))), immutableList, new C186608qJ(this, 22), anonymousClass704.A00, c5nw.CsH(C0RG.A0Q), c5nw.CsH(C0RG.A0H), c5nw.CsH(num));
                }
                c2h42.A00(c25101BqU);
                c72x = this.A0M;
                if (c72x == null && c72x.A02) {
                    ImmutableList immutableList2 = c72x.A01;
                    C24750yX.A0C(immutableList2);
                    c25101BqU2 = new C25101BqU(fbUserSession, new C29X(new C29X(new C29X(new C29X(new C29X(null, new C61692qy(num3, new C480229l(iCsH2), 2)), new C61682qx(C0RG.A06, 0, AbstractC480029j.A05(new C479229a(c2h42.A00), EnumC45451zD.A06.sizeRes))), new C61682qx(C0RG.A07, 0, dimensionPixelOffset | 9221401712017801216L)), new C50192Ix(num3, new C186668qQ(4, c2h42, this))), new C50192Ix(num4, new C186668qQ(5, c2h42, this))), immutableList2, new C186608qJ(this, 23), c72x.A00, c5nw.CsH(C0RG.A0Q), c5nw.CsH(C0RG.A0H), c5nw.CsH(num));
                } else {
                    c25101BqU2 = null;
                }
                c2h42.A00(c25101BqU2);
                c70d = this.A0c;
                if (c70d.A03 || c70d.A04) {
                    c25472BxAA2N = null;
                } else {
                    C24050BYx c24050BYxA05 = C25472BxA.A05(c2h42.A00);
                    c24050BYxA05.A15(c5nw.CsH(C0RG.A06));
                    C49332Fj c49332Fj15 = new C49332Fj(new C186608qJ(this, 24));
                    C25472BxA c25472BxA = c24050BYxA05.A01;
                    c25472BxA.A03 = c49332Fj15;
                    c25472BxA.A05 = c70d;
                    c24050BYxA05.A02.set(0);
                    EnumSet enumSetOf = EnumSet.of(EnumC681738u.A0A);
                    C24750yX.A0C(enumSetOf);
                    c24050BYxA05.A01.A07 = enumSetOf;
                    InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) c271818c.get();
                    C25472BxA c25472BxA2 = c24050BYxA05.A01;
                    c25472BxA2.A04 = interfaceC77103i2;
                    c24050BYxA05.A02.set(1);
                    c24050BYxA05.A19(dimensionPixelOffset2);
                    c25472BxA2.A00 = i9;
                    int iCsH4 = c5nw.CsH(C0RG.A0Q);
                    C25472BxA c25472BxA3 = c24050BYxA05.A01;
                    c25472BxA3.A01 = iCsH4;
                    c25472BxA3.A08 = this.A0z;
                    c24050BYxA05.A02.set(2);
                    c25472BxA3.A09 = true;
                    int iCsH5 = c5nw.CsH(num4);
                    C25472BxA c25472BxA4 = c24050BYxA05.A01;
                    c25472BxA4.A02 = iCsH5;
                    c25472BxA4.A06 = Integer.valueOf(R.attr._name_removed__res_0x7f040bc9);
                    c24050BYxA05.A1l(new C49332Fj(new C186668qQ(6, c2h42, this)));
                    c24050BYxA05.A1f(new C49332Fj(new C186668qQ(7, c2h42, this)));
                    c25472BxAA2N = c24050BYxA05.A2N();
                }
                c2h42.A00(c25472BxAA2N);
                c70h = this.A09;
                if (c70h.A05 || c70h.A06) {
                    c25430BwUA2N = null;
                } else {
                    C24052BYz c24052BYzA05 = C25430BwU.A05(c2h42.A00);
                    c24052BYzA05.A01.A07 = fbUserSession;
                    c24052BYzA05.A02.set(0);
                    c24052BYzA05.A15(c5nw.CsH(C0RG.A0u));
                    c24052BYzA05.A19(dimensionPixelOffset2);
                    Integer numValueOf = Integer.valueOf(R.attr._name_removed__res_0x7f040bc9);
                    C25430BwU c25430BwU = c24052BYzA05.A01;
                    c25430BwU.A0E = numValueOf;
                    c25430BwU.A0C = c70h;
                    c24052BYzA05.A02.set(1);
                    EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A4v;
                    EnumC45771zl enumC45771zl2 = EnumC45771zl.SIZE_32;
                    c24052BYzA05.A01.A02 = c45761zk.A05(enumC34131dQ2, enumC45771zl2);
                    c24052BYzA05.A01.A03 = c45761zk.A05(EnumC34131dQ.A34, enumC45771zl2);
                    int iCsH6 = c5nw.CsH(C0RG.A0C);
                    C25430BwU c25430BwU2 = c24052BYzA05.A01;
                    c25430BwU2.A00 = iCsH6;
                    c25430BwU2.A01 = 0;
                    c24052BYzA05.A01.A08 = new C49332Fj(new C186608qJ(this, 25));
                    C49332Fj c49332Fj16 = new C49332Fj(new C186728qW(1, this, c2h42, c4h5));
                    C25430BwU c25430BwU3 = c24052BYzA05.A01;
                    c25430BwU3.A09 = c49332Fj16;
                    c25430BwU3.A0G = true;
                    c24052BYzA05.A01.A0J = mobileConfigUnsafeContext.Ac4(36315739499800791L);
                    c25430BwUA2N = c24052BYzA05.A2N();
                }
                c2h42.A00(c25430BwUA2N);
                if (z4) {
                    c26tA0H = null;
                } else {
                    if (!z22) {
                        iCsH2 = i3;
                    }
                    C29X c29x18 = new C29X(new C29X(new C29X(null, new C61692qy(num3, new C480229l(iCsH2), 2)), new C61682qx(C0RG.A0C, 0, (this.A0r != null ? r0.intValue() : i11) | 9221401712017801216L)), new C61672qw(num3, 100.0f, 0));
                    C41681s6 c41681s621 = c2h42.A00;
                    c26tA0H = C2H5.A0H(c41681s621, new C2H4(c41681s621, new ArrayList()), c29x18, null, null, null, null, null, false);
                }
                c2h42.A00(c26tA0H);
                c1508870h = this.A0a;
                if (c1508870h.A01) {
                    c9oj = null;
                } else {
                    int iCsH7 = c5nw.CsH(C0RG.A0c);
                    ImmutableList immutableList3 = c1508870h.A00;
                    C24750yX.A0C(immutableList3);
                    c9oj = new C9OJ(fbUserSession, new C29X(new C29X(new C29X(new C29X(null, new C61692qy(num3, new C480229l(c5nw.CsH(C0RG.A06)), 2)), new C61682qx(C0RG.A0C, 0, i11 | 9221401712017801216L)), new C50192Ix(num3, new C186668qQ(8, c2h42, this))), new C50192Ix(num4, new C186668qQ(9, c2h42, this))), c137236bs, immutableList3, iCsH7);
                }
                c2h42.A00(c9oj);
                C26T c26tA0H2 = C2H5.A0H(c41681s62, c2h42, c29xA00, null, null, null, null, null, false);
                C25W.A01(null, new ComposerOnCreateLayoutEnd(threadKey.A0z().hashCode()));
                return c26tA0H2;
            }
            strA08 = AbstractC480029j.A08(c2h42, 2132025218);
            migColorScheme = c5nw.A00;
            c186738qX = new C186738qX(2, c2jgA00, this, c168827uu);
            c186788qc = new C186788qc(1, c2jgA00, c168827uu, this, objA05, objA06, c4h5);
            c186688qS = new C186688qS(13, c168827uu, this);
        }
        c9nx = new C9NX(fbUserSession, migColorScheme, strA08, c186738qX, c186788qc, c186688qS, false);
        c2h42.A00(c9nx);
        if (list != null) {
            c72b2 = this.A0q;
            if (c72b2 == null) {
                listBuild = list;
                C24750yX.A0C(interfaceC22548AnS);
                zA16 = threadKey.A16();
                if (!zA16) {
                }
            }
        }
        c2h42.A00((c87v == null && !z35 && c142566lf2 == null) ? new C9OP(this.A0E, fbUserSession, this.A0R, c5nw.A00, c4h5, c87v, c147916v2.A00(threadKey), null, null, this.A0t, this.A0u, i9, AbstractC148016vC.A01(fbUserSession, threadKey)) : !c1509170k.A04 ? new C196309Mz(fbUserSession, c5nw.A00, c4h5, C31481Sx.A01()) : null);
        c2h42.A00((interfaceC164647mX == null && c142566lf2 == null) ? new C9O7(fbUserSession, new C49332Fj(new C186608qJ(this, 12)), c5nw.A00) : null);
        if (c7jn != null) {
            c9n3 = null;
        }
        c2h42.A00(c9n3);
        if (c142566lf2 != null) {
        }
        c2h42.A00(c9nq);
        if (c142566lf2 == null) {
        }
        if (z19) {
            anonymousClass271A0g = null;
        }
        c2h42.A00(anonymousClass271A0g);
        c72b = this.A0q;
        if (c72b == null) {
            if (z6) {
            }
        }
        c2h42.A00(anonymousClass271A0g3);
        if (z14) {
            c196509Nt = null;
        }
        c2h42.A00(c196509Nt);
        if (z22) {
            c25101BqU = null;
        }
        c2h42.A00(c25101BqU);
        c72x = this.A0M;
        if (c72x == null) {
            c25101BqU2 = null;
        }
        c2h42.A00(c25101BqU2);
        c70d = this.A0c;
        if (c70d.A03) {
            c25472BxAA2N = null;
        }
        c2h42.A00(c25472BxAA2N);
        c70h = this.A09;
        if (c70h.A05) {
            c25430BwUA2N = null;
        }
        c2h42.A00(c25430BwUA2N);
        if (z4) {
        }
        c2h42.A00(c26tA0H);
        c1508870h = this.A0a;
        if (c1508870h.A01) {
        }
        c2h42.A00(c9oj);
        C26T c26tA0H22 = C2H5.A0H(c41681s62, c2h42, c29xA00, null, null, null, null, null, false);
        C25W.A01(null, new ComposerOnCreateLayoutEnd(threadKey.A0z().hashCode()));
        return c26tA0H22;
    }
}
