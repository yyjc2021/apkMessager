package p000X;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Brv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25190Brv extends C1H4 {
    public final long A00;
    public final Handler A01;
    public final FbUserSession A02;
    public final C29X A03;
    public final E85 A04;
    public final C23006AvK A05;
    public final String A06;
    public final Function1 A07;
    public final boolean A08;
    public final boolean A09;

    public C25190Brv(FbUserSession fbUserSession, C29X c29x, E85 e85, String str, Function1 function1, long j, boolean z, boolean z2) {
        C18P.A1J(fbUserSession, str);
        this.A02 = fbUserSession;
        this.A03 = c29x;
        this.A06 = str;
        this.A00 = j;
        this.A08 = z;
        this.A09 = z2;
        this.A04 = e85;
        this.A07 = function1;
        this.A01 = AnonymousClass001.A09();
        this.A05 = new C23006AvK(this, 2);
    }

    public static final String A05(String str) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = C18O.A0w(str, "_", 0).iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            try {
                char[] chars = Character.toChars(Integer.parseInt(strA0h, 16));
                C24750yX.A0C(chars);
                sbA0k.append(new String(chars));
            } catch (NumberFormatException unused) {
                C0NH c0nhA0O = C18P.A0O();
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append('\"');
                sbA0k2.append(strA0h);
                sbA0k2.append("\" is not a valid hexadecimal number. Failed to parse string: \"");
                c0nhA0O.DBI("EmojiReactionComponentSpec", C18P.A0n(str, "\".", sbA0k2));
            } catch (IllegalArgumentException e) {
                C0NH c0nhA0O2 = C18P.A0O();
                String message = e.getMessage();
                if (message == null) {
                    message = AbstractC10760Rg.A0k("Failed to parse string: \"", str, "\".");
                }
                c0nhA0O2.DBI("EmojiReactionComponentSpec", message);
            }
        }
        return C24750yX.A03(sbA0k);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
        String str = this.A06;
        AbstractC480329m.A00(c479229a);
        Drawable drawableAlc = interfaceC77103i2A0x.Alc(A05(str), AbstractC165617oR.A02(c479229a, this.A00));
        if (drawableAlc == null) {
            C18P.A0O().DBI("EmojiReactionComponent", AbstractC10760Rg.A0Z("Unable to get emoji drawable for codepoint ", str));
            return C2H5.A00(c479229a.A06);
        }
        if (!this.A09) {
            C2GG c2ggA05 = C2GF.A05(c479229a.A06);
            c2ggA05.A2T(drawableAlc);
            E85 e85 = this.A04;
            c2ggA05.A2E(AnonymousClass001.A1S(e85));
            AbstractC165617oR.A1L(c2ggA05, new C22819AsD(this, 41));
            c2ggA05.A28(e85 != null ? "android.widget.Button" : "android.widget.ImageView");
            c2ggA05.A1h(AbstractC165607oQ.A0b(new C22819AsD(this, 42)));
            AbstractC480329m.A00(c479229a);
            c2ggA05.A2L(A05(str));
            AbstractC49322Fi.A00(c2ggA05, this.A03);
            return AbstractC165617oR.A0C(c2ggA05);
        }
        C29X c29x = this.A03;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C24070BZr c24070BZrA05 = C22537AnH.A05(c2h4A0V.A00);
        C22537AnH c22537AnH = c24070BZrA05.A00;
        c22537AnH.A06 = "rtc_meetups";
        c22537AnH.A05 = "incall_reaction_overlay";
        c24070BZrA05.A2O(R.raw.incall_reaction_overlay);
        c24070BZrA05.A2P(new SH6(drawableAlc, this, 1));
        c24070BZrA05.A0k(2.0f);
        c22537AnH.A07 = true;
        c24070BZrA05.A0p(40.0f);
        c24070BZrA05.A0a(40.0f);
        E85 e852 = this.A04;
        c24070BZrA05.A2E(e852 != null);
        AbstractC165617oR.A1L(c24070BZrA05, new C22819AsD(this, 39));
        c24070BZrA05.A28(e852 != null ? "android.widget.Button" : "android.widget.ImageView");
        c24070BZrA05.A1h(AbstractC165607oQ.A0b(new C22819AsD(this, 40)));
        AbstractC480329m.A00(c2h4A0V);
        c24070BZrA05.A2L(A05(str));
        c24070BZrA05.A0D();
        return AbstractC165617oR.A0J(c24070BZrA05.A00, c41681s6, c2h4A0V, c29x);
    }
}
