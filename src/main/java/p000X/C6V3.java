package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.quickreply.plugins.quickreplyvisibility.composereligibility.QuickReplyVisibilityImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.BitSet;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6V3 */
/* loaded from: classes4.dex */
public final class C6V3 extends EDI {
    public static final Set A0N;
    public InterfaceC187048r6 A00;
    public ThreadSummary A01;
    public C60Y A02;
    public C60U A03;
    public C135196Vp A04;
    public C182218hm A05;
    public ThreadViewParams A06;
    public C182128hb A07;
    public User A08;
    public Capabilities A09;
    public String A0A;
    public InterfaceC880948m A0B;
    public boolean A0C;
    public final Context A0D;
    public final FbUserSession A0E;
    public final C273418w A0F;
    public final C0X0 A0I;
    public final AbstractC90674Kz A0J;
    public final InterfaceC141096ir A0K;
    public final InterfaceC165037nE A0L;
    public final C6V6 A0M;
    public final C4D0 A0H = AbstractC43061un.A02(AbstractC43031uk.A05(false));
    public final C0K4 A0G = AnonymousClass016.A00(C0RG.A0C, new C186638qM(this, 14));

    static {
        Set setSingleton = Collections.singleton(EnumC79923nS.A03);
        C24750yX.A0C(setSingleton);
        A0N = setSingleton;
    }

    public C6V3(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE) {
        this.A0D = context;
        this.A00 = interfaceC187048r6;
        this.A0I = c0x0;
        this.A0K = interfaceC141096ir;
        this.A0L = interfaceC165037nE;
        this.A0E = fbUserSession;
        this.A0J = abstractC90674Kz;
        this.A0M = new C6V6((C6V4) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_hintcardvisibility_HintCardVisibilitySpec", "All", new Object[]{fbUserSession, context}));
        this.A0F = AbstractC29061Hl.A00(context, fbUserSession, 68548);
    }

    public static final void A00(C6V3 c6v3) {
        String str;
        C1YE c1ye;
        Object obj = ((EDI) c6v3).A00;
        if (obj != null) {
            C182218hm c182218hm = c6v3.A05;
            C135626Xn c135626Xn = (C135626Xn) obj;
            if (c182218hm == null) {
                C43961wV c43961wV = c135626Xn.A00;
                if (c43961wV != null) {
                    c43961wV.A03();
                    C6V6 c6v6 = c6v3.A0M;
                    if (c6v6 != null) {
                        C6V5 c6v5 = c6v6.A00.A00;
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        c1ye = c6v5.A02;
                        c1ye.A05("messaging.threadview.hintcardvisibility.HintCardVisibilitySpec", "onHintCardHidden");
                        try {
                            if (C6V5.A00(c6v5)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.composer.quickreply.quickreplyvisibility.composereligibility.QuickReplyVisibilityImplementation", "onHintCardHidden");
                                try {
                                    try {
                                        ((C181748gx) c6v5.A00.A00.A00.get()).A0K = true;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                }
                            }
                            return;
                        } finally {
                        }
                    }
                    return;
                }
                str = "cardViewHolder";
            } else {
                FbUserSession fbUserSession = c6v3.A0E;
                InterfaceC187048r6 interfaceC187048r6 = c6v3.A00;
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(interfaceC187048r6, 1);
                C43961wV c43961wV2 = c135626Xn.A00;
                str = "cardViewHolder";
                if (c43961wV2 != null) {
                    LithoView lithoView = (LithoView) c43961wV2.A01();
                    C43961wV c43961wV3 = c135626Xn.A00;
                    if (c43961wV3 != null) {
                        C94J c94j = new C94J(((LithoView) c43961wV3.A01()).A0A, new C22725AqV());
                        C22725AqV c22725AqV = c94j.A01;
                        c22725AqV.A00 = fbUserSession;
                        BitSet bitSet = c94j.A02;
                        bitSet.set(0);
                        c22725AqV.A01 = interfaceC187048r6;
                        bitSet.set(2);
                        c22725AqV.A02 = c182218hm;
                        bitSet.set(1);
                        AbstractC88894Cm.A05(bitSet, c94j.A03, 3);
                        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                            c94j.A0D();
                        }
                        lithoView.A11(c22725AqV);
                        C43961wV c43961wV4 = c135626Xn.A00;
                        if (c43961wV4 != null) {
                            c43961wV4.A04();
                            C6V6 c6v62 = c6v3.A0M;
                            if (c6v62 != null) {
                                C6V5 c6v52 = c6v62.A00.A00;
                                AtomicInteger atomicInteger2 = C1Y5.A04;
                                atomicInteger2.getAndIncrement();
                                c1ye = c6v52.A02;
                                c1ye.A05("messaging.threadview.hintcardvisibility.HintCardVisibilitySpec", "onHintCardShown");
                                try {
                                    if (C6V5.A00(c6v52)) {
                                        try {
                                            atomicInteger2.getAndIncrement();
                                            c1ye.A04("messaging.composer.quickreply.quickreplyvisibility.composereligibility.QuickReplyVisibilityImplementation", "onHintCardShown");
                                            try {
                                                QuickReplyVisibilityImplementation quickReplyVisibilityImplementation = c6v52.A00;
                                                boolean z = c182218hm.A08;
                                                C181748gx c181748gx = (C181748gx) quickReplyVisibilityImplementation.A00.A00.get();
                                                if (z) {
                                                    c181748gx.A0K = true;
                                                } else {
                                                    c181748gx.A0K = false;
                                                    if (c181748gx.A06 != null) {
                                                        C181748gx.A02(c181748gx, null, false);
                                                    }
                                                }
                                                long j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            } catch (Exception e2) {
                                                throw e2;
                                            }
                                        } finally {
                                        }
                                    }
                                    return;
                                } finally {
                                }
                            }
                            return;
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.EDI
    public void A05() {
        super.A00 = null;
        C182128hb c182128hb = this.A07;
        if (c182128hb != null) {
            c182128hb.A00();
        }
        this.A0C = false;
    }

    public void A06() {
        if (super.A00 == null || !this.A0C) {
            return;
        }
        C182128hb c182128hb = this.A07;
        if (c182128hb != null) {
            c182128hb.A00();
        }
        Context context = this.A0D;
        C0X0 c0x0 = this.A0I;
        String str = this.A0A;
        if (str != null) {
            MigColorScheme migColorSchemeB0P = this.A00.B0P();
            FbUserSession fbUserSession = this.A0E;
            C182128hb c182128hb2 = new C182128hb((C182108hZ) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_hintcard_HintCardInterfaceSpec", "All", new Object[]{context, c0x0, str, migColorSchemeB0P, fbUserSession, this.A01, this.A08, this.A02, this.A04, this.A0K, this.A09, this.A0L, this.A06, this.A03, this.A0J}));
            this.A07 = c182128hb2;
            C182218hm c182218hmA0H = c182128hb2.A00.A00.A0H();
            this.A05 = c182218hmA0H;
            String str2 = this.A0A;
            if (str2 != null) {
                C182238ho c182238ho = ((C182228hn) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_hintcardoverride_HintCardOverrideInterfaceSpec", "All", new Object[]{c0x0, str2, this.A00, fbUserSession, this.A03, c182218hmA0H})).A00;
                C1Y5.A04.getAndIncrement();
                C1YE c1ye = c182238ho.A00;
                c1ye.A05("messaging.threadview.hintcardoverride.HintCardOverrideInterfaceSpec", "getHintCardOverride");
                c1ye.A00();
                A00(this);
                return;
            }
        }
        C24750yX.A0O("loggingSessionId");
        throw C0RU.createAndThrow();
    }

    public final void A07() {
        InterfaceC880948m interfaceC880948m;
        Object obj = super.A00;
        if (obj != null) {
            C43961wV c43961wV = ((C135626Xn) obj).A00;
            if (c43961wV == null) {
                C24750yX.A0O("cardViewHolder");
                throw C0RU.createAndThrow();
            }
            c43961wV.A03();
            InterfaceC880948m interfaceC880948m2 = this.A0B;
            if ((interfaceC880948m2 == null || !interfaceC880948m2.BVw()) && (interfaceC880948m = this.A0B) != null) {
                interfaceC880948m.ADv(null);
            }
        }
    }
}
