package p000X;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Chronometer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.profiledirectory.sender.ProfileDirectoryMessageSender;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.storyreply.sender.StoryReplyMessageSender;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.XmaReplyMessageSender;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.DwU */
/* loaded from: classes6.dex */
public final class C29675DwU extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1505$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29675DwU(Object obj, int i) {
        super(0);
        this.f1505$t = i;
        this.A00 = obj;
    }

    public static C29675DwU A00(Object obj, int i) {
        return new C29675DwU(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00fe  */
    /* JADX WARN: Type inference failed for: r10v4, types: [X.2re, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        DAM dam;
        C9c6 c9c6;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxCallback c59116TiT;
        String str;
        ?? r10;
        switch (this.f1505$t) {
            case 0:
                C9LS c9ls = (C9LS) this.A00;
                boolean z2 = c9ls.A03;
                return c9ls.A04 ? z2 ? EnumC25927CJz.A05 : EnumC25927CJz.A04 : z2 ? EnumC25927CJz.A03 : EnumC25927CJz.A02;
            case 1:
                C131006Ej c131006Ej = (C131006Ej) this.A00;
                return new C131006Ej(c131006Ej.A00, c131006Ej.A01, c131006Ej.A02, false, false, false, false);
            case 2:
                ((C2JG) this.A00).A05(C29933E2a.A00);
                return C0Es.A00;
            case 3:
                return ((C50722Lj) C272118f.A01(67578)).A0C(((C22607AoR) this.A00).A00, 1318559679);
            case 4:
                ((Chronometer) this.A00).setOnChronometerTickListener(null);
                return C0Es.A00;
            case 5:
                ((Chronometer) this.A00).stop();
                return C0Es.A00;
            case 6:
                return C43911wQ.A01(((C479229a) this.A00).A06.A0C, C0RG.A01);
            case 7:
                ((InterfaceC44248KtU) this.A00).cancel();
                return C0Es.A00;
            case 8:
                ImmutableList.Builder builder = ImmutableList.builder();
                AbstractC187148rG abstractC187148rG = (AbstractC187148rG) this.A00;
                C24750yX.A0F(builder);
                abstractC187148rG.A01(builder);
                return builder.build();
            case 9:
                CVk cVk = (CVk) this.A00;
                C52742Wq c52742Wq = cVk.A06;
                long j = cVk.A01;
                long j2 = cVk.A00;
                z = false;
                interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                c59116TiT = new DTH(1, j, j2, new CBZ(c52742Wq, interfaceExecutorC879147rARm), c52742Wq, mailboxFutureImplA04, Long.MAX_VALUE);
                r10 = mailboxFutureImplA04;
                str = r10;
                if (!interfaceExecutorC879147rARm.CtE(c59116TiT)) {
                    r10.cancel(z);
                    return r10;
                }
            case 10:
                CVk cVk2 = (CVk) this.A00;
                C52742Wq c52742Wq2 = cVk2.A06;
                long j3 = cVk2.A01;
                long j4 = cVk2.A00;
                c52742Wq2.A0N(cVk2.A07.A01, j3, j4);
                z = false;
                interfaceExecutorC879147rARm = c52742Wq2.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                c59116TiT = new C59116TiT(4, j3, j4, new C25736CBa(c52742Wq2, interfaceExecutorC879147rARm), c52742Wq2, mailboxFutureImplA042);
                r10 = mailboxFutureImplA042;
                str = r10;
                if (!interfaceExecutorC879147rARm.CtE(c59116TiT)) {
                }
            case 11:
                return C18P.A0b(AbstractC93744aC.A0L(((C9WD) this.A00).A01), 2342158843193010492L);
            case 12:
                C29Y c29y = C29X.A02;
                C479229a c479229a = (C479229a) this.A00;
                return new C38527IOu(AbstractC22362AkN.A0e(C61682qx.A00(null, C0RG.A00, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190013)), c479229a, C01882._name_removed__res_0x7f190013, 0), KP6.A00, false);
            case 13:
                ((LithoView) ((CEq) this.A00).A00.getValue()).A12(null);
                return C0Es.A00;
            case 14:
                ((ShimmerFrameLayout) this.A00).A01(null);
                return C0Es.A00;
            case 15:
                C41681s6 c41681s6 = ((C479229a) this.A00).A06;
                AnonymousClass209 anonymousClass209 = new AnonymousClass209(C41681s6.A02(c41681s6));
                anonymousClass209.A01(c41681s6.A03.A01.A0O);
                return anonymousClass209.A00();
            case 16:
                return ((C25115Bqi) this.A00).A00;
            case 17:
                RunnableC28667Deq runnableC28667Deq = new RunnableC28667Deq((C2JG) this.A00);
                Handler handlerA09 = AnonymousClass001.A09();
                handlerA09.postDelayed(runnableC28667Deq, 2000L);
                return AbstractC22352AkD.A0K(new C22688Apo(41, handlerA09, runnableC28667Deq));
            case 18:
                C137236bs c137236bs = (C137236bs) this.A00;
                AbstractC167517se.A02(c137236bs, ActivateText.A04);
                AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
                return C0Es.A00;
            case 19:
                InterfaceC144396ol interfaceC144396ol = (InterfaceC144396ol) this.A00;
                if (interfaceC144396ol != null) {
                    interfaceC144396ol.DET(C74E.A04);
                }
                return C0Es.A00;
            case 20:
                C208949wR c208949wR = (C208949wR) this.A00;
                if (c208949wR == null || (c9c6 = c208949wR.A01) == null) {
                    return "";
                }
                String str2 = c9c6.A00;
                str = str2;
                return str2 == null ? "" : str;
            case 21:
                ((C9NJ) this.A00).A04.A00 = null;
                return C0Es.A00;
            case 22:
                return ((C9NJ) this.A00).A04.A01;
            case 23:
                dam = (DAM) this.A00;
                DAM.A00(dam.A01, dam);
                return C0Es.A00;
            case 24:
                AbstractC272018e.A05(68748);
                DAM dam2 = (DAM) this.A00;
                Context context = dam2.A08.A00;
                C33331bj c33331bj = C5NW.A01;
                int iCsH = C5NX.A00(context).CsH(C0RG.A0b);
                C29675DwU c29675DwUA00 = A00(dam2, 23);
                C23027Avg c23027Avg = new C23027Avg();
                c23027Avg.A00 = iCsH;
                c23027Avg.A01 = c29675DwUA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23027Avg;
            case 25:
                dam = (DAM) this.A00;
                EBO ebo = dam.A09;
                int i = ebo.BCr().A01;
                int i2 = ebo.BCr().A00;
                EBO ebo2 = dam.A09;
                int spanStart = ebo2.getSpanStart(dam.A0B.getValue());
                if (spanStart == -1) {
                    spanStart = EBO.A00(ebo2);
                }
                if (i > spanStart || i2 > spanStart) {
                    DAM.A00(dam.A01, dam);
                }
                return C0Es.A00;
            case 26:
                Context contextA0D = C18N.A0D();
                AbstractC272018e.A05(100917);
                return new XmaReplyMessageSender(((C32725FaA) this.A00).A00, contextA0D);
            case 27:
                ((IO6) this.A00).A09.A04();
                return C0Es.A00;
            case 28:
                return AbstractC29061Hl.A06(((IO6) this.A00).A04, 115567);
            case 29:
                return Boolean.valueOf(AnonymousClass001.A1O(((IO6) this.A00).A09.A01.length()));
            case 30:
                C1075453g c1075453g = (C1075453g) this.A00;
                c1075453g.A01(AbstractC22362AkN.A0w(c1075453g));
                return C0Es.A00;
            case 31:
                return AbstractC29061Hl.A06(((C25052Bph) this.A00).A00, 83035);
            case 32:
                C24158BbH c24158BbH = (C24158BbH) this.A00;
                ShapeDrawable shapeDrawable = new ShapeDrawable();
                shapeDrawable.setShape(new OvalShape());
                shapeDrawable.getPaint().setColor(c24158BbH.A00.CsH(C0RG.A0H));
                return shapeDrawable;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C272118f.A01(16710);
                throw AnonymousClass001.A0R("iconColor");
            case 34:
                AbstractC272018e.A05(148145);
                DX0 dx0 = (DX0) this.A00;
                Context context2 = dx0.A00;
                FbUserSession fbUserSession = dx0.A01;
                ProfileDirectoryMessageSender profileDirectoryMessageSender = new ProfileDirectoryMessageSender();
                profileDirectoryMessageSender.A00 = context2;
                profileDirectoryMessageSender.A01 = fbUserSession;
                profileDirectoryMessageSender.A05 = C273518x.A00(69011);
                profileDirectoryMessageSender.A02 = C273318u.A01(context2, 101086);
                profileDirectoryMessageSender.A04 = AbstractC29061Hl.A00(context2, fbUserSession, 65700);
                profileDirectoryMessageSender.A03 = AbstractC29061Hl.A02(fbUserSession, 82301);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return profileDirectoryMessageSender;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                throw AnonymousClass001.A0R("fbUserSession");
            case 36:
                Context context3 = ((StoryReplyMessageSender) this.A00).A00;
                C273318u.A05(context3, 101085);
                return new C148406vx(context3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Context context4 = ((XmaReplyMessageSender) this.A00).A00;
                C273318u.A05(context4, 101085);
                return new C148406vx(context4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C09Z c09z = (C09Z) this.A00;
                C0X0 parentFragmentManager = c09z.getParentFragmentManager();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putInt("confirm_user_send_result", 1);
                parentFragmentManager.A1P("confirm_user_send_request", bundleA0G);
                C09Z.A03(c09z, false, false, true);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C09Z c09z2 = (C09Z) this.A00;
                C0X0 parentFragmentManager2 = c09z2.getParentFragmentManager();
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putInt("confirm_user_send_result", 2);
                parentFragmentManager2.A1P("confirm_user_send_request", bundleA0G2);
                C09Z.A03(c09z2, false, false, true);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C59F c59f = new C59F();
                c59f.A01 = ((C24962BoF) this.A00).A01;
                c59f.A02 = 1;
                c59f.A0A = false;
                return c59f.ACS();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ImmutableList immutableList = ((Bs8) this.A00).A06.A01;
                C24750yX.A0C(immutableList);
                ImmutableList.Builder builder2 = ImmutableList.builder();
                Iterator it = immutableList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!((EmojiSet) next).A03.A01.isEmpty()) {
                        builder2.add(next);
                    }
                }
                return C1C4.A01(builder2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return C18P.A0b(C1CO.A03(), 72340675332609755L);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((C24708Bk9) this.A00).A05.ARf(C7VI.A00(COO.A06, RegularImmutableMap.A03));
                return C0Es.A00;
            case 44:
                return AbstractC22359AkK.A0v(C1CO.A03(), 72622150309250011L);
            case 45:
                ((C120855mo) this.A00).A01(0, 0);
                return null;
            case 46:
                C479229a c479229a2 = (C479229a) this.A00;
                return Integer.valueOf(AbstractC1732086v.A01(AbstractC480329m.A00(c479229a2)) - (AbstractC165637oT.A05(c479229a2, C8t6.A00(C0RG.A00)) * 2));
            case 47:
                C27857DAn c27857DAn = (C27857DAn) this.A00;
                C27857DAn.A01(c27857DAn, c27857DAn.A0G, true);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC272018e.A05(69189);
                C24861Bmc c24861Bmc = (C24861Bmc) this.A00;
                FbUserSession fbUserSession2 = c24861Bmc.A08;
                ThreadKey threadKey = c24861Bmc.A09;
                C27857DAn c27857DAnA00 = D1C.A00(fbUserSession2, threadKey, c24861Bmc.A0G, c24861Bmc.A0F, c24861Bmc.A0Q);
                c27857DAnA00.A08(threadKey);
                return c27857DAnA00;
            default:
                return C273318u.A01(AbstractC165617oR.A09(this.A00), 66203);
        }
    }
}
