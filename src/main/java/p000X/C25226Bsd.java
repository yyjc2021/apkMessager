package p000X;

import android.content.res.ColorStateList;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.gif.event.GifClickEvent;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import java.util.BitSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25226Bsd extends C1H4 {
    public final C0X0 A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final InterfaceC22548AnS A03;
    public final InterfaceC44541KyN A04;
    public final EAP A05;
    public final Function1 A06;
    public final boolean A07;
    public final int A08;
    public final ColorStateList A09;
    public final ColorStateList A0A;
    public final C23190Ayi A0B;
    public final C29X A0C;
    public final InterfaceC30135E9v A0D;
    public final InterfaceC30112E8y A0E;
    public final String A0F;
    public final List A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;

    public C25226Bsd(ColorStateList colorStateList, ColorStateList colorStateList2, C0X0 c0x0, FbUserSession fbUserSession, C29X c29x, InterfaceC22548AnS interfaceC22548AnS, InterfaceC30135E9v interfaceC30135E9v, InterfaceC44541KyN interfaceC44541KyN, EAP eap, InterfaceC30112E8y interfaceC30112E8y, List list, Function1 function1, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        C18P.A1I(fbUserSession, interfaceC30112E8y);
        C24750yX.A0G(interfaceC44541KyN, 17);
        this.A01 = fbUserSession;
        this.A0E = interfaceC30112E8y;
        this.A03 = interfaceC22548AnS;
        this.A0J = z;
        this.A0D = interfaceC30135E9v;
        this.A08 = i;
        this.A09 = colorStateList;
        this.A0F = "";
        this.A0H = z2;
        this.A0G = list;
        this.A0I = z3;
        this.A0C = c29x;
        this.A0A = colorStateList2;
        this.A05 = eap;
        this.A07 = z4;
        this.A00 = c0x0;
        this.A04 = interfaceC44541KyN;
        this.A06 = function1;
        this.A0B = new C23190Ayi(2);
        this.A02 = C273518x.A00(148138);
    }

    public static final COS A05(C1075453g c1075453g, List list, int i) {
        if (AbstractC22360AkL.A1X(c1075453g)) {
            return COS.A09;
        }
        InterfaceC30058E6v interfaceC30058E6v = ((BS2) list.get(i)).A04;
        C24750yX.A0K(interfaceC30058E6v, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.gif.logging.GifSendSurface");
        return (COS) interfaceC30058E6v;
    }

    public static final void A06(C1075453g c1075453g, C25226Bsd c25226Bsd, InterfaceC30059E6w interfaceC30059E6w, List list, int i) {
        MessengerExternalMediaResource messengerExternalMediaResource;
        if (!(interfaceC30059E6w instanceof MessengerExternalMediaResource) || (messengerExternalMediaResource = (MessengerExternalMediaResource) interfaceC30059E6w) == null) {
            return;
        }
        COS cosA05 = A05(c1075453g, list, i);
        Function1 function1 = c25226Bsd.A06;
        String str = messengerExternalMediaResource.A04;
        C24750yX.A0C(str);
        String str2 = messengerExternalMediaResource.A05;
        C24750yX.A0G(cosA05, 2);
        GifClickEvent gifClickEvent = new GifClickEvent();
        gifClickEvent.A01 = messengerExternalMediaResource;
        gifClickEvent.A00 = cosA05;
        gifClickEvent.A02 = str;
        gifClickEvent.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(gifClickEvent);
        if (c25226Bsd.A0I) {
            function1.invoke(DeactivateAllEvent.A03);
            return;
        }
        InterfaceC30135E9v interfaceC30135E9v = c25226Bsd.A0D;
        if (interfaceC30135E9v != null) {
            interfaceC30135E9v.AGj();
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0J;
        C24750yX.A0G(c479229a, 0);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A02);
        FbUserSession fbUserSession = this.A01;
        boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72340086921957587L);
        boolean zA1X2 = C18N.A1X(C1CO.A04(c0m4A0I), 72340086922023124L);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29594DvB.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29595DvC.A00);
        C41681s6 c41681s6 = c479229a.A06;
        List list = (List) AbstractC22357AkI.A0k(c479229a, this, new Object[]{c41681s6}, 12);
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new E49(21, list, c2jgA00, this, c1075453gA00));
        Object objA00 = C2J4.A00(c479229a, new C22431AlV(20, c479229a, this, zA1X), new Object[0]);
        C24750yX.A0C(objA00);
        DJR djr = (DJR) objA00;
        C29X c29x = this.A0C;
        Boolean bool = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A0J) {
            C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22360AkL.A0T(null, 0, AbstractC22357AkI.A06()), AbstractC22353AkE.A0l(0, AbstractC165627oS.A0F()), 0, AbstractC165627oS.A0B());
            C41681s6 c41681s62 = c2h4A0V.A00;
            anonymousClass271A0J = AbstractC165617oR.A0J(new C25116Bqj(this.A09, this.A0A, this.A03, this.A0D, bool, this.A0F, function2A02, this.A08, 1408, this.A0H), c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA0K);
        } else {
            anonymousClass271A0J = null;
        }
        c2h4A0V.A00(anonymousClass271A0J);
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22361AkM.A0I(AbstractC22362AkN.A0I(null, zA1X ? 12 : 0, 0));
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        BZ0 bz0A05 = C25485BxN.A05(c2h4A0V2.A00);
        C25485BxN c25485BxN = bz0A05.A01;
        c25485BxN.A05 = fbUserSession;
        BitSet bitSet = bz0A05.A02;
        bitSet.set(1);
        c25485BxN.A0H = this.A0E;
        bitSet.set(0);
        c25485BxN.A00 = 2132035670;
        c25485BxN.A0I = this.A0F;
        bitSet.set(2);
        c25485BxN.A03 = null;
        c25485BxN.A0J = "stax_gif_search_key";
        bitSet.set(3);
        bz0A05.A01.A02 = AbstractC165637oT.A05(c2h4A0V2, 94.0d);
        bz0A05.A02.set(4);
        bz0A05.A01.A0A = AbstractC165607oQ.A0b(C29946E2n.A00);
        bz0A05.A01.A0C = C22405Al5.A00(this, 7);
        C49332Fj c49332FjA00 = C22405Al5.A00(this, 8);
        C25485BxN c25485BxN2 = bz0A05.A01;
        c25485BxN2.A0B = c49332FjA00;
        c25485BxN2.A0L = this.A0G;
        c25485BxN2.A04 = this.A0B;
        c25485BxN2.A0F = djr;
        c25485BxN2.A0N = true;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C29734DxS(c2h4A0V2, c1075453gA00, c2jgA00, this, list, zA1X, zA1X2));
        C25485BxN c25485BxN3 = bz0A05.A01;
        c25485BxN3.A0D = c49332FjA0b;
        BitSet bitSet2 = bz0A05.A02;
        bitSet2.set(5);
        c25485BxN3.A0P = true;
        AbstractC165617oR.A1K(bz0A05, bitSet2, bz0A05.A03);
        AbstractC165627oS.A1H(bz0A05.A01, c41681s63, c2h4A0V2, c2h4A0V, c29xA0I);
        int iA08 = AbstractC165627oS.A08(c2jgA00);
        InterfaceC22548AnS interfaceC22548AnS = this.A03;
        C22428AlS c22428AlS = new C22428AlS(23, list, c2jgA00, c2h4A0V, this);
        C18O.A1L(list, 1, interfaceC22548AnS);
        C25092BqL c25092BqL = new C25092BqL();
        c25092BqL.A06 = list;
        c25092BqL.A02 = iA08;
        c25092BqL.A04 = interfaceC22548AnS;
        c25092BqL.A07 = c22428AlS;
        c25092BqL.A08 = false;
        c25092BqL.A03 = null;
        c25092BqL.A01 = 48.0f;
        c25092BqL.A00 = 10.0f;
        c25092BqL.A05 = null;
        return AbstractC22358AkJ.A0S(c25092BqL, c41681s6, c2h4A0V, c29x);
    }
}
