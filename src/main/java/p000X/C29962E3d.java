package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.voice.VoicePreviewPlayer;
import com.facebook.messaging.aibot.digest.p023ui.composer.MetaAiDigestComposerLayout;
import com.facebook.messaging.aibot.nux.AiBotNuxBottomsheetFragment;
import com.facebook.messaging.aibot.nux.AiBotNuxFragment;
import com.facebook.messaging.aibot.nux.CommunityAiBotMentionsNuxForBlockingCountryFragment;
import com.facebook.messaging.aibot.nux.UgcCreationImageUploadNuxBottomSheetFragment;
import com.facebook.messaging.aibot.nux.homenav.AiBotNuxLeftNavFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.replystatus.MontageViewerReplyStatusView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.aibot.initparams.AiComposerPreviewMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenLoadPreviewParamsMetadata;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3d */
/* loaded from: classes6.dex */
public final class C29962E3d extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1554$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29962E3d(Object obj, int i) {
        super(1);
        this.f1554$t = i;
        this.A00 = obj;
    }

    public static C29962E3d A00(Object obj, int i) {
        return new C29962E3d(obj, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x082f  */
    /* JADX WARN: Type inference failed for: r4v13, types: [androidx.fragment.app.Fragment, com.facebook.messaging.aibot.nux.AiBotNuxBottomsheetFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment] */
    /* JADX WARN: Type inference failed for: r4v9, types: [X.09Z] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IllegalStateException, Resources.NotFoundException {
        BSX bsx;
        String string;
        String string2;
        Function0 function0;
        Function1 function1;
        AiComposerPreviewMetadata aiComposerPreviewMetadata;
        String str;
        ThreadKey threadKeyA0a;
        D9J d9j;
        C2ON c2onA1S;
        String string3;
        String str2;
        String str3;
        boolean z;
        String str4;
        UgcCreationImageUploadNuxBottomSheetFragment ugcCreationImageUploadNuxBottomSheetFragment;
        Function1 function12;
        Uri uriA04;
        C0WC c0wc;
        C46119Lqo c46119LqoA00;
        C56332fO c56332fOA01;
        String string4;
        C0C c0c;
        C23061AwO c23061AwOA04;
        String string5;
        DialogInterface.OnClickListener onClickListener;
        Object value;
        E6D e6d;
        InterfaceC60216UDy interfaceC60216UDy;
        boolean z2;
        String str5;
        int i;
        boolean z3;
        String str6;
        String strA15;
        int i2;
        String str7;
        switch (this.f1554$t) {
            case 0:
                function0 = ((C25127Bqu) this.A00).A0A;
                function0.invoke();
                return C0Es.A00;
            case 1:
                function0 = ((C25127Bqu) this.A00).A09;
                function0.invoke();
                return C0Es.A00;
            case 2:
                C0BU c0bu = (C0BU) obj;
                C24750yX.A0G(c0bu, 0);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(((AbstractC26073CQq) c0bu.A01).A00.hashCode());
                sbA0k.append('_');
                sbA0k.append(c0bu.A00 == ((BST) this.A00).A04.size() - 1);
                return sbA0k.toString();
            case 3:
                C40324J9t c40324J9t = (C40324J9t) obj;
                C24750yX.A0G(c40324J9t, 0);
                C24574Bhz c24574Bhz = (C24574Bhz) this.A00;
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = c24574Bhz.A01;
                int i3 = c40324J9t.A00;
                int i4 = c40324J9t.A01;
                int i5 = c40324J9t.A02;
                AbstractC26073CQq abstractC26073CQq = (AbstractC26073CQq) AbstractC12100Xa.A0a(((BST) aiBotImmersivePreviewTabViewModel.A0C.getValue()).A04, i3);
                C23924BRb c23924BRb = (abstractC26073CQq == null || !(abstractC26073CQq instanceof C0G)) ? null : ((C0G) abstractC26073CQq).A00;
                C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(aiBotImmersivePreviewTabViewModel.A06);
                C2ON c2on = aiBotImmersivePreviewTabViewModel.A01;
                C23924BRb c23924BRbA06 = aiBotImmersivePreviewTabViewModel.A06();
                String str8 = c23924BRbA06 != null ? c23924BRbA06.A0I : null;
                String str9 = c23924BRb != null ? c23924BRb.A0I : null;
                C23924BRb c23924BRbA062 = aiBotImmersivePreviewTabViewModel.A06();
                String str10 = c23924BRbA062 != null ? c23924BRbA062.A0D : null;
                String str11 = c23924BRb != null ? c23924BRb.A0D : null;
                Integer numA00 = BST.A00(aiBotImmersivePreviewTabViewModel.A0D);
                Integer numValueOf = Integer.valueOf(i3);
                String str12 = aiBotImmersivePreviewTabViewModel.A07.A06;
                Integer numValueOf2 = Integer.valueOf(i4);
                Integer numValueOf3 = Integer.valueOf(i5);
                boolean zA05 = AiBotImmersivePreviewTabViewModel.A05(aiBotImmersivePreviewTabViewModel);
                C23924BRb c23924BRbA063 = aiBotImmersivePreviewTabViewModel.A06();
                if (c23924BRbA063 != null) {
                    boolean z4 = c23924BRbA063.A0e;
                    c27862DAxA0N.A07(c2on, numA00, numValueOf, numValueOf2, numValueOf3, str8, str9, str10, str11, str12, zA05, z4, AbstractC22360AkL.A1Y(aiBotImmersivePreviewTabViewModel.A06(), 1));
                    if (c23924BRb != null) {
                        ThreadKey threadKey = c23924BRb.A0B;
                        boolean zA14 = threadKey.A14();
                        C81093pf c81093pfA0O = AbstractC22357AkI.A0O(aiBotImmersivePreviewTabViewModel.A05);
                        if (zA14) {
                            strA15 = c23924BRb.A0D;
                            i2 = 283782661;
                            if (C81093pf.A00(c81093pfA0O).isMarkerOn(283782661, false)) {
                                str7 = "end_scroll_ai_activity_id";
                                C81093pf.A06(c81093pfA0O, str7, strA15, i2);
                                C81093pf.A04(c81093pfA0O, strA15);
                            }
                        } else {
                            strA15 = AbstractC93734aB.A15(threadKey);
                            C24750yX.A0G(strA15, 0);
                            i2 = 283782661;
                            if (C81093pf.A00(c81093pfA0O).isMarkerOn(283782661, false)) {
                                str7 = "end_scroll_ai_bot_id";
                                C81093pf.A06(c81093pfA0O, str7, strA15, i2);
                                C81093pf.A04(c81093pfA0O, strA15);
                            }
                        }
                    }
                    C0WC c0wc2 = aiBotImmersivePreviewTabViewModel.A0C;
                    do {
                        value = c0wc2.getValue();
                        BST bst = (BST) value;
                        e6d = bst.A02;
                        interfaceC60216UDy = bst.A04;
                        z2 = bst.A05;
                        str5 = bst.A03;
                        i = bst.A01;
                        z3 = bst.A06;
                        C24750yX.A0G(e6d, 0);
                        C24750yX.A0G(interfaceC60216UDy, 1);
                    } while (!c0wc2.AH4(value, new BST(e6d, str5, interfaceC60216UDy, i3, i, z2, z3)));
                    aiBotImmersivePreviewTabViewModel.A0E = false;
                    BST bst2 = (BST) c0wc2.getValue();
                    if (i3 >= bst2.A04.size() - bst2.A01 && (str6 = bst2.A03) != null && str6.length() != 0) {
                        E6D e6d2 = bst2.A02;
                        if (!(e6d2 instanceof DKE) && !(e6d2 instanceof DKF)) {
                            C29037Dlz.A01(aiBotImmersivePreviewTabViewModel, ViewModelKt.getViewModelScope(aiBotImmersivePreviewTabViewModel), 31);
                        }
                    }
                    function0 = c24574Bhz.A05;
                    function0.invoke();
                }
                return C0Es.A00;
            case 4:
                return DAI.A02(AbstractC93734aB.A0B((View) this.A00), (int) C18N.A00(obj));
            case 5:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C25254Bt9 c25254Bt9 = (C25254Bt9) this.A00;
                c49412FrA0g.A02(C22602AoL.A01(c25254Bt9, 19), new Object[]{c25254Bt9.A04});
                return C0Es.A00;
            case 6:
                function0 = ((C25233Bsk) this.A00).A07;
                function0.invoke();
                return C0Es.A00;
            case 7:
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) obj;
                boolean zA1b = AbstractC93734aB.A1b(interfaceC881248q);
                C25233Bsk c25233Bsk = (C25233Bsk) this.A00;
                MigColorScheme migColorScheme = c25233Bsk.A04;
                int iAeB = migColorScheme.AeB();
                Integer num = C0RG.A00;
                C29X c29xA0Q = AbstractC22362AkN.A0Q(AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iAeB), 2), num, zA1b ? 1 : 0), 10.0d, zA1b ? 1 : 0);
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
                if (c25233Bsk.A0E && (bsx = c25233Bsk.A01) != null && C18O.A1Y(bsx.A00, zA1b)) {
                    Function0 function02 = c25233Bsk.A08;
                    Function0 function03 = c25233Bsk.A0A;
                    AbstractC93764aE.A0k(2, num, function02, function03);
                    C24322Bdv c24322Bdv = new C24322Bdv();
                    c24322Bdv.A00 = migColorScheme;
                    c24322Bdv.A01 = num;
                    c24322Bdv.A02 = function02;
                    c24322Bdv.A03 = function03;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V.A00(c24322Bdv);
                }
                if (c25233Bsk.A0D) {
                    Integer num2 = C0RG.A01;
                    Function0 function04 = c25233Bsk.A08;
                    Function0 function05 = c25233Bsk.A0A;
                    AbstractC93764aE.A0k(2, num2, function04, function05);
                    C24322Bdv c24322Bdv2 = new C24322Bdv();
                    c24322Bdv2.A00 = migColorScheme;
                    c24322Bdv2.A01 = num2;
                    c24322Bdv2.A02 = function04;
                    c24322Bdv2.A03 = function05;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V.A00(c24322Bdv2);
                }
                return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA0Q);
            case 8:
                C24575Bi0 c24575Bi0 = (C24575Bi0) this.A00;
                c24575Bi0.A01.A0K(new C03R("", ""), -1, c24575Bi0.A05);
                return C0Es.A00;
            case 9:
                C24779BlI c24779BlI = (C24779BlI) this.A00;
                boolean z5 = c24779BlI.A07;
                c0c = (C0C) c24779BlI.A03;
                C22457Alx c22457Alx = new C22457Alx(c24779BlI.A00, z5 ? 1 : 3, c0c);
                C93784aG c93784aG = c0c.A0C;
                Context context = c0c.A00;
                c23061AwOA04 = c93784aG.A04(context);
                AbstractC22355AkG.A14(context.getResources(), c23061AwOA04, 2132022418);
                DDE.A00(c23061AwOA04, context.getResources().getString(2132018406), c22457Alx, c0c, 0);
                string5 = context.getResources().getString(2132018342);
                onClickListener = DialogInterfaceOnClickListenerC27877DBr.A00;
                c23061AwOA04.A0E(onClickListener, string5);
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA04.A0L();
                dialogInterfaceC37358HogA0L.show();
                dialogInterfaceC37358HogA0L.A00.A0K.setTextColor(AbstractC165627oS.A0o(c0c.A05).Ajk());
                return C0Es.A00;
            case 10:
                C24576Bi1 c24576Bi1 = (C24576Bi1) this.A00;
                c24576Bi1.A01.A0D(-1, "", c24576Bi1.A05);
                return C0Es.A00;
            case 11:
                C24802Blf c24802Blf = (C24802Blf) this.A00;
                boolean z6 = c24802Blf.A08;
                c0c = (C0C) c24802Blf.A04;
                C22457Alx c22457Alx2 = new C22457Alx(c24802Blf.A00, z6 ? 2 : 4, c0c);
                C93784aG c93784aG2 = c0c.A0C;
                Context context2 = c0c.A00;
                c23061AwOA04 = c93784aG2.A04(context2);
                AbstractC22355AkG.A14(context2.getResources(), c23061AwOA04, 2132024247);
                DDE.A00(c23061AwOA04, context2.getResources().getString(2132018406), c22457Alx2, c0c, 1);
                string5 = context2.getResources().getString(2132018342);
                onClickListener = DialogInterfaceOnClickListenerC27878DBs.A00;
                c23061AwOA04.A0E(onClickListener, string5);
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L2 = c23061AwOA04.A0L();
                dialogInterfaceC37358HogA0L2.show();
                dialogInterfaceC37358HogA0L2.A00.A0K.setTextColor(AbstractC165627oS.A0o(c0c.A05).Ajk());
                return C0Es.A00;
            case 12:
                C23356B5c c23356B5c = (C23356B5c) this.A00;
                DA3 da3A0X = AbstractC22358AkJ.A0X(c23356B5c.A03);
                string4 = c23356B5c.requireArguments().getString("UgcProfileCreationFragment.persona_id");
                if (string4 == null) {
                    throw AnonymousClass001.A0O();
                }
                C2ON c2onA01 = C23356B5c.A01(c23356B5c);
                c56332fOA01 = DA3.A01(da3A0X);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22359AkK.A1E(c2onA01, c56332fOA01, "profile_upgrade_nux_shown");
                    c56332fOA01.A0B("persona_id", AbstractC18180ln.A0g(string4));
                    c56332fOA01.Beo();
                }
                return C0Es.A00;
            case 13:
                return C0Es.A00;
            case 14:
                B5U b5u = (B5U) this.A00;
                DA3 da3A0X2 = AbstractC22358AkJ.A0X(b5u.A04);
                b5u.A05.getValue();
                string4 = b5u.requireArguments().getString("UgcVisualStyleSelectionFragment.persona_id");
                if (string4 == null) {
                    throw AnonymousClass001.A0O();
                }
                c56332fOA01 = DA3.A01(da3A0X2);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22352AkD.A1B(c56332fOA01, "profile_art_style_setup_screen_shown");
                    c56332fOA01.A0B("persona_id", AbstractC18180ln.A0g(string4));
                    c56332fOA01.Beo();
                }
                return C0Es.A00;
            case 15:
                Bs6 bs6 = (Bs6) this.A00;
                int[] iArr = Bs6.A0D;
                D8F d8f = bs6.A03;
                long jA0A = AbstractC22360AkL.A0A(bs6.A05);
                C2ON c2on2 = bs6.A00;
                C56332fO c56332fOA012 = D8F.A01(d8f);
                if (C0JZ.A00(c56332fOA012)) {
                    AbstractC22352AkD.A1B(c56332fOA012, "remix_creation_screen_randomize_button_clicked");
                    AbstractC22361AkM.A14(c2on2, c56332fOA012, Long.valueOf(jA0A));
                }
                function0 = bs6.A08;
                function0.invoke();
                return C0Es.A00;
            case 16:
                if (((C123565ri) obj).A01) {
                    C24578Bi3 c24578Bi3 = (C24578Bi3) this.A00;
                    D8F d8f2 = c24578Bi3.A02;
                    long jA0A2 = AbstractC22360AkL.A0A(c24578Bi3.A04);
                    C2ON c2on3 = c24578Bi3.A00;
                    c56332fOA01 = D8F.A01(d8f2);
                    if (C0JZ.A00(c56332fOA01)) {
                        AbstractC22352AkD.A1B(c56332fOA01, "remix_creation_screen_text_box_clicked");
                        c56332fOA01.A0B("persona_id", Long.valueOf(jA0A2));
                        c56332fOA01.A08(c2on3, "entrypoint");
                        c56332fOA01.Beo();
                    }
                }
                return C0Es.A00;
            case 17:
                return ((C27484Cvt) this.A00).A00();
            case 18:
                C24750yX.A0G(obj, 0);
                ((C2JG) this.A00).A05(A00(obj, 17));
                return C0Es.A00;
            case 19:
                VoicePreviewPlayer voicePreviewPlayer = (VoicePreviewPlayer) this.A00;
                Integer num3 = C0RG.A0C;
                C24750yX.A0G(num3, 0);
                AbstractC26261CaW.A00(num3, 400896933);
                MediaPlayer mediaPlayer = voicePreviewPlayer.A02.A00;
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                }
                return C0Es.A00;
            case 20:
                String strA0v = AbstractC22356AkH.A0v(obj);
                C23138Axp c23138Axp = (C23138Axp) ((C71) this.A00).A02.getValue();
                c0wc = c23138Axp.A05;
                if (!C24750yX.areEqual(((C46119Lqo) c0wc.getValue()).A05, strA0v)) {
                    C22550AnU.A0D(c23138Axp, strA0v, ViewModelKt.getViewModelScope(c23138Axp), 18);
                }
                c46119LqoA00 = C46119Lqo.A00((C46119Lqo) c0wc.getValue(), null, strA0v, null, null, null, null, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                c0wc.D60(c46119LqoA00);
                return C0Es.A00;
            case 21:
                String strA0v2 = AbstractC22356AkH.A0v(obj);
                c0wc = ((C23138Axp) ((C71) this.A00).A02.getValue()).A05;
                c46119LqoA00 = C46119Lqo.A00((C46119Lqo) c0wc.getValue(), null, null, strA0v2, null, null, null, 123);
                c0wc.D60(c46119LqoA00);
                return C0Es.A00;
            case 22:
                String strA0v3 = AbstractC22356AkH.A0v(obj);
                C23138Axp c23138Axp2 = (C23138Axp) ((C71) this.A00).A02.getValue();
                if (!AbstractC16250gj.A1H("SHORT", "MEDIUM", "LONG").contains(strA0v3)) {
                    throw AbstractC10760Rg.A04("Invalid response length: ", strA0v3);
                }
                c0wc = c23138Axp2.A05;
                c46119LqoA00 = C46119Lqo.A00((C46119Lqo) c0wc.getValue(), null, null, null, strA0v3, null, null, 119);
                c0wc.D60(c46119LqoA00);
                return C0Es.A00;
            case 23:
                CZ0 cz0 = (CZ0) obj;
                C24750yX.A0G(cz0, 0);
                C23138Axp c23138Axp3 = (C23138Axp) ((C71) this.A00).A02.getValue();
                C0WC c0wc3 = c23138Axp3.A05;
                String str13 = ((C46119Lqo) c0wc3.getValue()).A03;
                c0wc3.D60(C46119Lqo.A00((C46119Lqo) c0wc3.getValue(), null, null, AbstractC18130li.A0Q(str13) ? cz0.A00 : AbstractC10760Rg.A0b(str13, cz0.A00, '\n'), null, cz0.A01, null, 59));
                AbstractC42681u7.A02(null, null, new C22434AlY(cz0, c23138Axp3, null, 17), ViewModelKt.getViewModelScope(c23138Axp3), 3);
                return C0Es.A00;
            case 24:
            case 25:
                C112665Pu c112665PuA0M = AbstractC22355AkG.A0M(obj);
                return Boolean.valueOf(((C22618Aod) AbstractC165607oQ.A14(this.A00)).A01(c112665PuA0M.A01(), c112665PuA0M.A00()));
            case 26:
                AiComposerPreviewMetadata aiComposerPreviewMetadata2 = (AiComposerPreviewMetadata) obj;
                C24750yX.A0G(aiComposerPreviewMetadata2, 0);
                Fragment fragment = (Fragment) this.A00;
                C22367AkT c22367AkTA0G = C18O.A0G();
                if (c22367AkTA0G != null) {
                    OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata = new OnThreadOpenLoadPreviewParamsMetadata();
                    onThreadOpenLoadPreviewParamsMetadata.A00 = aiComposerPreviewMetadata2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c22367AkTA0G.A0C(fragment.requireContext(), fragment.getParentFragmentManager(), onThreadOpenLoadPreviewParamsMetadata, EnumC25905CJd.A02, EnumC28021Bz.A1W.toString());
                }
                return C0Es.A00;
            case 27:
                C24750yX.A0G(obj, 0);
                return ((C24780BlJ) this.A00).A08.invoke(obj);
            case 28:
                C25089BqI c25089BqI = (C25089BqI) this.A00;
                long j = C25089BqI.A09;
                function1 = c25089BqI.A06;
                String str14 = c25089BqI.A04;
                String str15 = c25089BqI.A03;
                String str16 = c25089BqI.A01;
                if (str16 == null || (uriA04 = C0C4.A04(str16)) == null) {
                    uriA04 = Uri.EMPTY;
                }
                aiComposerPreviewMetadata = new AiComposerPreviewMetadata(uriA04, 4, C0RG.A00, str14, str15, "Facebook.com", c25089BqI.A02, null, null);
                function1.invoke(aiComposerPreviewMetadata);
                return C0Es.A00;
            case 29:
                C24750yX.A0G(obj, 0);
                C25076Bq5 c25076Bq5 = (C25076Bq5) this.A00;
                long j2 = C25076Bq5.A09;
                c25076Bq5.A06.invoke(obj);
                return false;
            case 30:
                C25033BpO c25033BpO = (C25033BpO) this.A00;
                long j3 = C25033BpO.A06;
                function0 = c25033BpO.A02;
                function0.invoke();
                return C0Es.A00;
            case 31:
                String strA0v4 = AbstractC22356AkH.A0v(obj);
                MetaAiDigestComposerLayout metaAiDigestComposerLayout = (MetaAiDigestComposerLayout) this.A00;
                C43961wV c43961wV = metaAiDigestComposerLayout.A09;
                if (c43961wV == null) {
                    str = "replyStatusViewStubHolder";
                } else {
                    MontageViewerReplyStatusView montageViewerReplyStatusView = (MontageViewerReplyStatusView) c43961wV.A01();
                    String str17 = metaAiDigestComposerLayout.A0C;
                    str = "userId";
                    if (str17 != null) {
                        montageViewerReplyStatusView.A0G((User) ((C30299EHe) AbstractC272018e.A07(AbstractC93734aB.A0B(metaAiDigestComposerLayout), 66697)).A01(C18N.A0a(str17)).get(), 3000L);
                        CYX cyx = metaAiDigestComposerLayout.A01;
                        if (cyx == null) {
                            str = "metaAiDigestMessageHandler";
                        } else {
                            String str18 = metaAiDigestComposerLayout.A0C;
                            if (str18 != null) {
                                AbstractC42681u7.A02(null, null, new C29022Dlk(cyx, str18, strA0v4, (InterfaceC09350Kg) null, 4), cyx.A05, 3);
                                metaAiDigestComposerLayout.A03();
                                return C0Es.A00;
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 32:
                C24750yX.A0G(obj, 0);
                function12 = ((C25112Bqf) this.A00).A07;
                function12.invoke(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 36:
                function12 = (Function1) this.A00;
                function12.invoke(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                function0 = ((C24323Bdw) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C24718BkJ c24718BkJ = (C24718BkJ) this.A00;
                c24718BkJ.A05.invoke(Integer.valueOf(c24718BkJ.A00), c24718BkJ.A02);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                function0 = ((C24466BgF) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C24750yX.A0G(obj, 0);
                InterfaceC141096ir interfaceC141096ir = (InterfaceC141096ir) this.A00;
                if (interfaceC141096ir != null) {
                    interfaceC141096ir.Cv6(C5QV.A0b, AbstractC22358AkJ.A0r(ImmutableList.builder(), obj));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ?? r4 = (AiBotNuxBottomsheetFragment) this.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                C2J8 c2j8 = r4.A05;
                if (c2j8 != null) {
                    c2j8.A0Q(r4.A1c(), r4.fbUserSession);
                    D9J d9j2 = r4.A02;
                    if (d9j2 != null) {
                        FbUserSession fbUserSession = r4.fbUserSession;
                        C2ON c2onA1c = r4.A1c();
                        boolean zA0C = AiBotNuxBottomsheetFragment.A0C(r4);
                        Bundle bundle = r4.mArguments;
                        String string6 = bundle != null ? bundle.getString("AiBotNuxBottomsheetFragment.nux_type") : null;
                        String str19 = r4.A06;
                        C24750yX.A0G(fbUserSession, 0);
                        D9J.A01(c2onA1c, d9j2, "nux_continue_clicked", string6, null, str19, null, zA0C);
                        r4.A09 = true;
                        ugcCreationImageUploadNuxBottomSheetFragment = r4;
                        ugcCreationImageUploadNuxBottomSheetFragment.A0z();
                        return C0Es.A00;
                    }
                    str = "ugcAiBotPickerLogger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "interactionLoggingUtil";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AiBotNuxBottomsheetFragment aiBotNuxBottomsheetFragment = (AiBotNuxBottomsheetFragment) this.A00;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                C2J8 c2j82 = aiBotNuxBottomsheetFragment.A05;
                if (c2j82 != null) {
                    c2j82.A0P(aiBotNuxBottomsheetFragment.A1c(), aiBotNuxBottomsheetFragment.fbUserSession);
                    D9J d9j3 = aiBotNuxBottomsheetFragment.A02;
                    if (d9j3 != null) {
                        FbUserSession fbUserSession2 = aiBotNuxBottomsheetFragment.fbUserSession;
                        C2ON c2onA1c2 = aiBotNuxBottomsheetFragment.A1c();
                        boolean zA0C2 = AiBotNuxBottomsheetFragment.A0C(aiBotNuxBottomsheetFragment);
                        Bundle bundle2 = aiBotNuxBottomsheetFragment.mArguments;
                        String string7 = bundle2 != null ? bundle2.getString("AiBotNuxBottomsheetFragment.nux_type") : null;
                        String str20 = aiBotNuxBottomsheetFragment.A06;
                        C24750yX.A0G(fbUserSession2, 0);
                        D9J.A01(c2onA1c2, d9j3, "nux_learn_more_clicked", string7, null, str20, null, zA0C2);
                        return C0Es.A00;
                    }
                    str = "ugcAiBotPickerLogger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "interactionLoggingUtil";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ugcCreationImageUploadNuxBottomSheetFragment = (C09Z) this.A00;
                ugcCreationImageUploadNuxBottomSheetFragment.A0z();
                return C0Es.A00;
            case 44:
                View view = (View) obj;
                C24750yX.A0G(view, 0);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA00.Baj()) {
                    interfaceC875145mA00.Coh("AiBotNuxFragment");
                    AiBotNuxFragment aiBotNuxFragment = (AiBotNuxFragment) this.A00;
                    Bundle bundle3 = aiBotNuxFragment.mArguments;
                    if (bundle3 == null || !bundle3.getBoolean("AiBotNuxFragment.skip_bot_picker")) {
                        if (!(aiBotNuxFragment instanceof AiBotNuxLeftNavFragment)) {
                            C22367AkT c22367AkTA0G2 = C18O.A0G();
                            if (c22367AkTA0G2 != null) {
                                Context contextRequireContext = aiBotNuxFragment.requireContext();
                                Bundle bundle4 = aiBotNuxFragment.mArguments;
                                c22367AkTA0G2.A08(contextRequireContext, null, aiBotNuxFragment.A1S(), interfaceC875145mA00, bundle4 != null ? bundle4.getBoolean("AiBotNuxFragment.finish_activity_on_picker_close") : false, false);
                            }
                        } else if (aiBotNuxFragment.A1S() == C2ON.A0Y || aiBotNuxFragment.A1S() == C2ON.A0d) {
                            C27774D3k c27774D3k = C08.A04;
                            aiBotNuxFragment.getContext();
                            c27774D3k.A01(aiBotNuxFragment.A1S(), null, C22602AoL.A01(aiBotNuxFragment, 29), false);
                        }
                    }
                }
                AiBotNuxFragment aiBotNuxFragment2 = (AiBotNuxFragment) this.A00;
                C2J8 c2j83 = aiBotNuxFragment2.A03;
                if (c2j83 != null) {
                    FbUserSession fbUserSession3 = aiBotNuxFragment2.A00;
                    str = "fbUserSession";
                    if (fbUserSession3 != null) {
                        c2j83.A0Q(aiBotNuxFragment2.A1S(), fbUserSession3);
                        d9j = (D9J) C273418w.A0D(aiBotNuxFragment2.A07);
                        if (aiBotNuxFragment2.A00 != null) {
                            c2onA1S = aiBotNuxFragment2.A1S();
                            Bundle bundle5 = aiBotNuxFragment2.mArguments;
                            string3 = bundle5 != null ? bundle5.getString("AiBotNuxFragment.nux_type") : null;
                            str2 = null;
                            str3 = "old_ai_chat_nux_accepted";
                            z = true;
                            str4 = "nux_continue_clicked";
                            D9J.A01(c2onA1S, d9j, str4, string3, str2, str2, str3, z);
                            return C0Es.A00;
                        }
                    }
                } else {
                    str = "interactionLoggingUtil";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 45:
                AiBotNuxFragment aiBotNuxFragment3 = (AiBotNuxFragment) this.A00;
                C2J8 c2j84 = aiBotNuxFragment3.A03;
                if (c2j84 != null) {
                    FbUserSession fbUserSession4 = aiBotNuxFragment3.A00;
                    str = "fbUserSession";
                    if (fbUserSession4 != null) {
                        c2j84.A0P(aiBotNuxFragment3.A1S(), fbUserSession4);
                        d9j = (D9J) C273418w.A0D(aiBotNuxFragment3.A07);
                        if (aiBotNuxFragment3.A00 != null) {
                            c2onA1S = aiBotNuxFragment3.A1S();
                            Bundle bundle6 = aiBotNuxFragment3.mArguments;
                            string3 = bundle6 != null ? bundle6.getString("AiBotNuxFragment.nux_type") : null;
                            str2 = null;
                            str3 = "old_ai_chat_nux_accepted";
                            z = true;
                            str4 = "nux_learn_more_clicked";
                            D9J.A01(c2onA1S, d9j, str4, string3, str2, str2, str3, z);
                            return C0Es.A00;
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 46:
                CommunityAiBotMentionsNuxForBlockingCountryFragment communityAiBotMentionsNuxForBlockingCountryFragment = (CommunityAiBotMentionsNuxForBlockingCountryFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C2J8 c2j85 = communityAiBotMentionsNuxForBlockingCountryFragment.A02;
                if (c2j85 != null) {
                    FbUserSession fbUserSession5 = communityAiBotMentionsNuxForBlockingCountryFragment.fbUserSession;
                    Bundle bundle7 = communityAiBotMentionsNuxForBlockingCountryFragment.mArguments;
                    C2ON c2onA0H = AbstractC22356AkH.A0H(bundle7 != null ? bundle7.getSerializable("arg_entry_point") : null);
                    Bundle bundle8 = communityAiBotMentionsNuxForBlockingCountryFragment.mArguments;
                    if (bundle8 == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle8, "arg_thread_key")) == null) {
                        threadKeyA0a = null;
                    }
                    c2j85.A0X(c2onA0H, fbUserSession5, threadKeyA0a, false);
                    AbstractC22363AkO.A12(communityAiBotMentionsNuxForBlockingCountryFragment);
                    return C0Es.A00;
                }
                str = "logger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 47:
                function1 = (Function1) this.A00;
                aiComposerPreviewMetadata = null;
                function1.invoke(aiComposerPreviewMetadata);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                function0 = ((C24324Bdx) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 49:
                UgcCreationImageUploadNuxBottomSheetFragment ugcCreationImageUploadNuxBottomSheetFragment2 = (UgcCreationImageUploadNuxBottomSheetFragment) this.A00;
                C33331bj c33331bj3 = BaseMigBottomSheetDialogFragment.A00;
                ugcCreationImageUploadNuxBottomSheetFragment2.A04 = true;
                DA3 da3 = ugcCreationImageUploadNuxBottomSheetFragment2.A01;
                if (da3 != null) {
                    C2ON c2onA06 = UgcCreationImageUploadNuxBottomSheetFragment.A06(ugcCreationImageUploadNuxBottomSheetFragment2);
                    Bundle bundle9 = ugcCreationImageUploadNuxBottomSheetFragment2.mArguments;
                    if (bundle9 == null || (string = bundle9.getString("session_id")) == null) {
                        string = null;
                    }
                    Bundle bundle10 = ugcCreationImageUploadNuxBottomSheetFragment2.mArguments;
                    if (bundle10 == null || (string2 = bundle10.getString("flow_type")) == null) {
                        string2 = null;
                    }
                    C62112rg c62112rgA02 = DA3.A02(da3);
                    ugcCreationImageUploadNuxBottomSheetFragment = ugcCreationImageUploadNuxBottomSheetFragment2;
                    if (c62112rgA02.isSampled()) {
                        AbstractC22363AkO.A17(c2onA06, c62112rgA02, string2, "image_upload_nux_continue_clicked", string);
                        ugcCreationImageUploadNuxBottomSheetFragment = ugcCreationImageUploadNuxBottomSheetFragment2;
                    }
                    ugcCreationImageUploadNuxBottomSheetFragment.A0z();
                    return C0Es.A00;
                }
                str = "logger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}
