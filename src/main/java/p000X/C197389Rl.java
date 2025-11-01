package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Vibrator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Optional;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Rl */
/* loaded from: classes5.dex */
public final class C197389Rl extends AbstractC191338zW {
    public int A00;
    public Context A01;
    public Vibrator A02;
    public FbUserSession A03;
    public C193749Cl A04;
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
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public C273418w A0L;
    public C273418w A0M;
    public C273418w A0N;
    public C273418w A0O;
    public C273418w A0P;
    public C273418w A0Q;
    public C273418w A0R;
    public C273418w A0S;
    public C273418w A0T;
    public C273418w A0U;
    public C273418w A0V;
    public C4BO A0W;
    public C9RA A0X;
    public C9RE A0Y;
    public C9RG A0Z;
    public C9RI A0a;
    public C9RJ A0b;
    public C206059q0 A0c;
    public C9RL A0d;
    public AbstractC200829fv A0e;
    public C1917191o A0f;
    public Runnable A0g;
    public Set A0h;
    public C0K4 A0i;
    public Function0 A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;

    private final int A00(int i) {
        Context context;
        Resources resources;
        InterfaceC22319Ajg interfaceC22319Ajg = (InterfaceC22319Ajg) Optional.fromNullable(((C8r3) this).A00).orNull();
        if (interfaceC22319Ajg == null || (context = interfaceC22319Ajg.getContext()) == null || (resources = context.getResources()) == null) {
            return 0;
        }
        return resources.getDimensionPixelSize(i);
    }

    public static final String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "avatar";
            case 1:
                return "avatar_thumbnail";
            case 2:
                return "effects";
            case 3:
                return "avatar_backgrounds";
            case 4:
                return "filters";
            case 5:
                return "touch_up";
            default:
                throw C18N.A16();
        }
    }

    public static final void A02(EffectItem effectItem, C197389Rl c197389Rl) {
        Context context;
        InterfaceC22319Ajg interfaceC22319Ajg = (InterfaceC22319Ajg) Optional.fromNullable(((C8r3) c197389Rl).A00).orNull();
        if (interfaceC22319Ajg == null || (context = interfaceC22319Ajg.getContext()) == null) {
            return;
        }
        ((C8HY) C273418w.A0D(c197389Rl.A0I)).A01(context, new A26(C186998qy.A00(effectItem)));
    }

    @NeverInline
    public static void A03(C197389Rl c197389Rl) {
        A05(c197389Rl, Boolean.valueOf(A08(c197389Rl)));
    }

    public static final void A04(C197389Rl c197389Rl) {
        Context context;
        C21064A0u c21064A0u = (C21064A0u) C273418w.A0D(c197389Rl.A0A);
        FbUserSession fbUserSession = c197389Rl.A03;
        boolean z = !AbstractC165627oS.A0f(c197389Rl.A0D).A0F();
        C24750yX.A0G(fbUserSession, 0);
        C21064A0u.A00(fbUserSession, c21064A0u, z ? ECE.A00(490) : "disable_avatar_mode_did_tap", "sidebar");
        C207029ru c207029ru = new C207029ru("sidebar", true);
        boolean zA0F = AbstractC165627oS.A0f(c197389Rl.A0D).A0F();
        C8I7 c8i7A0f = AbstractC165627oS.A0f(c197389Rl.A0D);
        if (zA0F) {
            c8i7A0f.A0A(c207029ru, null, true);
        } else {
            Integer numA00 = C8I7.A00(c8i7A0f);
            c8i7A0f.A04 = numA00;
            boolean zA1X = AbstractC93744aC.A1X(numA00, C0RG.A0N);
            InterfaceC22319Ajg interfaceC22319Ajg = (InterfaceC22319Ajg) Optional.fromNullable(((C8r3) c197389Rl).A00).orNull();
            if (interfaceC22319Ajg != null && (context = interfaceC22319Ajg.getContext()) != null) {
                ((A5W) C273418w.A0D(c197389Rl.A0C)).A04(context, c207029ru, null, zA1X, true, true, false);
            }
        }
        C201169gb c201169gb = (C201169gb) C273418w.A0D(c197389Rl.A0F);
        boolean zA1U = C18O.A1U(((C4FH) C273418w.A0D(c201169gb.A04)).AdJ(C1q6.CONNECTED).size(), 2);
        if (c201169gb.A00() && zA1U) {
            C21064A0u c21064A0u2 = (C21064A0u) C273418w.A0D(c201169gb.A03);
            FbUserSession fbUserSession2 = c201169gb.A00;
            AbstractC93764aE.A13(fbUserSession2, "avatar_in_call_nux_new_badge_button_tap", "avatar_in_call_nux_new_badge");
            C21064A0u.A00(fbUserSession2, c21064A0u2, "avatar_in_call_nux_new_badge_button_tap", "avatar_in_call_nux_new_badge");
        }
        c201169gb.A05 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x006a A[PHI: r8
      0x006a: PHI (r8v5 boolean) = (r8v0 boolean), (r8v0 boolean), (r8v6 boolean) binds: [B:113:0x0036, B:117:0x0068, B:111:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x007f A[PHI: r8 r13 r14
      0x007f: PHI (r8v4 boolean) = (r8v1 boolean), (r8v5 boolean) binds: [B:123:0x007d, B:121:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x007f: PHI (r13v3 boolean) = (r13v0 boolean), (r13v4 boolean) binds: [B:123:0x007d, B:121:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x007f: PHI (r14v4 boolean) = (r14v1 boolean), (r14v5 boolean) binds: [B:123:0x007d, B:121:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x008e A[PHI: r8 r13 r14
      0x008e: PHI (r8v3 boolean) = (r8v1 boolean), (r8v4 boolean) binds: [B:123:0x007d, B:125:0x008c] A[DONT_GENERATE, DONT_INLINE]
      0x008e: PHI (r13v2 boolean) = (r13v0 boolean), (r13v3 boolean) binds: [B:123:0x007d, B:125:0x008c] A[DONT_GENERATE, DONT_INLINE]
      0x008e: PHI (r14v3 boolean) = (r14v1 boolean), (r14v4 boolean) binds: [B:123:0x007d, B:125:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x036a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(C197389Rl c197389Rl, Boolean bool) {
        boolean zBooleanValue;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C208269ug c208269ug;
        float f;
        C273418w.A0G(((C175548Hi) C273418w.A0D(c197389Rl.A0Q)).A01);
        boolean zA0C = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            ADY ady = (ADY) Optional.fromNullable(((C8r3) c197389Rl).A01).orNull();
            if (ady != null) {
                zBooleanValue = ady.A0L;
                if (Boolean.valueOf(zBooleanValue) == null) {
                    zBooleanValue = false;
                }
            }
        }
        boolean zA0F = AbstractC165627oS.A0f(c197389Rl.A0D).A0F();
        boolean z5 = AbstractC165627oS.A0f(c197389Rl.A0D).A06().A00;
        if (zBooleanValue && z5) {
            z = true;
            if (zA0F) {
            }
        } else {
            z = false;
            if (zA0F) {
                C273418w.A0G(c197389Rl.A09);
                FbUserSession fbUserSession = c197389Rl.A03;
                if (C123985sb.A01(fbUserSession)) {
                    long size = ((C175608Hp) C273418w.A0D(c197389Rl.A0M)).A0D.size();
                    AbstractC165617oR.A19(c197389Rl.A09, fbUserSession, 0);
                    if (size >= C18N.A0B(C1CO.A08(), 36595376224733962L)) {
                        z2 = true;
                        if (!zA0F) {
                            z3 = true;
                            if (((C177158Rg) C273418w.A0D(c197389Rl.A0J)).A07()) {
                                z4 = ((C177158Rg) C273418w.A0D(c197389Rl.A0J)).A09();
                            }
                        }
                    }
                    z3 = false;
                    if (zA0F) {
                    }
                }
                z2 = false;
                z3 = false;
                if (zA0F) {
                }
            }
        }
        EffectItem effectItem = AbstractC165627oS.A0f(c197389Rl.A0D).A02;
        Uri uri = effectItem != null ? effectItem.A0C : null;
        EffectItem effectItem2 = ((C2WE) C273418w.A0D(AbstractC165627oS.A0f(c197389Rl.A0D).A0F)).A00;
        Uri uri2 = effectItem2 != null ? effectItem2.A09 : null;
        if (zA0F) {
            C273418w.A0G(c197389Rl.A09);
            if (C123985sb.A01(c197389Rl.A03) && AbstractC165627oS.A0O(c197389Rl.A0L).A0D()) {
                zA0C = true;
            }
        } else {
            zA0C = AbstractC165627oS.A0O(c197389Rl.A0L).A0C();
        }
        boolean z6 = ((A2B) C273418w.A0D(AbstractC165627oS.A0f(c197389Rl.A0D).A0G)).A0G;
        boolean zA0D = AbstractC165627oS.A0O(c197389Rl.A0L).A0D();
        boolean zA0E = AbstractC165627oS.A0O(c197389Rl.A0L).A0E();
        Integer num = zA0F ? ((AbstractC21063A0r) C273418w.A0D(c197389Rl.A0E)).A01 : null;
        boolean zA07 = c197389Rl.A07();
        AbstractC165627oS.A0h(c197389Rl.A0N).A09 = zA07;
        boolean zA00 = ((C201169gb) C273418w.A0D(c197389Rl.A0F)).A00();
        if (C8r3.A0T(c197389Rl)) {
            ADY ady2 = (ADY) C8r3.A0O(c197389Rl);
            c208269ug = new C208269ug();
            C2N6.A06(ady2);
            c208269ug.A05 = ady2.A05;
            c208269ug.A06 = ady2.A06;
            c208269ug.A07 = ady2.A07;
            c208269ug.A01 = ady2.A01;
            c208269ug.A02 = ady2.A02;
            c208269ug.A08 = ady2.A08;
            c208269ug.A03 = ady2.A03;
            c208269ug.A09 = ady2.A09;
            c208269ug.A0A = ady2.A0A;
            c208269ug.A0B = ady2.A0B;
            c208269ug.A0C = ady2.A0C;
            c208269ug.A0D = ady2.A0D;
            c208269ug.A0E = ady2.A0E;
            c208269ug.A0F = ady2.A0F;
            c208269ug.A0G = ady2.A0G;
            c208269ug.A0H = ady2.A0H;
            c208269ug.A0I = ady2.A0I;
            c208269ug.A0J = ady2.A0J;
            c208269ug.A0K = ady2.A0K;
            c208269ug.A0L = ady2.A0L;
            c208269ug.A0M = ady2.A0M;
            c208269ug.A0N = ady2.A0N;
            c208269ug.A0O = ady2.A0O;
            c208269ug.A04 = ady2.A04;
            c208269ug.A00 = ady2.A00;
        } else {
            c208269ug = new C208269ug();
        }
        c208269ug.A08 = true;
        c208269ug.A0N = zA07;
        c208269ug.A0L = zBooleanValue;
        c208269ug.A0G = z5;
        c208269ug.A0I = z;
        c208269ug.A0J = z2;
        c208269ug.A0F = zA0F;
        c208269ug.A0H = zA0F;
        c208269ug.A0K = z3;
        c208269ug.A0O = z4;
        c208269ug.A06 = uri;
        c208269ug.A09 = zA0F;
        c208269ug.A0B = zA0C;
        c208269ug.A0A = z6;
        c208269ug.A0C = zA0D;
        c208269ug.A0D = zA0E;
        int i = 8388627;
        if (c197389Rl.A06()) {
            if (AbstractC165637oT.A0a(c197389Rl.A0R).A07 < 2) {
                C273418w.A0G(c197389Rl.A0P);
            }
            i = 49;
        }
        c208269ug.A03 = i;
        int i2 = 8388627;
        if (c197389Rl.A06()) {
            if (AbstractC165637oT.A0a(c197389Rl.A0R).A07 < 2) {
                C273418w.A0G(c197389Rl.A0P);
            }
            i2 = 49;
        }
        c208269ug.A0E = AnonymousClass001.A1P(i2, 8388627);
        c208269ug.A04 = c197389Rl.A06() ? 0 : c197389Rl.A00(C01882._name_removed__res_0x7f19001b);
        c208269ug.A02 = c197389Rl.A06() ? 0 : c197389Rl.A00(2132344837);
        c208269ug.A01 = c197389Rl.A06() ? c197389Rl.A00(C01882._name_removed__res_0x7f190004) : 0;
        c208269ug.A07 = num;
        c208269ug.A0M = zA00;
        c208269ug.A05 = uri2;
        if (zA07) {
            if (c197389Rl.A06()) {
                f = 0.0f;
            } else {
                Rect rect = AbstractC165617oR.A0N(c197389Rl.A05).A06;
                f = (-(rect.top - rect.bottom)) / 2.0f;
            }
            c208269ug.A00 = f;
        }
        ADY ady3 = new ADY();
        ady3.A05 = c208269ug.A05;
        ady3.A06 = c208269ug.A06;
        ady3.A07 = c208269ug.A07;
        ady3.A01 = c208269ug.A01;
        ady3.A02 = c208269ug.A02;
        ady3.A08 = c208269ug.A08;
        ady3.A03 = c208269ug.A03;
        ady3.A09 = c208269ug.A09;
        ady3.A0A = c208269ug.A0A;
        ady3.A0B = c208269ug.A0B;
        ady3.A0C = c208269ug.A0C;
        ady3.A0D = c208269ug.A0D;
        ady3.A0E = c208269ug.A0E;
        ady3.A0F = c208269ug.A0F;
        ady3.A0G = c208269ug.A0G;
        ady3.A0H = c208269ug.A0H;
        ady3.A0I = c208269ug.A0I;
        ady3.A0J = c208269ug.A0J;
        ady3.A0K = c208269ug.A0K;
        ady3.A0L = c208269ug.A0L;
        ady3.A0M = c208269ug.A0M;
        ady3.A0N = c208269ug.A0N;
        ady3.A0O = c208269ug.A0O;
        ady3.A04 = c208269ug.A04;
        ady3.A00 = c208269ug.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c197389Rl.A0a(ady3);
        C273418w.A0G(c197389Rl.A0U);
        if (C18N.A1X(C1CO.A0A(c197389Rl.A03), 36316632842382622L)) {
            return;
        }
        Handler handlerA0I = AbstractC93754aD.A0I(c197389Rl.A0V);
        Runnable runnable = c197389Rl.A0g;
        handlerA0I.removeCallbacks(runnable);
        if (zBooleanValue) {
            AbstractC93754aD.A0I(c197389Rl.A0V).postDelayed(runnable, 3000L);
            if (c197389Rl.A0n || !((C201169gb) C273418w.A0D(c197389Rl.A0F)).A00()) {
                return;
            }
            C1928898c c1928898c = (C1928898c) C273418w.A0D(c197389Rl.A0B);
            C28061Ce c28061Ce = C1928898c.A0B;
            C1928898c.A02(c1928898c, c28061Ce, C1928898c.A00(c1928898c, c28061Ce) + 1);
            if (C1928898c.A00(c1928898c, c28061Ce) <= 3) {
                C21064A0u c21064A0u = (C21064A0u) C273418w.A0D(c1928898c.A04);
                FbUserSession fbUserSession2 = c1928898c.A00;
                AbstractC93764aE.A13(fbUserSession2, "avatar_in_call_nux_new_badge_impression", "avatar_in_call_nux_new_badge");
                C21064A0u.A00(fbUserSession2, c21064A0u, "avatar_in_call_nux_new_badge_impression", "avatar_in_call_nux_new_badge");
            }
            c197389Rl.A0n = true;
        }
    }

    private final boolean A06() {
        return ((C8GR) AbstractC165627oS.A0d(this.A06)).A02 == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A07() {
        boolean z;
        C273418w.A0G(this.A0O);
        if (!C18N.A1X(C1CO.A0A(this.A03), 36325222776854729L) || AbstractC165627oS.A0k(this.A0R).D8x() || AbstractC165637oT.A0a(this.A0R).A07 < 2) {
            z = false;
        } else {
            z = true;
            if (this.A0l) {
            }
        }
        return (!AbstractC165627oS.A0h(this.A0N).A0O() || AbstractC165617oR.A0N(this.A05).A07 != C0RG.A00 || AbstractC165627oS.A0h(this.A0N).A0P() || !AbstractC165637oT.A1Y(this.A0G) || AbstractC185248nT.A01(((AbstractC191338zW) this).A00) || AbstractC165627oS.A0g(this.A0H).A08 || z) ? false : true;
    }

    public static final boolean A08(C197389Rl c197389Rl) {
        return c197389Rl.A07() && AbstractC165637oT.A0a(c197389Rl.A0R).A07 >= 2 && !c197389Rl.A06();
    }

    public void A0d(Integer num) {
        C8JB c8jbA0h;
        C8JC c8jc;
        C24750yX.A0G(num, 0);
        Vibrator vibrator = this.A02;
        if (vibrator == null) {
            C24750yX.A0O("vibrator");
            throw C0RU.createAndThrow();
        }
        AbstractC185038n3.A00(vibrator, -1, 10L);
        AbstractC165627oS.A0d(this.A06).BpI();
        if (num != C0RG.A0j || !AbstractC165627oS.A0O(this.A0L).A0E()) {
            String strA01 = A01(num);
            C191188zH c191188zH = (C191188zH) AbstractC165627oS.A0m(this.A0T);
            if (!C191188zH.A04(c191188zH)) {
                AbstractC165637oT.A0n().A04(c191188zH.A01, "effects_entry_point_tap", strA01);
            }
        }
        switch (num.intValue()) {
            case 0:
                FbUserSession fbUserSession = this.A03;
                ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36320635751842420L);
                if (this.A0m && !this.A0k) {
                    this.A0k = true;
                    C21064A0u c21064A0u = (C21064A0u) C273418w.A0D(this.A0A);
                    AbstractC93764aE.A13(fbUserSession, "avatar_in_call_upsell_avatar_button_tap", "avatar_in_call_upsell_promo");
                    C21064A0u.A00(fbUserSession, c21064A0u, "avatar_in_call_upsell_avatar_button_tap", "avatar_in_call_upsell_promo");
                }
                InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                C1928898c c1928898c = (C1928898c) C273418w.A0D(this.A0B);
                long jNow = interfaceC17960lNA0P.now();
                C48c c48cA0A = C273418w.A0A(c1928898c.A03);
                c48cA0A.CkB(AbstractC103204s7.A0i, jNow);
                c48cA0A.commit();
                if (!AbstractC165637oT.A0m(this.A0G).A0N && !AbstractC165627oS.A0f(this.A0D).A0F()) {
                    AbstractC165617oR.A19(this.A09, fbUserSession, 0);
                    if (C18N.A1X(C1CO.A08(), 36313901248683967L)) {
                        C1928898c c1928898c2 = (C1928898c) C273418w.A0D(this.A0B);
                        C28061Ce c28061Ce = C1928898c.A09;
                        if (!C273418w.A0B(c1928898c2.A03).Ac7(C28061Ce.A01.A03(c28061Ce, ((FbUserSessionImpl) c1928898c2.A00).A00), false)) {
                            C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(this.A07)).A04(this.A01);
                            c23061AwOA04.A0M(2132035148);
                            c23061AwOA04.A05(2132035147);
                            c23061AwOA04.A0D(new A6b(this, 1), 2132035146);
                            c23061AwOA04.A0B(null, 2132035145);
                            c23061AwOA04.A0K(true);
                            c23061AwOA04.A03();
                            C1928898c.A01((C1928898c) C273418w.A0D(this.A0B), c28061Ce);
                            return;
                        }
                    }
                }
                A04(this);
                return;
            case 1:
                c8jbA0h = AbstractC165627oS.A0h(this.A0N);
                c8jc = C8JC.A04;
                break;
            case 2:
                InterfaceC22260Aig interfaceC22260AigA00 = C8QT.A00(((C199389bP) C273418w.A0D(this.A0K)).A00);
                if (interfaceC22260AigA00 != null) {
                    interfaceC22260AigA00.Ci4();
                }
                c8jbA0h = AbstractC165627oS.A0h(this.A0N);
                c8jc = C8JC.A06;
                break;
            case 3:
                c8jbA0h = AbstractC165627oS.A0h(this.A0N);
                c8jc = C8JC.A02;
                break;
            case 4:
                InterfaceC22260Aig interfaceC22260AigA002 = C8QT.A00(((C199389bP) C273418w.A0D(this.A0K)).A00);
                if (interfaceC22260AigA002 != null) {
                    interfaceC22260AigA002.Ci5();
                }
                AbstractC165627oS.A0h(this.A0N).A0H();
                return;
            default:
                A02(AbstractC165627oS.A0O(this.A0L).A0E() ? C92Q.A05.A01() : (EffectItem) AbstractC12100Xa.A0V(AbstractC165627oS.A0O(this.A0L).A07(C8I3.TOUCH_UP)), this);
                return;
        }
        c8jbA0h.A0I(c8jc);
    }
}
