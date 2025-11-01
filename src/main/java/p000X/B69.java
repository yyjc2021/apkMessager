package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.threadedreplies.p038qp.SidechatsGenericNuxFragment;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B69 extends C62082rd implements InterfaceC36323HNy, CallerContextable {
    public static final String __redex_internal_original_name = "SubThreadListFragment";
    public LiveData A00;
    public FbUserSession A01;
    public LithoView A02;
    public D3T A03;
    public C44941yE A04;
    public InterfaceC30151EAl A05;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public static final C27396CuJ A0R = new C27396CuJ();
    public static final StaticUnitConfig A0T = new StaticUnitConfig(C0RG.A0j, "1674434246165228", null, false);
    public static final StaticUnitConfig A0S = new StaticUnitConfig(C0RG.A01, "1553637598292592", null, false);
    public final C273418w A0E = AbstractC22354AkF.A0V(this);
    public final C273418w A0J = C27791Ba.A01(this, 68269);
    public final C273418w A0L = C27791Ba.A01(this, 100956);
    public final C273418w A0K = C273518x.A00(67757);
    public final C273418w A0H = C273518x.A00(147654);
    public final C34921ew A0C = new C34921ew(this, __redex_internal_original_name);
    public final C273418w A0I = C273318u.A00(67498);
    public final C273418w A0F = AbstractC22354AkF.A0C();
    public final C273418w A0D = C273518x.A00(82456);
    public final C273418w A0G = C273318u.A02(this, 66826);
    public ImmutableList A06 = C18N.A0c();
    public final Observer A0B = new DGJ(this, 15);
    public final Observer A0A = new DGJ(this, 14);
    public final C4KC A0Q = new C71743Rj(this, 1);
    public final View.OnClickListener A0N = DFG.A00(this, 75);
    public final View.OnClickListener A0M = DFG.A00(this, 74);
    public final C26813Cjy A0P = new C26813Cjy(this);
    public final C26812Cjx A0O = new C26812Cjx(this);

    public static final ThreadKey A01(B69 b69) {
        try {
            Parcelable parcelable = Build.VERSION.SDK_INT >= 33 ? (Parcelable) b69.requireArguments().getParcelable("thread_key", Parcelable.class) : b69.requireArguments().getParcelable("thread_key");
            Parcelable.Creator creator = ThreadKey.CREATOR;
            C24750yX.A0D(creator);
            return (ThreadKey) ((Parcelable) AbstractC08260Ek.A01(creator, parcelable, ThreadKey.class));
        } catch (IllegalStateException | NullPointerException e) {
            C18960nH.A0H(__redex_internal_original_name, "failed during getParentThreadKey", e);
            return null;
        }
    }

    private final Integer A02() {
        String string = requireArguments().getString("list_parent_surface");
        for (Integer num : AbstractC22354AkF.A1b()) {
            if (C24750yX.areEqual(AbstractC26350Cc2.A00(num), string)) {
                return num;
            }
        }
        return C0RG.A0C;
    }

    public static final String A03(B69 b69) {
        int iIntValue = b69.A02().intValue();
        return iIntValue != 0 ? iIntValue != 1 ? XplatRemoteAsset.UNKNOWN : "thread_details" : "thread_view";
    }

    public static final void A04(BR6 br6, B69 b69) {
        Long lValueOf;
        if (b69.getContext() == null || !b69.isAdded()) {
            return;
        }
        FbUserSession fbUserSession = b69.A01;
        Long lValueOf2 = null;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 82790);
        ThreadKey threadKeyA01 = A01(b69);
        if (threadKeyA01 != null) {
            CSL csl = (CSL) c29931LmA0L.get();
            long j = threadKeyA01.A04;
            if (br6 != null) {
                lValueOf = Long.valueOf(br6.A01);
                lValueOf2 = Long.valueOf(br6.A00);
            } else {
                lValueOf = null;
            }
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(csl.A00);
            C28269DSp c28269DSp = new C28269DSp(1);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c28269DSp);
            if (interfaceExecutorC879147rARm.CtE(new DTD(0, j, mailboxFeatureA0Z, lValueOf2, lValueOf, mailboxFutureImplA06))) {
                return;
            }
            mailboxFutureImplA06.cancel(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(B69 b69) {
        Integer num;
        int iIntValue;
        C24868Bmj c24868Bmj;
        C24868Bmj c24868Bmj2;
        MutableLiveData mutableLiveData;
        C22571Anq c22571Anq;
        if (b69.getContext() == null || !b69.isAdded()) {
            return;
        }
        C273418w.A0G(b69.A0I);
        Context contextRequireContext = b69.requireContext();
        FbUserSession fbUserSession = b69.A01;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            C37221j9 c37221j9 = new C37221j9(contextRequireContext, fbUserSession, EnumC35341fo.A07);
            StaticUnitConfig staticUnitConfig = A0T;
            ImmutableList immutableList = b69.A06;
            boolean zA0Q = C24750yX.A0Q(0, staticUnitConfig, immutableList);
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                ThreadSummary threadSummary = (ThreadSummary) it.next();
                C24750yX.A0F(threadSummary);
                builder.add((Object) c37221j9.A04(staticUnitConfig, threadSummary, C4BY.A00));
            }
            ImmutableList immutableListA01 = C1C4.A01(builder);
            D3T d3t = b69.A03;
            BR6 br6 = (d3t == null || (mutableLiveData = d3t.A01) == null || (c22571Anq = (C22571Anq) mutableLiveData.getValue()) == null) ? null : (BR6) c22571Anq.A00;
            C0M4 c0m4 = b69.A0H.A00;
            c0m4.get();
            boolean z = b69.A09;
            boolean z2 = b69.A07;
            boolean z3 = false;
            if (br6 != null && br6.A02 == zA0Q) {
                z3 = true;
            }
            boolean zIsEmpty = immutableListA01.isEmpty();
            if (z2) {
                if (br6 == null) {
                    if (zIsEmpty) {
                    }
                    iIntValue = num.intValue();
                    if (iIntValue != 0) {
                    }
                    AbstractC93734aB.A1F(16398).execute(new RunnableC28713Dfa(c24868Bmj, b69));
                    c0m4.get();
                    if (iIntValue != 0) {
                        return;
                    } else {
                        return;
                    }
                }
                if (zIsEmpty) {
                    num = (z3 || z) ? C0RG.A0C : C0RG.A01;
                }
                iIntValue = num.intValue();
                if (iIntValue != 0) {
                }
                AbstractC93734aB.A1F(16398).execute(new RunnableC28713Dfa(c24868Bmj, b69));
                c0m4.get();
                if (iIntValue != 0) {
                }
                num = (z3 || z) ? C0RG.A0N : C0RG.A0Y;
                iIntValue = num.intValue();
                if (iIntValue != 0) {
                }
                AbstractC93734aB.A1F(16398).execute(new RunnableC28713Dfa(c24868Bmj, b69));
                c0m4.get();
                if (iIntValue != 0) {
                }
            } else {
                num = C0RG.A00;
                iIntValue = num.intValue();
                if (iIntValue != 0) {
                    c24868Bmj = new C24868Bmj();
                } else if (iIntValue == zA0Q) {
                    FbUserSession fbUserSession2 = b69.A01;
                    if (fbUserSession2 != null) {
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b69.A0E);
                        C26813Cjy c26813Cjy = b69.A0P;
                        C273418w.A0G(b69.A0K);
                        if (b69.A01 != null) {
                            boolean zA1X = C18N.A1X(C1CO.A08(), 36320794666550097L);
                            View.OnClickListener onClickListener = b69.A0N;
                            C24750yX.A0J(migColorSchemeA0o, c26813Cjy);
                            C24750yX.A0G(onClickListener, 5);
                            C24489Bgc c24489Bgc = new C24489Bgc();
                            c24489Bgc.A01 = fbUserSession2;
                            c24489Bgc.A03 = migColorSchemeA0o;
                            c24489Bgc.A02 = c26813Cjy;
                            c24489Bgc.A04 = zA1X;
                            c24489Bgc.A00 = onClickListener;
                            c24868Bmj2 = c24489Bgc;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c24868Bmj = c24868Bmj2;
                        }
                    }
                } else if (num != C0RG.A0C) {
                    List listA0e = immutableListA01;
                    if (num == C0RG.A0N) {
                        listA0e = AbstractC12100Xa.A0e(C24750yX.A07(new C477428f(A0S, C0RG.A00, "")), immutableListA01);
                    }
                    MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(b69.A0E);
                    FbUserSession fbUserSession3 = b69.A01;
                    if (fbUserSession3 != null) {
                        C44941yE c44941yE = b69.A04;
                        if (c44941yE == null) {
                            str = "itemViewBinder";
                        } else {
                            C4KC c4kc = b69.A0Q;
                            C0M4 c0m4A0I = AbstractC165607oQ.A0I(b69.A0K);
                            if (b69.A01 != null) {
                                boolean zA1X2 = C18N.A1X(C1CO.A08(), 36320794666615634L);
                                c0m4A0I.get();
                                if (b69.A01 != null) {
                                    boolean zA1X3 = C18N.A1X(C1CO.A08(), 36320794667271001L);
                                    C26812Cjx c26812Cjx = b69.A0O;
                                    View.OnClickListener onClickListener2 = b69.A0M;
                                    C18O.A1N(migColorSchemeA0o2, 1, c4kc);
                                    AbstractC165637oT.A1O(c26812Cjx, onClickListener2);
                                    C24759Bky c24759Bky = new C24759Bky();
                                    c24759Bky.A05 = migColorSchemeA0o2;
                                    c24759Bky.A01 = fbUserSession3;
                                    c24759Bky.A06 = listA0e;
                                    c24759Bky.A03 = c44941yE;
                                    c24759Bky.A04 = c4kc;
                                    c24759Bky.A07 = zA1X2;
                                    c24759Bky.A08 = zA1X3;
                                    c24759Bky.A02 = c26812Cjx;
                                    c24759Bky.A00 = onClickListener2;
                                    c24868Bmj2 = c24759Bky;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c24868Bmj = c24868Bmj2;
                                }
                            }
                        }
                    }
                }
                AbstractC93734aB.A1F(16398).execute(new RunnableC28713Dfa(c24868Bmj, b69));
                c0m4.get();
                if (iIntValue != 0 || iIntValue == 2) {
                    return;
                }
                if (iIntValue != 1 && iIntValue != 3 && iIntValue != 4) {
                    throw C18N.A16();
                }
                if (b69.A08) {
                    return;
                }
                b69.A08 = true;
                ThreadKey threadKeyA01 = A01(b69);
                if (threadKeyA01 == null) {
                    return;
                }
                long j = threadKeyA01.A04;
                A0O a0o = (A0O) C272118f.A01(69537);
                FbUserSession fbUserSession4 = b69.A01;
                if (fbUserSession4 != null) {
                    Cw1.A00(EnumC25939CKl.A03, (Cw1) C1C7.A02(null, fbUserSession4, 82791)).A00(j);
                    if (b69.A01 != null) {
                        int iIntValue2 = b69.A02().intValue();
                        A0O.A00(a0o).A02(new CommunityMessagingLoggerModel(null, null, null, null, String.valueOf(j), null, iIntValue2 != 0 ? iIntValue2 != 1 ? XplatRemoteAsset.UNKNOWN : "sidechats_button" : "thread_nav_icon", "subthread_list", "subthread_list_rendered", A03(b69), null, null));
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A06(B69 b69, U9T u9t) {
        List<E6T> listAiS = u9t != null ? u9t.AiS() : null;
        boolean z = false;
        if (listAiS == null || listAiS.isEmpty()) {
            ImmutableList immutableListA0c = b69.A06;
            if (!immutableListA0c.isEmpty()) {
                immutableListA0c = C18N.A0c();
            }
            b69.A06 = immutableListA0c;
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (E6T e6t : listAiS) {
                if (e6t instanceof C30433EMw) {
                    arrayListA0t.add(((C30433EMw) e6t).A00);
                }
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj : arrayListA0t) {
                if (((ThreadSummary) obj).A1Y != null) {
                    arrayListA0t2.add(obj);
                }
            }
            b69.A06 = ImmutableList.copyOf((Collection) arrayListA0t2);
            if (arrayListA0t2.size() != arrayListA0t.size()) {
                z = true;
            }
        }
        b69.A09 = z;
        A05(b69);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.Pj8] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    public static final void A07(B69 b69, boolean z) {
        String strA03;
        C22724AqU c22724AqUA00;
        String strValueOf;
        CO8 co8;
        String str;
        String str2;
        String str3;
        ThreadKey threadKeyA01 = A01(b69);
        if (threadKeyA01 != null) {
            if (z) {
                CHG chg = MigBottomSheetDialogFragment.A00;
                AbstractC202339in.A00(AbstractC22355AkG.A0C(b69), CL9.A04, threadKeyA01.A04);
            } else {
                SidechatsGenericNuxFragment.A04.A00(AbstractC22355AkG.A0C(b69), CL9.A03, threadKeyA01);
            }
            A0O a0o = (A0O) C272118f.A01(69537);
            FbUserSession fbUserSession = b69.A01;
            if (z) {
                if (fbUserSession != null) {
                    long j = threadKeyA01.A04;
                    strA03 = A03(b69);
                    c22724AqUA00 = A0O.A00(a0o);
                    strValueOf = String.valueOf(j);
                    co8 = null;
                    str = "learn_more";
                    str2 = "subthread_list_null_state_view";
                    str3 = "subthread_list_null_state_message";
                    c22724AqUA00.A03(new CommunityMessagingLoggerModel(co8, co8, co8, co8, strValueOf, co8, str, str2, str3, strA03, co8, co8));
                    return;
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            if (fbUserSession != null) {
                long j2 = threadKeyA01.A04;
                strA03 = A03(b69);
                c22724AqUA00 = A0O.A00(a0o);
                strValueOf = String.valueOf(j2);
                co8 = null;
                str = "learn_more";
                str2 = "subthread_list_view";
                str3 = "subthread_list_header_message";
                c22724AqUA00.A03(new CommunityMessagingLoggerModel(co8, co8, co8, co8, strValueOf, co8, str, str2, str3, strA03, co8, co8));
                return;
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b3 A[Catch: IllegalStateException -> 0x00d5, TryCatch #0 {IllegalStateException -> 0x00d5, blocks: (B:19:0x00a7, B:21:0x00b3, B:22:0x00ba, B:23:0x00bb), top: B:30:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bb A[Catch: IllegalStateException -> 0x00d5, TryCatch #0 {IllegalStateException -> 0x00d5, blocks: (B:19:0x00a7, B:21:0x00b3, B:22:0x00ba, B:23:0x00bb), top: B:30:0x00a7 }] */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        ThreadKey threadKeyA01;
        FbUserSession fbUserSession;
        FbUserSession fbUserSessionA0C = AbstractC22361AkM.A0C(this, this.A0F);
        this.A01 = fbUserSessionA0C;
        if (fbUserSessionA0C != null) {
            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSessionA0C, 82790);
            ThreadKey threadKeyA012 = A01(this);
            if (threadKeyA012 != null) {
                Context contextRequireContext = requireContext();
                FbUserSession fbUserSession2 = this.A01;
                if (fbUserSession2 != null) {
                    D3T d3t = new D3T();
                    d3t.A00 = contextRequireContext;
                    d3t.A04 = threadKeyA012;
                    d3t.A02 = fbUserSession2;
                    MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(D3T.A07);
                    d3t.A01 = mutableLiveDataA0B;
                    d3t.A03 = AbstractC22354AkF.A0F();
                    d3t.A06 = C29963E3e.A00(d3t, 9);
                    d3t.A05 = new C22497Amb(d3t, 1);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A03 = d3t;
                    if (mutableLiveDataA0B != null) {
                        mutableLiveDataA0B.observe(this, this.A0A);
                    }
                    CSL csl = (CSL) c29931LmA0L.get();
                    if (this.A01 != null) {
                        long j = threadKeyA012.A04;
                        C29963E3e c29963E3eA00 = C29963E3e.A00(this, 7);
                        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(csl.A01);
                        C22388Ako c22388Ako = new C22388Ako((Function1) c29963E3eA00, 49);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388Ako);
                        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C28276DSw(11, j, mailboxFeatureA0Z, mailboxFutureImplA06), false);
                        threadKeyA01 = A01(this);
                        if (threadKeyA01 != null) {
                            A06(this, null);
                            Fh7 fh7 = (Fh7) C273418w.A0D(this.A0L);
                            FbUserSession fbUserSession3 = this.A01;
                            if (fbUserSession3 != null) {
                                fh7.A02(fbUserSession3, new DLS(this, this, threadKeyA01), threadKeyA01);
                            }
                        }
                        try {
                            C2BR c2br = (C2BR) C273418w.A0D(this.A0G);
                            fbUserSession = this.A01;
                            if (fbUserSession != null) {
                                C24750yX.A0O("fbUserSession");
                                throw C0RU.createAndThrow();
                            }
                            c2br.A00(requireContext(), fbUserSession, UserKey.A00(C18O.A0Z())).A02(new DM3(this, 1));
                            return;
                        } catch (IllegalStateException e) {
                            C18960nH.A0H(__redex_internal_original_name, "forcePopulateDefaultSubthreadImageForFacepile failed", e);
                            return;
                        }
                    }
                }
            } else {
                threadKeyA01 = A01(this);
                if (threadKeyA01 != null) {
                }
                C2BR c2br2 = (C2BR) C273418w.A0D(this.A0G);
                fbUserSession = this.A01;
                if (fbUserSession != null) {
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A05 = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1654715225);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A02 = lithoViewA0Q;
        C0DX.A08(299696204, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-2007911361);
        super.onDestroyView();
        this.A02 = null;
        C0DX.A08(-1704604195, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        String str;
        int iA02 = C0DX.A02(127291119);
        super.onPause();
        C44941yE c44941yE = this.A04;
        if (c44941yE != null) {
            c44941yE.A00();
            D3T d3t = this.A03;
            if (d3t != null) {
                ((C23K) AbstractC29061Hl.A06(d3t.A02, 66145)).A01(d3t.A05);
            }
            this.A08 = false;
            ThreadKey threadKeyA01 = A01(this);
            if (threadKeyA01 != null) {
                long j = threadKeyA01.A04;
                A0O a0o = (A0O) C272118f.A01(69537);
                if (this.A01 == null) {
                    str = "fbUserSession";
                } else {
                    A0O.A00(a0o).A03(new CommunityMessagingLoggerModel(null, null, null, null, String.valueOf(j), null, null, "subthread_list", "subthread_list_exit", A03(this), null, null));
                }
            }
            C0DX.A08(-1567482381, iA02);
            return;
        }
        str = "itemViewBinder";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-105258364);
        super.onResume();
        C44941yE c44941yE = this.A04;
        if (c44941yE == null) {
            C24750yX.A0O("itemViewBinder");
            throw C0RU.createAndThrow();
        }
        c44941yE.A01();
        D3T d3t = this.A03;
        if (d3t != null) {
            D3T.A00(d3t);
            ((C23K) AbstractC29061Hl.A06(d3t.A02, 66145)).A00(d3t.A05);
        }
        A05(this);
        C0DX.A08(1765022426, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        ThreadKey threadKeyA01 = A01(this);
        if (threadKeyA01 != null) {
            AbstractC22364AkP.A0o(bundle, threadKeyA01);
        }
        bundle.putString("list_parent_surface", AbstractC26350Cc2.A00(A02()));
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Resources resources;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        InterfaceC30151EAl interfaceC30151EAl = this.A05;
        if (interfaceC30151EAl != null) {
            Context context = getContext();
            interfaceC30151EAl.CrA((context == null || (resources = context.getResources()) == null) ? null : resources.getString(2132035265));
        }
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession != null) {
            requireContext();
            C44751xt c44751xtA00 = AbstractC68873Dk.A00(fbUserSession);
            Context contextA02 = AbstractC22354AkF.A02(this, 67960);
            CallerContext callerContextA06 = CallerContext.A06(B69.class);
            C34921ew c34921ew = this.A0C;
            C0X0 childFragmentManager = getChildFragmentManager();
            C112925Rc c112925Rc = new C112925Rc(view);
            C4M c4m = new C4M(this);
            FbUserSession fbUserSession2 = this.A01;
            if (fbUserSession2 != null) {
                this.A04 = new C44941yE(contextA02, null, childFragmentManager, this, fbUserSession2, callerContextA06, c34921ew, c112925Rc, null, c44751xtA00, c4m, null, C96P.A00, __redex_internal_original_name);
                A05(this);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
