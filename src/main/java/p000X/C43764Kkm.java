package p000X;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.service.model.CreatorAttribution;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.metaai.shared.litho.p129ui.feedback.FeedbackFragmentArgs;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkm */
/* loaded from: classes8.dex */
public final class C43764Kkm extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2580$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43764Kkm(Paint paint, C479229a c479229a, C38439ILk c38439ILk, int i) {
        super(0);
        this.f2580$t = i;
        if (4 - i != 0) {
            this.A01 = c479229a;
            this.A02 = c38439ILk;
            this.A00 = paint;
        } else {
            this.A00 = c479229a;
            this.A02 = c38439ILk;
            this.A01 = paint;
        }
    }

    public static C43764Kkm A00(Object obj, Object obj2, Object obj3, int i) {
        return new C43764Kkm(i, obj, obj2, obj3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0161, code lost:
    
        if (r1 != com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType.UNKNOWN) goto L439;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x023c, code lost:
    
        if (((p000X.KAA) r3).A00 == 0) goto L461;
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x026d, code lost:
    
        if (((p000X.KAA) r3).A00 == 0) goto L467;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x02ad, code lost:
    
        if (((p000X.KAA) r3).A00 == 0) goto L472;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:494:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x07cf  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws IllegalStateException {
        List list;
        boolean z;
        String strA0b;
        C42853KNy c42853KNy;
        C1GB c1gbA0P;
        Uri uriA04;
        List list2;
        InterfaceC44176KsK interfaceC44176KsK;
        C1075453g c1075453g;
        DeterministicThreadAIViewModel deterministicThreadAIViewModel;
        String str;
        int i;
        C2JG c2jg;
        Function1 function1;
        C41681s6 c41681s6;
        ImagineGeneratedMedia imagineGeneratedMedia;
        String strA0q;
        C41649Jl8 c41649Jl8;
        Application application;
        InterfaceC44260Kth interfaceC44260Kth;
        KME kme;
        Function1 function12;
        Function0 function0;
        Function0 function02;
        E8U e8u;
        C41681s6 c41681s62;
        C41744Jmp c41744Jmp;
        Function0 function0A00;
        Function0 function0A002;
        Function2 function2;
        switch (this.f2580$t) {
            case 0:
                C40963JZs c40963JZs = (C40963JZs) this.A02;
                boolean z2 = false;
                if (!c40963JZs.A09 && !c40963JZs.A0B) {
                    List<C41906JrU> list3 = (List) this.A00;
                    if (list3 != null) {
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            for (C41906JrU c41906JrU : list3) {
                                if (c41906JrU.A02 != C0RG.A00 || !c41906JrU.A03) {
                                }
                            }
                            if (list3 != null || list3.isEmpty()) {
                                z2 = true;
                            }
                        } else if (list3 != null) {
                            z2 = true;
                        }
                    } else if (!c40963JZs.A07) {
                    }
                    return C0Es.A00;
                }
                AbstractC22355AkG.A1P((C2JG) this.A01, z2);
                return C0Es.A00;
            case 1:
                CanvasCreationViewModel canvasCreationViewModel = ((C38523IOq) this.A02).A01;
                CharSequence charSequenceA01 = ((C36894Hf4) this.A01).A01();
                C24750yX.A0G(charSequenceA01, 1);
                C41789Jna.A01(canvasCreationViewModel.A02, "begin_typing", CanvasCreationViewModel.A04(canvasCreationViewModel, charSequenceA01.toString()));
                c2jg = (C2JG) this.A00;
                function1 = C43908KnI.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 2:
                C40955JZk c40955JZk = (C40955JZk) this.A00;
                if (c40955JZk == null) {
                    return C17700kr.A00;
                }
                List<C41774JnK> list4 = c40955JZk.A07;
                Object objA0n = AbstractC22352AkD.A0n(this.A01);
                C2JG c2jg2 = (C2JG) this.A02;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list4);
                for (C41774JnK c41774JnK : list4) {
                    boolean z3 = false;
                    if (objA0n != null && (list = (List) ((Map) c2jg2.A00()).get(objA0n)) != null && list.contains(c41774JnK)) {
                        z3 = true;
                    }
                    C24750yX.A0G(c41774JnK, 0);
                    String str2 = c41774JnK.A02;
                    String str3 = c41774JnK.A06;
                    String str4 = c41774JnK.A08;
                    String str5 = c41774JnK.A07;
                    String str6 = c41774JnK.A03;
                    String str7 = c41774JnK.A05;
                    String str8 = c41774JnK.A04;
                    C40342JAl c40342JAl = new C40342JAl();
                    c40342JAl.A00 = str2;
                    c40342JAl.A04 = str3;
                    c40342JAl.A07 = z3;
                    c40342JAl.A06 = str4;
                    c40342JAl.A05 = str5;
                    c40342JAl.A01 = str6;
                    c40342JAl.A03 = str7;
                    c40342JAl.A02 = str8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R.add(c40342JAl);
                }
                return arrayListA1R;
            case 3:
                C38482INb c38482INb = (C38482INb) this.A02;
                C479229a c479229a = (C479229a) this.A01;
                InterfaceC44182KsQ interfaceC44182KsQ = (InterfaceC44182KsQ) this.A00;
                Function1 function13 = c38482INb.A05;
                C09H c09hA1O = AbstractC16950jO.A1O();
                int i2 = 0;
                if (interfaceC44182KsQ instanceof C42853KNy) {
                    if (c38482INb.A07) {
                        c09hA1O.add(new C39500Iq3(0, true));
                    }
                    if (c38482INb.A06) {
                        c09hA1O.add(new C39501Iq4(1, true));
                    }
                    C42853KNy c42853KNy2 = (C42853KNy) interfaceC44182KsQ;
                    List list5 = c42853KNy2.A00.A00;
                    if (!list5.isEmpty()) {
                        C39502Iq5 c39502Iq5 = new C39502Iq5(2, true);
                        c39502Iq5.A00 = list5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c09hA1O.add(c39502Iq5);
                    }
                    List<ImagineSuggestion> list6 = c42853KNy2.A01;
                    ArrayList arrayListA1R2 = AnonymousClass177.A1R(list6);
                    for (ImagineSuggestion imagineSuggestion : list6) {
                        if (imagineSuggestion.A03 == EnumC39849Ivu.A0B) {
                            z = true;
                            strA0b = AbstractC10760Rg.A0b(AbstractC480029j.A08(c479229a, 2132026497), imagineSuggestion.A05, ' ');
                        } else {
                            z = false;
                            strA0b = imagineSuggestion.A05;
                        }
                        int size = c09hA1O.size();
                        CreatorAttribution creatorAttribution = imagineSuggestion.A02;
                        C24750yX.A0G(strA0b, 1);
                        C38484INd c38484INd = new C38484INd();
                        c38484INd.A02 = strA0b;
                        c38484INd.A00 = creatorAttribution;
                        c38484INd.A06 = z;
                        c38484INd.A05 = true;
                        c38484INd.A07 = false;
                        c38484INd.A03 = null;
                        c38484INd.A04 = null;
                        c38484INd.A01 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C39505Iq8 c39505Iq8 = new C39505Iq8(c38484INd, imagineSuggestion, size);
                        if (!AbstractC165627oS.A1Z(strA0b, function13)) {
                            c09hA1O.add(c39505Iq8);
                        }
                        arrayListA1R2.add(C0Es.A00);
                    }
                } else if (interfaceC44182KsQ instanceof KO0) {
                    do {
                        c09hA1O.add(new C39505Iq8(null, null, c09hA1O.size()));
                        i2++;
                    } while (i2 < 6);
                }
                return AbstractC16950jO.A1P(c09hA1O);
            case 4:
                C479229a c479229a2 = (C479229a) this.A00;
                Bitmap bitmapCopy = ((C38439ILk) this.A02).A01.A01;
                Paint paint = (Paint) this.A01;
                if (bitmapCopy != null && !bitmapCopy.isRecycled() && paint != null) {
                    try {
                        if (!bitmapCopy.isMutable()) {
                            bitmapCopy = bitmapCopy.copy(Bitmap.Config.ARGB_8888, true);
                        }
                        C24750yX.A0F(bitmapCopy);
                        C24750yX.A0G(bitmapCopy, 0);
                        Bitmap bitmapA02 = AbstractC36441HSw.A02(bitmapCopy, 8.0f);
                        C24750yX.A0F(bitmapA02);
                        NativeBlurFilter.iterativeBoxBlur(bitmapA02, 2, 3);
                        AbstractC36435HSq.A0S(bitmapA02).drawPaint(paint);
                        return new BitmapDrawable(AbstractC480329m.A00(c479229a2).getResources(), bitmapA02);
                    } catch (OutOfMemoryError unused) {
                    }
                }
                return null;
            case 5:
                C479229a c479229a3 = (C479229a) this.A01;
                C38439ILk c38439ILk = (C38439ILk) this.A02;
                C40318J9n c40318J9n = c38439ILk.A01;
                Bitmap bitmapCopy2 = c40318J9n.A01;
                Paint paint2 = (Paint) this.A00;
                BitmapDrawable bitmapDrawable = null;
                if (!bitmapCopy2.isRecycled() && paint2 != null) {
                    try {
                        if (!bitmapCopy2.isMutable()) {
                            bitmapCopy2 = bitmapCopy2.copy(Bitmap.Config.ARGB_8888, true);
                        }
                        AbstractC36435HSq.A0S(bitmapCopy2).drawPaint(paint2);
                        bitmapDrawable = new BitmapDrawable(AbstractC480329m.A00(c479229a3).getResources(), bitmapCopy2);
                    } catch (OutOfMemoryError unused2) {
                    }
                }
                c38439ILk.A02.invoke(c40318J9n);
                return bitmapDrawable;
            case 6:
                if (((IRN) this.A02).A03 != C0RG.A01 || !AbstractC165627oS.A1Y((C2JG) this.A00)) {
                    return null;
                }
                ((C120855mo) this.A01).A01(0, 0);
                return null;
            case 7:
            case 8:
                if (((IRN) this.A02).A01 != null) {
                    c41681s6 = ((C120955my) this.A01).A00;
                    AbstractC165607oQ.A1O(c41681s6);
                }
                return C0Es.A00;
            case 9:
                Function1 function14 = (Function1) this.A01;
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) this.A00;
                ImagineGeneratedMedia imagineGeneratedMedia2 = (ImagineGeneratedMedia) this.A02;
                String str9 = imagineGeneratedMedia2.A0C;
                String str10 = imagineGeneratedMedia2.A0D;
                KME kme2 = new KME();
                kme2.A00 = feedbackSuggestionPreviewState;
                kme2.A03 = false;
                kme2.A01 = str9;
                kme2.A02 = str10;
                function12 = function14;
                kme = kme2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function12.invoke(kme);
                return C0Es.A00;
            case 10:
                C37454Hqy c37454Hqy = ((IQ6) this.A02).A00;
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState2 = (FeedbackSuggestionPreviewState) this.A00;
                ImagineGeneratedMedia imagineGeneratedMedia3 = (ImagineGeneratedMedia) this.A01;
                String str11 = imagineGeneratedMedia3.A0C;
                String str12 = imagineGeneratedMedia3.A0D;
                KME kme3 = new KME();
                kme3.A00 = feedbackSuggestionPreviewState2;
                kme3.A03 = true;
                kme3.A01 = str11;
                kme3.A02 = str12;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c37454Hqy.A0A(kme3);
                return C0Es.A00;
            case 11:
                if (Build.VERSION.SDK_INT < 33) {
                    interfaceC44260Kth = (InterfaceC44260Kth) this.A01;
                    break;
                }
                C37457Hr2 c37457Hr2 = ((C38424IKv) this.A02).A01;
                imagineGeneratedMedia = (ImagineGeneratedMedia) this.A00;
                C24750yX.A0G(imagineGeneratedMedia, 0);
                C41805Jnw c41805Jnw = c37457Hr2.A02;
                String strA00 = C37457Hr2.A00(c37457Hr2, imagineGeneratedMedia.A09);
                boolean zA1W = C18O.A1W(imagineGeneratedMedia.A01, EnumC40013Iyc.A04);
                String str13 = imagineGeneratedMedia.A0A;
                String str14 = imagineGeneratedMedia.A0C;
                String str15 = imagineGeneratedMedia.A0D;
                String str16 = imagineGeneratedMedia.A08;
                c41805Jnw.A0C(strA00, str13, str14, str15, str16, zA1W);
                strA0q = AbstractC36439HSu.A0q(str16, str16);
                c41649Jl8 = C41649Jl8.A00;
                application = c37457Hr2.A00;
                c41649Jl8.A00(application, imagineGeneratedMedia.A00, strA0q, imagineGeneratedMedia.A0F, AbstractC10760Rg.A0Z("Imagine_", strA0q));
                return C0Es.A00;
            case 12:
                if (Build.VERSION.SDK_INT < 33) {
                    interfaceC44260Kth = (InterfaceC44260Kth) this.A01;
                    break;
                }
                C37447Hqo c37447Hqo = ((C38426IKx) this.A02).A01;
                imagineGeneratedMedia = (ImagineGeneratedMedia) this.A00;
                C24750yX.A0G(imagineGeneratedMedia, 0);
                C41805Jnw c41805Jnw2 = c37447Hqo.A02;
                boolean zA1W2 = C18O.A1W(imagineGeneratedMedia.A01, EnumC40013Iyc.A04);
                String str17 = imagineGeneratedMedia.A0A;
                String str18 = imagineGeneratedMedia.A0C;
                String str19 = imagineGeneratedMedia.A0D;
                String str20 = imagineGeneratedMedia.A08;
                c41805Jnw2.A0C("suggested", str17, str18, str19, str20, zA1W2);
                strA0q = AbstractC36439HSu.A0q(str20, str20);
                c41649Jl8 = C41649Jl8.A00;
                application = c37447Hqo.A00;
                c41649Jl8.A00(application, imagineGeneratedMedia.A00, strA0q, imagineGeneratedMedia.A0F, AbstractC10760Rg.A0Z("Imagine_", strA0q));
                return C0Es.A00;
            case 13:
            case 14:
                c41681s6 = ((C2H4) this.A01).A00;
                AbstractC165607oQ.A1O(c41681s6);
                return C0Es.A00;
            case 15:
                InterfaceC44182KsQ interfaceC44182KsQ2 = (InterfaceC44182KsQ) this.A00;
                if (!(interfaceC44182KsQ2 instanceof C42853KNy) || (c42853KNy = (C42853KNy) interfaceC44182KsQ2) == null) {
                    return C17700kr.A00;
                }
                List list7 = c42853KNy.A01;
                ArrayList arrayListA1R3 = AnonymousClass177.A1R(list7);
                int i3 = 0;
                for (Object obj : list7) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    arrayListA1R3.add(new C39505Iq8(null, (ImagineSuggestion) obj, i3));
                    i3 = i4;
                }
                return arrayListA1R3;
            case 16:
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A00;
                C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
                Integer num2 = C0RG.A01;
                C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
                C38483INc c38483INc = (C38483INc) this.A02;
                C479229a c479229a4 = (C479229a) this.A01;
                Drawable drawable = (Drawable) this.A00;
                C41681s6 c41681s63 = c479229a4.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s63);
                List list8 = c38483INc.A04;
                if (((ImagineSuggestion) AbstractC12100Xa.A0U(list8)).A00 == EnumC39826IvX.A04) {
                    List list9 = c38483INc.A04;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = list9.iterator();
                    while (it.hasNext()) {
                        String str21 = ((ImagineSuggestion) it.next()).A07;
                        if (str21 != null && (uriA04 = C0C4.A04(str21)) != null) {
                            arrayListA0t.add(uriA04);
                        }
                    }
                    if (c38483INc.A06) {
                        boolean z4 = arrayListA0t.size() > 1;
                        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0);
                        INT r13 = new INT();
                        r13.A05 = arrayListA0t;
                        r13.A04 = "SpotlightMediaItemComponent";
                        r13.A02 = drawable;
                        r13.A06 = z4;
                        r13.A00 = 1750;
                        r13.A01 = 2500;
                        r13.A03 = c29xA0Q;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c1gbA0P = r13;
                    }
                } else {
                    ImagineSuggestion imagineSuggestion2 = (ImagineSuggestion) AbstractC12100Xa.A0U(list8);
                    String str22 = imagineSuggestion2.A07;
                    c1gbA0P = str22 == null ? AbstractC22352AkD.A0P() : new IQV(null, AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), null, null, str22, imagineSuggestion2.A06, null, 0L, true, true);
                }
                c2h4A0V.A00(c1gbA0P);
                ImagineSuggestion imagineSuggestion3 = (ImagineSuggestion) AbstractC12100Xa.A0U(c38483INc.A04);
                String str23 = c38483INc.A02;
                if (str23 == null) {
                    str23 = imagineSuggestion3.A05;
                }
                String strA08 = AbstractC480029j.A08(c2h4A0V, imagineSuggestion3.A03 == EnumC39849Ivu.A0A ? 2132026719 : 2132026718);
                AnonymousClass271 anonymousClass271A0J = null;
                if (!AbstractC18130li.A0Q(str23)) {
                    C29X c29xA0O = AbstractC165637oT.A0O(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), num2, 0.0d, 1);
                    C41681s6 c41681s64 = c2h4A0V.A00;
                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s64);
                    CreatorAttribution creatorAttribution2 = imagineSuggestion3.A02;
                    boolean z5 = !c38483INc.A07;
                    String str24 = c38483INc.A03;
                    C24750yX.A0G(str23, 1);
                    C38484INd c38484INd2 = new C38484INd();
                    c38484INd2.A02 = str23;
                    c38484INd2.A00 = creatorAttribution2;
                    c38484INd2.A06 = true;
                    c38484INd2.A05 = z5;
                    c38484INd2.A07 = true;
                    c38484INd2.A03 = str24;
                    c38484INd2.A04 = strA08;
                    c38484INd2.A01 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass271A0J = AbstractC165617oR.A0J(c38484INd2, c41681s64, c2h4A0V2, c29xA0O);
                }
                return AbstractC165617oR.A0J(anonymousClass271A0J, c41681s63, c2h4A0V, c29xA00);
            case 17:
                if (Build.VERSION.SDK_INT < 33) {
                    interfaceC44260Kth = (InterfaceC44260Kth) this.A01;
                    break;
                }
                Function1 function15 = ((IPX) this.A02).A02;
                ImagineGeneratedMedia imagineGeneratedMedia4 = (ImagineGeneratedMedia) this.A00;
                C24750yX.A0G(imagineGeneratedMedia4, 1);
                C42823KMu c42823KMu = new C42823KMu();
                c42823KMu.A00 = imagineGeneratedMedia4;
                function12 = function15;
                kme = c42823KMu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function12.invoke(kme);
                return C0Es.A00;
            case 18:
                if (Build.VERSION.SDK_INT < 33) {
                    interfaceC44260Kth = (InterfaceC44260Kth) this.A01;
                    if (((KAA) interfaceC44260Kth).A00 != 0) {
                        interfaceC44260Kth.requestPermission();
                    }
                    return C0Es.A00;
                }
                ((C38558IPz) this.A02).A05.invoke(this.A00);
                return C0Es.A00;
            case 19:
                if (AnonymousClass001.A1P(((KAA) ((InterfaceC44260Kth) this.A01)).A00, 0)) {
                    KNV knv = (KNV) this.A00;
                    if ((knv != null ? knv.A00 : null) instanceof KNH) {
                        ((IPA) this.A02).A02.A08(C39558Iqz.A00);
                        return null;
                    }
                }
                return null;
            case 20:
                if (AnonymousClass001.A1P(((KAA) ((InterfaceC44260Kth) this.A01)).A00, 0)) {
                    KNV knv2 = (KNV) this.A00;
                    if ((knv2 != null ? knv2.A00 : null) instanceof KNH) {
                        throw AbstractC36436HSr.A0o();
                    }
                }
                return null;
            case 21:
                if (!AbstractC165627oS.A1Y((C2JG) this.A00) || !(this.A01 instanceof C42829KNa)) {
                    return null;
                }
                interfaceC44176KsK = KNR.A00;
                new C39548Iqp(interfaceC44176KsK);
                throw AnonymousClass001.A0R("handleMEmuOnboardingAction");
            case 22:
                if (!AbstractC165627oS.A1Y((C2JG) this.A00) || (list2 = (List) this.A01) == null) {
                    return null;
                }
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (!(it2.next() instanceof KNB)) {
                            return null;
                        }
                    }
                }
                interfaceC44176KsK = KNP.A00;
                new C39548Iqp(interfaceC44176KsK);
                throw AnonymousClass001.A0R("handleMEmuOnboardingAction");
            case 23:
                C38498INr c38498INr = (C38498INr) this.A02;
                C36894Hf4 c36894Hf4 = c38498INr.A02;
                CharSequence charSequenceA012 = c36894Hf4.A01();
                c36894Hf4.A03();
                ((C2JG) this.A00).A05(C43936Knk.A00);
                if (!AbstractC18140lj.A0a(charSequenceA012, (CharSequence) AbstractC22352AkD.A0n(this.A01)) && (function0 = c38498INr.A05) != null) {
                    function0.invoke();
                }
                c38498INr.A09.invoke(charSequenceA012);
                return C0Es.A00;
            case 24:
                C2JG c2jg3 = (C2JG) this.A01;
                C38498INr c38498INr2 = (C38498INr) this.A02;
                c2jg3.A05(C43986Kod.A00(c38498INr2, 5));
                ((C2JG) this.A00).A05(C43937Knl.A00);
                function02 = c38498INr2.A06;
                function02.invoke();
                return C0Es.A00;
            case 25:
                ((C2JG) this.A00).A05(C43938Knm.A00);
                ((C38498INr) this.A02).A07.invoke();
                c2jg = (C2JG) this.A01;
                function1 = C43939Knn.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 26:
                Function1 function16 = (Function1) this.A00;
                J9T j9t = (J9T) this.A01;
                function16.invoke(j9t);
                View viewA04 = ((C2H4) this.A02).A00.A04(j9t.A00);
                if (viewA04 != null) {
                    viewA04.performHapticFeedback(1);
                }
                return C0Es.A00;
            case 27:
                C38476IMv c38476IMv = (C38476IMv) this.A02;
                InterfaceC30055E6s interfaceC30055E6s = (InterfaceC30055E6s) this.A00;
                if (!(interfaceC30055E6s instanceof C25806CDs)) {
                    if (interfaceC30055E6s instanceof EC6) {
                        ErrorType errorTypeAmm = ((EC6) interfaceC30055E6s).Amm();
                        if (errorTypeAmm != ErrorType.INTERNAL_UNRECOVERABLE) {
                            break;
                        }
                        function02 = c38476IMv.A04;
                    } else {
                        if (!(interfaceC30055E6s instanceof EC4)) {
                            if (interfaceC30055E6s != null) {
                                if ((interfaceC30055E6s instanceof EC3) && (e8u = (E8U) interfaceC30055E6s) != null) {
                                    e8u.DG2();
                                }
                                function02 = c38476IMv.A02;
                            } else {
                                function02 = c38476IMv.A04;
                            }
                        }
                        c38476IMv.A00.A02(false);
                    }
                    return C0Es.A00;
                }
                function02 = c38476IMv.A03;
                function02.invoke();
                return C0Es.A00;
            case 28:
                c41681s62 = (C41681s6) this.A01;
                c41744Jmp = (C41744Jmp) this.A00;
                Object obj2 = this.A02;
                function0A00 = C43744KkS.A00(obj2, 18);
                function0A002 = C43744KkS.A00(obj2, 19);
                AbstractC36487HVf.A01(c41681s62, c41744Jmp, function0A00, function0A002, null, C29654Dw9.A00, 0, 0, 8388659);
                return C0Es.A00;
            case 29:
                if (!AbstractC165627oS.A1Y((C2JG) this.A00)) {
                    return null;
                }
                IRR irr = (IRR) this.A02;
                long j = IRR.A05;
                if (!irr.A04) {
                    return null;
                }
                c1075453g = (C1075453g) this.A01;
                if (AbstractC22360AkL.A1X(c1075453g)) {
                    return null;
                }
                deterministicThreadAIViewModel = irr.A01;
                str = ((C41755Jn0) deterministicThreadAIViewModel.A05.getValue()).A02;
                if (str != null && !deterministicThreadAIViewModel.A07) {
                    C40933JYn c40933JYn = deterministicThreadAIViewModel.A02.A00;
                    c40933JYn.A02(str);
                    c40933JYn.A03(str);
                    deterministicThreadAIViewModel.A07 = true;
                }
                c1075453g.A00();
                return null;
            case 30:
                if (!AbstractC165627oS.A1Y((C2JG) this.A00)) {
                    return null;
                }
                C38536IPd c38536IPd = (C38536IPd) this.A02;
                long j2 = C38536IPd.A05;
                if (!c38536IPd.A04) {
                    return null;
                }
                c1075453g = (C1075453g) this.A01;
                if (AbstractC22360AkL.A1X(c1075453g)) {
                    return null;
                }
                deterministicThreadAIViewModel = c38536IPd.A01;
                str = ((C41755Jn0) deterministicThreadAIViewModel.A05.getValue()).A02;
                if (str != null) {
                    C40933JYn c40933JYn2 = deterministicThreadAIViewModel.A02.A00;
                    c40933JYn2.A02(str);
                    c40933JYn2.A03(str);
                    deterministicThreadAIViewModel.A07 = true;
                    break;
                }
                c1075453g.A00();
                return null;
            case 31:
                C41691Jls c41691Jls = (C41691Jls) this.A02;
                Context context = (Context) this.A00;
                C159967ef c159967ef = (C159967ef) ((InterfaceC44494Kxb) this.A01);
                AnonymousClass473 anonymousClass473 = c41691Jls.A00;
                Integer num3 = c159967ef.A00;
                Integer num4 = C0RG.A00;
                if (num3 == num4) {
                    List list10 = c159967ef.A02;
                    String strA0e = C18O.A0e();
                    String strA0e2 = C18O.A0e();
                    C18Q.A0W(strA0e, strA0e2, num4);
                    JAB jab = new JAB();
                    jab.A01 = strA0e;
                    jab.A02 = strA0e2;
                    jab.A00 = num4;
                    jab.A03 = list10;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C39670Isy c39670Isy = new C39670Isy(anonymousClass473, jab, null);
                    KOK kok = new KOK(5);
                    C24750yX.A0G(context, 0);
                    AbstractC41147Jcw.A01(context, null, null, kok, c39670Isy, "ARTIFACT_IMPLEMENTATION", false);
                }
                return C0Es.A00;
            case 32:
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c41681s62 = (C41681s6) this.A01;
                c41744Jmp = (C41744Jmp) this.A00;
                Object obj3 = this.A02;
                function0A00 = C43762Kkk.A01(obj3, 1);
                function0A002 = C43762Kkk.A01(obj3, 2);
                AbstractC36487HVf.A01(c41681s62, c41744Jmp, function0A00, function0A002, null, C29654Dw9.A00, 0, 0, 8388659);
                return C0Es.A00;
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            default:
                C41775JnL c41775JnL = (C41775JnL) this.A02;
                if (c41775JnL.A08 && (function2 = c41775JnL.A07) != null) {
                    function2.invoke(this.A01, this.A00);
                }
                return C0Es.A00;
            case 36:
                C479229a c479229a5 = (C479229a) this.A01;
                C42023Ju0 c42023Ju0 = (C42023Ju0) this.A00;
                ILA ila = (ILA) this.A02;
                C41681s6 c41681s65 = c479229a5.A06;
                return AbstractC165617oR.A0H(new IOZ(c42023Ju0, ila.A00), c41681s65, AbstractC165627oS.A0V(c41681s65));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Context context2 = ((C479229a) this.A01).A06.A0C;
                IRO iro = (IRO) this.A02;
                Integer num5 = IRO.A07;
                return new C39596Irm(context2, (Function0) this.A00, iro.A05).A00();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A01;
                C40332JAb c40332JAb = (C40332JAb) this.A00;
                Object obj4 = this.A02;
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6AgU);
                EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
                EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
                String str25 = c40332JAb.A05;
                if (str25 == null) {
                    str25 = "";
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
                C39687ItF c39687ItF = C39687ItF.A00;
                c2h4A0V3.A00(new IQY(truncateAt, null, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, str25, null, null, null, 1, 1, false));
                EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A02;
                String str26 = c40332JAb.A04;
                String str27 = str26 != null ? str26 : "";
                C29Y c29y2 = C29X.A02;
                long jA0B = AbstractC165627oS.A0B();
                Integer num6 = C0RG.A0A;
                c2h4A0V3.A00(new IQY(truncateAt, C61682qx.A00(null, num6, 0, jA0B), enumC65342xb, null, enumC40033Iyx, enumC40028Iys2, c39687ItF, str27, null, null, null, 2, 2, false));
                C41681s6 c41681s66 = c2h4A0V3.A00;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s66);
                String strA082 = AbstractC480029j.A08(c2h4A0V4, 2132026662);
                Integer num7 = C0RG.A00;
                Integer num8 = C0RG.A01;
                EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2q;
                EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A3f;
                C29X c29xA002 = new C29X(null, null).A00(C61682qx.A00(null, num6, 0, jA0B));
                C43764Kkm c43764KkmA00 = A00(c40332JAb, c41681s66, obj4, 39);
                Integer numA0n = AbstractC36436HSr.A0n();
                AbstractC22359AkK.A1H(new C38563IQe(c29xA002, null, enumC40033Iyx2, enumC40033Iyx, enumC40033Iyx3, null, enumC40028Iys, strA082, num7, num7, num8, numA0n, numA0n, c43764KkmA00, true), c41681s66, c2h4A0V4, c2h4A0V3);
                return C2H5.A03(c41681s6AgU, c2h4A0V3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Context contextA00 = C41681s6.A00((C41681s6) this.A00);
                C40332JAb c40332JAb2 = (C40332JAb) this.A01;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(ECE.A00(161));
                sbA0k.append(c40332JAb2.A05);
                sbA0k.append('@');
                sbA0k.append(c40332JAb2.A02);
                sbA0k.append(',');
                Uri uriA0H = AbstractC93734aB.A0H(AnonymousClass001.A0b(c40332JAb2.A03, sbA0k));
                C24750yX.A0C(uriA0H);
                Intent intentA0D = AbstractC93734aB.A0D(uriA0H);
                intentA0D.setPackage("com.google.android.apps.maps");
                if (intentA0D.resolveActivity(contextA00.getPackageManager()) != null) {
                    contextA00.startActivity(intentA0D, null);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AbstractC22361AkM.A1K((C1075453g) this.A01);
                AbstractC22361AkM.A1K((C1075453g) this.A00);
                ((C1075453g) this.A02).A01(C18N.A0g());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC22352AkD.A1P(AbstractC22352AkD.A0n(this.A00));
                C24750yX.A0G(null, 0);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                FeedbackFragmentArgs feedbackFragmentArgs = (FeedbackFragmentArgs) this.A00;
                if (feedbackFragmentArgs.A03.intValue() == 0) {
                    List list11 = feedbackFragmentArgs.A04;
                    FeedbackSuggestionPreviewState feedbackSuggestionPreviewState3 = feedbackFragmentArgs.A01;
                    Integer num9 = feedbackFragmentArgs.A02;
                    C29Y c29y3 = C29X.A02;
                    InterfaceC44637Kzw interfaceC44637Kzw = (InterfaceC44637Kzw) this.A01;
                    EnumC40033Iyx enumC40033Iyx4 = EnumC40033Iyx.A1i;
                    EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
                    Fragment fragment = (Fragment) this.A02;
                    return new IQ9(AbstractC165637oT.A0V(C0RG.A00, new C480229l(interfaceC44637Kzw.AGo(enumC40033Iyx4, enumC39955Ixc.A00(fragment.requireContext()))), 2), feedbackSuggestionPreviewState3, num9, list11, C43765Kkn.A03(fragment, 18), C43765Kkn.A03(fragment, 19), new C36488HVg(fragment, 6), false);
                }
                Object obj5 = this.A02;
                C43984Kob c43984KobA00 = C43984Kob.A00(obj5, 35);
                C43984Kob c43984KobA002 = C43984Kob.A00(obj5, 36);
                C29Y c29y4 = C29X.A02;
                C18O.A1O(c43984KobA002, 3, c29y4);
                C38548IPp c38548IPp = new C38548IPp();
                c38548IPp.A01 = null;
                c38548IPp.A04 = c43984KobA00;
                c38548IPp.A03 = c43984KobA002;
                c38548IPp.A02 = null;
                c38548IPp.A00 = c29y4;
                c38548IPp.A05 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38548IPp;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C38494INn c38494INn = (C38494INn) this.A02;
                if (c38494INn.A09 && AbstractC165627oS.A1Y((C2JG) this.A00) && (i = c38494INn.A00) >= 0 && i < c38494INn.A04.size()) {
                    ((C120855mo) this.A01).A01(i, 0);
                }
                return C43742KkQ.A00(10);
            case 44:
                return new C37557Hsq(3, this.A00, this.A01, this.A02);
            case 45:
                C23154Ay6 c23154Ay6 = ((IRK) this.A02).A03;
                AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C43336Kdd(((C22606AoP) this.A00).A03, c23154Ay6, this.A01, (InterfaceC09350Kg) null, 12), AbstractC36435HSq.A1O(c23154Ay6), 2);
                return C0Es.A00;
            case 46:
                switch (((CKS) this.A01).ordinal()) {
                    case 0:
                    case 1:
                        C24660BjN c24660BjN = (C24660BjN) this.A02;
                        return new C38528IOv(c24660BjN.A00, c24660BjN.A02, c24660BjN.A03);
                    case 2:
                    case 3:
                    case 7:
                    case 8:
                        C41681s6 c41681s67 = ((C479229a) this.A00).A06;
                        return C2H5.A0T(c41681s67, AbstractC165627oS.A0V(c41681s67));
                    case 4:
                    case 5:
                    case 6:
                        C23146Axx c23146Axx = ((C24660BjN) this.A02).A05;
                        C24750yX.A0G(c23146Axx, 1);
                        IOO ioo = new IOO();
                        ioo.A00 = c23146Axx;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return ioo;
                    default:
                        throw C18N.A16();
                }
            case 47:
                List list12 = ((C27631Cyx) this.A01).A01;
                if (list12 != null && !list12.isEmpty()) {
                    C23146Axx c23146Axx2 = ((IOO) this.A02).A00;
                    CZI czi = (CZI) list12.get(AnonymousClass001.A01(((C45441zC) this.A00).A00));
                    if (czi != null) {
                        c23146Axx2.A04 = czi;
                        if (!c23146Axx2.A07.getAndSet(true)) {
                            C23146Axx.A00(c23146Axx2);
                            if (AnonymousClass001.A1U(c23146Axx2.A0A.getValue())) {
                                c23146Axx2.A02.postDelayed(c23146Axx2.A05, 200L);
                            }
                        }
                    }
                }
                return AbstractC22352AkD.A0K(AbstractC36435HSq.A1N(this.A02, 33));
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new C41715JmL(((AbstractC41978Jt9) this.A02).A08(), (Context) this.A00, (AnonymousClass473) this.A01);
            case 49:
                c41681s62 = ((C2H4) this.A01).A00;
                c41744Jmp = (C41744Jmp) this.A00;
                C38477IMw c38477IMw = (C38477IMw) this.A02;
                function0A00 = c38477IMw.A02;
                function0A002 = c38477IMw.A01;
                AbstractC36487HVf.A01(c41681s62, c41744Jmp, function0A00, function0A002, null, C29654Dw9.A00, 0, 0, 8388659);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43764Kkm(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f2580$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = obj3;
    }
}
