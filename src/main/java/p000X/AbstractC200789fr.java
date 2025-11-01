package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.9fr */
/* loaded from: classes5.dex */
public abstract class AbstractC200789fr {
    public void A00(C8I9 c8i9, C8I9 c8i92) {
        boolean zValueOf;
        if (this instanceof C9RG) {
            C9RG c9rg = (C9RG) this;
            switch (c9rg.f691$t) {
                case 0:
                    ((F3F) c9rg.A00).A0d(null, null);
                    break;
                case 1:
                    boolean zA0Q = C24750yX.A0Q(0, c8i9, c8i92);
                    C9RT c9rt = (C9RT) c9rg.A00;
                    if (AbstractC165627oS.A0f(c9rt.A03).A06().A00) {
                        C8I9 c8i93 = C8I9.A02;
                        if (c8i92 != c8i93) {
                            zValueOf = c8i9 == c8i93 ? Boolean.valueOf(zA0Q) : false;
                        }
                        BTN btn = new BTN(16, zValueOf, zA0Q);
                        C9I2 c9i2 = c9rt.A00;
                        C9I2.A00(c9i2.A00, btn, c9rt, c9i2.A02, c9i2.A03);
                        break;
                    }
                    break;
                case 2:
                    C197389Rl.A03((C197389Rl) c9rg.A00);
                    break;
                case 3:
                    ((C8KY) c9rg.A00).A0d(null);
                    break;
            }
            return;
        }
        if (this instanceof C90S) {
            C90S c90s = (C90S) this;
            switch (c90s.f611$t) {
                case 0:
                    C8Cs c8Cs = (C8Cs) c90s.A00;
                    C8Cs.A01(c8Cs, c8i92, ((C49W) c8Cs.A06.get()).BYq());
                    break;
                case 1:
                    C176178Kg.A01((C176178Kg) c90s.A00);
                    break;
                default:
                    C24750yX.A0G(c8i92, 1);
                    if (c8i92 == C8I9.A02) {
                        A2B a2b = (A2B) c90s.A00;
                        if (a2b.A08 != null) {
                            a2b.A03(null);
                            break;
                        }
                    }
                    if (c8i92 == C8I9.A04 || c8i92 == C8I9.A03) {
                        A2B a2b2 = (A2B) c90s.A00;
                        if (!a2b2.A0F) {
                            a2b2.A0F = true;
                            C273418w.A0E(a2b2.A05).execute(new RunnableC21517APt(a2b2));
                            break;
                        }
                    }
                    break;
            }
            return;
        }
        if (this instanceof C9RF) {
            C9RF c9rf = (C9RF) this;
            boolean zA0V = C24750yX.A0V(c8i9, c8i92);
            C78343kV.A03.A05("AvatarInRtcController", "State (%s) => (%s)", c8i9, c8i92);
            if (c8i92 == C8I9.A02 && c8i9 != C8I9.A05) {
                c9rf.A00.A06();
                return;
            }
            if (c8i92 != C8I9.A04) {
                if (c8i92 == C8I9.A03) {
                    EffectItem effectItem = c9rf.A01.A02;
                    if (effectItem == null || effectItem.A0x != zA0V) {
                        C8IB.A05(c9rf.A00);
                        return;
                    }
                    return;
                }
                return;
            }
            C8IB c8ib = c9rf.A00;
            FbUserSession fbUserSession = c8ib.A04;
            C2WE c2we = (C2WE) AbstractC29061Hl.A04(c8ib.A03, fbUserSession, 66241);
            C4GR c4gr = c8ib.A0F;
            c2we.A01(c4gr);
            EffectItem effectItem2 = c2we.A00;
            EffectItem effectItem3 = C8IB.A00(c8ib).A02;
            if (effectItem3 != null) {
                C8IB.A04(effectItem3, c8ib);
            } else if (effectItem2 == null) {
                c2we.A02(c4gr);
            } else {
                ((C201669ha) AbstractC29061Hl.A06(fbUserSession, 67108)).A01("cache");
                C8IB.A04(effectItem2, c8ib);
            }
        }
    }
}
