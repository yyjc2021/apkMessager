package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.util.Patterns;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.regex.Matcher;
import kotlin.jvm.functions.Function0;

@Deprecated
/* renamed from: X.8wX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189638wX extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C188138tl A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44335Kuv A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC164647mX A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A06;

    public C189638wX() {
        super("MigXmaMessageHeader");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str;
        AnonymousClass273 anonymousClass273A00;
        final FbUserSession fbUserSession = this.A01;
        final MigColorScheme migColorScheme = this.A03;
        final CharSequence charSequence = this.A06;
        int i = this.A00;
        final InterfaceC164647mX interfaceC164647mX = this.A05;
        final C188138tl c188138tl = this.A02;
        InterfaceC44335Kuv interfaceC44335Kuv = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, migColorScheme, charSequence);
        if (charSequence.length() == 0) {
            return null;
        }
        Matcher matcher = Patterns.WEB_URL.matcher(charSequence);
        if (matcher.find()) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(matcher.group());
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            str = C0CU.A03(uriA04) ? "show_message_header_with_facebook_uri_link" : "show_message_header_with_other_valid_uri_link";
        } else {
            str = "show_message_header_with_custom_message_text";
        }
        final C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A27(str);
        c2heA05.A2v(false);
        c2heA05.A2p(migColorScheme);
        AbstractC165617oR.A1R(c2heA05, i);
        C2O6 c2o6 = new C2O6(i, i);
        C2H9 c2h9 = c2heA05.A01;
        c2h9.A0J = c2o6;
        c2heA05.A0G();
        c2heA05.A2c();
        c2h9.A0P = interfaceC44335Kuv;
        if (c188138tl != null) {
            anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A0K();
            final Context contextA00 = C41681s6.A00(c41681s6);
            anonymousClass273A00.A2P(new C1H4(contextA00, fbUserSession, c188138tl, migColorScheme, c2heA05, interfaceC164647mX, charSequence) { // from class: X.9OI
                public final C273418w A00 = C273318u.A00(101105);
                public final C188138tl A01;
                public final Context A02;
                public final FbUserSession A03;
                public final MigColorScheme A04;
                public final C2HE A05;
                public final InterfaceC164647mX A06;
                public final CharSequence A07;

                {
                    this.A03 = fbUserSession;
                    this.A05 = c2heA05;
                    this.A07 = charSequence;
                    this.A02 = contextA00;
                    this.A04 = migColorScheme;
                    this.A01 = c188138tl;
                    this.A06 = interfaceC164647mX;
                }

                private final SpannableStringBuilder A05(InterfaceC881248q interfaceC881248q, String str2, Function0 function0) {
                    SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(str2);
                    AbstractC30254EFd abstractC30254EFdA01 = ((EFW) C273418w.A0D(this.A00)).A01(C41681s6.A00(interfaceC881248q.AgU()), A8B.A00(function0, 69), this.A04, C0RG.A00);
                    int length = str2.length();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            i2 = -1;
                            break;
                        }
                        if (Character.isLetter(str2.charAt(i2))) {
                            break;
                        }
                        i2++;
                    }
                    spannableStringBuilderA0A.setSpan(abstractC30254EFdA01, i2, spannableStringBuilderA0A.length(), 33);
                    return spannableStringBuilderA0A;
                }

                @Override // p000X.C1H4
                public C1GB render(C479229a c479229a) {
                    CharSequence charSequenceAppend;
                    C24750yX.A0G(c479229a, 0);
                    C2JG c2jgA00 = C2JB.A00(c479229a, AYY.A00);
                    Function0 function0A00 = AbstractC76923hg.A00(c479229a, new C22377Akd(c2jgA00, 12));
                    InterfaceC164647mX interfaceC164647mX2 = this.A06;
                    if (interfaceC164647mX2 != null) {
                        C188138tl c188138tl2 = this.A01;
                        if (((InterfaceC22133AgJ) c188138tl2.A02).BWl(interfaceC164647mX2)) {
                            InterfaceC22190AhJ interfaceC22190AhJ = (InterfaceC22190AhJ) c188138tl2.A03;
                            CharSequence charSequence2 = this.A07;
                            if (interfaceC22190AhJ.D92(charSequence2) && !AbstractC165627oS.A1Y(c2jgA00)) {
                                if (c188138tl2.A06) {
                                    this.A05.A01.A0Q = A05(c479229a, AbstractC480029j.A08(c479229a, 2132026885), function0A00);
                                }
                                C2HE c2he = this.A05;
                                c2he.A2g(interfaceC22190AhJ.Ay3());
                                SpannableStringBuilder spannableStringBuilderAppend = AbstractC165607oQ.A0A(interfaceC22190AhJ.BLD(charSequence2)).append((CharSequence) A05(c479229a, AbstractC480029j.A08(c479229a, 2132026885), function0A00));
                                C24750yX.A0F(spannableStringBuilderAppend);
                                c2he.A2q(spannableStringBuilderAppend);
                                C2H9 c2h9A2N = c2he.A2N();
                                if (!c188138tl2.A04 || AbstractC165627oS.A1Y(c2jgA00)) {
                                    return c2h9A2N;
                                }
                                C2GO c2goA0e = AbstractC165607oQ.A0e(c2h9A2N, c479229a.A06);
                                AbstractC165617oR.A1L(c2goA0e, new ECa(function0A00, 48));
                                return c2goA0e.A2N();
                            }
                        }
                    }
                    C2HE c2he2 = this.A05;
                    CharSequence charSequence3 = this.A07;
                    if (this.A01.A05) {
                        charSequenceAppend = SpannableString.valueOf(charSequence3);
                    } else {
                        charSequenceAppend = AbstractC165607oQ.A0A(charSequence3).append((CharSequence) A05(c479229a, AbstractC10760Rg.A0N(AbstractC480029j.A08(c479229a, 2132026884), '\n'), function0A00));
                        C24750yX.A0F(charSequenceAppend);
                    }
                    c2he2.A2q(charSequenceAppend);
                    return c2he2.A2N();
                }
            });
        } else {
            c2heA05.A2q(charSequence);
            anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A0K();
            anonymousClass273A00.A2O(c2heA05);
        }
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A01, this.A05, this.A06, Integer.valueOf(this.A00), this.A04};
    }
}
