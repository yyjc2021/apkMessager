package p000X;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.muteng.engine.MutationEngineImpl;
import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import com.facebook.messaging.quicksnap.creation.audience.p061ui.fragment.MsgrQuicksnapAudiencePickerFragment;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.quicksnap.data.datasource.MsgrQuicksnapAudienceDataSourceImpl;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapAudienceRepositoryImpl;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapCreationRepositoryImpl;
import com.facebook.messaging.quicksnap.usecase.MsgrQuicksnapGetArchivesUsecase$invoke$1;
import com.facebook.messaging.reels.dal.C0173xd59db89b;
import com.facebook.messaging.reels.dal.MsysUnreadReelsLoader;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AlB */
/* loaded from: classes6.dex */
public final class C22411AlB extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f890$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22411AlB(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f890$t = i;
        this.A01 = obj;
    }

    @NeverInline
    public static C22418AlI A00(Object obj, C22411AlB c22411AlB, int i) {
        C22418AlI c22418AlI = new C22418AlI(obj, i);
        c22411AlB.A00 = 1;
        return c22418AlI;
    }

    public static Object A01(Object obj, Object obj2, C22411AlB c22411AlB) {
        MsysUnreadReelsLoader msysUnreadReelsLoader = (MsysUnreadReelsLoader) A02(obj, c22411AlB);
        C0M4 c0m4 = msysUnreadReelsLoader.A05.A00;
        C0WF c0wfA00 = ((C124915uM) c0m4.get()).A00();
        C124915uM c124915uM = (C124915uM) c0m4.get();
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c124915uM.A00);
        String strA01 = C28061Ce.A01.A03(C124935uO.A04, ((FbUserSessionImpl) ((C124935uO) C273418w.A0D(c124915uM.A02)).A00).A00).A01();
        C24750yX.A0C(strA01);
        DUF duf = c124915uM.A05;
        C24750yX.A0G(duf, 1);
        C19H c19h = ((C19F) fbSharedPreferencesA0B).A08;
        if (duf instanceof C4GU) {
            c19h.A00.A00(new C28051Cd(strA01), duf);
        }
        return AbstractC07440Ax.A01(C0BB.A01(new C0173xd59db89b(null), c0wfA00, c124915uM.A0A)).collect(A00(msysUnreadReelsLoader, c22411AlB, 16), c22411AlB) != obj2 ? C0Es.A00 : obj2;
    }

    public static Object A02(Object obj, C22411AlB c22411AlB) {
        C0AX.A01(obj);
        return c22411AlB.A01;
    }

    public static Object A03(Object obj, C22411AlB c22411AlB) {
        List listA0k;
        Object objA02 = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22411AlB.A00;
        if (i == 0) {
            C23087Awt c23087Awt = (C23087Awt) A02(objA02, c22411AlB);
            C273418w.A0G(c23087Awt.A02);
            FbUserSession fbUserSession = c23087Awt.A00;
            C24750yX.A0G(fbUserSession, 1);
            MsgrQuicksnapAudienceRepositoryImpl msgrQuicksnapAudienceRepositoryImpl = (MsgrQuicksnapAudienceRepositoryImpl) AbstractC93734aB.A0L(fbUserSession, 82720).get();
            MsgrQuicksnapAudienceDataSourceImpl msgrQuicksnapAudienceDataSourceImpl = (MsgrQuicksnapAudienceDataSourceImpl) C273418w.A0D(msgrQuicksnapAudienceRepositoryImpl.A01);
            FbUserSession fbUserSession2 = msgrQuicksnapAudienceRepositoryImpl.A00;
            Context contextA0D = C18N.A0D();
            C24750yX.A0G(fbUserSession2, 0);
            C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C23702BIl.class, null, "FBQuicksnapAudienceListConsumptionQuery", null, "fbandroid", null, 1747621512, 0, 4292526782L, 4292526782L, false, true));
            AbstractC93754aD.A1B(c84793wtA0F, false);
            C0BC c0bcA08 = C22372AkY.A08(AbstractC22355AkG.A0c(new C22556Anb(msgrQuicksnapAudienceRepositoryImpl, null, 3), C22440Alf.A00(new C22556Anb(msgrQuicksnapAudienceRepositoryImpl, null, 2), C22372AkY.A00(C22440Alf.A00(msgrQuicksnapAudienceDataSourceImpl, AbstractC22357AkI.A0X(msgrQuicksnapAudienceDataSourceImpl.A01).A01(contextA0D, fbUserSession2, c84793wtA0F, ""), 27), 17), 16)), ((C27162Cpt) C273418w.A0D(msgrQuicksnapAudienceRepositoryImpl.A03)).A01, 23);
            c22411AlB.A00 = 1;
            objA02 = AbstractC12960b4.A02(c22411AlB, c0bcA08);
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA02);
        }
        Iterable iterable = (Iterable) ResourceCoroutineExtKt.A01((AbstractC26039CPi) objA02);
        ArrayList arrayListA0t = (iterable == null || (listA0k = AbstractC12100Xa.A0k(iterable)) == null) ? AnonymousClass001.A0t() : AnonymousClass001.A0v(listA0k);
        arrayListA0t.add(0, AbstractC26483CeI.A00());
        ((C0WC) ((C23087Awt) c22411AlB.A01).A05.getValue()).D60(AbstractC12100Xa.A0m(arrayListA0t));
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22411AlB c22411AlB) {
        C0AY c0ay = C0AY.A02;
        int i = c22411AlB.A00;
        if (i == 0) {
            C27788D4f c27788D4f = (C27788D4f) A02(obj, c22411AlB);
            Map mapA0A = C05A.A0A(C27788D4f.A00(c27788D4f).A02);
            if (!mapA0A.isEmpty()) {
                C27163Cpu c27163Cpu = (C27163Cpu) C273418w.A0D(c27788D4f.A04);
                FbUserSession fbUserSession = c27788D4f.A00;
                Context contextA0D = C18N.A0D();
                ArrayList arrayListA0v = AbstractC22355AkG.A0v(fbUserSession, 0);
                Iterator itA12 = AnonymousClass001.A12(mapA0A);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    String strA0i = AnonymousClass001.A0i(entryA13);
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(MapboxConstants.ANIMATION_DURATION_SHORT);
                    C24750yX.A0G(strA0j, 0);
                    c58472jeA0H.A0A("quicksnap_photo_id", strA0j);
                    C24750yX.A0G(strA0i, 0);
                    c58472jeA0H.A0A("reaction", strA0i);
                    arrayListA0v.add(c58472jeA0H);
                }
                EZI ezi = new EZI(18);
                ezi.A0A("client_mutation_id", C18O.A0e());
                ezi.A0B("reactions", arrayListA0v);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A01(ezi, "input");
                C18B c18bA00 = C22372AkY.A00(C22440Alf.A00(c27163Cpu, AbstractC22357AkI.A0X(c27163Cpu.A01).A01(contextA0D, fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23738BJv.class, "FbQuicksnapReactMutation", null, "input", "fbandroid", 1518035021, 128, 1849720255L, 1849720255L, false, true)), C18P.A0i()), 30), 20);
                C22376Akc c22376Akc = new C22376Akc(mapA0A, c27788D4f, 49);
                c22411AlB.A00 = 1;
                if (c18bA00.collect(c22376Akc, c22411AlB) == c0ay) {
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

    public static Object A05(Object obj, C22411AlB c22411AlB) {
        C0AY c0ay = C0AY.A02;
        int i = c22411AlB.A00;
        if (i == 0) {
            C27340Csz c27340Csz = (C27340Csz) A02(obj, c22411AlB);
            C27287Cs1 c27287Cs1 = (C27287Cs1) C273418w.A0D(c27340Csz.A03);
            Set set = c27287Cs1.A02;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj2 : set) {
                if (!c27287Cs1.A03.contains(obj2)) {
                    arrayListA0t.add(obj2);
                }
            }
            if (!arrayListA0t.isEmpty()) {
                C27242CrG c27242CrG = (C27242CrG) C273418w.A0D(c27340Csz.A04);
                FbUserSession fbUserSession = c27340Csz.A00;
                Context contextA0D = C18N.A0D();
                C24750yX.A0G(fbUserSession, 0);
                EZI ezi = new EZI(4);
                ezi.A0A("client_mutation_id", C18O.A0e());
                ezi.A0A("actor_id", ((FbUserSessionImpl) fbUserSession).A00);
                ezi.A0A(AbstractC165597oP.A00(28), "PERMALINK");
                ezi.A0B("story_ids", arrayListA0t);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A01(ezi, "data");
                C18B c18bA00 = C22372AkY.A00(C22440Alf.A00(c27242CrG, AbstractC22357AkI.A0X(c27242CrG.A01).A01(contextA0D, fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BJN.class, "FBQuicksnapDeleteMutation", null, "data", "fbandroid", -34453915, 192, 1049366497L, 1049366497L, false, true)), C18P.A0i()), 25), 15);
                C22376Akc c22376Akc = new C22376Akc(arrayListA0t, c27340Csz, 47);
                c22411AlB.A00 = 1;
                if (c18bA00.collect(c22376Akc, c22411AlB) == c0ay) {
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

    public static Object A06(Object obj, C22411AlB c22411AlB) {
        C0AY c0ay = C0AY.A02;
        int i = c22411AlB.A00;
        if (i == 0) {
            C27788D4f c27788D4f = (C27788D4f) A02(obj, c22411AlB);
            CxB cxBA00 = C27788D4f.A00(c27788D4f);
            Set set = cxBA00.A03;
            Set set2 = cxBA00.A04;
            set.addAll(set2);
            set2.clear();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj2 : set) {
                if (!cxBA00.A05.contains(obj2)) {
                    arrayListA0t.add(obj2);
                }
            }
            if (!arrayListA0t.isEmpty()) {
                C27163Cpu c27163Cpu = (C27163Cpu) C273418w.A0D(c27788D4f.A04);
                FbUserSession fbUserSession = c27788D4f.A00;
                Context contextA0D = C18N.A0D();
                C24750yX.A0G(fbUserSession, 0);
                EZI ezi = new EZI(78);
                ezi.A0A("client_mutation_id", C18P.A0i());
                ezi.A0B("story_ids", arrayListA0t);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A01(ezi, "data");
                C18B c18bA00 = C22372AkY.A00(C22440Alf.A00(c27163Cpu, AbstractC22357AkI.A0X(c27163Cpu.A01).A01(contextA0D, fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BJP.class, "FBQuicksnapMarkSeenMutation", null, "data", "fbandroid", 1032786198, 32, 4192156545L, 4192156545L, false, true)), C18P.A0i()), 29), 19);
                C22376Akc c22376Akc = new C22376Akc(arrayListA0t, c27788D4f, 48);
                c22411AlB.A00 = 1;
                if (c18bA00.collect(c22376Akc, c22411AlB) == c0ay) {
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

    public static Object A07(Object obj, C22411AlB c22411AlB) {
        C0AY c0ay = C0AY.A02;
        int i = c22411AlB.A00;
        if (i == 0) {
            C23110AxH c23110AxH = (C23110AxH) A02(obj, c22411AlB);
            C273418w.A0G(c23110AxH.A06);
            FbUserSession fbUserSession = c23110AxH.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            MsgrQuicksnapCreationRepositoryImpl msgrQuicksnapCreationRepositoryImpl = (MsgrQuicksnapCreationRepositoryImpl) AbstractC93734aB.A0L(fbUserSession, 82733).get();
            MsgrQuicksnapAudienceDataSourceImpl msgrQuicksnapAudienceDataSourceImpl = (MsgrQuicksnapAudienceDataSourceImpl) C273418w.A0D(msgrQuicksnapCreationRepositoryImpl.A01);
            FbUserSession fbUserSession2 = msgrQuicksnapCreationRepositoryImpl.A00;
            Context contextA0D = C18N.A0D();
            C24750yX.A0G(fbUserSession2, 0);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            AbstractC22357AkI.A1B(graphQlQueryParamSetA0U, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23735BJs.class, null, "FBQuicksnapSuggestedFriendsQuery", null, "fbandroid", null, -1774826644, 0, 3756431825L, 3756431825L, false, true));
            C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(msgrQuicksnapAudienceDataSourceImpl.A01);
            String strA0i = C18P.A0i();
            C24750yX.A0F(c84793wtA0F);
            if (C0BB.A01(new C22708Aq8(c23110AxH, 0), C22440Alf.A00(new C22556Anb(msgrQuicksnapCreationRepositoryImpl, null, 4), C22372AkY.A00(C22440Alf.A00(msgrQuicksnapAudienceDataSourceImpl, c27573CxrA0X.A01(contextA0D, fbUserSession2, c84793wtA0F, strA0i), 26), 16), 16), c23110AxH.A0G).collect(A00(c23110AxH, c22411AlB, 8), c22411AlB) == c0ay) {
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

    public static Object A08(Object obj, C22411AlB c22411AlB) {
        Object objA02 = obj;
        C0AY c0ay = C0AY.A02;
        int i = c22411AlB.A00;
        if (i == 0) {
            CSi cSi = ((C6M) A02(objA02, c22411AlB)).A01;
            if (cSi == null) {
                C24750yX.A0O("msgrQuicksnapFetchMutedParticipantsUseCase");
                throw C0RU.createAndThrow();
            }
            CX5 cx5 = (CX5) C273418w.A0D(cSi.A01);
            C27164Cpv c27164Cpv = (C27164Cpv) C273418w.A0D(cx5.A02);
            FbUserSession fbUserSession = cx5.A00;
            Context contextA0D = C18N.A0D();
            C24750yX.A0G(fbUserSession, 0);
            C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(BJW.class, null, "FBQuicksnapMutedParticipantsQuery", null, "fbandroid", null, 2104715816, 0, 3303106426L, 3303106426L, false, true));
            AbstractC93754aD.A1B(c84793wtA0F, false);
            C22479AmJ c22479AmJ = new C22479AmJ(C22372AkY.A00(C22440Alf.A00(c27164Cpv, AbstractC22357AkI.A0X(c27164Cpv.A01).A01(contextA0D, fbUserSession, c84793wtA0F, C18P.A0i()), 31), 21), 16);
            c22411AlB.A00 = 1;
            objA02 = AbstractC12960b4.A02(c22411AlB, c22479AmJ);
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA02);
        }
        C6M c6m = (C6M) c22411AlB.A01;
        c6m.A03 = (List) objA02;
        c6m.A1d();
        return C0Es.A00;
    }

    public static Object A09(Object obj, C22411AlB c22411AlB) {
        C0AY c0ay = C0AY.A02;
        int i = c22411AlB.A00;
        if (i == 0) {
            C23082Awn c23082Awn = (C23082Awn) A02(obj, c22411AlB);
            C4MP c4mp = (C4MP) C273418w.A0D(c23082Awn.A03);
            FbUserSession fbUserSession = c23082Awn.A00;
            AbstractC272018e.A0F(c4mp);
            try {
                C24750yX.A0G(fbUserSession, 1);
                C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 82736);
                MutationEngineImpl mutationEngineImpl = (MutationEngineImpl) C272118f.A01(68081);
                AbstractC272018e.A0D();
                C27340Csz c27340Csz = (C27340Csz) c29931LmA0L.get();
                C0WC c0wc = c27340Csz.A06;
                if (AbstractC22353AkE.A1a(c0wc.getValue())) {
                    A0G(c27340Csz, null, AbstractC93754aD.A10(), 11);
                }
                C07290Ad c07290AdA0z = AbstractC22352AkD.A0z(c0wc);
                EnumC105264ww enumC105264ww = EnumC105264ww.A02;
                C17700kr c17700kr = C17700kr.A00;
                C24750yX.A0G(c17700kr, 1);
                DefaultMutationEngineQueue defaultMutationEngineQueueA00 = ((C105274wx) C273418w.A0D(mutationEngineImpl.A02)).A00(enumC105264ww);
                if (C0BB.A01(new MsgrQuicksnapGetArchivesUsecase$invoke$1(null), c07290AdA0z, new AnonymousClass189((Function2) new C22380Akg(defaultMutationEngineQueueA00, null, 33), (InterfaceC17500kW) new C28955DjV(1, defaultMutationEngineQueueA00, c17700kr, defaultMutationEngineQueueA00.A04), 1)).collect(A00(c23082Awn, c22411AlB, 4), c22411AlB) == c0ay) {
                    return c0ay;
                }
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    public static Object A0A(Object obj, C22411AlB c22411AlB) {
        C0AY c0ay = C0AY.A02;
        int i = c22411AlB.A00;
        if (i == 0) {
            C27340Csz c27340Csz = (C27340Csz) A02(obj, c22411AlB);
            C27242CrG c27242CrG = (C27242CrG) C273418w.A0D(c27340Csz.A04);
            FbUserSession fbUserSession = c27340Csz.A00;
            Context contextA0D = C18N.A0D();
            C24750yX.A0G(fbUserSession, 0);
            int iA08 = C18N.A08(AbstractC165617oR.A0Q(c27242CrG.A02), 72624465297147526L);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            AbstractC22357AkI.A1B(graphQlQueryParamSetA0U, iA08);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23696BIf.class, null, "FBQuicksnapArchiveQuery", null, "fbandroid", null, 750123603, 0, 3467516929L, 3467516929L, false, true));
            C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(c27242CrG.A01);
            String strA0i = C18P.A0i();
            C24750yX.A0F(c84793wtA0F);
            if (C22372AkY.A00(C22440Alf.A00(c27242CrG, c27573CxrA0X.A01(contextA0D, fbUserSession, c84793wtA0F, strA0i), 23), 13).collect(A00(c27340Csz, c22411AlB, 11), c22411AlB) == c0ay) {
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

    public static Object A0B(Object obj, C22411AlB c22411AlB) {
        C0AY c0ay = C0AY.A02;
        int i = c22411AlB.A00;
        if (i == 0) {
            C27788D4f c27788D4f = (C27788D4f) A02(obj, c22411AlB);
            C27163Cpu c27163Cpu = (C27163Cpu) C273418w.A0D(c27788D4f.A04);
            FbUserSession fbUserSession = c27788D4f.A00;
            Context contextA0D = C18N.A0D();
            C24750yX.A0G(fbUserSession, 0);
            C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(BJI.class, null, "FBQuicksnapConsumptionQuery", null, "fbandroid", null, 740383043, 0, 1988176400L, 1988176400L, false, true));
            C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(c27163Cpu.A01);
            String strA0i = C18P.A0i();
            C24750yX.A0F(c84793wtA0F);
            if (C22372AkY.A00(C22440Alf.A00(c27163Cpu, c27573CxrA0X.A01(contextA0D, fbUserSession, c84793wtA0F, strA0i), 28), 18).collect(A00(c27788D4f, c22411AlB, 12), c22411AlB) == c0ay) {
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

    public static Object A0C(Object obj, C22411AlB c22411AlB) {
        C0AY c0ay = C0AY.A02;
        int i = c22411AlB.A00;
        if (i == 0) {
            C23083Awo c23083Awo = (C23083Awo) A02(obj, c22411AlB);
            C273418w.A0G(c23083Awo.A06);
            FbUserSession fbUserSession = c23083Awo.A00;
            C24750yX.A0G(fbUserSession, 1);
            Object objCollect = ((C27788D4f) AbstractC93734aB.A0L(fbUserSession, 82734).get()).A06.collect(new C22418AlI(A00(c23083Awo, c22411AlB, 5), 15), c22411AlB);
            if (objCollect != c0ay) {
                objCollect = C0Es.A00;
            }
            if (objCollect == c0ay) {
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

    public static Object A0D(Object obj, C22411AlB c22411AlB) {
        ThreadSummary threadSummary;
        ThreadParticipant threadParticipantA02;
        ParticipantInfo participantInfo;
        C0AY c0ay = C0AY.A02;
        int i = c22411AlB.A00;
        try {
            if (i == 0) {
                C0AX.A01(obj);
                C165717ob c165717ob = (C165717ob) c22411AlB.A01;
                C113085Ry c113085RyA0a = AbstractC22360AkL.A0a(c165717ob.A02, c165717ob.A03);
                c22411AlB.A00 = 1;
                obj = c113085RyA0a.A01(c22411AlB);
                if (obj == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            threadSummary = (ThreadSummary) obj;
        } catch (Exception e) {
            C18960nH.A0H("ThreadViewFloatingPillEventHandler", "Couldn't retrieve thread summary", e);
        }
        if (threadSummary == null) {
            return C0Es.A00;
        }
        C165717ob c165717ob2 = (C165717ob) c22411AlB.A01;
        C144916pb c144916pb = (C144916pb) C273418w.A0D(c165717ob2.A01);
        Context contextA08 = AbstractC22353AkE.A08(c165717ob2.A00);
        C144916pb.A02(c144916pb);
        if (threadSummary.A1B.size() != 1 && ((threadParticipantA02 = C2P5.A02(threadSummary)) == null || (participantInfo = threadParticipantA02.A05) == null || participantInfo.A0F == C2MA.NOT_BLOCKED)) {
            c144916pb.A00 = contextA08.getApplicationContext();
            c144916pb.A02 = true;
            c144916pb.A01 = AbstractC42681u7.A02(null, null, new C22411AlB(c144916pb, null, 42), c144916pb.A07, 3);
        }
        return C0Es.A00;
    }

    public static Object A0E(Object obj, C22411AlB c22411AlB) {
        C0AY c0ay = C0AY.A02;
        int i = c22411AlB.A00;
        if (i == 0) {
            long jA0B = C18N.A0B(C1CO.A05(((C23139Axq) A02(obj, c22411AlB)).A02), 72621239779852769L);
            c22411AlB.A00 = 1;
            if (AbstractC43451vZ.A01(c22411AlB, jA0B) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        C0WC c0wc = ((C23139Axq) c22411AlB.A01).A0B;
        while (!c0wc.AH4(c0wc.getValue(), new C23961BSy(true, 9))) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:210:0x0190 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0F(Object obj, C22411AlB c22411AlB, int i) {
        C0AY c0ay;
        Object objCollect;
        switch (i) {
            case 0:
                return A09(obj, c22411AlB);
            case 1:
                if (c22411AlB.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C23082Awn c23082Awn = (C23082Awn) A02(obj, c22411AlB);
                C273418w.A0G(c23082Awn.A04);
                FbUserSession fbUserSession = c23082Awn.A00;
                C24750yX.A0G(fbUserSession, 1);
                C27340Csz c27340Csz = (C27340Csz) AbstractC93734aB.A0L(fbUserSession, 82736).get();
                InterfaceC880948m interfaceC880948m = c27340Csz.A05;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                c27340Csz.A05 = AbstractC42681u7.A02(null, null, new C22411AlB(c27340Csz, null, 12), AbstractC93754aD.A10(), 3);
                return C0Es.A00;
            case 2:
                return A0C(obj, c22411AlB);
            case 3:
                if (c22411AlB.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C7ZT c7zt = (C7ZT) AbstractC272018e.A05(68610);
                Application application = ((AndroidViewModel) c22411AlB.A01).application;
                C24750yX.A0K(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
                c7zt.A00((AnonymousClass531) C273318u.A05(application, 67054));
                return C0Es.A00;
            case 4:
                C0AY c0ay2 = C0AY.A02;
                int i2 = c22411AlB.A00;
                if (i2 == 0) {
                    C0AX.A01(obj);
                    c22411AlB.A00 = 1;
                    if (AbstractC43451vZ.A01(c22411AlB, 100L) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                MsgrQuicksnapAudiencePickerFragment msgrQuicksnapAudiencePickerFragment = (MsgrQuicksnapAudiencePickerFragment) c22411AlB.A01;
                LithoView lithoView = msgrQuicksnapAudiencePickerFragment.A00;
                if (lithoView == null) {
                    AbstractC22352AkD.A12();
                    throw C0RU.createAndThrow();
                }
                C41681s6 c41681s6 = lithoView.A0A;
                C25503Bxf.A06(new C41681s6(c41681s6, c41681s6.A07), msgrQuicksnapAudiencePickerFragment.A05);
                return C0Es.A00;
            case 5:
                C0AY c0ay3 = C0AY.A02;
                int i3 = c22411AlB.A00;
                if (i3 == 0) {
                    MsgrQuicksnapAudiencePickerFragment msgrQuicksnapAudiencePickerFragment2 = (MsgrQuicksnapAudiencePickerFragment) A02(obj, c22411AlB);
                    if (((C23110AxH) msgrQuicksnapAudiencePickerFragment2.A09.getValue()).A0I.collect(A00(msgrQuicksnapAudiencePickerFragment2, c22411AlB, 6), c22411AlB) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 6:
                c0ay = C0AY.A02;
                int i4 = c22411AlB.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C23110AxH c23110AxH = (C23110AxH) A02(obj, c22411AlB);
                objCollect = C22372AkY.A08(((C27356CtK) c23110AxH.A0B.getValue()).A08, c23110AxH.A0G, 12).collect(A00(c23110AxH, c22411AlB, 7), c22411AlB);
                if (objCollect == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 7:
                return A07(obj, c22411AlB);
            case 8:
                C0AY c0ay4 = C0AY.A02;
                int i5 = c22411AlB.A00;
                if (i5 == 0) {
                    MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = (MsgrQuicksnapComposerFragment) A02(obj, c22411AlB);
                    if (AbstractC22356AkH.A0X(msgrQuicksnapComposerFragment).A01.collect(A00(msgrQuicksnapComposerFragment, c22411AlB, 9), c22411AlB) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 9:
                return A03(obj, c22411AlB);
            case 10:
                return A08(obj, c22411AlB);
            case 11:
                c0ay = C0AY.A02;
                int i6 = c22411AlB.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C27340Csz c27340Csz2 = (C27340Csz) A02(obj, c22411AlB);
                c22411AlB.A00 = 1;
                objCollect = C27340Csz.A00(c27340Csz2, c22411AlB);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 12:
                return A0A(obj, c22411AlB);
            case 13:
                return A05(obj, c22411AlB);
            case 14:
                return A0B(obj, c22411AlB);
            case 15:
                return A06(obj, c22411AlB);
            case 16:
                return A04(obj, c22411AlB);
            case 17:
            case 21:
            case 22:
            default:
                c0ay = C0AY.A02;
                int i7 = c22411AlB.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC12090Wz interfaceC12090Wz = ((HeraMessengerPluginImplementation) c22411AlB.A01).A0d;
                c22411AlB.A00 = 1;
                objCollect = C0B1.A01(c22411AlB, interfaceC12090Wz);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 18:
                C0AY c0ay5 = C0AY.A02;
                int i8 = c22411AlB.A00;
                if (i8 == 0) {
                    C23321B3q c23321B3q = (C23321B3q) A02(obj, c22411AlB);
                    if (((C23124Axb) c23321B3q.A05.getValue()).A03.collect(A00(c23321B3q, c22411AlB, 18), c22411AlB) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 19:
                c0ay = C0AY.A02;
                int i9 = c22411AlB.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment = (Fragment) A02(obj, c22411AlB);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C22556Anb c22556Anb = new C22556Anb(fragment, null, 7);
                c22411AlB.A00 = 1;
                objCollect = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22556Anb, c22411AlB);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 20:
                c0ay = C0AY.A02;
                int i10 = c22411AlB.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                InterfaceC22226Ai4 interfaceC22226Ai4 = ((C8RR) A02(obj, c22411AlB)).A0J;
                c22411AlB.A00 = 1;
                objCollect = interfaceC22226Ai4.AGD(c22411AlB);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 23:
                c0ay = C0AY.A02;
                int i11 = c22411AlB.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C23122AxY c23122AxY = (C23122AxY) A02(obj, c22411AlB);
                objCollect = c23122AxY.A00.A05.collect(A00(c23122AxY, c22411AlB, 19), c22411AlB);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 24:
                c0ay = C0AY.A02;
                int i12 = c22411AlB.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C23122AxY c23122AxY2 = (C23122AxY) A02(obj, c22411AlB);
                objCollect = c23122AxY2.A00.A04.collect(A00(c23122AxY2, c22411AlB, 20), c22411AlB);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
        }
    }

    @NeverInline
    public static void A0G(Object obj, InterfaceC09350Kg interfaceC09350Kg, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22411AlB(obj, interfaceC09350Kg, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f890$t;
        Object obj2 = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            case 7:
                i = 7;
                break;
            case 8:
                i = 8;
                break;
            case 9:
                i = 9;
                break;
            case 10:
                i = 10;
                break;
            case 11:
                i = 11;
                break;
            case 12:
                i = 12;
                break;
            case 13:
                i = 13;
                break;
            case 14:
                i = 14;
                break;
            case 15:
                i = 15;
                break;
            case 16:
                i = 16;
                break;
            case 17:
                i = 17;
                break;
            case 18:
                i = 18;
                break;
            case 19:
                i = 19;
                break;
            case 20:
                i = 20;
                break;
            case 21:
                i = 21;
                break;
            case 22:
                i = 22;
                break;
            case 23:
                i = 23;
                break;
            case 24:
                i = 24;
                break;
            case 25:
                i = 25;
                break;
            case 26:
                i = 26;
                break;
            case 27:
                i = 27;
                break;
            case 28:
                i = 28;
                break;
            case 29:
                i = 29;
                break;
            case 30:
                i = 30;
                break;
            case 31:
                i = 31;
                break;
            case 32:
                i = 32;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i = 33;
                break;
            case 34:
                i = 34;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                i = 35;
                break;
            case 36:
                i = 36;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                i = 37;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                i = 38;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                i = 39;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                i = 40;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                i = 41;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                i = 42;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                i = 43;
                break;
            case 44:
                i = 44;
                break;
            case 45:
                i = 45;
                break;
            case 46:
                i = 46;
                break;
            case 47:
                i = 47;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                i = 48;
                break;
            default:
                i = 49;
                break;
        }
        return new C22411AlB(obj2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22411AlB) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x037d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x037e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:405:0x037b -> B:400:0x0363). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 1020
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C22411AlB.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
