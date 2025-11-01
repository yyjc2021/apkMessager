package p000X;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel;
import com.facebook.messaging.avatar.avatardetail.repository.PoseRepository;
import com.facebook.messaging.avatar.plugins.dataload.thread.AvatarInThreadDataLoad;
import com.facebook.messaging.avatar.stickersuggestions.datasource.TheOneStickerFetcher;
import com.facebook.messaging.avatar.style2.p027ui.AutoMigrationBannerFragment;
import com.facebook.messaging.banner.datafetch.quickpromotion.datasource.GraphQLThreadViewQPDataSource;
import com.facebook.messaging.communitymessaging.unread.calculator.count.C0136x21e21e5a;
import com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.avatargreetingquickreply.AvatarGreetingQuickReplyDataLoaderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AlT */
/* loaded from: classes6.dex */
public final class C22429AlT extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f903$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22429AlT(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f903$t = i;
        this.A01 = obj;
    }

    @NeverInline
    public static C22412AlC A00(Object obj, C22429AlT c22429AlT, int i, int i2) {
        C22412AlC c22412AlC = new C22412AlC(obj, i);
        c22429AlT.A00 = i2;
        return c22412AlC;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(Object obj, Object obj2, C22429AlT c22429AlT) {
        boolean z;
        boolean z2;
        Object obj3 = obj2;
        if (obj3 instanceof C0AK) {
            obj3 = null;
        }
        boolean zA1Y = C18O.A1Y(obj3, true);
        AvatarInThreadDataLoad avatarInThreadDataLoad = (AvatarInThreadDataLoad) c22429AlT.A01;
        Boolean boolValueOf = Boolean.valueOf(zA1Y);
        C0M4 c0m4 = avatarInThreadDataLoad.A06.A00;
        C113975Wi c113975Wi = (C113975Wi) c0m4.get();
        if (C18N.A1X(C273418w.A09(c113975Wi.A00), 36317113878655011L)) {
            C9ZC c9zc = C9ZC.A05;
            if (c9zc.A02(null, C273418w.A0B(c113975Wi.A01)) < C18N.A0B(C1CO.A08(), 36598588855423573L)) {
                z = C113975Wi.A00(c113975Wi, c9zc, null);
            }
        }
        C113975Wi c113975Wi2 = (C113975Wi) c0m4.get();
        ThreadKey threadKey = avatarInThreadDataLoad.A09;
        if (C18N.A1X(C273418w.A09(c113975Wi2.A00), 36317113878655011L)) {
            C9ZC c9zc2 = C9ZC.A04;
            if (C113975Wi.A00(c113975Wi2, c9zc2, threadKey)) {
                C0M4 c0m42 = c113975Wi2.A01.A00;
                if (c9zc2.A02(threadKey, C18N.A0R(c0m42)) < C18N.A0B(C1CO.A08(), 36598588855423573L)) {
                    z2 = c9zc2.A02(null, C18N.A0R(c0m42)) < C18N.A0B(C1CO.A08(), 36598588856275543L);
                }
            }
        }
        C0M4 c0m43 = avatarInThreadDataLoad.A07.A00;
        boolean zA01 = ((C209039wd) c0m43.get()).A01(threadKey);
        boolean zA1S = AbstractC93754aD.A1S((C9ZC.A09.A02(null, C209039wd.A00((C209039wd) c0m43.get())) > C18N.A0B(C1CO.A08(), 36601075641423527L) ? 1 : (C9ZC.A09.A02(null, C209039wd.A00((C209039wd) c0m43.get())) == C18N.A0B(C1CO.A08(), 36601075641423527L) ? 0 : -1)));
        C209039wd c209039wd = (C209039wd) c0m43.get();
        C9ZC c9zc3 = C9ZC.A02;
        avatarInThreadDataLoad.A00 = new C186308pm(boolValueOf, z, z2, zA01, zA1S, C18N.A1X(C1CO.A08(), 36321645070010108L) && AbstractC93754aD.A1S(((c9zc3.A01(threadKey, C209039wd.A00(c209039wd)) + C18N.A0A(C1DO.A0A, C1CO.A08(), 36603120046643848L)) > Calendar.getInstance().getTimeInMillis() ? 1 : ((c9zc3.A01(threadKey, C209039wd.A00(c209039wd)) + C18N.A0A(C1DO.A0A, C1CO.A08(), 36603120046643848L)) == Calendar.getInstance().getTimeInMillis() ? 0 : -1))) && c9zc3.A02(null, C209039wd.A00(c209039wd)) < C18N.A0B(C1CO.A08(), 36603120046578311L));
        AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
        C22429AlT c22429AlT2 = new C22429AlT(avatarInThreadDataLoad, null, 36);
        c22429AlT.A00 = 2;
        return AbstractC42681u7.A00(c22429AlT, abstractC63382trA00, c22429AlT2) != obj ? C0Es.A00 : obj;
    }

    public static Object A02(Object obj, C22429AlT c22429AlT) {
        C0AX.A01(obj);
        return c22429AlT.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(Object obj, C22429AlT c22429AlT) throws Throwable {
        C0WC c0wc;
        String string;
        Uri uri;
        C0AY c0ay = C0AY.A02;
        int i = c22429AlT.A00;
        if (i == 0) {
            C23136Axn c23136Axn = (C23136Axn) A02(obj, c22429AlT);
            AvatarArtifactRepository avatarArtifactRepository = c23136Axn.A01;
            C22637Aoz c22637Aoz = C23136Axn.A06;
            List listA07 = C24750yX.A07(C23136Axn.A05);
            c22429AlT.A00 = 1;
            if (avatarArtifactRepository.A03(c22637Aoz, ((FbUserSessionImpl) c23136Axn.A00).A00, listA07, c22429AlT, new String[0]) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                c0wc = ((C23136Axn) c22429AlT.A01).A03;
                C22645Ap7 c22645Ap7 = (C22645Ap7) AbstractC12100Xa.A0V((List) obj);
                string = (c22645Ap7 != null || (uri = c22645Ap7.A02) == null) ? null : uri.toString();
                c22429AlT.A00 = 3;
                if (c0wc.emit(string, c22429AlT) == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        C23136Axn c23136Axn2 = (C23136Axn) c22429AlT.A01;
        AvatarArtifactRepository avatarArtifactRepository2 = c23136Axn2.A01;
        C22637Aoz c22637Aoz2 = C23136Axn.A06;
        DIM dim = C23136Axn.A05;
        List listA072 = C24750yX.A07(((FbUserSessionImpl) c23136Axn2.A00).A00);
        c22429AlT.A00 = 2;
        obj = avatarArtifactRepository2.A02(c22637Aoz2, dim, listA072, c22429AlT, 500);
        if (obj == c0ay) {
            return c0ay;
        }
        c0wc = ((C23136Axn) c22429AlT.A01).A03;
        C22645Ap7 c22645Ap72 = (C22645Ap7) AbstractC12100Xa.A0V((List) obj);
        if (c22645Ap72 != null) {
            c22429AlT.A00 = 3;
            if (c0wc.emit(string, c22429AlT) == c0ay) {
            }
        }
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22429AlT c22429AlT) {
        C0AY c0ay = C0AY.A02;
        int i = c22429AlT.A00;
        if (i == 0) {
            C27220Cqp c27220Cqp = (C27220Cqp) ((C27560CxZ) A02(obj, c22429AlT)).A0B.getValue();
            c22429AlT.A00 = 1;
            obj = C22372AkY.A08(AvatarArtifactRepository.A00(C22638Ap0.A00, AbstractC22357AkI.A0H(c27220Cqp.A01), DIL.A00, C24750yX.A07(((FbUserSessionImpl) c27220Cqp.A00).A00)), ((AvatarConfigRepository) C273418w.A0D(c27220Cqp.A02)).A04, 4);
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
        if (((InterfaceC17500kW) obj).collect(A00(c22429AlT.A01, c22429AlT, 52, 2), c22429AlT) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static Object A05(Object obj, C22429AlT c22429AlT) throws Throwable {
        Object objA0t = C0AY.A02;
        int i = c22429AlT.A00;
        if (i == 0) {
            AvatarArtifactRepository avatarArtifactRepositoryA0H = AbstractC22357AkI.A0H(((C27352CtE) A02(obj, c22429AlT)).A01);
            C22633Aov c22633Aov = C22633Aov.A00;
            c22429AlT.A00 = 1;
            obj = avatarArtifactRepositoryA0H.A02(c22633Aov, null, C17700kr.A00, c22429AlT, 500);
            if (obj != objA0t) {
            }
            return objA0t;
        }
        if (i != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        C27352CtE c27352CtE = (C27352CtE) c22429AlT.A01;
        objA0t = AnonymousClass001.A0t();
        for (C22645Ap7 c22645Ap7 : (List) obj) {
            AbstractC22360AkL.A1B(c27352CtE.A03, c22645Ap7);
            String str = c22645Ap7.A0I;
            Uri uri = c22645Ap7.A02;
            EnumC118355hZ enumC118355hZ = c22645Ap7.A05;
            Uri uri2 = c22645Ap7.A03;
            EnumC118355hZ enumC118355hZ2 = c22645Ap7.A06;
            String str2 = c22645Ap7.A0D;
            if (str2 == null) {
                str2 = "";
            }
            objA0t.add(new C22455Alv(uri, uri2, enumC118355hZ, enumC118355hZ2, str, str2, 1));
        }
        return objA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0055 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A06(Object obj, C22429AlT c22429AlT) {
        C0WF c0wf;
        C22429AlT c22429AlT2;
        C0AY c0ay = C0AY.A02;
        int i = c22429AlT.A00;
        if (i == 0) {
            C29046Dm8 c29046Dm8 = new C29046Dm8(A02(obj, c22429AlT), null, 5);
            c22429AlT.A00 = 1;
            obj = AbstractC42831uN.A00(c22429AlT, c29046Dm8);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                AvatarDetailActivityViewModel avatarDetailActivityViewModel = (AvatarDetailActivityViewModel) c22429AlT.A01;
                c0wf = ((PoseRepository) C273418w.A0D(avatarDetailActivityViewModel.A07)).A07;
                c22429AlT2 = new C22429AlT(avatarDetailActivityViewModel, null, 24);
                c22429AlT.A00 = 3;
                if (C0B1.A00(c22429AlT, c22429AlT2, c0wf) == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        c22429AlT.A00 = 2;
        if (AbstractC126935yV.A00((Collection) obj, c22429AlT) == c0ay) {
            return c0ay;
        }
        AvatarDetailActivityViewModel avatarDetailActivityViewModel2 = (AvatarDetailActivityViewModel) c22429AlT.A01;
        c0wf = ((PoseRepository) C273418w.A0D(avatarDetailActivityViewModel2.A07)).A07;
        c22429AlT2 = new C22429AlT(avatarDetailActivityViewModel2, null, 24);
        c22429AlT.A00 = 3;
        if (C0B1.A00(c22429AlT, c22429AlT2, c0wf) == c0ay) {
        }
        return C0Es.A00;
    }

    public static Object A07(Object obj, C22429AlT c22429AlT) {
        C0AY c0ay = C0AY.A02;
        int i = c22429AlT.A00;
        if (i == 0) {
            DWZ dwz = (DWZ) A02(obj, c22429AlT);
            int i2 = DWZ.A0Z;
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = AbstractC22361AkM.A0f(dwz.A04).Ahw();
            if (metaAiRsysSdkRealTimeSessionAhw != null) {
                c22429AlT.A00 = 1;
                if (metaAiRsysSdkRealTimeSessionAhw.A00(null, c22429AlT) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((DWZ) c22429AlT.A01).DAn(false);
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        c22429AlT.A00 = 2;
        if (AbstractC22357AkI.A0m(c22429AlT) == c0ay) {
            return c0ay;
        }
        ((DWZ) c22429AlT.A01).DAn(false);
        return C0Es.A00;
    }

    public static Object A08(Object obj, C22429AlT c22429AlT) {
        C0AY c0ay = C0AY.A02;
        int i = c22429AlT.A00;
        if (i == 0) {
            C28357DWa c28357DWa = (C28357DWa) A02(obj, c22429AlT);
            int i2 = C28357DWa.A0a;
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = AbstractC22361AkM.A0f(c28357DWa.A04).Ahw();
            if (metaAiRsysSdkRealTimeSessionAhw != null) {
                c22429AlT.A00 = 1;
                if (metaAiRsysSdkRealTimeSessionAhw.A00(null, c22429AlT) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C28357DWa.A03((C28357DWa) c22429AlT.A01);
                return C0Es.A00;
            }
            C0AX.A01(obj);
        }
        c22429AlT.A00 = 2;
        if (AbstractC22357AkI.A0m(c22429AlT) == c0ay) {
            return c0ay;
        }
        C28357DWa.A03((C28357DWa) c22429AlT.A01);
        return C0Es.A00;
    }

    public static Object A09(Object obj, C22429AlT c22429AlT) {
        C0AY c0ay = C0AY.A02;
        int i = c22429AlT.A00;
        if (i == 0) {
            C74 c74 = (C74) A02(obj, c22429AlT);
            if (new C18A((InterfaceC17500kW) C0BB.A00(new C29059DmR(3, null), ((C26198CYe) C273418w.A0D(c74.A07)).A08, ((C26198CYe) C273418w.A0D(c74.A07)).A09, ((C26198CYe) C273418w.A0D(c74.A07)).A07), 4).collect(A00(c74, c22429AlT, 45, 1), c22429AlT) == c0ay) {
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

    public static Object A0A(Object obj, C22429AlT c22429AlT) {
        C0AY c0ay = C0AY.A02;
        int i = c22429AlT.A00;
        if (i == 0) {
            C27220Cqp c27220Cqp = (C27220Cqp) ((C27560CxZ) A02(obj, c22429AlT)).A0B.getValue();
            c22429AlT.A00 = 1;
            if (AbstractC22357AkI.A0H(c27220Cqp.A01).A03(C22638Ap0.A00, ((FbUserSessionImpl) c27220Cqp.A00).A00, C24750yX.A07(DIL.A00), c22429AlT, new String[0]) == c0ay) {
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

    public static Object A0B(Object obj, C22429AlT c22429AlT) {
        C0WF c0wf;
        C0AY c0ay = C0AY.A02;
        int i = c22429AlT.A00;
        if (i == 0) {
            C28358DWb c28358DWb = (C28358DWb) A02(obj, c22429AlT);
            C25859CHf c25859CHf = (C25859CHf) c28358DWb.A03;
            if (c25859CHf != null && (c0wf = AbstractC22355AkG.A0l(c25859CHf).A0X) != null && new AnonymousClass189(new C29056DmN(c28358DWb, null, 0), c0wf, 0).collect(A00(c28358DWb, c22429AlT, 35, 1), c22429AlT) == c0ay) {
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

    /* JADX WARN: Removed duplicated region for block: B:232:0x0231 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0C(Object obj, C22429AlT c22429AlT, int i) {
        C0AY c0ay;
        Object objCollect;
        InterfaceC17500kW interfaceC17500kW;
        C22412AlC c22412AlCA00;
        switch (i) {
            case 22:
                c0ay = C0AY.A02;
                int i2 = c22429AlT.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                AvatarDetailActivityViewModel avatarDetailActivityViewModel = (AvatarDetailActivityViewModel) A02(obj, c22429AlT);
                c22429AlT.A00 = 1;
                objCollect = AvatarDetailActivityViewModel.A01(avatarDetailActivityViewModel, c22429AlT);
                if (objCollect == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 23:
                c0ay = C0AY.A02;
                int i3 = c22429AlT.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                AvatarDetailActivityViewModel avatarDetailActivityViewModel2 = (AvatarDetailActivityViewModel) A02(obj, c22429AlT);
                c22429AlT.A00 = 1;
                objCollect = AvatarDetailActivityViewModel.A04(avatarDetailActivityViewModel2, c22429AlT);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 24:
            case 26:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case 46:
            case 47:
            default:
                c0ay = C0AY.A02;
                int i4 = c22429AlT.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                AvatarDetailActivityViewModel avatarDetailActivityViewModel3 = (AvatarDetailActivityViewModel) A02(obj, c22429AlT);
                c22429AlT.A00 = 1;
                objCollect = AvatarDetailActivityViewModel.A02(avatarDetailActivityViewModel3, c22429AlT);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 25:
                return A06(obj, c22429AlT);
            case 27:
                c0ay = C0AY.A02;
                int i5 = c22429AlT.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0WC c0wc = ((AvatarDetailActivityViewModel) A02(obj, c22429AlT)).A0F;
                c22429AlT.A00 = 1;
                objCollect = c0wc.emit(null, c22429AlT);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 28:
                c0ay = C0AY.A02;
                int i6 = c22429AlT.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                AvatarDetailActivityViewModel avatarDetailActivityViewModel4 = (AvatarDetailActivityViewModel) A02(obj, c22429AlT);
                c22429AlT.A00 = 1;
                objCollect = AvatarDetailActivityViewModel.A03(avatarDetailActivityViewModel4, c22429AlT);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 29:
                c0ay = C0AY.A02;
                int i7 = c22429AlT.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                B51 b51 = (B51) A02(obj, c22429AlT);
                objCollect = new C18A((InterfaceC17500kW) ((AvatarDetailActivityViewModel) b51.A0I.getValue()).A0G, 4).collect(A00(b51, c22429AlT, 48, 1), c22429AlT);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 30:
                c0ay = C0AY.A02;
                int i8 = c22429AlT.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                B51 b512 = (B51) A02(obj, c22429AlT);
                objCollect = ((AvatarDetailActivityViewModel) b512.A0I.getValue()).A0C.collect(A00(b512, c22429AlT, 49, 1), c22429AlT);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 31:
                c0ay = C0AY.A02;
                int i9 = c22429AlT.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment = (Fragment) A02(obj, c22429AlT);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C29046Dm8 c29046Dm8 = new C29046Dm8(fragment, null, 10);
                c22429AlT.A00 = 1;
                objCollect = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29046Dm8, c22429AlT);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 32:
                if (c22429AlT.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((C30318EHz) A02(obj, c22429AlT)).A00();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay = C0AY.A02;
                int i10 = c22429AlT.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C27352CtE c27352CtE = (C27352CtE) A02(obj, c22429AlT);
                InterfaceC12090Wz interfaceC12090Wz = ((C27266Cre) C273418w.A0D(c27352CtE.A02)).A03;
                C29046Dm8 c29046Dm82 = new C29046Dm8(c27352CtE, null, 11);
                c22429AlT.A00 = 1;
                objCollect = C0B1.A00(c22429AlT, c29046Dm82, interfaceC12090Wz);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 34:
                return A05(obj, c22429AlT);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay = C0AY.A02;
                int i11 = c22429AlT.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                PoseRepository poseRepository = (PoseRepository) A02(obj, c22429AlT);
                C22440Alf c22440AlfA00 = AvatarArtifactRepository.A00(C22632Aou.A00, AbstractC22357AkI.A0H(poseRepository.A01), null, C24750yX.A07(poseRepository.A04));
                C29046Dm8 c29046Dm83 = new C29046Dm8(poseRepository, null, 13);
                c22429AlT.A00 = 1;
                objCollect = C0B1.A00(c22429AlT, c29046Dm83, c22440AlfA00);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 36:
                if (c22429AlT.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AvatarInThreadDataLoad avatarInThreadDataLoad = (AvatarInThreadDataLoad) A02(obj, c22429AlT);
                if (avatarInThreadDataLoad.A02) {
                    avatarInThreadDataLoad.A0A.A03(avatarInThreadDataLoad.A00, "avatarNuxEligibility");
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return A0A(obj, c22429AlT);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return A04(obj, c22429AlT);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c0ay = C0AY.A02;
                int i12 = c22429AlT.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C27560CxZ c27560CxZ = (C27560CxZ) A02(obj, c22429AlT);
                interfaceC17500kW = ((AvatarConfigRepository) C273418w.A0D(c27560CxZ.A01)).A06;
                c22412AlCA00 = A00(c27560CxZ, c22429AlT, 53, 1);
                objCollect = interfaceC17500kW.collect(c22412AlCA00, c22429AlT);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c0ay = C0AY.A02;
                int i13 = c22429AlT.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                TheOneStickerFetcher theOneStickerFetcher = (TheOneStickerFetcher) A02(obj, c22429AlT);
                interfaceC17500kW = ((AvatarConfigRepository) C273418w.A0D(theOneStickerFetcher.A02)).A05;
                c22412AlCA00 = A00(theOneStickerFetcher, c22429AlT, 55, 1);
                objCollect = interfaceC17500kW.collect(c22412AlCA00, c22429AlT);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C0AY c0ay2 = C0AY.A02;
                int i14 = c22429AlT.A00;
                if (i14 == 0) {
                    AutoMigrationBannerFragment autoMigrationBannerFragment = (AutoMigrationBannerFragment) A02(obj, c22429AlT);
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    if (((C23136Axn) autoMigrationBannerFragment.A00.getValue()).A04.collect(A00(autoMigrationBannerFragment, c22429AlT, 56, 1), c22429AlT) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return A03(obj, c22429AlT);
            case 44:
                c0ay = C0AY.A02;
                int i15 = c22429AlT.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                GraphQLThreadViewQPDataSource graphQLThreadViewQPDataSource = (GraphQLThreadViewQPDataSource) A02(obj, c22429AlT);
                AnonymousClass289 anonymousClass289 = GraphQLThreadViewQPDataSource.A0E;
                InterfaceC17500kW interfaceC17500kW2 = ((C207669tN) C273418w.A0D(graphQLThreadViewQPDataSource.A06)).A02;
                C29046Dm8 c29046Dm84 = new C29046Dm8(graphQLThreadViewQPDataSource, null, 18);
                c22429AlT.A00 = 1;
                objCollect = C0B1.A00(c22429AlT, c29046Dm84, interfaceC17500kW2);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 45:
                C0AY c0ay3 = C0AY.A02;
                int i16 = c22429AlT.A00;
                if (i16 == 0) {
                    InterfaceC12030Wt interfaceC12030Wt = ((C183598kV) A02(obj, c22429AlT)).A04;
                    C28966Djk c28966Djk = C28966Djk.A00;
                    c22429AlT.A00 = 1;
                    if (interfaceC12030Wt.collect(c28966Djk, c22429AlT) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay = C0AY.A02;
                int i17 = c22429AlT.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                AvatarGreetingQuickReplyDataLoaderImplementation avatarGreetingQuickReplyDataLoaderImplementation = (AvatarGreetingQuickReplyDataLoaderImplementation) A02(obj, c22429AlT);
                InterfaceC17500kW interfaceC17500kW3 = avatarGreetingQuickReplyDataLoaderImplementation.A03.A05;
                C187378rg c187378rg = new C187378rg(avatarGreetingQuickReplyDataLoaderImplementation, 2);
                c22429AlT.A00 = 1;
                objCollect = interfaceC17500kW3.collect(c187378rg, c22429AlT);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
        }
    }

    @NeverInline
    public static void A0D(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22429AlT(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f903$t;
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
        return new C22429AlT(obj2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22429AlT) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0484 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay;
        InterfaceC17500kW interfaceC17500kWA01;
        C22412AlC c22412AlC;
        Object objCollect;
        Object objA01;
        int i;
        Lifecycle lifecycle;
        Lifecycle.State state;
        InterfaceC09350Kg interfaceC09350Kg;
        int i2;
        C0WF c0wf;
        InterfaceC17500kW interfaceC17500kWA012;
        InterfaceC17500kW interfaceC17500kWA013;
        C28357DWa c28357DWa;
        int i3 = this.f903$t;
        switch (i3) {
            case 0:
                return A0B(obj, this);
            case 1:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                i = 1;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C28358DWb c28358DWb = (C28358DWb) A02(obj, this);
                Fragment fragment = c28358DWb.A03;
                if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
                    state = Lifecycle.State.STARTED;
                    interfaceC09350Kg = null;
                    i2 = 0;
                    c28357DWa = c28358DWb;
                    C22429AlT c22429AlT = new C22429AlT(c28357DWa, interfaceC09350Kg, i2);
                    this.A00 = i;
                    objCollect = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c22429AlT, this);
                    if (objCollect == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C28358DWb c28358DWb2 = (C28358DWb) A02(obj, this);
                int i6 = C28358DWb.A0c;
                objCollect = C29056DmN.A00(c28358DWb2, ((C43021uj) C273418w.A0D(c28358DWb2.A0D)).A0Z, 1).collect(A00(c28358DWb2, this, 36, 1), this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C28358DWb c28358DWb3 = (C28358DWb) A02(obj, this);
                int i8 = C28358DWb.A0c;
                AnonymousClass189 anonymousClass189A00 = C29056DmN.A00(c28358DWb3, ((C43021uj) C273418w.A0D(c28358DWb3.A0D)).A0R, 2);
                C22434AlY c22434AlY = new C22434AlY(c28358DWb3, null, 42);
                this.A00 = 1;
                objCollect = C0B1.A00(this, c22434AlY, anonymousClass189A00);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 4:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                DWZ dwz = (DWZ) A02(obj, this);
                int i10 = DWZ.A0Z;
                objCollect = C29056DmN.A00(dwz, ((C43021uj) C273418w.A0D(dwz.A0D)).A0Z, 3).collect(A00(dwz, this, 38, 1), this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                DWZ dwz2 = (DWZ) A02(obj, this);
                int i12 = DWZ.A0Z;
                AnonymousClass189 anonymousClass189A002 = C29056DmN.A00(dwz2, ((C43021uj) C273418w.A0D(dwz2.A0D)).A0R, 4);
                C22434AlY c22434AlY2 = new C22434AlY(dwz2, null, 46);
                this.A00 = 1;
                objCollect = C0B1.A00(this, c22434AlY2, anonymousClass189A002);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 6:
                return A07(obj, this);
            case 7:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C28357DWa c28357DWa2 = (C28357DWa) A02(obj, this);
                C25859CHf c25859CHf = (C25859CHf) c28357DWa2.A03;
                if (c25859CHf != null && (interfaceC17500kWA013 = AbstractC07440Ax.A01(new C36447HTf(AbstractC22355AkG.A0l(c25859CHf).A0X, 17))) != null) {
                    objCollect = interfaceC17500kWA013.collect(A00(c28357DWa2, this, 40, 1), this);
                    if (objCollect == c0ay) {
                    }
                }
                return C0Es.A00;
            case 8:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                i = 1;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C28357DWa c28357DWa3 = (C28357DWa) A02(obj, this);
                Fragment fragment2 = c28357DWa3.A03;
                if (fragment2 != null && (lifecycle = fragment2.getLifecycle()) != null) {
                    state = Lifecycle.State.STARTED;
                    interfaceC09350Kg = null;
                    i2 = 7;
                    c28357DWa = c28357DWa3;
                    C22429AlT c22429AlT2 = new C22429AlT(c28357DWa, interfaceC09350Kg, i2);
                    this.A00 = i;
                    objCollect = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c22429AlT2, this);
                    if (objCollect == c0ay) {
                    }
                }
                return C0Es.A00;
            case 9:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C28357DWa c28357DWa4 = (C28357DWa) A02(obj, this);
                C25859CHf c25859CHf2 = (C25859CHf) c28357DWa4.A03;
                if (c25859CHf2 != null && (interfaceC17500kWA012 = AbstractC07440Ax.A01(new C36447HTf(AbstractC22355AkG.A0l(c25859CHf2).A0X, 18))) != null) {
                    objCollect = interfaceC17500kWA012.collect(A00(c28357DWa4, this, 41, 1), this);
                    if (objCollect == c0ay) {
                    }
                }
                return C0Es.A00;
            case 10:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                i = 1;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C28357DWa c28357DWa5 = (C28357DWa) A02(obj, this);
                Fragment fragment3 = c28357DWa5.A03;
                if (fragment3 != null && (lifecycle = fragment3.getLifecycle()) != null) {
                    state = Lifecycle.State.STARTED;
                    interfaceC09350Kg = null;
                    i2 = 9;
                    c28357DWa = c28357DWa5;
                    C22429AlT c22429AlT22 = new C22429AlT(c28357DWa, interfaceC09350Kg, i2);
                    this.A00 = i;
                    objCollect = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c22429AlT22, this);
                    if (objCollect == c0ay) {
                    }
                }
                return C0Es.A00;
            case 11:
                C0AY c0ay2 = C0AY.A02;
                int i17 = this.A00;
                if (i17 == 0) {
                    C28357DWa c28357DWa6 = (C28357DWa) A02(obj, this);
                    C25859CHf c25859CHf3 = (C25859CHf) c28357DWa6.A03;
                    if (c25859CHf3 != null && (c0wf = AbstractC22355AkG.A0l(c25859CHf3).A0X) != null) {
                        if (c0wf.collect(A00(c28357DWa6, this, 42, 1), this) == c0ay2) {
                            return c0ay2;
                        }
                    }
                    return C0Es.A00;
                }
                if (i17 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                throw AbstractC22352AkD.A0t();
            case 12:
                c0ay = C0AY.A02;
                int i18 = this.A00;
                i = 1;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C28357DWa c28357DWa7 = (C28357DWa) A02(obj, this);
                Fragment fragment4 = c28357DWa7.A03;
                if (fragment4 != null && (lifecycle = fragment4.getLifecycle()) != null) {
                    state = Lifecycle.State.STARTED;
                    interfaceC09350Kg = null;
                    i2 = 11;
                    c28357DWa = c28357DWa7;
                    C22429AlT c22429AlT222 = new C22429AlT(c28357DWa, interfaceC09350Kg, i2);
                    this.A00 = i;
                    objCollect = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c22429AlT222, this);
                    if (objCollect == c0ay) {
                    }
                }
                return C0Es.A00;
            case 13:
                c0ay = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C28357DWa c28357DWa8 = (C28357DWa) A02(obj, this);
                objCollect = C29056DmN.A00(c28357DWa8, C28357DWa.A00(c28357DWa8).A0Z, 5).collect(A00(c28357DWa8, this, 43, 1), this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 14:
                c0ay = C0AY.A02;
                int i20 = this.A00;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C28357DWa c28357DWa9 = (C28357DWa) A02(obj, this);
                AnonymousClass189 anonymousClass189 = new AnonymousClass189(new C29056DmN(c28357DWa9, null, 6), C28357DWa.A00(c28357DWa9).A0R, 0);
                C29046Dm8 c29046Dm8 = new C29046Dm8(c28357DWa9, null, 0);
                this.A00 = 1;
                objCollect = C0B1.A00(this, c29046Dm8, anonymousClass189);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 15:
                return A08(obj, this);
            case 16:
                return A09(obj, this);
            case 17:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment5 = (Fragment) A02(obj, this);
                Lifecycle.State state2 = Lifecycle.State.CREATED;
                C22429AlT c22429AlT3 = new C22429AlT(fragment5, null, 16);
                this.A00 = 1;
                objCollect = RepeatOnLifecycleKt.repeatOnLifecycle(fragment5, state2, c22429AlT3, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 18:
                c0ay = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) ((C43021uj) C273418w.A0D(((C74) A02(obj, this)).A06)).A0R.getValue();
                if (metaAiRsysSdkRealTimeSession != null) {
                    this.A00 = 1;
                    objCollect = metaAiRsysSdkRealTimeSession.A00(null, this);
                    if (objCollect == c0ay) {
                    }
                }
                return C0Es.A00;
            case 19:
                C0AY c0ay3 = C0AY.A02;
                int i23 = this.A00;
                if (i23 == 0) {
                    C73 c73 = (C73) A02(obj, this);
                    if (((C26198CYe) C273418w.A0D(c73.A07)).A08.collect(A00(c73, this, 46, 1), this) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 20:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment6 = (Fragment) A02(obj, this);
                Lifecycle.State state3 = Lifecycle.State.STARTED;
                C22429AlT c22429AlT4 = new C22429AlT(fragment6, null, 19);
                this.A00 = 1;
                objCollect = RepeatOnLifecycleKt.repeatOnLifecycle(fragment6, state3, c22429AlT4, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 21:
                C0AY c0ay4 = C0AY.A02;
                int i25 = this.A00;
                if (i25 == 0) {
                    C0AX.A01(obj);
                    C82493sB c82493sB = (C82493sB) this.A01;
                    C0WF c0wf2 = ((C82503sC) c82493sB.A03.A00.get()).A09;
                    C22412AlC c22412AlC2 = new C22412AlC(c82493sB, 47);
                    this.A00 = 1;
                    if (c0wf2.collect(c22412AlC2, this) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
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
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                return A0C(obj, this, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C0AY c0ay5 = C0AY.A02;
                int i26 = this.A00;
                if (i26 == 0) {
                    C0AX.A01(obj);
                    AvatarConfigRepository avatarConfigRepository = (AvatarConfigRepository) ((AvatarInThreadDataLoad) this.A01).A05.A00.get();
                    this.A00 = 1;
                    objA01 = avatarConfigRepository.A01(this);
                    if (objA01 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i26 != 1) {
                        if (i26 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj);
                        return C0Es.A00;
                    }
                    C0AX.A01(obj);
                    objA01 = ((C0AW) obj).value;
                }
                return A01(c0ay5, objA01, this);
            case 46:
                c0ay = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Object objA02 = A02(obj, this);
                interfaceC17500kWA01 = AbstractC22359AkK.A15(AbstractC81153pm.A00(C22592AoB.A00(objA02, 10), C5U8.A00));
                c22412AlC = A00(objA02, this, 60, 1);
                objCollect = interfaceC17500kWA01.collect(c22412AlC, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 47:
                c0ay = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C5t2 c5t2 = (C5t2) this.A01;
                C124485tY c124485tY = (C124485tY) c5t2.A00.A00.get();
                C124495tZ c124495tZ = (C124495tZ) c124485tY.A00.A00.get();
                C0G7 c0g7A00 = AbstractC81153pm.A00(new C186568qF(c124495tZ, 39), C5U8.A00);
                c124495tZ.A02.A00.get();
                interfaceC17500kWA01 = C0B4.A01(AbstractC43031uk.A02(C0RG.A00), AbstractC07440Ax.A01(new C22440Alf(c124485tY, AbstractC07440Ax.A01(new C07400Ar(new C10520Qb(null, new C0136x21e21e5a(c124495tZ, null), new InterfaceC17500kW[]{c0g7A00, C34821em.A01(c124495tZ.A00) ? AbstractC07440Ax.A01(new C22440Alf(c124495tZ, new C22479AmJ(new C07290Ad(null, ((AnonymousClass533) c124495tZ.A03.A00.get()).A03), 7), 9)) : new AnonymousClass187(C17700kr.A00, 0)}))), 8)));
                c22412AlC = new C22412AlC(c5t2, 61);
                this.A00 = 1;
                objCollect = interfaceC17500kWA01.collect(c22412AlC, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 49:
                C0AY c0ay6 = C0AY.A02;
                int i29 = this.A00;
                if (i29 == 0) {
                    C0AX.A01(obj);
                    EB7 eb7 = (EB7) AbstractC29061Hl.A06(((C30222EDt) this.A01).A05, 65623);
                    this.A00 = 1;
                    obj = eb7.ATl(this);
                    if (obj == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                C30222EDt.A02((C30222EDt) this.A01, (List) obj);
                return C0Es.A00;
        }
    }
}
