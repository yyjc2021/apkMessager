package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.memories.e2ee.OnDeviceMemoriesController;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.publicchats.broadcastchats.threaddetails.biimredirectbottomsheet.ChannelHeaderBiimRedirectBottomSheet;
import com.facebook.messaging.publicchats.plugins.threadview.threadviewtitleclick.UnjoinedBroadcastChannelThreadViewTitleClickImplementation;
import com.facebook.messaging.reactions.plugins.reactions.suggestion.CustomReactionSuggestionImplementation;
import com.facebook.messaging.threadlist.pin.nux.PinNuxBottomSheetFragment;
import com.facebook.messaging.threadsettings.plugins.threadviewentrypoint.threadviewtitleclick.ThreadViewTitleClick;
import com.facebook.messaging.xma.logging.plugins.messagewrapperdecoration.xmaeventsloggingmessagewrapperdecoration.XmaEventsLoggingMessageWrapperDecorationImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.rsys.view.gen.MessengerCallingModel;
import com.facebook.stickers.model.Sticker;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.activity.event.ResumeActivityEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.drawer.event.ActivateDrawerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.standalone.event.ActivateStandaloneMediaPickerEvent;
import com.facebook.xapp.messaging.composer.rowselector.event.ActivateRowSelectorPluginEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import com.facebook.xapp.messaging.composer.stickersuggestions.event.ActivateStickerSuggestionsEvent;
import com.facebook.xapp.messaging.composer.stickersuggestions.event.ClearStickerSuggestionsEvent;
import com.facebook.xapp.messaging.composer.text.event.TextFieldCollapseEvent;
import com.facebook.xapp.messaging.composer.theme.customization.event.OpenThemeCustomizationEvent;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRenderStart;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListViewPortChanged;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnMessagesRenderStart;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.8qQ */
/* loaded from: classes5.dex */
public final class C186668qQ extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f450$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C186668qQ(int i, Object obj, Object obj2) {
        super(1);
        this.f450$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01e5 A[Catch: Exception -> 0x0421, all -> 0x0423, TryCatch #3 {Exception -> 0x0421, blocks: (B:172:0x0106, B:174:0x012c, B:176:0x0130, B:178:0x0134, B:180:0x013c, B:182:0x014b, B:184:0x015a, B:186:0x0168, B:188:0x016e, B:190:0x0191, B:191:0x01c9, B:192:0x01e5, B:194:0x01fb, B:195:0x0209), top: B:275:0x0106, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(Object obj, C186668qQ c186668qQ, int i) {
        boolean z;
        C89744Gn c89744Gn;
        C41681s6 c41681s6;
        String str;
        C170877yM c170877yM;
        ComposerEvent composerEvent;
        CharSequence charSequence;
        long j;
        ThreadSummary threadSummary;
        Capabilities capabilities;
        String str2;
        boolean zA0F;
        switch (i) {
            case 1:
                int iA01 = AnonymousClass001.A01(obj);
                ((C2JG) c186668qQ.A00).A03(Integer.valueOf(iA01));
                E8T e8t = ((C120745md) c186668qQ.A01).A04;
                if (e8t != null) {
                    e8t.CZ9(iA01);
                }
                return C0Es.A00;
            case 2:
            case 4:
            case 6:
            case 8:
                C1512972b c1512972b = (C1512972b) c186668qQ.A01;
                EB6 eb6 = c1512972b.A04;
                C70B c70b = c1512972b.A08;
                eb6.CLk(true);
                eb6.C5r(true, c70b.A00);
                return C0Es.A00;
            case 17:
                C27198CqT c27198CqT = (C27198CqT) obj;
                C140636i0 c140636i0 = (C140636i0) c186668qQ.A01;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                LifecycleOwner viewLifecycleOwner = c140636i0.A05.getViewLifecycleOwner();
                Preconditions.checkNotNull(viewLifecycleOwner);
                c27198CqT.A00 = viewLifecycleOwner;
                OnDeviceMemoriesController onDeviceMemoriesController = (OnDeviceMemoriesController) AbstractC165617oR.A0o(c186668qQ.A00);
                Preconditions.checkNotNull(onDeviceMemoriesController);
                c27198CqT.A01 = onDeviceMemoriesController;
                return new DZB(c27198CqT);
            case 22:
                C27296CsB c27296CsB = (C27296CsB) obj;
                C140636i0 c140636i02 = (C140636i0) c186668qQ.A01;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession = c140636i02.A07;
                Preconditions.checkNotNull(fbUserSession);
                c27296CsB.A00 = fbUserSession;
                C146356sR c146356sR = ((AbstractC22421AlL) c140636i02).A0o;
                Preconditions.checkNotNull(c146356sR);
                c27296CsB.A03 = c146356sR;
                C26141CTs c26141CTs = (C26141CTs) AbstractC165617oR.A0o(c186668qQ.A00);
                Preconditions.checkNotNull(c26141CTs);
                c27296CsB.A01 = c26141CTs;
                c27296CsB.A02 = new C148706wT(((AbstractC22421AlL) c140636i02).A0a);
                return new DZI(c27296CsB);
            case 23:
                C27226Cqv c27226Cqv = (C27226Cqv) obj;
                C273418w c273418w = (C273418w) c186668qQ.A00;
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                C273418w.A0G(c273418w);
                c27226Cqv.A02 = AbstractC93744aC.A0R(C18O.A0O());
                c27226Cqv.A00 = ((AbstractC22421AlL) c186668qQ.A01).A0a;
                return new DZH(c27226Cqv);
            case 31:
                ((C83C) c186668qQ.A01).A00.onClick(AbstractC165617oR.A0F(obj).A00());
                return C0Es.A00;
            case 32:
                C6ZV c6zv = ((C8ZP) c186668qQ.A01).A00;
                if (c6zv != null) {
                    c6zv.A00();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C177558Vo c177558Vo = (C177558Vo) c186668qQ.A01;
                AbstractC90674Kz abstractC90674Kz = c177558Vo.A00;
                AbstractC480329m.A00((C2H4) c186668qQ.A00);
                C6TO c6to = (C6TO) AbstractC93744aC.A0e(abstractC90674Kz, 67529);
                Message message = c177558Vo.A01;
                c6to.A01(new C6CV(message.A1f, message.A1q));
                return C0Es.A00;
            case 34:
                C4b5 c4b5 = (C4b5) obj;
                C24750yX.A0G(c4b5, 0);
                View viewA00 = c4b5.A00();
                C136456aY c136456aY = ((C137966dE) c186668qQ.A01).A07.A00;
                C181808h4 c181808h4 = c136456aY.A04;
                if (c181808h4 != null) {
                    C181798h3 c181798h3 = c181808h4.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c181798h3.A08;
                    c1ye.A05("messaging.threadview.titlebar.titleclick.TitleClickInterfaceSpec", "onClick");
                    try {
                        if (C181798h3.A00(c181798h3)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.publicchats.threadview.threadviewtitleclick.UnjoinedBroadcastChannelThreadViewTitleClickImplementation", "onClick");
                            try {
                                try {
                                    UnjoinedBroadcastChannelThreadViewTitleClickImplementation unjoinedBroadcastChannelThreadViewTitleClickImplementation = c181798h3.A00;
                                    FragmentActivity fragmentActivityA0K = AbstractC165627oS.A0K(unjoinedBroadcastChannelThreadViewTitleClickImplementation.A00);
                                    if (fragmentActivityA0K != null) {
                                        C273418w.A0G(unjoinedBroadcastChannelThreadViewTitleClickImplementation.A02);
                                        ThreadKey threadKey = unjoinedBroadcastChannelThreadViewTitleClickImplementation.A03;
                                        C118315hS.A08(1, 140, threadKey.A04);
                                        C273418w.A0G(unjoinedBroadcastChannelThreadViewTitleClickImplementation.A01);
                                        C0X0 c0x0BH4 = fragmentActivityA0K.BH4();
                                        C24750yX.A0C(c0x0BH4);
                                        Object objA02 = unjoinedBroadcastChannelThreadViewTitleClickImplementation.A04.A06.A02("thread_entrypoint", null);
                                        C157627aL.A00(c0x0BH4, threadKey, (String) (objA02 != null ? objA02 : ""));
                                    }
                                    C18P.A18(c1ye);
                                } finally {
                                    th = th;
                                    if (!zA0F) {
                                    }
                                    C0CT.A00(j, 820237276);
                                    throw th;
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } else if (C181798h3.A01(c181798h3)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadsettings.threadviewentrypoint.threadviewtitleclick.ThreadViewTitleClick", "onClick");
                            try {
                                try {
                                    ThreadViewTitleClick threadViewTitleClick = c181798h3.A01;
                                    Context context = c181798h3.A04;
                                    ThreadKey threadKey2 = c181798h3.A07;
                                    C60U c60u = c181798h3.A09;
                                    C134296Sd c134296Sd = c181798h3.A0B;
                                    InterfaceC141096ir interfaceC141096ir = c181798h3.A0A;
                                    AbstractC90674Kz abstractC90674Kz2 = c181798h3.A06;
                                    C0X0 c0x0 = c181798h3.A05;
                                    C24750yX.A0G(context, 0);
                                    C18Q.A0J(1, threadKey2, c60u, c134296Sd, interfaceC141096ir);
                                    AbstractC93754aD.A1M(abstractC90674Kz2, c0x0);
                                    FbUserSession fbUserSession2 = threadViewTitleClick.A00;
                                    if (AbstractC44921yC.A00(viewA00).Baj() && (threadSummary = c60u.A03) != null && (capabilities = threadSummary.A13) != null && capabilities.A00(223) && C18N.A1X(C1CO.A08(), 36318990785657663L)) {
                                        ImmutableList immutableList = threadSummary.A1B;
                                        C24750yX.A0C(immutableList);
                                        ImmutableList immutableListA00 = AbstractC68863Dj.A00(immutableList);
                                        if (!immutableListA00.isEmpty() && (str2 = ((ThreadParticipant) immutableListA00.get(0)).A05.A0A.A00) != null && str2.length() != 0) {
                                            C118315hS c118315hS = (C118315hS) C272118f.A01(68126);
                                            long j2 = threadSummary.A0i.A04;
                                            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c118315hS.A00), ECE.A00(31));
                                            if (c62112rgA0A.isSampled()) {
                                                c62112rgA0A.A0H("action_name");
                                                C62112rg.A07(c62112rgA0A, TraceFieldType.AdhocEventName, 13);
                                                c62112rgA0A.A5q(CO7.A0W, AbstractC93724aA.A00(16));
                                                C62112rg.A07(c62112rgA0A, ECE.A00(76), 7);
                                                C62112rg.A07(c62112rgA0A, ECE.A00(87), 62);
                                                c62112rgA0A.A6X("thread_id", Long.valueOf(j2));
                                                c62112rgA0A.Beo();
                                            }
                                            ChannelHeaderBiimRedirectBottomSheet channelHeaderBiimRedirectBottomSheet = new ChannelHeaderBiimRedirectBottomSheet();
                                            Bundle bundleA0G = C18N.A0G();
                                            bundleA0G.putString("page_name", str2);
                                            bundleA0G.putLong("thread_id", j2);
                                            channelHeaderBiimRedirectBottomSheet.setArguments(bundleA0G);
                                            channelHeaderBiimRedirectBottomSheet.A0x(c0x0, "ChannelHeaderBiimRedirectBottomSheet");
                                        }
                                        C18P.A18(c1ye);
                                    } else {
                                        ((C40371pX) C272118f.A01(131187)).A00("Click on thread setting button", C0RG.A15);
                                        if (threadKey2.A17()) {
                                            ((C9wG) abstractC90674Kz2.A00(67741)).A00(EnumC177648We.A04);
                                        }
                                        ((GC4) AbstractC272018e.A05(82967)).A01(context, fbUserSession2, AbstractC44921yC.A00(viewA00), threadKey2, c60u, interfaceC141096ir, c134296Sd, ECE.A00(213));
                                        C18P.A18(c1ye);
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        }
                        c1ye.A00();
                        C136456aY.A01(c136456aY, 32);
                    } catch (Throwable th2) {
                        c1ye.A00();
                        throw th2;
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C138006dI c138006dI = (C138006dI) c186668qQ.A01;
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) c186668qQ.A00;
                InterfaceC22000Adx interfaceC22000Adx = c138006dI.A04;
                if (interfaceC22000Adx == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                MontageBucketInfo montageBucketInfo = c138006dI.A03;
                if (montageBucketInfo == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C40691qE c40691qE = (C40691qE) C273418w.A0D(c138006dI.A01);
                String strA00 = C18M.A00(46);
                if (c40691qE.A06(strA00)) {
                    ((C42024Ju1) C273418w.A0D(c138006dI.A02)).A09(interfaceC881248q.AgU().A0C, new AB5(c138006dI), null, strA00);
                } else {
                    interfaceC22000Adx.CFq(montageBucketInfo.A01);
                }
                return C0Es.A00;
            case 36:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                AbstractC165637oT.A1C(c27632Cyy);
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA02 = c27632Cyy.A02();
                C57A c57a = ((C5EL) c186668qQ.A01).A00;
                boolean z2 = c57a.A07;
                accessibilityNodeInfoCompatA02.A0J(z2);
                if (z2) {
                    c27632Cyy.A02().A0K(c57a.A08);
                }
                C1075453g c1075453g = (C1075453g) c186668qQ.A00;
                AbstractC42311tU.A00();
                if (AnonymousClass001.A1U(c1075453g.A00) && ((charSequence = c57a.A04) == null || charSequence.length() == 0)) {
                    c1075453g.A01(false);
                    c27632Cyy.A02().A0E(AbstractC41980JtB.A00(c27632Cyy.A00()));
                    c27632Cyy.A02().A0C(c57a.A06);
                    c1075453g.A00();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C80023nd c80023nd = (C80023nd) obj;
                C24750yX.A0G(c80023nd, 0);
                AbstractC186988qx abstractC186988qx = c80023nd.A00;
                if (abstractC186988qx != null) {
                    if (C8JG.A00(c80023nd).A01) {
                        C185578o2 c185578o2 = (C185578o2) c186668qQ.A00;
                        if (c185578o2.A0R && c185578o2.A05.add(32)) {
                            C78333kU.A00.A03("RtcNotificationController", "Added media projection permission to FG Service");
                            C78343kV.A03.A05("RtcNotificationControllerCallBinder", "Screen share initiating + media projection FGS type added", new Object[0]);
                            ((C209509xg) AbstractC165617oR.A0o(c186668qQ.A01)).A01();
                        }
                    }
                    if (C8QV.A00(abstractC186988qx).callState != 0 && C8QV.A00(abstractC186988qx).callState != 4) {
                        C185578o2.A01(abstractC186988qx, (C185578o2) c186668qQ.A00, false, true);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C168907v3 c168907v3 = (C168907v3) c186668qQ.A01;
                ComposerEvent composerEvent2 = c168907v3.A00.A03;
                if (composerEvent2 == null) {
                    z = false;
                } else {
                    c168907v3.A01.ARf(composerEvent2);
                    z = true;
                }
                return Boolean.valueOf(z);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C168897v2 c168897v2 = (C168897v2) c186668qQ.A01;
                C479229a c479229a = (C479229a) c186668qQ.A00;
                boolean z3 = c168897v2.A05;
                c89744Gn = c168897v2.A02;
                if (c89744Gn != null) {
                    if (z3) {
                        c41681s6 = c479229a.A06;
                        str = "DRAWER_GLYPH_COMPONENT_TAG";
                    } else {
                        c41681s6 = null;
                        str = null;
                    }
                    c170877yM = new C170877yM();
                    ActivateDrawerEvent activateDrawerEvent = new ActivateDrawerEvent();
                    activateDrawerEvent.A00 = c41681s6;
                    activateDrawerEvent.A01 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c170877yM.A02(activateDrawerEvent);
                    c89744Gn.A00(c170877yM);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c89744Gn = ((C168887v0) c186668qQ.A01).A02;
                c170877yM = new C170877yM();
                composerEvent = ActivateRowSelectorPluginEvent.A03;
                c170877yM.A00 = composerEvent;
                c89744Gn.A00(c170877yM);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c89744Gn = ((C80H) c186668qQ.A01).A02;
                if (c89744Gn != null) {
                    c170877yM = new C170877yM();
                    composerEvent = TextFieldCollapseEvent.A03;
                    c170877yM.A00 = composerEvent;
                    c89744Gn.A00(c170877yM);
                }
                return C0Es.A00;
            default:
                EB6 eb62 = ((C1512972b) c186668qQ.A01).A04;
                eb62.CLk(false);
                eb62.C5r(false, 0);
                return C0Es.A00;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:410:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0410 A[Catch: all -> 0x0444, TryCatch #1 {all -> 0x0444, blocks: (B:516:0x0408, B:518:0x0410, B:519:0x0418), top: B:753:0x0408, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:523:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x06e9  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x076e  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:687:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x07d2  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x07f3  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x07fb A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v105, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r1v108, types: [X.6y5] */
    /* JADX WARN: Type inference failed for: r1v110, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r1v79, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r1v84, types: [X.6yC] */
    /* JADX WARN: Type inference failed for: r1v88, types: [X.6Dt] */
    /* JADX WARN: Type inference failed for: r1v91, types: [X.HRk] */
    /* JADX WARN: Type inference failed for: r3v49, types: [X.5Vj] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.0kr] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        ?? arrayList;
        boolean z;
        long j;
        long j2;
        int i;
        int i2;
        AbstractC1727184t abstractC1727184t;
        int i3;
        int i4;
        int size;
        List listB9h;
        ListIterator listIteratorA0z;
        Object objPrevious;
        InterfaceC21908AcS interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX;
        InterfaceC21908AcS interfaceC21908AcS2;
        InterfaceC164647mX interfaceC164647mX2;
        ThreadKey threadKey;
        C0X0 c0x0;
        ThreadKey threadKey2;
        StickerSuggestionsController stickerSuggestionsController;
        C189608wU c189608wU;
        int i5;
        Object arrayList2;
        C8US c189358w1;
        C1508770g c1508770g;
        AnonymousClass709 anonymousClass709;
        Object objA08;
        Object objA082;
        int i6 = this.f450$t;
        switch (i6) {
            case 0:
                C49412Fr c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                C6G6 c6g6 = (C6G6) this.A01;
                c49412Fr.A01(Float.valueOf(c6g6.A00), Float.valueOf(0.0f), C6G8.A00);
                c49412Fr.A02(new HTW(c6g6, 28), new Object[]{Boolean.valueOf(c6g6.A07), Boolean.valueOf(c6g6.A08), Boolean.valueOf(c6g6.A05), Boolean.valueOf(c6g6.A06)});
                c49412Fr.A01(Integer.valueOf(c6g6.A01), -1, C6GA.A00);
                c49412Fr.A01(c6g6.A03, null, C6GB.A00);
                c49412Fr.A01(Integer.valueOf(c6g6.A02), 0, C6GC.A00);
                C49352Fl.A00(c6g6.A04, c49412Fr, -1, C6GD.A00);
                return C0Es.A00;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 17:
            case 22:
            case 23:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                return A00(obj, this, i6);
            case 10:
                ((Handler) this.A00).removeCallbacks((Runnable) this.A01);
                return C0Es.A00;
            case 11:
                C124005sf.A06((FbUserSession) this.A00, (C124005sf) this.A01, ((Boolean) obj).booleanValue());
                return C0Es.A00;
            case 12:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                if (threadSummary == null) {
                    throw AnonymousClass001.A0O();
                }
                C4E6 c4e6A03 = C4E6.A03(new C114325Yw(((C182578iZ) this.A01).A00, null, ((C114305Yu) ((C273418w) this.A00).A00.get()).A00, AbstractC182618id.A00(threadSummary)).A00());
                C24750yX.A0C(c4e6A03);
                return C2AA.A00(new C187888sk(new C22395Akv(threadSummary, 20), 0), c4e6A03, C26G.A01);
            case 13:
                ImmutableList immutableList = (ImmutableList) obj;
                return immutableList == null ? new C2C1(C18N.A0c()) : new C2C1(immutableList);
            case 14:
                C168697ug c168697ug = (C168697ug) obj;
                C24750yX.A0G(c168697ug, 0);
                C146156s1 c146156s1 = (C146156s1) this.A01;
                Object obj2 = this.A00;
                InterfaceC22249AiT interfaceC22249AiT = c168697ug.A00;
                if (interfaceC22249AiT == null) {
                    C24750yX.A0O("messages");
                    throw C0RU.createAndThrow();
                }
                InterfaceC89594Fw interfaceC89594Fw = C146156s1.A0m;
                if (interfaceC22249AiT.Awf() == 2) {
                    C4H1 c4h1 = (C4H1) C272118f.A01(32951);
                    ThreadKey threadKey3 = c146156s1.A05;
                    c4h1.A01(threadKey3, "MessagesContainerRootComponent onDataRenderStart");
                    List listB9h2 = interfaceC22249AiT.B9h();
                    if (listB9h2 == null) {
                        listB9h2 = C17700kr.A00;
                    }
                    int size2 = listB9h2.size();
                    MessageListOnDataRenderStart messageListOnDataRenderStart = new MessageListOnDataRenderStart(threadKey3.A0z().hashCode());
                    C140056gy c140056gyA00 = AbstractC141026ih.A00();
                    c140056gyA00.A0G = size2 > 0 ? C17700kr.A00 : null;
                    C25W.A01(c140056gyA00, messageListOnDataRenderStart);
                    List listB9h3 = interfaceC22249AiT.B9h();
                    if (listB9h3 != null) {
                        InterfaceC875945w interfaceC875945w = c146156s1.A0F;
                        ArrayList arrayList3 = new ArrayList(AnonymousClass177.A1Q(listB9h3, 10));
                        Iterator it = listB9h3.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(((C131016Ek) ((InterfaceC21908AcS) it.next())).A00);
                        }
                        interfaceC875945w.Cjl(new OnMessagesRenderStart(arrayList3));
                    }
                    List listB9h4 = interfaceC22249AiT.B9h();
                    C4H5 c4h5 = c146156s1.A0D;
                    C24750yX.A0G(obj2, 0);
                    C24750yX.A0G(c4h5, 2);
                    ArrayList arrayListA00 = AbstractC169187vW.A00(listB9h4);
                    if (arrayListA00 != null) {
                        C169207vY c169207vY = new C169207vY();
                        new C186588qH(arrayListA00, 11).invoke(c169207vY);
                        c169207vY.A00 = listB9h4 != null ? listB9h4.size() : 0;
                        c4h5.ARf(new C72n(c169207vY));
                    }
                }
                return C0Es.A00;
            case 15:
                C170847yH c170847yH = (C170847yH) obj;
                C24750yX.A0G(c170847yH, 0);
                C146156s1 c146156s12 = (C146156s1) this.A01;
                AtomicBoolean atomicBoolean = (AtomicBoolean) ((C2JG) this.A00).A00();
                InterfaceC89594Fw interfaceC89594Fw2 = C146156s1.A0m;
                int i7 = c170847yH.A01;
                int i8 = c170847yH.A02;
                InterfaceC22249AiT interfaceC22249AiT2 = c146156s12.A0O;
                List listB9h5 = interfaceC22249AiT2.B9h();
                if (listB9h5 == null) {
                    arrayList = C17700kr.A00;
                } else {
                    arrayList = new ArrayList(AnonymousClass177.A1Q(listB9h5, 10));
                    Iterator it2 = listB9h5.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((C131016Ek) ((InterfaceC21908AcS) it2.next())).A00);
                    }
                }
                InterfaceC22242AiM interfaceC22242AiM = c146156s12.A0Q;
                List listB9h6 = interfaceC22249AiT2.B9h();
                interfaceC22242AiM.CF8(c170847yH, (listB9h6 == null || listB9h6.isEmpty()) ? false : C6EI.A0G(((C131016Ek) ((InterfaceC21908AcS) listB9h6.get(0))).A00));
                C144816pR c144816pR = c146156s12.A0C;
                List listB9h7 = interfaceC22249AiT2.B9h();
                if (listB9h7 == null || (interfaceC21908AcS2 = (InterfaceC21908AcS) AbstractC12100Xa.A0V(listB9h7)) == null || (interfaceC164647mX2 = ((C131016Ek) interfaceC21908AcS2).A00) == null) {
                    z = false;
                    j = c144816pR.A05.A01;
                    j2 = 0;
                    if (j > 0 && (listB9h = interfaceC22249AiT2.B9h()) != null) {
                        listIteratorA0z = AbstractC93744aC.A0z(listB9h);
                        while (true) {
                            if (listIteratorA0z.hasPrevious()) {
                                objPrevious = null;
                            } else {
                                objPrevious = listIteratorA0z.previous();
                                if (AbstractC165607oQ.A0w((InterfaceC21908AcS) objPrevious).A02 > j) {
                                }
                            }
                        }
                        interfaceC21908AcS = (InterfaceC21908AcS) objPrevious;
                        if (interfaceC21908AcS != null && (interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00) != null) {
                            j2 = ((AbstractC187088rA) interfaceC164647mX).A02;
                        }
                    }
                    i = c170847yH.A01 - 2;
                    if (i < 0) {
                        i = 0;
                    }
                    i2 = c170847yH.A02 - 2;
                    if (i2 < 0) {
                        i2 = 0;
                    }
                    List listB9h8 = interfaceC22249AiT2.B9h();
                    InterfaceC21908AcS interfaceC21908AcS3 = listB9h8 == null ? (InterfaceC21908AcS) AbstractC12100Xa.A0a(listB9h8, i) : null;
                    List listB9h9 = interfaceC22249AiT2.B9h();
                    InterfaceC21908AcS interfaceC21908AcS4 = listB9h9 == null ? (InterfaceC21908AcS) AbstractC12100Xa.A0a(listB9h9, i2) : null;
                    boolean z2 = interfaceC21908AcS3 == null && interfaceC21908AcS4 != null && ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS4).A00).A02 < j2 && AbstractC165607oQ.A0w(interfaceC21908AcS3).A02 > j;
                    List listB9h10 = interfaceC22249AiT2.B9h();
                    C144816pR.A00(c144816pR, interfaceC22249AiT2.Ae2(), listB9h10 != null ? ((C168677ud) c144816pR.A0G.A00.get()).A00(listB9h10, j, false) : null, Boolean.valueOf(z), Boolean.valueOf(z2), null, Long.valueOf(j2));
                    atomicBoolean.set(i8 < 40);
                    abstractC1727184t = c146156s12.A09;
                    if (abstractC1727184t != null) {
                        FbUserSession fbUserSession = c146156s12.A00;
                        C24750yX.A0G(fbUserSession, 0);
                        abstractC1727184t.A03 = arrayList;
                        abstractC1727184t.A01 = i7;
                        abstractC1727184t.A00 = i8;
                        if (!abstractC1727184t.A04) {
                            if (abstractC1727184t.A07()) {
                                if (!abstractC1727184t.A07) {
                                    AbstractC1727184t.A01(fbUserSession, abstractC1727184t);
                                }
                            } else if (abstractC1727184t.A07) {
                                AbstractC1727184t.A00(fbUserSession, abstractC1727184t);
                            }
                        }
                        if (abstractC1727184t.A06) {
                            if (!abstractC1727184t.A05) {
                                boolean z3 = abstractC1727184t.A07();
                                abstractC1727184t.A05 = z3;
                            }
                        }
                    }
                    i3 = i7 - 2;
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    i4 = i8 - 2;
                    size = arrayList.size() - 1;
                    if (i4 > size) {
                        i4 = size;
                    }
                    c146156s12.A0F.Cjl(new OnMessageListViewPortChanged(c146156s12.A05, arrayList, i3, i4));
                } else {
                    z = true;
                    if (!((AbstractC187088rA) interfaceC164647mX2).A0F) {
                    }
                    j = c144816pR.A05.A01;
                    j2 = 0;
                    if (j > 0) {
                        listIteratorA0z = AbstractC93744aC.A0z(listB9h);
                        while (true) {
                            if (listIteratorA0z.hasPrevious()) {
                            }
                        }
                        interfaceC21908AcS = (InterfaceC21908AcS) objPrevious;
                        if (interfaceC21908AcS != null) {
                            j2 = ((AbstractC187088rA) interfaceC164647mX).A02;
                        }
                    }
                    i = c170847yH.A01 - 2;
                    if (i < 0) {
                    }
                    i2 = c170847yH.A02 - 2;
                    if (i2 < 0) {
                    }
                    List listB9h82 = interfaceC22249AiT2.B9h();
                    if (listB9h82 == null) {
                    }
                    List listB9h92 = interfaceC22249AiT2.B9h();
                    if (listB9h92 == null) {
                    }
                    if (interfaceC21908AcS3 == null) {
                        List listB9h102 = interfaceC22249AiT2.B9h();
                        C144816pR.A00(c144816pR, interfaceC22249AiT2.Ae2(), listB9h102 != null ? ((C168677ud) c144816pR.A0G.A00.get()).A00(listB9h102, j, false) : null, Boolean.valueOf(z), Boolean.valueOf(z2), null, Long.valueOf(j2));
                        atomicBoolean.set(i8 < 40);
                        abstractC1727184t = c146156s12.A09;
                        if (abstractC1727184t != null) {
                        }
                        i3 = i7 - 2;
                        if (i3 < 0) {
                        }
                        i4 = i8 - 2;
                        size = arrayList.size() - 1;
                        if (i4 > size) {
                        }
                        c146156s12.A0F.Cjl(new OnMessageListViewPortChanged(c146156s12.A05, arrayList, i3, i4));
                    }
                }
                return C0Es.A00;
            case 16:
                final C147006tV c147006tV = (C147006tV) obj;
                C140636i0 c140636i0 = (C140636i0) this.A01;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                c147006tV.A00 = c140636i0.A05.getViewLifecycleOwner();
                StickerSuggestionsController stickerSuggestionsController2 = (StickerSuggestionsController) ((C273418w) this.A00).A00.get();
                stickerSuggestionsController = stickerSuggestionsController2;
                if (stickerSuggestionsController2 != null) {
                    c147006tV.A01 = stickerSuggestionsController2;
                    ThreadKey threadKey4 = ((AbstractC22421AlL) c140636i0).A0a;
                    threadKey = threadKey4;
                    if (threadKey4 != null) {
                        c147006tV.A02 = threadKey4;
                        return new InterfaceC164527mK(c147006tV) { // from class: X.6tW
                            public HashSet A00;
                            public boolean A01;
                            public final LifecycleOwner A02;
                            public final StickerSuggestionsController A03;
                            public final ThreadKey A04;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey5 = c147006tV.A02;
                                ThreadKey threadKey6 = threadKey5;
                                if (threadKey5 != null) {
                                    this.A04 = threadKey5;
                                    StickerSuggestionsController stickerSuggestionsController3 = c147006tV.A01;
                                    threadKey6 = stickerSuggestionsController3;
                                    if (stickerSuggestionsController3 != 0) {
                                        this.A03 = stickerSuggestionsController3;
                                        LifecycleOwner lifecycleOwner = c147006tV.A00;
                                        threadKey6 = lifecycleOwner;
                                        if (lifecycleOwner != 0) {
                                            this.A02 = lifecycleOwner;
                                            this.A00 = null;
                                            return;
                                        }
                                    }
                                }
                                Preconditions.checkNotNull(threadKey6);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(StickerClickEvent.class, PauseActivityEvent.class, ActivateStickerSuggestionsEvent.class, ClearStickerSuggestionsEvent.class, ResumeActivityEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "StickerSuggestionsTextPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                C171717zs c171717zs;
                                C157037Xp c157037Xp;
                                if (composerEvent instanceof ResumeActivityEvent) {
                                    ThreadKey threadKey5 = this.A04;
                                    StickerSuggestionsController stickerSuggestionsController3 = this.A03;
                                    C24750yX.A0G(c137236bs, 0);
                                    C24750yX.A0G(threadKey5, 1);
                                    C24750yX.A0G(stickerSuggestionsController3, 2);
                                    stickerSuggestionsController3.A07 = new WeakReference(c137236bs);
                                    stickerSuggestionsController3.A05(c137236bs.A00, threadKey5);
                                    return;
                                }
                                if (composerEvent instanceof PauseActivityEvent) {
                                    StickerSuggestionsController stickerSuggestionsController4 = this.A03;
                                    C24750yX.A0G(stickerSuggestionsController4, 0);
                                    stickerSuggestionsController4.A04();
                                    return;
                                }
                                if (composerEvent instanceof ActivateStickerSuggestionsEvent) {
                                    StickerSuggestionsController stickerSuggestionsController5 = this.A03;
                                    C24750yX.A0I(interfaceC1518978u, stickerSuggestionsController5);
                                    c157037Xp = new C157037Xp();
                                    c157037Xp.A00 = (Sticker) AbstractC12100Xa.A0a((List) stickerSuggestionsController5.A01.A01, 0);
                                } else {
                                    if (!(composerEvent instanceof ClearStickerSuggestionsEvent)) {
                                        if (composerEvent instanceof StickerClickEvent) {
                                            StickerSuggestionsController stickerSuggestionsController6 = this.A03;
                                            StickerClickEvent stickerClickEvent = (StickerClickEvent) composerEvent;
                                            C24750yX.A0I(stickerSuggestionsController6, stickerClickEvent);
                                            if (stickerClickEvent.A01 != COR.A0C || (c171717zs = stickerSuggestionsController6.A02) == null) {
                                                return;
                                            }
                                            C171737zu c171737zu = c171717zs.A01;
                                            if (c171737zu != null) {
                                                c171737zu.A03 = 0;
                                                c171737zu.A04 = 0;
                                            }
                                            c171717zs.A00();
                                            return;
                                        }
                                        return;
                                    }
                                    C24750yX.A0G(interfaceC1518978u, 0);
                                    c157037Xp = new C157037Xp();
                                }
                                interfaceC1518978u.Cvj(new C1510070w(c157037Xp));
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z4) {
                                if (this.A01) {
                                    return;
                                }
                                AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                                final StickerSuggestionsController stickerSuggestionsController3 = this.A03;
                                final LifecycleOwner lifecycleOwner = this.A02;
                                C24750yX.A0G(c137236bs, 0);
                                C24750yX.A0G(anonymousClass705, 2);
                                C24750yX.A0G(stickerSuggestionsController3, 3);
                                C24750yX.A0G(lifecycleOwner, 4);
                                C1510771f c1510771f = anonymousClass705.A00;
                                if (c1510771f == null) {
                                    c1510771f = new C1510771f(new TextWatcher[0]);
                                    C1510871g c1510871g = new C1510871g(anonymousClass705);
                                    c1510871g.A00 = c1510771f;
                                    interfaceC1518978u.Cvj(new AnonymousClass705(c1510871g));
                                }
                                stickerSuggestionsController3.A07 = new WeakReference(c137236bs);
                                c1510771f.A00(new TextWatcher(lifecycleOwner, stickerSuggestionsController3) { // from class: X.71h
                                    public final LifecycleOwner A00;
                                    public final StickerSuggestionsController A01;

                                    {
                                        this.A01 = stickerSuggestionsController3;
                                        this.A00 = lifecycleOwner;
                                    }

                                    @Override // android.text.TextWatcher
                                    public void afterTextChanged(Editable editable) {
                                        C24750yX.A0G(editable, 0);
                                        this.A01.A07(editable.toString());
                                    }

                                    @Override // android.text.TextWatcher
                                    public void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
                                    }

                                    @Override // android.text.TextWatcher
                                    public void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
                                    }
                                });
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(threadKey);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(stickerSuggestionsController);
                throw C0RU.createAndThrow();
            case 18:
                final C149726yB c149726yB = (C149726yB) obj;
                C140636i0 c140636i02 = (C140636i0) this.A01;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                ?? r1 = c140636i02.A06;
                stickerSuggestionsController = r1;
                if (r1 != 0) {
                    c149726yB.A00 = r1;
                    ?? r12 = (C149736yC) ((C273418w) this.A00).A00.get();
                    threadKey = r12;
                    if (r12 != 0) {
                        c149726yB.A01 = r12;
                        ThreadKey threadKey5 = ((AbstractC22421AlL) c140636i02).A0a;
                        if (threadKey5 != null) {
                            c149726yB.A02 = threadKey5;
                            return new InterfaceC164527mK(c149726yB) { // from class: X.6yD
                                public HashSet A00;
                                public boolean A01;
                                public final C0X0 A02;
                                public final C149736yC A03;
                                public final ThreadKey A04;

                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    ThreadKey threadKey6 = c149726yB.A02;
                                    ThreadKey threadKey7 = threadKey6;
                                    if (threadKey6 != null) {
                                        this.A04 = threadKey6;
                                        C0X0 c0x02 = c149726yB.A00;
                                        threadKey7 = c0x02;
                                        if (c0x02 != 0) {
                                            this.A02 = c0x02;
                                            C149736yC c149736yC = c149726yB.A01;
                                            threadKey7 = c149736yC;
                                            if (c149736yC != 0) {
                                                this.A03 = c149736yC;
                                                this.A00 = null;
                                                return;
                                            }
                                        }
                                    }
                                    Preconditions.checkNotNull(threadKey7);
                                    throw C0RU.createAndThrow();
                                }

                                @Override // p000X.InterfaceC164527mK
                                public /* bridge */ /* synthetic */ Set Aqu() {
                                    HashSet hashSet = this.A00;
                                    if (hashSet != null) {
                                        return hashSet;
                                    }
                                    HashSet hashSet2 = new HashSet(Arrays.asList(ActivateStandaloneMediaPickerEvent.class));
                                    this.A00 = hashSet2;
                                    return hashSet2;
                                }

                                @Override // p000X.InterfaceC164527mK
                                public String BKa() {
                                    return "StandaloneMediaPickerPlugin";
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                    if (composerEvent instanceof ActivateStandaloneMediaPickerEvent) {
                                        if (!this.A01) {
                                            this.A01 = true;
                                        }
                                        AbstractC26588CgD.A00(this.A02, this.A03, this.A04, capabilities, interfaceC1518978u, c137236bs, (DYf) InterfaceC1518978u.A00(interfaceC1518978u, DYf.class));
                                    }
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z4) {
                                    if (z4 || this.A01) {
                                        return;
                                    }
                                    this.A01 = true;
                                }
                            };
                        }
                        Preconditions.checkNotNull(threadKey5);
                    } else {
                        Preconditions.checkNotNull(threadKey);
                    }
                } else {
                    Preconditions.checkNotNull(stickerSuggestionsController);
                }
                throw C0RU.createAndThrow();
            case 19:
                C150146ys c150146ys = (C150146ys) obj;
                ?? r13 = (C130896Dt) this.A00;
                stickerSuggestionsController = r13;
                if (r13 != 0) {
                    c150146ys.A00 = r13;
                    ?? A0X = ((AbstractC22421AlL) this.A01).A0X();
                    threadKey = A0X;
                    if (A0X != 0) {
                        c150146ys.A01 = A0X;
                        return new C150156yt(c150146ys);
                    }
                    Preconditions.checkNotNull(threadKey);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(stickerSuggestionsController);
                throw C0RU.createAndThrow();
            case 20:
                final C150616zd c150616zd = (C150616zd) obj;
                C273418w c273418w = (C273418w) this.A00;
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                C31351Sk c31351Sk = (C31351Sk) c273418w.A00.get();
                C140636i0 c140636i03 = (C140636i0) this.A01;
                FbUserSession fbUserSession2 = c140636i03.A07;
                boolean zA09 = c31351Sk.A09(fbUserSession2);
                final Context context = c140636i03.A02;
                final Fragment fragment = c140636i03.A05;
                final boolean zA02 = C140636i0.A02(c140636i03);
                final AbstractC90674Kz abstractC90674Kz = c140636i03.A08;
                final boolean zA03 = C140636i0.A03(c140636i03);
                c150616zd.A02 = zA09 ? new C27635Cz2(context, fragment, abstractC90674Kz, zA02, zA03) : new C27635Cz2(context, fragment, abstractC90674Kz, zA02, zA03) { // from class: X.6ze
                    public final C273418w A00;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, fragment, abstractC90674Kz, zA02, zA03);
                        C24750yX.A0G(context, 1);
                        C24750yX.A0G(fragment, 2);
                        C24750yX.A0G(abstractC90674Kz, 4);
                        this.A00 = C273518x.A00(16398);
                    }

                    @Override // p000X.C27635Cz2
                    public void A01(C0X0 c0x02, FbUserSession fbUserSession3, ThreadKey threadKey6, Capabilities capabilities, InterfaceC163067jq interfaceC163067jq, long j3) {
                        C24750yX.A0G(fbUserSession3, 0);
                        ListenableFuture listenableFutureATP = interfaceC163067jq.ATP(fbUserSession3, threadKey6, j3);
                        C273418w.A0J(this.A00, new H8O(2, capabilities, this, c0x02, threadKey6), listenableFutureATP);
                    }
                };
                c150616zd.A03 = new C150636zf(context, fbUserSession2, C140636i0.A03(c140636i03));
                C0X0 c0x02 = c140636i03.A06;
                c0x0 = c0x02;
                if (c0x02 != null) {
                    c150616zd.A00 = c0x02;
                    ThreadKey threadKey6 = ((AbstractC22421AlL) c140636i03).A0a;
                    threadKey2 = threadKey6;
                    if (threadKey6 != null) {
                        c150616zd.A01 = threadKey6;
                        return new InterfaceC164527mK(c150616zd) { // from class: X.6zg
                            public HashSet A00;
                            public boolean A01;
                            public final C0X0 A02;
                            public final ThreadKey A03;
                            public final C27635Cz2 A04;
                            public final C146906tL A05;
                            public final InterfaceC163067jq A06;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                C146906tL c146906tL = new C146906tL();
                                c146906tL.A00 = 0L;
                                this.A05 = c146906tL;
                                ThreadKey threadKey7 = c150616zd.A01;
                                ThreadKey threadKey8 = threadKey7;
                                if (threadKey7 != null) {
                                    this.A03 = threadKey7;
                                    InterfaceC163067jq interfaceC163067jq = c150616zd.A03;
                                    threadKey8 = interfaceC163067jq;
                                    if (interfaceC163067jq != 0) {
                                        this.A06 = interfaceC163067jq;
                                        C0X0 c0x03 = c150616zd.A00;
                                        threadKey8 = c0x03;
                                        if (c0x03 != 0) {
                                            this.A02 = c0x03;
                                            C27635Cz2 c27635Cz2 = c150616zd.A02;
                                            threadKey8 = c27635Cz2;
                                            if (c27635Cz2 != 0) {
                                                this.A04 = c27635Cz2;
                                                this.A00 = null;
                                                return;
                                            }
                                        }
                                    }
                                }
                                Preconditions.checkNotNull(threadKey8);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, OpenThemeCustomizationEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "CustomizeThemePlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof OpenThemeCustomizationEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    C1509070j c1509070j = (C1509070j) InterfaceC1518978u.A00(interfaceC1518978u, C1509070j.class);
                                    InterfaceC163067jq interfaceC163067jq = this.A06;
                                    C27635Cz2 c27635Cz2 = this.A04;
                                    C0X0 c0x03 = this.A02;
                                    ThreadKey threadKey7 = this.A03;
                                    Number number = (Number) this.A05.A00;
                                    C24750yX.A0G(c1509070j, 0);
                                    C18Q.A0J(1, interfaceC163067jq, c27635Cz2, c0x03, threadKey7);
                                    C24750yX.A0G(capabilities, 5);
                                    c27635Cz2.A01(c0x03, C1BN.A02(), threadKey7, capabilities, interfaceC163067jq, C18N.A1X(C1CO.A08(), 36322156170201693L) ? AbstractC93754aD.A09(number) : c1509070j.A00);
                                    return;
                                }
                                if (composerEvent instanceof DataSourceComposerEvent) {
                                    Object obj3 = ((DataSourceComposerEvent) composerEvent).A00;
                                    if (obj3 instanceof C130886Ds) {
                                        if (!this.A01) {
                                            this.A01 = true;
                                        }
                                        C130886Ds c130886Ds = (C130886Ds) obj3;
                                        interfaceC1518978u.AW9(C1509070j.class);
                                        C146906tL c146906tL = this.A05;
                                        C24750yX.A0G(c130886Ds, 0);
                                        C24750yX.A0G(c146906tL, 3);
                                        Long l = c130886Ds.A01;
                                        if (l != null) {
                                            long jLongValue = l.longValue();
                                            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                            C24750yX.A0C(contextA00);
                                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                                            FbUserSession fbUserSession3 = C19p.A07;
                                            C1BN.A06(interfaceC90234Iy);
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322156170201693L)) {
                                                c146906tL.A00 = l;
                                            } else {
                                                interfaceC1518978u.Cvj(new C1509070j(jLongValue));
                                            }
                                        }
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z4) {
                                if (z4 || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(threadKey2);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c0x0);
                throw C0RU.createAndThrow();
            case 21:
                C150756zr c150756zr = (C150756zr) obj;
                C140636i0 c140636i04 = (C140636i0) this.A01;
                ImmutableSet immutableSet4 = AbstractC22421AlL.A1Z;
                ?? r14 = c140636i04.A05;
                c0x0 = r14;
                if (r14 != 0) {
                    c150756zr.A01 = r14;
                    ?? r15 = (C149666y5) ((AbstractC22421AlL) c140636i04).A12.getValue();
                    threadKey2 = r15;
                    if (r15 != 0) {
                        c150756zr.A04 = r15;
                        c150756zr.A03 = c140636i04.A0K();
                        ?? r16 = ((AbstractC22421AlL) c140636i04).A0a;
                        stickerSuggestionsController = r16;
                        if (r16 != 0) {
                            c150756zr.A02 = r16;
                            c150756zr.A00(((C113775Vj) this.A00).A00(r16, false));
                            return new C150766zs(c150756zr);
                        }
                        Preconditions.checkNotNull(stickerSuggestionsController);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(threadKey2);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c0x0);
                throw C0RU.createAndThrow();
            case 24:
                C191098z7 c191098z7 = (C191098z7) obj;
                C114295Yt c114295Yt = (C114295Yt) this.A01;
                ((AbstractC63092tJ) c114295Yt.A01.A00.get()).A0J("thread_list");
                if (c191098z7 != null) {
                    C2JS c2js = c191098z7.A00;
                    C2JT c2jt = c191098z7.A01;
                    if (c2js == null || c2jt == null) {
                        ((InterfaceC21957AdG) this.A00).CQR(null);
                    } else {
                        InterfaceC21957AdG interfaceC21957AdG = (InterfaceC21957AdG) this.A00;
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayListA002 = c2js.A00();
                        ArrayList arrayListA003 = c2jt.A00();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator it3 = arrayListA003.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            C50792Lr c50792Lr = (C50792Lr) next;
                            List listA1H = AbstractC16250gj.A1H(c50792Lr.A0E, c50792Lr.A08);
                            Object arrayList5 = linkedHashMap.get(listA1H);
                            if (arrayList5 == null) {
                                arrayList5 = new ArrayList();
                                linkedHashMap.put(listA1H, arrayList5);
                            }
                            ((List) arrayList5).add(next);
                        }
                        int size3 = arrayListA002.size();
                        for (int i9 = 0; i9 < size3; i9++) {
                            C50802Ls c50802Ls = (C50802Ls) arrayListA002.get(i9);
                            C45G c45gA00 = ((C2M5) c114295Yt.A02.A00.get()).A00(c2js.mResultSet.getInteger(i9, 52));
                            List list = (List) linkedHashMap.get(AbstractC16250gj.A1H(c50802Ls.A1V, Integer.valueOf(c50802Ls.A0B)));
                            if (list == null) {
                                list = C17700kr.A00;
                            }
                            ThreadSummary threadSummary2 = c45gA00.A09(c50802Ls, list, null).A00;
                            C24750yX.A0C(threadSummary2);
                            arrayList4.add(threadSummary2);
                        }
                        interfaceC21957AdG.CQR(arrayList4);
                    }
                }
                return C0Es.A00;
            case 25:
                C24750yX.A0C(((C41681s6) this.A00).A0C);
                CustomReactionSuggestionImplementation customReactionSuggestionImplementation = (CustomReactionSuggestionImplementation) this.A01;
                CustomReactionSuggestionImplementation.A00(customReactionSuggestionImplementation.A01, customReactionSuggestionImplementation.A03, "quick_reaction_pill_impression", null, null);
                return C0Es.A00;
            case 26:
                String str = (String) obj;
                C24750yX.A0G(str, 0);
                View view = (View) this.A01;
                return new C176178Kg(view.getContext(), AbstractC175878It.A01(view, "ActiveCallControls"), str);
            case 27:
                c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C92U c92u = new C072509z() { // from class: X.92U
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj3) {
                        return Integer.valueOf(((State) obj3).callState);
                    }
                };
                Object obj3 = this.A01;
                HT6 ht6 = new HT6(obj3, 14);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -617426218);
                try {
                    C190548yB c190548yB = new C190548yB(ht6, 0);
                    C06A c06a = c189608wU.A03;
                    Object arrayList6 = c06a.get(State.class);
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        c06a.put(State.class, arrayList6);
                    }
                    C07260Aa.A04(c92u, 1);
                    ((List) arrayList6).add(c92u);
                    C06A c06a2 = c189608wU.A05;
                    C07260Aa.A04(c92u, 1);
                    c06a2.put(c92u, c190548yB);
                    C02M.A00(2127099288);
                    C190728yT c190728yT = C190728yT.A00;
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -1376386256);
                    try {
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -336643795);
                        try {
                            Object arrayList7 = c06a.get(CallModel.class);
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                                c06a.put(CallModel.class, arrayList7);
                            }
                            C07260Aa.A04(c190728yT, 1);
                            ((List) arrayList7).add(c190728yT);
                            C07260Aa.A04(c190728yT, 1);
                            c06a2.put(c190728yT, null);
                            C02M.A00(2013052051);
                            C02M.A00(188486627);
                            C22694Apu c22694Apu = new C072509z() { // from class: X.Apu
                                @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                public Object get(Object obj4) {
                                    return AbstractC22363AkO.A0j(obj4);
                                }
                            };
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 1938982206);
                            try {
                                C02M.A05("SubscriptionInitializerV3.selectProperty", -1484658904);
                                try {
                                    Object objA0w = c06a.get(CallModel.class);
                                    if (objA0w == null) {
                                        objA0w = AbstractC165617oR.A0w(CallModel.class, c06a);
                                    }
                                    C07260Aa.A04(c22694Apu, 1);
                                    ((List) objA0w).add(c22694Apu);
                                    C07260Aa.A04(c22694Apu, 1);
                                    c06a2.put(c22694Apu, null);
                                    C02M.A00(-382025618);
                                    C02M.A00(-531571168);
                                    if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A00)).Ac4(36323895631958869L)) {
                                        C189938x7 c189938x7 = C189938x7.A00;
                                        C02M.A05("SubscriptionInitializerV3.selectProperty", -887210862);
                                        try {
                                            C02M.A05("SubscriptionInitializerV3.selectProperty", 233538232);
                                            try {
                                                Object objA0w2 = c06a.get(CallModel.class);
                                                if (objA0w2 == null) {
                                                    objA0w2 = AbstractC165617oR.A0w(CallModel.class, c06a);
                                                }
                                                C07260Aa.A04(c189938x7, 1);
                                                ((List) objA0w2).add(c189938x7);
                                                C07260Aa.A04(c189938x7, 1);
                                                c06a2.put(c189938x7, null);
                                                C02M.A00(-1151852404);
                                                C02M.A00(831837984);
                                                C92V c92v = C92V.A00;
                                                C02M.A05("SubscriptionInitializerV3.selectProperty", -920675689);
                                                try {
                                                    C02M.A05("SubscriptionInitializerV3.selectProperty", -816182188);
                                                    try {
                                                        Object objA0w3 = c06a.get(CallModel.class);
                                                        if (objA0w3 == null) {
                                                            objA0w3 = AbstractC165617oR.A0w(CallModel.class, c06a);
                                                        }
                                                        C07260Aa.A04(c92v, 1);
                                                        ((List) objA0w3).add(c92v);
                                                        C07260Aa.A04(c92v, 1);
                                                        c06a2.put(c92v, null);
                                                        C02M.A00(-1210412291);
                                                        C02M.A00(579345295);
                                                        C189918x5 c189918x5 = C189918x5.A00;
                                                        C22595AoE c22595AoE = new C22595AoE(obj3, 34);
                                                        C02M.A05("SubscriptionInitializerV3.selectProperty", -463779852);
                                                        try {
                                                            C187748sS c187748sS = new C187748sS(c22595AoE, 3);
                                                            Object objA0w4 = c06a.get(CallModel.class);
                                                            if (objA0w4 == null) {
                                                                objA0w4 = AbstractC165617oR.A0w(CallModel.class, c06a);
                                                            }
                                                            C07260Aa.A04(c189918x5, 1);
                                                            ((List) objA0w4).add(c189918x5);
                                                            C07260Aa.A04(c189918x5, 1);
                                                            c06a2.put(c189918x5, c187748sS);
                                                            C02M.A00(-2102877540);
                                                            C92W c92w = new C072509z() { // from class: X.92W
                                                                @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                                                public Object get(Object obj4) {
                                                                    return Boolean.valueOf(((C189438w9) obj4).A00());
                                                                }
                                                            };
                                                            C02M.A05("SubscriptionInitializerV3.selectProperty", 866439374);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            i5 = -1343594751;
                                                            C02M.A00(i5);
                                                            throw th;
                                                        }
                                                        try {
                                                            C02M.A05("SubscriptionInitializerV3.selectProperty", -1929430684);
                                                            try {
                                                                arrayList2 = c06a.get(C189438w9.class);
                                                                if (arrayList2 == null) {
                                                                    arrayList2 = new ArrayList();
                                                                    c06a.put(C189438w9.class, arrayList2);
                                                                }
                                                                C07260Aa.A04(c92w, 1);
                                                                ((List) arrayList2).add(c92w);
                                                                C07260Aa.A04(c92w, 1);
                                                                c06a2.put(c92w, null);
                                                                C02M.A00(-1421546437);
                                                                C02M.A00(-1514884289);
                                                                c189358w1 = new C189358w1(obj3, 1);
                                                                if (c189608wU.A00 != null) {
                                                                    throw AbstractC165607oQ.A10();
                                                                }
                                                                c189608wU.A00 = c189358w1;
                                                            } catch (Throwable th2) {
                                                                C02M.A00(-260777982);
                                                                throw th2;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            i5 = -969443372;
                                                            C02M.A00(i5);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th4) {
                                                        C02M.A00(-164557077);
                                                        throw th4;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    i5 = 916270603;
                                                }
                                            } catch (Throwable th6) {
                                                C02M.A00(-2002975737);
                                                throw th6;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            i5 = -1854473619;
                                        }
                                    } else {
                                        C92W c92w2 = new C072509z() { // from class: X.92W
                                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                            public Object get(Object obj4) {
                                                return Boolean.valueOf(((C189438w9) obj4).A00());
                                            }
                                        };
                                        C02M.A05("SubscriptionInitializerV3.selectProperty", 866439374);
                                        C02M.A05("SubscriptionInitializerV3.selectProperty", -1929430684);
                                        arrayList2 = c06a.get(C189438w9.class);
                                        if (arrayList2 == null) {
                                        }
                                        C07260Aa.A04(c92w2, 1);
                                        ((List) arrayList2).add(c92w2);
                                        C07260Aa.A04(c92w2, 1);
                                        c06a2.put(c92w2, null);
                                        C02M.A00(-1421546437);
                                        C02M.A00(-1514884289);
                                        c189358w1 = new C189358w1(obj3, 1);
                                        if (c189608wU.A00 != null) {
                                        }
                                        c189608wU.A00 = c189358w1;
                                    }
                                    return C0Es.A00;
                                } catch (Throwable th8) {
                                    C02M.A00(51946625);
                                    throw th8;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                i5 = 960348786;
                            }
                        } catch (Throwable th10) {
                            C02M.A00(-1084728343);
                            throw th10;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        i5 = 648990712;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    i5 = 1629261181;
                }
            case 28:
                c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C175838Io c175838Io = new C072509z() { // from class: X.8Io
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj4) {
                        return Long.valueOf(((CallModel) obj4).callConnectedTimestampMs);
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", -397280505);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -2108015439);
                } catch (Throwable th13) {
                    th = th13;
                    i5 = 348806661;
                }
                try {
                    C06A c06a3 = c189608wU.A03;
                    Object arrayList8 = c06a3.get(CallModel.class);
                    if (arrayList8 == null) {
                        arrayList8 = new ArrayList();
                        c06a3.put(CallModel.class, arrayList8);
                    }
                    C07260Aa.A04(c175838Io, 1);
                    ((List) arrayList8).add(c175838Io);
                    C06A c06a4 = c189608wU.A05;
                    C07260Aa.A04(c175838Io, 1);
                    c06a4.put(c175838Io, null);
                    C02M.A00(31292176);
                    C02M.A00(-1433578716);
                    C175848Ip c175848Ip = new C072509z() { // from class: X.8Ip
                        @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                        public Object get(Object obj4) {
                            return ((CallModel) obj4).selfParticipant;
                        }
                    };
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -941206536);
                    try {
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -493138099);
                        try {
                            Object objA0w5 = c06a3.get(CallModel.class);
                            if (objA0w5 == null) {
                                objA0w5 = AbstractC165617oR.A0w(CallModel.class, c06a3);
                            }
                            C07260Aa.A04(c175848Ip, 1);
                            ((List) objA0w5).add(c175848Ip);
                            C07260Aa.A04(c175848Ip, 1);
                            c06a4.put(c175848Ip, null);
                            C02M.A00(1265068243);
                            C02M.A00(1190670361);
                            final C8GH c8gh = (C8GH) this.A01;
                            final C03G c03g = (C03G) this.A00;
                            c189358w1 = new C8US() { // from class: X.8Iq
                                @Override // p000X.C8US
                                public final void BUh(C80023nd c80023nd) {
                                    Function0 function0;
                                    C24750yX.A0G(c80023nd, 0);
                                    CallModel callModel = (CallModel) c80023nd.A00(CallModel.class);
                                    if (callModel != null) {
                                        C8GH c8gh2 = c8gh;
                                        c8gh2.A00 = callModel.callConnectedTimestampMs;
                                        String str2 = callModel.selfParticipant.userProfile.profilePictureUrl;
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        c8gh2.A01 = str2;
                                        if (AbstractC18130li.A0Q(str2) || c8gh2.A00 <= 0 || (function0 = (Function0) c03g.element) == null) {
                                            return;
                                        }
                                        function0.invoke();
                                    }
                                }
                            };
                            if (c189608wU.A00 != null) {
                                throw AbstractC165607oQ.A10();
                            }
                            c189608wU.A00 = c189358w1;
                            return C0Es.A00;
                        } catch (Throwable th14) {
                            C02M.A00(541228801);
                            throw th14;
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        i5 = -1866922411;
                        C02M.A00(i5);
                        throw th;
                    }
                } catch (Throwable th16) {
                    C02M.A00(1828261371);
                    throw th16;
                }
            case 29:
                C189608wU c189608wU2 = (C189608wU) obj;
                C24750yX.A0G(c189608wU2, 0);
                C175868Ir c175868Ir = new C072509z() { // from class: X.8Ir
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj4) {
                        return Boolean.valueOf(((MessengerCallingModel) obj4).isInVideoCall);
                    }
                };
                C22449Alp c22449Alp = new C22449Alp(9, this.A00, this.A01);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 670218843);
                try {
                    C187748sS c187748sS2 = new C187748sS(c22449Alp, 9);
                    C06A c06a5 = c189608wU2.A03;
                    Object arrayList9 = c06a5.get(MessengerCallingModel.class);
                    if (arrayList9 == null) {
                        arrayList9 = new ArrayList();
                        c06a5.put(MessengerCallingModel.class, arrayList9);
                    }
                    C07260Aa.A04(c175868Ir, 1);
                    ((List) arrayList9).add(c175868Ir);
                    C06A c06a6 = c189608wU2.A05;
                    C07260Aa.A04(c175868Ir, 1);
                    c06a6.put(c175868Ir, c187748sS2);
                    C02M.A00(-1942788097);
                    return C0Es.A00;
                } catch (Throwable th17) {
                    C02M.A00(-1578579990);
                    throw th17;
                }
            case 30:
                if (((Number) obj).intValue() <= 0) {
                    C29071Hm c29071Hm = (C29071Hm) AbstractC29061Hl.A06(((C82I) this.A01).A00, 131496);
                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                    C28051Cd c28051CdA00 = c29071Hm.A00("inbox_pin_thread_nux");
                    int iAtr = fbSharedPreferences.Atr(c28051CdA00, 0);
                    if (iAtr <= 0) {
                        new PinNuxBottomSheetFragment().A1H((C0X0) this.A00, "PinNuxBottomSheetFragment", true);
                        C18O.A1H(fbSharedPreferences.edit(), c28051CdA00, iAtr);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C5w7 c5w7 = (C5w7) C272118f.A01(66024);
                XmaEventsLoggingMessageWrapperDecorationImplementation xmaEventsLoggingMessageWrapperDecorationImplementation = (XmaEventsLoggingMessageWrapperDecorationImplementation) this.A01;
                Message message = xmaEventsLoggingMessageWrapperDecorationImplementation.A02.A03;
                C24750yX.A0B(message);
                c5w7.A0I((Context) this.A00, null, message, xmaEventsLoggingMessageWrapperDecorationImplementation.A01.BJI());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C1508770g c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                AbstractC272018e.A05(68512);
                C140626hx c140626hx = (C140626hx) this.A01;
                Context contextAZ5 = c140626hx.AZ5();
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                C187348rc c187348rc = new C187348rc(23, c140626hx, fbUserSession3, new C168227ts(fbUserSession3, contextAZ5));
                AnonymousClass709 anonymousClass7092 = AnonymousClass709.A0n;
                InterfaceC22181AhA interfaceC22181AhA = (InterfaceC22181AhA) c187348rc.invoke();
                C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
                c1508770g2.A00(anonymousClass7092, AbstractC12100Xa.A0e(((InterfaceC22255Aib) c140626hx.A08()).Aj6(), AbstractC061004r.A0C(new InterfaceC165467o1[]{new C7r6(interfaceC22181AhA, (InterfaceC22136AgM) c149256xQ.A0H.getValue(), false, false, false), new C168137tj(c149256xQ.A0W.AqS(), c140626hx.Af7(), AbstractC144746pK.A01, 255)})));
                return C0Es.A00;
            case 44:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass709 = AnonymousClass709.A0U;
                C186848qi c186848qi = (C186848qi) this.A01;
                objA08 = c186848qi.A00;
                if (objA08 == null) {
                    objA08 = c186848qi.A08();
                }
                InterfaceC165467o1 interfaceC165467o1 = (InterfaceC165467o1) ((C86Z) objA08).A05.getValue();
                InterfaceC165467o1 interfaceC165467o12 = (InterfaceC165467o1) this.A00;
                objA082 = c186848qi.A00;
                if (objA082 == null) {
                    objA082 = c186848qi.A08();
                }
                c1508770g.A01(anonymousClass709, AbstractC16250gj.A1H(interfaceC165467o1, interfaceC165467o12, (InterfaceC165467o1) ((C86Z) objA082).A00.getValue()));
                return C0Es.A00;
            case 45:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass709 = AnonymousClass709.A0W;
                C186848qi c186848qi2 = (C186848qi) this.A01;
                objA08 = c186848qi2.A00;
                if (objA08 == null) {
                }
                InterfaceC165467o1 interfaceC165467o13 = (InterfaceC165467o1) ((C86Z) objA08).A05.getValue();
                InterfaceC165467o1 interfaceC165467o122 = (InterfaceC165467o1) this.A00;
                objA082 = c186848qi2.A00;
                if (objA082 == null) {
                }
                c1508770g.A01(anonymousClass709, AbstractC16250gj.A1H(interfaceC165467o13, interfaceC165467o122, (InterfaceC165467o1) ((C86Z) objA082).A00.getValue()));
                return C0Es.A00;
            case 46:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass709 = AnonymousClass709.A0X;
                C186848qi c186848qi22 = (C186848qi) this.A01;
                objA08 = c186848qi22.A00;
                if (objA08 == null) {
                }
                InterfaceC165467o1 interfaceC165467o132 = (InterfaceC165467o1) ((C86Z) objA08).A05.getValue();
                InterfaceC165467o1 interfaceC165467o1222 = (InterfaceC165467o1) this.A00;
                objA082 = c186848qi22.A00;
                if (objA082 == null) {
                }
                c1508770g.A01(anonymousClass709, AbstractC16250gj.A1H(interfaceC165467o132, interfaceC165467o1222, (InterfaceC165467o1) ((C86Z) objA082).A00.getValue()));
                return C0Es.A00;
            case 47:
                AnonymousClass706 anonymousClass706 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass706, 0);
                anonymousClass706.A01(C5W3.A0Y, C186848qi.A02(AnonymousClass709.A0o, new C168007tW(), new C187438rn(36, this.A00, this.A01)), new InterfaceC22152Agc[0]);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                anonymousClass709 = AnonymousClass709.A0m;
                C186848qi c186848qi222 = (C186848qi) this.A01;
                objA08 = c186848qi222.A00;
                if (objA08 == null) {
                }
                InterfaceC165467o1 interfaceC165467o1322 = (InterfaceC165467o1) ((C86Z) objA08).A05.getValue();
                InterfaceC165467o1 interfaceC165467o12222 = (InterfaceC165467o1) this.A00;
                objA082 = c186848qi222.A00;
                if (objA082 == null) {
                }
                c1508770g.A01(anonymousClass709, AbstractC16250gj.A1H(interfaceC165467o1322, interfaceC165467o12222, (InterfaceC165467o1) ((C86Z) objA082).A00.getValue()));
                return C0Es.A00;
            case 49:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C24750yX.A0G(c112665Pu, 0);
                return Boolean.valueOf(((C7t9) this.A00).A00(c112665Pu.A00(), c112665Pu.A01(), ((C169427vv) this.A01).A03));
        }
    }
}
