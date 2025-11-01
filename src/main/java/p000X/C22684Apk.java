package p000X;

import android.bluetooth.BluetoothGatt;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.net.Uri;
import android.os.CancellationSignal;
import android.provider.ContactsContract;
import android.text.SpannableString;
import android.text.SpannedString;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.gestures.UpdatableAnimationState;
import androidx.compose.runtime.Recomposer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSProfileCardComponent;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.avatar.avatardetail.usecases.CreateAvatarDetailsImageHelper;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.messaging.livelocation.plugins.core.xmactahandler.LocationSharingCtaHandler;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.magicmod.odml.CutoutStickerODMLService;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.messaging.msys.thread.writewithai.service.WriteWithAiService;
import com.facebook.messaging.muteng.engine.MutationEngineImpl;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapCreationInfo;
import com.facebook.messaging.rtc.rpstore.threadinfo.ThreadInfoMiddlewareV2;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.messaging.sharedalbum.model.Photos;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt$getAttachmentListFromPhotos$2$attachments$1;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.dcp.xapp.controller.coro.QuoteControllerCoro;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.fbpay.w3c.CardDetails;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.common.appcontext.AppContext;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl;
import com.meta.wearable.acdc.sdk.socketfactory.ble.GattHandler;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.Apk */
/* loaded from: classes6.dex */
public final class C22684Apk extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f997$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22684Apk(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f997$t = i;
        this.A05 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01be A[RETURN] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(Object obj, C22684Apk c22684Apk) {
        Object next;
        String str;
        String string;
        String string2;
        Object obj2;
        C17480kU c17480kU;
        InterfaceC17500kW interfaceC17500kWA15;
        C28961Dje c28961Dje;
        ?? A1R = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(A1R);
            C273418w.A0G(((C27157Cpo) c22684Apk.A05).A01);
            Context context = (Context) c22684Apk.A01;
            C24750yX.A0G(context, 0);
            C38171l0 c38171l0 = new C38171l0(C18M.A00(41), AnonymousClass000.A00(14));
            context.getContentResolver().delete(C27706D0q.A00(ContactsContract.RawContacts.CONTENT_URI), c38171l0.A01(), c38171l0.A02());
            C273418w.A0G(((C27157Cpo) c22684Apk.A05).A01);
            Context context2 = (Context) c22684Apk.A01;
            c22684Apk.A00 = 1;
            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
            ContentResolver contentResolver = context2.getContentResolver();
            Uri uri = ContactsContract.RawContactsEntity.CONTENT_URI;
            String strA00 = AbstractC76793hO.A00(575);
            Cursor cursorA01 = C09J.A01(contentResolver, uri, strA00, null, new String[]{"contact_id", "_id", "data1"}, null, 597751329);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (cursorA01 != null) {
                while (cursorA01.moveToNext()) {
                    int i2 = cursorA01.getInt(cursorA01.getColumnIndexOrThrow("contact_id"));
                    int i3 = cursorA01.getInt(cursorA01.getColumnIndexOrThrow("_id"));
                    int columnIndex = cursorA01.getColumnIndex("data1");
                    if (columnIndex != -1) {
                        String string3 = cursorA01.getString(columnIndex);
                        if (string3 == null) {
                            string3 = "";
                        }
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        int length = string3.length();
                        for (int i4 = 0; i4 < length; i4++) {
                            AbstractC22364AkP.A19(string3, sbA0k, i4);
                        }
                        string2 = sbA0k.toString();
                    } else {
                        string2 = "";
                    }
                    if (!linkedHashSetA1B.contains(string2)) {
                        arrayListA0t.add(new C23926BRd(i2, i3, string2, ""));
                        linkedHashSetA1B.add(string2);
                    }
                }
            }
            String strA002 = AnonymousClass000.A00(45);
            Cursor cursorA012 = C09J.A01(context2.getContentResolver(), ContactsContract.Data.CONTENT_URI, strA00, null, new String[]{"contact_id", strA002}, null, 1139100669);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            while (true) {
                String str2 = "";
                if (cursorA012 == null || !cursorA012.moveToNext()) {
                    break;
                }
                int i5 = cursorA012.getInt(cursorA012.getColumnIndexOrThrow("contact_id"));
                int columnIndex2 = cursorA012.getColumnIndex(strA002);
                if (columnIndex2 != -1 && (string = cursorA012.getString(columnIndex2)) != null) {
                    str2 = string;
                }
                AbstractC22356AkH.A1V(Integer.valueOf(i5), str2, arrayListA0t2);
            }
            A1R = AnonymousClass177.A1R(arrayListA0t);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                C23926BRd c23926BRd = (C23926BRd) it.next();
                Iterator it2 = arrayListA0t2.iterator();
                do {
                    next = null;
                    if (!it2.hasNext()) {
                        break;
                    }
                    next = it2.next();
                } while (AbstractC22357AkI.A04((C03R) next) != c23926BRd.A00);
                C03R c03r = (C03R) next;
                if (c03r == null || (str = (String) c03r.second) == null) {
                    str = "";
                }
                A1R.add(new C23926BRd(c23926BRd.A00, c23926BRd.A01, c23926BRd.A03, str));
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    C0AX.A01(A1R);
                    return C0Es.A00;
                }
                obj2 = c22684Apk.A04;
                C0AX.A01(A1R);
                c17480kU = A1R;
                interfaceC17500kWA15 = AbstractC22359AkK.A15(c17480kU);
                c28961Dje = new C28961Dje(2, c22684Apk.A02, obj2, c22684Apk.A05, c22684Apk.A01);
                c22684Apk.A04 = null;
                c22684Apk.A00 = 3;
                if (interfaceC17500kWA15.collect(c28961Dje, c22684Apk) == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            }
            C0AX.A01(A1R);
        }
        obj2 = A1R;
        C273418w.A0G(((C27157Cpo) c22684Apk.A05).A00);
        Object obj3 = c22684Apk.A03;
        c22684Apk.A04 = A1R;
        c22684Apk.A00 = 2;
        C17480kU c17480kUA01 = C0G6.A01(new C22378Ake(obj3, C18N.A10(), null, 46));
        c17480kU = c17480kUA01;
        if (c17480kUA01 == c0ay) {
            return c0ay;
        }
        interfaceC17500kWA15 = AbstractC22359AkK.A15(c17480kU);
        c28961Dje = new C28961Dje(2, c22684Apk.A02, obj2, c22684Apk.A05, c22684Apk.A01);
        c22684Apk.A04 = null;
        c22684Apk.A00 = 3;
        if (interfaceC17500kWA15.collect(c28961Dje, c22684Apk) == c0ay) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:38|40|(1:(1:(9:44|73|55|56|61|(1:(1:64))(1:68)|(1:75)|66|67)(2:69|70))(1:50))(4:45|(3:47|(0)|49)|66|67)|51|71|52|(7:54|56|61|(0)(0)|(0)|66|67)|49|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0061, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0062, code lost:
    
        r1 = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(Object obj, C22684Apk c22684Apk) throws Throwable {
        Object obj2;
        Object obj3;
        Throwable th;
        Object objA0u;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            obj2 = c22684Apk.A01;
            C23221AzF c23221AzF = C23221AzF.A00;
            if (!C24750yX.areEqual(c23221AzF, c23221AzF)) {
                Object obj4 = ((C27564Cxf) c22684Apk.A05).A00.get();
                C24750yX.A0C(obj4);
                c22684Apk.A03 = c23221AzF;
                c22684Apk.A04 = obj2;
                c22684Apk.A00 = 1;
                obj = AbstractC27653CzO.A00(c23221AzF, null, (List) obj4, c22684Apk);
                obj3 = c23221AzF;
                if (obj != c0ay) {
                }
                return c0ay;
            }
            return C0Es.A00;
        }
        if (i != 1) {
            if (i != 2) {
                throw AnonymousClass001.A0N();
            }
            th = (Throwable) c22684Apk.A03;
            try {
                C0AX.A01(obj);
                objA0u = C0Es.A00;
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                Throwable thA00 = C0AW.A00(objA0u);
                if (th != null) {
                }
                if (th != null) {
                }
                return C0Es.A00;
            }
            Throwable thA002 = C0AW.A00(objA0u);
            if (th != null) {
                th = thA002;
            } else if (thA002 != null) {
                AbstractC22810u3.A01(th, thA002);
            }
            if (th != null) {
                throw th;
            }
            return C0Es.A00;
        }
        obj2 = c22684Apk.A04;
        Object obj5 = c22684Apk.A03;
        C0AX.A01(obj);
        obj3 = obj5;
        Throwable th3 = (Throwable) obj;
        Function3 function3 = ((C23222AzG) ((AbstractC27424Cur) c22684Apk.A02)).A01;
        c22684Apk.A03 = th3;
        c22684Apk.A04 = null;
        c22684Apk.A00 = 2;
        if (function3.invoke(obj2, obj3, c22684Apk) != c0ay) {
            th = th3;
            objA0u = C0Es.A00;
            Throwable thA0022 = C0AW.A00(objA0u);
            if (th != null) {
            }
            if (th != null) {
            }
            return C0Es.A00;
        }
        return c0ay;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:38|40|(1:(1:(9:44|71|55|56|61|(1:(1:64))(1:68)|(1:75)|66|67)(2:69|70))(1:50))(4:45|(3:47|(0)|49)|66|67)|51|73|52|(7:54|56|61|(0)(0)|(0)|66|67)|49|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x005d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x005e, code lost:
    
        r1 = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(Object obj, C22684Apk c22684Apk) throws Throwable {
        Object obj2;
        Object obj3;
        Throwable th;
        Object objA0u;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            obj2 = c22684Apk.A01;
            C23221AzF c23221AzF = C23221AzF.A00;
            if (!C24750yX.areEqual(c23221AzF, c23221AzF)) {
                Object obj4 = ((C27564Cxf) c22684Apk.A05).A00.get();
                C24750yX.A0C(obj4);
                c22684Apk.A03 = c23221AzF;
                c22684Apk.A04 = obj2;
                c22684Apk.A00 = 1;
                obj = AbstractC27653CzO.A00(c23221AzF, null, (List) obj4, c22684Apk);
                obj3 = c23221AzF;
                if (obj != c0ay) {
                }
                return c0ay;
            }
            return C0Es.A00;
        }
        if (i != 1) {
            if (i != 2) {
                throw AnonymousClass001.A0N();
            }
            th = (Throwable) c22684Apk.A03;
            try {
                C0AX.A01(obj);
                objA0u = C0Es.A00;
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                Throwable thA00 = C0AW.A00(objA0u);
                if (th != null) {
                }
                if (th != null) {
                }
                return C0Es.A00;
            }
            Throwable thA002 = C0AW.A00(objA0u);
            if (th != null) {
                th = thA002;
            } else if (thA002 != null) {
                AbstractC22810u3.A01(th, thA002);
            }
            if (th != null) {
                throw th;
            }
            return C0Es.A00;
        }
        obj2 = c22684Apk.A04;
        Object obj5 = c22684Apk.A03;
        C0AX.A01(obj);
        obj3 = obj5;
        Throwable th3 = (Throwable) obj;
        Function3 function3 = (Function3) c22684Apk.A02;
        c22684Apk.A03 = th3;
        c22684Apk.A04 = null;
        c22684Apk.A00 = 2;
        if (function3.invoke(obj2, obj3, c22684Apk) != c0ay) {
            th = th3;
            objA0u = C0Es.A00;
            Throwable thA0022 = C0AW.A00(objA0u);
            if (th != null) {
            }
            if (th != null) {
            }
            return C0Es.A00;
        }
        return c0ay;
    }

    public static Object A03(Object obj, C22684Apk c22684Apk) {
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        try {
            if (i == 0) {
                C0AX.A01(obj);
                C113085Ry c113085RyA0a = AbstractC22360AkL.A0a((C5Rw) AbstractC165617oR.A0o(c22684Apk.A04), (ThreadKey) c22684Apk.A05);
                c22684Apk.A00 = 1;
                obj = c113085RyA0a.A01(c22684Apk);
                if (obj == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            ThreadSummary threadSummary = (ThreadSummary) obj;
            C137236bs c137236bs = (C137236bs) c22684Apk.A01;
            if (!GFG.A01((C0X0) c22684Apk.A03, (FbUserSession) c22684Apk.A02, (ThreadKey) c22684Apk.A05, threadSummary, c137236bs)) {
                GFG.A00((FbUserSession) c22684Apk.A02, (ThreadKey) c22684Apk.A05, threadSummary, (C137236bs) c22684Apk.A01);
            }
            return C0Es.A00;
        } catch (Exception unused) {
            GFG.A00((FbUserSession) c22684Apk.A02, (ThreadKey) c22684Apk.A05, null, (C137236bs) c22684Apk.A01);
            return C0Es.A00;
        }
    }

    public static Object A04(Object obj, C22684Apk c22684Apk) {
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            ((AiBotCreationViewModel) c22684Apk.A05).A0Q.D60(C28052DJx.A00);
            AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) c22684Apk.A05;
            C26186CWx c26186CWx = aiBotCreationViewModel.A08;
            Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel);
            AiBotCreationViewModel aiBotCreationViewModel2 = (AiBotCreationViewModel) c22684Apk.A05;
            FbUserSession fbUserSession = aiBotCreationViewModel2.A02;
            C22456Alw c22456Alw = (C22456Alw) c22684Apk.A01;
            BSa bSa = (BSa) c22684Apk.A02;
            C23960BSx c23960BSx = (C23960BSx) c22684Apk.A04;
            BSd bSd = (BSd) c22684Apk.A03;
            String str = aiBotCreationViewModel2.A0B;
            c22684Apk.A00 = 1;
            obj = c26186CWx.A02.A0A(contextA00, fbUserSession, c22456Alw, bSd, bSa, c23960BSx, str, c22684Apk);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
        C29038Dm0 c29038Dm0 = new C29038Dm0(obj, c22684Apk.A05, null, 16);
        c22684Apk.A00 = 2;
        if (AbstractC42681u7.A00(c22684Apk, abstractC63382trA00, c29038Dm0) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    public static Object A05(Object obj, C22684Apk c22684Apk) {
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        C4D0 c4d0 = (C4D0) c22684Apk.A04;
        C22938AuA c22938AuA = new C22938AuA((Uri) c22684Apk.A03, (FbUserSession) c22684Apk.A02, (CreateAvatarDetailsImageHelper) c22684Apk.A05, (InterfaceC09350Kg) null, 28);
        C0AR c0ar = C0AR.A00;
        Integer num = C0RG.A00;
        C4BV[] c4bvArr = {AbstractC42681u7.A01(num, c0ar, c22938AuA, c4d0), AbstractC42681u7.A01(num, c0ar, new C22938AuA((Uri) c22684Apk.A01, (FbUserSession) c22684Apk.A02, (CreateAvatarDetailsImageHelper) c22684Apk.A05, (InterfaceC09350Kg) null, 27), c4d0)};
        c22684Apk.A00 = 1;
        Object objA00 = new C126945yW(c4bvArr).A00(c22684Apk);
        return objA00 == c0ay ? c0ay : objA00;
    }

    public static Object A06(Object obj, C22684Apk c22684Apk) {
        AbstractC191478zr abstractC191478zrA00;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            abstractC191478zrA00 = AbstractC176918Pr.A00(AbstractC165607oQ.A0u((HTN) c22684Apk.A03));
            ThreadKey threadKey = (ThreadKey) c22684Apk.A04;
            if (threadKey == null) {
                CallModel callModel = (CallModel) c22684Apk.A01;
                if (callModel != null) {
                    ThreadInfoMiddlewareV2 threadInfoMiddlewareV2 = (ThreadInfoMiddlewareV2) c22684Apk.A05;
                    FbUserSession fbUserSession = (FbUserSession) c22684Apk.A02;
                    C80113nm c80113nm = (C80113nm) c22684Apk.A03;
                    c22684Apk.A00 = 2;
                    objA00 = ThreadInfoMiddlewareV2.A00(fbUserSession, threadInfoMiddlewareV2, abstractC191478zrA00, c80113nm, callModel, c22684Apk);
                }
                ((C80113nm) c22684Apk.A03).A00.invoke(new C4M8(abstractC191478zrA00));
                return C0Es.A00;
            }
            ThreadInfoMiddlewareV2 threadInfoMiddlewareV22 = (ThreadInfoMiddlewareV2) c22684Apk.A05;
            c22684Apk.A00 = 1;
            objA00 = ThreadInfoMiddlewareV2.A01(threadKey, threadInfoMiddlewareV22, c22684Apk);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1 && i != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        abstractC191478zrA00 = (AbstractC191478zr) objA00;
        ((C80113nm) c22684Apk.A03).A00.invoke(new C4M8(abstractC191478zrA00));
        return C0Es.A00;
    }

    public static Object A07(Object obj, C22684Apk c22684Apk) {
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        C4D0 c4d0 = (C4D0) c22684Apk.A04;
        List list = (List) ((BTP) c22684Apk.A03).A00;
        Object obj2 = c22684Apk.A05;
        Object obj3 = c22684Apk.A01;
        Object obj4 = c22684Apk.A02;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(AbstractC22356AkH.A11(new C22561Ang(obj2, it.next(), obj4, obj3, (InterfaceC09350Kg) null, 20), c4d0));
        }
        c22684Apk.A00 = 1;
        Object objA00 = AbstractC126935yV.A00(arrayListA1R, c22684Apk);
        return objA00 == c0ay ? c0ay : objA00;
    }

    public static Object A08(Object obj, C22684Apk c22684Apk) {
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            C273418w.A0G(((Fh7) c22684Apk.A05).A05);
            long jA0B = C18N.A0B(C1CO.A0A(c22684Apk.A01), 36602269642791078L);
            c22684Apk.A00 = 1;
            if (AbstractC43451vZ.A01(c22684Apk, jA0B) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        C0BN c0bn = (C0BN) c22684Apk.A02;
        if (!c0bn.element) {
            c0bn.element = true;
            C4AO c4ao = (C4AO) ((C03G) c22684Apk.A04).element;
            if (c4ao != null) {
                c4ao.cancel();
            }
            ((InterfaceC36339HOo) c22684Apk.A03).CCQ();
        }
        return C0Es.A00;
    }

    public static Object A09(Object obj, C22684Apk c22684Apk) {
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            C4KY c4ky = (C4KY) c22684Apk.A04;
            C95214d3 c95214d3 = (C95214d3) c22684Apk.A03;
            FbUserSession fbUserSession = (FbUserSession) c22684Apk.A01;
            InterfaceC89604Fx interfaceC89604Fx = (InterfaceC89604Fx) c22684Apk.A02;
            C29684Dwd c29684DwdA01 = C29684Dwd.A01(c95214d3.A0A(fbUserSession, new C28014DIl(c4ky, 4), new C28018DIp(c4ky, 4), interfaceC89604Fx, C273418w.A0E(((AiBotImmersivePreviewFetchService) c22684Apk.A05).A04)), 46);
            c22684Apk.A00 = 1;
            if (AbstractC85313yE.A00(c22684Apk, c29684DwdA01, c4ky) == c0ay) {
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

    public static Object A0A(Object obj, C22684Apk c22684Apk) {
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            LocationSharingCtaHandler locationSharingCtaHandler = (LocationSharingCtaHandler) c22684Apk.A05;
            FbUserSession fbUserSession = (FbUserSession) c22684Apk.A01;
            C118265hN c118265hN = (C118265hN) c22684Apk.A02;
            c22684Apk.A00 = 1;
            objA00 = LocationSharingCtaHandler.A00(fbUserSession, c118265hN, locationSharingCtaHandler, c22684Apk);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        AbstractC63382tr abstractC63382tr = AbstractC26701Ci9.A02;
        if (abstractC63382tr == null) {
            C24750yX.A0O("Main");
            throw C0RU.createAndThrow();
        }
        C22378Ake c22378Ake = new C22378Ake(objA00, c22684Apk.A03, c22684Apk.A04, (InterfaceC09350Kg) null, 19);
        c22684Apk.A00 = 2;
        if (AbstractC42681u7.A00(c22684Apk, abstractC63382tr, c22378Ake) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00d9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x00c1 -> B:96:0x00d7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0B(Object obj, C22684Apk c22684Apk) {
        C4D0 c4d0;
        AbstractC26035CPe abstractC26035CPe;
        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData;
        Exception runtimeException;
        C23227AzL c23227AzL;
        Iterator it;
        C23227AzL c23227AzL2;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            c4d0 = (C4D0) c22684Apk.A01;
            abstractC26035CPe = (AbstractC26035CPe) ((EncryptedBackupsSettingFragmentViewData) c22684Apk.A05).A0S.getValue();
            if (abstractC26035CPe instanceof C43) {
                ((EncryptedBackupsSettingFragmentViewData) c22684Apk.A05).A05(C47.A00);
                C22I c22iA07 = AbstractC22358AkJ.A0M(((EncryptedBackupsSettingFragmentViewData) c22684Apk.A05).A06).A07();
                c22684Apk.A01 = c4d0;
                c22684Apk.A02 = abstractC26035CPe;
                c22684Apk.A00 = 1;
                obj = CompletableFutureExtensionsKt.A00(c22iA07, c22684Apk);
                if (obj == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i == 1) {
            abstractC26035CPe = (AbstractC26035CPe) c22684Apk.A02;
            c4d0 = (C4D0) c22684Apk.A01;
            C0AX.A01(obj);
        } else {
            if (i != 2) {
                c4d0 = (C4D0) c22684Apk.A01;
                C0AX.A01(obj);
                C22494AmY.A02(c22684Apk.A05, c4d0, 12);
                return C0Es.A00;
            }
            it = (Iterator) c22684Apk.A04;
            c23227AzL2 = (C23227AzL) c22684Apk.A03;
            abstractC26035CPe = (AbstractC26035CPe) c22684Apk.A02;
            c4d0 = (C4D0) c22684Apk.A01;
            C0AX.A01(obj);
            if (obj == null) {
                CP8 cp8 = (CP8) obj;
                if (cp8 instanceof C23227AzL) {
                    c23227AzL2 = (C23227AzL) cp8;
                } else if (!(cp8 instanceof C93844aN)) {
                    throw C18N.A16();
                }
                if (it.hasNext()) {
                    encryptedBackupsSettingFragmentViewData = (EncryptedBackupsSettingFragmentViewData) c22684Apk.A05;
                    if (c23227AzL2 != null) {
                        runtimeException = c23227AzL2.A00;
                        if (runtimeException == null) {
                            runtimeException = new RuntimeException();
                        }
                        encryptedBackupsSettingFragmentViewData.A05(new C41(runtimeException));
                        return C0Es.A00;
                    }
                    if (C24750yX.areEqual(encryptedBackupsSettingFragmentViewData.A0S.getValue(), C47.A00)) {
                        ((EncryptedBackupsSettingFragmentViewData) c22684Apk.A05).A05(abstractC26035CPe);
                    }
                    InterfaceC43091uq interfaceC43091uq = ((EncryptedBackupsSettingFragmentViewData) c22684Apk.A05).A0O;
                    CKH ckh = CKH.A05;
                    c22684Apk.A01 = c4d0;
                    c22684Apk.A02 = null;
                    c22684Apk.A03 = null;
                    c22684Apk.A04 = null;
                    c22684Apk.A00 = 3;
                    if (interfaceC43091uq.Cuo(ckh, c22684Apk) == c0ay) {
                        return c0ay;
                    }
                    C22494AmY.A02(c22684Apk.A05, c4d0, 12);
                    return C0Es.A00;
                }
                C22I c22iA0F = AbstractC22358AkJ.A0M(((EncryptedBackupsSettingFragmentViewData) c22684Apk.A05).A06).A0F(((CZH) it.next()).A05);
                c22684Apk.A01 = c4d0;
                c22684Apk.A02 = abstractC26035CPe;
                c22684Apk.A03 = c23227AzL2;
                c22684Apk.A04 = it;
                c22684Apk.A00 = 2;
                obj = CompletableFutureExtensionsKt.A00(c22iA0F, c22684Apk);
                if (obj == c0ay) {
                    return c0ay;
                }
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
            }
        }
        CP8 cp82 = (CP8) obj;
        if (!(cp82 instanceof C93844aN)) {
            encryptedBackupsSettingFragmentViewData = (EncryptedBackupsSettingFragmentViewData) c22684Apk.A05;
            if (!(cp82 instanceof C23227AzL) || (c23227AzL = (C23227AzL) cp82) == null || (runtimeException = c23227AzL.A00) == null) {
                runtimeException = new RuntimeException();
            }
            encryptedBackupsSettingFragmentViewData.A05(new C41(runtimeException));
            return C0Es.A00;
        }
        List list = ((C26063CQg) ((C93844aN) cp82).A00).A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj2 : list) {
            if (((CZH) obj2).A00 == CLS.A0F) {
                arrayListA0t.add(obj2);
            }
        }
        it = arrayListA0t.iterator();
        c23227AzL2 = null;
        if (it.hasNext()) {
        }
    }

    public static Object A0C(Object obj, C22684Apk c22684Apk) {
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            AbstractC47063Mbh.A00((CardDetails) c22684Apk.A02);
            C0VW c0vwA00 = AbstractC07270Ab.A00(NPO.A03(false, null));
            OIB oib = new OIB(0, c22684Apk.A04, c22684Apk.A03, c22684Apk.A01, c22684Apk.A05, c22684Apk.A02);
            c22684Apk.A00 = 1;
            if (c0vwA00.collect(oib, c22684Apk) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        throw AbstractC22352AkD.A0t();
    }

    public static Object A0D(Object obj, C22684Apk c22684Apk) {
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            Object obj2 = c22684Apk.A04;
            ((UpdatableAnimationState) c22684Apk.A02).A00 = C56417S5l.A00((UBN) c22684Apk.A03, (C56417S5l) c22684Apk.A05);
            UpdatableAnimationState updatableAnimationState = (UpdatableAnimationState) c22684Apk.A02;
            Object obj3 = c22684Apk.A05;
            C59828TyK c59828TyK = new C59828TyK(2, obj2, c22684Apk.A01, updatableAnimationState, obj3);
            C59817Ty9 c59817Ty9 = new C59817Ty9(0, c22684Apk.A03, obj3, updatableAnimationState);
            c22684Apk.A00 = 1;
            if (updatableAnimationState.A00(c22684Apk, c59817Ty9, c59828TyK) == c0ay) {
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

    public static Object A0E(Object obj, C22684Apk c22684Apk) {
        Object objA02 = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            MetaAiRepository metaAiRepository = (MetaAiRepository) c22684Apk.A04;
            MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) c22684Apk.A01;
            Context contextA0C = AbstractC22353AkE.A0C(c22684Apk.A02);
            c22684Apk.A00 = 1;
            objA02 = metaAiRepository.A02(contextA0C, mailboxThreadSourceKey, c22684Apk);
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
        C22938AuA c22938AuA = new C22938AuA(c22684Apk.A05, c22684Apk.A03, objA02, (InterfaceC09350Kg) null, 25);
        c22684Apk.A00 = 2;
        if (AbstractC42681u7.A00(c22684Apk, abstractC63382trA00, c22938AuA) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    public static Object A0F(Object obj, C22684Apk c22684Apk) {
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        C4D0 c4d0 = (C4D0) c22684Apk.A04;
        C22645Ap7[] c22645Ap7Arr = (C22645Ap7[]) c22684Apk.A02;
        Object obj2 = c22684Apk.A05;
        Object obj3 = c22684Apk.A03;
        Object obj4 = c22684Apk.A01;
        ArrayList arrayListA0u = AnonymousClass001.A0u(c22645Ap7Arr.length);
        for (C22645Ap7 c22645Ap7 : c22645Ap7Arr) {
            arrayListA0u.add(AbstractC22356AkH.A11(new C22561Ang(obj2, obj3, c22645Ap7, obj4, (InterfaceC09350Kg) null, 11), c4d0));
        }
        c22684Apk.A00 = 1;
        Object objA00 = AbstractC126935yV.A00(arrayListA0u, c22684Apk);
        return objA00 == c0ay ? c0ay : objA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00d1 A[Catch: all -> 0x010b, TRY_ENTER, TryCatch #4 {, blocks: (B:150:0x00d1, B:152:0x00d5, B:153:0x00d7, B:163:0x00f7, B:165:0x00fb, B:166:0x00fd), top: B:186:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00f7 A[Catch: all -> 0x010b, TRY_ENTER, TryCatch #4 {, blocks: (B:150:0x00d1, B:152:0x00d5, B:153:0x00d7, B:163:0x00f7, B:165:0x00fb, B:166:0x00fd), top: B:186:0x0006 }] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.48m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0G(Object obj, C22684Apk c22684Apk) throws Throwable {
        ?? A02;
        U7Z u7zA01;
        List listA00;
        C58610TZj c58610TZj;
        U98 u98;
        Recomposer recomposer;
        InterfaceC880948m interfaceC880948m;
        Recomposer recomposer2;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            u7zA01 = (U7Z) c22684Apk.A04;
            A02 = c22684Apk.A03;
            try {
                C0AX.A01(obj);
                interfaceC880948m = A02;
                u7zA01.dispose();
                recomposer2 = (Recomposer) c22684Apk.A05;
                C0WC c0wc = Recomposer.A0Q;
                synchronized (recomposer2.A0A) {
                    if (recomposer2.A0J == interfaceC880948m) {
                        recomposer2.A0J = null;
                    }
                    Recomposer.A01(recomposer2);
                }
                TNa.A02(((Recomposer) c22684Apk.A05).A07);
                return C0Es.A00;
            } catch (Throwable th) {
                th = th;
                u7zA01.dispose();
                recomposer = (Recomposer) c22684Apk.A05;
                C0WC c0wc2 = Recomposer.A0Q;
                synchronized (recomposer.A0A) {
                    if (recomposer.A0J == A02) {
                        recomposer.A0J = null;
                    }
                    Recomposer.A01(recomposer);
                }
                TNa.A02(((Recomposer) c22684Apk.A05).A07);
                throw th;
            }
        }
        C0AX.A01(obj);
        A02 = AbstractC42901uW.A02(((C4D0) c22684Apk.A03).getCoroutineContext());
        Recomposer recomposer3 = (Recomposer) c22684Apk.A05;
        C0WC c0wc3 = Recomposer.A0Q;
        synchronized (recomposer3.A0A) {
            Throwable th2 = recomposer3.A0B;
            if (th2 != null) {
                throw th2;
            }
            if (((SUM) recomposer3.A0L.getValue()).compareTo(SUM.A07) <= 0) {
                throw AnonymousClass001.A0P("Recomposer shut down");
            }
            if (recomposer3.A0J != null) {
                throw AnonymousClass001.A0P("Recomposer already running");
            }
            recomposer3.A0J = A02;
            Recomposer.A01(recomposer3);
        }
        u7zA01 = TUt.A01(new C59832TyO(c22684Apk.A05, 4));
        TNa.A01(((Recomposer) c22684Apk.A05).A07);
        try {
            Recomposer recomposer4 = (Recomposer) c22684Apk.A05;
            synchronized (recomposer4.A0A) {
                listA00 = Recomposer.A00(recomposer4);
            }
            int size = listA00.size();
            for (int i2 = 0; i2 < size; i2++) {
                C58604TZc c58604TZc = (C58604TZc) ((InterfaceC60165UBv) listA00.get(i2));
                synchronized (c58604TZc.A0A) {
                    for (Object obj2 : c58604TZc.A08.A09) {
                        if ((obj2 instanceof C58610TZj) && (c58610TZj = (C58610TZj) obj2) != null && (u98 = c58610TZj.A05) != null) {
                            u98.BUW(c58610TZj, null);
                        }
                    }
                }
            }
            C22389Akp c22389Akp = new C22389Akp((ECC) c22684Apk.A02, (Function3) c22684Apk.A01, null, 12);
            c22684Apk.A03 = A02;
            c22684Apk.A04 = u7zA01;
            c22684Apk.A00 = 1;
            interfaceC880948m = A02;
            if (AbstractC42831uN.A00(c22684Apk, c22389Akp) == c0ay) {
                return c0ay;
            }
            u7zA01.dispose();
            recomposer2 = (Recomposer) c22684Apk.A05;
            C0WC c0wc4 = Recomposer.A0Q;
            synchronized (recomposer2.A0A) {
            }
        } catch (Throwable th3) {
            th = th3;
            u7zA01.dispose();
            recomposer = (Recomposer) c22684Apk.A05;
            C0WC c0wc22 = Recomposer.A0Q;
            synchronized (recomposer.A0A) {
            }
        }
    }

    public static Object A0H(Object obj, C22684Apk c22684Apk) {
        Object objA0u;
        List listA0j;
        HT4 ht4;
        HT4 ht4A0J;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        try {
            if (i == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, "MESSENGER", "caller"), graphQlQueryParamSetA0U, "params");
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T((FbUserSession) c22684Apk.A02, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BHG.class, null, "GenAIWriteWithAIMetadataQuery", null, "fbandroid", null, -1160979872, 0, 3015236931L, 3015236931L, false, true)));
                c22684Apk.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, c22684Apk);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        ImmutableList immutableListA0x = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BHF.class, -1631618520, 660316417)) == null) ? null : AbstractC165607oQ.A0x(ht4A0J, BHE.class, -701649312, -1519102760);
        if (immutableListA0x != null) {
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
            Iterator<E> it = immutableListA0x.iterator();
            while (it.hasNext()) {
                BHE bhe = (BHE) it.next();
                arrayListA1R.add((bhe.A0k() == null || bhe.A0h(CMN.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1800113246) == null || bhe.A0L(-163755499, BHD.class, 950006262) == null) ? null : new C28175DOz(bhe));
            }
            listA0j = AbstractC12100Xa.A0j(arrayListA1R);
        } else {
            listA0j = C17700kr.A00;
        }
        if (!listA0j.isEmpty()) {
            AbstractC22352AkD.A1V(c22684Apk.A03, ((C27460CvU) C273418w.A0D(((WriteWithAiService) c22684Apk.A05).A03)).A00((FbUserSession) c22684Apk.A02, listA0j));
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0I(Object obj, C22684Apk c22684Apk) {
        BTS bts;
        List list;
        BTS bts2;
        List list2;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            CutoutStickerODMLService cutoutStickerODMLService = (CutoutStickerODMLService) C273418w.A0D(((MagicModBackdropFragmentViewModel) c22684Apk.A05).A05);
            Bitmap bitmap = (Bitmap) c22684Apk.A01;
            List listA07 = C24750yX.A07(c22684Apk.A03);
            c22684Apk.A00 = 1;
            obj = cutoutStickerODMLService.A04(bitmap, listA07, c22684Apk);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        List listA0i = (List) obj;
        CYK cyk = (CYK) c22684Apk.A04;
        PointF pointF = (PointF) c22684Apk.A03;
        C24750yX.A0G(pointF, 0);
        List list3 = cyk.A02;
        if (!list3.isEmpty() && cyk.A00 + 1 < list3.size()) {
            list3.removeAll(list3.subList(cyk.A00 + 1, list3.size()));
        }
        if (list3.isEmpty() || (bts2 = (BTS) AbstractC12100Xa.A0X(list3)) == null || (list2 = (List) bts2.A00) == null) {
            if (listA0i != null) {
            }
            CYK cyk2 = (CYK) c22684Apk.A04;
            bts = (BTS) AbstractC12100Xa.A0a(cyk2.A02, cyk2.A00);
            if (bts != null || (list = (List) bts.A00) == null) {
                MagicModBackdropFragmentViewModel.A04((MagicModBackdropFragmentViewModel) c22684Apk.A05, "Failed to generate mask", true);
            } else {
                MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) c22684Apk.A05;
                EnumC25901CIz enumC25901CIz = EnumC25901CIz.A03;
                EnumC25921CJt enumC25921CJt = EnumC25921CJt.A04;
                boolean zA01 = ((CYK) c22684Apk.A04).A01();
                boolean zA00 = ((CYK) c22684Apk.A04).A00();
                c22684Apk.A00 = 2;
                if (MagicModBackdropFragmentViewModel.A02(null, enumC25921CJt, enumC25901CIz, magicModBackdropFragmentViewModel, list, c22684Apk, zA01, zA00, false) == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (listA0i == null || (listA0i = AbstractC12100Xa.A0i(AbstractC12100Xa.A0e(list2, listA0i))) == null) {
            listA0i = list2;
        }
        list3.add(new BTS(pointF, listA0i));
        cyk.A00 = AnonymousClass001.A05(list3);
        CYK cyk22 = (CYK) c22684Apk.A04;
        bts = (BTS) AbstractC12100Xa.A0a(cyk22.A02, cyk22.A00);
        if (bts != null) {
            MagicModBackdropFragmentViewModel.A04((MagicModBackdropFragmentViewModel) c22684Apk.A05, "Failed to generate mask", true);
        }
        return C0Es.A00;
    }

    public static Object A0J(Object obj, C22684Apk c22684Apk) {
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            Object obj2 = c22684Apk.A05;
            Object obj3 = c22684Apk.A02;
            Object obj4 = c22684Apk.A01;
            c22684Apk.A00 = 1;
            C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c22684Apk);
            c42811uKA0w.BUr(C29966E3h.A00(new CancellationSignal(), 42));
            AbstractC42681u7.A02(null, null, new C22561Ang(obj2, c42811uKA0w, obj3, obj4, (InterfaceC09350Kg) null, 36), AbstractC43061un.A01(AbstractC43031uk.A01()), 3);
            obj = c42811uKA0w.A0F();
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        if (AnonymousClass001.A1U(obj)) {
            boolean zA1V = C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(((C27349Ct9) c22684Apk.A05).A03), 36315726623811686L);
            C27349Ct9 c27349Ct9 = (C27349Ct9) c22684Apk.A05;
            if (zA1V) {
                C22458Aly.A03(c22684Apk.A04, c27349Ct9, AbstractC93754aD.A10(), 10);
            } else {
                AbstractC22357AkI.A0T(c27349Ct9.A06).A07("DEFAULT_EB_UPSELL_PIN_SKIP_CLICK");
            }
            C22448Alo.A02(c22684Apk.A03, AbstractC43061un.A01(AbstractC43031uk.A01()), 17);
        }
        return C0Es.A00;
    }

    public static Object A0K(Object obj, C22684Apk c22684Apk) {
        C23421B7q c23421B7q;
        HT4 ht4A0J;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        C124755u4 c124755u4 = null;
        try {
            try {
                if (i == 0) {
                    C0AX.A01(obj);
                    GamingLoginNativeToSProfileCardComponent gamingLoginNativeToSProfileCardComponent = (GamingLoginNativeToSProfileCardComponent) c22684Apk.A05;
                    FbUserSession fbUserSession = (FbUserSession) c22684Apk.A03;
                    C27614Cyd c27614Cyd = (C27614Cyd) c22684Apk.A04;
                    c22684Apk.A00 = 1;
                    obj = GamingLoginNativeToSProfileCardComponent.A05(fbUserSession, c27614Cyd, gamingLoginNativeToSProfileCardComponent, c22684Apk);
                    if (obj == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                c23421B7q = (C23421B7q) obj;
            } catch (Exception e) {
                GamingLoginNativeToSProfileCardComponent.A06((Context) c22684Apk.A02, e, "Fails to open edit Gaming Profile NT surface");
                B4T.A02(((GamingLoginNativeToSProfileCardComponent) c22684Apk.A05).A03.A01);
                c23421B7q = null;
            }
            C38393IJq c38393IJqA05 = C38677IUs.A05((C41681s6) c22684Apk.A01);
            if (c23421B7q != null && (ht4A0J = C18N.A0J(c23421B7q, C23420B7p.class, -328444477, -1543764997)) != null) {
                TreeJNI treeJNIA0I = ht4A0J.A0I();
                C24750yX.A0C(treeJNIA0I);
                c124755u4 = (C124755u4) treeJNIA0I;
            }
            c38393IJqA05.A2P(c124755u4);
            C27091Coi c27091Coi = new C27091Coi((C27614Cyd) c22684Apk.A04, (GamingLoginNativeToSProfileCardComponent) c22684Apk.A05);
            C28292DTm c28292DTm = new C28292DTm();
            c28292DTm.A00 = c27091Coi;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38393IJqA05.A01.A01 = c28292DTm;
            C38677IUs c38677IUsA2N = c38393IJqA05.A2N();
            C24750yX.A0C(c38677IUsA2N);
            B4T b4t = ((GamingLoginNativeToSProfileCardComponent) c22684Apk.A05).A03.A01;
            LithoView lithoView = b4t.A05;
            if (lithoView != null) {
                lithoView.A11(c38677IUsA2N);
                LithoView lithoView2 = b4t.A05;
                if (lithoView2 != null) {
                    lithoView2.bringToFront();
                    return C0Es.A00;
                }
            }
            C24750yX.A0O("nativeToSEditGamingProfileNTViewContainer");
            throw C0RU.createAndThrow();
        } finally {
            B4T.A02(((GamingLoginNativeToSProfileCardComponent) c22684Apk.A05).A03.A01);
        }
    }

    public static Object A0L(Object obj, C22684Apk c22684Apk) {
        String strA0i;
        EnumC105264ww enumC105264ww;
        EnumC105334x5 enumC105334x5;
        Object objA01 = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        try {
        } catch (Exception e) {
            C18960nH.A0H("MsgrQuicksnapCreationViewModel", "Failed to publish quicksnap", e);
        }
        if (i == 0) {
            C0AX.A01(objA01);
            String strA0i2 = C18P.A0i();
            String str = ((MsgrQuicksnapAudienceList) c22684Apk.A01).A02;
            Uri uri = (Uri) c22684Apk.A02;
            C24750yX.A0G(str, 4);
            MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo = new MsgrQuicksnapCreationInfo();
            msgrQuicksnapCreationInfo.A04 = strA0i2;
            msgrQuicksnapCreationInfo.A03 = "";
            msgrQuicksnapCreationInfo.A05 = "";
            msgrQuicksnapCreationInfo.A02 = str;
            msgrQuicksnapCreationInfo.A00 = uri;
            msgrQuicksnapCreationInfo.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C47765Mnp c47765Mnp = new C47765Mnp();
            strA0i = C18P.A0i();
            enumC105264ww = EnumC105264ww.A02;
            enumC105334x5 = EnumC105334x5.A05;
            c22684Apk.A03 = strA0i;
            c22684Apk.A04 = enumC105264ww;
            c22684Apk.A05 = enumC105334x5;
            c22684Apk.A00 = 1;
            C5I4 c5i4 = c47765Mnp.A00;
            C47R c47rA02 = AbstractC53813Qbn.A02(AbstractC23840wB.A00(MsgrQuicksnapCreationInfo.class), C5I7.A00);
            C24750yX.A0K(c47rA02, AbstractC93724aA.A00(97));
            objA01 = c5i4.A01(msgrQuicksnapCreationInfo, c47rA02);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            }
            enumC105334x5 = (EnumC105334x5) c22684Apk.A05;
            enumC105264ww = (EnumC105264ww) c22684Apk.A04;
            strA0i = (String) c22684Apk.A03;
            C0AX.A01(objA01);
        }
        long jNanoTime = System.nanoTime();
        long jNanoTime2 = System.nanoTime();
        C1519078v c1519078v = new C1519078v(enumC105264ww, enumC105334x5, null, strA0i, (String) objA01, C17700kr.A00, C05A.A0E(), 0, jNanoTime, jNanoTime2);
        MutationEngineImpl mutationEngineImpl = (MutationEngineImpl) C272118f.A01(68081);
        c22684Apk.A03 = null;
        c22684Apk.A04 = null;
        c22684Apk.A05 = null;
        c22684Apk.A00 = 2;
        mutationEngineImpl.A00(c1519078v, c22684Apk);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x006c -> B:50:0x0013). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0M(Object obj, C22684Apk c22684Apk) throws NumberFormatException {
        C4GG c4ggA0e;
        ParticipantInfo participantInfo;
        String str;
        C0AY c0ay = C0AY.A02;
        int i = c22684Apk.A00;
        if (i == 0) {
            C0AX.A01(obj);
            C113085Ry c113085RyA02 = ((C5Rw) C273418w.A0D(((C5QX) c22684Apk.A05).A0E)).A02((ThreadKey) c22684Apk.A03);
            c113085RyA02.A02 = true;
            c22684Apk.A00 = 1;
            obj = c113085RyA02.A01(c22684Apk);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                c4ggA0e = (C4GG) c22684Apk.A04;
                C0AX.A01(obj);
                Note note = (Note) obj;
                if (note != null) {
                    ((Function2) c22684Apk.A01).invoke(note, AbstractC22352AkD.A0l(note.A04));
                }
                while (c4ggA0e.hasNext()) {
                    ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
                    if (threadParticipantA0j.A05.A0G != null && !C24750yX.areEqual(((FbUserSessionImpl) ((C5QX) c22684Apk.A05).A00).A00, threadParticipantA0j.A05.A0G.f3830id) && (participantInfo = threadParticipantA0j.A05) != null && (str = participantInfo.A0G.f3830id) != null) {
                        EB7 eb7 = (EB7) C273418w.A0D(((C5QX) c22684Apk.A05).A0D);
                        long j = Long.parseLong(str);
                        c22684Apk.A04 = c4ggA0e;
                        c22684Apk.A00 = 2;
                        obj = eb7.ATk(c22684Apk, j);
                        if (obj == c0ay) {
                            return c0ay;
                        }
                        Note note2 = (Note) obj;
                        if (note2 != null) {
                        }
                        while (c4ggA0e.hasNext()) {
                        }
                    }
                }
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        c4ggA0e = C18N.A0e(((ThreadSummary) obj).A1B);
        while (c4ggA0e.hasNext()) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:549:0x0566, code lost:
    
        if (p000X.AbstractC85313yE.A00(r22, r5, r2) != r1) goto L647;
     */
    /* JADX WARN: Code restructure failed: missing block: B:640:0x07d4, code lost:
    
        if (r0 != r2) goto L647;
     */
    /* JADX WARN: Removed duplicated region for block: B:423:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0635 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:641:0x07d6 A[PHI: r2
      0x07d6: PHI (r2v99 java.lang.Object) = (r2v3 java.lang.Object), (r2v13 java.lang.Object), (r2v28 java.lang.Object), (r2v100 java.lang.Object) binds: [B:632:0x0767, B:619:0x0710, B:580:0x0633, B:640:0x07d4] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0N(Object obj, C22684Apk c22684Apk, int i) throws Throwable {
        InterfaceC880948m interfaceC880948mA02;
        Object objAAi;
        Object objA02;
        C48M c48m;
        Device device;
        C0BN c0bn;
        C0AY c0ay;
        int i2;
        C4D0 c4d0;
        Function2 repositoryHelperKt$getAttachmentListFromPhotos$2$attachments$1;
        Uri uriA00;
        Object objA00;
        AbstractC40741JQk abstractC40741JQk;
        InterfaceC44143Krn interfaceC44143Krn;
        J8X j8x;
        C23625BFm c23625BFm;
        C23624BFl c23624BFl;
        C23623BFk c23623BFk;
        Object kod;
        Object objRepeatOnLifecycle;
        C2JG c2jg;
        Object spannedString;
        int i3;
        C4KY c4ky;
        Function0 c187098rB;
        A4Z a4z;
        boolean z;
        MI9 mi9;
        Object objAAi2 = obj;
        switch (i) {
            case 28:
                C0AY c0ay2 = C0AY.A02;
                int i4 = c22684Apk.A00;
                if (i4 == 0) {
                    C0AX.A01(objAAi2);
                    C4D0 c4d02 = (C4D0) c22684Apk.A04;
                    C122715q4 c122715q4A11 = AbstractC22356AkH.A11(new C22471AmB(c22684Apk.A03, c22684Apk.A01, c22684Apk.A05, null, 6), c4d02);
                    interfaceC880948mA02 = AbstractC42681u7.A02(null, null, new C22556Anb(c22684Apk.A01, c22684Apk.A02, (InterfaceC09350Kg) null, 8), c4d02, 3);
                    c22684Apk.A04 = interfaceC880948mA02;
                    c22684Apk.A00 = 1;
                    objAAi2 = c122715q4A11.AAi(c22684Apk);
                    if (objAAi2 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    interfaceC880948mA02 = (InterfaceC880948m) c22684Apk.A04;
                    C0AX.A01(objAAi2);
                }
                interfaceC880948mA02.ADv(null);
                return objAAi2;
            case 29:
                objA00 = C0AY.A02;
                int i5 = c22684Apk.A00;
                i3 = 1;
                if (i5 == 0) {
                    C0AX.A01(objAAi2);
                    c4ky = (C4KY) c22684Apk.A04;
                    C32787Fbn c32787Fbn = (C32787Fbn) c22684Apk.A05;
                    C46110LqZ c46110LqZ = (C46110LqZ) c22684Apk.A03;
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(58);
                    String str = c46110LqZ.A05;
                    C24750yX.A0G(str, 0);
                    c58472jeA0H.A0A("query", str);
                    String str2 = c46110LqZ.A00;
                    String strA00 = C18M.A00(553);
                    C24750yX.A0G(str2, 0);
                    c58472jeA0H.A0A(strA00, str2);
                    String str3 = c46110LqZ.A01;
                    C24750yX.A0G(str3, 0);
                    c58472jeA0H.A0A("session_id", str3);
                    List list = (List) c46110LqZ.A04;
                    C24750yX.A0G(list, 0);
                    c58472jeA0H.A0B("supported_types", list);
                    c58472jeA0H.A0B("selected_filters", (List) c46110LqZ.A03);
                    String str4 = c46110LqZ.A02;
                    C24750yX.A0G(str4, 0);
                    c58472jeA0H.A0A("surface_type", str4);
                    graphQlQueryParamSetA0U.A01(c58472jeA0H, "request");
                    graphQlQueryParamSetA0U.A05("initial_count", 1);
                    graphQlQueryParamSetA0U.A06("label", "unused");
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23760BKr.class, null, "MessagingSearchQuery", null, "fbandroid", null, -1404307716, 0, 3500036035L, 3500036035L, false, true));
                    C273418w.A0G(c32787Fbn.A04);
                    ((AbstractC91064Mx) c84793wtA0F).A03 = C18N.A0B(AbstractC93734aB.A0o(c32787Fbn.A01, 0), 72623559058458013L);
                    C32787Fbn c32787Fbn2 = (C32787Fbn) c22684Apk.A05;
                    Object obj2 = c22684Apk.A01;
                    Object obj3 = c22684Apk.A02;
                    C34867Ggi c34867Ggi = new C34867Ggi(3, obj2, c4ky, c32787Fbn2, obj3);
                    C28008DIf c28008DIf = new C28008DIf(c4ky, obj3, 2);
                    C1OB c1obA02 = C1O9.A02(c32787Fbn2.A01);
                    C32787Fbn c32787Fbn3 = (C32787Fbn) c22684Apk.A05;
                    C273418w.A0G(c32787Fbn3.A04);
                    c187098rB = new C187098rB(c1obA02.ASc(c28008DIf, c34867Ggi, c84793wtA0F, C273418w.A0E(C18N.A1X(AbstractC93734aB.A0o(c32787Fbn3.A01, 0), 72342084082344151L) ? c32787Fbn3.A03 : c32787Fbn3.A02)), 41);
                    c22684Apk.A00 = i3;
                    break;
                } else {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi2);
                    return C0Es.A00;
                }
            case 30:
                c0ay = C0AY.A02;
                int i6 = c22684Apk.A00;
                i2 = 1;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi2);
                    return obj;
                }
                C0AX.A01(objAAi2);
                c4d0 = (C4D0) c22684Apk.A05;
                repositoryHelperKt$getAttachmentListFromPhotos$2$attachments$1 = new RepositoryHelperKt$getAttachmentListFromPhotos$2$attachments$1((Photos) c22684Apk.A03, (C183888l0) c22684Apk.A02, (C123075qq) c22684Apk.A04, (C41739Jmk) c22684Apk.A01, null);
                C122715q4 c122715q4A112 = AbstractC22356AkH.A11(repositoryHelperKt$getAttachmentListFromPhotos$2$attachments$1, c4d0);
                c22684Apk.A00 = i2;
                objAAi = c122715q4A112.AAi(c22684Apk);
                return objAAi != c0ay ? c0ay : objAAi;
            case 31:
                C0AY c0ay3 = C0AY.A02;
                int i7 = c22684Apk.A00;
                if (i7 == 0) {
                    C0AX.A01(objAAi2);
                    uriA00 = RepositoryHelperKt.A00(((SharedMedia) c22684Apk.A03).A03.A0G, (C123075qq) c22684Apk.A04);
                    if (uriA00 == null) {
                        return C17700kr.A00;
                    }
                    C41739Jmk c41739Jmk = (C41739Jmk) c22684Apk.A01;
                    String strA03 = C24750yX.A03(uriA00);
                    c22684Apk.A05 = uriA00;
                    c22684Apk.A00 = 1;
                    objAAi2 = RepositoryHelperKt.A03(c41739Jmk, strA03, c22684Apk);
                    if (objAAi2 == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    uriA00 = (Uri) c22684Apk.A05;
                    C0AX.A01(objAAi2);
                }
                C5VS c5vsA00 = C5VS.A00();
                MediaResource mediaResource = ((SharedMedia) c22684Apk.A03).A03;
                C24750yX.A0C(mediaResource);
                c5vsA00.A08(mediaResource);
                c5vsA00.A03(uriA00);
                return RepositoryHelperKt.A04(new MediaResourceList(C24750yX.A07(AbstractC93734aB.A0p(c5vsA00))), (C183888l0) c22684Apk.A02, (byte[]) objAAi2);
            case 32:
                c0ay = C0AY.A02;
                int i8 = c22684Apk.A00;
                i2 = 1;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi2);
                    return obj;
                }
                C0AX.A01(objAAi2);
                c4d0 = (C4D0) c22684Apk.A04;
                repositoryHelperKt$getAttachmentListFromPhotos$2$attachments$1 = new C29049DmB(c22684Apk.A01, c22684Apk.A05, c22684Apk.A02, c22684Apk.A03, null, 20);
                C122715q4 c122715q4A1122 = AbstractC22356AkH.A11(repositoryHelperKt$getAttachmentListFromPhotos$2$attachments$1, c4d0);
                c22684Apk.A00 = i2;
                objAAi = c122715q4A1122.AAi(c22684Apk);
                if (objAAi != c0ay) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C0AY c0ay4 = C0AY.A02;
                int i9 = c22684Apk.A00;
                try {
                    if (i9 == 0) {
                        C0AX.A01(objAAi2);
                        a4z = (A4Z) c22684Apk.A05;
                        Capabilities capabilities = A4Z.A0B;
                        C113085Ry c113085RyA0a = AbstractC22360AkL.A0a((C5Rw) C273418w.A0D(a4z.A07), (ThreadKey) c22684Apk.A02);
                        c22684Apk.A03 = a4z;
                        c22684Apk.A04 = a4z;
                        c22684Apk.A00 = 1;
                        objAAi2 = c113085RyA0a.A01(c22684Apk);
                        if (objAAi2 == c0ay4) {
                            return c0ay4;
                        }
                    } else {
                        if (i9 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        a4z = (A4Z) c22684Apk.A04;
                        C0AX.A01(objAAi2);
                    }
                    ThreadSummary threadSummary = (ThreadSummary) objAAi2;
                    Capabilities capabilities2 = A4Z.A0B;
                    a4z.A02 = threadSummary;
                    ThreadSummary threadSummary2 = ((A4Z) c22684Apk.A05).A02;
                    if (threadSummary2 != null) {
                        ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary2);
                        if (threadParticipantA02 != null) {
                            if (threadParticipantA02.A01() != C2LD.A0L) {
                                ParticipantInfo participantInfo = threadParticipantA02.A05;
                                Capabilities capabilities3 = participantInfo != null ? participantInfo.A0I : null;
                                z = false;
                                if (C24750yX.areEqual(capabilities3, A4Z.A0B)) {
                                }
                                if (!z) {
                                    ((A4Z) c22684Apk.A05).A00 = AbstractC93734aB.A09(threadParticipantA02.A05.A0G.f3830id);
                                    A4Z a4z2 = (A4Z) c22684Apk.A05;
                                    ((C23K) C273418w.A0D(a4z2.A06)).A00(a4z2.A08);
                                }
                                return C0Es.A00;
                            }
                            z = true;
                            if (!z) {
                            }
                            return C0Es.A00;
                        }
                        if ((threadParticipantA02 != null ? threadParticipantA02.A01() : null) == C2LD.A06) {
                            A4Z a4z3 = (A4Z) c22684Apk.A05;
                            ThreadSummary threadSummary3 = a4z3.A02;
                            if (threadSummary3 != null) {
                                A4Z.A00((C0X0) c22684Apk.A01, threadSummary3, a4z3, null);
                            }
                        }
                        return C0Es.A00;
                    }
                    C24750yX.A0O("threadSummary");
                    throw C0RU.createAndThrow();
                } catch (Exception unused) {
                    return C0Es.A00;
                }
            case 34:
                C0AY c0ay5 = C0AY.A02;
                int i10 = c22684Apk.A00;
                try {
                    if (i10 == 0) {
                        C0AX.A01(objAAi2);
                        QuoteControllerCoro quoteControllerCoro = (QuoteControllerCoro) c22684Apk.A05;
                        BRR brr = (BRR) c22684Apk.A04;
                        Map map = (Map) c22684Apk.A01;
                        c22684Apk.A00 = 1;
                        objAAi2 = QuoteControllerCoro.A00(quoteControllerCoro, brr, map, c22684Apk);
                        if (objAAi2 == c0ay5) {
                            return c0ay5;
                        }
                    } else {
                        if (i10 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objAAi2);
                    }
                    C03R c03r = (C03R) objAAi2;
                    ((Function2) c22684Apk.A02).invoke((BRR) c03r.first, (Map) c03r.second);
                } catch (Throwable th) {
                    if (th instanceof C7Ms) {
                        mi9 = MI9.A0V;
                    } else {
                        String strValueOf = th instanceof LGD ? String.valueOf(th.error.A00()) : null;
                        mi9 = C24750yX.areEqual(strValueOf, "1383118") ? MI9.A0B : C24750yX.areEqual(strValueOf, "1383248") ? MI9.A0C : MI9.A0M;
                    }
                    InterfaceC30130E9q interfaceC30130E9q = (InterfaceC30130E9q) c22684Apk.A03;
                    if (interfaceC30130E9q != null) {
                        interfaceC30130E9q.CNP(mi9);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0AY c0ay6 = C0AY.A02;
                int i11 = c22684Apk.A00;
                if (i11 == 0) {
                    C0AX.A01(objAAi2);
                    C273418w c273418w = (C273418w) c22684Apk.A03;
                    List list2 = DHX.A0E;
                    NNN nnn = (NNN) C273418w.A0D(c273418w);
                    FbUserSession fbUserSession = (FbUserSession) c22684Apk.A02;
                    ImmutableList immutableListA00 = AbstractC26548CfW.A00((C23861BOo) c22684Apk.A04);
                    c22684Apk.A00 = 1;
                    if (AbstractC126935yV.A00(nnn.A03(fbUserSession, immutableListA00), c22684Apk) == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objAAi2);
                        return obj;
                    }
                    C0AX.A01(objAAi2);
                }
                AbstractC63382tr abstractC63382trA02 = AbstractC43031uk.A02(C0RG.A01);
                C29049DmB c29049DmB = new C29049DmB(c22684Apk.A01, c22684Apk.A05, c22684Apk.A02, c22684Apk.A04, null, 25);
                c22684Apk.A00 = 2;
                objA00 = AbstractC42681u7.A00(c22684Apk, abstractC63382trA02, c29049DmB);
                return objA00 == c0ay6 ? c0ay6 : objA00;
            case 36:
                C0AY c0ay7 = C0AY.A02;
                int i12 = c22684Apk.A00;
                if (i12 == 0) {
                    C0AX.A01(objAAi2);
                    EB7 eb7 = (EB7) AbstractC165617oR.A0o(c22684Apk.A02);
                    ImmutableList immutableList = (ImmutableList) c22684Apk.A04;
                    C24750yX.A0F(immutableList);
                    NotesAudienceListType notesAudienceListType = (NotesAudienceListType) c22684Apk.A01;
                    c22684Apk.A00 = 1;
                    objAAi2 = eb7.DHr(notesAudienceListType, immutableList, c22684Apk);
                    if (objAAi2 == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi2);
                }
                if (AnonymousClass001.A1U(objAAi2)) {
                    C23353B4z c23353B4z = (C23353B4z) c22684Apk.A05;
                    int i13 = C23353B4z.A0H;
                    Function1 function1 = c23353B4z.A0C;
                    if (function1 == null) {
                        C24750yX.A0O("updatePreferenceFragmentAudienceCallback");
                        throw C0RU.createAndThrow();
                    }
                    function1.invoke(c22684Apk.A03);
                    C23353B4z.A01((C23353B4z) c22684Apk.A05);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (c22684Apk.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objAAi2);
                C49193Nj6 c49193Nj6 = (C49193Nj6) c22684Apk.A05;
                FbUserSession fbUserSession2 = (FbUserSession) c22684Apk.A02;
                C26133CTe c26133CTe = (C26133CTe) c22684Apk.A03;
                String str5 = c26133CTe.A00;
                String str6 = c26133CTe.A01;
                String str7 = c26133CTe.A02;
                objAAi = null;
                String str8 = C49193Nj6.__redex_internal_original_name;
                Uri uriA0F = AbstractC93734aB.A0F(str7);
                ImmutableMap immutableMap = C112425Or.A06;
                C112425Or c112425Or = new C112425Or(uriA0F, CallerContext.A06(c49193Nj6.getClass()), new O0Z(fbUserSession2, c49193Nj6, str5, str6));
                String host = uriA0F.getHost();
                if (host == null || host.length() == 0) {
                    objA02 = null;
                } else {
                    try {
                        objA02 = ((C60262oM) C273418w.A0D(c49193Nj6.A01)).A02(c112425Or);
                    } catch (IOException e) {
                        throw AnonymousClass001.A0U(e);
                    }
                }
                if (objA02 != null) {
                    ((C48112Mtw) C273418w.A0D(((C49193Nj6) c22684Apk.A05).A04)).A00.put(c22684Apk.A04, objA02);
                    C48112Mtw c48112Mtw = (C48112Mtw) C273418w.A0D(((C49193Nj6) c22684Apk.A05).A04);
                    try {
                        ((C47P) c48112Mtw.A02.get()).A0X(c48112Mtw.A03, AnonymousClass001.A0v(c48112Mtw.A00.snapshot().values()));
                        return objA02;
                    } catch (IOException e2) {
                        ((C0NH) c48112Mtw.A01.get()).softReport("FontResourceCache", "Failed to save font resource cache file fontResourceCache.json", e2);
                        return objA02;
                    }
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                objA00 = C0AY.A02;
                int i14 = c22684Apk.A00;
                i3 = 1;
                if (i14 == 0) {
                    C0AX.A01(objAAi2);
                    c4ky = (C4KY) c22684Apk.A04;
                    c187098rB = C29675DwU.A00(((C95214d3) c22684Apk.A03).A0A((FbUserSession) c22684Apk.A01, new C28014DIl(c4ky, 21), new C28018DIp(c4ky, 21), (InterfaceC89604Fx) c22684Apk.A02, C273418w.A0E(((C27196CqR) c22684Apk.A05).A00)), 7);
                    c22684Apk.A00 = i3;
                    break;
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi2);
                    return C0Es.A00;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (c22684Apk.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objAAi2);
                C4D0 c4d03 = (C4D0) c22684Apk.A04;
                AbstractC42681u7.A02(null, null, new C29049DmB(c22684Apk.A01, c22684Apk.A05, c22684Apk.A02, c22684Apk.A03, null, 32), c4d03, 3);
                AbstractC22363AkO.A1Z(c22684Apk.A01, c4d03, 24);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C0AY c0ay8 = C0AY.A02;
                int i15 = c22684Apk.A00;
                if (i15 == 0) {
                    C0AX.A01(objAAi2);
                    RichResponseInlineEntityManagerImpl richResponseInlineEntityManagerImpl = (RichResponseInlineEntityManagerImpl) c22684Apk.A02;
                    Context contextA09 = AbstractC165617oR.A09(c22684Apk.A05);
                    CharSequence charSequence = (CharSequence) c22684Apk.A01;
                    List list3 = (List) c22684Apk.A03;
                    c22684Apk.A00 = 1;
                    objAAi2 = richResponseInlineEntityManagerImpl.A03(contextA09, charSequence, list3, c22684Apk);
                    if (objAAi2 == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi2);
                }
                ((C2JG) c22684Apk.A04).A03(new SpannableString((CharSequence) objAAi2));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0AY c0ay9 = C0AY.A02;
                int i16 = c22684Apk.A00;
                if (i16 == 0) {
                    C0AX.A01(objAAi2);
                    abstractC40741JQk = (AbstractC40741JQk) c22684Apk.A04;
                    MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator = (MDCoreDeltaHandlingOrchestrator) c22684Apk.A05;
                    c22684Apk.A04 = abstractC40741JQk;
                    c22684Apk.A00 = 1;
                    if (MDCoreDeltaHandlingOrchestrator.A00(abstractC40741JQk, mDCoreDeltaHandlingOrchestrator, c22684Apk) == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    abstractC40741JQk = (AbstractC40741JQk) c22684Apk.A04;
                    C0AX.A01(objAAi2);
                }
                if (!abstractC40741JQk.A01 && (interfaceC44143Krn = (InterfaceC44143Krn) ((BSM) ((C03G) c22684Apk.A02).element).A01) != null && (j8x = ((MDCoreDeltaHandlingOrchestrator) c22684Apk.A05).A02) != null) {
                    j8x.A00(interfaceC44143Krn);
                }
                new String((byte[]) c22684Apk.A01, AnonymousClass062.A05);
                C41015Jam.A00(AppContext.A00());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C0AY c0ay10 = C0AY.A02;
                int i17 = c22684Apk.A00;
                try {
                    if (i17 == 0) {
                        C0AX.A01(objAAi2);
                        Object obj4 = c22684Apk.A05;
                        SettableFuture settableFutureA06 = C1O9.A02((FbUserSession) c22684Apk.A02).A06((AbstractC91064Mx) c22684Apk.A03);
                        c22684Apk.A05 = obj4;
                        c22684Apk.A00 = 1;
                        objAAi2 = C5L7.A00(settableFutureA06, c22684Apk);
                        if (objAAi2 == c0ay10) {
                            return c0ay10;
                        }
                    } else {
                        if (i17 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objAAi2);
                    }
                    C23626BFn c23626BFn = (C23626BFn) ((AbstractC1519679d) ((GraphQLResult) objAAi2)).A03;
                    if (c23626BFn == null || (c23625BFm = (C23625BFm) c23626BFn.A0L(145842664, C23625BFm.class, 314600238)) == null || (c23624BFl = (C23624BFl) c23625BFm.A0L(-340323263, C23624BFl.class, 876216364)) == null || (c23623BFk = (C23623BFk) c23624BFl.A0W(C23623BFk.class, 1953093870, -1615134667, -209727168)) == null) {
                        ((C0WC) c22684Apk.A04).D60(KOE.A00);
                    } else {
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c23623BFk, C23622BFj.class, -413102376, -1112369728);
                        C0WC c0wc = (C0WC) c22684Apk.A04;
                        if (immutableListA0x.isEmpty()) {
                            kod = KOE.A00;
                        } else {
                            C23621BFi c23621BFi = (C23621BFi) ((C23622BFj) AbstractC12100Xa.A0U(immutableListA0x)).A0L(3556653, C23621BFi.class, 943498753);
                            kod = new KOD(c23621BFi != null ? c23621BFi.A0t(-340323263) : null);
                        }
                        c0wc.D60(kod);
                    }
                } catch (Exception unused2) {
                    ((C0WC) c22684Apk.A04).D60(KOE.A00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                objAAi = C0AY.A02;
                int i18 = c22684Apk.A00;
                if (i18 == 0) {
                    C0AX.A01(objAAi2);
                    Lifecycle lifecycle = (Lifecycle) c22684Apk.A04;
                    Lifecycle.State state = Lifecycle.State.CREATED;
                    C29049DmB c29049DmB2 = new C29049DmB(c22684Apk.A01, c22684Apk.A05, c22684Apk.A02, c22684Apk.A03, null, 41);
                    c22684Apk.A00 = 1;
                    objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c29049DmB2, c22684Apk);
                    break;
                } else {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi2);
                    return C0Es.A00;
                }
            case 44:
                C0AY c0ay11 = C0AY.A02;
                int i19 = c22684Apk.A00;
                if (i19 == 0) {
                    C0AX.A01(objAAi2);
                    List list4 = ((IR3) c22684Apk.A05).A07;
                    if (list4 == null || list4.isEmpty()) {
                        if (!C24750yX.areEqual(AbstractC22352AkD.A0n(c22684Apk.A03), c22684Apk.A02)) {
                            c2jg = (C2JG) c22684Apk.A03;
                            spannedString = c22684Apk.A02;
                            c2jg.A03(spannedString);
                        }
                        return C0Es.A00;
                    }
                    RichResponseInlineEntityManagerImpl richResponseInlineEntityManagerImpl2 = (RichResponseInlineEntityManagerImpl) c22684Apk.A01;
                    Context contextA092 = AbstractC165617oR.A09(c22684Apk.A04);
                    SpannedString spannedString2 = (SpannedString) c22684Apk.A02;
                    List list5 = ((IR3) c22684Apk.A05).A07;
                    c22684Apk.A00 = 1;
                    objAAi2 = richResponseInlineEntityManagerImpl2.A03(contextA092, spannedString2, list5, c22684Apk);
                    if (objAAi2 == c0ay11) {
                        return c0ay11;
                    }
                } else {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi2);
                }
                c2jg = (C2JG) c22684Apk.A03;
                spannedString = new SpannedString((CharSequence) objAAi2);
                c2jg.A03(spannedString);
                return C0Es.A00;
            case 45:
                objAAi = C0AY.A02;
                int i20 = c22684Apk.A00;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi2);
                    return obj;
                }
                C0AX.A01(objAAi2);
                BluetoothGatt bluetoothGatt = (BluetoothGatt) c22684Apk.A04;
                ((C03G) c22684Apk.A01).element = bluetoothGatt;
                GattHandler gattHandler = (GattHandler) c22684Apk.A05;
                Object obj5 = c22684Apk.A03;
                Object obj6 = c22684Apk.A02;
                c22684Apk.A00 = 1;
                C39705ItX c39705ItX = C39705ItX.A00;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("LOW: [session=");
                sbA0k.append(obj5);
                c39705ItX.mo0d("GattHandler", AnonymousClass001.A0e("] Negotiating MTU 512", sbA0k));
                Object objA002 = GattHandler.A00(bluetoothGatt, gattHandler, c22684Apk, new C43309Kct(obj6, bluetoothGatt, obj5, null, 6));
                if (objA002 != objAAi) {
                    return objA002;
                }
                break;
            case 46:
                C0AY c0ay12 = C0AY.A02;
                int i21 = c22684Apk.A00;
                if (i21 == 0) {
                    C0AX.A01(objAAi2);
                    Device device2 = (Device) c22684Apk.A05;
                    c48m = device2.A0Q;
                    device = device2;
                    c0bn = (C0BN) c22684Apk.A01;
                    c22684Apk.A02 = c48m;
                    c22684Apk.A03 = device2;
                    c22684Apk.A04 = c0bn;
                    c22684Apk.A00 = 1;
                    if (c48m.Bej(c22684Apk) == c0ay12) {
                        return c0ay12;
                    }
                } else {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c0bn = (C0BN) c22684Apk.A04;
                    device = (Device) c22684Apk.A03;
                    c48m = (C48M) c22684Apk.A02;
                    C0AX.A01(objAAi2);
                }
                try {
                    Device.A07(device);
                    EnumC39827IvY enumC39827IvY = device.A0S;
                    if (enumC39827IvY != null) {
                        int iOrdinal = enumC39827IvY.ordinal();
                        boolean z2 = true;
                        if (iOrdinal != 4 && iOrdinal != 5) {
                            z2 = false;
                        }
                        if (z2) {
                            InterfaceC880948m interfaceC880948m = device.A0C;
                            if (interfaceC880948m != null) {
                                interfaceC880948m.ADv(null);
                            }
                            device.A0C = AbstractC42681u7.A02(null, null, new C43328KdV(device, null, 23), device.A0P, 3);
                            c0bn.element = true;
                            return C0Es.A00;
                        }
                    }
                    WarpLog.Companion.m483i(AbstractC36434HSp.A00(256), "Not scheduling retry. Link is not connected.");
                    device.A0O.set(false);
                    return C0Es.A00;
                } finally {
                    c48m.DGa(null);
                }
            case 47:
                if (c22684Apk.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objAAi2);
                MVV mvv = (MVV) c22684Apk.A05;
                mvv.A00.DBu((C51316OqH) c22684Apk.A01, (C44926LCt) c22684Apk.A02, new DIU(3, mvv, c22684Apk.A03, c22684Apk.A04));
                return C0Es.A00;
            default:
                objAAi = C0AY.A02;
                int i22 = c22684Apk.A00;
                if (i22 == 0) {
                    C0AX.A01(objAAi2);
                    MVV mvv2 = (MVV) c22684Apk.A05;
                    AbstractC63382tr abstractC63382tr = mvv2.A05;
                    C22684Apk c22684Apk2 = new C22684Apk(c22684Apk.A04, mvv2, c22684Apk.A01, c22684Apk.A03, c22684Apk.A02, (InterfaceC09350Kg) null, 47);
                    c22684Apk.A00 = 1;
                    objRepeatOnLifecycle = AbstractC42681u7.A00(c22684Apk, abstractC63382tr, c22684Apk2);
                    break;
                } else {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi2);
                    return C0Es.A00;
                }
        }
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        int i2;
        Object obj10;
        Object obj11;
        Object obj12;
        int i3;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        int i4;
        Object obj17;
        Object obj18;
        Object obj19;
        Object obj20;
        Object obj21;
        int i5;
        switch (this.f997$t) {
            case 0:
                obj2 = this.A02;
                obj3 = this.A05;
                obj4 = this.A03;
                obj5 = this.A01;
                i = 0;
                C22684Apk c22684Apk = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk.A04 = obj;
                return c22684Apk;
            case 1:
                obj6 = this.A04;
                obj7 = this.A01;
                obj8 = this.A02;
                obj9 = this.A03;
                i2 = 1;
                C22684Apk c22684Apk2 = new C22684Apk(obj6, obj7, obj8, obj9, interfaceC09350Kg, i2);
                c22684Apk2.A05 = obj;
                return c22684Apk2;
            case 2:
                obj3 = this.A05;
                obj2 = this.A02;
                obj5 = this.A01;
                obj4 = this.A03;
                i = 2;
                C22684Apk c22684Apk3 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk3.A04 = obj;
                return c22684Apk3;
            case 3:
                C22684Apk c22684Apk4 = new C22684Apk(this.A05, this.A01, this.A02, interfaceC09350Kg, 3);
                c22684Apk4.A03 = obj;
                return c22684Apk4;
            case 4:
                obj8 = this.A02;
                obj9 = this.A03;
                obj7 = this.A01;
                obj6 = this.A04;
                i2 = 4;
                C22684Apk c22684Apk22 = new C22684Apk(obj6, obj7, obj8, obj9, interfaceC09350Kg, i2);
                c22684Apk22.A05 = obj;
                return c22684Apk22;
            case 5:
                obj10 = this.A01;
                obj11 = this.A05;
                obj12 = this.A02;
                i3 = 5;
                return new C22684Apk(obj11, obj10, obj12, interfaceC09350Kg, i3);
            case 6:
                obj10 = this.A01;
                obj11 = this.A05;
                obj12 = this.A02;
                i3 = 6;
                return new C22684Apk(obj11, obj10, obj12, interfaceC09350Kg, i3);
            case 7:
                obj17 = this.A01;
                obj18 = this.A02;
                obj19 = this.A04;
                obj20 = this.A03;
                obj21 = this.A05;
                i5 = 7;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 8:
                obj2 = this.A02;
                obj3 = this.A05;
                obj4 = this.A03;
                obj5 = this.A01;
                i = 8;
                C22684Apk c22684Apk32 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk32.A04 = obj;
                return c22684Apk32;
            case 9:
                obj5 = this.A01;
                obj2 = this.A02;
                obj3 = this.A05;
                obj4 = this.A03;
                i = 9;
                C22684Apk c22684Apk322 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk322.A04 = obj;
                return c22684Apk322;
            case 10:
                obj21 = this.A05;
                obj20 = this.A03;
                obj18 = this.A02;
                obj19 = this.A04;
                obj17 = this.A01;
                i5 = 10;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 11:
                obj21 = this.A05;
                obj17 = this.A01;
                obj18 = this.A02;
                obj19 = this.A04;
                obj20 = this.A03;
                i5 = 11;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 12:
                obj4 = this.A03;
                obj5 = this.A01;
                obj2 = this.A02;
                obj3 = this.A05;
                i = 12;
                C22684Apk c22684Apk3222 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk3222.A04 = obj;
                return c22684Apk3222;
            case 13:
                obj4 = this.A03;
                obj3 = this.A05;
                obj5 = this.A01;
                obj2 = this.A02;
                i = 13;
                C22684Apk c22684Apk32222 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk32222.A04 = obj;
                return c22684Apk32222;
            case 14:
                obj19 = this.A04;
                obj17 = this.A01;
                obj18 = this.A02;
                obj20 = this.A03;
                obj21 = this.A05;
                i5 = 14;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 15:
                obj3 = this.A05;
                obj2 = this.A02;
                obj4 = this.A03;
                obj5 = this.A01;
                i = 15;
                C22684Apk c22684Apk322222 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk322222.A04 = obj;
                return c22684Apk322222;
            case 16:
                obj21 = this.A05;
                obj17 = this.A01;
                obj18 = this.A02;
                obj19 = this.A04;
                obj20 = this.A03;
                i5 = 16;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 17:
                obj21 = this.A05;
                obj18 = this.A02;
                obj17 = this.A01;
                obj19 = this.A04;
                obj20 = this.A03;
                i5 = 17;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 18:
                C22684Apk c22684Apk5 = new C22684Apk((EncryptedBackupsSettingFragmentViewData) this.A05, interfaceC09350Kg);
                c22684Apk5.A01 = obj;
                return c22684Apk5;
            case 19:
                obj21 = this.A05;
                obj17 = this.A01;
                obj18 = this.A02;
                obj19 = this.A04;
                obj20 = this.A03;
                i5 = 19;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 20:
                obj21 = this.A05;
                obj18 = this.A02;
                obj17 = this.A01;
                obj20 = this.A03;
                obj19 = this.A04;
                i5 = 20;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 21:
                obj13 = this.A05;
                obj14 = this.A03;
                obj15 = this.A02;
                obj16 = this.A01;
                i4 = 21;
                return new C22684Apk(obj15, obj13, obj14, obj16, interfaceC09350Kg, i4, 42);
            case 22:
                obj21 = this.A05;
                obj17 = this.A01;
                obj18 = this.A02;
                obj20 = this.A03;
                obj19 = this.A04;
                i5 = 22;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 23:
                obj3 = this.A05;
                obj2 = this.A02;
                obj4 = this.A03;
                obj5 = this.A01;
                i = 23;
                C22684Apk c22684Apk3222222 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk3222222.A04 = obj;
                return c22684Apk3222222;
            case 24:
                obj13 = this.A05;
                obj16 = this.A01;
                obj15 = this.A02;
                obj14 = this.A03;
                i4 = 24;
                return new C22684Apk(obj15, obj13, obj14, obj16, interfaceC09350Kg, i4, 42);
            case 25:
                return new C22684Apk((Uri) this.A02, (MsgrQuicksnapAudienceList) this.A01, interfaceC09350Kg);
            case 26:
                obj13 = this.A05;
                obj15 = this.A02;
                obj16 = this.A01;
                obj14 = this.A03;
                i4 = 26;
                return new C22684Apk(obj15, obj13, obj14, obj16, interfaceC09350Kg, i4, 42);
            case 27:
                obj20 = this.A03;
                obj19 = this.A04;
                obj21 = this.A05;
                obj17 = this.A01;
                obj18 = this.A02;
                i5 = 27;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 28:
                obj3 = this.A05;
                obj5 = this.A01;
                obj4 = this.A03;
                obj2 = this.A02;
                i = 28;
                C22684Apk c22684Apk32222222 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk32222222.A04 = obj;
                return c22684Apk32222222;
            case 29:
                obj3 = this.A05;
                obj4 = this.A03;
                obj5 = this.A01;
                obj2 = this.A02;
                i = 29;
                C22684Apk c22684Apk322222222 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk322222222.A04 = obj;
                return c22684Apk322222222;
            case 30:
                obj9 = this.A03;
                obj7 = this.A01;
                obj6 = this.A04;
                obj8 = this.A02;
                i2 = 30;
                C22684Apk c22684Apk222 = new C22684Apk(obj6, obj7, obj8, obj9, interfaceC09350Kg, i2);
                c22684Apk222.A05 = obj;
                return c22684Apk222;
            case 31:
                return new C22684Apk(this.A04, this.A01, this.A02, this.A03, interfaceC09350Kg, 31);
            case 32:
                obj3 = this.A05;
                obj2 = this.A02;
                obj5 = this.A01;
                obj4 = this.A03;
                i = 32;
                C22684Apk c22684Apk3222222222 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk3222222222.A04 = obj;
                return c22684Apk3222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new C22684Apk(this.A05, this.A01, this.A02, interfaceC09350Kg, 33);
            case 34:
                obj21 = this.A05;
                obj19 = this.A04;
                obj17 = this.A01;
                obj18 = this.A02;
                obj20 = this.A03;
                i5 = 34;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj18 = this.A02;
                obj19 = this.A04;
                obj20 = this.A03;
                obj21 = this.A05;
                obj17 = this.A01;
                i5 = 35;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 36:
                obj19 = this.A04;
                obj17 = this.A01;
                obj21 = this.A05;
                obj20 = this.A03;
                obj18 = this.A02;
                i5 = 36;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj21 = this.A05;
                obj18 = this.A02;
                obj20 = this.A03;
                obj17 = null;
                obj19 = this.A04;
                i5 = 37;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj4 = this.A03;
                obj5 = this.A01;
                obj2 = this.A02;
                obj3 = this.A05;
                i = 38;
                C22684Apk c22684Apk32222222222 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk32222222222.A04 = obj;
                return c22684Apk32222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj5 = this.A01;
                obj2 = this.A02;
                obj4 = this.A03;
                obj3 = this.A05;
                i = 39;
                C22684Apk c22684Apk322222222222 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk322222222222.A04 = obj;
                return c22684Apk322222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj18 = this.A02;
                obj21 = this.A05;
                obj17 = this.A01;
                obj20 = this.A03;
                obj19 = this.A04;
                i5 = 40;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj3 = this.A05;
                obj2 = this.A02;
                obj5 = this.A01;
                obj4 = this.A03;
                i = 41;
                C22684Apk c22684Apk3222222222222 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk3222222222222.A04 = obj;
                return c22684Apk3222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj8 = this.A02;
                obj7 = this.A01;
                obj9 = this.A03;
                obj6 = this.A04;
                i2 = 42;
                C22684Apk c22684Apk2222 = new C22684Apk(obj6, obj7, obj8, obj9, interfaceC09350Kg, i2);
                c22684Apk2222.A05 = obj;
                return c22684Apk2222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj19 = this.A04;
                obj21 = this.A05;
                obj17 = this.A01;
                obj20 = this.A03;
                obj18 = this.A02;
                i5 = 43;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 44:
                obj21 = this.A05;
                obj20 = this.A03;
                obj18 = this.A02;
                obj17 = this.A01;
                obj19 = this.A04;
                i5 = 44;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            case 45:
                obj5 = this.A01;
                obj3 = this.A05;
                obj4 = this.A03;
                obj2 = this.A02;
                i = 45;
                C22684Apk c22684Apk32222222222222 = new C22684Apk(obj2, obj3, obj4, obj5, interfaceC09350Kg, i, 42);
                c22684Apk32222222222222.A04 = obj;
                return c22684Apk32222222222222;
            case 46:
                return new C22684Apk((Device) this.A05, interfaceC09350Kg, (C0BN) this.A01);
            case 47:
                obj21 = this.A05;
                obj18 = this.A02;
                obj17 = this.A01;
                obj20 = this.A03;
                obj19 = this.A04;
                i5 = 47;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
            default:
                obj21 = this.A05;
                obj18 = this.A02;
                obj17 = this.A01;
                obj20 = this.A03;
                obj19 = this.A04;
                i5 = 48;
                return new C22684Apk(obj19, obj21, obj17, obj20, obj18, interfaceC09350Kg, i5);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22684Apk) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x01d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0224  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        Object objA01;
        AbstractC191478zr c1920393g;
        ThreadKey threadKey;
        Object objA012;
        Object objA00 = obj;
        int i = this.f997$t;
        switch (i) {
            case 0:
                return A0D(obj, this);
            case 1:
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
                C4D0 c4d0 = (C4D0) this.A05;
                InterfaceC60172UCc interfaceC60172UCc = (InterfaceC60172UCc) this.A04;
                C50308OLd c50308OLd = new C50308OLd((PressGestureScopeImpl) this.A03, null, (Function1) this.A02, (Function3) this.A01, c4d0);
                this.A00 = 1;
                objA01 = ForEachGestureKt.A01(interfaceC60172UCc, this, c50308OLd);
                if (objA01 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C4D0 c4d02 = (C4D0) this.A04;
                AbstractC42681u7.A02(null, null, new C22389Akp(this.A05, this.A02, this.A01, (InterfaceC09350Kg) null, 11), c4d02, 3);
                return AbstractC42681u7.A02(null, null, new L74(this.A05, this.A03, null, 12), c4d02, 3);
            case 3:
                return A0G(obj, this);
            case 4:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Object obj2 = this.A05;
                Lifecycle lifecycle = (Lifecycle) this.A02;
                Lifecycle.State state = (Lifecycle.State) this.A03;
                C22389Akp c22389Akp = new C22389Akp(this.A04, this.A01, obj2, (InterfaceC09350Kg) null, 15);
                this.A00 = 1;
                objA01 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c22389Akp, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 5:
                return A01(obj, this);
            case 6:
                return A02(obj, this);
            case 7:
                return A0C(obj, this);
            case 8:
                return A0F(obj, this);
            case 9:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return AbstractC22356AkH.A11(new C22715AqH((C22645Ap7) this.A02, (EnumC25881CIb) this.A01, (C27482Cvr) this.A05, (File) this.A03, (InterfaceC09350Kg) null), (C4D0) this.A04);
            case 10:
                return A0K(obj, this);
            case 11:
                return A04(obj, this);
            case 12:
                return A09(obj, this);
            case 13:
                return A07(obj, this);
            case 14:
                return A0E(obj, this);
            case 15:
                return A05(obj, this);
            case 16:
                return A08(obj, this);
            case 17:
                return A0J(obj, this);
            case 18:
                return A0B(obj, this);
            case 19:
                return A0A(obj, this);
            case 20:
                return A0I(obj, this);
            case 21:
                return A0M(obj, this);
            case 22:
                return A03(obj, this);
            case 23:
                return A0H(obj, this);
            case 24:
                return A00(obj, this);
            case 25:
                return A0L(obj, this);
            case 26:
                C0AY c0ay2 = C0AY.A02;
                int i4 = this.A00;
                ThreadSummary threadSummary = null;
                if (i4 == 0) {
                    C0AX.A01(obj);
                    FbUserSession fbUserSession = (FbUserSession) this.A02;
                    C24750yX.A0G(fbUserSession, 1);
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    C273418w c273418wA01 = C273318u.A01(contextA00, 68437);
                    Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA002);
                    C273418w c273418wA012 = C273318u.A01(contextA002, 83142);
                    CallModel callModel = (CallModel) this.A01;
                    this.A00 = 1;
                    objA00 = AbstractC176928Pu.A00(fbUserSession, c273418wA01, c273418wA012, callModel, this);
                    if (objA00 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        threadKey = (ThreadKey) this.A04;
                        try {
                            C0AX.A01(obj);
                            threadSummary = (ThreadSummary) objA00;
                        } catch (Exception e) {
                            e = e;
                            C78333kU.A00.A05("ThreadInfoMiddleware", AbstractC165597oP.A00(326), e);
                            if (threadSummary == null) {
                            }
                            ((C80113nm) this.A03).A00.invoke(new C4M8(c1920393g));
                            return C0Es.A00;
                        }
                        c1920393g = threadSummary == null ? new C185368ng(threadSummary, AbstractC176898Pp.A00(threadSummary)) : new C1920393g(threadKey);
                        ((C80113nm) this.A03).A00.invoke(new C4M8(c1920393g));
                        return C0Es.A00;
                    }
                    C0AX.A01(obj);
                }
                ThreadKey threadKey2 = (ThreadKey) objA00;
                if (threadKey2 == null) {
                    C78333kU.A00.A05("ThreadInfoMiddleware", "Thread key is null, cannot fetch thread summary", null);
                    c1920393g = new C1920393g(null);
                    ((C80113nm) this.A03).A00.invoke(new C4M8(c1920393g));
                    return C0Es.A00;
                }
                ((C80113nm) this.A03).A00.invoke(new C4M8(new C8Ps(threadKey2)));
                try {
                    C113085Ry c113085RyA01 = C5Rw.A01(C2BG.A00, CallerContext.A0B("OpFetchThreadSummary"), (C5Rw) ((AnonymousClass928) this.A05).A02.A00.get(), threadKey2, false, false);
                    this.A04 = threadKey2;
                    this.A00 = 2;
                    objA012 = c113085RyA01.A01(this);
                } catch (Exception e2) {
                    e = e2;
                    threadKey = threadKey2;
                    C78333kU.A00.A05("ThreadInfoMiddleware", AbstractC165597oP.A00(326), e);
                    if (threadSummary == null) {
                    }
                    ((C80113nm) this.A03).A00.invoke(new C4M8(c1920393g));
                    return C0Es.A00;
                }
                if (objA012 == c0ay2) {
                    return c0ay2;
                }
                threadKey = threadKey2;
                objA00 = objA012;
                threadSummary = (ThreadSummary) objA00;
                if (threadSummary == null) {
                }
                ((C80113nm) this.A03).A00.invoke(new C4M8(c1920393g));
                return C0Es.A00;
            case 27:
                return A06(obj, this);
            default:
                return A0N(obj, this, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22684Apk(EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f997$t = 18;
        this.A05 = encryptedBackupsSettingFragmentViewData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22684Apk(Uri uri, MsgrQuicksnapAudienceList msgrQuicksnapAudienceList, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f997$t = 25;
        this.A01 = msgrQuicksnapAudienceList;
        this.A02 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22684Apk(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f997$t = i;
        this.A04 = obj;
        this.A05 = obj2;
        this.A01 = obj3;
        this.A03 = obj4;
        this.A02 = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22684Apk(Object obj, Object obj2, Object obj3, Object obj4, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f997$t = i;
        this.A04 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A03 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22684Apk(Object obj, Object obj2, Object obj3, Object obj4, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f997$t = i;
        this.A02 = obj;
        this.A05 = obj2;
        this.A03 = obj3;
        this.A01 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22684Apk(Device device, InterfaceC09350Kg interfaceC09350Kg, C0BN c0bn) {
        super(2, interfaceC09350Kg);
        this.f997$t = 46;
        this.A05 = device;
        this.A01 = c0bn;
    }
}
