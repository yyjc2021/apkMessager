package p000X;

import com.google.common.collect.ImmutableMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class ON3 extends C0RQ implements Function0 {
    public static final ON3 A00 = new ON3();

    public ON3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        C0K4 c0k4 = NP7.A0C;
        return ECF.A16(builderA0O, "cc-number", AbstractC44813L6s.A0o("cc[_\\-\\s]?number|credit[_\\-\\s]?card[_\\-\\s]?number|card[_\\-\\s]?Number|cc[_\\-\\s]?num|card[_\\-\\s]?No|number[_\\-\\s]?cc|card[_\\-\\s]?num|num[_\\-\\s]?card|number[_\\-\\s]?card|numer[_\\-\\s]?karty|n[u\u00fa]m[e\u00e9]ro.+tarjeta|n[u\u00fa]m[e\u00e9]ro.+carte|^[0123456789xX\u2022]{4}[- ][0123456789xX\u2022]{4}[- ][0123456789xX\u2022]{4}[- ][0123456789xX\u2022]{4}$", AbstractC44814L6t.A0u(builderA0O, "cc-csc", AbstractC44813L6s.A0o("cvv|cc[\\-_\\s]?csc|credit[\\-_\\s]?card[\\-_\\s]?cvc|cvv[\\-_\\s]?num|payment\\[card[\\-_\\s]?code\\]|payment[\\-_\\s:]?ccv|cvc|payment\\.cvc|[sS]ecurity.*[cC]ode|[cC]v[vn]|CV[VN]", AbstractC44814L6t.A0u(builderA0O, "cc-exp", AbstractC44813L6s.A0o("cc[\\-_\\s]?exp|expiryDate|expiry|[eE]xpir.*[dD]ate|[eE]xp.*[dD]ate|[cC]ard.*[eE]xpir|([cC]ard|[eE]xpir).*(.)\\2 *[/] *(.)\\3\\3?\\3?|expiration|mm\\s*[\\-_/]\\s*aa|mm\\s*[\\-_/]\\s*yy", AbstractC44814L6t.A0u(builderA0O, "cc-exp-month", AbstractC44813L6s.A0o("cc[\\-_\\s]?exp[\\-_\\s]?month|exp[\\-_\\s]?month|credit[\\-_\\s]?card[\\-_\\s]?month|card[\\-_\\s]?exp[\\-_\\s]?month|[eE]xpir.*[mM]onth|[cC]redit.*[cC]ard.*[mM]onth", AbstractC44814L6t.A0u(builderA0O, "cc-exp-year", AbstractC44813L6s.A0o("cc[\\-_\\s]?exp[\\-_\\s]?year|exp[\\-_\\s]?year|credit[\\-_\\s]?card[\\-_\\s]?year|card[\\-_\\s]?exp[\\-_\\s]?year|[eE]xpir.*[yY]ear|[cC]redit.*[cC]ard.*[yY]ear", AbstractC44814L6t.A0u(builderA0O, "cc-type", AbstractC44813L6s.A0o("cc-type", AbstractC44814L6t.A0u(builderA0O, "cc-name", AbstractC44813L6s.A0o("cc[\\-_\\s]?name|[nN]ame.*[oO]n.*[cC]ard|[cC]ard.*[nN]ame|[cC][cC].?[nN]ame|[cC]ard.*[oO]wner|[cC]ard.*[hH]older.*[nN]ame", AbstractC44814L6t.A0u(builderA0O, "cc-family-name", AbstractC44813L6s.A0o("cc[\\-_\\s]?family[\\-_\\s]?name|[cC]ard.*[lL]ast.*[nN]ame|[cC]ard.*[fF]amily.*[nN]ame", AbstractC44814L6t.A0u(builderA0O, "cc-additional-name", AbstractC44813L6s.A0o("cc[\\-_\\s]?additional[\\-_\\s]?name", AbstractC44813L6s.A0n(c0k4)), c0k4)), c0k4)), c0k4)), c0k4)), c0k4)), c0k4)), c0k4)), c0k4)));
    }
}
