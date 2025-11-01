package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1;
import com.facebook.messaging.aibot.digest.loader.MetaAIDigestFetchService;
import com.facebook.messaging.aibot.proactivenudging.event.AiBotStartProactiveNudgingEvent;
import com.facebook.messaging.aibot.proactivenudging.eventhandler.AiBotProactiveNudgingHandler;
import com.facebook.messaging.avatar.avatardetail.repository.PoseRepository;
import com.facebook.messaging.avatar.avatardetail.usecases.CreateAvatarDetailsImageHelper;
import com.facebook.messaging.avatar.stickersuggestions.repository.StickerSuggestionsRepository;
import com.facebook.messaging.communitymessaging.plugins.channellist.quickpromotioninterstitial.QuickPromotionFolderInterstitialImplementation;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.cuckoo.threadcreation.mvvm.model.InteropAppRepository;
import com.facebook.messaging.encryptedbackups.autobackup.restore.AutoBackupRestoreManager;
import com.facebook.messaging.encryptedbackups.autobackup.setup.AutoBackupSetupManager;
import com.facebook.messaging.encryptedbackups.blockstore.setup.BlockStoreSetupManager;
import com.facebook.messaging.encryptedbackups.utils.lce.Lce;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.customization.repository.MetaAiCustomizationRepository;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AuA */
/* loaded from: classes6.dex */
public final class C22938AuA extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1027$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22938AuA(Uri uri, FbUserSession fbUserSession, CreateAvatarDetailsImageHelper createAvatarDetailsImageHelper, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1027$t = i;
        this.A03 = createAvatarDetailsImageHelper;
        if (27 - i != 0) {
            this.A01 = fbUserSession;
            this.A02 = uri;
        } else {
            this.A02 = fbUserSession;
            this.A01 = uri;
        }
    }

    public static boolean A00(C0WC c0wc) {
        Object value = c0wc.getValue();
        BSa bSa = (BSa) value;
        return c0wc.AH4(value, new BSa(bSa.A01, bSa.A05, bSa.A07, bSa.A00, bSa.A03, bSa.A06, bSa.A04, bSa.A08, bSa.A02, false));
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        Object obj5;
        int i2;
        C22938AuA c22938AuA;
        Object obj6;
        int i3;
        CreateAvatarDetailsImageHelper createAvatarDetailsImageHelper;
        FbUserSession fbUserSession;
        Uri uri;
        int i4;
        Object obj7;
        Object obj8;
        int i5;
        Object obj9;
        Object obj10;
        int i6;
        Object obj11;
        Object obj12;
        Object obj13;
        int i7;
        switch (this.f1027$t) {
            case 0:
                obj11 = this.A03;
                obj12 = this.A01;
                obj13 = this.A02;
                i7 = 0;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 1:
                obj11 = this.A03;
                obj13 = this.A02;
                obj12 = this.A01;
                i7 = 1;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 2:
                obj11 = this.A03;
                obj13 = this.A02;
                obj12 = this.A01;
                i7 = 2;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 3:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 3;
                c22938AuA = new C22938AuA(obj3, obj2, interfaceC09350Kg, i);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 4:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 4;
                c22938AuA = new C22938AuA(obj3, obj2, interfaceC09350Kg, i);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 5:
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 5;
                c22938AuA = new C22938AuA(obj4, obj5, interfaceC09350Kg, i2);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 6:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 6;
                c22938AuA = new C22938AuA(obj3, obj2, interfaceC09350Kg, i);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 7:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 7;
                c22938AuA = new C22938AuA(obj3, obj2, interfaceC09350Kg, i);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 8:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 8;
                c22938AuA = new C22938AuA(obj3, obj2, interfaceC09350Kg, i);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 9:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 9;
                c22938AuA = new C22938AuA(obj3, obj2, interfaceC09350Kg, i);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 10:
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 10;
                c22938AuA = new C22938AuA(obj4, obj5, interfaceC09350Kg, i2);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 11:
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 11;
                c22938AuA = new C22938AuA(obj4, obj5, interfaceC09350Kg, i2);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 12:
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 12;
                c22938AuA = new C22938AuA(obj4, obj5, interfaceC09350Kg, i2);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 13:
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 13;
                c22938AuA = new C22938AuA(obj4, obj5, interfaceC09350Kg, i2);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 14:
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 14;
                c22938AuA = new C22938AuA(obj4, obj5, interfaceC09350Kg, i2);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 15:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 15;
                c22938AuA = new C22938AuA(obj3, obj2, interfaceC09350Kg, i);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 16:
                obj6 = this.A03;
                i3 = 16;
                return new C22938AuA(obj6, interfaceC09350Kg, i3);
            case 17:
                obj11 = this.A03;
                obj12 = this.A01;
                obj13 = this.A02;
                i7 = 17;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 18:
                obj11 = this.A03;
                obj12 = this.A01;
                obj13 = this.A02;
                i7 = 18;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 19:
                obj11 = this.A03;
                obj13 = this.A02;
                obj12 = this.A01;
                i7 = 19;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 20:
                obj11 = this.A03;
                obj12 = this.A01;
                obj13 = this.A02;
                i7 = 20;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 21:
                obj11 = this.A03;
                obj13 = this.A02;
                obj12 = this.A01;
                i7 = 21;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 22:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 22;
                c22938AuA = new C22938AuA(obj3, obj2, interfaceC09350Kg, i);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 23:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 23;
                c22938AuA = new C22938AuA(obj3, obj2, interfaceC09350Kg, i);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 24:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 24;
                c22938AuA = new C22938AuA(obj3, obj2, interfaceC09350Kg, i);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 25:
                obj13 = this.A02;
                obj12 = this.A01;
                obj11 = this.A03;
                i7 = 25;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 26:
                obj11 = this.A03;
                obj13 = this.A02;
                obj12 = this.A01;
                i7 = 26;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 27:
                createAvatarDetailsImageHelper = (CreateAvatarDetailsImageHelper) this.A03;
                fbUserSession = (FbUserSession) this.A02;
                uri = (Uri) this.A01;
                i4 = 27;
                return new C22938AuA(uri, fbUserSession, createAvatarDetailsImageHelper, interfaceC09350Kg, i4);
            case 28:
                createAvatarDetailsImageHelper = (CreateAvatarDetailsImageHelper) this.A03;
                fbUserSession = (FbUserSession) this.A01;
                uri = (Uri) this.A02;
                i4 = 28;
                return new C22938AuA(uri, fbUserSession, createAvatarDetailsImageHelper, interfaceC09350Kg, i4);
            case 29:
                return new C22938AuA((FbUserSession) this.A01, interfaceC09350Kg);
            case 30:
                obj11 = this.A03;
                obj13 = this.A02;
                obj12 = this.A01;
                i7 = 30;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 31:
                obj11 = this.A03;
                obj13 = this.A02;
                obj12 = this.A01;
                i7 = 31;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 32:
                obj13 = this.A02;
                obj12 = this.A01;
                obj11 = this.A03;
                i7 = 32;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj11 = this.A03;
                obj12 = this.A01;
                obj13 = this.A02;
                i7 = 33;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 34:
                obj12 = this.A01;
                obj11 = this.A03;
                obj13 = this.A02;
                i7 = 34;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj11 = this.A03;
                obj13 = this.A02;
                obj12 = this.A01;
                i7 = 35;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 36:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 36;
                c22938AuA = new C22938AuA(obj3, obj2, interfaceC09350Kg, i);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj7 = this.A01;
                obj8 = this.A03;
                i5 = 37;
                return new C22938AuA(obj7, obj8, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj13 = this.A02;
                obj11 = this.A03;
                obj12 = this.A01;
                i7 = 38;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj11 = this.A03;
                obj12 = this.A01;
                obj13 = this.A02;
                i7 = 39;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj11 = this.A03;
                obj12 = this.A01;
                obj13 = this.A02;
                i7 = 40;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj9 = this.A03;
                obj10 = this.A01;
                i6 = 41;
                return new C22938AuA(obj10, obj9, interfaceC09350Kg, i6);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj6 = this.A03;
                i3 = 42;
                return new C22938AuA(obj6, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj7 = this.A01;
                obj8 = this.A03;
                i5 = 43;
                return new C22938AuA(obj7, obj8, interfaceC09350Kg, i5);
            case 44:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 44;
                c22938AuA = new C22938AuA(obj3, obj2, interfaceC09350Kg, i);
                c22938AuA.A02 = obj;
                return c22938AuA;
            case 45:
                obj11 = this.A03;
                obj12 = this.A01;
                obj13 = this.A02;
                i7 = 45;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 46:
                obj11 = this.A03;
                obj12 = this.A01;
                obj13 = this.A02;
                i7 = 46;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case 47:
                obj11 = this.A03;
                obj13 = this.A02;
                obj12 = this.A01;
                i7 = 47;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj9 = this.A03;
                obj10 = this.A01;
                i6 = 48;
                return new C22938AuA(obj10, obj9, interfaceC09350Kg, i6);
            default:
                obj13 = this.A02;
                obj11 = this.A03;
                obj12 = this.A01;
                i7 = 49;
                return new C22938AuA(obj11, obj12, obj13, interfaceC09350Kg, i7);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22938AuA) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1339:0x0776, code lost:
    
        if (r0 == r2) goto L1340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2027:0x1bb5, code lost:
    
        if (r0 == r3) goto L2028;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1189:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:1305:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:1313:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:1332:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:1363:0x080b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1428:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:1495:0x0bcb  */
    /* JADX WARN: Removed duplicated region for block: B:1510:0x0c30  */
    /* JADX WARN: Removed duplicated region for block: B:1550:0x0d03 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1608:0x0e64  */
    /* JADX WARN: Removed duplicated region for block: B:1617:0x0e84  */
    /* JADX WARN: Removed duplicated region for block: B:1629:0x0ece  */
    /* JADX WARN: Removed duplicated region for block: B:1666:0x0f58  */
    /* JADX WARN: Removed duplicated region for block: B:1675:0x0f7d  */
    /* JADX WARN: Removed duplicated region for block: B:1800:0x1529  */
    /* JADX WARN: Removed duplicated region for block: B:1802:0x1536  */
    /* JADX WARN: Removed duplicated region for block: B:1805:0x1548 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1811:0x156e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1830:0x1600  */
    /* JADX WARN: Removed duplicated region for block: B:1872:0x1754  */
    /* JADX WARN: Removed duplicated region for block: B:1888:0x178f  */
    /* JADX WARN: Removed duplicated region for block: B:1899:0x17c2  */
    /* JADX WARN: Removed duplicated region for block: B:2009:0x1acf A[Catch: Exception -> 0x1c00, TryCatch #0 {Exception -> 0x1c00, blocks: (B:1987:0x19fc, B:2022:0x1b76, B:2024:0x1b85, B:2034:0x1bdc, B:2035:0x1bdf, B:2017:0x1b5a, B:2018:0x1b5d, B:2006:0x1ac8, B:2007:0x1acb, B:2009:0x1acf, B:2011:0x1ae1, B:2012:0x1afd, B:2014:0x1b07, B:1997:0x1a65, B:1998:0x1a68, B:2001:0x1a7c, B:2003:0x1a91, B:2031:0x1bba, B:1991:0x1a0d, B:1994:0x1a22, B:2033:0x1bd5, B:1989:0x1a05, B:2019:0x1b60), top: B:2061:0x19f2, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:2014:0x1b07 A[Catch: Exception -> 0x1c00, TryCatch #0 {Exception -> 0x1c00, blocks: (B:1987:0x19fc, B:2022:0x1b76, B:2024:0x1b85, B:2034:0x1bdc, B:2035:0x1bdf, B:2017:0x1b5a, B:2018:0x1b5d, B:2006:0x1ac8, B:2007:0x1acb, B:2009:0x1acf, B:2011:0x1ae1, B:2012:0x1afd, B:2014:0x1b07, B:1997:0x1a65, B:1998:0x1a68, B:2001:0x1a7c, B:2003:0x1a91, B:2031:0x1bba, B:1991:0x1a0d, B:1994:0x1a22, B:2033:0x1bd5, B:1989:0x1a05, B:2019:0x1b60), top: B:2061:0x19f2, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:2021:0x1b75 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:2024:0x1b85 A[Catch: Exception -> 0x1c00, TRY_LEAVE, TryCatch #0 {Exception -> 0x1c00, blocks: (B:1987:0x19fc, B:2022:0x1b76, B:2024:0x1b85, B:2034:0x1bdc, B:2035:0x1bdf, B:2017:0x1b5a, B:2018:0x1b5d, B:2006:0x1ac8, B:2007:0x1acb, B:2009:0x1acf, B:2011:0x1ae1, B:2012:0x1afd, B:2014:0x1b07, B:1997:0x1a65, B:1998:0x1a68, B:2001:0x1a7c, B:2003:0x1a91, B:2031:0x1bba, B:1991:0x1a0d, B:1994:0x1a22, B:2033:0x1bd5, B:1989:0x1a05, B:2019:0x1b60), top: B:2061:0x19f2, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:2028:0x1bb7 A[PHI: r3
      0x1bb7: PHI (r3v56 java.lang.Object) = 
      (r3v8 java.lang.Object)
      (r3v14 java.lang.Object)
      (r3v47 java.lang.Object)
      (r3v49 java.lang.Object)
      (r3v60 java.lang.Object)
     binds: [B:1947:0x18ec, B:1930:0x1877, B:1545:0x0ce6, B:2027:0x1bb5, B:1437:0x0a6b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.4Dp] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v9, types: [X.4Dp] */
    /* JADX WARN: Type inference failed for: r6v90 */
    /* JADX WARN: Type inference failed for: r6v91 */
    /* JADX WARN: Type inference failed for: r6v95 */
    /* JADX WARN: Type inference failed for: r6v96 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r8v35, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v36, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v38, types: [java.util.List] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objA00;
        String message;
        C22458Aly c22458Aly;
        Object objA002;
        Object objA0N;
        C4CT c4ct;
        Object obj2;
        Object obj3;
        String str;
        AbstractC63382tr abstractC63382trA00;
        C29026Dlo c29026Dlo;
        Integer num;
        LithoView lithoView;
        C1GB c25206BsI;
        List listA1R;
        Object value;
        E6D e6d;
        InterfaceC21908AcS interfaceC21908AcS;
        String str2;
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        String str3;
        boolean z5;
        boolean z6;
        int i2;
        C81093pf c81093pf;
        Integer num2;
        B6C b6c;
        View view;
        boolean zAreEqual;
        LithoView lithoView2;
        Number number;
        C0WC c0wc;
        C28090DLk c28090DLk;
        Object objA0u;
        C22455Alv c22455Alv;
        C22455Alv c22455Alv2;
        C22455Alv c22455Alv3;
        List list;
        C0WC c0wc2;
        Object objValueOf;
        BQL bql;
        C0AY c0ay;
        Object objA03;
        String str4;
        Object objA01;
        CJN cjn;
        String str5;
        boolean z7;
        C0WC c0wc3;
        Object bvc;
        C0WC c0wc4;
        Object bvb;
        AvatarArtifactRepository avatarArtifactRepository;
        Object value2;
        Object value3;
        C22456Alw c22456AlwA00;
        Object value4;
        BSa bSa;
        Object value5;
        C23954BSr c23954BSr;
        boolean z8;
        Object value6;
        BSa bSa2;
        C23951BSo c23951BSo;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Object value7;
        BSa bSa3;
        Object value8;
        Object objA0F = obj;
        switch (this.f1027$t) {
            case 0:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA0F);
                    ((AiBotCreationViewModel) this.A03).A0Q.D60(C28052DJx.A00);
                    AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) this.A03;
                    C26186CWx c26186CWx = aiBotCreationViewModel.A08;
                    Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel);
                    C22456Alw c22456Alw = (C22456Alw) this.A01;
                    String str11 = c22456Alw.A0A;
                    String str12 = c22456Alw.A0H;
                    String str13 = c22456Alw.A0B;
                    String str14 = c22456Alw.A0J;
                    BTM btm = c22456Alw.A05;
                    String str15 = btm != null ? btm.A03 : null;
                    BSa bSa4 = (BSa) this.A02;
                    String str16 = bSa4.A06;
                    String str17 = bSa4.A03;
                    String str18 = bSa4.A08;
                    C22454Alu c22454Alu = c22456Alw.A04;
                    String str19 = c22454Alu.A06;
                    Map map = (Map) c22454Alu.A00;
                    List list2 = (List) c22454Alu.A02;
                    BSQ bsq = ((C23960BSx) ((AiBotCreationViewModel) this.A03).A0P.getValue()).A01;
                    String str20 = ((AiBotCreationViewModel) this.A03).A0B;
                    this.A00 = 1;
                    objA0F = c26186CWx.A01.A01(contextA00, c26186CWx.A00, bsq, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, list2, map, this);
                    break;
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0F);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0F);
                }
                AbstractC63382tr abstractC63382trA002 = AbstractC43031uk.A00();
                C29038Dm0 c29038Dm0 = new C29038Dm0(objA0F, this.A03, null, 14);
                this.A00 = 2;
                objA03 = AbstractC42681u7.A00(this, abstractC63382trA002, c29038Dm0);
                if (objA03 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(objA0F);
                    AiBotCreationViewModel aiBotCreationViewModel2 = (AiBotCreationViewModel) this.A03;
                    C26186CWx c26186CWx2 = aiBotCreationViewModel2.A08;
                    Context contextA002 = AiBotCreationViewModel.A00(aiBotCreationViewModel2);
                    EZI ezi = (EZI) this.A01;
                    boolean zA1X = C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(((AiBotCreationViewModel) this.A03).A03), ((AiBotCreationViewModel) this.A03).A02), 72341650292153759L);
                    this.A00 = 1;
                    objA0F = c26186CWx2.A02.A09(contextA002, c26186CWx2.A00, ezi, this, zA1X);
                    if (objA0F == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                C23954BSr c23954BSr2 = (C23954BSr) objA0F;
                List list3 = (List) c23954BSr2.A04;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list3);
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    C23962BSz.A00(arrayListA1R, it);
                }
                C0WC c0wc5 = ((AiBotCreationViewModel) this.A03).A0I;
                do {
                    value2 = c0wc5.getValue();
                } while (!c0wc5.AH4(value2, new BTD(arrayListA1R, ((BTD) value2).A00, c23954BSr2.A00, 1, c23954BSr2.A01)));
                AiBotCreationViewModel aiBotCreationViewModel3 = (AiBotCreationViewModel) this.A03;
                C0WC c0wc6 = aiBotCreationViewModel3.A0G;
                do {
                    value3 = c0wc6.getValue();
                    C22456Alw c22456Alw2 = (C22456Alw) value3;
                    if (c22456Alw2 != null) {
                        boolean z9 = c23954BSr2.A02;
                        if (z9) {
                            boolean z10 = C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(aiBotCreationViewModel3.A03), aiBotCreationViewModel3.A02), 72341650293005739L);
                            c22456AlwA00 = C22456Alw.A00(new C194979Hm(z9, z10, 1), null, null, null, null, null, c22456Alw2, null, null, null, null, null, null, null, null, null, null, -8193, 1, false, false, false, false, false, false, false);
                        }
                        return C0Es.A00;
                    }
                    c22456AlwA00 = null;
                } while (!c0wc6.AH4(value3, c22456AlwA00));
                return C0Es.A00;
            case 2:
                C0AY c0ay3 = C0AY.A02;
                int i5 = this.A00;
                try {
                    try {
                        if (i5 == 0) {
                            C0AX.A01(objA0F);
                            C0WC c0wc7 = ((AiBotCreationViewModel) this.A03).A0N;
                            do {
                                value5 = c0wc7.getValue();
                            } while (!BSa.A00((BSa) value5, value5, c0wc7));
                            AiBotCreationViewModel aiBotCreationViewModel4 = (AiBotCreationViewModel) this.A03;
                            C26186CWx c26186CWx3 = aiBotCreationViewModel4.A08;
                            Context contextA003 = AiBotCreationViewModel.A00(aiBotCreationViewModel4);
                            EZI ezi2 = (EZI) this.A01;
                            this.A00 = 1;
                            objA0F = c26186CWx3.A02.A08(contextA003, c26186CWx3.A00, ezi2, this);
                            if (objA0F == c0ay3) {
                                return c0ay3;
                            }
                        } else {
                            if (i5 != 1) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(objA0F);
                        }
                        c23954BSr = (C23954BSr) objA0F;
                        z8 = c23954BSr.A01;
                    } catch (Exception e) {
                        if (!(e instanceof CancellationException)) {
                            AiBotCreationViewModel aiBotCreationViewModel5 = (AiBotCreationViewModel) this.A03;
                            C0WC c0wc8 = aiBotCreationViewModel5.A0N;
                            do {
                                value4 = c0wc8.getValue();
                                bSa = (BSa) value4;
                            } while (!c0wc8.AH4(value4, new BSa(bSa.A01, bSa.A05, bSa.A07, bSa.A00, bSa.A03, bSa.A06, bSa.A04, bSa.A08, aiBotCreationViewModel5.A00.getApplicationContext().getString(2132022295), bSa.A09)));
                        }
                    }
                    if (z8) {
                        C0Es c0Es = C0Es.A00;
                        while (!A00(((AiBotCreationViewModel) this.A03).A0N)) {
                        }
                        return c0Es;
                    }
                    List list4 = (List) c23954BSr.A04;
                    ArrayList arrayListA1R2 = AnonymousClass177.A1R(list4);
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        C23962BSz.A00(arrayListA1R2, it2);
                    }
                    while (!AbstractC22355AkG.A1a(arrayListA1R2, ((AiBotCreationViewModel) this.A03).A0J)) {
                    }
                    C0WC c0wc9 = ((AiBotCreationViewModel) this.A03).A0N;
                    do {
                        value6 = c0wc9.getValue();
                        bSa2 = (BSa) value6;
                        c23951BSo = (C23951BSo) c23954BSr.A03;
                        str6 = c23951BSo != null ? c23951BSo.A03 : null;
                        str7 = c23951BSo != null ? c23951BSo.A01 : null;
                        str8 = c23951BSo != null ? c23951BSo.A00 : null;
                        str9 = c23951BSo != null ? c23951BSo.A02 : null;
                        str10 = c23954BSr.A00;
                    } while (!c0wc9.AH4(value6, new BSa(bSa2.A01, bSa2.A05, str6, str7, str8, str9, bSa2.A04, bSa2.A08, str10, z8)));
                    C0WC c0wc10 = ((AiBotCreationViewModel) this.A03).A0W;
                    do {
                        value7 = c0wc10.getValue();
                        bSa3 = (BSa) value7;
                    } while (!c0wc10.AH4(value7, new BSa(bSa3.A01, bSa3.A05, c23951BSo != null ? c23951BSo.A03 : null, c23951BSo != null ? c23951BSo.A01 : null, c23951BSo != null ? c23951BSo.A00 : null, c23951BSo != null ? c23951BSo.A02 : null, bSa3.A04, bSa3.A08, str10, z8)));
                    C0WC c0wc11 = ((AiBotCreationViewModel) this.A03).A0L;
                    do {
                        value8 = c0wc11.getValue();
                    } while (!c0wc11.AH4(value8, BSd.A00(null, null, null, (BSd) value8, null, null, c23951BSo != null ? c23951BSo.A01 : null, c23951BSo != null ? c23951BSo.A02 : null, null, null, null, null, null, null, 8179)));
                    while (!A00(((AiBotCreationViewModel) this.A03).A0N)) {
                    }
                    return C0Es.A00;
                } catch (Throwable th) {
                    while (!A00(((AiBotCreationViewModel) this.A03).A0N)) {
                    }
                    throw th;
                }
            case 3:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                C23938BRp c23938BRp = (C23938BRp) this.A02;
                int i6 = c23938BRp.A00;
                if (C24750yX.areEqual(c23938BRp.A01, DKD.A00)) {
                    C23341B4m.A07((C23341B4m) this.A03);
                    LithoView lithoView3 = ((C23341B4m) this.A03).A0A;
                    if (lithoView3 != null) {
                        lithoView3.setVisibility(8);
                    }
                } else {
                    E6D e6d2 = c23938BRp.A01;
                    DKE dke = DKE.A00;
                    if (!C24750yX.areEqual(e6d2, dke)) {
                        boolean zAreEqual2 = C24750yX.areEqual(e6d2, DKH.A00);
                        C23341B4m c23341B4m = (C23341B4m) this.A03;
                        if (zAreEqual2) {
                            LithoView lithoView4 = c23341B4m.A0A;
                            if (lithoView4 != null) {
                                lithoView4.setVisibility(0);
                            }
                        } else {
                            LithoView lithoView5 = c23341B4m.A0A;
                            if (lithoView5 != null) {
                                lithoView5.setVisibility(8);
                            }
                        }
                        List list5 = c23938BRp.A06;
                        BRU bru = c23938BRp.A02;
                        C23181AyZ c23181AyZ = ((C23341B4m) this.A03).A0B;
                        if (c23181AyZ != null) {
                            C24750yX.A0G(list5, 0);
                            if (!C24750yX.areEqual(c23181AyZ.A06, list5)) {
                                C23181AyZ c23181AyZ2 = ((C23341B4m) this.A03).A0B;
                                if (c23181AyZ2 != null) {
                                    List list6 = c23181AyZ2.A06;
                                    boolean z11 = false;
                                    if (list6.size() == 1 && list5.size() == 1 && C24750yX.areEqual(((BRU) list5.get(0)).A0B, ((BRU) list6.get(0)).A0B) && C24750yX.areEqual(((BRU) list5.get(0)).A08, ((BRU) list6.get(0)).A08)) {
                                        z11 = true;
                                    }
                                    C23341B4m c23341B4m2 = (C23341B4m) this.A03;
                                    if (z11) {
                                        RecyclerView recyclerView = c23341B4m2.A05;
                                        C44C c44cA0l = recyclerView != null ? recyclerView.A0l(i6) : null;
                                        if (c44cA0l instanceof ViewOnClickListenerC23216Az8) {
                                            ((ViewOnClickListenerC23216Az8) c44cA0l).A0A(AbstractC22353AkE.A0C(this.A03), AbstractC165607oQ.A0C(((C23341B4m) this.A03).A0i), (BRU) list5.get(0), AbstractC22357AkI.A0P(((C23341B4m) this.A03).A0R));
                                        }
                                    } else {
                                        C23181AyZ c23181AyZ3 = c23341B4m2.A0B;
                                        if (c23181AyZ3 != null) {
                                            List list7 = c23181AyZ3.A06;
                                            int size = list7.size();
                                            List list8 = c23181AyZ3.A06;
                                            if (!list8.isEmpty()) {
                                                boolean z12 = C24750yX.areEqual(((BRU) AbstractC12100Xa.A0W(list8)).A06, dke);
                                                boolean z13 = true;
                                                if (z12) {
                                                    int i7 = size - 1;
                                                    if (list5.size() > i7) {
                                                        zAreEqual = C24750yX.areEqual(list5.subList(0, i7), list7.subList(0, i7));
                                                        if (!zAreEqual) {
                                                        }
                                                        C23341B4m c23341B4m3 = (C23341B4m) this.A03;
                                                        if (z13) {
                                                            C23181AyZ c23181AyZ4 = c23341B4m3.A0B;
                                                            if (c23181AyZ4 != null) {
                                                                List list9 = c23181AyZ4.A06;
                                                                list9.clear();
                                                                list9.addAll(list5);
                                                                c23181AyZ4.A07();
                                                                RecyclerView recyclerView2 = ((C23341B4m) this.A03).A05;
                                                                if (recyclerView2 != null) {
                                                                    recyclerView2.A0w(i6);
                                                                }
                                                            }
                                                        } else {
                                                            C23181AyZ c23181AyZ5 = c23341B4m3.A0B;
                                                            if (c23181AyZ5 != null) {
                                                                List list10 = c23181AyZ5.A06;
                                                                int size2 = list10.size();
                                                                List list11 = c23181AyZ5.A06;
                                                                if (!list11.isEmpty() && C24750yX.areEqual(((BRU) AbstractC12100Xa.A0W(list11)).A06, dke)) {
                                                                    size2--;
                                                                    list10.remove(size2);
                                                                }
                                                                list10.addAll(size2, list5.subList(size2, list5.size()));
                                                                c23181AyZ5.A0A(size2, list5.size());
                                                            }
                                                        }
                                                    }
                                                    z13 = false;
                                                    C23341B4m c23341B4m32 = (C23341B4m) this.A03;
                                                    if (z13) {
                                                    }
                                                } else {
                                                    if (list5.size() > size) {
                                                        zAreEqual = C24750yX.areEqual(list5.subList(0, size), list7);
                                                        if (!zAreEqual) {
                                                        }
                                                        C23341B4m c23341B4m322 = (C23341B4m) this.A03;
                                                        if (z13) {
                                                        }
                                                    }
                                                    z13 = false;
                                                    C23341B4m c23341B4m3222 = (C23341B4m) this.A03;
                                                    if (z13) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    Fragment fragment = (Fragment) this.A03;
                                    C29037Dlz.A01(fragment, LifecycleOwnerKt.getLifecycleScope(fragment), 13);
                                }
                            }
                            if (bru != null) {
                                C23341B4m.A09((C23341B4m) this.A03, c23938BRp);
                                C23341B4m c23341B4m4 = (C23341B4m) this.A03;
                                ThreadKey threadKey = bru.A07;
                                c23341B4m4.A0E = threadKey;
                                if (threadKey != null && !threadKey.equals(((C03G) this.A01).element)) {
                                    C03G c03g = (C03G) this.A01;
                                    C23341B4m c23341B4m5 = (C23341B4m) this.A03;
                                    ThreadKey threadKey2 = c23341B4m5.A0E;
                                    c03g.element = threadKey2;
                                    if (threadKey2 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    C23341B4m.A08(c23341B4m5, bru, threadKey2);
                                }
                            }
                        }
                        C24750yX.A0O("previewAdapter");
                        throw C0RU.createAndThrow();
                    }
                    if (i6 == AnonymousClass001.A05(C23109AxG.A00((C23341B4m) this.A03).A06) && (lithoView2 = ((C23341B4m) this.A03).A0A) != null) {
                        lithoView2.setVisibility(0);
                    }
                }
                return C0Es.A00;
            case 4:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                C4D0 c4d0 = (C4D0) this.A02;
                C29037Dlz.A01(this.A03, c4d0, 15);
                C29038Dm0.A00(this.A01, this.A03, c4d0, 29);
                return C0Es.A00;
            case 5:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                BTS bts = (BTS) this.A02;
                Object obj4 = ((C03G) this.A01).element;
                if (obj4 != null) {
                    BTS bts2 = (BTS) obj4;
                    if ((bts != null ? bts.A00 : null) != (bts2 != null ? bts2.A00 : null)) {
                        if (bts != null) {
                            Object obj5 = bts.A00;
                            if (obj5 != null) {
                                if (obj5 != C0RG.A01) {
                                    boolean z14 = obj5 == C0RG.A0C;
                                    if (z14 && (view = (b6c = (B6C) this.A03).mView) != null) {
                                        view.post(new RunnableC28696DfJ(bts, b6c));
                                    }
                                }
                            }
                            B6C.A02(bts, (B6C) this.A03);
                        }
                        ((C03G) this.A01).element = bts;
                    } else {
                        if (bts != null) {
                            B6C.A02(bts, (B6C) this.A03);
                        }
                        ((C03G) this.A01).element = bts;
                    }
                }
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A02;
                C27840D9e c27840D9e = (C27840D9e) this.A03;
                BTP btp = c27840D9e.A04;
                String str21 = btp != null ? btp.A02 : null;
                AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = c27840D9e.A05;
                Context context = (Context) this.A01;
                FbUserSession fbUserSession = c27840D9e.A00;
                String str22 = c27840D9e.A07;
                AbstractC93764aE.A13(context, fbUserSession, str22);
                C0G7 c0g7A00 = C0G6.A00(new AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1(context, fbUserSession, aiBotImmersivePreviewFetchService, str22, str21, null, true, false, false));
                C22376Akc c22376Akc = new C22376Akc((C27840D9e) this.A03, interfaceC17470kT, 8);
                this.A00 = 1;
                objA03 = c0g7A00.collect(c22376Akc, this);
                if (objA03 == c0ay) {
                }
                return C0Es.A00;
            case 7:
                objA00 = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1 && i9 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                InterfaceC17470kT interfaceC17470kT2 = (InterfaceC17470kT) this.A02;
                BTP btp2 = ((C27840D9e) this.A03).A04;
                if (btp2 != null && (list = (List) btp2.A00) != null && !list.isEmpty()) {
                    AbstractC22357AkI.A0O(((C27840D9e) this.A03).A03).A0E("is_prefetched", "true");
                    C27840D9e c27840D9e2 = (C27840D9e) this.A03;
                    c27840D9e2.A04 = C27840D9e.A00(c27840D9e2, true);
                    BTP btp3 = ((C27840D9e) this.A03).A04;
                    if (btp3 != null) {
                        this.A00 = 2;
                        objA002 = interfaceC17470kT2.emit(btp3, this);
                        break;
                    }
                    return C0Es.A00;
                }
                AbstractC22357AkI.A0O(((C27840D9e) this.A03).A03).A0C("graphql_query_start");
                C27840D9e c27840D9e3 = (C27840D9e) this.A03;
                String strA0e = C18O.A0e();
                C24750yX.A0G(strA0e, 0);
                c27840D9e3.A07 = strA0e;
                C27840D9e c27840D9e4 = (C27840D9e) this.A03;
                AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService2 = c27840D9e4.A05;
                Context context2 = (Context) this.A01;
                FbUserSession fbUserSession2 = c27840D9e4.A00;
                String str23 = c27840D9e4.A07;
                AbstractC93764aE.A13(context2, fbUserSession2, str23);
                C0G7 c0g7A002 = C0G6.A00(new AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1(context2, fbUserSession2, aiBotImmersivePreviewFetchService2, str23, null, null, false, false, false));
                C22376Akc c22376Akc2 = new C22376Akc((C27840D9e) this.A03, interfaceC17470kT2, 9);
                this.A00 = 1;
                objA002 = c0g7A002.collect(c22376Akc2, this);
                break;
                break;
            case 8:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                InterfaceC17470kT interfaceC17470kT3 = (InterfaceC17470kT) this.A02;
                C27840D9e c27840D9e5 = (C27840D9e) this.A03;
                String strA0e2 = C18O.A0e();
                C24750yX.A0G(strA0e2, 0);
                c27840D9e5.A07 = strA0e2;
                C27840D9e c27840D9e6 = (C27840D9e) this.A03;
                AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService3 = c27840D9e6.A05;
                FbUserSession fbUserSession3 = c27840D9e6.A00;
                String str24 = c27840D9e6.A07;
                Context context3 = (Context) this.A01;
                AbstractC93764aE.A13(context3, fbUserSession3, str24);
                C0G7 c0g7A003 = C0G6.A00(new AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1(context3, fbUserSession3, aiBotImmersivePreviewFetchService3, str24, null, null, false, false, false));
                C22376Akc c22376Akc3 = new C22376Akc((C27840D9e) this.A03, interfaceC17470kT3, 10);
                this.A00 = 1;
                objA03 = c0g7A003.collect(c22376Akc3, this);
                if (objA03 == c0ay) {
                }
                return C0Es.A00;
            case 9:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                BTP btp4 = (BTP) this.A02;
                if (AbstractC22353AkE.A1a(btp4.A00) && (btp4.A01 instanceof DKC) && ((C23109AxG) this.A03).A0E) {
                    listA1R = C24750yX.A07(new BRU(null, null, null, null, null, null, new BTM(), DKC.A00, (ThreadKey) this.A01, null, null, "", null, null, null, null, null, null, null, null, null, null, null, C17700kr.A00, C05A.A0E(), 0, 0, false, false, false, false, false, false));
                } else {
                    List list12 = (List) btp4.A00;
                    listA1R = AnonymousClass177.A1R(list12);
                    Iterator it3 = list12.iterator();
                    while (it3.hasNext()) {
                        C23109AxG.A02(listA1R, it3);
                    }
                }
                BRU bru2 = (BRU) AbstractC12100Xa.A0V(listA1R);
                C0WC c0wc12 = ((C23109AxG) this.A03).A0D;
                do {
                    value = c0wc12.getValue();
                    C23938BRp c23938BRp2 = (C23938BRp) value;
                    e6d = (E6D) btp4.A01;
                    interfaceC21908AcS = c23938BRp2.A03;
                    str2 = c23938BRp2.A05;
                    z = c23938BRp2.A0C;
                    z2 = c23938BRp2.A09;
                    i = c23938BRp2.A00;
                    z3 = c23938BRp2.A0A;
                    z4 = c23938BRp2.A08;
                    str3 = c23938BRp2.A04;
                    z5 = c23938BRp2.A0B;
                    z6 = c23938BRp2.A07;
                    C24750yX.A0G(e6d, 0);
                } while (!c0wc12.AH4(value, new C23938BRp(e6d, bru2, interfaceC21908AcS, str2, str3, listA1R, i, z, z2, z3, z4, z5, z6)));
                if (!e6d.equals(DKD.A00)) {
                    if (e6d.equals(DKI.A00)) {
                        i2 = 283774750;
                        AbstractC22354AkF.A1R(((C23109AxG) this.A03).A04, "single_bot_immersive_query_success", 283774750);
                        c81093pf = ((C23109AxG) this.A03).A04;
                        num2 = C0RG.A00;
                    }
                    return C0Es.A00;
                }
                i2 = 283774750;
                AbstractC22354AkF.A1R(((C23109AxG) this.A03).A04, "single_bot_immersive_query_failure", 283774750);
                c81093pf = ((C23109AxG) this.A03).A04;
                num2 = C0RG.A01;
                C24750yX.A0G(num2, 0);
                C81093pf.A02(c81093pf, num2, i2);
                return C0Es.A00;
            case 10:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                BTS bts3 = (BTS) this.A02;
                lithoView = (LithoView) this.A01;
                FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(((C75) this.A03).A07);
                MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k((AbstractC25831CFz) this.A03);
                ThreadKey threadKeyA1e = ((C75) this.A03).A1e();
                BSX bsx = bts3 != null ? (BSX) bts3.A01 : null;
                C273418w.A0G(((C75) this.A03).A04);
                boolean zA1X2 = C18N.A1X(C1CO.A05(((C75) this.A03).A07.getValue()), 72340890082547836L);
                boolean zA1X3 = C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(((C75) this.A03).A04), AbstractC165607oQ.A0C(((C75) this.A03).A07)), 72340890083596423L);
                C75 c75 = (C75) this.A03;
                boolean z15 = c75.A02;
                EnumC25998CMs enumC25998CMs = (EnumC25998CMs) C23108AxF.A01(c75.A08);
                C23897BQa c23897BQa = (C23897BQa) ((C23108AxF) ((C75) this.A03).A08.getValue()).A0A.getValue();
                Object obj6 = this.A03;
                c25206BsI = new C25233Bsk(fbUserSessionA0C, bsx, c23897BQa, enumC25998CMs, threadKeyA1e, migColorSchemeA0k, AbstractC22352AkD.A0w(obj6, 35), AbstractC22352AkD.A0w(obj6, 36), AbstractC22352AkD.A0w(obj6, 37), AbstractC22352AkD.A0w(obj6, 38), AbstractC22352AkD.A0w(obj6, 39), AbstractC22352AkD.A0w(obj6, 40), AbstractC22352AkD.A0w(obj6, 41), AbstractC22352AkD.A0v(obj6, 15), zA1X2, zA1X3, z15);
                lithoView.A11(c25206BsI);
                return C0Es.A00;
            case 11:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                EnumC25998CMs enumC25998CMs2 = (EnumC25998CMs) this.A02;
                lithoView = (LithoView) this.A01;
                FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(((C75) this.A03).A07);
                MigColorScheme migColorSchemeA0k2 = AbstractC22354AkF.A0k((AbstractC25831CFz) this.A03);
                ThreadKey threadKeyA1e2 = ((C75) this.A03).A1e();
                BTS btsA00 = C23108AxF.A00(((C75) this.A03).A08);
                BSX bsx2 = btsA00 != null ? (BSX) btsA00.A01 : null;
                C273418w.A0G(((C75) this.A03).A04);
                boolean zA1X4 = C18N.A1X(C1CO.A05(((C75) this.A03).A07.getValue()), 72340890082547836L);
                boolean zA1X5 = C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(((C75) this.A03).A04), AbstractC165607oQ.A0C(((C75) this.A03).A07)), 72340890083596423L);
                C75 c752 = (C75) this.A03;
                boolean z16 = c752.A02;
                C23897BQa c23897BQa2 = (C23897BQa) ((C23108AxF) c752.A08.getValue()).A0A.getValue();
                Object obj7 = this.A03;
                c25206BsI = new C25233Bsk(fbUserSessionA0C2, bsx2, c23897BQa2, enumC25998CMs2, threadKeyA1e2, migColorSchemeA0k2, AbstractC22352AkD.A0w(obj7, 42), AbstractC22352AkD.A0w(obj7, 43), AbstractC22352AkD.A0w(obj7, 44), AbstractC22352AkD.A0w(obj7, 45), AbstractC22352AkD.A0w(obj7, 46), AbstractC22352AkD.A0w(obj7, 47), AbstractC22352AkD.A0w(obj7, 48), AbstractC22352AkD.A0v(obj7, 16), zA1X4, zA1X5, z16);
                lithoView.A11(c25206BsI);
                return C0Es.A00;
            case 12:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                C23897BQa c23897BQa3 = (C23897BQa) this.A02;
                lithoView = (LithoView) this.A01;
                FbUserSession fbUserSessionA0C3 = AbstractC165607oQ.A0C(((C75) this.A03).A07);
                MigColorScheme migColorSchemeA0k3 = AbstractC22354AkF.A0k((AbstractC25831CFz) this.A03);
                ThreadKey threadKeyA1e3 = ((C75) this.A03).A1e();
                BTS btsA002 = C23108AxF.A00(((C75) this.A03).A08);
                BSX bsx3 = btsA002 != null ? (BSX) btsA002.A01 : null;
                C273418w.A0G(((C75) this.A03).A04);
                boolean zA1X6 = C18N.A1X(C1CO.A05(((C75) this.A03).A07.getValue()), 72340890082547836L);
                boolean zA1X7 = C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(((C75) this.A03).A04), AbstractC165607oQ.A0C(((C75) this.A03).A07)), 72340890083596423L);
                C75 c753 = (C75) this.A03;
                boolean z17 = c753.A02;
                EnumC25998CMs enumC25998CMs3 = (EnumC25998CMs) C23108AxF.A01(c753.A08);
                Object obj8 = this.A03;
                c25206BsI = new C25233Bsk(fbUserSessionA0C3, bsx3, c23897BQa3, enumC25998CMs3, threadKeyA1e3, migColorSchemeA0k3, AbstractC22352AkD.A0w(obj8, 49), AbstractC22352AkD.A0w(obj8, 50), AbstractC22352AkD.A0w(obj8, 51), AbstractC22352AkD.A0w(obj8, 52), AbstractC22352AkD.A0w(obj8, 53), AbstractC22352AkD.A0w(obj8, 54), AbstractC22352AkD.A0w(obj8, 55), AbstractC22352AkD.A0v(obj8, 17), zA1X6, zA1X7, z17);
                lithoView.A11(c25206BsI);
                return C0Es.A00;
            case 13:
                C0AY c0ay4 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C0AX.A01(objA0F);
                    bql = (BQL) this.A02;
                    LithoView lithoView6 = (LithoView) this.A01;
                    if (lithoView6 != null) {
                        FbUserSession fbUserSessionA0C4 = AbstractC165607oQ.A0C(((C23357B5d) this.A03).A0B);
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(((C23357B5d) this.A03).A07);
                        Bundle bundle = ((Fragment) this.A03).mArguments;
                        String string = bundle != null ? bundle.getString("UGCRemixFragment.bot_creator_name") : null;
                        C23357B5d c23357B5d = (C23357B5d) this.A03;
                        C45441zC c45441zC = c23357B5d.A08;
                        C34781ei c34781eiA0P = AbstractC22357AkI.A0P(c23357B5d.A06);
                        BTQ btq = (BTQ) AbstractC22353AkE.A0Z(((C23357B5d) this.A03).A0A).A0h.getValue();
                        C23357B5d c23357B5d2 = (C23357B5d) this.A03;
                        AbstractC27651CzM abstractC27651CzM = c23357B5d2.A02;
                        D8F d8f = c23357B5d2.A09;
                        String strA1X = c23357B5d2.A1X();
                        C2ON c2onA01 = C23357B5d.A01((C23357B5d) this.A03);
                        String strA08 = AiBotCreationViewModel.A08(((C23357B5d) this.A03).A0A);
                        boolean zA1b = AbstractC22362AkN.A1b(((C23357B5d) this.A03).A0B);
                        Object obj9 = this.A03;
                        lithoView6.A11(new C25206BsI(c2onA01, fbUserSessionA0C4, btq, c45441zC, abstractC27651CzM, d8f, bql, c34781eiA0P, migColorSchemeA0o, string, strA1X, strA08, AbstractC22352AkD.A0w(obj9, 56), AbstractC22352AkD.A0w(obj9, 57), AbstractC22352AkD.A0w(obj9, 58), AbstractC22352AkD.A0w(obj9, 59), AbstractC22352AkD.A0v(obj9, 21), zA1b));
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    bql = (BQL) this.A02;
                    C0AX.A01(objA0F);
                }
                if (bql != null) {
                    while (bql.A06) {
                        AbstractC22360AkL.A1G(((C23357B5d) this.A03).A08);
                        this.A02 = bql;
                        this.A00 = 1;
                        if (AbstractC22357AkI.A0l(this) == c0ay4) {
                            return c0ay4;
                        }
                    }
                }
                return C0Es.A00;
            case 14:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                BTQ btq2 = (BTQ) this.A02;
                lithoView = (LithoView) this.A01;
                if (lithoView != null) {
                    FbUserSession fbUserSessionA0C5 = AbstractC165607oQ.A0C(((C23357B5d) this.A03).A0B);
                    MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(((C23357B5d) this.A03).A07);
                    Bundle bundle2 = ((Fragment) this.A03).mArguments;
                    String string2 = bundle2 != null ? bundle2.getString("UGCRemixFragment.bot_creator_name") : null;
                    C23357B5d c23357B5d3 = (C23357B5d) this.A03;
                    C45441zC c45441zC2 = c23357B5d3.A08;
                    C34781ei c34781eiA0P2 = AbstractC22357AkI.A0P(c23357B5d3.A06);
                    BQL bql2 = (BQL) ((C23086Awr) ((C23357B5d) this.A03).A0C.getValue()).A05.getValue();
                    C23357B5d c23357B5d4 = (C23357B5d) this.A03;
                    AbstractC27651CzM abstractC27651CzM2 = c23357B5d4.A02;
                    D8F d8f2 = c23357B5d4.A09;
                    String strA1X2 = c23357B5d4.A1X();
                    C2ON c2onA012 = C23357B5d.A01((C23357B5d) this.A03);
                    String strA082 = AiBotCreationViewModel.A08(((C23357B5d) this.A03).A0A);
                    boolean zA1b2 = AbstractC22362AkN.A1b(((C23357B5d) this.A03).A0B);
                    Object obj10 = this.A03;
                    c25206BsI = new C25206BsI(c2onA012, fbUserSessionA0C5, btq2, c45441zC2, abstractC27651CzM2, d8f2, bql2, c34781eiA0P2, migColorSchemeA0o2, string2, strA1X2, strA082, AbstractC22352AkD.A0w(obj10, 60), AbstractC22352AkD.A0w(obj10, 61), AbstractC22352AkD.A0w(obj10, 62), AbstractC22352AkD.A0w(obj10, 63), AbstractC22352AkD.A0v(obj10, 22), zA1b2);
                    lithoView.A11(c25206BsI);
                }
                return C0Es.A00;
            case 15:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                E66 e66 = (E66) this.A02;
                if (e66 != null) {
                    Context contextA0C = AbstractC22353AkE.A0C(this.A03);
                    FbUserSession fbUserSessionA0C6 = AbstractC165607oQ.A0C(((C23357B5d) this.A03).A0B);
                    C0X0 c0x0A09 = AbstractC22352AkD.A09((Fragment) this.A03);
                    Resources resourcesA05 = AbstractC93744aC.A05((Fragment) this.A03);
                    C24750yX.A0C(resourcesA05);
                    Activity activityA1Q = ((C62082rd) this.A03).A1Q();
                    View view2 = (View) this.A01;
                    Object value9 = ((C23357B5d) this.A03).A0A.getValue();
                    C23357B5d c23357B5d5 = (C23357B5d) this.A03;
                    C34820Gfu c34820Gfu = c23357B5d5.A01;
                    C18O.A1P(fbUserSessionA0C6, 2, value9);
                    if (e66 instanceof BUo) {
                        if (c34820Gfu != null) {
                            c34820Gfu.DDQ();
                        }
                        BUo bUo = (BUo) e66;
                        if (bUo != null) {
                            C27847D9o c27847D9o = new C27847D9o(contextA0C, c0x0A09, fbUserSessionA0C6, AbstractC44921yC.A00(view2));
                            String str25 = C1CL.A02(fbUserSessionA0C6).mUserId;
                            if (str25 != null) {
                                if (activityA1Q != null) {
                                    activityA1Q.finish();
                                }
                                C27847D9o.A02(c27847D9o, ThreadKey.A0K(Long.parseLong(bUo.A00), Long.parseLong(str25)));
                            }
                        }
                        num = C0RG.A00;
                    } else if (e66.equals(C28052DJx.A00)) {
                        String strA0t = C18N.A0t(contextA0C, 2132018363);
                        C34820Gfu c34820GfuA0D = c23357B5d5.A01;
                        if (c34820GfuA0D == null) {
                            c34820GfuA0D = AbstractC22363AkO.A0D(c23357B5d5, strA0t);
                            c23357B5d5.A01 = c34820GfuA0D;
                        }
                        c34820GfuA0D.ABM();
                    } else {
                        if (!(e66 instanceof BUp)) {
                            throw C18N.A16();
                        }
                        String strA0k = AbstractC93744aC.A0k(resourcesA05, 2132018348);
                        String str26 = ((BUp) e66).A00;
                        C24750yX.A0G(str26, 1);
                        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
                        Context context4 = c23357B5d5.getContext();
                        if (context4 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C23061AwO c23061AwOA04 = c93784aGA0l.A04(context4);
                        c23061AwOA04.A0J(str26);
                        c23061AwOA04.A0P(strA0k);
                        c23061AwOA04.A0K(true);
                        c23061AwOA04.A0F(DC2.A00, AbstractC93744aC.A05(c23357B5d5).getString(2132018346));
                        AbstractC22355AkG.A17(c23061AwOA04);
                        if (c34820Gfu != null) {
                            c34820Gfu.DDQ();
                        }
                        num = C0RG.A01;
                    }
                    C24750yX.A0G(num, 0);
                    AbstractC26261CaW.A00(num, 400898017);
                }
                return C0Es.A00;
            case 16:
                C0AY c0ay5 = C0AY.A02;
                int i12 = this.A00;
                ?? r6 = 2;
                ?? r7 = 1;
                try {
                } catch (Exception unused) {
                    obj2 = C17700kr.A00;
                    str = r6;
                    obj3 = r7;
                }
                if (i12 == 0) {
                    C0AX.A01(objA0F);
                    AbstractC63382tr abstractC63382trA003 = AbstractC43031uk.A00();
                    C22436Ala c22436Ala = new C22436Ala(this.A03, null, 7);
                    this.A00 = 1;
                    if (AbstractC42681u7.A00(this, abstractC63382trA003, c22436Ala) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i12 != 1) {
                        if (i12 != 2) {
                            if (i12 != 3) {
                                if (i12 != 4) {
                                    throw AnonymousClass001.A0N();
                                }
                                C0AX.A01(objA0F);
                                return C0Es.A00;
                            }
                            String str27 = (String) this.A02;
                            Object obj11 = this.A01;
                            C0AX.A01(objA0F);
                            r6 = str27;
                            r7 = obj11;
                            obj2 = (List) objA0F;
                            str = r6;
                            obj3 = r7;
                            abstractC63382trA00 = AbstractC43031uk.A00();
                            c29026Dlo = new C29026Dlo(this.A03, obj2, obj3, str, null, 4);
                            this.A01 = null;
                            this.A02 = null;
                            this.A00 = 4;
                            if (AbstractC42681u7.A00(this, abstractC63382trA00, c29026Dlo) == c0ay5) {
                                return c0ay5;
                            }
                            return C0Es.A00;
                        }
                        C0AX.A01(objA0F);
                        C27630Cyw c27630Cyw = (C27630Cyw) objA0F;
                        CZ9 cz9 = c27630Cyw.A00.A00;
                        String str28 = cz9 == null ? cz9.A00 : null;
                        C23138Axp c23138Axp = (C23138Axp) this.A03;
                        D5R d5r = c27630Cyw.A01;
                        long j = C23138Axp.A07;
                        c23138Axp.A03 = d5r;
                        MetaAiCustomizationRepository metaAiCustomizationRepository = c23138Axp.A04;
                        this.A01 = c27630Cyw;
                        this.A02 = str28;
                        this.A00 = 3;
                        objA0F = metaAiCustomizationRepository.A01.A04(this);
                        r6 = str28;
                        r7 = c27630Cyw;
                        if (objA0F == c0ay5) {
                            return c0ay5;
                        }
                        obj2 = (List) objA0F;
                        str = r6;
                        obj3 = r7;
                        abstractC63382trA00 = AbstractC43031uk.A00();
                        c29026Dlo = new C29026Dlo(this.A03, obj2, obj3, str, null, 4);
                        this.A01 = null;
                        this.A02 = null;
                        this.A00 = 4;
                        if (AbstractC42681u7.A00(this, abstractC63382trA00, c29026Dlo) == c0ay5) {
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0F);
                }
                C23138Axp c23138Axp2 = (C23138Axp) this.A03;
                long j2 = C23138Axp.A07;
                MetaAiCustomizationRepository metaAiCustomizationRepository2 = c23138Axp2.A04;
                this.A00 = 2;
                objA0F = metaAiCustomizationRepository2.A01.A03(this);
                if (objA0F == c0ay5) {
                    return c0ay5;
                }
                C27630Cyw c27630Cyw2 = (C27630Cyw) objA0F;
                CZ9 cz92 = c27630Cyw2.A00.A00;
                if (cz92 == null) {
                }
                C23138Axp c23138Axp3 = (C23138Axp) this.A03;
                D5R d5r2 = c27630Cyw2.A01;
                long j3 = C23138Axp.A07;
                c23138Axp3.A03 = d5r2;
                MetaAiCustomizationRepository metaAiCustomizationRepository3 = c23138Axp3.A04;
                this.A01 = c27630Cyw2;
                this.A02 = str28;
                this.A00 = 3;
                objA0F = metaAiCustomizationRepository3.A01.A04(this);
                r6 = str28;
                r7 = c27630Cyw2;
                if (objA0F == c0ay5) {
                }
                obj2 = (List) objA0F;
                str = r6;
                obj3 = r7;
                abstractC63382trA00 = AbstractC43031uk.A00();
                c29026Dlo = new C29026Dlo(this.A03, obj2, obj3, str, null, 4);
                this.A01 = null;
                this.A02 = null;
                this.A00 = 4;
                if (AbstractC42681u7.A00(this, abstractC63382trA00, c29026Dlo) == c0ay5) {
                }
                return C0Es.A00;
            case 17:
                C0AY c0ay6 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(objA0F);
                    MetaAIDigestFetchService metaAIDigestFetchService = ((C23119AxV) this.A03).A00;
                    Context context5 = (Context) this.A01;
                    FbUserSession fbUserSession4 = (FbUserSession) this.A02;
                    this.A00 = 1;
                    objA0F = metaAIDigestFetchService.A02(context5, fbUserSession4, this);
                    if (objA0F == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                E6G e6g = (E6G) objA0F;
                if (e6g instanceof BUz) {
                    BUz bUz = (BUz) e6g;
                    AbstractC22355AkG.A1W(((C23119AxV) this.A03).A01, bUz.A01);
                    c0wc2 = ((C23119AxV) this.A03).A02;
                    objValueOf = bUz.A00;
                    c0wc2.D60(objValueOf);
                }
                return C0Es.A00;
            case 18:
                C0AY c0ay7 = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    C0AX.A01(objA0F);
                    boolean z18 = !AbstractC22359AkK.A1a(((C23119AxV) this.A03).A01);
                    MetaAIDigestFetchService metaAIDigestFetchService2 = ((C23119AxV) this.A03).A00;
                    Context context6 = (Context) this.A01;
                    FbUserSession fbUserSession5 = (FbUserSession) this.A02;
                    this.A00 = 1;
                    objA0F = metaAIDigestFetchService2.A03(context6, fbUserSession5, this, z18);
                    if (objA0F == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                E6H e6h = (E6H) objA0F;
                if (e6h instanceof BV1) {
                    c0wc2 = ((C23119AxV) this.A03).A01;
                    objValueOf = Boolean.valueOf(((BV1) e6h).A00);
                    c0wc2.D60(objValueOf);
                }
                return C0Es.A00;
            case 19:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                MetaAiRepository metaAiRepositoryA05 = C143036mS.A05((C143036mS) this.A03);
                Application application = (Application) this.A01;
                this.A00 = 1;
                objA03 = metaAiRepositoryA05.A01(application, this);
                if (objA03 == c0ay) {
                }
                return C0Es.A00;
            case 20:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
                if (c34781eiA0U.A14((FbUserSession) this.A03)) {
                    Context context7 = (Context) this.A01;
                    AnonymousClass473 anonymousClass473A0i = AbstractC165617oR.A0i(this.A03);
                    EnumC39809IvG enumC39809IvG = EnumC39809IvG.A04;
                    EnumC39808IvF enumC39808IvF = EnumC39808IvF.A02;
                    C2ON c2on = (C2ON) this.A02;
                    JGV.A00(context7, anonymousClass473A0i, enumC39808IvF, enumC39809IvG, c2on != null ? c2on.name() : null);
                } else if (AbstractC22359AkK.A1V((FbUserSession) this.A03, c34781eiA0U) || c34781eiA0U.A13((FbUserSession) this.A03)) {
                    if (!C18N.A1X(AbstractC93734aB.A0o(this.A03, 0), 72340211483546125L)) {
                        HXU.A00((Context) this.A01);
                    }
                    FbUserSession fbUserSession6 = (FbUserSession) this.A03;
                    Context context8 = (Context) this.A01;
                    C2ON c2on2 = (C2ON) this.A02;
                    if (C18N.A1X(AbstractC22359AkK.A0k(c34781eiA0U, fbUserSession6), 2378183220696650250L)) {
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        BitSet bitSetA1D = AbstractC93734aB.A1D(0);
                        linkedHashMapA10.put("is_prefetch", true);
                        if (c2on2 == null) {
                            c2on2 = C2ON.A0x;
                        }
                        long jA00 = AbstractC26247CaI.A00(c2on2, fbUserSession6);
                        if (bitSetA1D.nextClearBit(0) < 0) {
                            throw AbstractC165607oQ.A0z();
                        }
                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHA.A00);
                        }
                        new C48944Ndo(true, "com.bloks.www.gen_ai.ai_studio.BloksGenAIStudioImmersiveHomeScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, jA00, true).A02(new LFO(new BTE((BT6) null, (String) null, (String) null, (List) null, true), null, null, null, null, false), AbstractC40364JBh.A00(context8, null, true), null, true);
                    }
                } else if (!C24750yX.areEqual(c34781eiA0U.A0m((FbUserSession) this.A03), "list_bloks")) {
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A03;
                    C24750yX.A0G(anonymousClass473, 0);
                    if (C34781ei.A02(c34781eiA0U).A01(anonymousClass473)) {
                        if (!C18N.A1X(AbstractC93734aB.A0o(this.A03, 0), 72340211483546125L)) {
                            HXU.A00((Context) this.A01);
                        }
                        FbUserSession fbUserSession7 = (FbUserSession) this.A03;
                        Context context9 = (Context) this.A01;
                        C2ON c2on3 = (C2ON) this.A02;
                        if (C18N.A1X(AbstractC22359AkK.A0k(c34781eiA0U, fbUserSession7), 2378183220696650250L)) {
                            LinkedHashMap linkedHashMapA103 = C18N.A10();
                            BitSet bitSetA1D2 = AbstractC93734aB.A1D(0);
                            if (c2on3 == null) {
                                c2on3 = C2ON.A0x;
                            }
                            long jA002 = AbstractC26247CaI.A00(c2on3, fbUserSession7);
                            if (bitSetA1D2.nextClearBit(0) < 0) {
                                throw AbstractC165607oQ.A0z();
                            }
                            LinkedHashMap linkedHashMapA104 = C18N.A10();
                            Iterator itA102 = AnonymousClass001.A10(linkedHashMapA103);
                            while (itA102.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                                AbstractC165637oT.A1R(entryA132.getKey(), linkedHashMapA104, entryA132, DH9.A00);
                            }
                            new C48944Ndo(true, "com.bloks.www.gen_ai.ai_studio.BloksGenAIStudioHomeScreenQuery", null, C05A.A0A(linkedHashMapA103), linkedHashMapA104, 719983200, jA002, true).A02(new LFO(new BTE((BT6) null, (String) null, (String) null, (List) null, true), null, null, null, null, false), AbstractC40364JBh.A00(context9, null, true), null, true);
                        }
                    } else {
                        Object objA0u2 = AbstractC22353AkE.A0u(this.A03, 82527);
                        Object obj12 = this.A01;
                        Object obj13 = this.A03;
                        C18O.A1K(obj12, 0, obj13);
                        Integer num3 = C0RG.A00;
                        AbstractC42681u7.A02(null, AbstractC43031uk.A02(num3), new C22389Akp(objA0u2, obj13, obj12, (InterfaceC09350Kg) null, 39), AbstractC43031uk.A06(num3), 2);
                    }
                }
                return C0Es.A00;
            case 21:
                C0AY c0ay8 = C0AY.A02;
                int i16 = this.A00;
                if (i16 == 0) {
                    C0AX.A01(objA0F);
                    if (AbstractC22357AkI.A0P(((AiBotProactiveNudgingHandler) this.A03).A03).A1T(AbstractC93744aC.A0n((ThreadKey) this.A02))) {
                        AiBotProactiveNudgingHandler aiBotProactiveNudgingHandler = (AiBotProactiveNudgingHandler) this.A03;
                        ThreadKey threadKey3 = (ThreadKey) this.A02;
                        this.A00 = 1;
                        objA0F = AiBotProactiveNudgingHandler.A00(aiBotProactiveNudgingHandler, threadKey3, this);
                        if (objA0F == c0ay8) {
                            return c0ay8;
                        }
                    }
                    return C0Es.A00;
                }
                if (i16 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                ThreadSummary threadSummary = (ThreadSummary) objA0F;
                if (threadSummary != null && !C2P5.A0H(threadSummary)) {
                    C273418w.A0G(((AiBotProactiveNudgingHandler) this.A03).A03);
                    if (C18N.A1X(C1CO.A0B(this.A01, 0), 36324849114699717L)) {
                        C45401z8 c45401z8A0Q = AbstractC22357AkI.A0Q(((AiBotProactiveNudgingHandler) this.A03).A04);
                        long jA06 = C18O.A06(C45401z8.A03(c45401z8A0Q), C45401z8.A05(c45401z8A0Q).A00("meta_ai_last_nudge_trigger_timestamp"));
                        C273418w.A0G(((AiBotProactiveNudgingHandler) this.A03).A03);
                        if (C273418w.A00(((AiBotProactiveNudgingHandler) this.A03).A05) - jA06 < C18N.A08(C1CO.A0B(this.A01, 0), 36606324091592620L) * 60 * 60 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) {
                            C273418w.A0G(((AiBotProactiveNudgingHandler) this.A03).A03);
                            if (C18N.A1X(C1CO.A0B(this.A01, 0), 36324849114830790L)) {
                                ((AiBotProactiveNudgingHandler) this.A03).A08.ARf(new AiBotStartProactiveNudgingEvent());
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 22:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                C4CT c4ct2 = (C4CT) this.A02;
                C43021uj c43021uj = (C43021uj) this.A03;
                if (c4ct2 != null) {
                    boolean z19 = c4ct2 instanceof C43301vK;
                    if (z19 && ((c4ct = c43021uj.A00) == null || !AnonymousClass001.A1N(c4ct instanceof C43301vK ? 1 : 0))) {
                        ((InterfaceC30159EAt) this.A01).Cha();
                        ((C43021uj) this.A03).A0B.A01();
                    } else if ((c4ct2 instanceof BWA) && ((BWA) c4ct2).A02) {
                        C4CT c4ct3 = c43021uj.A00;
                        if (c4ct3 != null) {
                            boolean z20 = c4ct3 instanceof C43301vK;
                            if (z20) {
                                ((InterfaceC30159EAt) this.A01).ChN();
                                ((C43021uj) this.A03).A0B.A00();
                            }
                        }
                    }
                    ((C43021uj) this.A03).A00 = c4ct2;
                }
                return C0Es.A00;
            case 23:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                Object obj14 = this.A02;
                C43021uj c43021uj2 = (C43021uj) this.A03;
                C0WF c0wf = c43021uj2.A0X;
                C22561Ang c22561AngA00 = C22561Ang.A00(obj14, c43021uj2, this.A01, null, 27);
                this.A00 = 1;
                objA03 = C0B1.A00(this, c22561AngA00, c0wf);
                if (objA03 == c0ay) {
                }
                return C0Es.A00;
            case 24:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                Object obj15 = this.A02;
                Object value10 = ((C43021uj) this.A03).A0P.getValue();
                if (value10 != null) {
                    boolean z21 = value10 instanceof C43301vK;
                    if (z21) {
                        if (AbstractC22359AkK.A1Y(obj15)) {
                            ((InterfaceC30159EAt) this.A01).ChX();
                        } else if (C18O.A1Y(obj15, false)) {
                            ((InterfaceC30159EAt) this.A01).ChR();
                        }
                    }
                }
                return C0Es.A00;
            case 25:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(((ThreadThemeInfo) this.A02).A0O);
                View view3 = (View) this.A01;
                if (view3 != null) {
                    view3.setBackground(colorDrawableA06);
                }
                C27485Cvu c27485Cvu = (C27485Cvu) this.A03;
                ViewGroup viewGroup = c27485Cvu.A00;
                ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) this.A02;
                viewGroup.setBackground(colorDrawableA06);
                Uri uri = threadThemeInfo.A0W;
                if (uri != null) {
                    new C22772ArP(null, null, c27485Cvu.A01, null, C5LL.A01(uri, null), null, "rendercore", AbstractC066106z.A00().hashCode(), false);
                }
                return C0Es.A00;
            case 26:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                C80113nm c80113nm = (C80113nm) this.A02;
                int i18 = C28358DWb.A0c;
                AbstractC22363AkO.A1S(c80113nm);
                C28358DWb.A02((BT1) this.A01, (C28358DWb) this.A03);
                return C0Es.A00;
            case 27:
                C0AY c0ay9 = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return obj;
                }
                C0AX.A01(objA0F);
                CreateAvatarDetailsImageHelper createAvatarDetailsImageHelper = (CreateAvatarDetailsImageHelper) this.A03;
                Uri uri2 = (Uri) this.A01;
                this.A00 = 1;
                objA00 = CreateAvatarDetailsImageHelper.A00(uri2, createAvatarDetailsImageHelper, this);
                return objA00 == c0ay9 ? c0ay9 : objA00;
            case 28:
                C0AY c0ay10 = C0AY.A02;
                int i20 = this.A00;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return obj;
                }
                C0AX.A01(objA0F);
                CreateAvatarDetailsImageHelper createAvatarDetailsImageHelper2 = (CreateAvatarDetailsImageHelper) this.A03;
                Uri uri3 = (Uri) this.A02;
                this.A00 = 1;
                objA00 = CreateAvatarDetailsImageHelper.A00(uri3, createAvatarDetailsImageHelper2, this);
                if (objA00 == c0ay10) {
                    return c0ay10;
                }
                break;
            case 29:
                C0AY c0ay11 = C0AY.A02;
                int i21 = this.A00;
                if (i21 == 0) {
                    C0AX.A01(objA0F);
                    objA0u = AbstractC22353AkE.A0u(this.A01, 82573);
                    PoseRepository poseRepository = (PoseRepository) AbstractC22353AkE.A0u(this.A01, 82574);
                    this.A02 = objA0u;
                    this.A00 = 1;
                    objA0F = poseRepository.A02(this);
                    if (objA0F == c0ay11) {
                        return c0ay11;
                    }
                } else {
                    if (i21 != 1) {
                        if (i21 != 2) {
                            if (i21 != 3) {
                                throw AnonymousClass001.A0N();
                            }
                            c22455Alv = (C22455Alv) this.A02;
                            C0AX.A01(objA0F);
                            c22455Alv3 = (C22455Alv) objA0F;
                            if (c22455Alv3 != null) {
                                return new BTS(c22455Alv, c22455Alv3, 12);
                            }
                            return null;
                        }
                        c22455Alv = (C22455Alv) this.A03;
                        objA0u = this.A02;
                        C0AX.A01(objA0F);
                        c22455Alv2 = (C22455Alv) AbstractC12100Xa.A0V((List) objA0F);
                        if (c22455Alv2 != null) {
                            String str29 = c22455Alv2.A05;
                            this.A02 = c22455Alv;
                            this.A03 = null;
                            this.A00 = 3;
                            objA0F = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C29016DlC(objA0u, str29, null, 2, true));
                            if (objA0F == c0ay11) {
                                return c0ay11;
                            }
                            c22455Alv3 = (C22455Alv) objA0F;
                            if (c22455Alv3 != null) {
                            }
                        }
                        return null;
                    }
                    objA0u = this.A02;
                    C0AX.A01(objA0F);
                }
                c22455Alv = (C22455Alv) AbstractC12100Xa.A0V((List) objA0F);
                if (c22455Alv == null) {
                    return null;
                }
                this.A02 = objA0u;
                this.A03 = c22455Alv;
                this.A00 = 2;
                objA0F = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C29039Dm1(objA0u, null, 5, false));
                if (objA0F == c0ay11) {
                    return c0ay11;
                }
                c22455Alv2 = (C22455Alv) AbstractC12100Xa.A0V((List) objA0F);
                if (c22455Alv2 != null) {
                }
                return null;
            case 30:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                C37971kW c37971kW = (C37971kW) this.A03;
                FbUserSession fbUserSession8 = (FbUserSession) this.A02;
                Context context10 = (Context) this.A01;
                L8C l8c = L8C.A0A;
                if (!C18O.A1W(C0RG.A0C, c37971kW.A06(context10, fbUserSession8))) {
                    C37971kW.A01((Context) this.A01, (FbUserSession) this.A02, l8c, (C37971kW) this.A03);
                }
                return C0Es.A00;
            case 31:
                C0AY c0ay12 = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return obj;
                }
                C0AX.A01(objA0F);
                AbstractC22357AkI.A1V((InterfaceC880948m) ((C27490Cvz) this.A03).A01.remove(this.A02));
                Object obj16 = this.A03;
                Object obj17 = this.A02;
                Object obj18 = this.A01;
                this.A00 = 1;
                objA00 = AbstractC42831uN.A00(this, C22561Ang.A00(obj18, obj16, obj17, null, 32));
                if (objA00 == c0ay12) {
                    return c0ay12;
                }
                break;
            case 32:
                c0ay = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                C273418w c273418w = (C273418w) this.A01;
                int i24 = C23336B4g.A0E;
                InterfaceC17500kW interfaceC17500kWA15 = AbstractC22359AkK.A15(((CWP) C273418w.A0D(c273418w)).A00(AnonymousClass001.A07(this.A02)));
                C22412AlC c22412AlCA00 = C22412AlC.A00(this.A03, 58);
                this.A00 = 1;
                objA03 = interfaceC17500kWA15.collect(c22412AlCA00, this);
                if (objA03 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                C119645kW c119645kW = (C119645kW) AbstractC165617oR.A0o(this.A02);
                QuickPromotionFolderInterstitialImplementation quickPromotionFolderInterstitialImplementation = (QuickPromotionFolderInterstitialImplementation) this.A03;
                c119645kW.A02(quickPromotionFolderInterstitialImplementation.A00, quickPromotionFolderInterstitialImplementation.A01, quickPromotionFolderInterstitialImplementation.A03, C22946AuJ.A00, (InterstitialTrigger) this.A01);
                return C0Es.A00;
            case 34:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                AbstractC36680HbT.A00((C36624HaZ) this.A02, new C44871L9k(C24750yX.A07(((EnumC25953CKz) this.A03).name())), (InterfaceC44543KyP) this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                if (i25 == 0) {
                    C0AX.A01(objA0F);
                    StickerSuggestionsRepository stickerSuggestionsRepository = (StickerSuggestionsRepository) C273418w.A0D(((StickerSuggestionsController) this.A03).A0H);
                    ThreadKey threadKey4 = (ThreadKey) this.A02;
                    List list13 = (List) ((StickerSuggestionsController) this.A03).A01.A00;
                    this.A00 = 1;
                    objA0F = stickerSuggestionsRepository.A00(threadKey4, list13, this);
                    if (objA0F == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i25 != 1) {
                        if (i25 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0F);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0F);
                }
                if (AnonymousClass001.A1U(objA0F) && C24750yX.areEqual(this.A01, ((StickerSuggestionsController) this.A03).A08)) {
                    ThreadKey threadKey5 = ((StickerSuggestionsController) this.A03).A04;
                    if (C24750yX.areEqual(threadKey5 != null ? threadKey5.A0z() : null, ((ThreadKey) this.A02).A0z())) {
                        List listA01 = ((StickerSuggestionsRepository) C273418w.A0D(((StickerSuggestionsController) this.A03).A0H)).A01((ThreadKey) this.A02, (List) this.A01);
                        StickerSuggestionsController stickerSuggestionsController = (StickerSuggestionsController) this.A03;
                        stickerSuggestionsController.A01 = new C186318pn(listA01, (List) stickerSuggestionsController.A01.A00);
                        InterfaceC12030Wt interfaceC12030Wt = ((StickerSuggestionsController) this.A03).A0L;
                        this.A00 = 2;
                        objA03 = interfaceC12030Wt.emit(listA01, this);
                        if (objA03 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 36:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                List<C22645Ap7> list14 = (List) this.A02;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                A1B a1b = (A1B) this.A03;
                for (C22645Ap7 c22645Ap7 : list14) {
                    arrayListA0t.add(new BSQ(String.valueOf(c22645Ap7.A0B), c22645Ap7.A0I, C24750yX.A03(c22645Ap7.A03), C24750yX.A03(c22645Ap7.A02), ((C22625Aon) C273418w.A0D(a1b.A05)).A00(C22636Aoy.A00), 4));
                }
                A1B a1b2 = (A1B) this.A03;
                Set setA0w = AbstractC12100Xa.A0w(AbstractC12100Xa.A0p(AbstractC16950jO.A1N(arrayListA0t), 3));
                Set setA0w2 = AbstractC12100Xa.A0w(AbstractC12100Xa.A0p(AbstractC16950jO.A1N(a1b2.A06), 3));
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                int i26 = 0;
                do {
                    if (i26 % 2 != 0 || setA0w.isEmpty()) {
                        if (!setA0w2.isEmpty()) {
                            objA0N = AbstractC12100Xa.A0N(setA0w2);
                            setA0w2.remove(objA0N);
                        }
                        i26++;
                    } else {
                        objA0N = AbstractC12100Xa.A0N(setA0w);
                        setA0w.remove(objA0N);
                    }
                    if (objA0N != null) {
                        arrayListA0t2.add(objA0N);
                    }
                    i26++;
                } while (i26 < 6);
                A1B.A00(a1b2, arrayListA0t2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                int i27 = this.A00;
                if (i27 == 0) {
                    C0AX.A01(objA0F);
                    avatarArtifactRepository = (AvatarArtifactRepository) AbstractC22353AkE.A0u(this.A01, 82633);
                    this.A02 = avatarArtifactRepository;
                    this.A00 = 1;
                    if (avatarArtifactRepository.A03(C22636Aoy.A00, ((FbUserSessionImpl) ((FbUserSession) this.A01)).A00, null, this, new String[0]) == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i27 != 1) {
                        if (i27 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0F);
                        return C0Es.A00;
                    }
                    avatarArtifactRepository = (AvatarArtifactRepository) this.A02;
                    C0AX.A01(objA0F);
                }
                C22440Alf c22440AlfA00 = AvatarArtifactRepository.A00(C22636Aoy.A00, avatarArtifactRepository, null, C24750yX.A07(((FbUserSessionImpl) ((FbUserSession) this.A01)).A00));
                C22938AuA c22938AuA = new C22938AuA(this.A01, this.A03, null, 36);
                this.A02 = null;
                this.A00 = 2;
                objA03 = C0B1.A00(this, c22938AuA, c22440AlfA00);
                if (objA03 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C0AY c0ay13 = C0AY.A02;
                int i28 = this.A00;
                if (i28 == 0) {
                    C0AX.A01(objA0F);
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    Iterator itA103 = AbstractC22353AkE.A10(this.A02);
                    while (itA103.hasNext()) {
                        C23941BRs c23941BRs = (C23941BRs) itA103.next();
                        arrayListA0t3.add(C18O.A0x(c23941BRs.A01, AbstractC22352AkD.A0k(c23941BRs.A00)));
                    }
                    MailboxFutureImpl mailboxFutureImplA00 = CuckooApiManager.A00((CuckooApiManager) this.A03).A00(arrayListA0t3, (List) this.A01);
                    this.A00 = 1;
                    objA0F = C2C2.A00(mailboxFutureImplA00, this);
                    if (objA0F == c0ay13) {
                        return c0ay13;
                    }
                } else {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                Number number2 = (Number) ((MailboxNullable) objA0F).value;
                if (number2 != null) {
                    return AbstractC22352AkD.A0l(number2.longValue());
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C0AY c0ay14 = C0AY.A02;
                int i29 = this.A00;
                if (i29 == 0) {
                    C0AX.A01(objA0F);
                    ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = ((C23151Ay3) this.A03).A01;
                    this.A00 = 1;
                    objA0F = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C22587Ao6((CuckooApiManager) C273418w.A0D(thirdPartyAppsSettingsRepository.A03), null, thirdPartyAppsSettingsRepository.A06.ordinal(), 5));
                    if (objA0F == c0ay14) {
                        return c0ay14;
                    }
                } else {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                if (AnonymousClass001.A1U(objA0F)) {
                    ((C23151Ay3) this.A03).A04.DG3(new BV9((CJN) this.A01, ((BV9) ((E6P) this.A02)).A01));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C0AY c0ay15 = C0AY.A02;
                int i30 = this.A00;
                if (i30 == 0) {
                    C0AX.A01(objA0F);
                    ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository2 = ((C23151Ay3) this.A03).A01;
                    String str30 = ((BVB) this.A01).A01;
                    this.A00 = 1;
                    objA0F = thirdPartyAppsSettingsRepository2.A02(str30, this, false);
                    if (objA0F == c0ay15) {
                        return c0ay15;
                    }
                } else {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                boolean zA1U = AnonymousClass001.A1U(objA0F);
                C23151Ay3 c23151Ay3 = (C23151Ay3) this.A03;
                if (zA1U) {
                    if (c23151Ay3.A02 == C0RG.A01) {
                        c23151Ay3.A03.DG3(C28085DLf.A00);
                        C273418w.A0G((C273418w) this.A02);
                        if (!C34831en.A00()) {
                            C23151Ay3 c23151Ay32 = (C23151Ay3) this.A03;
                            if (c23151Ay32.A01.A06 == CJN.A04) {
                                c0wc4 = c23151Ay32.A03;
                                bvb = C28088DLi.A00;
                            }
                        }
                    } else {
                        C23151Ay3.A00(c23151Ay3);
                    }
                    return C0Es.A00;
                }
                c0wc4 = c23151Ay3.A04;
                BVB bvb2 = (BVB) this.A01;
                String str31 = bvb2.A01;
                boolean z22 = bvb2.A02;
                E6P e6p = bvb2.A00;
                C24750yX.A0H(str31, 0, e6p);
                bvb = new BVB(e6p, str31, z22, false);
                c0wc4.DG3(bvb);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c0ay = C0AY.A02;
                int i31 = this.A00;
                if (i31 == 0) {
                    C0AX.A01(objA0F);
                    ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository3 = ((C23151Ay3) this.A03).A01;
                    this.A00 = 1;
                    objA0F = thirdPartyAppsSettingsRepository3.A07(this);
                    if (objA0F == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i31 != 1) {
                        if (i31 != 2) {
                            if (i31 != 3 && i31 != 4) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(objA0F);
                            return C0Es.A00;
                        }
                        str5 = (String) this.A02;
                        C0AX.A01(objA0F);
                        BTL btl = (BTL) objA0F;
                        z7 = btl.A01;
                        C23151Ay3 c23151Ay33 = (C23151Ay3) this.A03;
                        if (z7) {
                            c0wc3 = c23151Ay33.A04;
                            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository4 = c23151Ay33.A01;
                            bvc = new BVC(thirdPartyAppsSettingsRepository4.A05, (E6P) this.A01, thirdPartyAppsSettingsRepository4.A09, false, false);
                            this.A02 = null;
                            this.A00 = 4;
                        } else {
                            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository5 = c23151Ay33.A01;
                            if (thirdPartyAppsSettingsRepository5.A09 == null) {
                                thirdPartyAppsSettingsRepository5.A09 = str5;
                                thirdPartyAppsSettingsRepository5.A05 = btl;
                            }
                            c0wc3 = c23151Ay33.A04;
                            bvc = new BVB((E6P) this.A01, str5 != null ? str5 : "", true, false);
                            this.A02 = null;
                            this.A00 = 3;
                        }
                        objA03 = c0wc3.emit(bvc, this);
                        if (objA03 == c0ay) {
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0F);
                }
                str5 = (String) objA0F;
                ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository6 = ((C23151Ay3) this.A03).A01;
                String str32 = str5;
                if (str5 == null) {
                    str32 = "";
                }
                this.A02 = str5;
                this.A00 = 2;
                objA0F = thirdPartyAppsSettingsRepository6.A01(str32, this);
                if (objA0F == c0ay) {
                    return c0ay;
                }
                BTL btl2 = (BTL) objA0F;
                z7 = btl2.A01;
                C23151Ay3 c23151Ay332 = (C23151Ay3) this.A03;
                if (z7) {
                }
                objA03 = c0wc3.emit(bvc, this);
                if (objA03 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c0ay = C0AY.A02;
                int i32 = this.A00;
                if (i32 == 0) {
                    C0AX.A01(objA0F);
                    ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository7 = ((C23151Ay3) this.A03).A01;
                    this.A00 = 1;
                    objA0F = thirdPartyAppsSettingsRepository7.A07(this);
                    if (objA0F == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i32 != 1) {
                        if (i32 != 2) {
                            if (i32 != 3) {
                                if (i32 != 4) {
                                    throw AnonymousClass001.A0N();
                                }
                                C0AX.A01(objA0F);
                                return C0Es.A00;
                            }
                            cjn = (CJN) this.A02;
                            str4 = (String) this.A01;
                            C0AX.A01(objA0F);
                            int iA01 = AnonymousClass001.A01(objA0F);
                            C0WC c0wc13 = ((C23151Ay3) this.A03).A04;
                            BVD bvd = new BVD(cjn, str4, iA01, true, false, false);
                            this.A01 = null;
                            this.A02 = null;
                            this.A00 = 4;
                            objA03 = c0wc13.emit(bvd, this);
                            if (objA03 == c0ay) {
                            }
                            return C0Es.A00;
                        }
                        str4 = (String) this.A01;
                        C0AX.A01(objA0F);
                        CJN cjn2 = (CJN) objA0F;
                        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository8 = ((C23151Ay3) this.A03).A01;
                        this.A01 = str4;
                        this.A02 = cjn2;
                        this.A00 = 3;
                        objA01 = C29054DmG.A01((CuckooApiManager) C273418w.A0D(thirdPartyAppsSettingsRepository8.A03), this, AbstractC22353AkE.A14(), 10);
                        if (objA01 != c0ay) {
                            cjn = cjn2;
                            objA0F = objA01;
                            int iA012 = AnonymousClass001.A01(objA0F);
                            C0WC c0wc132 = ((C23151Ay3) this.A03).A04;
                            BVD bvd2 = new BVD(cjn, str4, iA012, true, false, false);
                            this.A01 = null;
                            this.A02 = null;
                            this.A00 = 4;
                            objA03 = c0wc132.emit(bvd2, this);
                            if (objA03 == c0ay) {
                            }
                            return C0Es.A00;
                        }
                        return c0ay;
                    }
                    C0AX.A01(objA0F);
                }
                str4 = (String) objA0F;
                ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository9 = ((C23151Ay3) this.A03).A01;
                this.A01 = str4;
                this.A00 = 2;
                objA0F = thirdPartyAppsSettingsRepository9.A00(this);
                if (objA0F == c0ay) {
                    return c0ay;
                }
                CJN cjn22 = (CJN) objA0F;
                ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository82 = ((C23151Ay3) this.A03).A01;
                this.A01 = str4;
                this.A02 = cjn22;
                this.A00 = 3;
                objA01 = C29054DmG.A01((CuckooApiManager) C273418w.A0D(thirdPartyAppsSettingsRepository82.A03), this, AbstractC22353AkE.A14(), 10);
                if (objA01 != c0ay) {
                }
                return c0ay;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                objA00 = C0AY.A02;
                int i33 = this.A00;
                if (i33 == 0) {
                    C0AX.A01(objA0F);
                    BR7 br7 = ((BVG) this.A01).A00;
                    int i34 = br7 != null ? br7.A00 : 0;
                    C23142Axt c23142Axt = (C23142Axt) this.A03;
                    InteropAppRepository interopAppRepository = c23142Axt.A03;
                    List list15 = c23142Axt.A05;
                    this.A00 = 1;
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                    Iterator it4 = list15.iterator();
                    while (it4.hasNext()) {
                        User userA0Z = C18N.A0Z(it4);
                        if (userA0Z.A1R != null) {
                            String str33 = userA0Z.A0a.displayName;
                            if (str33 == null) {
                                str33 = "";
                            }
                            arrayListA0t4.add(new C23941BRs(str33, i34, 0));
                        } else {
                            arrayListA0t5.add(AbstractC22352AkD.A0l(AbstractC22358AkJ.A0B(userA0Z)));
                        }
                    }
                    objA0F = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C22938AuA(C273418w.A0D(interopAppRepository.A01), arrayListA0t5, arrayListA0t4, (InterfaceC09350Kg) null, 38));
                    if (objA0F == objA00) {
                        return objA00;
                    }
                } else if (i33 == 1) {
                    C0AX.A01(objA0F);
                } else if (i33 == 2) {
                    number = (Number) this.A02;
                    C0AX.A01(objA0F);
                    c0wc = ((C23142Axt) this.A03).A06;
                    c28090DLk = C28090DLk.A00;
                    this.A02 = number;
                    this.A00 = 3;
                    if (c0wc.emit(c28090DLk, this) == objA00) {
                        return objA00;
                    }
                    C0WC c0wc14 = ((C23142Axt) this.A03).A06;
                    BVE bve = new BVE(ThreadKey.A0B(number.longValue()));
                    this.A02 = null;
                    this.A00 = 4;
                    objA002 = c0wc14.emit(bve, this);
                } else {
                    if (i33 != 3) {
                        if (i33 != 4) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0F);
                        return C0Es.A00;
                    }
                    number = (Number) this.A02;
                    C0AX.A01(objA0F);
                    C0WC c0wc142 = ((C23142Axt) this.A03).A06;
                    BVE bve2 = new BVE(ThreadKey.A0B(number.longValue()));
                    this.A02 = null;
                    this.A00 = 4;
                    objA002 = c0wc142.emit(bve2, this);
                    break;
                }
                Number number3 = (Number) objA0F;
                if (number3 != null) {
                    C0WC c0wc15 = ((C23142Axt) this.A03).A06;
                    C28091DLl c28091DLl = C28091DLl.A00;
                    this.A02 = number3;
                    this.A00 = 2;
                    if (c0wc15.emit(c28091DLl, this) != objA00) {
                        number = number3;
                        c0wc = ((C23142Axt) this.A03).A06;
                        c28090DLk = C28090DLk.A00;
                        this.A02 = number;
                        this.A00 = 3;
                        if (c0wc.emit(c28090DLk, this) == objA00) {
                        }
                        C0WC c0wc1422 = ((C23142Axt) this.A03).A06;
                        BVE bve22 = new BVE(ThreadKey.A0B(number.longValue()));
                        this.A02 = null;
                        this.A00 = 4;
                        objA002 = c0wc1422.emit(bve22, this);
                    }
                }
                return C0Es.A00;
            case 44:
                C0AY c0ay16 = C0AY.A02;
                int i35 = this.A00;
                if (i35 == 0) {
                    C0AX.A01(objA0F);
                    Object obj19 = this.A02;
                    AutoBackupRestoreManager autoBackupRestoreManager = (AutoBackupRestoreManager) this.A03;
                    C21y c21y = autoBackupRestoreManager.A09;
                    if (c21y != null) {
                        C0WC c0wc16 = c21y.A0H;
                        C28965Djj c28965Djj = new C28965Djj(2, this.A01, autoBackupRestoreManager, obj19);
                        this.A00 = 1;
                        if (c0wc16.collect(c28965Djj, this) == c0ay16) {
                            return c0ay16;
                        }
                    }
                    return C0Es.A00;
                }
                if (i35 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                throw AbstractC22352AkD.A0t();
            case 45:
                c0ay = C0AY.A02;
                int i36 = this.A00;
                if (i36 != 0) {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                AutoBackupSetupManager autoBackupSetupManager = (AutoBackupSetupManager) this.A03;
                EnumC25999CMt enumC25999CMt = (EnumC25999CMt) this.A01;
                Map map2 = (Map) this.A02;
                this.A00 = 1;
                objA03 = AutoBackupSetupManager.A00(autoBackupSetupManager, enumC25999CMt, map2, this);
                if (objA03 == c0ay) {
                }
                return C0Es.A00;
            case 46:
                c0ay = C0AY.A02;
                int i37 = this.A00;
                if (i37 != 0) {
                    if (i37 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                BlockStoreSetupManager blockStoreSetupManager = (BlockStoreSetupManager) this.A03;
                EnumC25999CMt enumC25999CMt2 = (EnumC25999CMt) this.A01;
                Function1 function1 = (Function1) this.A02;
                this.A00 = 1;
                C48M c48m = BlockStoreSetupManager.A07;
                objA03 = blockStoreSetupManager.A03(enumC25999CMt2, null, this, function1);
                if (objA03 == c0ay) {
                }
                return C0Es.A00;
            case 47:
                c0ay = C0AY.A02;
                int i38 = this.A00;
                if (i38 != 0) {
                    if (i38 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                Object obj20 = this.A03;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A02;
                Object obj21 = this.A01;
                this.A00 = 1;
                AbstractC26621Cgl.A00(Lifecycle.State.STARTED, lifecycleOwner, C0AR.A00, new C29046Dm8(obj21, obj20, null, 42));
                objA03 = C0Es.A00;
                if (objA03 == c0ay) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                objA00 = C0AY.A02;
                int i39 = this.A00;
                ?? r62 = 3;
                try {
                    try {
                    } catch (Throwable th2) {
                        r62.DGk();
                        throw th2;
                    }
                } catch (Exception e2) {
                    if (((C23107AxE) this.A03).A07.getValue() != null) {
                        C23107AxE.A01((C23107AxE) this.A03);
                        if (e2 instanceof C77013hp) {
                            message = "TIMEOUT";
                        } else {
                            message = e2.getMessage();
                            if (message == null) {
                                message = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                            }
                        }
                        D4Q d4q = (D4Q) C273418w.A0D(((C23107AxE) this.A03).A03);
                        Long l = d4q.A00;
                        if (l != null) {
                            long jLongValue = l.longValue();
                            AbstractC93744aC.A0O(d4q.A01).flowMarkPoint(jLongValue, "FETCH_DEVICE_KEYS_ERROR", "");
                            AbstractC93744aC.A0O(d4q.A01).flowAnnotate(jLongValue, "FAILURE_REASON", message);
                        }
                    }
                }
                if (i39 == 0) {
                    C0AX.A01(objA0F);
                    ((C23107AxE) this.A03).A05.D60(Lce.Loading.A00);
                    C23107AxE c23107AxE = (C23107AxE) this.A03;
                    Number number4 = (Number) this.A01;
                    if (number4 == null) {
                        throw AnonymousClass001.A0P("invalid messageId");
                    }
                    long jLongValue2 = number4.longValue();
                    this.A00 = 1;
                    C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                    D4Q.A00((D4Q) C273418w.A0D(c23107AxE.A03), "FETCH_OTID_START");
                    C25730CAu c25730CAu = c23107AxE.A02;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c25730CAu.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C28276DSw(10, jLongValue2, c25730CAu, mailboxFutureImplA04), false);
                    mailboxFutureImplA04.addResultCallback(new C22463Am3(c23107AxE, (InterfaceC89104Dm) c42811uKA0w, 46));
                    objA0F = c42811uKA0w.A0F();
                    if (objA0F == objA00) {
                        return objA00;
                    }
                } else {
                    if (i39 != 1) {
                        if (i39 != 2) {
                            if (i39 == 3) {
                                C0AX.A01(objA0F);
                                C25739CBd c25739CBd = (C25739CBd) objA0F;
                                c22458Aly = new C22458Aly(c25739CBd, (C23107AxE) this.A03, null, 1);
                                this.A02 = c25739CBd;
                                this.A00 = 4;
                                r62 = c25739CBd;
                                if (C5U2.A00(this, c22458Aly, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) == objA00) {
                                    return objA00;
                                }
                                r62.DGk();
                                if (((C23107AxE) this.A03).A07.getValue() != null) {
                                }
                                return C0Es.A00;
                            }
                            if (i39 != 4) {
                                C0AX.A01(objA0F);
                                return C0Es.A00;
                            }
                            AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A02;
                            C0AX.A01(objA0F);
                            r62 = abstractC89134Dp;
                            r62.DGk();
                            if (((C23107AxE) this.A03).A07.getValue() != null) {
                                C23107AxE c23107AxE2 = (C23107AxE) this.A03;
                                this.A02 = null;
                                this.A00 = 5;
                                objA002 = C23107AxE.A00(c23107AxE2, this);
                                break;
                            }
                            return C0Es.A00;
                        }
                        C0AX.A01(objA0F);
                        if (((Long) objA0F) != null) {
                            D4Q d4q2 = (D4Q) C273418w.A0D(((C23107AxE) this.A03).A03);
                            Long l2 = d4q2.A00;
                            if (l2 != null) {
                                long jLongValue3 = l2.longValue();
                                AbstractC93744aC.A0O(d4q2.A01).flowMarkPoint(jLongValue3, "ISSUE_POINT_QUERY_TASK_ERROR", "");
                                AbstractC93744aC.A0O(d4q2.A01).flowAnnotate(jLongValue3, "FAILURE_REASON", "TASK_NOT_CREATED");
                            }
                            C23107AxE.A01((C23107AxE) this.A03);
                            return C0Es.A00;
                        }
                        D4Q.A00((D4Q) C273418w.A0D(((C23107AxE) this.A03).A03), "ISSUE_POINT_QUERY_TASK_SUCCESS");
                        D4Q.A00((D4Q) C273418w.A0D(((C23107AxE) this.A03).A03), "FETCH_DEVICE_KEYS_START");
                        C23107AxE c23107AxE3 = (C23107AxE) this.A03;
                        C25730CAu c25730CAu2 = c23107AxE3.A02;
                        String str34 = c23107AxE3.A01;
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c25730CAu2.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                        C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm2, new C35650Gwz(new C25739CBd(c25730CAu2, interfaceExecutorC879147rARm2), c25730CAu2, mailboxFutureImplA042, str34, 2), false);
                        this.A00 = 3;
                        objA0F = C2C2.A00(mailboxFutureImplA042, this);
                        if (objA0F == objA00) {
                            return objA00;
                        }
                        C25739CBd c25739CBd2 = (C25739CBd) objA0F;
                        c22458Aly = new C22458Aly(c25739CBd2, (C23107AxE) this.A03, null, 1);
                        this.A02 = c25739CBd2;
                        this.A00 = 4;
                        r62 = c25739CBd2;
                        if (C5U2.A00(this, c22458Aly, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) == objA00) {
                        }
                        r62.DGk();
                        if (((C23107AxE) this.A03).A07.getValue() != null) {
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0F);
                }
                C25775CCn c25775CCn = (C25775CCn) objA0F;
                String string3 = c25775CCn.mResultSet.getString(0, 0);
                String string4 = c25775CCn.mResultSet.getString(0, 1);
                if (string4 == null || string3 == null) {
                    ((D4Q) C273418w.A0D(((C23107AxE) this.A03).A03)).A01("ID_NOT_FOUND");
                    C23107AxE.A01((C23107AxE) this.A03);
                    return C0Es.A00;
                }
                D4Q.A00((D4Q) C273418w.A0D(((C23107AxE) this.A03).A03), "FETCH_OTID_SUCCESS");
                C23107AxE c23107AxE4 = (C23107AxE) this.A03;
                this.A00 = 2;
                C42811uK c42811uKA0w2 = AbstractC22360AkL.A0w(this);
                D4Q.A00((D4Q) C273418w.A0D(c23107AxE4.A03), "ISSUE_POINT_QUERY_TASK_START");
                C25730CAu c25730CAu3 = c23107AxE4.A02;
                String str35 = c23107AxE4.A01;
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c25730CAu3, 0);
                MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA043, interfaceExecutorC879147rA0P, new C28278DSy(c25730CAu3, mailboxFutureImplA043, string4, string3, str35), false);
                C22388Ako.A04(mailboxFutureImplA043, c42811uKA0w2, 70);
                objA0F = c42811uKA0w2.A0F();
                if (objA0F == objA00) {
                    return objA00;
                }
                if (((Long) objA0F) != null) {
                }
            default:
                C0AY c0ay17 = C0AY.A02;
                int i40 = this.A00;
                if (i40 == 0) {
                    C0AX.A01(objA0F);
                    InterfaceC12090Wz interfaceC12090Wz = (InterfaceC12090Wz) this.A02;
                    C187218rP c187218rP = new C187218rP(this.A01, this.A03, 2);
                    this.A00 = 1;
                    if (interfaceC12090Wz.collect(c187218rP, this) == c0ay17) {
                        return c0ay17;
                    }
                } else {
                    if (i40 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                throw AbstractC22352AkD.A0t();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22938AuA(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1027$t = 29;
        this.A01 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22938AuA(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1027$t = i;
        this.A03 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22938AuA(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1027$t = i;
        this.A01 = obj;
        this.A03 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22938AuA(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1027$t = i;
        this.A03 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }
}
