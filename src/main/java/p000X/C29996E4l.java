package p000X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Typeface;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.android.maps.model.LatLng;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.locationsharing.core.models.MultiLocationDirectionViewModel;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.EbOneTimeCodeGenerateFlowViewData;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.hscrollitemviewbinder.PeopleYouMayKnowHscrollViewBinderImplementation;
import com.facebook.messaging.livelocation.staticmultilocationmap.LocationMultiLocationMapCardDialogFragment;
import com.facebook.messaging.memories.model.MemoryHiddenThreadModel;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryHdSelectLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryHdUnselectLoggingEvent;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.E4l */
/* loaded from: classes6.dex */
public final class C29996E4l extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1588$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29996E4l(Object obj, int i) {
        super(2);
        this.f1588$t = i;
        this.A00 = obj;
    }

    public static TE9 A00(Object obj, C29996E4l c29996E4l) {
        C24750yX.A0G(obj, 1);
        TE9 te9 = (TE9) c29996E4l.A00;
        C24750yX.A0G(te9, 1);
        return te9;
    }

    public static String A01(AbstractC187648sH abstractC187648sH) {
        return abstractC187648sH.A0B("thread_key");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NumberFormatException {
        String str;
        String str2;
        MessengerStoryViewerLoggerData messengerStoryViewerLoggerData;
        C59267TlB c59267TlB;
        String str3;
        Long lA0g;
        Long lA0g2;
        C479929i c479929iA0P;
        C24947Bo0 c24947Bo0;
        Object obj3;
        InterfaceC10960Sg interfaceC10960Sg;
        String str4;
        GalleryHdUnselectLoggingEvent galleryHdUnselectLoggingEvent;
        TMU tmu;
        String str5;
        C58641TaE c58641TaE;
        SHT sht;
        float f;
        EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData;
        C29996E4l c29996E4l = this;
        try {
            try {
                switch (c29996E4l.f1588$t) {
                    case 0:
                        C3I c3i = (C3I) obj;
                        C24750yX.A0G(c3i, 0);
                        ebOneTimeCodeGenerateFlowViewData = (EbOneTimeCodeGenerateFlowViewData) c29996E4l.A00;
                        AbstractC93744aC.A0O(ebOneTimeCodeGenerateFlowViewData.A08).flowEndSuccess(c3i.A00);
                        AbstractC22357AkI.A0G(ebOneTimeCodeGenerateFlowViewData.A07).A01(ebOneTimeCodeGenerateFlowViewData.A02, AnonymousClass001.A0K());
                        return C0Es.A00;
                    case 1:
                    case 2:
                    case 3:
                    default:
                        ebOneTimeCodeGenerateFlowViewData = (EbOneTimeCodeGenerateFlowViewData) c29996E4l.A00;
                        AbstractC22357AkI.A0G(ebOneTimeCodeGenerateFlowViewData.A07).A01(ebOneTimeCodeGenerateFlowViewData.A02, AnonymousClass001.A0K());
                        return C0Es.A00;
                    case 4:
                        C24750yX.A0G(obj, 0);
                        obj3 = C3C.A00;
                        return new BTS(3, obj3, (Object) null);
                    case 5:
                        C24750yX.A0G(obj, 0);
                        obj3 = C3F.A00;
                        return new BTS(3, obj3, (Object) null);
                    case 6:
                        C27369Ctb c27369Ctb = (C27369Ctb) c29996E4l.A00;
                        Map map = C27369Ctb.A0B;
                        AbstractC93744aC.A0O(c27369Ctb.A07).flowEndSuccess(AbstractC22358AkJ.A0C(c27369Ctb.A0A));
                        Context context = c27369Ctb.A00;
                        AbstractC22362AkN.A15(context, AbstractC26372CcO.A00(context, EnumC25999CMt.A08, true, false, true), c27369Ctb.A08);
                        AbstractC22353AkE.A1C(AbstractC22357AkI.A0G(c27369Ctb.A06), c27369Ctb.A02, true);
                        return C0Es.A00;
                    case 7:
                        C27369Ctb c27369Ctb2 = (C27369Ctb) c29996E4l.A00;
                        Map map2 = C27369Ctb.A0B;
                        AbstractC93744aC.A0O(c27369Ctb2.A07).flowMarkPoint(AbstractC22358AkJ.A0C(c27369Ctb2.A0A), "PIN_RESET_GENERATE_CONFIRMATION_DIALOG");
                        return C0Es.A00;
                    case 8:
                        C27369Ctb c27369Ctb3 = (C27369Ctb) c29996E4l.A00;
                        Map map3 = C27369Ctb.A0B;
                        AbstractC93744aC.A0O(c27369Ctb3.A07).flowEndCancel(AbstractC22358AkJ.A0C(c27369Ctb3.A0A), CancelReason.USER_CANCELLED);
                        c27369Ctb3.A09.getValue();
                        FbUserSession fbUserSession = c27369Ctb3.A01;
                        Context context2 = c27369Ctb3.A00;
                        C22452Als c22452AlsA00 = C22452Als.A00(c27369Ctb3, 28);
                        C24750yX.A0I(fbUserSession, context2);
                        C26399Ccq.A00(context2, fbUserSession, "login_activities", c22452AlsA00);
                        return C0Es.A00;
                    case 9:
                        interfaceC10960Sg = (InterfaceC10960Sg) obj;
                        if (AbstractC22355AkG.A02(obj2) != 2 || !interfaceC10960Sg.BEM()) {
                            c58641TaE = UCC.A00;
                            sht = null;
                            f = 12.0f;
                            UCC uccA01 = TNZ.A01(c58641TaE, 0.0f, f);
                            C53292Zf c53292Zf = AbstractC53282Ze.A0B;
                            C24750yX.A0D(c53292Zf);
                            AbstractC57481SoE.A00(interfaceC10960Sg, uccA01, sht, (C56550SHh) c29996E4l.A00, c53292Zf, 48, 8);
                            return C0Es.A00;
                        }
                        interfaceC10960Sg.DB8();
                        return C0Es.A00;
                    case 10:
                        interfaceC10960Sg = (InterfaceC10960Sg) obj;
                        if (AbstractC22355AkG.A02(obj2) != 2 || !interfaceC10960Sg.BEM()) {
                            tmu = TMU.A02;
                            str5 = ((C23931BRi) c29996E4l.A00).A03;
                            tmu.A01(interfaceC10960Sg, null, str5, 0, 6, false);
                            return C0Es.A00;
                        }
                        interfaceC10960Sg.DB8();
                        return C0Es.A00;
                    case 11:
                        interfaceC10960Sg = (InterfaceC10960Sg) obj;
                        if (AbstractC22355AkG.A02(obj2) != 2 || !interfaceC10960Sg.BEM()) {
                            c58641TaE = UCC.A00;
                            sht = null;
                            f = 14.0f;
                            UCC uccA012 = TNZ.A01(c58641TaE, 0.0f, f);
                            C53292Zf c53292Zf2 = AbstractC53282Ze.A0B;
                            C24750yX.A0D(c53292Zf2);
                            AbstractC57481SoE.A00(interfaceC10960Sg, uccA012, sht, (C56550SHh) c29996E4l.A00, c53292Zf2, 48, 8);
                            return C0Es.A00;
                        }
                        interfaceC10960Sg.DB8();
                        return C0Es.A00;
                    case 12:
                        interfaceC10960Sg = (InterfaceC10960Sg) obj;
                        if (AbstractC22355AkG.A02(obj2) != 2 || !interfaceC10960Sg.BEM()) {
                            tmu = TMU.A02;
                            str5 = ((BQG) c29996E4l.A00).A02;
                            tmu.A01(interfaceC10960Sg, null, str5, 0, 6, false);
                            return C0Es.A00;
                        }
                        interfaceC10960Sg.DB8();
                        return C0Es.A00;
                    case 13:
                        C673933t c673933t = (C673933t) obj;
                        C24750yX.A0G(c673933t, 0);
                        ((C24821Bly) c29996E4l.A00).A02.CAO(c673933t.A00);
                        return C0Es.A00;
                    case 14:
                        C122265pH c122265pH = (C122265pH) obj;
                        View view = (View) obj2;
                        boolean zA0Q = C24750yX.A0Q(0, c122265pH, view);
                        int iIntValue = c122265pH.A02.intValue();
                        if (iIntValue == 0) {
                            C24821Bly c24821Bly = (C24821Bly) c29996E4l.A00;
                            InterfaceC30144EAe interfaceC30144EAe = c24821Bly.A02;
                            MigColorScheme migColorScheme = c24821Bly.A07;
                            interfaceC30144EAe.Bzq(c122265pH, migColorScheme);
                            AbstractC26408Ccz.A00(view, migColorScheme, C1CQ.CAN_REQUEST);
                        } else if (iIntValue == zA0Q) {
                            ((C24821Bly) c29996E4l.A00).A04.A06(c122265pH);
                        }
                        return C0Es.A00;
                    case 15:
                        C65012wz c65012wz = (C65012wz) obj;
                        C24750yX.A0G(c65012wz, 0);
                        C24821Bly c24821Bly2 = (C24821Bly) c29996E4l.A00;
                        c24821Bly2.A03.A02(EnumC131656Hr.A0a, c24821Bly2.A01, c65012wz.A00.A06);
                        return C0Es.A00;
                    case 16:
                        C22614AoY c22614AoY = (C22614AoY) obj2;
                        C24750yX.A0I(obj, c22614AoY);
                        C26894ClJ c26894ClJ = ((C24834BmB) c29996E4l.A00).A03;
                        if (c26894ClJ != null) {
                            PeopleYouMayKnowHscrollViewBinderImplementation peopleYouMayKnowHscrollViewBinderImplementation = c26894ClJ.A00;
                            C37611jp c37611jp = (C37611jp) C273418w.A0D(peopleYouMayKnowHscrollViewBinderImplementation.A05);
                            FbUserSession fbUserSession2 = peopleYouMayKnowHscrollViewBinderImplementation.A02;
                            c37611jp.A02();
                            peopleYouMayKnowHscrollViewBinderImplementation.A08.A00(fbUserSession2, c22614AoY);
                        }
                        return C0Es.A00;
                    case 17:
                        C120955my c120955my = (C120955my) obj;
                        Map.Entry entry = (Map.Entry) obj2;
                        C24750yX.A0I(c120955my, entry);
                        entry.getKey();
                        entry.getValue();
                        new C2H4(c120955my.A00, AnonymousClass001.A0t());
                        throw AnonymousClass001.A0R("colorScheme");
                    case 18:
                        List list = (List) obj;
                        if (obj2 == null) {
                            F4P f4p = (F4P) c29996E4l.A00;
                            f4p.A02 = list;
                            f4p.A1d();
                        }
                        return C0Es.A00;
                    case 19:
                        interfaceC10960Sg = (InterfaceC10960Sg) obj;
                        if (AbstractC22355AkG.A02(obj2) == 2 && interfaceC10960Sg.BEM()) {
                            interfaceC10960Sg.DB8();
                        } else {
                            B3j b3j = (B3j) c29996E4l.A00;
                            List list2 = b3j.A03;
                            if (list2 == null) {
                                str4 = "groupMemberFriendsList";
                                C24750yX.A0O(str4);
                                throw C0RU.createAndThrow();
                            }
                            InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(list2);
                            boolean zAEi = interfaceC10960Sg.AEi(b3j);
                            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                            Object objA0G = C11000Sk.A0G(c11000Sk);
                            if (zAEi || objA0G == C10950Sf.A00) {
                                objA0G = new C29102DnB(b3j, 24);
                                C11000Sk.A0n(c11000Sk, objA0G);
                            }
                            Function0 function0 = (Function0) objA0G;
                            boolean zAEi2 = interfaceC10960Sg.AEi(b3j);
                            Object objA0G2 = C11000Sk.A0G(c11000Sk);
                            if (zAEi2 || objA0G2 == C10950Sf.A00) {
                                objA0G2 = new C22370AkW(b3j, 9);
                                C11000Sk.A0n(c11000Sk, objA0G2);
                            }
                            AbstractC57508Spb.A00(interfaceC10960Sg, function0, (Function1) objA0G2, interfaceC60216UDyA00, 0);
                        }
                        return C0Es.A00;
                    case 20:
                        Throwable th = (Throwable) obj2;
                        C24750yX.A0I(obj, th);
                        C18960nH.A0H(AbstractC93724aA.A00(258), "Failed to resolve uri", th);
                        AbstractC22352AkD.A1V(c29996E4l.A00, obj);
                        return C0Es.A00;
                    case 21:
                        MultiLocationDirectionViewModel multiLocationDirectionViewModel = (MultiLocationDirectionViewModel) obj;
                        int iA06 = AbstractC22360AkL.A06(obj2, multiLocationDirectionViewModel);
                        LocationMultiLocationMapCardDialogFragment locationMultiLocationMapCardDialogFragment = (LocationMultiLocationMapCardDialogFragment) c29996E4l.A00;
                        RecyclerView recyclerView = locationMultiLocationMapCardDialogFragment.A00;
                        if (recyclerView != null) {
                            recyclerView.A0z(iA06);
                        }
                        LocationMultiLocationMapCardDialogFragment.A06(new LatLng(multiLocationDirectionViewModel.A00, multiLocationDirectionViewModel.A01), locationMultiLocationMapCardDialogFragment);
                        return C0Es.A00;
                    case 22:
                        C479229a c479229a = (C479229a) obj;
                        long j = ((C49502Gb) obj2).A00;
                        C24750yX.A0G(c479229a, 0);
                        int iA01 = C0CS.A01(C41681s6.A00(c479229a.A06), C49502Gb.A01(j));
                        C24844BmL c24844BmL = (C24844BmL) c29996E4l.A00;
                        BTS bts = c24844BmL.A02;
                        BQO bqo = (BQO) bts.A00;
                        int i = iA01 - (bqo.A01 * 2);
                        int iMax = Math.max(i / bqo.A04, bqo.A07);
                        int i2 = bqo.A03 * 2;
                        int i3 = (i / iMax) - i2;
                        int i4 = (bqo.A05 * 2) + i3;
                        C29Y c29y = C29X.A02;
                        long jA05 = AbstractC22352AkD.A05(i2 + i3);
                        Integer num = C0RG.A00;
                        C29X c29xA0J = AbstractC165637oT.A0J(C61682qx.A00(null, num, 0, jA05), i4, 0);
                        long jA052 = AbstractC22352AkD.A05(bqo.A05);
                        long jA053 = AbstractC22352AkD.A05(bqo.A03);
                        Integer num2 = C0RG.A06;
                        C29X c29xA00 = C61682qx.A00(c29xA0J, num2, 0, jA053);
                        Integer num3 = C0RG.A07;
                        C29X c29xA002 = C61682qx.A00(c29xA00, num3, 0, jA052);
                        C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, num2, 0, AbstractC22352AkD.A05(bqo.A01)), num3, 0, AbstractC22352AkD.A05(bqo.A02));
                        C41681s6 c41681s6AgU = c479229a.AgU();
                        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
                        C120855mo c120855mo = c24844BmL.A03;
                        AbstractC89334Eq abstractC89334Eq = c24844BmL.A00;
                        long jA04 = AbstractC165617oR.A04();
                        C4FK c4fk = C120885mr.A0S;
                        C41681s6 c41681s6 = c2h4A0V.A00;
                        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
                        C77983jn c77983jn = anonymousClass050.A02;
                        boolean z = anonymousClass050.A0Y;
                        C120895ms c120895ms = new C120895ms(c41681s6);
                        C120895ms.A04(c120895ms, AbstractC12100Xa.A11((Iterable) bts.A01), E02.A00, new E48(i3, 2, c29xA002, c24844BmL, bqo));
                        if (c24844BmL.A0D) {
                            C29X c29xA0F = AbstractC22362AkN.A0F(AbstractC165637oT.A0P(null, num, 0));
                            C41681s6 c41681s62 = c120895ms.A00;
                            C120895ms.A00(AbstractC22363AkO.A0H(c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA0F), c120895ms);
                        }
                        return AbstractC165617oR.A0J(new C120995n2(c4fk, null, null, abstractC89334Eq, null, null, null, AnonymousClass657.A00(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), iMax, z), c120895ms.A01, c120855mo, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6AgU, c2h4A0V, c29xA003);
                    case 23:
                        C24750yX.A0G(obj, 0);
                        AbstractC22352AkD.A1V(c29996E4l.A00, obj);
                        return C0Es.A00;
                    case 24:
                        Number number = (Number) obj2;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        C24750yX.A0F(number);
                        int iIntValue2 = number.intValue();
                        if (zBooleanValue) {
                            GalleryHdSelectLoggingEvent galleryHdSelectLoggingEvent = new GalleryHdSelectLoggingEvent();
                            galleryHdSelectLoggingEvent.A00 = iIntValue2;
                            galleryHdUnselectLoggingEvent = galleryHdSelectLoggingEvent;
                        } else {
                            GalleryHdUnselectLoggingEvent galleryHdUnselectLoggingEvent2 = new GalleryHdUnselectLoggingEvent();
                            galleryHdUnselectLoggingEvent2.A00 = iIntValue2;
                            galleryHdUnselectLoggingEvent = galleryHdUnselectLoggingEvent2;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC167517se.A02(((C24835BmC) c29996E4l.A00).A05, galleryHdUnselectLoggingEvent);
                        C273418w c273418w = AbstractC131636Hp.A00;
                        return C0Es.A00;
                    case 25:
                        C39144IhK c39144IhK = (C39144IhK) obj2;
                        C24750yX.A0G(c39144IhK, 1);
                        C25260BtG c25260BtG = (C25260BtG) c29996E4l.A00;
                        C167227rv c167227rv = c25260BtG.A05;
                        PlayerOrigin playerOrigin = c25260BtG.A04;
                        C6I3 c6i3 = c25260BtG.A03;
                        C6J9 c6j9 = c25260BtG.A06;
                        C6IC c6ic = c25260BtG.A07;
                        AnonymousClass899 anonymousClass899 = c25260BtG.A09;
                        L6Q l6q = c25260BtG.A08;
                        ThreadKey threadKey = c25260BtG.A02;
                        C24750yX.A0G(c167227rv, 0);
                        C18Q.A0J(1, playerOrigin, c6i3, c6j9, c6ic);
                        C24750yX.A0G(anonymousClass899, 5);
                        c39144IhK.A03 = threadKey;
                        c39144IhK.A0C = true;
                        C6IX c6ixA06 = c167227rv.A06();
                        c39144IhK.A0D = c6ixA06 != null && c6ixA06.A00();
                        if (C18N.A1X(C1CO.A0A(c39144IhK.A0H), 36325557784631928L)) {
                            c39144IhK.A06 = c167227rv.A06();
                        }
                        C39144IhK.A00(c39144IhK);
                        c39144IhK.A0T(c6i3, playerOrigin, c167227rv, c6j9, c6ic, l6q, anonymousClass899);
                        return new C2K7(new C29680DwZ(c39144IhK, 22));
                    case 26:
                        C0BU c0bu = (C0BU) obj2;
                        C24750yX.A0G(c0bu, 1);
                        MemoryHiddenThreadModel memoryHiddenThreadModel = (MemoryHiddenThreadModel) c0bu.A01;
                        C24380Ber c24380Ber = (C24380Ber) c29996E4l.A00;
                        FbUserSession fbUserSession3 = c24380Ber.A00;
                        MigColorScheme migColorScheme2 = c24380Ber.A01;
                        Function2 function2 = c24380Ber.A03;
                        C18Q.A0J(1, fbUserSession3, migColorScheme2, memoryHiddenThreadModel, function2);
                        C24379Beq c24379Beq = new C24379Beq();
                        c24379Beq.A00 = fbUserSession3;
                        c24379Beq.A02 = migColorScheme2;
                        c24379Beq.A01 = memoryHiddenThreadModel;
                        c24379Beq.A03 = function2;
                        c24947Bo0 = c24379Beq;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c24947Bo0;
                    case 27:
                        boolean zA1U = AnonymousClass001.A1U(obj);
                        String str6 = (String) obj2;
                        C24750yX.A0G(str6, 1);
                        C25710C6h c25710C6h = (C25710C6h) c29996E4l.A00;
                        str4 = "fbUserSession";
                        C120065lK c120065lK = (C120065lK) c25710C6h.A06.getValue();
                        if (!zA1U) {
                            C120065lK.A01(c120065lK, 82L, 9L, 3L);
                            C26174CWa c26174CWa = c25710C6h.A03;
                            if (c26174CWa != null) {
                                FbUserSession fbUserSession4 = c25710C6h.A01;
                                if (fbUserSession4 != null) {
                                    c26174CWa.A00(fbUserSession4, str6, C29337Dr0.A00);
                                    return C0Es.A00;
                                }
                                C24750yX.A0O(str4);
                                throw C0RU.createAndThrow();
                            }
                            C24750yX.A0O("hiddenThreadsFetcher");
                            throw C0RU.createAndThrow();
                        }
                        C120065lK.A01(c120065lK, 83L, 9L, 3L);
                        C26174CWa c26174CWa2 = c25710C6h.A03;
                        if (c26174CWa2 != null) {
                            FbUserSession fbUserSession5 = c25710C6h.A01;
                            if (fbUserSession5 != null) {
                                C29336Dqz c29336Dqz = C29336Dqz.A00;
                                boolean zA1Y = AbstractC22357AkI.A1Y(c29336Dqz);
                                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                graphQlQueryParamSetA0U.A06("thread_key", str6);
                                C1E6.A0E(C28534DcO.A00(c29336Dqz, 48), AbstractC22361AkM.A0h(fbUserSession5, graphQlQueryParamSetA0U, new C84803wu(BGC.class, "UnhideThreadMutation", null, null, "fbandroid", 1078201757, zA1Y ? 1 : 0, 2732130807L, 2732130807L, zA1Y, true)), c26174CWa2.A01);
                                return C0Es.A00;
                            }
                            C24750yX.A0O(str4);
                            throw C0RU.createAndThrow();
                        }
                        C24750yX.A0O("hiddenThreadsFetcher");
                        throw C0RU.createAndThrow();
                    case 28:
                        C479229a c479229a2 = (C479229a) obj;
                        C24750yX.A0G(c479229a2, 0);
                        AbstractC272018e.A05(67996);
                        C44301x5 c44301x5 = new C44301x5();
                        C24680Bjh c24680Bjh = (C24680Bjh) c29996E4l.A00;
                        C1GB c1gb = (C1GB) C29680DwZ.A00(c479229a2, c24680Bjh, new Object[0], 40);
                        C41681s6 c41681s63 = c479229a2.A06;
                        c1gb.measure(c41681s63, 0, 0, c44301x5, true);
                        Context context3 = c41681s63.A0C;
                        Display defaultDisplay = ((WindowManager) AbstractC22360AkL.A0o(context3)).getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        int i5 = point.y;
                        float f2 = i5 / 2.0f;
                        int i6 = C18O.A08(context3).widthPixels;
                        MemoryViewModel memoryViewModel = c24680Bjh.A02;
                        int i7 = (i6 * memoryViewModel.A01) / memoryViewModel.A02;
                        if (i7 > i5) {
                            i7 = i5;
                        }
                        float f3 = (c44301x5.A00 - (f2 - (i7 / 2.0f))) / i5;
                        c24680Bjh.A03.COG(0.0f, 0.0f < f3 ? f3 : 0.0f);
                        C29Y c29y2 = C29X.A02;
                        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 100.0f, 0);
                        Integer num4 = C0RG.A00;
                        C29X c29xA01 = C61692qy.A01(AbstractC165627oS.A0Y(C61692qy.A01(C61672qw.A00(c29xA0S, num4, 100.0f, 0), C0RG.A0u, true, 2), num4, C29965E3g.A00(c24680Bjh, 8)), C0RG.A04, C29965E3g.A00(c24680Bjh, 9), 2);
                        C41681s6 c41681s6AgU2 = c479229a2.AgU();
                        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb, c41681s6AgU2);
                        FbUserSession fbUserSession6 = c24680Bjh.A00;
                        if (C18N.A1X(C1CO.A0B(fbUserSession6, 0), 36322525538110505L)) {
                            D9D d9d = c24680Bjh.A04;
                            LithoView lithoView = c24680Bjh.A01;
                            MigColorScheme migColorScheme3 = c24680Bjh.A05;
                            C24750yX.A0G(lithoView, 2);
                            C18O.A1N(migColorScheme3, 3, d9d);
                            C24507Bgu c24507Bgu = new C24507Bgu();
                            c24507Bgu.A00 = fbUserSession6;
                            c24507Bgu.A01 = lithoView;
                            c24507Bgu.A04 = migColorScheme3;
                            c24507Bgu.A02 = memoryViewModel;
                            c24507Bgu.A03 = d9d;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c479929iA0P = c24507Bgu;
                        } else {
                            c479929iA0P = AbstractC22352AkD.A0P();
                        }
                        c2h4A0O.A00(c479929iA0P);
                        return C2H5.A0A(c41681s6AgU2, c2h4A0O, c29xA01);
                    case 29:
                        C479229a c479229a3 = (C479229a) obj;
                        C24750yX.A0G(c479229a3, 0);
                        C44301x5 c44301x52 = new C44301x5();
                        C24681Bji c24681Bji = (C24681Bji) c29996E4l.A00;
                        C1GB c1gb2 = (C1GB) C29680DwZ.A00(c479229a3, c24681Bji, new Object[0], 41);
                        C41681s6 c41681s64 = c479229a3.A06;
                        c1gb2.measure(c41681s64, 0, 0, c44301x52, true);
                        C44301x5 c44301x53 = new C44301x5();
                        C1GB c1gb3 = (C1GB) C29691Dwk.A00(c479229a3, c24681Bji, new Object[0], 24);
                        c1gb3.measure(c41681s64, 0, 0, c44301x53, true);
                        Context context4 = c41681s64.A0C;
                        Display defaultDisplay2 = ((WindowManager) AbstractC22360AkL.A0o(context4)).getDefaultDisplay();
                        Point point2 = new Point();
                        defaultDisplay2.getRealSize(point2);
                        int i8 = point2.y;
                        float f4 = i8 / 2.0f;
                        int i9 = C18O.A08(context4).widthPixels;
                        MemoryViewModel memoryViewModel2 = c24681Bji.A01;
                        int i10 = (i9 * memoryViewModel2.A01) / memoryViewModel2.A02;
                        if (i10 > i8) {
                            i10 = i8;
                        }
                        float f5 = i10 / 2.0f;
                        float f6 = f4 - f5;
                        float f7 = i8;
                        float f8 = ((f5 + f4) - (i8 - c44301x52.A00)) / f7;
                        float f9 = (c44301x53.A00 - f6) / f7;
                        c24681Bji.A02.COG(0.0f < f8 ? f8 : 0.0f, 0.0f < f9 ? f9 : 0.0f);
                        C29Y c29y3 = C29X.A02;
                        Integer num5 = C0RG.A01;
                        C29X c29xA004 = C61672qw.A00(AbstractC93754aD.A0S(num5, 1.0f, 1), num5, 100.0f, 0);
                        Integer num6 = C0RG.A00;
                        C29X c29xA0Y = AbstractC165627oS.A0Y(C61672qw.A00(c29xA004, num6, 100.0f, 0), num6, C29965E3g.A00(c24681Bji, 10));
                        C41681s6 c41681s6AgU3 = c479229a3.AgU();
                        C2H4 c2h4A0O2 = AbstractC22360AkL.A0O(c1gb3, c41681s6AgU3);
                        c2h4A0O2.A00(c1gb2);
                        return C2H5.A0A(c41681s6AgU3, c2h4A0O2, c29xA0Y);
                    case 30:
                        long jA07 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) obj2;
                        C24750yX.A0G(abstractC187648sH, 1);
                        TE9 te9 = (TE9) c29996E4l.A00;
                        C24750yX.A0G(te9, 1);
                        JSONObject jSONObject = abstractC187648sH.A00;
                        if (!(!jSONObject.isNull("mute_until_time"))) {
                            return AbstractC22358AkJ.A0q("Mute until time is not set", "MDCoreThreadMuteSettingsDeltaApplicatorFactory");
                        }
                        try {
                            C56564SHv c56564SHv = new C56564SHv(A01(abstractC187648sH), abstractC187648sH.A0A("offline_threading_id"), 1, jA07, AbstractC22355AkG.A04(jSONObject.optInt("mute_until_time")));
                            Tl4 tl4 = new Tl4();
                            tl4.A00 = c56564SHv;
                            tl4.A01 = te9;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return new C56636SMt(tl4);
                        } catch (Exception e) {
                            e = e;
                            str = "Failed to build thread mute settings delta applicator from fragment";
                            str2 = "MDCoreThreadMuteSettingsDeltaApplicatorFactory";
                            return new C56635SMs(e, str2, str);
                        }
                    case 31:
                        long jA072 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH2 = (AbstractC187648sH) obj2;
                        TE9 te9A00 = A00(abstractC187648sH2, c29996E4l);
                        String strA03 = C24750yX.A03(abstractC187648sH2.A08("folder", SXV.A02));
                        String strA01 = A01(abstractC187648sH2);
                        String strA0A = abstractC187648sH2.A0A("offline_threading_id");
                        C56561SHs c56561SHs = new C56561SHs();
                        c56561SHs.A00 = jA072;
                        c56561SHs.A02 = strA01;
                        c56561SHs.A03 = strA03;
                        c56561SHs.A01 = strA0A;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C59259Tl2 c59259Tl2 = new C59259Tl2();
                        c59259Tl2.A01 = c56561SHs;
                        c59259Tl2.A00 = te9A00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new C56636SMt(c59259Tl2);
                    case 32:
                        long jA073 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH3 = (AbstractC187648sH) obj2;
                        TE9 te9A002 = A00(abstractC187648sH3, c29996E4l);
                        Long lA0g3 = AbstractC18180ln.A0g(abstractC187648sH3.A0B("read_timestamp_ms"));
                        if (lA0g3 == null) {
                            return AbstractC22358AkJ.A0q("Invalid or missing read timestamp in mark read fragment", "MDCoreThreadReadStatusDeltaApplicatorFactory");
                        }
                        try {
                            C56564SHv c56564SHv2 = new C56564SHv(A01(abstractC187648sH3), abstractC187648sH3.A0A("offline_threading_id"), 3, jA073, lA0g3.longValue());
                            C59262Tl6 c59262Tl6 = new C59262Tl6();
                            c59262Tl6.A00 = c56564SHv2;
                            c59262Tl6.A01 = te9A002;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return new C56636SMt(c59262Tl6);
                        } catch (Exception e2) {
                            e = e2;
                            str = "Failed to build thread read status delta applicator from mark read fragment";
                            str2 = "MDCoreThreadReadStatusDeltaApplicatorFactory";
                            return new C56635SMs(e, str2, str);
                        }
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                        long jA074 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH4 = (AbstractC187648sH) obj2;
                        TE9 te9A003 = A00(abstractC187648sH4, c29996E4l);
                        Long lA0g4 = AbstractC18180ln.A0g(abstractC187648sH4.A0B("read_timestamp_ms"));
                        if (lA0g4 == null) {
                            return AbstractC22358AkJ.A0q("Invalid or missing read timestamp in mark unread fragment", "MDCoreThreadReadStatusDeltaApplicatorFactory");
                        }
                        try {
                            C56564SHv c56564SHv3 = new C56564SHv(A01(abstractC187648sH4), abstractC187648sH4.A0A("offline_threading_id"), 3, jA074, lA0g4.longValue());
                            C59262Tl6 c59262Tl62 = new C59262Tl6();
                            c59262Tl62.A00 = c56564SHv3;
                            c59262Tl62.A01 = te9A003;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return new C56636SMt(c59262Tl62);
                        } catch (Exception e3) {
                            e = e3;
                            str = "Failed to build thread read status delta applicator from mark unread fragment";
                            str2 = "MDCoreThreadReadStatusDeltaApplicatorFactory";
                            return new C56635SMs(e, str2, str);
                        }
                    case 34:
                        long jA075 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH5 = (AbstractC187648sH) obj2;
                        TE9 te9A004 = A00(abstractC187648sH5, c29996E4l);
                        AbstractC187648sH abstractC187648sHA02 = abstractC187648sH5.A02(C23381B6c.class, "thread");
                        if (abstractC187648sHA02 == null || abstractC187648sHA02.A05("participant_fbids").isEmpty()) {
                            return AbstractC22358AkJ.A0q("No participants to add", "MDCoreAddParticipantToGroupChatApplicatorFactory");
                        }
                        try {
                            String strA012 = A01(abstractC187648sHA02);
                            ImmutableList immutableListA05 = abstractC187648sHA02.A05("participant_fbids");
                            Long lA0g5 = AbstractC18180ln.A0g(abstractC187648sHA02.A0B("timestamp_ms"));
                            long jLongValue = lA0g5 != null ? lA0g5.longValue() : 0L;
                            C56560SHr c56560SHr = new C56560SHr();
                            c56560SHr.A01 = jA075;
                            c56560SHr.A02 = strA012;
                            c56560SHr.A03 = immutableListA05;
                            c56560SHr.A00 = jLongValue;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C59253Tkw c59253Tkw = new C59253Tkw();
                            c59253Tkw.A01 = c56560SHr;
                            c59253Tkw.A00 = te9A004;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return new C56636SMt(c59253Tkw);
                        } catch (Exception e4) {
                            e = e4;
                            str = "Failed to build add participant applicator from fragment";
                            str2 = "MDCoreAddParticipantToGroupChatApplicatorFactory";
                            return new C56635SMs(e, str2, str);
                        }
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                        long jA076 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH6 = (AbstractC187648sH) obj2;
                        TE9 te9A005 = A00(abstractC187648sH6, c29996E4l);
                        String strA013 = A01(abstractC187648sH6);
                        String strA0A2 = abstractC187648sH6.A0A("left_participant_fbid");
                        if (strA013.length() == 0 || strA0A2 == null || strA0A2.length() == 0) {
                            return AbstractC22358AkJ.A0q("Missing thread ID or participant FBID", "MDCoreRemoveParticipantFromGroupChatApplicatorFactory");
                        }
                        try {
                            List listA07 = C24750yX.A07(strA0A2);
                            long jCurrentTimeMillis = 1000 * System.currentTimeMillis();
                            C56560SHr c56560SHr2 = new C56560SHr();
                            c56560SHr2.A01 = jA076;
                            c56560SHr2.A02 = strA013;
                            c56560SHr2.A03 = listA07;
                            c56560SHr2.A00 = jCurrentTimeMillis;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C59256Tkz c59256Tkz = new C59256Tkz();
                            c59256Tkz.A01 = c56560SHr2;
                            c59256Tkz.A00 = te9A005;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return new C56636SMt(c59256Tkz);
                        } catch (Exception e5) {
                            e = e5;
                            str = "Failed to build remove participant applicator from fragment";
                            str2 = "MDCoreRemoveParticipantFromGroupChatApplicatorFactory";
                            return new C56635SMs(e, str2, str);
                        }
                    case 36:
                        long jA077 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH7 = (AbstractC187648sH) obj2;
                        TE9 te9A006 = A00(abstractC187648sH7, c29996E4l);
                        String strA00 = AbstractC50862Ofx.A00(46);
                        AbstractC187648sH abstractC187648sHA022 = abstractC187648sH7.A02(C23383B6e.class, strA00);
                        String strA0A3 = abstractC187648sHA022 != null ? abstractC187648sHA022.A0A(TraceFieldType.Uri) : null;
                        AbstractC187648sH abstractC187648sHA023 = abstractC187648sH7.A02(C23383B6e.class, strA00);
                        Integer numValueOf = abstractC187648sHA023 != null ? Integer.valueOf(abstractC187648sHA023.A00.optInt(Property.ICON_TEXT_FIT_HEIGHT)) : null;
                        AbstractC187648sH abstractC187648sHA024 = abstractC187648sH7.A02(C23383B6e.class, strA00);
                        Integer numValueOf2 = abstractC187648sHA024 != null ? Integer.valueOf(abstractC187648sHA024.A00.optInt(Property.ICON_TEXT_FIT_WIDTH)) : null;
                        if (strA0A3 == null || numValueOf == null || numValueOf2 == null) {
                            return AbstractC22358AkJ.A0q("Thread image uri, height, or width is null. ", "MDCoreThreadImageDeltaApplicatorFactory");
                        }
                        AbstractC187648sH abstractC187648sHA025 = abstractC187648sH7.A02(C23382B6d.class, "message");
                        if (abstractC187648sHA025 == null || (lA0g2 = AbstractC18180ln.A0g(abstractC187648sHA025.A0B("timestamp_ms"))) == null) {
                            return AbstractC22358AkJ.A0q("Thread timestamp is null. ", "MDCoreThreadImageDeltaApplicatorFactory");
                        }
                        String strA014 = A01(abstractC187648sH7);
                        int iIntValue3 = numValueOf.intValue();
                        int iIntValue4 = numValueOf2.intValue();
                        long jLongValue2 = lA0g2.longValue();
                        BWC bwc = new BWC();
                        bwc.A03 = jA077;
                        bwc.A05 = strA014;
                        bwc.A04 = strA0A3;
                        bwc.A00 = iIntValue3;
                        bwc.A01 = iIntValue4;
                        bwc.A02 = jLongValue2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C59260Tl3 c59260Tl3 = new C59260Tl3();
                        c59260Tl3.A01 = bwc;
                        c59260Tl3.A00 = te9A006;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new C56636SMt(c59260Tl3);
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                        long jA078 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH8 = (AbstractC187648sH) obj2;
                        TE9 te9A007 = A00(abstractC187648sH8, c29996E4l);
                        try {
                            C56563SHu c56563SHu = new C56563SHu(jA078, A01(abstractC187648sH8), 3, abstractC187648sH8.A0A("custom_emoji"));
                            C59258Tl1 c59258Tl1 = new C59258Tl1();
                            c59258Tl1.A00 = c56563SHu;
                            c59258Tl1.A01 = te9A007;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return new C56636SMt(c59258Tl1);
                        } catch (Exception e6) {
                            e = e6;
                            str = "Failed to build thread emoji change delta applicator";
                            str2 = "MDCoreThreadEmojiChangeDeltaApplicatorFactory";
                            return new C56635SMs(e, str2, str);
                        }
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                        long jA079 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH9 = (AbstractC187648sH) obj2;
                        TE9 te9A008 = A00(abstractC187648sH9, c29996E4l);
                        try {
                            String strA015 = A01(abstractC187648sH9);
                            String strA0A4 = abstractC187648sH9.A0A("theme_fbid");
                            Long lA0g6 = strA0A4 != null ? AbstractC18180ln.A0g(strA0A4) : null;
                            BWB bwb = new BWB();
                            bwb.A00 = jA079;
                            bwb.A02 = strA015;
                            bwb.A01 = lA0g6;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C59263Tl7 c59263Tl7 = new C59263Tl7();
                            c59263Tl7.A01 = bwb;
                            c59263Tl7.A00 = te9A008;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return new C56636SMt(c59263Tl7);
                        } catch (Exception e7) {
                            return new C56635SMs(e7, "MDCoreThreadThemeChangeDeltaApplicatorFactory", "Failed to build thread theme change delta applicator");
                        }
                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                        long jA0710 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH10 = (AbstractC187648sH) obj2;
                        TE9 te9A009 = A00(abstractC187648sH10, c29996E4l);
                        C56562SHt c56562SHt = new C56562SHt(jA0710, 0, abstractC187648sH10.A0C(AbstractC50862Ofx.A00(113)), A01(abstractC187648sH10));
                        C59266TlA c59266TlA = new C59266TlA();
                        c59266TlA.A00 = c56562SHt;
                        c59266TlA.A01 = te9A009;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new C56636SMt(c59266TlA);
                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                        long jA0711 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH11 = (AbstractC187648sH) obj2;
                        TE9 te9A0010 = A00(abstractC187648sH11, c29996E4l);
                        String strA0A5 = abstractC187648sH11.A0A("thread_name");
                        if (strA0A5 == null) {
                            str3 = "Thread name is null";
                        } else {
                            AbstractC187648sH abstractC187648sHA026 = abstractC187648sH11.A02(C23384B6f.class, "message");
                            if (abstractC187648sHA026 != null && (lA0g = AbstractC18180ln.A0g(abstractC187648sHA026.A0B("timestamp_ms"))) != null) {
                                C56564SHv c56564SHv4 = new C56564SHv(jA0711, A01(abstractC187648sH11), strA0A5, lA0g.longValue(), 2);
                                C59261Tl5 c59261Tl5 = new C59261Tl5();
                                c59261Tl5.A00 = c56564SHv4;
                                c59261Tl5.A01 = te9A0010;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return new C56636SMt(c59261Tl5);
                            }
                            str3 = "Last activity timestamp is null";
                        }
                        return AbstractC22358AkJ.A0q(str3, "MessengerThreadNameChangeDeltaApplicatorFactory");
                    case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                        long jA0712 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH12 = (AbstractC187648sH) obj2;
                        C24750yX.A0G(abstractC187648sH12, 1);
                        TE9 te92 = (TE9) c29996E4l.A00;
                        C24750yX.A0G(te92, 1);
                        Enum enumA09 = abstractC187648sH12.A09(AbstractC50862Ofx.A00(126), PhB.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        boolean z2 = false;
                        if (enumA09 != null && enumA09.equals(PhB.DISABLED)) {
                            z2 = true;
                        }
                        try {
                            C56562SHt c56562SHt2 = new C56562SHt(jA0712, 1, z2, A01(abstractC187648sH12));
                            C59264Tl8 c59264Tl8 = new C59264Tl8();
                            c59264Tl8.A00 = c56562SHt2;
                            c59264Tl8.A01 = te92;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return new C56636SMt(c59264Tl8);
                        } catch (Exception e8) {
                            e = e8;
                            str = "Failed to build toggle typing indicator delta applicator";
                            str2 = "MDCoreToggleTypingIndicatorDeltaApplicatorFactory";
                            return new C56635SMs(e, str2, str);
                        }
                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                        long jA0713 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH13 = (AbstractC187648sH) obj2;
                        C24750yX.A0G(abstractC187648sH13, 1);
                        TE9 te93 = (TE9) c29996E4l.A00;
                        C24750yX.A0G(te93, 1);
                        C56563SHu c56563SHu2 = new C56563SHu(jA0713, A01(abstractC187648sH13), 1, abstractC187648sH13.toString());
                        C59255Tky c59255Tky = new C59255Tky();
                        c59255Tky.A00 = c56563SHu2;
                        c59255Tky.A01 = te93;
                        c59267TlB = c59255Tky;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new C56636SMt(c59267TlB);
                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                        long jA0714 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH14 = (AbstractC187648sH) obj2;
                        TE9 te9A0011 = A00(abstractC187648sH14, c29996E4l);
                        C56563SHu c56563SHu3 = new C56563SHu(jA0714, A01(abstractC187648sH14), 4, String.valueOf(abstractC187648sH14.A09(C18M.A00(71), Ph7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)));
                        C59265Tl9 c59265Tl9 = new C59265Tl9();
                        c59265Tl9.A00 = c56563SHu3;
                        c59265Tl9.A01 = te9A0011;
                        c59267TlB = c59265Tl9;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new C56636SMt(c59267TlB);
                    case 44:
                        long jA0715 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH15 = (AbstractC187648sH) obj2;
                        TE9 te9A0012 = A00(abstractC187648sH15, c29996E4l);
                        C56563SHu c56563SHu4 = new C56563SHu(jA0715, A01(abstractC187648sH15), 2, String.valueOf((EnumC25979CLz) abstractC187648sH15.A09("participant_update_mode", EnumC25979CLz.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)));
                        C59257Tl0 c59257Tl0 = new C59257Tl0();
                        c59257Tl0.A00 = c56563SHu4;
                        c59257Tl0.A01 = te9A0012;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new C56636SMt(c59257Tl0);
                    case 45:
                        long jA0716 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH16 = (AbstractC187648sH) obj2;
                        TE9 te9A0013 = A00(abstractC187648sH16, c29996E4l);
                        C56563SHu c56563SHu5 = new C56563SHu(jA0716, A01(abstractC187648sH16), 5, abstractC187648sH16.A0A("disappearing_setting_ttl"));
                        C59267TlB c59267TlB2 = new C59267TlB();
                        c59267TlB2.A00 = c56563SHu5;
                        c59267TlB2.A01 = te9A0013;
                        c59267TlB = c59267TlB2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new C56636SMt(c59267TlB);
                    case 46:
                        long jA0717 = AnonymousClass001.A07(obj);
                        AbstractC187648sH abstractC187648sH17 = (AbstractC187648sH) obj2;
                        TE9 te9A0014 = A00(abstractC187648sH17, c29996E4l);
                        Long lA0g7 = AbstractC18180ln.A0g(abstractC187648sH17.A0B("timestamp_ms"));
                        if (lA0g7 == null) {
                            return AbstractC22358AkJ.A0q("Invalid or missing bump timestamp in bump thread fragment", "MDCoreBumpThreadDeltaApplicatorFactory");
                        }
                        C56564SHv c56564SHv5 = new C56564SHv(A01(abstractC187648sH17), abstractC187648sH17.A0A("offline_threading_id"), 0, jA0717, lA0g7.longValue());
                        C59254Tkx c59254Tkx = new C59254Tkx();
                        c59254Tkx.A00 = c56564SHv5;
                        c59254Tkx.A01 = te9A0014;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new C56636SMt(c59254Tkx);
                    case 47:
                        C120955my c120955my2 = (C120955my) obj;
                        String str7 = (String) obj2;
                        boolean zA0Q2 = C24750yX.A0Q(0, c120955my2, str7);
                        C29Y c29y4 = C29X.A02;
                        C24247Bci c24247Bci = (C24247Bci) c29996E4l.A00;
                        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A1G, new HK8(c120955my2, c24247Bci, str7, 10)));
                        int iAeB = c24247Bci.A01.AeB();
                        long jA06 = AbstractC165617oR.A06();
                        long jDoubleToRawLongBits = Double.doubleToRawLongBits(3.0d);
                        C41681s6 c41681s65 = c120955my2.A00;
                        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s65, zA0Q2);
                        AbstractC22361AkM.A1L(c120955my2, c6g4A0O, iAeB, jA06);
                        AbstractC22360AkL.A1H(c120955my2, c6g4A0O, jDoubleToRawLongBits);
                        c6g4A0O.A2P();
                        c6g4A0O.A2R();
                        c6g4A0O.A2Q();
                        AbstractC22361AkM.A1N(c6g4A0O, false);
                        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC165627oS.A0G()), 0, AbstractC165617oR.A03());
                        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s65);
                        long jA0A = AbstractC165637oT.A0A(16.0f);
                        Typeface typeface = Typeface.DEFAULT;
                        long jA042 = AbstractC165617oR.A04();
                        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V2.A00, str7, 0, -1);
                        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jA0A);
                        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA042);
                        c2imA0Y.A30(null);
                        AbstractC165647oU.A18(c2imA0Y, false);
                        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA042), zA0Q2, false);
                        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y);
                        return AbstractC22359AkK.A0Q(C2H5.A0Y(c41681s65, c2h4A0V2, c29xA0L), c29xA0d, c6g4A0O);
                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                        C120955my c120955my3 = (C120955my) obj;
                        C23927BRe c23927BRe = (C23927BRe) obj2;
                        boolean zA0Q3 = C24750yX.A0Q(0, c120955my3, c23927BRe);
                        C24685Bjm c24685Bjm = (C24685Bjm) c29996E4l.A00;
                        MessengerStoryViewerLoggerData messengerStoryViewerLoggerData2 = c24685Bjm.A01;
                        if (messengerStoryViewerLoggerData2 != null) {
                            Long lA0c = C18O.A0c(c23927BRe.A00);
                            long j2 = messengerStoryViewerLoggerData2.A00;
                            EnumC143056mU enumC143056mU = messengerStoryViewerLoggerData2.A01;
                            Long l = messengerStoryViewerLoggerData2.A04;
                            Long l2 = messengerStoryViewerLoggerData2.A03;
                            boolean z3 = messengerStoryViewerLoggerData2.A05;
                            C24750yX.A0G(enumC143056mU, zA0Q3 ? 1 : 0);
                            messengerStoryViewerLoggerData = new MessengerStoryViewerLoggerData(enumC143056mU, l, lA0c, l2, j2, z3);
                            C34351GJl.A00(null, C2KN.A05, C2KO.A0o, C2KS.A16, null, D8M.A01(c24685Bjm.A02), messengerStoryViewerLoggerData);
                        } else {
                            messengerStoryViewerLoggerData = null;
                        }
                        C41681s6 c41681s66 = c120955my3.A00;
                        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s66);
                        FbUserSession fbUserSession7 = c24685Bjm.A00;
                        C29Y c29y5 = C29X.A02;
                        C29X c29xA0J2 = AbstractC22361AkM.A0J(AbstractC22362AkN.A0N(AbstractC22361AkM.A0P(null, C29979E3u.A00(fbUserSession7, c23927BRe, c24685Bjm, messengerStoryViewerLoggerData, 40)), 10.0d, 0), 74.0d, 0);
                        C28u c28u = C28u.CENTER;
                        C41681s6 c41681s67 = c2h4A0V3.A00;
                        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s67);
                        C41681s6 c41681s68 = c2h4A0V4.A00;
                        C53402Zq c53402ZqA0g = AbstractC22354AkF.A0g(fbUserSession7, c41681s68);
                        c53402ZqA0g.A2S(C18N.A0a(c23927BRe.A01));
                        MigColorScheme migColorScheme4 = c24685Bjm.A03;
                        c53402ZqA0g.A2R(migColorScheme4);
                        c53402ZqA0g.A2Q(AbstractC53282Ze.A0B);
                        EnumC53392Zp enumC53392Zp = EnumC53392Zp.A05;
                        C53382Zo c53382Zo = c53402ZqA0g.A01;
                        c53382Zo.A09 = enumC53392Zp;
                        c53382Zo.A00 = c23927BRe.A03 ? migColorScheme4.BB9() : migColorScheme4.BBA();
                        c53402ZqA0g.A0Z(0.6f);
                        c53402ZqA0g.A1o(c28u);
                        AbstractC22354AkF.A1N(c2h4A0V4, c53402ZqA0g);
                        AbstractC22355AkG.A1K(c41681s68, c2h4A0V4, AbstractC165637oT.A0J(null, 6.0d, 0));
                        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s68, migColorScheme4, 0);
                        c2heA0n.A2W();
                        c2heA0n.A2S();
                        c2heA0n.A2U();
                        c2heA0n.A2q(c23927BRe.A02);
                        c2heA0n.A0Z(0.6f);
                        AbstractC93744aC.A1H(c2h4A0V4, c2heA0n);
                        c2h4A0V3.A00(C2H5.A0J(c41681s67, c2h4A0V4, c29xA0J2, c28u, c28u));
                        return C2H5.A0S(c41681s66, c2h4A0V3);
                    case 49:
                        CL0 cl0 = (CL0) obj2;
                        C24750yX.A0G(cl0, 1);
                        C24251Bcm c24251Bcm = (C24251Bcm) c29996E4l.A00;
                        FbUserSession fbUserSession8 = c24251Bcm.A00;
                        boolean zA1W = C18O.A1W(cl0, c24251Bcm.A01);
                        Function1 function1 = c24251Bcm.A02;
                        C18O.A1M(fbUserSession8, 1, function1);
                        C24947Bo0 c24947Bo02 = new C24947Bo0();
                        c24947Bo02.A00 = fbUserSession8;
                        c24947Bo02.A01 = cl0;
                        c24947Bo02.A03 = zA1W;
                        c24947Bo02.A02 = function1;
                        c24947Bo0 = c24947Bo02;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c24947Bo0;
                }
            } catch (Exception e9) {
                e = e9;
                str = "Failed to build thread folder update delta applicator from fragment";
                str2 = c29996E4l;
            }
        } catch (Exception e10) {
            e = e10;
            str = "Failed to build thread name change delta applicator";
            str2 = c29996E4l;
        }
    }
}
