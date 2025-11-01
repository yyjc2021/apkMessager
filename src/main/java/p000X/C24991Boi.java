package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Boi */
/* loaded from: classes6.dex */
public final class C24991Boi extends C1H4 {
    public FbUserSession A00;
    public C95K A01;
    public C137466cK A02;
    public ThreadSummary A03;
    public MigColorScheme A04;

    /* JADX WARN: Removed duplicated region for block: B:98:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C24454Bg3 A05(InterfaceC881248q interfaceC881248q, C24991Boi c24991Boi, QuickReplyItem quickReplyItem) {
        C1GB c1gbA2N;
        Uri uriA04;
        ImmutableList immutableList = c24991Boi.A02.A00;
        if (immutableList == null) {
            return null;
        }
        int iIndexOf = immutableList.indexOf(quickReplyItem);
        C8Y2 c8y2 = quickReplyItem.A02;
        if (c8y2 == null) {
            c1gbA2N = null;
        } else {
            int iOrdinal = c8y2.ordinal();
            if (iOrdinal == 3) {
                AbstractC38141kx abstractC38141kx = quickReplyItem.A06;
                String strA0J = C0FA.A0J(abstractC38141kx != null ? abstractC38141kx.A0G("sticker_id") : null, null);
                if (strA0J == null) {
                    c1gbA2N = null;
                } else {
                    String strA0J2 = C0FA.A0J(abstractC38141kx != null ? abstractC38141kx.A0G(AbstractC93724aA.A00(102)) : null, null);
                    if (strA0J2 == null) {
                        c1gbA2N = null;
                    } else {
                        String strA0J3 = C0FA.A0J(abstractC38141kx != null ? abstractC38141kx.A0G(AbstractC165597oP.A00(733)) : null, null);
                        String strA0J4 = C0FA.A0J(abstractC38141kx != null ? abstractC38141kx.A0G(AbstractC165597oP.A00(732)) : null, null);
                        C143476nB c143476nB = new C143476nB();
                        c143476nB.A0D = strA0J;
                        c143476nB.A0F = strA0J2;
                        if (strA0J3 == null) {
                            strA0J3 = "";
                        }
                        try {
                            uriA04 = C0C4.A04(strA0J3);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        if (uriA04 == null) {
                            uriA04 = Uri.EMPTY;
                        }
                        c143476nB.A08 = uriA04;
                        if (strA0J4 == null) {
                            strA0J4 = "";
                        }
                        Uri uriA042 = null;
                        try {
                            uriA042 = C0C4.A04(strA0J4);
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                        }
                        c143476nB.A01 = uriA042;
                        c143476nB.A03(AbstractC1718680i.A01(null, null, null, null, null, null, null));
                        Sticker stickerA00 = c143476nB.A00();
                        BZS bzsA05 = C25482BxK.A05(interfaceC881248q.AgU());
                        bzsA05.A2Q(c24991Boi.A00);
                        bzsA05.A2R(stickerA00);
                        bzsA05.A2P(0);
                        C29Y c29y = C29X.A02;
                        AbstractC22361AkM.A1D(bzsA05, null, C0RG.A1G, new C43778Kl0(c24991Boi, quickReplyItem, strA0J2, iIndexOf, 0), 2);
                        AbstractC165617oR.A1A(bzsA05);
                        EnumC25882CIc enumC25882CIc = EnumC25882CIc.A03;
                        C25482BxK c25482BxK = bzsA05.A01;
                        c25482BxK.A07 = enumC25882CIc;
                        c25482BxK.A0C = COR.A03;
                        c25482BxK.A0G = true;
                        c1gbA2N = bzsA05.A2N();
                    }
                }
            } else if (iOrdinal == 4) {
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                C29Y c29y2 = C29X.A02;
                C29X c29xA0P = AbstractC22361AkM.A0P(C61672qw.A00(null, C0RG.A01, 100.0f, 0), new C22563Ani(iIndexOf, 6, c24991Boi, quickReplyItem));
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
                C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V, 0);
                c49312FhA0V.A2Q();
                AbstractC22353AkE.A1D(EnumC34131dQ.A5n, c45761zkA0O, c49312FhA0V, c24991Boi.A04.BCT());
                AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0V);
                c1gbA2N = C2H5.A0B(c41681s6AgU, c2h4A0V, c29xA0P);
            }
        }
        MigColorScheme migColorScheme = c24991Boi.A04;
        C29Y c29y3 = C29X.A02;
        C29X c29xA0P2 = AbstractC165647oU.A0P(null, C0RG.A00, 0, AbstractC22357AkI.A09());
        C24750yX.A0G(migColorScheme, 1);
        C24454Bg3 c24454Bg3 = new C24454Bg3();
        c24454Bg3.A03 = migColorScheme;
        c24454Bg3.A01 = c1gbA2N;
        c24454Bg3.A04 = false;
        c24454Bg3.A00 = C01882._name_removed__res_0x7f19000e;
        c24454Bg3.A02 = c29xA0P2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24454Bg3;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C29963E3e.A00(this, 11));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A09, 0, AbstractC22358AkJ.A08());
        int iBHB = this.A04.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22362AkN.A0f(c29xA00, num, iBHB), num, function1A01);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        ImmutableList immutableList = this.A02.A00;
        C24750yX.A0K(immutableList, "null cannot be cast to non-null type kotlin.collections.Iterable<com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem>");
        AnonymousClass655.A02(anonymousClass655A0Y, immutableList, C29831DzC.A00, C22602AoL.A01(this, 41));
        return new C120995n2(c4fk, null, null, null, null, c29xA0Y, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
