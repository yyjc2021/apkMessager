package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.quickfilterchip.SharedByParticipantPickerFragment;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.media.quickfilterchip.OmSharedByParticipantPickerFragment;
import com.facebook.messaging.sharedcontent.plugins.media.tabcontent.SharedMediaTabContentImplementation;
import com.facebook.messaging.threadview.plugins.banner.data.ThreadViewBannerDataManager;
import com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.aiactionsuggestions.AiActionSuggestionsFloatingPillEventHandler;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.host.applinks.LinkedDeviceManager;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.tee.data.AiClientAction;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AkX */
/* loaded from: classes6.dex */
public final class C22371AkX extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f855$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22371AkX(int i, Object obj, Object obj2) {
        super(0);
        this.f855$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(C22371AkX c22371AkX, int i) {
        Object objInvoke;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        C26820Ck5 c26820Ck5;
        Integer num;
        GeneratedThemeCreationFragment generatedThemeCreationFragment;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2;
        switch (i) {
            case 25:
                C6U2 c6u2 = (C6U2) c22371AkX.A01;
                ((A28) C273418w.A0D(c6u2.A03)).A02(c6u2.A00, AbstractC93734aB.A0B((View) c22371AkX.A00));
                return C0Es.A00;
            case 26:
                C27124CpG c27124CpG = ((CRX) c22371AkX.A01).A00;
                AbstractC18000lS.A02(c27124CpG.A00.A06.A0C, c27124CpG.A01.A04, null);
                ((PopupWindow) c22371AkX.A00).dismiss();
                return C0Es.A00;
            case 27:
                c26820Ck5 = ((CRY) c22371AkX.A01).A00;
                num = C0RG.A01;
                C24750yX.A0G(num, 0);
                generatedThemeCreationFragment = c26820Ck5.A00;
                C27431Cuy c27431Cuy = (C27431Cuy) C273418w.A0D(generatedThemeCreationFragment.A0k);
                if (generatedThemeCreationFragment.A03 != null) {
                    ThreadKey threadKey = generatedThemeCreationFragment.A0C;
                    if (threadKey == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27431Cuy.A00), C18M.A00(1697));
                    if (c62112rgA0A.isSampled()) {
                        AbstractC22361AkM.A18(c62112rgA0A, threadKey);
                        AbstractC22354AkF.A19(c62112rgA0A);
                        c62112rgA0A.A7f("picker_location", "create_with_ai");
                        AbstractC22358AkJ.A18(c62112rgA0A, threadKey);
                        c62112rgA0A.A7f("new_theme_color", null);
                        c62112rgA0A.A5q(EnumC26012CNm.AI_GENERATED_THEME, "theme_type");
                        c62112rgA0A.Beo();
                    }
                    int iIntValue = num.intValue();
                    C41899JrK c41899JrK = (C41899JrK) C273418w.A0D(generatedThemeCreationFragment.A0h);
                    if (iIntValue != 0) {
                        Context context = generatedThemeCreationFragment.getContext();
                        if (context == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Integer num2 = C0RG.A0C;
                        CXI cxi = generatedThemeCreationFragment.A0K;
                        String strValueOf = String.valueOf(cxi != null ? Long.valueOf(cxi.A00()) : null);
                        CXI cxi2 = generatedThemeCreationFragment.A0K;
                        c41899JrK.A03(context, num2, strValueOf, String.valueOf(cxi2 != null ? Long.valueOf(cxi2.A00()) : null), false);
                    } else {
                        FbUserSession fbUserSession = generatedThemeCreationFragment.A03;
                        if (fbUserSession != null) {
                            Context context2 = generatedThemeCreationFragment.getContext();
                            if (context2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Integer num3 = C0RG.A0C;
                            CXI cxi3 = generatedThemeCreationFragment.A0K;
                            String strValueOf2 = String.valueOf(cxi3 != null ? Long.valueOf(cxi3.A00()) : null);
                            CXI cxi4 = generatedThemeCreationFragment.A0K;
                            c41899JrK.A02(context2, fbUserSession, num3, strValueOf2, String.valueOf(cxi4 != null ? Long.valueOf(cxi4.A00()) : null));
                        }
                    }
                    ((PopupWindow) c22371AkX.A00).dismiss();
                    return C0Es.A00;
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            case 28:
                c26820Ck5 = ((CRY) c22371AkX.A01).A00;
                num = C0RG.A00;
                C24750yX.A0G(num, 0);
                generatedThemeCreationFragment = c26820Ck5.A00;
                C27431Cuy c27431Cuy2 = (C27431Cuy) C273418w.A0D(generatedThemeCreationFragment.A0k);
                if (generatedThemeCreationFragment.A03 != null) {
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            case 29:
                ThreadViewBannerDataManager threadViewBannerDataManager = (ThreadViewBannerDataManager) c22371AkX.A01;
                C273418w.A07(threadViewBannerDataManager.A07).A06(new LCV((C60P) c22371AkX.A00, threadViewBannerDataManager));
                return C0Es.A00;
            case 30:
                C28438Daa c28438Daa = (C28438Daa) c22371AkX.A01;
                C0X0 c0x0BjJ = c28438Daa.A07.BjJ();
                if (c0x0BjJ != null) {
                    C170487xg c170487xg = new C170487xg();
                    Context context3 = c28438Daa.A01;
                    FbUserSession fbUserSession2 = c28438Daa.A02;
                    ThreadKey threadKey2 = c28438Daa.A06;
                    C144826pS c144826pS = (C144826pS) c22371AkX.A00;
                    c170487xg.D9Q(context3, c0x0BjJ, fbUserSession2, threadKey2, EnumC170457xd.A03, c144826pS.A00, c144826pS.A01);
                }
                return C0Es.A00;
            case 31:
                AiActionSuggestionsFloatingPillEventHandler aiActionSuggestionsFloatingPillEventHandler = (AiActionSuggestionsFloatingPillEventHandler) c22371AkX.A01;
                C0X0 c0x0BjJ2 = aiActionSuggestionsFloatingPillEventHandler.A04.BjJ();
                if (c0x0BjJ2 != null) {
                    OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = new OnThreadOpenSendMessageParamsMetadata(null, null, null, null, null, ((C31781EtH) ((AiClientAction) c22371AkX.A00)).A00, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                    C22367AkT c22367AkTA0G = C18O.A0G();
                    if (c22367AkTA0G != null) {
                        c22367AkTA0G.A0E(aiActionSuggestionsFloatingPillEventHandler.A00, c0x0BjJ2, onThreadOpenSendMessageParamsMetadata, EnumC28021Bz.A1Z.toString(), false);
                    }
                }
                return C0Es.A00;
            case 32:
                C24917BnW c24917BnW = (C24917BnW) c22371AkX.A01;
                C41681s6 c41681s6 = ((C479229a) c22371AkX.A00).A06;
                MigColorScheme migColorScheme = c24917BnW.A01;
                float dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
                float[] fArr = new float[8];
                int i2 = 0;
                do {
                    fArr[i2] = dimensionPixelSize;
                    i2++;
                } while (i2 < 8);
                ShapeDrawable shapeDrawableA0E = AbstractC165637oT.A0E(fArr);
                shapeDrawableA0E.setColorFilter(AbstractC53852aZ.A00(migColorScheme, migColorScheme.AlR()), PorterDuff.Mode.SRC_ATOP);
                return shapeDrawableA0E;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return AbstractC210199zU.A00(((C479229a) c22371AkX.A00).A06, ((C9NY) c22371AkX.A01).A01, 36.0f);
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 45:
            case 47:
            default:
                Function0 function0 = (Function0) c22371AkX.A00;
                if (function0 == null || (objInvoke = function0.invoke()) == null) {
                    ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(c22371AkX.A01);
                    return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory2 = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras();
                }
                return objInvoke;
            case 36:
                Float f = ((C24145Bb4) c22371AkX.A01).A01.A04;
                C479229a c479229a = (C479229a) c22371AkX.A00;
                return Integer.valueOf(f != null ? AbstractC165637oT.A05(c479229a, f.floatValue()) : AbstractC22364AkP.A04(c479229a.A06));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C5EA c5ea = ((C24146Bb5) c22371AkX.A01).A01;
                int[] iArr = c5ea.A02;
                return new InsetDrawable((Drawable) AbstractC50172Iv.A06(c5ea.A01, c5ea.A00), iArr[0], iArr[1], iArr[2], iArr[3]);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Transport transport = (Transport) c22371AkX.A00;
                HeraMessengerPluginImplementation heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) c22371AkX.A01;
                transport.addOnDeviceStateChangedListener(heraMessengerPluginImplementation.A0P);
                heraMessengerPluginImplementation.A09 = transport;
                return transport;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C273318u.A05((Context) c22371AkX.A00, 67970);
                return new C183408k9(((GBJ) c22371AkX.A01).A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C273318u.A05((Context) c22371AkX.A00, 67970);
                return new C183408k9(((C32942Ffc) c22371AkX.A01).A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC45281yp.A01((C49632Nrs) c22371AkX.A01, (C4GJ) AbstractC165617oR.A0o(c22371AkX.A00));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                Function0 function02 = (Function0) c22371AkX.A00;
                if (function02 == null || (objInvoke = function02.invoke()) == null) {
                    return AbstractC22359AkK.A0H(c22371AkX.A01);
                }
                return objInvoke;
            case 44:
                InterfaceC09250Jq interfaceC09250JqACl = ((C70403Kv) c22371AkX.A01).A00.ACl("create_bitmap_error", 794504198);
                Throwable th = (Throwable) c22371AkX.A00;
                if (th != null) {
                    interfaceC09250JqACl.CxF(th);
                }
                interfaceC09250JqACl.report();
                return C0Es.A00;
            case 46:
                ((IRC) c22371AkX.A01).A01.A01(c22371AkX.A00 == null ? CDJ.A00 : CDP.A00);
                return null;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ViewModelStoreOwner viewModelStoreOwnerA0E2 = AbstractC22356AkH.A0E(c22371AkX.A00);
                if (!(viewModelStoreOwnerA0E2 instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E2) == null || (objInvoke = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) {
                    return ((Fragment) c22371AkX.A01).getDefaultViewModelProviderFactory();
                }
                return objInvoke;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x04aa  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C62112rg c62112rgA0A;
        InterfaceC12540aG interfaceC12540aGA0K;
        int i;
        long jA0w;
        boolean z;
        boolean z2;
        C2JG c2jg;
        Function1 function1;
        BQU bqu;
        String strValueOf;
        C0X0 c0x0;
        SharedByParticipantPickerFragment sharedByParticipantPickerFragment;
        int i2 = this.f855$t;
        switch (i2) {
            case 0:
                c2jg = (C2JG) this.A00;
                function1 = E1Q.A00;
                c2jg.A05(function1);
                C78 c78 = (C78) ((C24698Bjz) this.A01).A02;
                c78.A0F = false;
                bqu = c78.A0B;
                if (bqu != null) {
                    c78.A0E.invoke(bqu);
                }
                return C0Es.A00;
            case 1:
                c2jg = (C2JG) this.A00;
                function1 = E1R.A00;
                c2jg.A05(function1);
                C78 c782 = (C78) ((C24698Bjz) this.A01).A02;
                c782.A0F = false;
                bqu = c782.A0B;
                if (bqu != null) {
                }
                return C0Es.A00;
            case 2:
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1760));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("thread_id", String.valueOf(((C7A) this.A01).A02.A01));
                    c62112rgA0A.A0D("is_e2ee");
                    c62112rgA0A.A7f("media_type", null);
                    AbstractC93734aB.A1M(c62112rgA0A, "media_tab");
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case 3:
                C7A c7a = (C7A) this.A01;
                if (!c7a.A04) {
                    c7a.A04 = true;
                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_thread_gallery_impression");
                    if (c62112rgA0A.isSampled()) {
                        jA0w = c7a.A02.A01;
                        strValueOf = String.valueOf(jA0w);
                        c62112rgA0A.A7f("thread_id", strValueOf);
                        c62112rgA0A.A0D("is_e2ee");
                        c62112rgA0A.Beo();
                    }
                }
                return C0Es.A00;
            case 4:
                interfaceC12540aGA0K = AbstractC93754aD.A0K();
                i = 1942;
                c62112rgA0A = C18O.A0A(interfaceC12540aGA0K, C18M.A00(i));
                if (c62112rgA0A.isSampled()) {
                    jA0w = ((C79) this.A01).A01.A0w();
                    strValueOf = String.valueOf(jA0w);
                    c62112rgA0A.A7f("thread_id", strValueOf);
                    c62112rgA0A.A0D("is_e2ee");
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case 5:
                interfaceC12540aGA0K = AbstractC93754aD.A0K();
                i = 1943;
                c62112rgA0A = C18O.A0A(interfaceC12540aGA0K, C18M.A00(i));
                if (c62112rgA0A.isSampled()) {
                }
                return C0Es.A00;
            case 6:
                C79 c79 = (C79) this.A01;
                if (!c79.A02) {
                    c79.A02 = true;
                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1941));
                    if (c62112rgA0A.isSampled()) {
                        strValueOf = C18O.A0g(c79.A01);
                        c62112rgA0A.A7f("thread_id", strValueOf);
                        c62112rgA0A.A0D("is_e2ee");
                        c62112rgA0A.Beo();
                    }
                }
                return C0Es.A00;
            case 7:
                CHG chg = MigBottomSheetDialogFragment.A00;
                AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = (AdvancedCryptoSharedMediaTabContentImplementation) this.A01;
                c0x0 = advancedCryptoSharedMediaTabContentImplementation.A01;
                C27859DAp c27859DAp = advancedCryptoSharedMediaTabContentImplementation.A0C;
                Set set = advancedCryptoSharedMediaTabContentImplementation.A0S;
                Function1 function12 = (Function1) this.A00;
                C24750yX.A0G(c0x0, 0);
                C18Q.A0W(c27859DAp, set, function12);
                SharedByParticipantPickerFragment sharedByParticipantPickerFragment2 = new SharedByParticipantPickerFragment();
                sharedByParticipantPickerFragment2.A00 = c27859DAp;
                sharedByParticipantPickerFragment2.A01 = set;
                sharedByParticipantPickerFragment2.A02 = function12;
                sharedByParticipantPickerFragment = sharedByParticipantPickerFragment2;
                sharedByParticipantPickerFragment.A0x(c0x0, "SharedByParticipantPickerFragment");
                return C0Es.A00;
            case 8:
                AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation2 = (AdvancedCryptoSharedMediaTabContentImplementation) this.A01;
                CZT czt = advancedCryptoSharedMediaTabContentImplementation2.A0I;
                Integer num = C0RG.A0N;
                EnumC25958CLe enumC25958CLe = AdvancedCryptoSharedMediaTabContentImplementation.A0l;
                czt.A0A(enumC25958CLe, num);
                advancedCryptoSharedMediaTabContentImplementation2.A0j = false;
                advancedCryptoSharedMediaTabContentImplementation2.A0G.A00(enumC25958CLe);
                AdvancedCryptoSharedMediaTabContentImplementation.A03(advancedCryptoSharedMediaTabContentImplementation2);
                return C0Es.A00;
            case 9:
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                SharedMediaTabContentImplementation sharedMediaTabContentImplementation = (SharedMediaTabContentImplementation) this.A01;
                c0x0 = sharedMediaTabContentImplementation.A01;
                C26196CYc c26196CYc = sharedMediaTabContentImplementation.A0B;
                Set set2 = sharedMediaTabContentImplementation.A0O;
                Function1 function13 = (Function1) this.A00;
                C24750yX.A0G(c0x0, 0);
                C18Q.A0W(c26196CYc, set2, function13);
                OmSharedByParticipantPickerFragment omSharedByParticipantPickerFragment = new OmSharedByParticipantPickerFragment();
                omSharedByParticipantPickerFragment.A00 = c26196CYc;
                omSharedByParticipantPickerFragment.A01 = set2;
                omSharedByParticipantPickerFragment.A02 = function13;
                sharedByParticipantPickerFragment = omSharedByParticipantPickerFragment;
                sharedByParticipantPickerFragment.A0x(c0x0, "SharedByParticipantPickerFragment");
                return C0Es.A00;
            case 10:
                C24283BdI c24283BdI = (C24283BdI) this.A01;
                C36571hz c36571hzA0W = AbstractC22356AkH.A0W(c24283BdI.A00);
                ImmutableList immutableList = c24283BdI.A01.A08;
                C24750yX.A0C(immutableList);
                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(UserKey.A00((Long) it.next()));
                }
                return c36571hzA0W.A0O(ImmutableList.copyOf((Collection) arrayListA1R), false);
            case 11:
                return new DQU((Context) this.A00, (C24428Bfd) this.A01);
            case 12:
                GS7 gs7 = GS7.A00;
                C463622e c463622e = (C463622e) this.A01;
                EnumC680638i enumC680638i = EnumC680638i.LEAVE;
                ImmutableSet<ThreadKey> immutableSet = (ImmutableSet) this.A00;
                gs7.A04(enumC680638i, immutableSet.size());
                for (ThreadKey threadKey : immutableSet) {
                    C24750yX.A0F(threadKey);
                    C463622e.A00(enumC680638i, threadKey, c463622e);
                }
                return C0Es.A00;
            case 13:
                C2Y4 c2y4 = (C2Y4) this.A01;
                if (c2y4.A04 == EnumC35341fo.A0A) {
                    return new C28467DbI(c2y4.A00, (MigColorScheme) this.A00);
                }
                return null;
            case 14:
                return new C28466DbH(((C2Y4) this.A01).A00, (MigColorScheme) this.A00);
            case 15:
                return new C4HG((MigColorScheme) this.A00, C2Y4.A00((C2Y4) this.A01)) { // from class: X.2Yg
                    public final MigColorScheme A00;
                    public final boolean A01;

                    public C53052Yg(MigColorScheme migColorScheme, boolean z3) {
                        C24750yX.A0G(migColorScheme, 1);
                        this.A00 = migColorScheme;
                        this.A01 = z3;
                    }

                    @Override // p000X.C4HG
                    public /* bridge */ /* synthetic */ C1GB A00(C41681s6 c41681s6, C3d3 c3d3, Object obj) {
                        Integer num2;
                        C52342Tr c52342Tr = (C52342Tr) obj;
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c52342Tr, 1);
                        C24750yX.A0G(c3d3, 2);
                        Context context = c41681s6.A0C;
                        C24750yX.A0C(context);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        C271818c c271818c = new C271818c(67762);
                        String strA00 = c52342Tr.A00;
                        if (strA00 != null) {
                            ThreadKey threadKey2 = ((C52992Xz) c3d3).A00;
                            if (threadKey2.A13() && !((C34781ei) c271818c.get()).A1T(String.valueOf(threadKey2.A0w())) && strA00.startsWith(C18N.A0t(context, 2132034759))) {
                                C34781ei c34781ei = (C34781ei) c271818c.get();
                                C24750yX.A0G(fbUserSessionA06, 0);
                                C34781ei.A02(c34781ei);
                                if (C18N.A1X(C1CO.A03(), 72340211483218444L)) {
                                    strA00 = AbstractC26256CaR.A00(context, EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED, strA00);
                                }
                            }
                        } else {
                            strA00 = null;
                        }
                        C53062Yh c53062Yh = new C53062Yh(AbstractC07670Bu.A00(c52342Tr.A01), strA00);
                        C52992Xz c52992Xz = (C52992Xz) c3d3;
                        C53092Yk c53092Yk = (C53092Yk) c52992Xz.A01.A00(C53092Yk.A01);
                        if (c53092Yk == null || (num2 = c53092Yk.A00) == null) {
                            num2 = (!c52992Xz.A04 || this.A01) ? C0RG.A01 : C0RG.A0N;
                        }
                        C53122Yn c53122YnA00 = AbstractC53102Yl.A00(num2);
                        C53142Yp c53142Yp = new C53142Yp(c41681s6, new C53132Yo());
                        c53142Yp.A2Q(fbUserSessionA06);
                        c53142Yp.A2S(c53062Yh);
                        c53142Yp.A01.A08 = c52992Xz.A04;
                        c53142Yp.A2R(c53122YnA00.A05);
                        c53142Yp.A2P(this.A00.CsG(c53122YnA00.A01));
                        c53142Yp.A2A("thread_name");
                        c53142Yp.A1o(C28u.FLEX_START);
                        return c53142Yp.A2N();
                    }
                };
            case 16:
                MigColorScheme migColorScheme = (MigColorScheme) this.A00;
                C53152Yq c53152Yq = new AbstractC88524Ao(migColorScheme) { // from class: X.2Yq
                    public final MigColorScheme A00;

                    public C53152Yq(MigColorScheme migColorScheme2) {
                        C24750yX.A0G(migColorScheme2, 1);
                        this.A00 = migColorScheme2;
                    }

                    @Override // p000X.AbstractC88524Ao
                    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c1gb, 1);
                        C24750yX.A0G(c3d3, 3);
                        Context context = c41681s6.A0C;
                        C24750yX.A0C(context);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        C272118f.A01(66945);
                        if (((C52992Xz) c3d3).A01.A00(C52432Ui.A01) != null) {
                            C24750yX.A0G(fbUserSessionA06, 0);
                            if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341349643262790L)) {
                                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                                anonymousClass273A01.A2P(c1gb);
                                C82613sP c82613sP = new C82613sP(c41681s6, new C82603sO());
                                C82603sO c82603sO = c82613sP.A01;
                                c82603sO.A00 = fbUserSessionA06;
                                BitSet bitSet = c82613sP.A02;
                                bitSet.set(1);
                                c82603sO.A01 = this.A00;
                                bitSet.set(0);
                                c82613sP.A1s(AnonymousClass277.START, EnumC45451zD.A05.A00());
                                c82613sP.A0Z(0.0f);
                                AbstractC88894Cm.A05(bitSet, c82613sP.A03, 2);
                                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                    c82613sP.A0D();
                                }
                                anonymousClass273A01.A2P(c82603sO);
                                anonymousClass273A01.A2R(C28u.CENTER);
                                return anonymousClass273A01.A00;
                            }
                        }
                        return c1gb;
                    }
                };
                C53162Yr c53162Yr = new AbstractC88524Ao(migColorScheme2) { // from class: X.2Yr
                    public final MigColorScheme A00;

                    public C53162Yr(MigColorScheme migColorScheme2) {
                        C24750yX.A0G(migColorScheme2, 1);
                        this.A00 = migColorScheme2;
                    }

                    @Override // p000X.AbstractC88524Ao
                    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
                        String str;
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c1gb, 1);
                        C24750yX.A0G(c3d3, 3);
                        C52462Ul c52462Ul = (C52462Ul) ((C52992Xz) c3d3).A01.A00(C52462Ul.A01);
                        if (c52462Ul == null || (str = c52462Ul.A00) == null) {
                            return c1gb;
                        }
                        FbUserSession fbUserSessionA04 = C1BN.A04(C41681s6.A00(c41681s6));
                        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                        anonymousClass273A00.A2P(c1gb);
                        anonymousClass273A00.A2P(new C1H4(fbUserSessionA04, this.A00, str) { // from class: X.33N
                            public final FbUserSession A00;
                            public final MigColorScheme A01;
                            public final String A02;

                            {
                                C18P.A1I(fbUserSessionA04, migColorScheme);
                                this.A00 = fbUserSessionA04;
                                this.A01 = migColorScheme;
                                this.A02 = str;
                            }

                            @Override // p000X.C1H4
                            public C1GB render(C479229a c479229a) {
                                C24750yX.A0G(c479229a, 0);
                                C29Y c29y = C29X.A02;
                                C29X c29xA00 = C61672qw.A00(C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(6.0d)), C0RG.A0C, 0.0f, 1);
                                C41681s6 c41681s62 = c479229a.A06;
                                C2H4 c2h4A00 = C1GB.A00(c41681s62);
                                C41681s6 c41681s63 = c2h4A00.A00;
                                C2IJ c2ijA05 = C2II.A05(c41681s63, 0);
                                c2ijA05.A2W(this.A02);
                                c2ijA05.A2U(C2I4.A02.A00(C41681s6.A00(c41681s63)));
                                c2ijA05.A2Q(11.0f);
                                MigColorScheme migColorScheme2 = this.A01;
                                c2ijA05.A00.A0L = migColorScheme2.BOd();
                                c2ijA05.A2R(1);
                                c2ijA05.A1Q(new C64X(C0CS.A00(r2, 4.0f), migColorScheme2.AjU()));
                                c2ijA05.A10(4.0f);
                                c2ijA05.A11(1.0f);
                                c2h4A00.A00(c2ijA05.A2N());
                                return C2H5.A0Y(c41681s62, c2h4A00, c29xA00);
                            }
                        });
                        anonymousClass273A00.A2U();
                        return anonymousClass273A00.A00;
                    }
                };
                C53172Ys c53172Ys = new AbstractC88524Ao(migColorScheme2) { // from class: X.2Ys
                    public final MigColorScheme A00;

                    public C53172Ys(MigColorScheme migColorScheme2) {
                        C24750yX.A0G(migColorScheme2, 1);
                        this.A00 = migColorScheme2;
                    }

                    @Override // p000X.AbstractC88524Ao
                    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c1gb, 1);
                        C24750yX.A0G(c3d3, 3);
                        if (((C52992Xz) c3d3).A01.A00(C52432Ui.A01) == null) {
                            return c1gb;
                        }
                        Context context = c41681s6.A0C;
                        C24750yX.A0C(context);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                        c26uA01.A2P(new C1H4(fbUserSessionA06, this.A00) { // from class: X.3sQ
                            public final FbUserSession A00;
                            public final MigColorScheme A01;

                            {
                                C24750yX.A0G(fbUserSessionA06, 1);
                                C24750yX.A0G(migColorScheme, 2);
                                this.A00 = fbUserSessionA06;
                                this.A01 = migColorScheme;
                            }

                            @Override // p000X.C1H4
                            public C1GB render(C479229a c479229a) {
                                C24750yX.A0G(c479229a, 0);
                                C29Y c29y = C29X.A02;
                                C29X c29x = new C29X(null, new C61682qx(C0RG.A0A, 0, Double.doubleToRawLongBits(EnumC45451zD.A09.A00())));
                                C41681s6 c41681s62 = c479229a.A06;
                                C2H4 c2h4 = new C2H4(c41681s62, new ArrayList());
                                String strA0P = c2h4.A00.A0P(2132034191);
                                Integer num2 = C0RG.A00;
                                C29T c29t = AbstractC53102Yl.A00(num2).A06;
                                c2h4.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, AbstractC53102Yl.A00(num2).A02, null, c29t, this.A01, null, strA0P, null, null, 1.0f, Float.MAX_VALUE, 1, false, false, true, false, false, false, false));
                                return C2H5.A0g(c41681s62, c2h4, c29x, null, null, null, null, null, false);
                            }
                        });
                        c26uA01.A2P(c1gb);
                        return c26uA01.A00;
                    }
                };
                C2Y4 c2y42 = (C2Y4) this.A01;
                FbUserSession fbUserSession = c2y42.A00;
                C53182Yt c53182Yt = new AbstractC88524Ao(fbUserSession, migColorScheme2) { // from class: X.2Yt
                    public final FbUserSession A00;
                    public final MigColorScheme A01;

                    public C53182Yt(FbUserSession fbUserSession2, MigColorScheme migColorScheme2) {
                        C24750yX.A0G(migColorScheme2, 1);
                        this.A01 = migColorScheme2;
                        this.A00 = fbUserSession2;
                    }

                    @Override // p000X.AbstractC88524Ao
                    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
                        String str;
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c1gb, 1);
                        C24750yX.A0G(c3d3, 3);
                        C2V5 c2v5 = (C2V5) ((C52992Xz) c3d3).A01.A00(C2V5.A01);
                        if (c2v5 == null || (str = c2v5.A00) == null) {
                            return c1gb;
                        }
                        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                        c26uA01.A2P(new C1H4(this.A00, this.A01, str) { // from class: X.3o4
                            public final FbUserSession A00;
                            public final MigColorScheme A01;
                            public final String A02;

                            {
                                C24750yX.A0G(fbUserSession, 1);
                                C24750yX.A0G(migColorScheme, 3);
                                this.A00 = fbUserSession;
                                this.A02 = str;
                                this.A01 = migColorScheme;
                            }

                            @Override // p000X.C1H4
                            public C1GB render(C479229a c479229a) {
                                C24750yX.A0G(c479229a, 0);
                                C2HE c2heA05 = C2H9.A05(c479229a.A06, 0);
                                c2heA05.A2v(false);
                                c2heA05.A2q(this.A02);
                                c2heA05.A2o(C29T.A02);
                                c2heA05.A2n(C29V.A0B);
                                c2heA05.A2p(this.A01);
                                return c2heA05.A2N();
                            }
                        });
                        c26uA01.A2P(c1gb);
                        return c26uA01.A00;
                    }
                };
                C53192Yu c53192Yu = new AbstractC88524Ao(fbUserSession2, migColorScheme2) { // from class: X.2Yu
                    public final FbUserSession A00;
                    public final MigColorScheme A01;

                    @NeverInline
                    public C53192Yu(FbUserSession fbUserSession2, MigColorScheme migColorScheme2) {
                        C24750yX.A0G(migColorScheme2, 2);
                        this.A00 = fbUserSession2;
                        this.A01 = migColorScheme2;
                    }

                    @Override // p000X.AbstractC88524Ao
                    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c1gb, 1);
                        C24750yX.A0G(c3d3, 3);
                        C272118f.A01(68133);
                        String strValueOf2 = String.valueOf(((C52992Xz) c3d3).A00.A0w());
                        if (!C51682Qq.A00(strValueOf2) && !C24750yX.areEqual(strValueOf2, "156025504001094")) {
                            return c1gb;
                        }
                        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A01.A2P(c1gb);
                        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                        c49312FhA05.A2S(c45761zk.A0B(EnumC34131dQ.A0x, EnumC45771zl.SIZE_32, this.A01.BMz()));
                        c49312FhA05.A0a(20.0f);
                        c49312FhA05.A0p(20.0f);
                        c49312FhA05.A0Z(0.0f);
                        anonymousClass273A01.A2P(c49312FhA05.A2N());
                        anonymousClass273A01.A2R(C28u.CENTER);
                        return anonymousClass273A01.A00;
                    }
                };
                EnumC35341fo enumC35341fo = c2y42.A04;
                CH9 ch9 = enumC35341fo == EnumC35341fo.A0B || (enumC35341fo == EnumC35341fo.A0A && C18N.A1X(AbstractC93744aC.A0L(c2y42.A01), 36321421731776094L)) ? new CH9(fbUserSession2, migColorScheme2) : null;
                C53202Yv c53202Yv = new AbstractC88524Ao(migColorScheme2) { // from class: X.2Yv
                    public final MigColorScheme A00;

                    public C53202Yv(MigColorScheme migColorScheme2) {
                        C24750yX.A0G(migColorScheme2, 1);
                        this.A00 = migColorScheme2;
                    }

                    @Override // p000X.AbstractC88524Ao
                    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
                        C24750yX.A0G(c1gb, 1);
                        C24750yX.A0G(c3d3, 3);
                        ((C52992Xz) c3d3).A01.A00(C2Z0.A00);
                        return c1gb;
                    }
                };
                boolean zA1W = C18O.A1W(enumC35341fo, EnumC35341fo.A0C);
                CH5 ch5 = zA1W ? new CH5(migColorScheme2) : null;
                CH6 ch6 = zA1W ? new CH6(migColorScheme2) : null;
                AbstractC33121bL.A0E();
                return AbstractC16250gj.A1H(c53152Yq, c53162Yr, c53172Ys, c53182Yt, c53192Yu, ch9, c53202Yv, ch5, ch6, AbstractC53232Yy.A00() ? new C3l5() : null, AbstractC53232Yy.A00() ? new C78653l6() : null, AbstractC53232Yy.A00() ? new AbstractC88524Ao(fbUserSession2, migColorScheme2, 18.0f, false) { // from class: X.2ZH
                    public final C273418w A00;
                    public final float A01;
                    public final FbUserSession A02;
                    public final MigColorScheme A03;
                    public final boolean A04;

                    public C2ZH(FbUserSession fbUserSession2, MigColorScheme migColorScheme2, float f, boolean z3) {
                        C24750yX.A0G(migColorScheme2, 2);
                        this.A02 = fbUserSession2;
                        this.A03 = migColorScheme2;
                        this.A01 = f;
                        this.A04 = z3;
                        this.A00 = C273518x.A00(16710);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:32:0x0023  */
                    @Override // p000X.AbstractC88524Ao
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
                        boolean z3;
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c1gb, 1);
                        C24750yX.A0G(c3d3, 3);
                        C52992Xz c52992Xz = (C52992Xz) c3d3;
                        C2V1 c2v1 = (C2V1) c52992Xz.A01.A00(C2V1.A01);
                        if (c2v1 != null) {
                            z3 = c2v1.A00 > 0;
                        }
                        if (!c52992Xz.A00.A15() || !z3) {
                            return c1gb;
                        }
                        C53122Yn c53122YnA00 = AbstractC53102Yl.A00(C0RG.A01);
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A01.A2P(c1gb);
                        anonymousClass273A01.A2P(new C1H4(this.A02, (C45761zk) this.A00.A00.get(), c53122YnA00.A00, c53122YnA00.A04, this.A03, this.A01, this.A04) { // from class: X.3lc
                            public final float A00;
                            public final C45761zk A01;
                            public final C29V A02;
                            public final C29T A03;
                            public final MigColorScheme A04;
                            public final FbUserSession A05;
                            public final boolean A06;

                            {
                                C24750yX.A0G(fbUserSession, 1);
                                C24750yX.A0G(migColorScheme, 2);
                                C24750yX.A0G(c45761zk, 3);
                                C24750yX.A0G(c29t, 4);
                                C24750yX.A0G(c29v, 5);
                                this.A05 = fbUserSession;
                                this.A04 = migColorScheme;
                                this.A01 = c45761zk;
                                this.A03 = c29t;
                                this.A02 = c29v;
                                this.A00 = f;
                                this.A06 = z2;
                            }

                            @Override // p000X.C1H4
                            public C1GB render(C479229a c479229a) {
                                C24750yX.A0G(c479229a, 0);
                                C29Y c29y = C29X.A02;
                                C2H1 c2h1 = null;
                                C29X c29x = new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A00, C28u.CENTER, 1)), new C61682qx(C0RG.A0B, 0, Double.doubleToRawLongBits(-2.0d))), new C61672qw(C0RG.A0C, 0.0f, 1));
                                C41681s6 c41681s62 = c479229a.A06;
                                C2H4 c2h4 = new C2H4(c41681s62, new ArrayList());
                                if (this.A06) {
                                    C29T c29t2 = this.A03;
                                    C29V c29v2 = this.A02;
                                    MigColorScheme migColorScheme2 = this.A04;
                                    c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v2, null, c29t2, migColorScheme2, null, " \u00b7", null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false);
                                }
                                c2h4.A00(c2h1);
                                C2GG c2ggA05 = C2GF.A05(c2h4.A00);
                                c2ggA05.A2S(this.A01.A05(EnumC34131dQ.A2h, EnumC45771zl.SIZE_32));
                                c2ggA05.A2P(this.A04.CsG(this.A02));
                                float f2 = this.A00;
                                c2ggA05.A0p(f2);
                                c2ggA05.A0a(f2);
                                c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
                                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                    c2ggA05.A0D();
                                }
                                C2GF c2gf = c2ggA05.A00;
                                C24750yX.A0C(c2gf);
                                c2h4.A00(c2gf);
                                return C2H5.A0g(c41681s62, c2h4, c29x, null, null, null, null, null, false);
                            }
                        });
                        return anonymousClass273A01.A00;
                    }
                } : null);
            case 17:
                C2Y4 c2y43 = (C2Y4) this.A01;
                return C2Y4.A02(c2y43) ? new C197989Wk() : new C81933r6((MigColorScheme) this.A00, C2Y4.A00(c2y43));
            case 18:
                C2Y4 c2y44 = (C2Y4) this.A01;
                return C2Y4.A02(c2y44) ? new AnonymousClass362() : new C2ZE(null, (MigColorScheme) this.A00, C2Y4.A00(c2y44));
            case 19:
                C2Y4 c2y45 = (C2Y4) this.A01;
                FbUserSession fbUserSession2 = c2y45.A00;
                C2ZH c2zh = AbstractC53232Yy.A00() ? null : new AbstractC88524Ao(fbUserSession2, (MigColorScheme) this.A00, 20.0f, true) { // from class: X.2ZH
                    public final C273418w A00;
                    public final float A01;
                    public final FbUserSession A02;
                    public final MigColorScheme A03;
                    public final boolean A04;

                    public C2ZH(FbUserSession fbUserSession22, MigColorScheme migColorScheme2, float f, boolean z3) {
                        C24750yX.A0G(migColorScheme2, 2);
                        this.A02 = fbUserSession22;
                        this.A03 = migColorScheme2;
                        this.A01 = f;
                        this.A04 = z3;
                        this.A00 = C273518x.A00(16710);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:32:0x0023  */
                    @Override // p000X.AbstractC88524Ao
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
                        boolean z3;
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c1gb, 1);
                        C24750yX.A0G(c3d3, 3);
                        C52992Xz c52992Xz = (C52992Xz) c3d3;
                        C2V1 c2v1 = (C2V1) c52992Xz.A01.A00(C2V1.A01);
                        if (c2v1 != null) {
                            z3 = c2v1.A00 > 0;
                        }
                        if (!c52992Xz.A00.A15() || !z3) {
                            return c1gb;
                        }
                        C53122Yn c53122YnA00 = AbstractC53102Yl.A00(C0RG.A01);
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A01.A2P(c1gb);
                        anonymousClass273A01.A2P(new C1H4(this.A02, (C45761zk) this.A00.A00.get(), c53122YnA00.A00, c53122YnA00.A04, this.A03, this.A01, this.A04) { // from class: X.3lc
                            public final float A00;
                            public final C45761zk A01;
                            public final C29V A02;
                            public final C29T A03;
                            public final MigColorScheme A04;
                            public final FbUserSession A05;
                            public final boolean A06;

                            {
                                C24750yX.A0G(fbUserSession, 1);
                                C24750yX.A0G(migColorScheme, 2);
                                C24750yX.A0G(c45761zk, 3);
                                C24750yX.A0G(c29t, 4);
                                C24750yX.A0G(c29v, 5);
                                this.A05 = fbUserSession;
                                this.A04 = migColorScheme;
                                this.A01 = c45761zk;
                                this.A03 = c29t;
                                this.A02 = c29v;
                                this.A00 = f;
                                this.A06 = z2;
                            }

                            @Override // p000X.C1H4
                            public C1GB render(C479229a c479229a) {
                                C24750yX.A0G(c479229a, 0);
                                C29Y c29y = C29X.A02;
                                C2H1 c2h1 = null;
                                C29X c29x = new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A00, C28u.CENTER, 1)), new C61682qx(C0RG.A0B, 0, Double.doubleToRawLongBits(-2.0d))), new C61672qw(C0RG.A0C, 0.0f, 1));
                                C41681s6 c41681s62 = c479229a.A06;
                                C2H4 c2h4 = new C2H4(c41681s62, new ArrayList());
                                if (this.A06) {
                                    C29T c29t2 = this.A03;
                                    C29V c29v2 = this.A02;
                                    MigColorScheme migColorScheme2 = this.A04;
                                    c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v2, null, c29t2, migColorScheme2, null, " \u00b7", null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false);
                                }
                                c2h4.A00(c2h1);
                                C2GG c2ggA05 = C2GF.A05(c2h4.A00);
                                c2ggA05.A2S(this.A01.A05(EnumC34131dQ.A2h, EnumC45771zl.SIZE_32));
                                c2ggA05.A2P(this.A04.CsG(this.A02));
                                float f2 = this.A00;
                                c2ggA05.A0p(f2);
                                c2ggA05.A0a(f2);
                                c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
                                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                    c2ggA05.A0D();
                                }
                                C2GF c2gf = c2ggA05.A00;
                                C24750yX.A0C(c2gf);
                                c2h4.A00(c2gf);
                                return C2H5.A0g(c41681s62, c2h4, c29x, null, null, null, null, null, false);
                            }
                        });
                        return anonymousClass273A01.A00;
                    }
                };
                C4EP anonymousClass364 = C2Y4.A02(c2y45) ? new AnonymousClass364() : new AbstractC88524Ao((MigColorScheme) this.A00, C2Y4.A00(c2y45)) { // from class: X.2ZI
                    public final MigColorScheme A00;
                    public final boolean A01;

                    public C2ZI(MigColorScheme migColorScheme2, boolean z3) {
                        C24750yX.A0G(migColorScheme2, 1);
                        this.A00 = migColorScheme2;
                        this.A01 = z3;
                    }

                    @Override // p000X.AbstractC88524Ao
                    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
                        CharSequence charSequence;
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c1gb, 1);
                        C24750yX.A0G(obj, 2);
                        C24750yX.A0G(c3d3, 3);
                        C52992Xz c52992Xz = (C52992Xz) c3d3;
                        HeterogeneousMap heterogeneousMap = c52992Xz.A01;
                        AnonymousClass289 anonymousClass289 = C2Ux.A03;
                        C2Ux c2Ux = (C2Ux) heterogeneousMap.A00(anonymousClass289);
                        if (c2Ux == null || (charSequence = c2Ux.A00) == null) {
                            return c1gb;
                        }
                        C2Ux c2Ux2 = (C2Ux) heterogeneousMap.A00(anonymousClass289);
                        boolean z3 = c2Ux2 != null ? c2Ux2.A02 : false;
                        C2Ux c2Ux3 = (C2Ux) heterogeneousMap.A00(anonymousClass289);
                        boolean z4 = c2Ux3 != null ? c2Ux3.A01 : false;
                        C53122Yn c53122YnA00 = AbstractC53102Yl.A00((!c52992Xz.A04 || this.A01) ? z3 ? C0RG.A0Y : C0RG.A01 : C0RG.A0N);
                        Context context = c41681s6.A0C;
                        C24750yX.A0C(context);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
                        FbUserSession fbUserSession3 = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A01.A2P(c1gb);
                        MigColorScheme migColorScheme2 = this.A00;
                        C29T c29t = c53122YnA00.A07;
                        C29V c29v = c53122YnA00.A03;
                        C29Y c29y = C29X.A02;
                        anonymousClass273A01.A2P(new C2ZL(fbUserSessionA06, new C29X(null, new C61672qw(C0RG.A0C, 0.0f, 1)), c29v, c29t, migColorScheme2, charSequence, z4));
                        return anonymousClass273A01.A00;
                    }
                };
                C0M4 c0m4 = c2y45.A01.A00;
                if (!((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36318088836494697L)) {
                    z = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36318088836822382L);
                }
                C58512jl c58512jl = z ? new AbstractC88524Ao(fbUserSession22, (MigColorScheme) this.A00) { // from class: X.2jl
                    public final FbUserSession A00;
                    public final MigColorScheme A01;

                    public C58512jl(FbUserSession fbUserSession22, MigColorScheme migColorScheme2) {
                        C24750yX.A0G(migColorScheme2, 1);
                        this.A01 = migColorScheme2;
                        this.A00 = fbUserSession22;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:55:0x006b, code lost:
                    
                        if (r0 != false) goto L61;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:60:0x0078, code lost:
                    
                        if (r0 == false) goto L56;
                     */
                    @Override // p000X.AbstractC88524Ao
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
                        boolean zA01;
                        boolean zA00;
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c1gb, 1);
                        C24750yX.A0G(c3d3, 3);
                        C52992Xz c52992Xz = (C52992Xz) c3d3;
                        C59842ne c59842ne = (C59842ne) c52992Xz.A01.A00(C59842ne.A01);
                        if (c59842ne != null) {
                            EnumC681638s enumC681638s = c59842ne.A00;
                            FbUserSession fbUserSession3 = this.A00;
                            Context contextA00 = C41681s6.A00(c41681s6);
                            ThreadKey threadKey2 = c52992Xz.A00;
                            C36711iD c36711iD = (C36711iD) AbstractC272018e.A05(68092);
                            C41G c41g = (C41G) AbstractC272018e.A05(69569);
                            C41H c41h = (C41H) AbstractC272018e.A05(68085);
                            switch (enumC681638s.ordinal()) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 8:
                                case 10:
                                    zA00 = c41h.A01(fbUserSession3, threadKey2);
                                    break;
                                case 6:
                                    if (!c36711iD.A03(fbUserSession3)) {
                                        zA01 = c41g.A01(fbUserSession3);
                                        break;
                                    }
                                    C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                                    c26uA01.A2P(c1gb);
                                    C29T c29t = C29T.A04;
                                    MigColorScheme migColorScheme2 = this.A01;
                                    c26uA01.A2P(new C33R(contextA00, fbUserSession3, c29t, enumC681638s, migColorScheme2, migColorScheme2.BCT()));
                                    return c26uA01.A00;
                                case 7:
                                    C24750yX.A0G(fbUserSession3, 0);
                                    if (c36711iD.A00(fbUserSession3)) {
                                        zA01 = C18N.A1X(C1CO.A08(), 36322203414907566L);
                                        break;
                                    }
                                    break;
                                case 9:
                                    zA00 = c41g.A00(fbUserSession3);
                                    break;
                                default:
                                    throw C18N.A16();
                            }
                        }
                        return c1gb;
                    }
                } : null;
                EnumC35341fo enumC35341fo2 = c2y45.A04;
                EnumC35341fo enumC35341fo3 = EnumC35341fo.A06;
                if (enumC35341fo2 == enumC35341fo3) {
                    z2 = C18N.A1X((InterfaceC90164Io) c0m4.get(), 36320820435501954L);
                }
                return AbstractC16250gj.A1H(c2zh, anonymousClass364, c58512jl, z2 ? new CH7((MigColorScheme) this.A00) : null, enumC35341fo2 == enumC35341fo3 ? new CH8((MigColorScheme) this.A00) : null, new C2ZK(new C2ZJ(EnumC45451zD.A09.A00())));
            case 20:
                C25078Bq7 c25078Bq7 = (C25078Bq7) this.A01;
                C41681s6 c41681s6 = ((C479229a) this.A00).A06;
                InterfaceC164647mX interfaceC164647mX = c25078Bq7.A04;
                AbstractC188088tg abstractC188088tg = c25078Bq7.A06;
                if (!(interfaceC164647mX instanceof C5WZ)) {
                    return null;
                }
                ImmutableList immutableList2 = ((C5WZ) interfaceC164647mX).A01;
                if (immutableList2.isEmpty()) {
                    return null;
                }
                return abstractC188088tg.A00(C41681s6.A00(c41681s6), C0RG.A0C, AbstractC93744aC.A0g(immutableList2, 0));
            case 21:
                if (this.A00 != null) {
                    return ((C25078Bq7) this.A01).A05.A00.getValue();
                }
                return null;
            case 22:
                C25093BqM c25093BqM = (C25093BqM) this.A01;
                AbstractC188088tg abstractC188088tg2 = c25093BqM.A06;
                if (abstractC188088tg2 != null) {
                    return abstractC188088tg2.A00(AbstractC22353AkE.A0A(this.A00), C0RG.A0C, c25093BqM.A03);
                }
                return null;
            case 23:
                return new H6Z((FbUserSession) this.A01, ((C32819Fcg) this.A00).A08.A01);
            case 24:
                C113045Rr c113045Rr = (C113045Rr) this.A00;
                ThreadKey threadKey2 = (ThreadKey) this.A01;
                return c113045Rr.A00(null, threadKey2.A15() ? 4096 : 0, threadKey2.A0x());
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            default:
                return A00(this, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C138046dM c138046dM = (C138046dM) ((C2JG) this.A01).A00();
                if (c138046dM != null) {
                    ((C2JG) this.A00).A00();
                    C138036dL c138036dL = c138046dM.A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c138036dL.A01;
                    c1ye.A05("messaging.threadview.titlebar.profileimage.TitleBarProfileImageInterfaceSpec", "onDetached");
                    try {
                        if (C138036dL.A00(c138036dL)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(174), "onDetached");
                            try {
                                try {
                                    throw AnonymousClass001.A0R("threadViewSurface");
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                HeraMessengerPluginImplementation heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) this.A01;
                Context applicationContext = heraMessengerPluginImplementation.A0G.getApplicationContext();
                C24750yX.A0C(applicationContext);
                C4D0 c4d0 = heraMessengerPluginImplementation.A0c;
                int i3 = QWF.A01.A00.nodeId;
                LinkedDeviceManager linkedDeviceManager = (LinkedDeviceManager) this.A00;
                InterfaceC44618Kzc interfaceC44618Kzc = heraMessengerPluginImplementation.A0Q;
                EnumC39954Ixb enumC39954Ixb = EnumC39954Ixb.A05;
                String strBGD = ((MobileConfigUnsafeContext) C4e7.A00()).BGD(36883899240744419L);
                C24750yX.A0C(strBGD);
                C03R c03r = new C03R(enumC39954Ixb, strBGD);
                EnumC39954Ixb enumC39954Ixb2 = EnumC39954Ixb.A03;
                String strBGD2 = ((MobileConfigUnsafeContext) C4e7.A00()).BGD(36883899240809956L);
                C24750yX.A0C(strBGD2);
                C03R c03r2 = new C03R(enumC39954Ixb2, strBGD2);
                EnumC39954Ixb enumC39954Ixb3 = EnumC39954Ixb.A07;
                String strBGD3 = ((MobileConfigUnsafeContext) C4e7.A00()).BGD(36883899241465317L);
                C24750yX.A0C(strBGD3);
                AppLinksTransportProvider appLinksTransportProvider = new AppLinksTransportProvider(applicationContext, c4d0, i3, linkedDeviceManager, null, null, interfaceC44618Kzc, C05A.A0D(c03r, c03r2, new C03R(enumC39954Ixb3, strBGD3)), (InterfaceC44501Kxj) heraMessengerPluginImplementation.A0b.getValue(), null, ((MobileConfigUnsafeContext) C4e7.A00()).Ac4(36320949288322044L), 560, null);
                appLinksTransportProvider.addOnDeviceStateChangedListener(heraMessengerPluginImplementation.A0P);
                heraMessengerPluginImplementation.A03 = appLinksTransportProvider;
                return appLinksTransportProvider;
        }
    }
}
