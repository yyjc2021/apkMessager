package p000X;

import android.view.Surface;
import redex.C$StoreFenceHelper;

/* renamed from: X.OjR */
/* loaded from: classes10.dex */
public final class C51064OjR {
    public final /* synthetic */ C51063OjQ A00;

    public C51064OjR(C51063OjQ c51063OjQ) {
        this.A00 = c51063OjQ;
    }

    public void A00() {
        C51063OjQ c51063OjQ = this.A00;
        C51073Oja c51073Oja = c51063OjQ.A06;
        if (!c51063OjQ.A0w) {
            c51063OjQ.A0w = true;
        }
        if (c51073Oja != null) {
            C51073Oja.A06(c51073Oja, c51073Oja.A0f);
        }
        if (c51063OjQ.A05.A21) {
            c51063OjQ.A0R.CYh();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0086 A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #0 {all -> 0x0098, blocks: (B:48:0x0008, B:50:0x000f, B:51:0x001a, B:53:0x002a, B:55:0x002e, B:58:0x0034, B:59:0x0041, B:60:0x0043, B:63:0x0049, B:65:0x005a, B:84:0x0090, B:85:0x0097, B:66:0x005d, B:71:0x0066, B:72:0x006a, B:73:0x0072, B:75:0x007a, B:77:0x007e, B:79:0x0082, B:81:0x0086), top: B:89:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(Surface surface, boolean z) {
        C51073Oja c51073Oja;
        C118835ih c118835ih;
        C02M.A05("FbHeroPlayer.onSurfaceAvailable", -368352485);
        try {
            C51063OjQ c51063OjQ = this.A00;
            boolean z2 = c51063OjQ.A0B;
            if (z2) {
                C51063OjQ.A08(c51063OjQ, String.valueOf(surface));
            }
            RunnableC51082Ojj runnableC51082Ojj = new RunnableC51082Ojj(c51063OjQ);
            C1CI c1ci = c51063OjQ.A0O;
            C24750yX.A0G(c1ci, 1);
            c1ci.A04(runnableC51082Ojj);
            if (z && c51063OjQ.A0t != null && c51063OjQ.A0t == surface) {
                if (z2) {
                    C51063OjQ.A08(c51063OjQ, String.valueOf(c51063OjQ.A0t));
                }
                c51063OjQ.A0t = null;
            }
            if (!c51063OjQ.A0C) {
                c51073Oja = c51063OjQ.A06;
                if (c51073Oja != null) {
                }
                c51063OjQ.A0s = surface;
                if (C51063OjQ.A09(c51063OjQ)) {
                    c118835ih = c51063OjQ.A08;
                    if (c118835ih != null) {
                    }
                }
                C02M.A00(-1416923421);
                return;
            }
            C51063OjQ.A06(c51063OjQ, "Blackscreen onSurfaceAvailable invoking HeroPlayer.setSurface Surface %s", AbstractC18990nK.A00(surface));
            C118835ih c118835ih2 = c51063OjQ.A08;
            if (c118835ih2 != null) {
                c118835ih2.A0O(surface);
                c51073Oja = c51063OjQ.A06;
                if (c51073Oja != null) {
                    C51073Oja.A06(c51073Oja, new RunnableC51083Ojk(c51073Oja, surface != null ? surface.hashCode() : -1));
                }
                c51063OjQ.A0s = surface;
                if (C51063OjQ.A09(c51063OjQ) && c51063OjQ.A0s != null && c51063OjQ.A0v) {
                    c118835ih = c51063OjQ.A08;
                    if (c118835ih != null) {
                        c118835ih.A0J();
                    }
                }
                C02M.A00(-1416923421);
                return;
            }
            C24750yX.A0O("heroPlayer");
            throw C0RU.createAndThrow();
        } catch (Throwable th) {
            C02M.A00(446614043);
            throw th;
        }
    }

    public void A02(InterfaceC55704Rn5 interfaceC55704Rn5, String str) {
        int iHashCode;
        C24750yX.A0G(interfaceC55704Rn5, 0);
        C02M.A05("VideoSurfaceListener.onSurfaceUnavailable", -1055055210);
        try {
            C51063OjQ c51063OjQ = this.A00;
            if (c51063OjQ.A0B) {
                C51063OjQ.A08(c51063OjQ, new Object[0]);
            }
            c51063OjQ.A0w = false;
            RunnableC54783RNb runnableC54783RNb = new RunnableC54783RNb(c51063OjQ);
            C1CI c1ci = c51063OjQ.A0O;
            C24750yX.A0G(c1ci, 1);
            c1ci.A04(runnableC54783RNb);
            AbstractC51089Ojq abstractC51089Ojq = c51063OjQ.A07;
            c51063OjQ.A0t = abstractC51089Ojq != null ? abstractC51089Ojq.A00 : null;
            c51063OjQ.A0s = null;
            C51073Oja c51073Oja = c51063OjQ.A06;
            if (c51073Oja != null) {
                c51073Oja.A0n = EnumC105054wK.A2V;
                if (c51063OjQ.A0t == null) {
                    iHashCode = -1;
                } else {
                    Surface surface = c51063OjQ.A0t;
                    iHashCode = surface != null ? surface.hashCode() : 0;
                }
                C51073Oja.A06(c51073Oja, new RRR(c51073Oja, iHashCode));
            }
            C51063OjQ.A07(c51063OjQ, false);
            C02M.A05("VideoSurfaceListener.onSurfaceUnavailable.releaseSurface", -31640685);
            try {
                C51063OjQ.A06(c51063OjQ, "onSurfaceUnavailable invoking HeroPlayer.releaseSurface", new Object[0]);
                if ("clean for reuse (async)".equals(str)) {
                    C118835ih c118835ih = c51063OjQ.A08;
                    if (c118835ih != null) {
                        c118835ih.A0O(null);
                        interfaceC55704Rn5.AUp();
                        C02M.A00(982654684);
                        C02M.A00(-1534489882);
                        return;
                    }
                    C24750yX.A0O("heroPlayer");
                    throw C0RU.createAndThrow();
                }
                RunnableC54720RKd runnableC54720RKd = new RunnableC54720RKd();
                runnableC54720RKd.A00 = c1ci;
                runnableC54720RKd.A01 = interfaceC55704Rn5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C118835ih c118835ih2 = c51063OjQ.A08;
                if (c118835ih2 != null) {
                    c118835ih2.A0T(runnableC54720RKd);
                    C02M.A00(982654684);
                    C02M.A00(-1534489882);
                    return;
                }
                C24750yX.A0O("heroPlayer");
                throw C0RU.createAndThrow();
            } catch (Throwable th) {
                C02M.A00(-1991177377);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(1681454491);
            throw th2;
        }
    }
}
