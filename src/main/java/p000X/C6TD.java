package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.6TD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6TD {
    public final int A00;
    public final int A01;
    public final int A02;
    public final Context A03;
    public final FbUserSession A04;
    public final AbstractC90674Kz A05;
    public final C0M4 A06;
    public final C273418w A07;
    public final C273418w A09;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0J;
    public final C273418w A0L;
    public final C6TE A0M;
    public final InterfaceC163747kx A0N;
    public final C6T8 A0O;
    public final C273418w A0K = C273318u.A00(68234);
    public final C273418w A0C = C273518x.A00(67624);
    public final C273418w A0G = C273518x.A00(68334);
    public final C273418w A0I = C273318u.A00(65848);
    public final C273418w A08 = C273518x.A00(32879);
    public final C273418w A0B = C273318u.A00(68352);
    public final C273418w A0A = C273318u.A00(67778);
    public final C273418w A0H = C273318u.A00(66101);
    public final InterfaceC44335Kuv A0P = new C21289AFu();

    public C6TD(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC163747kx interfaceC163747kx, C6T8 c6t8) {
        int iAxI;
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 66983);
        this.A0L = C27791Ba.A00(context, 114696);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 68317);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 68163);
        this.A07 = C273318u.A01(context, 98766);
        this.A0J = C273318u.A01(context, 66564);
        this.A0F = AbstractC29061Hl.A02(fbUserSession, 66539);
        this.A0M = ((C186188pa) AbstractC272018e.A05(164)).A08(context, fbUserSession);
        this.A05 = abstractC90674Kz;
        this.A0O = c6t8;
        this.A0N = interfaceC163747kx;
        C273318u.A00(67389).get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318402368780117L)) {
            this.A00 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36599877345612961L);
            this.A01 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36599877345547424L);
            iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36599877345678498L);
        } else {
            iAxI = 0;
        }
        this.A02 = iAxI;
        this.A06 = C27791Ba.A00(context, 66017);
    }

    public static final C178488aG A00(C1GB c1gb, C1GB c1gb2, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22325Ajm interfaceC22325Ajm, C6TD c6td, C181488gO c181488gO) {
        if (c1gb2 != null) {
            C26u c26uA00 = C26D.A00(c41681s6);
            C1GB c1gb3 = null;
            if (c1gb2 instanceof C8W4) {
                c1gb3 = c1gb2;
            }
            c26uA00.A2P(c1gb3);
            c26uA00.A2P(c1gb);
            if (!(c1gb2 instanceof C179578cH) && !(c1gb2 instanceof C8W5)) {
                c1gb2 = null;
            }
            c26uA00.A2P(c1gb2);
            c1gb = c26uA00.A00;
        }
        C178498aH c178498aHA05 = C178488aG.A05(c41681s6);
        c178498aHA05.A2P(c6td.A04);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0f(100.0f);
        c26uA01.A2P(c1gb);
        C178488aG c178488aG = c178498aHA05.A01;
        c178488aG.A02 = c26uA01.A2N();
        c178498aHA05.A02.set(0);
        c178498aHA05.A2S(c181488gO);
        c178498aHA05.A2R(interfaceC22325Ajm);
        c178488aG.A07 = true;
        c6td.A0D.A00.get();
        if (C178388a4.A00(c181488gO)) {
            c178498aHA05.A15(interfaceC187048r6.BPT());
        }
        return c178498aHA05.A2N();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C178458aD A01(C6TD c6td, C181488gO c181488gO, InterfaceC163777l0 interfaceC163777l0) {
        boolean z;
        boolean z2;
        FbUserSession fbUserSession = c6td.A04;
        C183868ky c183868ky = (C183868ky) AbstractC29061Hl.A06(fbUserSession, 115408);
        C82Q c82q = (C82Q) C272118f.A01(66521);
        if (c181488gO.A01() || (interfaceC163777l0 instanceof C94B)) {
            z = true;
        } else {
            z = false;
            if (interfaceC163777l0 instanceof InterfaceC183898l1) {
            }
        }
        Integer num = c181488gO.A0F;
        C24750yX.A0B(num);
        boolean z3 = c181488gO.A0a;
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        boolean zA07 = c183868ky.A07(message);
        boolean z4 = c181488gO.A0b;
        boolean z5 = c181488gO.A0Z;
        ImmutableSet immutableSet = C2A7.A07;
        boolean zA01 = message.A1V != null ? c82q.A01(message) : false;
        ThreadKey threadKey = message.A0V;
        boolean zA012 = AbstractC178448aC.A01(c181488gO);
        C0M4 c0m4 = c6td.A0B.A00;
        boolean zA013 = ((C113755Vh) c0m4.get()).A01(message);
        MessageRepliedTo messageRepliedTo = message.A0G;
        boolean z6 = true;
        if (messageRepliedTo == null || !((C8Z5) C273418w.A0D(c6td.A0A)).A00(fbUserSession, message)) {
            z2 = false;
        } else {
            C273418w.A0G(c6td.A0F);
            ParticipantInfo participantInfo = message.A0L;
            if (participantInfo == null || !participantInfo.A0G.f3830id.equals(messageRepliedTo.A0B)) {
                z2 = true;
            }
        }
        if (!((C113755Vh) c0m4.get()).A01(message) && !z2) {
            z6 = false;
        }
        return new C178458aD(threadKey, num, 0, z, z3, zA07, z4, z5, zA01, false, zA012, false, false, zA013, z6, false, C2A7.A0L(message), false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C178428aA A02(C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, C178368a2 c178368a2, C6TD c6td, C181488gO c181488gO, InterfaceC163777l0 interfaceC163777l0, C28u c28u, CharSequence charSequence, int i) {
        boolean z;
        InterfaceC44461Kx3 interfaceC44461Kx3 = c178368a2.A00;
        C178438aB c178438aBA05 = C178428aA.A05(c41681s6);
        c178438aBA05.A2P(c6td.A04);
        c178438aBA05.A2A("message_text");
        c178438aBA05.A1o(c28u);
        c178438aBA05.A2R(A01(c6td, c181488gO, interfaceC163777l0));
        C178428aA c178428aA = c178438aBA05.A01;
        c178428aA.A06 = interfaceC44461Kx3;
        c178428aA.A07 = c6td.A0P;
        c178438aBA05.A2Q(interfaceC187048r6);
        c178428aA.A01 = i;
        c178438aBA05.A2S(charSequence);
        c178438aBA05.A2L(charSequence);
        c178438aBA05.A28("android.widget.Button");
        if (c178368a2.A03 || c178368a2.A04) {
            z = true;
        } else {
            z = false;
            if (c178368a2.A05) {
            }
        }
        c178428aA.A0B = z;
        return c178438aBA05.A2N();
    }

    public static final C178278Zr A03(C0X0 c0x0, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22325Ajm interfaceC22325Ajm, C6TD c6td, C181488gO c181488gO, InterfaceC163777l0 interfaceC163777l0) {
        if ((!(interfaceC163777l0 instanceof C94B) && !(interfaceC163777l0 instanceof InterfaceC183898l1)) || !((C178388a4) c6td.A0D.A00.get()).A05(c181488gO)) {
            return null;
        }
        if (interfaceC163777l0 instanceof InterfaceC184578mD) {
            ((InterfaceC184578mD) interfaceC163777l0).CzK(c0x0);
        }
        C183008jN c183008jN = (C183008jN) c6td.A0G.A00.get();
        FbUserSession fbUserSession = c6td.A04;
        C183018jO c183018jO = new C183018jO(fbUserSession, c181488gO.A03, interfaceC22325Ajm, c183008jN, (C6TL) c6td.A0L.A00.get());
        return ((C183038jQ) c6td.A0J.A00.get()).A01(fbUserSession, c41681s6, interfaceC187048r6, null, c181488gO, new C183028jP(C8ZE.A00(c181488gO.A0F), c181488gO.A0a), interfaceC163777l0, c183018jO);
    }
}
