package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import com.facebook.fbavatar.artifacto.datasource.AvatarArtifactMsys;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EbTransientAutoRestoreViewModel;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.montage.common.paging.PageKt;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveCardViewerFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.quicksnap.data.datasource.MsgrQuicksnapAudienceDataSourceImpl;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Akc */
/* loaded from: classes6.dex */
public final class C22376Akc implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f858$t;
    public final Object A00;
    public final Object A01;

    public C22376Akc(C27840D9e c27840D9e, InterfaceC17470kT interfaceC17470kT, int i) {
        this.f858$t = i;
        if (7 - i != 0) {
            this.A01 = c27840D9e;
            this.A00 = interfaceC17470kT;
        } else {
            this.A00 = interfaceC17470kT;
            this.A01 = c27840D9e;
        }
    }

    public static final Uri A00(String str) {
        String str2;
        Uri uriA04 = null;
        try {
            try {
                uriA04 = C0C4.A04(new URL(str).toString());
                return uriA04;
            } catch (SecurityException | UnsupportedOperationException unused) {
                return uriA04;
            }
        } catch (SecurityException e) {
            e = e;
            str2 = "Bad Uri";
            C18960nH.A0H("AvatarPowerUpMapper", str2, e);
            return uriA04;
        } catch (MalformedURLException e2) {
            e = e2;
            str2 = "Bad URL";
            C18960nH.A0H("AvatarPowerUpMapper", str2, e);
            return uriA04;
        }
    }

    public static Object A01(GraphQLResult graphQLResult, C273418w c273418w, C29004Dku c29004Dku, InterfaceC17470kT interfaceC17470kT) {
        c273418w.A00.get();
        AbstractC26039CPi abstractC26039CPiA00 = C27697D0h.A00(graphQLResult);
        c29004Dku.A00 = 1;
        return interfaceC17470kT.emit(abstractC26039CPiA00, c29004Dku);
    }

    public static Object A02(Object obj) {
        String str;
        C22376Akc c22376Akc = (C22376Akc) obj;
        C6Z c6z = (C6Z) c22376Akc.A01;
        LithoView lithoView = (LithoView) c22376Akc.A00;
        boolean zA1T = c6z.A04.A1T(String.valueOf(c6z.A00));
        ComponentTree componentTree = lithoView.A00;
        if (componentTree != null) {
            FbUserSession fbUserSession = c6z.A01;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorScheme = c6z.A03;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    BSU bsu = (BSU) C23137Axo.A00(c6z.A05);
                    C22602AoL c22602AoLA01 = C22602AoL.A01(c6z, 26);
                    C22782ArZ c22782ArZA01 = C22782ArZ.A01(c6z, 36);
                    C22430AlU c22430AlU = new C22430AlU(4, c6z, zA1T);
                    C22782ArZ c22782ArZA012 = C22782ArZ.A01(c6z, 37);
                    C22782ArZ c22782ArZA013 = C22782ArZ.A01(c6z, 38);
                    C24750yX.A0G(bsu, 4);
                    C24753Bks c24753Bks = new C24753Bks();
                    c24753Bks.A00 = fbUserSession;
                    c24753Bks.A08 = zA1T;
                    c24753Bks.A02 = migColorScheme;
                    c24753Bks.A01 = bsu;
                    c24753Bks.A07 = c22602AoLA01;
                    c24753Bks.A06 = c22782ArZA01;
                    c24753Bks.A04 = c22430AlU;
                    c24753Bks.A05 = c22782ArZA012;
                    c24753Bks.A03 = c22782ArZA013;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    componentTree.A0L(c24753Bks);
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        return C0Es.A00;
    }

    public static Object A03(Object obj, Object obj2) {
        String str;
        LithoView lithoView;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        List list = (List) obj;
        if (!list.isEmpty() && (lithoView = ((MsgrQuicksnapViewerFragment) c22376Akc.A01).A01) != null) {
            lithoView.A11(null);
        }
        MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) c22376Akc.A01;
        C23179AyX c23179AyX = msgrQuicksnapViewerFragment.A04;
        if (c23179AyX != null) {
            ((AbstractC56454S8e) c23179AyX).A00.A00(null, list);
            int i = ((ViewPager2) c22376Akc.A00).A00;
            if (i < list.size()) {
                C23934BRl c23934BRl = (C23934BRl) list.get(i);
                HU6 hu6 = msgrQuicksnapViewerFragment.A08;
                if (hu6 == null) {
                    str = "softKeyboardStateHelper";
                } else {
                    if (!hu6.A00.get()) {
                        MsgrQuicksnapViewerFragment.A0B(msgrQuicksnapViewerFragment, c23934BRl);
                    }
                    MsgrQuicksnapViewerFragment.A0A(msgrQuicksnapViewerFragment, c23934BRl);
                }
            }
            return C0Es.A00;
        }
        str = "adapter";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static Object A04(Object obj, Object obj2) {
        C22376Akc c22376Akc = (C22376Akc) obj2;
        AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) obj;
        if (abstractC26039CPi instanceof C4U) {
            HT4 ht4 = (HT4) ResourceCoroutineExtKt.A01(abstractC26039CPi);
            if (ht4 != null) {
                C27788D4f c27788D4f = (C27788D4f) c22376Akc.A01;
                Map map = (Map) c22376Akc.A00;
                if (ht4.A0L(-1204503681, C23737BJu.class, 783250039) != null) {
                    CxB cxBA00 = C27788D4f.A00(c27788D4f);
                    Iterator it = AbstractC12100Xa.A0m(map.keySet()).iterator();
                    while (it.hasNext()) {
                        cxBA00.A02.remove(it.next());
                    }
                }
            }
        } else if (!(abstractC26039CPi instanceof C4V) && !(abstractC26039CPi instanceof C4W)) {
            throw C18N.A16();
        }
        return C0Es.A00;
    }

    public static Object A05(Object obj, Object obj2) {
        C22376Akc c22376Akc = (C22376Akc) obj2;
        AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) obj;
        if (abstractC26039CPi instanceof C4U) {
            HT4 ht4 = (HT4) ResourceCoroutineExtKt.A01(abstractC26039CPi);
            if (ht4 != null) {
                C27340Csz c27340Csz = (C27340Csz) c22376Akc.A01;
                List list = (List) c22376Akc.A00;
                if (ht4.A0L(362373698, BJM.class, -1643471516) != null) {
                    C27287Cs1 c27287Cs1 = (C27287Cs1) C273418w.A0D(c27340Csz.A03);
                    for (Object obj3 : list) {
                        if (c27287Cs1.A02.contains(obj3)) {
                            c27287Cs1.A03.add(obj3);
                        }
                    }
                }
            }
        } else if (!(abstractC26039CPi instanceof C4V) && !(abstractC26039CPi instanceof C4W)) {
            throw C18N.A16();
        }
        return C0Es.A00;
    }

    public static Object A06(Object obj, Object obj2) {
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (obj2 instanceof C43301vK) {
            C43021uj c43021uj = (C43021uj) c22376Akc.A01;
            String str = ((MetaAiRsysSdkRealTimeSession) c22376Akc.A00).A09;
            C80113nm c80113nm = AbstractC79973nY.A02;
            E43 e43 = new E43(str, c43021uj, 1);
            AbstractC79973nY.A04.add(e43);
            AtomicReference atomicReference = AbstractC79973nY.A00;
            if (atomicReference.get() != null) {
                e43.invoke(null, atomicReference.get());
            }
            c43021uj.A02 = new C191228zL(e43, 27);
        } else if (obj2 instanceof BWA) {
            C43021uj c43021uj2 = (C43021uj) c22376Akc.A01;
            Function0 function0 = c43021uj2.A01;
            if (function0 != null) {
                function0.invoke();
            }
            Function0 function02 = c43021uj2.A02;
            if (function02 != null) {
                function02.invoke();
            }
        }
        return C0Es.A00;
    }

    public static Object A07(Object obj, Object obj2) {
        Object value;
        BTP btp;
        BTP btp2 = (BTP) obj2;
        AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) ((C22376Akc) obj).A01;
        CZ3 cz3 = aiBotImmersiveRepository.A04;
        List list = (List) btp2.A00;
        cz3.A02(list);
        C0WC c0wc = aiBotImmersiveRepository.A0B;
        do {
            value = c0wc.getValue();
            BTP btp3 = (BTP) value;
            E6D e6d = (E6D) btp2.A01;
            if (AbstractC26255CaQ.A00(e6d)) {
                btp = btp2;
            } else {
                List list2 = (List) btp3.A00;
                int iA00 = C03S.A00(AnonymousClass177.A1Q(list2, 10));
                if (iA00 < 16) {
                    iA00 = 16;
                }
                LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(iA00);
                Iterator it = list2.iterator();
                while (true) {
                    String str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C23924BRb c23924BRb = (C23924BRb) next;
                    String str2 = c23924BRb.A0I;
                    if (str2 != null || (str2 = c23924BRb.A0D) != null) {
                        str = str2;
                    }
                    linkedHashMapA0s.put(str, next);
                }
                LinkedHashMap linkedHashMapA04 = C05A.A04(linkedHashMapA0s);
                int iA002 = C03S.A00(AnonymousClass177.A1Q(list, 10));
                if (iA002 < 16) {
                    iA002 = 16;
                }
                LinkedHashMap linkedHashMapA0s2 = AbstractC22352AkD.A0s(iA002);
                for (Object obj3 : list) {
                    C23924BRb c23924BRb2 = (C23924BRb) obj3;
                    String str3 = c23924BRb2.A0I;
                    if (str3 == null && (str3 = c23924BRb2.A0D) == null) {
                        str3 = "";
                    }
                    linkedHashMapA0s2.put(str3, obj3);
                }
                linkedHashMapA04.putAll(linkedHashMapA0s2);
                List listA0m = AbstractC12100Xa.A0m(linkedHashMapA04.values());
                String str4 = btp2.A02;
                C24750yX.A0I(e6d, listA0m);
                btp = new BTP(e6d, str4, listA0m);
            }
        } while (!c0wc.AH4(value, btp));
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A08(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C29004Dku.A02(32, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 32);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
            C273418w.A0G(((C27242CrG) c22376Akc.A01).A00);
            EnumC94414bQ enumC94414bQ = EnumC94414bQ.A06;
            C24750yX.A0G(abstractC1519679d, 0);
            Object obj4 = abstractC1519679d.A03;
            Object c4u = obj4 != null ? abstractC1519679d.A01 == enumC94414bQ ? new C4U(obj4) : new C4W(obj4) : new C4V(null, new Throwable("GraphQLResult is null"));
            c29004DkuA00.A00 = 1;
            if (interfaceC17470kTA0m.emit(c4u, c29004DkuA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A09(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C29004Dku.A02(37, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 37);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            if (A01((GraphQLResult) obj, ((MsgrQuicksnapAudienceDataSourceImpl) c22376Akc.A01).A00, c29004DkuA00, A0m(c22376Akc, obj3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0A(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C29004Dku.A02(33, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 33);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            if (A01((GraphQLResult) obj, ((C27242CrG) c22376Akc.A01).A00, c29004DkuA00, A0m(c22376Akc, obj3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0B(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C29004Dku.A02(31, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 31);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            if (A01((GraphQLResult) obj, ((C27242CrG) c22376Akc.A01).A00, c29004DkuA00, A0m(c22376Akc, obj3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0C(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C29004Dku.A02(16, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 16);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            if (A01((GraphQLResult) obj, ((C27147Cpe) c22376Akc.A01).A00, c29004DkuA00, A0m(c22376Akc, obj3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0D(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C29004Dku.A02(44, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 44);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            if (A01((GraphQLResult) obj, ((C27164Cpv) c22376Akc.A01).A00, c29004DkuA00, A0m(c22376Akc, obj3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0E(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C29004Dku.A02(43, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 43);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            if (A01((GraphQLResult) obj, ((C27164Cpv) c22376Akc.A01).A00, c29004DkuA00, A0m(c22376Akc, obj3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0F(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C29004Dku.A02(41, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 41);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            if (A01((GraphQLResult) obj, ((C27163Cpu) c22376Akc.A01).A00, c29004DkuA00, A0m(c22376Akc, obj3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0G(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C29004Dku.A02(40, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 40);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            if (A01((GraphQLResult) obj, ((C27163Cpu) c22376Akc.A01).A00, c29004DkuA00, A0m(c22376Akc, obj3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0H(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C29004Dku.A02(39, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 39);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            if (A01((GraphQLResult) obj, ((C27163Cpu) c22376Akc.A01).A00, c29004DkuA00, A0m(c22376Akc, obj3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0I(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C29004Dku.A02(38, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 38);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            if (A01((GraphQLResult) obj, ((MsgrQuicksnapAudienceDataSourceImpl) c22376Akc.A01).A00, c29004DkuA00, A0m(c22376Akc, obj3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0144 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0J(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        boolean z;
        String str;
        Boolean boolValueOf;
        Integer num;
        String strA00;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C22451Alr.A01(36, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(c22376Akc, interfaceC09350Kg, 36);
            }
        }
        Object obj3 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            CPT cpt = (CPT) obj2;
            if (cpt instanceof C469324p) {
                EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel = (EbTransientAutoRestoreViewModel) c22376Akc.A01;
                ((D9G) C273418w.A0D(ebTransientAutoRestoreViewModel.A05)).A02();
                DMR dmrA0T = AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09);
                FbUserSession fbUserSession = ebTransientAutoRestoreViewModel.A01;
                C469324p c469324p = (C469324p) cpt;
                Set<CLS> set = c469324p.A00;
                boolean z2 = c469324p.A01;
                int iA1X = AbstractC165627oS.A1X(1, fbUserSession, set);
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                if (z2) {
                    linkedHashSetA1B.add(AbstractC26377CcT.A00(C0RG.A0j));
                }
                ArrayList arrayListA1R = AnonymousClass177.A1R(set);
                for (CLS cls : set) {
                    switch (cls.ordinal()) {
                        case 0:
                            num = C0RG.A00;
                            break;
                        case 1:
                            num = C0RG.A0N;
                            break;
                        case 2:
                            num = C0RG.A0C;
                            break;
                        case 3:
                        case 4:
                        case 6:
                        case 7:
                        case 9:
                        default:
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Unsupported type '");
                            sbA0k.append(cls);
                            C18960nH.A0E("RestoreFlowLogger", AnonymousClass001.A0e("' logged in the vd set. Please make sure only supported vd passed in", sbA0k));
                            strA00 = "";
                            continue;
                            arrayListA1R.add(strA00);
                        case 5:
                            num = C0RG.A0Y;
                            break;
                        case 8:
                            num = C0RG.A0u;
                            break;
                        case 10:
                            num = C0RG.A15;
                            break;
                    }
                    strA00 = AbstractC26377CcT.A00(num);
                    arrayListA1R.add(strA00);
                }
                String[] strArr = (String[]) AbstractC061104s.A00(arrayListA1R, linkedHashSetA1B).toArray(new String[iA1X]);
                MarkerEditor markerEditorWithFlow = AbstractC93744aC.A0O(dmrA0T.A03).withFlow(dmrA0T.A02);
                markerEditorWithFlow.annotate("AVAILABLE_VD_TYPES", strArr);
                markerEditorWithFlow.markerEditingCompleted();
                str = "finished loading vd status";
            } else {
                z = false;
                if (C24750yX.areEqual(cpt, C469224n.A00)) {
                    EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel2 = (EbTransientAutoRestoreViewModel) c22376Akc.A01;
                    D9G d9g = (D9G) C273418w.A0D(ebTransientAutoRestoreViewModel2.A05);
                    Long l = d9g.A00;
                    if (l != null) {
                        AbstractC93744aC.A0O(d9g.A01).flowMarkPoint(l.longValue(), "FETCH_RESTORE_OPTIONS_START");
                    }
                    C18960nH.A0E("EbTransientAutoRestoreViewModel", "start to load vd status");
                    AbstractC22357AkI.A0U(ebTransientAutoRestoreViewModel2.A0D).A02();
                } else if (C24750yX.areEqual(cpt, C2u.A00)) {
                    C18960nH.A0E("EbTransientAutoRestoreViewModel", "loading vd status");
                } else {
                    if (!C24750yX.areEqual(cpt, C2t.A00)) {
                        throw C18N.A16();
                    }
                    ((D9G) C273418w.A0D(((EbTransientAutoRestoreViewModel) c22376Akc.A01).A05)).A02();
                    str = "failed to load vd status";
                }
                boolValueOf = Boolean.valueOf(z);
                c22451AlrA00.A00 = 1;
                if (interfaceC17470kTA0m.emit(boolValueOf, c22451AlrA00) == c0ay) {
                    return c0ay;
                }
            }
            C18960nH.A0E("EbTransientAutoRestoreViewModel", str);
            z = true;
            boolValueOf = Boolean.valueOf(z);
            c22451AlrA00.A00 = 1;
            if (interfaceC17470kTA0m.emit(boolValueOf, c22451AlrA00) == c0ay) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0K(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        InterfaceC17470kT interfaceC17470kTA0m;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C29004Dku.A02(7, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 7);
            }
        }
        Object objA01 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            interfaceC17470kTA0m = A0m(c22376Akc, objA01);
            C29067Dmc c29067Dmc = new C29067Dmc(c22376Akc.A01, 5);
            c29004DkuA00.A01 = interfaceC17470kTA0m;
            c29004DkuA00.A00 = 1;
            objA01 = PageKt.A01((AbstractC26039CPi) obj2, c29004DkuA00, c29067Dmc);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            }
            interfaceC17470kTA0m = (InterfaceC17470kT) c29004DkuA00.A01;
            C0AX.A01(objA01);
        }
        c29004DkuA00.A01 = null;
        c29004DkuA00.A00 = 2;
        if (interfaceC17470kTA0m.emit(objA01, c29004DkuA00) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0L(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        InterfaceC17470kT interfaceC17470kTA0m;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C29004Dku.A02(6, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 6);
            }
        }
        Object objA02 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            interfaceC17470kTA0m = A0m(c22376Akc, objA02);
            Function2 function2 = (Function2) c22376Akc.A01;
            c29004DkuA00.A01 = interfaceC17470kTA0m;
            c29004DkuA00.A00 = 1;
            objA02 = ResourceCoroutineExtKt.A02((AbstractC26039CPi) obj2, c29004DkuA00, function2);
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                return C0Es.A00;
            }
            interfaceC17470kTA0m = (InterfaceC17470kT) c29004DkuA00.A01;
            C0AX.A01(objA02);
        }
        c29004DkuA00.A01 = null;
        c29004DkuA00.A00 = 2;
        if (interfaceC17470kTA0m.emit(objA02, c29004DkuA00) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0M(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C29006Dkw.A02(31, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(c22376Akc, interfaceC09350Kg, 31);
            }
        }
        Object obj3 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj3);
            InterfaceC89424Fb interfaceC89424Fb = (InterfaceC89424Fb) c22376Akc.A01;
            InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) c22376Akc.A00;
            C24750yX.A0G(interfaceC17500kW, 1);
            C4a c4a = new C4a();
            c4a.A01 = interfaceC17500kW;
            c4a.A00 = obj2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c29006DkwA00.A00 = 1;
            if (interfaceC89424Fb.Cuo(c4a, c29006DkwA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj3);
                return C0Es.A00;
            }
            C0AX.A01(obj3);
        }
        c29006DkwA00.A00 = 2;
        if (AbstractC43261vF.A00(c29006DkwA00) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0N(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C22451Alr.A01(2, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(c22376Akc, interfaceC09350Kg, 2);
            }
        }
        Object obj3 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            Object objA00 = ((Map) obj2).get(B6P.A00.A00);
            if (objA00 == null) {
                C273418w.A0G(((CSE) c22376Akc.A01).A01);
                objA00 = C27655CzQ.A00(DIO.A00);
            }
            c22451AlrA00.A00 = 1;
            if (interfaceC17470kTA0m.emit(objA00, c22451AlrA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0O(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C22451Alr.A01(48, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(c22376Akc, interfaceC09350Kg, 48);
            }
        }
        Object obj3 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            List listA00 = ((CWG) C273418w.A0D(((AnonymousClass533) c22376Akc.A01).A01)).A00((List) obj2);
            c22451AlrA00.A00 = 1;
            if (interfaceC17470kTA0m.emit(listA00, c22451AlrA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0P(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C29004Dku.A02(12, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 12);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            if (A01((GraphQLResult) obj2, ((C27145Cpc) c22376Akc.A01).A00, c29004DkuA00, A0m(c22376Akc, obj3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0Q(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C29004Dku.A02(13, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 13);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            if (A01((GraphQLResult) obj2, ((C27146Cpd) c22376Akc.A01).A00, c29004DkuA00, A0m(c22376Akc, obj3)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    public static Object A0R(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        Object objA02;
        C22376Akc c22376Akc = (C22376Akc) obj;
        InterfaceC89114Dn interfaceC89114Dn = (InterfaceC89114Dn) obj2;
        NuxLoadingViewData nuxLoadingViewData = (NuxLoadingViewData) c22376Akc.A01;
        if (((C21y) C273418w.A0D(nuxLoadingViewData.A03)).A00 && !C24750yX.areEqual(interfaceC89114Dn, AnonymousClass222.A00) && !C24750yX.areEqual(interfaceC89114Dn, C28107DMd.A00)) {
            if (interfaceC89114Dn instanceof C463522c) {
                if (nuxLoadingViewData.A0J.compareAndSet(false, true) && (objA02 = NuxLoadingViewData.A02((LifecycleOwner) c22376Akc.A00, interfaceC89114Dn, nuxLoadingViewData, interfaceC09350Kg, false)) == C0AY.A02) {
                    return objA02;
                }
            } else {
                if (!C24750yX.areEqual(interfaceC89114Dn, C28106DMc.A00)) {
                    throw C18N.A16();
                }
                NuxLoadingViewData.A08(nuxLoadingViewData);
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0S(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        BRG brgA00;
        Object c4w;
        BTS bts;
        BRG brg;
        Object obj3;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C29004Dku.A02(9, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22376Akc, interfaceC09350Kg, 9);
            }
        }
        Object obj4 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj4);
            List list = (List) obj2;
            C24750yX.A0G(list, 0);
            if (list.isEmpty()) {
                c4w = new C4W(null);
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = list.iterator();
                while (true) {
                    brgA00 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    BTS bts2 = (BTS) ResourceCoroutineExtKt.A01((AbstractC26039CPi) it.next());
                    if (bts2 != null && (obj3 = bts2.A00) != null) {
                        arrayListA0t.add(obj3);
                    }
                }
                if (!arrayListA0t.isEmpty() && (brg = (BRG) AbstractC12100Xa.A0X(arrayListA0t)) != null) {
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator it2 = arrayListA0t.iterator();
                    while (it2.hasNext()) {
                        AbstractC11850Vz.A05(((BRG) it2.next()).A06, arrayListA0t2);
                    }
                    brgA00 = BRG.A00(brg, arrayListA0t2);
                }
                Object btq = null;
                if (brgA00 != null) {
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    for (Object obj5 : list) {
                        if (obj5 instanceof C4U) {
                            arrayListA0t3.add(obj5);
                        }
                    }
                    C4U c4u = (C4U) AbstractC12100Xa.A0X(arrayListA0t3);
                    if (c4u != null && (bts = (BTS) c4u.A00) != null) {
                        btq = bts.A01;
                    }
                    btq = new BTQ(brgA00, btq, list);
                }
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                for (Object obj6 : list) {
                    if (obj6 instanceof C4V) {
                        arrayListA0t4.add(obj6);
                    }
                }
                C4V c4v = (C4V) AbstractC12100Xa.A0V(arrayListA0t4);
                if (c4v != null) {
                    c4w = new C4V(btq, c4v.A01);
                } else {
                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                    for (Object obj7 : list) {
                        if (obj7 instanceof C4W) {
                            arrayListA0t5.add(obj7);
                        }
                    }
                    c4w = (AbstractC12100Xa.A0V(arrayListA0t5) != null || btq == null) ? new C4W(btq) : new C4U(btq);
                }
            }
            c29004DkuA00.A00 = 1;
            if (interfaceC17470kTA0m.emit(c4w, c29004DkuA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj4);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0T(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C22451Alr.A01(49, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(c22376Akc, interfaceC09350Kg, 49);
            }
        }
        Object obj3 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            for (Object obj4 : (List) obj2) {
                ((List) AbstractC22361AkM.A0n(D41.A00.A00((C5qI) obj4), linkedHashMapA10)).add(obj4);
            }
            List<EnumC25962CLi> list = C23148Ay0.A0C;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (EnumC25962CLi enumC25962CLi : list) {
                List list2 = (List) linkedHashMapA10.get(enumC25962CLi);
                if (list2 != null && !list2.isEmpty()) {
                    arrayListA0t.add(new BTS(enumC25962CLi, list2));
                }
            }
            c22451AlrA00.A00 = 1;
            if (interfaceC17470kTA0m.emit(arrayListA0t, c22451AlrA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0U(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        Boolean bool;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C22451Alr.A01(37, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(c22376Akc, interfaceC09350Kg, 37);
            }
        }
        Object obj3 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel = (EbTransientAutoRestoreViewModel) c22376Akc.A01;
            int iOrdinal = ((CK7) obj2).ordinal();
            if (iOrdinal == 2) {
                bool = true;
            } else if (iOrdinal == 3) {
                AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09).A05(C0RG.A01);
                bool = false;
            } else if (iOrdinal == 4) {
                AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09).A08("RESTORE_AUTO_BACKUP_NO_RC_RESULT");
                AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09).A05(C0RG.A01);
                bool = false;
            } else {
                if (iOrdinal != 0 && iOrdinal != 1) {
                    throw C18N.A16();
                }
                bool = null;
            }
            c22451AlrA00.A00 = 1;
            if (interfaceC17470kTA0m.emit(bool, c22451AlrA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0V(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        Boolean bool;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C22451Alr.A01(38, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(c22376Akc, interfaceC09350Kg, 38);
            }
        }
        Object obj3 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel = (EbTransientAutoRestoreViewModel) c22376Akc.A01;
            int iOrdinal = ((CLF) obj2).ordinal();
            if (iOrdinal == 2) {
                bool = true;
            } else if (iOrdinal == 3) {
                AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09).A05(C0RG.A01);
                bool = false;
            } else if (iOrdinal == 4) {
                AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09).A08("RESTORE_BACKUP_BLOCK_STORE_NO_RC_RESULT");
                AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09).A05(C0RG.A01);
                bool = false;
            } else {
                if (iOrdinal != 0 && iOrdinal != 1) {
                    throw C18N.A16();
                }
                bool = null;
            }
            c22451AlrA00.A00 = 1;
            if (interfaceC17470kTA0m.emit(bool, c22451AlrA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0W(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C22460Am0.A02(10, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(c22376Akc, interfaceC09350Kg, 10);
            }
        }
        Object obj3 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(obj3);
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) c22376Akc.A01;
            Set set = (Set) obj2;
            C0GJ c0gj = new C0GJ();
            for (String str : (String[]) c22376Akc.A00) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (AbstractC18140lj.A0c(str, AnonymousClass001.A0h(it), true)) {
                        c0gj.add(str);
                    }
                }
            }
            C0GJ c0gjA04 = C0MC.A04(c0gj);
            if (!c0gjA04.isEmpty()) {
                c22460Am0.A00 = 1;
                if (interfaceC17470kT.emit(c0gjA04, c22460Am0) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0X(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C22460Am0.A02(36, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(c22376Akc, interfaceC09350Kg, 36);
            }
        }
        Object obj3 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            if (((BTD) obj2).A03) {
                AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) c22376Akc.A01;
                boolean z = C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(aiBotCreationViewModel.A03), aiBotCreationViewModel.A02), 72341650292153759L);
                Boolean boolValueOf = Boolean.valueOf(z);
                c22460Am0.A00 = 1;
                if (interfaceC17470kTA0m.emit(boolValueOf, c22460Am0) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    public static Object A0Y(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        switch (i) {
            case 31:
                return A0C(obj2, obj, interfaceC09350Kg);
            case 32:
                C22376Akc c22376Akc = (C22376Akc) obj;
                boolean zA1U = AnonymousClass001.A1U(obj2);
                C23097Ax3 c23097Ax3 = (C23097Ax3) c22376Akc.A01;
                C0WC c0wc = c23097Ax3.A09;
                BSk bSk = (BSk) c0wc.getValue();
                C0VW.A00(null, new BSk(5, bSk.A00, bSk.A02, zA1U), (C0VW) c0wc);
                AbstractC22352AkD.A1W(c23097Ax3.A0B, null, new C23962BSz(zA1U ? null : ((BRG) c22376Akc.A00).A05, 6));
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            default:
                return A0Z(obj2, obj, interfaceC09350Kg, i);
            case 34:
                C22376Akc c22376Akc2 = (C22376Akc) obj;
                AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) obj2;
                if (abstractC26039CPi instanceof C4U) {
                    MsgrQuicksnapArchiveCardViewerFragment msgrQuicksnapArchiveCardViewerFragment = (MsgrQuicksnapArchiveCardViewerFragment) c22376Akc2.A01;
                    if (!msgrQuicksnapArchiveCardViewerFragment.A05) {
                        MsgrQuicksnapArchive msgrQuicksnapArchive = (MsgrQuicksnapArchive) ((C4U) abstractC26039CPi).A00;
                        msgrQuicksnapArchiveCardViewerFragment.A00 = msgrQuicksnapArchive;
                        MsgrQuicksnapArchiveCardViewerFragment.A06((LinearLayout) c22376Akc2.A00, msgrQuicksnapArchiveCardViewerFragment, msgrQuicksnapArchive);
                        msgrQuicksnapArchiveCardViewerFragment.A05 = true;
                        break;
                    }
                } else if (!(abstractC26039CPi instanceof C4V) && !(abstractC26039CPi instanceof C4W)) {
                    throw C18N.A16();
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C22376Akc c22376Akc3 = (C22376Akc) obj;
                C23921BQy c23921BQy = (C23921BQy) obj2;
                List list = c23921BQy.A01;
                int i2 = c23921BQy.A00;
                ((C2JG) c22376Akc3.A00).A06(C22690Apq.A01(list, 22));
                ((C2JG) c22376Akc3.A01).A06(new C22397Akx(i2, 5));
                break;
            case 36:
                return A03(obj2, obj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return A0B(obj2, obj, interfaceC09350Kg);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return A08(obj2, obj, interfaceC09350Kg);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return A0A(obj2, obj, interfaceC09350Kg);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return A09(obj2, obj, interfaceC09350Kg);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A0I(obj2, obj, interfaceC09350Kg);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A0H(obj2, obj, interfaceC09350Kg);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return A0G(obj2, obj, interfaceC09350Kg);
            case 44:
                return A0F(obj2, obj, interfaceC09350Kg);
            case 45:
                return A0E(obj2, obj, interfaceC09350Kg);
            case 46:
                return A0D(obj2, obj, interfaceC09350Kg);
            case 47:
                return A05(obj2, obj);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C22376Akc c22376Akc4 = (C22376Akc) obj;
                AbstractC26039CPi abstractC26039CPi2 = (AbstractC26039CPi) obj2;
                if (abstractC26039CPi2 instanceof C4U) {
                    HT4 ht4 = (HT4) ResourceCoroutineExtKt.A01(abstractC26039CPi2);
                    if (ht4 != null) {
                        C27788D4f c27788D4f = (C27788D4f) c22376Akc4.A01;
                        Collection collection = (Collection) c22376Akc4.A00;
                        if (ht4.A0L(-633418995, BJO.class, 1694301305) != null) {
                            C27788D4f.A00(c27788D4f).A05.addAll(collection);
                            break;
                        }
                    }
                } else if (!(abstractC26039CPi2 instanceof C4V) && !(abstractC26039CPi2 instanceof C4W)) {
                    throw C18N.A16();
                }
                break;
            case 49:
                return A04(obj2, obj);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x01c0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0Z(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) throws Throwable {
        Object obj3;
        C0AY c0ay;
        Object objEmit;
        Object obj4;
        switch (i) {
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C22376Akc c22376Akc = (C22376Akc) obj2;
                if (C28995Dkl.A00(12, interfaceC09350Kg)) {
                    C28995Dkl c28995Dkl = (C28995Dkl) interfaceC09350Kg;
                    int i2 = c28995Dkl.A00;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c28995Dkl.A00 = i2 - Integer.MIN_VALUE;
                    } else {
                        c28995Dkl = new C28995Dkl(c22376Akc, interfaceC09350Kg, 12);
                    }
                    obj4 = c28995Dkl.A02;
                    c0ay = C0AY.A02;
                    int i3 = c28995Dkl.A00;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj4);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj4);
                        JGU jgu = (JGU) obj;
                        if (!(jgu instanceof C25860CHg)) {
                            throw A0l(jgu);
                        }
                        objEmit = A0j(jgu, c28995Dkl, interfaceC17470kTA0m);
                        if (objEmit == c0ay) {
                            return c0ay;
                        }
                    }
                }
                return C0Es.A00;
            case 51:
                C22376Akc c22376Akc2 = (C22376Akc) obj2;
                if (C28995Dkl.A00(13, interfaceC09350Kg)) {
                    C28995Dkl c28995Dkl2 = (C28995Dkl) interfaceC09350Kg;
                    int i4 = c28995Dkl2.A00;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c28995Dkl2.A00 = i4 - Integer.MIN_VALUE;
                    } else {
                        c28995Dkl2 = new C28995Dkl(c22376Akc2, interfaceC09350Kg, 13);
                    }
                    obj4 = c28995Dkl2.A02;
                    c0ay = C0AY.A02;
                    int i5 = c28995Dkl2.A00;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj4);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0m2 = A0m(c22376Akc2, obj4);
                        JGU jgu2 = (JGU) obj;
                        if (!(jgu2 instanceof C25860CHg)) {
                            throw A0l(jgu2);
                        }
                        objEmit = A0j(jgu2, c28995Dkl2, interfaceC17470kTA0m2);
                        if (objEmit == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 52:
                return A0i(obj, interfaceC09350Kg, obj2);
            case 53:
                C22376Akc c22376Akc3 = (C22376Akc) obj2;
                if (C28995Dkl.A00(17, interfaceC09350Kg)) {
                    C28995Dkl c28995Dkl3 = (C28995Dkl) interfaceC09350Kg;
                    int i6 = c28995Dkl3.A00;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c28995Dkl3.A00 = i6 - Integer.MIN_VALUE;
                    } else {
                        c28995Dkl3 = new C28995Dkl(c22376Akc3, interfaceC09350Kg, 17);
                    }
                    obj4 = c28995Dkl3.A02;
                    c0ay = C0AY.A02;
                    int i7 = c28995Dkl3.A00;
                    if (i7 != 0) {
                        if (i7 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj4);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0m3 = A0m(c22376Akc3, obj4);
                        JGU jgu3 = (JGU) obj;
                        if (!(jgu3 instanceof C25860CHg)) {
                            throw A0l(jgu3);
                        }
                        objEmit = A0j(jgu3, c28995Dkl3, interfaceC17470kTA0m3);
                        if (objEmit == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 54:
                C22376Akc c22376Akc4 = (C22376Akc) obj2;
                if (C29007Dkx.A03(47, interfaceC09350Kg)) {
                    C29007Dkx c29007Dkx = (C29007Dkx) interfaceC09350Kg;
                    int i8 = c29007Dkx.A00;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c29007Dkx.A00 = i8 - Integer.MIN_VALUE;
                    } else {
                        c29007Dkx = new C29007Dkx(c22376Akc4, interfaceC09350Kg, 47);
                    }
                    obj3 = c29007Dkx.A03;
                    c0ay = C0AY.A02;
                    int i9 = c29007Dkx.A00;
                    if (i9 != 0) {
                        if (i9 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0m4 = A0m(c22376Akc4, obj3);
                        if (!((C23105AxC) c22376Akc4.A01).A02) {
                            c29007Dkx.A00 = 1;
                            objEmit = interfaceC17470kTA0m4.emit(obj, c29007Dkx);
                            if (objEmit == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 55:
                return A0h(obj, interfaceC09350Kg, obj2);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return A0d(obj, interfaceC09350Kg, obj2);
            case 57:
                return A0b(obj, interfaceC09350Kg, obj2);
            case 58:
                return A0k(interfaceC09350Kg, obj2);
            case 59:
                return A0c(obj, interfaceC09350Kg, obj2);
            case 60:
                return A0e(obj, interfaceC09350Kg, obj2);
            case 61:
                C22376Akc c22376Akc5 = (C22376Akc) obj2;
                if (C43307Kcp.A01(16, interfaceC09350Kg)) {
                    C43307Kcp c43307Kcp = (C43307Kcp) interfaceC09350Kg;
                    int i10 = c43307Kcp.A00;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp.A00 = i10 - Integer.MIN_VALUE;
                    } else {
                        c43307Kcp = new C43307Kcp(c22376Akc5, interfaceC09350Kg, 16);
                    }
                    obj3 = c43307Kcp.A02;
                    c0ay = C0AY.A02;
                    int i11 = c43307Kcp.A00;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0m5 = A0m(c22376Akc5, obj3);
                        JGU jguA03 = DAw.A03((JGU) obj);
                        c43307Kcp.A00 = 1;
                        objEmit = interfaceC17470kTA0m5.emit(jguA03, c43307Kcp);
                        if (objEmit == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 62:
                return A0f(obj, interfaceC09350Kg, obj2);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return A0g(obj, interfaceC09350Kg, obj2);
            case 64:
                C22376Akc c22376Akc6 = (C22376Akc) obj2;
                if (C43307Kcp.A01(19, interfaceC09350Kg)) {
                    C43307Kcp c43307Kcp2 = (C43307Kcp) interfaceC09350Kg;
                    int i12 = c43307Kcp2.A00;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp2.A00 = i12 - Integer.MIN_VALUE;
                    } else {
                        c43307Kcp2 = new C43307Kcp(c22376Akc6, interfaceC09350Kg, 19);
                    }
                    obj3 = c43307Kcp2.A02;
                    c0ay = C0AY.A02;
                    int i13 = c43307Kcp2.A00;
                    if (i13 != 0) {
                        if (i13 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0m6 = A0m(c22376Akc6, obj3);
                        JGU jguA032 = DAw.A03((JGU) obj);
                        c43307Kcp2.A00 = 1;
                        objEmit = interfaceC17470kTA0m6.emit(jguA032, c43307Kcp2);
                        if (objEmit == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0a(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C22460Am0.A02(21, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(c22376Akc, interfaceC09350Kg, 21);
            }
        }
        Object obj2 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj2);
            C27601CyO c27601CyO = (C27601CyO) c22376Akc.A01;
            Set set = c27601CyO.A00;
            ArrayList arrayListA0y = AbstractC22356AkH.A0y(set);
            Iterator it = set.iterator();
            while (it.hasNext()) {
                Object obj3 = c27601CyO.A05.get(it.next());
                if (obj3 != null) {
                    arrayListA0y.add(obj3);
                }
            }
            c22460Am0.A00 = 1;
            if (interfaceC17470kTA0m.emit(arrayListA0y, c22460Am0) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj2);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0b(Object obj, InterfaceC09350Kg interfaceC09350Kg, Object obj2) {
        C43307Kcp c43307Kcp;
        HT4 ht4A0I;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        String strA0o;
        Uri uri;
        String strA0t;
        String strA0t2;
        String strA0t3;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C43307Kcp.A01(7, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(c22376Akc, interfaceC09350Kg, 7);
            }
        }
        Object obj3 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            Object obj4 = ((C0AW) obj).value;
            boolean z = !(obj4 instanceof C0AK);
            ArrayList arrayListA0y = null;
            D90 d90 = (D90) C273418w.A0D(((C27196CqR) c22376Akc.A01).A01);
            boolean zIsMarkerOn = C273418w.A0C(d90.A02).isMarkerOn(755121316);
            if (z) {
                if (zIsMarkerOn) {
                    C273418w.A0C(d90.A02).markerPoint(755121316, "fetch_locked_stickers_end");
                }
                if (obj4 instanceof C0AK) {
                    obj4 = null;
                }
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj4;
                if (interfaceC50532OXf != null && (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null && (ht4A0J = C18N.A0J(ht4A0I, B7I.class, -1439954929, 1368015089)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, B7H.class, -860216939, 1316418916)) != null) {
                    ImmutableList immutableListA0a = ht4A0J2.A0a(-2008199511, B7G.class);
                    arrayListA0y = AbstractC22356AkH.A0y(immutableListA0a);
                    Iterator<E> it = immutableListA0a.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        if (ht4A0V != null && (ht4A0J3 = C18N.A0J(ht4A0V, B7F.class, 1457830152, 414471452)) != null && (strA0o = ht4A0J3.A0o()) != null && (uri = Uri.parse(strA0o)) != null && (strA0t = ht4A0V.A0t(-1165879912)) != null) {
                            String strValueOf = String.valueOf(ht4A0V.getIntValue(-2113011004));
                            HT4 ht4A0J4 = C18N.A0J(ht4A0V, B7E.class, -233188745, 491569308);
                            if (ht4A0J4 == null || (strA0t2 = ht4A0J4.A0t(2065770551)) == null) {
                                strA0t2 = "";
                            }
                            String strA0t4 = ht4A0V.A0t(1177847603);
                            if (strA0t4 != null && (strA0t3 = ht4A0V.A0t(-1136237264)) != null) {
                                BQK bqk = new BQK();
                                bqk.A02 = strA0t;
                                bqk.A00 = strValueOf;
                                bqk.A06 = false;
                                bqk.A04 = null;
                                bqk.A05 = strA0t2;
                                bqk.A03 = strA0t4;
                                bqk.A01 = strA0t3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0y.add(new BTS(uri, bqk));
                            }
                        }
                    }
                }
            } else if (zIsMarkerOn) {
                C273418w.A0C(d90.A02).markerPoint(755121316, "fetch_locked_stickers_failed");
                D90.A01(d90, (short) 3);
            }
            c43307Kcp.A00 = 1;
            if (interfaceC17470kTA0m.emit(arrayListA0y, c43307Kcp) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0129  */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0kr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0c(Object obj, InterfaceC09350Kg interfaceC09350Kg, Object obj2) {
        C43307Kcp c43307Kcp;
        ?? A0t;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C43307Kcp.A01(13, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(c22376Akc, interfaceC09350Kg, 13);
            }
        }
        Object obj3 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            CUN cun = (CUN) c22376Akc.A01;
            C273418w.A0G(cun.A01);
            FbUserSession fbUserSession = cun.A00;
            ECS ecs = (ECS) ((MailboxNullable) obj).value;
            C24750yX.A0G(fbUserSession, 0);
            if (ecs == null) {
                A0t = C17700kr.A00;
            } else {
                C066307b c066307bA14 = AbstractC22359AkK.A14(ecs);
                A0t = AnonymousClass001.A0t();
                Iterator it = c066307bA14.iterator();
                while (it.hasNext()) {
                    int iA03 = AbstractC22352AkD.A03(it);
                    String strA0p = AbstractC22357AkI.A0p(ecs, iA03);
                    C24750yX.A0C(strA0p);
                    Uri uriA00 = A00(strA0p);
                    if (uriA00 != null) {
                        String strA0q = AbstractC22357AkI.A0q(ecs, iA03);
                        C24750yX.A0C(strA0q);
                        EnumC118355hZ[] enumC118355hZArrValues = EnumC118355hZ.values();
                        int length = enumC118355hZArrValues.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 < length) {
                                EnumC118355hZ enumC118355hZ = enumC118355hZArrValues[i3];
                                if (C24750yX.areEqual(enumC118355hZ.value, strA0q)) {
                                    String strA0t = AbstractC22357AkI.A0t(ecs, iA03);
                                    C24750yX.A0C(strA0t);
                                    Uri uriA002 = A00(strA0t);
                                    if (uriA002 != null) {
                                        String strA0u = AbstractC22357AkI.A0u(ecs, iA03);
                                        C24750yX.A0C(strA0u);
                                        EnumC118355hZ[] enumC118355hZArrValues2 = EnumC118355hZ.values();
                                        int length2 = enumC118355hZArrValues2.length;
                                        int i4 = 0;
                                        while (true) {
                                            if (i4 < length2) {
                                                EnumC118355hZ enumC118355hZ2 = enumC118355hZArrValues2[i4];
                                                if (C24750yX.areEqual(enumC118355hZ2.value, strA0u)) {
                                                    int iA07 = (int) AbstractC22353AkE.A07(ecs, iA03, 0);
                                                    EnumC113145Sj enumC113145SjA00 = EnumC113145Sj.A00.A00(iA07);
                                                    String strA0s = AbstractC22357AkI.A0s(ecs, iA03);
                                                    Uri uriA003 = strA0s != null ? A00(strA0s) : null;
                                                    Long nullableLong = ecs.mResultSet.getNullableLong(iA03, 5);
                                                    String string = ecs.mResultSet.getString(iA03, 10);
                                                    Uri uriA004 = string != null ? A00(string) : null;
                                                    Long nullableLong2 = ecs.mResultSet.getNullableLong(iA03, 9);
                                                    String strA0w = AbstractC22357AkI.A0w(ecs, iA03);
                                                    C24750yX.A0C(strA0w);
                                                    String strA16 = AbstractC93734aB.A16(ecs, iA03, 13);
                                                    if (strA16 == null) {
                                                        strA16 = AbstractC93744aC.A0s(uriA00);
                                                    }
                                                    A0t.add(new C39274Il3(uriA00, uriA003, uriA002, uriA004, enumC118355hZ, enumC118355hZ2, enumC113145SjA00, nullableLong, nullableLong2, strA0w, strA16, iA07, (int) ecs.mResultSet.getLong(iA03, 12)));
                                                } else {
                                                    i4++;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                }
            }
            List listA00 = C22559Ane.A00(A0t, 22);
            c43307Kcp.A00 = 1;
            if (interfaceC17470kTA0m.emit(listA00, c43307Kcp) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00f6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00f7  */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0d(Object obj, InterfaceC09350Kg interfaceC09350Kg, Object obj2) {
        C43307Kcp c43307Kcp;
        Object objA0y;
        HT4 ht4A0I;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        String strA0t;
        String strA0t2;
        String strA0t3;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C43307Kcp.A01(6, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(c22376Akc, interfaceC09350Kg, 6);
            }
        }
        Object obj3 = c43307Kcp.A02;
        Object obj4 = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            Object obj5 = ((C0AW) obj).value;
            boolean z = obj5 instanceof C0AK;
            if (!z) {
                if (z) {
                    obj5 = null;
                }
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj5;
                if (interfaceC50532OXf != null && (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null && (ht4A0J = C18N.A0J(ht4A0I, B7C.class, -1439954929, -726556012)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, B7B.class, -860216939, 1598561260)) != null) {
                    ImmutableList immutableListA0a = ht4A0J2.A0a(1085631745, B7A.class);
                    objA0y = AbstractC22356AkH.A0y(immutableListA0a);
                    Iterator<E> it = immutableListA0a.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        if (ht4A0V != null && (strA0t = ht4A0V.A0t(-1165879912)) != null) {
                            String strValueOf = String.valueOf(ht4A0V.getIntValue(-2113011004));
                            TreeJNI treeJNIA0L = ht4A0V.A0L(-233188745, B79.class, 720557288);
                            if (treeJNIA0L != null) {
                                boolean booleanValue = treeJNIA0L.getBooleanValue(1554929005);
                                String strA0t4 = ht4A0V.A0t(-1539189755);
                                if (strA0t4 != null) {
                                    HT4 ht4A0J3 = C18N.A0J(ht4A0V, B79.class, -233188745, 720557288);
                                    if (ht4A0J3 == null || (strA0t2 = ht4A0J3.A0t(2065770551)) == null) {
                                        strA0t2 = "";
                                    }
                                    String strA0t5 = ht4A0V.A0t(1177847603);
                                    if (strA0t5 != null && (strA0t3 = ht4A0V.A0t(-1136237264)) != null) {
                                        BQK bqk = new BQK();
                                        bqk.A02 = strA0t;
                                        bqk.A00 = strValueOf;
                                        bqk.A06 = booleanValue;
                                        bqk.A04 = strA0t4;
                                        bqk.A05 = strA0t2;
                                        bqk.A03 = strA0t5;
                                        bqk.A01 = strA0t3;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        objA0y.add(bqk);
                                    }
                                }
                            }
                        }
                    }
                }
                c43307Kcp.A00 = 1;
                if (interfaceC17470kTA0m.emit(objA0y, c43307Kcp) == obj4) {
                }
            } else {
                objA0y = C17700kr.A00;
                c43307Kcp.A00 = 1;
                if (interfaceC17470kTA0m.emit(objA0y, c43307Kcp) == obj4) {
                    return obj4;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0e(Object obj, InterfaceC09350Kg interfaceC09350Kg, Object obj2) {
        C43307Kcp c43307Kcp;
        HT4 ht4A0J;
        HT4 ht4;
        HT4 ht4A0N;
        HT4 ht4A0J2;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C43307Kcp.A01(15, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(c22376Akc, interfaceC09350Kg, 15);
            }
        }
        Object obj3 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            Object c39433Iox = (JGU) obj;
            if (c39433Iox instanceof C25860CHg) {
                HT4 ht42 = (HT4) JGU.A01(c39433Iox);
                C25876CHw c25876CHwA00 = null;
                if (ht42 == null || (ht4A0J = C18N.A0J(ht42, C23823BNc.class, 1936212282, 1866505406)) == null || (ht4 = (HT4) AbstractC12100Xa.A0W(AbstractC22354AkF.A0q(ht4A0J, C23822BNb.class, 794488652))) == null || (ht4A0N = AbstractC22353AkE.A0N(ht4, C23821BNa.class, 424317739)) == null || (ht4A0J2 = C18N.A0J(ht4A0N, BNZ.class, -340323263, 61501034)) == null) {
                    c39433Iox = new C39433Iox(c25876CHwA00);
                } else {
                    HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0J2, BNY.class, 1313030311, 1928437806, -274905698);
                    if (ht4A0O != null) {
                        String strA0t = ht4A0O.A0t(-1857640538);
                        if (strA0t != null) {
                            String strA0t2 = ht4A0O.A0t(1847552473);
                            c39433Iox = new C25860CHg(new BTO(strA0t2 != null ? AbstractC18180ln.A0g(strA0t2) : null, strA0t, ht4A0O.A0t(762863301)));
                        }
                    }
                    HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J2, BNX.class, -1846203315, 751331622, -2114384803);
                    if (ht4A0O2 != null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("code: ");
                        c25876CHwA00 = C25876CHw.A00(ht4A0O2, AbstractC22363AkO.A0i(ht4A0O2, BNW.class, -1520478730), sbA0k);
                    }
                    c39433Iox = new C39433Iox(c25876CHwA00);
                }
            } else if (!(c39433Iox instanceof C39433Iox)) {
                throw C18N.A16();
            }
            c43307Kcp.A00 = 1;
            if (interfaceC17470kTA0m.emit(c39433Iox, c43307Kcp) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0f(Object obj, InterfaceC09350Kg interfaceC09350Kg, Object obj2) {
        C43307Kcp c43307Kcp;
        Object objA00;
        Object c39433Iox;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        String strA0t;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C43307Kcp.A01(17, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(c22376Akc, interfaceC09350Kg, 17);
            }
        }
        Object obj3 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            JGU jgu = (JGU) obj;
            if (jgu instanceof C25860CHg) {
                HT4 ht4 = (HT4) JGU.A01(jgu);
                objA00 = null;
                if (ht4 != null && (ht4A0J = C18N.A0J(ht4, BNU.class, 145842664, 528048637)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, BNT.class, -340323263, -651884392)) != null) {
                    HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0J2, BNS.class, 1953093870, -1615134667, -567171197);
                    if (ht4A0O != null) {
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0O, BNR.class, -413102376, -373527571);
                        String str = "";
                        if (!immutableListA0x.isEmpty() && (ht4A0J3 = C18N.A0J((HT4) AbstractC12100Xa.A0U(immutableListA0x), BNQ.class, 3556653, -130419528)) != null && (strA0t = ht4A0J3.A0t(-340323263)) != null) {
                            str = strA0t;
                        }
                        c39433Iox = new C25860CHg(new BTO((Long) null, str, (String) null));
                        c43307Kcp.A00 = 1;
                        if (interfaceC17470kTA0m.emit(c39433Iox, c43307Kcp) == c0ay) {
                            return c0ay;
                        }
                    } else {
                        HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J2, BNP.class, 760588390, 1926034815, 465414416);
                        if (ht4A0O2 != null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("code: ");
                            objA00 = C25876CHw.A00(ht4A0O2, AbstractC22363AkO.A0i(ht4A0O2, BNO.class, 852057037), sbA0k);
                        }
                    }
                }
            } else {
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                objA00 = ((C39433Iox) jgu).A00;
            }
            c39433Iox = new C39433Iox(objA00);
            c43307Kcp.A00 = 1;
            if (interfaceC17470kTA0m.emit(c39433Iox, c43307Kcp) == c0ay) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0g(Object obj, InterfaceC09350Kg interfaceC09350Kg, Object obj2) {
        C43307Kcp c43307Kcp;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C43307Kcp.A01(18, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(c22376Akc, interfaceC09350Kg, 18);
            }
        }
        Object obj3 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            Object c39433Iox = (JGU) obj;
            if (c39433Iox instanceof C25860CHg) {
                HT4 ht4 = (HT4) JGU.A01(c39433Iox);
                C25876CHw c25876CHwA00 = null;
                if (ht4 == null || (ht4A0J = C18N.A0J(ht4, BO2.class, 1294434106, -940094462)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, BO1.class, -340323263, -202433327)) == null) {
                    c39433Iox = new C39433Iox(c25876CHwA00);
                } else {
                    HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0J2, BO0.class, 1313030311, 1928437806, -1688511817);
                    if (ht4A0O != null) {
                        String strA0t = ht4A0O.A0t(-1857640538);
                        if (strA0t != null) {
                            String strA0t2 = ht4A0O.A0t(1847552473);
                            c39433Iox = new C25860CHg(new BTO(strA0t2 != null ? AbstractC18180ln.A0g(strA0t2) : null, strA0t, ht4A0O.A0t(762863301)));
                        }
                    }
                    HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J2, C23846BNz.class, -1846203315, 751331622, -1811580855);
                    if (ht4A0O2 != null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("code: ");
                        c25876CHwA00 = C25876CHw.A00(ht4A0O2, AbstractC22363AkO.A0i(ht4A0O2, C23845BNy.class, -57929687), sbA0k);
                    }
                    c39433Iox = new C39433Iox(c25876CHwA00);
                }
            } else if (!(c39433Iox instanceof C39433Iox)) {
                throw C18N.A16();
            }
            c43307Kcp.A00 = 1;
            if (interfaceC17470kTA0m.emit(c39433Iox, c43307Kcp) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0h(Object obj, InterfaceC09350Kg interfaceC09350Kg, Object obj2) {
        C28997Dkn c28997Dkn;
        InterfaceC17470kT interfaceC17470kTA0m;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C28997Dkn.A00(10, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(c22376Akc, interfaceC09350Kg, 10);
            }
        }
        Object obj3 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            long j = ((DUV) c22376Akc.A01).A01;
            c28997Dkn.A01 = obj;
            c28997Dkn.A02 = interfaceC17470kTA0m;
            c28997Dkn.A00 = 1;
            if (AbstractC43451vZ.A01(c28997Dkn, j) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj3);
                return C0Es.A00;
            }
            interfaceC17470kTA0m = (InterfaceC17470kT) c28997Dkn.A02;
            obj = c28997Dkn.A01;
            C0AX.A01(obj3);
        }
        c28997Dkn.A01 = null;
        c28997Dkn.A02 = null;
        c28997Dkn.A00 = 2;
        if (interfaceC17470kTA0m.emit(obj, c28997Dkn) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0i(Object obj, InterfaceC09350Kg interfaceC09350Kg, Object obj2) throws Throwable {
        C28995Dkl c28995Dkl;
        C22376Akc c22376Akc = (C22376Akc) obj2;
        if (C28995Dkl.A00(15, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(c22376Akc, interfaceC09350Kg, 15);
            }
        }
        Object obj3 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj3);
            JGU jgu = (JGU) obj;
            if (!(jgu instanceof C25860CHg)) {
                throw A0l(jgu);
            }
            String str = ((BTO) ((C25860CHg) jgu).A00).A01;
            c28995Dkl.A00 = 1;
            if (interfaceC17470kTA0m.emit(str, c28995Dkl) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    @NeverInline
    public static Object A0j(Object obj, C28995Dkl c28995Dkl, InterfaceC17470kT interfaceC17470kT) {
        BTO bto = (BTO) ((C25860CHg) obj).A00;
        BTR btr = new BTR(bto.A01, (Long) bto.A00);
        c28995Dkl.A00 = 1;
        return interfaceC17470kT.emit(btr, c28995Dkl);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0k(InterfaceC09350Kg interfaceC09350Kg, Object obj) {
        C43307Kcp c43307Kcp;
        C22376Akc c22376Akc = (C22376Akc) obj;
        if (C43307Kcp.A01(11, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(c22376Akc, interfaceC09350Kg, 11);
            }
        }
        Object obj2 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0m = A0m(c22376Akc, obj2);
            Collection collectionValues = ((CXW) c22376Akc.A01).A03.values();
            C24750yX.A0C(collectionValues);
            List listA00 = C22559Ane.A00(collectionValues, 21);
            c43307Kcp.A00 = 1;
            if (interfaceC17470kTA0m.emit(listA00, c43307Kcp) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj2);
        }
        return C0Es.A00;
    }

    public static Throwable A0l(Object obj) {
        return obj instanceof C39433Iox ? MetaAiThreadSummaryRepository.A02((CQD) ((C39433Iox) obj).A00) : new C0zg();
    }

    @NeverInline
    public static InterfaceC17470kT A0m(C22376Akc c22376Akc, Object obj) {
        C0AX.A01(obj);
        return (InterfaceC17470kT) c22376Akc.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0n(BTP btp, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        C22376Akc c22376Akc;
        C22376Akc c22376Akc2;
        if (C22460Am0.A02(40, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 40);
            }
        }
        Object obj = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            boolean zA1a = AbstractC22353AkE.A1a(btp.A00);
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A00;
            if (zA1a) {
                BTP btpA00 = BTP.A00();
                c22460Am0.A01 = this;
                c22460Am0.A00 = 2;
                if (interfaceC17470kT.emit(btpA00, c22460Am0) == c0ay) {
                    return c0ay;
                }
                c22376Akc = this;
                C27840D9e c27840D9e = (C27840D9e) c22376Akc.A01;
                AbstractC22357AkI.A0O(c27840D9e.A03).A0C("graphql_query_failure");
                AbstractC22357AkI.A0O(c27840D9e.A03).A0D("graphql_query_failure");
                C81093pf c81093pfA0O = AbstractC22357AkI.A0O(c27840D9e.A03);
                Integer num = C0RG.A01;
                c81093pfA0O.A09(num);
                AbstractC22357AkI.A0O(c27840D9e.A03).A0A(num);
            } else {
                c22460Am0.A01 = this;
                c22460Am0.A00 = 1;
                if (interfaceC17470kT.emit(btp, c22460Am0) == c0ay) {
                    return c0ay;
                }
                c22376Akc2 = this;
                C27840D9e c27840D9e2 = (C27840D9e) c22376Akc2.A01;
                AbstractC22357AkI.A0O(c27840D9e2.A03).A0C("graphql_query_success");
                AbstractC22357AkI.A0O(c27840D9e2.A03).A0D("graphql_query_success");
            }
        } else if (i2 == 1) {
            c22376Akc2 = (C22376Akc) c22460Am0.A01;
            C0AX.A01(obj);
            C27840D9e c27840D9e22 = (C27840D9e) c22376Akc2.A01;
            AbstractC22357AkI.A0O(c27840D9e22.A03).A0C("graphql_query_success");
            AbstractC22357AkI.A0O(c27840D9e22.A03).A0D("graphql_query_success");
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            c22376Akc = (C22376Akc) c22460Am0.A01;
            C0AX.A01(obj);
            C27840D9e c27840D9e3 = (C27840D9e) c22376Akc.A01;
            AbstractC22357AkI.A0O(c27840D9e3.A03).A0C("graphql_query_failure");
            AbstractC22357AkI.A0O(c27840D9e3.A03).A0D("graphql_query_failure");
            C81093pf c81093pfA0O2 = AbstractC22357AkI.A0O(c27840D9e3.A03);
            Integer num2 = C0RG.A01;
            c81093pfA0O2.A09(num2);
            AbstractC22357AkI.A0O(c27840D9e3.A03).A0A(num2);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0o(BTP btp, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        LinkedHashMap linkedHashMapA10;
        BTP btp2;
        C22376Akc c22376Akc;
        List list;
        if (C22613AoX.A03(21, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 21);
            }
        }
        Object obj = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C27840D9e c27840D9e = (C27840D9e) this.A01;
            BTP btp3 = c27840D9e.A04;
            if (btp3 == null || (list = (List) btp3.A00) == null) {
                linkedHashMapA10 = C18N.A10();
            } else {
                LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list));
                for (Object obj2 : list) {
                    linkedHashMapA0s.put(((C23924BRb) obj2).A0B, obj2);
                }
                linkedHashMapA10 = C05A.A04(linkedHashMapA0s);
            }
            List list2 = (List) btp.A00;
            LinkedHashMap linkedHashMapA0s2 = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list2));
            for (Object obj3 : list2) {
                linkedHashMapA0s2.put(((C23924BRb) obj3).A0B, obj3);
            }
            linkedHashMapA10.putAll(linkedHashMapA0s2);
            BTP btp4 = c27840D9e.A04;
            if (btp4 != null) {
                List listA0m = AbstractC12100Xa.A0m(linkedHashMapA10.values());
                String str = btp.A02;
                E6D e6d = (E6D) btp4.A01;
                C24750yX.A0I(e6d, listA0m);
                btp2 = new BTP(e6d, str, listA0m);
            } else {
                btp2 = btp;
            }
            c27840D9e.A04 = btp2;
            BTP btpA00 = C27840D9e.A00(c27840D9e, false);
            c27840D9e.A04 = btpA00;
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A00;
            if (btpA00 == null) {
                throw AnonymousClass001.A0O();
            }
            C22613AoX.A01(this, btp, c22613AoXA00, 1);
            if (interfaceC17470kT.emit(btpA00, c22613AoXA00) == c0ay) {
                return c0ay;
            }
            c22376Akc = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            btp = (BTP) c22613AoXA00.A02;
            c22376Akc = (C22376Akc) c22613AoXA00.A01;
            C0AX.A01(obj);
        }
        C27840D9e.A03(btp, (C27840D9e) c22376Akc.A01);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0p(BTP btp, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        C22376Akc c22376Akc;
        List list;
        if (C22460Am0.A02(41, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 41);
            }
        }
        Object obj = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C27840D9e c27840D9e = (C27840D9e) this.A01;
            c27840D9e.A04 = btp;
            BTP btpA00 = C27840D9e.A00(c27840D9e, true);
            c27840D9e.A04 = btpA00;
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A00;
            if (btpA00 == null) {
                throw AnonymousClass001.A0O();
            }
            c22460Am0.A01 = this;
            c22460Am0.A00 = 1;
            if (interfaceC17470kT.emit(btpA00, c22460Am0) == c0ay) {
                return c0ay;
            }
            c22376Akc = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c22376Akc = (C22376Akc) c22460Am0.A01;
            C0AX.A01(obj);
        }
        C27840D9e c27840D9e2 = (C27840D9e) c22376Akc.A01;
        BTP btp2 = c27840D9e2.A04;
        if (btp2 == null || (list = (List) btp2.A00) == null || !AbstractC165607oQ.A1b(list)) {
            AbstractC22357AkI.A0O(c27840D9e2.A03).A0C("graphql_query_failure");
            AbstractC22357AkI.A0O(c27840D9e2.A03).A09(C0RG.A01);
        } else {
            AbstractC22357AkI.A0O(c27840D9e2.A03).A0C("graphql_query_success");
            C27840D9e.A03(c27840D9e2.A04, c27840D9e2);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0q(BTP btp, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        Object objEmit;
        List list;
        C22376Akc c22376Akc;
        if (C22460Am0.A02(42, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 42);
            }
        }
        Object obj = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            boolean zA1a = AbstractC22353AkE.A1a(btp.A00);
            C27840D9e c27840D9e = (C27840D9e) this.A01;
            if (zA1a) {
                BTP btp2 = c27840D9e.A04;
                if (btp2 == null || (list = (List) btp2.A00) == null || list.isEmpty()) {
                    InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A00;
                    BTP btpA00 = BTP.A00();
                    c22460Am0.A00 = 3;
                    objEmit = interfaceC17470kT.emit(btpA00, c22460Am0);
                } else {
                    BTP btpA002 = C27840D9e.A00(c27840D9e, true);
                    c27840D9e.A04 = btpA002;
                    if (btpA002 != null) {
                        InterfaceC17470kT interfaceC17470kT2 = (InterfaceC17470kT) this.A00;
                        c22460Am0.A00 = 2;
                        objEmit = interfaceC17470kT2.emit(btpA002, c22460Am0);
                    }
                }
                if (objEmit == c0ay) {
                    return c0ay;
                }
            } else {
                c27840D9e.A04 = btp;
                BTP btpA003 = C27840D9e.A00(c27840D9e, true);
                c27840D9e.A04 = btpA003;
                InterfaceC17470kT interfaceC17470kT3 = (InterfaceC17470kT) this.A00;
                if (btpA003 == null) {
                    throw AnonymousClass001.A0O();
                }
                c22460Am0.A01 = this;
                c22460Am0.A00 = 1;
                if (interfaceC17470kT3.emit(btpA003, c22460Am0) == c0ay) {
                    return c0ay;
                }
                c22376Akc = this;
                C27840D9e c27840D9e2 = (C27840D9e) c22376Akc.A01;
                C27840D9e.A03(c27840D9e2.A04, c27840D9e2);
            }
        } else if (i2 == 1) {
            c22376Akc = (C22376Akc) c22460Am0.A01;
            C0AX.A01(obj);
            C27840D9e c27840D9e22 = (C27840D9e) c22376Akc.A01;
            C27840D9e.A03(c27840D9e22.A04, c27840D9e22);
        } else {
            if (i2 != 2 && i2 != 3) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x01c1 A[RETURN] */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        CommunityCategory communityCategory;
        C33891cx c33891cx;
        boolean z;
        C22460Am0 c22460Am0;
        Object obj2;
        C0AY c0ay;
        int i;
        InterfaceC17470kT interfaceC17470kT;
        C22460Am0 c22460Am02;
        List listA01;
        C22460Am0 c22460Am03;
        Object objEmit;
        InterfaceC17470kT interfaceC17470kT2;
        C22460Am0 c22460Am04;
        List list;
        C22451Alr c22451Alr;
        int i2 = this.f858$t;
        switch (i2) {
            case 0:
                return A0W(this, obj, interfaceC09350Kg);
            case 1:
                if (C22460Am0.A02(16, interfaceC09350Kg)) {
                    C22460Am0 c22460Am05 = (C22460Am0) interfaceC09350Kg;
                    int i3 = c22460Am05.A00;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c22460Am05.A00 = i3 - Integer.MIN_VALUE;
                        c22460Am0 = c22460Am05;
                    } else {
                        c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 16);
                    }
                    obj2 = c22460Am0.A02;
                    c0ay = C0AY.A02;
                    int i4 = c22460Am0.A00;
                    i = 1;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                    } else {
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                        InterfaceC17470kT interfaceC17470kT3 = (InterfaceC17470kT) this.A00;
                        listA01 = AvatarArtifactRepository.A01((AvatarArtifactRepository) this.A01, (List) obj);
                        c22460Am02 = c22460Am0;
                        interfaceC17470kT = interfaceC17470kT3;
                        c22460Am02.A00 = i;
                        list = listA01;
                        c22460Am04 = c22460Am02;
                        interfaceC17470kT2 = interfaceC17470kT;
                        objEmit = interfaceC17470kT2.emit(list, c22460Am04);
                        if (objEmit == c0ay) {
                            return c0ay;
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                if (C22460Am0.A02(18, interfaceC09350Kg)) {
                    C22460Am0 c22460Am06 = (C22460Am0) interfaceC09350Kg;
                    int i5 = c22460Am06.A00;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c22460Am06.A00 = i5 - Integer.MIN_VALUE;
                        c22460Am03 = c22460Am06;
                    } else {
                        c22460Am03 = new C22460Am0(this, interfaceC09350Kg, 18);
                    }
                    obj2 = c22460Am03.A02;
                    c0ay = C0AY.A02;
                    int i6 = c22460Am03.A00;
                    i = 1;
                    if (i6 != 0) {
                        if (i6 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        if (obj2 instanceof C0AK) {
                        }
                    } else {
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                        InterfaceC17470kT interfaceC17470kT4 = (InterfaceC17470kT) this.A00;
                        C25756CBu c25756CBu = (C25756CBu) ((MailboxNullable) obj).value;
                        if (c25756CBu != null) {
                            List listA00 = AvatarArtifactMsys.A00(c25756CBu);
                            listA01 = listA00;
                            c22460Am02 = c22460Am03;
                            interfaceC17470kT = interfaceC17470kT4;
                            if (listA00 == null) {
                                listA01 = C17700kr.A00;
                                c22460Am02 = c22460Am03;
                                interfaceC17470kT = interfaceC17470kT4;
                            }
                            c22460Am02.A00 = i;
                            list = listA01;
                            c22460Am04 = c22460Am02;
                            interfaceC17470kT2 = interfaceC17470kT;
                            objEmit = interfaceC17470kT2.emit(list, c22460Am04);
                            if (objEmit == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 3:
                return A0a(this, interfaceC09350Kg);
            case 4:
                if (C22460Am0.A02(22, interfaceC09350Kg)) {
                    C22460Am0 c22460Am07 = (C22460Am0) interfaceC09350Kg;
                    int i7 = c22460Am07.A00;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        c22460Am07.A00 = i7 - Integer.MIN_VALUE;
                    } else {
                        c22460Am07 = new C22460Am0(this, interfaceC09350Kg, 22);
                    }
                    obj2 = c22460Am07.A02;
                    c0ay = C0AY.A02;
                    int i8 = c22460Am07.A00;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        if (obj2 instanceof C0AK) {
                        }
                    } else {
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                        InterfaceC17470kT interfaceC17470kT5 = (InterfaceC17470kT) this.A00;
                        ArrayList arrayList = new ArrayList();
                        for (C22645Ap7 c22645Ap7 : (List) obj) {
                            ((C22627Aop) this.A01).A01.A00.get();
                            JKm jKm = new JKm();
                            jKm.A00 = null;
                            C22641Ap3 c22641Ap3A00 = C22646Ap8.A00(c22645Ap7, jKm);
                            if (c22641Ap3A00 != null) {
                                arrayList.add(new C22642Ap4(c22641Ap3A00.A03, c22641Ap3A00.A01, c22641Ap3A00));
                            }
                        }
                        c22460Am07.A00 = 1;
                        objEmit = interfaceC17470kT5.emit(arrayList, c22460Am07);
                        if (objEmit == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 5:
                return A0X(this, obj, interfaceC09350Kg);
            case 6:
                ((View) this.A00).post(new RunnableC28694DfH((C23925BRc) obj, (C23330B3z) this.A01));
                return C0Es.A00;
            case 7:
                return A0n((BTP) obj, interfaceC09350Kg);
            case 8:
                return A0o((BTP) obj, interfaceC09350Kg);
            case 9:
                return A0p((BTP) obj, interfaceC09350Kg);
            case 10:
                return A0q((BTP) obj, interfaceC09350Kg);
            case 11:
                BTP btp = (BTP) obj;
                ((AiBotImmersiveRepository) this.A01).A04.A02((List) btp.A00);
                Object objEmit2 = ((InterfaceC17470kT) this.A00).emit(btp, interfaceC09350Kg);
                if (objEmit2 == C0AY.A02) {
                    return objEmit2;
                }
                return C0Es.A00;
            case 12:
                return A07(this, obj);
            case 13:
                return A02(this);
            case 14:
                return A06(this, obj);
            case 15:
                return A0N(this, obj, interfaceC09350Kg);
            case 16:
                C23337B4h c23337B4h = (C23337B4h) this.A01;
                int i9 = C23337B4h.A0i;
                c23337B4h.A08 = (CommunityCategory) obj;
                Bundle bundle = (Bundle) this.A00;
                if (bundle == null || (communityCategory = (CommunityCategory) bundle.getParcelable("channel_category")) == null) {
                    communityCategory = c23337B4h.A08;
                }
                c23337B4h.A07 = communityCategory;
                C23337B4h.A08(c23337B4h);
                return C0Es.A00;
            case 17:
                if (C22451Alr.A01(10, interfaceC09350Kg)) {
                    C22451Alr c22451Alr2 = (C22451Alr) interfaceC09350Kg;
                    int i10 = c22451Alr2.A00;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c22451Alr2.A00 = i10 - Integer.MIN_VALUE;
                        c22451Alr = c22451Alr2;
                    } else {
                        c22451Alr = new C22451Alr(this, interfaceC09350Kg, 10);
                    }
                    obj2 = c22451Alr.A02;
                    c0ay = C0AY.A02;
                    int i11 = c22451Alr.A00;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        if (obj2 instanceof C0AK) {
                        }
                    } else {
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                        InterfaceC17470kT interfaceC17470kT6 = (InterfaceC17470kT) this.A00;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : (List) obj) {
                            String str = ((C5qI) obj3).A04;
                            if (C24750yX.areEqual(str, "messenger_community_admin_direct_invite_generic") || C24750yX.areEqual(str, "messenger_community_digest")) {
                                arrayList2.add(obj3);
                            }
                        }
                        c22451Alr.A00 = 1;
                        list = arrayList2;
                        c22460Am04 = c22451Alr;
                        interfaceC17470kT2 = interfaceC17470kT6;
                        objEmit = interfaceC17470kT2.emit(list, c22460Am04);
                        if (objEmit == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 18:
                if (((AnonymousClass221) obj).isLoadingFinished) {
                    C29054DmG.A04(this.A01, null, AbstractC93754aD.A10(), 31);
                    AbstractC42901uW.A02(((C4D0) this.A00).getCoroutineContext()).ADv(null);
                }
                return C0Es.A00;
            case 19:
                return A0J(this, obj, interfaceC09350Kg);
            case 20:
                return A0U(this, obj, interfaceC09350Kg);
            case 21:
                return A0V(this, obj, interfaceC09350Kg);
            case 22:
                return A0R(this, obj, interfaceC09350Kg);
            case 23:
                return A0O(this, obj, interfaceC09350Kg);
            case 24:
                return A0T(this, obj, interfaceC09350Kg);
            case 25:
                return A0L(this, obj, interfaceC09350Kg);
            case 26:
                return A0M(this, obj, interfaceC09350Kg);
            case 27:
                return A0K(this, obj, interfaceC09350Kg);
            case 28:
                return A0S(this, obj, interfaceC09350Kg);
            case 29:
                return A0P(this, obj, interfaceC09350Kg);
            case 30:
                return A0Q(this, obj, interfaceC09350Kg);
            case 31:
            case 32:
            default:
                return A0Y(this, obj, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C0M4 c0m4 = ((C273418w) this.A00).A00;
                if (((C43021uj) c0m4.get()).A04) {
                    if (((C43021uj) c0m4.get()).A04()) {
                        c33891cx = (C33891cx) this.A01;
                        z = c33891cx.A1X() == EnumC34711eb.A0A;
                    }
                    return C0Es.A00;
                }
                c33891cx = (C33891cx) this.A01;
                C33891cx.A0I(c33891cx, z);
                return C0Es.A00;
        }
    }

    @NeverInline
    public C22376Akc(Object obj, Object obj2, int i) {
        this.f858$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
