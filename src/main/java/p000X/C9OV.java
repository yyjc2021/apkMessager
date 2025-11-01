package p000X;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9OV */
/* loaded from: classes5.dex */
public final class C9OV extends C1H4 {
    public final C188138tl A00;
    public final Capabilities A01;
    public final C5W2 A02;
    public final AbstractC187958sr A03;
    public final CharSequence A04;
    public final int A05;
    public final FbUserSession A06;
    public final C6BA A07;
    public final InterfaceC44335Kuv A08;
    public final C169337vm A09;
    public final AnonymousClass277 A0A;
    public final Integer A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    public C9OV(FbUserSession fbUserSession, C188138tl c188138tl, C6BA c6ba, InterfaceC44335Kuv interfaceC44335Kuv, Capabilities capabilities, C5W2 c5w2, C169337vm c169337vm, AbstractC187958sr abstractC187958sr, AnonymousClass277 anonymousClass277, CharSequence charSequence, Integer num, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        C18Q.A0J(1, fbUserSession, c169337vm, c5w2, c6ba);
        C24750yX.A0G(c188138tl, 22);
        C24750yX.A0G(capabilities, 23);
        this.A06 = fbUserSession;
        this.A09 = c169337vm;
        this.A02 = c5w2;
        this.A07 = c6ba;
        this.A05 = i;
        this.A0B = num;
        this.A0D = z;
        this.A04 = charSequence;
        this.A08 = interfaceC44335Kuv;
        this.A03 = abstractC187958sr;
        this.A0C = z2;
        this.A0J = z3;
        this.A0K = z4;
        this.A0G = z5;
        this.A0H = z6;
        this.A0E = z7;
        this.A0F = z8;
        this.A0A = anonymousClass277;
        this.A0I = z9;
        this.A00 = c188138tl;
        this.A01 = capabilities;
    }

    public static final SpannableString A05(Integer num, String str, Function0 function0) {
        int i;
        SpannableString spannableStringValueOf = SpannableString.valueOf(str);
        ArrayList arrayListA1E = AbstractC16250gj.A1E(new StyleSpan(1), new C1931399g(function0, 8));
        if (num != null) {
            arrayListA1E.add(new ForegroundColorSpan(num.intValue()));
        }
        Iterator it = arrayListA1E.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int length = str.length();
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                i = Character.isLetter(str.charAt(i)) ? 0 : i + 1;
            }
            spannableStringValueOf.setSpan(next, i, spannableStringValueOf.length(), 33);
        }
        return spannableStringValueOf;
    }

    private final C169367vp A06(Spannable spannable, FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, Capabilities capabilities, CharSequence charSequence, int i) {
        C169337vm c169337vm = this.A09;
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C5W2 c5w2 = this.A02;
        String str = c5w2.A08;
        C6BA c6ba = this.A07;
        int i2 = this.A05;
        Integer num = this.A0B;
        boolean z = this.A0D;
        return C169337vm.A00(fbUserSession, c41681s6AgU, c6ba, this.A08, capabilities, c5w2, c169337vm, this.A03, this.A0A, spannable, charSequence, num, null, null, str, i, i2, z, this.A0C, this.A0J, this.A0K, this.A0G, this.A0H, this.A0E, this.A0F, this.A0I);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Spannable spannableValueOf;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, AZT.A00);
        C5W2 c5w2 = this.A02;
        CharSequence charSequenceA18 = (Spannable) C187728sQ.A00(c479229a, this, new Object[]{c5w2.A03, this.A04}, 40);
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, new C188018sx(23, c2jgA00, this));
        if (c5w2.B09(C1299469t.A00) == null) {
            charSequenceA18 = AbstractC165607oQ.A18(this.A07, charSequenceA18);
        }
        CharSequence charSequence = charSequenceA18;
        C188138tl c188138tl = this.A00;
        if (((InterfaceC22133AgJ) c188138tl.A02).BWl(c5w2)) {
            InterfaceC22190AhJ interfaceC22190AhJ = (InterfaceC22190AhJ) c188138tl.A03;
            if (interfaceC22190AhJ.D92(charSequence) && !AbstractC165627oS.A1Y(c2jgA00)) {
                FbUserSession fbUserSession = this.A06;
                boolean z = c188138tl.A06;
                C169367vp c169367vpA06 = A06(z ? null : AbstractC165607oQ.A0A(interfaceC22190AhJ.BLD(charSequence)).append((CharSequence) A05((Integer) c188138tl.A00, AbstractC480029j.A08(c479229a, 2132033941), function0A00)), fbUserSession, c479229a, this.A01, z ? A05(null, AbstractC480029j.A08(c479229a, 2132033941), function0A00) : null, interfaceC22190AhJ.Ay3());
                if (!c188138tl.A04 || AbstractC165627oS.A1Y(c2jgA00)) {
                    return c169367vpA06;
                }
                C2GO c2goA0e = AbstractC165607oQ.A0e(c169367vpA06, c479229a.A06);
                AbstractC165617oR.A1L(c2goA0e, C187118rD.A00(function0A00, 47));
                return c2goA0e.A2N();
            }
        }
        FbUserSession fbUserSession2 = this.A06;
        if (c188138tl.A05 || !((InterfaceC22190AhJ) c188138tl.A03).D92(charSequence)) {
            spannableValueOf = SpannableString.valueOf(charSequence);
        } else {
            spannableValueOf = AbstractC165607oQ.A0A(charSequence).append((CharSequence) A05((Integer) c188138tl.A00, AbstractC10760Rg.A0N(AbstractC480029j.A08(c479229a, 2132033940), '\n'), function0A00));
            C24750yX.A0F(spannableValueOf);
        }
        return A06(spannableValueOf, fbUserSession2, c479229a, this.A01, null, Integer.MAX_VALUE);
    }
}
