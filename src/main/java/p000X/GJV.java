package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GJV {
    public static final void A00(C34181GBe c34181GBe, ImmutableList.Builder builder) {
        if (!AbstractC34391GLo.A02(c34181GBe.A07)) {
            throw C18N.A0k();
        }
        C3Mk c3Mk = (C3Mk) AbstractC272018e.A05(66720);
        c3Mk.A05(c34181GBe.A0C, c34181GBe.A0E, c34181GBe.A0G);
        builder.addAll(c3Mk.A05);
    }

    public final ImmutableList A01(FbUserSession fbUserSession, C34181GBe c34181GBe) {
        C24750yX.A0I(fbUserSession, c34181GBe);
        ImmutableList.Builder builder = ImmutableList.builder();
        EnumC32503FMv enumC32503FMv = c34181GBe.A07;
        if (AbstractC34391GLo.A02(enumC32503FMv)) {
            C24750yX.A0F(builder);
            A00(c34181GBe, builder);
        } else if (enumC32503FMv == EnumC32503FMv.A09) {
            C24750yX.A0F(builder);
            String str = ((FbUserSessionImpl) fbUserSession).A00;
            String str2 = c34181GBe.A0C;
            if (str2 != null) {
                C3Mk c3Mk = (C3Mk) AbstractC272018e.A05(66720);
                c3Mk.A00 = 5;
                c3Mk.A05(str2, null, null);
                builder.addAll(c3Mk.A05);
            }
            ImmutableList immutableListA0c = c34181GBe.A09;
            if (immutableListA0c == null) {
                immutableListA0c = C18N.A0c();
            }
            C4GG c4ggA0e = C18N.A0e(immutableListA0c);
            while (c4ggA0e.hasNext()) {
                C34181GBe c34181GBe2 = (C34181GBe) c4ggA0e.next();
                if (!C24750yX.areEqual(c34181GBe2.A0D, str)) {
                    A00(c34181GBe2, builder);
                }
            }
        } else {
            String str3 = c34181GBe.A0C;
            C24750yX.A0F(builder);
            if (str3 != null) {
                C3Mk c3Mk2 = (C3Mk) AbstractC272018e.A05(66720);
                c3Mk2.A00 = 5;
                c3Mk2.A05(str3, null, null);
                builder.addAll(c3Mk2.A05);
            }
        }
        return C1C4.A01(builder);
    }
}
