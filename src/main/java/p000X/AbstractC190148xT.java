package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.message.threadheader.event.OnThreadHeaderActionClicked;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.8xT */
/* loaded from: classes5.dex */
public abstract class AbstractC190148xT {
    /* JADX WARN: Code restructure failed: missing block: B:275:0x02cf, code lost:
    
        if (r32 == p000X.C6FS.A23) goto L276;
     */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C190158xU A00(final FbUserSession fbUserSession, final C41681s6 c41681s6, ThreadKey threadKey, final C144716pH c144716pH, MigColorScheme migColorScheme, final C1CQ c1cq, final InterfaceC1519178w interfaceC1519178w, final C4H5 c4h5, final InterfaceC875945w interfaceC875945w, final C6Fb c6Fb, Long l, final String str, boolean z) {
        GGV ggvA01;
        int i;
        String str2;
        int i2;
        int i3;
        C6FS c6fs = C6FS.A1t;
        Uri uriA04 = null;
        if (interfaceC1519178w == c6fs) {
            ggvA01 = AbstractC30428EMr.A00().A01();
            if (ggvA01 == null) {
                return null;
            }
        } else {
            ggvA01 = null;
        }
        C273418w c273418wA00 = C273518x.A00(66948);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 83009);
        C6FS c6fs2 = C6FS.A0s;
        if (interfaceC1519178w == c6fs2 && c1cq != null && l != null && C85G.A0A.A0A(fbUserSession)) {
            C0M4 c0m4 = C85G.A09.A00;
            ((C22583Ao2) c0m4.get()).A07(C2KN.A0W, C2KO.A1H, c1cq);
            if (c1cq.equals(C1CQ.INCOMING_REQUEST)) {
                ((C22583Ao2) c0m4.get()).A00(Pj5.A03, l.longValue());
            }
        }
        C6FS c6fs3 = C6FS.A2B;
        if (interfaceC1519178w == c6fs3 && C85G.A0A.A0A(fbUserSession)) {
            ((C22583Ao2) C273418w.A0D(C85G.A09)).A04(EnumC81693qi.A1Q, C2KN.A0W, C2KO.A1H, true);
        }
        C6FS c6fs4 = C6FS.A1o;
        if (interfaceC1519178w == c6fs4 && C85G.A0A.A0A(fbUserSession)) {
            ((C22583Ao2) C273418w.A0D(C85G.A09)).A04(EnumC81693qi.A0y, C2KN.A0W, C2KO.A1H, true);
        }
        C190168xV c190168xV = new C190168xV(c41681s6, new C190158xU());
        C190158xU c190158xU = c190168xV.A01;
        c190158xU.A04 = fbUserSession;
        BitSet bitSet = c190168xV.A02;
        bitSet.set(2);
        c190158xU.A06 = migColorScheme;
        bitSet.set(1);
        boolean z2 = false;
        if (c1cq != null && c1cq == C1CQ.INCOMING_REQUEST) {
            z2 = true;
        }
        c190158xU.A08 = z2;
        c190158xU.A07 = z;
        c190158xU.A03 = new View.OnClickListener() { // from class: X.8xW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int iA05 = C0DX.A05(-1853050779);
                InterfaceC875945w interfaceC875945w2 = interfaceC875945w;
                InterfaceC1519178w interfaceC1519178w2 = interfaceC1519178w;
                C24750yX.A0G(interfaceC1519178w2, 1);
                OnThreadHeaderActionClicked onThreadHeaderActionClicked = new OnThreadHeaderActionClicked();
                onThreadHeaderActionClicked.A00 = interfaceC1519178w2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC875945w2.Cjl(onThreadHeaderActionClicked);
                C144716pH c144716pH2 = c144716pH;
                FbUserSession fbUserSession2 = fbUserSession;
                C41681s6 c41681s62 = c41681s6;
                Context contextA00 = C41681s6.A00(c41681s62);
                C6Fb c6Fb2 = c6Fb;
                c144716pH2.A01(contextA00, fbUserSession2, new C21208ACp(c41681s62), c1cq, interfaceC1519178w2, c4h5, c6Fb2, str);
                C0DX.A0B(-985083917, iA05);
            }
        };
        bitSet.set(3);
        if (interfaceC1519178w == C6FS.A03) {
            c190168xV.A2Q(EnumC34141dR.A1f);
            c190168xV.A2O(2132020808);
            i = 2132020809;
        } else if (interfaceC1519178w == C6FS.A0T) {
            c190168xV.A2Q(EnumC34141dR.A2f);
            c190168xV.A2O(2132020820);
            i = 2132020821;
        } else if (interfaceC1519178w == c6fs4) {
            c190168xV.A2Q(EnumC34141dR.A1n);
            c190168xV.A2O(2132020844);
            i = 2132020845;
        } else {
            if (interfaceC1519178w != C6FS.A0b) {
                if (interfaceC1519178w == c6fs3) {
                    c190168xV.A2Q(EnumC34141dR.A0A);
                    c190168xV.A2O(2132020846);
                    i = 2132020848;
                } else if (interfaceC1519178w == c6fs2) {
                    if (c1cq == null) {
                        throw AnonymousClass001.A0O();
                    }
                    int iOrdinal = c1cq.ordinal();
                    c190168xV.A2Q((iOrdinal == 3 || iOrdinal == 2) ? EnumC34141dR.A1g : iOrdinal != 4 ? EnumC34141dR.A1f : EnumC34141dR.A1d);
                    if (iOrdinal == 5) {
                        i2 = 2132020806;
                        c190168xV.A2O(i2);
                        if (iOrdinal == 5) {
                            i3 = 2132020807;
                            c190168xV.A2P(i3);
                            c190168xV.A0p(66.0f);
                            C0M4 c0m4A0I = AbstractC165607oQ.A0I(c273418wA00);
                            C0M4 c0m42 = c273418wA02.A00;
                            c190168xV.A1l(!C18N.A1X(C1CO.A03(), 72341706124566021L) ? AbstractC165607oQ.A0b(new C22660ApM(42, c0m42.get(), threadKey)) : null);
                            c0m4A0I.get();
                            c190168xV.A1f(!C18N.A1X(C1CO.A03(), 72341706124566021L) ? AbstractC165607oQ.A0b(new C22660ApM(41, c0m42.get(), threadKey)) : null);
                        } else {
                            if (iOrdinal == 3) {
                                i3 = 2132020836;
                            } else if (iOrdinal != 2) {
                                i3 = 2132020825;
                                if (iOrdinal != 4) {
                                }
                            } else {
                                i3 = 2132020822;
                            }
                            c190168xV.A2P(i3);
                            c190168xV.A0p(66.0f);
                            C0M4 c0m4A0I2 = AbstractC165607oQ.A0I(c273418wA00);
                            C0M4 c0m422 = c273418wA02.A00;
                            c190168xV.A1l(!C18N.A1X(C1CO.A03(), 72341706124566021L) ? AbstractC165607oQ.A0b(new C22660ApM(42, c0m422.get(), threadKey)) : null);
                            c0m4A0I2.get();
                            c190168xV.A1f(!C18N.A1X(C1CO.A03(), 72341706124566021L) ? AbstractC165607oQ.A0b(new C22660ApM(41, c0m422.get(), threadKey)) : null);
                        }
                    } else {
                        if (iOrdinal == 3) {
                            i2 = 2132020835;
                        } else if (iOrdinal != 2) {
                            i2 = 2132020824;
                            if (iOrdinal != 4) {
                            }
                        } else {
                            i2 = 2132020822;
                        }
                        c190168xV.A2O(i2);
                        if (iOrdinal == 5) {
                        }
                    }
                } else if (interfaceC1519178w == C6FS.A0f) {
                    c190168xV.A2Q(EnumC34141dR.A0B);
                    c190168xV.A2O(2132020816);
                    c190168xV.A2P(2132020817);
                    C5TO c5to = (C5TO) ((C5W0) AbstractC93744aC.A0g(c6Fb.A01, 0)).A02().A00(C5TO.A0D);
                    if (c5to != null && (str2 = c5to.A06) != null) {
                        try {
                            uriA04 = C0C4.A04(str2);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                    c190158xU.A02 = uriA04;
                } else if (interfaceC1519178w == C6FS.A1x) {
                    c190168xV.A2Q(EnumC34141dR.A1n);
                    c190168xV.A2O(2132020842);
                    i = 2132020843;
                } else if (interfaceC1519178w == c6fs) {
                    if (ggvA01 != null) {
                        c190168xV.A2Q(EnumC34141dR.A3C);
                        c190168xV.A2O(2132018228);
                        i = 2132018229;
                    }
                } else if (interfaceC1519178w == C6FS.A1E) {
                    c190168xV.A2Q(EnumC34141dR.A22);
                    c190168xV.A2O(2132021060);
                    i = 2132021061;
                } else if (interfaceC1519178w == C6FS.A0o) {
                    c190168xV.A2Q(EnumC34141dR.A2f);
                    boolean zA17 = threadKey.A17();
                    c190168xV.A2O(zA17 ? 2132021297 : 2132021919);
                    i = 2132021920;
                    if (zA17) {
                        i = 2132021298;
                    }
                } else if (interfaceC1519178w == C6FS.A0m) {
                    c190168xV.A2Q(EnumC34141dR.A3B);
                    c190168xV.A2O(2132021661);
                    i = 2132021662;
                } else if (interfaceC1519178w == C6FS.A1s) {
                    c190168xV.A2Q(EnumC34141dR.A3B);
                    c190168xV.A2O(2132024417);
                    i = 2132024418;
                } else if (interfaceC1519178w == C6FS.A0V) {
                    c190168xV.A2Q(EnumC34141dR.A0d);
                    c190168xV.A2O(2132029356);
                    i = 2132029355;
                } else if (interfaceC1519178w == C6FS.A0W) {
                    c190168xV.A2Q(EnumC34141dR.A1s);
                    c190168xV.A2O(2132029365);
                    i = 2132029366;
                } else if (interfaceC1519178w == C6FS.A0U) {
                    c190168xV.A2Q(EnumC34141dR.A2b);
                    c190168xV.A2O(2132029357);
                    i = 2132029358;
                } else {
                    if (interfaceC1519178w != C6FS.A1b) {
                        if (interfaceC1519178w != C6FS.A1u) {
                        }
                        c190168xV.A2Q(EnumC34141dR.A1s);
                        c190168xV.A2O(2132029365);
                        i = 2132029366;
                    }
                    c190168xV.A2Q(EnumC34141dR.A0d);
                    c190168xV.A2O(2132029356);
                    i = 2132029355;
                }
                AbstractC88894Cm.A05(bitSet, c190168xV.A03, 6);
                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                    c190168xV.A0D();
                }
                return c190158xU;
            }
            c190168xV.A2Q(EnumC34141dR.A1f);
            c190168xV.A2O(2132020411);
            i = 2132020412;
        }
        c190168xV.A2P(i);
        AbstractC88894Cm.A05(bitSet, c190168xV.A03, 6);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
        }
        return c190158xU;
    }
}
