package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.location.LocationComponentConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.8X6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8X6 extends AbstractC63432tz {
    public static final List A0C;
    public static final Set A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21943Ad2 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6Xc A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C8Wz A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22081AfH A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A08;

    @Comparable(type = 2)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C8X8[] A09;
    public static final C273418w A0B = C273518x.A00(81976);
    public static final C273418w A0A = C273518x.A00(65888);

    static {
        String[] strArr = new String[33];
        System.arraycopy(new String[]{"bloks:creator_digest", "bloks:shops_product_review", "fb_creator_explore_feed", "fb_fan_wall", "fb_friendly_feed", "fb_groups_media_surface", "fb_groups_tab", "fb_in_content_ads", "fb_jewel_page", "fb_local_hub", "fb_mostRecentTab", "fb_newsfeed", "fb_profile_timeline_focused", "fb_profile_timeline_grid", "fb_recon_contextual_tray", "fb_recon_contextual_tray_ad", "fb_reels", "fb_rn_marketplace_ads", "fb_search", "fb_search_bloks", "fb_search_instant_intent_ad", "fb_shops_pdp_component", "fb_shops_product_tile", "fb_standalone_multi_ads", "fb_stories_tray", "fb_top_of_home_tray", "fb_viper"}, 0, strArr, 0, 27);
        System.arraycopy(new String[]{"fb_watch_tab", "fb_xar_comments", "FBMultiAdsFeedUnit", "ifr_inline_related_posts", "jewel_notif", "oculus_impressions_tile_vpved_2m"}, 0, strArr, 27, 6);
        A0D = AbstractC23750vr.A07(strArr);
        A0C = C17700kr.A00;
    }

    public C8X6() {
        super("MerlinComponent");
        this.A08 = A0C;
        this.A00 = -1;
    }

    public static final Point A05(Context context) {
        Object systemService = context.getSystemService("window");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            throw C0RU.createAndThrow();
        }
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT >= 30) {
            return new Point(windowManager.getCurrentWindowMetrics().getBounds().width(), windowManager.getCurrentWindowMetrics().getBounds().height());
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return point;
    }

    @NeverInline
    public static C8XA A06(C41681s6 c41681s6) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        return (C8XA) anonymousClass260A0I.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(C41681s6 c41681s6, C1287464t c1287464t, C1287464t c1287464t2, C1287464t c1287464t3, C1287464t c1287464t4, @Prop FbUserSession fbUserSession, @Prop C6Xc c6Xc, @Prop InterfaceC21943Ad2 interfaceC21943Ad2, @Prop(optional = true) String str, @Prop(optional = true) InterfaceC22081AfH interfaceC22081AfH, @Prop(optional = true) C8Wz c8Wz) {
        int i;
        int i2;
        boolean z;
        String strA19;
        boolean zA1V;
        String strA192;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A14(fbUserSession, c6Xc, interfaceC21943Ad2);
        c1287464t.A00 = new C186278pj(C0RG.A00, 0);
        if (c8Wz != null) {
            Point pointA05 = A05(C41681s6.A00(c41681s6));
            i2 = pointA05.x;
            i = pointA05.y;
            C48522Bt c48522Bt = (C48522Bt) C273418w.A0D(A0A);
            if (c48522Bt.A09) {
                strA192 = c48522Bt.A00;
            } else {
                strA192 = AbstractC165607oQ.A19(C1DO.A09, c48522Bt.A0M, 36877796094378816L);
                c48522Bt.A00 = strA192;
                c48522Bt.A09 = true;
            }
            Set setA0x = AbstractC12100Xa.A0x(C18O.A0w(strA192, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
            if (str != null) {
                z = true;
                if (setA0x.contains(str)) {
                }
            }
            C9CJ c9cj = null;
            c9cj = null;
            c9cj = null;
            c9cj = null;
            c9cj = null;
            AtomicInteger atomicInteger = new AtomicInteger(-1);
            AtomicInteger atomicInteger2 = new AtomicInteger(-1);
            AtomicInteger atomicInteger3 = new AtomicInteger(0);
            AtomicInteger atomicInteger4 = new AtomicInteger(0);
            C8XB c8xb = new C8XB();
            c8xb.A09 = atomicInteger;
            c8xb.A07 = atomicInteger2;
            c8xb.A08 = atomicInteger3;
            c8xb.A0A = atomicInteger4;
            c8xb.A04 = i;
            c8xb.A05 = i2;
            c8xb.A06 = null;
            c8xb.A0C = true;
            c8xb.A0D = z;
            c8xb.A02 = 0;
            c8xb.A00 = 0;
            c8xb.A01 = 0;
            c8xb.A03 = 0;
            c8xb.A0B = new AtomicLong(0L);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1287464t2.A00 = c8xb;
            C8XC c8xc = new C8XC();
            c8xc.A00 = 0.0f;
            c8xc.A01 = 0.0f;
            c8xc.A02 = 0;
            c8xc.A03 = 0;
            c8xc.A06 = 0;
            c8xc.A07 = 0;
            c8xc.A04 = i;
            c8xc.A05 = i2;
            c1287464t3.A00 = c8xc;
            if (str != null) {
                C0M4 c0m4 = A0A.A00;
                C48522Bt c48522Bt2 = (C48522Bt) c0m4.get();
                if (c48522Bt2.A0C) {
                    strA19 = c48522Bt2.A01;
                } else {
                    strA19 = AbstractC165607oQ.A19(C1DO.A09, c48522Bt2.A0M, 36877796095492930L);
                    c48522Bt2.A01 = strA19;
                    c48522Bt2.A0C = true;
                }
                if (AbstractC18130li.A0V(strA19, str, false)) {
                    if (interfaceC22081AfH != null) {
                        C177778Wx c177778Wx = c8Wz != null ? c8Wz.A01 : null;
                        Context contextA00 = C41681s6.A00(c41681s6);
                        C177778Wx c177778Wx2 = c177778Wx == null ? new C177778Wx(C18170lm.A00, false, true, true, true) : c177778Wx;
                        C22558And c22558And = new C22558And(c177778Wx, fbUserSession, interfaceC21943Ad2, c6Xc, c8xb, interfaceC22081AfH, str, 0);
                        C21748AZj c21748AZj = new C21748AZj(interfaceC22081AfH, interfaceC21943Ad2, fbUserSession, c8xb, c6Xc, str, 1);
                        c9cj = new C9CJ();
                        c9cj.A05 = c22558And;
                        c9cj.A06 = c21748AZj;
                        c9cj.A01 = c177778Wx2;
                        c9cj.A08 = true;
                        c9cj.A00 = C273518x.A00(66033);
                        Activity activityA04 = C0DE.A04(contextA00);
                        if (!(activityA04 instanceof FbFragmentActivity)) {
                            activityA04 = null;
                        }
                        c9cj.A04 = AbstractC93734aB.A1C(activityA04);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                } else if (!A0D.contains(str) && c6Xc.A03.A01.A01) {
                    C48522Bt c48522Bt3 = (C48522Bt) c0m4.get();
                    if (c48522Bt3.A04) {
                        zA1V = c48522Bt3.A03;
                    } else {
                        zA1V = C18N.A1V(C1DO.A09, c48522Bt3.A0M, 36314846140507006L);
                        c48522Bt3.A03 = zA1V;
                        c48522Bt3.A04 = true;
                    }
                    if (zA1V) {
                    }
                }
            }
            c1287464t4.A00 = c9cj;
        }
        i = 0;
        i2 = 0;
        z = false;
        C9CJ c9cj2 = null;
        c9cj2 = null;
        c9cj2 = null;
        c9cj2 = null;
        c9cj2 = null;
        AtomicInteger atomicInteger5 = new AtomicInteger(-1);
        AtomicInteger atomicInteger22 = new AtomicInteger(-1);
        AtomicInteger atomicInteger32 = new AtomicInteger(0);
        AtomicInteger atomicInteger42 = new AtomicInteger(0);
        C8XB c8xb2 = new C8XB();
        c8xb2.A09 = atomicInteger5;
        c8xb2.A07 = atomicInteger22;
        c8xb2.A08 = atomicInteger32;
        c8xb2.A0A = atomicInteger42;
        c8xb2.A04 = i;
        c8xb2.A05 = i2;
        c8xb2.A06 = null;
        c8xb2.A0C = true;
        c8xb2.A0D = z;
        c8xb2.A02 = 0;
        c8xb2.A00 = 0;
        c8xb2.A01 = 0;
        c8xb2.A03 = 0;
        c8xb2.A0B = new AtomicLong(0L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1287464t2.A00 = c8xb2;
        C8XC c8xc2 = new C8XC();
        c8xc2.A00 = 0.0f;
        c8xc2.A01 = 0.0f;
        c8xc2.A02 = 0;
        c8xc2.A03 = 0;
        c8xc2.A06 = 0;
        c8xc2.A07 = 0;
        c8xc2.A04 = i;
        c8xc2.A05 = i2;
        c1287464t3.A00 = c8xc2;
        if (str != null) {
        }
        c1287464t4.A00 = c9cj2;
    }

    @Override // p000X.AbstractC63432tz
    public void A0U(C41681s6 c41681s6) {
        C9CJ c9cj = A06(c41681s6).A03;
        if (c9cj != null) {
            c9cj.A01();
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(881081412356415L));
        return c45111yWA00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0325  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C135546Xa c135546Xa;
        Runnable runnableC28907Dii;
        int i;
        boolean zA1U;
        switch (c89744Gn.A01) {
            case -1149124753:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                Object[] objArr = c89744Gn.A03;
                String str = (String) objArr[0];
                C8X8[] c8x8Arr = (C8X8[]) objArr[1];
                C8X6 c8x6 = (C8X6) c4aq;
                C8XA c8xaA06 = A06(c41681s6);
                C6Xc c6Xc = c8x6.A04;
                String str2 = c8x6.A07;
                C186278pj c186278pj = c8xaA06.A00;
                AbstractC165637oT.A11(1, c6Xc, str2, c186278pj);
                AbstractC93754aD.A1M(str, c8x8Arr);
                long jNow = c6Xc.A02.now();
                Integer num = C0RG.A0C;
                C24750yX.A0G(num, 0);
                c186278pj.A00 = num;
                ((C135546Xa) C273418w.A0D(A0B)).Chl(new RunnableC28869Di6(c6Xc, str, str2, c8x8Arr, jNow));
                return null;
            case -1048037474:
                C82753sd.A02(c89744Gn.A00.A00, (C92444Ty) obj);
                return null;
            case -754117536:
                C24750yX.A0G(null, 1);
                throw C0RU.createAndThrow();
            case 453874617:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                Object[] objArr2 = c89744Gn.A03;
                String str3 = (String) objArr2[0];
                C8X8[] c8x8Arr2 = (C8X8[]) objArr2[1];
                C8X6 c8x62 = (C8X6) c4aq2;
                C8XA c8xaA062 = A06(c41681s62);
                FbUserSession fbUserSession = c8x62.A01;
                C6Xc c6Xc2 = c8x62.A04;
                String str4 = c8x62.A07;
                List list = c8x62.A08;
                C186278pj c186278pj2 = c8xaA062.A00;
                C24750yX.A0G(c41681s62, 0);
                AbstractC93764aE.A0j(1, fbUserSession, c6Xc2, str4);
                AbstractC93764aE.A14(list, c186278pj2, str3);
                C24750yX.A0G(c8x8Arr2, 8);
                long jNow2 = c6Xc2.A02.now();
                Integer num2 = C0RG.A01;
                C24750yX.A0G(num2, 0);
                c186278pj2.A00 = num2;
                ((C135546Xa) C273418w.A0D(A0B)).Chl(new RunnableC28894DiV(c6Xc2, str3, str4, list, c8x8Arr2, jNow2));
                return null;
            case 474447108:
                C2KK c2kk = (C2KK) obj;
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s63 = c1gf3.A00;
                Object[] objArr3 = c89744Gn.A03;
                final String str5 = (String) objArr3[0];
                C8Wz c8Wz = (C8Wz) objArr3[1];
                C8X8[] c8x8Arr3 = (C8X8[]) objArr3[2];
                final InterfaceC22081AfH interfaceC22081AfH = (InterfaceC22081AfH) objArr3[3];
                final float f = c2kk.A00;
                final float f2 = c2kk.A01;
                int i2 = c2kk.A02;
                int i3 = c2kk.A03;
                final int i4 = c2kk.A04;
                final int i5 = c2kk.A05;
                C8X6 c8x63 = (C8X6) c4aq3;
                C8XA c8xaA063 = A06(c41681s63);
                FbUserSession fbUserSession2 = c8x63.A01;
                final C6Xc c6Xc3 = c8x63.A04;
                final String str6 = c8x63.A07;
                C8XB c8xb = c8xaA063.A02;
                final C8XC c8xc = c8xaA063.A01;
                C9CJ c9cj = c8xaA063.A03;
                C24750yX.A0G(c41681s63, 0);
                C24750yX.A0G(fbUserSession2, 1);
                C24750yX.A0G(c6Xc3, 2);
                C24750yX.A0G(str6, 3);
                C24750yX.A0G(c8xb, 6);
                C24750yX.A0G(c8xc, 7);
                C24750yX.A0G(str5, 9);
                C24750yX.A0G(c8Wz, 10);
                C24750yX.A0G(c8x8Arr3, 11);
                c8xc.A00 = f;
                c8xc.A01 = f2;
                c8xc.A02 = i2;
                c8xc.A03 = i3;
                c8xc.A06 = i4;
                c8xc.A07 = i5;
                if (interfaceC22081AfH != null) {
                    boolean zA03 = c8xc.A03();
                    if ((!zA03 || c8xb.A06 != null) && !(zA03 ^ C18O.A1T(c8xb.A09.get())) && !(C18O.A1U(c8xc.A02(), 50) ^ C18O.A1U(c8xb.A09.get(), 50)) && !(C18O.A1U(c8xc.A02(), 100) ^ C18O.A1U(c8xb.A09.get(), 100))) {
                        if (c8xb.A0D) {
                            if (!(C18O.A1U(c8xb.A07.get(), 50) ^ C18O.A1U(c8xc.A00(), 50))) {
                                i = 100;
                                zA1U = C18O.A1U(c8xc.A00(), 100);
                                if (zA1U ^ C18O.A1U(c8xb.A07.get(), i)) {
                                }
                                return null;
                            }
                        } else {
                            if (!(C18O.A1U(c8xb.A07.get(), 50) ^ C18O.A1U(c8xc.A01(), 50))) {
                                i = 100;
                                zA1U = C18O.A1U(c8xc.A01(), 100);
                                if (zA1U ^ C18O.A1U(c8xb.A07.get(), i)) {
                                }
                                return null;
                            }
                        }
                    }
                    final long jNow3 = c6Xc3.A02.now();
                    if (c8xb.A04 == 0 || c8xb.A05 == 0) {
                        Point pointA05 = A05(C41681s6.A00(c41681s63));
                        int i6 = pointA05.y;
                        c8xb.A04 = i6;
                        int i7 = pointA05.x;
                        c8xb.A05 = i7;
                        c8xc.A04 = i6;
                        c8xc.A05 = i7;
                    }
                    if (c9cj != null) {
                        long j = jNow3 - c8xb.A0B.get();
                        C177778Wx c177778Wx = c8Wz.A01;
                        if (j >= LocationComponentConstants.DEFAULT_TRACKING_TILT_ANIM_DURATION) {
                            int i8 = c8xb.A08.get();
                            int i9 = c8xb.A0A.get();
                            if (((C48522Bt) C273418w.A0D(A0A)).A00()) {
                                i8 = c8xb.A01;
                                i9 = c8xb.A03;
                            }
                            if (c8xb.A06 == null && !c8xb.A0C && c8xc.A06 == i8 && c8xc.A07 == i9 && c177778Wx.A02) {
                                return null;
                            }
                        }
                        return null;
                    }
                    Long l = c8xb.A06;
                    if (l != null) {
                        l.longValue();
                    }
                    if (c8xc.A03()) {
                        boolean z = c8xb.A09.get() <= 0;
                        if (!c8xc.A03()) {
                            boolean z2 = c8xb.A09.get() > 0;
                            c8xb.A0C = false;
                            final C0CN c0cn = new C0CN();
                            c0cn.element = c8xb.A0D ? c8xc.A00() : c8xc.A01();
                            final int iA02 = c8xc.A02();
                            if (c8xb.A06 == null) {
                                c8xb.A06 = Long.valueOf(jNow3);
                            }
                            if (!c8xc.A03()) {
                                c8xb.A06 = null;
                            }
                            if (iA02 >= -1 && iA02 <= 100) {
                                c8xb.A09.set(iA02);
                            }
                            int i10 = c0cn.element;
                            if (i10 >= -1 && i10 <= 100) {
                                c8xb.A07.set(i10);
                            }
                            c8xb.A08.set(c8xc.A06);
                            c8xb.A0A.set(c8xc.A07);
                            final C0BN c0bn = new C0BN();
                            if (!c8xc.A03()) {
                                c0cn.element = 0;
                                c8xb.A07.set(0);
                                c0bn.element = true;
                            }
                            if (z) {
                                if (c9cj != null && !c9cj.A07) {
                                    FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) c9cj.A04.get();
                                    if (fbFragmentActivity != null) {
                                        fbFragmentActivity.A5G(c9cj);
                                    }
                                    C48482Bp c48482Bp = (C48482Bp) C273418w.A0D(c9cj.A00);
                                    synchronized (c48482Bp) {
                                        c48482Bp.A01.add(c9cj);
                                    }
                                    c9cj.A07 = true;
                                }
                            } else if (z2 && c9cj != null) {
                                c9cj.A01();
                            }
                            c135546Xa = (C135546Xa) C273418w.A0D(A0B);
                            runnableC28907Dii = new Runnable() { // from class: X.8Xr
                                public static final String __redex_internal_original_name = "MerlinComponentSpec$onComponentVisibilityChanged$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C6Xc c6Xc4 = null;
                                    InterfaceC22081AfH interfaceC22081AfH2 = interfaceC22081AfH;
                                    C8XC c8xc2 = c8xc;
                                    InterfaceC55946Rsz interfaceC55946RszCjg = interfaceC22081AfH2.Cjg();
                                    int i11 = c8xc2.A02;
                                    int i12 = c8xc2.A03;
                                    int i13 = c8xc2.A04;
                                    int i14 = c8xc2.A05;
                                    int i15 = i4;
                                    int i16 = i5;
                                    float f3 = f;
                                    Integer numValueOf = f3 > 0.0f ? Integer.valueOf((int) Math.ceil((i15 * 100.0d) / f3)) : null;
                                    float f4 = f2;
                                    Integer numValueOf2 = f4 > 0.0f ? Integer.valueOf((int) Math.ceil((i16 * 100.0d) / f4)) : null;
                                    C6Xc c6Xc5 = c6Xc3;
                                    String str7 = str5;
                                    String str8 = str6;
                                    long j2 = jNow3;
                                    Integer numValueOf3 = Integer.valueOf(iA02);
                                    Integer numValueOf4 = Integer.valueOf(c0cn.element);
                                    Integer numValueOf5 = Integer.valueOf(i11);
                                    Integer numValueOf6 = Integer.valueOf(i12);
                                    Integer numValueOf7 = Integer.valueOf(i13);
                                    Integer numValueOf8 = Integer.valueOf(i14);
                                    Integer numValueOf9 = Integer.valueOf(i15);
                                    Integer numValueOf10 = Integer.valueOf(i16);
                                    boolean z3 = c0bn.element;
                                    boolean z4 = false;
                                    if (z3) {
                                        z4 = true;
                                        c6Xc4 = c6Xc5;
                                    }
                                    C135566Xe c135566Xe = c6Xc5.A03;
                                    synchronized (c135566Xe) {
                                        Map map = c135566Xe.A09;
                                        C184638mJ c184638mJ = (C184638mJ) map.get(str7);
                                        if (c184638mJ == null) {
                                            if (!z3 || !c135566Xe.A01.A01) {
                                                c184638mJ = new C184638mJ(str7, str8);
                                                map.put(str7, c184638mJ);
                                            }
                                        }
                                        c184638mJ.A00 = interfaceC55946RszCjg;
                                        C135566Xe.A06(c184638mJ, numValueOf, numValueOf2, numValueOf4, numValueOf5, numValueOf6, numValueOf7, numValueOf8, numValueOf9, numValueOf3, numValueOf10, j2);
                                        if (z3) {
                                            Op1 op1A00 = C135566Xe.A00(c135566Xe, c184638mJ);
                                            if (z4) {
                                                String str9 = op1A00.A05;
                                                Object obj2 = true;
                                                obj2.equals(obj2);
                                                C6Xc.A00(op1A00, c6Xc4, str9, true);
                                            }
                                            map.remove(str7);
                                        }
                                    }
                                }
                            };
                        }
                    }
                } else {
                    long jNow4 = c6Xc3.A02.now();
                    c135546Xa = (C135546Xa) C273418w.A0D(A0B);
                    runnableC28907Dii = new RunnableC28907Dii(fbUserSession2, c6Xc3, c8xc, c8xb, c8Wz, str5, str6, c8x8Arr3, jNow4);
                }
                c135546Xa.Chl(runnableC28907Dii);
                return null;
            case 1611659444:
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf4.A01;
                C41681s6 c41681s64 = c1gf4.A00;
                Object[] objArr4 = c89744Gn.A03;
                String str7 = (String) objArr4[0];
                C8X8[] c8x8Arr4 = (C8X8[]) objArr4[1];
                C8X6 c8x64 = (C8X6) c4aq4;
                C8XA c8xaA064 = A06(c41681s64);
                C6Xc c6Xc4 = c8x64.A04;
                String str8 = c8x64.A07;
                List list2 = c8x64.A08;
                C186278pj c186278pj3 = c8xaA064.A00;
                C24750yX.A0G(c41681s64, 0);
                AbstractC165637oT.A11(1, c6Xc4, str8, list2);
                AbstractC93764aE.A14(c186278pj3, str7, c8x8Arr4);
                long jNow5 = c6Xc4.A02.now();
                Integer num3 = C0RG.A01;
                C24750yX.A0G(num3, 0);
                c186278pj3.A00 = num3;
                ((C135546Xa) C273418w.A0D(A0B)).Chl(new RunnableC28895DiW(c6Xc4, str7, str8, list2, c8x8Arr4, jNow5));
                return null;
            case 1773440640:
                C1GF c1gf5 = c89744Gn.A00;
                C4AQ c4aq5 = c1gf5.A01;
                C41681s6 c41681s65 = c1gf5.A00;
                Object[] objArr5 = c89744Gn.A03;
                String str9 = (String) objArr5[0];
                C8X8[] c8x8Arr5 = (C8X8[]) objArr5[1];
                C8X6 c8x65 = (C8X6) c4aq5;
                C8XA c8xaA065 = A06(c41681s65);
                C6Xc c6Xc5 = c8x65.A04;
                String str10 = c8x65.A07;
                C186278pj c186278pj4 = c8xaA065.A00;
                AbstractC165637oT.A11(1, c6Xc5, str10, c186278pj4);
                AbstractC93754aD.A1M(str9, c8x8Arr5);
                long jNow6 = c6Xc5.A02.now();
                if (c186278pj4.A00 != C0RG.A0C) {
                    ((C135546Xa) C273418w.A0D(A0B)).Chl(new RunnableC28870Di7(c6Xc5, str9, str10, c8x8Arr5, jNow6));
                    return null;
                }
                return null;
            case 2032563062:
                C4AQ c4aq6 = c89744Gn.A00.A01;
                Object[] objArr6 = c89744Gn.A03;
                final String str11 = (String) objArr6[0];
                Object obj2 = objArr6[1];
                C8X6 c8x66 = (C8X6) c4aq6;
                FbUserSession fbUserSession3 = c8x66.A01;
                final C6Xc c6Xc6 = c8x66.A04;
                final String str12 = c8x66.A07;
                C24750yX.A0G(fbUserSession3, 1);
                C24750yX.A0G(c6Xc6, 2);
                C24750yX.A0G(str12, 3);
                C24750yX.A0G(str11, 5);
                final long jNow7 = c6Xc6.A02.now();
                ((C135546Xa) A0B.A00.get()).Chl(obj2 != null ? new Runnable() { // from class: X.8Xq
                    public static final String __redex_internal_original_name = "MerlinComponentSpec$onComponentFullImpression$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str13 = str11;
                        String str14 = str12;
                        long j2 = jNow7;
                        C135566Xe c135566Xe = c6Xc6.A03;
                        synchronized (c135566Xe) {
                            Map map = c135566Xe.A09;
                            C184638mJ c184638mJ = (C184638mJ) map.get(str13);
                            if (c184638mJ == null) {
                                c184638mJ = new C184638mJ(str13, str14);
                                map.put(str13, c184638mJ);
                            }
                            C184658mL c184658mL = c184638mJ.A01;
                            if (c184658mL.A00 == -1) {
                                c184658mL.A00 = j2;
                            }
                        }
                    }
                } : new RunnableC28868Di5(fbUserSession3, c6Xc6, str11, str12, jNow7));
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        AbstractC88894Cm abstractC88894CmA00;
        InterfaceC21943Ad2 interfaceC21943Ad2 = this.A03;
        C8X8[] c8x8Arr = this.A09;
        C6Xc c6Xc = this.A04;
        C1GB c1gb = this.A02;
        int i = this.A00;
        String str = this.A07;
        C8Wz c8Wz = this.A05;
        List list = this.A08;
        InterfaceC22081AfH interfaceC22081AfH = this.A06;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(interfaceC21943Ad2, 1);
        C24750yX.A0G(c8x8Arr, 2);
        C24750yX.A0G(c6Xc, 3);
        C24750yX.A0G(str, 6);
        C24750yX.A0G(list, 9);
        if (i != -1) {
            throw AnonymousClass001.A0q("Cannot create extra data policy with provided value");
        }
        c6Xc.A03(new C8XD());
        if (c1gb == null) {
            abstractC88894CmA00 = C26D.A00(c41681s6);
        } else {
            C2GO c2goA00 = C2GL.A00(c41681s6);
            c2goA00.A2P(c1gb);
            abstractC88894CmA00 = c2goA00;
        }
        if (c8Wz != null) {
            C177788Wy c177788Wy = c8Wz.A00;
            if (c177788Wy.A00.isEmpty() && c177788Wy.A01.isEmpty()) {
                String strBLr = interfaceC21943Ad2.BLr();
                abstractC88894CmA00.A1c(c41681s6.A0G(C8X6.class, "MerlinComponent", new Object[]{strBLr, c8x8Arr}, 453874617));
                abstractC88894CmA00.A1j(c41681s6.A0G(C8X6.class, "MerlinComponent", new Object[]{strBLr, c8x8Arr}, 1773440640));
                abstractC88894CmA00.A1f(c41681s6.A0G(C8X6.class, "MerlinComponent", new Object[]{strBLr, c8x8Arr}, -1149124753));
                abstractC88894CmA00.A1l(c41681s6.A0G(C8X6.class, "MerlinComponent", new Object[]{strBLr, c8x8Arr}, 1611659444));
            } else {
                Object[] objArr = {interfaceC21943Ad2.BLr(), interfaceC22081AfH};
                C1GE c1ge = C1GE.A03;
                abstractC88894CmA00.A1d(c41681s6.A06(c1ge, C8X6.class, "MerlinComponent", objArr, 2032563062));
                abstractC88894CmA00.A1k(c41681s6.A06(c1ge, C8X6.class, "MerlinComponent", new Object[]{interfaceC21943Ad2.BLr(), c8Wz, c8x8Arr, interfaceC22081AfH}, 474447108));
            }
        }
        C1GB c1gbA2N = abstractC88894CmA00.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C8XA();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C8XA c8xa = (C8XA) abstractC64162vT;
        C1287464t c1287464t = new C1287464t();
        C1287464t c1287464t2 = new C1287464t();
        C1287464t c1287464t3 = new C1287464t();
        C1287464t c1287464t4 = new C1287464t();
        A07(c41681s6, c1287464t, c1287464t2, c1287464t3, c1287464t4, this.A01, this.A04, this.A03, this.A07, this.A06, this.A05);
        c8xa.A00 = (C186278pj) c1287464t.A00;
        c8xa.A02 = (C8XB) c1287464t2.A00;
        c8xa.A01 = (C8XC) c1287464t3.A00;
        c8xa.A03 = (C9CJ) c1287464t4.A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A05, this.A06, this.A08, this.A09, this.A01, null, Integer.valueOf(this.A00), this.A04, this.A03, null, this.A07};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C8X6 c8x6 = (C8X6) super.makeShallowCopy();
        c8x6.A02 = AbstractC93754aD.A0R(c8x6.A02);
        return c8x6;
    }
}
