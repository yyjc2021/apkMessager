package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.messaging.cutover.plugins.bottomsheet.DualThreadCutoverInterstitialBottomSheetFragment;
import com.facebook.messaging.extensions.common.ExtensionIconModel;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.games.extension.discovery.GamesDiscoveryExtensionParams;
import com.facebook.messaging.games.extension.discovery.encryptedplugin.GamesDiscoveryCreation;
import com.facebook.messaging.livelocation.params.LiveLocationParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.composer.plugin.extensions.events.ActivateExtension;
import com.facebook.messaging.msys.thread.composer.plugin.location.events.ActivateLocation;
import com.facebook.messaging.msys.thread.composer.plugin.replacement.event.ComposerBlockImpressionEvent;
import com.facebook.messaging.msys.thread.customization.emoji.fragment.EmojiCustomizationPickerFragment;
import com.facebook.messaging.payments.p2p.stax.composer.PeerToPeerPaymentsCreation;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.activity.event.ResumeActivityEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.chatheads.event.ChatHeadContentHiddenEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.emojipong.event.ShowGamesListEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.fragment.event.OnAttachFragmentEvent;
import com.facebook.xapp.messaging.composer.hotlike.customization.event.OpenQuickReactionPickerEvent;
import com.facebook.xapp.messaging.composer.hotlike.model.LikeIconCustomizationPickerParams;
import com.facebook.xapp.messaging.composer.perf.event.PerformanceLoggingEvent;
import com.facebook.xapp.messaging.composer.polls.events.ActivatePollCreation;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.facebook.xapp.messaging.composer.sendspeed.event.StartSendUserFlowLoggingEvent;
import com.facebook.xapp.messaging.composer.sticker.event.ActivateStickers;
import com.facebook.xapp.messaging.composer.theme.customization.event.OpenThemeCustomizationEvent;
import com.facebook.xapp.messaging.composer.thread.event.OnThreadClosedEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.message.multiselect.event.DeleteBulkDeleteMessageEvent;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.8qA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186518qA extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f434$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186518qA(C140636i0 c140636i0, int i) {
        super(1);
        this.f434$t = i;
        this.A00 = c140636i0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A00(Object obj, C186518qA c186518qA, int i) {
        AJl aJl;
        switch (i) {
            case 16:
                C26950CmE c26950CmE = (C26950CmE) obj;
                C146356sR c146356sR = ((AbstractC22421AlL) c186518qA.A00).A0o;
                Preconditions.checkNotNull(c146356sR);
                c26950CmE.A00 = c146356sR;
                return new C42699KHr(c26950CmE);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C207379so c207379so = (C207379so) obj;
                C140636i0 c140636i0 = (C140636i0) c186518qA.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession = c140636i0.A07;
                Preconditions.checkNotNull(fbUserSession);
                c207379so.A00 = fbUserSession;
                C202669jO c202669jO = (C202669jO) AbstractC272018e.A05(68029);
                Preconditions.checkNotNull(c202669jO);
                c207379so.A02 = c202669jO;
                ThreadKey threadKey = ((AbstractC22421AlL) c140636i0).A0a;
                Preconditions.checkNotNull(threadKey);
                c207379so.A01 = threadKey;
                AJl aJl2 = new AJl();
                aJl2.A03 = new C146906tL();
                ThreadKey threadKey2 = c207379so.A01;
                Preconditions.checkNotNull(threadKey2);
                aJl2.A01 = threadKey2;
                C202669jO c202669jO2 = c207379so.A02;
                Preconditions.checkNotNull(c202669jO2);
                aJl2.A02 = c202669jO2;
                FbUserSession fbUserSession2 = c207379so.A00;
                Preconditions.checkNotNull(fbUserSession2);
                aJl2.A00 = fbUserSession2;
                aJl2.A04 = null;
                aJl = aJl2;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C205809pY c205809pY = (C205809pY) obj;
                AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) c186518qA.A00;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                ThreadKey threadKey3 = abstractC22421AlL.A0a;
                Preconditions.checkNotNull(threadKey3);
                c205809pY.A00 = threadKey3;
                AJh aJh = new AJh();
                aJh.A01 = new C146906tL();
                ThreadKey threadKey4 = c205809pY.A00;
                Preconditions.checkNotNull(threadKey4);
                aJh.A00 = threadKey4;
                aJh.A02 = null;
                aJl = aJh;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C206859rZ c206859rZ = (C206859rZ) obj;
                C140636i0 c140636i02 = (C140636i0) c186518qA.A00;
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession3 = c140636i02.A07;
                Preconditions.checkNotNull(fbUserSession3);
                c206859rZ.A00 = fbUserSession3;
                ThreadKey threadKey5 = ((AbstractC22421AlL) c140636i02).A0a;
                c206859rZ.A01 = threadKey5;
                AJg aJg = new AJg();
                aJg.A01 = threadKey5;
                Preconditions.checkNotNull(fbUserSession3);
                aJg.A00 = fbUserSession3;
                aJg.A02 = null;
                aJl = aJg;
                break;
            case 47:
                C206979rp c206979rp = (C206979rp) obj;
                C140636i0 c140636i03 = (C140636i0) c186518qA.A00;
                ImmutableSet immutableSet4 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession4 = c140636i03.A07;
                Preconditions.checkNotNull(fbUserSession4);
                c206979rp.A00 = fbUserSession4;
                ThreadKey threadKey6 = ((AbstractC22421AlL) c140636i03).A0a;
                Preconditions.checkNotNull(threadKey6);
                c206979rp.A01 = threadKey6;
                AJi aJi = new AJi();
                Preconditions.checkNotNull(threadKey6);
                aJi.A01 = threadKey6;
                FbUserSession fbUserSession5 = c206979rp.A00;
                Preconditions.checkNotNull(fbUserSession5);
                aJi.A00 = fbUserSession5;
                aJi.A02 = null;
                aJl = aJi;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C206799rO c206799rO = (C206799rO) obj;
                AbstractC22421AlL abstractC22421AlL2 = (AbstractC22421AlL) c186518qA.A00;
                ImmutableSet immutableSet5 = AbstractC22421AlL.A1Z;
                MigColorScheme migColorScheme = ((MigComposerColorTheme) abstractC22421AlL2.A15.getValue()).A03;
                Preconditions.checkNotNull(migColorScheme);
                c206799rO.A01 = migColorScheme;
                ThreadKey threadKey7 = abstractC22421AlL2.A0a;
                Preconditions.checkNotNull(threadKey7);
                c206799rO.A00 = threadKey7;
                AJj aJj = new AJj();
                Long lA0Z = C18O.A0Z();
                C146906tL c146906tL = new C146906tL();
                c146906tL.A00 = lA0Z;
                aJj.A02 = c146906tL;
                ThreadKey threadKey8 = c206799rO.A00;
                Preconditions.checkNotNull(threadKey8);
                aJj.A00 = threadKey8;
                MigColorScheme migColorScheme2 = c206799rO.A01;
                Preconditions.checkNotNull(migColorScheme2);
                aJj.A01 = migColorScheme2;
                aJj.A03 = null;
                aJl = aJj;
                break;
            default:
                C206809rP c206809rP = (C206809rP) obj;
                AbstractC22421AlL abstractC22421AlL3 = (AbstractC22421AlL) c186518qA.A00;
                ImmutableSet immutableSet6 = AbstractC22421AlL.A1Z;
                MigColorScheme migColorScheme3 = ((MigComposerColorTheme) abstractC22421AlL3.A15.getValue()).A03;
                Preconditions.checkNotNull(migColorScheme3);
                c206809rP.A01 = migColorScheme3;
                ThreadKey threadKey9 = abstractC22421AlL3.A0a;
                Preconditions.checkNotNull(threadKey9);
                c206809rP.A00 = threadKey9;
                AJf aJf = new AJf();
                Preconditions.checkNotNull(threadKey9);
                aJf.A00 = threadKey9;
                MigColorScheme migColorScheme4 = c206809rP.A01;
                Preconditions.checkNotNull(migColorScheme4);
                aJf.A01 = migColorScheme4;
                aJf.A02 = null;
                aJl = aJf;
                break;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aJl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0543 A[PHI: r3
      0x0543: PHI (r3v29 X.6sR) = 
      (r3v31 X.6sR)
      (r3v32 X.6sR)
      (r3v33 X.6sR)
      (r3v34 X.6sR)
      (r3v35 X.6sR)
      (r3v36 X.6sR)
      (r3v37 X.6sR)
      (r3v38 X.6sR)
      (r3v39 X.6sR)
      (r3v40 X.6sR)
      (r3v41 X.6sR)
      (r3v42 X.6sR)
      (r3v43 X.6sR)
      (r3v44 X.6sR)
      (r3v45 X.6sR)
      (r3v46 X.6sR)
      (r3v47 X.6sR)
      (r3v48 X.6sR)
      (r3v49 X.6sR)
      (r3v50 X.6sR)
      (r3v51 X.6sR)
      (r3v52 X.6sR)
      (r3v53 X.6sR)
      (r3v54 X.6sR)
      (r3v55 X.6sR)
      (r3v56 X.6sR)
      (r3v57 X.6sR)
      (r3v58 X.6sR)
      (r3v59 X.6sR)
     binds: [B:289:0x0539, B:266:0x04c5, B:260:0x04a9, B:254:0x048f, B:240:0x0437, B:230:0x0411, B:222:0x03eb, B:212:0x03ad, B:196:0x035a, B:167:0x02dc, B:161:0x02c2, B:151:0x029c, B:137:0x0262, B:131:0x0248, B:123:0x0228, B:115:0x0208, B:107:0x01e8, B:101:0x01ce, B:95:0x01b4, B:89:0x019a, B:79:0x0165, B:71:0x0145, B:64:0x0126, B:57:0x0107, B:50:0x00e8, B:38:0x00b0, B:31:0x0091, B:14:0x003c, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v100, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r0v101, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v104, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v107, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v110, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v113, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v116, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v119, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v122, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v128, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v132, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v26, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r0v32, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v35, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r0v39, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v44, types: [java.lang.Integer, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v49, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v52, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v56, types: [X.6sO] */
    /* JADX WARN: Type inference failed for: r0v59, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v64, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v67, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r0v83, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r0v86, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v89, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v92, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r0v93, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v96, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.KzD] */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v11, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v13, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r3v14, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v15, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v16, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v17, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r3v18, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v19, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v20, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v21, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v22, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v23, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v24, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v25, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v26, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v28, types: [X.21S] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r3v30, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r4v11, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r4v6, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r4v7, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r4v8, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r4v9, types: [X.0X0] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C146766t7 c146766t7;
        FbUserSession fbUserSession;
        InterfaceC90084Ig interfaceC90084Ig;
        C146356sR c146356sR;
        int i = this.f434$t;
        switch (i) {
            case 0:
                C147046tZ c147046tZ = (C147046tZ) obj;
                C140636i0 c140636i0 = (C140636i0) this.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                c147046tZ.A00 = c140636i0.A0l;
                C146356sR c146356sR2 = ((AbstractC22421AlL) c140636i0).A0o;
                c146356sR = c146356sR2;
                if (c146356sR2 != null) {
                    c147046tZ.A01 = c146356sR2;
                    return new C147056ta(c147046tZ);
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 1:
                C206849rY c206849rY = (C206849rY) obj;
                AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                InterfaceC90084Ig interfaceC90084Ig2 = abstractC22421AlL.A0u;
                Preconditions.checkNotNull(interfaceC90084Ig2);
                c206849rY.A01 = interfaceC90084Ig2;
                ThreadKey threadKey = abstractC22421AlL.A0a;
                Preconditions.checkNotNull(threadKey);
                c206849rY.A00 = threadKey;
                return new AJn(c206849rY);
            case 2:
                C147066tb c147066tb = (C147066tb) obj;
                C140636i0 c140636i02 = (C140636i0) this.A00;
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                ?? A0a = c140636i02.A0a();
                c146356sR = A0a;
                if (A0a != 0) {
                    c147066tb.A05 = A0a;
                    FbUserSession fbUserSession2 = c140636i02.A07;
                    fbUserSession = fbUserSession2;
                    if (fbUserSession2 != null) {
                        c147066tb.A01 = fbUserSession2;
                        InterfaceC90084Ig interfaceC90084Ig3 = ((AbstractC22421AlL) c140636i02).A0u;
                        interfaceC90084Ig = interfaceC90084Ig3;
                        if (interfaceC90084Ig3 != null) {
                            c147066tb.A06 = interfaceC90084Ig3;
                            C146766t7 c146766t72 = (C146766t7) c140636i02.A0B.A00.get();
                            c146766t7 = c146766t72;
                            if (c146766t72 != null) {
                                c147066tb.A03 = c146766t72;
                                C146776t8 c146776t8 = c140636i02.A0V;
                                if (c146776t8 != null) {
                                    c147066tb.A02 = c146776t8;
                                    LithoView lithoView = c140636i02.A0U;
                                    if (lithoView != null) {
                                        c147066tb.A00 = lithoView;
                                        ThreadKey threadKey2 = ((AbstractC22421AlL) c140636i02).A0a;
                                        if (threadKey2 != null) {
                                            c147066tb.A04 = threadKey2;
                                            return new C147096te(c147066tb);
                                        }
                                        Preconditions.checkNotNull(threadKey2);
                                    } else {
                                        Preconditions.checkNotNull(lithoView);
                                    }
                                } else {
                                    Preconditions.checkNotNull(c146776t8);
                                }
                            } else {
                                Preconditions.checkNotNull(c146766t7);
                            }
                        } else {
                            Preconditions.checkNotNull(interfaceC90084Ig);
                        }
                    } else {
                        Preconditions.checkNotNull(fbUserSession);
                    }
                } else {
                    Preconditions.checkNotNull(c146356sR);
                }
                throw C0RU.createAndThrow();
            case 3:
                final C147106tf c147106tf = (C147106tf) obj;
                C140636i0 c140636i03 = (C140636i0) this.A00;
                ImmutableSet immutableSet4 = AbstractC22421AlL.A1Z;
                ?? r3 = c140636i03.A07;
                c146356sR = r3;
                if (r3 != 0) {
                    c147106tf.A00 = r3;
                    ?? r0 = ((AbstractC22421AlL) c140636i03).A0a;
                    c146766t7 = r0;
                    if (r0 != 0) {
                        c147106tf.A01 = r0;
                        return new InterfaceC164527mK(c147106tf) { // from class: X.6tg
                            public HashSet A00;
                            public boolean A01;
                            public final FbUserSession A02;
                            public final ThreadKey A03;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey3 = c147106tf.A01;
                                ThreadKey threadKey4 = threadKey3;
                                if (threadKey3 != null) {
                                    this.A03 = threadKey3;
                                    FbUserSession fbUserSession3 = c147106tf.A00;
                                    threadKey4 = fbUserSession3;
                                    if (fbUserSession3 != 0) {
                                        this.A02 = fbUserSession3;
                                        this.A00 = null;
                                        return;
                                    }
                                }
                                Preconditions.checkNotNull(threadKey4);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(DeleteBulkDeleteMessageEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "LiveLocationPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof DeleteBulkDeleteMessageEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    DeleteBulkDeleteMessageEvent deleteBulkDeleteMessageEvent = (DeleteBulkDeleteMessageEvent) composerEvent;
                                    FbUserSession fbUserSession3 = this.A02;
                                    ThreadKey threadKey3 = this.A03;
                                    C24750yX.A0G(c137236bs, 0);
                                    C18Q.A0W(deleteBulkDeleteMessageEvent, fbUserSession3, threadKey3);
                                    AbstractC93734aB.A1F(16959).execute(new RunnableC36084HEa(fbUserSession3, threadKey3, c137236bs, deleteBulkDeleteMessageEvent));
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(c146766t7);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 4:
                final C149556xu c149556xu = (C149556xu) obj;
                c149556xu.A02 = new C149566xv();
                C140636i0 c140636i04 = (C140636i0) this.A00;
                c149556xu.A03 = (Emoji) ((AbstractC22421AlL) c140636i04).A0z.getValue();
                c149556xu.A04 = new C149576xw();
                ?? r32 = c140636i04.A06;
                c146356sR = r32;
                if (r32 != 0) {
                    c149556xu.A00 = r32;
                    ?? r02 = ((AbstractC22421AlL) c140636i04).A0a;
                    c146766t7 = r02;
                    if (r02 != 0) {
                        c149556xu.A01 = r02;
                        return new InterfaceC164527mK(c149556xu) { // from class: X.6xy
                            public HashSet A00;
                            public boolean A01;
                            public final C0X0 A02;
                            public final ThreadKey A03;
                            public final C149566xv A04;
                            public final Emoji A05;
                            public final C149576xw A06;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey3 = c149556xu.A01;
                                ThreadKey threadKey4 = threadKey3;
                                if (threadKey3 != null) {
                                    this.A03 = threadKey3;
                                    C149576xw c149576xw = c149556xu.A04;
                                    threadKey4 = c149576xw;
                                    if (c149576xw != 0) {
                                        this.A06 = c149576xw;
                                        C0X0 c0x0 = c149556xu.A00;
                                        threadKey4 = c0x0;
                                        if (c0x0 != 0) {
                                            this.A02 = c0x0;
                                            C149566xv c149566xv = c149556xu.A02;
                                            threadKey4 = c149566xv;
                                            if (c149566xv != 0) {
                                                this.A04 = c149566xv;
                                                this.A05 = c149556xu.A03;
                                                this.A00 = null;
                                                return;
                                            }
                                        }
                                    }
                                }
                                Preconditions.checkNotNull(threadKey4);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(OpenQuickReactionPickerEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "CustomizeLikeIconPlugin";
                            }

                            /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
                            @Override // p000X.InterfaceC164527mK
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                boolean z;
                                if (composerEvent instanceof OpenQuickReactionPickerEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    C149566xv c149566xv = this.A04;
                                    C149576xw c149576xw = this.A06;
                                    C0X0 c0x0 = this.A02;
                                    Emoji emoji = this.A05;
                                    ThreadKey threadKey3 = this.A03;
                                    C70C c70c = (C70C) InterfaceC1518978u.A00(interfaceC1518978u, C70C.class);
                                    C1509870t c1509870t = (C1509870t) interfaceC1518978u.AWb(C1509870t.class);
                                    C18Q.A0J(1, composerEvent, c149566xv, c149576xw, c0x0);
                                    C18O.A1P(threadKey3, 6, c70c);
                                    C24750yX.A0G(capabilities, 9);
                                    Emoji emoji2 = c70c.A01;
                                    if (emoji2 == null || emoji2.equals(emoji)) {
                                        emoji2 = null;
                                    }
                                    if (c1509870t == null || c1509870t.A00 == null) {
                                        z = composerEvent == OpenQuickReactionPickerEvent.A04;
                                    }
                                    C147186tn c147186tnA01 = InterfaceC1518978u.A01(interfaceC1518978u);
                                    ImmutableList.m410of();
                                    int i2 = c147186tnA01.A00;
                                    ImmutableList immutableList = (ImmutableList) c149576xw.A00.getValue();
                                    C2N6.A07(immutableList, "emojilikeOptions");
                                    LikeIconCustomizationPickerParams likeIconCustomizationPickerParams = new LikeIconCustomizationPickerParams(threadKey3, emoji2, immutableList, i2, false, z, false, capabilities.A00(293), false);
                                    Bundle bundleA0G = C18N.A0G();
                                    bundleA0G.putParcelable(AbstractC22351AkC.A00(20), likeIconCustomizationPickerParams);
                                    EmojiCustomizationPickerFragment emojiCustomizationPickerFragment = new EmojiCustomizationPickerFragment();
                                    emojiCustomizationPickerFragment.setArguments(bundleA0G);
                                    emojiCustomizationPickerFragment.A0x(c0x0, "CustomizeLikeIconPlugin");
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(c146766t7);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 5:
                final C149616y0 c149616y0 = (C149616y0) obj;
                C140636i0 c140636i05 = (C140636i0) this.A00;
                ImmutableSet immutableSet5 = AbstractC22421AlL.A1Z;
                ?? r03 = c140636i05.A07;
                c146766t7 = r03;
                if (r03 != 0) {
                    c149616y0.A00 = r03;
                    return new InterfaceC164527mK(c149616y0) { // from class: X.6y1
                        public HashSet A00;
                        public boolean A01;
                        public final FbUserSession A02;

                        {
                            FbUserSession fbUserSession3 = c149616y0.A00;
                            if (fbUserSession3 == null) {
                                Preconditions.checkNotNull(fbUserSession3);
                                throw C0RU.createAndThrow();
                            }
                            this.A02 = fbUserSession3;
                            this.A00 = null;
                        }

                        @NeverInline
                        public static final void A00(C137236bs c137236bs) {
                            C155037Ly c155037Ly = new C155037Ly();
                            c155037Ly.A00 = "avatar_stickers_id";
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC167517se.A02(c137236bs, new ActivateStickers(c155037Ly, false));
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "AvatarEditorExitNuxPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                            if ((composerEvent instanceof DataSourceComposerEvent) && (((DataSourceComposerEvent) composerEvent).A00 instanceof C130886Ds)) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                FbUserSession fbUserSession3 = this.A02;
                                C24750yX.A0G(c137236bs, 0);
                                C24750yX.A0G(fbUserSession3, 1);
                                C141576jp c141576jp = (C141576jp) C1C7.A02(null, fbUserSession3, 82834);
                                AbstractC272018e.A05(82814);
                                Integer num = c141576jp.A00;
                                c141576jp.A00 = C0RG.A01;
                                if (num.intValue() == 0) {
                                    A00(c137236bs);
                                    C167887tK.A00(fbUserSession3, C0RG.A0C);
                                }
                            }
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                            if (z || this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(c146766t7);
                throw C0RU.createAndThrow();
            case 6:
                C149706y9 c149706y9 = (C149706y9) obj;
                AbstractC22421AlL abstractC22421AlL2 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet6 = AbstractC22421AlL.A1Z;
                ?? r04 = abstractC22421AlL2.A0a;
                c146766t7 = r04;
                if (r04 != 0) {
                    c149706y9.A00 = r04;
                    return new C149716yA(c149706y9);
                }
                Preconditions.checkNotNull(c146766t7);
                throw C0RU.createAndThrow();
            case 7:
                final C149756yE c149756yE = (C149756yE) obj;
                C140636i0 c140636i06 = (C140636i0) this.A00;
                ImmutableSet immutableSet7 = AbstractC22421AlL.A1Z;
                ?? r33 = c140636i06.A07;
                c146356sR = r33;
                if (r33 != 0) {
                    c149756yE.A01 = r33;
                    ?? r05 = c140636i06.A05;
                    c146766t7 = r05;
                    if (r05 != 0) {
                        c149756yE.A00 = r05;
                        return new InterfaceC164527mK(c149756yE) { // from class: X.6yF
                            public C0M4 A00;
                            public HashSet A01;
                            public boolean A02;
                            public final Fragment A03;
                            public final FbUserSession A04;
                            public final C146906tL A05;
                            public final C146906tL A06;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                C146906tL c146906tL = new C146906tL();
                                c146906tL.A00 = false;
                                this.A05 = c146906tL;
                                C146906tL c146906tL2 = new C146906tL();
                                c146906tL2.A00 = false;
                                this.A06 = c146906tL2;
                                Fragment fragment = c149756yE.A00;
                                Fragment fragment2 = fragment;
                                if (fragment != null) {
                                    this.A03 = fragment;
                                    FbUserSession fbUserSession3 = c149756yE.A01;
                                    fragment2 = fbUserSession3;
                                    if (fbUserSession3 != 0) {
                                        this.A04 = fbUserSession3;
                                        this.A01 = null;
                                        return;
                                    }
                                }
                                Preconditions.checkNotNull(fragment2);
                                throw C0RU.createAndThrow();
                            }

                            private void A00(C137236bs c137236bs) {
                                if (this.A02) {
                                    return;
                                }
                                this.A00 = new C271918d(c137236bs.A00, 82123);
                                this.A02 = true;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A01;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, PauseActivityEvent.class, ResumeActivityEvent.class));
                                this.A01 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "ThreadDisappearingMessageNuxPlugin";
                            }

                            /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
                            @Override // p000X.InterfaceC164527mK
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                C146906tL c146906tL;
                                boolean z;
                                boolean zValueOf;
                                if (composerEvent instanceof DataSourceComposerEvent) {
                                    Object obj2 = ((DataSourceComposerEvent) composerEvent).A00;
                                    if (obj2 instanceof C60X) {
                                        A00(c137236bs);
                                        C60X c60x = (C60X) obj2;
                                        C113365Tm c113365Tm = (C113365Tm) this.A00.get();
                                        FbUserSession fbUserSession3 = this.A04;
                                        Fragment fragment = this.A03;
                                        c146906tL = this.A05;
                                        Boolean bool = (Boolean) this.A06.A00;
                                        C24750yX.A0G(c60x, 0);
                                        z = true;
                                        C24750yX.A0G(c113365Tm, 1);
                                        C24750yX.A0G(fbUserSession3, 2);
                                        C24750yX.A0G(fragment, 3);
                                        C24750yX.A0G(c146906tL, 4);
                                        if (c60x.equals(C60V.A00) || ((C73N) c60x.A00().A01(C73N.A02, C73N.A01)).A00 == 0) {
                                            return;
                                        }
                                        View view = fragment.mView;
                                        if (view != null && (bool == null || !bool.booleanValue())) {
                                            B49.A06.A00(view, fbUserSession3, c113365Tm);
                                            return;
                                        }
                                    } else if (composerEvent instanceof ResumeActivityEvent) {
                                        A00(c137236bs);
                                        C113365Tm c113365Tm2 = (C113365Tm) this.A00.get();
                                        Fragment fragment2 = this.A03;
                                        FbUserSession fbUserSession4 = this.A04;
                                        c146906tL = this.A05;
                                        C146906tL c146906tL2 = this.A06;
                                        C24750yX.A0G(c113365Tm2, 0);
                                        C24750yX.A0G(fragment2, 1);
                                        C24750yX.A0G(fbUserSession4, 2);
                                        C24750yX.A0G(c146906tL, 3);
                                        C24750yX.A0G(c146906tL2, 4);
                                        zValueOf = false;
                                        c146906tL2.A00 = false;
                                        if (!C24750yX.areEqual(c146906tL.A00, true)) {
                                            return;
                                        }
                                        View view2 = fragment2.mView;
                                        if (view2 != null) {
                                            B49.A06.A00(view2, fbUserSession4, c113365Tm2);
                                        }
                                    } else {
                                        if (!(composerEvent instanceof PauseActivityEvent)) {
                                            return;
                                        }
                                        A00(c137236bs);
                                        c146906tL = this.A06;
                                        C24750yX.A0G(c146906tL, 0);
                                        z = true;
                                    }
                                    zValueOf = Boolean.valueOf(z);
                                }
                                c146906tL.A00 = zValueOf;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z) {
                                    return;
                                }
                                A00(c137236bs);
                            }
                        };
                    }
                    Preconditions.checkNotNull(c146766t7);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 8:
                C149776yG c149776yG = (C149776yG) obj;
                C140636i0 c140636i07 = (C140636i0) this.A00;
                ImmutableSet immutableSet8 = AbstractC22421AlL.A1Z;
                ?? r34 = c140636i07.A02;
                c146356sR = r34;
                if (r34 != 0) {
                    c149776yG.A00 = r34;
                    FbUserSession fbUserSession3 = c140636i07.A07;
                    fbUserSession = fbUserSession3;
                    if (fbUserSession3 != null) {
                        c149776yG.A02 = fbUserSession3;
                        ?? r06 = c140636i07.A06;
                        interfaceC90084Ig = r06;
                        if (r06 != 0) {
                            c149776yG.A01 = r06;
                            ?? r07 = ((AbstractC22421AlL) c140636i07).A0a;
                            c146766t7 = r07;
                            if (r07 != 0) {
                                c149776yG.A03 = r07;
                                return new C149786yH(c149776yG);
                            }
                            Preconditions.checkNotNull(c146766t7);
                            throw C0RU.createAndThrow();
                        }
                        Preconditions.checkNotNull(interfaceC90084Ig);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 9:
                final C149796yI c149796yI = (C149796yI) obj;
                C140636i0 c140636i08 = (C140636i0) this.A00;
                ImmutableSet immutableSet9 = AbstractC22421AlL.A1Z;
                ?? r35 = c140636i08.A07;
                ?? r4 = c140636i08.A06;
                c149796yI.A03 = new C149806yJ(r35, r4);
                c146356sR = r35;
                if (r35 != 0) {
                    c149796yI.A02 = r35;
                    fbUserSession = r4;
                    if (r4 != 0) {
                        c149796yI.A01 = r4;
                        ?? ValueOf = Integer.valueOf(c140636i08.A00);
                        c146766t7 = ValueOf;
                        if (ValueOf != 0) {
                            c149796yI.A00 = ValueOf.intValue();
                            return new InterfaceC164527mK(c149796yI) { // from class: X.6yK
                                public C0M4 A00;
                                public HashSet A01;
                                public boolean A02;
                                public final int A03;
                                public final C0X0 A04;
                                public final FbUserSession A05;
                                public final C149806yJ A06;

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r0v3, types: [X.0X0] */
                                /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Integer, java.lang.Number] */
                                /* JADX WARN: Type inference failed for: r0v7, types: [com.facebook.auth.usersession.FbUserSession] */
                                {
                                    C149806yJ c149806yJ = c149796yI.A03;
                                    C149806yJ c149806yJ2 = c149806yJ;
                                    if (c149806yJ != null) {
                                        this.A06 = c149806yJ;
                                        ?? r08 = c149796yI.A01;
                                        c149806yJ2 = r08;
                                        if (r08 != 0) {
                                            this.A04 = r08;
                                            ?? ValueOf2 = Integer.valueOf(c149796yI.A00);
                                            c149806yJ2 = ValueOf2;
                                            if (ValueOf2 != 0) {
                                                this.A03 = ValueOf2.intValue();
                                                ?? r09 = c149796yI.A02;
                                                c149806yJ2 = r09;
                                                if (r09 != 0) {
                                                    this.A05 = r09;
                                                    this.A01 = null;
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                    Preconditions.checkNotNull(c149806yJ2);
                                    throw C0RU.createAndThrow();
                                }

                                public static final void A00(C0X0 c0x0, FbUserSession fbUserSession4, C149806yJ c149806yJ, ActivateExtension activateExtension, C135486Wt c135486Wt, C137236bs c137236bs, int i2) {
                                    C24750yX.A0G(c137236bs, 0);
                                    C18Q.A0J(1, activateExtension, fbUserSession4, c149806yJ, c0x0);
                                    C24750yX.A0G(c135486Wt, 6);
                                    Context context = c137236bs.A00;
                                    ThreadViewColorScheme threadViewColorScheme = (ThreadViewColorScheme) C273318u.A05(context, 66153);
                                    ExtensionParams extensionParams = activateExtension.A00;
                                    C24750yX.A0G(extensionParams, 0);
                                    EnumC32538FOo enumC32538FOo = extensionParams.A06;
                                    int i3 = extensionParams.A01;
                                    int i4 = extensionParams.A02;
                                    int i5 = extensionParams.A00;
                                    Parcelable parcelable = extensionParams.A03;
                                    EnumC32436FKd enumC32436FKd = extensionParams.A05;
                                    ThreadKey threadKey3 = extensionParams.A07;
                                    boolean z = extensionParams.A0A;
                                    boolean z2 = extensionParams.A0C;
                                    ExtensionParams extensionParamsA02 = EDJ.A02(parcelable, extensionParams.A04, enumC32436FKd, enumC32538FOo, threadKey3, threadViewColorScheme, extensionParams.A09, i5, i3, i4, z, extensionParams.A0B, z2);
                                    Integer num = C0RG.A03;
                                    C158757cV c158757cV = new C158757cV();
                                    c158757cV.A03 = extensionParamsA02;
                                    c158757cV.A06 = AbstractC93734aB.A1C(c137236bs);
                                    c158757cV.A07 = AbstractC93734aB.A1C(context);
                                    c158757cV.A05 = c135486Wt;
                                    c158757cV.A01 = c0x0;
                                    c158757cV.A00 = i2;
                                    c158757cV.A04 = c149806yJ;
                                    c158757cV.A02 = fbUserSession4;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c149806yJ.A01(c158757cV, num);
                                }

                                @NeverInline
                                private void A01(C137236bs c137236bs) {
                                    if (this.A02) {
                                        return;
                                    }
                                    this.A00 = new C271918d(c137236bs.A00, 65802);
                                    this.A02 = true;
                                }

                                @Override // p000X.InterfaceC164527mK
                                public /* bridge */ /* synthetic */ Set Aqu() {
                                    HashSet hashSet = this.A01;
                                    if (hashSet != null) {
                                        return hashSet;
                                    }
                                    HashSet hashSet2 = new HashSet(Arrays.asList(ChatHeadContentHiddenEvent.class, OnAttachFragmentEvent.class, OnThreadClosedEvent.class, ActivateExtension.class, BackPressEvent.class));
                                    this.A01 = hashSet2;
                                    return hashSet2;
                                }

                                @Override // p000X.InterfaceC164527mK
                                public String BKa() {
                                    return "ExtensionPlugin";
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                    C149806yJ c149806yJ;
                                    Integer num;
                                    if (composerEvent instanceof ActivateExtension) {
                                        A01(c137236bs);
                                        FbUserSession fbUserSession4 = this.A05;
                                        C149806yJ c149806yJ2 = this.A06;
                                        A00(this.A04, fbUserSession4, c149806yJ2, (ActivateExtension) composerEvent, (C135486Wt) this.A00.get(), c137236bs, this.A03);
                                        return;
                                    }
                                    if (composerEvent instanceof OnAttachFragmentEvent) {
                                        A01(c137236bs);
                                        OnAttachFragmentEvent onAttachFragmentEvent = (OnAttachFragmentEvent) composerEvent;
                                        C149806yJ c149806yJ3 = this.A06;
                                        C24750yX.A0G(c137236bs, 0);
                                        C24750yX.A0G(onAttachFragmentEvent, 1);
                                        C24750yX.A0G(c149806yJ3, 2);
                                        Fragment fragment = onAttachFragmentEvent.A00;
                                        if (fragment instanceof C136426aV) {
                                            C24750yX.A0K(fragment, "null cannot be cast to non-null type com.facebook.messaging.extensions.ExtensionContainerFragment");
                                            C136426aV c136426aV = (C136426aV) fragment;
                                            c136426aV.A0C = new C35113Gkn(c149806yJ3);
                                            c136426aV.A1T(new AbstractC90684La(c136426aV, c137236bs) { // from class: X.30l
                                                public final WeakReference A00;

                                                {
                                                    this.A00 = new WeakReference(c137236bs);
                                                    Iterator itA00 = C07L.A00(c136426aV.getChildFragmentManager());
                                                    while (itA00.hasNext()) {
                                                        C24750yX.A0F(itA00.next());
                                                    }
                                                }

                                                @Override // p000X.AbstractC90684La, p000X.C4GK
                                                public void Bpi(Fragment fragment2, Fragment fragment3) {
                                                    C24750yX.A0G(fragment3, 1);
                                                }

                                                @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
                                                public void C05(Fragment fragment2) {
                                                    C24750yX.A0G(fragment2, 0);
                                                    if (fragment2 instanceof C62082rd) {
                                                        ((C62082rd) fragment2).A1U(this);
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    if (composerEvent instanceof BackPressEvent) {
                                        A01(c137236bs);
                                        C149806yJ c149806yJ4 = this.A06;
                                        C24750yX.A0G(c137236bs, 0);
                                        C24750yX.A0G(c149806yJ4, 1);
                                        C136426aV c136426aVA00 = c149806yJ4.A00();
                                        if (c136426aVA00 != null) {
                                            if (!c136426aVA00.A1a()) {
                                                c149806yJ4.A01(null, C0RG.A0Y);
                                            }
                                            AbstractC167517se.A00(c137236bs);
                                            return;
                                        }
                                        return;
                                    }
                                    if (composerEvent instanceof OnThreadClosedEvent) {
                                        A01(c137236bs);
                                        c149806yJ = this.A06;
                                        C24750yX.A0G(c149806yJ, 0);
                                        num = C0RG.A1O;
                                    } else {
                                        if (!(composerEvent instanceof ChatHeadContentHiddenEvent)) {
                                            return;
                                        }
                                        A01(c137236bs);
                                        c149806yJ = this.A06;
                                        C24750yX.A0G(c149806yJ, 0);
                                        num = C0RG.A1G;
                                    }
                                    c149806yJ.A01(null, num);
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                    if (z) {
                                        return;
                                    }
                                    A01(c137236bs);
                                }
                            };
                        }
                        Preconditions.checkNotNull(c146766t7);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 10:
                final C149826yL c149826yL = (C149826yL) obj;
                C140636i0 c140636i09 = (C140636i0) this.A00;
                ImmutableSet immutableSet10 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession4 = c140636i09.A07;
                Preconditions.checkNotNull(fbUserSession4);
                c149826yL.A00 = fbUserSession4;
                ?? r08 = ((AbstractC22421AlL) c140636i09).A0a;
                c146766t7 = r08;
                if (r08 != 0) {
                    c149826yL.A01 = r08;
                    return new InterfaceC164527mK(c149826yL) { // from class: X.6yM
                        public HashSet A00;
                        public boolean A01;
                        public final FbUserSession A02;
                        public final ThreadKey A03;
                        public final C146906tL A04 = new C146906tL();

                        {
                            ThreadKey threadKey3 = c149826yL.A01;
                            Preconditions.checkNotNull(threadKey3);
                            this.A03 = threadKey3;
                            FbUserSession fbUserSession5 = c149826yL.A00;
                            Preconditions.checkNotNull(fbUserSession5);
                            this.A02 = fbUserSession5;
                            this.A00 = null;
                        }

                        public static final Capabilities A00(C60X c60x, String str) {
                            Object next;
                            Capabilities capabilities;
                            String str2;
                            if (str != null) {
                                ImmutableList immutableList = c60x.A04;
                                C24750yX.A0C(immutableList);
                                Iterator<E> it = immutableList.iterator();
                                while (true) {
                                    next = null;
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    next = it.next();
                                    UserKey userKey = ((C5W0) next).A03;
                                    if (userKey != null && (str2 = userKey.f3830id) != null && str2.equals(str)) {
                                        break;
                                    }
                                }
                                C5W0 c5w0 = (C5W0) next;
                                if (c5w0 == null) {
                                    C73T c73t = (C73T) c60x.A00().A00(C73T.A01);
                                    if (c73t != null) {
                                        capabilities = c73t.A00;
                                    }
                                } else {
                                    capabilities = c5w0.A04;
                                }
                                if (capabilities != null) {
                                    return capabilities;
                                }
                            }
                            return Capabilities.A02;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, GamesDiscoveryCreation.class, ShowGamesListEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "EncryptedGamesDiscoveryComposerEntryPoint";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                            boolean z;
                            ComposerEvent activateExtension;
                            if (composerEvent instanceof DataSourceComposerEvent) {
                                Object obj2 = ((DataSourceComposerEvent) composerEvent).A00;
                                if (obj2 instanceof C60X) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    C146906tL c146906tL = this.A04;
                                    C24750yX.A0G(obj2, 0);
                                    C24750yX.A0G(c146906tL, 1);
                                    c146906tL.A00 = obj2;
                                    return;
                                }
                            }
                            if (composerEvent instanceof ShowGamesListEvent) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                C24750yX.A0G(c137236bs, 0);
                                activateExtension = GamesDiscoveryCreation.A03;
                            } else {
                                if (!(composerEvent instanceof GamesDiscoveryCreation)) {
                                    return;
                                }
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                ThreadKey threadKey3 = this.A03;
                                FbUserSession fbUserSession5 = this.A02;
                                C60X c60x = (C60X) this.A04.A00;
                                C24750yX.A0G(c137236bs, 0);
                                C24750yX.A0G(threadKey3, 1);
                                C24750yX.A0G(fbUserSession5, 2);
                                C271918d c271918d = new C271918d(c137236bs.A00, 66204);
                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544765742400L)) {
                                    User user = (User) AbstractC93744aC.A0a(66265);
                                    String str = user != null ? user.A17 : null;
                                    z = false;
                                    if (c60x != null && !AbstractC93764aE.A1G()) {
                                        Capabilities capabilitiesA00 = A00(c60x, str);
                                        if (!capabilitiesA00.A00(87) && capabilitiesA00.A00(89)) {
                                            z = true;
                                        }
                                    }
                                } else {
                                    z = false;
                                }
                                User user2 = (User) AbstractC93744aC.A0a(66265);
                                String str2 = user2 != null ? user2.A17 : null;
                                boolean z2 = false;
                                if (c60x != null && !AbstractC93764aE.A1G()) {
                                    Capabilities capabilitiesA002 = A00(c60x, str2);
                                    if (capabilitiesA002.A00(87) && !capabilitiesA002.A00(89)) {
                                        z2 = true;
                                    }
                                }
                                User user3 = (User) AbstractC93744aC.A0a(66265);
                                String str3 = user3 != null ? user3.A17 : null;
                                boolean z3 = true;
                                if (!AbstractC93764aE.A1G() && (c60x == null || !A00(c60x, str3).A00(87))) {
                                    z3 = false;
                                }
                                activateExtension = new ActivateExtension(EDJ.A02(new GamesDiscoveryExtensionParams(threadKey3, z, z2, z3), new ExtensionIconModel(EnumC34141dR.A1h, ((MigColorScheme) c271918d.get()).Axd()), EnumC32436FKd.A04, EnumC32538FOo.A0F, null, null, null, -1, -1, 2132021742, false, false, true));
                            }
                            AbstractC167517se.A02(c137236bs, activateExtension);
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                            if (z || this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(c146766t7);
                throw C0RU.createAndThrow();
            case 11:
                final C149846yN c149846yN = (C149846yN) obj;
                C140636i0 c140636i010 = (C140636i0) this.A00;
                ImmutableSet immutableSet11 = AbstractC22421AlL.A1Z;
                ?? r36 = c140636i010.A07;
                c146356sR = r36;
                if (r36 != 0) {
                    c149846yN.A00 = r36;
                    ?? r09 = ((AbstractC22421AlL) c140636i010).A0a;
                    c146766t7 = r09;
                    if (r09 != 0) {
                        c149846yN.A01 = r09;
                        return new InterfaceC164527mK(c149846yN) { // from class: X.6yO
                            public HashSet A00;
                            public boolean A01;
                            public final FbUserSession A02;
                            public final ThreadKey A03;
                            public final C146906tL A04 = new C146906tL();

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey3 = c149846yN.A01;
                                ThreadKey threadKey4 = threadKey3;
                                if (threadKey3 != null) {
                                    this.A03 = threadKey3;
                                    FbUserSession fbUserSession5 = c149846yN.A00;
                                    threadKey4 = fbUserSession5;
                                    if (fbUserSession5 != 0) {
                                        this.A02 = fbUserSession5;
                                        this.A00 = null;
                                        return;
                                    }
                                }
                                Preconditions.checkNotNull(threadKey4);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, PeerToPeerPaymentsCreation.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "PeerToPeerPaymentsComposerEntrypointPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws PackageManager.NameNotFoundException {
                                ImmutableList immutableList;
                                C5W0 c5w0;
                                if (composerEvent instanceof DataSourceComposerEvent) {
                                    Object obj2 = ((DataSourceComposerEvent) composerEvent).A00;
                                    if (obj2 instanceof C60X) {
                                        if (!this.A01) {
                                            this.A01 = true;
                                        }
                                        C146906tL c146906tL = this.A04;
                                        C24750yX.A0G(obj2, 0);
                                        C24750yX.A0G(c146906tL, 1);
                                        c146906tL.A00 = obj2;
                                        return;
                                    }
                                }
                                if (composerEvent instanceof PeerToPeerPaymentsCreation) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    FbUserSession fbUserSession5 = this.A02;
                                    ThreadKey threadKey3 = this.A03;
                                    C60X c60x = (C60X) this.A04.A00;
                                    AbstractC93764aE.A13(c137236bs, fbUserSession5, threadKey3);
                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_1lc_feature_open");
                                    if (c62112rgA0A.isSampled()) {
                                        C152787Cp c152787Cp = new C152787Cp();
                                        AbstractC93764aE.A0r(c152787Cp, threadKey3);
                                        AbstractC93754aD.A18(C72M.A0B, c152787Cp, c62112rgA0A);
                                        c62112rgA0A.Beo();
                                    }
                                    if (c60x == null || (immutableList = c60x.A04) == null || (c5w0 = (C5W0) AbstractC12100Xa.A0V(immutableList)) == null) {
                                        return;
                                    }
                                    C271818c c271818cA00 = C271818c.A00(32774);
                                    if (!threadKey3.A12()) {
                                        if (ThreadKey.A0q(threadKey3) || threadKey3.A1P()) {
                                            NL2 nl2 = Nj0.A00;
                                            List listA07 = C24750yX.A07(c5w0.A06);
                                            Context context = c137236bs.A00;
                                            String str = LBH.A09.mValue;
                                            C24750yX.A0C(str);
                                            nl2.A02(context, fbUserSession5, threadKey3, str, listA07, 0.0f);
                                            return;
                                        }
                                        return;
                                    }
                                    C48276MyT c48276MyT = (C48276MyT) C1C7.A02(null, fbUserSession5, 131732);
                                    c271818cA00.get();
                                    String strA0j = AbstractC93744aC.A0j();
                                    String str2 = c5w0.A07;
                                    C24750yX.A0C(str2);
                                    HashMap map = c48276MyT.A00;
                                    map.put(AbstractC10760Rg.A0b(strA0j, "recipient_name", '.'), str2);
                                    String str3 = c5w0.A06;
                                    C24750yX.A0C(str3);
                                    map.put(AbstractC10760Rg.A0b(strA0j, "recipient_id", '.'), str3);
                                    Context context2 = c137236bs.A00;
                                    String str4 = LBH.A0A.mValue;
                                    C24750yX.A0C(str4);
                                    List listA072 = C24750yX.A07(str3);
                                    C182898j8 c182898j8 = (C182898j8) AbstractC272018e.A05(68409);
                                    HXU.A00(context2);
                                    C49946O5f c49946O5f = new C49946O5f(new C48198Mvn());
                                    HashMap mapA0w = AnonymousClass001.A0w();
                                    HashMap mapA0w2 = AnonymousClass001.A0w();
                                    HashMap mapA0w3 = AnonymousClass001.A0w();
                                    BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                                    mapA0w.put("entry_point", str4);
                                    bitSetA1D.set(0);
                                    if (!listA072.isEmpty()) {
                                        mapA0w.put(C18M.A00(234), listA072);
                                    }
                                    mapA0w.put("armadillo_operation_id", strA0j);
                                    HashMap mapA00 = NL2.A00(context2, fbUserSession5, threadKey3);
                                    if (!mapA00.isEmpty()) {
                                        mapA0w.put(ECE.A00(57), mapA00);
                                    }
                                    String strA0Z = AnonymousClass001.A0Z(threadKey3, "com.bloks.www.p2p.payment.composer:", AnonymousClass001.A0k());
                                    ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) C273418w.A0D(c182898j8.A00))).AxI(36594126391216116L);
                                    if (bitSetA1D.nextClearBit(0) < 1) {
                                        throw AnonymousClass001.A0P(AbstractC76793hO.A00(126));
                                    }
                                    HashMap mapA01 = C3K5.A01(mapA0w);
                                    String strA00 = AbstractC76793hO.A00(142);
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    HashMap mapA0w4 = AnonymousClass001.A0w();
                                    mapA0w4.putAll(mapA0w3);
                                    L7Y.A01(context2, c49946O5f, null, strA00, strA0Z, arrayListA0t, mapA0w4, mapA0w2, mapA01, 719983200);
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(c146766t7);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 12:
                C146916tM c146916tM = (C146916tM) obj;
                ?? r010 = ((AbstractC22421AlL) this.A00).A0j;
                c146766t7 = r010;
                if (r010 != 0) {
                    c146916tM.A00 = r010;
                    return new C146926tN(c146916tM);
                }
                Preconditions.checkNotNull(c146766t7);
                throw C0RU.createAndThrow();
            case 13:
                final C149876yR c149876yR = (C149876yR) obj;
                AbstractC22421AlL abstractC22421AlL3 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet12 = AbstractC22421AlL.A1Z;
                ?? r011 = abstractC22421AlL3.A0a;
                c146766t7 = r011;
                if (r011 != 0) {
                    c149876yR.A00 = r011;
                    return new InterfaceC164527mK(c149876yR) { // from class: X.6yS
                        public HashSet A00;
                        public boolean A01;
                        public final ThreadKey A02;

                        {
                            ThreadKey threadKey3 = c149876yR.A00;
                            if (threadKey3 == null) {
                                Preconditions.checkNotNull(threadKey3);
                                throw C0RU.createAndThrow();
                            }
                            this.A02 = threadKey3;
                            this.A00 = null;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(ActivateLocation.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "LocationPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                            if (composerEvent instanceof ActivateLocation) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                ThreadKey threadKey3 = this.A02;
                                C24750yX.A0I(c137236bs, threadKey3);
                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_1lc_feature_open");
                                if (c62112rgA0A.isSampled()) {
                                    C152787Cp c152787Cp = new C152787Cp();
                                    AbstractC93764aE.A0r(c152787Cp, threadKey3);
                                    AbstractC93754aD.A18(C72M.A08, c152787Cp, c62112rgA0A);
                                    c62112rgA0A.Beo();
                                }
                                AbstractC167517se.A02(c137236bs, new ActivateExtension(AbstractC33136FkZ.A00(new LiveLocationParams(threadKey3, "composer"))));
                            }
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                            if (z || this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(c146766t7);
                throw C0RU.createAndThrow();
            case 14:
                C149896yT c149896yT = (C149896yT) obj;
                C140636i0 c140636i011 = (C140636i0) this.A00;
                ImmutableSet immutableSet13 = AbstractC22421AlL.A1Z;
                ?? r37 = c140636i011.A02;
                c146356sR = r37;
                if (r37 != 0) {
                    c149896yT.A00 = r37;
                    FbUserSession fbUserSession5 = c140636i011.A07;
                    fbUserSession = fbUserSession5;
                    if (fbUserSession5 != null) {
                        c149896yT.A01 = fbUserSession5;
                        List list = C149906yU.A01;
                        c149896yT.A03 = new C149906yU(c140636i011.A0c());
                        ?? r012 = ((AbstractC22421AlL) c140636i011).A0a;
                        c146766t7 = r012;
                        if (r012 != 0) {
                            c149896yT.A02 = r012;
                            return new C150136yr(c149896yT);
                        }
                        Preconditions.checkNotNull(c146766t7);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 15:
                C150166yu c150166yu = (C150166yu) obj;
                C140636i0 c140636i012 = (C140636i0) this.A00;
                ImmutableSet immutableSet14 = AbstractC22421AlL.A1Z;
                ?? r013 = c140636i012.A07;
                c146766t7 = r013;
                if (r013 != 0) {
                    c150166yu.A00 = r013;
                    return new C150176yv(c150166yu);
                }
                Preconditions.checkNotNull(c146766t7);
                throw C0RU.createAndThrow();
            case 16:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                return A00(obj, this, i);
            case 17:
                C150186yw c150186yw = (C150186yw) obj;
                AbstractC22421AlL abstractC22421AlL4 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet15 = AbstractC22421AlL.A1Z;
                ThreadKey threadKey3 = abstractC22421AlL4.A0a;
                c150186yw.A00 = threadKey3.A12() ? "messenger_encrypted_direct_thread" : threadKey3.A11() ? AbstractC93724aA.A00(413) : ThreadKey.A0q(threadKey3) ? "messenger_direct_thread_details" : threadKey3.A1L() ? "messenger_group_thread_details" : XplatRemoteAsset.UNKNOWN;
                return new C150196yx(c150186yw);
            case 18:
                final C150206yy c150206yy = (C150206yy) obj;
                C140636i0 c140636i013 = (C140636i0) this.A00;
                ImmutableSet immutableSet16 = AbstractC22421AlL.A1Z;
                ?? r014 = c140636i013.A07;
                c146766t7 = r014;
                if (r014 != 0) {
                    c150206yy.A00 = r014;
                    return new InterfaceC164527mK(c150206yy) { // from class: X.6yz
                        public HashSet A00;
                        public boolean A01;
                        public final FbUserSession A02;

                        {
                            FbUserSession fbUserSession6 = c150206yy.A00;
                            if (fbUserSession6 == null) {
                                Preconditions.checkNotNull(fbUserSession6);
                                throw C0RU.createAndThrow();
                            }
                            this.A02 = fbUserSession6;
                            this.A00 = null;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(ComposerBlockImpressionEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "ComposerReplacementForceContactUpdatePlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                            int i2;
                            if (composerEvent instanceof ComposerBlockImpressionEvent) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                ComposerBlockImpressionEvent composerBlockImpressionEvent = (ComposerBlockImpressionEvent) composerEvent;
                                FbUserSession fbUserSession6 = this.A02;
                                C18P.A1I(composerBlockImpressionEvent, fbUserSession6);
                                int i3 = composerBlockImpressionEvent.A00;
                                if (i3 == 12 || AbstractC210319zi.A00.contains(Integer.valueOf(i3))) {
                                    C206259qO c206259qO = (C206259qO) C1C7.A05(fbUserSession6, 68381);
                                    Long l = composerBlockImpressionEvent.A03;
                                    int i4 = composerBlockImpressionEvent.A00;
                                    if (i4 == 12) {
                                        i2 = 10;
                                    } else {
                                        i2 = 20;
                                        if (AbstractC210319zi.A00.contains(Integer.valueOf(i4))) {
                                            i2 = 11;
                                        }
                                    }
                                    C206259qO.A00(c206259qO, Integer.valueOf(i2), l);
                                }
                            }
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                            if (z || this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(c146766t7);
                throw C0RU.createAndThrow();
            case 19:
                final C150226z0 c150226z0 = (C150226z0) obj;
                C140636i0 c140636i014 = (C140636i0) this.A00;
                ImmutableSet immutableSet17 = AbstractC22421AlL.A1Z;
                ?? r38 = c140636i014.A07;
                c146356sR = r38;
                if (r38 != 0) {
                    c150226z0.A00 = r38;
                    ?? r015 = ((AbstractC22421AlL) c140636i014).A0a;
                    c146766t7 = r015;
                    if (r015 != 0) {
                        c150226z0.A01 = r015;
                        return new InterfaceC164527mK(c150226z0) { // from class: X.6z1
                            public HashSet A00;
                            public boolean A01;
                            public final FbUserSession A02;
                            public final ThreadKey A03;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey4 = c150226z0.A01;
                                ThreadKey threadKey5 = threadKey4;
                                if (threadKey4 != null) {
                                    this.A03 = threadKey4;
                                    FbUserSession fbUserSession6 = c150226z0.A00;
                                    threadKey5 = fbUserSession6;
                                    if (fbUserSession6 != 0) {
                                        this.A02 = fbUserSession6;
                                        this.A00 = null;
                                        return;
                                    }
                                }
                                Preconditions.checkNotNull(threadKey5);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(ComposerBlockImpressionEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "SafetyInterventionComposerBlockImpressionHandlerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof ComposerBlockImpressionEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    ComposerBlockImpressionEvent composerBlockImpressionEvent = (ComposerBlockImpressionEvent) composerEvent;
                                    FbUserSession fbUserSession6 = this.A02;
                                    ThreadKey threadKey4 = this.A03;
                                    C24750yX.A0G(c137236bs, 0);
                                    C18Q.A0W(composerBlockImpressionEvent, fbUserSession6, threadKey4);
                                    if (composerBlockImpressionEvent.A00 == 18) {
                                        Long l = composerBlockImpressionEvent.A03;
                                        C7JV c7jv = (C7JV) composerBlockImpressionEvent.A02.A00(C7JV.A06);
                                        if (l == null || c7jv == null) {
                                            return;
                                        }
                                        AbstractC272018e.A05(66609);
                                        C166577qU c166577qU = new C166577qU(fbUserSession6, c137236bs.A00);
                                        String str = c7jv.A04;
                                        long jLongValue = l.longValue();
                                        String str2 = composerBlockImpressionEvent.A05;
                                        c166577qU.A00(EnumC32507FNb.A01, new C186298pl(jLongValue, str2 != null ? C18O.A0c(str2) : null, 4), c7jv.A02, str, c7jv.A03, c7jv.A05, C5OR.A00(threadKey4), c7jv.A00, c7jv.A01);
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(c146766t7);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 20:
                C150246z2 c150246z2 = (C150246z2) obj;
                C140636i0 c140636i015 = (C140636i0) this.A00;
                ImmutableSet immutableSet18 = AbstractC22421AlL.A1Z;
                ?? r39 = c140636i015.A07;
                c146356sR = r39;
                if (r39 != 0) {
                    c150246z2.A00 = r39;
                    ?? r016 = ((AbstractC22421AlL) c140636i015).A0a;
                    c146766t7 = r016;
                    if (r016 != 0) {
                        c150246z2.A01 = r016;
                        return new C150256z3(c150246z2);
                    }
                    Preconditions.checkNotNull(c146766t7);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 21:
                C150266z4 c150266z4 = (C150266z4) obj;
                C140636i0 c140636i016 = (C140636i0) this.A00;
                ImmutableSet immutableSet19 = AbstractC22421AlL.A1Z;
                ?? r310 = c140636i016.A07;
                c146356sR = r310;
                if (r310 != 0) {
                    c150266z4.A02 = r310;
                    ?? r42 = c140636i016.A05;
                    fbUserSession = r42;
                    if (r42 != 0) {
                        c150266z4.A00 = r42;
                        ?? r017 = c140636i016.A06;
                        interfaceC90084Ig = r017;
                        if (r017 != 0) {
                            c150266z4.A01 = r017;
                            ?? r018 = ((AbstractC22421AlL) c140636i016).A0a;
                            c146766t7 = r018;
                            if (r018 != 0) {
                                c150266z4.A03 = r018;
                                return new C150276z5(c150266z4);
                            }
                            Preconditions.checkNotNull(c146766t7);
                            throw C0RU.createAndThrow();
                        }
                        Preconditions.checkNotNull(interfaceC90084Ig);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 22:
                final C1727384v c1727384v = (C1727384v) obj;
                C140636i0 c140636i017 = (C140636i0) this.A00;
                ImmutableSet immutableSet20 = AbstractC22421AlL.A1Z;
                ?? r019 = c140636i017.A02;
                c146766t7 = r019;
                if (r019 != 0) {
                    c1727384v.A00 = r019;
                    return new InterfaceC164527mK(c1727384v) { // from class: X.84w
                        public HashSet A00;
                        public boolean A01;
                        public final Context A02;

                        {
                            Context context = c1727384v.A00;
                            if (context == null) {
                                Preconditions.checkNotNull(context);
                                throw C0RU.createAndThrow();
                            }
                            this.A02 = context;
                            this.A00 = null;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(C1513672j.class, C1513872m.class, C1720281c.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "MediaSendSurveyPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                            C8tS c8tS;
                            if (composerEvent instanceof C1513872m) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                C1513872m c1513872m = (C1513872m) composerEvent;
                                C24750yX.A0G(c1513872m, 0);
                                String str = c1513872m.A06;
                                int i2 = ((PerformanceLoggingEvent) c1513872m).A00;
                                if (!C24750yX.areEqual(str, "image") || c1513872m.A01 != 1) {
                                    return;
                                }
                                c8tS = new C8tS(c1513872m.A08 ? "553393241084511" : "1138735787779683", i2, ((C0Js) C272118f.A01(65750)).now());
                            } else {
                                if (composerEvent instanceof C1513672j) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    C1513672j c1513672j = (C1513672j) composerEvent;
                                    C24750yX.A0G(c1513672j, 0);
                                    C8tS c8tS2 = C86D.A00;
                                    if (c8tS2 != null) {
                                        Iterator it = c1513672j.A00.iterator();
                                        while (it.hasNext()) {
                                            if (c8tS2.A04 == C18P.A08(it) && c8tS2.A02 == -1) {
                                                c8tS2.A02 = ((C0Js) C272118f.A01(65750)).now() - c8tS2.A05;
                                            }
                                        }
                                    }
                                    c1513672j.A00.size();
                                    return;
                                }
                                if (!(composerEvent instanceof C1720281c)) {
                                    return;
                                }
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                Context context = this.A02;
                                C1720281c c1720281c = (C1720281c) composerEvent;
                                boolean zA0U = C24750yX.A0U(context, c1720281c);
                                int i3 = ((PerformanceLoggingEvent) c1720281c).A00;
                                C8tS c8tS3 = C86D.A00;
                                if (c8tS3 == null || c8tS3.A04 != i3) {
                                    return;
                                }
                                InterfaceC164647mX interfaceC164647mX = c1720281c.A00;
                                if (interfaceC164647mX instanceof C5WZ) {
                                    Photo photoA03 = AbstractC187088rA.A03(interfaceC164647mX, zA0U ? 1 : 0);
                                    c8tS3.A01 = photoA03.A02;
                                    c8tS3.A00 = photoA03.A01;
                                }
                                c8tS3.A03 = ((C0Js) C272118f.A01(65750)).now() - c8tS3.A05;
                                C21L c21l = (C21L) C272118f.A01(65995);
                                HashMap mapA03 = C05A.A03(C18N.A17("lss", String.valueOf(c8tS3.A02)), C18N.A17("s2s", String.valueOf(c8tS3.A03)), C18N.A17("instanceKey", String.valueOf(c8tS3.A04)), C18N.A17("widthPx", String.valueOf(c8tS3.A01)), C18N.A17("heightPx", String.valueOf(c8tS3.A00)));
                                C32650FTk c32650FTk = new C32650FTk();
                                c32650FTk.A00 = mapA03;
                                c21l.A03(context, c32650FTk, c8tS3.A06);
                                c8tS = null;
                            }
                            C86D.A00 = c8tS;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                            if (z || this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(c146766t7);
                throw C0RU.createAndThrow();
            case 23:
                C150286z6 c150286z6 = (C150286z6) obj;
                C140636i0 c140636i018 = (C140636i0) this.A00;
                ImmutableSet immutableSet21 = AbstractC22421AlL.A1Z;
                ?? r311 = c140636i018.A07;
                c146356sR = r311;
                if (r311 != 0) {
                    c150286z6.A02 = r311;
                    ?? r43 = c140636i018.A05;
                    fbUserSession = r43;
                    if (r43 != 0) {
                        c150286z6.A00 = r43;
                        ?? r020 = c140636i018.A06;
                        interfaceC90084Ig = r020;
                        if (r020 != 0) {
                            c150286z6.A01 = r020;
                            ?? r021 = ((AbstractC22421AlL) c140636i018).A0a;
                            c146766t7 = r021;
                            if (r021 != 0) {
                                c150286z6.A03 = r021;
                                return new C150296z7(c150286z6);
                            }
                            Preconditions.checkNotNull(c146766t7);
                            throw C0RU.createAndThrow();
                        }
                        Preconditions.checkNotNull(interfaceC90084Ig);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 24:
                C150306z8 c150306z8 = (C150306z8) obj;
                C140636i0 c140636i019 = (C140636i0) this.A00;
                ImmutableSet immutableSet22 = AbstractC22421AlL.A1Z;
                ?? r312 = c140636i019.A06;
                c146356sR = r312;
                if (r312 != 0) {
                    c150306z8.A00 = r312;
                    ?? r022 = ((AbstractC22421AlL) c140636i019).A0a;
                    interfaceC90084Ig = r022;
                    if (r022 != 0) {
                        c150306z8.A01 = r022;
                        return new C150316z9(c150306z8);
                    }
                    Preconditions.checkNotNull(interfaceC90084Ig);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 25:
                C150326zA c150326zA = (C150326zA) obj;
                C140636i0 c140636i020 = (C140636i0) this.A00;
                ImmutableSet immutableSet23 = AbstractC22421AlL.A1Z;
                ?? r313 = c140636i020.A07;
                c146356sR = r313;
                if (r313 != 0) {
                    c150326zA.A01 = r313;
                    ?? r44 = c140636i020.A06;
                    fbUserSession = r44;
                    if (r44 != 0) {
                        c150326zA.A00 = r44;
                        ?? r023 = ((AbstractC22421AlL) c140636i020).A0a;
                        interfaceC90084Ig = r023;
                        if (r023 != 0) {
                            c150326zA.A02 = r023;
                            return new C150336zB(c150326zA);
                        }
                        Preconditions.checkNotNull(interfaceC90084Ig);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 26:
                C150346zC c150346zC = (C150346zC) obj;
                C140636i0 c140636i021 = (C140636i0) this.A00;
                ImmutableSet immutableSet24 = AbstractC22421AlL.A1Z;
                ?? r314 = c140636i021.A07;
                c146356sR = r314;
                if (r314 != 0) {
                    c150346zC.A01 = r314;
                    ?? r45 = c140636i021.A06;
                    fbUserSession = r45;
                    if (r45 != 0) {
                        c150346zC.A00 = r45;
                        ?? r024 = ((AbstractC22421AlL) c140636i021).A0a;
                        interfaceC90084Ig = r024;
                        if (r024 != 0) {
                            c150346zC.A02 = r024;
                            return new C150356zD(c150346zC);
                        }
                        Preconditions.checkNotNull(interfaceC90084Ig);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 27:
                final C150366zE c150366zE = (C150366zE) obj;
                C140636i0 c140636i022 = (C140636i0) this.A00;
                ImmutableSet immutableSet25 = AbstractC22421AlL.A1Z;
                ?? r315 = c140636i022.A07;
                c146356sR = r315;
                if (r315 != 0) {
                    c150366zE.A01 = r315;
                    ?? r46 = c140636i022.A06;
                    fbUserSession = r46;
                    if (r46 != 0) {
                        c150366zE.A00 = r46;
                        ?? r025 = ((AbstractC22421AlL) c140636i022).A0a;
                        interfaceC90084Ig = r025;
                        if (r025 != 0) {
                            c150366zE.A02 = r025;
                            return new InterfaceC164527mK(c150366zE) { // from class: X.6zF
                                public HashSet A00;
                                public boolean A01;
                                public final C0X0 A02;
                                public final FbUserSession A03;
                                public final ThreadKey A04;
                                public final C146906tL A05 = new C146906tL();

                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    ThreadKey threadKey4 = c150366zE.A02;
                                    ThreadKey threadKey5 = threadKey4;
                                    if (threadKey4 != null) {
                                        this.A04 = threadKey4;
                                        C0X0 c0x0 = c150366zE.A00;
                                        threadKey5 = c0x0;
                                        if (c0x0 != 0) {
                                            this.A02 = c0x0;
                                            FbUserSession fbUserSession6 = c150366zE.A01;
                                            threadKey5 = fbUserSession6;
                                            if (fbUserSession6 != 0) {
                                                this.A03 = fbUserSession6;
                                                this.A00 = null;
                                                return;
                                            }
                                        }
                                    }
                                    Preconditions.checkNotNull(threadKey5);
                                    throw C0RU.createAndThrow();
                                }

                                @Override // p000X.InterfaceC164527mK
                                public /* bridge */ /* synthetic */ Set Aqu() {
                                    HashSet hashSet = this.A00;
                                    if (hashSet != null) {
                                        return hashSet;
                                    }
                                    HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, CtaClickEvent.class));
                                    this.A00 = hashSet2;
                                    return hashSet2;
                                }

                                @Override // p000X.InterfaceC164527mK
                                public String BKa() {
                                    return "FriendRequestHandlerPlugin";
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                    ImmutableList immutableList;
                                    C5W0 c5w0;
                                    if (composerEvent instanceof DataSourceComposerEvent) {
                                        Object obj2 = ((DataSourceComposerEvent) composerEvent).A00;
                                        if (obj2 instanceof C60X) {
                                            if (!this.A01) {
                                                this.A01 = true;
                                            }
                                            C146906tL c146906tL = this.A05;
                                            C24750yX.A0G(obj2, 0);
                                            C24750yX.A0G(c146906tL, 1);
                                            c146906tL.A00 = obj2;
                                            return;
                                        }
                                    }
                                    if (composerEvent instanceof CtaClickEvent) {
                                        if (!this.A01) {
                                            this.A01 = true;
                                        }
                                        CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
                                        C0X0 c0x0 = this.A02;
                                        C60X c60x = (C60X) this.A05.A00;
                                        ThreadKey threadKey4 = this.A04;
                                        FbUserSession fbUserSession6 = this.A03;
                                        C24750yX.A0G(c137236bs, 0);
                                        C24750yX.A0G(ctaClickEvent, 1);
                                        C24750yX.A0G(c0x0, 2);
                                        C18P.A1K(threadKey4, fbUserSession6);
                                        if (c60x == null || (immutableList = c60x.A04) == null || (c5w0 = (C5W0) AbstractC12100Xa.A0V(immutableList)) == null) {
                                            return;
                                        }
                                        String str = c5w0.A06;
                                        C24750yX.A0C(str);
                                        Long lA0g = AbstractC18180ln.A0g(str);
                                        if (lA0g != null) {
                                            long jLongValue = lA0g.longValue();
                                            int iOrdinal = InterfaceC1519178w.A00(ctaClickEvent).ordinal();
                                            if (iOrdinal == 71) {
                                                DAU.A01(c137236bs.A00, fbUserSession6, new C21210ACr(threadKey4, 2, jLongValue), (DAU) AbstractC272018e.A05(82533), jLongValue);
                                                return;
                                            }
                                            if (iOrdinal == 72) {
                                                DAU.A00(c137236bs.A00, c0x0, fbUserSession6, new C21210ACr(threadKey4, 0, jLongValue), (DAU) AbstractC272018e.A05(82533), jLongValue);
                                            } else if (iOrdinal == 73) {
                                                AbstractC272018e.A05(82533);
                                                DAU.A02(c0x0, fbUserSession6, new C21210ACr(threadKey4, 1, jLongValue), Pj5.A03.toString(), jLongValue);
                                            }
                                        }
                                    }
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                    if (z || this.A01) {
                                        return;
                                    }
                                    this.A01 = true;
                                }
                            };
                        }
                        Preconditions.checkNotNull(interfaceC90084Ig);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 28:
                final C150386zG c150386zG = (C150386zG) obj;
                C140636i0 c140636i023 = (C140636i0) this.A00;
                ImmutableSet immutableSet26 = AbstractC22421AlL.A1Z;
                ?? r316 = c140636i023.A06;
                c146356sR = r316;
                if (r316 != 0) {
                    c150386zG.A00 = r316;
                    ?? r026 = ((AbstractC22421AlL) c140636i023).A0a;
                    interfaceC90084Ig = r026;
                    if (r026 != 0) {
                        c150386zG.A01 = r026;
                        return new InterfaceC164527mK(c150386zG) { // from class: X.6zH
                            public HashSet A00;
                            public boolean A01;
                            public final C0X0 A02;
                            public final ThreadKey A03;
                            public final C146906tL A04 = new C146906tL();

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey4 = c150386zG.A01;
                                ThreadKey threadKey5 = threadKey4;
                                if (threadKey4 != null) {
                                    this.A03 = threadKey4;
                                    C0X0 c0x0 = c150386zG.A00;
                                    threadKey5 = c0x0;
                                    if (c0x0 != 0) {
                                        this.A02 = c0x0;
                                        this.A00 = null;
                                        return;
                                    }
                                }
                                Preconditions.checkNotNull(threadKey5);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, CtaClickEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "DualThreadCutoverLearnMoreHandlerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                String str;
                                if (composerEvent instanceof DataSourceComposerEvent) {
                                    Object obj2 = ((DataSourceComposerEvent) composerEvent).A00;
                                    if (obj2 instanceof C60X) {
                                        if (!this.A01) {
                                            this.A01 = true;
                                        }
                                        C146906tL c146906tL = this.A04;
                                        C24750yX.A0G(obj2, 0);
                                        C24750yX.A0G(c146906tL, 1);
                                        c146906tL.A00 = obj2;
                                        return;
                                    }
                                }
                                if (composerEvent instanceof CtaClickEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
                                    C0X0 c0x0 = this.A02;
                                    ThreadKey threadKey4 = this.A03;
                                    C60X c60x = (C60X) this.A04.A00;
                                    C18Q.A0J(1, ctaClickEvent, c0x0, threadKey4, c60x);
                                    if (InterfaceC1519178w.A00(ctaClickEvent) == C6FS.A17 && ThreadKey.A0q(threadKey4)) {
                                        ImmutableList immutableList = c60x.A04;
                                        C24750yX.A0C(immutableList);
                                        C5W0 c5w0 = (C5W0) AbstractC12100Xa.A0Z(immutableList);
                                        if (c5w0 != null) {
                                            str = c5w0.A0A;
                                            if (str == null) {
                                                str = c5w0.A07;
                                            }
                                        } else {
                                            str = null;
                                        }
                                        DualThreadCutoverInterstitialBottomSheetFragment dualThreadCutoverInterstitialBottomSheetFragment = new DualThreadCutoverInterstitialBottomSheetFragment();
                                        dualThreadCutoverInterstitialBottomSheetFragment.A00 = str;
                                        dualThreadCutoverInterstitialBottomSheetFragment.A0x(c0x0, "DualThreadCutoverLearnMoreHandler");
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(interfaceC90084Ig);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 29:
                final C150416zJ c150416zJ = (C150416zJ) obj;
                C140636i0 c140636i024 = (C140636i0) this.A00;
                ImmutableSet immutableSet27 = AbstractC22421AlL.A1Z;
                ?? r317 = c140636i024.A07;
                c146356sR = r317;
                if (r317 != 0) {
                    c150416zJ.A00 = r317;
                    ?? r027 = ((AbstractC22421AlL) c140636i024).A0a;
                    interfaceC90084Ig = r027;
                    if (r027 != 0) {
                        c150416zJ.A01 = r027;
                        return new InterfaceC164527mK(c150416zJ) { // from class: X.6zK
                            public HashSet A00;
                            public boolean A01;
                            public final FbUserSession A02;
                            public final ThreadKey A03;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey4 = c150416zJ.A01;
                                ThreadKey threadKey5 = threadKey4;
                                if (threadKey4 != null) {
                                    this.A03 = threadKey4;
                                    FbUserSession fbUserSession6 = c150416zJ.A00;
                                    threadKey5 = fbUserSession6;
                                    if (fbUserSession6 != 0) {
                                        this.A02 = fbUserSession6;
                                        this.A00 = null;
                                        return;
                                    }
                                }
                                Preconditions.checkNotNull(threadKey5);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(CtaClickEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "InviteModelLearnMoreHandlerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof CtaClickEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
                                    FbUserSession fbUserSession6 = this.A02;
                                    ThreadKey threadKey4 = this.A03;
                                    C24750yX.A0G(c137236bs, 0);
                                    C18Q.A0W(ctaClickEvent, fbUserSession6, threadKey4);
                                    if (InterfaceC1519178w.A00(ctaClickEvent) == C6FS.A1A && threadKey4.A1F()) {
                                        ((C187228rQ) AbstractC272018e.A05(66261)).A03(c137236bs.A00, AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/2258699540867663/?helpref=uf_share&ref=learn_more"), fbUserSession6, threadKey4, EnumC93794aH.A0i, null, null);
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(interfaceC90084Ig);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 30:
                final C150436zL c150436zL = (C150436zL) obj;
                C140636i0 c140636i025 = (C140636i0) this.A00;
                ImmutableSet immutableSet28 = AbstractC22421AlL.A1Z;
                ?? r318 = c140636i025.A07;
                c146356sR = r318;
                if (r318 != 0) {
                    c150436zL.A00 = r318;
                    ?? r028 = ((AbstractC22421AlL) c140636i025).A0a;
                    interfaceC90084Ig = r028;
                    if (r028 != 0) {
                        c150436zL.A01 = r028;
                        return new InterfaceC164527mK(c150436zL) { // from class: X.6zN
                            public HashSet A00;
                            public boolean A01;
                            public final FbUserSession A02;
                            public final ThreadKey A03;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey4 = c150436zL.A01;
                                ThreadKey threadKey5 = threadKey4;
                                if (threadKey4 != null) {
                                    this.A03 = threadKey4;
                                    FbUserSession fbUserSession6 = c150436zL.A00;
                                    threadKey5 = fbUserSession6;
                                    if (fbUserSession6 != 0) {
                                        this.A02 = fbUserSession6;
                                        this.A00 = null;
                                        return;
                                    }
                                }
                                Preconditions.checkNotNull(threadKey5);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(CtaClickEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "FaceRecLearnMoreHandlerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof CtaClickEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
                                    FbUserSession fbUserSession6 = this.A02;
                                    ThreadKey threadKey4 = this.A03;
                                    C24750yX.A0G(c137236bs, 0);
                                    C24750yX.A0G(ctaClickEvent, 1);
                                    C18O.A1L(fbUserSession6, 2, threadKey4);
                                    int iOrdinal = InterfaceC1519178w.A00(ctaClickEvent).ordinal();
                                    if (iOrdinal == 36) {
                                        AbstractC272018e.A05(68345);
                                        ((C209249xD) AbstractC272018e.A05(69346)).A01(C9ZZ.LEARN_MORE_BUTTON_CLICK);
                                        ((C187228rQ) AbstractC272018e.A05(66261)).A03(c137236bs.A00, AbstractC93734aB.A0G(C18O.A0k(C1CO.A08(), 36888937236006723L)), fbUserSession6, threadKey4, EnumC93794aH.A0i, null, null);
                                        return;
                                    }
                                    if (iOrdinal == 37) {
                                        ((C209249xD) AbstractC272018e.A05(69346)).A01(C9ZZ.CONTINUE_BUTTON_CLICK);
                                        AbstractC272018e.A05(68346);
                                        C9z5.A00(fbUserSession6, c137236bs.A00);
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(interfaceC90084Ig);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 31:
                C26951CmF c26951CmF = (C26951CmF) obj;
                C140636i0 c140636i026 = (C140636i0) this.A00;
                ImmutableSet immutableSet29 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession6 = c140636i026.A07;
                Preconditions.checkNotNull(fbUserSession6);
                c26951CmF.A00 = fbUserSession6;
                return new C150466zO(c26951CmF);
            case 32:
                final C150476zP c150476zP = (C150476zP) obj;
                C140636i0 c140636i027 = (C140636i0) this.A00;
                ImmutableSet immutableSet30 = AbstractC22421AlL.A1Z;
                ?? r319 = c140636i027.A07;
                c146356sR = r319;
                if (r319 != 0) {
                    c150476zP.A01 = r319;
                    ?? r47 = c140636i027.A06;
                    fbUserSession = r47;
                    if (r47 != 0) {
                        c150476zP.A00 = r47;
                        ?? r029 = ((AbstractC22421AlL) c140636i027).A0a;
                        interfaceC90084Ig = r029;
                        if (r029 != 0) {
                            c150476zP.A02 = r029;
                            return new InterfaceC164527mK(c150476zP) { // from class: X.6zQ
                                public HashSet A00;
                                public boolean A01;
                                public final C0X0 A02;
                                public final FbUserSession A03;
                                public final ThreadKey A04;
                                public final C146906tL A05 = new C146906tL();

                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    ThreadKey threadKey4 = c150476zP.A02;
                                    ThreadKey threadKey5 = threadKey4;
                                    if (threadKey4 != null) {
                                        this.A04 = threadKey4;
                                        C0X0 c0x0 = c150476zP.A00;
                                        threadKey5 = c0x0;
                                        if (c0x0 != 0) {
                                            this.A02 = c0x0;
                                            FbUserSession fbUserSession7 = c150476zP.A01;
                                            threadKey5 = fbUserSession7;
                                            if (fbUserSession7 != 0) {
                                                this.A03 = fbUserSession7;
                                                this.A00 = null;
                                                return;
                                            }
                                        }
                                    }
                                    Preconditions.checkNotNull(threadKey5);
                                    throw C0RU.createAndThrow();
                                }

                                @Override // p000X.InterfaceC164527mK
                                public /* bridge */ /* synthetic */ Set Aqu() {
                                    HashSet hashSet = this.A00;
                                    if (hashSet != null) {
                                        return hashSet;
                                    }
                                    HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, CtaClickEvent.class));
                                    this.A00 = hashSet2;
                                    return hashSet2;
                                }

                                @Override // p000X.InterfaceC164527mK
                                public String BKa() {
                                    return "MarketplaceScamNoticeLearnMoreHandlerPlugin";
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                    Object next;
                                    String str;
                                    if (composerEvent instanceof DataSourceComposerEvent) {
                                        Object obj2 = ((DataSourceComposerEvent) composerEvent).A00;
                                        if (obj2 instanceof C60X) {
                                            if (!this.A01) {
                                                this.A01 = true;
                                            }
                                            C146906tL c146906tL = this.A05;
                                            C24750yX.A0G(obj2, 0);
                                            C24750yX.A0G(c146906tL, 1);
                                            c146906tL.A00 = obj2;
                                            return;
                                        }
                                    }
                                    if (composerEvent instanceof CtaClickEvent) {
                                        if (!this.A01) {
                                            this.A01 = true;
                                        }
                                        CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
                                        ThreadKey threadKey4 = this.A04;
                                        C0X0 c0x0 = this.A02;
                                        FbUserSession fbUserSession7 = this.A03;
                                        C60X c60xA00 = C146906tL.A00(this.A05, c137236bs);
                                        C18Q.A0J(1, ctaClickEvent, threadKey4, c0x0, fbUserSession7);
                                        C24750yX.A0G(c60xA00, 5);
                                        if (InterfaceC1519178w.A00(ctaClickEvent) == C6FS.A1B) {
                                            Context context = c137236bs.A00;
                                            String strA0g = C18O.A0g(threadKey4);
                                            if (strA0g != null) {
                                                Object objA05 = AbstractC272018e.A05(66272);
                                                ImmutableList immutableList = c60xA00.A04;
                                                C24750yX.A0C(immutableList);
                                                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                                                Iterator<E> it = immutableList.iterator();
                                                while (it.hasNext()) {
                                                    arrayListA1R.add(((C5W0) it.next()).A03);
                                                }
                                                Iterator it2 = arrayListA1R.iterator();
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        next = null;
                                                        break;
                                                    }
                                                    next = it2.next();
                                                    if (next != null && !next.equals(objA05)) {
                                                        break;
                                                    }
                                                }
                                                UserKey userKey = (UserKey) next;
                                                if (userKey == null || (str = userKey.f3830id) == null) {
                                                    return;
                                                }
                                                C50962Nh c50962Nh = (C50962Nh) C1C7.A02(null, fbUserSession7, 68548);
                                                Long lValueOf = Long.valueOf(threadKey4.A04);
                                                C51012Nm c51012NmA00 = AbstractC182758it.A00(fbUserSession7, c50962Nh, lValueOf);
                                                if (c51012NmA00 != null) {
                                                    C135256Vv c135256Vv = (C135256Vv) C273418w.A0D(C7W7.A00);
                                                    C21j c21j = c51012NmA00.A04;
                                                    c135256Vv.A01(c21j, lValueOf);
                                                    C44827L7j c44827L7j = (C44827L7j) AbstractC272018e.A05(131714);
                                                    N3I n3i = new N3I(ECE.A00(141));
                                                    n3i.A02("other_user_id", str);
                                                    n3i.A02("thread_id", strA0g);
                                                    n3i.A02(ECE.A00(171), C24750yX.A04(String.valueOf(c21j)));
                                                    c44827L7j.A0A(context, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, n3i.A00(), 75, 75);
                                                }
                                            }
                                        }
                                    }
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                    if (z || this.A01) {
                                        return;
                                    }
                                    this.A01 = true;
                                }
                            };
                        }
                        Preconditions.checkNotNull(interfaceC90084Ig);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                final C150496zR c150496zR = (C150496zR) obj;
                C140636i0 c140636i028 = (C140636i0) this.A00;
                ImmutableSet immutableSet31 = AbstractC22421AlL.A1Z;
                ?? r320 = c140636i028.A07;
                c146356sR = r320;
                if (r320 != 0) {
                    c150496zR.A01 = r320;
                    ?? r48 = c140636i028.A05;
                    fbUserSession = r48;
                    if (r48 != 0) {
                        c150496zR.A00 = r48;
                        ?? r030 = ((AbstractC22421AlL) c140636i028).A0a;
                        interfaceC90084Ig = r030;
                        if (r030 != 0) {
                            c150496zR.A02 = r030;
                            return new InterfaceC164527mK(c150496zR) { // from class: X.6zS
                                public HashSet A00;
                                public boolean A01;
                                public final Fragment A02;
                                public final FbUserSession A03;
                                public final ThreadKey A04;
                                public final C146906tL A05 = new C146906tL();

                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    Fragment fragment = c150496zR.A00;
                                    Fragment fragment2 = fragment;
                                    if (fragment != null) {
                                        this.A02 = fragment;
                                        ThreadKey threadKey4 = c150496zR.A02;
                                        fragment2 = threadKey4;
                                        if (threadKey4 != 0) {
                                            this.A04 = threadKey4;
                                            FbUserSession fbUserSession7 = c150496zR.A01;
                                            fragment2 = fbUserSession7;
                                            if (fbUserSession7 != 0) {
                                                this.A03 = fbUserSession7;
                                                this.A00 = null;
                                                return;
                                            }
                                        }
                                    }
                                    Preconditions.checkNotNull(fragment2);
                                    throw C0RU.createAndThrow();
                                }

                                @Override // p000X.InterfaceC164527mK
                                public /* bridge */ /* synthetic */ Set Aqu() {
                                    HashSet hashSet = this.A00;
                                    if (hashSet != null) {
                                        return hashSet;
                                    }
                                    HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, CtaClickEvent.class));
                                    this.A00 = hashSet2;
                                    return hashSet2;
                                }

                                @Override // p000X.InterfaceC164527mK
                                public String BKa() {
                                    return "ProactiveWarningActionsYouCanTakeHandlerPlugin";
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                    if (composerEvent instanceof DataSourceComposerEvent) {
                                        Object obj2 = ((DataSourceComposerEvent) composerEvent).A00;
                                        if (obj2 instanceof C60X) {
                                            if (!this.A01) {
                                                this.A01 = true;
                                            }
                                            C146906tL c146906tL = this.A05;
                                            C24750yX.A0G(obj2, 0);
                                            C24750yX.A0G(c146906tL, 1);
                                            c146906tL.A00 = obj2;
                                            return;
                                        }
                                    }
                                    if (composerEvent instanceof CtaClickEvent) {
                                        if (!this.A01) {
                                            this.A01 = true;
                                        }
                                        CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
                                        ThreadKey threadKey4 = this.A04;
                                        Fragment fragment = this.A02;
                                        FbUserSession fbUserSession7 = this.A03;
                                        C24750yX.A0G(c137236bs, 0);
                                        C18Q.A0J(1, ctaClickEvent, threadKey4, fragment, fbUserSession7);
                                        if (InterfaceC1519178w.A00(ctaClickEvent) == C6FS.A1f) {
                                            Context context = c137236bs.A00;
                                            ((C142886mD) C273318u.A05(context, 66215)).A05(context, fbUserSession7, (C62082rd) fragment, threadKey4);
                                        }
                                    }
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                    if (z || this.A01) {
                                        return;
                                    }
                                    this.A01 = true;
                                }
                            };
                        }
                        Preconditions.checkNotNull(interfaceC90084Ig);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c146356sR);
                throw C0RU.createAndThrow();
            case 34:
                final C150516zT c150516zT = (C150516zT) obj;
                C140636i0 c140636i029 = (C140636i0) this.A00;
                ImmutableSet immutableSet32 = AbstractC22421AlL.A1Z;
                ?? r321 = c140636i029.A07;
                c146356sR = r321;
                if (r321 != 0) {
                    c150516zT.A00 = r321;
                    ThreadKey threadKey4 = ((AbstractC22421AlL) c140636i029).A0a;
                    if (threadKey4 != null) {
                        c150516zT.A01 = threadKey4;
                        return new InterfaceC164527mK(c150516zT) { // from class: X.6zU
                            public HashSet A00;
                            public boolean A01;
                            public final FbUserSession A02;
                            public final ThreadKey A03;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey5 = c150516zT.A01;
                                ThreadKey threadKey6 = threadKey5;
                                if (threadKey5 != null) {
                                    this.A03 = threadKey5;
                                    FbUserSession fbUserSession7 = c150516zT.A00;
                                    threadKey6 = fbUserSession7;
                                    if (fbUserSession7 != 0) {
                                        this.A02 = fbUserSession7;
                                        this.A00 = null;
                                        return;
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
                                HashSet hashSet2 = new HashSet(Arrays.asList(CtaClickEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "ScamSafetySeeDetailsHandlerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof CtaClickEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
                                    FbUserSession fbUserSession7 = this.A02;
                                    ThreadKey threadKey5 = this.A03;
                                    C24750yX.A0G(c137236bs, 0);
                                    C18Q.A0W(ctaClickEvent, fbUserSession7, threadKey5);
                                    if (InterfaceC1519178w.A00(ctaClickEvent) == C6FS.A1Z) {
                                        C34417GQj c34417GQj = (C34417GQj) C1C7.A02(null, fbUserSession7, 99643);
                                        FOB fob = FOB.SCAM_DETECTED_BANNER;
                                        FbUserSession fbUserSession8 = c34417GQj.A00;
                                        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, ECE.A00(184));
                                        if (c62112rgA00.isSampled()) {
                                            c62112rgA00.A5q(FOA.SEE_DETAILS_CLICK, TraceFieldType.AdhocEventName);
                                            c62112rgA00.A5q(C2KN.A0W, "trigger");
                                            c62112rgA00.A5q(fob, C18M.A00(1199));
                                            c62112rgA00.A7f("on_device_model_name", AbstractC34393GLu.A00(fbUserSession8));
                                            c62112rgA00.A7f("on_device_model_version", AbstractC34393GLu.A01(fbUserSession8));
                                            c62112rgA00.A6X(ECE.A00(33), ThreadKey.A0e(threadKey5) ? Long.valueOf(threadKey5.A02) : null);
                                            c62112rgA00.A6X("thread_id", Long.valueOf(threadKey5.A01));
                                            c62112rgA00.A6X(ECE.A00(715), Long.valueOf(threadKey5.A12() ? 15L : 0L));
                                            c62112rgA00.Beo();
                                        }
                                        C27248CrM c27248CrM = new C27248CrM(fbUserSession7);
                                        long j = threadKey5.A01;
                                        C29694Dwn c29694Dwn = new C29694Dwn(c137236bs);
                                        CB5 cb5 = c27248CrM.A01;
                                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cb5.mMailboxApiHandleMetaProvider.ARm(0);
                                        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                                        if (!interfaceExecutorC879147rARm.CtE(new Rz1(mailboxFutureImpl, cb5, 19, j))) {
                                            mailboxFutureImpl.cancel(false);
                                        }
                                        mailboxFutureImpl.addResultCallback(new C58991TgO(j, c29694Dwn));
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(threadKey4);
                }
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                final C150536zV c150536zV = (C150536zV) obj;
                C140636i0 c140636i030 = (C140636i0) this.A00;
                ImmutableSet immutableSet33 = AbstractC22421AlL.A1Z;
                ?? r322 = c140636i030.A07;
                c146356sR = r322;
                if (r322 != 0) {
                    c150536zV.A00 = r322;
                    ThreadKey threadKey5 = ((AbstractC22421AlL) c140636i030).A0a;
                    if (threadKey5 != null) {
                        c150536zV.A01 = threadKey5;
                        return new InterfaceC164527mK(c150536zV) { // from class: X.6zW
                            public HashSet A00;
                            public boolean A01;
                            public final FbUserSession A02;
                            public final ThreadKey A03;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey6 = c150536zV.A01;
                                ThreadKey threadKey7 = threadKey6;
                                if (threadKey6 != null) {
                                    this.A03 = threadKey6;
                                    FbUserSession fbUserSession7 = c150536zV.A00;
                                    threadKey7 = fbUserSession7;
                                    if (fbUserSession7 != 0) {
                                        this.A02 = fbUserSession7;
                                        this.A00 = null;
                                        return;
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
                                HashSet hashSet2 = new HashSet(Arrays.asList(CtaClickEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "GetStartedButtonComposerHandlerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof CtaClickEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
                                    ThreadKey threadKey6 = this.A03;
                                    FbUserSession fbUserSession7 = this.A02;
                                    C24750yX.A0G(c137236bs, 0);
                                    C18Q.A0W(ctaClickEvent, threadKey6, fbUserSession7);
                                    if (InterfaceC1519178w.A00(ctaClickEvent) == C6FS.A0v) {
                                        AbstractC272018e.A05(83117);
                                        D36.A00(fbUserSession7, AbstractC93734aB.A15(threadKey6));
                                        C113905Vz c113905Vz = new C113905Vz();
                                        c113905Vz.A02 = c137236bs.A00.getString(2132023231);
                                        AbstractC167517se.A02(c137236bs, AbstractC1519979g.A00(c113905Vz, AbstractC147366u7.A00(C0RG.A0D), null));
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(threadKey5);
                }
                throw C0RU.createAndThrow();
            case 36:
                final C150556zX c150556zX = (C150556zX) obj;
                C140636i0 c140636i031 = (C140636i0) this.A00;
                ImmutableSet immutableSet34 = AbstractC22421AlL.A1Z;
                ?? r323 = c140636i031.A07;
                c146356sR = r323;
                if (r323 != 0) {
                    c150556zX.A00 = r323;
                    ThreadKey threadKey6 = ((AbstractC22421AlL) c140636i031).A0a;
                    if (threadKey6 != null) {
                        c150556zX.A01 = threadKey6;
                        return new InterfaceC164527mK(c150556zX) { // from class: X.6zY
                            public HashSet A00;
                            public boolean A01;
                            public final FbUserSession A02;
                            public final ThreadKey A03;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey7 = c150556zX.A01;
                                ThreadKey threadKey8 = threadKey7;
                                if (threadKey7 != null) {
                                    this.A03 = threadKey7;
                                    FbUserSession fbUserSession7 = c150556zX.A00;
                                    threadKey8 = fbUserSession7;
                                    if (fbUserSession7 != 0) {
                                        this.A02 = fbUserSession7;
                                        this.A00 = null;
                                        return;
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
                                HashSet hashSet2 = new HashSet(Arrays.asList(CtaClickEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "GamesBotThreadCTAButtonHandlerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof CtaClickEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
                                    ThreadKey threadKey7 = this.A03;
                                    FbUserSession fbUserSession7 = this.A02;
                                    C24750yX.A0G(c137236bs, 0);
                                    C18Q.A0W(ctaClickEvent, threadKey7, fbUserSession7);
                                    if (InterfaceC1519178w.A00(ctaClickEvent) == C6FS.A0t) {
                                        C273418w c273418wA00 = C27791Ba.A00(c137236bs.A00, 101007);
                                        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession7, 67111);
                                        long j = threadKey7.A02;
                                        long jA07 = AbstractC93734aB.A07(System.currentTimeMillis());
                                        C35643Gws c35643Gws = new C35643Gws(2, c137236bs, threadKey7, c273418wA00, mailboxFeature);
                                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c35643Gws);
                                        if (interfaceExecutorC879147rARm.CtE(new C59007Tge(0, j, jA07, mailboxFeature, mailboxFutureImplA06))) {
                                            return;
                                        }
                                        mailboxFutureImplA06.cancel(false);
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(threadKey6);
                }
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                final C150576zZ c150576zZ = (C150576zZ) obj;
                C140636i0 c140636i032 = (C140636i0) this.A00;
                ImmutableSet immutableSet35 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession7 = c140636i032.A07;
                if (fbUserSession7 != null) {
                    c150576zZ.A00 = fbUserSession7;
                    return new InterfaceC164527mK(c150576zZ) { // from class: X.6za
                        public HashSet A00;
                        public boolean A01;
                        public final FbUserSession A02;

                        {
                            FbUserSession fbUserSession8 = c150576zZ.A00;
                            if (fbUserSession8 == null) {
                                Preconditions.checkNotNull(fbUserSession8);
                                throw C0RU.createAndThrow();
                            }
                            this.A02 = fbUserSession8;
                            this.A00 = null;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(CtaClickEvent.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "HorizonBotThreadCTAButtonHandlerPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                            if (composerEvent instanceof CtaClickEvent) {
                                if (!this.A01) {
                                    this.A01 = true;
                                }
                                CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
                                FbUserSession fbUserSession8 = this.A02;
                                AbstractC93764aE.A13(c137236bs, ctaClickEvent, fbUserSession8);
                                if (InterfaceC1519178w.A00(ctaClickEvent) == C6FS.A11) {
                                    ((C27426Cut) C272118f.A01(82259)).A00(CNJ.CLIENT_THREAD_COMPOSER_CLICK);
                                    C45611zV c45611zV = (C45611zV) AbstractC272018e.A05(98361);
                                    Uri.Builder builderBuildUpon = C0C4.A04(C33651cP.A0K).buildUpon();
                                    builderBuildUpon.appendQueryParameter(AbstractC44809L6o.A00(446), "true");
                                    builderBuildUpon.appendQueryParameter("entry_point", "horizon_bot_message_thread");
                                    Integer num = C0RG.A0I;
                                    Context context = c137236bs.A00;
                                    Uri uriBuild = builderBuildUpon.build();
                                    C24750yX.A0C(uriBuild);
                                    c45611zV.A0C(context, uriBuild, null, fbUserSession8, num);
                                }
                            }
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                            if (z || this.A01) {
                                return;
                            }
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(fbUserSession7);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                final C150596zb c150596zb = (C150596zb) obj;
                C140636i0 c140636i033 = (C140636i0) this.A00;
                ImmutableSet immutableSet36 = AbstractC22421AlL.A1Z;
                ?? r324 = c140636i033.A07;
                c146356sR = r324;
                if (r324 != 0) {
                    c150596zb.A00 = r324;
                    ThreadKey threadKey7 = ((AbstractC22421AlL) c140636i033).A0a;
                    if (threadKey7 != null) {
                        c150596zb.A01 = threadKey7;
                        return new InterfaceC164527mK(c150596zb) { // from class: X.6zc
                            public HashSet A00;
                            public boolean A01;
                            public final FbUserSession A02;
                            public final ThreadKey A03;
                            public final C146906tL A04 = new C146906tL();

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey8 = c150596zb.A01;
                                ThreadKey threadKey9 = threadKey8;
                                if (threadKey8 != null) {
                                    this.A03 = threadKey8;
                                    FbUserSession fbUserSession8 = c150596zb.A00;
                                    threadKey9 = fbUserSession8;
                                    if (fbUserSession8 != 0) {
                                        this.A02 = fbUserSession8;
                                        this.A00 = null;
                                        return;
                                    }
                                }
                                Preconditions.checkNotNull(threadKey9);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, CtaClickEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "GoToE2eeThreadHandlerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                String str;
                                UserKey userKeyA0a;
                                if (composerEvent instanceof DataSourceComposerEvent) {
                                    Object obj2 = ((DataSourceComposerEvent) composerEvent).A00;
                                    if (obj2 instanceof C60X) {
                                        if (!this.A01) {
                                            this.A01 = true;
                                        }
                                        C146906tL c146906tL = this.A04;
                                        C24750yX.A0G(obj2, 0);
                                        C24750yX.A0G(c146906tL, 1);
                                        c146906tL.A00 = obj2;
                                        return;
                                    }
                                }
                                if (composerEvent instanceof CtaClickEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
                                    ThreadKey threadKey8 = this.A03;
                                    FbUserSession fbUserSession8 = this.A02;
                                    C60X c60xA00 = C146906tL.A00(this.A04, c137236bs);
                                    C18Q.A0J(1, ctaClickEvent, threadKey8, fbUserSession8, c60xA00);
                                    if (InterfaceC1519178w.A00(ctaClickEvent) == C6FS.A25 && ThreadKey.A0q(threadKey8)) {
                                        ImmutableList immutableList = c60xA00.A04;
                                        C24750yX.A0C(immutableList);
                                        C5W0 c5w0 = (C5W0) AbstractC12100Xa.A0Z(immutableList);
                                        if (c5w0 != null) {
                                            userKeyA0a = c5w0.A03;
                                            if (userKeyA0a == null) {
                                                str = c5w0.A06;
                                            }
                                            Context context = c137236bs.A00;
                                            C2BR c2br = (C2BR) C273318u.A05(context, 66826);
                                            C24750yX.A0F(userKeyA0a);
                                            c2br.A00(context, fbUserSession8, userKeyA0a).A02(new C94A(c137236bs, fbUserSession8, 1));
                                        }
                                        str = ((FbUserSessionImpl) fbUserSession8).A00;
                                        userKeyA0a = C18N.A0a(str);
                                        Context context2 = c137236bs.A00;
                                        C2BR c2br2 = (C2BR) C273318u.A05(context2, 66826);
                                        C24750yX.A0F(userKeyA0a);
                                        c2br2.A00(context2, fbUserSession8, userKeyA0a).A02(new C94A(c137236bs, fbUserSession8, 1));
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(threadKey7);
                }
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                final C150656zh c150656zh = (C150656zh) obj;
                C140636i0 c140636i034 = (C140636i0) this.A00;
                ImmutableSet immutableSet37 = AbstractC22421AlL.A1Z;
                ?? r325 = c140636i034.A07;
                c146356sR = r325;
                if (r325 != 0) {
                    c150656zh.A00 = r325;
                    ThreadKey threadKey8 = ((AbstractC22421AlL) c140636i034).A0a;
                    if (threadKey8 != null) {
                        c150656zh.A01 = threadKey8;
                        return new InterfaceC164527mK(c150656zh) { // from class: X.6zi
                            public HashSet A00;
                            public boolean A01;
                            public final FbUserSession A02;
                            public final ThreadKey A03;
                            public final C146906tL A05 = new C146906tL();
                            public final C146906tL A04 = new C146906tL();

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey9 = c150656zh.A01;
                                ThreadKey threadKey10 = threadKey9;
                                if (threadKey9 != null) {
                                    this.A03 = threadKey9;
                                    FbUserSession fbUserSession8 = c150656zh.A00;
                                    threadKey10 = fbUserSession8;
                                    if (fbUserSession8 != 0) {
                                        this.A02 = fbUserSession8;
                                        this.A00 = null;
                                        return;
                                    }
                                }
                                Preconditions.checkNotNull(threadKey10);
                                throw C0RU.createAndThrow();
                            }

                            private void A00() {
                                if (this.A01) {
                                    return;
                                }
                                C146906tL c146906tL = this.A04;
                                C146906tL c146906tL2 = this.A05;
                                C24750yX.A0G(c146906tL, 0);
                                C24750yX.A0G(c146906tL2, 1);
                                c146906tL.A00 = new AtomicBoolean(false);
                                c146906tL2.A00 = C60V.A00;
                                this.A01 = true;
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
                                return "CustomizeThemeLoggerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                String strA00;
                                HeterogeneousMap heterogeneousMapA00;
                                C73P c73p;
                                if (!(composerEvent instanceof OpenThemeCustomizationEvent)) {
                                    if (composerEvent instanceof DataSourceComposerEvent) {
                                        Object obj2 = ((DataSourceComposerEvent) composerEvent).A00;
                                        if (obj2 instanceof C60X) {
                                            A00();
                                            AtomicBoolean atomicBoolean = (AtomicBoolean) this.A04.A00;
                                            C146906tL c146906tL = this.A05;
                                            C24750yX.A0G(obj2, 0);
                                            C24750yX.A0G(atomicBoolean, 1);
                                            C24750yX.A0G(c146906tL, 2);
                                            if (obj2.equals(C60V.A00) || atomicBoolean.getAndSet(true)) {
                                                return;
                                            }
                                            c146906tL.A00 = obj2;
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                A00();
                                OpenThemeCustomizationEvent openThemeCustomizationEvent = (OpenThemeCustomizationEvent) composerEvent;
                                FbUserSession fbUserSession8 = this.A02;
                                ThreadKey threadKey9 = this.A03;
                                C146906tL c146906tL2 = this.A05;
                                boolean zA0Q = C24750yX.A0Q(0, openThemeCustomizationEvent, fbUserSession8);
                                C24750yX.A0G(threadKey9, 2);
                                C24750yX.A0G(c146906tL2, 3);
                                C60X c60x = (C60X) c146906tL2.A00;
                                boolean z = (c60x == null || (heterogeneousMapA00 = c60x.A00()) == null || (c73p = (C73P) heterogeneousMapA00.A00(C73P.A02)) == null) ? false : c73p.A00;
                                int iIntValue = openThemeCustomizationEvent.A00.intValue();
                                if (iIntValue == 0) {
                                    strA00 = "admin_msg";
                                } else if (iIntValue == zA0Q) {
                                    strA00 = "background";
                                } else if (iIntValue == 2) {
                                    strA00 = "thread_settings";
                                } else {
                                    if (iIntValue != 3) {
                                        throw new C0zg();
                                    }
                                    strA00 = ECE.A00(527);
                                }
                                if (threadKey9.A15()) {
                                    C272118f.A01(82593);
                                    ((C112715Pz) C1C7.A05(fbUserSession8, 66406)).A01(new C35644Gwt(fbUserSession8, threadKey9, strA00, zA0Q ? 1 : 0, z), threadKey9.A01);
                                } else {
                                    C272118f.A01(100075);
                                    GSY.A04(threadKey9, strA00, "chat_colors_picker");
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z) {
                                    return;
                                }
                                A00();
                            }
                        };
                    }
                    Preconditions.checkNotNull(threadKey8);
                }
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                final C146966tR c146966tR = (C146966tR) obj;
                InterfaceC36410HRk interfaceC36410HRkA0X = ((AbstractC22421AlL) this.A00).A0X();
                if (interfaceC36410HRkA0X != null) {
                    c146966tR.A00 = interfaceC36410HRkA0X;
                    return new InterfaceC164527mK(c146966tR) { // from class: X.6tS
                        public HashSet A00;
                        public boolean A01;
                        public final C146906tL A02;
                        public final InterfaceC36410HRk A03;

                        {
                            C146906tL c146906tL = new C146906tL();
                            c146906tL.A00 = false;
                            this.A02 = c146906tL;
                            InterfaceC36410HRk interfaceC36410HRk = c146966tR.A00;
                            if (interfaceC36410HRk == null) {
                                Preconditions.checkNotNull(interfaceC36410HRk);
                                throw C0RU.createAndThrow();
                            }
                            this.A03 = interfaceC36410HRk;
                            this.A00 = null;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A00;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, C1513872m.class));
                            this.A00 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "CutoverSendSpeedLoggingPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                            if (composerEvent instanceof DataSourceComposerEvent) {
                                Object obj2 = ((DataSourceComposerEvent) composerEvent).A00;
                                if (obj2 instanceof C60X) {
                                    if (!this.A01) {
                                        C146906tL c146906tL = this.A02;
                                        C24750yX.A0G(c146906tL, 1);
                                        c146906tL.A00 = false;
                                        this.A01 = true;
                                    }
                                    C60X c60x = (C60X) obj2;
                                    C146906tL c146906tL2 = this.A02;
                                    C24750yX.A0G(c60x, 0);
                                    C24750yX.A0G(c146906tL2, 1);
                                    c146906tL2.A00 = Boolean.valueOf(((C73P) c60x.A00().A01(C73P.A02, C73P.A01)).A00);
                                    return;
                                }
                            }
                            if (composerEvent instanceof C1513872m) {
                                if (!this.A01) {
                                    C146906tL c146906tL3 = this.A02;
                                    C24750yX.A0G(c146906tL3, 1);
                                    c146906tL3.A00 = false;
                                    this.A01 = true;
                                }
                                PerformanceLoggingEvent performanceLoggingEvent = (PerformanceLoggingEvent) composerEvent;
                                InterfaceC36410HRk interfaceC36410HRk = this.A03;
                                C146906tL c146906tL4 = this.A02;
                                C24750yX.A0G(performanceLoggingEvent, 0);
                                C24750yX.A0G(interfaceC36410HRk, 1);
                                C24750yX.A0G(c146906tL4, 2);
                                interfaceC36410HRk.A8U(performanceLoggingEvent.A00, "is_cutover_thread", String.valueOf(c146906tL4.A00));
                            }
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                            if (z || this.A01) {
                                return;
                            }
                            C146906tL c146906tL = this.A02;
                            C24750yX.A0G(c146906tL, 1);
                            c146906tL.A00 = C18N.A0g();
                            this.A01 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(interfaceC36410HRkA0X);
                throw C0RU.createAndThrow();
            case 44:
                final C150676zj c150676zj = (C150676zj) obj;
                C140636i0 c140636i035 = (C140636i0) this.A00;
                ImmutableSet immutableSet38 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession8 = c140636i035.A07;
                if (fbUserSession8 == null) {
                    Preconditions.checkNotNull(fbUserSession8);
                    throw C0RU.createAndThrow();
                }
                c150676zj.A00 = fbUserSession8;
                c150676zj.A01 = ((AbstractC22421AlL) c140636i035).A0a;
                return new InterfaceC164527mK(c150676zj) { // from class: X.6zk
                    public HashSet A00;
                    public boolean A01;
                    public final FbUserSession A02;
                    public final ThreadKey A03;

                    {
                        this.A03 = c150676zj.A01;
                        FbUserSession fbUserSession9 = c150676zj.A00;
                        if (fbUserSession9 == null) {
                            Preconditions.checkNotNull(fbUserSession9);
                            throw C0RU.createAndThrow();
                        }
                        this.A02 = fbUserSession9;
                        this.A00 = null;
                    }

                    @Override // p000X.InterfaceC164527mK
                    public /* bridge */ /* synthetic */ Set Aqu() {
                        HashSet hashSet = this.A00;
                        if (hashSet != null) {
                            return hashSet;
                        }
                        HashSet hashSet2 = new HashSet(Arrays.asList(StartSendUserFlowLoggingEvent.class));
                        this.A00 = hashSet2;
                        return hashSet2;
                    }

                    @Override // p000X.InterfaceC164527mK
                    public String BKa() {
                        return "ArmadilloThreadMagicWordsSendLoggingPlugin";
                    }

                    @Override // p000X.InterfaceC164527mK
                    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                    }

                    @Override // p000X.InterfaceC164527mK
                    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                        if (z || this.A01) {
                            return;
                        }
                        this.A01 = true;
                    }
                };
            case 45:
                final C150696zl c150696zl = (C150696zl) obj;
                C140636i0 c140636i036 = (C140636i0) this.A00;
                ImmutableSet immutableSet39 = AbstractC22421AlL.A1Z;
                ?? r326 = (C21S) AbstractC29061Hl.A06(c140636i036.A07, 66056);
                c146356sR = r326;
                if (r326 != 0) {
                    c150696zl.A01 = r326;
                    ThreadKey threadKey9 = ((AbstractC22421AlL) c140636i036).A0a;
                    if (threadKey9 != null) {
                        c150696zl.A00 = threadKey9;
                        return new InterfaceC164527mK(c150696zl) { // from class: X.6zm
                            public HashSet A00;
                            public boolean A01;
                            public final ThreadKey A02;
                            public final C21S A03;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey10 = c150696zl.A00;
                                ThreadKey threadKey11 = threadKey10;
                                if (threadKey10 != null) {
                                    this.A02 = threadKey10;
                                    C21S c21s = c150696zl.A01;
                                    threadKey11 = c21s;
                                    if (c21s != 0) {
                                        this.A03 = c21s;
                                        this.A00 = null;
                                        return;
                                    }
                                }
                                Preconditions.checkNotNull(threadKey11);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(C1513872m.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "CleanUnusedCachedMailboxDataPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws Throwable {
                                if (composerEvent instanceof C1513872m) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    C21S c21s = this.A03;
                                    ThreadKey threadKey10 = this.A02;
                                    C24750yX.A0G(c137236bs, 0);
                                    C24750yX.A0G(c21s, 1);
                                    C24750yX.A0G(threadKey10, 2);
                                    c21s.A00(c137236bs.A00, threadKey10, false);
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(threadKey9);
                }
                throw C0RU.createAndThrow();
            case 46:
                final C88U c88u = (C88U) obj;
                C140636i0 c140636i037 = (C140636i0) this.A00;
                ImmutableSet immutableSet40 = AbstractC22421AlL.A1Z;
                ?? r327 = c140636i037.A07;
                c146356sR = r327;
                if (r327 != 0) {
                    c88u.A00 = r327;
                    ThreadKey threadKey10 = ((AbstractC22421AlL) c140636i037).A0a;
                    if (threadKey10 != null) {
                        c88u.A01 = threadKey10;
                        return new InterfaceC164527mK(c88u) { // from class: X.88V
                            public HashSet A00;
                            public boolean A01;
                            public final FbUserSession A02;
                            public final ThreadKey A03;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey11 = c88u.A01;
                                ThreadKey threadKey12 = threadKey11;
                                if (threadKey11 != null) {
                                    this.A03 = threadKey11;
                                    FbUserSession fbUserSession9 = c88u.A00;
                                    threadKey12 = fbUserSession9;
                                    if (fbUserSession9 != 0) {
                                        this.A02 = fbUserSession9;
                                        this.A00 = null;
                                        return;
                                    }
                                }
                                Preconditions.checkNotNull(threadKey12);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(ActivatePollCreation.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "PollsComposerEntrypointPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof ActivatePollCreation) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    ThreadKey threadKey11 = this.A03;
                                    FbUserSession fbUserSession9 = this.A02;
                                    ActivatePollCreation activatePollCreation = (ActivatePollCreation) composerEvent;
                                    C24750yX.A0G(c137236bs, 0);
                                    C18Q.A0W(threadKey11, fbUserSession9, activatePollCreation);
                                    C271918d c271918dA00 = C271918d.A00(68088);
                                    if (threadKey11.A11()) {
                                        C8Ya c8Ya = (C8Ya) c271918dA00.get();
                                        C4A5 c4a5A03 = C1CO.A03();
                                        if (!c8Ya.A00() || !C18N.A1X(c4a5A03, 72341925167898539L)) {
                                            return;
                                        }
                                    }
                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_1lc_feature_open");
                                    if (c62112rgA0A.isSampled()) {
                                        C152787Cp c152787Cp = new C152787Cp();
                                        AbstractC93764aE.A0r(c152787Cp, threadKey11);
                                        AbstractC93754aD.A18(C72M.A0C, c152787Cp, c62112rgA0A);
                                        c62112rgA0A.Beo();
                                    }
                                    EnumC198449Za enumC198449Za = EnumC198449Za.POLL_COMPOSER_ENTRY_POINT;
                                    String str = activatePollCreation.A00;
                                    String str2 = str != null ? str : null;
                                    List list2 = activatePollCreation.A01;
                                    AbstractC167517se.A02(c137236bs, new ActivateExtension(GPQ.A01(threadKey11, new PollingInputParams(enumC198449Za, threadKey11, list2 != null ? ImmutableList.copyOf((Collection) list2) : null, null, str2, false))));
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(threadKey10);
                }
                throw C0RU.createAndThrow();
        }
    }
}
