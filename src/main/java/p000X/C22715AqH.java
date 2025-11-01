package p000X;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.webkit.URLUtil;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.aibot.actiondrawer.listener.SendToMetaAiActionDrawerListener;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.common.bitmaps.BitmapExtKt;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.inspiration.appswitch.MontageInspirationAppSwitchLauncherImpl;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.messaging.quickpromotion.plugins.quickpromotionbottomsheet.threadviewbottomsheet.ThreadviewBottomSheetImplementation;
import com.facebook.messaging.rtc.rpstore.threadinfo.ThreadInfoMiddlewareV2;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quickpromotion.bottomsheet.QPBottomSheet;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.wearable.applinks.AppLinkLinkAddress;
import com.facebook.wearable.applinks.AppLinkLinkInfoRequest;
import com.facebook.wearable.applinks.AppLinkLinkInfoResponse;
import com.facebook.wearable.applinks.IAppLinkLinkInfoResponseCallback;
import com.facebook.wearable.applinks.IAppLinkServiceV2$Stub$Proxy;
import com.facebook.xapp.messaging.aibot.initparams.AudioPromptMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.util.concurrent.ListenableFuture;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC12100Xa;
import p000X.AbstractC18130li;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C40354JAx;
import p000X.C52859Puf;
import p000X.EnumC52270Pjc;
import p000X.Pg1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AqH */
/* loaded from: classes6.dex */
public final class C22715AqH extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1008$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22715AqH(C22645Ap7 c22645Ap7, EnumC25881CIb enumC25881CIb, C27482Cvr c27482Cvr, File file, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1008$t = 3;
        this.A05 = enumC25881CIb;
        this.A06 = c22645Ap7;
        this.A04 = c27482Cvr;
        this.A01 = file;
    }

    public static Object A00(Object obj, C22715AqH c22715AqH) {
        C22645Ap7 c22645Ap7;
        Object obj2;
        String str;
        String strA0Z;
        File file;
        C0AY c0ay = C0AY.A02;
        int i = c22715AqH.A00;
        if (i == 0) {
            C0AX.A01(obj);
            int iOrdinal = ((EnumC25881CIb) c22715AqH.A05).ordinal();
            if (iOrdinal == 0) {
                c22645Ap7 = (C22645Ap7) c22715AqH.A06;
                obj2 = c22645Ap7.A03;
                str = "_thumb";
            } else {
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
                c22645Ap7 = (C22645Ap7) c22715AqH.A06;
                obj2 = c22645Ap7.A02;
                str = "_img";
            }
            String strA00 = C27482Cvr.A00(c22645Ap7);
            strA0Z = AbstractC10760Rg.A0Z(C18O.A0j("_", AbstractC165617oR.A0y(C27482Cvr.A00(c22645Ap7), c22645Ap7.A0F), null), str);
            C273418w.A0G(((C27482Cvr) c22715AqH.A04).A00);
            File file2 = (File) c22715AqH.A01;
            C24750yX.A0G(file2, 0);
            C24750yX.A0G(strA0Z, 1);
            file = new File(file2, strA0Z);
            if (!file.exists()) {
                file = null;
            }
            if (file == null) {
                C273418w.A0G(((C27482Cvr) c22715AqH.A04).A00);
                File file3 = (File) c22715AqH.A01;
                C24750yX.A0G(file3, 0);
                C24750yX.A0G(strA00, 1);
                File[] fileArrListFiles = file3.listFiles(new C28563Dcr(strA00, 0));
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                for (File file4 : fileArrListFiles) {
                    try {
                        file4.delete();
                    } catch (SecurityException unused) {
                    }
                }
                Object objA0D = C273418w.A0D(((C27482Cvr) c22715AqH.A04).A01);
                c22715AqH.A02 = obj2;
                c22715AqH.A03 = strA0Z;
                c22715AqH.A00 = 1;
                obj = URLUtil.isNetworkUrl(obj2.toString()) ? AbstractC42681u7.A00(c22715AqH, AbstractC22353AkE.A14(), new C22390Akq(obj2, objA0D, null, 2)) : null;
                if (obj == c0ay) {
                    return c0ay;
                }
            }
            Uri uriFromFile = Uri.fromFile(file);
            C24750yX.A0C(uriFromFile);
            return uriFromFile;
        }
        if (i != 1) {
            throw AnonymousClass001.A0N();
        }
        strA0Z = (String) c22715AqH.A03;
        obj2 = c22715AqH.A02;
        C0AX.A01(obj);
        Uri uri = (Uri) obj;
        if (uri == null) {
            return obj2;
        }
        C273418w.A0G(((C27482Cvr) c22715AqH.A04).A00);
        File file5 = (File) c22715AqH.A01;
        C24750yX.A0H(file5, 0, strA0Z);
        String path = uri.getPath();
        file = null;
        if (path != null) {
            File fileA0G = AnonymousClass001.A0G(path);
            File file6 = new File(file5, strA0Z);
            try {
                AbstractC265215m.A04(fileA0G, file6, true);
                file = file6;
            } catch (IOException e) {
                C18960nH.A0I("AvatarArtifactCache", "Failing saving in cache", e);
            }
        }
        if (file == null) {
            return uri;
        }
        Uri uriFromFile2 = Uri.fromFile(file);
        C24750yX.A0C(uriFromFile2);
        return uriFromFile2;
    }

    public static Object A01(Object obj, C22715AqH c22715AqH) {
        C2D2 c2d2A04;
        Bitmap bitmap;
        C0WC c0wc;
        BTS bts;
        Iterable iterable;
        Object value;
        C22379Akf c22379Akf;
        boolean z;
        Object objA01 = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22715AqH.A00;
        if (i == 0) {
            C0AX.A01(objA01);
            Bitmap bitmap2 = (Bitmap) c22715AqH.A05;
            List list = (List) c22715AqH.A01;
            c22715AqH.A00 = 1;
            objA01 = BitmapExtKt.A01(bitmap2, list, c22715AqH);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                c2d2A04 = (C2D2) c22715AqH.A03;
                C0AX.A01(objA01);
                bitmap = (Bitmap) objA01;
                int i2 = BitmapExtKt.A00;
                C24750yX.A0G(bitmap, 0);
                NativeBlurFilter.iterativeBoxBlur(bitmap, 2, 5);
                BSY.A00((MagicModBackdropFragmentViewModel) c22715AqH.A04);
                c0wc = ((MagicModBackdropFragmentViewModel) c22715AqH.A04).A0L;
                bts = (BTS) c22715AqH.A02;
                iterable = (Iterable) c22715AqH.A01;
                do {
                    value = c0wc.getValue();
                    c22379Akf = (C22379Akf) value;
                    z = c22379Akf.A05.A07;
                } while (!c0wc.AH4(value, C22379Akf.A01(bts, null, null, null, c22379Akf, new BSY(new BTS(bitmap, c2d2A04), null, null, AbstractC12100Xa.A0w(iterable), false, z, false, false, false), null, null, null, 2023, false, false)));
                return C0Es.A00;
            }
            C0AX.A01(objA01);
        }
        BSP bsp = (BSP) objA01;
        Bitmap bitmap3 = (Bitmap) bsp.A04;
        int i3 = BitmapExtKt.A00;
        C24750yX.A0G(bitmap3, 0);
        NativeBlurFilter.iterativeBoxBlur(bitmap3, 2, 5);
        C2D2 c2d2 = (C2D2) c22715AqH.A06;
        if (c2d2.A0A()) {
            c2d2A04 = ((BitmapUtil) C273418w.A0D(((MagicModBackdropFragmentViewModel) c22715AqH.A04).A03)).A04(AbstractC22357AkI.A0C(c2d2), bitmap3, PorterDuff.Mode.DST_OUT);
            C2D2 c2d2A07 = c2d2A04.A07();
            MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) c22715AqH.A04;
            magicModBackdropFragmentViewModel.A0F.A01(c2d2A07, (N22) C273418w.A0D(((MagicModBackdropFragmentViewModel) c22715AqH.A04).A0E), bsp, ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel));
            if (C18N.A1X(MagicModBackdropFragmentViewModel.A00((MagicModBackdropFragmentViewModel) c22715AqH.A04), 36324170511308134L)) {
                MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel2 = (MagicModBackdropFragmentViewModel) c22715AqH.A04;
                magicModBackdropFragmentViewModel2.A0F.A02((N22) C273418w.A0D(((MagicModBackdropFragmentViewModel) c22715AqH.A04).A0E), bsp, ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel2));
            }
            MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel3 = (MagicModBackdropFragmentViewModel) c22715AqH.A04;
            if (magicModBackdropFragmentViewModel3.A0P) {
                MagicModBackdropFragmentViewModel.A03(magicModBackdropFragmentViewModel3);
            } else {
                c22715AqH.A03 = c2d2A04;
                c22715AqH.A00 = 2;
                objA01 = BitmapExtKt.A02(bitmap3, c22715AqH, 5);
                if (objA01 == c0ay) {
                    return c0ay;
                }
                bitmap = (Bitmap) objA01;
                int i22 = BitmapExtKt.A00;
                C24750yX.A0G(bitmap, 0);
                NativeBlurFilter.iterativeBoxBlur(bitmap, 2, 5);
                BSY.A00((MagicModBackdropFragmentViewModel) c22715AqH.A04);
                c0wc = ((MagicModBackdropFragmentViewModel) c22715AqH.A04).A0L;
                bts = (BTS) c22715AqH.A02;
                iterable = (Iterable) c22715AqH.A01;
                do {
                    value = c0wc.getValue();
                    c22379Akf = (C22379Akf) value;
                    z = c22379Akf.A05.A07;
                } while (!c0wc.AH4(value, C22379Akf.A01(bts, null, null, null, c22379Akf, new BSY(new BTS(bitmap, c2d2A04), null, null, AbstractC12100Xa.A0w(iterable), false, z, false, false, false), null, null, null, 2023, false, false)));
            }
        }
        return C0Es.A00;
    }

    public static Object A02(Object obj, C22715AqH c22715AqH) {
        C0AY c0ay = C0AY.A02;
        int i = c22715AqH.A00;
        if (i == 0) {
            C0AX.A01(obj);
            NOC noc = ((MDCoreAuthoritativeStoreV1Impl) c22715AqH.A04).A02;
            C22775ArS[] c22775ArSArr = {(C22775ArS) c22715AqH.A06};
            BTO[] btoArr = {(BTO) c22715AqH.A05};
            Object[] array = ((List) c22715AqH.A03).toArray(new C46115Lqi[0]);
            Object[] array2 = ((List) c22715AqH.A01).toArray(new C46095Lq4[0]);
            Object[] array3 = ((List) c22715AqH.A02).toArray(new C23944BRv[0]);
            c22715AqH.A00 = 1;
            if (DBUtil__DBUtil_androidKt.A00(noc.A0B, c22715AqH, new C43231KbI(2, array, btoArr, noc, array2, c22775ArSArr, array3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    public static Object A03(Object obj, C22715AqH c22715AqH) {
        SendToMetaAiActionDrawerListener sendToMetaAiActionDrawerListener;
        Context context;
        String str;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22715AqH.A00;
        if (i == 0) {
            C0AX.A01(objA00);
            sendToMetaAiActionDrawerListener = (SendToMetaAiActionDrawerListener) c22715AqH.A04;
            context = (Context) c22715AqH.A05;
            C5W2 c5w2 = (C5W2) c22715AqH.A06;
            str = c5w2.A03;
            c22715AqH.A01 = sendToMetaAiActionDrawerListener;
            c22715AqH.A02 = context;
            c22715AqH.A03 = str;
            c22715AqH.A00 = 1;
            objA00 = SendToMetaAiActionDrawerListener.A00(context, sendToMetaAiActionDrawerListener, c5w2, c22715AqH);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            str = (String) c22715AqH.A03;
            context = (Context) c22715AqH.A02;
            sendToMetaAiActionDrawerListener = (SendToMetaAiActionDrawerListener) c22715AqH.A01;
            C0AX.A01(objA00);
        }
        SendToMetaAiActionDrawerListener.A01(context, sendToMetaAiActionDrawerListener, new OnThreadOpenSendMessageParamsMetadata(null, null, null, true, AbstractC22352AkD.A0k(3), str, null, null, (String) objA00, null, "GEN_AI_ASSISTANT", null, null, null, null, null, null, null, null, null, null, null));
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22715AqH c22715AqH) {
        InterfaceC17500kW interfaceC17500kWA01;
        C0AY c0ay = C0AY.A02;
        int i = c22715AqH.A00;
        if (i == 0) {
            C0AX.A01(obj);
            InterfaceC30139E9z interfaceC30139E9z = ((B6D) c22715AqH.A04).pinnedMessageRepository;
            if (interfaceC30139E9z == null) {
                C24750yX.A0O("pinnedMessageRepository");
                throw C0RU.createAndThrow();
            }
            FbUserSession fbUserSession = (FbUserSession) c22715AqH.A06;
            InterfaceC17500kW interfaceC17500kWB5j = interfaceC30139E9z.B5j(fbUserSession);
            if (interfaceC17500kWB5j != null && (interfaceC17500kWA01 = C0B4.A01(AbstractC43031uk.A00(), interfaceC17500kWB5j)) != null) {
                C28962Djg c28962Djg = new C28962Djg(fbUserSession, (C41681s6) c22715AqH.A02, (ThreadKey) c22715AqH.A03, (B6D) c22715AqH.A04, (MigColorScheme) c22715AqH.A05, (C168337u4) c22715AqH.A01);
                c22715AqH.A00 = 1;
                if (interfaceC17500kWA01.collect(c28962Djg, c22715AqH) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A05(Object obj, C22715AqH c22715AqH) throws Throwable {
        InterfaceC880948m interfaceC880948mA02;
        C0WF c0wf;
        Object obj2 = C0AY.A02;
        int i = c22715AqH.A00;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            interfaceC880948mA02 = (InterfaceC880948m) c22715AqH.A04;
            try {
                C0AX.A01(obj);
                if (interfaceC880948mA02 != null) {
                    interfaceC880948mA02.ADv(null);
                }
                ((LifecycleOwner) c22715AqH.A01).getLifecycle().removeObserver((C58762TcG) c22715AqH.A06);
                return C0Es.A00;
            } catch (Throwable th) {
                th = th;
                if (interfaceC880948mA02 != null) {
                }
                ((LifecycleOwner) c22715AqH.A01).getLifecycle().removeObserver((C58762TcG) c22715AqH.A06);
                throw th;
            }
        }
        C0AX.A01(obj);
        C4D0 c4d0 = (C4D0) c22715AqH.A04;
        try {
            C58643TaG c58643TaG = (C58643TaG) ((C03G) c22715AqH.A02).element;
            if (c58643TaG != null) {
                Context applicationContext = ((View) c22715AqH.A03).getContext().getApplicationContext();
                Map map = AbstractC58483TIu.A00;
                synchronized (map) {
                    Object objA02 = map.get(applicationContext);
                    if (objA02 == null) {
                        ContentResolver contentResolver = applicationContext.getContentResolver();
                        String strA00 = AbstractC93724aA.A00(29);
                        Uri uriFor = Settings.Global.getUriFor(strA00);
                        C43121ut c43121utA00 = AbstractC43111us.A00(C0RG.A00, -1);
                        objA02 = AbstractC07350Aj.A02(Float.valueOf(Settings.Global.getFloat(applicationContext.getContentResolver(), strA00, 1.0f)), AbstractC42831uN.A01(), new C07400Ar(new C43337Kde(contentResolver, applicationContext, uriFor, new C37037HhW(Handler.createAsync(Looper.getMainLooper()), c43121utA00, 0), null, c43121utA00)), new C07410As(0L));
                        map.put(applicationContext, objA02);
                    }
                    c0wf = (C0WF) objA02;
                }
                c58643TaG.A00.Cz8(C18N.A00(c0wf.getValue()));
                interfaceC880948mA02 = AbstractC42681u7.A02(null, null, new L74(c58643TaG, c0wf, null, 16), c4d0, 3);
            } else {
                interfaceC880948mA02 = null;
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC880948mA02 = null;
        }
        try {
            Recomposer recomposer = (Recomposer) c22715AqH.A05;
            c22715AqH.A04 = interfaceC880948mA02;
            c22715AqH.A00 = 1;
            Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2 = new Recomposer$runRecomposeAndApplyChanges$2(recomposer, null);
            ECC ecc = (ECC) c22715AqH.getContext().get(ECC.A00);
            if (ecc == null) {
                throw AnonymousClass001.A0P("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
            }
            Object objA00 = AbstractC42681u7.A00(c22715AqH, recomposer.A05, new C22684Apk(recomposer, recomposer$runRecomposeAndApplyChanges$2, ecc, null, 3));
            if (objA00 != obj2) {
                objA00 = C0Es.A00;
            }
            if (objA00 != obj2) {
                objA00 = C0Es.A00;
            }
            if (objA00 == obj2) {
                return obj2;
            }
            if (interfaceC880948mA02 != null) {
            }
            ((LifecycleOwner) c22715AqH.A01).getLifecycle().removeObserver((C58762TcG) c22715AqH.A06);
            return C0Es.A00;
        } catch (Throwable th3) {
            th = th3;
            if (interfaceC880948mA02 != null) {
                interfaceC880948mA02.ADv(null);
            }
            ((LifecycleOwner) c22715AqH.A01).getLifecycle().removeObserver((C58762TcG) c22715AqH.A06);
            throw th;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:63:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0065 A[Catch: Exception -> 0x00e3, TryCatch #0 {Exception -> 0x00e3, blocks: (B:64:0x005c, B:65:0x005f, B:67:0x0065, B:68:0x006e, B:69:0x0078, B:71:0x007e, B:73:0x008a, B:74:0x0092, B:78:0x00a1, B:61:0x004a, B:75:0x0096, B:77:0x009a, B:81:0x00b6, B:83:0x00ba, B:84:0x00c4, B:86:0x00c8, B:88:0x00d4, B:89:0x00d7, B:92:0x00de, B:93:0x00e2, B:60:0x0047), top: B:96:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x007e A[Catch: Exception -> 0x00e3, TryCatch #0 {Exception -> 0x00e3, blocks: (B:64:0x005c, B:65:0x005f, B:67:0x0065, B:68:0x006e, B:69:0x0078, B:71:0x007e, B:73:0x008a, B:74:0x0092, B:78:0x00a1, B:61:0x004a, B:75:0x0096, B:77:0x009a, B:81:0x00b6, B:83:0x00ba, B:84:0x00c4, B:86:0x00c8, B:88:0x00d4, B:89:0x00d7, B:92:0x00de, B:93:0x00e2, B:60:0x0047), top: B:96:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0096 A[Catch: Exception -> 0x00e3, TryCatch #0 {Exception -> 0x00e3, blocks: (B:64:0x005c, B:65:0x005f, B:67:0x0065, B:68:0x006e, B:69:0x0078, B:71:0x007e, B:73:0x008a, B:74:0x0092, B:78:0x00a1, B:61:0x004a, B:75:0x0096, B:77:0x009a, B:81:0x00b6, B:83:0x00ba, B:84:0x00c4, B:86:0x00c8, B:88:0x00d4, B:89:0x00d7, B:92:0x00de, B:93:0x00e2, B:60:0x0047), top: B:96:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00b5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0058 -> B:65:0x005f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.Object A06(java.lang.Object r13, p000X.C22715AqH r14) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C22715AqH.A06(java.lang.Object, X.AqH):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A07(Object obj, C22715AqH c22715AqH) {
        C6HV c6hv;
        C0AY c0ay = C0AY.A02;
        int i = c22715AqH.A00;
        if (i == 0) {
            C0AX.A01(obj);
            C273418w.A0G(((C27499CwC) c22715AqH.A04).A01);
            FbUserSession fbUserSession = (FbUserSession) c22715AqH.A06;
            if (!C18N.A1X(C1CO.A05(fbUserSession), 72341328170392361L) && ((C45611zV) C273418w.A0D(((C27499CwC) c22715AqH.A04).A00)).A0H()) {
                ListenableFuture listenableFutureA0D = ((C45611zV) C273418w.A0D(((C27499CwC) c22715AqH.A04).A00)).A0D((Context) c22715AqH.A05, fbUserSession);
                c22715AqH.A00 = 1;
                obj = C5L7.A00(listenableFutureA0D, c22715AqH);
                if (obj == c0ay) {
                    return c0ay;
                }
            }
            C273418w.A0G(((C27499CwC) c22715AqH.A04).A01);
            FbUserSession fbUserSession2 = (FbUserSession) c22715AqH.A06;
            c6hv = ((MontageComposerFragmentParams) c22715AqH.A01).A0E;
            C24750yX.A0G(fbUserSession2, 0);
            if (!C6HW.A03(c6hv) && AbstractC12100Xa.A15(AbstractC16250gj.A1H(C6HV.A0G, C6HV.A08, C6HV.A0D, C6HV.A0F), c6hv) && C18N.A1X(C1CO.A03(), 72341328169999141L)) {
                MontageInspirationAppSwitchLauncherImpl montageInspirationAppSwitchLauncherImpl = (MontageInspirationAppSwitchLauncherImpl) c22715AqH.A02;
                BTK btk = new BTK((Context) c22715AqH.A05, fbUserSession2, ((MontageComposerFragmentParams) c22715AqH.A01).A0E, new MessengerStoryCreationLoggerData(null, null, null, null));
                c22715AqH.A00 = 2;
                if (montageInspirationAppSwitchLauncherImpl.A03(btk, c22715AqH) == c0ay) {
                    return c0ay;
                }
            } else {
                Context context = (Context) c22715AqH.A05;
                AbstractC10200Or.A09(context, MontageComposerActivity.A1A(context, (MontageComposerFragmentParams) c22715AqH.A01, (NavigationTrigger) c22715AqH.A03));
            }
            return C0Es.A00;
        }
        if (i != 1) {
            C0AX.A01(obj);
            return C0Es.A00;
        }
        C0AX.A01(obj);
        if (!AnonymousClass001.A1U(obj)) {
            C273418w.A0G(((C27499CwC) c22715AqH.A04).A01);
            FbUserSession fbUserSession22 = (FbUserSession) c22715AqH.A06;
            c6hv = ((MontageComposerFragmentParams) c22715AqH.A01).A0E;
            C24750yX.A0G(fbUserSession22, 0);
            if (!C6HW.A03(c6hv)) {
                Context context2 = (Context) c22715AqH.A05;
                AbstractC10200Or.A09(context2, MontageComposerActivity.A1A(context2, (MontageComposerFragmentParams) c22715AqH.A01, (NavigationTrigger) c22715AqH.A03));
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A08(Object obj, C22715AqH c22715AqH) {
        C4D0 c4d0;
        CharSequence charSequenceA0D;
        C0AY c0ay = C0AY.A02;
        int i = c22715AqH.A00;
        if (i == 0) {
            C0AX.A01(obj);
            c4d0 = (C4D0) c22715AqH.A03;
            MetaAiRepository metaAiRepositoryA05 = C143036mS.A05((C143036mS) c22715AqH.A04);
            c22715AqH.A03 = c4d0;
            c22715AqH.A00 = 1;
            obj = metaAiRepositoryA05.A04(c22715AqH, false);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            c4d0 = (C4D0) c22715AqH.A03;
            C0AX.A01(obj);
        }
        BTJ btj = (BTJ) obj;
        BTR btr = (BTR) btj.A00;
        CQ1 cq1A04 = (CQ1) btj.A01;
        if (cq1A04 == null) {
            C143036mS c143036mS = (C143036mS) c22715AqH.A04;
            FbUserSession fbUserSession = (FbUserSession) c22715AqH.A01;
            C24750yX.A0G(fbUserSession, 0);
            C143036mS.A03(c143036mS);
            cq1A04 = C34781ei.A04(fbUserSession);
        }
        if (btr != null) {
            C143036mS c143036mS2 = (C143036mS) c22715AqH.A04;
            charSequenceA0D = C143036mS.A09((Context) c22715AqH.A06, (FbUserSession) c22715AqH.A01, btr, c143036mS2, (CKV) c22715AqH.A02, cq1A04);
            if (charSequenceA0D == null) {
                charSequenceA0D = ((C143036mS) c22715AqH.A04).A0D((Context) c22715AqH.A06, (FbUserSession) c22715AqH.A01, (CKV) c22715AqH.A02, cq1A04);
            }
        }
        AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new C22434AlY(new C23947BRy(cq1A04, charSequenceA0D, btj.A02, AnonymousClass001.A1S(C143036mS.A05((C143036mS) c22715AqH.A04).A05)), c22715AqH.A05, null, 31), c4d0, 2);
        return C0Es.A00;
    }

    public static Object A09(Object obj, C22715AqH c22715AqH) {
        Context context;
        Uri uriA00;
        SendToMetaAiActionDrawerListener sendToMetaAiActionDrawerListener;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22715AqH.A00;
        if (i == 0) {
            C0AX.A01(objA00);
            context = (Context) c22715AqH.A05;
            C6BT c6bt = (C6BT) c22715AqH.A06;
            uriA00 = AbstractC27673Czi.A00(context, c6bt.A01, ((SendToMetaAiActionDrawerListener) c22715AqH.A04).A01);
            sendToMetaAiActionDrawerListener = (SendToMetaAiActionDrawerListener) c22715AqH.A04;
            if (uriA00 == null) {
                sendToMetaAiActionDrawerListener.A04.invoke();
                return C0Es.A00;
            }
            c22715AqH.A01 = uriA00;
            c22715AqH.A02 = sendToMetaAiActionDrawerListener;
            c22715AqH.A03 = context;
            c22715AqH.A00 = 1;
            objA00 = SendToMetaAiActionDrawerListener.A00(context, sendToMetaAiActionDrawerListener, c6bt, c22715AqH);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            context = (Context) c22715AqH.A03;
            sendToMetaAiActionDrawerListener = (SendToMetaAiActionDrawerListener) c22715AqH.A02;
            uriA00 = (Uri) c22715AqH.A01;
            C0AX.A01(objA00);
        }
        C6BT c6bt2 = (C6BT) c22715AqH.A06;
        long j = c6bt2.A00;
        WaveformData waveformData = c6bt2.A02;
        C24750yX.A0G(uriA00, 1);
        AudioPromptMetadata audioPromptMetadata = new AudioPromptMetadata();
        audioPromptMetadata.A01 = uriA00;
        audioPromptMetadata.A00 = j;
        audioPromptMetadata.A02 = waveformData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass289 anonymousClass289 = OnThreadOpenSendMessageParamsMetadata.A0M;
        SendToMetaAiActionDrawerListener.A01(context, sendToMetaAiActionDrawerListener, new OnThreadOpenSendMessageParamsMetadata(audioPromptMetadata, null, null, true, AbstractC22352AkD.A0k(3), null, null, null, (String) objA00, null, "GEN_AI_ASSISTANT", null, null, null, null, null, null, null, null, null, null, null));
        return C0Es.A00;
    }

    public static Object A0A(Object obj, C22715AqH c22715AqH) {
        C0AY c0ay = C0AY.A02;
        int i = c22715AqH.A00;
        if (i == 0) {
            C0AX.A01(obj);
            ((AiBotCreationViewModel) c22715AqH.A04).A0Q.D60(C28052DJx.A00);
            AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) c22715AqH.A04;
            C26186CWx c26186CWx = aiBotCreationViewModel.A08;
            Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel);
            C22456Alw c22456Alw = (C22456Alw) c22715AqH.A05;
            BSa bSa = (BSa) c22715AqH.A06;
            boolean z = ((C194979Hm) c22715AqH.A02).A01;
            C23960BSx c23960BSx = (C23960BSx) c22715AqH.A03;
            BSd bSd = (BSd) c22715AqH.A01;
            c22715AqH.A00 = 1;
            obj = c26186CWx.A02.A0B(contextA00, c26186CWx.A00, c22456Alw, bSd, bSa, c23960BSx, c22715AqH, z);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                C0AX.A01(obj);
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        ((AiBotCreationViewModel) c22715AqH.A04).A0J();
        AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
        C29038Dm0 c29038Dm0 = new C29038Dm0(obj, c22715AqH.A04, null, 15);
        c22715AqH.A00 = 2;
        if (AbstractC42681u7.A00(c22715AqH, abstractC63382trA00, c29038Dm0) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    public static Object A0B(Object obj, C22715AqH c22715AqH) {
        C0AY c0ay = C0AY.A02;
        int i = c22715AqH.A00;
        if (i == 0) {
            C0AX.A01(obj);
            InterfaceC880948m interfaceC880948m = ((ThreadInfoMiddlewareV2) c22715AqH.A04).A00;
            if (interfaceC880948m != null) {
                c22715AqH.A00 = 1;
                if (interfaceC880948m.Bcs(c22715AqH) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        CallModel callModel = (CallModel) c22715AqH.A05;
        if (AbstractC176898Pp.A01(callModel, (CallModel) c22715AqH.A02)) {
            AbstractC191478zr abstractC191478zrA00 = AbstractC176918Pr.A00(AbstractC165607oQ.A0u((HTN) c22715AqH.A03));
            if ((abstractC191478zrA00 instanceof C191258zO) || (abstractC191478zrA00 instanceof C1920393g)) {
                ((Function1) c22715AqH.A01).invoke(new C4M8(new C8Ps(abstractC191478zrA00.A00)));
            }
            ThreadInfoMiddlewareV2.A02((FbUserSession) c22715AqH.A06, null, (ThreadInfoMiddlewareV2) c22715AqH.A04, (C80113nm) c22715AqH.A03, callModel);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0047 -> B:26:0x0014). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0C(Object obj, C22715AqH c22715AqH) throws Throwable {
        C4D0 c4d0;
        C43161ux c43161uxBcq;
        C0AY c0ay = C0AY.A02;
        int i = c22715AqH.A00;
        if (i == 0) {
            C0AX.A01(obj);
            c4d0 = (C4D0) c22715AqH.A03;
            c43161uxBcq = ((C4CZ) c22715AqH.A01).Bcq();
            c22715AqH.A03 = c4d0;
            c22715AqH.A04 = c43161uxBcq;
            c22715AqH.A00 = 1;
            obj = c43161uxBcq.A01(c22715AqH);
            if (obj == c0ay) {
            }
            if (AnonymousClass001.A1U(obj)) {
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            c43161uxBcq = (C43161ux) c22715AqH.A04;
            c4d0 = (C4D0) c22715AqH.A03;
            C0AX.A01(obj);
            if (AnonymousClass001.A1U(obj)) {
                Object objA00 = c43161uxBcq.A00();
                Object objA002 = C43241vC.A00(((C4CZ) c22715AqH.A01).DG8());
                if (objA002 == null) {
                    objA002 = objA00;
                }
                AbstractC42681u7.A02(null, null, new C22561Ang(objA002, c22715AqH.A02, c22715AqH.A06, c22715AqH.A05, (InterfaceC09350Kg) null, 0), c4d0, 3);
                c22715AqH.A03 = c4d0;
                c22715AqH.A04 = c43161uxBcq;
                c22715AqH.A00 = 1;
                obj = c43161uxBcq.A01(c22715AqH);
                if (obj == c0ay) {
                    return c0ay;
                }
                if (AnonymousClass001.A1U(obj)) {
                    return C0Es.A00;
                }
            }
        }
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C22715AqH c22715AqH;
        C22715AqH c22715AqH2;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        int i;
        switch (this.f1008$t) {
            case 0:
                c22715AqH = new C22715AqH((TLL) this.A06, (U7V) this.A05, (U7V) this.A02, interfaceC09350Kg, (InterfaceC43091uq) this.A01);
                c22715AqH.A03 = obj;
                return c22715AqH;
            case 1:
                c22715AqH2 = new C22715AqH(this.A03, this.A01, this.A06, this.A05, this.A02, interfaceC09350Kg, 1);
                c22715AqH2.A04 = obj;
                return c22715AqH2;
            case 2:
                Object obj8 = this.A02;
                Object obj9 = this.A05;
                c22715AqH2 = new C22715AqH(this.A03, this.A01, this.A06, obj9, obj8, interfaceC09350Kg, 2);
                c22715AqH2.A04 = obj;
                return c22715AqH2;
            case 3:
                return new C22715AqH((C22645Ap7) this.A06, (EnumC25881CIb) this.A05, (C27482Cvr) this.A04, (File) this.A01, interfaceC09350Kg);
            case 4:
                return new C22715AqH(this.A05, this.A06, this.A04, interfaceC09350Kg, 4);
            case 5:
                return new C22715AqH(this.A05, this.A06, this.A04, interfaceC09350Kg, 5);
            case 6:
                obj2 = this.A04;
                obj3 = this.A05;
                obj4 = this.A06;
                obj5 = this.A02;
                obj6 = this.A03;
                obj7 = this.A01;
                i = 6;
                return new C22715AqH(obj2, obj3, obj4, obj5, obj6, obj7, interfaceC09350Kg, i);
            case 7:
                Object obj10 = this.A04;
                Object obj11 = this.A06;
                c22715AqH = new C22715AqH(this.A05, this.A01, obj11, obj10, this.A02, interfaceC09350Kg, 7, 42);
                c22715AqH.A03 = obj;
                return c22715AqH;
            case 8:
                C22715AqH c22715AqH3 = new C22715AqH(interfaceC09350Kg, (InterfaceC17500kW) this.A06, (InterfaceC17470kT) this.A05);
                c22715AqH3.A01 = obj;
                return c22715AqH3;
            case 9:
                obj2 = this.A04;
                obj4 = this.A06;
                obj3 = this.A05;
                obj6 = this.A03;
                obj7 = this.A01;
                obj5 = this.A02;
                i = 9;
                return new C22715AqH(obj2, obj3, obj4, obj5, obj6, obj7, interfaceC09350Kg, i);
            case 10:
                return new C22715AqH(this.A05, this.A01, this.A06, this.A04, this.A02, interfaceC09350Kg, 10, 42);
            case 11:
                obj2 = this.A04;
                obj4 = this.A06;
                obj5 = this.A02;
                obj6 = this.A03;
                obj3 = this.A05;
                obj7 = this.A01;
                i = 11;
                return new C22715AqH(obj2, obj3, obj4, obj5, obj6, obj7, interfaceC09350Kg, i);
            case 12:
                obj4 = this.A06;
                obj2 = this.A04;
                obj3 = this.A05;
                obj7 = this.A01;
                obj6 = this.A03;
                obj5 = this.A02;
                i = 12;
                return new C22715AqH(obj2, obj3, obj4, obj5, obj6, obj7, interfaceC09350Kg, i);
            case 13:
                obj2 = this.A04;
                obj3 = this.A05;
                obj5 = this.A02;
                obj6 = this.A03;
                obj7 = this.A01;
                obj4 = this.A06;
                i = 13;
                return new C22715AqH(obj2, obj3, obj4, obj5, obj6, obj7, interfaceC09350Kg, i);
            case 14:
                obj2 = this.A04;
                obj4 = this.A06;
                obj3 = this.A05;
                obj6 = this.A03;
                obj7 = this.A01;
                obj5 = this.A02;
                i = 14;
                return new C22715AqH(obj2, obj3, obj4, obj5, obj6, obj7, interfaceC09350Kg, i);
            default:
                obj2 = this.A04;
                obj3 = this.A05;
                obj5 = this.A02;
                obj7 = this.A01;
                obj6 = this.A03;
                obj4 = this.A06;
                i = 15;
                return new C22715AqH(obj2, obj3, obj4, obj5, obj6, obj7, interfaceC09350Kg, i);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22715AqH) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00e1 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay;
        Object objA02;
        switch (this.f1008$t) {
            case 0:
                return A0C(obj, this);
            case 1:
                c0ay = C0AY.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) this.A04;
                PressGestureScopeImpl pressGestureScopeImpl = new PressGestureScopeImpl((InterfaceC60178UCi) this.A03);
                InterfaceC60172UCc interfaceC60172UCc = (InterfaceC60172UCc) this.A03;
                TapGestureDetectorKt$detectTapGestures$2$1 tapGestureDetectorKt$detectTapGestures$2$1 = new TapGestureDetectorKt$detectTapGestures$2$1(pressGestureScopeImpl, null, (Function1) this.A06, (Function1) this.A05, (Function1) this.A02, (Function3) this.A01, c4d0);
                this.A00 = 1;
                objA02 = ForEachGestureKt.A01(interfaceC60172UCc, this, tapGestureDetectorKt$detectTapGestures$2$1);
                if (objA02 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 2:
                return A05(obj, this);
            case 3:
                return A00(obj, this);
            case 4:
                return A09(obj, this);
            case 5:
                return A03(obj, this);
            case 6:
                return A0A(obj, this);
            case 7:
                return A08(obj, this);
            case 8:
                return A06(obj, this);
            case 9:
                return A07(obj, this);
            case 10:
                return A01(obj, this);
            case 11:
                return A04(obj, this);
            case 12:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                QPBottomSheet qPBottomSheet = (QPBottomSheet) this.A06;
                ThreadviewBottomSheetImplementation threadviewBottomSheetImplementation = (ThreadviewBottomSheetImplementation) this.A04;
                FbUserSession fbUserSession = threadviewBottomSheetImplementation.A00;
                Activity activity = (Activity) this.A05;
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(threadviewBottomSheetImplementation.A01.getContext());
                C4D0 c4d02 = (C4D0) this.A01;
                InterstitialTrigger interstitialTrigger = (InterstitialTrigger) this.A03;
                Object obj2 = this.A04;
                ThreadSummary threadSummary = (ThreadSummary) this.A02;
                DDM ddm = C2TH.A04(threadSummary) ? new DDM(5, C272118f.A01(100340), threadSummary, obj2) : null;
                ThreadviewBottomSheetImplementation threadviewBottomSheetImplementation2 = (ThreadviewBottomSheetImplementation) this.A04;
                ThreadSummary threadSummary2 = (ThreadSummary) this.A02;
                C22729AqZ c22729AqZ = C2TH.A04(threadSummary2) ? new C22729AqZ(threadSummary2, (C30185ECc) C272118f.A01(100340), threadviewBottomSheetImplementation2) : null;
                this.A00 = 1;
                objA02 = qPBottomSheet.A02(activity, ddm, fbUserSession, c22729AqZ, interstitialTrigger, c41681s6A0L, null, this, c4d02);
                if (objA02 == c0ay) {
                }
                return C0Es.A00;
            case 13:
                return A0B(obj, this);
            case 14:
                return A02(obj, this);
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                final C51251OoY c51251OoY = (C51251OoY) this.A04;
                final AppLinkLinkInfoRequest appLinkLinkInfoRequest = (AppLinkLinkInfoRequest) this.A05;
                final UUID uuid = (UUID) this.A02;
                final C52859Puf c52859Puf = (C52859Puf) this.A01;
                final Function1 function1 = (Function1) this.A03;
                final Function1 function12 = (Function1) this.A06;
                C51251OoY.A06(c51251OoY, new Function0() { // from class: X.RYq
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        C51251OoY c51251OoY2 = c51251OoY;
                        AppLinkLinkInfoRequest appLinkLinkInfoRequest2 = appLinkLinkInfoRequest;
                        final UUID uuid2 = uuid;
                        final C52859Puf c52859Puf2 = c52859Puf;
                        final Function1 function13 = function1;
                        final Function1 function14 = function12;
                        IAppLinkServiceV2$Stub$Proxy iAppLinkServiceV2$Stub$Proxy = c51251OoY2.A03;
                        if (iAppLinkServiceV2$Stub$Proxy != null) {
                            iAppLinkServiceV2$Stub$Proxy.A00(appLinkLinkInfoRequest2, new IAppLinkLinkInfoResponseCallback.Stub() { // from class: com.meta.wearable.applinks.sdk.LinkedAppManagerImpl$getDeviceLinkInfo$1$1$1
                                {
                                    C0DX.A09(121557120, C0DX.A03(-1286771664));
                                }

                                @Override // com.facebook.wearable.applinks.IAppLinkLinkInfoResponseCallback
                                public void C3C(int i3, String str) {
                                    int iA03 = C0DX.A03(-1921382687);
                                    C24750yX.A0G(str, 1);
                                    Object objA0h = AbstractC93744aC.A0h(Pg1.A00, i3);
                                    if (objA0h == null) {
                                        objA0h = Pg1.A0A;
                                    }
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("getDeviceLinkInfo: onError ");
                                    sbA0k.append(objA0h);
                                    sbA0k.append(". ");
                                    sbA0k.append(str);
                                    AbstractC50864Ofz.A1Q(AnonymousClass001.A0g(sbA0k, '.'));
                                    function14.invoke(objA0h);
                                    C0DX.A09(1498940341, iA03);
                                }

                                @Override // com.facebook.wearable.applinks.IAppLinkLinkInfoResponseCallback
                                public void CQM(AppLinkLinkInfoResponse appLinkLinkInfoResponse) {
                                    String strA0v;
                                    int iA03 = C0DX.A03(-1729528787);
                                    C24750yX.A0G(appLinkLinkInfoResponse, 0);
                                    List list = appLinkLinkInfoResponse.addressList;
                                    C24750yX.A0B(list);
                                    AppLinkLinkAddress appLinkLinkAddress = (AppLinkLinkAddress) AbstractC12100Xa.A0V(list);
                                    byte[] bArr = appLinkLinkInfoResponse.macAddress;
                                    String strA0v2 = bArr != null ? AbstractC44810L6p.A0v(bArr) : null;
                                    UUID uuid3 = uuid2;
                                    C52859Puf c52859Puf3 = c52859Puf2;
                                    String str = (appLinkLinkAddress == null || appLinkLinkAddress.addressType != EnumC52270Pjc.BTC.getNumber()) ? null : appLinkLinkAddress.address;
                                    byte[] bArr2 = appLinkLinkInfoResponse.firmwareVersion;
                                    String strA0v3 = bArr2 != null ? AbstractC44810L6p.A0v(bArr2) : null;
                                    if (strA0v3 == null) {
                                        strA0v3 = "";
                                    }
                                    byte[] bArr3 = appLinkLinkInfoResponse.deviceSerial;
                                    String strA0v4 = bArr3 != null ? AbstractC44810L6p.A0v(bArr3) : "";
                                    String str2 = (appLinkLinkAddress == null || appLinkLinkAddress.addressType != EnumC52270Pjc.IPV4.getNumber()) ? null : appLinkLinkAddress.address;
                                    byte[] bArr4 = appLinkLinkInfoResponse.deviceImageAssetURI;
                                    String strA0v5 = bArr4 != null ? AbstractC44810L6p.A0v(bArr4) : "";
                                    byte[] bArr5 = appLinkLinkInfoResponse.deviceModelName;
                                    String strA0v6 = bArr5 != null ? AbstractC44810L6p.A0v(bArr5) : "";
                                    byte[] bArr6 = appLinkLinkInfoResponse.buildFlavor;
                                    String strA0v7 = bArr6 != null ? AbstractC44810L6p.A0v(bArr6) : "";
                                    byte[] bArr7 = appLinkLinkInfoResponse.deviceName;
                                    strA0v = "";
                                    String strA0v8 = bArr7 != null ? AbstractC44810L6p.A0v(bArr7) : "";
                                    byte[] bArr8 = appLinkLinkInfoResponse.hardwareType;
                                    String strA0v9 = bArr8 != null ? AbstractC44810L6p.A0v(bArr8) : strA0v;
                                    if (strA0v2 == null || AbstractC18130li.A0Q(strA0v2)) {
                                        strA0v2 = null;
                                    }
                                    byte[] bArr9 = appLinkLinkInfoResponse.loggingName;
                                    strA0v = bArr9 != null ? AbstractC44810L6p.A0v(bArr9) : "";
                                    C24750yX.A0G(uuid3, 1);
                                    C40354JAx c40354JAx = new C40354JAx();
                                    c40354JAx.A0C = uuid3;
                                    c40354JAx.A00 = c52859Puf3;
                                    c40354JAx.A01 = str;
                                    c40354JAx.A07 = strA0v3;
                                    c40354JAx.A06 = strA0v4;
                                    c40354JAx.A09 = str2;
                                    c40354JAx.A03 = strA0v5;
                                    c40354JAx.A04 = strA0v6;
                                    c40354JAx.A02 = strA0v7;
                                    c40354JAx.A05 = strA0v8;
                                    c40354JAx.A08 = strA0v9;
                                    c40354JAx.A0B = strA0v2;
                                    c40354JAx.A0A = strA0v;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    function13.invoke(c40354JAx);
                                    C0DX.A09(-225021935, iA03);
                                }
                            });
                        }
                        return C0Es.A00;
                    }
                });
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22715AqH(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1008$t = i;
        this.A05 = obj;
        this.A06 = obj2;
        this.A04 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22715AqH(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW, InterfaceC17470kT interfaceC17470kT) {
        super(2, interfaceC09350Kg);
        this.f1008$t = 8;
        this.A05 = interfaceC17470kT;
        this.A06 = interfaceC17500kW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22715AqH(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1008$t = i;
        this.A03 = obj;
        this.A01 = obj2;
        this.A06 = obj3;
        this.A05 = obj4;
        this.A02 = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22715AqH(TLL tll, U7V u7v, U7V u7v2, InterfaceC09350Kg interfaceC09350Kg, InterfaceC43091uq interfaceC43091uq) {
        super(2, interfaceC09350Kg);
        this.f1008$t = 0;
        this.A01 = interfaceC43091uq;
        this.A06 = tll;
        this.A05 = u7v;
        this.A02 = u7v2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22715AqH(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1008$t = i;
        this.A04 = obj;
        this.A05 = obj2;
        this.A06 = obj3;
        this.A02 = obj4;
        this.A03 = obj5;
        this.A01 = obj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22715AqH(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f1008$t = i;
        this.A05 = obj;
        this.A01 = obj2;
        this.A06 = obj3;
        this.A04 = obj4;
        this.A02 = obj5;
    }
}
