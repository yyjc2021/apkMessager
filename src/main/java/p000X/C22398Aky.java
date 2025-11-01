package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.messaging.msplit.plugins.conversationstarters.viewbinders.itemviewbinder.MSplitConversationStartersThreadItemViewBinderImplementation;
import com.facebook.messaging.msys.thread.aibot.getinfo.contextmenu.AiBotGetInfoContextMenuFragment;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiEntryPointEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiLaunchFlowEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiOpenDrawerEvent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.xapp.messaging.aibot.getinfo.model.AiBotGetInfoModel;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.composer.aibot.event.AiBotBlockingNuxAcceptedEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiBotBlockingNuxShownEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerEntryClickEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerEntryImpressionEvent;
import com.facebook.xapp.messaging.composer.composermenu.event.ShowComposerMenuEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aky */
/* loaded from: classes6.dex */
public final class C22398Aky extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f878$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22398Aky(int i, Object obj, Object obj2) {
        super(0);
        this.f878$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static Object A00(C22398Aky c22398Aky) {
        Object value;
        Object value2;
        if (((BTB) c22398Aky.A00).A01 == COD.A04) {
            C25175Brg c25175Brg = (C25175Brg) c22398Aky.A01;
            if (!c25175Brg.A06) {
                C0WC c0wc = c25175Brg.A04.A0E;
                do {
                    value2 = c0wc.getValue();
                } while (!c0wc.AH4(value2, BTB.A00((BTB) value2, null, COD.A08, null, null, null, 62)));
            }
        }
        C25175Brg c25175Brg2 = (C25175Brg) c22398Aky.A01;
        if (c25175Brg2.A06) {
            return null;
        }
        C0WC c0wc2 = c25175Brg2.A04.A0E;
        if (((BTB) c0wc2.getValue()).A03.length() != 0) {
            return null;
        }
        do {
            value = c0wc2.getValue();
        } while (!c0wc2.AH4(value, BTB.A00((BTB) value, CJV.A02, null, null, null, null, 55)));
        return null;
    }

    public static Object A01(C22398Aky c22398Aky) {
        C24621Bik c24621Bik = (C24621Bik) c22398Aky.A01;
        C479229a c479229a = (C479229a) c22398Aky.A00;
        String strA08 = AbstractC480029j.A08(c479229a, 2132018639);
        int i = AbstractC93944aY.A00;
        DBA dbaA02 = DBA.A02(c479229a, 2132035571);
        dbaA02.A0C(strA08);
        dbaA02.A05 = c24621Bik.A05 ? false : true;
        DBA.A08(dbaA02, c479229a, c24621Bik, 30);
        MigColorScheme migColorScheme = c24621Bik.A03;
        dbaA02.A0B(migColorScheme);
        return dbaA02.A09().A03(c479229a.A06, migColorScheme.B7L(), AbstractC165637oT.A05(c479229a, 32.0d));
    }

    public static Object A02(C22398Aky c22398Aky) {
        AiBotGetInfoContextMenuFragment aiBotGetInfoContextMenuFragment = (AiBotGetInfoContextMenuFragment) c22398Aky.A01;
        AiBotGetInfoModel aiBotGetInfoModel = (AiBotGetInfoModel) c22398Aky.A00;
        C113225St c113225St = (C113225St) C272118f.A01(68529);
        Pio pioA02 = AbstractC53952Qjk.A02(aiBotGetInfoModel.A01);
        if (aiBotGetInfoContextMenuFragment.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ThreadKey threadKeyA06 = AiBotGetInfoContextMenuFragment.A06(aiBotGetInfoContextMenuFragment);
        EnumC26019CNt enumC26019CNt = EnumC26019CNt.MESSAGE;
        EnumC52252Pix enumC52252PixA00 = AbstractC53952Qjk.A00(aiBotGetInfoModel.A00);
        c113225St.A03(enumC52252PixA00, pioA02, enumC26019CNt, threadKeyA06);
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            Context contextRequireContext = aiBotGetInfoContextMenuFragment.requireContext();
            C0X0 parentFragmentManager = aiBotGetInfoContextMenuFragment.getParentFragmentManager();
            String string = EnumC28021Bz.A2R.toString();
            AnonymousClass289 anonymousClass289 = OnThreadOpenSendMessageParamsMetadata.A0M;
            c22367AkTA0G.A0E(contextRequireContext, parentFragmentManager, new OnThreadOpenSendMessageParamsMetadata(null, null, null, null, aiBotGetInfoModel.A02, aiBotGetInfoModel.A06, null, null, aiBotGetInfoModel.A04, null, PiB.A0B.toString(), null, null, null, null, null, null, null, pioA02 != null ? pioA02.name() : null, enumC52252PixA00 != null ? enumC52252PixA00.name() : null, null, null), string, true);
        }
        aiBotGetInfoContextMenuFragment.A01 = true;
        aiBotGetInfoContextMenuFragment.A0z();
        return C0Es.A00;
    }

    public static Object A03(C22398Aky c22398Aky, int i) {
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        Object objInvoke;
        switch (i) {
            case 44:
                C149256xQ c149256xQ = (C149256xQ) c22398Aky.A01;
                return new C84K(c149256xQ.AZ5(), c149256xQ.Ao4(), c149256xQ.BIw(), (EnumC93794aH) AbstractC165607oQ.A14(c22398Aky.A00));
            case 45:
                C149256xQ c149256xQ2 = (C149256xQ) c22398Aky.A01;
                return new C30255EFg(c149256xQ2.AZ5(), c149256xQ2.Ao4(), c149256xQ2.BIw(), (EnumC93794aH) AbstractC165607oQ.A14(c22398Aky.A00));
            case 46:
                C149256xQ c149256xQ3 = (C149256xQ) c22398Aky.A01;
                return new C1725183w(c149256xQ3.AZ5(), c149256xQ3.Ao4(), c149256xQ3.BIw(), (EnumC93794aH) AbstractC165607oQ.A14(c22398Aky.A00));
            case 47:
                C149256xQ c149256xQ4 = (C149256xQ) c22398Aky.A01;
                Context contextAZ5 = c149256xQ4.AZ5();
                EnumC93794aH enumC93794aH = (EnumC93794aH) AbstractC165607oQ.A14(c22398Aky.A00);
                ThreadKey threadKeyBIw = c149256xQ4.BIw();
                FbUserSession fbUserSessionAo4 = c149256xQ4.Ao4();
                return new C21455ANj(AbstractC16250gj.A1H(new C84K(contextAZ5, fbUserSessionAo4, threadKeyBIw, enumC93794aH), new C21461ANp(contextAZ5, fbUserSessionAo4, threadKeyBIw), new C21459ANn(contextAZ5, fbUserSessionAo4, threadKeyBIw), new C83x(contextAZ5, fbUserSessionAo4, threadKeyBIw)));
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C149256xQ c149256xQ5 = (C149256xQ) c22398Aky.A01;
                return new C83y(c149256xQ5.AZ5(), c149256xQ5.Ao4(), c149256xQ5.BIw(), (EnumC93794aH) AbstractC165607oQ.A14(c22398Aky.A00));
            case 49:
                AbstractC22355AkG.A1P((C2JG) c22398Aky.A00, ((C31972Ewc) c22398Aky.A01).A05);
                return null;
            default:
                Function0 function0 = (Function0) c22398Aky.A00;
                if (function0 != null && (objInvoke = function0.invoke()) != null) {
                    return objInvoke;
                }
                ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(c22398Aky.A01);
                return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
        }
    }

    public static C22398Aky A04(Object obj, Object obj2, int i) {
        return new C22398Aky(i, obj, obj2);
    }

    @NeverInline
    private final void A05() {
        C137236bs c137236bs = ((C195679Ko) this.A01).A03;
        C41681s6 c41681s6 = ((C479229a) this.A00).A06;
        String strA00 = AbstractC165597oP.A00(283);
        ShowComposerMenuEvent showComposerMenuEvent = new ShowComposerMenuEvent();
        showComposerMenuEvent.A00 = c41681s6;
        showComposerMenuEvent.A01 = strA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, showComposerMenuEvent);
    }

    @NeverInline
    private final void A06() {
        C137236bs c137236bs = (C137236bs) this.A00;
        WriteWithAiEntryPointEvent writeWithAiEntryPointEvent = (WriteWithAiEntryPointEvent) this.A01;
        C24750yX.A0G(writeWithAiEntryPointEvent, 1);
        WriteWithAiOpenDrawerEvent writeWithAiOpenDrawerEvent = new WriteWithAiOpenDrawerEvent();
        writeWithAiOpenDrawerEvent.A00 = writeWithAiEntryPointEvent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, writeWithAiOpenDrawerEvent);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C137236bs c137236bs;
        ComposerEvent aiVoiceComposerEntryImpressionEvent;
        C5W2 c5w2;
        Object objInvoke;
        int i = this.f878$t;
        switch (i) {
            case 0:
                Context contextA09 = AbstractC165617oR.A09(this.A00);
                C24252Bcn c24252Bcn = (C24252Bcn) this.A01;
                return new C38273IEg(contextA09, c24252Bcn.A00, c24252Bcn.A02, false);
            case 1:
                C137236bs c137236bs2 = new C137236bs(AbstractC22353AkE.A0A(this.A00));
                C24790BlT c24790BlT = (C24790BlT) this.A01;
                ThreadKey threadKey = c24790BlT.A03;
                FbUserSession fbUserSession = c24790BlT.A02;
                Fragment fragment = c24790BlT.A01;
                View view = c24790BlT.A00;
                C143526nJ c143526nJ = new C143526nJ();
                AbstractC93764aE.A0k(2, threadKey, fbUserSession, fragment);
                C146836tE c146836tEA0p = AbstractC22354AkF.A0p(c137236bs2);
                c146836tEA0p.A03 = c143526nJ;
                Context context = c137236bs2.A00;
                c146836tEA0p.A02 = new DXH(context, view, fragment, fbUserSession, threadKey);
                return c146836tEA0p.A00(context);
            case 2:
                return new C22618Aod((Context) this.A00, null, new C22615AoZ(this.A01, 91));
            case 3:
                View view2 = (View) this.A00;
                view2.setVisibility(8);
                MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = (MontageViewerReactionsOverlayView) this.A01;
                montageViewerReactionsOverlayView.removeView(view2);
                HN8 hn8 = montageViewerReactionsOverlayView.A00;
                if (hn8 != null) {
                    hn8.CO0();
                }
                return C0Es.A00;
            case 4:
                ((G8B) AbstractC272018e.A05(98605)).A00(C0RG.A0C);
                MSplitConversationStartersThreadItemViewBinderImplementation mSplitConversationStartersThreadItemViewBinderImplementation = (MSplitConversationStartersThreadItemViewBinderImplementation) this.A01;
                C22380Akg.A09(((C673533p) this.A00).A00, mSplitConversationStartersThreadItemViewBinderImplementation, AbstractC22356AkH.A13(mSplitConversationStartersThreadItemViewBinderImplementation.A01), 24);
                return C0Es.A00;
            case 5:
            case 19:
            case 34:
            default:
                return A03(this, i);
            case 6:
                C9KJ c9kj = (C9KJ) this.A01;
                C479229a c479229a = (C479229a) this.A00;
                int i2 = c9kj.A01.A03;
                Context context2 = c479229a.A06.A0C;
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context2.getResources(), i2);
                int iA05 = AbstractC165637oT.A05(c479229a, 24.0d);
                AbstractC11090Sv.A00(bitmapDecodeResource);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, iA05, iA05, true);
                C24750yX.A0C(bitmapCreateScaledBitmap);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(context2.getResources(), bitmapCreateScaledBitmap);
                bitmapDecodeResource.recycle();
                return bitmapDrawable;
            case 7:
                A05();
                return C0Es.A00;
            case 8:
                AiBotGetInfoContextMenuFragment aiBotGetInfoContextMenuFragment = (AiBotGetInfoContextMenuFragment) this.A01;
                Object obj = this.A00;
                C143036mS c143036mS = (C143036mS) C273418w.A0D(aiBotGetInfoContextMenuFragment.A02);
                FbUserSession fbUserSession2 = aiBotGetInfoContextMenuFragment.A00;
                if (fbUserSession2 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                c143036mS.A0S(aiBotGetInfoContextMenuFragment.getParentFragmentManager(), C2ON.A07, fbUserSession2, AiBotGetInfoContextMenuFragment.A06(aiBotGetInfoContextMenuFragment), A04(obj, aiBotGetInfoContextMenuFragment, 9), false);
                return C0Es.A00;
            case 9:
                return A02(this);
            case 10:
                C24814Blr c24814Blr = (C24814Blr) this.A01;
                C50202Iy c50202Iy = C50202Iy.A01;
                C24750yX.A0C(c50202Iy);
                C24750yX.A0G(c24814Blr.A01, 0);
                return Integer.valueOf(c50202Iy.A00(C2J0.A0E));
            case 11:
                c137236bs = (C137236bs) this.A00;
                aiVoiceComposerEntryImpressionEvent = new AiVoiceComposerEntryImpressionEvent();
                AbstractC167517se.A02(c137236bs, aiVoiceComposerEntryImpressionEvent);
                return C0Es.A00;
            case 12:
                InterfaceC30163EAx interfaceC30163EAx = (InterfaceC30163EAx) this.A01;
                if (interfaceC30163EAx != null) {
                    interfaceC30163EAx.Bhj();
                }
                c137236bs = (C137236bs) this.A00;
                aiVoiceComposerEntryImpressionEvent = new AiVoiceComposerEntryClickEvent();
                AbstractC167517se.A02(c137236bs, aiVoiceComposerEntryImpressionEvent);
                return C0Es.A00;
            case 13:
                c137236bs = (C137236bs) this.A00;
                aiVoiceComposerEntryImpressionEvent = AiBotBlockingNuxShownEvent.A00;
                AbstractC167517se.A02(c137236bs, aiVoiceComposerEntryImpressionEvent);
                return C0Es.A00;
            case 14:
                c137236bs = (C137236bs) this.A00;
                aiVoiceComposerEntryImpressionEvent = AiBotBlockingNuxAcceptedEvent.A00;
                AbstractC167517se.A02(c137236bs, aiVoiceComposerEntryImpressionEvent);
                return C0Es.A00;
            case 15:
                AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A01;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                if (!abstractC22421AlL.A19) {
                    if (!abstractC22421AlL.A1A) {
                        return new DXT();
                    }
                    AbstractC272018e.A05(68500);
                    return new C1722282o(abstractC22421AlL.A04, (C147196to) this.A00);
                }
                AbstractC272018e.A05(68986);
                final FbUserSession fbUserSession3 = abstractC22421AlL.A04;
                final Context context3 = abstractC22421AlL.A00;
                final C147196to c147196to = (C147196to) this.A00;
                return new InterfaceC164497mH(context3, fbUserSession3, c147196to) { // from class: X.6xM
                    public final C273418w A00;
                    public final C273418w A01;
                    public final C147196to A02;

                    {
                        C24750yX.A0G(c147196to, 3);
                        this.A02 = c147196to;
                        this.A00 = AbstractC29061Hl.A00(context3, fbUserSession3, 65700);
                        this.A01 = C273318u.A01(context3, 66038);
                    }

                    @Override // p000X.InterfaceC164497mH
                    public void ASj() {
                        this.A02.A00();
                    }

                    @Override // p000X.InterfaceC164497mH
                    public void Cuy(String str, CharSequence charSequence) {
                    }

                    @Override // p000X.InterfaceC164497mH
                    public void Cuz(ThreadKey threadKey2, InterfaceC36410HRk interfaceC36410HRk, InterfaceC164647mX interfaceC164647mX, CharSequence charSequence, String str) throws NumberFormatException {
                        C24750yX.A0G(charSequence, 2);
                        C0M4 c0m4 = this.A01.A00;
                        c0m4.get();
                        String strCreateTraceIdForType = TraceLogger.createTraceIdForType(45);
                        if (strCreateTraceIdForType != null) {
                            ((C105094wT) c0m4.get()).A05(45, null, strCreateTraceIdForType);
                        }
                        if (interfaceC36410HRk != null) {
                            AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_START", str.hashCode());
                        }
                        C37781kC c37781kC = (C37781kC) C273418w.A0D(this.A00);
                        long j = threadKey2.A01;
                        Long lA0g = AbstractC18180ln.A0g(str);
                        long j2 = Long.parseLong(((AbstractC187088rA) interfaceC164647mX).A08);
                        String string = charSequence.toString();
                        C64692wR c64692wR = new C64692wR(str, interfaceC36410HRk, 2);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
                        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
                        int iA00 = AbstractC62092re.A00(c64692wR, c1070751eA07, "runTamClientMessageEditOptimistic");
                        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59073Thm(c1070751eA07, c37781kC, lA0g, strCreateTraceIdForType, string, iA00, j, j2), false), iA00);
                    }

                    @Override // p000X.InterfaceC164497mH
                    public void DCA() {
                        this.A02.A01();
                    }
                };
            case 16:
                AbstractC22421AlL abstractC22421AlL2 = (AbstractC22421AlL) this.A01;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                if (!abstractC22421AlL2.A1B) {
                    CallerContext callerContext = AJu.A04;
                    return new AJu(abstractC22421AlL2.A04, (BlueServiceOperationFactory) AbstractC165617oR.A0o(this.A00), EnumC147146tj.A07);
                }
                BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) ((C273418w) this.A00).A00.get();
                EnumC147146tj enumC147146tj = EnumC147146tj.A07;
                Context context4 = abstractC22421AlL2.A0Z.A0C;
                C24750yX.A0C(context4);
                return new C147566uS(context4, abstractC22421AlL2.A04, blueServiceOperationFactory, enumC147146tj);
            case 17:
                C273418w c273418w = (C273418w) this.A00;
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                c273418w.A00.get();
                AbstractC22421AlL abstractC22421AlL3 = (AbstractC22421AlL) this.A01;
                boolean zA0r = abstractC22421AlL3.A0r();
                boolean zA08 = AbstractC22421AlL.A08(abstractC22421AlL3);
                abstractC22421AlL3.A0V.A00.get();
                return new C148136vU(zA0r, zA08, ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342633837896674L));
            case 18:
                C273418w c273418w2 = (C273418w) this.A00;
                ImmutableSet immutableSet4 = AbstractC22421AlL.A1Z;
                return ((C51p) c273418w2.A00.get()).A01(((AbstractC22421AlL) this.A01).A03);
            case 20:
                ((C52794PtU) this.A00).A00((ViewGroup) this.A01);
                return C0Es.A00;
            case 21:
                return AbstractC22358AkJ.A0u((AbstractC90674Kz) this.A01, 148469);
            case 22:
                C9NX c9nx = (C9NX) this.A01;
                C41681s6 c41681s6 = ((C479229a) this.A00).A06;
                MigColorScheme migColorScheme = c9nx.A01;
                float fA01 = AbstractC22356AkH.A01(c41681s6, AbstractC22358AkJ.A08());
                float[] fArr = new float[8];
                int i3 = 0;
                do {
                    fArr[i3] = fA01;
                    i3++;
                } while (i3 < 8);
                ShapeDrawable shapeDrawableA0E = AbstractC165637oT.A0E(fArr);
                shapeDrawableA0E.setColorFilter(AbstractC53852aZ.A00(migColorScheme, migColorScheme.AlR()), PorterDuff.Mode.SRC_ATOP);
                return shapeDrawableA0E;
            case 23:
                AIA aia = (AIA) this.A01;
                InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) this.A00;
                C4H5 c4h5 = ((C21198ACc) aia.A00).A05;
                CKZ ckz = CKZ.A0D;
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                String str = null;
                if ((interfaceC164647mX instanceof C5W2) && (c5w2 = (C5W2) interfaceC164647mX) != null) {
                    str = c5w2.A03;
                }
                c4h5.ARf(AbstractC26581Cg6.A00(ckz, str));
                return C0Es.A00;
            case 24:
                return ((F88) AbstractC165617oR.A0o(this.A00)).A00(4096, ((Db1) this.A01).A01);
            case 25:
                return ((F88) AbstractC165617oR.A0o(this.A00)).A00(0, ((C28455Db3) this.A01).A02);
            case 26:
                return A01(this);
            case 27:
                C50202Iy c50202Iy2 = C50202Iy.A01;
                C24750yX.A0C(c50202Iy2);
                Context contextA092 = AbstractC165617oR.A09(this.A00);
                FbUserSession fbUserSession4 = ((C24621Bik) this.A01).A01;
                C24750yX.A0G(fbUserSession4, 0);
                return c50202Iy2.A04(contextA092, fbUserSession4, C2J0.A0B);
            case 28:
                C273418w.A0G((C273418w) this.A01);
                return C167597sn.A01(AbstractC22353AkE.A0A(this.A00));
            case 29:
                ShapeDrawable shapeDrawableA0E2 = AbstractC165637oT.A0E((float[]) this.A00);
                shapeDrawableA0E2.getPaint().setColor(AbstractC43351vP.A06(((C25270BtQ) this.A01).A03.CsH(C0RG.A0u), 128));
                shapeDrawableA0E2.mutate();
                return shapeDrawableA0E2;
            case 30:
                return A00(this);
            case 31:
                C50202Iy c50202Iy3 = C50202Iy.A01;
                C24750yX.A0C(c50202Iy3);
                Context contextA093 = AbstractC165617oR.A09(this.A00);
                FbUserSession fbUserSession5 = ((C25175Brg) this.A01).A02;
                C24750yX.A0G(fbUserSession5, 0);
                return c50202Iy3.A04(contextA093, fbUserSession5, C2J0.A0B);
            case 32:
                C24791BlU c24791BlU = (C24791BlU) this.A01;
                C479229a c479229a2 = (C479229a) this.A00;
                float[] fArr2 = new float[8];
                int i4 = 0;
                do {
                    fArr2[i4] = AbstractC165637oT.A05(c479229a2, 10.0d);
                    i4++;
                } while (i4 < 8);
                ShapeDrawable shapeDrawableA0E3 = AbstractC165637oT.A0E(fArr2);
                shapeDrawableA0E3.getPaint().setColor(c24791BlU.A03.B7V());
                shapeDrawableA0E3.mutate();
                return shapeDrawableA0E3;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C273418w.A0G((C273418w) this.A01);
                return C167597sn.A01(AbstractC22353AkE.A0A(this.A00));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c137236bs = (C137236bs) this.A00;
                aiVoiceComposerEntryImpressionEvent = new WriteWithAiLaunchFlowEvent((WriteWithAiEntryPointEvent) this.A01, true, false);
                AbstractC167517se.A02(c137236bs, aiVoiceComposerEntryImpressionEvent);
                return C0Es.A00;
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                A06();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Function0 function0 = (Function0) this.A00;
                return (function0 == null || (objInvoke = function0.invoke()) == null) ? AbstractC22359AkK.A0H(this.A01) : objInvoke;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((InterfaceC30162EAw) this.A00).CGa((InterfaceC21908AcS) this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                D8g d8g = D8g.A00;
                C166777qo c166777qo = (C166777qo) this.A01;
                d8g.A01(c166777qo.A00, c166777qo.A01, c166777qo.A02, new C28556Dck(c166777qo, 3), null, CKR.A06, null, ((AbstractC187088rA) ((C131016Ek) ((InterfaceC21908AcS) this.A00)).A00).A08);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                final C165777oh c165777oh = (C165777oh) this.A01;
                final C62082rd c62082rdAo0 = c165777oh.Ao0();
                final ThreadKey threadKeyBIw = c165777oh.BIw();
                final C4H5 c4h5Adn = c165777oh.Adn();
                final FbUserSession fbUserSessionAo4 = c165777oh.Ao4();
                final InterfaceC164637mW interfaceC164637mW = (InterfaceC164637mW) this.A00;
                return new AbstractC187148rG(fbUserSessionAo4, c62082rdAo0, threadKeyBIw, c165777oh, c4h5Adn, interfaceC164637mW) { // from class: X.9WC
                    public final /* synthetic */ C165777oh A00;
                    public final /* synthetic */ InterfaceC164637mW A01;

                    {
                        this.A01 = interfaceC164637mW;
                    }

                    @Override // p000X.AbstractC187148rG
                    public void A01(ImmutableList.Builder builder) {
                        InterfaceC22349AkA interfaceC22349AkA = this.A00.A0W;
                        FbUserSession fbUserSessionAo42 = interfaceC22349AkA.Ao4();
                        C24750yX.A0G(fbUserSessionAo42, 0);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C24750yX.A0G(interfaceC22349AkA.AZ5(), 0);
                        InterfaceC164637mW interfaceC164637mW2 = this.A01;
                        C24750yX.A0G(interfaceC164637mW2, 0);
                        C62082rd c62082rdAo02 = interfaceC22349AkA.Ao0();
                        C24750yX.A0G(c62082rdAo02, 0);
                        ThreadKey threadKeyBIw2 = interfaceC22349AkA.BIw();
                        C24750yX.A0G(threadKeyBIw2, 0);
                        builder.add(new O13(fbUserSessionAo42, c62082rdAo02, threadKeyBIw2, interfaceC164637mW2));
                        builder.add(new C35881H5t(fbUserSessionAo42, threadKeyBIw2));
                        C35879H5r c35879H5r = new C35879H5r();
                        c35879H5r.A00 = fbUserSessionAo42;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) c35879H5r);
                        AbstractC187148rG.A00(fbUserSessionAo42, c62082rdAo02, builder, new DWQ(fbUserSessionAo42, c62082rdAo02, threadKeyBIw2));
                        C21351AIh c21351AIh = new C21351AIh();
                        c21351AIh.A00 = c62082rdAo02;
                        c21351AIh.A01 = threadKeyBIw2;
                        c21351AIh.A02 = interfaceC164637mW2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) c21351AIh);
                        super.A01(builder);
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                EnumC45451zD enumC45451zD = CHF.A0I;
                C149256xQ c149256xQ = (C149256xQ) this.A01;
                FbUserSession fbUserSessionAo42 = c149256xQ.Ao4();
                ThreadKey threadKeyBIw2 = c149256xQ.BIw();
                MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
                InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c149256xQ.Af7();
                C2YN c2yn = c149256xQ.A0A;
                InterfaceC875945w interfaceC875945wAmx = c149256xQ.Amx();
                InterfaceC22078AfE interfaceC22078AfE = (InterfaceC22078AfE) c149256xQ.A0L.getValue();
                InterfaceC22278Aiy interfaceC22278AiyAqS = c149256xQ.AqS();
                C148046vF c148046vFAfb = ((InterfaceC22070Af6) this.A00).Afb();
                InterfaceC90084Ig interfaceC90084IgAr1 = c149256xQ.Ar1();
                return new CHF(fbUserSessionAo42, threadKeyBIw2, new C26955CmJ(c149256xQ), migColorSchemeAf6, new C78J(interfaceC90084IgAr1), interfaceC875945wAmx, c149256xQ.AzJ(), c2yn, interfaceC22278AiyAqS, interfaceC22348Ak9Af7, c148046vFAfb, interfaceC22078AfE, new C28499Dbp(fbUserSessionAo42, threadKeyBIw2, interfaceC22348Ak9Af7, interfaceC90084IgAr1), c149256xQ.A0D);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C149256xQ c149256xQ2 = (C149256xQ) this.A01;
                Context contextAZ5 = c149256xQ2.AZ5();
                return new C21455ANj(AbstractC16250gj.A1H(new C35898H6k(contextAZ5), new AnonymousClass844(contextAZ5, c149256xQ2.Ao4(), c149256xQ2.BIw(), (EnumC93794aH) AbstractC165607oQ.A14(this.A00))));
        }
    }
}
