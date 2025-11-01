package p000X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Rk */
/* loaded from: classes5.dex */
public final class C197379Rk extends AbstractC191338zW {
    public Context A00;
    public Handler A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public AnonymousClass921 A0G;
    public C41637Jkt A0H;
    public C188478uY A0I;
    public Function0 A0J;
    public Function0 A0K;
    public Function0 A0L;
    public boolean A0M;
    public boolean A0N;

    /* JADX WARN: Removed duplicated region for block: B:108:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x007d A[PHI: r3
      0x007d: PHI (r3v3 boolean) = (r3v0 boolean), (r3v4 boolean) binds: [B:109:0x007b, B:107:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00a0 A[PHI: r3
      0x00a0: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean), (r3v3 boolean), (r3v3 boolean), (r3v3 boolean), (r3v3 boolean) binds: [B:109:0x007b, B:111:0x0089, B:113:0x0091, B:115:0x0097, B:116:0x0099, B:118:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C197379Rk c197379Rk, AbstractC186988qx abstractC186988qx) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C9ud c9ud;
        boolean z6;
        CallModel callModelA01 = AbstractC186988qx.A01(abstractC186988qx);
        if (callModelA01 != null) {
            CryptoE2eeModel cryptoE2eeModel = (CryptoE2eeModel) AbstractC186988qx.A04(CryptoE2eeModel.CONVERTER, abstractC186988qx);
            if (cryptoE2eeModel != null) {
                z = cryptoE2eeModel.mode == 2;
            }
            if (!AbstractC165627oS.A0g(c197379Rk.A06).A08 || AbstractC165627oS.A0g(c197379Rk.A06).A03 == C0RG.A00) {
                z2 = false;
            } else {
                z2 = true;
                if (AbstractC165627oS.A0g(c197379Rk.A06).A05) {
                }
            }
            if (c197379Rk.A0N != z2 && z2) {
                Handler handler = c197379Rk.A01;
                final Function0 function0 = c197379Rk.A0K;
                handler.removeCallbacks(new Runnable(function0) { // from class: X.AQC
                    public static final String __redex_internal_original_name = "RtcMediaGridRsysPresenterKt$sam$java_lang_Runnable$0";
                    public final /* synthetic */ Function0 A00;

                    {
                        C24750yX.A0G(function0, 1);
                        this.A00 = function0;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.A00.invoke();
                    }
                });
                c197379Rk.A0M = true;
                handler.postDelayed(new Runnable(function0) { // from class: X.AQC
                    public static final String __redex_internal_original_name = "RtcMediaGridRsysPresenterKt$sam$java_lang_Runnable$0";
                    public final /* synthetic */ Function0 A00;

                    {
                        C24750yX.A0G(function0, 1);
                        this.A00 = function0;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.A00.invoke();
                    }
                }, 10000L);
            }
            c197379Rk.A0N = z2;
            if (z && !AbstractC165637oT.A1X(c197379Rk.A0C) && c197379Rk.A01()) {
                z3 = true;
                if (!((C40785JSf) C273418w.A0D(c197379Rk.A0H.A05)).A02) {
                }
            } else {
                z3 = false;
                if (z) {
                    if (((C8IE) C273418w.A0D(c197379Rk.A05)).A01() && !AbstractC165637oT.A1X(c197379Rk.A0C) && c197379Rk.A01() && z2) {
                        z4 = true;
                        if (!c197379Rk.A0M) {
                        }
                    } else {
                        z4 = false;
                    }
                }
            }
            C273418w.A0G(c197379Rk.A08);
            int iMax = Math.max(0, (!AbstractC165627oS.A0g(c197379Rk.A06).A08 ? AbstractC165617oR.A0N(c197379Rk.A03).A07 == C0RG.A00 ? AbstractC165617oR.A0N(c197379Rk.A03).A06() + AbstractC93744aC.A06(c197379Rk.A0D).getDimensionPixelSize(C01882._name_removed__res_0x7f190020) : 0 : ((C8GR) AbstractC165627oS.A0d(c197379Rk.A04)).A01) - AbstractC165617oR.A0N(c197379Rk.A03).A06.bottom);
            boolean zA9Q = AbstractC165627oS.A0d(c197379Rk.A04).A9Q();
            boolean zA01 = c197379Rk.A01();
            AbstractC198729aC abstractC198729aC = ((C8HR) C273418w.A0D(c197379Rk.A0E)).A00;
            Rect rectAcO = ((abstractC198729aC instanceof C8HS) && zA01) ? ((C8HS) abstractC198729aC).A00.AcO() : null;
            Object objA00 = C8r3.A0M(c197379Rk).A00(C9v0.class);
            if (objA00 != null) {
                z5 = objA00 instanceof C8CP;
            }
            if (C8r3.A0T(c197379Rk)) {
                C21229ADk c21229ADk = (C21229ADk) C8r3.A0O(c197379Rk);
                c9ud = new C9ud();
                c9ud.A07 = AnonymousClass001.A0x();
                C2N6.A06(c21229ADk);
                c9ud.A05 = c21229ADk.A05;
                c9ud.A06 = c21229ADk.A06;
                c9ud.A00 = c21229ADk.A00;
                c9ud.A03 = c21229ADk.A03;
                c9ud.A08 = c21229ADk.A08;
                c9ud.A09 = c21229ADk.A09;
                c9ud.A0A = c21229ADk.A0A;
                c9ud.A0B = c21229ADk.A0B;
                c9ud.A0C = c21229ADk.A0C;
                c9ud.A0D = c21229ADk.A0E;
                c9ud.A0E = c21229ADk.A0F;
                c9ud.A0F = c21229ADk.A0G;
                c9ud.A0G = c21229ADk.A0H;
                c9ud.A0H = c21229ADk.A0I;
                c9ud.A0I = c21229ADk.A0J;
                c9ud.A02 = c21229ADk.A02;
                c9ud.A01 = c21229ADk.A01;
                c9ud.A0J = c21229ADk.A0M;
                c9ud.A04 = c21229ADk.A04;
                c9ud.A07 = C18N.A0y(c21229ADk.A07);
            } else {
                c9ud = new C9ud();
            }
            c9ud.A0F = AbstractC165637oT.A1X(c197379Rk.A0C);
            Rect rect = AbstractC165617oR.A0N(c197379Rk.A03).A06;
            c9ud.A04 = rect;
            C2N6.A07(rect, "windowInsetsPadding");
            if (!c9ud.A07.contains("windowInsetsPadding")) {
                HashSet hashSetA0y = C18N.A0y(c9ud.A07);
                c9ud.A07 = hashSetA0y;
                hashSetA0y.add("windowInsetsPadding");
            }
            c9ud.A0A = false;
            c9ud.A0D = ((C8Q7) C273418w.A0D(c197379Rk.A0A)).A00;
            c9ud.A09 = !zA9Q && AbstractC165627oS.A0g(c197379Rk.A06).A08;
            c9ud.A00 = iMax;
            c9ud.A06 = null;
            c9ud.A01 = AbstractC165637oT.A0a(c197379Rk.A0B).A07;
            c9ud.A0I = C8R2.A0K(callModelA01);
            C273418w.A0G(c197379Rk.A08);
            Integer num = C0RG.A0N;
            if (AbstractC165627oS.A0h(c197379Rk.A07).A02 != C8JC.A08) {
                z6 = AbstractC165617oR.A0N(c197379Rk.A03).A07 == num;
            }
            c9ud.A0C = z6;
            c9ud.A0E = false;
            c9ud.A0B = AbstractC165627oS.A0h(c197379Rk.A07).A0B;
            c9ud.A0G = zA01;
            c9ud.A0J = AbstractC165627oS.A0d(c197379Rk.A04).A9Q();
            c9ud.A08 = AbstractC165627oS.A0d(c197379Rk.A04).A9Q();
            Point point = AbstractC165617oR.A0O(c197379Rk.A09).A01;
            c9ud.A02 = point;
            C2N6.A07(point, "mediaGridSize");
            if (!c9ud.A07.contains("mediaGridSize")) {
                HashSet hashSetA0y2 = C18N.A0y(c9ud.A07);
                c9ud.A07 = hashSetA0y2;
                hashSetA0y2.add("mediaGridSize");
            }
            c9ud.A03 = rectAcO;
            C21229ADk c21229ADk2 = new C21229ADk();
            c21229ADk2.A05 = c9ud.A05;
            c21229ADk2.A06 = c9ud.A06;
            c21229ADk2.A00 = c9ud.A00;
            c21229ADk2.A03 = rectAcO;
            c21229ADk2.A08 = c9ud.A08;
            c21229ADk2.A09 = c9ud.A09;
            c21229ADk2.A0A = c9ud.A0A;
            c21229ADk2.A0B = c9ud.A0B;
            c21229ADk2.A0C = c9ud.A0C;
            c21229ADk2.A0D = z5;
            c21229ADk2.A0E = c9ud.A0D;
            c21229ADk2.A0F = c9ud.A0E;
            c21229ADk2.A0G = c9ud.A0F;
            c21229ADk2.A0H = c9ud.A0G;
            c21229ADk2.A0I = c9ud.A0H;
            c21229ADk2.A0J = c9ud.A0I;
            c21229ADk2.A02 = c9ud.A02;
            c21229ADk2.A01 = c9ud.A01;
            c21229ADk2.A0K = z4;
            c21229ADk2.A0L = z3;
            c21229ADk2.A0M = c9ud.A0J;
            c21229ADk2.A04 = c9ud.A04;
            c21229ADk2.A07 = Collections.unmodifiableSet(c9ud.A07);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c197379Rk.A0a(c21229ADk2);
        }
    }

    private final boolean A01() {
        return !C8r3.A0S(this) || ((View) ((InterfaceC22310AjX) C8r3.A0N(this))).getResources().getConfiguration().orientation == 1;
    }

    public final void A0d(int i, int i2) {
        C8HT c8htA0O = AbstractC165617oR.A0O(this.A09);
        Point point = c8htA0O.A01;
        if (point.x != i || point.y != i2) {
            c8htA0O.A01 = new Point(i, i2);
            Iterator it = c8htA0O.A09.iterator();
            while (it.hasNext()) {
                ((AbstractC201249gl) it.next()).A01();
            }
            AbstractC165617oR.A0M(c8htA0O.A06).A04(EnumC175668Hv.A0D);
        }
        A00(this, AbstractC165637oT.A0k(this.A0F));
    }
}
