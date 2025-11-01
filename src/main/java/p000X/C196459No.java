package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutStart;
import java.util.BitSet;

/* renamed from: X.9No, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196459No extends C1H4 {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final C137236bs A02;
    public final C141166iz A03;
    public final C70O A04;
    public final C72A A05;
    public final C70N A06;
    public final C70B A07;
    public final AnonymousClass705 A08;
    public final C146356sR A09;
    public final C147186tn A0A;

    public C196459No(FbUserSession fbUserSession, ThreadKey threadKey, C141166iz c141166iz, C70O c70o, C137236bs c137236bs, C72A c72a, C70N c70n, C70B c70b, AnonymousClass705 anonymousClass705, C146356sR c146356sR, C147186tn c147186tn) {
        AbstractC93764aE.A14(anonymousClass705, c147186tn, c70o);
        AbstractC93744aC.A1L(c70b, 8, c70n);
        this.A00 = fbUserSession;
        this.A02 = c137236bs;
        this.A01 = threadKey;
        this.A09 = c146356sR;
        this.A08 = anonymousClass705;
        this.A0A = c147186tn;
        this.A04 = c70o;
        this.A07 = c70b;
        this.A05 = c72a;
        this.A06 = c70n;
        this.A03 = c141166iz;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0176  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C9Q9 c9q9A2N;
        ActionModeCallbackC168917v4 actionModeCallbackC168917v4A00;
        ActionModeCallbackC168917v4 actionModeCallbackC168917v4A002;
        int i;
        int i2 = 0;
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        byte b4 = 0;
        byte b5 = 0;
        byte b6 = 0;
        byte b7 = 0;
        byte b8 = 0;
        byte b9 = 0;
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        C24750yX.A0G(c479229a, 0);
        C142566lf c142566lf = this.A04.A00;
        C147186tn c147186tn = this.A0A;
        InterfaceC22548AnS interfaceC22548AnS = c147186tn.A03;
        C24750yX.A0K(interfaceC22548AnS, "null cannot be cast to non-null type com.facebook.xapp.bolt.theme.mds.MdsBoltTheme");
        C5NW c5nw = (C5NW) interfaceC22548AnS;
        int i3 = c147186tn.A00;
        C271918d c271918dA00 = C271918d.A00(67371);
        ThreadKey threadKey = this.A01;
        C1GB c1gb = null;
        byte b13 = 0;
        byte b14 = 0;
        byte b15 = 0;
        byte b16 = 0;
        byte b17 = 0;
        byte b18 = 0;
        byte b19 = 0;
        byte b20 = 0;
        C25W.A01(null, new ComposerOnCreateLayoutStart(C18O.A03(threadKey)));
        C70N c70n = this.A06;
        C142566lf c142566lf2 = c70n.A01;
        if (c142566lf2 != null) {
            C195339Jg c195339JgA06 = C9Q5.A06(c479229a.A06);
            c195339JgA06.A2Q(this.A00);
            c195339JgA06.A01.A02 = AbstractC165607oQ.A0b(new C22399Akz(this, 19));
            c195339JgA06.A2P(c70n.A00);
            c195339JgA06.A2R(c5nw);
            c195339JgA06.A2T(c147186tn);
            c195339JgA06.A2S(c142566lf2);
            C9Q5 c9q5A2N = c195339JgA06.A2N();
            C24750yX.A0C(c9q5A2N);
            return c9q5A2N;
        }
        String[] strArr = C18O.A1W(threadKey.A06, C2M9.A0Q) ? new String[0] : new String[]{"image/png", "image/gif", "image/jpeg", "image/webp"};
        C29Y c29y = C29X.A02;
        Integer num = c147186tn.A04;
        int iIntValue = num != null ? num.intValue() : interfaceC22548AnS.CsH(C0RG.A0u);
        Integer num2 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0Q(null, num2, iIntValue, 2), C0RG.A0Y, new C22399Akz(this, 20));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (c142566lf != null) {
            C9JW c9jwA05 = C9Q9.A05(c2h4A0V.A00);
            FbUserSession fbUserSession = this.A00;
            C9Q9 c9q9 = c9jwA05.A01;
            c9q9.A00 = fbUserSession;
            BitSet bitSet = c9jwA05.A02;
            bitSet.set(2);
            c9q9.A03 = c5nw.A00;
            bitSet.set(1);
            c9q9.A05 = num;
            c9q9.A06 = !this.A07.A03;
            bitSet.set(3);
            c9q9.A04 = c142566lf;
            bitSet.set(0);
            c9jwA05.A01.A01 = AbstractC165607oQ.A0b(new C22399Akz(this, 21));
            c9q9A2N = c9jwA05.A2N();
        } else {
            c9q9A2N = null;
        }
        c2h4A0V.A00(c9q9A2N);
        C28u c28u = C28u.FLEX_END;
        Integer num3 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(C61692qy.A01(C61672qw.A00(null, num3, 0.0f, 1), num2, C28u.STRETCH, 1), C0RG.A1G, 0, AbstractC165627oS.A0G()).A00(C61682qx.A00(null, C0RG.A0u, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190043)));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession2 = this.A00;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C137236bs c137236bs = this.A02;
        C146356sR c146356sR = this.A09;
        AnonymousClass705 anonymousClass705 = this.A08;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22399Akz(this, 22));
        C72A c72a = this.A05;
        if (c72a != null) {
            boolean zA16 = threadKey.A16();
            actionModeCallbackC168917v4A00 = c72a.A00(true, zA16);
            actionModeCallbackC168917v4A002 = c72a.A00(false, zA16);
        } else {
            actionModeCallbackC168917v4A00 = null;
            actionModeCallbackC168917v4A002 = null;
        }
        boolean z = anonymousClass705.A05;
        C24750yX.A0G(fbUserSession2, 0);
        String strA0P = c41681s63.A0P(((C168927v5) c271918dA00.get()).A00(fbUserSession2, threadKey, z ? 2132029673 : 2132029674, false));
        C141166iz c141166iz = this.A03;
        if (c141166iz != null) {
            boolean zA1X = C18N.A1X(C1CO.A08(), 36326163375021015L);
            i = C01882._name_removed__res_0x7f190058;
            if (!zA1X) {
                i = C01882._name_removed__res_0x7f190004;
            }
        }
        boolean z2 = false;
        byte b21 = b12 == true ? 1 : 0;
        byte b22 = b11 == true ? 1 : 0;
        byte b23 = b10 == true ? 1 : 0;
        byte b24 = b9 == true ? 1 : 0;
        byte b25 = b8 == true ? 1 : 0;
        byte b26 = b7 == true ? 1 : 0;
        byte b27 = b6 == true ? 1 : 0;
        byte b28 = b5 == true ? 1 : 0;
        byte b29 = b4 == true ? 1 : 0;
        byte b30 = b3 == true ? 1 : 0;
        byte b31 = b2 == true ? 1 : 0;
        byte b32 = b == true ? 1 : 0;
        c2h4A0V2.A00(new C168937v6(actionModeCallbackC168917v4A00, actionModeCallbackC168917v4A002, fbUserSession2, c1gb, b20 == true ? 1 : 0, b19 == true ? 1 : 0, b18 == true ? 1 : 0, c41681s63, c49332FjA0b, b17 == true ? 1 : 0, b16 == true ? 1 : 0, c137236bs, anonymousClass705, c146356sR, c147186tn, b15 == true ? 1 : 0, b14 == true ? 1 : 0, strA0P, b13 == true ? 1 : 0, strArr, i2, b21, b22, b23, b24, b25, b26, i, b27, b28, b29, -12597248, 7, b30, b31, b32));
        C29X c29xA002 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0A, null, 2)), num3, 0.0f, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        int i4 = c147186tn.A02;
        boolean z3 = anonymousClass705.A03;
        boolean zA162 = threadKey.A16();
        if (c141166iz != null && C18N.A1X(C1CO.A08(), 36326163375021015L)) {
            z2 = true;
        }
        AbstractC165627oS.A1H(C80T.A00(null, null, fbUserSession2, c41681s64, AbstractC165607oQ.A0b(new C22399Akz(this, 23)), null, null, i3, i4, 129536, false, z3, zA162, false, false, z2, false, false), c41681s63, c2h4A0V3, c2h4A0V2, c29xA002);
        C26T c26tA0Y = AbstractC165607oQ.A0Y(C2H5.A0j(c41681s62, c2h4A0V2, c29xA00, c28u), c41681s6, c2h4A0V, c29xA0Y);
        C25W.A01(null, new ComposerOnCreateLayoutEnd(C18O.A03(threadKey)));
        return c26tA0Y;
    }
}
