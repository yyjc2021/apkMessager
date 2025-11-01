package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.dsp.core.ColorData;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Isk */
/* loaded from: classes8.dex */
public final class C39656Isk extends AbstractC41978Jt9 implements InterfaceC44393Kvw {
    public int A00;
    public C09a A01;
    public EnumC39955Ixc A02;
    public J66 A03;
    public C40846JUy A04;
    public C41782JnS A05;
    public C41805Jnw A06;
    public C41854JqZ A07;
    public C42000JtW A08;
    public JPA A09;
    public C37455Hqz A0A;
    public C37454Hqy A0B;
    public ImagineCreateParams A0C;
    public ImagineEditParams A0D;
    public C39012Iek A0E;
    public C42023Ju0 A0F;
    public C37465HrF A0G;
    public JTa A0H;
    public InterfaceC44803L6i A0I;
    public Integer A0J;
    public Function1 A0K;
    public Function1 A0L;
    public Function1 A0M;
    public InterfaceC880948m A0N;
    public InterfaceC880948m A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;

    public static final void A00(EnumC39807IvE enumC39807IvE, C39656Isk c39656Isk, String str) {
        View viewA00;
        if (!C41969Jsg.A03(c39656Isk) || (viewA00 = C41969Jsg.A01(c39656Isk.A09()).A00.A00()) == null) {
            return;
        }
        new C40846JUy().A00(null, viewA00, new C22481AmL(str, enumC39807IvE, 45));
    }

    public static final void A01(C39656Isk c39656Isk) {
        C42000JtW c42000JtW = c39656Isk.A08;
        C42000JtW.A00(c42000JtW).markerStart(325715839);
        C42000JtW.A00(c42000JtW).markerPoint(325715839, "query_begin");
        C42000JtW.A01(c42000JtW, "entry_point", c42000JtW.A02);
        C42000JtW.A01(c42000JtW, "surface_session_id", c42000JtW.A04);
        C42000JtW.A01(c42000JtW, "bottom_sheet_session_id", c42000JtW.A01);
        C37455Hqz c37455Hqz = c39656Isk.A0A;
        if (c37455Hqz == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        A02(c39656Isk, c37455Hqz.A0B);
        if (c39656Isk.A0E == null) {
            C39012Iek c39012Iek = new C39012Iek(new C43346Kdu(c39656Isk, 6));
            c39656Isk.A0E = c39012Iek;
            C23940wd.A04(((AbstractC41978Jt9) c39656Isk).A00, c39012Iek);
        }
        EnumC36980HgU enumC36980HgU = C41969Jsg.A03(c39656Isk) ? EnumC36980HgU.A03 : null;
        EnumC39955Ixc enumC39955Ixc = c39656Isk.A02;
        int i = c39656Isk.A00;
        Integer num = c39656Isk.A0J;
        boolean z = c39656Isk.A0P;
        C41781JnR c41781JnR = new C41781JnR(enumC36980HgU, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new LES(null, false, false), enumC39955Ixc, num, C43750KkY.A00(c39656Isk, 10), i, true, false, z);
        if (C41969Jsg.A03(c39656Isk)) {
            c39656Isk.A0E(new C43331KdY(c39656Isk, c41781JnR, null, 22));
        } else {
            AbstractC41978Jt9.A07(null, c39656Isk, c41781JnR, "ImagineCreationFlow", AbstractC36435HSq.A1L(c39656Isk, 23));
        }
        JPA jpa = c39656Isk.A09;
        C39521IqO c39521IqO = C39521IqO.A00;
        C24750yX.A0G(c39521IqO, 0);
        if (c39521IqO.equals(C39522IqP.A00)) {
            return;
        }
        jpa.A00.addLast(c39521IqO);
    }

    public static final void A02(C39656Isk c39656Isk, AbstractC40253J6q abstractC40253J6q) {
        C42023Ju0 c42023Ju0A00;
        Object objA0S = c39656Isk.A09.A00.A0S();
        if (objA0S == null || (objA0S instanceof C39521IqO)) {
            C37455Hqz c37455Hqz = c39656Isk.A0A;
            if (c37455Hqz != null) {
                C41775JnL c41775JnLA00 = (!c37455Hqz.A0g || c37455Hqz.A08.A00 == EnumC39782Iup.A03 || !(abstractC40253J6q instanceof C39508IqB) || (((C39508IqB) abstractC40253J6q).A00 instanceof C42854KNz)) ? null : C41775JnL.A00(EnumC40032Iyw.A27, null, C0RG.A00, C18N.A0t(((AbstractC41978Jt9) c39656Isk).A00, 2132026504), C36628Had.A00(c39656Isk, 24));
                C37455Hqz c37455Hqz2 = c39656Isk.A0A;
                if (c37455Hqz2 != null) {
                    boolean z = (c37455Hqz2.A0B instanceof C39509IqC) && (c37455Hqz2.A0D.A0O || !(c37455Hqz2.A0N.A0S() instanceof C39509IqC));
                    AbstractC40253J6q abstractC40253J6q2 = c37455Hqz2.A0B;
                    C41778JnO c41778JnO = (z || (abstractC40253J6q2 instanceof C39512IqF) || (abstractC40253J6q2 instanceof C39510IqD) || C18O.A1W(c37455Hqz2.A0E, ImagineFeature.A07)) ? new C41778JnO(EnumC40032Iyw.A0k, EnumC40032Iyw.A0m, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43991Kom.A01(c39656Isk, 42), 2132026531) : null;
                    boolean zContains = AbstractC16250gj.A1H(ImagineSource.A0n, ImagineSource.A0N).contains(c39656Isk.A0C.A06);
                    C42023Ju0 c42023Ju0 = c39656Isk.A0F;
                    if (zContains) {
                        c42023Ju0A00 = C42023Ju0.A00(null, null, c42023Ju0, c41778JnO, null, C18N.A0t(((AbstractC41978Jt9) c39656Isk).A00, 2132026499), c41775JnLA00 != null ? C24750yX.A07(c41775JnLA00) : C17700kr.A00, 16776746, AbstractC165617oR.A03(), false, false, true, false);
                    } else {
                        c42023Ju0A00 = C42023Ju0.A00(null, null, c42023Ju0, c41778JnO, null, null, c41775JnLA00 != null ? C24750yX.A07(c41775JnLA00) : C17700kr.A00, 16776767, 0L, false, false, true, false);
                    }
                    c39656Isk.A0C(c42023Ju0A00);
                    return;
                }
            }
            C24750yX.A0O("viewModel");
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x031e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C39656Isk c39656Isk, AbstractC40110J0z abstractC40110J0z) {
        C0FN c0fn;
        boolean zBooleanValue;
        Object value;
        float fA00;
        ImagineGeneratedMedia imagineGeneratedMedia;
        String str;
        boolean z;
        boolean z2;
        AbstractC40109J0y abstractC40109J0y;
        InterfaceC44169KsD interfaceC44169KsD;
        InterfaceC44170KsE interfaceC44170KsE;
        boolean z3;
        boolean z4;
        List list;
        String str2;
        if (abstractC40110J0z instanceof C39521IqO) {
            A01(c39656Isk);
        } else {
            if (!(abstractC40110J0z instanceof C39520IqN)) {
                if (abstractC40110J0z instanceof C39515IqI) {
                    C41854JqZ c41854JqZ = c39656Isk.A07;
                    c41854JqZ.A01.flowEndSuccess(c41854JqZ.A00);
                    c41854JqZ.A00 = 0L;
                    if (c39656Isk.A0C.A0b) {
                        C41969Jsg.A01(c39656Isk.A09()).A03(C43751KkZ.A00(abstractC40110J0z, c39656Isk, 41));
                    } else {
                        Function1 function1 = c39656Isk.A0M;
                        JYZ jyz = ((C39515IqI) abstractC40110J0z).A00;
                        if (jyz == null) {
                            throw AnonymousClass001.A0O();
                        }
                        JV2.A01(function1, jyz);
                    }
                } else if (abstractC40110J0z instanceof C39517IqK) {
                    InterfaceC880948m interfaceC880948m = c39656Isk.A0N;
                    boolean zBV1 = interfaceC880948m != null ? interfaceC880948m.BV1() : false;
                    AbstractC41978Jt9.A06(null, c39656Isk, new C41781JnR(EnumC36980HgU.A04, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new C49952O5p(1.0f, false), c39656Isk.A02, c39656Isk.A0J, null, c39656Isk.A00, true, false, c39656Isk.A0P), "ImagineMoreBottomSheet", new C22400Al0(35, c39656Isk, abstractC40110J0z, zBV1));
                } else if (abstractC40110J0z instanceof C39519IqM) {
                    C49952O5p c49952O5p = new C49952O5p(1.0f, false);
                    AbstractC41978Jt9.A06(null, c39656Isk, new C41781JnR(EnumC36980HgU.A04, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, c49952O5p, c39656Isk.A02, c39656Isk.A0J, C43750KkY.A00(c39656Isk, 11), c39656Isk.A00, true, false, c39656Isk.A0P), "ImagineBadOptionsFeedbackBottomSheetFlow", C36646Hav.A00(c39656Isk, abstractC40110J0z, 49));
                } else if (abstractC40110J0z instanceof C39516IqJ) {
                    A04(c39656Isk, ((C39516IqJ) abstractC40110J0z).A00, false, false);
                } else if (abstractC40110J0z instanceof C39524IqR) {
                    C39524IqR c39524IqR = (C39524IqR) abstractC40110J0z;
                    if (c39656Isk.A0E == null) {
                        C39012Iek c39012Iek = new C39012Iek(new C43346Kdu(c39656Isk, 6));
                        c39656Isk.A0E = c39012Iek;
                        C23940wd.A04(((AbstractC41978Jt9) c39656Isk).A00, c39012Iek);
                    }
                    MediaEditParams mediaEditParams = c39524IqR.A00;
                    C37454Hqy c37454Hqy = c39656Isk.A0B;
                    if (c37454Hqy == null) {
                        str2 = "editViewModel";
                    } else {
                        c37454Hqy.A06 = mediaEditParams;
                        JT5 jt5 = c37454Hqy.A01;
                        if (jt5 != null) {
                            JT5.A00(jt5, "edit_modal_impression");
                            if (TIM.A00(jt5.A02.A03) == EnumC56836SXz.A0y) {
                                JT5.A00(jt5, "unknown_imagine_source");
                            }
                        }
                        if (c37454Hqy.A01 == null) {
                            c37454Hqy.A01 = AbstractC41937Js4.A02(C37454Hqy.A01(c37454Hqy), c37454Hqy.A00, c37454Hqy.A05);
                        }
                        if (mediaEditParams != null) {
                            C0WC c0wc = c37454Hqy.A0E;
                            do {
                                value = c0wc.getValue();
                                C39513IqG c39513IqG = (C39513IqG) value;
                                fA00 = C37454Hqy.A00(c37454Hqy);
                                imagineGeneratedMedia = c39513IqG.A04;
                                str = c39513IqG.A05;
                                z = c39513IqG.A09;
                                z2 = c39513IqG.A08;
                                abstractC40109J0y = c39513IqG.A02;
                                interfaceC44169KsD = c39513IqG.A01;
                                interfaceC44170KsE = c39513IqG.A03;
                                z3 = c39513IqG.A07;
                                z4 = c39513IqG.A0A;
                                list = c39513IqG.A06;
                                C18P.A1K(abstractC40109J0y, interfaceC44169KsD);
                            } while (!c0wc.AH4(value, new C39513IqG(interfaceC44169KsD, abstractC40109J0y, interfaceC44170KsE, imagineGeneratedMedia, str, list, fA00, z, z2, z3, z4)));
                            ImagineEditRepository imagineEditRepository = c37454Hqy.A03;
                            if (((C41740Jml) imagineEditRepository.A0B.getValue()).A01.isEmpty()) {
                                String str3 = mediaEditParams.A07;
                                String str4 = mediaEditParams.A06;
                                String str5 = mediaEditParams.A08;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                String str6 = mediaEditParams.A0B;
                                String str7 = mediaEditParams.A0A;
                                EnumC39826IvX enumC39826IvX = EnumC39826IvX.A04;
                                MediaEditParams mediaEditParams2 = c37454Hqy.A06;
                                if (mediaEditParams2 != null) {
                                    Integer num = mediaEditParams2.A05;
                                    Integer num2 = mediaEditParams2.A04;
                                    C03R c03rA17 = (num == null || num2 == null) ? c37454Hqy.A05.A01 == ImageAspectRatio.A03 ? ImagineNetworkService.A0B : ImagineNetworkService.A0A : C18N.A17(num, num2);
                                    imagineEditRepository.A0D(new C41762Jn7(null, new ImagineGeneratedMedia(enumC39826IvX, EnumC40013Iyc.A02, null, mediaEditParams.A00, null, null, str3, str4, str5, null, str6, str7, null, null, null, null, null, mediaEditParams.A09, AnonymousClass001.A0t(), c03rA17, false, false), null, null, false, false), null);
                                }
                            }
                            Boolean bool = mediaEditParams.A01;
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                ImagineEditParams imagineEditParams = c39656Isk.A0D;
                                MediaEditParams mediaEditParams3 = imagineEditParams.A04;
                                zBooleanValue = true;
                                if ((mediaEditParams3 != null ? mediaEditParams3.A02 : C0RG.A0C).intValue() == 0) {
                                    zBooleanValue = imagineEditParams.A0E;
                                } else if (imagineEditParams.A0E) {
                                    C24750yX.A0G(((AbstractC41978Jt9) c39656Isk).A01, 0);
                                    C1BN.A0A();
                                    if (!C18N.A1X(C1CO.A08(), 36324217754506635L)) {
                                        zBooleanValue = false;
                                    }
                                }
                            }
                            EnumC39955Ixc enumC39955Ixc = c39656Isk.A02;
                            EnumC36980HgU enumC36980HgU = EnumC36980HgU.A03;
                            int i = c39656Isk.A00;
                            AbstractC41978Jt9.A06(null, c39656Isk, new C41781JnR(enumC36980HgU, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new LES(null, false, false), enumC39955Ixc, c39656Isk.A0J, C43751KkZ.A00(mediaEditParams, c39656Isk, 42), i, true, false, c39656Isk.A0P), "ImagineEditFlow", new C22400Al0(33, c39656Isk, c39524IqR, zBooleanValue));
                        }
                    }
                } else if (abstractC40110J0z instanceof C39518IqL) {
                    C39518IqL c39518IqL = (C39518IqL) abstractC40110J0z;
                    String str8 = c39518IqL.A02;
                    int i2 = c39518IqL.A00;
                    int i3 = c39518IqL.A01;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("");
                    sbA0k.append("://imagine_video?videoUri=");
                    sbA0k.append(str8);
                    sbA0k.append("&entrypoint=");
                    ImagineCreateParams imagineCreateParams = c39656Isk.A0C;
                    ImagineSource imagineSource = imagineCreateParams.A06;
                    sbA0k.append(imagineSource);
                    sbA0k.append("&surfaceSessionId=");
                    String str9 = imagineCreateParams.A0M;
                    String strA0e = AnonymousClass001.A0e(str9, sbA0k);
                    Intent intent = new Intent();
                    Context context = ((AbstractC41978Jt9) c39656Isk).A00;
                    intent.setComponent(new ComponentName(context.getPackageName(), ""));
                    AbstractC36436HSr.A12(intent, strA0e);
                    intent.putExtra("mediaUrl", str8);
                    intent.putExtra("mediaHeight", i2);
                    intent.putExtra("mediaWidth", i3);
                    intent.putExtra("entrypoint", String.valueOf(imagineSource));
                    intent.putExtra("surfaceSessionId", str9);
                    Bundle bundleA0G = C18N.A0G();
                    JGS.A00(bundleA0G, ((AbstractC41978Jt9) c39656Isk).A01);
                    intent.putExtra("", bundleA0G);
                    C09a c09aA00 = C09a.A00();
                    synchronized (c09aA00) {
                        c0fn = c09aA00.A01;
                        if (c0fn == null) {
                            C0FI c0fi = c09aA00.A09;
                            if (c0fi == null) {
                                WeakReference weakReference = C0FI.A00;
                                c0fi = new C0FI(C23940wd.A0A, C23940wd.A09, C0FI.A00(), C0RG.A00);
                                c09aA00.A09 = c0fi;
                            }
                            c0fn = new C0FN(c0fi, null, ((C23940wd) c09aA00).A05, ((C23940wd) c09aA00).A06);
                            c09aA00.A01 = c0fn;
                        }
                    }
                    c0fn.A0B(context, intent);
                } else if (abstractC40110J0z instanceof C39523IqQ) {
                    if (c39656Isk.A0C.A0e) {
                        C37455Hqz c37455Hqz = c39656Isk.A0A;
                        if (c37455Hqz != null) {
                            c37455Hqz.A0D();
                        }
                        str2 = "viewModel";
                    } else {
                        InterfaceC880948m interfaceC880948m2 = c39656Isk.A0O;
                        if (interfaceC880948m2 != null) {
                            interfaceC880948m2.ADv(null);
                        }
                        c39656Isk.A0O = AbstractC42681u7.A02(null, null, new C43331KdY(c39656Isk, null, 16), LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(c39656Isk)), 3);
                    }
                } else if (abstractC40110J0z instanceof C39514IqH) {
                    ImagineSuggestion imagineSuggestion = ((C39514IqH) abstractC40110J0z).A00;
                    LES les = new LES(null, false, false);
                    AbstractC41978Jt9.A06(null, c39656Isk, new C41781JnR(EnumC36980HgU.A04, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, les, c39656Isk.A02, c39656Isk.A0J, C43750KkY.A00(c39656Isk, 9), c39656Isk.A00, true, false, c39656Isk.A0P), "ImagineCameraRoll", C36646Hav.A00(c39656Isk, imagineSuggestion, 48));
                    c39656Isk.A0C(C42023Ju0.A00(null, null, c39656Isk.A0F, new C41778JnO(EnumC40032Iyw.A0k, EnumC40032Iyw.A0m, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43991Kom.A01(c39656Isk, 46), 2132026531), null, C18N.A0t(((AbstractC41978Jt9) c39656Isk).A00, 2132026374), null, 16776874, AbstractC165627oS.A0F(), false, false, true, false));
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            }
            C41854JqZ.A01(c39656Isk.A07, null);
            c39656Isk.A0A();
        }
        C37455Hqz c37455Hqz2 = c39656Isk.A0A;
        if (c37455Hqz2 != null) {
            C24750yX.A0G(abstractC40110J0z, 0);
            if (C24750yX.areEqual(c37455Hqz2.A0C, abstractC40110J0z)) {
                C0WC c0wc2 = c37455Hqz2.A0V;
                while (!c0wc2.AH4(c0wc2.getValue(), C39522IqP.A00)) {
                }
                return;
            }
            return;
        }
        str2 = "viewModel";
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x009a  */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C39656Isk c39656Isk, J10 j10, boolean z, boolean z2) {
        List listA1R;
        String str;
        boolean z3;
        boolean z4;
        if (!C41969Jsg.A03(c39656Isk)) {
            return;
        }
        ImagineCreateParams imagineCreateParams = c39656Isk.A0C;
        MetaAILoggingParams metaAILoggingParams = imagineCreateParams.A0A;
        String str2 = metaAILoggingParams.A02;
        String str3 = metaAILoggingParams.A09;
        Integer num = z2 ? C0RG.A0N : z ? C0RG.A0C : C0RG.A00;
        C41805Jnw c41805Jnw = c39656Isk.A06;
        c41805Jnw.A04.add(C18P.A0i());
        C41803Jns c41803Jns = c41805Jnw.A02;
        ImagineCreateParams imagineCreateParams2 = c41805Jnw.A01;
        c41803Jns.A08(EnumC40067Izh.MEMU_ONBOARDING, TIM.A00(imagineCreateParams2.A06), imagineCreateParams2.A0L);
        boolean z5 = j10 instanceof C39529IqW;
        if (z5) {
            str = ((C39529IqW) j10).A01;
        } else {
            if (!(j10 instanceof C39525IqS)) {
                if (j10 instanceof C39526IqT) {
                    List list = ((C39526IqT) j10).A02.A02;
                    listA1R = AnonymousClass177.A1R(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        listA1R.add(((ImagineSuggestion) it.next()).A08);
                    }
                } else {
                    listA1R = C17700kr.A00;
                }
                Context context = ((AbstractC41978Jt9) c39656Isk).A00;
                KP3 kp3A01 = C41969Jsg.A01(c39656Isk.A09());
                AnonymousClass473 anonymousClass473 = ((AbstractC41978Jt9) c39656Isk).A01;
                ImagineSource imagineSource = imagineCreateParams.A06;
                int iOrdinal = imagineSource.ordinal();
                EnumC56830SXs enumC56830SXs = iOrdinal == 8 ? iOrdinal != 9 ? EnumC56830SXs.A04 : EnumC56830SXs.A02 : EnumC56830SXs.A01;
                String str4 = str3;
                if (str3 == null) {
                    str4 = "";
                }
                String str5 = metaAILoggingParams.A04;
                Map mapA08 = C05A.A08(AbstractC93734aB.A1E(new C03R[]{str2 == null ? C18N.A17("app_session_id", str2) : null, str3 != null ? C18N.A17("surface_session_id", str3) : null}));
                boolean z6 = imagineCreateParams.A0S;
                if (j10 != null || (j10 instanceof C39525IqS) || (j10 instanceof C39526IqT)) {
                    z3 = false;
                } else {
                    if (z5) {
                        z4 = ((C39529IqW) j10).A02;
                    } else {
                        if (j10 instanceof C39528IqV) {
                            z4 = ((C39528IqV) j10).A00;
                        }
                        z3 = false;
                    }
                    z3 = true;
                    if (!z4) {
                    }
                }
                EnumC56836SXz enumC56836SXzA00 = TIM.A00(imagineSource);
                String str6 = imagineCreateParams.A0L;
                C18O.A1N(str4, 3, num);
                C43987Koe c43987KoeA00 = C43987Koe.A00(j10, c39656Isk, 0);
                ImagineMEmuParams imagineMEmuParams = new ImagineMEmuParams(enumC56830SXs, enumC56836SXzA00, imagineSource, num, null, str4, str5, null, null, str6, listA1R, mapA08, z6, z2, z3, true, true, true);
                C1BN.A0A();
                if (!C18N.A1X(C1CO.A08(), 36324071727846585L)) {
                    KKK kkk = kp3A01.A00;
                    C24750yX.A0G(kkk, 1);
                    kkk.A03(imagineMEmuParams, C43989Kok.A01(c43987KoeA00, 11));
                    return;
                } else {
                    C39654Isi c39654IsiA00 = JH1.A00(context, anonymousClass473, imagineMEmuParams, C43616KiM.A00, c43987KoeA00);
                    C41969Jsg c41969JsgA09 = c39654IsiA00.A09();
                    c41969JsgA09.A04 = "ImagineCreationFlow";
                    c41969JsgA09.A03 = kp3A01;
                    c41969JsgA09.A05.invoke();
                    c39654IsiA00.A0G();
                    return;
                }
            }
            str = ((C39525IqS) j10).A01.A08;
        }
        listA1R = C24750yX.A07(str);
        Context context2 = ((AbstractC41978Jt9) c39656Isk).A00;
        KP3 kp3A012 = C41969Jsg.A01(c39656Isk.A09());
        AnonymousClass473 anonymousClass4732 = ((AbstractC41978Jt9) c39656Isk).A01;
        ImagineSource imagineSource2 = imagineCreateParams.A06;
        int iOrdinal2 = imagineSource2.ordinal();
        if (iOrdinal2 == 8) {
        }
        String str42 = str3;
        if (str3 == null) {
        }
        String str52 = metaAILoggingParams.A04;
        Map mapA082 = C05A.A08(AbstractC93734aB.A1E(new C03R[]{str2 == null ? C18N.A17("app_session_id", str2) : null, str3 != null ? C18N.A17("surface_session_id", str3) : null}));
        boolean z62 = imagineCreateParams.A0S;
        if (j10 != null) {
            z3 = false;
        }
        EnumC56836SXz enumC56836SXzA002 = TIM.A00(imagineSource2);
        String str62 = imagineCreateParams.A0L;
        C18O.A1N(str42, 3, num);
        C43987Koe c43987KoeA002 = C43987Koe.A00(j10, c39656Isk, 0);
        ImagineMEmuParams imagineMEmuParams2 = new ImagineMEmuParams(enumC56830SXs, enumC56836SXzA002, imagineSource2, num, null, str42, str52, null, null, str62, listA1R, mapA082, z62, z2, z3, true, true, true);
        C1BN.A0A();
        if (!C18N.A1X(C1CO.A08(), 36324071727846585L)) {
        }
    }

    @Override // p000X.InterfaceC44393Kvw
    public void Bd9() {
        C41854JqZ c41854JqZ = this.A07;
        UserFlowLogger userFlowLogger = c41854JqZ.A01;
        long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(131281062);
        c41854JqZ.A00 = jGenerateNewFlowId;
        C18O.A1I(userFlowLogger, "ImagineFlowLogger", jGenerateNewFlowId, false);
        ImagineCreateParams imagineCreateParams = c41854JqZ.A02;
        String strA01 = imagineCreateParams.A0L;
        ImagineSource imagineSource = imagineCreateParams.A06;
        if (imagineSource != ImagineSource.A02 || strA01 == null) {
            strA01 = TIM.A01(imagineSource);
        }
        UserFlowLogger userFlowLogger2 = c41854JqZ.A01;
        long j = c41854JqZ.A00;
        if (strA01 == null) {
            strA01 = XplatRemoteAsset.UNKNOWN;
        }
        userFlowLogger2.flowAnnotate(j, "surface", strA01);
        String str = imagineCreateParams.A0M;
        long j2 = c41854JqZ.A00;
        if (str == null) {
            str = XplatRemoteAsset.UNKNOWN;
        }
        userFlowLogger2.flowAnnotate(j2, "surface_session_id", str);
        String str2 = imagineCreateParams.A0H;
        long j3 = c41854JqZ.A00;
        if (str2 == null) {
            str2 = XplatRemoteAsset.UNKNOWN;
        }
        userFlowLogger2.flowAnnotate(j3, "bottom_sheet_session_id", str2);
        A0C(this.A0F);
        EnumC39955Ixc enumC39955Ixc = this.A02;
        int i = this.A00;
        Integer num = this.A0J;
        boolean zA01 = C42031JuB.A01();
        ColorData colorDataA00 = C42031JuB.A01() ? AbstractC40517JHk.A00(super.A00, EnumC40033Iyx.A1i) : null;
        AbstractC41978Jt9.A06(this.A03, this, new C41781JnR(null, null, colorDataA00, AbstractC40517JHk.A00(super.A00, EnumC40033Iyx.A1V), CdsBottomSheetDimmingBehaviour.Default.A00, new LES(null, false, false), enumC39955Ixc, num, null, i, false, zA01, this.A0P), "ImagineLoadingScreen", C43899Kn9.A00);
    }
}
