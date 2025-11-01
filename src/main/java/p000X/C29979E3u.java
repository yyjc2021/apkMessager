package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSProfileCardComponent;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communityprofile.fragment.ChangeCommunityProfilePictureBottomMenuFragment;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.aibot.imagine.EditWithAiE2eeParams;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.threadview.model.imagine.ImagineMetadata;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3u */
/* loaded from: classes6.dex */
public final class C29979E3u extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1571$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29979E3u(C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C24779BlI c24779BlI, int i) {
        super(1);
        this.f1571$t = i;
        this.A03 = c24779BlI;
        if (11 - i != 0) {
            this.A01 = c2jg;
            this.A00 = c2jg2;
            this.A02 = c2jg3;
        } else {
            this.A02 = c2jg;
            this.A00 = c2jg2;
            this.A01 = c2jg3;
        }
    }

    public static C29979E3u A00(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        return new C29979E3u(i, obj, obj2, obj3, obj4);
    }

    private final void A01() {
        GamingLoginNativeToSProfileCardComponent gamingLoginNativeToSProfileCardComponent = (GamingLoginNativeToSProfileCardComponent) this.A03;
        FbUserSession fbUserSession = gamingLoginNativeToSProfileCardComponent.A01;
        Context contextA0A = AbstractC22353AkE.A0A(this.A02);
        C45907LmD c45907LmD = gamingLoginNativeToSProfileCardComponent.A06;
        C27614Cyd c27614Cyd = (C27614Cyd) this.A00;
        NPR npr = (NPR) AbstractC165617oR.A0o(this.A01);
        gamingLoginNativeToSProfileCardComponent.A03.A00();
        C27300CsF c27300CsF = new C27300CsF(contextA0A, c27614Cyd, c45907LmD, gamingLoginNativeToSProfileCardComponent, npr);
        C28293DTn c28293DTn = new C28293DTn();
        c28293DTn.A00 = c27300CsF;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CUQ cuq = (CUQ) AbstractC93744aC.A0c(contextA0A, 1, 82941);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(33);
        C23416B7l c23416B7lA0w = c45907LmD.A0w();
        c58472jeA0H.A0A("app_id", c23416B7lA0w != null ? c23416B7lA0w.A0m() : null);
        EnumC46568MFv enumC46568MFv = c27614Cyd.A01;
        if (enumC46568MFv == null) {
            C24750yX.A0O("selectedProfileType");
            throw C0RU.createAndThrow();
        }
        c58472jeA0H.A0A("selected_profile_type", enumC46568MFv.toString());
        c58472jeA0H.A0A("gaming_user_name", c27614Cyd.A05);
        c58472jeA0H.A0A("gaming_avatar_url", c27614Cyd.A04);
        c58472jeA0H.A0A("gaming_avatar_id", c27614Cyd.A03);
        c58472jeA0H.A0A("game_orientation", gamingLoginNativeToSProfileCardComponent.A00.toString());
        C43993Koo c43993Koo = new C43993Koo(48, gamingLoginNativeToSProfileCardComponent, contextA0A);
        C24750yX.A0G(fbUserSession, 0);
        C28527DcH c28527DcH = new C28527DcH(0, contextA0A, c28293DTn, fbUserSession, c43993Koo, cuq);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(c58472jeA0H, "input");
        AbstractC22362AkN.A1L(graphQlQueryParamSetA0U, cuq.A03);
        C84783ws c84783ws = new C84783ws(C23427B7w.class, null, "GamingLoginNativeToSOpenProfileSelectorBottomSheetActionQuery", null, "fbandroid", null, -106728428, 0, 391582153L, 391582153L, false, true);
        AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
        C273418w.A0J(cuq.A01, c28527DcH, AbstractC93744aC.A0T(fbUserSession, AbstractC22354AkF.A07(c84783ws)));
    }

    private final void A02(C120895ms c120895ms) {
        C24750yX.A0G(c120895ms, 0);
        C24609BiY c24609BiY = (C24609BiY) this.A03;
        FbUserSession fbUserSession = c24609BiY.A00;
        MigColorScheme migColorScheme = c24609BiY.A02;
        boolean z = c24609BiY.A05;
        int iA04 = AbstractC93754aD.A04(fbUserSession, migColorScheme, 1);
        C24233BcU c24233BcU = new C24233BcU();
        c24233BcU.A00 = fbUserSession;
        c24233BcU.A01 = migColorScheme;
        c24233BcU.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C120895ms.A00(c24233BcU, c120895ms);
        ImmutableCollection immutableCollection = (ImmutableCollection) this.A02;
        C120895ms.A04(c120895ms, immutableCollection, C29868Dzn.A00, new C22476AmG(42, c24609BiY, immutableCollection));
        if (((N41) this.A01).hasNextPage) {
            C120895ms.A00(new C24887Bn2(fbUserSession, 1), c120895ms);
        } else if (this.A00 == null) {
            C24080Ba1 c24080Ba1 = new C24080Ba1();
            c24080Ba1.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C120895ms.A00(c24080Ba1, c120895ms);
        }
        N41 n41 = (N41) this.A00;
        if (n41 == null || n41.list.isEmpty()) {
            return;
        }
        C24750yX.A0G(migColorScheme, iA04);
        C24108BaT c24108BaT = new C24108BaT();
        c24108BaT.A00 = fbUserSession;
        c24108BaT.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C120895ms.A00(c24108BaT, c120895ms);
        C120895ms.A04(c120895ms, n41.list, C29869Dzo.A00, new C22476AmG(43, c24609BiY, n41));
        if (n41.hasNextPage) {
            C120895ms.A00(new C24887Bn2(fbUserSession, 1), c120895ms);
            return;
        }
        C24080Ba1 c24080Ba12 = new C24080Ba1();
        c24080Ba12.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C120895ms.A00(c24080Ba12, c120895ms);
    }

    /* JADX WARN: Code restructure failed: missing block: B:513:0x03bb, code lost:
    
        if (((p000X.CIJ) r0).A00 == p000X.C0RG.A01) goto L509;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:484:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x0e33  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Boolean boolValueOf;
        Integer numValueOf;
        C147136ti c147136ti;
        boolean z;
        ParticipantInfo participantInfo;
        C41681s6 c41681s6;
        List list;
        int iA08;
        C57162hE c57162hE;
        boolean z2;
        C1075453g c1075453g;
        Object c27144Cpb;
        Executor executorA0E;
        Runnable runnableC28857Dhu;
        Object next;
        C48c c48cPutBoolean;
        Context context;
        int i;
        int i2;
        C2JG c2jg;
        Object objA00;
        FragmentActivity activity;
        C27484Cvt c27484Cvt;
        boolean z3;
        Object obj2;
        boolean z4;
        Drawable drawable;
        int i3;
        switch (this.f1571$t) {
            case 0:
                C9ND.A05((FbUserSession) this.A01, (InterfaceC881248q) this.A02, (EffectItem) this.A00, C0RG.A01);
                return C0Es.A00;
            case 1:
                AbstractC31978Ewi.A05(AbstractC22359AkK.A09(this.A01), (C32992Fgq) this.A02, (GCR) this.A00);
                return C0Es.A00;
            case 2:
                Canvas canvas = (Canvas) obj;
                C24750yX.A0G(canvas, 0);
                C37952I1w c37952I1w = (C37952I1w) this.A03;
                int i4 = c37952I1w.A01;
                if (i4 <= 0 || (i3 = c37952I1w.A00) <= 0) {
                    drawable = c37952I1w.A02;
                    RectF rectF = ((C37954I1y) ((CWD) this.A02)).A00;
                    drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                } else {
                    drawable = c37952I1w.A02;
                    drawable.setBounds(0, 0, i4, i3);
                    canvas.concat((Matrix) this.A00);
                }
                ColorFilter colorFilter = drawable.getColorFilter();
                Paint paint = (Paint) this.A01;
                if (!C24750yX.areEqual(colorFilter, paint.getColorFilter())) {
                    drawable.setColorFilter(paint.getColorFilter());
                }
                drawable.setAlpha(paint.getAlpha());
                drawable.draw(canvas);
                return C0Es.A00;
            case 3:
                Canvas canvas2 = (Canvas) obj;
                C24750yX.A0G(canvas2, 0);
                C37952I1w c37952I1w2 = (C37952I1w) this.A03;
                Drawable drawable2 = c37952I1w2.A02;
                int i5 = c37952I1w2.A01;
                int i6 = c37952I1w2.A00;
                drawable2.setBounds(0, 0, i5, i6);
                if (drawable2.getColorFilter() != null) {
                    drawable2.setColorFilter(null);
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
                C24750yX.A0C(bitmapCreateBitmap);
                drawable2.draw(new Canvas(bitmapCreateBitmap));
                Paint paint2 = (Paint) this.A01;
                Matrix matrix = (Matrix) this.A00;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint2.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
                paint2.getShader().setLocalMatrix(matrix);
                ((CWD) this.A02).A00(canvas2, paint2);
                return C0Es.A00;
            case 4:
                List list2 = (List) obj;
                if (C18N.A1X(C1CO.A08(), 36321245638509980L)) {
                    GRZ grz = (GRZ) this.A03;
                    Object obj3 = this.A01;
                    C24750yX.A0F(list2);
                    return C2AA.A00(new EL1(new C43993Koo(45, list2, obj3), 1), AbstractC47460MiU.A00((Context) this.A00, grz.A0A, "content_provider", C18N.A13(EnumC1081956b.A09), C18N.A13(EnumC1082056c.A05)), C273418w.A0E(grz.A04));
                }
                List list3 = (List) this.A01;
                if (list2 == null) {
                    list2 = C17700kr.A00;
                }
                return new C1FJ(new D35(list3, list2, C17700kr.A00));
            case 5:
                D35 d35 = (D35) obj;
                GRZ grz2 = (GRZ) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                SXx sXx = (SXx) this.A01;
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C273418w.A0D(grz2.A06);
                if (d35 == null) {
                    quickPerformanceLogger.markerEnd(929769794, (short) 433);
                } else {
                    quickPerformanceLogger.markerPoint(929769794, "ig_accounts_list_received");
                    ImmutableList immutableListA0d = C18N.A0d(D35.A00(d35));
                    if (!immutableListA0d.isEmpty()) {
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        graphQlQueryParamSetA0U.A07("target_accounts", immutableListA0d);
                        String strName = sXx.name();
                        C24750yX.A0G(strName, 0);
                        graphQlQueryParamSetA0U.A06("entry_point", strName);
                        int iOrdinal = sXx.ordinal();
                        graphQlQueryParamSetA0U.A06(C18M.A00(1381), (iOrdinal == 220 || iOrdinal == 218) ? "H1_2022" : iOrdinal != 153 ? "NONE" : "H2_2022");
                        graphQlQueryParamSetA0U.A06("target_account_type", "INSTAGRAM");
                        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23412B7h.class, null, "FxFbCanUserSeeACUpsellMultiNativeAuthQuery", null, "fbandroid", null, 605635087, 0, 2177339159L, 2177339159L, false, true));
                        c84793wtA0F.A04 = 0L;
                        return AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
                    }
                }
                return C1FJ.A01;
            case 6:
                c1075453g = (C1075453g) this.A01;
                if (!AbstractC22360AkL.A1X(c1075453g)) {
                    GamingLoginNativeToSComponent gamingLoginNativeToSComponent = (GamingLoginNativeToSComponent) this.A03;
                    C45907LmD c45907LmD = (C45907LmD) this.A02;
                    FbUserSession fbUserSession2 = gamingLoginNativeToSComponent.A04;
                    C23416B7l c23416B7lA0w = c45907LmD.A0w();
                    String strA0m = c23416B7lA0w != null ? c23416B7lA0w.A0m() : null;
                    CNG cng = gamingLoginNativeToSComponent.A02;
                    CNH cnh = gamingLoginNativeToSComponent.A03;
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("requestedScope", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, AbstractC93764aE.A0R(c45907LmD, 109264468), null));
                    C45869LlY c45869LlYA10 = c45907LmD.A10();
                    mapA0w.put("hasGamerProfileBeforeLogin", String.valueOf(c45869LlYA10 != null ? AbstractC22355AkG.A0n(c45869LlYA10, 572744681) : null));
                    C27658CzT.A00(cng, cnh, fbUserSession2, strA0m, "impression", mapA0w);
                    c27144Cpb = AnonymousClass001.A0K();
                    c1075453g.A01(c27144Cpb);
                }
                return C0Es.A00;
            case 7:
                GamingLoginNativeToSProfileCardComponent gamingLoginNativeToSProfileCardComponent = (GamingLoginNativeToSProfileCardComponent) this.A03;
                Object obj4 = this.A00;
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A02;
                Context contextA00 = AbstractC480329m.A00(interfaceC881248q);
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                Object obj5 = this.A01;
                gamingLoginNativeToSProfileCardComponent.A03.A00();
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, null, new C22684Apk(obj5, gamingLoginNativeToSProfileCardComponent, c41681s6AgU, obj4, contextA00, (InterfaceC09350Kg) null, 10), AbstractC42831uN.A02(AbstractC42631u1.A00), 3);
                return C0Es.A00;
            case 8:
                A01();
                return C0Es.A00;
            case 9:
                GamingLoginNativeToSProfileCardComponent gamingLoginNativeToSProfileCardComponent2 = (GamingLoginNativeToSProfileCardComponent) this.A03;
                Context contextA0A = AbstractC22353AkE.A0A(this.A02);
                C45907LmD c45907LmD2 = gamingLoginNativeToSProfileCardComponent2.A06;
                C27614Cyd c27614Cyd = (C27614Cyd) this.A00;
                C273418w.A0G((C273418w) this.A01);
                EnumC46568MFv enumC46568MFv = gamingLoginNativeToSProfileCardComponent2.A04;
                gamingLoginNativeToSProfileCardComponent2.A0D.invoke(enumC46568MFv);
                Function1 function1 = gamingLoginNativeToSProfileCardComponent2.A0C;
                D47 d47 = D47.A00;
                C23416B7l c23416B7lA0w2 = c45907LmD2.A0w();
                String strA0l = c23416B7lA0w2 != null ? c23416B7lA0w2.A0l() : null;
                List listA01 = c27614Cyd.A01();
                String strA00 = c27614Cyd.A00();
                Map map = gamingLoginNativeToSProfileCardComponent2.A09;
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c45907LmD2, C23417B7m.class, 264021329, -902094517);
                ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0x);
                Iterator<E> it = immutableListA0x.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                    AbstractC22356AkH.A1V(ht4A0V.A0t(106079), ht4A0V.A0r(), arrayListA1S);
                }
                Map mapA08 = C05A.A08(arrayListA1S);
                ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(c45907LmD2, C23415B7k.class, -503707392, 1030261603);
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableListA0x2);
                Iterator<E> it2 = immutableListA0x2.iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                    AbstractC22356AkH.A1V(ht4A0V2.A0t(106079), ht4A0V2.A0r(), arrayListA1S2);
                }
                function1.invoke(d47.A00(contextA0A, enumC46568MFv, strA0l, strA00, listA01, map, mapA08, C05A.A08(arrayListA1S2)));
                C24750yX.A0G(enumC46568MFv, 0);
                c27614Cyd.A01 = enumC46568MFv;
                return C0Es.A00;
            case 10:
                ((C03G) this.A02).element = obj;
                ((LiveData) this.A03).setValue(((Function2) this.A00).invoke(obj, C05A.A0A((Map) this.A01)));
                return C0Es.A00;
            case 11:
                c27484Cvt = (C27484Cvt) obj;
                C24779BlI c24779BlI = (C24779BlI) this.A03;
                String strA002 = c27484Cvt.A00();
                String strA0x = AbstractC22356AkH.A0x(this.A02);
                if (AbstractC18130li.A0Q(strA002) || AbstractC18130li.A0Q(strA0x)) {
                    z4 = false;
                    AbstractC22355AkG.A1P((C2JG) this.A00, z4);
                    obj2 = this.A01;
                    c2jg = (C2JG) obj2;
                    objA00 = c27484Cvt.A00();
                    c2jg.A03(objA00);
                } else {
                    C03R c03r = c24779BlI.A06;
                    if (!C24750yX.areEqual(strA002, c03r.first) || !C24750yX.areEqual(strA0x, c03r.second)) {
                        z4 = true;
                    }
                    AbstractC22355AkG.A1P((C2JG) this.A00, z4);
                    obj2 = this.A01;
                    c2jg = (C2JG) obj2;
                    objA00 = c27484Cvt.A00();
                    c2jg.A03(objA00);
                }
                return C0Es.A00;
            case 12:
                c27484Cvt = (C27484Cvt) obj;
                C24779BlI c24779BlI2 = (C24779BlI) this.A03;
                String strA0x2 = AbstractC22356AkH.A0x(this.A01);
                String strA003 = c27484Cvt.A00();
                if (AbstractC18130li.A0Q(strA0x2) || AbstractC18130li.A0Q(strA003)) {
                    z3 = false;
                    AbstractC22355AkG.A1P((C2JG) this.A00, z3);
                    obj2 = this.A02;
                    c2jg = (C2JG) obj2;
                    objA00 = c27484Cvt.A00();
                    c2jg.A03(objA00);
                } else {
                    C03R c03r2 = c24779BlI2.A06;
                    if (!C24750yX.areEqual(strA0x2, c03r2.first) || !C24750yX.areEqual(strA003, c03r2.second)) {
                        z3 = true;
                    }
                    AbstractC22355AkG.A1P((C2JG) this.A00, z3);
                    obj2 = this.A02;
                    c2jg = (C2JG) obj2;
                    objA00 = c27484Cvt.A00();
                    c2jg.A03(objA00);
                }
                return C0Es.A00;
            case 13:
                long jNow = ((C0Js) this.A01).now();
                C1075453g c1075453g2 = (C1075453g) this.A00;
                if (jNow - AnonymousClass001.A07(AbstractC22352AkD.A0m(c1075453g2)) > 500) {
                    c1075453g2.A01(Long.valueOf(jNow));
                    C9LD c9ld = (C9LD) this.A03;
                    AbstractC22354AkF.A1Y(((C2H4) this.A02).A00, c9ld.A03, c9ld.A04);
                }
                return C0Es.A00;
            case 14:
                EditWithAiE2eeParams editWithAiE2eeParams = (EditWithAiE2eeParams) obj;
                C24750yX.A0G(editWithAiE2eeParams, 0);
                BSV bsv = (BSV) this.A02;
                String str = bsv.A03;
                String str2 = bsv.A04;
                String str3 = bsv.A05;
                boolean z5 = bsv.A06;
                Integer num = (Integer) bsv.A02;
                Integer num2 = (Integer) bsv.A01;
                C18O.A1K(str, 0, str2);
                C25112Bqf.A05((Context) this.A00, (FbUserSession) this.A01, new BSV(editWithAiE2eeParams, num, num2, str, str2, str3, z5), (C25112Bqf) this.A03);
                return C0Es.A00;
            case 15:
                CQH cqh = (CQH) obj;
                C24750yX.A0G(cqh, 0);
                boolean z6 = cqh instanceof CIK;
                FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger = (FOAMessagingAiVoiceLogger) this.A01;
                if (z6) {
                    if (fOAMessagingAiVoiceLogger != null) {
                        fOAMessagingAiVoiceLogger.markerPointConsentFlowSuccess();
                    }
                    CIK cik = (CIK) cqh;
                    ((Function1) this.A03).invoke(cik.A00);
                    if (cik.A01) {
                        if (fOAMessagingAiVoiceLogger != null) {
                            fOAMessagingAiVoiceLogger.markerPointNewVoiceNuxVoiceSelector();
                        }
                        C143036mS c143036mS = (C143036mS) this.A02;
                        C24750yX.A0G(this.A00, 0);
                        C45401z8 c45401z8A04 = C143036mS.A04(c143036mS);
                        c48cPutBoolean = C45401z8.A02(c45401z8A04).putBoolean(C45401z8.A05(c45401z8A04).A00("meta_ai_voice_new_nux_voice_selector_shown"), true);
                    }
                    return C0Es.A00;
                }
                if (fOAMessagingAiVoiceLogger != null) {
                    fOAMessagingAiVoiceLogger.markerPointConsentFlowCancel();
                    fOAMessagingAiVoiceLogger.onEndFlowCancel("consent_flow_cancel");
                }
                break;
                c48cPutBoolean.commit();
                return C0Es.A00;
            case 16:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                ECS ecs = (ECS) mailboxNullable.value;
                if (ecs == null || C18N.A04(ecs) <= 0) {
                    return this.A00;
                }
                LvZ lvZ = (LvZ) mailboxNullable.value;
                IABAdsContext iABAdsContextA00 = lvZ != null ? NEn.A00((InterfaceC17960lN) C273418w.A0D(((NEn) this.A03).A00), lvZ, ((C1072752b) this.A02).A02((ThreadKey) this.A01)) : null;
                if (iABAdsContextA00 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (iABAdsContextA00.A0K == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str4 = iABAdsContextA00.A0O;
                if (str4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam = (MessengerInAppBrowserLaunchParam) this.A00;
                GJM gjm = new GJM(messengerInAppBrowserLaunchParam);
                gjm.A01 = iABAdsContextA00;
                String str5 = messengerInAppBrowserLaunchParam.A05;
                if (str5 != null) {
                    str4 = str5;
                }
                gjm.A05 = str4;
                String str6 = messengerInAppBrowserLaunchParam.A06;
                if (str6 == null) {
                    str6 = "";
                }
                gjm.A06 = str6;
                return new MessengerInAppBrowserLaunchParam(gjm);
            case 17:
                C24750yX.A0G(obj, 0);
                AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) this.A00;
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A03;
                HashMap map2 = (HashMap) this.A01;
                C36624HaZ c36624HaZ = (C36624HaZ) this.A02;
                map2.put("accounts", obj);
                if ((abstractC36523HXa instanceof LD7) && (activity = ((LD7) abstractC36523HXa).A01.getActivity()) != null) {
                    activity.runOnUiThread(new RunnableC28793Dgs(c36624HaZ, interfaceC44543KyP, map2));
                }
                return C0Es.A00;
            case 18:
                C27484Cvt c27484Cvt2 = (C27484Cvt) obj;
                C24750yX.A0G(c27484Cvt2, 0);
                ((C2JG) this.A00).A03(c27484Cvt2.A00());
                ((C24479BgS) this.A03).A01.A00.A02 = c27484Cvt2.A00();
                AbstractC22355AkG.A1P((C2JG) this.A01, AbstractC22352AkD.A0y("[^@]+@[^@]+\\.[^@]+").A08(c27484Cvt2.A00()));
                if (AbstractC22352AkD.A0y("[^@]+@[^@]+\\.[^@]+").A08(c27484Cvt2.A00())) {
                    c2jg = (C2JG) this.A02;
                    objA00 = false;
                    c2jg.A03(objA00);
                }
                return C0Es.A00;
            case 19:
                C4b5 c4b5 = (C4b5) obj;
                C24750yX.A0G(c4b5, 0);
                D4P d4p = (D4P) AbstractC22353AkE.A0u(this.A01, 82695);
                Parcelable parcelableA01 = ParcelableSecondaryData.A01((ParcelableSecondaryData) this.A00, Community.class, null);
                if (parcelableA01 == null) {
                    throw AnonymousClass001.A0O();
                }
                Community community = (Community) parcelableA01;
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(c4b5.A00());
                ChangeCommunityProfilePictureBottomMenuFragment changeCommunityProfilePictureBottomMenuFragment = new ChangeCommunityProfilePictureBottomMenuFragment();
                changeCommunityProfilePictureBottomMenuFragment.A06 = true;
                changeCommunityProfilePictureBottomMenuFragment.A05 = false;
                User user = (User) this.A03;
                changeCommunityProfilePictureBottomMenuFragment.A00 = new DRI(3, community, d4p, user, interfaceC875145mA00);
                changeCommunityProfilePictureBottomMenuFragment.A04 = new C22368AkU(25, community, interfaceC875145mA00, user, d4p);
                changeCommunityProfilePictureBottomMenuFragment.A0x((C0X0) this.A02, "change_profile_picture_fragment");
                D4P.A00(d4p, null, null, 9, 1, AbstractC22357AkI.A0B(community), AbstractC22358AkJ.A09(community), AbstractC22358AkJ.A0B(user));
                return C0Es.A00;
            case 20:
                CCR ccr = (CCR) obj;
                C24750yX.A0G(ccr, 0);
                D88 d88 = EBG.A01;
                CommunityMessagingInviteLinkData communityMessagingInviteLinkDataA00 = C27781D3x.A00.A00(ccr);
                CommunityMessagingInviteLinkData communityMessagingInviteLinkData = (CommunityMessagingInviteLinkData) this.A01;
                CommunityMessagingInviteLinkData communityMessagingInviteLinkDataA002 = D88.A00(communityMessagingInviteLinkDataA00, communityMessagingInviteLinkData.A0B, communityMessagingInviteLinkData.A0D);
                C26189CXi c26189CXi = (C26189CXi) this.A03;
                if (((C5RU) this.A02).A00 == 0) {
                    D4Z d4z = c26189CXi.A08;
                    Function1 function12 = c26189CXi.A0B;
                    CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint = c26189CXi.A09;
                    Pj8 pj8 = c26189CXi.A02;
                    C24750yX.A0G(function12, 1);
                    if (communityMessagingInviteLinkDataA002.A0N || communityMessagingInviteLinkDataA002.A08 == C0RG.A01) {
                        context = d4z.A00;
                        i = 2132023322;
                    } else {
                        if (D4Z.A00(communityMessagingInviteLinkDataA002)) {
                            Integer num3 = communityMessagingInviteLinkDataA002.A09;
                            Integer num4 = communityMessagingInviteLinkDataA002.A08;
                            C24750yX.A0C(num4);
                            if (num3 == null || num3 == C0RG.A00 || num4 == C0RG.A0C) {
                                int iOrdinal2 = communityMessagingInviteLinkDataA002.A03.ordinal();
                                if (iOrdinal2 != 2) {
                                    i2 = (iOrdinal2 == 3 || iOrdinal2 == 4) ? 37 : 36;
                                }
                                d4z.A01(communityMessagingInviteLinkDataA002, C22408Al8.A08(communityMessagingInviteLinkDataA002, d4z, i2));
                            }
                            if (communityMessagingInviteLinkDataA002.A03 == FLX.A02) {
                                context = d4z.A00;
                                i = 2132023312;
                            } else {
                                String str7 = communityMessagingInviteLinkDataA002.A0G;
                                if (str7 == null || C1289065j.A02(str7)) {
                                    context = d4z.A00;
                                    i = 2132033383;
                                } else {
                                    context = d4z.A00;
                                    i = 2132023315;
                                }
                            }
                        }
                        ((C27849D9s) C273418w.A0D(d4z.A03)).A03(pj8, communityMessagingInviteLinkDataA002, communityMessagingJoinFlowEntrypoint, C0RG.A00, 0L);
                    }
                    AbstractC22358AkJ.A12(context, function12, i);
                    ((C27849D9s) C273418w.A0D(d4z.A03)).A03(pj8, communityMessagingInviteLinkDataA002, communityMessagingJoinFlowEntrypoint, C0RG.A00, 0L);
                } else {
                    ((C27849D9s) C273418w.A0D(c26189CXi.A04)).A03(c26189CXi.A02, communityMessagingInviteLinkData, c26189CXi.A09, C0RG.A01, 0L);
                }
                AbstractC22356AkH.A1S(this.A00);
                return C0Es.A00;
            case 21:
                C24668BjV c24668BjV = (C24668BjV) this.A03;
                ((C22724AqU) this.A00).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(c24668BjV.A00), String.valueOf(c24668BjV.A05), null, null, null, "channel_list", "dismiss_admin_onboarding_suggested_actions", null, null, C05A.A07(AbstractC93754aD.A1b("num_community_member", String.valueOf(c24668BjV.A03.A00)))));
                AbstractC22354AkF.A1Y(c24668BjV.A03.A02, c24668BjV.A06, false);
                AbstractC22352AkD.A1T(this.A02);
                c48cPutBoolean = ((FbSharedPreferences) this.A01).edit().putBoolean(C18O.A0K(C1DM.A0r, String.valueOf(c24668BjV.A00)), false);
                c48cPutBoolean.commit();
                return C0Es.A00;
            case 22:
                AbstractC22355AkG.A0g(obj).A02(new E49(8, this.A00, this.A02, this.A03, this.A01), AbstractC22352AkD.A1a());
                return C0Es.A00;
            case 23:
                C27792D4l c27792D4lA02 = ((C22539AnJ) this.A01).A02(AnonymousClass001.A1U(obj) ? CO6.A0N : CO6.A0B, (FbUserSession) this.A02);
                c27792D4lA02.A01 = EnumC26023CNx.A0C;
                c27792D4lA02.A00 = (CO3) this.A03;
                HT4 ht4 = (HT4) this.A00;
                c27792D4lA02.A03 = ht4 != null ? ht4.A0m() : null;
                c27792D4lA02.A01();
                return C0Es.A00;
            case 24:
                C41681s6 c41681s62 = ((C479229a) this.A02).A06;
                C9NV c9nv = (C9NV) this.A03;
                View viewA04 = c41681s62.A04(c9nv.A05);
                if (viewA04 != null) {
                    A0Q a0q = (A0Q) this.A00;
                    Object obj6 = this.A01;
                    FbUserSession fbUserSession3 = c9nv.A00;
                    Message message = c9nv.A02;
                    ThreadSummary threadSummary = c9nv.A03;
                    boolean zA0Q = C24750yX.A0Q(0, fbUserSession3, message);
                    if (message.A1f != null && (participantInfo = message.A0L) != null && participantInfo.A0G.f3830id != null && threadSummary != null) {
                        A0Q.A00(fbUserSession3, a0q, message, threadSummary, "edit_history_message_bubble", "long_tap");
                    }
                    Context contextA002 = C41681s6.A00(c41681s62);
                    AbstractC272018e.A07(contextA002, 66203);
                    PopupWindow popupWindow = new PopupWindow();
                    popupWindow.setContentView(LithoView.A03(new C9OH(fbUserSession3, null, AbstractC165627oS.A0o(C273318u.A01(contextA002, 66203)), null, null, C24750yX.A07(new BS0((C9ZB) null, (Integer) 2132021928, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A2H, AbstractC93754aD.A0O()), (String) null, (String) null, (Function0) new C22371AkX(26, popupWindow, obj6), 43)), zA0Q ? 1 : 0), AbstractC22352AkD.A0L(contextA002)));
                    popupWindow.setHeight(-2);
                    popupWindow.setWidth(-2);
                    popupWindow.setOutsideTouchable(zA0Q);
                    popupWindow.setFocusable(zA0Q);
                    popupWindow.getContentView().setOutlineProvider(ViewOutlineProvider.BOUNDS);
                    int[] iArr = {1, 0};
                    viewA04.getLocationOnScreen(iArr);
                    int iApplyDimension = (int) TypedValue.applyDimension(zA0Q ? 1 : 0, 2.0f, C18O.A08(contextA002));
                    int iApplyDimension2 = ((int) TypedValue.applyDimension(zA0Q ? 1 : 0, 48.0f, C18O.A08(contextA002))) + iApplyDimension;
                    int iApplyDimension3 = (int) TypedValue.applyDimension(zA0Q ? 1 : 0, 180.0f, C18O.A08(contextA002));
                    Rect rect = new Rect();
                    viewA04.getRootView().getWindowVisibleDisplayFrame(rect);
                    int i7 = iArr[zA0Q ? 1 : 0];
                    boolean zA1W = AbstractC22357AkI.A1W(i7 - rect.top, iApplyDimension2);
                    int height = i7 + viewA04.getHeight() + iApplyDimension2;
                    int i8 = rect.bottom;
                    if (height <= i8) {
                        zA0Q = false;
                    }
                    boolean zA1W2 = AbstractC165627oS.A1W(iArr[0] + iApplyDimension3, rect.right);
                    boolean zA1W3 = AbstractC165627oS.A1W(iArr[1], (i8 - rect.top) / 2);
                    int width = zA1W2 ? (-iApplyDimension3) + viewA04.getWidth() : 0;
                    if (zA1W && zA0Q) {
                        popupWindow.setOverlapAnchor(true);
                    } else if ((zA1W3 && !zA1W) || zA0Q) {
                        popupWindow.showAsDropDown(viewA04, width, (-viewA04.getHeight()) - iApplyDimension2, 80);
                    }
                    popupWindow.showAsDropDown(viewA04, width, iApplyDimension);
                }
                return AnonymousClass001.A0K();
            case 25:
                C24808Bll c24808Bll = (C24808Bll) this.A03;
                C479229a c479229a = (C479229a) this.A02;
                FbUserSession fbUserSession4 = c24808Bll.A00;
                E7X e7x = c24808Bll.A02;
                MigColorScheme migColorScheme = c24808Bll.A05;
                Emoji emoji = c24808Bll.A06;
                E9O e9o = c24808Bll.A03;
                boolean z7 = c24808Bll.A09;
                ReactionsSet reactionsSet = c24808Bll.A04;
                C27230Cqz c27230Cqz = (C27230Cqz) AbstractC22352AkD.A0n(this.A00);
                C57162hE c57162hE2 = (C57162hE) AbstractC22352AkD.A0n(this.A01);
                boolean zBRp = AbstractC165627oS.A0x().BRp(emoji);
                if (zBRp) {
                    C41681s6 c41681s63 = c479229a.A06;
                    C24750yX.A0G(fbUserSession4, 0);
                    C18Q.A0J(1, c41681s63, emoji, c57162hE2, migColorScheme);
                    C24750yX.A0G(e7x, 8);
                    I02 i02 = new I02(c41681s63.A0C, fbUserSession4, (C113465Tw) C273418w.A0D(c27230Cqz.A02), false);
                    i02.A0K(migColorScheme);
                    i02.A0M = new C27534Cwq(c27230Cqz, e9o, emoji, z7);
                    i02.A0L = new C34840GgH(c27230Cqz, 3);
                    C0M4 c0m4 = c27230Cqz.A01.A00;
                    List listAlf = ((InterfaceC77103i2) c0m4.get()).Alf(emoji);
                    int size = listAlf.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        Emoji emoji2 = (Emoji) listAlf.get(i9);
                        Drawable drawableAbQ = ((InterfaceC77103i2) c0m4.get()).AbQ(emoji2);
                        DF1 df1 = new DF1(fbUserSession4, i02, c27230Cqz, e7x, e9o, emoji2, emoji, (C201289gp) C1C7.A02(null, fbUserSession4, 69490), z7);
                        if (reactionsSet != null) {
                            z = true;
                            if (!reactionsSet.A01(emoji2.A00())) {
                                z = false;
                            }
                        }
                        i02.A0J(drawableAbQ, df1, null, null, emoji.A00(), i9, z);
                    }
                    C3K9.A00(c41681s63, c57162hE2, new DJD(i02));
                }
                if (!c24808Bll.A08) {
                    zBRp = true;
                }
                return Boolean.valueOf(zBRp);
            case 26:
                C2H4 c2h4 = (C2H4) obj;
                C24750yX.A0G(c2h4, 0);
                C24810Bln c24810Bln = (C24810Bln) this.A03;
                Object obj7 = this.A01;
                C57162hE c57162hE3 = (C57162hE) this.A02;
                C41681s6 c41681s64 = c2h4.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s64);
                MigColorScheme migColorScheme2 = c24810Bln.A06;
                String strA08 = AbstractC480029j.A08(c2h4A0V, 2132023636);
                C2HE c2heA0i = AbstractC22359AkK.A0i(c2h4A0V.A00, strA08, false);
                c2heA0i.A2L(strA08);
                AbstractC22357AkI.A1O(c2heA0i);
                AbstractC165617oR.A1G(c2heA0i, EnumC45451zD.A05);
                AbstractC93744aC.A1E(c2heA0i, EnumC45451zD.A04);
                AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme2, c2heA0i);
                AbstractC22353AkE.A1I(c41681s64, c2h4A0V, c2h4);
                MigColorScheme migColorScheme3 = c24810Bln.A06;
                String strA082 = AbstractC480029j.A08(c2h4, 2132023636);
                String str8 = c24810Bln.A07;
                C24071BZs c24071BZsA05 = C25487BxP.A05(c41681s64);
                c24071BZsA05.A2P(c24810Bln.A02);
                c24071BZsA05.A1o(C28u.STRETCH);
                c24071BZsA05.A01.A0F = true;
                c24071BZsA05.A2M(!c24810Bln.A08);
                c24071BZsA05.A1m(c57162hE3);
                c24071BZsA05.A27("HsmPinSetupComponent-pinInput");
                EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                AbstractC165617oR.A1F(c24071BZsA05, enumC45451zD);
                C24071BZs.A07(c24071BZsA05, migColorScheme3);
                c24071BZsA05.A2L(strA082);
                C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C29970E3l(27, obj7, c24810Bln));
                C25487BxP c25487BxP = c24071BZsA05.A01;
                c25487BxP.A06 = c49332FjA0b;
                if (str8 != null) {
                    c25487BxP.A0B = str8;
                }
                C24071BZs.A06(c2h4, c24071BZsA05, c24810Bln.A01);
                boolean z8 = c24810Bln.A08;
                C29Y c29y = C29X.A02;
                C29X c29xA0I = AbstractC22361AkM.A0I(null);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s64);
                if (z8) {
                    C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V2.A00);
                    c22876At8A05.A2Q(migColorScheme3);
                    AbstractC165617oR.A1F(c22876At8A05, enumC45451zD);
                    C22876At8.A06(c2h4A0V2, c22876At8A05);
                }
                c2h4.A00(C2H5.A08(c41681s64, c2h4A0V2, c29xA0I));
                return C0Es.A00;
            case 27:
                C127395zN c127395zN = (C127395zN) obj;
                C24750yX.A0G(c127395zN, 0);
                C41681s6 c41681s6A0R = AbstractC22353AkE.A0R(this.A02);
                int i10 = c127395zN.A01;
                int i11 = c127395zN.A00;
                C57162hE c57162hE4 = (C57162hE) this.A01;
                String string = C25508Bxk.A06(c41681s6A0R, c57162hE4).toString();
                C24750yX.A0G(string, 0);
                C066307b c066307b = new C066307b(0, string.length() - 1);
                ArrayList arrayListA1R = AnonymousClass177.A1R(c066307b);
                Iterator it3 = c066307b.iterator();
                while (it3.hasNext()) {
                    int iA03 = AbstractC22352AkD.A03(it3);
                    AbstractC22356AkH.A1V(Integer.valueOf(iA03), Boolean.valueOf(D0Q.A01((char) string.codePointAt(iA03))), arrayListA1R);
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj8 : arrayListA1R) {
                    if (AnonymousClass001.A1U(((C03R) obj8).second)) {
                        arrayListA0t.add(obj8);
                    }
                }
                Iterator it4 = arrayListA0t.iterator();
                if (it4.hasNext()) {
                    next = it4.next();
                    while (it4.hasNext()) {
                        next = AbstractC22353AkE.A12(it4);
                    }
                } else {
                    next = null;
                }
                C03R c03r3 = (C03R) next;
                int iA04 = (c03r3 != null ? AbstractC22357AkI.A04(c03r3) : -1) + 1;
                int iMin = Math.min(i10, iA04);
                int iMin2 = Math.min(i11, iA04);
                if (i10 != iMin || i11 != iMin2) {
                    C25508Bxk.A09(c41681s6A0R, c57162hE4, iMin, iMin2);
                }
                return C0Es.A00;
            case 28:
                Context context2 = (Context) this.A00;
                FbUserSession fbUserSession5 = (FbUserSession) this.A01;
                ThreadSummary threadSummary2 = (ThreadSummary) this.A03;
                C28061Ce c28061Ce = C3FC.A00;
                C141006ie c141006ieA00 = AbstractC1736789b.A00(fbUserSession5, (C35331fn) AbstractC29061Hl.A04(context2, fbUserSession5, 69567), threadSummary2, AbstractC22359AkK.A0e(), new NavigationTrigger(C51R.A9L, null, "thread_list", C24750yX.A04("THREAD"), null, null, null, null, null, false), EnumC28021Bz.A1M);
                c141006ieA00.A0d = true;
                c141006ieA00.A07 = threadSummary2.A0O;
                c141006ieA00.A06 = threadSummary2.A0C + 1;
                ThreadViewParams threadViewParams = new ThreadViewParams(c141006ieA00);
                HeterogeneousMap heterogeneousMapA00 = AbstractC1733587l.A00(fbUserSession5, threadViewParams);
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary2);
                Intent intentA01 = MsysThreadViewActivity.A00.A01(context2, fbUserSession5, threadKeyA0b, heterogeneousMapA00);
                intentA01.putExtra("extra_thread_view_source", threadViewParams.A0E);
                AbstractC10200Or.A09(context2, intentA01);
                ((C25U) C272118f.A01(16730)).A00(fbUserSession5, threadKeyA0b, Boolean.valueOf(threadSummary2.A2W), null);
                new C140706i8(threadKeyA0b.A04, 10L, C140686i6.A00.A02(threadKeyA0b), threadKeyA0b.A19(), false).A01(null, 10L, 0L);
                return C0Es.A00;
            case 29:
                ThreadKey threadKeyA0V = AbstractC22356AkH.A0V(obj);
                C27517CwZ c27517CwZ = (C27517CwZ) this.A03;
                executorA0E = C273418w.A0E(c27517CwZ.A02);
                runnableC28857Dhu = new RunnableC28876DiD((EnumC131656Hr) this.A00, (FbUserSession) this.A01, c27517CwZ, threadKeyA0V, (UserKey) this.A02);
                executorA0E.execute(runnableC28857Dhu);
                return C0Es.A00;
            case 30:
                ThreadKey threadKeyA0V2 = AbstractC22356AkH.A0V(obj);
                C27809D5j c27809D5j = (C27809D5j) this.A03;
                executorA0E = C273418w.A0E(c27809D5j.A06);
                runnableC28857Dhu = new RunnableC28877DiE((EnumC131656Hr) this.A00, (FbUserSession) this.A01, c27809D5j, threadKeyA0V2, (UserKey) this.A02);
                executorA0E.execute(runnableC28857Dhu);
                return C0Es.A00;
            case 31:
                A02((C120895ms) obj);
                return C0Es.A00;
            case 32:
                Map mapA0B = (Map) this.A00;
                if (obj != null) {
                    mapA0B = C05A.A0B(mapA0B, C18N.A17("intent_id", obj));
                }
                C25161BrS.A05((C41681s6) this.A01, ((BQH) this.A02).A04, mapA0B);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C25161BrS.A05((C41681s6) this.A01, ((BQH) this.A02).A04, (Map) this.A00);
                return C0Es.A00;
            case 34:
                C56332fO c56332fOA0F = AbstractC22356AkH.A0F(obj);
                C22710AqA.A02(c56332fOA0F, CO2.A03, (Integer) this.A00, (Integer) this.A02, null);
                C22710AqA.A01(c56332fOA0F, CO4.A0F, (EnumC26013CNn) this.A01, null, null);
                return c56332fOA0F;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C56332fO c56332fOA0F2 = AbstractC22356AkH.A0F(obj);
                C22710AqA.A02(c56332fOA0F2, CO2.A03, (Integer) this.A00, (Integer) this.A01, null);
                C22710AqA.A01(c56332fOA0F2, (CO4) this.A02, null, null, null);
                return c56332fOA0F2;
            case 36:
                List list4 = (List) obj;
                C24750yX.A0G(list4, 0);
                MemoryPresendViewerFragment memoryPresendViewerFragment = (MemoryPresendViewerFragment) this.A03;
                C120065lK c120065lKA0i = AbstractC22358AkJ.A0i(memoryPresendViewerFragment.A0H);
                MemoryViewModel memoryViewModel = (MemoryViewModel) this.A00;
                boolean zA1b = AbstractC165607oQ.A1b(list4);
                C24750yX.A0G(memoryViewModel, 0);
                C120065lK.A02(c120065lKA0i, memoryViewModel, null, zA1b ? 105L : 106L, false);
                executorA0E = C273418w.A0E(memoryPresendViewerFragment.A0K);
                runnableC28857Dhu = new RunnableC28857Dhu(memoryPresendViewerFragment, list4, (Function0) this.A01, (C03G) this.A02);
                executorA0E.execute(runnableC28857Dhu);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                boolean zA1U = AnonymousClass001.A1U(obj);
                List list5 = (List) this.A00;
                if (!zA1U) {
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (Object obj9 : list5) {
                        if (obj9 != EnumC198219Yb.A02) {
                            arrayListA0t2.add(obj9);
                        }
                    }
                    list5 = arrayListA0t2;
                }
                B4S b4s = (B4S) this.A03;
                Context contextA0B = AbstractC93734aB.A0B((View) this.A02);
                EnumC198219Yb enumC198219Yb = (EnumC198219Yb) this.A01;
                B4S.A01(contextA0B, enumC198219Yb, b4s, list5);
                B4S.A02(b4s.requireContext(), enumC198219Yb, b4s, list5);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C25120Bqn c25120Bqn = (C25120Bqn) this.A03;
                if (!c25120Bqn.A05) {
                    list = c25120Bqn.A04;
                    if (!list.isEmpty()) {
                        C08020Dh c08020Dh = AbstractC08010Dg.A00;
                        iA08 = AbstractC08010Dg.A01.A05(list.size());
                        if (C24750yX.areEqual(list.get(iA08), AbstractC22352AkD.A0n(this.A00))) {
                            iA08 = (iA08 + 1) % list.size();
                        }
                        c41681s6 = ((C2H4) this.A02).A00;
                        c57162hE = (C57162hE) this.A01;
                        C169037vG.A0D(c41681s6, c57162hE, (CharSequence) list.get(iA08));
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                int iA01 = AnonymousClass001.A01(obj);
                ((C1075453g) this.A02).A00();
                C2JG c2jg2 = (C2JG) this.A00;
                c1075453g = (C1075453g) this.A01;
                c27144Cpb = new C27144Cpb(C0RG.A0C, iA01);
                c2jg2.A03(c27144Cpb);
                c1075453g.A01(c27144Cpb);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = (MessengerStoryViewerLoggerData) this.A02;
                if (messengerStoryViewerLoggerData != null) {
                    D8M.A01(((C24685Bjm) this.A03).A02).A01(null, C2KN.A05, C2KO.A0o, C2KS.A16, messengerStoryViewerLoggerData);
                }
                ((C24685Bjm) this.A03).A05.invoke(this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C148306vn c148306vn = (C148306vn) obj;
                C273418w c273418w = (C273418w) this.A01;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                C148316vo c148316vo = (C148316vo) C273418w.A0D(c273418w);
                Preconditions.checkNotNull(c148316vo);
                c148306vn.A05 = c148316vo;
                AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A03;
                c148306vn.A00(abstractC22421AlL.A04);
                c148306vn.A01((InterfaceC164337lz) AbstractC165607oQ.A14(this.A00));
                InterfaceC163907lG interfaceC163907lG = (InterfaceC163907lG) AbstractC272018e.A05(69006);
                C148586wH c148586wH = C148586wH.A01;
                InterfaceC163907lG interfaceC163907lG2 = (InterfaceC163907lG) ((abstractC22421AlL.A0r() || AbstractC22421AlL.A06(abstractC22421AlL)) ? AbstractC272018e.A05(69009) : null);
                InterfaceC163907lG interfaceC163907lG3 = (InterfaceC163907lG) AbstractC272018e.A05(69008);
                C148616wK c148616wK = C148616wK.A00;
                InterfaceC163907lG interfaceC163907lG4 = (InterfaceC163907lG) AbstractC272018e.A05(68982);
                InterfaceC163907lG interfaceC163907lG5 = (InterfaceC163907lG) AbstractC272018e.A05(68742);
                InterfaceC163907lG interfaceC163907lG6 = new InterfaceC163907lG() { // from class: X.6wO
                    public final InterfaceC21907AcR A00 = C118415hf.A00;

                    @Override // p000X.InterfaceC163907lG
                    public InterfaceC21907AcR Auz() {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC163907lG
                    public /* bridge */ /* synthetic */ InterfaceC118405he B0G(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u) {
                        CKZ ckz;
                        C24750yX.A0G(interfaceC1518978u, 0);
                        AnonymousClass714 anonymousClass714 = (AnonymousClass714) interfaceC1518978u.AWb(AnonymousClass714.class);
                        if (anonymousClass714 == null || (ckz = anonymousClass714.A00) == null) {
                            return null;
                        }
                        return new ImagineMetadata(ckz);
                    }
                };
                ThreadKey threadKey = abstractC22421AlL.A0a;
                c148306vn.A06 = new C148686wR(AbstractC22359AkK.A13(new InterfaceC163907lG[]{interfaceC163907lG, c148586wH, interfaceC163907lG2, interfaceC163907lG3, c148616wK, interfaceC163907lG4, interfaceC163907lG5, interfaceC163907lG6, (InterfaceC163907lG) (threadKey.A1J() ? AbstractC272018e.A05(164048) : null), C148666wP.A00, C18N.A1X(C1CO.A03(), 72343016089855410L) ? DWv.A00 : null}));
                c148306vn.A03 = new C148696wS();
                c148306vn.A09 = abstractC22421AlL.A0v;
                c148306vn.A08 = abstractC22421AlL.A0s;
                c148306vn.A07 = new C148706wT(threadKey);
                c148306vn.A02 = (C148716wU) AbstractC165617oR.A0o(this.A02);
                c148306vn.A00 = abstractC22421AlL.A01;
                return new C148726wV(c148306vn);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C149246xP c149246xP = (C149246xP) obj;
                AbstractC22421AlL abstractC22421AlL2 = (AbstractC22421AlL) this.A03;
                c149246xP.A04 = abstractC22421AlL2.A0i;
                c149246xP.A01 = abstractC22421AlL2.A04;
                EC8 ec8 = (EC8) AbstractC165607oQ.A14(this.A01);
                c147136ti = ec8;
                if (ec8 != 0) {
                    c149246xP.A06 = ec8;
                    c149246xP.A05 = (EC8) this.A00;
                    c149246xP.A03 = abstractC22421AlL2.A0K();
                    boolean z9 = abstractC22421AlL2.A1E;
                    boolValueOf = Boolean.valueOf(z9);
                    if (boolValueOf != null) {
                        c149246xP.A08 = z9;
                        c149246xP.A07 = AbstractC93744aC.A0j();
                        C113775Vj c113775Vj = (C113775Vj) this.A02;
                        ThreadKey threadKey2 = abstractC22421AlL2.A0a;
                        int iA00 = c113775Vj.A00(threadKey2, false);
                        numValueOf = Integer.valueOf(iA00);
                        if (numValueOf != null) {
                            c149246xP.A00 = iA00;
                            c149246xP.A02 = threadKey2;
                            return new C149276xS(c149246xP);
                        }
                        Preconditions.checkNotNull(numValueOf);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(boolValueOf);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c147136ti);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C147446uF c147446uF = (C147446uF) obj;
                C147136ti c147136ti2 = (C147136ti) this.A00;
                c147136ti = c147136ti2;
                if (c147136ti2 != null) {
                    c147446uF.A06 = c147136ti2;
                    AbstractC22421AlL abstractC22421AlL3 = (AbstractC22421AlL) this.A03;
                    ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                    c147446uF.A01 = abstractC22421AlL3.A04;
                    c147446uF.A02 = abstractC22421AlL3.A0K();
                    c147446uF.A03 = abstractC22421AlL3.A0i;
                    c147446uF.A04 = abstractC22421AlL3.A0m;
                    c147446uF.A05 = (EC8) this.A01;
                    boolean z10 = abstractC22421AlL3.A1E;
                    boolValueOf = Boolean.valueOf(z10);
                    if (boolValueOf != null) {
                        c147446uF.A09 = z10;
                        int iA002 = ((C113775Vj) this.A02).A00(abstractC22421AlL3.A0a, false);
                        numValueOf = Integer.valueOf(iA002);
                        if (numValueOf != null) {
                            c147446uF.A00 = iA002;
                            c147446uF.A07 = AbstractC93744aC.A0j();
                            return new C147466uH(c147446uF);
                        }
                        Preconditions.checkNotNull(numValueOf);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(boolValueOf);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c147136ti);
                throw C0RU.createAndThrow();
            case 44:
                BTN btn = (BTN) obj;
                C24750yX.A0G(btn, 0);
                Number number = (Number) btn.A00;
                Integer num5 = C0RG.A00;
                if (number == null || number.intValue() != 4443001) {
                    z2 = false;
                } else {
                    z2 = true;
                    C21199ACd c21199ACd = (C21199ACd) this.A03;
                    View view = c21199ACd.A00;
                    Context context3 = (Context) this.A00;
                    if (view != null) {
                        try {
                            C273418w.A07(c21199ACd.A02).A06(new RunnableC28861Dhy(context3, view, C273318u.A01(context3, 67082), c21199ACd));
                        } catch (IllegalArgumentException e) {
                            C18960nH.A0H("TranslateContextMessageMenuItem", ECE.A00(508), e);
                        }
                    }
                }
                C21199ACd c21199ACd2 = (C21199ACd) this.A03;
                Integer num6 = !((C4F2) C273418w.A0D(c21199ACd2.A03)).isConnected() ? C0RG.A0C : z2 ? C0RG.A01 : num5;
                boolean z11 = btn.A01;
                A2F a2f = (A2F) C273418w.A0D(c21199ACd2.A06);
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) this.A01;
                String str9 = abstractC187088rA.A08;
                if (z11) {
                    a2f.A02(str9);
                } else {
                    a2f.A03(str9, num6);
                }
                C201049gH c201049gH = (C201049gH) this.A02;
                if (z11) {
                    num5 = C0RG.A0C;
                } else if (!z2) {
                    num5 = C0RG.A0Y;
                }
                c201049gH.A00(abstractC187088rA, num5);
                return C0Es.A00;
            case 45:
                GBR.A00((EnumC28011By) this.A01, (GBR) this.A03, (String) obj, this.A00.toString(), AbstractC93754aD.A0s(this.A02));
                return C0Es.A00;
            case 46:
                C24518Bh5 c24518Bh5 = (C24518Bh5) this.A03;
                c41681s6 = ((C479229a) this.A02).A06;
                C2JG c2jg3 = (C2JG) this.A01;
                C2JG c2jg4 = (C2JG) this.A00;
                D8M d8m = (D8M) AbstractC272018e.A05(82928);
                C6HV c6hv = c24518Bh5.A03;
                C24750yX.A0G(c6hv, 1);
                ((C40974Ja4) C273418w.A0D(d8m.A00)).A01(EnumC81693qi.A1l, C2KN.A0T, C2KO.A18, C2KS.A06, c6hv, null);
                list = (List) c2jg3.A00();
                iA08 = AbstractC165627oS.A08(c2jg4) % list.size();
                AbstractC22353AkE.A1N(c2jg4, iA08 + 1);
                c57162hE = c24518Bh5.A02;
                C169037vG.A0D(c41681s6, c57162hE, (CharSequence) list.get(iA08));
                return C0Es.A00;
            case 47:
                C27090Coh c27090Coh = (C27090Coh) obj;
                C24750yX.A0G(c27090Coh, 0);
                AbstractC165617oR.A1Z((Function1) this.A02, c27090Coh.A01);
                if (!c27090Coh.A01) {
                    C93834aM c93834aM = (C93834aM) C273418w.A0D(((CU9) this.A03).A03);
                    View view2 = c27090Coh.A00;
                    if (view2 == null) {
                        C24750yX.A0O("view");
                        throw C0RU.createAndThrow();
                    }
                    AbstractC22359AkK.A17(((C41681s6) this.A00).A0C, view2, (MigColorScheme) this.A01, c93834aM, 2132019448);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C181488gO c181488gO = (C181488gO) this.A00;
                InterfaceC30123E9j interfaceC30123E9j = (InterfaceC30123E9j) this.A01;
                if (interfaceC30123E9j != null) {
                    interfaceC30123E9j.CPM(c181488gO);
                }
                return C0Es.A00;
            default:
                Intent intent = (Intent) obj;
                C24750yX.A0G(intent, 0);
                FragmentActivity fragmentActivity = (FragmentActivity) this.A00;
                if (fragmentActivity != null) {
                    C06I c06iA0q = AbstractC22359AkK.A0q();
                    C03G c03gA0x = AbstractC22352AkD.A0x();
                    AbstractC10740Re abstractC10740ReA09 = c06iA0q.A01().A09(new C27939DFm(intent, fragmentActivity, (FbUserSession) this.A01, (ThreadKey) this.A02, (C22572Anr) this.A03, c03gA0x), new C27940DFn(fragmentActivity), new C069708t());
                    c03gA0x.element = abstractC10740ReA09;
                    abstractC10740ReA09.A01(intent);
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29979E3u(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(1);
        this.f1571$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
        this.A02 = obj4;
    }
}
