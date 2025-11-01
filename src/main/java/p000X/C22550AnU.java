package p000X;

import android.content.Context;
import android.database.SQLException;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.browser.lite.tabs.viewmodel.RecentTabsDataProvider;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotEnhancedCreationService;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.avatar.avatardetail.repository.AvatarDetailConfigRepository;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.usecase.MsgrQuicksnapMarkDeletedUsecase;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponseQueryResult;
import com.facebook.presence.note.loader.NotePromptResponsesLoader;
import com.google.common.collect.ImmutableList;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreThreadMetadataSubscriptionImpl;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.aistudio.home.data.AiStudioSearchDataRepository$searchCharacters$3;
import com.meta.metaai.customization.repository.MetaAiCustomizationRepository;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AnU */
/* loaded from: classes6.dex */
public final class C22550AnU extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f962$t;
    public int A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22550AnU(Object obj, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f962$t = i;
        this.A01 = obj;
        this.A02 = str;
    }

    public static Object A00(Object obj, C22550AnU c22550AnU) {
        C0AX.A01(obj);
        return c22550AnU.A01;
    }

    public static Object A01(Object obj, C22550AnU c22550AnU) {
        C03R c03r;
        if (c22550AnU.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        B5V b5v = (B5V) A00(obj, c22550AnU);
        Bundle bundle = b5v.mArguments;
        String string = bundle != null ? bundle.getString("UgcKnowledgeItemEditFlowFragment.initial_instruction") : null;
        if (string != null) {
            String str = c22550AnU.A02;
            LithoView lithoView = b5v.A01;
            if (lithoView != null) {
                C0K4 c0k4 = b5v.A05;
                FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b5v.A04);
                AbstractC27651CzM abstractC27651CzM = b5v.A02;
                if (abstractC27651CzM == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Bundle bundle2 = b5v.mArguments;
                int i = bundle2 != null ? bundle2.getInt("UgcKnowledgeItemEditFlowFragment.index") : -1;
                C0M4 c0m4 = b5v.A03.A00;
                int iA08 = C18N.A08(AbstractC22359AkK.A0k(AbstractC22355AkG.A0R(c0m4), c0k4.getValue()), 72622365059777563L);
                Bundle bundle3 = b5v.mArguments;
                boolean z = bundle3 != null ? bundle3.getBoolean("UgcKnowledgeItemEditFlowFragment.is_advanced_settings") : false;
                Bundle bundle4 = b5v.mArguments;
                Serializable serializable = bundle4 != null ? bundle4.getSerializable("UgcKnowledgeItemEditFlowFragment.entry_point") : null;
                boolean zA1W = C18O.A1W(serializable instanceof C2ON ? serializable : null, C2ON.A0W);
                boolean zA1X = C18N.A1X(AbstractC22359AkK.A0k(AbstractC22355AkG.A0R(c0m4), c0k4.getValue()), 72341650292809128L);
                EnumC25885CIf enumC25885CIf = string.length() == 0 ? EnumC25885CIf.A02 : EnumC25885CIf.A03;
                C18P.A1I(fbUserSessionA0C, migColorSchemeA0o);
                C24802Blf c24802Blf = new C24802Blf();
                c24802Blf.A02 = fbUserSessionA0C;
                c24802Blf.A05 = migColorSchemeA0o;
                c24802Blf.A04 = abstractC27651CzM;
                c24802Blf.A00 = i;
                c24802Blf.A06 = string;
                c24802Blf.A03 = enumC25885CIf;
                c24802Blf.A01 = iA08;
                c24802Blf.A08 = z;
                c24802Blf.A07 = str;
                c24802Blf.A09 = zA1W;
                c24802Blf.A0A = zA1X;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c24802Blf);
            }
        }
        Bundle bundle5 = b5v.mArguments;
        Serializable serializable2 = bundle5 != null ? bundle5.getSerializable("UgcKnowledgeItemEditFlowFragment.initial_dialogue") : null;
        if ((serializable2 instanceof C03R) && (c03r = (C03R) serializable2) != null) {
            String str2 = c22550AnU.A02;
            LithoView lithoView2 = b5v.A01;
            if (lithoView2 != null) {
                C0K4 c0k42 = b5v.A05;
                FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c0k42);
                MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(b5v.A04);
                AbstractC27651CzM abstractC27651CzM2 = b5v.A02;
                if (abstractC27651CzM2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Bundle bundle6 = b5v.mArguments;
                int i2 = bundle6 != null ? bundle6.getInt("UgcKnowledgeItemEditFlowFragment.index") : -1;
                Bundle bundle7 = b5v.mArguments;
                boolean z2 = bundle7 != null ? bundle7.getBoolean("UgcKnowledgeItemEditFlowFragment.is_advanced_settings") : false;
                Bundle bundle8 = b5v.mArguments;
                Serializable serializable3 = bundle8 != null ? bundle8.getSerializable("UgcKnowledgeItemEditFlowFragment.entry_point") : null;
                boolean zA1W2 = C18O.A1W(serializable3 instanceof C2ON ? serializable3 : null, C2ON.A0W);
                boolean zA1X2 = C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(b5v.A03), c0k42.getValue()), 72341650292809128L);
                EnumC25885CIf enumC25885CIf2 = ((CharSequence) c03r.first).length() == 0 ? EnumC25885CIf.A02 : EnumC25885CIf.A03;
                C18P.A1I(fbUserSessionA0C2, migColorSchemeA0o2);
                C24779BlI c24779BlI = new C24779BlI();
                c24779BlI.A01 = fbUserSessionA0C2;
                c24779BlI.A04 = migColorSchemeA0o2;
                c24779BlI.A03 = abstractC27651CzM2;
                c24779BlI.A00 = i2;
                c24779BlI.A06 = c03r;
                c24779BlI.A05 = str2;
                c24779BlI.A02 = enumC25885CIf2;
                c24779BlI.A07 = z2;
                c24779BlI.A08 = zA1W2;
                c24779BlI.A09 = zA1X2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView2.A11(c24779BlI);
            }
        }
        return C0Es.A00;
    }

    public static Object A02(Object obj, C22550AnU c22550AnU) {
        C0AY c0ay = C0AY.A02;
        int i = c22550AnU.A00;
        if (i == 0) {
            AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) A00(obj, c22550AnU);
            aiBotCreationViewModel.A0S.D60(DK0.A00);
            C26186CWx c26186CWx = aiBotCreationViewModel.A08;
            Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel);
            String str = c22550AnU.A02;
            c22550AnU.A00 = 1;
            obj = c26186CWx.A01.A07(contextA00, c26186CWx.A00, str, c22550AnU);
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
        AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
        C29038Dm0 c29038Dm0 = new C29038Dm0(obj, c22550AnU.A01, null, 17);
        c22550AnU.A00 = 2;
        if (AbstractC42681u7.A00(c22550AnU, abstractC63382trA00, c29038Dm0) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    public static Object A03(Object obj, C22550AnU c22550AnU) {
        C0AY c0ay = C0AY.A02;
        int i = c22550AnU.A00;
        if (i == 0) {
            C23108AxF c23108AxF = (C23108AxF) A00(obj, c22550AnU);
            CS9 cs9 = c23108AxF.A02;
            AbstractC22353AkE.A17(c23108AxF.A00);
            c22550AnU.A00 = 1;
            obj = cs9.A01.A01(cs9.A00, c22550AnU);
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
        AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
        C29053DmF c29053DmFA01 = C29053DmF.A01(c22550AnU.A01, obj, c22550AnU.A02, null, 7);
        c22550AnU.A00 = 2;
        if (AbstractC42681u7.A00(c22550AnU, abstractC63382trA00, c29053DmFA01) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22550AnU c22550AnU) {
        Object value;
        C22456Alw c22456Alw;
        Object value2;
        BSa bSa;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Object value3;
        BSa bSa2;
        Object value4;
        String str6;
        BSQ bsq;
        List list;
        Object value5;
        Object objA0A = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22550AnU.A00;
        if (i == 0) {
            AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) A00(objA0A, c22550AnU);
            C26186CWx c26186CWx = aiBotCreationViewModel.A08;
            AbstractC22353AkE.A17(aiBotCreationViewModel.A00);
            String str7 = c22550AnU.A02;
            c22550AnU.A00 = 1;
            objA0A = c26186CWx.A01.A0A(c26186CWx.A00, str7, c22550AnU);
            if (objA0A == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                C0AX.A01(objA0A);
                return C0Es.A00;
            }
            C0AX.A01(objA0A);
        }
        BSg bSg = (BSg) objA0A;
        AiBotCreationViewModel aiBotCreationViewModel2 = (AiBotCreationViewModel) c22550AnU.A01;
        C0WC c0wc = aiBotCreationViewModel2.A0G;
        do {
            value = c0wc.getValue();
            C22456Alw c22456Alw2 = (C22456Alw) value;
            if (c22456Alw2 != null) {
                String str8 = bSg.A04;
                String str9 = bSg.A0B;
                String str10 = bSg.A0C;
                String str11 = bSg.A0A;
                String str12 = bSg.A05;
                BTM btm = new BTM(str8, str12, null);
                BTM btm2 = new BTM(str8, str12, null);
                String str13 = bSg.A0G;
                C22381Akh c22381Akh = bSg.A01;
                String str14 = bSg.A08;
                EnumC25983CMd enumC25983CMd = (EnumC25983CMd) c22381Akh.A06;
                Map map = (Map) c22381Akh.A01;
                String strA04 = AiBotCreationViewModel.A04(enumC25983CMd, map);
                if (strA04 == null) {
                    strA04 = "";
                }
                List list2 = (List) c22381Akh.A00;
                List list3 = (List) c22381Akh.A05;
                List list4 = (List) c22381Akh.A03;
                C22454Alu c22454Alu = new C22454Alu(strA04, c22381Akh.A07, list2, list3, list4, (List) c22381Akh.A02, (List) c22381Akh.A04, map, c22381Akh.A08);
                boolean z = bSg.A0P;
                boolean z2 = bSg.A0O;
                boolean z3 = bSg.A0L;
                String str15 = bSg.A06;
                String str16 = bSg.A0D;
                boolean z4 = bSg.A0K;
                boolean z5 = bSg.A0I;
                boolean z6 = bSg.A0J;
                boolean z7 = bSg.A0M;
                boolean z8 = bSg.A0N;
                BSk bSk = bSg.A00;
                boolean z9 = bSk.A00;
                boolean z10 = bSk.A02;
                boolean z11 = bSk.A01;
                BSk bSk2 = new BSk(1, z9, z10, z11);
                BSk bSk3 = new BSk(1, z9, z10, z11);
                C23960BSx c23960BSx = c22456Alw2.A09;
                C23960BSx c23960BSx2 = c22456Alw2.A08;
                C194979Hm c194979Hm = c22456Alw2.A00;
                BSa bSa3 = c22456Alw2.A07;
                AbstractC22360AkL.A1R(c194979Hm, bSa3);
                c22456Alw = new C22456Alw();
                c22456Alw.A0A = str8;
                c22456Alw.A0G = str9;
                c22456Alw.A0H = str10;
                c22456Alw.A0E = str11;
                c22456Alw.A0B = str11;
                c22456Alw.A06 = btm;
                c22456Alw.A05 = btm2;
                c22456Alw.A0F = str13;
                c22456Alw.A0J = str13;
                c22456Alw.A03 = c22381Akh;
                c22456Alw.A04 = c22454Alu;
                c22456Alw.A09 = c23960BSx;
                c22456Alw.A08 = c23960BSx2;
                c22456Alw.A00 = c194979Hm;
                c22456Alw.A07 = bSa3;
                c22456Alw.A0T = false;
                c22456Alw.A0C = str15;
                c22456Alw.A0I = str16;
                c22456Alw.A0D = str14;
                c22456Alw.A0M = z4;
                c22456Alw.A0O = z5;
                c22456Alw.A0K = z5;
                c22456Alw.A0L = z6;
                c22456Alw.A0W = z;
                c22456Alw.A0V = z;
                c22456Alw.A0U = z2;
                c22456Alw.A0N = z3;
                c22456Alw.A0Q = z7;
                c22456Alw.A0S = z7;
                c22456Alw.A0P = z8;
                c22456Alw.A0R = z8;
                c22456Alw.A02 = bSk2;
                c22456Alw.A01 = bSk3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c22456Alw = null;
            }
        } while (!c0wc.AH4(value, c22456Alw));
        C0WC c0wc2 = aiBotCreationViewModel2.A0N;
        do {
            value2 = c0wc2.getValue();
            bSa = (BSa) value2;
            str = bSg.A0B;
            str2 = bSg.A0E;
            str3 = bSg.A0F;
            str4 = bSg.A03;
            str5 = bSg.A07;
        } while (!c0wc2.AH4(value2, new BSa(str, bSa.A05, str3, str4, str5, str2, bSa.A04, bSa.A08, bSa.A02, bSa.A09)));
        C0WC c0wc3 = aiBotCreationViewModel2.A0W;
        do {
            value3 = c0wc3.getValue();
            bSa2 = (BSa) value3;
        } while (!c0wc3.AH4(value3, new BSa(str, bSa2.A05, str3, str4, str5, str2, bSa2.A04, bSa2.A08, bSa2.A02, bSa2.A09)));
        C0WC c0wc4 = aiBotCreationViewModel2.A0P;
        do {
            value4 = c0wc4.getValue();
            str6 = bSg.A0C;
            bsq = bSg.A02;
            list = bSg.A0H;
        } while (!c0wc4.AH4(value4, C23960BSx.A01(bsq, (C23960BSx) value4, str, str6, list)));
        C0WC c0wc5 = aiBotCreationViewModel2.A0X;
        do {
            value5 = c0wc5.getValue();
        } while (!c0wc5.AH4(value5, C23960BSx.A01(bsq, (C23960BSx) value5, str, str6, list)));
        c22550AnU.A00 = 2;
        AiBotCreationViewModel.A09(aiBotCreationViewModel2, str4, str2, c22550AnU, true);
        return C0Es.A00;
    }

    public static Object A05(Object obj, C22550AnU c22550AnU) {
        Object value;
        C22456Alw c22456AlwA00;
        Object value2;
        BSa bSa;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Object value3;
        BSa bSa2;
        Object value4;
        List list;
        List list2;
        List list3;
        List list4;
        ArrayList arrayListA0g;
        ArrayList arrayListA0g2;
        boolean z;
        String str6;
        Object objA0E = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22550AnU.A00;
        if (i == 0) {
            AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) A00(objA0E, c22550AnU);
            C26186CWx c26186CWx = aiBotCreationViewModel.A08;
            Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel);
            FbUserSession fbUserSession = aiBotCreationViewModel.A02;
            String str7 = c22550AnU.A02;
            c22550AnU.A00 = 1;
            objA0E = c26186CWx.A02.A0E(contextA00, fbUserSession, str7, c22550AnU);
            if (objA0E == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA0E);
        }
        C23959BSw c23959BSw = (C23959BSw) objA0E;
        AiBotCreationViewModel aiBotCreationViewModel2 = (AiBotCreationViewModel) c22550AnU.A01;
        C23896BPy c23896BPyA01 = aiBotCreationViewModel2.A07;
        if (c23896BPyA01 == null) {
            c23896BPyA01 = AbstractC27814D5p.A01();
        }
        C24750yX.A0G(c23896BPyA01, 0);
        String str8 = c23896BPyA01.A01;
        C0WC c0wc = aiBotCreationViewModel2.A0G;
        do {
            value = c0wc.getValue();
            C22456Alw c22456Alw = (C22456Alw) value;
            if (c22456Alw != null) {
                String str9 = c23959BSw.A02;
                BRM brm = (BRM) c23959BSw.A00;
                String str10 = brm.A04;
                String str11 = c23959BSw.A03;
                String str12 = brm.A02;
                BTM btm = new BTM(str9, str12, null);
                BTM btm2 = new BTM(str9, str12, null);
                String str13 = c23959BSw.A05;
                c22456AlwA00 = C22456Alw.A00(null, null, new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511), new C22454Alu((String) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511), btm, btm2, c22456Alw, str9, str9, str10, str11, str11, str13, str13, c23959BSw.A04, null, str8, -362496, 1, c23959BSw.A06, false, false, false, false, false, false);
            } else {
                c22456AlwA00 = null;
            }
        } while (!c0wc.AH4(value, c22456AlwA00));
        C0WC c0wc2 = aiBotCreationViewModel2.A0N;
        do {
            value2 = c0wc2.getValue();
            bSa = (BSa) value2;
            str = c23959BSw.A02;
            BRM brm2 = (BRM) c23959BSw.A00;
            str2 = brm2.A05;
            str3 = brm2.A08;
            str4 = brm2.A07;
            str5 = brm2.A03;
        } while (!c0wc2.AH4(value2, new BSa(str, bSa.A05, str3, str4, str5, str2, bSa.A04, bSa.A08, bSa.A02, bSa.A09)));
        C0WC c0wc3 = aiBotCreationViewModel2.A0W;
        do {
            value3 = c0wc3.getValue();
            bSa2 = (BSa) value3;
        } while (!c0wc3.AH4(value3, new BSa(str, bSa2.A05, str3, str4, str5, str2, bSa2.A04, bSa2.A08, bSa2.A02, bSa2.A09)));
        C0WC c0wc4 = aiBotCreationViewModel2.A0K;
        do {
            value4 = c0wc4.getValue();
            C22454Alu c22454Alu = (C22454Alu) value4;
            C23955BSs c23955BSs = (C23955BSs) c23959BSw.A01;
            list = (List) c23955BSs.A00;
            list2 = (List) c23955BSs.A02;
            list3 = (List) c23955BSs.A01;
            list4 = (List) c23955BSs.A03;
            arrayListA0g = AbstractC12100Xa.A0g(AbstractC12100Xa.A0e(list2, list));
            arrayListA0g2 = AbstractC12100Xa.A0g(AbstractC12100Xa.A0e(list4, list3));
            z = c22454Alu.A08;
            str6 = c22454Alu.A06;
            C24750yX.A0G(list, 1);
            AbstractC22363AkO.A1V(list2, list3, list4, arrayListA0g, arrayListA0g2);
        } while (!c0wc4.AH4(value4, new C22454Alu(str, str6, list, list2, list3, list4, arrayListA0g, arrayListA0g2, z)));
        return C0Es.A00;
    }

    public static Object A06(Object obj, C22550AnU c22550AnU) {
        Object value;
        C23960BSx c23960BSx;
        String str;
        String str2;
        String str3;
        int i = c22550AnU.A00;
        if (i == 0) {
            AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) A00(obj, c22550AnU);
            C0WC c0wc = aiBotCreationViewModel.A0P;
            do {
                value = c0wc.getValue();
                c23960BSx = (C23960BSx) value;
                str = c23960BSx.A02;
                str2 = c23960BSx.A04;
                str3 = c23960BSx.A05;
            } while (!c0wc.AH4(value, C23960BSx.A00(c23960BSx.A01, c23960BSx.A00, str, str2, str3, c23960BSx.A03, c23960BSx.A07, c23960BSx.A06, c23960BSx.A08, c23960BSx.A09, true)));
            C26748Civ c26748Civ = new C26748Civ(aiBotCreationViewModel);
            C26186CWx c26186CWx = aiBotCreationViewModel.A08;
            Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel);
            FbUserSession fbUserSession = aiBotCreationViewModel.A02;
            String str4 = c22550AnU.A02;
            c22550AnU.A00 = 1;
            AiBotEnhancedCreationService aiBotEnhancedCreationService = c26186CWx.A02;
            int iA04 = AbstractC93754aD.A04(fbUserSession, str4, 1);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("persona_version_Id", str4);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C85253y2(BEL.class, "MSGAIStudioCreationVoiceGenerationSubscription", "xfb_genai_persona_initial_creation_voice_subscribe", 580312120, 2556704222L, 2556704222L));
            LAK lak = (LAK) C1C7.A02(null, fbUserSession, 131277);
            C24750yX.A0F(c84793wtA0F);
            aiBotEnhancedCreationService.A00 = lak.A00(c84793wtA0F, null, new C28533DcN(contextA00, c26748Civ, iA04));
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    public static Object A07(Object obj, C22550AnU c22550AnU) {
        if (c22550AnU.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        NEm nEm = new NEm();
        Object obj2 = c22550AnU.A01;
        GC6 gc6 = new GC6();
        EnumC1081956b enumC1081956b = EnumC1081956b.A03;
        MHI mhi = MHI.A02;
        gc6.A01(enumC1081956b, mhi);
        MHI mhi2 = MHI.A03;
        gc6.A01(enumC1081956b, mhi2);
        ArrayList arrayListA00 = nEm.A00(obj2, gc6.A00());
        NEm nEm2 = new NEm();
        GC6 gc62 = new GC6();
        EnumC1081956b enumC1081956b2 = EnumC1081956b.A0B;
        gc62.A01(enumC1081956b2, mhi);
        gc62.A01(enumC1081956b2, mhi2);
        ArrayList arrayListA002 = nEm2.A00(obj2, gc62.A00());
        NEm nEm3 = new NEm();
        GC6 gc63 = new GC6();
        EnumC1081956b enumC1081956b3 = EnumC1081956b.A09;
        gc63.A01(enumC1081956b3, mhi);
        gc63.A01(enumC1081956b3, mhi2);
        ArrayList arrayListA003 = nEm3.A00(obj2, gc63.A00());
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.addAll(FhM.A00("Facebook", arrayListA00));
        arrayListA0t.addAll(FhM.A00("Messenger", arrayListA002));
        arrayListA0t.addAll(FhM.A00("Instagram", arrayListA003));
        return arrayListA0t;
    }

    public static Object A08(Object obj, C22550AnU c22550AnU) {
        C0AY c0ay = C0AY.A02;
        int i = c22550AnU.A00;
        if (i == 0) {
            C23108AxF c23108AxF = (C23108AxF) A00(obj, c22550AnU);
            C0WC c0wc = c23108AxF.A05;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            BRC brc = new BRC();
            brc.A02 = -1;
            brc.A01 = -1;
            brc.A00 = -1;
            brc.A03 = -1;
            brc.A05 = arrayListA0t;
            brc.A04 = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22352AkD.A1W(c0wc, null, brc);
            DAI dai = DAI.A00;
            Integer num = C0RG.A00;
            C0WC c0wc2 = c23108AxF.A08;
            C03R c03rA03 = dai.A03((EnumC25998CMs) c0wc2.getValue(), num);
            String strA02 = ((EnumC25998CMs) c0wc2.getValue()).A02();
            CS9 cs9 = c23108AxF.A02;
            AbstractC22353AkE.A17(c23108AxF.A00);
            String str = c22550AnU.A02;
            int iA04 = AbstractC22357AkI.A04(c03rA03);
            int iA042 = AbstractC22356AkH.A04(c03rA03);
            c22550AnU.A00 = 1;
            obj = cs9.A01.A00(cs9.A00, str, strA02, c22550AnU, iA04, iA042);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        ((C23108AxF) c22550AnU.A01).A05.D60(obj);
        return C0Es.A00;
    }

    public static Object A09(Object obj, C22550AnU c22550AnU) {
        C0AY c0ay = C0AY.A02;
        int i = c22550AnU.A00;
        if (i == 0) {
            C23108AxF c23108AxF = (C23108AxF) A00(obj, c22550AnU);
            C0WC c0wc = c23108AxF.A06;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            BRC brc = new BRC();
            brc.A02 = -1;
            brc.A01 = -1;
            brc.A00 = -1;
            brc.A03 = -1;
            brc.A05 = arrayListA0t;
            brc.A04 = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22352AkD.A1W(c0wc, null, brc);
            DAI dai = DAI.A00;
            Integer num = C0RG.A01;
            C0WC c0wc2 = c23108AxF.A08;
            C03R c03rA03 = dai.A03((EnumC25998CMs) c0wc2.getValue(), num);
            String strA02 = ((EnumC25998CMs) c0wc2.getValue()).A02();
            CS9 cs9 = c23108AxF.A02;
            AbstractC22353AkE.A17(c23108AxF.A00);
            String str = c22550AnU.A02;
            int iA04 = AbstractC22357AkI.A04(c03rA03);
            int iA042 = AbstractC22356AkH.A04(c03rA03);
            c22550AnU.A00 = 1;
            obj = cs9.A01.A00(cs9.A00, str, strA02, c22550AnU, iA04, iA042);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        ((C23108AxF) c22550AnU.A01).A06.D60(obj);
        return C0Es.A00;
    }

    public static Object A0A(Object obj, C22550AnU c22550AnU) {
        Object value;
        CMG cmg;
        EnumC25995CMp enumC25995CMp;
        String str;
        String str2;
        boolean z;
        String str3;
        C0AY c0ay = C0AY.A02;
        int i = c22550AnU.A00;
        if (i == 0) {
            AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) C273418w.A0D(((C23143Axu) A00(obj, c22550AnU)).A05);
            String str4 = c22550AnU.A02;
            c22550AnU.A00 = 1;
            AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = aiBotImmersiveRepository.A05;
            C24750yX.A0C(FbInjector.A02);
            obj = aiBotImmersivePreviewFetchService.A0C(aiBotImmersiveRepository.A00, str4, c22550AnU);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        C23956BSt c23956BSt = (C23956BSt) obj;
        C0WC c0wc = ((C23143Axu) c22550AnU.A01).A0E;
        do {
            value = c0wc.getValue();
            cmg = (CMG) c23956BSt.A01;
            enumC25995CMp = (EnumC25995CMp) c23956BSt.A00;
            str = c23956BSt.A03;
            str2 = c23956BSt.A02;
            z = c23956BSt.A05;
            str3 = c23956BSt.A04;
            C24750yX.A0G(cmg, 0);
        } while (!c0wc.AH4(value, new C23956BSt(enumC25995CMp, cmg, str, str2, str3, 2, z)));
        return C0Es.A00;
    }

    public static Object A0B(Object obj, C22550AnU c22550AnU) {
        Object value;
        C0AY c0ay = C0AY.A02;
        int i = c22550AnU.A00;
        if (i == 0) {
            AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) A00(obj, c22550AnU);
            C26186CWx c26186CWx = aiBotCreationViewModel.A08;
            AbstractC22353AkE.A17(aiBotCreationViewModel.A00);
            String str = c22550AnU.A02;
            c22550AnU.A00 = 1;
            obj = c26186CWx.A02.A0G(c26186CWx.A00, str, c22550AnU);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        C23896BPy c23896BPy = (C23896BPy) obj;
        AiBotCreationViewModel aiBotCreationViewModel2 = (AiBotCreationViewModel) c22550AnU.A01;
        aiBotCreationViewModel2.A07 = c23896BPy;
        C0WC c0wc = aiBotCreationViewModel2.A0Y;
        do {
            value = c0wc.getValue();
            AbstractC22352AkD.A1P(value);
        } while (!c0wc.AH4(value, AbstractC22352AkD.A0k(c23896BPy != null ? c23896BPy.A00 : 0)));
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:1051:0x0828, code lost:
    
        if (r0 == r2) goto L1052;
     */
    /* JADX WARN: Code restructure failed: missing block: B:904:0x040e, code lost:
    
        if (r2 == r1) goto L905;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1056:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:905:0x0410 A[PHI: r1
      0x0410: PHI (r1v91 java.lang.Object) = (r1v73 java.lang.Object), (r1v83 java.lang.Object), (r1v90 java.lang.Object), (r1v99 java.lang.Object) binds: [B:904:0x040e, B:899:0x03f1, B:888:0x03ba, B:879:0x0389] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:949:0x04eb A[RETURN] */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v102, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v29, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r2v31, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r2v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v22, types: [X.Awk] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0C(Object obj, C22550AnU c22550AnU, int i) throws Exception {
        Number number;
        ?? A1R;
        String str;
        Integer num;
        ?? A1S;
        ECS ecs;
        Object objEmit;
        C0AY c0ay;
        Object objRepeatOnLifecycle;
        Object objA01;
        Object obj2;
        int i2;
        InterfaceC17500kW interfaceC17500kWA00;
        int i3;
        C24536BhN c24536BhN;
        boolean z;
        InterfaceC89604Fx interfaceC89604FxACR;
        C27511CwS c27511CwS;
        Object c36912HfM;
        Function2 c43336Kdd;
        Object objA00 = obj;
        try {
            switch (i) {
                case 23:
                    if (c22550AnU.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C4AO c4ao = ((C27266Cre) A00(objA00, c22550AnU)).A00.A00(C18M.A00(1708), C24750yX.A07("profile_close_up"), C24750yX.A07(c22550AnU.A02)).A01;
                    C24750yX.A0C(c4ao);
                    return C27266Cre.A00(c4ao, 10000L);
                case 24:
                    if (c22550AnU.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    Long lA0g = AbstractC18180ln.A0g(c22550AnU.A02);
                    if (lA0g != null) {
                        long jLongValue = lA0g.longValue();
                        LAD lad = ((C27266Cre) c22550AnU.A01).A00;
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = lad.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                        AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new Ns6(0, jLongValue, lad, mailboxFutureImplA042, mailboxFutureImplA04), false);
                        C4AO c4ao2 = new C5Qk(mailboxFutureImplA04, mailboxFutureImplA042).A01;
                        C24750yX.A0C(c4ao2);
                        C27266Cre.A00(c4ao2, 10000L);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(lad, 0);
                        MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                        C18P.A1A(mailboxFutureImplA043, interfaceExecutorC879147rA0P, new LBQ(0, jLongValue, lad, mailboxFutureImplA043), false);
                        MailboxNullable mailboxNullable = (MailboxNullable) C27266Cre.A00(mailboxFutureImplA043, 1000L);
                        if (mailboxNullable != null && (ecs = (ECS) mailboxNullable.value) != null) {
                            C066307b c066307bA14 = AbstractC22359AkK.A14(ecs);
                            A1R = AnonymousClass177.A1R(c066307bA14);
                            Iterator it = c066307bA14.iterator();
                            while (it.hasNext()) {
                                int iA03 = AbstractC22352AkD.A03(it);
                                String strA16 = AbstractC93734aB.A16(ecs, iA03, 0);
                                C24750yX.A0C(strA16);
                                A1R.add(new BT1(strA16, AbstractC22357AkI.A0n(ecs, iA03), 3));
                            }
                        }
                    }
                    return C17700kr.A00;
                case 25:
                    if (c22550AnU.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    LAD lad2 = ((C27266Cre) A00(objA00, c22550AnU)).A00;
                    String str2 = c22550AnU.A02;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = lad2.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA044 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                    C18P.A1A(mailboxFutureImplA044, interfaceExecutorC879147rARm2, new L7O(lad2, mailboxFutureImplA044, str2, 0), false);
                    MailboxNullable mailboxNullable2 = (MailboxNullable) C27266Cre.A00(mailboxFutureImplA044, 1000L);
                    if (mailboxNullable2 == null) {
                        return null;
                    }
                    ECS ecs2 = (ECS) mailboxNullable2.value;
                    if (ecs2 != null) {
                        C066307b c066307bA142 = AbstractC22359AkK.A14(ecs2);
                        A1S = AnonymousClass177.A1S(c066307bA142);
                        Iterator it2 = c066307bA142.iterator();
                        while (it2.hasNext()) {
                            int iA032 = AbstractC22352AkD.A03(it2);
                            String strA162 = AbstractC93734aB.A16(ecs2, iA032, 0);
                            C24750yX.A0C(strA162);
                            String strA0n = AbstractC22357AkI.A0n(ecs2, iA032);
                            C24750yX.A0C(strA0n);
                            String strA0o = AbstractC22357AkI.A0o(ecs2, iA032);
                            C24750yX.A0C(strA0o);
                            String strA0p = AbstractC22357AkI.A0p(ecs2, iA032);
                            C24750yX.A0C(strA0p);
                            String strA0q = AbstractC22357AkI.A0q(ecs2, iA032);
                            Long nullableLong = ecs2.mResultSet.getNullableLong(iA032, 5);
                            String strA0s = AbstractC22357AkI.A0s(ecs2, iA032);
                            C24750yX.A0C(strA0s);
                            String strA0t = AbstractC22357AkI.A0t(ecs2, iA032);
                            C24750yX.A0C(strA0t);
                            String strA0u = AbstractC22357AkI.A0u(ecs2, iA032);
                            Long nullableLong2 = ecs2.mResultSet.getNullableLong(iA032, 9);
                            String strA163 = AbstractC93734aB.A16(ecs2, iA032, 10);
                            String strA0w = AbstractC22357AkI.A0w(ecs2, iA032);
                            C23898BQb c23898BQb = new C23898BQb();
                            c23898BQb.A08 = strA162;
                            c23898BQb.A07 = strA0n;
                            c23898BQb.A06 = strA0o;
                            c23898BQb.A05 = strA0p;
                            c23898BQb.A04 = strA0q;
                            c23898BQb.A00 = nullableLong;
                            c23898BQb.A0B = strA0s;
                            c23898BQb.A0A = strA0t;
                            c23898BQb.A09 = strA0u;
                            c23898BQb.A01 = nullableLong2;
                            c23898BQb.A02 = strA163;
                            c23898BQb.A03 = strA0w;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            A1S.add(c23898BQb);
                        }
                    } else {
                        A1S = C17700kr.A00;
                    }
                    return AbstractC12100Xa.A0V(A1S);
                case 26:
                    if (c22550AnU.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    new C27851D9w().A04((Context) c22550AnU.A01, c22550AnU.A02);
                    return C0Es.A00;
                case 27:
                    C0AY c0ay2 = C0AY.A02;
                    int i4 = c22550AnU.A00;
                    boolean z2 = true;
                    if (i4 == 0) {
                        CBS cbsA00 = CuckooApiManager.A00((CuckooApiManager) A00(objA00, c22550AnU));
                        String str3 = c22550AnU.A02;
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = cbsA00.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA045 = AbstractC62092re.A04(interfaceExecutorC879147rARm3);
                        MailboxFutureImpl mailboxFutureImplA046 = AbstractC62092re.A04(interfaceExecutorC879147rARm3);
                        AbstractC22360AkL.A1J(mailboxFutureImplA045, mailboxFutureImplA046, interfaceExecutorC879147rARm3, new Ns8(cbsA00, mailboxFutureImplA046, mailboxFutureImplA045, str3, 3), false);
                        C4AO c4ao3 = new C5Qk(mailboxFutureImplA045, mailboxFutureImplA046).A01;
                        C24750yX.A0C(c4ao3);
                        c22550AnU.A00 = 1;
                        objA00 = C2C2.A00(c4ao3, c22550AnU);
                        if (objA00 == c0ay2) {
                            return c0ay2;
                        }
                    } else {
                        if (i4 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                    }
                    C5RU c5ru = (C5RU) objA00;
                    if (c5ru.A00 == 0) {
                        num = null;
                        str = null;
                    } else {
                        z2 = false;
                        str = c5ru.A02;
                        num = c5ru.A01;
                    }
                    return new BTL(num, str, 3, z2);
                case 28:
                    if (c22550AnU.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C27562Cxb c27562Cxb = (C27562Cxb) A00(objA00, c22550AnU);
                    AbstractC22356AkH.A0T(c27562Cxb.A08).A08("PIN_CODE_RESTORE_SUBMIT");
                    AbstractC22356AkH.A0T(c27562Cxb.A08).A08("PIN_CODE_LOGIN_API_START");
                    C27991DHn.A00(TUy.A03((TUy) C273418w.A0D(c27562Cxb.A0F), c27562Cxb.A02, c22550AnU.A02, AbstractC22361AkM.A0s(c27562Cxb.A0D)), c27562Cxb, 5);
                    return C0Es.A00;
                case 29:
                    C0AY c0ay3 = C0AY.A02;
                    int i5 = c22550AnU.A00;
                    if (i5 == 0) {
                        C21y c21y = (C21y) A00(objA00, c22550AnU);
                        C0WC c0wc = c21y.A0H;
                        AnonymousClass221 anonymousClass221 = AnonymousClass221.A04;
                        AnonymousClass221 anonymousClass2212 = AnonymousClass221.A05;
                        C0VW c0vw = (C0VW) c0wc;
                        if (C0VW.A00(anonymousClass221, anonymousClass2212, c0vw) || C0VW.A00(AnonymousClass221.A03, anonymousClass2212, c0vw) || C0VW.A00(AnonymousClass221.A02, anonymousClass2212, c0vw)) {
                            Set set = c21y.A0C;
                            String str4 = c22550AnU.A02;
                            boolean zContains = set.contains(str4);
                            boolean zA1V = C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(c21y.A07), 2342158735831410745L);
                            C21y.A00(c21y).A00(c21y.A01, false);
                            C22I c22iA0G = AbstractC22358AkJ.A0M(c21y.A06).A0G(str4, zContains, zA1V, false);
                            c22550AnU.A00 = 1;
                            objA00 = CompletableFutureExtensionsKt.A00(c22iA0G, c22550AnU);
                            if (objA00 == c0ay3) {
                                return c0ay3;
                            }
                        }
                        return C0Es.A00;
                    }
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    C21y.A02((CP8) objA00, (C21y) c22550AnU.A01);
                    return C0Es.A00;
                case 30:
                default:
                    A1R = C0AY.A02;
                    int i6 = c22550AnU.A00;
                    if (i6 != 0) {
                        if (i6 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    C37461Hr6 c37461Hr6 = (C37461Hr6) A00(objA00, c22550AnU);
                    String str5 = c22550AnU.A02;
                    C41974Jss c41974Jss = (C41974Jss) ((C41904JrQ) c37461Hr6.A00.A04.getValue()).A02.get("RECENTS_SECTION_ID");
                    if (C24750yX.areEqual(c41974Jss != null ? c41974Jss.A04 : null, "RECENTS_SECTION_ID") && !c41974Jss.A06.isEmpty()) {
                        z = false;
                        if (str5.length() > 0) {
                        }
                        C27550CxI c27550CxI = c37461Hr6.A01;
                        if (!z) {
                            c22550AnU.A00 = 1;
                            if (str5 == null || str5.length() == 0) {
                                ((C40907JXk) c27550CxI.A02.getValue()).A00(921185940, "fetch_search_global_null_state_start");
                                C0WC c0wc2 = c27550CxI.A06;
                                while (!c0wc2.AH4(c0wc2.getValue(), new C41909JrY(EnumC39956Ixd.A04, null, "", null, null, U5H.A01, false))) {
                                }
                                try {
                                    Object objInvoke = C27659CzU.class.getMethod("create", null).invoke(null, null);
                                    C24750yX.A0K(objInvoke, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioSearchNullStateQuery.BuilderForFirst");
                                    C28019DIq c28019DIq = (C28019DIq) objInvoke;
                                    AbstractC22357AkI.A1B(c28019DIq.A01, C18P.A0A(c27550CxI.A05));
                                    interfaceC89604FxACR = c28019DIq.ACR();
                                    interfaceC89604FxACR.setFreshCacheAgeMs(AbstractC22358AkJ.A0C(c27550CxI.A03));
                                    interfaceC89604FxACR.setMaxToleratedCacheAgeMs(AbstractC22358AkJ.A0C(c27550CxI.A04));
                                    interfaceC89604FxACR.setRequestPurpose(2);
                                    c27511CwS = c27550CxI.A01;
                                    c27511CwS.A00();
                                    c36912HfM = new C36912HfM(c27550CxI, interfaceC89604FxACR, null, 5);
                                } catch (Exception e) {
                                    if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                                        throw AnonymousClass001.A0U(e);
                                    }
                                    throw e;
                                }
                            } else {
                                ((C40907JXk) c27550CxI.A02.getValue()).A00(921185940, "fetch_search_characters_start");
                                C0WC c0wc3 = c27550CxI.A06;
                                while (!c0wc3.AH4(c0wc3.getValue(), new C41909JrY(EnumC39956Ixd.A04, null, str5, null, null, U5H.A01, false))) {
                                }
                                try {
                                    Object objInvoke2 = C27660CzV.class.getMethod("create", null).invoke(null, null);
                                    C24750yX.A0K(objInvoke2, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioSearchQuery.BuilderForSearchQuery");
                                    C28020DIr c28020DIr = (C28020DIr) objInvoke2;
                                    GraphQlQueryParamSet graphQlQueryParamSet = c28020DIr.A01;
                                    graphQlQueryParamSet.A06("search_query", str5);
                                    graphQlQueryParamSet.A05("search_count", Integer.valueOf(C18P.A0A(c27550CxI.A05)));
                                    interfaceC89604FxACR = c28020DIr.ACR();
                                    interfaceC89604FxACR.setFreshCacheAgeMs(AbstractC22358AkJ.A0C(c27550CxI.A03));
                                    interfaceC89604FxACR.setMaxToleratedCacheAgeMs(AbstractC22358AkJ.A0C(c27550CxI.A04));
                                    interfaceC89604FxACR.setRequestPurpose(2);
                                    c27511CwS = c27550CxI.A01;
                                    c27511CwS.A00();
                                    c36912HfM = new AiStudioSearchDataRepository$searchCharacters$3(interfaceC89604FxACR, c27550CxI, str5, null, null);
                                } catch (Exception e2) {
                                    if ((e2 instanceof ClassNotFoundException) || (e2 instanceof IllegalAccessException) || (e2 instanceof InstantiationException) || (e2 instanceof InvocationTargetException) || (e2 instanceof NoSuchMethodException)) {
                                        throw AnonymousClass001.A0U(e2);
                                    }
                                    throw e2;
                                }
                            }
                            CQ9 cq9 = c27511CwS.A00;
                            if (C24750yX.areEqual(cq9, C25862CHi.A00)) {
                                c43336Kdd = new C29049DmB((Object) interfaceC89604FxACR, (InterfaceC09350Kg) null, (Object) c27511CwS, (Object) new C29011Dl1(c36912HfM, null, 6), 37);
                            } else {
                                if (!C24750yX.areEqual(cq9, C25861CHh.A00)) {
                                    throw C18N.A16();
                                }
                                c43336Kdd = new C43336Kdd(new C29011Dl1(c36912HfM, null, 6), c27511CwS, interfaceC89604FxACR, (InterfaceC09350Kg) null, 10);
                            }
                            objEmit = AbstractC42831uN.A00(c22550AnU, c43336Kdd);
                            if (objEmit != A1R) {
                                objEmit = C0Es.A00;
                            }
                            if (objEmit != A1R) {
                                objEmit = C0Es.A00;
                                break;
                            }
                        } else {
                            c27550CxI.A00();
                            return C0Es.A00;
                        }
                    }
                    z = true;
                    C27550CxI c27550CxI2 = c37461Hr6.A01;
                    if (!z) {
                    }
                    break;
                case 31:
                    objA01 = C0AY.A02;
                    int i7 = c22550AnU.A00;
                    if (i7 == 0) {
                        Object objA002 = A00(objA00, c22550AnU);
                        c22550AnU.A00 = 1;
                        Object objA003 = AbstractC42681u7.A00(c22550AnU, AbstractC22353AkE.A14(), new C22494AmY(objA002, null, 28));
                        if (objA003 != objA01) {
                            objA003 = C0Es.A00;
                            break;
                        }
                    } else {
                        if (i7 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                    }
                    N26 n26 = ((CV4) c22550AnU.A01).A05;
                    if (n26 != null) {
                        return n26.A00(c22550AnU.A02);
                    }
                    return null;
                case 32:
                    c0ay = C0AY.A02;
                    int i8 = c22550AnU.A00;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    C26935Cly c26935Cly = (C26935Cly) C273418w.A0D(((C26936Clz) A00(objA00, c22550AnU)).A00);
                    String str6 = c22550AnU.A02;
                    c22550AnU.A00 = 1;
                    objRepeatOnLifecycle = c26935Cly.A00.emit(str6, c22550AnU);
                    if (objRepeatOnLifecycle != c0ay) {
                        objRepeatOnLifecycle = C0Es.A00;
                    }
                    if (objRepeatOnLifecycle == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    C0AY c0ay4 = C0AY.A02;
                    int i9 = c22550AnU.A00;
                    if (i9 == 0) {
                        C0AX.A01(objA00);
                        String str7 = c22550AnU.A02;
                        boolean zA1T = AnonymousClass001.A1T(AbstractC18180ln.A0g(str7));
                        CBG cbg = ((C23153Ay5) c22550AnU.A01).A02;
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm4 = cbg.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA047 = AbstractC62092re.A04(interfaceExecutorC879147rARm4);
                        C18P.A1A(mailboxFutureImplA047, interfaceExecutorC879147rARm4, new C35649Gwy(cbg, mailboxFutureImplA047, str7, 2, zA1T), false);
                        c22550AnU.A00 = 1;
                        objA00 = C2C2.A00(mailboxFutureImplA047, c22550AnU);
                        if (objA00 == c0ay4) {
                            return c0ay4;
                        }
                    } else {
                        if (i9 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                    }
                    return ((MailboxNullable) objA00).value;
                case 34:
                    c0ay = C0AY.A02;
                    int i10 = c22550AnU.A00;
                    i2 = 1;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    ?? r6 = (C23079Awk) A00(objA00, c22550AnU);
                    C4MP c4mp = (C4MP) C273418w.A0D(r6.A02);
                    FbUserSession fbUserSession = r6.A00;
                    AbstractC272018e.A0F(c4mp);
                    try {
                        C24750yX.A0G(fbUserSession, 1);
                        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 82736);
                        AbstractC272018e.A0D();
                        String str8 = c22550AnU.A02;
                        C24750yX.A0G(str8, 0);
                        C27340Csz c27340Csz = (C27340Csz) C273418w.A0D(c273418wA02);
                        C27242CrG c27242CrG = (C27242CrG) C273418w.A0D(c27340Csz.A04);
                        FbUserSession fbUserSession2 = c27340Csz.A00;
                        Context contextA0D = C18N.A0D();
                        C24750yX.A0G(fbUserSession2, 1);
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        graphQlQueryParamSetA0U.A06("archiveId", str8);
                        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23727BJk.class, null, "FBQuicksnapSingleArchiveQuery", null, "fbandroid", null, 755788807, 0, 1686612009L, 1686612009L, false, true));
                        C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(c27242CrG.A01);
                        String strA0i = C18P.A0i();
                        C24750yX.A0F(c84793wtA0F);
                        interfaceC17500kWA00 = C22440Alf.A00(new C22556Anb(c27340Csz, null, 1), C22372AkY.A00(C22440Alf.A00(c27242CrG, c27573CxrA0X.A01(contextA0D, fbUserSession2, c84793wtA0F, strA0i), 24), 14), 16);
                        i3 = 2;
                        c24536BhN = r6;
                        C22418AlI c22418AlI = new C22418AlI(c24536BhN, i3);
                        c22550AnU.A00 = i2;
                        objRepeatOnLifecycle = interfaceC17500kWA00.collect(c22418AlI, c22550AnU);
                        if (objRepeatOnLifecycle == c0ay) {
                        }
                        return C0Es.A00;
                    } catch (Throwable th) {
                        AbstractC272018e.A0D();
                        throw th;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    c0ay = C0AY.A02;
                    int i11 = c22550AnU.A00;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    C23079Awk c23079Awk = (C23079Awk) A00(objA00, c22550AnU);
                    MsgrQuicksnapMarkDeletedUsecase msgrQuicksnapMarkDeletedUsecaseA0t = ((HTL) C273418w.A0D(c23079Awk.A03)).A0t(c23079Awk.A00);
                    List listA07 = C24750yX.A07(c22550AnU.A02);
                    c22550AnU.A00 = 1;
                    objRepeatOnLifecycle = msgrQuicksnapMarkDeletedUsecaseA0t.A00(listA07, c22550AnU);
                    if (objRepeatOnLifecycle == c0ay) {
                    }
                    return C0Es.A00;
                case 36:
                    c0ay = C0AY.A02;
                    int i12 = c22550AnU.A00;
                    i2 = 1;
                    if (i12 != 0) {
                        if (i12 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    C24536BhN c24536BhN2 = (C24536BhN) A00(objA00, c22550AnU);
                    C27166Cpx c27166Cpx = (C27166Cpx) c24536BhN2.A03.getValue();
                    String str9 = c22550AnU.A02;
                    C24750yX.A0G(str9, 0);
                    interfaceC17500kWA00 = ((CX5) C273418w.A0D(c27166Cpx.A00)).A00(C17700kr.A00, C24750yX.A07(str9));
                    i3 = 10;
                    c24536BhN = c24536BhN2;
                    C22418AlI c22418AlI2 = new C22418AlI(c24536BhN, i3);
                    c22550AnU.A00 = i2;
                    objRepeatOnLifecycle = interfaceC17500kWA00.collect(c22418AlI2, c22550AnU);
                    if (objRepeatOnLifecycle == c0ay) {
                    }
                    return C0Es.A00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    A1R = objA00;
                    int i13 = c22550AnU.A00;
                    if (i13 == 0) {
                        C35409GrZ c35409GrZ = (C35409GrZ) A00(objA00, c22550AnU);
                        C273418w.A0G(c35409GrZ.A02);
                        C24750yX.A0F(c22550AnU.A02);
                        C273418w.A0G(c35409GrZ.A03);
                        c22550AnU.A00 = 1;
                        A1R = 0;
                    } else {
                        if (i13 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                    }
                    if (A1R == 0) {
                        String str10 = c22550AnU.A02;
                        C24750yX.A0F(str10);
                        return ThreadKey.A0O(Long.parseLong(str10), Long.parseLong(((C35409GrZ) c22550AnU.A01).A04));
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    obj2 = objA00;
                    C0AY c0ay5 = C0AY.A02;
                    int i14 = c22550AnU.A00;
                    if (i14 != 0) {
                        if (i14 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return obj2;
                    }
                    C0AX.A01(objA00);
                    C32671FVa c32671FVa = ((C32826Fct) c22550AnU.A01).A0C;
                    String strA0M = AbstractC10760Rg.A0M(c22550AnU.A02, '*');
                    c22550AnU.A00 = 1;
                    objA01 = DBUtil__DBUtil_androidKt.A01(c32671FVa.A01, c22550AnU, new C44820L7b(strA0M, 11), true, false);
                    return objA01 == c0ay5 ? c0ay5 : objA01;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    obj2 = objA00;
                    C0AY c0ay6 = C0AY.A02;
                    int i15 = c22550AnU.A00;
                    if (i15 != 0) {
                        if (i15 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return obj2;
                    }
                    C0AX.A01(objA00);
                    FY1 fy1 = ((C32826Fct) c22550AnU.A01).A0E;
                    String strA0M2 = AbstractC10760Rg.A0M(c22550AnU.A02, '*');
                    c22550AnU.A00 = 1;
                    objA01 = DBUtil__DBUtil_androidKt.A01(fy1.A01, c22550AnU, new C50237OHx(strA0M2, fy1, 1), true, false);
                    if (objA01 == c0ay6) {
                        return c0ay6;
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    obj2 = objA00;
                    C0AY c0ay7 = C0AY.A02;
                    int i16 = c22550AnU.A00;
                    if (i16 != 0) {
                        if (i16 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return obj2;
                    }
                    C0AX.A01(objA00);
                    C32671FVa c32671FVa2 = ((C32826Fct) c22550AnU.A01).A0C;
                    String strA0M3 = AbstractC10760Rg.A0M(c22550AnU.A02, '%');
                    c22550AnU.A00 = 1;
                    objA01 = DBUtil__DBUtil_androidKt.A01(c32671FVa2.A01, c22550AnU, new C44820L7b(strA0M3, 10), true, false);
                    if (objA01 == c0ay7) {
                        return c0ay7;
                    }
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    if (c22550AnU.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    try {
                        return ((N26) c22550AnU.A01).A00(c22550AnU.A02);
                    } catch (Exception unused) {
                        return null;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    C0AY c0ay8 = C0AY.A02;
                    int i17 = c22550AnU.A00;
                    if (i17 == 0) {
                        B4U b4u = (B4U) A00(objA00, c22550AnU);
                        NotePromptResponsesLoader notePromptResponsesLoader = b4u.A03;
                        if (notePromptResponsesLoader == null) {
                            C24750yX.A0O("notePromptResponsesLoader");
                            throw C0RU.createAndThrow();
                        }
                        NotePrompt notePrompt = b4u.A01;
                        if (notePrompt == null) {
                            C24750yX.A0O("notePrompt");
                            throw C0RU.createAndThrow();
                        }
                        String str11 = c22550AnU.A02;
                        c22550AnU.A00 = 1;
                        objA00 = notePromptResponsesLoader.A00(notePrompt, str11, c22550AnU);
                        if (objA00 == c0ay8) {
                            return c0ay8;
                        }
                    } else {
                        if (i17 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                    }
                    NotePromptResponseQueryResult notePromptResponseQueryResult = (NotePromptResponseQueryResult) objA00;
                    if (notePromptResponseQueryResult != null) {
                        List list = notePromptResponseQueryResult.A01;
                        if (list != null) {
                            ((B4U) c22550AnU.A01).A0C.addAll(list);
                        }
                        B4U b4u2 = (B4U) c22550AnU.A01;
                        b4u2.A02 = notePromptResponseQueryResult.A00;
                        B4U.A01(b4u2);
                    }
                    return C0Es.A00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    c0ay = C0AY.A02;
                    int i18 = c22550AnU.A00;
                    if (i18 != 0) {
                        if (i18 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    Fragment fragment = (Fragment) A00(objA00, c22550AnU);
                    Lifecycle.State state = Lifecycle.State.CREATED;
                    C29053DmF c29053DmF = new C29053DmF(fragment, c22550AnU.A02, null, 41);
                    c22550AnU.A00 = 1;
                    objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29053DmF, c22550AnU);
                    if (objRepeatOnLifecycle == c0ay) {
                    }
                    return C0Es.A00;
                case 44:
                    if (c22550AnU.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C26125CSw c26125CSw = (C26125CSw) A00(objA00, c22550AnU);
                    String str12 = c22550AnU.A02;
                    C27187CqI c27187CqI = null;
                    if (((AbstractC89994Hs) c26125CSw.A01.getValue()).hasKey(str12)) {
                        InputStream inputStream = ((AbstractC89994Hs) c26125CSw.A01.getValue()).read(str12);
                        try {
                            C37991kY c37991kYA00 = C37991kY.A00();
                            C2L6 c2l6 = (C2L6) c37991kYA00.A0P(inputStream, C2L6.class);
                            AbstractC38141kx abstractC38141kxA0G = c2l6.A0G("bloksVersionId");
                            if (abstractC38141kxA0G == null) {
                                throw AnonymousClass001.A0L("Missing bloksVersionId");
                            }
                            String strA0K = abstractC38141kxA0G.A0K();
                            AbstractC38141kx abstractC38141kxA0G2 = c2l6.A0G("promotions");
                            C24750yX.A0K(abstractC38141kxA0G2, AbstractC93724aA.A00(189));
                            ImmutableList immutableListA05 = AbstractC88604Ay.A01((C77173i9) abstractC38141kxA0G2).A03(new C28510Dc0((Function1) new C22477AmH(9, c26125CSw, c37991kYA00), 16)).A05();
                            C24750yX.A0F(immutableListA05);
                            c27187CqI = new C27187CqI(immutableListA05, strA0K);
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                C0GM.A00(inputStream, th2);
                                throw th3;
                            }
                        }
                    }
                    C24750yX.A0G(str12, 0);
                    String strA0Z = AbstractC10760Rg.A0Z(str12, "/lastFetchTime");
                    C2SU c2su = ((C52232Tc) c26125CSw.A01.getValue()).A00;
                    C24750yX.A0G(strA0Z, 0);
                    Object objAWN = c2su.A00.AWN(strA0Z, "metadata");
                    return new BSM((!(objAWN instanceof Long) || (number = (Number) objAWN) == null) ? 0L : number.longValue(), c27187CqI, 3);
                case 45:
                    C0AY c0ay9 = C0AY.A02;
                    int i19 = c22550AnU.A00;
                    if (i19 != 0) {
                        if (i19 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return obj;
                    }
                    MailboxFeature mailboxFeature = (MailboxFeature) A00(objA00, c22550AnU);
                    String str13 = c22550AnU.A02;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm5 = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA048 = AbstractC62092re.A04(interfaceExecutorC879147rARm5);
                    C18P.A1A(mailboxFutureImplA048, interfaceExecutorC879147rARm5, new L7O(mailboxFeature, mailboxFutureImplA048, str13, 10), false);
                    c22550AnU.A00 = 1;
                    A1R = C2C2.A00(mailboxFutureImplA048, c22550AnU);
                    return A1R == c0ay9 ? c0ay9 : A1R;
                case 46:
                    A1R = C0AY.A02;
                    int i20 = c22550AnU.A00;
                    if (i20 == 0) {
                        NOC noc = ((MDCoreAuthoritativeStoreV1Impl) A00(objA00, c22550AnU)).A02;
                        String str14 = c22550AnU.A02;
                        c22550AnU.A00 = 1;
                        objEmit = DBUtil__DBUtil_androidKt.A01(noc.A0B, c22550AnU, new C44820L7b(str14, 15), false, true);
                        break;
                    } else {
                        if (i20 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                case 47:
                    if (c22550AnU.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    MDCoreThreadMetadataSubscriptionImpl mDCoreThreadMetadataSubscriptionImpl = (MDCoreThreadMetadataSubscriptionImpl) A00(objA00, c22550AnU);
                    C24750yX.A0I("MDCoreThreadMetadataSubscriptionImpl", "on didUpdateThreadFromDeltaCallback job running");
                    Object objA012 = mDCoreThreadMetadataSubscriptionImpl.A05.A01(c22550AnU.A02);
                    if (objA012 != null) {
                        mDCoreThreadMetadataSubscriptionImpl.A02.A00(objA012);
                    }
                    return C0Es.A00;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    A1R = C0AY.A02;
                    int i21 = c22550AnU.A00;
                    if (i21 == 0) {
                        InterfaceC12030Wt interfaceC12030Wt = ((C37464HrD) A00(objA00, c22550AnU)).A07;
                        C39445Ip9 c39445Ip9 = new C39445Ip9(c22550AnU.A02);
                        c22550AnU.A00 = 1;
                        objEmit = interfaceC12030Wt.emit(c39445Ip9, c22550AnU);
                        break;
                    } else {
                        if (i21 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
            }
        } catch (SQLException e3) {
            Cn8 cn8 = (Cn8) C273418w.A0D(((C32826Fct) c22550AnU.A01).A03);
            int length = c22550AnU.A02.length();
            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(cn8.A00)).ACl("search_error", 456989572);
            interfaceC09250JqACl.A8a(C18M.A00(109), length);
            interfaceC09250JqACl.CxF(e3);
            interfaceC09250JqACl.report();
            return C17700kr.A00;
        }
    }

    @NeverInline
    public static void A0D(Object obj, String str, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22550AnU(obj, str, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        String str;
        Object obj2;
        int i;
        Object obj3;
        String str2;
        int i2;
        switch (this.f962$t) {
            case 0:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 0;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 1:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 1;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 2:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 2;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 3:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 3;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 4:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 4;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 5:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 5;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 6:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 6;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 7:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 7;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 8:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 8;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 9:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 9;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 10:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 10;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 11:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 11;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 12:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 12;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 13:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 13;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 14:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 14;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 15:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 15;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 16:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 16;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 17:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 17;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 18:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 18;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 19:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 19;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 20:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 20;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 21:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 21;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 22:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 22;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 23:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 23;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 24:
                str = this.A02;
                obj2 = this.A01;
                i = 24;
                break;
            case 25:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 25;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 26:
                str = this.A02;
                obj2 = this.A01;
                i = 26;
                break;
            case 27:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 27;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 28:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 28;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 29:
                str = this.A02;
                obj2 = this.A01;
                i = 29;
                break;
            case 30:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 30;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 31:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 31;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 32:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 32;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                str = this.A02;
                obj2 = this.A01;
                i = 33;
                break;
            case 34:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 34;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 35;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 36:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 36;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 37;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 38;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 39;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 40;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 41;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 42;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 43;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 44:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 44;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 45:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 45;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 46:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 46;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case 47:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 47;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 48;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
            default:
                obj3 = this.A01;
                str2 = this.A02;
                i2 = 49;
                return new C22550AnU(obj3, str2, interfaceC09350Kg, i2);
        }
        return new C22550AnU(obj2, str, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22550AnU) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:395:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x023b A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        C0AY c0ay;
        Object objA00;
        int i = this.f962$t;
        switch (i) {
            case 0:
                return A07(obj, this);
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                NM0 nm0 = (NM0) A00(obj, this);
                String str = this.A02;
                C46925MWo c46925MWo = nm0.A02;
                File file = (!c46925MWo.A00().exists() || str.length() == 0) ? null : new File(c46925MWo.A00(), str);
                if (file != null) {
                    String strA00 = AbstractC44809L6o.A00(190);
                    if (file.exists()) {
                        try {
                            file.delete();
                        } catch (IOException | SecurityException e) {
                            C18960nH.A0H(strA00, "Error deleting file", e);
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                RecentTabsDataProvider recentTabsDataProvider = ((C45045LLn) A00(obj, this)).A01;
                String str2 = this.A02;
                this.A00 = 1;
                objA00 = recentTabsDataProvider.A02(str2, this);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 3:
                return A02(obj, this);
            case 4:
                return A04(obj, this);
            case 5:
                return A0B(obj, this);
            case 6:
                return A05(obj, this);
            case 7:
                return A06(obj, this);
            case 8:
                return A0A(obj, this);
            case 9:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) A00(obj, this);
                AiBotImmersiveRepository aiBotImmersiveRepository = aiBotImmersivePreviewTabViewModel.A07;
                Context contextA08 = AbstractC22353AkE.A08(aiBotImmersivePreviewTabViewModel.A00);
                String str3 = this.A02;
                this.A00 = 1;
                objA00 = aiBotImmersiveRepository.A02(contextA08, str3, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 10:
                C0AY c0ay2 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    AiBotImmersiveRepository aiBotImmersiveRepository2 = (AiBotImmersiveRepository) A00(obj, this);
                    AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = aiBotImmersiveRepository2.A05;
                    Context context = FbInjector.A02;
                    C24750yX.A0C(context);
                    FbUserSession fbUserSession = aiBotImmersiveRepository2.A00;
                    String str4 = this.A02;
                    this.A00 = 1;
                    obj = aiBotImmersivePreviewFetchService.A0A(context, fbUserSession, str4, this);
                    if (obj == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                C23924BRb c23924BRb = (C23924BRb) obj;
                if (c23924BRb != null) {
                    ((AiBotImmersiveRepository) this.A01).A04.A01(c23924BRb);
                }
                return C0Es.A00;
            case 11:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C27840D9e c27840D9e = ((C23109AxG) A00(obj, this)).A05;
                String str5 = this.A02;
                C24750yX.A0G(str5, 0);
                if (c27840D9e.A0A.add(str5)) {
                    C27829D8l.A00.A01(str5, ((FbUserSessionImpl) c27840D9e.A00).A00);
                }
                return C0Es.A00;
            case 12:
                return A08(obj, this);
            case 13:
                return A09(obj, this);
            case 14:
                return A03(obj, this);
            case 15:
                return A01(obj, this);
            case 16:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                B5V b5v = (B5V) A00(obj, this);
                C0WF c0wf = AbstractC22353AkE.A0Z(b5v.A06).A0b;
                C22550AnU c22550AnU = new C22550AnU(b5v, this.A02, null, 15);
                this.A00 = 1;
                objA00 = C0B1.A00(this, c22550AnU, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 17:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment = (Fragment) A00(obj, this);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C29053DmF c29053DmF = new C29053DmF(fragment, this.A02, null, 8);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29053DmF, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 18:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C23138Axp c23138Axp = (C23138Axp) A00(obj, this);
                long j = C23138Axp.A07;
                MetaAiCustomizationRepository metaAiCustomizationRepository = c23138Axp.A04;
                String str6 = this.A02;
                this.A00 = 1;
                objA00 = metaAiCustomizationRepository.A01.A02(str6, this);
                if (objA00 != c0ay) {
                    objA00 = C0Es.A00;
                }
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 19:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) ((C43021uj) A00(obj, this)).A0R.getValue();
                if (metaAiRsysSdkRealTimeSession != null) {
                    String str7 = this.A02;
                    this.A00 = 1;
                    objA00 = metaAiRsysSdkRealTimeSession.A00(str7, this);
                    if (objA00 == c0ay) {
                    }
                }
                return C0Es.A00;
            case 20:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                AvatarDetailConfigRepository avatarDetailConfigRepository = (AvatarDetailConfigRepository) C273418w.A0D(((C141826kG) A00(obj, this)).A01);
                String str8 = this.A02;
                this.A00 = 1;
                objA00 = avatarDetailConfigRepository.A04(str8, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 21:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Object objA0D = C273418w.A0D(((AvatarDetailConfigRepository) A00(obj, this)).A02);
                String str9 = this.A02;
                this.A00 = 1;
                objA00 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C29022Dlk(objA0D, str9, "pose_template_name", (InterfaceC09350Kg) null, 5));
                if (objA00 != c0ay) {
                }
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 22:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Object objA0D2 = C273418w.A0D(((AvatarDetailConfigRepository) A00(obj, this)).A02);
                String str10 = this.A02;
                this.A00 = 1;
                objA00 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C29022Dlk(objA0D2, str10, "background_template_name", (InterfaceC09350Kg) null, 5));
                if (objA00 != c0ay) {
                }
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            default:
                return A0C(obj, this, i);
            case 30:
                C0AY c0ay3 = C0AY.A02;
                int i12 = this.A00;
                if (i12 == 0) {
                    C57122h6 c57122h6 = (C57122h6) A00(obj, this);
                    C07290Ad c07290AdA12 = AbstractC22356AkH.A12(c57122h6.A02);
                    C22610AoU c22610AoU = new C22610AoU(this.A02, c57122h6, 15);
                    this.A00 = 1;
                    if (c07290AdA12.collect(c22610AoU, this) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
        }
    }
}
