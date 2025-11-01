package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LCG {
    public final LNE A00;
    public final FbSharedPreferences A01;
    public final InterfaceC12750aj A02;
    public final InterfaceC12750aj A03;

    public LCG() {
        C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        C50230OHq c50230OHq = C50230OHq.A00;
        C50229OHp c50229OHp = C50229OHp.A00;
        this.A01 = fbSharedPreferencesA0W;
        this.A03 = c50230OHq;
        this.A02 = c50229OHp;
        LNE lne = new LNE();
        this.A00 = lne;
        lne.A01(c35291fi.A00);
    }

    public static final String A00(ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            C46963MYi c46963MYi = (C46963MYi) c4ggA0e.next();
            builder.add((Object) StringFormatUtil.formatStrLocaleSafe("%s:%d", C18O.A0g(c46963MYi.A01), Integer.valueOf(c46963MYi.A00)));
        }
        String strJoin = Joiner.m405on(',').join(builder.build());
        C24750yX.A0C(strJoin);
        return strJoin;
    }

    public static final void A01(C2R7 c2r7, LCG lcg) {
        c2r7.A0E("pigeon_reserved_keyword_module", "chat_heads");
        if (C18960nH.A01.BYv(2)) {
            C2R7.A01(c2r7);
        }
        lcg.A00.A02(c2r7);
    }
}
