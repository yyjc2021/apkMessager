package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.avatar.AvatarImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8I7 */
/* loaded from: classes5.dex */
public final class C8I7 {
    public AbstractC1919993c A00;
    public LZK A01;
    public EffectItem A02;
    public C8I9 A03;
    public Integer A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public Function0 A0A;
    public final Context A0B;
    public final FbUserSession A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final Set A0Q;
    public final C0K4 A0R;
    public final C4GR A0S;

    public C8I7(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0C = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0B = contextA00;
        this.A0P = C273518x.A00(67689);
        this.A0L = AbstractC29061Hl.A02(fbUserSession, 66018);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 67108);
        this.A0F = AbstractC29061Hl.A02(fbUserSession, 66241);
        this.A0K = AbstractC29061Hl.A02(fbUserSession, 131788);
        this.A0J = AbstractC29061Hl.A02(fbUserSession, 65715);
        this.A0R = AnonymousClass016.A01(new C186548qD(this, 18));
        this.A0I = C273318u.A00(69391);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0O = C273318u.A01(contextA002, 66769);
        this.A0D = C273518x.A00(16424);
        this.A0G = AbstractC29061Hl.A02(fbUserSession, 66396);
        this.A0H = C273318u.A00(67328);
        this.A0N = C273318u.A00(68171);
        this.A0M = AbstractC29061Hl.A02(fbUserSession, 68128);
        this.A06 = true;
        this.A0S = new C4GR() { // from class: X.8I8
            @Override // p000X.C4GR
            public void C2W(Throwable th) {
                int i;
                if ((th instanceof C198619Zv) && ((i = ((C198619Zv) th).errorCode) == 0 || i == 100)) {
                    return;
                }
                C8I7.A04(this.A00, th);
            }

            @Override // p000X.C4GR
            public void C2a(EffectItem effectItem, boolean z) {
            }
        };
        this.A03 = C8I9.A05;
        this.A0Q = new CopyOnWriteArraySet();
        this.A04 = C0RG.A00;
    }

    public static final Integer A00(C8I7 c8i7) {
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c8i7.A0F);
        return C18O.A1Y(((C2WE) c0m4A0I.get()).A02, false) ? C0RG.A0C : !((C2WE) c0m4A0I.get()).A03 ? C0RG.A00 : ((C2WE) c0m4A0I.get()).A00 == null ? C0RG.A01 : C0RG.A0N;
    }

    private final void A01() {
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A0I);
        if (C123985sb.A00(this.A0C)) {
            if (C18N.A1X(C1CO.A09(c0m4A0I), 2342156910461919166L) && ((C40531pn) C273418w.A0D(this.A0J)).BYq()) {
                ((A2B) C273418w.A0D(this.A0G)).A03(null);
                return;
            }
            C273418w c273418w = this.A0G;
            if (((A2B) C273418w.A0D(c273418w)).A08 == null) {
                ((A2B) C273418w.A0D(c273418w)).A02();
            }
        }
    }

    public static void A02(EffectItem effectItem, C8I7 c8i7) {
        c8i7.A02 = effectItem;
        C273418w.A0G(c8i7.A0K);
        if (effectItem == null || !effectItem.A07()) {
            return;
        }
        C47934Mql.A00("Avatar Template ID", effectItem.A0Q);
        C47934Mql.A00("Creation Time", String.valueOf(effectItem.A05));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x005e A[LOOP:0: B:49:0x0058->B:51:0x005e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C8I9 c8i9, C8I7 c8i7, boolean z) {
        C8I9 c8i92;
        Iterator it;
        boolean z2;
        C8I9 c8i93 = C8I9.A04;
        if (c8i9 == c8i93 || c8i9 != c8i7.A03) {
            C8I9 c8i94 = c8i7.A03;
            C8I9 c8i95 = C8I9.A03;
            if (c8i9 != c8i95) {
                z2 = c8i9 != C8I9.A02;
                c8i7.A03 = c8i9;
                C78343kV.A03.A05("AvatarInRtcSharedStateImpl", "Transitioning State from %s to %s", c8i94, c8i9);
                if (c8i7.A0F()) {
                    ((MobileConfigUnsafeContext) C273418w.A09(c8i7.A0I)).Bfl(36595376222374663L);
                }
                c8i92 = c8i7.A03;
                if (c8i92 != C8I9.A02) {
                    A02(null, c8i7);
                    C175328Gg.A00((C175328Gg) C273418w.A0D(c8i7.A0M), false);
                    c8i7.A06 = true;
                } else if (c8i92 == c8i95) {
                    if (z) {
                        C175328Gg.A00((C175328Gg) C273418w.A0D(c8i7.A0M), true);
                    }
                } else if (c8i92 == c8i93) {
                    c8i7.A06 = z;
                }
                C8I9 c8i96 = c8i7.A03;
                it = c8i7.A0Q.iterator();
                while (it.hasNext()) {
                    ((AbstractC200789fr) it.next()).A00(c8i94, c8i96);
                }
            }
            c8i7.A09 = z2;
            c8i7.A03 = c8i9;
            C78343kV.A03.A05("AvatarInRtcSharedStateImpl", "Transitioning State from %s to %s", c8i94, c8i9);
            if (c8i7.A0F()) {
            }
            c8i92 = c8i7.A03;
            if (c8i92 != C8I9.A02) {
            }
            C8I9 c8i962 = c8i7.A03;
            it = c8i7.A0Q.iterator();
            while (it.hasNext()) {
            }
        }
    }

    public static final void A04(C8I7 c8i7, Throwable th) {
        int i;
        C21064A0u c21064A0u;
        FbUserSession fbUserSession;
        String str;
        for (AbstractC200789fr abstractC200789fr : c8i7.A0Q) {
            if (abstractC200789fr instanceof C9RH) {
                C9RH c9rh = (C9RH) abstractC200789fr;
                A5W a5w = c9rh.A01;
                AbstractC165627oS.A0f(a5w.A04).A0C(c9rh);
                A5W.A03(c9rh.A00, a5w, c9rh.A02, c9rh.A04, c9rh.A05, c9rh.A03);
            } else if (abstractC200789fr instanceof C9RG) {
                C9RG c9rg = (C9RG) abstractC200789fr;
                switch (c9rg.f691$t) {
                    case 2:
                        AbstractC165627oS.A0h(((C197389Rl) c9rg.A00).A0N).A0I(C8JC.A04);
                        break;
                    case 4:
                        AvatarImplementation avatarImplementation = (AvatarImplementation) c9rg.A00;
                        if (th instanceof C198619Zv) {
                            int i2 = ((C198619Zv) th).errorCode;
                            if (i2 == 100) {
                                break;
                            } else {
                                if (i2 == 0) {
                                    i = 2132023828;
                                    c21064A0u = (C21064A0u) C273418w.A0D(avatarImplementation.A02);
                                    fbUserSession = avatarImplementation.A01;
                                    C24750yX.A0G(fbUserSession, 0);
                                    str = "avatar_not_created_notification_did_show";
                                }
                                C21064A0u.A00(fbUserSession, c21064A0u, str, "");
                                AbstractC93754aD.A0I(avatarImplementation.A04).post(new ASG(avatarImplementation, i));
                                break;
                            }
                        }
                        i = 2132018978;
                        c21064A0u = (C21064A0u) C273418w.A0D(avatarImplementation.A02);
                        fbUserSession = avatarImplementation.A01;
                        C24750yX.A0G(fbUserSession, 0);
                        str = "avatar_loading_error_notification_did_show";
                        C21064A0u.A00(fbUserSession, c21064A0u, str, "");
                        AbstractC93754aD.A0I(avatarImplementation.A04).post(new ASG(avatarImplementation, i));
                }
            }
        }
    }

    public static boolean A05(C273418w c273418w) {
        return ((C8I7) c273418w.A00.get()).A0F();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BTC A06() {
        boolean z;
        Integer num;
        C206759rJ c206759rJ = (C206759rJ) C273418w.A0D(this.A0H);
        FbUserSession fbUserSession = this.A0C;
        C0M4 c0m4 = c206759rJ.A01.A00;
        C8BV c8bv = (C8BV) c0m4.get();
        Integer num2 = C0RG.A01;
        boolean z2 = true;
        if (c8bv.A01(fbUserSession, num2)) {
            z = true;
            if (!((C123985sb) C273418w.A0D(c206759rJ.A00)).A03(fbUserSession)) {
                z = false;
                if (((C8BV) c0m4.get()).A01(fbUserSession, num2)) {
                    num = C18N.A1V(C1DO.A0A, C273418w.A09(c206759rJ.A00), 36313901244948393L) ? 2132019021 : null;
                }
                z2 = false;
            }
        }
        return new BTC(num, 1, z, z2);
    }

    public void A07() {
        this.A08 = true;
        C8I9 c8i9 = this.A03;
        C8I9 c8i92 = C8I9.A02;
        if (c8i9 == c8i92) {
            ((C8IB) this.A0R.getValue()).A06();
            return;
        }
        C21064A0u.A00(this.A0C, (C21064A0u) C273418w.A0D(this.A0O), "disable_avatar_mode_did_tap", "video_toggle");
        A03(c8i92, this, true);
    }

    public void A08() {
        C200229dk c200229dk;
        if (this.A03 == C8I9.A05) {
            C123985sb c123985sb = (C123985sb) C273418w.A0D(this.A0I);
            FbUserSession fbUserSession = this.A0C;
            if (c123985sb.A03(fbUserSession) && ((C8BV) C273418w.A0D(this.A0N)).A01(fbUserSession, C0RG.A01)) {
                if (this.A01 == null) {
                    this.A01 = new AnonymousClass948(this, 1);
                    ((AbstractC36448HTg) C273418w.A0D(this.A0P)).A09(this.A01);
                }
                if (this.A00 == null) {
                    C191398zc c191398zc = new C191398zc(this, 4);
                    AbstractC165627oS.A0O(this.A0L).A09(c191398zc);
                    this.A00 = c191398zc;
                }
                C208739vv c208739vv = new C208739vv(this);
                A2B a2b = (A2B) C273418w.A0D(this.A0G);
                a2b.A0A = c208739vv;
                a2b.A01 = (C8HY) C1C7.A05(fbUserSession, 67687);
                a2b.A02 = (C8HU) C1C7.A05(fbUserSession, 66018);
                a2b.A0B = (C8I7) C1C7.A05(fbUserSession, 66475);
                a2b.A09 = (C200229dk) C1C7.A05(fbUserSession, 66910);
                C273418w.A0G(a2b.A03);
                if (C123985sb.A00(fbUserSession) && (c200229dk = a2b.A09) != null) {
                    c200229dk.A01 = new C207019rt(fbUserSession, a2b);
                }
                C8HU c8hu = a2b.A02;
                if (c8hu != null) {
                    c8hu.A09(new C191398zc(a2b, 3));
                }
                C8I7 c8i7 = a2b.A0B;
                if (c8i7 != null) {
                    c8i7.A0B(new C90S(a2b, 2));
                }
                C8IB c8ib = (C8IB) this.A0R.getValue();
                c8ib.A01 = new C206019pw(this);
                C8I7 c8i7A00 = C8IB.A00(c8ib);
                c8i7A00.A0B(new C9RF(c8ib, c8i7A00));
                ((C40531pn) C273418w.A0D(c8ib.A09)).A7U(new C191408zd(c8ib, 6));
                ((C2WE) C273418w.A0D(this.A0F)).A01 = new C208729vu(this);
                ((C175328Gg) C273418w.A0D(this.A0M)).A01(new AD3(this));
                this.A08 = ((C40531pn) C273418w.A0D(this.A0J)).BYq();
                A03(C8I9.A02, this, true);
            }
        }
    }

    public void A09(EffectItem effectItem, Boolean bool, boolean z) {
        C24750yX.A0G(effectItem, 0);
        C8I9 c8i9 = this.A03;
        C8I9 c8i92 = C8I9.A02;
        if (c8i9 == c8i92) {
            this.A08 = bool != null ? bool.booleanValue() : ((C40531pn) C273418w.A0D(this.A0J)).BYq();
        }
        C8I9 c8i93 = this.A03;
        int iOrdinal = c8i93.ordinal();
        if (iOrdinal != 1 && iOrdinal != 3 && iOrdinal != 2) {
            if (iOrdinal != 0) {
                throw C18N.A16();
            }
            return;
        }
        if (c8i93 == c8i92) {
            A01();
        }
        A02(effectItem, this);
        this.A06 = z;
        A03(C8I9.A04, this, z);
    }

    public void A0A(C207029ru c207029ru, Boolean bool, boolean z) {
        C24750yX.A0G(c207029ru, 0);
        C8I9 c8i9 = this.A03;
        if (c8i9 != C8I9.A05) {
            C8I9 c8i92 = C8I9.A02;
            if (c8i9 != c8i92) {
                C273418w.A0C(((C201669ha) C273418w.A0D(this.A0E)).A00).markerEnd(579669752, (short) 4);
                A03(c8i92, this, z);
                return;
            }
            Integer numA00 = A00(this);
            this.A04 = numA00;
            if (numA00 != C0RG.A00) {
                this.A08 = bool != null ? bool.booleanValue() : ((C40531pn) C273418w.A0D(this.A0J)).BYq();
                A01();
                ((C201669ha) C273418w.A0D(this.A0E)).A00(c207029ru, true);
                A03(C8I9.A04, this, z);
            }
        }
    }

    public void A0B(AbstractC200789fr abstractC200789fr) {
        C24750yX.A0G(abstractC200789fr, 0);
        if (((C123985sb) this.A0I.A00.get()).A03(this.A0C)) {
            Set set = this.A0Q;
            set.add(abstractC200789fr);
            if (set.size() == 1) {
                this.A05 = false;
                A08();
                C80113nm c80113nmA00 = AbstractC79973nY.A00();
                this.A0A = c80113nmA00 != null ? c80113nmA00.A01(new C22819AsD(this, 27), true) : null;
            }
        }
    }

    public void A0C(AbstractC200789fr abstractC200789fr) {
        C24750yX.A0G(abstractC200789fr, 0);
        if (((C123985sb) C273418w.A0D(this.A0I)).A03(this.A0C)) {
            Set set = this.A0Q;
            set.remove(abstractC200789fr);
            if (set.isEmpty()) {
                Function0 function0 = this.A0A;
                if (function0 != null) {
                    function0.invoke();
                }
                this.A0A = null;
            }
        }
    }

    public final void A0D(Throwable th) {
        String string;
        C78353kW c78353kW = C78343kV.A03;
        C8I9 c8i9 = this.A03;
        if (th == null || (string = th.toString()) == null) {
            string = StrictModeDI.empty;
        }
        c78353kW.A05("AvatarInRtcSharedStateImpl", "Turning on failure: %s / %s", c8i9, string);
        if (this.A03 == C8I9.A04) {
            EffectItem effectItem = this.A02;
            C21064A0u c21064A0u = (C21064A0u) C273418w.A0D(this.A0O);
            if (effectItem != null) {
                C21064A0u.A01(this.A0C, c21064A0u, "avatar_effect_did_fail_to_apply", "", ((BaseItem) effectItem).A09, effectItem.A0W);
            } else {
                C21064A0u.A00(this.A0C, c21064A0u, "avatar_effect_did_fail_to_apply", "");
            }
            A03(C8I9.A02, this, true);
            ((C40531pn) C273418w.A0D(this.A0J)).A07(C0RG.A01);
            A04(this, th);
        }
    }

    public void A0E(boolean z) {
        C0M4 c0m4 = this.A0F.A00;
        if (((C2WE) c0m4.get()).A03 || AbstractC165607oQ.A1b(((C2WE) c0m4.get()).A0C)) {
            return;
        }
        ((C2WE) c0m4.get()).A02(z ? null : this.A0S);
    }

    public boolean A0F() {
        C8I9 c8i9 = this.A03;
        return c8i9 == C8I9.A04 || c8i9 == C8I9.A03;
    }

    public boolean A0G() {
        if (!A0F()) {
            return false;
        }
        C273418w.A0G(this.A0I);
        return C123985sb.A01(this.A0C);
    }
}
