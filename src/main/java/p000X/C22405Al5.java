package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerPack;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.mention.event.SelectCompletionEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerStoreClickEvent;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedRecentStickerQueryFinishedEvent;
import com.facebook.xapp.messaging.contentsearch.events.ContentSearchOnRanQueryEvent;
import com.facebook.xapp.messaging.generatedsticker.event.GeneratedStickerSendEvent;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Al5 */
/* loaded from: classes6.dex */
public final class C22405Al5 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f885$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22405Al5(Object obj, int i) {
        super(1);
        this.f885$t = i;
        this.A00 = obj;
    }

    public static C49332Fj A00(Object obj, int i) {
        return new C49332Fj(new C22405Al5(obj, i));
    }

    @NeverInline
    public static Object A01(Object obj, C22405Al5 c22405Al5) {
        C24750yX.A0G(obj, 0);
        return c22405Al5.A00;
    }

    private final void A02(C27064CoF c27064CoF) {
        Function1 function1 = ((C25226Bsd) this.A00).A06;
        Integer num = C0RG.A01;
        Object obj = c27064CoF.A00;
        if (obj == null) {
            C24750yX.A0O("query");
            throw C0RU.createAndThrow();
        }
        obj.toString();
        C24750yX.A0G(num, 0);
        ContentSearchOnRanQueryEvent contentSearchOnRanQueryEvent = new ContentSearchOnRanQueryEvent();
        contentSearchOnRanQueryEvent.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(contentSearchOnRanQueryEvent);
    }

    @NeverInline
    private final void A03(C5W0 c5w0) {
        C89744Gn c89744Gn;
        C24750yX.A0G(c5w0, 0);
        C1GB c1gb = ((C41681s6) this.A00).A02;
        if (c1gb == null || (c89744Gn = ((C197039Pw) c1gb).A04) == null) {
            return;
        }
        C7Jc c7Jc = new C7Jc();
        c7Jc.A00 = c5w0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C170877yM.A00(c89744Gn, new SelectCompletionEvent(c7Jc, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x02c3 A[PHI: r0
      0x02c3: PHI (r0v72 X.4Gn) = (r0v23 X.4Gn), (r0v73 X.4Gn) binds: [B:204:0x02a5, B:207:0x02c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0308  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C89744Gn c89744Gn;
        Sticker sticker;
        C4H5 c4h5;
        C89744Gn c89744Gn2;
        Function0 function0;
        InterfaceC36410HRk interfaceC36410HRk;
        int iHashCode;
        String strValueOf;
        Function1 function1;
        Object anonymousClass755;
        ComposerEvent composerEventA0j;
        ComposerEvent selectCompletionEvent;
        C170877yM c170877yM;
        C4H5 c4h52;
        int iA01;
        List list;
        switch (this.f885$t) {
            case 0:
                sticker = (Sticker) obj;
                c4h5 = ((C24861Bmc) A01(sticker, this)).A0C;
                selectCompletionEvent = new GeneratedStickerSendEvent(sticker);
                c4h5.ARf(selectCompletionEvent);
                return C0Es.A00;
            case 1:
                C196539Nw c196539Nw = (C196539Nw) A01(obj, this);
                long j = C196539Nw.A0M;
                c89744Gn2 = c196539Nw.A0K;
                if (c89744Gn2 != null) {
                    c89744Gn2.A00(obj);
                }
                return C0Es.A00;
            case 2:
                c89744Gn2 = ((C24709BkA) A01(obj, this)).A04;
                if (c89744Gn2 != null) {
                }
                return C0Es.A00;
            case 3:
                c89744Gn2 = ((C22509Amn) A01(obj, this)).A00;
                c89744Gn2.A00(obj);
                return C0Es.A00;
            case 4:
                function0 = ((C24921Bna) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 5:
                boolean zA1U = AnonymousClass001.A1U(obj);
                if (zA1U) {
                    ((C71I) this.A00).A0D.A00(zA1U);
                }
                return C0Es.A00;
            case 6:
                Throwable th = (Throwable) obj;
                C24750yX.A0G(th, 0);
                String str = "failure_code";
                if (th instanceof CP3) {
                    interfaceC36410HRk = (InterfaceC36410HRk) this.A00;
                    if (interfaceC36410HRk != null) {
                        CP3 cp3 = (CP3) th;
                        int iA06 = C18P.A06(cp3.offlineThreadingId);
                        String message = th.getMessage();
                        interfaceC36410HRk.A8U(iA06, "failure_reason", message != null ? message : "");
                        interfaceC36410HRk.A8U(C18P.A06(cp3.offlineThreadingId), "failure_code", String.valueOf(cp3.errorCode));
                        String str2 = cp3.offlineThreadingId;
                        iHashCode = str2 != null ? str2.hashCode() : 0;
                        strValueOf = String.valueOf(cp3.videoEstimateBytes);
                        str = "estimate_video_size";
                        interfaceC36410HRk.A8U(iHashCode, str, strValueOf);
                    }
                } else if ((th instanceof CP4) && (interfaceC36410HRk = (InterfaceC36410HRk) this.A00) != null) {
                    CP4 cp4 = (CP4) th;
                    int iA062 = C18P.A06(cp4.offlineThreadingId);
                    String message2 = th.getMessage();
                    interfaceC36410HRk.A8U(iA062, "failure_reason", message2 != null ? message2 : "");
                    String str3 = cp4.offlineThreadingId;
                    iHashCode = str3 != null ? str3.hashCode() : 0;
                    strValueOf = String.valueOf(cp4.errorCode);
                    interfaceC36410HRk.A8U(iHashCode, str, strValueOf);
                }
                return C0Es.A00;
            case 7:
                A02((C27064CoF) obj);
                return C0Es.A00;
            case 8:
                C27319CsZ c27319CsZ = (C27319CsZ) obj;
                function1 = ((C25226Bsd) this.A00).A06;
                Integer num = C0RG.A01;
                C2N6.A07(num, "event");
                Object obj2 = c27319CsZ.A01;
                if (obj2 == null) {
                    C24750yX.A0O("query");
                    throw C0RU.createAndThrow();
                }
                String string = obj2.toString();
                if (string == null) {
                    string = "";
                }
                int iA04 = AbstractC22359AkK.A04(c27319CsZ.A00);
                boolean z = c27319CsZ.A04;
                String str4 = c27319CsZ.A02;
                anonymousClass755 = new AnonymousClass755(c27319CsZ.A00, num, string, str4 != null ? str4 : "", c27319CsZ.A03, iA04, z);
                function1.invoke(anonymousClass755);
                return C0Es.A00;
            case 9:
                composerEventA0j = (ComposerEvent) obj;
                C24750yX.A0G(composerEventA0j, 0);
                c4h52 = (C4H5) this.A00;
                c4h52.ARf(composerEventA0j);
                return C0Es.A00;
            case 10:
                return this.A00;
            case 11:
                C196479Nq c196479Nq = (C196479Nq) this.A00;
                c4h5 = c196479Nq.A03;
                selectCompletionEvent = new SelectCompletionEvent(new C154407Jd(c196479Nq.A04, c196479Nq.A05), false);
                c4h5.ARf(selectCompletionEvent);
                return C0Es.A00;
            case 12:
                A03((C5W0) obj);
                return C0Es.A00;
            case 13:
                C9NB c9nb = (C9NB) this.A00;
                function1 = c9nb.A03;
                anonymousClass755 = c9nb.A02;
                function1.invoke(anonymousClass755);
                return C0Es.A00;
            case 14:
            case 15:
                int iA012 = AnonymousClass001.A01(obj);
                InterfaceC60152UAw interfaceC60152UAw = ((C1513272e) this.A00).A07;
                if (interfaceC60152UAw != null) {
                    interfaceC60152UAw.C8K(iA012);
                }
                return C0Es.A00;
            case 16:
                c4h5 = ((C24800Bld) this.A00).A06;
                selectCompletionEvent = StickerStoreClickEvent.A03;
                c4h5.ARf(selectCompletionEvent);
                return C0Es.A00;
            case 17:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C25259BtF c25259BtF = (C25259BtF) this.A00;
                c49412FrA0g.A02(new C22461Am1(c25259BtF, 35), new Object[]{c25259BtF.A02, c25259BtF.A03});
                return C0Es.A00;
            case 18:
                c89744Gn2 = ((C25259BtF) A01(obj, this)).A04;
                if (c89744Gn2 != null) {
                }
                return C0Es.A00;
            case 19:
                c89744Gn = ((C25259BtF) A01(obj, this)).A06;
                Object objA00 = c89744Gn == null ? c89744Gn.A00(obj) : null;
                C24750yX.A0K(objA00, C18M.A00(1));
                return objA00;
            case 20:
                c89744Gn = ((C25259BtF) A01(obj, this)).A07;
                if (c89744Gn == null) {
                }
                C24750yX.A0K(objA00, C18M.A00(1));
                return objA00;
            case 21:
                c89744Gn2 = ((C25259BtF) A01(obj, this)).A05;
                if (c89744Gn2 != null) {
                }
                return C0Es.A00;
            case 22:
            case 36:
                composerEventA0j = AbstractC22360AkL.A0j(obj);
                c4h52 = (C4H5) this.A00;
                c4h52.ARf(composerEventA0j);
                return C0Es.A00;
            case 23:
                C71M c71m = (C71M) this.A00;
                C146676sx c146676sx = c71m.A0B;
                if (c146676sx != null) {
                    c146676sx.A00(c71m.A09, C0RG.A0C);
                }
                return C0Es.A00;
            case 24:
                sticker = (Sticker) obj;
                c4h5 = (C4H5) A01(sticker, this);
                selectCompletionEvent = new GeneratedStickerSendEvent(sticker);
                c4h5.ARf(selectCompletionEvent);
                return C0Es.A00;
            case 25:
                C25839CGh c25839CGh = (C25839CGh) obj;
                c25839CGh.A00 = (StickerPack) A01(c25839CGh, this);
                return C0Es.A00;
            case 26:
                C25840CGi c25840CGi = (C25840CGi) obj;
                c25840CGi.A01 = (List) A01(c25840CGi, this);
                return C0Es.A00;
            case 27:
                C25840CGi c25840CGi2 = (C25840CGi) obj;
                c25840CGi2.A00 = (StickerPack) A01(c25840CGi2, this);
                return C0Es.A00;
            case 28:
                AbstractC22425AlP abstractC22425AlP = (AbstractC22425AlP) obj;
                C24750yX.A0G(abstractC22425AlP, 0);
                abstractC22425AlP.A04 = (EnumC78663l7) this.A00;
                return C0Es.A00;
            case 29:
                AbstractC22425AlP abstractC22425AlP2 = (AbstractC22425AlP) obj;
                C24750yX.A0G(abstractC22425AlP2, 0);
                abstractC22425AlP2.A06 = (List) this.A00;
                return C0Es.A00;
            case 30:
                c170877yM = (C170877yM) obj;
                c4h5 = ((C24856BmX) A01(c170877yM, this)).A06;
                selectCompletionEvent = c170877yM.A01();
                c4h5.ARf(selectCompletionEvent);
                return C0Es.A00;
            case 31:
            case 34:
                Function1 function12 = (Function1) this.A00;
                C24750yX.A0F(obj);
                function12.invoke(obj);
                return C0Es.A00;
            case 32:
                c170877yM = (C170877yM) obj;
                c4h5 = ((C24826Bm3) A01(c170877yM, this)).A07;
                selectCompletionEvent = c170877yM.A01();
                c4h5.ARf(selectCompletionEvent);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                composerEventA0j = AbstractC22360AkL.A0j(obj);
                c4h52 = ((C24308Bdh) this.A00).A01;
                c4h52.ARf(composerEventA0j);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                sticker = (Sticker) obj;
                c4h5 = ((C25237Bso) A01(sticker, this)).A0F;
                selectCompletionEvent = new GeneratedStickerSendEvent(sticker);
                c4h5.ARf(selectCompletionEvent);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C2QO c2qo = (C2QO) obj;
                C24750yX.A0G(c2qo, 0);
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                C25237Bso c25237Bso = (C25237Bso) this.A00;
                FbUserSession fbUserSession = c25237Bso.A05;
                Object obj3 = c2qo.A01;
                C24750yX.A0B(obj3);
                return AbstractC22354AkF.A0d(new C25053Bpi(fbUserSession, (Emoji) obj3, c25237Bso.A0F, null, c25237Bso.A01, c25237Bso.A0D.CsH(C0RG.A01), c25237Bso.A0f), c2q5A0X);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c4h5 = ((C25237Bso) this.A00).A0F;
                selectCompletionEvent = SuggestedRecentStickerQueryFinishedEvent.A03;
                c4h5.ARf(selectCompletionEvent);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C24712BkD c24712BkD = (C24712BkD) this.A00;
                if (!c24712BkD.A06) {
                    c24712BkD.A04.A00(c24712BkD.A02, c24712BkD.A03, c24712BkD.A05);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C27644CzF c27644CzF = ((C24922Bnb) this.A00).A01;
                if (c27644CzF != null) {
                    c27644CzF.A01();
                }
                return C0Es.A00;
            case 44:
                C24922Bnb c24922Bnb = (C24922Bnb) this.A00;
                C27644CzF c27644CzF2 = c24922Bnb.A01;
                if (c27644CzF2 != null) {
                    c27644CzF2.A03(c24922Bnb.A02);
                }
                return C0Es.A00;
            case 45:
            case 46:
            default:
                iA01 = AnonymousClass001.A01(obj) + 1;
                list = ((C38519IOm) this.A00).A02;
                return Integer.valueOf(iA01 % list.size());
            case 47:
                AbstractC204039mO.A00("MessengerExternalMediaImageComponentSpec", AnonymousClass001.A1S(((MediaResource) this.A00).A0i));
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA01 = AnonymousClass001.A01(obj) + 1;
                list = (List) this.A00;
                return Integer.valueOf(iA01 % list.size());
            case 49:
                AbstractC22352AkD.A1R(((C25032BpN) this.A00).A02.A00);
                return C0Es.A00;
        }
    }
}
