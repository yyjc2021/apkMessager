package com.instagram.common.p124ui.widget.reboundviewpager;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.facebook.forker.Process;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.systrace.Systrace;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC19600oL;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC40975Ja5;
import p000X.AbstractC42311tU;
import p000X.AbstractC43441vY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0U5;
import p000X.C175438Gx;
import p000X.C175458Gz;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C26739Cim;
import p000X.C27836D8t;
import p000X.C37045Hhe;
import p000X.C37400Hps;
import p000X.C37408Hq0;
import p000X.C39384Io5;
import p000X.C4Lt;
import p000X.C50368OOe;
import p000X.EnumC39873IwI;
import p000X.InterfaceC44381Kvj;
import p000X.InterfaceC44584Kz4;
import p000X.InterfaceC60125U9o;
import p000X.JA8;
import p000X.L0B;
import p000X.NjU;
import p000X.QTZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class ReboundViewPager extends FrameLayout implements GestureDetector.OnGestureListener, InterfaceC60125U9o, InterfaceC44381Kvj {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public View A0A;
    public C26739Cim A0B;
    public L0B A0C;
    public AbstractC40975Ja5 A0D;
    public C37408Hq0 A0E;
    public Integer A0F;
    public Integer A0G;
    public Integer A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public int[] A0P;
    public int[] A0Q;
    public float A0R;
    public float A0S;
    public float A0T;
    public float A0U;
    public float A0V;
    public float A0W;
    public float A0X;
    public int A0Y;
    public int A0Z;
    public int A0a;
    public int A0b;
    public int A0c;
    public Boolean A0d;
    public Integer A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public final AccessibilityManager A0i;
    public final C37045Hhe A0j;
    public final Map A0k;
    public final Map A0l;
    public final Map A0m;
    public final Set A0n;
    public final Set A0o;
    public final Set A0p;
    public final C0K4 A0q;
    public final float[] A0r;
    public final float[] A0s;
    public final GestureDetector A0t;
    public final Scroller A0u;
    public final List A0v;
    public final List A0w;
    public final List A0x;
    public final List A0y;
    public final List A0z;
    public final Map A10;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReboundViewPager(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0r = new float[]{0.0f, 0.0f};
        this.A0s = new float[]{0.0f, 0.0f};
        this.A0U = -1.0f;
        this.A0z = AnonymousClass001.A0t();
        this.A0w = AnonymousClass001.A0t();
        this.A0y = AnonymousClass001.A0t();
        this.A10 = AnonymousClass001.A0w();
        this.A0m = AnonymousClass001.A0w();
        this.A0k = AnonymousClass001.A0w();
        this.A0v = AnonymousClass001.A0t();
        this.A0x = AnonymousClass001.A0t();
        this.A0n = new CopyOnWriteArraySet();
        this.A0p = new CopyOnWriteArraySet();
        this.A0o = new CopyOnWriteArraySet();
        this.A0j = new C37045Hhe(this);
        this.A0l = new EnumMap(EnumC39873IwI.class);
        this.A0T = 0.5f;
        this.A0P = new int[0];
        this.A0Q = new int[0];
        Integer num = C0RG.A0C;
        this.A0H = num;
        this.A0L = true;
        this.A0J = true;
        this.A0O = true;
        this.A07 = -1;
        this.A0e = C0RG.A01;
        this.A0V = 1.0f;
        this.A0N = true;
        this.A0M = true;
        this.A02 = 0.25f;
        Integer num2 = C0RG.A00;
        this.A0F = num2;
        this.A0G = num2;
        for (EnumC39873IwI enumC39873IwI : EnumC39873IwI.values()) {
            this.A0l.put(enumC39873IwI, enumC39873IwI.DEFAULT_SPRING_CONFIG);
        }
        DisplayMetrics displayMetricsA0X = AbstractC36437HSs.A0X(this);
        float fApplyDimension = TypedValue.applyDimension(1, 2.0f, displayMetricsA0X);
        TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A20);
        try {
            float dimension = typedArrayA0H.getDimension(0, fApplyDimension);
            typedArrayA0H.recycle();
            this.A00 = dimension;
            A0A(this, true, false);
            this.A0W = TypedValue.applyDimension(1, 8.0f, displayMetricsA0X);
            this.A0c = 90;
            A0B(num);
            if (Systrace.A0F(1L)) {
                AbstractC19600oL.A01("ReboundViewPager::setCurrentOffsetInternal:init");
            }
            try {
                A03(0.0f, true, false);
                AbstractC36438HSt.A12();
                A09(this, 1);
                GestureDetector gestureDetector = new GestureDetector(context, this, AnonymousClass001.A09());
                this.A0t = gestureDetector;
                gestureDetector.setIsLongpressEnabled(false);
                int scaledMinimumFlingVelocity = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
                this.A0Z = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
                this.A0a = scaledMinimumFlingVelocity;
                this.A0D = new C39384Io5();
                Scroller scroller = new Scroller(context);
                this.A0u = scroller;
                scroller.setFriction(0.1f);
                this.A0q = AnonymousClass016.A01(new C50368OOe(this, 29));
                Object systemService = context.getSystemService("accessibility");
                C24750yX.A0K(systemService, C18M.A00(50));
                this.A0i = (AccessibilityManager) systemService;
            } catch (Throwable th) {
                AbstractC36438HSt.A12();
                throw th;
            }
        } catch (Throwable th2) {
            typedArrayA0H.recycle();
            throw th2;
        }
    }

    private final float A00() {
        return Math.max((this.A0C != null ? r0.getCount() : 0) - 1, 0);
    }

    private final View A01(JA8 ja8) {
        Map map = (Map) AbstractC93744aC.A0h(this.A0k, ja8.A02);
        if (map != null) {
            View view = (View) map.remove(ja8);
            if (view != null) {
                return view;
            }
            Iterator itA0v = C18O.A0v(map);
            while (itA0v.hasNext()) {
                JA8 ja82 = (JA8) itA0v.next();
                if (ja82.A01 != ((int) this.A0U)) {
                    return (View) map.remove(ja82);
                }
            }
        }
        return null;
    }

    private final void A02(float f) {
        float f2;
        float f3 = f;
        int iIntValue = this.A0e.intValue();
        if (iIntValue == 1) {
            float fB4I = this.A0Z / B4I();
            float fB4I2 = this.A0a / B4I();
            B4I();
            Integer num = this.A0G;
            Integer num2 = C0RG.A01;
            boolean z = false;
            if ((num == num2 ? this.A0O : this.A0J) && this.A0C != null) {
                z = true;
            }
            boolean z2 = false;
            if (z && Math.abs(f3) > fB4I2) {
                z2 = true;
            }
            boolean z3 = (this.A0f && num == C0RG.A00) || (this.A0g && num == num2);
            if (z2 && z3) {
                if (f > fB4I2) {
                    if (f > fB4I) {
                        f3 = fB4I;
                    }
                    float f4 = this.A01;
                    float f5 = f4 % 1.0f;
                    if (f5 < 0.0f) {
                        f5 += 1.0f;
                    }
                    float f6 = -f5;
                    if (f5 == 0.0f) {
                        f6 = -1.0f;
                    }
                    f2 = (f4 + f6) - 0.0f;
                } else {
                    if (f >= (-fB4I2)) {
                        return;
                    }
                    float f7 = -fB4I;
                    if (f < f7) {
                        f3 = f7;
                    }
                    float f8 = this.A01;
                    float f9 = f8 % 1.0f;
                    if (f9 < 0.0f) {
                        f9 += 1.0f;
                    }
                    f2 = f8 + (1.0f - f9) + 0.0f;
                }
                A08(this, f3, f2, true);
            } else {
                if (!((C175438Gx) this.A0q.getValue()).A06()) {
                    return;
                }
                A08(this, 0.0d, this.A05, true);
                if (this.A0b == this.A05) {
                    return;
                }
            }
        } else {
            if (iIntValue != 2) {
                return;
            }
            this.A0u.fling(AbstractC36435HSq.A0A(this.A01, B4I()), 0, AbstractC36435HSq.A0A(-f3, B4I()), 0, Process.WAIT_RESULT_STOPPED, Integer.MAX_VALUE, 0, 0);
            A07((C175458Gz) this.A0l.get(EnumC39873IwI.A03), f3, Math.round(r8.getFinalX() / B4I()), true);
        }
        Iterator it = this.A0n.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:303:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x00af A[Catch: all -> 0x042f, TryCatch #0 {all -> 0x042f, blocks: (B:286:0x0020, B:289:0x0037, B:291:0x003d, B:297:0x008d, B:300:0x0096, B:302:0x00a0, B:306:0x00b5, B:308:0x00bb, B:310:0x00c1, B:312:0x00c5, B:314:0x00cb, B:315:0x00d0, B:317:0x00d4, B:319:0x00dd, B:322:0x00e4, B:324:0x00e8, B:326:0x00ee, B:330:0x0102, B:332:0x0106, B:333:0x010e, B:334:0x0112, B:336:0x011b, B:338:0x0126, B:339:0x012e, B:341:0x0133, B:343:0x0139, B:355:0x0159, B:357:0x0162, B:359:0x016b, B:366:0x0193, B:368:0x019b, B:369:0x01a9, B:371:0x01ae, B:375:0x01b4, B:377:0x01ba, B:379:0x01c2, B:380:0x01c6, B:384:0x01cd, B:385:0x01ce, B:360:0x0170, B:361:0x0175, B:499:0x03ed, B:362:0x017d, B:364:0x0188, B:367:0x0195, B:365:0x018c, B:386:0x01d7, B:389:0x01ee, B:391:0x01fc, B:393:0x0200, B:396:0x0211, B:398:0x0214, B:401:0x0226, B:403:0x022a, B:405:0x0230, B:422:0x025c, B:426:0x0270, B:423:0x026b, B:395:0x0206, B:427:0x0276, B:435:0x0299, B:439:0x02a7, B:464:0x034b, B:466:0x0354, B:471:0x035e, B:473:0x0373, B:475:0x037b, B:476:0x0381, B:478:0x0387, B:480:0x038f, B:481:0x0394, B:482:0x039c, B:485:0x03bc, B:488:0x03c3, B:491:0x03cb, B:494:0x03d2, B:496:0x03da, B:498:0x03e4, B:500:0x03ee, B:505:0x03f9, B:510:0x0406, B:515:0x0413, B:519:0x041f, B:463:0x0341, B:442:0x02ba, B:443:0x02c8, B:444:0x02d3, B:447:0x02df, B:448:0x02ed, B:449:0x02f8, B:452:0x0307, B:453:0x0314, B:454:0x031f, B:456:0x0323, B:458:0x0327, B:461:0x032d, B:462:0x0338, B:346:0x0142, B:348:0x0146, B:329:0x00f5, B:305:0x00af, B:292:0x005b, B:294:0x0065, B:296:0x0070), top: B:527:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x00bb A[Catch: all -> 0x042f, TryCatch #0 {all -> 0x042f, blocks: (B:286:0x0020, B:289:0x0037, B:291:0x003d, B:297:0x008d, B:300:0x0096, B:302:0x00a0, B:306:0x00b5, B:308:0x00bb, B:310:0x00c1, B:312:0x00c5, B:314:0x00cb, B:315:0x00d0, B:317:0x00d4, B:319:0x00dd, B:322:0x00e4, B:324:0x00e8, B:326:0x00ee, B:330:0x0102, B:332:0x0106, B:333:0x010e, B:334:0x0112, B:336:0x011b, B:338:0x0126, B:339:0x012e, B:341:0x0133, B:343:0x0139, B:355:0x0159, B:357:0x0162, B:359:0x016b, B:366:0x0193, B:368:0x019b, B:369:0x01a9, B:371:0x01ae, B:375:0x01b4, B:377:0x01ba, B:379:0x01c2, B:380:0x01c6, B:384:0x01cd, B:385:0x01ce, B:360:0x0170, B:361:0x0175, B:499:0x03ed, B:362:0x017d, B:364:0x0188, B:367:0x0195, B:365:0x018c, B:386:0x01d7, B:389:0x01ee, B:391:0x01fc, B:393:0x0200, B:396:0x0211, B:398:0x0214, B:401:0x0226, B:403:0x022a, B:405:0x0230, B:422:0x025c, B:426:0x0270, B:423:0x026b, B:395:0x0206, B:427:0x0276, B:435:0x0299, B:439:0x02a7, B:464:0x034b, B:466:0x0354, B:471:0x035e, B:473:0x0373, B:475:0x037b, B:476:0x0381, B:478:0x0387, B:480:0x038f, B:481:0x0394, B:482:0x039c, B:485:0x03bc, B:488:0x03c3, B:491:0x03cb, B:494:0x03d2, B:496:0x03da, B:498:0x03e4, B:500:0x03ee, B:505:0x03f9, B:510:0x0406, B:515:0x0413, B:519:0x041f, B:463:0x0341, B:442:0x02ba, B:443:0x02c8, B:444:0x02d3, B:447:0x02df, B:448:0x02ed, B:449:0x02f8, B:452:0x0307, B:453:0x0314, B:454:0x031f, B:456:0x0323, B:458:0x0327, B:461:0x032d, B:462:0x0338, B:346:0x0142, B:348:0x0146, B:329:0x00f5, B:305:0x00af, B:292:0x005b, B:294:0x0065, B:296:0x0070), top: B:527:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x00f5 A[Catch: all -> 0x042f, TryCatch #0 {all -> 0x042f, blocks: (B:286:0x0020, B:289:0x0037, B:291:0x003d, B:297:0x008d, B:300:0x0096, B:302:0x00a0, B:306:0x00b5, B:308:0x00bb, B:310:0x00c1, B:312:0x00c5, B:314:0x00cb, B:315:0x00d0, B:317:0x00d4, B:319:0x00dd, B:322:0x00e4, B:324:0x00e8, B:326:0x00ee, B:330:0x0102, B:332:0x0106, B:333:0x010e, B:334:0x0112, B:336:0x011b, B:338:0x0126, B:339:0x012e, B:341:0x0133, B:343:0x0139, B:355:0x0159, B:357:0x0162, B:359:0x016b, B:366:0x0193, B:368:0x019b, B:369:0x01a9, B:371:0x01ae, B:375:0x01b4, B:377:0x01ba, B:379:0x01c2, B:380:0x01c6, B:384:0x01cd, B:385:0x01ce, B:360:0x0170, B:361:0x0175, B:499:0x03ed, B:362:0x017d, B:364:0x0188, B:367:0x0195, B:365:0x018c, B:386:0x01d7, B:389:0x01ee, B:391:0x01fc, B:393:0x0200, B:396:0x0211, B:398:0x0214, B:401:0x0226, B:403:0x022a, B:405:0x0230, B:422:0x025c, B:426:0x0270, B:423:0x026b, B:395:0x0206, B:427:0x0276, B:435:0x0299, B:439:0x02a7, B:464:0x034b, B:466:0x0354, B:471:0x035e, B:473:0x0373, B:475:0x037b, B:476:0x0381, B:478:0x0387, B:480:0x038f, B:481:0x0394, B:482:0x039c, B:485:0x03bc, B:488:0x03c3, B:491:0x03cb, B:494:0x03d2, B:496:0x03da, B:498:0x03e4, B:500:0x03ee, B:505:0x03f9, B:510:0x0406, B:515:0x0413, B:519:0x041f, B:463:0x0341, B:442:0x02ba, B:443:0x02c8, B:444:0x02d3, B:447:0x02df, B:448:0x02ed, B:449:0x02f8, B:452:0x0307, B:453:0x0314, B:454:0x031f, B:456:0x0323, B:458:0x0327, B:461:0x032d, B:462:0x0338, B:346:0x0142, B:348:0x0146, B:329:0x00f5, B:305:0x00af, B:292:0x005b, B:294:0x0065, B:296:0x0070), top: B:527:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x011b A[Catch: all -> 0x042f, TryCatch #0 {all -> 0x042f, blocks: (B:286:0x0020, B:289:0x0037, B:291:0x003d, B:297:0x008d, B:300:0x0096, B:302:0x00a0, B:306:0x00b5, B:308:0x00bb, B:310:0x00c1, B:312:0x00c5, B:314:0x00cb, B:315:0x00d0, B:317:0x00d4, B:319:0x00dd, B:322:0x00e4, B:324:0x00e8, B:326:0x00ee, B:330:0x0102, B:332:0x0106, B:333:0x010e, B:334:0x0112, B:336:0x011b, B:338:0x0126, B:339:0x012e, B:341:0x0133, B:343:0x0139, B:355:0x0159, B:357:0x0162, B:359:0x016b, B:366:0x0193, B:368:0x019b, B:369:0x01a9, B:371:0x01ae, B:375:0x01b4, B:377:0x01ba, B:379:0x01c2, B:380:0x01c6, B:384:0x01cd, B:385:0x01ce, B:360:0x0170, B:361:0x0175, B:499:0x03ed, B:362:0x017d, B:364:0x0188, B:367:0x0195, B:365:0x018c, B:386:0x01d7, B:389:0x01ee, B:391:0x01fc, B:393:0x0200, B:396:0x0211, B:398:0x0214, B:401:0x0226, B:403:0x022a, B:405:0x0230, B:422:0x025c, B:426:0x0270, B:423:0x026b, B:395:0x0206, B:427:0x0276, B:435:0x0299, B:439:0x02a7, B:464:0x034b, B:466:0x0354, B:471:0x035e, B:473:0x0373, B:475:0x037b, B:476:0x0381, B:478:0x0387, B:480:0x038f, B:481:0x0394, B:482:0x039c, B:485:0x03bc, B:488:0x03c3, B:491:0x03cb, B:494:0x03d2, B:496:0x03da, B:498:0x03e4, B:500:0x03ee, B:505:0x03f9, B:510:0x0406, B:515:0x0413, B:519:0x041f, B:463:0x0341, B:442:0x02ba, B:443:0x02c8, B:444:0x02d3, B:447:0x02df, B:448:0x02ed, B:449:0x02f8, B:452:0x0307, B:453:0x0314, B:454:0x031f, B:456:0x0323, B:458:0x0327, B:461:0x032d, B:462:0x0338, B:346:0x0142, B:348:0x0146, B:329:0x00f5, B:305:0x00af, B:292:0x005b, B:294:0x0065, B:296:0x0070), top: B:527:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x018c A[Catch: all -> 0x042f, TryCatch #0 {all -> 0x042f, blocks: (B:286:0x0020, B:289:0x0037, B:291:0x003d, B:297:0x008d, B:300:0x0096, B:302:0x00a0, B:306:0x00b5, B:308:0x00bb, B:310:0x00c1, B:312:0x00c5, B:314:0x00cb, B:315:0x00d0, B:317:0x00d4, B:319:0x00dd, B:322:0x00e4, B:324:0x00e8, B:326:0x00ee, B:330:0x0102, B:332:0x0106, B:333:0x010e, B:334:0x0112, B:336:0x011b, B:338:0x0126, B:339:0x012e, B:341:0x0133, B:343:0x0139, B:355:0x0159, B:357:0x0162, B:359:0x016b, B:366:0x0193, B:368:0x019b, B:369:0x01a9, B:371:0x01ae, B:375:0x01b4, B:377:0x01ba, B:379:0x01c2, B:380:0x01c6, B:384:0x01cd, B:385:0x01ce, B:360:0x0170, B:361:0x0175, B:499:0x03ed, B:362:0x017d, B:364:0x0188, B:367:0x0195, B:365:0x018c, B:386:0x01d7, B:389:0x01ee, B:391:0x01fc, B:393:0x0200, B:396:0x0211, B:398:0x0214, B:401:0x0226, B:403:0x022a, B:405:0x0230, B:422:0x025c, B:426:0x0270, B:423:0x026b, B:395:0x0206, B:427:0x0276, B:435:0x0299, B:439:0x02a7, B:464:0x034b, B:466:0x0354, B:471:0x035e, B:473:0x0373, B:475:0x037b, B:476:0x0381, B:478:0x0387, B:480:0x038f, B:481:0x0394, B:482:0x039c, B:485:0x03bc, B:488:0x03c3, B:491:0x03cb, B:494:0x03d2, B:496:0x03da, B:498:0x03e4, B:500:0x03ee, B:505:0x03f9, B:510:0x0406, B:515:0x0413, B:519:0x041f, B:463:0x0341, B:442:0x02ba, B:443:0x02c8, B:444:0x02d3, B:447:0x02df, B:448:0x02ed, B:449:0x02f8, B:452:0x0307, B:453:0x0314, B:454:0x031f, B:456:0x0323, B:458:0x0327, B:461:0x032d, B:462:0x0338, B:346:0x0142, B:348:0x0146, B:329:0x00f5, B:305:0x00af, B:292:0x005b, B:294:0x0065, B:296:0x0070), top: B:527:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x01ae A[Catch: all -> 0x042f, TryCatch #0 {all -> 0x042f, blocks: (B:286:0x0020, B:289:0x0037, B:291:0x003d, B:297:0x008d, B:300:0x0096, B:302:0x00a0, B:306:0x00b5, B:308:0x00bb, B:310:0x00c1, B:312:0x00c5, B:314:0x00cb, B:315:0x00d0, B:317:0x00d4, B:319:0x00dd, B:322:0x00e4, B:324:0x00e8, B:326:0x00ee, B:330:0x0102, B:332:0x0106, B:333:0x010e, B:334:0x0112, B:336:0x011b, B:338:0x0126, B:339:0x012e, B:341:0x0133, B:343:0x0139, B:355:0x0159, B:357:0x0162, B:359:0x016b, B:366:0x0193, B:368:0x019b, B:369:0x01a9, B:371:0x01ae, B:375:0x01b4, B:377:0x01ba, B:379:0x01c2, B:380:0x01c6, B:384:0x01cd, B:385:0x01ce, B:360:0x0170, B:361:0x0175, B:499:0x03ed, B:362:0x017d, B:364:0x0188, B:367:0x0195, B:365:0x018c, B:386:0x01d7, B:389:0x01ee, B:391:0x01fc, B:393:0x0200, B:396:0x0211, B:398:0x0214, B:401:0x0226, B:403:0x022a, B:405:0x0230, B:422:0x025c, B:426:0x0270, B:423:0x026b, B:395:0x0206, B:427:0x0276, B:435:0x0299, B:439:0x02a7, B:464:0x034b, B:466:0x0354, B:471:0x035e, B:473:0x0373, B:475:0x037b, B:476:0x0381, B:478:0x0387, B:480:0x038f, B:481:0x0394, B:482:0x039c, B:485:0x03bc, B:488:0x03c3, B:491:0x03cb, B:494:0x03d2, B:496:0x03da, B:498:0x03e4, B:500:0x03ee, B:505:0x03f9, B:510:0x0406, B:515:0x0413, B:519:0x041f, B:463:0x0341, B:442:0x02ba, B:443:0x02c8, B:444:0x02d3, B:447:0x02df, B:448:0x02ed, B:449:0x02f8, B:452:0x0307, B:453:0x0314, B:454:0x031f, B:456:0x0323, B:458:0x0327, B:461:0x032d, B:462:0x0338, B:346:0x0142, B:348:0x0146, B:329:0x00f5, B:305:0x00af, B:292:0x005b, B:294:0x0065, B:296:0x0070), top: B:527:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x022a A[Catch: all -> 0x042f, TryCatch #0 {all -> 0x042f, blocks: (B:286:0x0020, B:289:0x0037, B:291:0x003d, B:297:0x008d, B:300:0x0096, B:302:0x00a0, B:306:0x00b5, B:308:0x00bb, B:310:0x00c1, B:312:0x00c5, B:314:0x00cb, B:315:0x00d0, B:317:0x00d4, B:319:0x00dd, B:322:0x00e4, B:324:0x00e8, B:326:0x00ee, B:330:0x0102, B:332:0x0106, B:333:0x010e, B:334:0x0112, B:336:0x011b, B:338:0x0126, B:339:0x012e, B:341:0x0133, B:343:0x0139, B:355:0x0159, B:357:0x0162, B:359:0x016b, B:366:0x0193, B:368:0x019b, B:369:0x01a9, B:371:0x01ae, B:375:0x01b4, B:377:0x01ba, B:379:0x01c2, B:380:0x01c6, B:384:0x01cd, B:385:0x01ce, B:360:0x0170, B:361:0x0175, B:499:0x03ed, B:362:0x017d, B:364:0x0188, B:367:0x0195, B:365:0x018c, B:386:0x01d7, B:389:0x01ee, B:391:0x01fc, B:393:0x0200, B:396:0x0211, B:398:0x0214, B:401:0x0226, B:403:0x022a, B:405:0x0230, B:422:0x025c, B:426:0x0270, B:423:0x026b, B:395:0x0206, B:427:0x0276, B:435:0x0299, B:439:0x02a7, B:464:0x034b, B:466:0x0354, B:471:0x035e, B:473:0x0373, B:475:0x037b, B:476:0x0381, B:478:0x0387, B:480:0x038f, B:481:0x0394, B:482:0x039c, B:485:0x03bc, B:488:0x03c3, B:491:0x03cb, B:494:0x03d2, B:496:0x03da, B:498:0x03e4, B:500:0x03ee, B:505:0x03f9, B:510:0x0406, B:515:0x0413, B:519:0x041f, B:463:0x0341, B:442:0x02ba, B:443:0x02c8, B:444:0x02d3, B:447:0x02df, B:448:0x02ed, B:449:0x02f8, B:452:0x0307, B:453:0x0314, B:454:0x031f, B:456:0x0323, B:458:0x0327, B:461:0x032d, B:462:0x0338, B:346:0x0142, B:348:0x0146, B:329:0x00f5, B:305:0x00af, B:292:0x005b, B:294:0x0065, B:296:0x0070), top: B:527:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x031f A[Catch: all -> 0x042f, TryCatch #0 {all -> 0x042f, blocks: (B:286:0x0020, B:289:0x0037, B:291:0x003d, B:297:0x008d, B:300:0x0096, B:302:0x00a0, B:306:0x00b5, B:308:0x00bb, B:310:0x00c1, B:312:0x00c5, B:314:0x00cb, B:315:0x00d0, B:317:0x00d4, B:319:0x00dd, B:322:0x00e4, B:324:0x00e8, B:326:0x00ee, B:330:0x0102, B:332:0x0106, B:333:0x010e, B:334:0x0112, B:336:0x011b, B:338:0x0126, B:339:0x012e, B:341:0x0133, B:343:0x0139, B:355:0x0159, B:357:0x0162, B:359:0x016b, B:366:0x0193, B:368:0x019b, B:369:0x01a9, B:371:0x01ae, B:375:0x01b4, B:377:0x01ba, B:379:0x01c2, B:380:0x01c6, B:384:0x01cd, B:385:0x01ce, B:360:0x0170, B:361:0x0175, B:499:0x03ed, B:362:0x017d, B:364:0x0188, B:367:0x0195, B:365:0x018c, B:386:0x01d7, B:389:0x01ee, B:391:0x01fc, B:393:0x0200, B:396:0x0211, B:398:0x0214, B:401:0x0226, B:403:0x022a, B:405:0x0230, B:422:0x025c, B:426:0x0270, B:423:0x026b, B:395:0x0206, B:427:0x0276, B:435:0x0299, B:439:0x02a7, B:464:0x034b, B:466:0x0354, B:471:0x035e, B:473:0x0373, B:475:0x037b, B:476:0x0381, B:478:0x0387, B:480:0x038f, B:481:0x0394, B:482:0x039c, B:485:0x03bc, B:488:0x03c3, B:491:0x03cb, B:494:0x03d2, B:496:0x03da, B:498:0x03e4, B:500:0x03ee, B:505:0x03f9, B:510:0x0406, B:515:0x0413, B:519:0x041f, B:463:0x0341, B:442:0x02ba, B:443:0x02c8, B:444:0x02d3, B:447:0x02df, B:448:0x02ed, B:449:0x02f8, B:452:0x0307, B:453:0x0314, B:454:0x031f, B:456:0x0323, B:458:0x0327, B:461:0x032d, B:462:0x0338, B:346:0x0142, B:348:0x0146, B:329:0x00f5, B:305:0x00af, B:292:0x005b, B:294:0x0065, B:296:0x0070), top: B:527:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:470:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0387 A[Catch: all -> 0x042f, TryCatch #0 {all -> 0x042f, blocks: (B:286:0x0020, B:289:0x0037, B:291:0x003d, B:297:0x008d, B:300:0x0096, B:302:0x00a0, B:306:0x00b5, B:308:0x00bb, B:310:0x00c1, B:312:0x00c5, B:314:0x00cb, B:315:0x00d0, B:317:0x00d4, B:319:0x00dd, B:322:0x00e4, B:324:0x00e8, B:326:0x00ee, B:330:0x0102, B:332:0x0106, B:333:0x010e, B:334:0x0112, B:336:0x011b, B:338:0x0126, B:339:0x012e, B:341:0x0133, B:343:0x0139, B:355:0x0159, B:357:0x0162, B:359:0x016b, B:366:0x0193, B:368:0x019b, B:369:0x01a9, B:371:0x01ae, B:375:0x01b4, B:377:0x01ba, B:379:0x01c2, B:380:0x01c6, B:384:0x01cd, B:385:0x01ce, B:360:0x0170, B:361:0x0175, B:499:0x03ed, B:362:0x017d, B:364:0x0188, B:367:0x0195, B:365:0x018c, B:386:0x01d7, B:389:0x01ee, B:391:0x01fc, B:393:0x0200, B:396:0x0211, B:398:0x0214, B:401:0x0226, B:403:0x022a, B:405:0x0230, B:422:0x025c, B:426:0x0270, B:423:0x026b, B:395:0x0206, B:427:0x0276, B:435:0x0299, B:439:0x02a7, B:464:0x034b, B:466:0x0354, B:471:0x035e, B:473:0x0373, B:475:0x037b, B:476:0x0381, B:478:0x0387, B:480:0x038f, B:481:0x0394, B:482:0x039c, B:485:0x03bc, B:488:0x03c3, B:491:0x03cb, B:494:0x03d2, B:496:0x03da, B:498:0x03e4, B:500:0x03ee, B:505:0x03f9, B:510:0x0406, B:515:0x0413, B:519:0x041f, B:463:0x0341, B:442:0x02ba, B:443:0x02c8, B:444:0x02d3, B:447:0x02df, B:448:0x02ed, B:449:0x02f8, B:452:0x0307, B:453:0x0314, B:454:0x031f, B:456:0x0323, B:458:0x0327, B:461:0x032d, B:462:0x0338, B:346:0x0142, B:348:0x0146, B:329:0x00f5, B:305:0x00af, B:292:0x005b, B:294:0x0065, B:296:0x0070), top: B:527:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:482:0x039c A[Catch: all -> 0x042f, TryCatch #0 {all -> 0x042f, blocks: (B:286:0x0020, B:289:0x0037, B:291:0x003d, B:297:0x008d, B:300:0x0096, B:302:0x00a0, B:306:0x00b5, B:308:0x00bb, B:310:0x00c1, B:312:0x00c5, B:314:0x00cb, B:315:0x00d0, B:317:0x00d4, B:319:0x00dd, B:322:0x00e4, B:324:0x00e8, B:326:0x00ee, B:330:0x0102, B:332:0x0106, B:333:0x010e, B:334:0x0112, B:336:0x011b, B:338:0x0126, B:339:0x012e, B:341:0x0133, B:343:0x0139, B:355:0x0159, B:357:0x0162, B:359:0x016b, B:366:0x0193, B:368:0x019b, B:369:0x01a9, B:371:0x01ae, B:375:0x01b4, B:377:0x01ba, B:379:0x01c2, B:380:0x01c6, B:384:0x01cd, B:385:0x01ce, B:360:0x0170, B:361:0x0175, B:499:0x03ed, B:362:0x017d, B:364:0x0188, B:367:0x0195, B:365:0x018c, B:386:0x01d7, B:389:0x01ee, B:391:0x01fc, B:393:0x0200, B:396:0x0211, B:398:0x0214, B:401:0x0226, B:403:0x022a, B:405:0x0230, B:422:0x025c, B:426:0x0270, B:423:0x026b, B:395:0x0206, B:427:0x0276, B:435:0x0299, B:439:0x02a7, B:464:0x034b, B:466:0x0354, B:471:0x035e, B:473:0x0373, B:475:0x037b, B:476:0x0381, B:478:0x0387, B:480:0x038f, B:481:0x0394, B:482:0x039c, B:485:0x03bc, B:488:0x03c3, B:491:0x03cb, B:494:0x03d2, B:496:0x03da, B:498:0x03e4, B:500:0x03ee, B:505:0x03f9, B:510:0x0406, B:515:0x0413, B:519:0x041f, B:463:0x0341, B:442:0x02ba, B:443:0x02c8, B:444:0x02d3, B:447:0x02df, B:448:0x02ed, B:449:0x02f8, B:452:0x0307, B:453:0x0314, B:454:0x031f, B:456:0x0323, B:458:0x0327, B:461:0x032d, B:462:0x0338, B:346:0x0142, B:348:0x0146, B:329:0x00f5, B:305:0x00af, B:292:0x005b, B:294:0x0065, B:296:0x0070), top: B:527:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:484:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x03da A[Catch: all -> 0x042f, TryCatch #0 {all -> 0x042f, blocks: (B:286:0x0020, B:289:0x0037, B:291:0x003d, B:297:0x008d, B:300:0x0096, B:302:0x00a0, B:306:0x00b5, B:308:0x00bb, B:310:0x00c1, B:312:0x00c5, B:314:0x00cb, B:315:0x00d0, B:317:0x00d4, B:319:0x00dd, B:322:0x00e4, B:324:0x00e8, B:326:0x00ee, B:330:0x0102, B:332:0x0106, B:333:0x010e, B:334:0x0112, B:336:0x011b, B:338:0x0126, B:339:0x012e, B:341:0x0133, B:343:0x0139, B:355:0x0159, B:357:0x0162, B:359:0x016b, B:366:0x0193, B:368:0x019b, B:369:0x01a9, B:371:0x01ae, B:375:0x01b4, B:377:0x01ba, B:379:0x01c2, B:380:0x01c6, B:384:0x01cd, B:385:0x01ce, B:360:0x0170, B:361:0x0175, B:499:0x03ed, B:362:0x017d, B:364:0x0188, B:367:0x0195, B:365:0x018c, B:386:0x01d7, B:389:0x01ee, B:391:0x01fc, B:393:0x0200, B:396:0x0211, B:398:0x0214, B:401:0x0226, B:403:0x022a, B:405:0x0230, B:422:0x025c, B:426:0x0270, B:423:0x026b, B:395:0x0206, B:427:0x0276, B:435:0x0299, B:439:0x02a7, B:464:0x034b, B:466:0x0354, B:471:0x035e, B:473:0x0373, B:475:0x037b, B:476:0x0381, B:478:0x0387, B:480:0x038f, B:481:0x0394, B:482:0x039c, B:485:0x03bc, B:488:0x03c3, B:491:0x03cb, B:494:0x03d2, B:496:0x03da, B:498:0x03e4, B:500:0x03ee, B:505:0x03f9, B:510:0x0406, B:515:0x0413, B:519:0x041f, B:463:0x0341, B:442:0x02ba, B:443:0x02c8, B:444:0x02d3, B:447:0x02df, B:448:0x02ed, B:449:0x02f8, B:452:0x0307, B:453:0x0314, B:454:0x031f, B:456:0x0323, B:458:0x0327, B:461:0x032d, B:462:0x0338, B:346:0x0142, B:348:0x0146, B:329:0x00f5, B:305:0x00af, B:292:0x005b, B:294:0x0065, B:296:0x0070), top: B:527:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x01d7 A[EDGE_INSN: B:528:0x01d7->B:386:0x01d7 BREAK  A[LOOP:0: B:369:0x01a9->B:385:0x01ce], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0270 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:546:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A03(float f, boolean z, boolean z2) {
        NjU njU;
        String str;
        String strA1A;
        Throwable th;
        Integer num;
        Integer num2;
        float[] fArr;
        float f2;
        L0B l0b;
        int i;
        int i2;
        int iIntValue;
        int i3;
        int i4;
        float f3;
        Set set;
        Set set2;
        float f4;
        int i5;
        float f5;
        int i6;
        int i7;
        L0B l0b2;
        int iIntValue2;
        float f6;
        double dFloor;
        int iRound;
        int[] iArr;
        float f7;
        L0B l0b3 = this.A0C;
        if (l0b3 == null) {
            return;
        }
        if (f == this.A01 && z2) {
            return;
        }
        if (Systrace.A0F(1L)) {
            AbstractC19600oL.A01("ReboundViewPager.setCurrentOffsetInternal");
        }
        try {
            float f8 = this.A01;
            this.A01 = f;
            int iB4I = B4I();
            float f9 = this.A01;
            if (f9 == f8 || QTZ.A00(f9)) {
                if (AbstractC165607oQ.A01(f9, f8) > 1000.0f && Math.abs(f9) > 1000000.0f) {
                    njU = NjU.A01;
                    str = "ReboundViewPager#setCurrentOffsetInternal-large";
                    StringBuilder sbA0n = AnonymousClass001.A0n("priorPageOffset:");
                    sbA0n.append(f8);
                    sbA0n.append(" newPageOffset:");
                    sbA0n.append(f);
                    sbA0n.append(" pageSize:");
                    strA1A = AbstractC93734aB.A1A(sbA0n, iB4I);
                    th = new Throwable();
                }
                int i8 = 0;
                if (f < 0.0f && f <= l0b3.getCount() - 1) {
                    this.A0D.A01(this, f);
                    this.A0D.A02(this, f);
                } else if (f >= 0.0f) {
                    l0b3.getCount();
                    l0b3.getCount();
                }
                num = this.A0F;
                num2 = C0RG.A0N;
                if (num == num2) {
                    float f10 = this.A01;
                    if (f10 > f8) {
                        if (this.A0L && f10 > this.A03) {
                            this.A0L = false;
                            this.A0K = true;
                        } else if (this.A0K && f10 >= this.A03 + 1.0f) {
                            this.A0K = false;
                        }
                    } else if (f10 < f8 && this.A0K && f10 <= this.A03) {
                        this.A0K = false;
                        this.A0L = true;
                    }
                }
                if (num != num2) {
                    fArr = this.A0r;
                    float f11 = this.A01;
                    float f12 = this.A04;
                    fArr[0] = f11 - f12;
                    f2 = f11 + f12;
                } else {
                    if (this.A0L) {
                        fArr = this.A0r;
                        fArr[0] = this.A01;
                        f7 = this.A03;
                    } else {
                        if (this.A0K) {
                            fArr = this.A0r;
                            fArr[0] = this.A03;
                            f7 = this.A01;
                        }
                        fArr = this.A0r;
                        float f112 = this.A01;
                        float f122 = this.A04;
                        fArr[0] = f112 - f122;
                        f2 = f112 + f122;
                    }
                    f2 = f7 + this.A04;
                }
                fArr[1] = f2 + 1.0f;
                if (num == C0RG.A0Y) {
                    float f13 = fArr[0];
                    double d = f13;
                    if (Math.ceil(d) == d) {
                        float[] fArr2 = this.A0s;
                        fArr2[0] = f13;
                        fArr2[1] = fArr[1];
                    }
                }
                l0b = this.A0C;
                i = 0;
                if (l0b != null && l0b.getCount() != 0) {
                    iIntValue2 = num.intValue();
                    if (iIntValue2 != 3 || iIntValue2 == 0) {
                        f6 = fArr[0];
                        dFloor = Math.floor(f6);
                        iRound = (int) dFloor;
                        int iCeil = (int) (Math.ceil(fArr[1]) - Math.floor(f6));
                        while (true) {
                            iArr = this.A0Q;
                            if (i >= iArr.length) {
                                break;
                            }
                            float f14 = iRound;
                            if ((i == iCeil && num == num2) || f14 > fArr[1]) {
                                break;
                            }
                            this.A0P[i] = iRound;
                            L0B l0b4 = this.A0C;
                            int count = l0b4 != null ? l0b4.getCount() : 0;
                            int i9 = iRound % count;
                            if (i9 < 0) {
                                i9 += count;
                            }
                            iArr[i] = i9;
                            i++;
                            this.A09 = i;
                            iRound++;
                        }
                    } else {
                        if (iIntValue2 != 1) {
                            if (iIntValue2 == 2) {
                                f6 = fArr[0];
                                double d2 = f6;
                                dFloor = Math.ceil(d2);
                                if (dFloor == d2) {
                                    iRound = ((int) dFloor) + 1;
                                }
                            } else {
                                if (iIntValue2 != 4) {
                                    throw AnonymousClass001.A0L("Invalid BufferBias");
                                }
                                float[] fArr3 = this.A0s;
                                if (fArr3[1] != 0.0f) {
                                    f6 = fArr[0];
                                    double d3 = f6;
                                    dFloor = f6 < fArr3[0] ? Math.ceil(d3) : Math.floor(d3);
                                }
                            }
                            iRound = (int) dFloor;
                        } else {
                            f6 = fArr[0];
                            iRound = Math.round(f6);
                        }
                        int iCeil2 = (int) (Math.ceil(fArr[1]) - Math.floor(f6));
                        while (true) {
                            iArr = this.A0Q;
                            if (i >= iArr.length) {
                            }
                            iArr[i] = i9;
                            i++;
                            this.A09 = i;
                            iRound++;
                        }
                    }
                }
                List list = this.A0z;
                list.clear();
                List list2 = this.A0w;
                list2.clear();
                List list3 = this.A0y;
                list3.clear();
                i2 = this.A09;
                if (i2 > 0) {
                    if (num == num2) {
                        float fFloor = this.A01 - ((int) Math.floor(r10));
                        if (this.A0L || this.A0K) {
                            f5 = -fFloor;
                            i6 = 0;
                            do {
                                i7 = this.A0Q[i6];
                                int i10 = this.A0P[i6];
                                float f15 = i6 + f5;
                                if (i7 < l0b3.getCount() && i10 >= 0) {
                                    l0b2 = this.A0C;
                                    if (l0b2 != null) {
                                        throw C18N.A0j();
                                    }
                                    if (i10 < l0b2.getCount()) {
                                        float f16 = i10;
                                        float f17 = 1.0f + f16;
                                        float f18 = fArr[0];
                                        float f19 = fArr[1];
                                        if (num != C0RG.A0C ? !((f18 > f16 || f16 >= f19) && (f18 > f17 || f17 >= f19)) : !((f18 > f16 || f16 > f19) && (f18 > f17 || f17 > f19))) {
                                            C18N.A1S(list, i7);
                                            C18N.A1S(list2, i10);
                                            list3.add(Float.valueOf(f15));
                                        }
                                    }
                                }
                                i6++;
                            } while (i6 < i2);
                        } else {
                            f4 = -fFloor;
                            i5 = this.A04;
                        }
                    } else {
                        f4 = -(fArr[0] - this.A0P[0]);
                        i5 = this.A04;
                    }
                    f5 = f4 - i5;
                    i6 = 0;
                    do {
                        i7 = this.A0Q[i6];
                        int i102 = this.A0P[i6];
                        float f152 = i6 + f5;
                        if (i7 < l0b3.getCount()) {
                            l0b2 = this.A0C;
                            if (l0b2 != null) {
                            }
                        }
                        i6++;
                    } while (i6 < i2);
                }
                int i11 = this.A06;
                float fA01 = AbstractC165607oQ.A01(this.A01, (int) Math.floor(r11));
                float f20 = this.A0T;
                iIntValue = num.intValue();
                if (iIntValue != 3) {
                    if (!this.A0L && !this.A0K) {
                        i8 = this.A04;
                    }
                    if (fA01 > f20) {
                        int i12 = i8 + 1;
                        i3 = this.A0Q[i12];
                        i4 = this.A0P[i12];
                    } else {
                        i3 = this.A0Q[i8];
                        i4 = this.A0P[i8];
                    }
                } else if (iIntValue != 0) {
                    if (iIntValue == 1) {
                        int[] iArr2 = this.A0Q;
                        int i13 = this.A04;
                        i3 = iArr2[i13];
                        i4 = this.A0P[i13];
                    } else if (iIntValue != 2) {
                        if (iIntValue != 4) {
                            throw AnonymousClass001.A0L("Invalid BufferBias");
                        }
                        if (fArr[0] < this.A0s[0]) {
                            if (fA01 < f20) {
                                int[] iArr3 = this.A0Q;
                                int i14 = this.A04;
                                i3 = iArr3[i14 - 1];
                                i4 = this.A0P[i14 - 1];
                            } else {
                                int[] iArr4 = this.A0Q;
                                int i15 = this.A04;
                                i3 = iArr4[i15];
                                i4 = this.A0P[i15];
                            }
                        } else if (fA01 > f20) {
                            int[] iArr5 = this.A0Q;
                            int i16 = this.A04 + 1;
                            i3 = iArr5[i16];
                            i4 = this.A0P[i16];
                        } else {
                            int[] iArr6 = this.A0Q;
                            int i17 = this.A04;
                            i3 = iArr6[i17];
                            i4 = this.A0P[i17];
                        }
                    } else if (fA01 < f20) {
                        int[] iArr7 = this.A0Q;
                        int i18 = this.A04;
                        i3 = iArr7[i18 - 1];
                        i4 = this.A0P[i18 - 1];
                    } else {
                        int[] iArr8 = this.A0Q;
                        int i19 = this.A04;
                        i3 = iArr8[i19];
                        i4 = this.A0P[i19];
                    }
                } else if (fA01 > f20) {
                    int[] iArr9 = this.A0Q;
                    int i20 = this.A04 + 1;
                    i3 = iArr9[i20];
                    i4 = this.A0P[i20];
                } else {
                    int[] iArr10 = this.A0Q;
                    int i21 = this.A04;
                    i3 = iArr10[i21];
                    i4 = this.A0P[i21];
                }
                this.A0v.isEmpty();
                boolean z3 = i4 == this.A05 && i4 < l0b3.getCount() && i4 > -1;
                this.A05 = i4;
                this.A06 = i3;
                A0C(list, z, list2, list3);
                f3 = this.A01;
                set = this.A0p;
                if (set.isEmpty() || !this.A0o.isEmpty()) {
                    int iA01 = this.A0D.A01(this, f8);
                    int iA02 = this.A0D.A02(this, f8);
                    int iA012 = this.A0D.A01(this, f3);
                    int iA022 = this.A0D.A02(this, f3);
                    int i22 = iA01;
                    if (A0K()) {
                        i22 = iA02;
                    }
                    if (!A0K()) {
                        iA01 = iA02;
                    }
                    int i23 = iA012;
                    if (A0K()) {
                        i23 = iA022;
                    }
                    if (!A0K()) {
                        iA012 = iA022;
                    }
                    set2 = this.A0o;
                    if (!set2.isEmpty()) {
                        Iterator it = set2.iterator();
                        if (it.hasNext()) {
                            it.next();
                            throw AnonymousClass001.A0R("notifyViewportRangeChange");
                        }
                    }
                    if (!set.isEmpty()) {
                        if (i23 < i22) {
                            for (int i24 = i23; i24 < i22; i24++) {
                                A04(i24);
                            }
                        }
                        if (iA012 > iA01) {
                            for (int i25 = iA012; i25 > iA01 && i25 >= i23; i25--) {
                                A04(i25);
                            }
                        }
                        if (i22 < i23) {
                            for (int i26 = i22; i26 < i23 && i26 <= iA01; i26++) {
                                A05(i26);
                            }
                        }
                        if (iA012 < iA01) {
                            while (iA01 > iA012 && iA01 >= i22) {
                                A05(iA01);
                                iA01--;
                            }
                        }
                    }
                }
                for (InterfaceC44584Kz4 interfaceC44584Kz4 : this.A0n) {
                    if (z3) {
                        interfaceC44584Kz4.CIz(this.A06, i11);
                    }
                    interfaceC44584Kz4.CRp(this.A0H, this.A01);
                }
                if (Systrace.A0F(1L)) {
                    return;
                }
                AbstractC19600oL.A00();
                return;
            }
            njU = NjU.A01;
            str = "ReboundViewPager#setCurrentOffsetInternal-infinite";
            StringBuilder sbA0n2 = AnonymousClass001.A0n("priorPageOffset:");
            sbA0n2.append(f8);
            sbA0n2.append(" newPageOffset:");
            sbA0n2.append(f);
            sbA0n2.append(" pageSize:");
            strA1A = AbstractC93734aB.A1A(sbA0n2, iB4I);
            th = new Throwable();
            njU.DBK(str, strA1A, th, 1);
            int i82 = 0;
            if (f < 0.0f) {
                if (f >= 0.0f) {
                }
            }
            num = this.A0F;
            num2 = C0RG.A0N;
            if (num == num2) {
            }
            if (num != num2) {
            }
            fArr[1] = f2 + 1.0f;
            if (num == C0RG.A0Y) {
            }
            l0b = this.A0C;
            i = 0;
            if (l0b != null) {
                iIntValue2 = num.intValue();
                if (iIntValue2 != 3) {
                    f6 = fArr[0];
                    dFloor = Math.floor(f6);
                    iRound = (int) dFloor;
                    int iCeil22 = (int) (Math.ceil(fArr[1]) - Math.floor(f6));
                    while (true) {
                        iArr = this.A0Q;
                        if (i >= iArr.length) {
                        }
                        iArr[i] = i9;
                        i++;
                        this.A09 = i;
                        iRound++;
                    }
                }
            }
            List list4 = this.A0z;
            list4.clear();
            List list22 = this.A0w;
            list22.clear();
            List list32 = this.A0y;
            list32.clear();
            i2 = this.A09;
            if (i2 > 0) {
            }
            int i112 = this.A06;
            float fA012 = AbstractC165607oQ.A01(this.A01, (int) Math.floor(r11));
            float f202 = this.A0T;
            iIntValue = num.intValue();
            if (iIntValue != 3) {
            }
            this.A0v.isEmpty();
            if (i4 == this.A05) {
            }
            this.A05 = i4;
            this.A06 = i3;
            A0C(list4, z, list22, list32);
            f3 = this.A01;
            set = this.A0p;
            if (set.isEmpty()) {
                int iA013 = this.A0D.A01(this, f8);
                int iA023 = this.A0D.A02(this, f8);
                int iA0122 = this.A0D.A01(this, f3);
                int iA0222 = this.A0D.A02(this, f3);
                int i222 = iA013;
                if (A0K()) {
                }
                if (!A0K()) {
                }
                int i232 = iA0122;
                if (A0K()) {
                }
                if (!A0K()) {
                }
                set2 = this.A0o;
                if (!set2.isEmpty()) {
                }
                if (!set.isEmpty()) {
                }
            }
            while (r3.hasNext()) {
            }
            if (Systrace.A0F(1L)) {
            }
        } catch (Throwable th2) {
            AbstractC36438HSt.A12();
            throw th2;
        }
    }

    private final void A04(int i) {
        if (i >= 0) {
            L0B l0b = this.A0C;
            if (l0b == null) {
                throw C18N.A0j();
            }
            if (i < l0b.getCount()) {
                Iterator it = this.A0p.iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("onPageEnterViewport");
                }
            }
        }
    }

    private final void A05(int i) {
        if (i >= 0) {
            L0B l0b = this.A0C;
            if (l0b == null) {
                throw C18N.A0j();
            }
            if (i < l0b.getCount()) {
                Iterator it = this.A0p.iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("onPageExitViewport");
                }
            }
        }
    }

    private final void A06(MotionEvent motionEvent) {
        if (this.A0g || this.A0f) {
            return;
        }
        float rawX = this.A0R - motionEvent.getRawX();
        float rawY = this.A0S - motionEvent.getRawY();
        boolean zA1T = C18O.A1T((Math.sqrt((rawX * rawX) + (rawY * rawY)) > this.A0W ? 1 : (Math.sqrt((rawX * rawX) + (rawY * rawY)) == this.A0W ? 0 : -1)));
        double degrees = Math.toDegrees(Math.atan(Math.abs(rawY / rawX)));
        if (zA1T) {
            if (this.A0H != C0RG.A0C) {
                Integer num = this.A0G;
                this.A0f = C18O.A1W(num, C0RG.A00);
                this.A0g = num == C0RG.A01;
            } else if (degrees < this.A0c / 2) {
                this.A0f = true;
            } else {
                this.A0g = true;
            }
        }
    }

    private final void A07(C175458Gz c175458Gz, double d, float f, boolean z) {
        C0K4 c0k4 = this.A0q;
        ((C175438Gx) c0k4.getValue()).A04(c175458Gz);
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > A00()) {
            f = A00();
        }
        if (this.A01 != f) {
            A0B(C0RG.A01);
            C175438Gx c175438Gx = (C175438Gx) c0k4.getValue();
            if (z) {
                c175438Gx.A01(this.A01);
                ((C175438Gx) c0k4.getValue()).A03(-d);
                ((C175438Gx) c0k4.getValue()).A02(f);
            } else {
                c175438Gx.A01(f);
                c175438Gx.A00();
            }
        }
        if (((C175438Gx) c0k4.getValue()).A06()) {
            A0B(C0RG.A0C);
        }
    }

    public static final void A08(ReboundViewPager reboundViewPager, double d, float f, boolean z) {
        reboundViewPager.A07((C175458Gz) reboundViewPager.A0l.get(EnumC39873IwI.A02), d, f, z);
    }

    @NeverInline
    public static final void A09(ReboundViewPager reboundViewPager, int i) {
        reboundViewPager.A04 = i;
        int iMax = Math.max(1, i * 2) + 1;
        reboundViewPager.A0Q = new int[iMax];
        reboundViewPager.A0P = new int[iMax];
        A0A(reboundViewPager, false, true);
    }

    public static final void A0A(ReboundViewPager reboundViewPager, boolean z, boolean z2) {
        float fA00 = reboundViewPager.A01;
        if (fA00 < 0.0f) {
            fA00 = 0.0f;
        } else if (fA00 > reboundViewPager.A00()) {
            fA00 = reboundViewPager.A00();
        }
        reboundViewPager.A03(fA00, z, z2);
    }

    private final void A0B(Integer num) {
        int i;
        int i2;
        Integer num2 = this.A0H;
        if (num != num2) {
            if (num != C0RG.A0C || (i2 = this.A06) == (i = this.A08)) {
                i = -1;
            } else {
                this.A08 = i2;
            }
            this.A0H = num;
            for (InterfaceC44584Kz4 interfaceC44584Kz4 : this.A0n) {
                if (i != -1) {
                    interfaceC44584Kz4.CJ7(this.A06, i);
                }
                interfaceC44584Kz4.CS2(this.A0H, num2);
            }
        }
    }

    private final void A0C(List list, boolean z, List list2, List list3) {
        if (Systrace.A0F(1L)) {
            AbstractC19600oL.A01("ReboundViewPager.fillRange");
        }
        try {
            List list4 = this.A0x;
            List list5 = this.A0v;
            list4.addAll(list5);
            list5.clear();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                int iA06 = AbstractC93754aD.A06(list, i);
                AbstractC22352AkD.A1P(list2.get(i));
                L0B l0b = this.A0C;
                if (l0b == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                long itemId = l0b.getItemId(iA06);
                L0B l0b2 = this.A0C;
                if (l0b2 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                int itemViewType = l0b2.getItemViewType(iA06);
                JA8 ja8 = new JA8();
                ja8.A01 = iA06;
                ja8.A02 = itemViewType;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(itemId);
                sbA0k.append(':');
                sbA0k.append(iA06);
                sbA0k.append(':');
                ja8.A03 = AbstractC93734aB.A1A(sbA0k, itemViewType);
                ja8.A00 = Arrays.hashCode(new Object[]{Long.valueOf(itemId), Integer.valueOf(iA06), Integer.valueOf(itemViewType)});
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list5.add(ja8);
                list4.remove(ja8);
            }
            int size2 = list4.size();
            for (int i2 = 0; i2 < size2; i2++) {
                JA8 ja82 = (JA8) list4.get(i2);
                Map map = this.A10;
                View view = (View) map.get(ja82);
                if (view != null) {
                    int i3 = ja82.A02;
                    Map map2 = this.A0k;
                    Integer numValueOf = Integer.valueOf(i3);
                    Map mapA12 = C18N.A12(numValueOf, map2);
                    if (mapA12 == null) {
                        mapA12 = C18N.A10();
                        map2.put(numValueOf, mapA12);
                    }
                    mapA12.put(ja82, view);
                    this.A0m.remove(view);
                    map.remove(ja82);
                }
            }
            list4.clear();
            int size3 = list5.size();
            for (int i4 = 0; i4 < size3; i4++) {
                JA8 ja83 = (JA8) list5.get(i4);
                int iA062 = AbstractC93754aD.A06(list, i4);
                int iA063 = AbstractC93754aD.A06(list2, i4);
                String strA0g = AbstractC10760Rg.A0g("ReboundViewPager.fillRange(viewType:", ",position=", ')', ja83.A02, ja83.A01);
                if (Systrace.A0F(1L)) {
                    AbstractC19600oL.A01(strA0g);
                }
                try {
                    Map map3 = this.A10;
                    View view2 = (View) map3.get(ja83);
                    if (z) {
                        if (view2 == null && (view2 = A01(ja83)) == null) {
                            this.A0Y++;
                        }
                        L0B l0b3 = this.A0C;
                        if (l0b3 == null) {
                            throw AnonymousClass001.A0L("Required value was null.");
                        }
                        view2 = l0b3.getView(iA062, view2, this);
                    }
                    if (view2 == null) {
                        View viewA01 = A01(ja83);
                        if (viewA01 == null) {
                            this.A0Y++;
                        }
                        L0B l0b4 = this.A0C;
                        if (l0b4 == null) {
                            throw AnonymousClass001.A0L("Required value was null.");
                        }
                        view2 = l0b4.getView(iA062, viewA01, this);
                    }
                    map3.put(ja83, view2);
                    this.A0m.put(view2, ja83);
                    if (iA063 == this.A05) {
                        this.A0A = view2;
                    }
                    if (view2 == null || view2.getParent() == null) {
                        addView(view2);
                    }
                    AbstractC40975Ja5 abstractC40975Ja5 = this.A0D;
                    if (view2 == null) {
                        throw AnonymousClass001.A0L("Required value was null.");
                    }
                    abstractC40975Ja5.A04(view2, this, (A0K() ? -1.0f : 1.0f) * C18N.A00(list3.get(i4)), iA062);
                    C37408Hq0 c37408Hq0 = this.A0E;
                    AccessibilityManager accessibilityManager = this.A0i;
                    if (accessibilityManager != null && accessibilityManager.isEnabled() && c37408Hq0 != null) {
                        if (view2.getImportantForAccessibility() == 0) {
                            view2.setImportantForAccessibility(1);
                        }
                        C37400Hps c37400Hps = c37408Hq0.A01;
                        C0U5 c0u5A01 = C0AH.A01(view2);
                        if (c0u5A01 != null && c0u5A01 != c37400Hps) {
                            c37400Hps.A01.put(view2, c0u5A01);
                        }
                        C0AH.A0B(view2, c37400Hps);
                    }
                    AbstractC36438HSt.A12();
                } catch (Throwable th) {
                    AbstractC36438HSt.A12();
                    throw th;
                }
            }
            Iterator itA0u = C18O.A0u(this.A0k);
            while (itA0u.hasNext()) {
                Iterator itA0u2 = C18O.A0u((Map) itA0u.next());
                while (itA0u2.hasNext()) {
                    View view3 = (View) itA0u2.next();
                    if (view3.getParent() == this) {
                        Iterator it = this.A0n.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC44584Kz4) it.next()).CeK(view3);
                        }
                        removeView(view3);
                    }
                    Map map4 = this.A0m;
                    if (map4.containsKey(view3)) {
                        this.A10.remove((JA8) map4.remove(view3));
                    }
                    C37408Hq0 c37408Hq02 = this.A0E;
                    AccessibilityManager accessibilityManager2 = this.A0i;
                    if (accessibilityManager2 != null && accessibilityManager2.isEnabled() && c37408Hq02 != null) {
                        C0AH.A0B(view3, (C0U5) c37408Hq02.A01.A01.remove(view3));
                    }
                }
            }
            if (Systrace.A0F(1L)) {
                AbstractC19600oL.A00();
            }
        } catch (Throwable th2) {
            AbstractC36438HSt.A12();
            throw th2;
        }
    }

    public static final boolean A0D(View view, int i, int i2, int i3, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = i2 + viewGroup.getScrollX();
            int scrollY = i3 + viewGroup.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt.getVisibility() == 0) {
                    float f = scrollX;
                    if (f >= childAt.getX() && f < childAt.getX() + AbstractC36435HSq.A04(childAt)) {
                        float f2 = scrollY;
                        if (f2 >= childAt.getY() && f2 < childAt.getY() + AbstractC36435HSq.A05(childAt) && A0D(childAt, i, scrollX - ((int) childAt.getX()), scrollY - ((int) childAt.getY()), true)) {
                            return true;
                        }
                    }
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    public final int A0E() {
        if (this.A0C == null) {
            return -1;
        }
        return (int) Math.min(Math.max(this.A05, 0.0d), r1.getCount() - 1);
    }

    public final View A0F(int i) {
        Map map = this.A10;
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            JA8 ja8 = (JA8) itA0v.next();
            if (ja8 != null && ja8.A01 == i) {
                return (View) map.get(ja8);
            }
        }
        return null;
    }

    public final void A0G(float f, boolean z) {
        Integer num;
        if (z || ((f >= 0.0f && f <= A00()) || (num = this.A0H) == C0RG.A01 || num == C0RG.A00)) {
            A03(f, false, true);
        }
    }

    public final void A0H(L0B l0b, float f) {
        this.A03 = f;
        this.A0Y = 0;
        L0B l0b2 = this.A0C;
        if (l0b2 != null) {
            l0b2.DH6(this.A0j);
        }
        if (this.A0C != l0b) {
            C17700kr c17700kr = C17700kr.A00;
            A0C(c17700kr, false, c17700kr, c17700kr);
        }
        l0b.Cme(this.A0j);
        this.A0C = l0b;
        A03(f, true, false);
        this.A08 = this.A06;
    }

    public final void A0I(InterfaceC44584Kz4 interfaceC44584Kz4) {
        C24750yX.A0G(interfaceC44584Kz4, 0);
        this.A0n.add(interfaceC44584Kz4);
    }

    public final void A0J(Integer num) {
        C24750yX.A0G(num, 0);
        ((C175438Gx) this.A0q.getValue()).A04((C175458Gz) this.A0l.get(num == C0RG.A01 ? EnumC39873IwI.A02 : EnumC39873IwI.A03));
        this.A0e = num;
    }

    public boolean A0K() {
        if (this.A0G != C0RG.A00) {
            return false;
        }
        boolean zValueOf = this.A0d;
        if (zValueOf == null) {
            zValueOf = (getContext().getApplicationInfo().flags & 4194304) != 0 ? Boolean.valueOf(AnonymousClass001.A1P(getResources().getConfiguration().getLayoutDirection(), 1)) : false;
            this.A0d = zValueOf;
        }
        return !C18O.A1Y(zValueOf, false);
    }

    @Override // p000X.InterfaceC44381Kvj
    public int B4I() {
        int i = this.A07;
        return i == -1 ? this.A0G == C0RG.A01 ? getHeight() : getWidth() : i;
    }

    @Override // p000X.InterfaceC60125U9o
    public void CVV(C175438Gx c175438Gx) {
        C24750yX.A0G(c175438Gx, 0);
        if (this.A0H == C0RG.A01) {
            A0G((float) c175438Gx.A01, false);
            A0B(C0RG.A0C);
        }
    }

    @Override // p000X.InterfaceC60125U9o
    public void CVZ(C175438Gx c175438Gx) {
        C175438Gx c175438Gx2;
        float fA00;
        C24750yX.A0G(c175438Gx, 0);
        if (this.A0H == C0RG.A01) {
            A0G((float) c175438Gx.A09.A00, false);
            float f = this.A01;
            if (f < 0.0f) {
                C0K4 c0k4 = this.A0q;
                ((C175438Gx) c0k4.getValue()).A04((C175458Gz) this.A0l.get(EnumC39873IwI.A02));
                c175438Gx2 = (C175438Gx) c0k4.getValue();
                fA00 = 0.0f;
            } else {
                if (f <= A00()) {
                    return;
                }
                C0K4 c0k42 = this.A0q;
                ((C175438Gx) c0k42.getValue()).A04((C175458Gz) this.A0l.get(EnumC39873IwI.A02));
                c175438Gx2 = (C175438Gx) c0k42.getValue();
                fA00 = A00();
            }
            c175438Gx2.A02(fA00);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        boolean z = false;
        int i2 = 0;
        z = false;
        if (this.A0J && this.A0G != C0RG.A01) {
            if (i != 0) {
                i2 = 1;
                if (i < 0) {
                    i2 = -1;
                }
            }
            if (A0K()) {
                i2 = -i2;
            }
            float f = i2;
            float fB4I = this.A01 + (f / B4I());
            z = true;
            if (f >= 0.0f) {
                return (f > 0.0f || fB4I >= 0.0f) && fB4I <= A00();
            }
            if (fB4I < 0.0f) {
                return false;
            }
        }
        return z;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        boolean z = false;
        int i2 = 0;
        z = false;
        if (this.A0O && this.A0G != C0RG.A00) {
            if (i != 0) {
                i2 = 1;
                if (i < 0) {
                    i2 = -1;
                }
            }
            if (A0K()) {
                i2 = -i2;
            }
            float f = i2;
            float fB4I = this.A01 + (f / B4I());
            z = true;
            if (f >= 0.0f) {
                return (f > 0.0f || fB4I >= 0.0f) && fB4I <= A00();
            }
            if (fB4I < 0.0f) {
                return false;
            }
        }
        return z;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Integer num = this.A0G;
        Integer num2 = C0RG.A01;
        boolean zA0K = A0K();
        if (num == num2) {
            f = f2;
            if (zA0K) {
                f = -f2;
            }
        } else if (zA0K) {
            f = -f;
        }
        this.A0X = f / B4I();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0027, code lost:
    
        if (r3 != 3) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x006a, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x008b  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        Integer num = this.A0e;
        Integer num2 = C0RG.A00;
        if (num != num2 && this.A0D.A03(this, motionEvent.getX(), motionEvent.getY())) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.A0f = false;
                this.A0g = false;
                this.A0h = false;
                this.A0X = 0.0f;
                this.A0R = motionEvent.getRawX();
                this.A0S = motionEvent.getRawY();
                this.A0I = true;
                this.A0b = this.A05;
                return false;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    A06(motionEvent);
                    float rawX = motionEvent.getRawX() - this.A0R;
                    float rawY = motionEvent.getRawY() - this.A0S;
                    boolean z = (this.A0f && this.A0G == num2) || (this.A0g && this.A0G == C0RG.A01);
                    Integer num3 = this.A0G;
                    Integer num4 = C0RG.A01;
                    if (num3 != num4) {
                        rawY = rawX;
                    }
                    if (z) {
                        boolean z2 = this.A0N;
                        if (!z2 || !this.A0M) {
                            boolean z3 = A0K() ? false : false;
                            int i = this.A05;
                            if (i != 0) {
                                L0B l0b = this.A0C;
                                if (i == (l0b != null ? l0b.getCount() : 0) - 1 && z3) {
                                    z2 = this.A0M;
                                    if (z2) {
                                    }
                                }
                                if (num3 != num4) {
                                }
                                AbstractC36436HSr.A1D(this, true);
                                if (this.A0I) {
                                }
                                return true;
                            }
                            if (!z3) {
                                if (z2) {
                                    if (num3 != num4 || !A0D(this, (int) rawX, AbstractC36435HSq.A0K(motionEvent), AbstractC36435HSq.A0L(motionEvent), false)) {
                                        AbstractC36436HSr.A1D(this, true);
                                        if (this.A0I) {
                                            A0B(C0RG.A0C);
                                            ((C175438Gx) this.A0q.getValue()).A00();
                                            this.A0I = false;
                                        }
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            A02(this.A0X);
            return false;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if ((this.A0g && this.A0G == C0RG.A00) || (this.A0f && this.A0G == C0RG.A01)) {
            return false;
        }
        if (!this.A0h) {
            this.A0h = true;
            return true;
        }
        Integer num = this.A0G;
        Integer num2 = C0RG.A01;
        boolean zA0K = A0K();
        if (num == num2) {
            f = f2;
            if (zA0K) {
                f = -f2;
            }
        } else if (zA0K) {
            f = -f;
        }
        Iterator it = this.A0n.iterator();
        while (it.hasNext()) {
            it.next();
        }
        float fB4I = (f * this.A0V) / B4I();
        if (!(num == num2 ? this.A0O : this.A0J) || this.A0C == null) {
            return true;
        }
        A0B(C0RG.A00);
        float f3 = this.A01 + fB4I;
        if (f3 < 0.0f || f3 > A00()) {
            fB4I *= this.A02;
        }
        A0G(this.A01 + fB4I, false);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        return false;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1619856179);
        super.onSizeChanged(i, i2, i3, i4);
        C26739Cim c26739Cim = this.A0B;
        if (c26739Cim != null) {
            C27836D8t c27836D8t = c26739Cim.A00;
            AbstractC42311tU.A00();
            C4Lt c4LtABL = ComponentsSystrace.A00.ABL("LithoViewPagerAdapter.setDimensions");
            c4LtABL.A9U("widthPx", i);
            c4LtABL.A9U("heightPx", i2);
            c4LtABL.flush();
            c27836D8t.A02 = i;
            c27836D8t.A01 = i2;
            C27836D8t.A00(c27836D8t);
            ComponentsSystrace.A00();
        }
        A0A(this, true, false);
        C0DX.A0C(-1746465939, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x006e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-1068678586);
        C24750yX.A0G(motionEvent, 0);
        Integer num = this.A0e;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            C0DX.A0B(989236866, iA05);
            return false;
        }
        boolean zA03 = true;
        boolean z = super.onTouchEvent(motionEvent) || this.A0t.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zA03 = this.A0D.A03(this, motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 1) {
            A02(this.A0X);
            zA03 = z;
        } else {
            if (actionMasked == 2) {
                A06(motionEvent);
                if ((this.A0f && this.A0G == num2) || (this.A0g && this.A0G == C0RG.A01)) {
                    AbstractC36436HSr.A1D(this, true);
                    if (this.A0I) {
                        A0B(C0RG.A0C);
                        ((C175438Gx) this.A0q.getValue()).A00();
                        this.A0I = false;
                    }
                }
            } else if (actionMasked == 3) {
            }
            zA03 = z;
        }
        C0DX.A0B(-1875835739, iA05);
        return zA03;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReboundViewPager(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ ReboundViewPager(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReboundViewPager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
