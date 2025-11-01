package p000X;

import android.animation.Animator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel$onVisualStyleSelected$1;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel$updateAvatarImage$1;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestContentRow;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestSuggestedAction;
import com.facebook.messaging.aibot.digest.settings.ManageAiDigestSettingsBottomSheetFragment;
import com.facebook.messaging.aibot.memory.model.MemoryData;
import com.facebook.messaging.aibot.nux.homenav.AiBotNuxLeftNavFragment;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationbooknow.BuyerPersistentNavigationBookNowImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationcart.BuyerPersistentNavigationCartImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationcatalog.BuyerPersistentNavigationCatalogImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationgetquote.BuyerPersistentNavigationGetQuoteImplementation;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetDialogFragment;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.EbOneTimeCodeGenerateFlowViewData;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.requesttojoin.PendingJoinRequestsCountMetadata;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AoL */
/* loaded from: classes6.dex */
public final class C22602AoL extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f984$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22602AoL(Object obj, int i) {
        super(2);
        this.f984$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C22602AoL c22602AoL) {
        C24750yX.A0G(obj, 0);
        return c22602AoL.A00;
    }

    public static C22602AoL A01(Object obj, int i) {
        return new C22602AoL(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final C1GB A02(C81583qW c81583qW, long j) {
        C24882Bmx c24882Bmx;
        C03R c03r;
        C24750yX.A0G(c81583qW, 0);
        C24574Bhz c24574Bhz = (C24574Bhz) this.A00;
        AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = c24574Bhz.A01;
        BST bst = (BST) AbstractC51082Nu.A00(c81583qW, aiBotImmersivePreviewTabViewModel.A0D);
        C33331bj c33331bj = C5NW.A01;
        MigColorScheme migColorScheme = c24574Bhz.A02;
        GradientDrawable gradientDrawable = (GradientDrawable) C2J4.A00(c81583qW, C29684Dwd.A01(AbstractC22355AkG.A0j(migColorScheme), 43), new Object[0]);
        int iA00 = AbstractC22359AkK.A00(c81583qW, new C29105DnE(c81583qW, j, 1), AnonymousClass001.A1Z(C49502Gb.A01(j)));
        C29X c29x = (C29X) C2J4.A00(c81583qW, new C43362KeA(iA00, 2), AnonymousClass001.A1Z(iA00));
        C4CK c4ck = (C4CK) C2J4.A00(c81583qW, C29194Dof.A00, AbstractC22352AkD.A1a());
        int iA002 = AbstractC22359AkK.A00(c81583qW, new C29105DnE(c24574Bhz, j, 2), new Object[]{new C49502Gb(j)});
        E6D e6d = bst.A02;
        if (AbstractC26255CaQ.A00(e6d)) {
            c24574Bhz.A03.invoke();
            boolean z = e6d instanceof DKG;
            C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(aiBotImmersivePreviewTabViewModel, 34);
            AbstractC22360AkL.A0x(1, 2, c29x, migColorScheme, gradientDrawable);
            C24983Boa c24983Boa = new C24983Boa();
            c24983Boa.A01 = c29x;
            c24983Boa.A02 = migColorScheme;
            c24983Boa.A00 = gradientDrawable;
            c24983Boa.A04 = z;
            c24983Boa.A03 = c22615AoZA0w;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c24983Boa;
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
        C41681s6 c41681s6AgU = c81583qW.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        InterfaceC60216UDy interfaceC60216UDy = bst.A04;
        List listA0m = AbstractC12100Xa.A0m(AbstractC12100Xa.A11(interfaceC60216UDy));
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0);
        Integer num3 = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(AbstractC165637oT.A0R(c29xA0Q, num3, 2, true), num3, 1.0f, 1);
        int i = bst.A00;
        C22829AsN c22829AsN = new C22829AsN(iA002, 3, c29x, c24574Bhz, bst);
        C29962E3d c29962E3dA00 = C29962E3d.A00(bst, 2);
        C29962E3d c29962E3dA002 = C29962E3d.A00(c24574Bhz, 3);
        C29684Dwd c29684DwdA01 = C29684Dwd.A01(c24574Bhz, 42);
        C38494INn c38494INn = new C38494INn();
        c38494INn.A04 = listA0m;
        c38494INn.A03 = c29xA002;
        c38494INn.A00 = i;
        c38494INn.A08 = c22829AsN;
        c38494INn.A02 = c4ck;
        c38494INn.A01 = 2147483646;
        c38494INn.A09 = false;
        c38494INn.A06 = c29962E3dA00;
        c38494INn.A07 = c29962E3dA002;
        c38494INn.A05 = c29684DwdA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38494INn);
        C29X c29xA0M = AbstractC22361AkM.A0M(C61692qy.A01(null, num, C28u.CENTER, 1), AbstractC165607oQ.A0s(num3, 0, AbstractC165627oS.A0B()), num, 100.0f, 0);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA003 = C61682qx.A00(c29xA0M, C0RG.A0D, 0, jA0G);
        int size = interfaceC60216UDy.size() > 1 ? interfaceC60216UDy.size() : 0;
        int iBCi = migColorScheme.BCi();
        int iBCj = migColorScheme.BCj();
        CZE cze = new CZE();
        cze.A05 = 2;
        cze.A04 = 5;
        cze.A03 = 8;
        cze.A01 = 8;
        cze.A00 = iBCi;
        cze.A02 = iBCj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24451Bg0 c24451Bg0 = new C24451Bg0();
        c24451Bg0.A01 = size;
        c24451Bg0.A00 = i;
        c24451Bg0.A03 = cze;
        c24451Bg0.A02 = c29xA003;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24451Bg0);
        AbstractC26073CQq abstractC26073CQq = (AbstractC26073CQq) AbstractC12100Xa.A0a(interfaceC60216UDy, i);
        C23924BRb c23924BRb = abstractC26073CQq != null ? abstractC26073CQq instanceof C0G ? ((C0G) abstractC26073CQq).A00 : null : null;
        Integer num4 = null;
        C29X c29xA0O = AbstractC165637oT.A0O(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0e(num3, 1)), num3, 48.0d, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA004 = C61682qx.A00(AbstractC22362AkN.A0Q(c29xA0O, AbstractC22352AkD.A00(enumC45451zD), 0), C0RG.A0H, 0, C18O.A05(enumC45451zD));
        C29X c29xA0N = AbstractC165637oT.A0N(AbstractC22361AkM.A0M(AbstractC22363AkO.A0J(null, EnumC45451zD.A06, 0), AbstractC165607oQ.A0s(C0RG.A07, 0, jA0G), num2, 1.0f, 1), AbstractC165607oQ.A0s(num3, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190002)), num, gradientDrawable, 2);
        if (c23924BRb != null) {
            FbUserSession fbUserSession = c24574Bhz.A00;
            MigColorScheme migColorScheme2 = c24574Bhz.A02;
            AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel2 = c24574Bhz.A01;
            boolean zA05 = AiBotImmersivePreviewTabViewModel.A05(aiBotImmersivePreviewTabViewModel2);
            String str = c23924BRb.A0H;
            C23924BRb c23924BRbA06 = aiBotImmersivePreviewTabViewModel2.A06();
            if (c23924BRbA06 != null && (c03r = c23924BRbA06.A0W) != null) {
                num4 = (Integer) c03r.first;
            }
            C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(aiBotImmersivePreviewTabViewModel2, 27);
            C22615AoZ c22615AoZA0w3 = AbstractC22352AkD.A0w(aiBotImmersivePreviewTabViewModel2, 28);
            C22615AoZ c22615AoZA0w4 = AbstractC22352AkD.A0w(aiBotImmersivePreviewTabViewModel2, 29);
            C22615AoZ c22615AoZA0w5 = AbstractC22352AkD.A0w(aiBotImmersivePreviewTabViewModel2, 30);
            C18O.A1M(fbUserSession, 3, migColorScheme2);
            C24750yX.A0G(str, 6);
            C24801Ble c24801Ble = new C24801Ble();
            c24801Ble.A01 = c29xA004;
            c24801Ble.A02 = c29xA0N;
            c24801Ble.A00 = fbUserSession;
            c24801Ble.A03 = migColorScheme2;
            c24801Ble.A0A = zA05;
            c24801Ble.A05 = str;
            c24801Ble.A04 = num4;
            c24801Ble.A07 = c22615AoZA0w2;
            c24801Ble.A09 = c22615AoZA0w3;
            c24801Ble.A06 = c22615AoZA0w4;
            c24801Ble.A08 = c22615AoZA0w5;
            c24882Bmx = c24801Ble;
        } else {
            C24882Bmx c24882Bmx2 = new C24882Bmx();
            c24882Bmx2.A00 = c29xA004;
            c24882Bmx2.A01 = c29xA0N;
            c24882Bmx = c24882Bmx2;
        }
        return AbstractC22358AkJ.A0S(c24882Bmx, c41681s6AgU, c2h4A0V, c29xA00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:523:0x03e0, code lost:
    
        if (r0 == false) goto L524;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:442:0x01b7 A[Catch: Exception -> 0x01e9, TryCatch #2 {Exception -> 0x01e9, blocks: (B:432:0x01a0, B:435:0x01a6, B:437:0x01ac, B:439:0x01b0, B:440:0x01b3, B:442:0x01b7, B:444:0x01be, B:446:0x01c5, B:448:0x01d1, B:450:0x01dd, B:451:0x01e1, B:452:0x01e8), top: B:785:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x039a  */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v47 */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        int i;
        C2TT c2ttA0X;
        Function0 c22450Alq;
        String scheme;
        String str;
        RecyclerView recyclerView;
        int i2;
        Object next;
        C25082BqB c25082BqB;
        long j;
        ImmutableList immutableListM410of;
        String str2;
        boolean z;
        C23335B4f c23335B4f;
        boolean zA00;
        InterfaceC10960Sg interfaceC10960Sg;
        MediaResource mediaResource;
        String str3;
        AiBotCreationViewModel aiBotCreationViewModel;
        String str4;
        String str5;
        Object value;
        BSU bsu;
        Object obj3;
        Function2 function2;
        Uri uriA04;
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData;
        C22I c22iA02;
        int i3;
        Object objA10 = obj2;
        Object obj4 = obj;
        switch (this.f984$t) {
            case 0:
                i = 5;
                c2ttA0X = AbstractC22360AkL.A0X(objA10);
                c22450Alq = new C22450Alq(c2ttA0X, i);
                return new C2K7(c22450Alq);
            case 1:
                i = 6;
                c2ttA0X = AbstractC22360AkL.A0X(objA10);
                c22450Alq = new C22450Alq(c2ttA0X, i);
                return new C2K7(c22450Alq);
            case 2:
                C120975n0 c120975n0 = (C120975n0) obj4;
                C120975n0 c120975n02 = (C120975n0) objA10;
                C24750yX.A0I(c120975n0, c120975n02);
                return Boolean.valueOf(((C120995n2) this.A00).A06(c120975n0, c120975n02));
            case 3:
                C5M7 c5m7 = (C5M7) objA10;
                C24750yX.A0G(c5m7, 1);
                final C5LK c5lk = (C5LK) this.A00;
                Integer num = c5lk.A05;
                final C5MJ c5mj = 0;
                c5mj = 0;
                if (num != null) {
                    String str6 = c5lk.A07;
                    if ((str6 != null && str6.length() != 0) || ((str = c5lk.A06) != null && str.length() != 0)) {
                        c5mj = (C5MJ) AbstractC272018e.A05(82585);
                    }
                    c5m7.A04(c5mj, str6, c5lk.A06, num.intValue());
                } else {
                    Uri uri = c5lk.A03;
                    if (uri == null || (scheme = uri.getScheme()) == null || !C24750yX.A0W("file", 1, scheme)) {
                        c5m7.A05(String.valueOf(uri));
                    } else {
                        final BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(uri.getPath()));
                        final String path = uri.getPath();
                        C5M7.A01(c5m7, C5ML.A05(new Runnable() { // from class: X.RMU
                            public static final String __redex_internal_original_name = "FbLottieCompositionFactory$$ExternalSyntheticLambda4";

                            @Override // java.lang.Runnable
                            public final void run() throws IOException {
                                AbstractC111935Mk.A04(bufferedInputStream);
                            }
                        }, path, new Callable() { // from class: X.Dio
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return C5ML.A04(bufferedInputStream, path, c5mj, c5mj);
                            }
                        }));
                    }
                }
                int i4 = c5lk.A01;
                Set set = c5m7.A0A;
                set.add(C5MP.SET_REPEAT_COUNT);
                C5MC c5mc = c5m7.A08;
                C5ME c5me = c5mc.A0U;
                c5me.setRepeatCount(i4);
                c5me.A04 = c5lk.A00;
                if (c5lk.A04 != null) {
                    c5mc.A0B(new C127275z8("**", "Fill 1"), new C50937OhJ(c5m7, new InterfaceC55616Rld() { // from class: X.5zA
                        @Override // p000X.InterfaceC55616Rld
                        public /* bridge */ /* synthetic */ Object BMd() {
                            return c5lk.A04;
                        }
                    }, 2), InterfaceC127285z9.A0a);
                }
                Animator.AnimatorListener animatorListener = c5lk.A02;
                if (animatorListener != null) {
                    c5me.addListener(animatorListener);
                }
                if (c5lk.A08) {
                    set.add(C5MP.PLAY_OPTION);
                    c5mc.A07();
                }
                c5m7.A01 = new InterfaceC161917ht() { // from class: X.5MR
                    @Override // p000X.InterfaceC161917ht
                    public /* bridge */ /* synthetic */ void onResult(Object obj5) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Failed to load Lottie animation: \n%s");
                        C5LK c5lk2 = c5lk;
                        sbA0k.append(c5lk2.A03);
                        sbA0k.append(" rawRes: ");
                        sbA0k.append(c5lk2.A05);
                        sbA0k.append(", entrypoint: ");
                        sbA0k.append(c5lk2.A07);
                        sbA0k.append(", animationName: ");
                        C18960nH.A0H("LottieComponent", AnonymousClass001.A0e(c5lk2.A06, sbA0k), (Throwable) obj5);
                    }
                };
                i = 9;
                c2ttA0X = c5m7;
                c22450Alq = new C22450Alq(c2ttA0X, i);
                return new C2K7(c22450Alq);
            case 4:
                InterfaceC10960Sg interfaceC10960Sg2 = (InterfaceC10960Sg) obj4;
                if (AbstractC22355AkG.A02(objA10) == 2) {
                    boolean zBEM = interfaceC10960Sg2.BEM();
                    interfaceC10960Sg = interfaceC10960Sg2;
                    if (zBEM) {
                        interfaceC10960Sg.DB8();
                    }
                    return C0Es.A00;
                }
                InterfaceC60066U6b interfaceC60066U6b = (InterfaceC60066U6b) this.A00;
                C53292Zf c53292Zf = AbstractC53282Ze.A06;
                C24750yX.A0D(c53292Zf);
                AbstractC57481SoE.A00(interfaceC10960Sg2, null, null, interfaceC60066U6b, c53292Zf, 0, 10);
                return C0Es.A00;
            case 5:
                InterfaceC10960Sg interfaceC10960Sg3 = (InterfaceC10960Sg) obj4;
                if (AbstractC22355AkG.A02(objA10) == 2) {
                    boolean zBEM2 = interfaceC10960Sg3.BEM();
                    interfaceC10960Sg = interfaceC10960Sg3;
                    break;
                }
                Function2 function22 = (Function2) this.A00;
                objA10 = AbstractC93734aB.A10();
                function2 = function22;
                obj3 = interfaceC10960Sg3;
                function2.invoke(obj3, objA10);
                return C0Es.A00;
            case 6:
                File file = (File) obj4;
                File file2 = (File) objA10;
                long jLastModified = (file != null ? file.lastModified() : 0L) - (file2 != null ? file2.lastModified() : 0L);
                return Integer.valueOf(jLastModified > 2147483647L ? Integer.MAX_VALUE : jLastModified < -2147483648L ? Integer.MIN_VALUE : (int) jLastModified);
            case 7:
                RecyclerView recyclerView2 = (RecyclerView) objA10;
                C24750yX.A0G(recyclerView2, 1);
                Bt3 bt3 = (Bt3) this.A00;
                recyclerView2.A19(new C23182Aya(bt3.A00, AbstractC26505Cee.A00(C29T.A03, false), bt3.A02, true));
                ((C23217Az9) recyclerView2).A1R(bt3.A01.A00);
                c22450Alq = new C22424AlO(recyclerView2, 34);
                return new C2K7(c22450Alq);
            case 8:
                ImageView imageView = (ImageView) objA10;
                C24750yX.A0G(imageView, 1);
                imageView.setImageDrawable(AbstractC22352AkD.A06(((C25276Btd) this.A00).A03.BHB()));
                c22450Alq = C29693Dwm.A02(imageView, 4);
                return new C2K7(c22450Alq);
            case 9:
                int iA01 = AnonymousClass001.A01(obj4);
                int iA012 = AnonymousClass001.A01(objA10);
                Integer num2 = C0RG.A01;
                C24750yX.A0G(num2, 0);
                AbstractC26261CaW.A00(num2, 400888951);
                B5Y b5y = (B5Y) this.A00;
                B5Y.A01(b5y);
                C34820Gfu c34820Gfu = b5y.A01;
                if (c34820Gfu != null) {
                    c34820Gfu.DDQ();
                }
                B5Y.A03(b5y, iA01, iA012);
                return C0Es.A00;
            case 10:
                C120955my c120955my = (C120955my) obj4;
                AbstractC22352AkD.A1P(objA10);
                C24750yX.A0G(c120955my, 0);
                BsJ bsJ = (BsJ) this.A00;
                int[] iArr = bsJ.A0G ? BsJ.A0O : BsJ.A0Q;
                C29Y c29y = C29X.A02;
                C29X c29xA0J = AbstractC165637oT.A0J(AbstractC22361AkM.A0Q(C0RG.A00, 0, Double.doubleToRawLongBits(250.0d)), 50.0d, 0);
                C41681s6 c41681s6 = c120955my.A00;
                return AbstractC165617oR.A0J(new C25276Btd(bsJ.A03, bsJ.A07, iArr, 6.0f), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0J);
            case 11:
                recyclerView = (RecyclerView) objA10;
                C24750yX.A0G(recyclerView, 1);
                C25252Bt7 c25252Bt7 = (C25252Bt7) this.A00;
                recyclerView.A19(new C23182Aya(c25252Bt7.A01, AbstractC26505Cee.A00(C29T.A03, true), c25252Bt7.A03, false));
                ((C23217Az9) recyclerView).A1R(c25252Bt7.A02.A00);
                i2 = 12;
                c22450Alq = C29682Dwb.A01(recyclerView, i2);
                return new C2K7(c22450Alq);
            case 12:
                mediaResource = (MediaResource) obj4;
                str3 = (String) objA10;
                aiBotCreationViewModel = ((C0C) A00(mediaResource, this)).A0A;
                String strA03 = C24750yX.A03(mediaResource.A0G);
                str4 = mediaResource.A0j;
                if (str4 == null) {
                    str4 = "";
                }
                str5 = mediaResource.A0k;
                if (str5 == null) {
                    str5 = "";
                }
                AbstractC42681u7.A02(null, null, new AiBotCreationViewModel$onVisualStyleSelected$1(aiBotCreationViewModel, strA03, str4, str5, str5, str3, null), ViewModelKt.getViewModelScope(aiBotCreationViewModel), 3);
                return C0Es.A00;
            case 13:
                MediaResource mediaResource2 = (MediaResource) obj4;
                C0C.A04((C0C) A00(mediaResource2, this), mediaResource2, (String) objA10);
                return C0Es.A00;
            case 14:
                MediaResource mediaResource3 = (MediaResource) obj4;
                String str7 = (String) objA10;
                AiBotCreationViewModel aiBotCreationViewModel2 = ((C0C) A00(mediaResource3, this)).A0A;
                if (aiBotCreationViewModel2 != null) {
                    String strA032 = C24750yX.A03(mediaResource3.A0G);
                    String str8 = mediaResource3.A0j;
                    if (str8 == null) {
                        str8 = "";
                    }
                    String str9 = mediaResource3.A0k;
                    if (str9 == null) {
                        str9 = "";
                    }
                    AbstractC42681u7.A02(null, null, new AiBotCreationViewModel$updateAvatarImage$1(aiBotCreationViewModel2, strA032, str9, null, str8, str9, str7, null, true), ViewModelKt.getViewModelScope(aiBotCreationViewModel2), 3);
                }
                return C0Es.A00;
            case 15:
                mediaResource = (MediaResource) obj4;
                str3 = (String) objA10;
                aiBotCreationViewModel = ((C0C) A00(mediaResource, this)).A0A;
                if (aiBotCreationViewModel != null) {
                    String strA033 = C24750yX.A03(mediaResource.A0G);
                    str4 = mediaResource.A0j;
                    if (str4 == null) {
                    }
                    str5 = mediaResource.A0k;
                    if (str5 == null) {
                    }
                    AbstractC42681u7.A02(null, null, new AiBotCreationViewModel$onVisualStyleSelected$1(aiBotCreationViewModel, strA033, str4, str5, str5, str3, null), ViewModelKt.getViewModelScope(aiBotCreationViewModel), 3);
                }
                return C0Es.A00;
            case 16:
                recyclerView = (RecyclerView) objA10;
                C24750yX.A0G(recyclerView, 1);
                Bt4 bt4 = (Bt4) this.A00;
                recyclerView.A19(new C23182Aya(bt4.A00, new C27377Ctq(null, C29V.A0B, C29T.A0A, null, null, null, null, 1.0f, C01882._name_removed__res_0x7f19001f, 0, C01882._name_removed__res_0x7f19001b, 0, false, false), bt4.A02, true));
                ((C23217Az9) recyclerView).A1R(bt4.A01.A00);
                i2 = 36;
                c22450Alq = C29682Dwb.A01(recyclerView, i2);
                return new C2K7(c22450Alq);
            case 17:
                ((C2JG) this.A00).A05(Dy7.A00);
                return C18N.A0g();
            case 18:
                return A02((C81583qW) obj4, ((C49502Gb) objA10).A00);
            case 19:
                SQd sQd = (SQd) objA10;
                C24750yX.A0G(sQd, 1);
                C25254Bt9 c25254Bt9 = (C25254Bt9) this.A00;
                ArrayList arrayList = c25254Bt9.A04;
                float f = c25254Bt9.A00;
                C24750yX.A0G(arrayList, 0);
                SQd.A00(sQd, arrayList, f);
                c22450Alq = C29196Doh.A00;
                return new C2K7(c22450Alq);
            case 20:
                C120955my c120955my2 = (C120955my) obj4;
                AbstractC22352AkD.A1P(objA10);
                C24750yX.A0G(c120955my2, 0);
                Bs6 bs6 = (Bs6) this.A00;
                int[] iArr2 = bs6.A0B ? Bs6.A0C : Bs6.A0D;
                C29Y c29y2 = C29X.A02;
                C29X c29xA0J2 = AbstractC165637oT.A0J(AbstractC22361AkM.A0Q(C0RG.A00, 0, Double.doubleToRawLongBits(150.0d)), 50.0d, 0);
                C41681s6 c41681s62 = c120955my2.A00;
                return AbstractC165617oR.A0J(new C25276Btd(bs6.A02, bs6.A04, iArr2, 6.0f), c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA0J2);
            case 21:
                boolean zA1U = AnonymousClass001.A1U(obj4);
                CL4 cl4 = (CL4) objA10;
                C24750yX.A0G(cl4, 1);
                ManageAiDigestSettingsBottomSheetFragment manageAiDigestSettingsBottomSheetFragment = (ManageAiDigestSettingsBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                LithoView lithoViewA1d = manageAiDigestSettingsBottomSheetFragment.A1d();
                C27633Cz0 c27633Cz0 = manageAiDigestSettingsBottomSheetFragment.A00;
                if (c27633Cz0 != null) {
                    lithoViewA1d.A11(c27633Cz0.A00(cl4, manageAiDigestSettingsBottomSheetFragment.A1U(), zA1U));
                    return C0Es.A00;
                }
                str2 = "baseSettingsHelper";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 22:
                boolean zA1U2 = AnonymousClass001.A1U(obj4);
                CL4 cl42 = (CL4) objA10;
                C24750yX.A0G(cl42, 1);
                C25718C6p c25718C6p = (C25718C6p) this.A00;
                LithoView lithoView = ((AbstractC25831CFz) c25718C6p).A01;
                if (lithoView != null && c25718C6p.getContext() != null) {
                    c25718C6p.A1c();
                    C41681s6 c41681s63 = lithoView.A0A;
                    C27357CtL c27357CtL = new C27357CtL(null, S2B.A01, C28261DSh.A00(c25718C6p, 26), null, 2132026412, 0, false, true, false);
                    C27633Cz0 c27633Cz02 = c25718C6p.A01;
                    if (c27633Cz02 != null) {
                        AbstractC22354AkF.A1I(c27633Cz02.A00(cl42, AbstractC22354AkF.A0k(c25718C6p), zA1U2), c41681s63, lithoView, c25718C6p, c27357CtL);
                    }
                    str2 = "baseSettingsHelper";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 23:
                C120955my c120955my3 = (C120955my) obj4;
                MetaAiDigestSuggestedAction metaAiDigestSuggestedAction = (MetaAiDigestSuggestedAction) objA10;
                boolean zA0Q = C24750yX.A0Q(0, c120955my3, metaAiDigestSuggestedAction);
                C25089BqI c25089BqI = (C25089BqI) this.A00;
                String str10 = metaAiDigestSuggestedAction.A00;
                long j2 = C25089BqI.A09;
                Iterator it = c25089BqI.A05.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (C24750yX.areEqual(((MetaAiDigestSuggestedAction) next).A00, str10)) {
                        }
                    } else {
                        next = null;
                    }
                }
                C29Y c29y3 = C29X.A02;
                C29X c29xA0P = AbstractC22361AkM.A0P(null, C22403Al3.A02(c25089BqI, next, 41));
                long jA0E = AbstractC165627oS.A0E();
                int iBCK = c25089BqI.A00.BCK();
                long jA0H = AbstractC165627oS.A0H();
                C41681s6 c41681s64 = c120955my3.A00;
                C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s64, zA0Q);
                AbstractC22361AkM.A1L(c120955my3, c6g4A0O, iBCK, jA0E);
                AbstractC22360AkL.A1H(c120955my3, c6g4A0O, jA0H);
                c6g4A0O.A2X(0);
                c6g4A0O.A2c(0);
                c6g4A0O.A2b(0);
                AbstractC22361AkM.A1N(c6g4A0O, false);
                return AbstractC22359AkK.A0Q(AbstractC165607oQ.A0c(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, C29W.A04, EnumC49722Gy.A04, C29V.A0B, null, C29T.A03, c25089BqI.A00, null, str10, null, null, 1.0f, Float.MAX_VALUE, zA0Q ? 1 : 0, zA0Q, false, zA0Q, false, false, false, false), c41681s64, AbstractC165627oS.A0V(c41681s64), C61682qx.A00(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC22359AkK.A07()), 0, C25089BqI.A09), C0RG.A0C, 0, AbstractC26269Cae.A00(c120955my3))), c29xA0P, c6g4A0O);
            case 24:
                C120955my c120955my4 = (C120955my) obj4;
                C0BU c0bu = (C0BU) objA10;
                boolean zA0Q2 = C24750yX.A0Q(0, c120955my4, c0bu);
                int i5 = c0bu.A00;
                MetaAiDigestContentRow metaAiDigestContentRow = (MetaAiDigestContentRow) c0bu.A01;
                C25076Bq5 c25076Bq5 = (C25076Bq5) this.A00;
                long j3 = C25076Bq5.A09;
                GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(0);
                gradientDrawableA09.setCornerRadius(AbstractC165637oT.A05(c120955my4, 16.0d));
                MigColorScheme migColorScheme = c25076Bq5.A02;
                gradientDrawableA09.setColor(migColorScheme.B7V());
                C29Y c29y4 = C29X.A02;
                Integer num3 = C0RG.A00;
                C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num3, gradientDrawableA09, 2));
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0P(c29xA0d, AbstractC22352AkD.A00(enumC45451zD), 0), C0RG.A04, new C22691Apr(i5 + 1, 5, c25076Bq5), 2);
                C41681s6 c41681s65 = c120955my4.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s65);
                C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
                AbstractC22354AkF.A1E(c53eA0L, metaAiDigestContentRow.A00.A00);
                C53G c53gA0E = AbstractC165607oQ.A0E();
                long j4 = C25076Bq5.A08;
                ((HTF) c53gA0E).A05 = C53U.A01(AbstractC22358AkJ.A01(c2h4A0V, j4), AbstractC22358AkJ.A01(c2h4A0V, j4), AbstractC22358AkJ.A01(c2h4A0V, j4), AbstractC22358AkJ.A01(c2h4A0V, j4));
                AbstractC22352AkD.A1F(c53gA0E);
                AbstractC165617oR.A18(c53eA0L, c53gA0E);
                c53eA0L.A2T("DigestSummaryComponent");
                long j5 = C25076Bq5.A09;
                C29X c29xA00 = C61682qx.A00(null, num3, 0, j5);
                Integer num4 = C0RG.A0C;
                AbstractC49322Fi.A00(c53eA0L, AbstractC22360AkL.A0U(C61682qx.A00(c29xA00, num4, 0, j5), num4, zA0Q2 ? 1 : 0));
                AbstractC22356AkH.A1B(c53eA0L, c2h4A0V);
                return AbstractC165617oR.A0J(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0H(C61672qw.A00(null, C0RG.A01, 1.0f, zA0Q2 ? 1 : 0), AbstractC22352AkD.A00(enumC45451zD), 0), C29W.A04, EnumC49722Gy.A03, C29V.A09, null, C29T.A02, migColorScheme, null, metaAiDigestContentRow.A01, null, null, 1.0f, Float.MAX_VALUE, 2, zA0Q2, false, zA0Q2, false, false, false, false), c41681s65, c2h4A0V, c29xA01);
            case 25:
                ((C25112Bqf) A00(obj4, this)).A07.invoke(obj4);
                return C0Es.A00;
            case 26:
                boolean zA1a = AbstractC22360AkL.A1a(objA10, obj4);
                C0WC c0wc = ((C23137Axo) ((C6Z) this.A00).A05.getValue()).A02;
                Set setA0w = AbstractC12100Xa.A0w(((BSU) c0wc.getValue()).A05);
                if (zA1a) {
                    setA0w.add(obj4);
                } else {
                    setA0w.remove(obj4);
                }
                do {
                    value = c0wc.getValue();
                    bsu = (BSU) value;
                } while (!c0wc.AH4(value, BSU.A00(bsu, bsu.A00, bsu.A01, setA0w, bsu.A06)));
                return C0Es.A00;
            case 27:
                MemoryData memoryData = (MemoryData) objA10;
                C24750yX.A0G(memoryData, 1);
                C24465BgE c24465BgE = (C24465BgE) this.A00;
                return new C24986Bod(c24465BgE.A00, c24465BgE.A01, memoryData, c24465BgE.A02, c24465BgE.A04);
            case 28:
                function2 = ((C24753Bks) A00(obj4, this)).A07;
                obj3 = obj4;
                function2.invoke(obj3, objA10);
                return C0Es.A00;
            case 29:
                BRJ brj = (BRJ) obj4;
                Fragment fragment = (Fragment) objA10;
                C24750yX.A0I(brj, fragment);
                AiBotNuxLeftNavFragment aiBotNuxLeftNavFragment = (AiBotNuxLeftNavFragment) this.A00;
                C4CP c4cp = aiBotNuxLeftNavFragment.A00;
                if (c4cp != null) {
                    c4cp.Cfa(fragment, brj, aiBotNuxLeftNavFragment.A1S() == C2ON.A0d ? EnumC680738j.MENU_TAB : EnumC680738j.LEFT_NAV);
                }
                return C0Es.A00;
            case 30:
            case 31:
            default:
                ((InterfaceC141096ir) A00(obj4, this)).Cv6(C5QV.A0b, AbstractC22358AkJ.A0r(ImmutableList.builder(), obj4));
                return C0Es.A00;
            case 32:
                C120955my c120955my5 = (C120955my) obj4;
                BQ6 bq6 = (BQ6) objA10;
                boolean zA0Q3 = C24750yX.A0Q(0, c120955my5, bq6);
                C29Y c29y5 = C29X.A02;
                C29X c29xA002 = C61682qx.A00(null, C0RG.A07, 0, AbstractC165617oR.A05());
                C24076BZx c24076BZx = (C24076BZx) this.A00;
                C41681s6 c41681s66 = c120955my5.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s66);
                long jA0G = AbstractC165627oS.A0G();
                Integer num5 = C0RG.A0G;
                C29X c29xA003 = C61682qx.A00(null, num5, 0, jA0G);
                String str11 = bq6.A04;
                C29W c29w = C29W.A04;
                C29T c29t = C29T.A0C;
                C29V c29v = C29V.A09;
                MigColorScheme migColorScheme2 = c24076BZx.A00;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA003, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, str11, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA0Q3, false, zA0Q3, false, false, false, false));
                return AbstractC165607oQ.A0Y(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num5, 0, jA0G), c29w, enumC49722Gy, C29V.A0B, null, C29T.A04, migColorScheme2, null, bq6.A03, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA0Q3, false, zA0Q3, false, false, false, false), c41681s66, c2h4A0V2, c29xA002);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Context context = (Context) obj4;
                BQM bqm = (BQM) objA10;
                boolean zA0Q4 = C24750yX.A0Q(0, context, bqm);
                C74 c74 = (C74) this.A00;
                ((C26198CYe) C273418w.A0D(c74.A07)).A00(c74.requireContext(), bqm, AbstractC22355AkG.A0E(c74));
                String str12 = bqm.A05;
                if (str12 != null) {
                    try {
                        uriA04 = C0C4.A04(str12);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 != null) {
                        try {
                            mediaPlayer = c74.A00;
                        } catch (Exception unused2) {
                            C26198CYe c26198CYe = (C26198CYe) C273418w.A0D(c74.A07);
                            C25867CHn c25867CHn = C25867CHn.A00;
                            C24750yX.A0G(c25867CHn, 0);
                            AbstractC22356AkH.A1U(c26198CYe.A03, c25867CHn);
                            C18960nH.A0E(C74.__redex_internal_original_name, " Failed to play the audio");
                        }
                        if (mediaPlayer != null) {
                            if (mediaPlayer.isPlaying()) {
                                MediaPlayer mediaPlayer3 = c74.A00;
                                if (mediaPlayer3 != null) {
                                    mediaPlayer3.stop();
                                    mediaPlayer2 = c74.A00;
                                    if (mediaPlayer2 != null) {
                                    }
                                }
                            } else {
                                mediaPlayer2 = c74.A00;
                                if (mediaPlayer2 != null) {
                                    mediaPlayer2.reset();
                                    MediaPlayer mediaPlayer4 = c74.A00;
                                    if (mediaPlayer4 != null) {
                                        mediaPlayer4.setDataSource(context, uriA04);
                                        MediaPlayer mediaPlayer5 = c74.A00;
                                        if (mediaPlayer5 != null) {
                                            mediaPlayer5.setOnPreparedListener(new DDQ(c74, 0));
                                            MediaPlayer mediaPlayer6 = c74.A00;
                                            if (mediaPlayer6 != null) {
                                                mediaPlayer6.setOnCompletionListener(new DDO(c74, zA0Q4 ? 1 : 0));
                                                MediaPlayer mediaPlayer7 = c74.A00;
                                                if (mediaPlayer7 != null) {
                                                    mediaPlayer7.prepareAsync();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return C0Es.A00;
                        }
                        C24750yX.A0O("audioPlayer");
                        throw C0RU.createAndThrow();
                    }
                }
                C2J8 c2j8A0d = AbstractC22357AkI.A0d(c74.A05);
                Object value2 = c74.A08.getValue();
                String str13 = bqm.A02;
                Bundle bundle = c74.mArguments;
                ThreadKey threadKeyA0T = bundle != null ? AbstractC22355AkG.A0T(bundle) : null;
                ThreadKey threadKey = threadKeyA0T != null ? threadKeyA0T : null;
                Bundle bundle2 = c74.mArguments;
                C2ON c2onA0H = AbstractC22356AkH.A0H(bundle2 != null ? bundle2.getSerializable("entry_point") : null);
                C24750yX.A0G(value2, 0);
                C2J8.A05(c2onA0H, EnumC77263iL.A01, null, c2j8A0d, false, str13, threadKey != null ? C18O.A0g(threadKey) : null, null, 0, 37, 7);
                return C0Es.A00;
            case 34:
                BTL btl = (BTL) objA10;
                C24750yX.A0G(btl, 1);
                C137866d0 c137866d0 = ((C195429Jp) this.A00).A00;
                String str14 = btl.A00;
                C137856cz c137856cz = c137866d0.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c137856cz.A0A;
                c1ye.A05(AbstractC93724aA.A00(400), "getComponent");
                try {
                    try {
                        try {
                            if (str14.equals("cart") && C137856cz.A02(c137856cz)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04(AbstractC93724aA.A00(402), "getComponent");
                                BuyerPersistentNavigationCartImplementation buyerPersistentNavigationCartImplementation = c137856cz.A01;
                                Context context2 = buyerPersistentNavigationCartImplementation.A00;
                                c25082BqB = new C25082BqB(context2, buyerPersistentNavigationCartImplementation.A01, EnumC34131dQ.A6s, (MigColorScheme) C273318u.A05(context2, 66203), (Number) btl.A02, C18N.A0t(context2, 2132019595), C29673DwS.A00(buyerPersistentNavigationCartImplementation, 5), btl.A01);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else if (str14.equals(AbstractC165597oP.A00(78)) && C137856cz.A03(c137856cz)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04(AbstractC93724aA.A00(403), "getComponent");
                                BuyerPersistentNavigationCatalogImplementation buyerPersistentNavigationCatalogImplementation = c137856cz.A02;
                                Context context3 = buyerPersistentNavigationCatalogImplementation.A00;
                                c25082BqB = new C25082BqB(context3, buyerPersistentNavigationCatalogImplementation.A01, EnumC34131dQ.A6r, (MigColorScheme) C273318u.A05(context3, 66203), (Number) btl.A02, C18N.A0t(context3, 2132019600), C29673DwS.A00(buyerPersistentNavigationCatalogImplementation, 6), btl.A01);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else if (str14.equals("book_now") && C137856cz.A01(c137856cz)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04(AbstractC93724aA.A00(401), "getComponent");
                                BuyerPersistentNavigationBookNowImplementation buyerPersistentNavigationBookNowImplementation = c137856cz.A00;
                                Context context4 = buyerPersistentNavigationBookNowImplementation.A00;
                                c25082BqB = new C25082BqB(context4, buyerPersistentNavigationBookNowImplementation.A01, EnumC34131dQ.A1T, (MigColorScheme) C273318u.A05(context4, 66203), (Number) btl.A02, C18N.A0t(context4, 2132019594), C29673DwS.A00(buyerPersistentNavigationBookNowImplementation, 4), btl.A01);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else {
                                if (!str14.equals("get_quote") || !C137856cz.A04(c137856cz)) {
                                    if (!str14.equals("info") || !C137856cz.A05(c137856cz)) {
                                        return null;
                                    }
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04(AbstractC93724aA.A00(405), "getComponent");
                                    throw AnonymousClass001.A0R("context");
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04(AbstractC93724aA.A00(404), "getComponent");
                                BuyerPersistentNavigationGetQuoteImplementation buyerPersistentNavigationGetQuoteImplementation = c137856cz.A03;
                                Context context5 = buyerPersistentNavigationGetQuoteImplementation.A00;
                                c25082BqB = new C25082BqB(context5, buyerPersistentNavigationGetQuoteImplementation.A01, EnumC34131dQ.A2j, (MigColorScheme) C273318u.A05(context5, 66203), (Number) btl.A02, C18N.A0t(context5, 2132019598), C29673DwS.A00(buyerPersistentNavigationGetQuoteImplementation, 7), btl.A01);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            }
                            return c25082BqB;
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    c1ye.A00();
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                boolean zA0Q5 = C24750yX.A0Q(0, obj4, objA10);
                CommunityMessagingThreadSummary communityMessagingThreadSummary = (CommunityMessagingThreadSummary) objA10;
                CommunityMessagingThreadSummary communityMessagingThreadSummary2 = (CommunityMessagingThreadSummary) obj4;
                C27341Ct0 c27341Ct0 = new C27341Ct0();
                boolean z2 = communityMessagingThreadSummary2.A07;
                if (!z2 || !communityMessagingThreadSummary.A07) {
                    c27341Ct0.A06 = false;
                    c27341Ct0.A05 = zA0Q5;
                    String str15 = communityMessagingThreadSummary2.A04;
                    if (str15 == null) {
                        str15 = communityMessagingThreadSummary.A04;
                    }
                    c27341Ct0.A03 = str15;
                    String str16 = communityMessagingThreadSummary2.A02;
                    if (str16 == null) {
                        str16 = communityMessagingThreadSummary.A02;
                    }
                    c27341Ct0.A01 = str16;
                }
                if (z2 && communityMessagingThreadSummary.A07) {
                    c27341Ct0.A06 = zA0Q5;
                }
                return new CommunityMessagingThreadSummary(c27341Ct0);
            case 36:
                CJL cjl = (CJL) obj4;
                InterfaceC78183kB interfaceC78183kB = (InterfaceC78183kB) objA10;
                C24750yX.A0G(cjl, 0);
                int iOrdinal = cjl.ordinal();
                str2 = "defaultChannelImage";
                z = false;
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            throw C18N.A16();
                        }
                    } else if (interfaceC78183kB != null) {
                        c23335B4f = (C23335B4f) this.A00;
                        if (C2TH.A07(c23335B4f.A08)) {
                            ImmutableList immutableList = AbstractC26635Ch0.A00;
                            zA00 = false;
                            ImmutableList immutableListBMH = interfaceC78183kB.BMH(0, 0);
                            C24750yX.A0C(immutableListBMH);
                            if (!(immutableListBMH instanceof Collection) || !immutableListBMH.isEmpty()) {
                                Iterator<E> it2 = immutableListBMH.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        Object next2 = it2.next();
                                        ImmutableList immutableList2 = AbstractC26635Ch0.A00;
                                        C24750yX.A0D(immutableList2);
                                        if (!(immutableList2 instanceof Collection) || !immutableList2.isEmpty()) {
                                            Iterator<E> it3 = immutableList2.iterator();
                                            while (it3.hasNext()) {
                                                Object next3 = it3.next();
                                                String strA034 = C24750yX.A03(next2);
                                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                                sbA0k.append('_');
                                                sbA0k.append(next3);
                                                if (AbstractC18130li.A0V(strA034, AnonymousClass001.A0g(sbA0k, '_'), false)) {
                                                    zA00 = true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            zA00 = AbstractC27715D1a.A00(interfaceC78183kB);
                        }
                        if (!zA00) {
                        }
                    }
                    return Boolean.valueOf(z);
                }
                c23335B4f = (C23335B4f) this.A00;
                String str17 = c23335B4f.A0B;
                ImmutableList immutableList3 = c23335B4f.A0A;
                E6N e6n = c23335B4f.A05;
                if (e6n != null) {
                    if (!AbstractC26309CbI.A00(e6n, (C22937Au9) C273418w.A0D(c23335B4f.A0G), str17, immutableList3)) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                CJL cjl2 = (CJL) obj4;
                InterfaceC78183kB interfaceC78183kB2 = (InterfaceC78183kB) objA10;
                C24750yX.A0G(cjl2, 0);
                int iOrdinal2 = cjl2.ordinal();
                z = true;
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            throw C18N.A16();
                        }
                    } else if (interfaceC78183kB2 != null && (!AbstractC27715D1a.A00(interfaceC78183kB2))) {
                        C23350B4w c23350B4w = (C23350B4w) this.A00;
                        String str18 = c23350B4w.A06;
                        ImmutableList immutableList4 = c23350B4w.A05;
                        E6N e6n2 = c23350B4w.A03;
                        if (e6n2 == null) {
                            str2 = "defaultChannelImage";
                            C24750yX.A0O(str2);
                            throw C0RU.createAndThrow();
                        }
                        if (AbstractC26309CbI.A00(e6n2, (C22937Au9) C273418w.A0D(c23350B4w.A0D), str18, immutableList4)) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ThreadSummary threadSummary = (ThreadSummary) obj4;
                boolean zA1a2 = AbstractC22360AkL.A1a(objA10, threadSummary);
                ChannelJoiningBottomSheetDialogFragment channelJoiningBottomSheetDialogFragment = (ChannelJoiningBottomSheetDialogFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C27323Csd c27323Csd = channelJoiningBottomSheetDialogFragment.A01;
                if (c27323Csd != null) {
                    ((G9L) C273418w.A0D(c27323Csd.A03.A01)).A00(c27323Csd.A00, c27323Csd.A01, threadSummary, C22408Al8.A08(c27323Csd.A04, c27323Csd.A05, 27), zA1a2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C120955my c120955my6 = (C120955my) obj4;
                ThreadSummary threadSummary2 = (ThreadSummary) objA10;
                C18O.A1K(c120955my6, 0, threadSummary2);
                C58H c58hA05 = C58G.A05(c120955my6.A00);
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                C24484BgX c24484BgX = (C24484BgX) this.A00;
                c1083656wA0c.A05(c24484BgX.A02);
                c1083656wA0c.A00 = threadSummary2.A0i.A0w();
                Uri uri2 = threadSummary2.A0S;
                c1083656wA0c.A03 = uri2 != null ? AbstractC157497a8.A01(uri2, AbstractC53282Ze.A06, EnumC53302Zg.CIRCULAR, c24484BgX.A02, "", 0) : null;
                String str19 = threadSummary2.A1s;
                if (str19 == null) {
                    throw AnonymousClass001.A0O();
                }
                c1083656wA0c.A08(str19);
                PendingJoinRequestsCountMetadata pendingJoinRequestsCountMetadata = (PendingJoinRequestsCountMetadata) threadSummary2.B06().A00(PendingJoinRequestsCountMetadata.A01);
                if (pendingJoinRequestsCountMetadata != null) {
                    long j6 = pendingJoinRequestsCountMetadata.A00;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    String strValueOf = String.valueOf(j6);
                    MigColorScheme migColorScheme3 = c24484BgX.A02;
                    builder.add((Object) new C5BU(C29V.A0B, C29T.A03, migColorScheme3, strValueOf, C01882._name_removed__res_0x7f19002d));
                    C24750yX.A0G(migColorScheme3, 0);
                    builder.add((Object) AbstractC22601AoK.A01(EnumC45771zl.SIZE_24, migColorScheme3, ""));
                    immutableListM410of = builder.build();
                } else {
                    immutableListM410of = ImmutableList.m410of();
                }
                C24750yX.A0C(immutableListM410of);
                c1083656wA0c.A06(immutableListM410of);
                AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c);
                AbstractC165617oR.A1L(c58hA05, new C29969E3k(9, threadSummary2, c24484BgX));
                return c58hA05.A2N();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                BQW bqw = (BQW) objA10;
                C24750yX.A0G(bqw, 1);
                C24345BeI c24345BeI = (C24345BeI) this.A00;
                return new C25157BrO(c24345BeI.A00, bqw, c24345BeI.A01, c24345BeI.A02);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C120955my c120955my7 = (C120955my) obj4;
                QuickReplyItem quickReplyItem = (QuickReplyItem) objA10;
                C24750yX.A0I(c120955my7, quickReplyItem);
                return C24991Boi.A05(c120955my7, (C24991Boi) this.A00, quickReplyItem);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                BR7 br7 = (BR7) obj4;
                boolean zA1U3 = AnonymousClass001.A1U(objA10);
                C24750yX.A0G(br7, 0);
                C23151Ay3 c23151Ay3A0Y = AbstractC22359AkK.A0Y(this.A00);
                E6P e6p = (E6P) c23151Ay3A0Y.A06.getValue();
                if (e6p instanceof BVA) {
                    ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = c23151Ay3A0Y.A01;
                    Set set2 = thirdPartyAppsSettingsRepository.A0B;
                    if (zA1U3) {
                        if (set2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        set2.add(Integer.valueOf(br7.A00));
                    } else {
                        if (set2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        set2.remove(Integer.valueOf(br7.A00));
                    }
                    C0WC c0wc2 = c23151Ay3A0Y.A04;
                    BVA bva = (BVA) e6p;
                    Set set3 = thirdPartyAppsSettingsRepository.A0B;
                    if (set3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Set setA0x = AbstractC12100Xa.A0x(set3);
                    List list = bva.A01;
                    boolean z3 = bva.A03;
                    boolean z4 = bva.A02;
                    C18O.A1K(list, 0, setA0x);
                    c0wc2.DG3(new BVA(setA0x, list, z3, z4));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C3K c3k = (C3K) obj4;
                AbstractC93744aC.A0O(((EbOneTimeCodeGenerateFlowViewData) A00(c3k, this)).A08).flowMarkPoint(c3k.A00, "OTC_GENERATE_CONFIRMATION_DIALOG");
                return C0Es.A00;
            case 44:
                C3H c3h = (C3H) obj4;
                C24750yX.A0G(c3h, 0);
                EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData2 = (EbOneTimeCodeGenerateFlowViewData) this.A00;
                AbstractC93744aC.A0O(ebOneTimeCodeGenerateFlowViewData2.A08).flowEndCancel(c3h.A00, CancelReason.USER_CANCELLED);
                ebOneTimeCodeGenerateFlowViewData2.A0B.getValue();
                FbUserSession fbUserSession = ebOneTimeCodeGenerateFlowViewData2.A01;
                Context context6 = ebOneTimeCodeGenerateFlowViewData2.A00;
                C22452Als c22452AlsA00 = C22452Als.A00(ebOneTimeCodeGenerateFlowViewData2, 16);
                C18O.A1K(fbUserSession, 0, context6);
                C26399Ccq.A00(context6, fbUserSession, "login_activities", c22452AlsA00);
                return C0Es.A00;
            case 45:
                C3L c3l = (C3L) obj4;
                ebOneTimeCodeGenerateFlowViewData = (EbOneTimeCodeGenerateFlowViewData) A00(c3l, this);
                AbstractC93744aC.A0O(ebOneTimeCodeGenerateFlowViewData.A08).flowMarkPoint(c3l.A00, "OTC_GENERATE_LOADING_DIALOG");
                c22iA02 = ((C5LH) C273418w.A0D(ebOneTimeCodeGenerateFlowViewData.A09)).A02(EbOneTimeCodeGenerateFlowViewData.A0C, AbstractC22361AkM.A0s(ebOneTimeCodeGenerateFlowViewData.A0A), null);
                i3 = 17;
                C27991DHn.A00(c22iA02, ebOneTimeCodeGenerateFlowViewData, i3);
                return C0Es.A00;
            case 46:
                C3L c3l2 = (C3L) obj4;
                C23893BPv c23893BPv = (C23893BPv) objA10;
                C24750yX.A0I(c3l2, c23893BPv);
                return new BTS(3, new C3M(c23893BPv.A01, c23893BPv.A00, c3l2.A00), (Object) null);
            case 47:
                C24750yX.A0G(obj4, 0);
                return new BTS(3, C3E.A00, (Object) null);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C3G c3g = (C3G) obj4;
                EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData3 = (EbOneTimeCodeGenerateFlowViewData) A00(c3g, this);
                AbstractC93744aC.A0O(ebOneTimeCodeGenerateFlowViewData3.A08).flowEndCancel(c3g.A00, CancelReason.USER_CANCELLED);
                AbstractC22357AkI.A0G(ebOneTimeCodeGenerateFlowViewData3.A07).A01(ebOneTimeCodeGenerateFlowViewData3.A02, AnonymousClass001.A0K());
                return C0Es.A00;
            case 49:
                C3M c3m = (C3M) obj4;
                ebOneTimeCodeGenerateFlowViewData = (EbOneTimeCodeGenerateFlowViewData) A00(c3m, this);
                AbstractC93744aC.A0O(ebOneTimeCodeGenerateFlowViewData.A08).flowMarkPoint(c3m.A00, "OTC_GENERATE_CODE_DIALOG");
                c22iA02 = ((C5LH) C273418w.A0D(ebOneTimeCodeGenerateFlowViewData.A09)).A03(EbOneTimeCodeGenerateFlowViewData.A0C, c3m.A02, AbstractC22361AkM.A0s(ebOneTimeCodeGenerateFlowViewData.A0A), null, c3m.A01);
                i3 = 16;
                C27991DHn.A00(c22iA02, ebOneTimeCodeGenerateFlowViewData, i3);
                return C0Es.A00;
        }
    }
}
