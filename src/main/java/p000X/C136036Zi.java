package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.6Zi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136036Zi {
    public int A00;
    public TriState A01;
    public TriState A02;
    public Message A03;
    public Message A04;
    public ThreadSummary A05;
    public Integer A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public C154917Le A0B;
    public final FbUserSession A0C;
    public final C273418w A0D = C273518x.A00(69164);
    public final InterfaceC165367nq A0E;
    public final C4KZ A0F;
    public final C135966Zb A0G;
    public final FrameLayout A0H;
    public final C41681s6 A0I;
    public final E8H A0J;

    public C136036Zi(Context context, FrameLayout frameLayout, FbUserSession fbUserSession, InterfaceC165367nq interfaceC165367nq, C135966Zb c135966Zb) {
        this.A0C = fbUserSession;
        this.A0H = frameLayout;
        this.A0E = interfaceC165367nq;
        this.A0I = new C41681s6(context);
        this.A0G = c135966Zb;
        TriState triState = TriState.UNSET;
        this.A02 = triState;
        this.A01 = triState;
        this.A0F = new C187818sd(this, 0);
        this.A0J = new C187828se(this, 0);
    }

    public static final void A00(Message message, C136036Zi c136036Zi) {
        int i;
        c136036Zi.A04 = message;
        Context context = c136036Zi.A0I.A0C;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66203);
        A4Y a4y = (A4Y) AbstractC29061Hl.A06(c136036Zi.A0C, 69165);
        ThreadSummary threadSummary = c136036Zi.A05;
        E8H e8h = c136036Zi.A0J;
        C18O.A1M(e8h, 3, migColorSchemeA0Z);
        Resources resourcesA0F = C18N.A0F(context);
        Integer num = null;
        boolean z = false;
        int iBCT = 0;
        String strA0l = null;
        UserKey userKey = null;
        if (message == null || AbstractC182408iA.A07(message)) {
            num = C0RG.A01;
        } else {
            if (AbstractC182408iA.A0B(message)) {
                z = true;
            } else if (C2A7.A0b(message)) {
                ParticipantInfo participantInfo = message.A0L;
                if (participantInfo == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                userKey = participantInfo.A0G;
                C57152hC c57152hC = InterfaceC77103i2.A00;
                strA0l = C57152hC.A00;
            } else if (message.A04() == C2A9.A0N) {
                String strA13 = AbstractC93734aB.A13(message);
                if (strA13 == null || strA13.length() == 0) {
                    iBCT = migColorSchemeA0Z.BCT();
                    C4DA c4daA00 = C82883ss.A00((C82883ss) C273418w.A0D(a4y.A03), message);
                    C24750yX.A0C(c4daA00);
                    ParticipantInfo participantInfo2 = message.A0L;
                    if (participantInfo2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA01 = A4Y.A01(participantInfo2, a4y);
                    if (c4daA00 == C4DA.STICKER) {
                        i = 2132032897;
                    } else if (c4daA00 == C4DA.VIDEO_CLIP) {
                        i = 2132032898;
                    } else if (((C83343tv) C273418w.A0D(a4y.A02)).A0G(message)) {
                        i = 2132032893;
                    } else if (((C83343tv) C273418w.A0D(a4y.A02)).A0H(message)) {
                        i = 2132032896;
                    }
                    strA0l = AbstractC93744aC.A0l(resourcesA0F, strA01, i);
                } else {
                    ParticipantInfo participantInfo3 = message.A0L;
                    if (participantInfo3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    userKey = participantInfo3.A0G;
                    iBCT = migColorSchemeA0Z.B7S();
                    strA0l = ((C101044nh) C273418w.A0D(a4y.A04)).A06(message, null);
                }
            }
            iBCT = migColorSchemeA0Z.BCT();
        }
        String string = resourcesA0F.getString(2132019355);
        C24750yX.A0G(string, 0);
        if (num != null || (!(strA0l == null || strA0l.length() == 0) || z)) {
            FbUserSession fbUserSession = a4y.A01;
            int iA00 = A4Y.A00(threadSummary, a4y, migColorSchemeA0Z);
            C29Y c29y = C29X.A02;
            Integer num2 = C0RG.A01;
            C9OR c9or = new C9OR(fbUserSession, C61692qy.A01(null, num2, "android.widget.Button", 0), e8h, migColorSchemeA0Z, userKey, num, string, strA0l, null, iA00, iBCT, false, z);
            if (c136036Zi.A0B == null) {
                C154917Le c154917Le = new C154917Le(context);
                c136036Zi.A0B = c154917Le;
                AbstractC93764aE.A0m(context, c154917Le, c136036Zi.A0H);
            }
            C154917Le c154917Le2 = c136036Zi.A0B;
            C24750yX.A0F(c154917Le2);
            LithoView lithoView = c154917Le2.A00;
            if (lithoView != null) {
                lithoView.A10(c9or);
            }
            C154917Le c154917Le3 = c136036Zi.A0B;
            C24750yX.A0F(c154917Le3);
            c154917Le3.setVisibility(0);
            if (!c136036Zi.A0A) {
                C154917Le c154917Le4 = c136036Zi.A0B;
                C24750yX.A0F(c154917Le4);
                AbstractC41102JcB.A00(context, c154917Le4, 50);
                C273418w.A0G(c136036Zi.A0D);
                ThreadSummary threadSummary2 = c136036Zi.A05;
                ThreadKey threadKey = threadSummary2 != null ? threadSummary2.A0i : null;
                boolean z2 = c136036Zi.A06 == num2;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1054));
                if (c62112rgA0A.isSampled()) {
                    if (threadKey != null) {
                        C152727Cj c152727Cj = new C152727Cj();
                        AbstractC93764aE.A0s(c152727Cj, threadKey, C18O.A0g(threadKey));
                        c152727Cj.A01(A5z.A00(threadKey), "type");
                        c62112rgA0A.A7h(c152727Cj, "thread");
                    }
                    c62112rgA0A.A5N("is_message_pill", Boolean.valueOf(z2));
                    c62112rgA0A.Beo();
                }
            }
            if (c9or.A02) {
                num2 = C0RG.A0C;
            } else if (message == null && AbstractC182408iA.A07(c136036Zi.A03)) {
                num2 = C0RG.A0N;
            } else {
                String str = c9or.A01;
                if (str == null || str.length() == 0) {
                    num2 = C0RG.A00;
                }
            }
            c136036Zi.A06 = num2;
            c136036Zi.A0A = true;
            C6SR c6sr = c136036Zi.A0G.A00;
            ImmutableSet immutableSet = C6SR.A4C;
            C135106Vg c135106Vg = c6sr.A0q.A0G.A0F;
            C135106Vg.A00(c135106Vg);
            c135106Vg.A0B = true;
        }
    }

    public static final void A01(C136036Zi c136036Zi) {
        C154917Le c154917Le = c136036Zi.A0B;
        if (c154917Le != null && c136036Zi.A0A) {
            AbstractC41102JcB.A01(c154917Le);
        }
        c136036Zi.A0A = false;
        C6SR c6sr = c136036Zi.A0G.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C135106Vg c135106Vg = c6sr.A0q.A0G.A0F;
        if (c135106Vg.A0B) {
            c135106Vg.A0B = false;
            C135106Vg.A01(c135106Vg);
        }
    }

    public static final void A02(C136036Zi c136036Zi) {
        c136036Zi.A08 = AbstractC182408iA.A0B(c136036Zi.A03);
        if (!A03(c136036Zi)) {
            A01(c136036Zi);
        } else {
            if (c136036Zi.A07 || c136036Zi.A0A) {
                return;
            }
            A00(c136036Zi.A08 ? c136036Zi.A03 : null, c136036Zi);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (r2.A07.A1s() == r2.A07.A1t()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(C136036Zi c136036Zi) {
        if (!c136036Zi.A09) {
            TriState triState = c136036Zi.A02;
            TriState triState2 = TriState.NO;
            if ((triState != triState2 || c136036Zi.A01 != triState2) && c136036Zi.A00 <= c136036Zi.A0H.getHeight()) {
                if (c136036Zi.A08) {
                    C134476Sv c134476Sv = (C134476Sv) c136036Zi.A0E;
                }
                if (c136036Zi.A0A && c136036Zi.A06 == C0RG.A0N && !c136036Zi.A0E.BYj()) {
                    return true;
                }
            }
            return true;
        }
        return false;
    }
}
