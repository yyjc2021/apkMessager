package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePlatformPersona;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.typingattribution.TypingAttributionData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Zo */
/* loaded from: classes4.dex */
public final class C136086Zo {
    public ThreadKey A00;
    public InterfaceC162637j3 A01;
    public final C273418w A02;
    public final C136096Zp A03;
    public final C136126Zs A04;
    public final Map A05;
    public final Context A06;
    public final C26z A07;

    public C136086Zo(Context context) {
        C24750yX.A0G(context, 1);
        this.A06 = context;
        this.A03 = (C136096Zp) AbstractC272018e.A05(99973);
        this.A04 = (C136126Zs) AbstractC272018e.A05(99974);
        this.A07 = (C26z) C272118f.A01(66953);
        this.A02 = C273518x.A00(67762);
        this.A05 = new LinkedHashMap();
    }

    private final C201399h5 A00(FbUserSession fbUserSession, UserKey userKey) {
        ThreadSummary threadSummary;
        ThreadParticipant threadParticipantA03;
        ParticipantInfo participantInfo;
        C56K c56k = (C56K) this.A05.get(userKey);
        if (c56k != null) {
            ThreadKey threadKey = this.A00;
            C7TK c7tk = threadKey == null ? null : (C7TK) c56k.A05.get(threadKey);
            String str = userKey.f3830id;
            C273418w.A0G(this.A02);
            if (C24750yX.areEqual(str, C34781ei.A0E(fbUserSession))) {
                return A01(c7tk, userKey);
            }
            ThreadKey threadKey2 = this.A00;
            if (threadKey2 != null && ((threadKey2.A1L() || threadKey2.A1P() || threadKey2.A1H()) && (threadSummary = this.A04.A02) != null && (threadParticipantA03 = C2P5.A03(threadSummary, userKey)) != null && (participantInfo = threadParticipantA03.A05) != null && c7tk != null)) {
                TypingAttributionData typingAttributionData = c7tk.A01;
                MessagePlatformPersona messagePlatformPersona = c7tk.A00;
                C201399h5 c201399h5 = new C201399h5();
                c201399h5.A00 = participantInfo;
                c201399h5.A02 = typingAttributionData;
                c201399h5.A01 = messagePlatformPersona;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c201399h5;
            }
        }
        return null;
    }

    public static final C201399h5 A01(C7TK c7tk, UserKey userKey) {
        if (c7tk == null) {
            return null;
        }
        AbstractC40221pF abstractC40221pF = ParticipantInfo.A0R;
        C1CS c1cs = C1CS.A04;
        C79113lz c79113lz = new C79113lz();
        c79113lz.A0C = c1cs;
        c79113lz.A0A = userKey;
        ParticipantInfo participantInfoA00 = c79113lz.A00();
        TypingAttributionData typingAttributionData = c7tk.A01;
        MessagePlatformPersona messagePlatformPersona = c7tk.A00;
        C201399h5 c201399h5 = new C201399h5();
        c201399h5.A00 = participantInfoA00;
        c201399h5.A02 = typingAttributionData;
        c201399h5.A01 = messagePlatformPersona;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c201399h5;
    }

    private final C201399h5 A02(UserKey userKey) {
        ThreadKey threadKey;
        C7TK c7tk;
        C56K c56k = (C56K) this.A05.get(userKey);
        if (c56k == null || (threadKey = this.A00) == null || (c7tk = (C7TK) c56k.A05.get(threadKey)) == null) {
            return null;
        }
        ThreadKey threadKey2 = this.A00;
        ParticipantInfo participantInfo = null;
        if (threadKey2 != null && ((ThreadKey.A0q(threadKey2) || ThreadKey.A0k(threadKey2)) && (participantInfo = this.A03.A00) != null && !C24750yX.areEqual(participantInfo.A0G, userKey))) {
            return A01(c7tk, userKey);
        }
        TypingAttributionData typingAttributionData = c7tk.A01;
        MessagePlatformPersona messagePlatformPersona = c7tk.A00;
        C201399h5 c201399h5 = new C201399h5();
        c201399h5.A00 = participantInfo;
        c201399h5.A02 = typingAttributionData;
        c201399h5.A01 = messagePlatformPersona;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c201399h5;
    }

    public final ArrayList A03(FbUserSession fbUserSession) {
        ArrayList arrayList = new ArrayList();
        ThreadKey threadKey = this.A00;
        if (threadKey != null) {
            if (threadKey.A1L() || threadKey.A1P() || threadKey.A1H()) {
                ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36310482449793403L);
            }
            Map map = this.A05;
            if (!map.isEmpty()) {
                UserKey userKey = (UserKey) AnonymousClass001.A13(AnonymousClass001.A12(map)).getKey();
                if (ThreadKey.A0q(threadKey) || ThreadKey.A0k(threadKey)) {
                    C201399h5 c201399h5A02 = A02(userKey);
                    if (c201399h5A02 != null) {
                        arrayList.add(c201399h5A02);
                    }
                } else {
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        C201399h5 c201399h5A00 = A00(fbUserSession, (UserKey) AnonymousClass001.A13(itA12).getKey());
                        if (c201399h5A00 != null) {
                            arrayList.add(c201399h5A00);
                        }
                    }
                    if ((threadKey.A1L() || threadKey.A1P() || threadKey.A1H()) && !arrayList.isEmpty()) {
                        if (!C18N.A1V(C1DO.A0A, C1CO.A08(), 36310482449793403L)) {
                            return AnonymousClass001.A0t();
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0061 A[PHI: r5
      0x0061: PHI (r5v2 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:41:0x0012, B:39:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        boolean z;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        if (fbUserSession != null) {
            if (threadSummary == null || (threadKey2 = this.A00) == null) {
                z = true;
                threadKey = threadSummary == null ? null : threadSummary.A0i;
            } else {
                z = false;
                if (!threadKey2.equals(threadSummary.A0i)) {
                }
            }
            this.A00 = threadKey;
            this.A03.A06(fbUserSession, ((C5TM) C1C7.A02(null, fbUserSession, 65584)).A04(threadSummary));
            C136126Zs c136126Zs = this.A04;
            c136126Zs.A02 = threadSummary;
            ThreadKey threadKey3 = threadSummary != null ? threadSummary.A0i : null;
            c136126Zs.A00 = threadKey3;
            ThreadKey threadKey4 = c136126Zs.A03 ? threadKey3 : null;
            if (!C24750yX.areEqual(c136126Zs.A01, threadKey4)) {
                ThreadKey threadKey5 = c136126Zs.A01;
                if (threadKey5 != null) {
                    c136126Zs.A04.CpA(threadKey5, ((C79H) c136126Zs).A01);
                }
                c136126Zs.A01 = threadKey4;
                if (threadKey4 != null) {
                    c136126Zs.A04.A6v(threadKey4, ((C79H) c136126Zs).A01);
                }
            }
            if (z) {
                this.A05.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x002c A[PHI: r6 r7
      0x002c: PHI (r6v3 boolean) = (r6v1 boolean), (r6v4 boolean) binds: [B:66:0x002a, B:92:0x006f] A[DONT_GENERATE, DONT_INLINE]
      0x002c: PHI (r7v2 boolean) = (r7v0 boolean), (r7v3 boolean) binds: [B:66:0x002a, B:92:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x006e A[PHI: r6
      0x006e: PHI (r6v4 boolean) = (r6v0 boolean), (r6v5 boolean) binds: [B:89:0x006b, B:63:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(FbUserSession fbUserSession, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        C136126Zs c136126Zs;
        ThreadKey threadKey;
        C24750yX.A0G(fbUserSession, 0);
        ThreadKey threadKey2 = this.A00;
        if (threadKey2 != null) {
            boolean z5 = true;
            if (!z || (!ThreadKey.A0q(threadKey2) && !ThreadKey.A0k(threadKey2))) {
                z2 = false;
                if (!z) {
                    z3 = false;
                    if (z) {
                        z4 = threadKey2.A1H();
                    }
                }
                this.A03.A07(fbUserSession, z2);
                c136126Zs = this.A04;
                if (!z3 && !z4) {
                    z5 = false;
                }
                c136126Zs.A03 = z5;
                threadKey = z5 ? c136126Zs.A00 : null;
                if (!C24750yX.areEqual(c136126Zs.A01, threadKey)) {
                    ThreadKey threadKey3 = c136126Zs.A01;
                    if (threadKey3 != null) {
                        c136126Zs.A04.CpA(threadKey3, ((C79H) c136126Zs).A01);
                    }
                    c136126Zs.A01 = threadKey;
                    if (threadKey != null) {
                        c136126Zs.A04.A6v(threadKey, ((C79H) c136126Zs).A01);
                    }
                }
                if (!z2 || z3 || z4) {
                    return;
                }
                this.A05.clear();
                return;
            }
            z2 = true;
            if (threadKey2.A1L() || threadKey2.A1P()) {
                z3 = true;
            }
            if (threadKey2.A1H()) {
            }
            this.A03.A07(fbUserSession, z2);
            c136126Zs = this.A04;
            if (!z3) {
                z5 = false;
            }
            c136126Zs.A03 = z5;
            if (z5) {
            }
            if (!C24750yX.areEqual(c136126Zs.A01, threadKey)) {
            }
            if (z2) {
            }
        }
    }

    public final boolean A06() {
        Map map = this.A05;
        if (map.isEmpty()) {
            return false;
        }
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            if (((C56K) C18P.A0g(itA12)).A00(this.A00)) {
                return true;
            }
        }
        return false;
    }
}
