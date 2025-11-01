package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.actiondrawer.VerifyKeysActionDrawerListener;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.EnumMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.7rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC167047rd {
    public static final void A00(C140626hx c140626hx, boolean z) {
        Context contextAZ5 = c140626hx.AZ5();
        C167057re c167057re = (C167057re) C273318u.A05(contextAZ5, 67095);
        AbstractC272018e.A05(68013);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C4IH c4ih = (C4IH) C272118f.A01(67605);
        Integer num = C0RG.A01;
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        FbUserSession fbUserSessionAo4 = c149256xQ.A0W.Ao4();
        ThreadKey threadKeyBIw = c140626hx.BIw();
        Integer numA0S = ThreadKey.A0S(threadKeyBIw);
        C24750yX.A0C(numA0S);
        C167077rg c167077rg = new C167077rg(interfaceC17960lN, C147256tw.A00, num, c4ih.A02(fbUserSessionAo4, numA0S));
        AbstractC272018e.A05(68997);
        C144636p9 c144636p9 = new C144636p9(contextAZ5, fbUserSessionAo4, C144626p8.A00);
        C167087rh c167087rh = new C167087rh();
        C143536nK c143536nKB96 = c140626hx.B96();
        final InterfaceC90084Ig interfaceC90084IgAr1 = c140626hx.Ar1();
        InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
        C47E c47eBEi = c140626hx.BEi();
        final FbUserSession fbUserSessionAo42 = c140626hx.Ao4();
        final C4H5 c4h5Adn = c140626hx.Adn();
        final C166957rR c166957rR = new C166957rR(fbUserSessionAo42, threadKeyBIw);
        InterfaceC22033AeV interfaceC22033AeV = new InterfaceC22033AeV(fbUserSessionAo42, c4h5Adn, c166957rR, interfaceC90084IgAr1) { // from class: X.7ri
            public final FbUserSession A00;
            public final C273418w A01;
            public final C4H5 A02;
            public final InterfaceC22133AgJ A03;
            public final InterfaceC90084Ig A04;

            {
                C24750yX.A0G(fbUserSessionAo42, 1);
                C24750yX.A0G(c4h5Adn, 2);
                C24750yX.A0G(interfaceC90084IgAr1, 3);
                this.A00 = fbUserSessionAo42;
                this.A02 = c4h5Adn;
                this.A04 = interfaceC90084IgAr1;
                this.A03 = c166957rR;
                this.A01 = C273518x.A00(16710);
            }

            @Override // p000X.InterfaceC22033AeV
            public C201379gy AL3(InterfaceC21908AcS interfaceC21908AcS, EnumMap enumMap) {
                C9sJ c9sJ = new C9sJ();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C186938qr c186938qrA00 = C186938qr.A00();
                C4H5 c4h5 = this.A02;
                FbUserSession fbUserSession = this.A00;
                AIB aib = new AIB();
                aib.A01 = c4h5;
                aib.A00 = fbUserSession;
                C32853FdQ c32853FdQ = new C32853FdQ();
                c32853FdQ.A00 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aib.A02 = c32853FdQ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c186938qrA00.A02(aib);
                c186938qrA00.A06 = C9ZB.A0O;
                c186938qrA00.A04 = 2132025720;
                C0M4 c0m4 = this.A01.A00;
                arrayListA0t.add(C186938qr.A01(EnumC34131dQ.A2H, (C45761zk) c0m4.get(), c186938qrA00));
                if (this.A03.BWl(((C131016Ek) interfaceC21908AcS).A00)) {
                    C186938qr c186938qrA002 = C186938qr.A00();
                    InterfaceC90084Ig interfaceC90084Ig = this.A04;
                    VerifyKeysActionDrawerListener verifyKeysActionDrawerListener = new VerifyKeysActionDrawerListener();
                    verifyKeysActionDrawerListener.A00 = fbUserSession;
                    verifyKeysActionDrawerListener.A01 = interfaceC90084Ig;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c186938qrA002.A02(verifyKeysActionDrawerListener);
                    c186938qrA002.A06 = C9ZB.A0s;
                    c186938qrA002.A04 = 2132035134;
                    arrayListA0t.add(C186938qr.A01(EnumC34131dQ.A4Z, (C45761zk) c0m4.get(), c186938qrA002));
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) arrayListA0t);
                C24750yX.A0C(immutableListCopyOf);
                c9sJ.A01 = immutableListCopyOf;
                C201379gy c201379gy = new C201379gy();
                c201379gy.A00 = c9sJ.A00;
                C2N6.A07(immutableListCopyOf, "menuItems");
                c201379gy.A01 = immutableListCopyOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c201379gy;
            }
        };
        C272118f.A01(68489);
        C167107rj c167107rj = new C167107rj(interfaceC22348Ak9Af7, interfaceC22033AeV, C148056vG.A00, C165767og.A00(fbUserSessionAo42, false));
        int i = z ? R.id._name_removed__res_0x7f0b0efe : 0;
        AbstractC90674Kz abstractC90674KzBJK = c140626hx.BJK();
        C24750yX.A0G(abstractC90674KzBJK, 1);
        c140626hx.A09(new C187248rS(C186848qi.A01(EnumC149266xR.A0Z, new C167157ro(c140626hx.BIw()), new C187348rc(19, new C167127rl(threadKeyBIw, c167107rj, c167087rh, c4h5Adn, c47eBEi, null, new C167117rk(), null, c167057re, interfaceC22348Ak9Af7, c167077rg, c143536nKB96, null, null, (C145006pl) abstractC90674KzBJK.A00(68594), interfaceC90084IgAr1, c144636p9, i, false, c149256xQ.A0O, c149256xQ.A0Q), C273318u.A00(68523), c140626hx)), 35));
    }
}
