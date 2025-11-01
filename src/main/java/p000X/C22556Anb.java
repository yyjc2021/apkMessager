package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapAudienceRepositoryImpl;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel;
import com.facebook.messaging.reels.unreadviewer.viewmodel.UnreadReelsViewerViewModel;
import com.facebook.messaging.search.repository.local.contacts.ContactsMailboxFetcher;
import com.facebook.messaging.search.repository.local.threads.ThreadsMailboxFetcher;
import com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.aiactionsuggestions.AiActionSuggestionsFloatingPillEventHandler;
import com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.peoplesummary.PeopleSummaryFloatingPillEventHandler;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.orca.R;
import com.facebook.oxygen.preloads.integration.install.layout.OpenAppConfig;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.permissions.PermissionsManager;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.Call;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallIntent;
import com.facebook.xapp.messaging.tee.data.TEEMessageForRequest;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.wearable.comms.calling.hera.engine.base.EngineErrno;
import com.meta.wearable.warp.core.intf.transport.ITransport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Anb */
/* loaded from: classes6.dex */
public final class C22556Anb extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f965$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22556Anb(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f965$t = i;
        this.A02 = obj;
    }

    public static void A00(Object obj, Object obj2, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22556Anb(obj, obj2, (InterfaceC09350Kg) null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        int i2;
        Object obj5;
        int i3;
        Object obj6;
        Object obj7;
        int i4;
        switch (this.f965$t) {
            case 0:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 0;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 1:
                obj4 = this.A02;
                i2 = 1;
                C22556Anb c22556Anb = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb.A01 = obj;
                return c22556Anb;
            case 2:
                obj4 = this.A02;
                i2 = 2;
                C22556Anb c22556Anb2 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb2.A01 = obj;
                return c22556Anb2;
            case 3:
                obj4 = this.A02;
                i2 = 3;
                C22556Anb c22556Anb22 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb22.A01 = obj;
                return c22556Anb22;
            case 4:
                obj4 = this.A02;
                i2 = 4;
                C22556Anb c22556Anb222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb222.A01 = obj;
                return c22556Anb222;
            case 5:
                obj6 = this.A01;
                obj7 = this.A02;
                i4 = 5;
                return new C22556Anb(obj6, obj7, interfaceC09350Kg, i4);
            case 6:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 6;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 7:
                obj4 = this.A02;
                i2 = 7;
                C22556Anb c22556Anb2222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb2222.A01 = obj;
                return c22556Anb2222;
            case 8:
                obj6 = this.A01;
                obj7 = this.A02;
                i4 = 8;
                return new C22556Anb(obj6, obj7, interfaceC09350Kg, i4);
            case 9:
                obj6 = this.A01;
                obj7 = this.A02;
                i4 = 9;
                return new C22556Anb(obj6, obj7, interfaceC09350Kg, i4);
            case 10:
                obj6 = this.A01;
                obj7 = this.A02;
                i4 = 10;
                return new C22556Anb(obj6, obj7, interfaceC09350Kg, i4);
            case 11:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 11;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 12:
                obj6 = this.A01;
                obj7 = this.A02;
                i4 = 12;
                return new C22556Anb(obj6, obj7, interfaceC09350Kg, i4);
            case 13:
                obj6 = this.A01;
                obj7 = this.A02;
                i4 = 13;
                return new C22556Anb(obj6, obj7, interfaceC09350Kg, i4);
            case 14:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 14;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 15:
                obj4 = this.A02;
                i2 = 15;
                C22556Anb c22556Anb22222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb22222.A01 = obj;
                return c22556Anb22222;
            case 16:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 16;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 17:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 17;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 18:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 18;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 19:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 19;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 20:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 20;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 21:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 21;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 22:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 22;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 23:
                obj4 = this.A02;
                i2 = 23;
                C22556Anb c22556Anb222222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb222222.A01 = obj;
                return c22556Anb222222;
            case 24:
                obj4 = this.A02;
                i2 = 24;
                C22556Anb c22556Anb2222222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb2222222.A01 = obj;
                return c22556Anb2222222;
            case 25:
                obj4 = this.A02;
                i2 = 25;
                C22556Anb c22556Anb22222222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb22222222.A01 = obj;
                return c22556Anb22222222;
            case 26:
                obj5 = this.A01;
                i3 = 26;
                C22556Anb c22556Anb3 = new C22556Anb(obj5, interfaceC09350Kg, i3, 42);
                c22556Anb3.A02 = obj;
                return c22556Anb3;
            case 27:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 27;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 28:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 28;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 29:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 29;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 30:
                obj4 = this.A02;
                i2 = 30;
                C22556Anb c22556Anb222222222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb222222222.A01 = obj;
                return c22556Anb222222222;
            case 31:
                obj4 = this.A02;
                i2 = 31;
                C22556Anb c22556Anb2222222222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb2222222222.A01 = obj;
                return c22556Anb2222222222;
            case 32:
                obj4 = this.A02;
                i2 = 32;
                C22556Anb c22556Anb22222222222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb22222222222.A01 = obj;
                return c22556Anb22222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj4 = this.A02;
                i2 = 33;
                C22556Anb c22556Anb222222222222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb222222222222.A01 = obj;
                return c22556Anb222222222222;
            case 34:
                obj4 = this.A02;
                i2 = 34;
                C22556Anb c22556Anb2222222222222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb2222222222222.A01 = obj;
                return c22556Anb2222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj5 = this.A01;
                i3 = 35;
                C22556Anb c22556Anb32 = new C22556Anb(obj5, interfaceC09350Kg, i3, 42);
                c22556Anb32.A02 = obj;
                return c22556Anb32;
            case 36:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 36;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 37;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 38;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj4 = this.A02;
                i2 = 39;
                C22556Anb c22556Anb22222222222222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb22222222222222.A01 = obj;
                return c22556Anb22222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 40;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 41;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 42;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 43;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 44:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 44;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 45:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 45;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 46:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 46;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case 47:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 47;
                return new C22556Anb(obj3, obj2, interfaceC09350Kg, i);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj4 = this.A02;
                i2 = 48;
                C22556Anb c22556Anb222222222222222 = new C22556Anb(obj4, interfaceC09350Kg, i2);
                c22556Anb222222222222222.A01 = obj;
                return c22556Anb222222222222222;
            default:
                obj6 = this.A01;
                obj7 = this.A02;
                i4 = 49;
                return new C22556Anb(obj6, obj7, interfaceC09350Kg, i4);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22556Anb) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1044:0x0b20, code lost:
    
        if (r1 == r0) goto L1045;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:697:0x02b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:700:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:815:0x05ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:828:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:829:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:833:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:859:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:861:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:870:0x073d  */
    /* JADX WARN: Type inference failed for: r0v107, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v42, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r0v56, types: [com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:848:0x06a8 -> B:826:0x0601). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:871:0x0769 -> B:857:0x06d7). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objA0t;
        Object objA00;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        HT4 ht4A0J6;
        HT4 ht4A0J7;
        TreeJNI treeJNIA0L;
        HT4 ht4A0J8;
        HT4 ht4A0J9;
        HT4 ht4A0J10;
        boolean zIsResumed;
        LifecycleCoroutineScope lifecycleScope;
        Object obj2;
        InterfaceC09350Kg interfaceC09350Kg;
        int i;
        PackageManager packageManager;
        Intent launchIntentForPackage;
        boolean zIsAtLeast;
        Activity activity;
        C0AY c0ay;
        Object objA002;
        InterfaceC17470kT interfaceC17470kT;
        Object value;
        BR9 br9;
        int i2;
        boolean zA00;
        List listA00;
        C0AY c0ay2;
        View viewFindViewById;
        Object objA003 = obj;
        switch (this.f965$t) {
            case 0:
                C0AY c0ay3 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA003);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 500L) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                }
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = (MsgrQuicksnapComposerFragment) this.A02;
                List list = (List) this.A01;
                C23180AyY c23180AyY = msgrQuicksnapComposerFragment.A04;
                if (c23180AyY == null) {
                    C24750yX.A0O("audienceAdapter");
                    throw C0RU.createAndThrow();
                }
                ((AbstractC56454S8e) c23180AyY).A00.A00(new RunnableC28628DeD(msgrQuicksnapComposerFragment), list);
                View view = msgrQuicksnapComposerFragment.mView;
                if (view != null && (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b0423)) != null) {
                    viewFindViewById.setVisibility(0);
                }
                return C0Es.A00;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                HT4 ht4A0F = AbstractC165607oQ.A0F((HT4) this.A01, C23726BJj.class, 1093239229);
                ImmutableList immutableListA0p = (ht4A0F == null || (ht4A0J = C18N.A0J(ht4A0F, C23725BJi.class, 1091464861, -2098639527)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C23724BJh.class, 1862143381, 1958757048)) == null || (ht4A0J3 = C18N.A0J(ht4A0J2, C23723BJg.class, 1727879097, -2056243704)) == null) ? null : AbstractC22353AkE.A0p(ht4A0J3, C23722BJf.class, -1414344369);
                objA0t = MsgrQuicksnapArchive.A09;
                if (immutableListA0p != null) {
                    C4GG c4ggA0e = C18N.A0e(immutableListA0p);
                    while (c4ggA0e.hasNext()) {
                        C23858BOl c23858BOl = (C23858BOl) AbstractC165607oQ.A0H(AbstractC93734aB.A0V(c4ggA0e), C23858BOl.class, 847017135, 228244767);
                        C273418w.A0G(((C27340Csz) this.A02).A02);
                        objA00 = C27709D0u.A00(c23858BOl);
                        if (objA00 != 0) {
                        }
                    }
                }
                return objA0t;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                HT4 ht4A0F2 = AbstractC165607oQ.A0F((HT4) this.A01, C23701BIk.class, 1977165627);
                if (ht4A0F2 == null || (ht4A0J4 = C18N.A0J(ht4A0F2, C23700BIj.class, 1091464861, -1696558646)) == null || (ht4A0J5 = C18N.A0J(ht4A0J4, C23699BIi.class, 1862143381, -1559937127)) == null || (ht4A0J6 = C18N.A0J(ht4A0J5, C23698BIh.class, 1273950732, -142851011)) == null) {
                    return C17700kr.A00;
                }
                ImmutableList immutableListA0p2 = AbstractC22353AkE.A0p(ht4A0J6, C23697BIg.class, 1525703364);
                MsgrQuicksnapAudienceRepositoryImpl msgrQuicksnapAudienceRepositoryImpl = (MsgrQuicksnapAudienceRepositoryImpl) this.A02;
                objA00 = AnonymousClass001.A0t();
                Iterator<E> it = immutableListA0p2.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                    C273418w.A0G(msgrQuicksnapAudienceRepositoryImpl.A02);
                    MsgrQuicksnapAudienceList msgrQuicksnapAudienceListA00 = C27708D0t.A00((C23715BIy) AbstractC165607oQ.A0H(ht4A0V, C23715BIy.class, -1274999891, -675688495));
                    if (msgrQuicksnapAudienceListA00 != null) {
                        objA00.add(msgrQuicksnapAudienceListA00);
                    }
                }
            case 3:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) this.A01;
                if (abstractC26039CPi instanceof C4U) {
                    C27162Cpt c27162Cpt = (C27162Cpt) C273418w.A0D(((MsgrQuicksnapAudienceRepositoryImpl) this.A02).A03);
                    List list2 = (List) ((C4U) abstractC26039CPi).A00;
                    this.A00 = 1;
                    LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list2));
                    for (Object obj3 : list2) {
                        linkedHashMapA0s.put(((MsgrQuicksnapAudienceList) obj3).A02, obj3);
                    }
                    C0WC c0wc = c27162Cpt.A00;
                    BTQ btq = (BTQ) c0wc.getValue();
                    List list3 = (List) btq.A00;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj4 : list3) {
                        if (linkedHashMapA0s.containsKey(((MsgrQuicksnapAudienceList) obj4).A02)) {
                            arrayListA0t.add(obj4);
                        }
                    }
                    List list4 = (List) btq.A02;
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (Object obj5 : list4) {
                        if (linkedHashMapA0s.containsKey(((MsgrQuicksnapAudienceList) obj5).A02)) {
                            arrayListA0t2.add(obj5);
                        }
                    }
                    Set set = (Set) btq.A01;
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    for (Object obj6 : set) {
                        if (!linkedHashMapA0s.containsKey(obj6)) {
                            arrayListA0t3.add(obj6);
                        }
                    }
                    Set setA0x = AbstractC12100Xa.A0x(arrayListA0t3);
                    C24750yX.A0G(arrayListA0t, 0);
                    C24750yX.A0H(arrayListA0t2, 1, setA0x);
                    C0VW.A00(null, new BTQ(arrayListA0t, arrayListA0t2, setA0x), (C0VW) c0wc);
                    objA002 = C0Es.A00;
                    if (objA002 == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            case 4:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                HT4 ht4 = (HT4) this.A01;
                HT4 ht4A0F3 = AbstractC165607oQ.A0F(ht4, C23734BJr.class, 1277839096);
                ImmutableList immutableListA0p3 = (ht4A0F3 == null || (ht4A0J8 = C18N.A0J(ht4A0F3, C23733BJq.class, 1091464861, -1254389845)) == null || (ht4A0J9 = C18N.A0J(ht4A0J8, C23732BJp.class, 1862143381, 1313367769)) == null || (ht4A0J10 = C18N.A0J(ht4A0J9, C23731BJo.class, 70697743, 460783247)) == null) ? null : AbstractC22353AkE.A0p(ht4A0J10, C23730BJn.class, -899675316);
                HT4 ht4A0F4 = AbstractC165607oQ.A0F(ht4, C23734BJr.class, 1277839096);
                int intValue = (ht4A0F4 == null || (ht4A0J7 = C18N.A0J(ht4A0F4, C23733BJq.class, 1091464861, -1254389845)) == null || (treeJNIA0L = ht4A0J7.A0L(1862143381, C23732BJp.class, 1313367769)) == null) ? 0 : treeJNIA0L.getIntValue(-747411152);
                objA0t = AnonymousClass001.A0t();
                if (immutableListA0p3 != null) {
                    Iterator<E> it2 = immutableListA0p3.iterator();
                    int i5 = 0;
                    while (it2.hasNext()) {
                        int i6 = i5 + 1;
                        HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                        String strA0m = ht4A0V2.A0m();
                        String strA0q = AbstractC22361AkM.A0q(ht4A0V2, C23729BJm.class, 1254546617, -1479291698);
                        String strA0p = AbstractC22361AkM.A0p(ht4A0V2, C23728BJl.class, -240833101);
                        boolean zA1W = AbstractC22357AkI.A1W(i5, intValue);
                        if (strA0m != null && strA0q != null && strA0p != null) {
                            objA0t.add(new MsgrQuicksnapAudience(strA0m, strA0q, strA0p, null, zA1W));
                        }
                        i5 = i6;
                    }
                }
                return objA0t;
            case 5:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) this.A01;
                C22418AlI c22418AlI = new C22418AlI(this.A02, 17);
                this.A00 = 1;
                objA002 = interfaceC17500kW.collect(c22418AlI, this);
                if (objA002 == c0ay) {
                }
                return C0Es.A00;
            case 6:
                objA0t = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(objA003);
                    UnreadReelsViewerViewModel unreadReelsViewerViewModel = (UnreadReelsViewerViewModel) ((B4X) this.A02).A0C.getValue();
                    Context contextA0C = AbstractC22353AkE.A0C(this.A02);
                    UnreadReelsViewerModel unreadReelsViewerModel = ((B4X) this.A02).A06;
                    if (unreadReelsViewerModel == null) {
                        C24750yX.A0O("unreadReelsViewerModel");
                        throw C0RU.createAndThrow();
                    }
                    List list5 = unreadReelsViewerModel.A00;
                    this.A00 = 1;
                    objA003 = unreadReelsViewerViewModel.A00(contextA0C, list5, this);
                    break;
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                }
                List list6 = (List) objA003;
                B4X.A01((View) this.A01, (B4X) this.A02, list6);
                B4X.A02((B4X) this.A02);
                ((B4X) this.A02).A1X(list6);
                return C0Es.A00;
            case 7:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                C22411AlB.A0G(this.A02, null, (C4D0) this.A01, 18);
                return C0Es.A00;
            case 8:
                C0AY c0ay4 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(objA003);
                    long jA0B = C18N.A0B(C1CO.A08(), 36606543134859230L);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, jA0B) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                }
                AbstractC22352AkD.A1R(this.A02);
                return C0Es.A00;
            case 9:
                C0AY c0ay5 = C0AY.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    C0AX.A01(objA003);
                    C0WF c0wf = ((C23122AxY) this.A01).A05;
                    ECU ecu = new ECU(this.A02, 4);
                    this.A00 = 1;
                    if (c0wf.collect(ecu, this) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                }
                throw AbstractC22352AkD.A0t();
            case 10:
                C0AY c0ay6 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C0AX.A01(objA003);
                    C0WF c0wf2 = ((C23122AxY) this.A01).A04;
                    ECU ecu2 = new ECU(this.A02, 5);
                    this.A00 = 1;
                    if (c0wf2.collect(ecu2, this) == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                }
                throw AbstractC22352AkD.A0t();
            case 11:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                Fragment fragment = (Fragment) this.A02;
                Lifecycle.State state = Lifecycle.State.CREATED;
                C22471AmB c22471AmB = new C22471AmB(this.A01, (InterfaceC09350Kg) null, fragment, 7);
                this.A00 = 1;
                objA002 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22471AmB, this);
                if (objA002 == c0ay) {
                }
                return C0Es.A00;
            case 12:
                C0AY c0ay7 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(objA003);
                    C0WF c0wf3 = ((C23122AxY) this.A01).A06;
                    ECU ecu3 = new ECU(this.A02, 6);
                    this.A00 = 1;
                    if (c0wf3.collect(ecu3, this) == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                }
                throw AbstractC22352AkD.A0t();
            case 13:
                C0AY c0ay8 = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    C0AX.A01(objA003);
                    C0WF c0wf4 = ((C23122AxY) this.A01).A05;
                    ECU ecu4 = new ECU(this.A02, 7);
                    this.A00 = 1;
                    if (c0wf4.collect(ecu4, this) == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                }
                throw AbstractC22352AkD.A0t();
            case 14:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                Fragment fragment2 = (Fragment) this.A02;
                Lifecycle.State state2 = Lifecycle.State.CREATED;
                C22471AmB c22471AmB2 = new C22471AmB(this.A01, (InterfaceC09350Kg) null, fragment2, 8);
                this.A00 = 1;
                objA002 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment2, state2, c22471AmB2, this);
                if (objA002 == c0ay) {
                }
                return C0Es.A00;
            case 15:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                C4D0 c4d0 = (C4D0) this.A01;
                C22411AlB.A0G(this.A02, null, c4d0, 23);
                C22411AlB.A0G(this.A02, null, c4d0, 24);
                C22411AlB.A0G(this.A02, null, c4d0, 25);
                C22411AlB.A0G(this.A02, null, c4d0, 26);
                C22411AlB.A0G(this.A02, null, c4d0, 27);
                C22411AlB.A0G(this.A02, null, c4d0, 28);
                return C0Es.A00;
            case 16:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                C35312Gpu c35312Gpu = (C35312Gpu) this.A02;
                EMV emv = C35312Gpu.A0F;
                Set set2 = c35312Gpu.A0B;
                BTQ btq2 = (BTQ) this.A01;
                Iterator it3 = set2.iterator();
                while (it3.hasNext()) {
                    ((C35363Gqk) it3.next()).A00(btq2);
                }
                return C0Es.A00;
            case 17:
                c0ay2 = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    if (objA003 != null) {
                        ((Function1) this.A01).invoke(objA003);
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                ContactsMailboxFetcher contactsMailboxFetcher = (ContactsMailboxFetcher) this.A02;
                this.A00 = 1;
                objA003 = ContactsMailboxFetcher.A00(contactsMailboxFetcher, this, false);
                if (objA003 == c0ay2) {
                    return c0ay2;
                }
                if (objA003 != null) {
                }
                return C0Es.A00;
            case 18:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                zA00 = ((C118565i9) C273418w.A0D(((DQD) this.A02).A03)).A00(((DQD) this.A02).A01);
                listA00 = ((Ff5) C273418w.A0D(((DQD) this.A02).A02)).A00((List) DBUtil__DBUtil_androidKt.A02(((DQD) this.A02).A05.A01, new C50236OHw(zA00 ? 3 : 5), true, false), zA00);
                ((Function1) this.A01).invoke(AbstractC22357AkI.A13(listA00, zA00));
                return C0Es.A00;
            case 19:
                c0ay2 = C0AY.A02;
                int i17 = this.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    if (objA003 != null) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                ThreadsMailboxFetcher threadsMailboxFetcher = (ThreadsMailboxFetcher) this.A02;
                this.A00 = 1;
                objA003 = ThreadsMailboxFetcher.A00(threadsMailboxFetcher, this, false);
                if (objA003 == c0ay2) {
                }
                if (objA003 != null) {
                }
                return C0Es.A00;
            case 20:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                zA00 = ((C118565i9) C273418w.A0D(((DQE) this.A02).A02)).A00(((DQE) this.A02).A01);
                FY1 fy1 = ((DQE) this.A02).A05;
                listA00 = ((C32910Fed) C273418w.A0D(((DQE) this.A02).A04)).A00((List) DBUtil__DBUtil_androidKt.A02(fy1.A01, new C50238OHy(fy1, zA00 ? 4 : 3), true, false), zA00);
                ((Function1) this.A01).invoke(AbstractC22357AkI.A13(listA00, zA00));
                return C0Es.A00;
            case 21:
                c0ay = C0AY.A02;
                int i18 = this.A00;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                InterfaceC17500kW interfaceC17500kWFlowWithLifecycle = FlowExtKt.flowWithLifecycle(((C35363Gqk) this.A02).A05.A0C, (Lifecycle) this.A01, Lifecycle.State.STARTED);
                C22418AlI c22418AlI2 = new C22418AlI(this.A02, 22);
                this.A00 = 1;
                objA002 = interfaceC17500kWFlowWithLifecycle.collect(c22418AlI2, this);
                if (objA002 == c0ay) {
                }
                return C0Es.A00;
            case 22:
                C0AY c0ay9 = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return obj;
                }
                C0AX.A01(objA003);
                CUF cuf = (CUF) this.A02;
                long jA05 = AbstractC22362AkN.A05(cuf.A01);
                this.A00 = 1;
                C42811uK c42811uKA0u = AbstractC22361AkM.A0u(this);
                ((C112715Pz) AbstractC29061Hl.A06(cuf.A00, 66406)).A03(C22388Ako.A00(c42811uKA0u, 124), jA05);
                objA00 = c42811uKA0u.A0F();
                return objA00 == c0ay9 ? c0ay9 : objA00;
            case 23:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                C23961BSy c23961BSy = (C23961BSy) this.A01;
                C25706C6d c25706C6d = (C25706C6d) this.A02;
                if (c23961BSy.A00) {
                    C27627Cyt c27627Cyt = c25706C6d.A01;
                    if (c27627Cyt == null) {
                        C24750yX.A0O("storageManagementSettingsLogger");
                        throw C0RU.createAndThrow();
                    }
                    c27627Cyt.A00("STORAGE_SETTINGS_USER_ENABLED_EB_SUCCESSFULLY");
                    activity = c25706C6d.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
                return C0Es.A00;
            case 24:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                C4D0 c4d02 = (C4D0) this.A01;
                C25706C6d c25706C6d2 = (C25706C6d) this.A02;
                CXp cXp = c25706C6d2.A03;
                if (cXp == null) {
                    AbstractC22352AkD.A11();
                    throw C0RU.createAndThrow();
                }
                C0WF c0wf5 = cXp.A0H;
                if (c0wf5 == null) {
                    C24750yX.A0O("_ebStateModel");
                    throw C0RU.createAndThrow();
                }
                AbstractC22356AkH.A1X(new C22556Anb(c25706C6d2, null, 23), c4d02, c0wf5);
                return C0Es.A00;
            case 25:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                C4D0 c4d03 = (C4D0) this.A01;
                C22411AlB.A0G(this.A02, null, c4d03, 36);
                C22411AlB.A0G(this.A02, null, c4d03, 37);
                return C0Es.A00;
            case 26:
                c0ay = C0AY.A02;
                int i20 = this.A00;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                Object obj7 = this.A02;
                InterfaceC17500kW interfaceC17500kW2 = (InterfaceC17500kW) this.A01;
                C22418AlI c22418AlI3 = new C22418AlI(obj7, 25);
                this.A00 = 1;
                objA002 = interfaceC17500kW2.collect(c22418AlI3, this);
                if (objA002 == c0ay) {
                }
                return C0Es.A00;
            case 27:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                i2 = 1;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                AiActionSuggestionsFloatingPillEventHandler aiActionSuggestionsFloatingPillEventHandler = (AiActionSuggestionsFloatingPillEventHandler) this.A02;
                this.A00 = i2;
                objA002 = AiActionSuggestionsFloatingPillEventHandler.A00(aiActionSuggestionsFloatingPillEventHandler, this);
                if (objA002 == c0ay) {
                }
                return C0Es.A00;
            case 28:
                c0ay = C0AY.A02;
                int i22 = this.A00;
                i2 = 1;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                AiActionSuggestionsFloatingPillEventHandler aiActionSuggestionsFloatingPillEventHandler2 = (AiActionSuggestionsFloatingPillEventHandler) this.A02;
                this.A00 = i2;
                objA002 = AiActionSuggestionsFloatingPillEventHandler.A00(aiActionSuggestionsFloatingPillEventHandler2, this);
                if (objA002 == c0ay) {
                }
                return C0Es.A00;
            case 29:
                c0ay = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
                C29048DmA c29048DmA = new C29048DmA((ThreadKey) this.A01, (PeopleSummaryFloatingPillEventHandler) this.A02, null);
                this.A00 = 1;
                objA002 = AbstractC42681u7.A00(this, abstractC63382trA14, c29048DmA);
                if (objA002 == c0ay) {
                }
                return C0Es.A00;
            case 30:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                C0BU c0bu = (C0BU) this.A01;
                int i24 = c0bu.A00;
                String str = (String) c0bu.A01;
                C0WC c0wc2 = ((C23139Axq) this.A02).A0D;
                do {
                    value = c0wc2.getValue();
                    br9 = (BR9) value;
                } while (!c0wc2.AH4(value, BR9.A00(null, str, br9.A01, i24 + 1, br9.A04)));
                return C0Es.A00;
            case 31:
            case 34:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                if (((C0BU) this.A01).A00 == 0) {
                    D8O.A00(((MetaAiThreadSummaryRepository) this.A02).A08, "first_token_received");
                }
                return C0Es.A00;
            case 32:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                List list7 = (List) this.A01;
                DAw dAw = (DAw) ((MetaAiThreadSummaryRepository) this.A02).A09.getValue();
                ThreadKey threadKey = ((MetaAiThreadSummaryRepository) this.A02).A06;
                C24750yX.A0G(list7, 1);
                C58472je c58472jeA00 = DAw.A00();
                DAw.A05(GraphQlCallInput.A02, c58472jeA00, threadKey, threadKey.A19() ? ConstantsKt.CAMERA_ID_BACK : C18O.A0g(threadKey));
                c58472jeA00.A0B("where_clause", ImmutableList.m410of());
                ArrayList arrayListA1R = AnonymousClass177.A1R(list7);
                Iterator it4 = list7.iterator();
                while (it4.hasNext()) {
                    arrayListA1R.add(DAw.A01((TEEMessageForRequest) it4.next()));
                }
                c58472jeA00.A0B("message_list", arrayListA1R);
                c58472jeA00.A0A("prompt_session_id", dAw.A05);
                C99824lL c99824lLA02 = C99824lL.A02(AbstractC22358AkJ.A0P(c58472jeA00), new C84803wu(C23832BNl.class, "GenAIThreadSummaryGenerateOpenConnectionMutation", null, null, "fbandroid", -342278117, 0, 2540208556L, 2540208556L, false, true));
                c99824lLA02.A04(C18N.A08(C1CO.A03(), 72621239778542046L));
                c99824lLA02.A08 = EnumC84823wx.A03;
                C0BN c0bn = new C0BN();
                C03G c03gA0x = AbstractC22352AkD.A0x();
                return new AnonymousClass189(new C29057DmO(dAw, c03gA0x, null, 21), AbstractC22355AkG.A0c(new C29049DmB(c03gA0x, (InterfaceC09350Kg) null, dAw, c0bn, 33), C22440Alf.A00(dAw, DAw.A04(c99824lLA02, dAw), 44)), 0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C0AY c0ay10 = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 == 1) {
                        interfaceC17470kT = (InterfaceC17470kT) this.A01;
                        C0AX.A01(objA003);
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                interfaceC17470kT = (InterfaceC17470kT) this.A01;
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository = (MetaAiThreadSummaryRepository) this.A02;
                this.A01 = interfaceC17470kT;
                this.A00 = 1;
                C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                D8O.A00(metaAiThreadSummaryRepository.A08, "acs_token_start");
                ((S0M) C273418w.A0D(metaAiThreadSummaryRepository.A03)).A02(new DI7(metaAiThreadSummaryRepository, c42811uKA0w), null, null, "MSGR_AISummary");
                objA003 = c42811uKA0w.A0F();
                if (objA003 == c0ay10) {
                    return c0ay10;
                }
                this.A01 = null;
                this.A00 = 2;
                if (interfaceC17470kT.emit(objA003, this) == c0ay10) {
                    return c0ay10;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                ((C03G) this.A01).element = this.A02;
                return C0Es.A00;
            case 36:
                C0AY c0ay11 = C0AY.A02;
                int i26 = this.A00;
                try {
                    if (i26 == 0) {
                        C0AX.A01(objA003);
                        ((RsysBridge) this.A02).A0K.invoke(((Call) this.A01).id_);
                        CallIntent callIntent = ((Call) this.A01).intent_;
                        if (callIntent == null) {
                            callIntent = CallIntent.DEFAULT_INSTANCE;
                        }
                        if (!C24750yX.areEqual(callIntent.trigger_, AbstractC76793hO.A00(119))) {
                            return EngineErrno.ENGINE_ERR_OK;
                        }
                        RsysBridge rsysBridge = (RsysBridge) this.A02;
                        Call call = (Call) this.A01;
                        this.A00 = 1;
                        if (RsysBridge.A00(rsysBridge, call, this) == c0ay11) {
                            return c0ay11;
                        }
                    } else {
                        if (i26 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA003);
                    }
                    return EngineErrno.ENGINE_ERR_OK;
                } catch (Exception unused) {
                    return EngineErrno.ENGINE_ERR_FAILURE;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                HeraMessengerPluginImplementation heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                this.A00 = 1;
                objA002 = heraMessengerPluginImplementation.A05(fbUserSession, this);
                if (objA002 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                HeraMessengerPluginImplementation heraMessengerPluginImplementation2 = (HeraMessengerPluginImplementation) this.A02;
                Context contextA0B = AbstractC93734aB.A0B((View) this.A01);
                this.A00 = 1;
                try {
                    ((PermissionsManager) C273418w.A0D(heraMessengerPluginImplementation2.A0K)).maybeRequestRequiredPermission(heraMessengerPluginImplementation2.A0H, contextA0B, C29491DtU.A00, new C30379EKm(heraMessengerPluginImplementation2, 11), C29492DtV.A00, C29493DtW.A00);
                } catch (Exception e) {
                    WarpLog.Companion.m480e("Hera.MsgrPluginImpl", "exception occurs when requesting permission", e);
                }
                objA002 = C0Es.A00;
                if (objA002 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                C4KY c4ky = (C4KY) this.A01;
                List list8 = ((HeraMessengerPluginImplementation) this.A02).A0C;
                if (list8 == null) {
                    C24750yX.A0O("onDemandTransports");
                    throw C0RU.createAndThrow();
                }
                Iterator it5 = list8.iterator();
                while (it5.hasNext()) {
                    ((ITransport) it5.next()).start();
                }
                C30379EKm c30379EKm = new C30379EKm(this.A02, 14);
                this.A00 = 1;
                objA002 = AbstractC85313yE.A00(this, c30379EKm, c4ky);
                if (objA002 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                ((C140926iV) C273418w.A0D(((C27767D3c) this.A02).A05)).A0M((Context) this.A01, AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/1147987549394223?ref=learn_more"), ((C27767D3c) this.A02).A01, "SafeWebsiteBrowsingPresenter.onLearnMoreClick");
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
                C36624HaZ c36624HaZ = (C36624HaZ) this.A01;
                if (interfaceC44543KyP != null) {
                    AbstractC36680HbT.A00(c36624HaZ, new C36443HSz().A01(), interfaceC44543KyP);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C0AY c0ay12 = C0AY.A02;
                int i30 = this.A00;
                try {
                    if (i30 == 0) {
                        C0AX.A01(objA003);
                        C113085Ry c113085RyA02 = ((C5Rw) AbstractC93744aC.A0f(((CRZ) this.A02).A00, 99300)).A02((ThreadKey) this.A01);
                        this.A00 = 1;
                        objA003 = c113085RyA02.A01(this);
                        if (objA003 == c0ay12) {
                            return c0ay12;
                        }
                    } else {
                        if (i30 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA003);
                    }
                    return (ThreadSummary) objA003;
                } catch (Exception e2) {
                    if (!(e2 instanceof ExecutionException) && !(e2 instanceof C5XN)) {
                        throw e2;
                    }
                    DirectReports.A01("MessengerBlockUserFromMenuItem", "opFetchThreadSummary failed");
                    return null;
                }
            case 44:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                C27342Ct1 c27342Ct1 = (C27342Ct1) this.A02;
                LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(c27342Ct1.A02);
                AbstractC42681u7.A02(null, null, new C22556Anb(lifecycleScope2, c27342Ct1, (InterfaceC09350Kg) null, 45), lifecycleScope2, 3);
                return C0Es.A00;
            case 45:
                C0AY c0ay13 = C0AY.A02;
                int i31 = this.A00;
                if (i31 == 0 || i31 != 1) {
                    C0AX.A01(objA003);
                    if (((C27342Ct1) this.A02).A02.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        C27342Ct1 c27342Ct12 = (C27342Ct1) this.A02;
                        c27342Ct12.A00++;
                        Activity activity2 = c27342Ct12.A01;
                        if (activity2 != null && (packageManager = activity2.getPackageManager()) != null && (launchIntentForPackage = packageManager.getLaunchIntentForPackage(c27342Ct12.A05.A08.A00())) != null) {
                            C09a.A00().A0B().A0B(activity2, launchIntentForPackage);
                        }
                        long j = ((C27342Ct1) this.A02).A04.A01;
                        this.A00 = 1;
                        if (AbstractC43451vZ.A02(this, j) == c0ay13) {
                            return c0ay13;
                        }
                        zIsAtLeast = ((C27342Ct1) this.A02).A02.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
                        C27342Ct1 c27342Ct13 = (C27342Ct1) this.A02;
                        if (zIsAtLeast) {
                            c27342Ct13.A06 = true;
                            C27342Ct1.A00(c27342Ct13);
                            lifecycleScope = (LifecycleCoroutineScope) this.A01;
                            obj2 = this.A02;
                            interfaceC09350Kg = null;
                            i = 9;
                            lifecycleScope.launchWhenStarted(new C22689App(obj2, interfaceC09350Kg, i));
                        } else {
                            int i32 = c27342Ct13.A00;
                            OpenAppConfig openAppConfig = c27342Ct13.A04;
                            if (i32 > openAppConfig.A00) {
                                C27342Ct1.A00(c27342Ct13);
                                activity = ((C27342Ct1) this.A02).A01;
                                if (activity != null) {
                                }
                            } else {
                                long jA052 = C065606s.A05(openAppConfig.A02, openAppConfig.A01);
                                this.A00 = 2;
                                if (AbstractC43451vZ.A02(this, jA052) == c0ay13) {
                                    return c0ay13;
                                }
                                if (((C27342Ct1) this.A02).A02.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                                }
                            }
                        }
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                zIsAtLeast = ((C27342Ct1) this.A02).A02.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
                C27342Ct1 c27342Ct132 = (C27342Ct1) this.A02;
                if (zIsAtLeast) {
                }
                break;
            case 46:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA003);
                Object obj8 = this.A02;
                Fragment fragment3 = (Fragment) this.A01;
                AbstractC42681u7.A02(null, null, new C22556Anb(fragment3, obj8, (InterfaceC09350Kg) null, 47), LifecycleOwnerKt.getLifecycleScope(fragment3), 3);
                return C0Es.A00;
            case 47:
                C0AY c0ay14 = C0AY.A02;
                int i33 = this.A00;
                if (i33 == 0 || i33 != 1) {
                    C0AX.A01(objA003);
                    if (((C27316CsW) this.A02).A01.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        C27316CsW c27316CsW = (C27316CsW) this.A02;
                        CHM chm = c27316CsW.A01;
                        c27316CsW.A00++;
                        c27316CsW.A03 = (String) AbstractC26539CfN.A00(chm.getActivity(), chm.A12()).second;
                        long j2 = ((C27316CsW) this.A02).A02.A01;
                        this.A00 = 1;
                        if (AbstractC43451vZ.A02(this, j2) == c0ay14) {
                            return c0ay14;
                        }
                        zIsResumed = ((Fragment) this.A01).isResumed();
                        C27316CsW c27316CsW2 = (C27316CsW) this.A02;
                        if (zIsResumed) {
                            c27316CsW2.A04 = true;
                            C27316CsW.A00(c27316CsW2);
                            lifecycleScope = LifecycleOwnerKt.getLifecycleScope((Fragment) this.A01);
                            obj2 = this.A01;
                            interfaceC09350Kg = null;
                            i = 11;
                            lifecycleScope.launchWhenStarted(new C22689App(obj2, interfaceC09350Kg, i));
                        } else {
                            int i34 = c27316CsW2.A00;
                            OpenAppConfig openAppConfig2 = c27316CsW2.A02;
                            if (i34 > openAppConfig2.A00) {
                                C27316CsW.A00(c27316CsW2);
                                AbstractC22352AkD.A1Q(this.A01);
                            } else {
                                long jA053 = C065606s.A05(openAppConfig2.A02, openAppConfig2.A01);
                                this.A00 = 2;
                                if (AbstractC43451vZ.A02(this, jA053) == c0ay14) {
                                    return c0ay14;
                                }
                                if (((C27316CsW) this.A02).A01.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                                }
                            }
                        }
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                zIsResumed = ((Fragment) this.A01).isResumed();
                C27316CsW c27316CsW22 = (C27316CsW) this.A02;
                if (zIsResumed) {
                }
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C0AY c0ay15 = C0AY.A02;
                int i35 = this.A00;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                C4KY c4ky2 = (C4KY) this.A01;
                C27037Cno c27037Cno = new C27037Cno(c4ky2);
                C26161CUr c26161CUr = ((C28564Dcs) this.A02).A01;
                if (c26161CUr != null) {
                    D9l d9l = c26161CUr.A03;
                    C27180CqB c27180CqB = d9l.A02;
                    boolean zIsEmpty = c27180CqB.A01.isEmpty();
                    c27180CqB.A01.add(c27037Cno);
                    InterfaceC30055E6s interfaceC30055E6s = c27180CqB.A00;
                    if (interfaceC30055E6s != null) {
                        c27037Cno.A00.DGA(interfaceC30055E6s);
                    }
                    if (zIsEmpty) {
                        d9l.A03.A01(new RunnableC28646DeV(d9l));
                        CVB cvb = d9l.A01.A04;
                        if (cvb.A01.BYQ()) {
                            cvb.A05.A01(new RunnableC28648DeX(cvb));
                        }
                    }
                }
                C29679DwY c29679DwYA00 = C29679DwY.A00(this.A02, c27037Cno, 32);
                this.A00 = 1;
                if (AbstractC85313yE.A00(this, c29679DwYA00, c4ky2) == c0ay15) {
                    return c0ay15;
                }
                return C0Es.A00;
            case 49:
                C0AY c0ay16 = C0AY.A02;
                int i36 = this.A00;
                if (i36 != 0) {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA003);
                    return C0Es.A00;
                }
                C0AX.A01(objA003);
                QR8 qr8 = (QR8) this.A01;
                InterfaceC30055E6s interfaceC30055E6s2 = (InterfaceC30055E6s) ((C23105AxC) this.A02).A07.getValue();
                C23105AxC c23105AxC = (C23105AxC) this.A02;
                P13 p13A00 = qr8.A00(c23105AxC.A00, c23105AxC.A08, interfaceC30055E6s2);
                InterfaceC12030Wt interfaceC12030Wt = ((C23105AxC) this.A02).A0B;
                this.A00 = 1;
                if (interfaceC12030Wt.emit(p13A00, this) == c0ay16) {
                    return c0ay16;
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22556Anb(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f965$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22556Anb(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f965$t = i;
        this.A01 = obj;
    }
}
