package p000X;

import android.content.Context;
import android.net.Uri;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kdn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43343Kdn extends AnonymousClass110 implements Function2 {

    /* renamed from: $t */
    public final int f2533$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C43343Kdn(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f2533$t = i;
        switch (i) {
            case 0:
                cls = S4A.class;
                str = "onWheelScrollStopped-TH1AsA0(J)V";
                i2 = 4;
                i3 = 2;
                str2 = "onWheelScrollStopped";
                break;
            case 1:
                cls = C59874Tz5.class;
                str = "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;";
                i2 = 8;
                i3 = 2;
                str2 = "invoke";
                break;
            case 2:
                cls = ImagineVideoViewModel.class;
                str = "handleUploadId(Lcom/meta/metaai/imagine/video/data/ImagineVideoApiResponse;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handleUploadId";
                break;
            case 3:
                cls = ImagineVideoViewModel.class;
                str = "logRepositoryEvent(Lcom/meta/metaai/imagine/video/analytics/ServerResponseEventLogData;)V";
                i2 = 4;
                i3 = 2;
                str2 = "logRepositoryEvent";
                break;
            case 4:
                cls = ImagineVideoViewModel.class;
                str = "handleUiStateSideEffects(Lcom/meta/metaai/imagine/video/viewmodel/ImagineVideoViewModel$UiState;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handleUiStateSideEffects";
                break;
            case 5:
                cls = ImagineVideoViewModel.class;
                str = "handleQuotaInfoResponse(Lcom/meta/metaai/imagine/video/data/ImagineVideoApiResponse;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handleQuotaInfoResponse";
                break;
            case 6:
                cls = ImagineVideoViewModel.class;
                str = "handlePresetsResponse(Lcom/meta/metaai/imagine/video/data/ImagineVideoApiResponse;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handlePresetsResponse";
                break;
            case 7:
                cls = ImagineVideoViewModel.class;
                str = "handleVideoGenerationResponse(Lcom/meta/metaai/imagine/video/data/ImagineVideoApiResponse;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handleVideoGenerationResponse";
                break;
            default:
                cls = C37450Hqr.class;
                str = "handleFrameUpdate(Lkotlinx/collections/immutable/PersistentList;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handleFrameUpdate";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        ImagineVideoViewModel imagineVideoViewModel;
        Object value;
        C42034JuE c42034JuE;
        File file;
        Uri uriFromFile;
        Object value2;
        C41626Jkh c41626JkhA02;
        List listA1P;
        Object value3;
        C42034JuE c42034JuE2;
        InterfaceC60216UDy interfaceC60216UDyA00;
        InterfaceC60216UDy interfaceC60216UDyA002;
        List list;
        Object value4;
        C42034JuE c42034JuE3;
        InterfaceC60216UDy interfaceC60216UDyA003;
        ArrayList arrayListA0u;
        Object value5;
        Object value6;
        JZY jzy;
        switch (this.f2533$t) {
            case 0:
                long j = ((C58566TSu) obj).A00;
                S4A s4a = (S4A) this.receiver;
                C4D0 c4d0 = (C4D0) s4a.A08.A02.invoke();
                if (c4d0 == null) {
                    throw AnonymousClass001.A0P(AbstractC56223RyW.A00(160));
                }
                AbstractC42681u7.A02(null, null, new C43330KdX(s4a, null, 3, j), c4d0, 3);
                return C0Es.A00;
            case 1:
                ((C59874Tz5) this.receiver).A09((InterfaceC10960Sg) obj, AnonymousClass001.A01(obj2));
                return C0Es.A00;
            case 2:
                InterfaceC44184KsS interfaceC44184KsS = (InterfaceC44184KsS) obj;
                imagineVideoViewModel = (ImagineVideoViewModel) this.receiver;
                if (imagineVideoViewModel instanceof C39572IrM) {
                    C39572IrM c39572IrM = (C39572IrM) imagineVideoViewModel;
                    C24750yX.A0G(interfaceC44184KsS, 0);
                    c39572IrM.A0J();
                    if (interfaceC44184KsS.equals(KO4.A00) || (interfaceC44184KsS instanceof KO2)) {
                        C0WF c0wf = c39572IrM.A0Q;
                        if (AbstractC36435HSq.A1D(c0wf).A0O && AbstractC36435HSq.A1D(c0wf).A05 != null) {
                            ImagineVideoViewModel.A05(AbstractC36435HSq.A1D(c0wf).A05, c39572IrM);
                        }
                    } else {
                        if (!(interfaceC44184KsS instanceof KO3)) {
                            throw C18N.A16();
                        }
                        c39572IrM.A0K(c39572IrM.A05.A02(C43760Kki.A01(c39572IrM, 27)));
                    }
                } else {
                    C24750yX.A0G(interfaceC44184KsS, 0);
                    imagineVideoViewModel.A0J();
                    if (!interfaceC44184KsS.equals(KO4.A00)) {
                        if (interfaceC44184KsS instanceof KO3) {
                            C0WC c0wc = imagineVideoViewModel.A0O;
                            do {
                                value2 = c0wc.getValue();
                            } while (!c0wc.AH4(value2, C42034JuE.A00(null, null, null, (C42034JuE) value2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -65537, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                            c41626JkhA02 = imagineVideoViewModel.A0H.A02(new C43341Kdl(imagineVideoViewModel, 3));
                            break;
                        } else {
                            if (!(interfaceC44184KsS instanceof KO2)) {
                                throw C18N.A16();
                            }
                            C0K4 c0k4 = imagineVideoViewModel.A0J;
                            C37450Hqr c37450Hqr = (C37450Hqr) c0k4.getValue();
                            InterfaceC880948m interfaceC880948m = c37450Hqr.A07;
                            if (interfaceC880948m != null) {
                                interfaceC880948m.ADv(null);
                            }
                            c37450Hqr.A07 = null;
                            C0WC c0wc2 = imagineVideoViewModel.A0O;
                            do {
                                value = c0wc2.getValue();
                                c42034JuE = (C42034JuE) value;
                                file = imagineVideoViewModel.A02;
                            } while (!c0wc2.AH4(value, C42034JuE.A00(null, null, null, c42034JuE, null, null, null, null, null, null, null, null, (file == null || (uriFromFile = Uri.fromFile(file)) == null) ? null : uriFromFile.toString(), null, null, null, null, null, 0.0f, 0.0f, 0, -65575, 2047, 0L, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                            ((C37450Hqr) c0k4.getValue()).A01();
                            ImagineVideoViewModel.A0H(imagineVideoViewModel, false);
                        }
                    }
                }
                return C0Es.A00;
            case 3:
                ImagineVideoViewModel.A04((C40320J9p) obj, (ImagineVideoViewModel) this.receiver);
                return C0Es.A00;
            case 4:
                C42034JuE c42034JuE4 = (C42034JuE) obj;
                imagineVideoViewModel = (ImagineVideoViewModel) this.receiver;
                ImagineVideoViewModel.A09(imagineVideoViewModel);
                if (!c42034JuE4.A0f && c42034JuE4.A0S) {
                    AnonymousClass473 anonymousClass473 = imagineVideoViewModel.A0E.A03;
                    boolean zA05 = AbstractC99654l4.A05(anonymousClass473, "imagine_video_has_seen_free_generations_nux");
                    AbstractC99654l4.A03(anonymousClass473, "imagine_video_has_seen_free_generations_nux", true);
                    if (!zA05) {
                        C40932JYm c40932JYm = imagineVideoViewModel.A0H;
                        EnumC39807IvE enumC39807IvE = EnumC39807IvE.A05;
                        Context context = c40932JYm.A00;
                        c41626JkhA02 = new C41626Jkh(enumC39807IvE, C42764KKl.A00, context.getString(2132026565), context.getString(2132026556), null, c40932JYm.A01, null);
                        break;
                    }
                }
                return C0Es.A00;
            case 5:
                ((ImagineVideoViewModel) this.receiver).A0J();
                return C0Es.A00;
            case 6:
                InterfaceC44184KsS interfaceC44184KsS2 = (InterfaceC44184KsS) obj;
                ImagineVideoViewModel imagineVideoViewModel2 = (ImagineVideoViewModel) this.receiver;
                if (C24750yX.areEqual(interfaceC44184KsS2, KO4.A00)) {
                    C0WC c0wc3 = imagineVideoViewModel2.A0O;
                    do {
                        value4 = c0wc3.getValue();
                        c42034JuE3 = (C42034JuE) value4;
                        ArrayList arrayListA0u2 = AnonymousClass001.A0u(4);
                        int i = 0;
                        int i2 = 0;
                        do {
                            arrayListA0u2.add(null);
                            i2++;
                        } while (i2 < 4);
                        interfaceC60216UDyA003 = TSj.A00(arrayListA0u2);
                        arrayListA0u = AnonymousClass001.A0u(8);
                        do {
                            arrayListA0u.add(null);
                            i++;
                        } while (i < 8);
                    } while (!c0wc3.AH4(value4, C42034JuE.A00(null, null, null, c42034JuE3, null, null, null, null, null, null, null, null, null, null, null, null, interfaceC60216UDyA003, TSj.A00(arrayListA0u), 0.0f, 0.0f, 0, -28673, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                } else if (interfaceC44184KsS2 instanceof KO3) {
                    C40932JYm c40932JYm2 = imagineVideoViewModel2.A0H;
                    C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(imagineVideoViewModel2, 29);
                    EnumC39807IvE enumC39807IvE2 = EnumC39807IvE.A02;
                    Context context2 = c40932JYm2.A00;
                    imagineVideoViewModel2.A0K(new C41626Jkh(enumC39807IvE2, C42763KKk.A00, context2.getString(2132026546), null, context2.getString(2132026571), c40932JYm2.A01, c43344KdoA1M));
                } else {
                    if (!(interfaceC44184KsS2 instanceof KO2)) {
                        throw C18N.A16();
                    }
                    Object obj3 = ((KO2) interfaceC44184KsS2).A00;
                    Iterable iterable = (Iterable) obj3;
                    Iterator it = iterable.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            List list2 = ((J9T) next).A01;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    if (((C40343JAm) it2.next()).A07) {
                                        if (next != null) {
                                            C09H c09hA1O = AbstractC16950jO.A1O();
                                            c09hA1O.add(next);
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            for (Object obj4 : iterable) {
                                                if (!C24750yX.areEqual(obj4, next)) {
                                                    arrayListA0t.add(obj4);
                                                }
                                            }
                                            c09hA1O.addAll(arrayListA0t);
                                            listA1P = AbstractC16950jO.A1P(c09hA1O);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    listA1P = (List) obj3;
                    J9T j9t = (J9T) AbstractC12100Xa.A0V(listA1P);
                    C0WC c0wc4 = imagineVideoViewModel2.A0O;
                    do {
                        value3 = c0wc4.getValue();
                        c42034JuE2 = (C42034JuE) value3;
                        interfaceC60216UDyA00 = TSj.A00(listA1P);
                        if (j9t == null || (list = j9t.A01) == null || (interfaceC60216UDyA002 = TSj.A00(list)) == null) {
                            interfaceC60216UDyA002 = U5H.A01;
                        }
                    } while (!c0wc4.AH4(value3, C42034JuE.A00(null, null, j9t, c42034JuE2, null, null, null, null, null, null, null, null, null, null, null, null, interfaceC60216UDyA00, interfaceC60216UDyA002, 0.0f, 0.0f, 0, -28673, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                    ImagineVideoViewModel.A09(imagineVideoViewModel2);
                }
                return C0Es.A00;
            case 7:
                InterfaceC44184KsS interfaceC44184KsS3 = (InterfaceC44184KsS) obj;
                ImagineVideoViewModel imagineVideoViewModel3 = (ImagineVideoViewModel) this.receiver;
                if (interfaceC44184KsS3 instanceof KO3) {
                    C18960nH.A0N("ImagineVideoViewModel", "Error fetching video generation", ((KO3) interfaceC44184KsS3).A00);
                    ImagineVideoViewModel.A0A(imagineVideoViewModel3);
                    ImagineVideoRepository.A00();
                } else if (interfaceC44184KsS3 instanceof KO2) {
                    ImagineVideoRepository.A00();
                    ImagineVideoGeneration imagineVideoGeneration = (ImagineVideoGeneration) ((KO2) interfaceC44184KsS3).A00;
                    switch (imagineVideoGeneration.A02.intValue()) {
                        case 0:
                            imagineVideoViewModel3.A04.ADv(null);
                            JWO jwo = imagineVideoViewModel3.A0F;
                            ImagineVideoGeneration imagineVideoGeneration2 = imagineVideoViewModel3.A01;
                            String str = imagineVideoGeneration2 != null ? imagineVideoGeneration2.A07 : null;
                            String str2 = imagineVideoGeneration2 != null ? imagineVideoGeneration2.A03 : null;
                            String str3 = imagineVideoGeneration.A05;
                            Integer num = imagineVideoGeneration.A02;
                            String str4 = imagineVideoGeneration.A04;
                            String str5 = imagineVideoGeneration.A08;
                            ImagineVideoGeneration imagineVideoGeneration3 = new ImagineVideoGeneration(num, str3, str2, str, str4, str5, imagineVideoGeneration.A06, imagineVideoGeneration.A01, imagineVideoGeneration.A00);
                            ImagineVideoResponse.Success success = new ImagineVideoResponse.Success();
                            success.A00 = imagineVideoGeneration3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            synchronized (jwo) {
                                List list3 = jwo.A01;
                                if (list3.size() >= 10) {
                                    list3.remove(0);
                                    int i3 = jwo.A00;
                                    if (i3 > 0) {
                                        jwo.A00 = i3 - 1;
                                    }
                                }
                                list3.add(success);
                                jwo.A00 = list3.size();
                            }
                            imagineVideoViewModel3.A01 = null;
                            ImagineVideoViewModel.A0G(imagineVideoViewModel3, str3, str4);
                            C41786JnX c41786JnX = imagineVideoViewModel3.A0D;
                            ImagineVideoParams imagineVideoParams = imagineVideoViewModel3.A0G;
                            String strA00 = JH9.A00(imagineVideoParams);
                            String str6 = imagineVideoParams.A0B;
                            String str7 = imagineVideoParams.A08;
                            EnumC39911Iwu enumC39911Iwu = EnumC39911Iwu.A0E;
                            String str8 = imagineVideoGeneration.A07;
                            if (str8 == null) {
                                str8 = "";
                            }
                            c41786JnX.A05(strA00, str6, str7, ImagineVideoViewModel.A02(imagineVideoViewModel3, AbstractC165637oT.A0z(EnumC39911Iwu.A0Q, str5, C18N.A17(enumC39911Iwu, str8), C18N.A17(EnumC39911Iwu.A07, str3))), false);
                            break;
                        case 1:
                        case 2:
                        case 6:
                        case 7:
                            ImagineVideoViewModel.A0A(imagineVideoViewModel3);
                            break;
                        case 3:
                        case 4:
                        case 5:
                            long j2 = imagineVideoGeneration.A01 * 1000;
                            long j3 = imagineVideoGeneration.A00 * 1000;
                            C0WC c0wc5 = imagineVideoViewModel3.A0O;
                            do {
                                value5 = c0wc5.getValue();
                            } while (!c0wc5.AH4(value5, C42034JuE.A00(null, null, null, (C42034JuE) value5, null, null, null, null, null, Long.valueOf(j2), Long.valueOf(j3), null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -1275133956, 1919, 0L, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false)));
                        default:
                            throw C18N.A16();
                    }
                }
                return C0Es.A00;
            default:
                InterfaceC60216UDy interfaceC60216UDy = (InterfaceC60216UDy) obj;
                C0WC c0wc6 = ((C37450Hqr) this.receiver).A09;
                do {
                    value6 = c0wc6.getValue();
                    jzy = (JZY) value6;
                } while (!c0wc6.AH4(value6, JZY.A00(interfaceC60216UDy, jzy.A01, jzy.A00, jzy.A02, jzy.A03, jzy.A05)));
                return C0Es.A00;
        }
        imagineVideoViewModel.A0K(c41626JkhA02);
        return C0Es.A00;
    }
}
