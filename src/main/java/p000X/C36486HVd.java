package p000X;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.SpannedString;
import com.facebook.wearable.datax.RemoteChannel;
import com.meta.common.monad.railway.Result;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import com.meta.compose.material3.bottomsheet.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.wearable.acdc.sdk.auth.ConstellationAuthentication;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.HVd */
/* loaded from: classes8.dex */
public final class C36486HVd extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2131$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C36486HVd(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f2131$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = obj3;
    }

    private final void A00(List list) {
        C41789Jna c41789Jna;
        String str;
        C24750yX.A0G(list, 0);
        JZV jzv = (JZV) AbstractC12100Xa.A0U(list);
        String strA03 = C24750yX.A03(jzv.A00);
        Integer num = jzv.A02;
        Integer num2 = jzv.A03;
        Integer num3 = jzv.A01;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                c41789Jna = (C41789Jna) ((C39646Isa) this.A02).A08.getValue();
                C41789Jna.A00(c41789Jna);
                str = "camera_roll_image_selected";
            } else if (iIntValue == 1) {
                c41789Jna = (C41789Jna) ((C39646Isa) this.A02).A08.getValue();
                C41789Jna.A00(c41789Jna);
                str = "camera_roll_video_selected";
            }
            C41789Jna.A01(c41789Jna, str, false);
        }
        AbstractC40104J0t abstractC40104J0t = (AbstractC40104J0t) this.A00;
        boolean z = abstractC40104J0t instanceof C39468IpX;
        if (z && num == C0RG.A00) {
            C39646Isa c39646Isa = (C39646Isa) this.A02;
            Object obj = this.A01;
            C24750yX.A0G(obj, 1);
            EditCanvasMediaParams editCanvasMediaParams = new EditCanvasMediaParams(null, null, C0RG.A0j, null, null, strA03, null, null, null, null, C17700kr.A00);
            C0K4 c0k4 = c39646Isa.A09;
            ImagineSource imagineSource = AbstractC36435HSq.A19(c0k4).A02;
            String str2 = AbstractC36435HSq.A19(c0k4).A0E;
            EnumC77263iL enumC77263iL = AbstractC36435HSq.A19(c0k4).A00;
            String str3 = AbstractC36435HSq.A19(c0k4).A0F;
            boolean z2 = AbstractC36435HSq.A19(c0k4).A0P;
            boolean z3 = AbstractC36435HSq.A19(c0k4).A0J;
            boolean z4 = AbstractC36435HSq.A19(c0k4).A0R;
            boolean z5 = AbstractC36435HSq.A19(c0k4).A0Q;
            boolean z6 = AbstractC36435HSq.A19(c0k4).A0O;
            String strA0e = C18O.A0e();
            ImagineEditCanvasParams imagineEditCanvasParams = new ImagineEditCanvasParams(enumC77263iL, EnumC39955Ixc.A02, editCanvasMediaParams, imagineSource, new MetaAILoggingParams(EnumC40066Izg.MISC, enumC77263iL, strA0e, str2, null, null, null, null, null, null, null), null, strA0e, str2, null, str3, null, null, z5, z4, false, z3, z2, true, false, z6);
            KOO koo = new KOO(c39646Isa, obj, 5);
            C43991Kom c43991KomA01 = C43991Kom.A01(koo, 32);
            InterfaceC44183KsR interfaceC44183KsR = c39646Isa.A01;
            if (interfaceC44183KsR != null) {
                Context contextRequireContext = c39646Isa.requireContext();
                KO1 ko1 = (KO1) interfaceC44183KsR;
                if (!imagineEditCanvasParams.A0G) {
                    AbstractC42014Jtp.A01(contextRequireContext, null, null, ko1.A00, imagineEditCanvasParams, ko1, koo, C43886Kmw.A00);
                    return;
                }
            }
            KKK kkkA0D = c39646Isa.A0D();
            if (kkkA0D != null) {
                kkkA0D.A03(imagineEditCanvasParams, new C36486HVd(7, c43991KomA01, imagineEditCanvasParams, c39646Isa));
                return;
            }
            return;
        }
        if ((abstractC40104J0t instanceof C39470IpZ) && num == C0RG.A00) {
            C39470IpZ c39470IpZ = (C39470IpZ) abstractC40104J0t;
            String str4 = c39470IpZ.A01;
            EnumC39783Iuq enumC39783Iuq = c39470IpZ.A00;
            C39646Isa c39646Isa2 = (C39646Isa) this.A02;
            c39646Isa2.A0J(enumC39783Iuq, new KOL(c39646Isa2, 3), str4, strA03);
            return;
        }
        if (z && num == C0RG.A01) {
            C39646Isa c39646Isa3 = (C39646Isa) this.A02;
            Object obj2 = this.A01;
            C0K4 c0k42 = c39646Isa3.A09;
            ImagineSource imagineSource2 = AbstractC36435HSq.A19(c0k42).A02;
            String str5 = AbstractC36435HSq.A19(c0k42).A0E;
            String str6 = AbstractC36435HSq.A19(c0k42).A08;
            try {
                Uri uriA04 = C0C4.A04(strA03);
                if (uriA04 != null) {
                    ImagineVideoParams.StartingAsset.UserVideo userVideo = new ImagineVideoParams.StartingAsset.UserVideo();
                    userVideo.A00 = uriA04;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ImagineVideoParams imagineVideoParams = new ImagineVideoParams(EnumC39955Ixc.A02, imagineSource2, userVideo, null, null, null, str6, str5, null, null, null, null, null, null, C18P.A0i(), null, null, null, true, false, false, false, false, false, false);
                    InterfaceC44183KsR interfaceC44183KsR2 = c39646Isa3.A01;
                    if (interfaceC44183KsR2 != null) {
                        JHD.A00(c39646Isa3.requireContext(), c39646Isa3.A09(), interfaceC44183KsR2, imagineVideoParams, new C22428AlS(38, num3, num2, obj2, c39646Isa3));
                    }
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
    }

    private final void A01(List list) {
        C41789Jna c41789Jna;
        String str;
        C24750yX.A0G(list, 0);
        JZV jzv = (JZV) AbstractC12100Xa.A0U(list);
        String strA03 = C24750yX.A03(jzv.A00);
        Integer num = jzv.A02;
        Integer num2 = jzv.A03;
        Integer num3 = jzv.A01;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                c41789Jna = (C41789Jna) ((C39645IsZ) this.A02).A07.getValue();
                C41789Jna.A00(c41789Jna);
                str = "camera_roll_image_selected";
            } else if (iIntValue == 1) {
                c41789Jna = (C41789Jna) ((C39645IsZ) this.A02).A07.getValue();
                C41789Jna.A00(c41789Jna);
                str = "camera_roll_video_selected";
            }
            C41789Jna.A01(c41789Jna, str, false);
        }
        AbstractC40108J0x abstractC40108J0x = (AbstractC40108J0x) this.A00;
        boolean z = abstractC40108J0x instanceof C39482Ipl;
        if (z && num == C0RG.A00) {
            ((C39645IsZ) this.A02).A0L(strA03, (Function1) this.A01);
            return;
        }
        if ((abstractC40108J0x instanceof C39484Ipn) && num == C0RG.A00) {
            C39484Ipn c39484Ipn = (C39484Ipn) abstractC40108J0x;
            String str2 = c39484Ipn.A01;
            EnumC39783Iuq enumC39783Iuq = c39484Ipn.A00;
            C39645IsZ c39645IsZ = (C39645IsZ) this.A02;
            c39645IsZ.A0J(enumC39783Iuq, new KOL(c39645IsZ, 6), str2, strA03, false);
            return;
        }
        if (z && num == C0RG.A01) {
            C39645IsZ c39645IsZ2 = (C39645IsZ) this.A02;
            Object obj = this.A01;
            C0K4 c0k4 = c39645IsZ2.A08;
            ImagineSource imagineSource = AbstractC36435HSq.A19(c0k4).A02;
            String str3 = AbstractC36435HSq.A19(c0k4).A0E;
            String str4 = AbstractC36435HSq.A19(c0k4).A08;
            try {
                Uri uriA04 = C0C4.A04(strA03);
                if (uriA04 != null) {
                    ImagineVideoParams.StartingAsset.UserVideo userVideo = new ImagineVideoParams.StartingAsset.UserVideo();
                    userVideo.A00 = uriA04;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String strA0i = C18P.A0i();
                    ImagineVideoParams imagineVideoParams = new ImagineVideoParams(EnumC39955Ixc.A02, imagineSource, userVideo, null, null, null, str4, str3, null, null, null, null, null, null, strA0i, null, null, AbstractC36435HSq.A19(c0k4).A0A, true, C18O.A1W(AbstractC36435HSq.A19(c0k4).A00, EnumC77263iL.A01), false, false, false, false, false);
                    InterfaceC44183KsR interfaceC44183KsR = c39645IsZ2.A01;
                    if (interfaceC44183KsR != null) {
                        JHD.A00(c39645IsZ2.requireContext(), c39645IsZ2.A09(), interfaceC44183KsR, imagineVideoParams, new C22428AlS(40, num3, num2, obj, c39645IsZ2));
                    }
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NumberFormatException {
        C49412Fr c49412FrA0g;
        Object[] objArrA1a;
        Function2 c22608AoS;
        DAK dak;
        ImagineEditCanvasParams imagineEditCanvasParams;
        Function1 function1;
        Function1 function12;
        Function0 function0;
        InterfaceC44183KsR interfaceC44183KsR;
        String str;
        ImagineGeneratedMedia imagineGeneratedMedia;
        String string;
        switch (this.f2131$t) {
            case 0:
                AbstractC36886Hev abstractC36886Hev = (AbstractC36886Hev) obj;
                C24750yX.A0G(abstractC36886Hev, 0);
                RunnableC36907HfH runnableC36907HfH = new RunnableC36907HfH((C36903HfD) this.A02, (C36624HaZ) this.A00, abstractC36886Hev, (C37000Hgp) this.A01);
                if (C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                    runnableC36907HfH.run();
                } else {
                    C36903HfD.A07.post(runnableC36907HfH);
                }
                return C0Es.A00;
            case 1:
                AbstractC58758TcA abstractC58758TcA = (AbstractC58758TcA) obj;
                C24750yX.A0G(abstractC58758TcA, 0);
                boolean zBZ2 = ((InterfaceC60176UCg) this.A01).BZ2();
                S5t s5t = (S5t) this.A02;
                AnchoredDraggableState anchoredDraggableState = s5t.A01;
                float fA01 = zBZ2 ? AnchoredDraggableState.A01(anchoredDraggableState).A01(s5t.A01.A08.getValue()) : anchoredDraggableState.A04();
                EnumC56735STs enumC56735STs = s5t.A00;
                float f = enumC56735STs == EnumC56735STs.A02 ? fA01 : 0.0f;
                if (enumC56735STs != EnumC56735STs.A03) {
                    fA01 = 0.0f;
                }
                C43774Kkw c43774Kkw = new C43774Kkw(this.A00, f, fA01, 1);
                abstractC58758TcA.A00 = true;
                c43774Kkw.invoke(abstractC58758TcA);
                abstractC58758TcA.A00 = false;
                return C0Es.A00;
            case 2:
                float fA00 = C18N.A00(obj);
                C4D0 c4d0 = (C4D0) this.A01;
                JYC jyc = (JYC) this.A02;
                AbstractC42681u7.A02(null, null, new ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1(jyc, null, fA00), c4d0, 3).BUu(C36646Hav.A00(jyc, this.A00, 11));
                return C0Es.A00;
            case 3:
                ((C41870Jqq) this.A01).A02("language_selector_clicked", "", C05A.A0E());
                Context contextA0A = AbstractC22353AkE.A0A(this.A02);
                HashMap mapA0w = AnonymousClass001.A0w();
                Locale locale = AbstractC165617oR.A0A(contextA0A).getLocales().get(0);
                C24750yX.A0F(locale);
                mapA0w.put(C18M.A00(43), locale.toString());
                Activity activityA00 = C41968Jsf.A00(contextA0A);
                LG4 lg4A00 = L7U.A00(LG4.A0Y, LG4.A0a, LFq.A04, EnumC44982LFw.A09, null, EnumC39955Ixc.A02, C0RG.A0C, false, true, false);
                C273418w c273418w = AbstractC48598NBo.A00;
                C49946O5f c49946O5fA0a = AbstractC36438HSt.A0a(lg4A00);
                C36537HXq c36537HXq = new C36537HXq(null, 13784, 10);
                HashMap mapA01 = C3K5.A01(mapA0w);
                HashMap mapA0w2 = AnonymousClass001.A0w();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                c36537HXq.A0K();
                L7Y.A00(activityA00, c49946O5fA0a, c36537HXq, null, null, "com.bloks.www.bk.caa.login.language_selector", null, arrayListA0t, mapA0w3, mapA0w2, mapA01, 719983200, 32, false);
                return C0Es.A00;
            case 4:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                objArrA1a = AbstractC22352AkD.A1a();
                c22608AoS = new C22608AoS(40, this.A01, this.A02, this.A00);
                c49412FrA0g.A02(c22608AoS, objArrA1a);
                return C0Es.A00;
            case 5:
                C39456IpK c39456IpK = (C39456IpK) obj;
                C24750yX.A0G(c39456IpK, 0);
                C41769JnE c41769JnE = (C41769JnE) ((Map) this.A01).get(c39456IpK.A05);
                if (c41769JnE == null) {
                    return C2H5.A00(((C2H4) this.A00).A00);
                }
                C38490INj c38490INj = (C38490INj) this.A02;
                return new IPT(c38490INj.A02, c39456IpK, c41769JnE, C43531Kgy.A00, c38490INj.A07);
            case 6:
                IQR iqr = (IQR) this.A02;
                C27806D5g c27806D5g = iqr.A03;
                C39457IpL c39457IpL = iqr.A04;
                String str2 = ((JSK) c39457IpL).A00;
                String str3 = c39457IpL.A06;
                if (str3 != null) {
                    Long.parseLong(str3);
                }
                c27806D5g.A03(c39457IpL.A02, str2, c39457IpL.A04, String.valueOf(c39457IpL.A01), iqr.A05);
                C27320Csa c27320Csa = (C27320Csa) this.A00;
                if (c27320Csa != null) {
                    c27320Csa.A00.A01();
                }
                Object obj2 = this.A01;
                if (obj2 != null && c27320Csa != null && (dak = iqr.A02) != null) {
                    dak.A08.put(obj2, c27320Csa);
                    c27320Csa.A04.element = HUP.A00(obj2, dak, 48);
                    if (!dak.A02) {
                        dak.A02 = true;
                        DAK.A02(dak);
                    }
                }
                Function1 function13 = iqr.A07;
                if (function13 != null) {
                    function13.invoke(str2);
                }
                return C0Es.A00;
            case 7:
                JR0 jr0 = (JR0) obj;
                C24750yX.A0G(jr0, 0);
                imagineEditCanvasParams = (ImagineEditCanvasParams) this.A00;
                jr0.A01 = imagineEditCanvasParams.A0G ? new LES(null, false, false) : C49953O5q.A00;
                jr0.A00 = EnumC36980HgU.A03;
                function1 = (Function1) this.A01;
                C39646Isa c39646Isa = (C39646Isa) this.A02;
                function12 = c39646Isa.A04;
                if (function12 != null) {
                    function0 = c39646Isa.A03;
                    if (function0 != null) {
                        interfaceC44183KsR = c39646Isa.A01;
                        return AbstractC41825JoI.A01(imagineEditCanvasParams, interfaceC44183KsR, function0, function1, function12);
                    }
                    str = "onDestroy";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "onMEmuOnboardingResult";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 8:
                A00((List) obj);
                return C0Es.A00;
            case 9:
                JR0 jr02 = (JR0) obj;
                C24750yX.A0G(jr02, 0);
                jr02.A01 = C49953O5q.A00;
                jr02.A00 = EnumC36980HgU.A03;
                imagineEditCanvasParams = (ImagineEditCanvasParams) this.A00;
                function1 = (Function1) this.A01;
                C39570IrK c39570IrK = (C39570IrK) this.A02;
                function12 = c39570IrK.A03;
                if (function12 != null) {
                    function0 = c39570IrK.A02;
                    if (function0 != null) {
                        interfaceC44183KsR = ((AbstractC39634IsO) c39570IrK).A00;
                        return AbstractC41825JoI.A01(imagineEditCanvasParams, interfaceC44183KsR, function0, function1, function12);
                    }
                    str = "onDestroy";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "onMEmuOnboardingResult";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 10:
                A01((List) obj);
                return C0Es.A00;
            case 11:
                C41744Jmp c41744Jmp = (C41744Jmp) obj;
                IPX ipx = (IPX) this.A02;
                ipx.A02.invoke(KN3.A00);
                if (c41744Jmp != null && (imagineGeneratedMedia = ipx.A01.A03) != null) {
                    C2H4 c2h4 = (C2H4) this.A01;
                    AbstractC36487HVf.A01(c2h4.A00, c41744Jmp, C43753Kkb.A00(ipx, imagineGeneratedMedia, 49), C43752Kka.A00(imagineGeneratedMedia, ipx, 0), C43764Kkm.A00(this.A00, imagineGeneratedMedia, ipx, 17), C43613KiJ.A00, -AbstractC165637oT.A05(c2h4, 16.0d), AbstractC165637oT.A05(c2h4, 0.0d), 8388661);
                }
                return C0Es.A00;
            case 12:
                C41744Jmp c41744Jmp2 = (C41744Jmp) obj;
                if (c41744Jmp2 != null) {
                    C38558IPz c38558IPz = (C38558IPz) this.A02;
                    ImagineGeneratedMedia imagineGeneratedMedia2 = c38558IPz.A01.A04;
                    if (imagineGeneratedMedia2 != null) {
                        C2H4 c2h42 = (C2H4) this.A01;
                        AbstractC36487HVf.A01(c2h42.A00, c41744Jmp2, C43752Kka.A00(imagineGeneratedMedia2, c38558IPz, 3), C43752Kka.A00(imagineGeneratedMedia2, c38558IPz, 4), C43764Kkm.A00(this.A00, imagineGeneratedMedia2, c38558IPz, 18), C43614KiK.A00, -AbstractC165637oT.A05(c2h42, 16.0d), AbstractC165637oT.A05(c2h42, 0.0d), 8388661);
                    }
                }
                return C0Es.A00;
            case 13:
                List<Uri> list = (List) obj;
                C24750yX.A0G(list, 0);
                Context context = (Context) this.A00;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                for (Uri uri : list) {
                    String lastPathSegment = uri.getLastPathSegment();
                    if (lastPathSegment == null) {
                        lastPathSegment = "";
                    }
                    Cursor cursorA01 = C09J.A01(context.getContentResolver(), MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, "image_id = ?", null, new String[]{"_id", "_data"}, new String[]{uri.getLastPathSegment()}, 2064670164);
                    if (cursorA01 != null) {
                        try {
                            if (cursorA01.moveToFirst()) {
                                string = cursorA01.getString(cursorA01.getColumnIndexOrThrow("_data"));
                                cursorA01.close();
                            } else {
                                cursorA01.close();
                                string = null;
                            }
                        } finally {
                        }
                    } else {
                        string = null;
                    }
                    arrayListA1R.add(new JZV(uri, null, null, null, lastPathSegment, string));
                }
                AbstractC22352AkD.A1V(this.A02, arrayListA1R);
                ((Function1) this.A01).invoke(new C39549Iqq(arrayListA1R, false));
                return C0Es.A00;
            case 14:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                objArrA1a = new Object[]{this.A01, this.A00, this.A02};
                c22608AoS = C44039Kpb.A00;
                c49412FrA0g.A02(c22608AoS, objArrA1a);
                return C0Es.A00;
            case 15:
                C41691Jls c41691Jls = (C41691Jls) this.A02;
                InterfaceC44640Kzz interfaceC44640Kzz = c41691Jls.A03;
                if (interfaceC44640Kzz != null) {
                    interfaceC44640Kzz.COb((Context) this.A00, c41691Jls.A00, ((C42863KOl) ((InterfaceC44494Kxb) this.A01)).A01);
                }
                return C0Es.A00;
            case 16:
                InterfaceC22272Ais.A00.A00((Context) this.A00, ((C41691Jls) this.A02).A00, C0RG.A00, C0RG.A0Y, ((C42857KOf) ((InterfaceC44494Kxb) this.A01)).A01);
                return C0Es.A00;
            case 17:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                IRW irw = (IRW) this.A02;
                objArrA1a = new Object[]{irw.A01};
                c22608AoS = new C22608AoS(46, this.A01, irw, this.A00);
                c49412FrA0g.A02(c22608AoS, objArrA1a);
                return C0Es.A00;
            case 18:
                C141626jv c141626jvA02 = AbstractC41826JoJ.A02(IR3.A0A, ((IR3) this.A02).A03.A0B);
                AbstractC41144Jct.A00((C479229a) this.A01, c141626jvA02);
                c141626jvA02.A06("chars", String.valueOf(((SpannedString) this.A00).length()));
                c141626jvA02.A03();
                return C0Es.A00;
            case 19:
                C40333JAc c40333JAc = (C40333JAc) obj;
                C24750yX.A0G(c40333JAc, 0);
                C45441zC c45441zC = (C45441zC) this.A00;
                int i = c40333JAc.A00;
                c45441zC.A00(Integer.valueOf(i));
                C23146Axx c23146Axx = ((IOO) this.A02).A00;
                List list2 = ((C27631Cyx) this.A01).A01;
                c23146Axx.A04 = list2 != null ? (CZI) list2.get(i) : null;
                return C0Es.A00;
            case 20:
                C39705ItX c39705ItXA00 = AbstractC42362K4q.A00(obj);
                StringBuilder sbA0w = AbstractC36438HSt.A0w();
                ConstellationAuthentication constellationAuthentication = (ConstellationAuthentication) this.A02;
                AbstractC36435HSq.A1W(constellationAuthentication, sbA0w);
                c39705ItXA00.mo1e(ConstellationAuthentication.TAG, AnonymousClass001.A0Z(obj, "] Failed to re-register app upon manifest load devices failed due to key missing due to: ", sbA0w));
                RemoteChannel remoteChannel = (RemoteChannel) this.A00;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("\n                            ACDC failed to load new manifest from the wearable during authentication. \n                            The attempt to re-register the app also failed hence we could not update \n                            the app private key in all the copies of manifest: ");
                sbA0k.append(this.A01);
                constellationAuthentication.sendInvalidManifestMessage(remoteChannel, new BT8(C0RG.A01, AnonymousClass001.A0e("\n                            ", sbA0k), 2031));
                return C0Es.A00;
            case 21:
                Result resultA0q = AbstractC36437HSs.A0q(obj);
                Object obj3 = this.A02;
                Result.A00(resultA0q, obj3, 13);
                resultA0q.A05(new C36486HVd(20, this.A01, this.A00, obj3));
                return C0Es.A00;
            default:
                C24750yX.A0G(obj, 0);
                return ((Function3) this.A00).invoke(this.A02, this.A01, obj);
        }
    }
}
