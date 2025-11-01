package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.96S */
/* loaded from: classes5.dex */
public final class C96S implements InterfaceC22077AfD {
    public final FbUserSession A00;
    public final InterfaceC22077AfD A01;

    @NeverInline
    public C96S(FbUserSession fbUserSession, InterfaceC22077AfD interfaceC22077AfD) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = interfaceC22077AfD;
    }

    @Override // p000X.InterfaceC22077AfD
    public C1GB AJO(FbUserSession fbUserSession, C41681s6 c41681s6, C29X c29x, C82W c82w, String str, String str2, String str3, String str4, Function1 function1, C08Q c08q, int i) {
        int iA00;
        C29X c29xA0d = c29x;
        AbstractC93764aE.A0j(0, fbUserSession, str, c82w);
        C271918d c271918dA00 = C271918d.A00(69266);
        Sticker stickerA02 = ((C139266fc) C1C7.A02(null, fbUserSession, 66663)).A02(str);
        if (stickerA02 == null || ((C139276fd) c271918dA00.get()).A06(stickerA02) == null) {
            return this.A01.AJO(fbUserSession, c41681s6, c29xA0d, c82w, str, str2, str3, str4, null, c08q, i);
        }
        if (c29x == null) {
            c29xA0d = C29X.A02;
        }
        String strValueOf = String.valueOf(((C139276fd) c271918dA00.get()).A06(stickerA02));
        float f = c82w.A00;
        if (str2 != null) {
            C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A0N, str2, 0);
            if (c29xA0d == C29X.A02) {
                c29xA0d = null;
            }
            c29xA0d = AbstractC165607oQ.A0d(c29xA0d, c61692qyA0t);
        }
        String str5 = c82w.A07;
        if (str5 == null || AbstractC18130li.A0Q(str5)) {
            C272118f.A01(98495);
            iA00 = C85V.A00(null, c82w.A06);
        } else {
            C272118f.A01(68469);
            iA00 = C210119zK.A00(str5);
        }
        return new BtT(AbstractC165607oQ.A0d(c29xA0d != C29X.A02 ? c29xA0d : null, AbstractC165607oQ.A0s(C0RG.A0C, 0, AbstractC165617oR.A07(AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(iA00)))), str, strValueOf, f, i);
    }
}
