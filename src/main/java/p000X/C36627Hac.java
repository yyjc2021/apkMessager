package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.secure.securewebview.SecureWebView;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplySendEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerLoggingEvent;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.MoreExecutors;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hac */
/* loaded from: classes8.dex */
public final class C36627Hac extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f2162$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36627Hac(int i, Object obj, Object obj2) {
        super(2);
        this.f2162$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    private final void A00(String str, String str2) {
        C24750yX.A0G(str, 0);
        C137236bs c137236bs = (C137236bs) this.A00;
        String string = C51R.A03.toString();
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 3);
        QuickReplySendEvent quickReplySendEvent = new QuickReplySendEvent();
        quickReplySendEvent.A03 = str;
        quickReplySendEvent.A05 = string;
        quickReplySendEvent.A01 = num;
        quickReplySendEvent.A04 = str2;
        quickReplySendEvent.A02 = null;
        quickReplySendEvent.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, quickReplySendEvent);
        InterfaceC30152EAm interfaceC30152EAm = (InterfaceC30152EAm) this.A01;
        if (interfaceC30152EAm != null) {
            interfaceC30152EAm.CTQ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:473:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:672:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x05c7 A[PHI: r2
      0x05c7: PHI (r2v40 int) = (r2v36 int), (r2v43 int) binds: [B:674:0x05c5, B:671:0x05b3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Resources.NotFoundException, IOException {
        Function0 function0A03;
        Integer num;
        C120955my c120955my;
        C1GB c1gb;
        Integer num2;
        InputStream inputStreamOpenRawResource;
        int i;
        Object value;
        C41784JnU c41784JnU;
        ImagineGeneratedMedia imagineGeneratedMedia;
        EnumC39826IvX enumC39826IvX;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        String str;
        boolean z;
        ImagineError.Unknown unknown;
        JUH juh;
        IQ7 iq7;
        InterfaceC881248q interfaceC881248q;
        Object obj3;
        boolean z2;
        InterfaceC44169KsD interfaceC44169KsD;
        ImagineGeneratedMedia imagineGeneratedMedia3;
        ImagineGeneratedMedia imagineGeneratedMedia4;
        String str2;
        boolean z3;
        ImagineError.Unknown unknown2;
        JUH juh2;
        C41744Jmp c41744Jmp;
        IR6 ir6;
        InterfaceC881248q interfaceC881248q2;
        Function2 function2;
        Object objValueOf;
        ClipboardManager clipboardManager;
        int iA01;
        int i2;
        C4H5 c4h5;
        switch (this.f2162$t) {
            case 0:
                CEq cEq = (CEq) obj2;
                C24750yX.A0G(cEq, 1);
                ComponentTree componentTree = (ComponentTree) AbstractC22352AkD.A0n(this.A00);
                C24750yX.A0G(componentTree, 0);
                LithoView lithoView = (LithoView) cEq.A00.getValue();
                if (lithoView.A00 != componentTree) {
                    lithoView.A12(componentTree);
                }
                cEq.A01(((C25271BtR) this.A01).A00);
                function0A03 = new C29675DwU(cEq, 14);
                return new C2K7(function0A03);
            case 1:
                A00((String) obj, (String) obj2);
                return C0Es.A00;
            case 2:
                String strA0w = AbstractC22356AkH.A0w(obj2);
                C41998JtT c41998JtT = ((IO6) this.A01).A09;
                c41998JtT.A01 = strA0w;
                J0S j0s = (J0S) c41998JtT.A07.getValue();
                if (j0s instanceof C39051IfN) {
                    C39051IfN c39051IfN = (C39051IfN) j0s;
                    C41998JtT.A03(c41998JtT, c39051IfN.A02, c39051IfN.A03);
                }
                AbstractC22355AkG.A1P((C2JG) this.A00, AbstractC18130li.A0Q(strA0w));
                return C0Es.A00;
            case 3:
                Emoji emoji = (Emoji) obj2;
                C24750yX.A0G(emoji, 1);
                C24708Bk9 c24708Bk9 = (C24708Bk9) this.A01;
                return new C25053Bpi(c24708Bk9.A03, emoji, c24708Bk9.A05, (Function0) this.A00, c24708Bk9.A00, c24708Bk9.A02, c24708Bk9.A06);
            case 4:
                String str3 = (String) obj2;
                i2 = 1;
                C24750yX.A0G(str3, 1);
                ((C27857DAn) this.A00).A09(str3);
                c4h5 = ((C24861Bmc) this.A01).A0C;
                COQ coq = COQ.A09;
                ImmutableMap immutableMap = RegularImmutableMap.A03;
                C24750yX.A0G(immutableMap, i2);
                c4h5.ARf(new StickerLoggingEvent(coq, immutableMap));
                return C0Es.A00;
            case 5:
                C120955my c120955my2 = (C120955my) obj;
                C0BU c0bu = (C0BU) obj2;
                boolean zA0U = C24750yX.A0U(c120955my2, c0bu);
                BZS bzsA05 = C25482BxK.A05(c120955my2.A00);
                C24856BmX c24856BmX = (C24856BmX) this.A01;
                bzsA05.A2Q(c24856BmX.A03);
                Object obj4 = c0bu.A01;
                bzsA05.A2R((Sticker) obj4);
                bzsA05.A27(obj4);
                boolean z4 = c24856BmX.A0F;
                C25482BxK c25482BxK = bzsA05.A01;
                c25482BxK.A0H = z4;
                c25482BxK.A0G = zA0U;
                COR cor = c24856BmX.A07;
                c25482BxK.A0C = cor;
                c25482BxK.A05 = c24856BmX.A02;
                c25482BxK.A04 = c24856BmX.A01;
                int iA0D = AbstractC36436HSr.A0D(cor, zA0U ? 1 : 0);
                CKJ ckj = iA0D != 4 ? iA0D != 10 ? CKJ.A08 : CKJ.A02 : CKJ.A05;
                C25482BxK c25482BxK2 = bzsA05.A01;
                c25482BxK2.A0E = ckj;
                c25482BxK2.A09 = c24856BmX.A04;
                c25482BxK2.A0B = c24856BmX.A05;
                bzsA05.A2P(c0bu.A00);
                c25482BxK2.A0D = c24856BmX.A08;
                c25482BxK2.A01 = C01882._name_removed__res_0x7f190004;
                bzsA05.A01.A08 = AbstractC165607oQ.A0b(new C22405Al5(this.A00, 31));
                return bzsA05.A2N();
            case 6:
                String str4 = (String) obj2;
                i2 = 1;
                C24750yX.A0G(str4, 1);
                ((C27857DAn) this.A00).A09(str4);
                c4h5 = ((C24859Bma) this.A01).A0B;
                COQ coq2 = COQ.A09;
                ImmutableMap immutableMap2 = RegularImmutableMap.A03;
                C24750yX.A0G(immutableMap2, i2);
                c4h5.ARf(new StickerLoggingEvent(coq2, immutableMap2));
                return C0Es.A00;
            case 7:
                C479229a c479229a = (C479229a) obj;
                long j = ((C49502Gb) obj2).A00;
                C24750yX.A0G(c479229a, 0);
                C44301x5 c44301x5 = new C44301x5();
                C24713BkE c24713BkE = (C24713BkE) this.A01;
                C1GB c1gb2 = c24713BkE.A03;
                C41681s6 c41681s6 = c479229a.A06;
                AbstractC22360AkL.A1E(c1gb2, c41681s6, c44301x5, 0);
                int iA05 = AbstractC22360AkL.A05(c479229a, c24713BkE.A00);
                boolean z5 = c24713BkE.A06;
                if (z5) {
                    int i3 = c24713BkE.A02;
                    if ((i3 - c44301x5.A00) - iA05 >= 0) {
                        if (!z5) {
                            i3 = c24713BkE.A02;
                            if (i3 + c24713BkE.A01 + c44301x5.A00 + iA05 <= C49502Gb.A00(j)) {
                                i = i3 + c24713BkE.A01 + iA05;
                            }
                        }
                        i = (c24713BkE.A02 - c44301x5.A00) - iA05;
                    }
                }
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61682qx.A00(AbstractC165607oQ.A0d(null, new C123305rI(c41681s6, EnumC51922Rv.LOCAL, AbstractC22351AkC.A00(224))), C0RG.A0N, 1, i | 9221401712017801216L).A00(((Number) this.A00) != null ? AbstractC36438HSt.A0i(AbstractC22361AkM.A0L(null, 1), 1, 9221401712017801216L | r0.intValue()) : C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1));
                C41681s6 c41681s6AgU = c479229a.AgU();
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
                C2GO c2goA00 = C2GL.A00(c2h4A0V.A00);
                AbstractC49322Fi.A00(c2goA00, c29xA00);
                c2goA00.A2P(c1gb2);
                return AbstractC165617oR.A0H(c2goA00.A2N(), c41681s6AgU, c2h4A0V);
            case 8:
                ImageView imageView = (ImageView) obj2;
                C24750yX.A0G(imageView, 1);
                C55P c55pA00 = null;
                try {
                    inputStreamOpenRawResource = AbstractC165617oR.A09(this.A00).getResources().openRawResource(((C25265BtL) this.A01).A01);
                } catch (Resources.NotFoundException e) {
                    C18960nH.A0H("KeyframesUtil", "Failed to open the raw resource", e);
                } catch (IOException e2) {
                    C18960nH.A0K("KeyframesUtil", "Failed to read the resource data", e2.getCause(), e2);
                }
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET];
                    while (true) {
                        int i4 = inputStreamOpenRawResource.read(bArr, 0, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
                        if (i4 == -1) {
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
                            C6Q4 c6q4 = new C6Q4();
                            C24750yX.A0F(byteBufferWrap);
                            c55pA00 = c6q4.A00(byteBufferWrap);
                            inputStreamOpenRawResource.close();
                            C56266RzI c56266RzI = null;
                            if (c55pA00 != null) {
                                try {
                                    c56266RzI = new C56266RzI(c55pA00);
                                } catch (C79373mT e3) {
                                    C18960nH.A0H("KeyframesUtil", "Error when reading key frame UI", e3);
                                }
                            }
                            imageView.setImageDrawable(c56266RzI);
                            if (c56266RzI != null) {
                                c56266RzI.CqC();
                                c56266RzI.ChI();
                            }
                            function0A03 = new C22462Am2(imageView, 8);
                            return new C2K7(function0A03);
                        }
                        byteArrayOutputStream.write(bArr, 0, i4);
                    }
                } finally {
                }
            case 9:
                int iA012 = AnonymousClass001.A01(obj);
                float fA00 = C18N.A00(obj2);
                if (((AnonymousClass809) C273418w.A0D(((C166307po) this.A01).A03)).A00()) {
                    ((S3Y) this.A00).A01(iA012, fA00);
                }
                return C0Es.A00;
            case 10:
                Photo photo = (Photo) obj;
                C112665Pu c112665Pu = (C112665Pu) obj2;
                C24750yX.A0I(photo, c112665Pu);
                C7t9 c7t9 = ((C188078te) this.A01).A08;
                MotionEvent motionEventA00 = c112665Pu.A00();
                InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) this.A00;
                ((C5WZ) ((C131016Ek) interfaceC21908AcS).A00).A00 = photo;
                return Boolean.valueOf(c7t9.A00(motionEventA00, c112665Pu.A01(), interfaceC21908AcS));
            case 11:
                C112665Pu c112665Pu2 = (C112665Pu) obj2;
                C24750yX.A0G(c112665Pu2, 1);
                C7t9 c7t92 = ((AN8) this.A01).A03;
                return Boolean.valueOf(c7t92 != null ? c7t92.A00(c112665Pu2.A00(), c112665Pu2.A01(), (InterfaceC21908AcS) this.A00) : false);
            case 12:
                C38990Ie3 c38990Ie3 = (C38990Ie3) obj2;
                C24750yX.A0G(c38990Ie3, 1);
                C1GB c1gb3 = ((C196669Ol) this.A01).A01;
                if (c1gb3 != null) {
                    ComponentTree componentTree2 = (ComponentTree) this.A00;
                    componentTree2.A0L(c1gb3);
                    c38990Ie3.A00();
                    LithoView lithoViewA0k = AbstractC36437HSs.A0k(c38990Ie3);
                    lithoViewA0k.A12(componentTree2);
                    c38990Ie3.A01 = lithoViewA0k;
                    c38990Ie3.addView(lithoViewA0k);
                } else {
                    c38990Ie3.A00();
                }
                function0A03 = new C187658sI(c38990Ie3, 19);
                return new C2K7(function0A03);
            case 13:
                C49442Fu c49442Fu = (C49442Fu) obj;
                View view = (View) obj2;
                C24750yX.A0I(c49442Fu, view);
                SecureWebView secureWebView = view instanceof SecureWebView ? (SecureWebView) view : null;
                if (secureWebView != null) {
                    C25257BtD c25257BtD = (C25257BtD) this.A01;
                    secureWebView.setBackgroundColor(c25257BtD.A02.Abf());
                    secureWebView.addJavascriptInterface(new C41787JnY((FbUserSession) this.A00, secureWebView, c25257BtD.A04), "GenericXmaYoutubePlayerWebviewJSBridge");
                    C41668JlR c41668JlR = c25257BtD.A03;
                    c41668JlR.A00 = secureWebView;
                    Context contextA00 = c49442Fu.A00();
                    String str5 = c25257BtD.A05;
                    boolean z6 = c25257BtD.A06;
                    int i5 = c25257BtD.A00;
                    C24750yX.A0G(str5, 2);
                    AnonymousClass451 anonymousClass451ListeningDecorator = MoreExecutors.listeningDecorator((ScheduledExecutorService) C272118f.A01(16426));
                    C41668JlR.A00(c41668JlR);
                    InterfaceScheduledFutureC90124Ik interfaceScheduledFutureC90124IkSchedule = anonymousClass451ListeningDecorator.schedule(new KZ3(contextA00, c41668JlR, str5, i5, z6), TimeUnit.MILLISECONDS, 0L);
                    c41668JlR.A01 = interfaceScheduledFutureC90124IkSchedule;
                    interfaceScheduledFutureC90124IkSchedule.addListener(new KTV(c41668JlR), anonymousClass451ListeningDecorator);
                }
                function0A03 = new HU8(21, this.A00, secureWebView, this.A01);
                return new C2K7(function0A03);
            case 14:
                C36645Hau c36645Hau = (C36645Hau) this.A01;
                if (c36645Hau.A01 != null) {
                    ((C479229a) this.A00).AgU().A0M(AbstractC40089J0d.class);
                }
                function0A03 = HUP.A00(this.A00, c36645Hau, 12);
                return new C2K7(function0A03);
            case 15:
            case 16:
                float fA002 = C18N.A00(obj);
                float fA003 = C18N.A00(obj2);
                AnchoredDraggableState anchoredDraggableState = ((JP3) this.A00).A00;
                anchoredDraggableState.A02.Cz8(fA002);
                anchoredDraggableState.A01.Cz8(fA003);
                ((C23950we) this.A01).element = fA002;
                return C0Es.A00;
            case 17:
            case 18:
                c120955my = (C120955my) obj;
                C24750yX.A0G(c120955my, 0);
                c1gb = (C1GB) ((KKN) ((InterfaceC44161Ks5) this.A01)).A02.invoke(c120955my, obj2);
                num2 = C0RG.A0C;
                return AbstractC41125Jca.A00(c1gb, c120955my, (AbstractC40091J0f) this.A00, num2);
            case 19:
                c120955my = (C120955my) obj;
                C24750yX.A0G(c120955my, 0);
                c1gb = (C1GB) ((KKN) ((InterfaceC44161Ks5) this.A01)).A02.invoke(c120955my, obj2);
                num2 = C0RG.A0N;
                return AbstractC41125Jca.A00(c1gb, c120955my, (AbstractC40091J0f) this.A00, num2);
            case 20:
                ViewGroup viewGroup = (ViewGroup) obj2;
                C24750yX.A0G(viewGroup, 1);
                Object objA0w = AbstractC22354AkF.A0w(this.A01);
                if (objA0w == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                View view2 = (View) objA0w;
                Object objA0w2 = AbstractC22354AkF.A0w(this.A00);
                if (objA0w2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C52886Pv8 c52886Pv8 = (C52886Pv8) objA0w2;
                viewGroup.addView(view2);
                c52886Pv8.A03();
                return new C2K7(HUP.A00(c52886Pv8, viewGroup, 38));
            case 21:
                iA01 = AnonymousClass001.A01(obj);
                C24750yX.A0G(obj2, 1);
                ((C2JG) this.A00).A05(C43864Kma.A00);
                function2 = ((IO8) this.A01).A0G;
                objValueOf = Integer.valueOf(iA01);
                function2.invoke(objValueOf, obj2);
                return C0Es.A00;
            case 22:
                C120955my c120955my3 = (C120955my) obj;
                JSK jsk = (JSK) obj2;
                boolean zA0U2 = C24750yX.A0U(c120955my3, jsk);
                if (!(jsk instanceof C39458IpM)) {
                    if (!(jsk instanceof C39457IpL)) {
                        C29Y c29y2 = C29X.A02;
                        return C2H5.A0Q(c120955my3.A00, AbstractC165637oT.A0J(AbstractC93754aD.A0S(C0RG.A00, 100.0f, zA0U2 ? 1 : 0), 8.0d, zA0U2 ? 1 : 0));
                    }
                    C39457IpL c39457IpL = (C39457IpL) jsk;
                    IO4 io4 = (IO4) this.A01;
                    return new C38522IOp(c39457IpL, C43983Koa.A00(io4, 21), io4.A06 != EnumC39809IvG.A02);
                }
                Iterator<E> it = ((C41772JnI) this.A00).A07.iterator();
                while (it.hasNext() && !C24750yX.areEqual(((JSK) it.next()).A00, jsk.A00)) {
                }
                C39458IpM c39458IpM = (C39458IpM) jsk;
                IO4 io42 = (IO4) this.A01;
                C43983Koa c43983KoaA00 = C43983Koa.A00(io42, 20);
                EnumC39809IvG enumC39809IvG = io42.A06;
                EnumC39809IvG enumC39809IvG2 = EnumC39809IvG.A02;
                return new C38543IPk(C29X.A02, io42.A04, c39458IpM, enumC39809IvG == enumC39809IvG2 ? EnumC40033Iyx.A1l : EnumC40033Iyx.A2w, c43983KoaA00, enumC39809IvG == enumC39809IvG2 ? 2132018489 : 2132018499);
            case 23:
                iA01 = AnonymousClass001.A01(obj);
                C24750yX.A0G(obj2, 1);
                ((C2JG) this.A00).A05(C43870Kmg.A00);
                function2 = ((IO5) this.A01).A0C;
                objValueOf = Integer.valueOf(iA01);
                function2.invoke(objValueOf, obj2);
                return C0Es.A00;
            case 24:
                C39657Isl c39657Isl = (C39657Isl) this.A01;
                Object systemService = ((AbstractC41978Jt9) c39657Isl).A00.getSystemService("clipboard");
                if ((systemService instanceof ClipboardManager) && (clipboardManager = (ClipboardManager) systemService) != null) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("code text", ((KOQ) ((InterfaceC44187KsV) this.A00)).A00));
                }
                AbstractC189058vW abstractC189058vW = c39657Isl.A01.A01;
                if (abstractC189058vW != null) {
                    abstractC189058vW.A00(0, 58, "rich_response_code_copy");
                }
                return C0Es.A00;
            case 25:
                C24750yX.A0G(obj2, 1);
                function2 = null;
                if (function2 != null) {
                    objValueOf = this.A00;
                    function2.invoke(objValueOf, obj2);
                }
                return C0Es.A00;
            case 26:
                C40342JAl c40342JAl = (C40342JAl) obj;
                int iA013 = AnonymousClass001.A01(obj2);
                C24750yX.A0G(c40342JAl, 0);
                C38523IOq c38523IOq = (C38523IOq) this.A01;
                C40955JZk c40955JZk = (C40955JZk) this.A00;
                if (c40955JZk == null) {
                    throw AnonymousClass001.A0O();
                }
                String str6 = c40955JZk.A06;
                String str7 = c40342JAl.A06;
                if (str7 == null) {
                    str7 = c40342JAl.A00;
                }
                CanvasCreationViewModel canvasCreationViewModel = c38523IOq.A01;
                C24750yX.A0G(str7, 2);
                C41789Jna c41789Jna = canvasCreationViewModel.A02;
                C41789Jna.A00(c41789Jna);
                Map map = c41789Jna.A03;
                map.put("suggestion_section", str6);
                AbstractC36437HSs.A1W("suggestion_type", "tile", str7, map);
                ECG.A1T("tile_index", map, iA013);
                map.put("current_screen", "results");
                AbstractC36436HSr.A1U(str7, "prompt_id", map);
                C41789Jna.A01(c41789Jna, "suggestion_tile_impression", false);
                return C0Es.A00;
            case 27:
                C24750yX.A0G(obj2, 1);
                function2 = ((IRN) this.A01).A0B;
                if (function2 != null) {
                }
                return C0Es.A00;
            case 28:
            case 29:
            default:
                juh2 = (JUH) obj;
                c41744Jmp = (C41744Jmp) obj2;
                C24750yX.A0G(juh2, 0);
                ir6 = (IR6) this.A01;
                interfaceC881248q2 = (C2H4) this.A00;
                IR6.A06(interfaceC881248q2, ir6.A02, juh2, ir6, c41744Jmp);
                return C0Es.A00;
            case 30:
                juh2 = (JUH) obj;
                c41744Jmp = (C41744Jmp) obj2;
                C24750yX.A0G(juh2, 0);
                ir6 = (IR6) this.A01;
                interfaceC881248q2 = (InterfaceC881248q) this.A00;
                IR6.A06(interfaceC881248q2, ir6.A02, juh2, ir6, c41744Jmp);
                return C0Es.A00;
            case 31:
                C39513IqG c39513IqG = (C39513IqG) obj;
                C41740Jml c41740Jml = (C41740Jml) obj2;
                boolean zA0V = C24750yX.A0V(c39513IqG, c41740Jml);
                List list = c41740Jml.A01;
                if (!list.isEmpty()) {
                    int i6 = c41740Jml.A00;
                    boolean zA1T = C18O.A1T(i6);
                    boolean zA1W = AbstractC22357AkI.A1W(i6, AbstractC22353AkE.A05(list, zA0V ? 1 : 0));
                    EnumC39826IvX enumC39826IvX2 = null;
                    C41762Jn7 c41762Jn7 = (i6 < 0 || i6 >= list.size()) ? null : (C41762Jn7) list.get(i6);
                    ImagineError imagineError = ((C41762Jn7) AbstractC12100Xa.A0W(list)).A00;
                    boolean z7 = true;
                    if (imagineError != null) {
                        z7 = false;
                        if (!(imagineError instanceof ImagineError.Unknown) || (unknown2 = (ImagineError.Unknown) imagineError) == null) {
                            str2 = null;
                            z3 = true;
                        } else {
                            str2 = unknown2.A00;
                            z3 = unknown2.A01;
                        }
                        C37454Hqy c37454Hqy = (C37454Hqy) this.A01;
                        C43743KkR c43743KkRA00 = C43743KkR.A00(c37454Hqy, 48);
                        if (!z3) {
                            c43743KkRA00 = null;
                        }
                        c37454Hqy.A04.A01(new C41741Jmm(str2, c43743KkRA00));
                        c37454Hqy.A03.A09();
                    }
                    MediaEditParams mediaEditParams = (MediaEditParams) this.A00;
                    boolean zA1S = AnonymousClass001.A1S(mediaEditParams);
                    boolean z8 = z7 && (!zA1S || zA1T || ((C37454Hqy.A07((C37454Hqy) this.A01) && i6 != 0) || AbstractC165607oQ.A1b(mediaEditParams.A0C) == zA0V));
                    C37454Hqy c37454Hqy2 = (C37454Hqy) this.A01;
                    if (zA1S) {
                        boolean z9 = zA1T ? false : true;
                        c37454Hqy2.A0M = z9;
                        if (i6 == 0) {
                            boolean z10 = C37454Hqy.A01(c37454Hqy2) != EnumC40059IzZ.UPLOADED;
                            String str8 = (c41762Jn7 == null || (imagineGeneratedMedia4 = c41762Jn7.A01) == null) ? "" : imagineGeneratedMedia4.A08;
                            if ((mediaEditParams != null ? mediaEditParams.A03 : null) == C0RG.A01 && AbstractC18130li.A0Q(str8)) {
                                z2 = true;
                                interfaceC44169KsD = KM0.A00;
                            } else {
                                z2 = false;
                                interfaceC44169KsD = (z7 && list.size() == zA0V) ? c39513IqG.A01 : KM1.A00;
                            }
                            ImagineGeneratedMedia imagineGeneratedMedia5 = c41762Jn7 != null ? c41762Jn7.A01 : null;
                            AbstractC40109J0y abstractC40109J0y = (AbstractC40109J0y) c37454Hqy2.A0D.getValue();
                            String str9 = c39513IqG.A05;
                            InterfaceC44170KsE interfaceC44170KsE = c39513IqG.A03;
                            float f = c39513IqG.A00;
                            List list2 = c39513IqG.A06;
                            C18P.A1K(abstractC40109J0y, interfaceC44169KsD);
                            C39513IqG c39513IqG2 = new C39513IqG(interfaceC44169KsD, abstractC40109J0y, interfaceC44170KsE, imagineGeneratedMedia5, str9, list2, f, zA1T, zA1W, z8, z10);
                            if (c39513IqG2.A02 instanceof C39506Iq9) {
                                if (c41762Jn7 != null && (imagineGeneratedMedia3 = c41762Jn7.A01) != null) {
                                    enumC39826IvX2 = imagineGeneratedMedia3.A00;
                                }
                                C37454Hqy.A03(c37454Hqy2, Boolean.valueOf(enumC39826IvX2 == EnumC39826IvX.A07 || z2), null);
                            }
                            c37454Hqy2.A0E.D60(c39513IqG2);
                        }
                    }
                }
                return C0Es.A00;
            case 32:
                C24750yX.A0G(obj, 0);
                C38469IMo c38469IMo = (C38469IMo) this.A01;
                C41995JtQ c41995JtQ = c38469IMo.A02;
                Function1 function1 = c38469IMo.A03;
                ImagineGeneratedMedia imagineGeneratedMedia6 = c41995JtQ.A03;
                if (obj instanceof C39496Ipz) {
                    if (imagineGeneratedMedia6 != null) {
                        obj3 = KN7.A00;
                        function1.invoke(obj3);
                    }
                } else if (obj instanceof C39493Ipw) {
                    if (imagineGeneratedMedia6 != null) {
                        obj3 = KN0.A00;
                        function1.invoke(obj3);
                    }
                } else if (!(obj instanceof C39489Ips)) {
                    if (obj instanceof C39499Iq2) {
                        obj3 = KN8.A00;
                    } else if (obj instanceof C39498Iq1) {
                        obj3 = KN6.A00;
                    }
                    function1.invoke(obj3);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                juh = (JUH) obj;
                C24750yX.A0G(juh, 0);
                iq7 = (IQ7) this.A01;
                interfaceC881248q = (C2H4) this.A00;
                IQ7.A05(interfaceC881248q, iq7.A01, juh, iq7);
                return C0Es.A00;
            case 34:
                juh = (JUH) obj;
                C24750yX.A0G(juh, 0);
                iq7 = (IQ7) this.A01;
                interfaceC881248q = (InterfaceC881248q) this.A00;
                IQ7.A05(interfaceC881248q, iq7.A01, juh, iq7);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C41784JnU c41784JnU2 = (C41784JnU) obj;
                C41740Jml c41740Jml2 = (C41740Jml) obj2;
                boolean zA0Q = C24750yX.A0Q(0, c41784JnU2, c41740Jml2);
                List list3 = c41740Jml2.A01;
                if (!list3.isEmpty()) {
                    int i7 = c41740Jml2.A00;
                    boolean zA1T2 = C18O.A1T(i7);
                    boolean zA1W2 = AbstractC22357AkI.A1W(i7, AbstractC22353AkE.A05(list3, zA0Q ? 1 : 0));
                    C41762Jn7 c41762Jn72 = (i7 < 0 || i7 >= list3.size()) ? null : (C41762Jn7) list3.get(i7);
                    ImagineError imagineError2 = ((C41762Jn7) AbstractC12100Xa.A0W(list3)).A00;
                    boolean z11 = true;
                    if (imagineError2 != null) {
                        z11 = false;
                        if (!(imagineError2 instanceof ImagineError.Unknown) || (unknown = (ImagineError.Unknown) imagineError2) == null) {
                            str = null;
                            z = true;
                        } else {
                            str = unknown.A00;
                            z = unknown.A01;
                        }
                        C37451Hqs c37451Hqs = (C37451Hqs) this.A01;
                        C43761Kkj c43761Kkj = new C43761Kkj(c37451Hqs, 8);
                        if (!z) {
                            c43761Kkj = null;
                        }
                        c37451Hqs.A06.A01(new C41743Jmo(str, c43761Kkj));
                        c37451Hqs.A04.A09();
                    }
                    MediaEditParams mediaEditParams2 = (MediaEditParams) this.A00;
                    boolean z12 = z11 && (!AnonymousClass001.A1S(mediaEditParams2) || zA1T2 || (C37451Hqs.A00((C37451Hqs) this.A01) && i7 != 0));
                    if (i7 == 0) {
                        boolean z13 = JH5.A00(((C37451Hqs) this.A01).A05) != EnumC40059IzZ.UPLOADED;
                        InterfaceC44169KsD interfaceC44169KsD2 = ((mediaEditParams2 != null ? mediaEditParams2.A03 : null) == C0RG.A01 && AbstractC18130li.A0Q((c41762Jn72 == null || (imagineGeneratedMedia2 = c41762Jn72.A01) == null) ? "" : imagineGeneratedMedia2.A08)) ? KM0.A00 : (z11 && list3.size() == zA0Q) ? c41784JnU2.A01 : KM1.A00;
                        C37451Hqs c37451Hqs2 = (C37451Hqs) this.A01;
                        C0WC c0wc = c37451Hqs2.A0C;
                        do {
                            value = c0wc.getValue();
                            c41784JnU = (C41784JnU) value;
                            if (c41762Jn72 != null) {
                                imagineGeneratedMedia = c41762Jn72.A01;
                                if (imagineGeneratedMedia != null) {
                                    enumC39826IvX = imagineGeneratedMedia.A00;
                                }
                            } else {
                                imagineGeneratedMedia = null;
                            }
                            enumC39826IvX = null;
                        } while (!c0wc.AH4(value, C41784JnU.A01(interfaceC44169KsD2, null, c41784JnU, imagineGeneratedMedia, null, null, null, 0.0f, 1572380, zA1T2, zA1W2, z12, z13, false, C18O.A1W(enumC39826IvX, EnumC39826IvX.A04))));
                        c37451Hqs2.A09.invoke(c41762Jn72 != null ? c41762Jn72.A01 : null);
                    }
                }
                return C0Es.A00;
            case 36:
                Pb7 pb7 = (Pb7) obj2;
                C24750yX.A0G(pb7, 1);
                IRh iRh = (IRh) this.A01;
                CQB cqb = iRh.A01;
                boolean z14 = iRh.A03;
                C24750yX.A0G(cqb, 0);
                Boolean boolValueOf = Boolean.valueOf(z14);
                if (cqb.equals(C25867CHn.A00)) {
                    num = C0RG.A01;
                } else if (cqb.equals(C25866CHm.A00) || cqb.equals(C25868CHo.A00)) {
                    num = C0RG.A0C;
                } else if (cqb.equals(C25870CHq.A00)) {
                    num = C0RG.A0j;
                } else if (cqb.equals(C25869CHp.A00)) {
                    num = C0RG.A0Y;
                } else {
                    if (cqb instanceof C25865CHl) {
                        if (C18O.A1Y(boolValueOf, true)) {
                            num = C0RG.A0N;
                        }
                    } else if (!(cqb instanceof C25864CHk)) {
                        throw C18N.A16();
                    }
                    num = C0RG.A0u;
                }
                C24750yX.A0G(num, 0);
                pb7.A0M(num);
                pb7.setKeepScreenOn(true);
                J9K j9k = (J9K) this.A00;
                if (j9k != null) {
                    float f2 = cqb instanceof C25868CHo ? j9k.A01 : j9k.A00;
                    float f3 = pb7.A1p;
                    float fMin = Math.min(Math.max((f2 - f3) / (pb7.A1o - f3), 0.0f), 1.0f);
                    List list4 = pb7.A20;
                    if (list4.size() >= pb7.A1y) {
                        list4.remove(AnonymousClass001.A05(list4));
                    }
                    list4.add(0, Float.valueOf(fMin));
                    Iterator it2 = list4.iterator();
                    float fA004 = 0.0f;
                    while (it2.hasNext()) {
                        fA004 += C18N.A00(it2.next());
                    }
                    float fMax = Math.max(fMin - AbstractC36437HSs.A01(fA004 / list4.size(), 0.0f, 1.0f), 0.0f);
                    pb7.A0K = fMax;
                    pb7.A0J = AbstractC36437HSs.A01(fMin + (fMax * 6.0f), 0.0f, 1.0f);
                    pb7.A0L();
                }
                function0A03 = C43762Kkk.A01(pb7, 47);
                return new C2K7(function0A03);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                int iA014 = AnonymousClass001.A01(obj2);
                C24750yX.A0G(obj, 0);
                C141626jv c141626jvA00 = AbstractC41826JoJ.A00(IOA.A00);
                AbstractC41143Jcs.A01(c141626jvA00, Property.SYMBOL_Z_ORDER_SOURCE);
                AbstractC41143Jcs.A00(c141626jvA00, iA014);
                AbstractC41144Jct.A00((C2H4) this.A00, c141626jvA00);
                c141626jvA00.A03();
                throw AnonymousClass001.A0R("invoke");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C51388OsG c51388OsG = (C51388OsG) obj2;
                C24750yX.A0G(c51388OsG, 1);
                KPF kpf = new KPF();
                c51388OsG.A00 = kpf;
                Context contextA0B = AbstractC93734aB.A0B(c51388OsG);
                C54037Qmk c54037Qmk = new C54037Qmk(contextA0B, 500L);
                kpf.A00 = c54037Qmk;
                View view3 = c54037Qmk.A09;
                if (!C24750yX.areEqual(view3.getParent(), c51388OsG)) {
                    c51388OsG.addView(view3);
                    C54037Qmk.A02(c54037Qmk, c54037Qmk.A00 % 2);
                }
                C38588IRe c38588IRe = (C38588IRe) this.A01;
                String str10 = c38588IRe.A07;
                String str11 = c38588IRe.A08;
                Integer num3 = c38588IRe.A06;
                boolean z15 = c38588IRe.A0A;
                c51388OsG.A03(num3, str10, str11, c38588IRe.A01, c38588IRe.A00, z15);
                Drawable drawable = c38588IRe.A03;
                if (drawable != null) {
                    ImageView imageView2 = new ImageView(contextA0B);
                    imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
                    imageView2.setVisibility(0);
                    AbstractC22356AkH.A15(imageView2, -1);
                    AbstractC33491c8.A02(imageView2, null, C53F.A0P, new C5M2(drawable), null);
                    c51388OsG.addView(imageView2);
                    InterfaceC44634Kzt interfaceC44634Kzt = c51388OsG.A00;
                    if (interfaceC44634Kzt != null) {
                        JR6 jr6 = new JR6(imageView2, c51388OsG);
                        C54037Qmk c54037Qmk2 = ((KPF) interfaceC44634Kzt).A00;
                        if (c54037Qmk2 != null) {
                            c54037Qmk2.A0A.add(new KHC(jr6));
                        }
                    }
                }
                Integer num4 = c38588IRe.A05;
                if (num4 != null) {
                    int iIntValue = num4.intValue();
                    View view4 = new View(contextA0B);
                    view4.setVisibility(0);
                    AbstractC22356AkH.A15(view4, -1);
                    AbstractC165617oR.A11(view4, iIntValue);
                    c51388OsG.addView(view4);
                }
                if (c38588IRe.A0B) {
                    c51388OsG.A00();
                } else {
                    c51388OsG.A01();
                }
                InterfaceC44634Kzt interfaceC44634Kzt2 = c51388OsG.A00;
                if (z15) {
                    if (interfaceC44634Kzt2 != null) {
                        interfaceC44634Kzt2.ChI();
                    }
                } else if (interfaceC44634Kzt2 != null) {
                    interfaceC44634Kzt2.pause();
                }
                Function1 function12 = c38588IRe.A09;
                InterfaceC44634Kzt interfaceC44634Kzt3 = c51388OsG.A00;
                if (interfaceC44634Kzt3 != null) {
                    KPF kpf2 = (KPF) interfaceC44634Kzt3;
                    if (function12 != null) {
                        kpf2.A01 = function12;
                    }
                }
                c51388OsG.A02(c38588IRe.A02);
                ((C1075453g) this.A00).A01(c51388OsG);
                function0A03 = C43765Kkn.A03(c51388OsG, 28);
                return new C2K7(function0A03);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C24750yX.A0I(obj, obj2);
                if (!((Map) this.A00).containsKey(obj)) {
                    ((List) this.A01).add(obj2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C24750yX.A0G(obj, 0);
                Object obj5 = ((C42888KPn) this.A01).A01;
                Function2 function22 = (Function2) this.A00;
                synchronized (obj5) {
                    function22.invoke(obj, obj2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                InterfaceC44566Kym interfaceC44566Kym = (InterfaceC44566Kym) obj;
                boolean zA1a = AbstractC22360AkL.A1a(obj2, interfaceC44566Kym);
                WarpLog.Companion companion = WarpLog.Companion;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Device updated: ");
                sbA0k.append(interfaceC44566Kym);
                sbA0k.append(", isValid: ");
                sbA0k.append(zA1a);
                companion.m478d("WARP.ACDCTransport", sbA0k.toString());
                int i8 = interfaceC44566Kym.B02().A00;
                EnumEntries enumEntries = EnumC39954Ixb.A00;
                EnumC39954Ixb enumC39954IxbA00 = JI2.A00(i8);
                if (enumC39954IxbA00 != null) {
                    Transport transport = (Transport) this.A01;
                    if (transport.A05.A04.contains(enumC39954IxbA00)) {
                        Set set = transport.A09;
                        synchronized (set) {
                            set.add(enumC39954IxbA00);
                        }
                        ((C0CN) this.A00).element++;
                    }
                }
                return C0Es.A00;
        }
    }
}
