package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.games.model.InstantGameChannel;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.localmediashare.LocalMediaShareImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.screensharing.ScreenSharingImplementation;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.state.gen.State;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.UnaryOperator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.And */
/* loaded from: classes6.dex */
public final class C22558And extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f967$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22558And(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, int i) {
        super(1);
        this.f967$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A04 = obj3;
        this.A06 = str;
        this.A03 = obj4;
        this.A05 = obj5;
        this.A00 = obj6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:364:0x0371, code lost:
    
        if (r17 == false) goto L365;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x03ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(List list) throws Resources.NotFoundException {
        String strA0t;
        String strA1B;
        String string;
        ImmutableList immutableListBuild;
        String strA0n;
        HT4 ht4;
        String strA0k;
        String strA0t2;
        String strA0n2;
        HT4 ht4A0J;
        HT4 ht42;
        String strA0n3;
        C28066DKl c28066DKl;
        boolean z;
        C23202Ayu c23202Ayu;
        ImmutableList immutableListA1K;
        ImmutableList immutableListA1G;
        String strA0l;
        boolean z2;
        String strA00;
        InstantGameChannel instantGameChannel;
        String string2;
        Object[] objArr;
        String str;
        C24750yX.A0G(list, 0);
        C181728gv c181728gv = (C181728gv) this.A05;
        C27302CsH c27302CsH = (C27302CsH) C273418w.A0D(c181728gv.A04);
        FbUserSession fbUserSession = (FbUserSession) this.A00;
        View view = (View) this.A04;
        HT4 ht43 = (HT4) this.A03;
        C181718gu c181718gu = (C181718gu) this.A02;
        C6ZG c6zg = (C6ZG) this.A01;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC165637oT.A1P(view, ht43, c181718gu);
        C24750yX.A0G(c6zg, 5);
        C27839D9c c27839D9c = (C27839D9c) C273418w.A0D(c27302CsH.A03);
        C58462jc c58462jc = (C58462jc) ht43.A0T(C58462jc.class, -370149678);
        if (c58462jc == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            HT4 ht4A0J2 = C18N.A0J(c58462jc, C58462jc.class, 178851754, 1602354731);
            if (ht4A0J2 != null && (ht4A0J = C18N.A0J(ht4A0J2, C58462jc.class, 106642994, 1585326266)) != null && (ht42 = (HT4) ht4A0J.A0R(C58462jc.class, 1434650999)) != null && (strA0n3 = ht42.A0n()) != null && strA0n3.length() != 0) {
                C28060DKf c28060DKf = new C28060DKf();
                c28060DKf.A00 = strA0n3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) c28060DKf);
            }
            C273418w.A0G(c27839D9c.A03);
            ThreadKey threadKey = c181718gu.A03;
            User userA00 = ((C48332Ba) AbstractC93754aD.A0m(c27839D9c.A01, fbUserSession, 65744)).A00(ThreadKey.A0R(threadKey));
            boolean zA1V = userA00 != null ? AbstractC165627oS.A1V(userA00.A03 ? 1 : 0) : false;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            String strA0m = c58462jc.A0m();
            String str6 = strA0m != null ? strA0m : null;
            String strA0l2 = c58462jc.A0l();
            String str7 = strA0l2 != null ? strA0l2 : null;
            String strA0t3 = c58462jc.A0t(190792385);
            boolean booleanValue = c58462jc.getBooleanValue(297677996);
            HT4 ht44 = (HT4) c58462jc.A0P(C58462jc.class, -1587208257);
            if (ht44 != null && (strA0n2 = ht44.A0n()) != null) {
                str4 = strA0n2;
            }
            HT4 ht4A0J3 = C18N.A0J(c58462jc, C58462jc.class, 979033755, -2040825773);
            if (ht4A0J3 != null && (strA0t2 = ht4A0J3.A0t(394336687)) != null) {
                str2 = strA0t2;
            }
            HT4 ht4A0J4 = C18N.A0J(c58462jc, C58462jc.class, -2079744029, -412661408);
            if (ht4A0J4 != null && (ht4 = (HT4) ht4A0J4.A0Q(C58462jc.class, 872887696)) != null && (strA0k = ht4.A0k()) != null) {
                str3 = strA0k;
            }
            HT4 ht4A0J5 = C18N.A0J(c58462jc, C58462jc.class, 190462477, -2099562881);
            if (ht4A0J5 != null && (strA0n = ht4A0J5.A0n()) != null) {
                str5 = strA0n;
            }
            boolean booleanValue2 = c58462jc.getBooleanValue(1565553213);
            if (str4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (str7 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C28065DKk c28065DKk = new C28065DKk();
            c28065DKk.A02 = str6;
            c28065DKk.A04 = str4;
            c28065DKk.A01 = str7;
            c28065DKk.A05 = str5;
            c28065DKk.A06 = strA0t3;
            c28065DKk.A00 = str2;
            c28065DKk.A03 = str3;
            c28065DKk.A07 = list;
            c28065DKk.A09 = booleanValue;
            c28065DKk.A0A = booleanValue2;
            c28065DKk.A08 = zA1V;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builderA0x.add((Object) c28065DKk);
            boolean zA03 = C27839D9c.A03(c58462jc);
            if (c58462jc.getBooleanValue(837536860)) {
                if (zA03) {
                    C27839D9c.A02(c27839D9c, builderA0x, 2132030580);
                    C27839D9c.A01(c58462jc, c181718gu, builderA0x, true);
                }
                C27839D9c.A00(c58462jc, c27839D9c, builderA0x);
            } else {
                if (!c58462jc.A1F().isEmpty()) {
                    User userA002 = ((C48332Ba) AbstractC93754aD.A0m(c27839D9c.A01, fbUserSession, 65744)).A00(ThreadKey.A0R(threadKey));
                    if (!c58462jc.getBooleanValue(-1015661335) || userA002 == null) {
                        C27839D9c.A02(c27839D9c, builderA0x, 2132030580);
                    } else {
                        String strA11 = AbstractC22359AkK.A11(c27839D9c.A00.getResources(), userA002.A0a.displayName, 2132030579);
                        C28062DKh c28062DKh = new C28062DKh();
                        c28062DKh.A00 = strA11;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builderA0x.add((Object) c28062DKh);
                    }
                    C27839D9c.A01(c58462jc, c181718gu, builderA0x, zA03);
                }
                C27839D9c.A00(c58462jc, c27839D9c, builderA0x);
                HT4 ht4A0J6 = C18N.A0J(c58462jc, C58462jc.class, -894778289, 31933678);
                String strA0k2 = ht4A0J6 != null ? ht4A0J6.A0k() : null;
                ImmutableList immutableListA0c = c58462jc.A0c(99469071, C58462jc.class, -912120749);
                if (!immutableListA0c.isEmpty() && strA0k2 != null && strA0k2.length() != 0) {
                    C27273Crl c27273Crl = (C27273Crl) C273418w.A0D(c27839D9c.A02);
                    if (!immutableListA0c.isEmpty()) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        C4GG c4ggA0e = C18N.A0e(immutableListA0c);
                        while (c4ggA0e.hasNext()) {
                            TreeJNI treeJNI = (TreeJNI) c4ggA0e.next();
                            C24750yX.A0F(treeJNI);
                            AbstractC22356AkH.A1V(Long.valueOf(treeJNI.getTimeValue(109757538)), Long.valueOf(treeJNI.getTimeValue(100571)), arrayListA0t);
                        }
                        ArrayList arrayListA0v = AnonymousClass001.A0v(arrayListA0t);
                        C0VB.A02(arrayListA0v, C28909Dik.A00);
                        Iterator it = arrayListA0v.iterator();
                        long jA07 = -1;
                        while (it.hasNext()) {
                            C03R c03rA12 = AbstractC22353AkE.A12(it);
                            if (AnonymousClass001.A07(c03rA12.first) <= jA07 || AnonymousClass001.A07(c03rA12.second) <= AnonymousClass001.A07(c03rA12.first)) {
                                C18960nH.A0N("PageHoursCommon", "Got invalid hours struct! (%s, %s)", c03rA12.first, c03rA12.second);
                            }
                            jA07 = AnonymousClass001.A07(c03rA12.second);
                        }
                        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(c27273Crl.A02);
                        C24750yX.A0C(TimeZone.getDefault());
                        C24750yX.A0G(interfaceC17960lN, 1);
                        long offset = 28800 + (((r14.getOffset(1000 * r16) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) + (interfaceC17960lN.now() / 1000)) % 604800);
                        long jA072 = AnonymousClass001.A07(((C03R) arrayListA0v.get(arrayListA0v.size() - 1)).second) + 1;
                        Iterator it2 = arrayListA0v.iterator();
                        while (it2.hasNext()) {
                            C03R c03rA122 = AbstractC22353AkE.A12(it2);
                            long jA073 = AnonymousClass001.A07(c03rA122.second);
                            if (jA072 < jA073) {
                                if (jA072 > offset) {
                                    continue;
                                }
                                jA072 = AnonymousClass001.A07(c03rA122.second) + 1;
                            } else {
                                if (offset < jA072) {
                                }
                                long jA074 = AnonymousClass001.A07(c03rA122.first);
                                SimpleDateFormat simpleDateFormat = c27273Crl.A03;
                                String strA12 = AbstractC22357AkI.A12(simpleDateFormat, jA074 * 1000);
                                C24750yX.A0C(strA12);
                                C1D3 c1d3 = c27273Crl.A01;
                                strA1B = AbstractC93734aB.A1B(c1d3.A04(), strA12);
                                String strA122 = AbstractC22357AkI.A12(simpleDateFormat, AnonymousClass001.A07(c03rA122.second) * 1000);
                                C24750yX.A0C(strA122);
                                String strA1B2 = AbstractC93734aB.A1B(c1d3.A04(), strA122);
                                if (strA1B.length() != 0 && strA1B2.length() != 0 && (string = c27273Crl.A00.getResources().getString(2132030581, strA1B, strA1B2, strA0k2)) != null) {
                                    String strA0k3 = AbstractC93744aC.A0k(c27839D9c.A00.getResources(), 2132030578);
                                    C28063DKi c28063DKi = new C28063DKi();
                                    c28063DKi.A00 = strA0k3;
                                    c28063DKi.A01 = string;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builderA0x.add((Object) c28063DKi);
                                }
                            }
                            if (offset <= jA073) {
                                long jA0742 = AnonymousClass001.A07(c03rA122.first);
                                SimpleDateFormat simpleDateFormat2 = c27273Crl.A03;
                                String strA123 = AbstractC22357AkI.A12(simpleDateFormat2, jA0742 * 1000);
                                C24750yX.A0C(strA123);
                                C1D3 c1d32 = c27273Crl.A01;
                                strA1B = AbstractC93734aB.A1B(c1d32.A04(), strA123);
                                String strA1222 = AbstractC22357AkI.A12(simpleDateFormat2, AnonymousClass001.A07(c03rA122.second) * 1000);
                                C24750yX.A0C(strA1222);
                                String strA1B22 = AbstractC93734aB.A1B(c1d32.A04(), strA1222);
                                if (strA1B.length() != 0) {
                                    String strA0k32 = AbstractC93744aC.A0k(c27839D9c.A00.getResources(), 2132030578);
                                    C28063DKi c28063DKi2 = new C28063DKi();
                                    c28063DKi2.A00 = strA0k32;
                                    c28063DKi2.A01 = string;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builderA0x.add((Object) c28063DKi2);
                                }
                            } else {
                                jA072 = AnonymousClass001.A07(c03rA122.second) + 1;
                            }
                        }
                        C18960nH.A0E("PageHoursCommon", "Timestamp didn't belong to any timerange!  This shouldn't be possible!");
                    }
                }
                HT4 ht4A0J7 = C18N.A0J(c58462jc, C58462jc.class, -1147692044, 1374460191);
                if (ht4A0J7 != null && (strA0t = ht4A0J7.A0t(21980740)) != null && strA0t.length() != 0) {
                    String strA0k4 = AbstractC93744aC.A0k(c27839D9c.A00.getResources(), 2132030577);
                    C28063DKi c28063DKi3 = new C28063DKi();
                    c28063DKi3.A00 = strA0k4;
                    c28063DKi3.A01 = strA0t;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) c28063DKi3);
                }
            }
            immutableListBuild = builderA0x.build();
        }
        C24750yX.A0C(immutableListBuild);
        C27839D9c c27839D9c2 = (C27839D9c) C273418w.A0D(c27302CsH.A03);
        CallToAction callToActionA00 = null;
        if (c58462jc != null) {
            boolean zIsEmpty = c58462jc.A1F().isEmpty();
            boolean zA032 = C27839D9c.A03(c58462jc);
            ImmutableList immutableListA1G2 = c58462jc.A1G();
            if (!immutableListA1G2.isEmpty() || (!zIsEmpty && (zA032 || !c58462jc.getBooleanValue(837536860)))) {
                User userA003 = ((C48332Ba) AbstractC93754aD.A0m(c27839D9c2.A01, fbUserSession, 65744)).A00(ThreadKey.A0R(c181718gu.A03));
                if (zA032 || (immutableListA1G2.isEmpty() && !zIsEmpty)) {
                    z2 = true;
                } else {
                    z2 = false;
                    callToActionA00 = AbstractC121895oX.A00((C121885oW) immutableListA1G2.get(0));
                }
                CSG csg = (CSG) C273418w.A0D(c27839D9c2.A03);
                C0X0 c0x0 = c181718gu.A00;
                PlatformRefParams platformRefParams = c181718gu.A01;
                C208989wW c208989wW = (C208989wW) C273418w.A0D(csg.A01);
                boolean z3 = !ht43.getBooleanValue(-76871022);
                CharSequence charSequenceA00 = null;
                if (userA003 != null) {
                    String str8 = userA003.A0a.displayName;
                    if (callToActionA00 != null) {
                        if (!z2) {
                            strA00 = callToActionA00.A00();
                        }
                        instantGameChannel = userA003.A0Z;
                        if (instantGameChannel != null || (str = instantGameChannel.privacyText) == null) {
                            if (platformRefParams != null || Platform.stringIsNullOrEmpty(platformRefParams.A00)) {
                                if (z2) {
                                    strA00 = null;
                                }
                                Context context = c208989wW.A00;
                                if (c0x0 == null && z3 && C18N.A1X(C1CO.A08(), 36317702289437459L)) {
                                    charSequenceA00 = C208989wW.A00(c0x0, fbUserSession, c208989wW, str8, strA00);
                                } else {
                                    string2 = context.getString(2132029368);
                                    objArr = new Object[]{str8};
                                }
                            } else {
                                String str9 = userA003.A1S;
                                if (TextUtils.isEmpty(str9)) {
                                    str9 = userA003.A17;
                                }
                                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("m.me/%s", str9);
                                string2 = c208989wW.A00.getString(2132029372);
                                objArr = new Object[]{str8, strLocaleSafe};
                            }
                            charSequenceA00 = c208989wW.A01(fbUserSession, StringLocaleUtil.A00(string2, objArr));
                        } else {
                            charSequenceA00 = StringLocaleUtil.A00(str, new Object[0]);
                        }
                    }
                    strA00 = c208989wW.A00.getResources().getString(2132029547);
                    instantGameChannel = userA003.A0Z;
                    if (instantGameChannel != null) {
                        if (platformRefParams != null) {
                            if (z2) {
                            }
                            Context context2 = c208989wW.A00;
                            if (c0x0 == null) {
                            }
                            string2 = context2.getString(2132029368);
                            objArr = new Object[]{str8};
                            charSequenceA00 = c208989wW.A01(fbUserSession, StringLocaleUtil.A00(string2, objArr));
                        }
                    }
                }
                C273418w.A0G(c27839D9c2.A03);
                if (charSequenceA00 == null || charSequenceA00.length() == 0) {
                    c28066DKl = new C28066DKl();
                    c28066DKl.A00 = null;
                    c28066DKl.A01 = null;
                } else {
                    if (!c58462jc.getBooleanValue(856858758)) {
                        charSequenceA00 = null;
                    }
                    c28066DKl = new C28066DKl();
                    c28066DKl.A00 = callToActionA00;
                    c28066DKl.A01 = charSequenceA00;
                }
            } else {
                c28066DKl = new C28066DKl();
                c28066DKl.A00 = null;
                c28066DKl.A01 = null;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        DS3 ds3 = new DS3(view, c27302CsH, 11);
        boolean zA00 = AbstractC31971Xk.A00(view.getContext());
        boolean z4 = false;
        if (!zA00 && !immutableListBuild.isEmpty() && (immutableListBuild.get(0) instanceof C28060DKf)) {
            z4 = true;
        }
        if (!zA00) {
            z = z4 ? false : true;
        }
        String str10 = null;
        if (c58462jc != null && (strA0l = c58462jc.A0l()) != null) {
            str10 = strA0l;
        }
        MigColorScheme migColorSchemeA00 = c181718gu.A06;
        if (migColorSchemeA00 == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        if (z4) {
            ViewGroup viewGroup = (ViewGroup) view;
            C18O.A1O(viewGroup, 2, migColorSchemeA00);
            c23202Ayu = new C23202Ayu();
            c23202Ayu.A01 = fbUserSession;
            c23202Ayu.A00 = viewGroup;
            c23202Ayu.A03 = ds3;
            c23202Ayu.A05 = str10;
            c23202Ayu.A02 = c27302CsH;
            c23202Ayu.A04 = migColorSchemeA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c23202Ayu = null;
        }
        ViewGroup viewGroup2 = (ViewGroup) view;
        View childAt = viewGroup2.getChildAt(0);
        C24750yX.A0K(childAt, "null cannot be cast to non-null type com.facebook.litho.LithoView");
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LandingPageRootComponent_");
        ThreadKey threadKey2 = c181718gu.A03;
        String strA0b = AnonymousClass001.A0b(threadKey2, sbA0k);
        C27222Cqr c27222Cqr = new C27222Cqr(fbUserSession, c27302CsH, c6zg);
        Gw1 gw1 = new Gw1();
        gw1.A00 = c28066DKl;
        gw1.A01 = c6zg;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A01, true));
        C24750yX.A0G(migColorSchemeA00, 10);
        C24805Bli c24805Bli = new C24805Bli();
        c24805Bli.A01 = fbUserSession;
        c24805Bli.A09 = str10;
        c24805Bli.A08 = immutableListBuild;
        c24805Bli.A04 = c27222Cqr;
        c24805Bli.A03 = c28066DKl;
        c24805Bli.A06 = gw1;
        c24805Bli.A05 = ds3;
        c24805Bli.A00 = c23202Ayu;
        c24805Bli.A0A = z;
        c24805Bli.A07 = migColorSchemeA00;
        c24805Bli.A02 = c29xA0d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC138016dJ.A01(c24805Bli, strA0b);
        ((LithoView) childAt).A10(c24805Bli);
        if (z4) {
            C27302CsH.A00(viewGroup2, fbUserSession, ds3, migColorSchemeA00, str10, false);
        }
        D36 d36 = (D36) C273418w.A0D(c27302CsH.A04);
        String strA0m2 = c58462jc == null ? null : c58462jc.A0m();
        C273418w.A0G(c27302CsH.A01);
        boolean z5 = false;
        if (c58462jc != null && (immutableListA1G = c58462jc.A1G()) != null && AbstractC165607oQ.A1b(immutableListA1G)) {
            z5 = true;
        }
        C273418w.A0G(c27302CsH.A01);
        boolean z6 = false;
        if (c58462jc != null && (immutableListA1K = c58462jc.A1K(-199389924, 144739029)) != null && AbstractC165607oQ.A1b(immutableListA1K)) {
            z6 = true;
        }
        NavigationTrigger navigationTrigger = c181718gu.A05;
        if (strA0m2 != null && strA0m2.length() != 0) {
            C27105Cow c27105Cow = (C27105Cow) C273418w.A0D(d36.A00);
            long jNow = c27105Cow.A01.now();
            ArrayMap arrayMap = c27105Cow.A00;
            Number number = (Number) arrayMap.get(strA0m2);
            if (number == null || jNow - number.longValue() > 60000) {
                arrayMap.put(strA0m2, Long.valueOf(jNow));
                InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                String strA002 = C18M.A00(1763);
                C1OD c1od = C1OD.A02;
                C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aGA0K, c1od, strA002);
                if (c62112rgA00.isSampled()) {
                    AbstractC93744aC.A1A(c62112rgA00, Long.parseLong(strA0m2));
                    c62112rgA00.A7f(C18M.A00(32), "platform_welcome_page");
                    c62112rgA00.A7f("navigation_trigger", AbstractC93754aD.A0s(navigationTrigger));
                    c62112rgA00.A5N("has_icebreaker_list", Boolean.valueOf(z6));
                    c62112rgA00.Beo();
                }
                C62112rg c62112rgA002 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), c1od, C18M.A00(1490));
                if (c62112rgA002.isSampled() && z5) {
                    AbstractC22363AkO.A1C(new C23256Azo(), c62112rgA002, strA0m2);
                    C23255Azn c23255Azn = new C23255Azn();
                    c23255Azn.A06(TraceFieldType.Duration, C18O.A0Z());
                    c62112rgA002.A7h(c23255Azn, "loading");
                    c62112rgA002.Beo();
                }
                C273418w.A0G(d36.A02);
                ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(UserKey.A00(C18O.A0c(strA0m2)));
            }
        }
        D36 d362 = (D36) C273418w.A0D(c27302CsH.A04);
        String strA15 = AbstractC93734aB.A15(threadKey2);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        Iterator<E> it3 = immutableListBuild.iterator();
        while (it3.hasNext()) {
            E7L e7l = (E7L) it3.next();
            if (e7l.BO5() == C0RG.A0N) {
                C28064DKj c28064DKj = (C28064DKj) e7l;
                String str11 = c28064DKj.A04;
                arrayListA0t2.add(str11);
                arrayListA0t3.add(c28064DKj.A03);
                C27801D4z c27801D4z = (C27801D4z) C273418w.A0D(d362.A01);
                long j = c28064DKj.A02.A03.A02;
                int i = c28064DKj.A00;
                C24750yX.A0G(C0RG.A0Y, 3);
                C2L6 c2l6 = new C2L6(C38941mF.A00);
                if (str11 != null && str11.length() != 0) {
                    c2l6.A0r("message", str11);
                }
                if (i >= 0) {
                    c2l6.A0n("position", i);
                }
                C34375GKo c34375GKo = (C34375GKo) C273418w.A0D(c27801D4z.A02);
                Integer num = C0RG.A0u;
                Pi8 pi8 = Pi8.A03;
                Locale locale = Locale.US;
                C24750yX.A0D(locale);
                c34375GKo.A01(pi8, c2l6, num, AbstractC93734aB.A1B(locale, "ANDROID_WELCOME_PAGE"), C27801D4z.A03, j);
                C273418w.A0G(((C27038Cnp) C273418w.A0D(c27801D4z.A00)).A00);
            }
        }
        if (!arrayListA0t2.isEmpty()) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(473));
            if (c62112rgA0A.isSampled()) {
                AbstractC22363AkO.A1C(new C23251Azj(), c62112rgA0A, strA15);
                C23250Azi c23250Azi = new C23250Azi();
                c23250Azi.A08(AbstractC165597oP.A00(98), arrayListA0t2);
                c23250Azi.A06("num_items", C18N.A0l(arrayListA0t2.size()));
                c62112rgA0A.A7h(c23250Azi, AbstractC165597oP.A00(182));
                c62112rgA0A.Beo();
            }
        }
        C22991Av2 c22991Av2 = (C22991Av2) C273418w.A0D(c181728gv.A05);
        String str12 = this.A06;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str12, "page_id");
        C06T.A00(c06tA0Q, "MESSAGE", AbstractC165597oP.A00(12));
        C06T.A00(c06tA0Q, "MESSAGE", AbstractC165597oP.A00(218));
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BAK.class, "MaybeStartOrganicIntakeForm", null, "input", "fbandroid", -1570230741, 384, 2726584419L, 2726584419L, false, true));
        C5LB c5lb = (C5LB) C273418w.A0D(c22991Av2.A03);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c99824lLA02, 325978678454281L);
        c5lb.A04(new C30613EWf(1), AbstractC119455kA.A00(c1obA02.A05(c99824lLA02, C1081055s.A01)), "maybe_trigger_intake_form");
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x010a  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(final Object obj) throws InterruptedException, Resources.NotFoundException {
        CLU cluA01;
        CO2 co2A00;
        MemoryViewModel memoryViewModel;
        int iIncrementAndGet;
        final C184758mY c184758mY;
        C64702wS c64702wS;
        switch (this.f967$t) {
            case 0:
                String str = (String) obj;
                C24750yX.A0G(str, 0);
                C6Xc c6Xc = (C6Xc) this.A03;
                InterfaceC21943Ad2 interfaceC21943Ad2 = (InterfaceC21943Ad2) this.A04;
                String str2 = this.A06;
                C8XB c8xb = (C8XB) this.A05;
                InterfaceC22081AfH interfaceC22081AfH = (InterfaceC22081AfH) this.A00;
                C177778Wx c177778Wx = (C177778Wx) this.A02;
                boolean z = c177778Wx != null ? c177778Wx.A01 : false;
                if (str2 != null && !str2.equals(AbstractC165597oP.A00(761)) && c8xb.A06 != null) {
                    c8xb.A06 = null;
                    long jNow = c6Xc.A02.now();
                    c8xb.A0B.set(jNow);
                    c8xb.A01 = c8xb.A08.get();
                    c8xb.A03 = c8xb.A0A.get();
                    c8xb.A02 = c8xb.A09.get();
                    c8xb.A00 = c8xb.A07.get();
                    if (z || ((C48522Bt) C273418w.A0D(C8X6.A0A)).A00()) {
                        c8xb.A07.set(0);
                        c8xb.A08.set(0);
                        c8xb.A0A.set(0);
                        c8xb.A09.set(0);
                    }
                    ((C135546Xa) C273418w.A0D(C8X6.A0B)).Chl(new AVI(interfaceC21943Ad2, c6Xc, interfaceC22081AfH, str, str2, jNow));
                    break;
                }
                break;
            case 1:
                A00((List) obj);
                break;
            case 2:
                ThreadKey threadKey = (ThreadKey) obj;
                C24750yX.A0G(threadKey, 0);
                C22485AmP c22485AmP = (C22485AmP) this.A02;
                Context context = (Context) this.A00;
                HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) this.A03;
                String str3 = this.A06;
                InterfaceC30145EAf interfaceC30145EAf = (InterfaceC30145EAf) this.A05;
                HT1 ht1 = (HT1) C272118f.A01(65574);
                InterfaceC164647mX interfaceC164647mXA00 = D2W.A00(highlightsFeedContent);
                InterfaceC164647mX interfaceC164647mXA6k = interfaceC164647mXA00.A6k(C1297669b.A00, new C130816Dl(C0RG.A0Y, "", true, false));
                C113905Vz c113905Vz = new C113905Vz();
                c113905Vz.A03 = true;
                c113905Vz.A02 = str3;
                c113905Vz.A0A = AbstractC93744aC.A0j();
                c113905Vz.A01(C1298169g.A00, new C186408pw(interfaceC164647mXA6k, AbstractC1520379k.A00(ht1, interfaceC164647mXA00)));
                NavigationTrigger navigationTrigger = (NavigationTrigger) AbstractC93744aC.A0h(AbstractC26705CiD.A00, highlightsFeedContent.A01);
                FriendsTabFragment friendsTabFragment = c22485AmP.A00;
                ((C148316vo) friendsTabFragment.A0g.get()).A00(c113905Vz);
                if (navigationTrigger == null) {
                    navigationTrigger = AbstractC26707CiG.A00;
                }
                DWs dWs = new DWs(friendsTabFragment.getActivity(), context, friendsTabFragment.mView, null, friendsTabFragment.A03, highlightsFeedContent, interfaceC30145EAf);
                friendsTabFragment.A15.get();
                DWu.A02(friendsTabFragment.A03, DWu.A00(context, threadKey, navigationTrigger, dWs, ImmutableList.m411of((Object) new C149926yW(friendsTabFragment.A03, context))), new C5W2(c113905Vz), AbstractC147366u7.A00(C0RG.A01));
                C22710AqA c22710AqAA00 = ((C22711AqC) this.A04).A00(context);
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                synchronized (c22710AqAA00) {
                    C24750yX.A0G(anonymousClass473, 0);
                    int i = highlightsFeedContent.A01;
                    if ((C22710AqA.A0B(i) || !C22710AqA.A0C(highlightsFeedContent)) && (cluA01 = AbstractC27691D0a.A01(Integer.valueOf(i))) != null && (co2A00 = AbstractC26420CdB.A00(cluA01)) != null) {
                        C22710AqA.A07(c22710AqAA00, C22383Akj.A0B(co2A00, c22710AqAA00, 23), 1);
                    }
                }
                int i2 = highlightsFeedContent.A01;
                if (i2 != CLU.A0F.value) {
                    if (i2 == CLU.A0D.value && (memoryViewModel = (MemoryViewModel) highlightsFeedContent.A0q.getValue()) != null) {
                        C120065lK.A02(AbstractC22358AkJ.A0h(), memoryViewModel, 6L, 7L, false);
                        break;
                    }
                } else {
                    ((C81433qH) AbstractC29061Hl.A06(anonymousClass473, 83211)).A0I(EnumC81683qh.HIGHLIGHTS_TAB, 14);
                    break;
                }
                break;
            case 3:
                String str4 = (String) obj;
                C24750yX.A0G(str4, 0);
                FragmentActivity fragmentActivity = (FragmentActivity) this.A02;
                AnonymousClass473 anonymousClass4732 = (AnonymousClass473) this.A01;
                C24750yX.A0G(anonymousClass4732, 0);
                ThreadKey threadKey2 = (ThreadKey) this.A04;
                AbstractC26618Cgi.A00(fragmentActivity, fragmentActivity, new KOM(0, this.A05, fragmentActivity, this.A03, threadKey2, anonymousClass4732, this.A00), new C39671Isz(anonymousClass4732, null, new C40982JaC(CKR.A08, new C41779JnP(0.0f, 1535, false, true), null, null, null, str4, this.A06, 256127, threadKey2.A19(), threadKey2.A16())));
                break;
            default:
                C24750yX.A0G(obj, 0);
                final Thread threadCurrentThread = Thread.currentThread();
                final C80113nm c80113nm = (C80113nm) this.A03;
                C0K4 c0k4 = c80113nm.A06;
                Executor executor = (Executor) c0k4.getValue();
                int size = (!(executor instanceof C64702wS) || (c64702wS = (C64702wS) executor) == null) ? -1 : c64702wS.A00.size();
                final C80003nb c80003nb = (C80003nb) this.A02;
                if (c80003nb != null) {
                    String str5 = this.A06;
                    C24750yX.A0G(str5, 1);
                    iIncrementAndGet = c80003nb.A01.incrementAndGet();
                    QuickPerformanceLogger quickPerformanceLogger = c80003nb.A00;
                    quickPerformanceLogger.markerStart(16267571, iIncrementAndGet);
                    quickPerformanceLogger.markerAnnotate(16267571, iIncrementAndGet, "local_call_id", str5);
                    quickPerformanceLogger.markerAnnotate(16267571, iIncrementAndGet, "is_sync", false);
                    quickPerformanceLogger.markerAnnotate(16267571, iIncrementAndGet, "dispatch_from_thread", threadCurrentThread.getName());
                    quickPerformanceLogger.markerAnnotate(16267571, iIncrementAndGet, "queue_size_on_dispatch", size);
                } else {
                    iIncrementAndGet = -1;
                }
                C80023nd c80023nd = (C80023nd) c80113nm.getState();
                if (!AbstractC79983nZ.A00().A00()) {
                    c184758mY = null;
                } else if (C4M8.A00(1, obj)) {
                    if (AbstractC79983nZ.A00().A02() && ((AbstractC191508zu) ((C4M8) obj).A00).A01) {
                        final C0BN c0bn = new C0BN();
                        final C03G c03g = new C03G();
                        final C03G c03g2 = new C03G();
                        AbstractC79973nY.A00.updateAndGet(new UnaryOperator() { // from class: X.8CN
                            @Override // java.util.function.Function
                            public /* bridge */ /* synthetic */ Object apply(Object obj2) {
                                AbstractC186988qx abstractC186988qx;
                                State state;
                                HTN htn = (HTN) obj2;
                                c03g.element = htn;
                                if (htn != null && (abstractC186988qx = ((C80023nd) htn.AqB().invoke()).A00) != null && (state = (State) AbstractC186988qx.A04(State.CONVERTER, abstractC186988qx)) != null && state.isActive) {
                                    return htn;
                                }
                                C80113nm c80113nm2 = c80113nm;
                                if (!C24750yX.areEqual(htn, c80113nm2)) {
                                    c03g2.element = c80113nm2;
                                    c0bn.element = true;
                                }
                                return c80113nm2;
                            }
                        });
                        if (c0bn.element) {
                            c184758mY = new C184758mY((C80113nm) c03g.element, (C80113nm) c03g2.element, c80003nb, iIncrementAndGet);
                        }
                    }
                } else if (obj instanceof AbstractC186988qx) {
                    AbstractC186988qx abstractC186988qx = c80023nd.A00;
                    if (abstractC186988qx != null) {
                        InterfaceC881448s interfaceC881448s = State.CONVERTER;
                        C24750yX.A0D(interfaceC881448s);
                        State state = (State) abstractC186988qx.A05(interfaceC881448s);
                        if (state == null || !state.isActive) {
                            InterfaceC881448s interfaceC881448s2 = State.CONVERTER;
                            C24750yX.A0D(interfaceC881448s2);
                            State state2 = (State) ((AbstractC186988qx) obj).A05(interfaceC881448s2);
                            if (state2 != null && state2.isActive) {
                                C80113nm c80113nm2 = (C80113nm) AbstractC79973nY.A00.getAndSet(c80113nm);
                                if (!C24750yX.areEqual(c80113nm2, c80113nm)) {
                                    c184758mY = new C184758mY(c80113nm2, c80113nm, c80003nb, iIncrementAndGet);
                                }
                            }
                        }
                    }
                }
                Executor executor2 = (Executor) c0k4.getValue();
                final AtomicInteger atomicInteger = (AtomicInteger) this.A00;
                final Function2 function2 = (Function2) this.A04;
                final List list = (List) this.A01;
                final Function1 function1 = (Function1) this.A05;
                final int i3 = iIncrementAndGet;
                executor2.execute(new Runnable() { // from class: X.8vx
                    public static final String __redex_internal_original_name = "RpStoreKt$createSubscriptionManagingStoreEnhancer$1$1$2$1";

                    public static Function0 A00(InterfaceC21885Ac4 interfaceC21885Ac4, C80023nd c80023nd2, Object obj2, Object obj3) {
                        Function0 c22472AmC;
                        if (interfaceC21885Ac4 instanceof C8US) {
                            throw AnonymousClass001.A0P("RpStateSubscriber not supported in granular subscribers");
                        }
                        if (interfaceC21885Ac4 instanceof InterfaceC22334Ajv) {
                            c22472AmC = new C22687Apn(23, obj3, interfaceC21885Ac4, c80023nd2, obj2);
                        } else {
                            if (!(interfaceC21885Ac4 instanceof InterfaceC22333Aju)) {
                                if ((interfaceC21885Ac4 instanceof C189608wU) || (interfaceC21885Ac4 instanceof C8NZ)) {
                                    throw AnonymousClass001.A0P("nested GranularSubscribers are not supported");
                                }
                                throw C18N.A16();
                            }
                            c22472AmC = new C22472AmC(46, obj3, interfaceC21885Ac4, c80023nd2);
                        }
                        return c22472AmC;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:108:0x02e2  */
                    /* JADX WARN: Removed duplicated region for block: B:216:0x05b0  */
                    /* JADX WARN: Removed duplicated region for block: B:302:? A[RETURN, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() throws Throwable {
                        int i4;
                        int i5;
                        C0RQ c22687Apn;
                        Function0 function0A00;
                        C0RQ c22687Apn2;
                        Function0 function0A002;
                        int i6;
                        C189608wU c189608wU;
                        C64702wS c64702wS2;
                        boolean zAreEqual = C24750yX.areEqual(threadCurrentThread, Thread.currentThread());
                        AtomicInteger atomicInteger2 = atomicInteger;
                        if (atomicInteger2.incrementAndGet() > 1) {
                            C78333kU.A00.A05("RpStore", "RpStore execution entrant count > 1. Non-serial processing of actions may lead to undefined behavior.", null);
                        }
                        C80113nm c80113nm3 = c80113nm;
                        Executor executor3 = (Executor) c80113nm3.A06.getValue();
                        int size2 = (!(executor3 instanceof C64702wS) || (c64702wS2 = (C64702wS) executor3) == null) ? -1 : c64702wS2.A00.size();
                        C80003nb c80003nb2 = c80003nb;
                        if (c80003nb2 != null) {
                            c80003nb2.A00.markerAnnotate(16267571, i3, "queue_size_on_execution", size2);
                        }
                        final Object obj2 = obj;
                        if (obj2 instanceof C189618wV) {
                            if (c80113nm3.A02()) {
                                C78333kU.A00.A06("RpStore", AbstractC76793hO.A00(663), null);
                                atomicInteger2.decrementAndGet();
                                if (c80003nb2 == null) {
                                    return;
                                }
                                c80003nb2.A00(i3);
                                c189608wU = ((C189618wV) obj2).A00;
                            } else {
                                c189608wU = ((C189618wV) obj2).A00;
                                if (c189608wU.A06) {
                                    C80173ns c80173ns = c80113nm3.A02;
                                    C24750yX.A0G(c80173ns, 0);
                                    if (c189608wU.A06) {
                                        for (Map.Entry entry : c189608wU.A03.entrySet()) {
                                            Object key = entry.getKey();
                                            Object value = entry.getValue();
                                            C24750yX.A0C(value);
                                            for (Object obj3 : (Iterable) value) {
                                                C24750yX.A0F(key);
                                                C24750yX.A0G(key, 0);
                                                C24750yX.A0G(obj3, 1);
                                                Map map = c80173ns.A03;
                                                C02M.A05("SubscriptionManager.registerSelectorToOnChangeMapping", -2143326195);
                                                try {
                                                    Map map2 = (Map) map.get(key);
                                                    if (map2 == null) {
                                                        C07260Aa.A04(obj3, 1);
                                                        map.put(key, C05A.A07(new C03R(obj3, AbstractC16250gj.A1E(c189608wU))));
                                                    } else {
                                                        C07260Aa.A04(obj3, 1);
                                                        List list2 = (List) map2.get(obj3);
                                                        if (list2 == null) {
                                                            map2.put(obj3, AbstractC16250gj.A1E(c189608wU));
                                                        } else {
                                                            list2.add(c189608wU);
                                                        }
                                                    }
                                                    C02M.A00(-1216360642);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    i4 = 1288317286;
                                                }
                                            }
                                        }
                                        Iterator it = c189608wU.A04.entrySet().iterator();
                                        while (it.hasNext()) {
                                            Object key2 = ((Map.Entry) it.next()).getKey();
                                            C24750yX.A0C(key2);
                                            Map map3 = c80173ns.A02;
                                            C02M.A05("SubscriptionManager.registerClassLevelSubscription", -1604034839);
                                            try {
                                                List list3 = (List) map3.get(key2);
                                                if (list3 == null) {
                                                    map3.put(key2, AbstractC16250gj.A1E(c189608wU));
                                                } else {
                                                    list3.add(c189608wU);
                                                }
                                                C02M.A00(-1434394430);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                i4 = -196452869;
                                            }
                                        }
                                        Iterator it2 = c189608wU.A02.entrySet().iterator();
                                        while (it2.hasNext()) {
                                            Object key3 = ((Map.Entry) it2.next()).getKey();
                                            C24750yX.A0C(key3);
                                            Map map4 = c80173ns.A01;
                                            C02M.A05("SubscriptionManager.registerActionSubscription", -2045669457);
                                            try {
                                                List list4 = (List) map4.get(key3);
                                                if (list4 == null) {
                                                    map4.put(key3, AbstractC16250gj.A1E(c189608wU));
                                                } else {
                                                    list4.add(c189608wU);
                                                }
                                                C02M.A00(462286595);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                i4 = -1604601327;
                                            }
                                        }
                                    }
                                }
                                atomicInteger2.decrementAndGet();
                                if (c80003nb2 == null) {
                                    return;
                                } else {
                                    c80003nb2.A00(i3);
                                }
                            }
                            c80003nb2.A00.markerEnd(16263703, c189608wU.A01, (short) 2);
                            return;
                        }
                        if (obj2 instanceof C185168nL) {
                            C80173ns c80173ns2 = c80113nm3.A02;
                            InterfaceC21886Ac5 interfaceC21886Ac5 = ((C185168nL) obj2).A00;
                            C02M.A05("SubscriptionManager.unregister", -558242170);
                            try {
                                ArrayList arrayList = new ArrayList();
                                for (Map map5 : c80173ns2.A03.values()) {
                                    for (Map.Entry entry2 : map5.entrySet()) {
                                        ((List) entry2.getValue()).remove(interfaceC21886Ac5);
                                        if (((List) entry2.getValue()).isEmpty()) {
                                            arrayList.add(entry2.getKey());
                                        }
                                    }
                                    Iterator it3 = arrayList.iterator();
                                    while (it3.hasNext()) {
                                        C07260Aa.A02(map5).remove((Function1) it3.next());
                                    }
                                }
                                Iterator it4 = c80173ns2.A02.values().iterator();
                                while (it4.hasNext()) {
                                    ((List) it4.next()).remove(interfaceC21886Ac5);
                                }
                                Iterator it5 = c80173ns2.A01.values().iterator();
                                while (it5.hasNext()) {
                                    ((List) it5.next()).remove(interfaceC21886Ac5);
                                }
                                i6 = 1194054851;
                                C02M.A00(i6);
                                atomicInteger2.decrementAndGet();
                                if (c80003nb2 == null) {
                                    c80003nb2.A00(i3);
                                    return;
                                }
                                return;
                            } catch (Throwable th4) {
                                th = th4;
                                i4 = 300048866;
                            }
                        } else if (obj2 instanceof C185178nM) {
                            c80113nm3.A0C = true;
                            C80173ns c80173ns3 = c80113nm3.A02;
                            C02M.A05("SubscriptionManager.unregisterAll", 246121334);
                            try {
                                Map map6 = c80173ns3.A03;
                                Iterator it6 = map6.values().iterator();
                                while (it6.hasNext()) {
                                    Iterator it7 = ((Map) it6.next()).values().iterator();
                                    while (it7.hasNext()) {
                                        ((List) it7.next()).clear();
                                    }
                                }
                                map6.clear();
                                Map map7 = c80173ns3.A02;
                                Iterator it8 = map7.values().iterator();
                                while (it8.hasNext()) {
                                    ((List) it8.next()).clear();
                                }
                                map7.clear();
                                Map map8 = c80173ns3.A01;
                                Iterator it9 = map8.values().iterator();
                                while (it9.hasNext()) {
                                    ((List) it9.next()).clear();
                                }
                                map8.clear();
                                i6 = 782988214;
                                C02M.A00(i6);
                                atomicInteger2.decrementAndGet();
                                if (c80003nb2 == null) {
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                i4 = -445849381;
                            }
                        } else {
                            C80023nd c80023nd2 = (C80023nd) c80113nm3.AqB().invoke();
                            if (c80003nb2 != null) {
                                c80003nb2.A00.markerPoint(16267571, i3, "chain_execution_start");
                            }
                            Function2 function22 = function2;
                            final int i7 = i3;
                            Integer numValueOf = Integer.valueOf(i7);
                            List list5 = list;
                            C24750yX.A0G(list5, 0);
                            ((Function1) ((Function1) function22.invoke(numValueOf, new HV9(list5, 16))).invoke(function1.invoke(numValueOf))).invoke(obj2);
                            if (c80003nb2 != null) {
                                c80003nb2.A00.markerPoint(16267571, i7, "chain_execution_end");
                            }
                            final C80023nd c80023nd3 = (C80023nd) c80113nm3.AqB().invoke();
                            C184758mY c184758mY2 = c184758mY;
                            if (c184758mY2 != null) {
                                c184758mY2.A02.countDown();
                                AbstractC79973nY.A03(c184758mY2.A01, c184758mY2.A00);
                            }
                            if (c80003nb2 != null) {
                                c80003nb2.A00.markerPoint(16267571, i7, "on_change_start");
                            }
                            final C80173ns c80173ns4 = c80113nm3.A02;
                            C24750yX.A0G(c80023nd2, 1);
                            C24750yX.A0G(c80023nd3, 2);
                            C02M.A05("SubscriptionManager.onChange", 463827087);
                            try {
                                boolean zAreEqual2 = C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper());
                                C80003nb c80003nb3 = c80173ns4.A00;
                                if (c80003nb3 != null) {
                                    c80003nb3.A00.markerPoint(16267571, i7, "on_change_granular_diffing_start");
                                }
                                int i8 = 0;
                                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                                final ArrayList arrayList2 = new ArrayList();
                                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                                final C0CN c0cn = new C0CN();
                                for (Map.Entry entry3 : c80173ns4.A03.entrySet()) {
                                    Class cls = (Class) entry3.getKey();
                                    Map map9 = (Map) entry3.getValue();
                                    InterfaceC881448s interfaceC881448sA00 = C4NX.A00(cls);
                                    for (Map.Entry entry4 : map9.entrySet()) {
                                        Function1 function12 = (Function1) entry4.getKey();
                                        List list6 = (List) entry4.getValue();
                                        Object objA00 = C80173ns.A00(interfaceC881448sA00, c80023nd2, cls);
                                        Object objA002 = C80173ns.A00(interfaceC881448sA00, c80023nd3, cls);
                                        Object objInvoke = objA00 == null ? null : function12.invoke(objA00);
                                        Object objInvoke2 = objA002 != null ? function12.invoke(objA002) : null;
                                        if (!C24750yX.areEqual(objInvoke, objInvoke2)) {
                                            Iterator it10 = list6.iterator();
                                            while (it10.hasNext()) {
                                                C189608wU c189608wU2 = (C189608wU) ((InterfaceC21886Ac5) it10.next());
                                                if (c189608wU2.A06) {
                                                    i8++;
                                                    if (!(c189608wU2 instanceof C8US)) {
                                                        if (c189608wU2 instanceof InterfaceC22334Ajv) {
                                                            c22687Apn2 = new C22687Apn(24, objInvoke2, c189608wU2, c80023nd3, objInvoke);
                                                        } else if (c189608wU2 instanceof InterfaceC22333Aju) {
                                                            c22687Apn2 = new C22472AmC(47, objInvoke2, c189608wU2, c80023nd3);
                                                        } else {
                                                            C24750yX.A0G(function12, 1);
                                                            InterfaceC21885Ac4 interfaceC21885Ac4 = (InterfaceC21885Ac4) c189608wU2.A05.get(function12);
                                                            if (interfaceC21885Ac4 != null && (function0A002 = A00(interfaceC21885Ac4, c80023nd3, objInvoke, objInvoke2)) != null) {
                                                                arrayList2.add(function0A002);
                                                            }
                                                        }
                                                        arrayList2.add(c22687Apn2);
                                                    }
                                                    linkedHashSet.add(c189608wU2);
                                                }
                                            }
                                        }
                                    }
                                }
                                if (c80003nb3 != null) {
                                    arrayList2.size();
                                    QuickPerformanceLogger quickPerformanceLogger2 = c80003nb3.A00;
                                    quickPerformanceLogger2.markerPoint(16267571, i7, "on_change_granular_diffing_end");
                                    quickPerformanceLogger2.markerAnnotate(16267571, i7, "granular_subscriber_ct", i8);
                                    quickPerformanceLogger2.markerAnnotate(16267571, i7, "granular_subscriber_triggered_ct", i8);
                                    quickPerformanceLogger2.markerPoint(16267571, i7, "on_change_class_level_diffing_start");
                                }
                                int i9 = 0;
                                for (Map.Entry entry5 : c80173ns4.A02.entrySet()) {
                                    Class cls2 = (Class) entry5.getKey();
                                    List list7 = (List) entry5.getValue();
                                    InterfaceC881448s interfaceC881448sA002 = C4NX.A00(cls2);
                                    Object objA003 = C80173ns.A00(interfaceC881448sA002, c80023nd2, cls2);
                                    Object objA004 = C80173ns.A00(interfaceC881448sA002, c80023nd3, cls2);
                                    if (!C24750yX.areEqual(objA003, objA004)) {
                                        Iterator it11 = list7.iterator();
                                        while (it11.hasNext()) {
                                            C189608wU c189608wU3 = (C189608wU) ((InterfaceC21886Ac5) it11.next());
                                            if (c189608wU3.A06) {
                                                i9++;
                                                if (!(c189608wU3 instanceof C8US)) {
                                                    if (c189608wU3 instanceof InterfaceC22334Ajv) {
                                                        c22687Apn = new C22687Apn(25, objA004, c189608wU3, c80023nd3, objA003);
                                                    } else if (c189608wU3 instanceof InterfaceC22333Aju) {
                                                        c22687Apn = new C22472AmC(48, objA004, c189608wU3, c80023nd3);
                                                    } else {
                                                        C24750yX.A0G(cls2, 1);
                                                        InterfaceC21885Ac4 interfaceC21885Ac42 = (InterfaceC21885Ac4) c189608wU3.A04.get(cls2);
                                                        if (interfaceC21885Ac42 != null && (function0A00 = A00(interfaceC21885Ac42, c80023nd3, objA003, objA004)) != null) {
                                                            arrayList2.add(function0A00);
                                                        }
                                                        if (c80003nb3 != null) {
                                                            c80003nb3.A00.markerPoint(16267571, i7, "subscriber_callback_immediate", String.valueOf(zAreEqual2));
                                                        }
                                                        c0cn.element++;
                                                    }
                                                    arrayList2.add(c22687Apn);
                                                }
                                                linkedHashSet.add(c189608wU3);
                                            }
                                        }
                                    }
                                }
                                if (c80003nb3 != null) {
                                    int size3 = linkedHashSet.size();
                                    QuickPerformanceLogger quickPerformanceLogger3 = c80003nb3.A00;
                                    quickPerformanceLogger3.markerPoint(16267571, i7, "on_change_class_level_diffing_end");
                                    quickPerformanceLogger3.markerAnnotate(16267571, i7, "class_level_subscribers_ct", i9);
                                    quickPerformanceLogger3.markerAnnotate(16267571, i7, "class_level_subscribers_triggered_ct", size3);
                                }
                                if (arrayList2.isEmpty() && linkedHashSet.isEmpty() && c80173ns4.A01.isEmpty()) {
                                    int i10 = c0cn.element;
                                    if (i10 > 0) {
                                        if (c80003nb3 != null) {
                                            c80003nb3.A00.markerAnnotate(16267571, i7, "subscribe_all_callbacks_inlined", i10);
                                            c80003nb3.A00(i7);
                                        }
                                        z = c0cn.element > 0;
                                        i5 = -1866691860;
                                    } else {
                                        if (c80003nb3 != null) {
                                            c80003nb3.A00.markerPoint(16267571, i7, "on_change_no_diffs");
                                            c80003nb3.A00(i7);
                                        }
                                        if (c0cn.element > 0) {
                                        }
                                        i5 = -1866691860;
                                    }
                                } else {
                                    c80173ns4.A04.execute(new Runnable() { // from class: X.8Py
                                        public static final String __redex_internal_original_name = "SubscriptionManager$onChange$3";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C8US c8us;
                                            C8NZ c8nz;
                                            Handler handlerA0I;
                                            Runnable asj;
                                            ScreenSharingImplementation screenSharingImplementation;
                                            C2BT c2btA00;
                                            int i11;
                                            C8MC c8mcAkI;
                                            C80173ns c80173ns5 = c80173ns4;
                                            C80003nb c80003nb4 = c80173ns5.A00;
                                            if (c80003nb4 != null) {
                                                c80003nb4.A00.markerPoint(16267571, i7, "on_change_subscriber_callbacks_start");
                                            }
                                            Object obj4 = obj2;
                                            C80023nd c80023nd4 = c80023nd3;
                                            Map map10 = c80173ns5.A01;
                                            Class<?> cls3 = obj4.getClass();
                                            List<InterfaceC21886Ac5> list8 = (List) map10.get(cls3);
                                            if (list8 != null) {
                                                for (InterfaceC21886Ac5 interfaceC21886Ac52 : list8) {
                                                    if (interfaceC21886Ac52 instanceof C189608wU) {
                                                        Object obj5 = ((C189608wU) interfaceC21886Ac52).A02.get(cls3);
                                                        if (!(obj5 instanceof C8NZ) || (c8nz = (C8NZ) obj5) == null) {
                                                        }
                                                    } else {
                                                        if (!(interfaceC21886Ac52 instanceof C8NZ)) {
                                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                                            AnonymousClass001.A1D(interfaceC21886Ac52, "Action subscribers must be of type ActionSubscriber. Found ", sbA0k);
                                                            throw AnonymousClass001.A0P(sbA0k.toString());
                                                        }
                                                        C24750yX.A0K(interfaceC21886Ac52, "null cannot be cast to non-null type com.facebook.rp.platform.statemanagement.RpStoreSubscribers.ActionSubscriber<T of com.facebook.rp.platform.statemanagement.SubscriptionManager.triggerActionSubscribers>");
                                                        c8nz = (C8NZ) interfaceC21886Ac52;
                                                    }
                                                    C1917691t c1917691t = (C1917691t) c8nz;
                                                    switch (c1917691t.f627$t) {
                                                        case 0:
                                                            ((C8GI) c1917691t.A00).A0e();
                                                            break;
                                                        case 1:
                                                            C8J2 c8j2 = (C8J2) obj4;
                                                            C24750yX.A0G(c8j2, 0);
                                                            C176148Kd c176148Kd = (C176148Kd) c1917691t.A00;
                                                            C207049rw c207049rwA00 = C176148Kd.A00(c176148Kd);
                                                            c207049rwA00.A01 = C18O.A1W(c8j2.A00, C93O.A03);
                                                            c176148Kd.A0a(new C1928297w(c207049rwA00));
                                                            break;
                                                        case 2:
                                                            C9Ha c9Ha = (C9Ha) obj4;
                                                            C24750yX.A0G(c9Ha, 0);
                                                            C41994JtP.A04((C41994JtP) c1917691t.A00, c9Ha.A00, true);
                                                            break;
                                                        case 3:
                                                            C194869Hb c194869Hb = (C194869Hb) obj4;
                                                            C24750yX.A0G(c194869Hb, 0);
                                                            C41994JtP.A04((C41994JtP) c1917691t.A00, c194869Hb.A00, false);
                                                            break;
                                                        case 4:
                                                            C194869Hb c194869Hb2 = (C194869Hb) obj4;
                                                            C24750yX.A0G(c194869Hb2, 0);
                                                            C176128Kb c176128Kb = (C176128Kb) c1917691t.A00;
                                                            if (((C8HQ) C176128Kb.A02(c176128Kb)).A02 != 2 || (c8mcAkI = C176128Kb.A04(c176128Kb).AkI()) == null || !C24750yX.areEqual(c8mcAkI.A03.A03, c194869Hb2.A00)) {
                                                                break;
                                                            } else {
                                                                C273418w.A07(c176128Kb.A09).A06(new AQF(c176128Kb));
                                                                break;
                                                            }
                                                            break;
                                                        case 5:
                                                            C185458np c185458np = (C185458np) obj4;
                                                            C24750yX.A0G(c185458np, 0);
                                                            LocalMediaShareImplementation localMediaShareImplementation = (LocalMediaShareImplementation) c1917691t.A00;
                                                            handlerA0I = AbstractC93754aD.A0I(localMediaShareImplementation.A02);
                                                            asj = new ASI(localMediaShareImplementation, c185458np);
                                                            handlerA0I.post(asj);
                                                            break;
                                                        case 6:
                                                            C200029d4 c200029d4 = (C200029d4) obj4;
                                                            C24750yX.A0G(c200029d4, 0);
                                                            LocalMediaShareImplementation localMediaShareImplementation2 = (LocalMediaShareImplementation) c1917691t.A00;
                                                            handlerA0I = AbstractC93754aD.A0I(localMediaShareImplementation2.A02);
                                                            asj = new ASJ(localMediaShareImplementation2, c200029d4);
                                                            handlerA0I.post(asj);
                                                            break;
                                                        case 7:
                                                            C9Ha c9Ha2 = (C9Ha) obj4;
                                                            C24750yX.A0G(c9Ha2, 0);
                                                            screenSharingImplementation = (ScreenSharingImplementation) c1917691t.A00;
                                                            String str6 = c9Ha2.A00;
                                                            if (str6 == null) {
                                                                C8KB c8kb = ((AbstractC199529br) screenSharingImplementation).A00;
                                                                if (c8kb != null) {
                                                                    c8kb.A03(new C194939Hi(null, null, C8J0.A00(screenSharingImplementation.A03) ? EnumC34131dQ.A6c : null, EnumC45771zl.SIZE_32, null, null, C9Z8.A0u, AbstractC93744aC.A0k(screenSharingImplementation.A01.getResources(), 2132032357), null, C17700kr.A00, 0, 0, 3000L, false));
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                            } else {
                                                                UserKey userKeyA0a = C18N.A0a(str6);
                                                                C2BR c2brA0L = AbstractC165617oR.A0L(screenSharingImplementation.A04);
                                                                FbUserSession fbUserSession = screenSharingImplementation.A02;
                                                                Context context2 = screenSharingImplementation.A01;
                                                                C24750yX.A0F(userKeyA0a);
                                                                c2btA00 = c2brA0L.A00(context2, fbUserSession, userKeyA0a);
                                                                i11 = 5;
                                                                c2btA00.A02(new C21195ABz(screenSharingImplementation, i11));
                                                                break;
                                                            }
                                                        case 8:
                                                            C194869Hb c194869Hb3 = (C194869Hb) obj4;
                                                            C24750yX.A0G(c194869Hb3, 0);
                                                            screenSharingImplementation = (ScreenSharingImplementation) c1917691t.A00;
                                                            String str7 = c194869Hb3.A00;
                                                            if (str7 == null) {
                                                                C8KB c8kb2 = ((AbstractC199529br) screenSharingImplementation).A00;
                                                                if (c8kb2 != null) {
                                                                    c8kb2.A03(new C194939Hi(null, null, C8J0.A00(screenSharingImplementation.A03) ? EnumC34131dQ.A6b : null, EnumC45771zl.SIZE_32, null, null, C9Z8.A0w, AbstractC93744aC.A0k(screenSharingImplementation.A01.getResources(), 2132032359), null, C17700kr.A00, 0, 0, 3000L, false));
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                            } else {
                                                                UserKey userKeyA0a2 = C18N.A0a(str7);
                                                                C2BR c2brA0L2 = AbstractC165617oR.A0L(screenSharingImplementation.A04);
                                                                FbUserSession fbUserSession2 = screenSharingImplementation.A02;
                                                                Context context3 = screenSharingImplementation.A01;
                                                                C24750yX.A0F(userKeyA0a2);
                                                                c2btA00 = c2brA0L2.A00(context3, fbUserSession2, userKeyA0a2);
                                                                i11 = 6;
                                                                c2btA00.A02(new C21195ABz(screenSharingImplementation, i11));
                                                                break;
                                                            }
                                                        default:
                                                            C185578o2 c185578o2 = (C185578o2) c1917691t.A00;
                                                            AbstractC186988qx abstractC186988qx2 = c80023nd4.A00;
                                                            if (abstractC186988qx2 != null) {
                                                                C78343kV.A03.A05("RtcNotificationControllerCallBinder", "Call UI is visible; updating foreground service", new Object[0]);
                                                                C185578o2.A01(abstractC186988qx2, c185578o2, false, true);
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                    }
                                                }
                                            }
                                            List list9 = arrayList2;
                                            Iterator it12 = list9.iterator();
                                            while (it12.hasNext()) {
                                                ((Function0) it12.next()).invoke();
                                            }
                                            Set<InterfaceC21885Ac4> set = linkedHashSet;
                                            for (InterfaceC21885Ac4 interfaceC21885Ac43 : set) {
                                                if (interfaceC21885Ac43 instanceof C8US) {
                                                    c8us = (C8US) interfaceC21885Ac43;
                                                } else {
                                                    if (!(interfaceC21885Ac43 instanceof C189608wU)) {
                                                        if (!(interfaceC21885Ac43 instanceof InterfaceC22333Aju) && !(interfaceC21885Ac43 instanceof C8NZ) && !(interfaceC21885Ac43 instanceof InterfaceC22334Ajv)) {
                                                            throw C18N.A16();
                                                        }
                                                        throw AnonymousClass001.A0P("Granular subscribers should not be added to subscribersWithDiffs - must be wrapped as ()-> Unit & added to granularSubscriberCallbacks");
                                                    }
                                                    c8us = ((C189608wU) interfaceC21885Ac43).A00;
                                                    if (c8us != null) {
                                                    }
                                                }
                                                c8us.BUh(c80023nd4);
                                            }
                                            if (c80003nb4 != null) {
                                                int i12 = i7;
                                                c80003nb4.A00.markerPoint(16267571, i12, "on_change_subscriber_callbacks_end", String.valueOf(list9.size() + set.size()));
                                                c80003nb4.A00(i12);
                                            }
                                        }
                                    });
                                    i5 = -2091227659;
                                }
                                C02M.A00(i5);
                                if (!zAreEqual || z) {
                                    if (c80003nb2 != null) {
                                        c80003nb2.A00.markerPoint(16267571, i7, "on_change_end");
                                    }
                                } else if (c80003nb2 != null) {
                                    c80003nb2.A00.markerAnnotate(16267571, i7, "thread_hop_avoided", true);
                                    c80003nb2.A00.markerPoint(16267571, i7, "on_change_end");
                                }
                                atomicInteger2.decrementAndGet();
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                                i4 = -2088709422;
                            }
                        }
                        C02M.A00(i4);
                        throw th;
                    }
                });
                if (c184758mY != null) {
                    c184758mY.A02.await();
                }
                if (c80003nb != null) {
                    c80003nb.A00.markerPoint(16267571, iIncrementAndGet, "dispatch_method_return");
                }
                return obj;
        }
        return C0Es.A00;
    }
}
