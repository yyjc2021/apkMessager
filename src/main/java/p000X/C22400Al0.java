package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.components.enhancedcreation.UgcEnhancedCreationPersonalityBottomSheetFragment;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.messaging.wellbeing.ondevicenudity.modelloader.NudityModelDownloadManager;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchInThreadAiBotEditEvent;
import com.fbpay.w3c.CardDetails;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Al0 */
/* loaded from: classes6.dex */
public final class C22400Al0 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f880$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22400Al0(int i, Object obj, Object obj2, boolean z) {
        super(1);
        this.f880$t = i;
        this.A01 = obj;
        this.A02 = z;
        this.A00 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(Object obj, C22400Al0 c22400Al0) {
        boolean z;
        C120955my c120955my = (C120955my) obj;
        C24750yX.A0G(c120955my, 0);
        IO6 io6 = (IO6) c22400Al0.A01;
        C39282IlB c39282IlB = (C39282IlB) ((J0Y) c22400Al0.A00);
        C22641Ap3 c22641Ap3 = c39282IlB.A01;
        int i = c39282IlB.A00;
        C4H5 c4h5 = io6.A0C;
        boolean z2 = c22400Al0.A02;
        D90 d90 = io6.A05;
        Sticker sticker = c22641Ap3.A06;
        Uri uri = c22641Ap3.A02;
        if (uri == null && (uri = c22641Ap3.A01) == null) {
            uri = c22641Ap3.A03;
        }
        if (z2) {
            z = c22641Ap3.A01 != null;
        }
        BZS bzsA05 = C25482BxK.A05(c120955my.A00);
        bzsA05.A2Q(io6.A04);
        bzsA05.A2R(sticker);
        C25482BxK c25482BxK = bzsA05.A01;
        c25482BxK.A03 = uri;
        c25482BxK.A0G = z2;
        bzsA05.A27(sticker);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C29725DxI(c22641Ap3, io6, c4h5, i, z));
        C25482BxK c25482BxK2 = bzsA05.A01;
        c25482BxK2.A08 = c49332FjA0b;
        c25482BxK2.A0C = COR.A02;
        bzsA05.A2P(i);
        c25482BxK2.A01 = C01882._name_removed__res_0x7f190004;
        c25482BxK2.A04 = io6.A02;
        c25482BxK2.A05 = io6.A03;
        c25482BxK2.A09 = io6.A0A;
        c25482BxK2.A0E = CKJ.A08;
        c25482BxK2.A0B = io6.A0B;
        C29Y c29y = C29X.A02;
        AbstractC22360AkL.A1D(bzsA05, AbstractC22360AkL.A0V(null, new C29726DxJ(i, 1, io6, c22641Ap3, z)), C0RG.A0Y, new C22611AoV(d90, 36));
        C25482BxK c25482BxKA2N = bzsA05.A2N();
        C24750yX.A0C(c25482BxKA2N);
        return c25482BxKA2N;
    }

    public static Object A01(Object obj, C22400Al0 c22400Al0) {
        C1508770g c1508770g = (C1508770g) obj;
        C24750yX.A0G(c1508770g, 0);
        AnonymousClass709 anonymousClass709 = AnonymousClass709.A0e;
        InterfaceC165467o1 interfaceC165467o1 = (InterfaceC165467o1) c22400Al0.A00;
        C186848qi c186848qi = (C186848qi) c22400Al0.A01;
        c1508770g.A00(anonymousClass709, AbstractC12100Xa.A0e(((InterfaceC22255Aib) c186848qi.A08()).B24(), AbstractC22359AkK.A13(new InterfaceC165467o1[]{interfaceC165467o1, ((InterfaceC22255Aib) c186848qi.A08()).Az5(), ((InterfaceC22255Aib) c186848qi.A08()).BO1(), ((InterfaceC22255Aib) c186848qi.A08()).AcV(), c22400Al0.A02 ? ((InterfaceC22255Aib) c186848qi.A08()).Agl() : null, ((InterfaceC22255Aib) c186848qi.A08()).AzA()})));
        c1508770g.A00(AnonymousClass709.A0A, AbstractC12100Xa.A0e(((InterfaceC22255Aib) c186848qi.A08()).AjF(), C24750yX.A07(((InterfaceC22255Aib) c186848qi.A08()).BO1())));
        return C0Es.A00;
    }

    public static Object A02(Object obj, C22400Al0 c22400Al0) {
        C2H4 c2h4 = (C2H4) obj;
        boolean zA1b = AbstractC93734aB.A1b(c2h4);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0j, Integer.valueOf(EnumC49692Gu.A05.asInt), zA1b ? 1 : 0));
        boolean z = c22400Al0.A02;
        C29X c29xA00 = C61682qx.A00(c29xA0d, C0RG.A0A, zA1b ? 1 : 0, z ? AbstractC165627oS.A0B() : AbstractC165617oR.A04());
        C25235Bsm c25235Bsm = (C25235Bsm) c22400Al0.A01;
        C1GB c1gb = (C1GB) c22400Al0.A00;
        C41681s6 c41681s6 = c2h4.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (z) {
            String strA08 = AbstractC480029j.A08(c2h4A0V, 2132027015);
            C29T c29t = C29T.A03;
            C29V c29v = C29V.A04;
            c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, C29W.A02, EnumC49722Gy.A04, c29v, null, c29t, c25235Bsm.A02, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        }
        AbstractC165627oS.A1I(c1gb, c41681s6, c2h4A0V, c2h4, c29xA00);
        return C0Es.A00;
    }

    public static Object A03(Object obj, C22400Al0 c22400Al0) {
        C2H4 c2h4 = (C2H4) obj;
        C24750yX.A0G(c2h4, 0);
        C46142Lrw c46142Lrw = (C46142Lrw) c22400Al0.A01;
        NG9 ng9 = c46142Lrw.A03;
        c2h4.A00(new C38515IOi(ng9, null, new C50367OOd(c46142Lrw, 27)));
        CardDetails cardDetails = c46142Lrw.A04;
        c2h4.A00(new C38553IPu(c46142Lrw.A01, ng9, cardDetails, (Function0) c22400Al0.A00, c22400Al0.A02, false, false));
        Class<?> cls = c2h4.getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls, 1);
        c2h4.A00(new IP3(ng9, C29W.A08, AbstractC47058Mbc.A00(ng9, AbstractC069208n.A01(cls)), R.string._name_removed__res_0x7f140052));
        c2h4.A00(new C24874Bmp(ng9));
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22400Al0 c22400Al0) {
        ImmutableList immutableList = (ImmutableList) obj;
        C24750yX.A0G(immutableList, 0);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            MontageCard montageCard = (MontageCard) c4ggA0e.next();
            EH3 eh3 = ((EH2) c22400Al0.A01).A0F;
            FbUserSession fbUserSession = (FbUserSession) c22400Al0.A00;
            C24750yX.A0F(montageCard);
            eh3.A00(fbUserSession, montageCard);
        }
        EH2 eh2 = (EH2) c22400Al0.A01;
        C30291EGv c30291EGv = eh2.A0G;
        C868442g c868442g = (C868442g) C273418w.A0D(eh2.A0A);
        FbUserSession fbUserSession2 = (FbUserSession) c22400Al0.A00;
        long j = c868442g.A00(fbUserSession2).A04;
        c30291EGv.A0C(EnumC30319EIa.A03, EH2.A00(fbUserSession2, eh2, immutableList), j, c22400Al0.A02);
        return C0Es.A00;
    }

    public static Object A05(C22400Al0 c22400Al0) {
        if (!c22400Al0.A02) {
            AbstractC27651CzM abstractC27651CzM = ((C25238Bsp) c22400Al0.A01).A05;
            EnumC25886CIg enumC25886CIg = (EnumC25886CIg) c22400Al0.A00;
            C0C c0c = (C0C) abstractC27651CzM;
            C24750yX.A0G(enumC25886CIg, 0);
            if (c0c.A0B != null) {
                C0X0 c0x0 = c0c.A01;
                InterfaceC875145m interfaceC875145m = c0c.A04;
                String strName = enumC25886CIg.name();
                C24750yX.A0G(c0x0, 0);
                C18P.A1I(interfaceC875145m, strName);
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                try {
                    EnumC25886CIg enumC25886CIgValueOf = EnumC25886CIg.valueOf(strName);
                    UgcEnhancedCreationPersonalityBottomSheetFragment ugcEnhancedCreationPersonalityBottomSheetFragment = new UgcEnhancedCreationPersonalityBottomSheetFragment();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putSerializable("UgcEnhancedCreationPersonalityBottomSheetFragment.input_pill_type", enumC25886CIgValueOf);
                    ugcEnhancedCreationPersonalityBottomSheetFragment.setArguments(bundleA0G);
                    ugcEnhancedCreationPersonalityBottomSheetFragment.A00 = interfaceC875145m;
                    ugcEnhancedCreationPersonalityBottomSheetFragment.A0x(c0x0, "UgcEnhancedCreationPersonalityBottomSheetFragment");
                } catch (IllegalArgumentException e) {
                    Log.w("PersonalityBottomSheet", AbstractC10760Rg.A0Z("Failed to launch bottom sheet because of invalid pillType: ", strName), e);
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A06(C22400Al0 c22400Al0, int i) {
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC40110J0z abstractC40110J0z = (AbstractC40110J0z) c22400Al0.A00;
                ImagineGeneratedMedia imagineGeneratedMedia = ((C39517IqK) abstractC40110J0z).A00;
                C39656Isk c39656Isk = (C39656Isk) c22400Al0.A01;
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewStateA00 = JH7.A00(imagineGeneratedMedia, c39656Isk.A0C.A04.value);
                boolean z = c22400Al0.A02;
                return new IPW(feedbackSuggestionPreviewStateA00, new C22409Al9(26, c39656Isk, z), new C22409Al9(27, c39656Isk, z), new C22400Al0(34, c39656Isk, abstractC40110J0z, z), C42031JuB.A01());
            case 36:
                long j = IRG.A06;
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) c22400Al0.A00;
                IRG.A06(interfaceC881248q.AgU(), AbstractC480029j.A08(interfaceC881248q, c22400Al0.A02 ? 2132026791 : 2132026790));
                break;
            default:
                E7X e7x = (E7X) c22400Al0.A00;
                CTJ ctj = (CTJ) c22400Al0.A01;
                e7x.C2l(ctj.A00, ctj.A01, null, c22400Al0.A02);
                break;
        }
        return C0Es.A00;
    }

    private final void A07() {
        C56332fO c56332fOA01 = DA3.A01((DA3) this.A00);
        if (C0JZ.A00(c56332fOA01)) {
            AbstractC22352AkD.A1B(c56332fOA01, "in_thread_editing_button_clicked");
            c56332fOA01.Beo();
        }
        C4H5 c4h5 = ((C28494Dbk) this.A01).A01;
        boolean z = this.A02;
        LaunchInThreadAiBotEditEvent launchInThreadAiBotEditEvent = new LaunchInThreadAiBotEditEvent();
        launchInThreadAiBotEditEvent.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(launchInThreadAiBotEditEvent);
    }

    private final void A08(BTQ btq) {
        B48 b48 = (B48) this.A01;
        C24750yX.A0F(btq);
        FbUserSession fbUserSession = (FbUserSession) this.A00;
        boolean z = this.A02;
        InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) AbstractC165617oR.A0l(b48, 65720);
        ThreadViewColorScheme threadViewColorScheme = (ThreadViewColorScheme) AbstractC165617oR.A0l(b48, 66153);
        ThreadSummary threadSummary = (ThreadSummary) btq.A01;
        boolean z2 = false;
        if (threadSummary != null) {
            AbstractC272018e.A05(67849);
            Capabilities capabilitiesA02 = ((C5TE) AbstractC272018e.A05(67367)).A02(b48.requireContext(), fbUserSession, threadSummary, null, null);
            if (ThreadKey.A0a(threadSummary.A0i) && !capabilitiesA02.A00(172) && !C34237GEd.A00(fbUserSession, threadSummary)) {
                z2 = true;
            }
        }
        interfaceC187048r6.CxP(threadViewColorScheme);
        C21179ABj c21179ABj = new C21179ABj();
        c21179ABj.A00 = interfaceC187048r6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoView = b48.A01;
        if (lithoView != null) {
            AbstractC90674Kz abstractC90674Kz = b48.A04;
            MigColorScheme migColorScheme = b48.A02;
            if (migColorScheme == null) {
                C24750yX.A0O("colorScheme");
            } else {
                lithoView.A11(new C9OU(AbstractC22352AkD.A09(b48), AbstractC22355AkG.A0C(b48), EnumC26007CNh.THREAD_DETAILS_PINNED_MESSAGES_LIST, fbUserSession, abstractC90674Kz, btq, c21179ABj, threadSummary, migColorScheme, C28260DSg.A00(b48, 13), Integer.valueOf(migColorScheme.BHB()), new C22667ApT(10, fbUserSession, b48, btq), false, z2, z));
                if (b48.A01 != null) {
                    return;
                }
                C24750yX.A0O("lithoView");
            }
        } else {
            C24750yX.A0O("lithoView");
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:281:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x050d  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        FeedbackMedia feedbackMedia;
        ImagineCreateParams imagineCreateParams;
        C39656Isk c39656Isk;
        C37455Hqz c37455Hqz;
        Function1 function1;
        String str;
        InterfaceC44640Kzz interfaceC44640Kzz;
        C2JG c2jg;
        Function1 function12;
        C1508770g c1508770g;
        AnonymousClass709 anonymousClass709;
        List listA0e;
        EnumC149266xR enumC149266xR;
        Function0 axi;
        C31974Ewe c31974Ewe;
        String strA00;
        E9B e9b;
        List list;
        Object obj2;
        boolean z;
        int size;
        C28926Dj1 c28926Dj1;
        C28926Dj1 c28926Dj12;
        int i;
        boolean z2;
        int iIntValue;
        ImmutableList immutableList;
        ImmutableList immutableListA06;
        C23116AxS c23116AxS;
        C27743D2e c27743D2e;
        ImmutableList immutableListA062;
        C57162hE c57162hE;
        int i2 = this.f880$t;
        switch (i2) {
            case 0:
                return A03(obj, this);
            case 1:
                IntentFilter intentFilter = new IntentFilter(AbstractC44809L6o.A00(109));
                if (this.A02) {
                    ND9.A02 = (LZI) this.A00;
                }
                C03Z.A01((BroadcastReceiver) this.A00, (Context) this.A01, intentFilter, null, "com.google.android.gms.auth.api.phone.permission.SEND", true);
                return C0Es.A00;
            case 2:
                if (this.A02 && (c57162hE = (C57162hE) this.A00) != null) {
                    C25502Bxe.A06(AbstractC22353AkE.A0R(this.A01), c57162hE);
                }
                return C0Es.A00;
            case 3:
            case 4:
                if (this.A02) {
                    C25502Bxe.A06(AbstractC22353AkE.A0R(this.A01), (C57162hE) this.A00);
                }
                return C0Es.A00;
            case 5:
                return A05(this);
            case 6:
                CSP csp = (CSP) obj;
                C34558GbV c34558GbV = (C34558GbV) this.A01;
                if (c34558GbV.A0u) {
                    z2 = false;
                    if (this.A02) {
                    }
                    iIntValue = csp.A01.intValue();
                    if (iIntValue == 1) {
                        if (iIntValue == 2) {
                            c34558GbV.A0s = true;
                            Integer num = c34558GbV.A0V;
                            Integer num2 = C0RG.A0j;
                            if (num == num2 && c34558GbV.A01 == AbstractC33026Fie.A00(C0RG.A00)) {
                                immutableListA062 = C34558GbV.A01(csp.A00);
                            } else {
                                ImmutableList immutableList2 = csp.A00;
                                if (immutableList2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                immutableListA062 = c34558GbV.A06(immutableList2);
                            }
                            c34558GbV.A0T = immutableListA062;
                            if (c34558GbV.A00 == CommunityMemberListSource.A08.value && c34558GbV.A0V == num2 && c34558GbV.A01 == AbstractC33026Fie.A00(C0RG.A00)) {
                                c34558GbV.A00 = CommunityMemberListSource.A0F.value;
                                C23116AxS c23116AxS2 = c34558GbV.A0N;
                                if (c23116AxS2 == null) {
                                    str = "memberListResource";
                                    C24750yX.A0O(str);
                                    throw C0RU.createAndThrow();
                                }
                                c23116AxS2.A03(new BTQ(c34558GbV.A0O, C24750yX.A07(CL8.A03), 4), c34558GbV.A0V, null, c34558GbV.A00, true);
                                c23116AxS = c34558GbV.A0N;
                                if (c23116AxS != null) {
                                    c23116AxS.A02();
                                }
                            }
                        } else {
                            if (iIntValue != 0) {
                                throw C18N.A16();
                            }
                            c34558GbV.A0s = true;
                            c34558GbV.A0q = true;
                        }
                        if (z2) {
                            C30604EVu.A0C(((C33724FuZ) this.A00).A00);
                            if (c34558GbV.A0V == C0RG.A00) {
                                int i3 = 833031685;
                                if (C273418w.A0C(((C27743D2e) C273418w.A0D(c34558GbV.A09)).A00).isMarkerOn(833031685)) {
                                    c27743D2e = (C27743D2e) C273418w.A0D(c34558GbV.A09);
                                } else if (c34558GbV.A0V == C0RG.A0C) {
                                    c27743D2e = (C27743D2e) C273418w.A0D(c34558GbV.A09);
                                    String str2 = c34558GbV.A0c;
                                    C24750yX.A0G(str2, 0);
                                    i3 = 833036237;
                                    C273418w.A0C(c27743D2e.A00).markerAnnotate(833036237, "section", str2);
                                }
                                C273418w.A0C(c27743D2e.A00).markerEnd(i3, (short) 2);
                            }
                        }
                    } else {
                        c34558GbV.A0s = false;
                        if (c34558GbV.A0V == C0RG.A0j && c34558GbV.A01 == AbstractC33026Fie.A00(C0RG.A00)) {
                            immutableList = csp.A00;
                            immutableListA06 = C34558GbV.A01(immutableList);
                        } else {
                            immutableList = csp.A00;
                            if (immutableList == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            immutableListA06 = c34558GbV.A06(immutableList);
                        }
                        c34558GbV.A0T = immutableListA06;
                        if (immutableList == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (immutableList.size() < 10) {
                            c23116AxS = c34558GbV.A0N;
                            if (c23116AxS != null) {
                            }
                        }
                        if (z2) {
                        }
                    }
                    return C0Es.A00;
                }
                z2 = true;
                iIntValue = csp.A01.intValue();
                if (iIntValue == 1) {
                }
                return C0Es.A00;
            case 7:
            case 8:
            default:
                return A06(this, i2);
            case 9:
                long jA07 = AnonymousClass001.A07(obj);
                C27845D9m c27845D9m = (C27845D9m) this.A01;
                AbstractC93744aC.A0O(c27845D9m.A03).flowAnnotate(jA07, "BACKUP_STATE", ((C21n) this.A00).name());
                AbstractC93744aC.A0O(c27845D9m.A03).flowAnnotate(jA07, "OPTED_OUT", this.A02);
                return C0Es.A00;
            case 10:
                if (this.A02 && this.A00 != EnumC94054aj.A03) {
                    ((C24600BiP) this.A01).A01.BvP();
                }
                return C0Es.A00;
            case 11:
                e9b = (E9B) obj;
                C24750yX.A0G(e9b, 0);
                list = (List) this.A01;
                C29847DzS c29847DzS = C29847DzS.A00;
                obj2 = this.A00;
                z = this.A02;
                C28935DjB c28935DjB = C28935DjB.A00;
                size = list.size();
                c28926Dj1 = new C28926Dj1(list, (Function1) c29847DzS, 2);
                c28926Dj12 = new C28926Dj1(list, (Function1) c28935DjB, 3);
                i = 1;
                e9b.Bcp(c28926Dj1, c28926Dj12, AbstractC58461THe.A01(new C28928Dj3(i, obj2, list, z), 802480018, true), size);
                return C0Es.A00;
            case 12:
                e9b = (E9B) obj;
                C24750yX.A0G(e9b, 0);
                list = (List) this.A01;
                C29849DzU c29849DzU = C29849DzU.A00;
                obj2 = this.A00;
                z = this.A02;
                C28937DjD c28937DjD = C28937DjD.A00;
                size = list.size();
                c28926Dj1 = new C28926Dj1(list, (Function1) c29849DzU, 6);
                c28926Dj12 = new C28926Dj1(list, (Function1) c28937DjD, 7);
                i = 3;
                e9b.Bcp(c28926Dj1, c28926Dj12, AbstractC58461THe.A01(new C28928Dj3(i, obj2, list, z), 802480018, true), size);
                return C0Es.A00;
            case 13:
                return A04(obj, this);
            case 14:
                A07();
                return C0Es.A00;
            case 15:
                A08((BTQ) obj);
                return C0Es.A00;
            case 16:
                if (this.A02) {
                    c31974Ewe = (C31974Ewe) this.A01;
                    strA00 = AbstractC93724aA.A00(76);
                    c31974Ewe.A01.Bvf(null, c31974Ewe.A05, strA00);
                }
                return C0Es.A00;
            case 17:
                if (this.A02) {
                    c31974Ewe = (C31974Ewe) this.A01;
                    strA00 = "profile_picture";
                    c31974Ewe.A01.Bvf(null, c31974Ewe.A05, strA00);
                }
                return C0Es.A00;
            case 18:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C25249Bt2 c25249Bt2 = (C25249Bt2) this.A01;
                C49352Fl.A01(c25249Bt2.A00.A05, c49412FrA0g, new C30001E4q(c25249Bt2, this.A02));
                return C0Es.A00;
            case 19:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C208889wJ c208889wJ = (C208889wJ) this.A00;
                if (c208889wJ != null) {
                    c208889wJ.A00();
                }
                InterfaceC22288Aj8 interfaceC22288Aj8A0m = AbstractC165627oS.A0m(((C197329Rf) this.A01).A08);
                boolean z3 = this.A02;
                AbstractC165637oT.A0n().A03(((C191188zH) interfaceC22288Aj8A0m).A01, zA1U ? z3 ? "GROUP_QUICK_FOLLOW_UP_CUSTOM_SELECTED" : "QUICK_FOLLOW_UP_CUSTOM_SELECTED" : z3 ? "GROUP_QUICK_FOLLOW_UP_CANNED_SELECTED" : "QUICK_FOLLOW_UP_CANNED_SELECTED");
                return C0Es.A00;
            case 20:
                boolean z4 = this.A02;
                C37311jI c37311jI = ((C25027BpI) this.A01).A00;
                ThreadKey threadKey = ((C29B) this.A00).A01.A0i;
                if (z4) {
                    C24750yX.A0C(threadKey);
                    c37311jI.A02.remove(threadKey);
                    C37311jI.A01(c37311jI);
                } else {
                    C24750yX.A0C(threadKey);
                    c37311jI.A02(threadKey);
                }
                return C0Es.A00;
            case 21:
                ((InterfaceC30128E9o) this.A00).onSuccess();
                if (this.A02) {
                    ((NudityModelDownloadManager) C273418w.A0D(((C165727oc) this.A01).A00)).A02();
                }
                return C0Es.A00;
            case 22:
                return A02(obj, this);
            case 23:
                AbstractC165617oR.A0b(obj).CHi((EnumC52206Pfv) this.A01, (EnumC51000OiK) this.A00, this.A02);
                return C0Es.A00;
            case 24:
                return A00(obj, this);
            case 25:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass709 = AnonymousClass709.A02;
                boolean z5 = this.A02;
                C140626hx c140626hx = (C140626hx) this.A00;
                if (z5) {
                    enumC149266xR = EnumC149266xR.A0U;
                    axi = new AXI(z5, 2);
                } else {
                    enumC149266xR = EnumC149266xR.A0A;
                    axi = C168277tx.A00;
                }
                listA0e = AbstractC16250gj.A1H(C186848qi.A01(enumC149266xR, C149366xb.A00, axi), C186848qi.A01(EnumC149266xR.A13, new C167187rr(c140626hx.BIw()), new C187438rn(25, c140626hx, this.A01)));
                c1508770g.A01(anonymousClass709, listA0e);
                return C0Es.A00;
            case 26:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass709 = AnonymousClass709.A04;
                C186848qi c186848qi = (C186848qi) this.A01;
                Object objA08 = c186848qi.A00;
                if (objA08 == null) {
                    objA08 = c186848qi.A08();
                }
                InterfaceC22255Aib interfaceC22255Aib = (InterfaceC22255Aib) objA08;
                boolean z6 = this.A02;
                List listA0e2 = (List) this.A00;
                C24750yX.A0G(interfaceC22255Aib, 0);
                C24750yX.A0G(listA0e2, 2);
                if (z6) {
                    List listSingletonList = Collections.singletonList(interfaceC22255Aib.Agl());
                    C24750yX.A0C(listSingletonList);
                    listA0e2 = AbstractC12100Xa.A0e(listA0e2, listSingletonList);
                }
                if (listA0e2.isEmpty()) {
                    listA0e = interfaceC22255Aib.Aj6();
                } else {
                    List listSingletonList2 = Collections.singletonList(interfaceC22255Aib.AcV());
                    C24750yX.A0C(listSingletonList2);
                    listA0e = AbstractC12100Xa.A0e(interfaceC22255Aib.B24(), AbstractC12100Xa.A0e(listA0e2, listSingletonList2));
                }
                c1508770g.A01(anonymousClass709, listA0e);
                return C0Es.A00;
            case 27:
                C1508770g c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                AnonymousClass709 anonymousClass7092 = AnonymousClass709.A0V;
                ArrayList arrayList = new ArrayList(4);
                C140626hx c140626hx2 = (C140626hx) this.A01;
                arrayList.add(((InterfaceC22255Aib) c140626hx2.A08()).AcV());
                arrayList.add(this.A02 ? c140626hx2.AXA() : null);
                arrayList.add(new C7u1(null));
                C0MG.A00(((List) this.A00).toArray(new C149336xY[0]), arrayList);
                Object[] array = arrayList.toArray(new InterfaceC165467o1[arrayList.size()]);
                C24750yX.A0G(array, 0);
                c1508770g2.A00(anonymousClass7092, AbstractC061004r.A0C(array));
                return C0Es.A00;
            case 28:
                return A01(obj, this);
            case 29:
                interfaceC44640Kzz = (InterfaceC44640Kzz) this.A01;
                if (interfaceC44640Kzz != null) {
                    if (!this.A02 && (c2jg = (C2JG) this.A00) != null) {
                        function12 = E3J.A00;
                        c2jg.A05(function12);
                    }
                    interfaceC44640Kzz.CSc();
                }
                return C0Es.A00;
            case 30:
                interfaceC44640Kzz = (InterfaceC44640Kzz) this.A01;
                if (interfaceC44640Kzz != null) {
                    if (!this.A02 && (c2jg = (C2JG) this.A00) != null) {
                        function12 = E3K.A00;
                        c2jg.A05(function12);
                    }
                    interfaceC44640Kzz.CSc();
                }
                return C0Es.A00;
            case 31:
                c39656Isk = (C39656Isk) this.A01;
                C37454Hqy c37454Hqy = c39656Isk.A0B;
                if (c37454Hqy != null) {
                    JT5 jt5 = c37454Hqy.A01;
                    if (jt5 != null) {
                        JT5.A00(jt5, "back_button_tap");
                    }
                    if (this.A00 instanceof C39506Iq9) {
                        c39656Isk.A06.A04.A0T();
                        c37455Hqz = c39656Isk.A0A;
                        if (c37455Hqz != null) {
                            if (!this.A02) {
                                function1 = C43893Kn3.A00;
                                c39656Isk.A0D(function1);
                                return C0Es.A00;
                            }
                            c37455Hqz.A0D();
                            return C0Es.A00;
                        }
                        str = "viewModel";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    c39656Isk.A0B();
                    return C0Es.A00;
                }
                str = "editViewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 32:
                c39656Isk = (C39656Isk) this.A01;
                C37454Hqy c37454Hqy2 = c39656Isk.A0B;
                if (c37454Hqy2 != null) {
                    JT5 jt52 = c37454Hqy2.A01;
                    if (jt52 != null) {
                        JT5.A00(jt52, "back_button_tap");
                    }
                    if (this.A00 instanceof C39506Iq9) {
                        c39656Isk.A06.A04.A0T();
                        c37455Hqz = c39656Isk.A0A;
                        if (c37455Hqz != null) {
                            if (!this.A02) {
                                function1 = C43894Kn4.A00;
                                c39656Isk.A0D(function1);
                                return C0Es.A00;
                            }
                            c37455Hqz.A0D();
                            return C0Es.A00;
                        }
                        str = "viewModel";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    c39656Isk.A0B();
                    return C0Es.A00;
                }
                str = "editViewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                boolean z7 = this.A02;
                C39656Isk c39656Isk2 = (C39656Isk) this.A01;
                ImagineEditParams imagineEditParams = c39656Isk2.A0D;
                ImagineFeature imagineFeature = imagineEditParams.A02;
                boolean z8 = true;
                if (imagineFeature == ImagineFeature.A06 || imagineFeature == ImagineFeature.A05) {
                    imagineCreateParams = c39656Isk2.A0C;
                    if (imagineCreateParams.A0X) {
                        C1BN.A0A();
                        boolean z9 = C18N.A1X(C1CO.A08(), 36324217754834319L);
                        boolean zA1W = C18O.A1W(imagineCreateParams.A05, ImagineFeature.A05);
                        C37454Hqy c37454Hqy3 = c39656Isk2.A0B;
                        if (c37454Hqy3 != null) {
                            return new IQ6(c37454Hqy3, c39656Isk2.A0R ? new C43751KkZ(43, this.A00, c39656Isk2) : null, z7, z8, z9, zA1W, C42031JuB.A01());
                        }
                        str = "editViewModel";
                    }
                } else {
                    MediaEditParams mediaEditParams = imagineEditParams.A04;
                    if ((mediaEditParams != null ? mediaEditParams.A02 : null) == C0RG.A00) {
                        z8 = imagineEditParams.A0G;
                        imagineCreateParams = c39656Isk2.A0C;
                        if (imagineCreateParams.A0X) {
                        }
                    } else {
                        C37454Hqy c37454Hqy4 = c39656Isk2.A0B;
                        if (c37454Hqy4 != null) {
                            MediaEditParams mediaEditParams2 = c37454Hqy4.A06;
                            if ((mediaEditParams2 != null ? mediaEditParams2.A02 : null) == C0RG.A01) {
                                if (!imagineEditParams.A0G || !C42031JuB.A03(((AbstractC41978Jt9) c39656Isk2).A01)) {
                                    z8 = false;
                                }
                            }
                            imagineCreateParams = c39656Isk2.A0C;
                            if (imagineCreateParams.A0X) {
                            }
                        }
                        str = "editViewModel";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 34:
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) obj;
                if (feedbackSuggestionPreviewState != null && (feedbackMedia = feedbackSuggestionPreviewState.A00) != null) {
                    C39656Isk c39656Isk3 = (C39656Isk) this.A01;
                    AbstractC40110J0z abstractC40110J0z = (AbstractC40110J0z) this.A00;
                    boolean z10 = this.A02;
                    C37455Hqz c37455Hqz2 = c39656Isk3.A0A;
                    if (c37455Hqz2 != null) {
                        String str3 = feedbackMedia.A01;
                        String str4 = feedbackMedia.A02;
                        ImagineGeneratedMedia imagineGeneratedMedia = ((C39517IqK) abstractC40110J0z).A00;
                        c37455Hqz2.A0E(new KML(imagineGeneratedMedia.A00, imagineGeneratedMedia.A01, str3, str4, imagineGeneratedMedia.A0A, feedbackMedia.A03, feedbackMedia.A04, 0, 1, z10), false);
                    }
                    str = "viewModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
        }
    }
}
