package p000X;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.animation.LinearInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public abstract class NMD {
    public ValueAnimator A00;
    public OYB A01;
    public LJU A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A09;
    public boolean A0B;
    public final Context A0C;
    public final C0M4 A0D;
    public final C0M4 A0F;
    public final NH0 A0G;
    public final InterfaceC12750aj A0H;
    public final C0M4 A0E = C271818c.A00(132785);
    public boolean A0A = true;
    public boolean A07 = false;
    public boolean A08 = false;

    public NMD(Context context, OYB oyb, NH0 nh0, LJU lju) {
        this.A02 = lju;
        this.A0H = new C44818L6z(context, 38);
        this.A0D = ECF.A0U(context, 132804);
        this.A0C = context;
        this.A0G = nh0;
        this.A0F = AbstractC22352AkD.A0J(context, 115153);
        this.A01 = oyb;
        lju.Cwt(new Nz4(this));
    }

    public static NP2 A01(NMD nmd) {
        return (NP2) nmd.A0H.get();
    }

    public static void A02(NMD nmd) {
        synchronized (nmd) {
            nmd.A06 = false;
            nmd.A03 = false;
            nmd.A04 = false;
            nmd.A0B = false;
            nmd.A09 = false;
            nmd.A07 = false;
            nmd.A08 = false;
        }
        ValueAnimator valueAnimator = nmd.A00;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            nmd.A00 = null;
        }
        nmd.A0A = true;
        nmd.A02.reset();
    }

    private void A03() {
        C48215Mw4 c48215Mw4 = this.A0G.A09;
        if (c48215Mw4 == null || c48215Mw4.A0y) {
            return;
        }
        ValueAnimator valueAnimator = this.A00;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) Math.floor((Math.random() * 30.0d) + 70.0d));
        this.A00 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(20000L);
        this.A00.setInterpolator(new LinearInterpolator());
        this.A00.addUpdateListener(new LF5(AbstractC93754aD.A0N(this.A0C), this, 4));
        C0ID.A00(this.A00);
    }

    private void A06() {
        this.A0E.get();
        C18P.A0v();
        new LI7(this, C18N.A0A(C1DO.A0A, C1CO.A03(), 72623198281467175L), 1).start();
    }

    public void A04() {
        C0M4 c0m4 = this.A0E;
        c0m4.get();
        boolean zA05 = NPR.A05();
        LJU lju = this.A02;
        if (zA05) {
            lju.A01();
        } else {
            lju.A02();
            if (this.A07) {
                A06();
            }
        }
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(this.A0C);
        c0m4.get();
        if (C18N.A1X(C1CO.A0B(fbUserSessionA0N, 0), 36311088087960248L) && (this.A0G.A09 == null || !C48290Myh.A00(this.A0D))) {
            A08(false);
        }
        A03();
        lju.CzW(this.A0A);
        lju.C7J();
    }

    public void A05() {
        if (this instanceof M0I) {
            return;
        }
        if ((this instanceof M0G) || (this instanceof M0F)) {
            A04();
            return;
        }
        M0H m0h = (M0H) this;
        C0M4 c0m4 = m0h.A0F;
        if (((N29) c0m4.get()).A02()) {
            if (!C48290Myh.A00(m0h.A0D)) {
                m0h.A04();
                return;
            }
            Context context = m0h.A0C;
            if (context instanceof QuicksilverActivity) {
                Activity activityA07 = AbstractC44812L6r.A07(context);
                NH0 nh0 = m0h.A0G;
                C48215Mw4 c48215Mw4 = nh0.A09;
                N36 n36 = nh0.A0B;
                if (activityA07 == null || c48215Mw4 == null || n36 == null) {
                    return;
                }
                if (activityA07.findViewById(R.id._name_removed__res_0x7f0b0935) == null) {
                    activityA07.finish();
                    return;
                } else {
                    C27779D3v.A00.A00(context, n36.A00(), m0h.A00, m0h.A01, c48215Mw4, R.id._name_removed__res_0x7f0b0935);
                    return;
                }
            }
            return;
        }
        ((N29) c0m4.get()).A01();
        m0h.A0E.get();
        boolean zA05 = NPR.A05();
        LJU lju = m0h.A02;
        if (zA05) {
            lju.A01();
        } else {
            lju.A02();
            if (m0h.A07) {
                m0h.A06();
            }
        }
        C0M4 c0m42 = m0h.A0D;
        if (!C48290Myh.A00(c0m42)) {
            m0h.A03();
        }
        if (m0h.A0G.A09 == null || !C48290Myh.A00(c0m42)) {
            m0h.A08(false);
        }
        lju.CzW(m0h.A0A);
        lju.C7J();
        if (C48290Myh.A00(c0m42)) {
            lju.D3e(false, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003a A[Catch: all -> 0x0063, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0006, B:7:0x000c, B:9:0x0010, B:27:0x003a, B:29:0x003e, B:31:0x0044, B:33:0x0053, B:35:0x0057, B:38:0x005c, B:10:0x0013, B:12:0x0017, B:14:0x001b, B:16:0x001f, B:18:0x0023, B:20:0x0027, B:22:0x002f, B:23:0x0032, B:25:0x0036), top: B:44:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0044 A[Catch: all -> 0x0063, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0006, B:7:0x000c, B:9:0x0010, B:27:0x003a, B:29:0x003e, B:31:0x0044, B:33:0x0053, B:35:0x0057, B:38:0x005c, B:10:0x0013, B:12:0x0017, B:14:0x001b, B:16:0x001f, B:18:0x0023, B:20:0x0027, B:22:0x002f, B:23:0x0032, B:25:0x0036), top: B:44:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A07() {
        boolean z;
        QuicksilverIntentExtras quicksilverIntentExtras;
        if (this instanceof M0I) {
            M0I m0i = (M0I) this;
            if (m0i.A06 && m0i.A03) {
                z = m0i.A02;
                if (z && this.A01 != null) {
                    quicksilverIntentExtras = this.A0G.A0A;
                    if (quicksilverIntentExtras != null) {
                        String str = quicksilverIntentExtras.A0M;
                        this.A0E.get();
                        if (!AbstractC57752iI.A00(str, "facebook%7Emain_games_tab%7Ehorizon_quest") || !this.A07 || this.A08) {
                        }
                    }
                    this.A01.C7P();
                }
            }
        } else if ((this instanceof M0G) || (this instanceof M0F)) {
            if (this.A06) {
                z = this.A03;
                if (z) {
                    quicksilverIntentExtras = this.A0G.A0A;
                    if (quicksilverIntentExtras != null) {
                    }
                    this.A01.C7P();
                }
            }
        } else if (this.A06 && this.A03 && (this.A04 || !C48290Myh.A00(this.A0D))) {
            z = this.A05;
            if (z) {
            }
        }
    }

    public void A08(boolean z) {
        if (this instanceof M0I) {
            M0I m0i = (M0I) this;
            m0i.A02 = true;
            m0i.A04();
            ((NMD) m0i).A02.BSW(false);
            NH0 nh0 = m0i.A0G;
            nh0.A0Q = false;
            OYB oyb = ((NMD) m0i).A01;
            if (oyb != null) {
                oyb.onPermissionsGranted();
                C48215Mw4 c48215Mw4 = nh0.A09;
                if (c48215Mw4 == null || c48215Mw4.A09 != EnumC25981CMb.LANDSCAPE) {
                    return;
                }
                C1BN.A09();
                if (C18N.A1X(C1CO.A08(), 36320429596754285L)) {
                    ((NMD) m0i).A01.DIc(c48215Mw4.A05);
                    return;
                }
                return;
            }
            return;
        }
        if (this instanceof M0G) {
            OYB oyb2 = this.A01;
            if (oyb2 != null) {
                oyb2.onPermissionsGranted();
                return;
            }
            return;
        }
        if (this instanceof M0F) {
            OYB oyb3 = this.A01;
            if (oyb3 != null) {
                oyb3.onPermissionsGranted();
            }
            A01(this).A08();
            return;
        }
        NH0 nh02 = this.A0G;
        C48215Mw4 c48215Mw42 = nh02.A09;
        if (c48215Mw42 != null) {
            ImmutableList immutableList = c48215Mw42.A0N;
            if (C48290Myh.A00(this.A0D)) {
                if (C0DB.A00(immutableList)) {
                    Context context = this.A0C;
                    ((C26179CWi) C28231Dh.A01(context, 132693)).A00(AbstractC93754aD.A0N(context), null, immutableList, nh02.A09.A0f, this.A0A);
                    A01(this).A0G(immutableList);
                }
                OYB oyb4 = this.A01;
                if (oyb4 != null) {
                    oyb4.onPermissionsGranted();
                }
                this.A02.D3e(true, true);
                A03();
            }
            A01(this).A08();
            synchronized (this) {
                this.A04 = true;
                A07();
            }
            this.A02.BSW(z);
        }
    }
}
