package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.reactions.model.Reaction;

/* renamed from: X.7sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167487sb implements InterfaceC22130AgG {
    public final C273418w A00;
    public final C273418w A01;
    public final InterfaceC875945w A02;
    public final Context A03;
    public final FbUserSession A04;
    public final MailboxCallback A05;
    public final C167537sg A06;
    public final C148706wT A07;
    public final InterfaceC36410HRk A08;
    public final HeterogeneousMap A09;
    public final boolean A0A;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C167487sb(Context context, FbUserSession fbUserSession, C148706wT c148706wT, InterfaceC36410HRk interfaceC36410HRk, InterfaceC875945w interfaceC875945w, HeterogeneousMap heterogeneousMap) {
        boolean z;
        C24750yX.A0G(context, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(interfaceC36410HRk, 4);
        C24750yX.A0G(heterogeneousMap, 5);
        this.A07 = c148706wT;
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A08 = interfaceC36410HRk;
        this.A09 = heterogeneousMap;
        this.A02 = interfaceC875945w;
        C273318u.A05(context, 68531);
        this.A06 = new C167537sg(context, fbUserSession, c148706wT, interfaceC36410HRk, heterogeneousMap);
        this.A01 = C273518x.A00(68537);
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 99767);
        ThreadKey threadKey = c148706wT.A00;
        if (!threadKey.A1H()) {
            z = threadKey.A18() ? false : true;
        }
        this.A0A = z;
        this.A05 = new C22406Al6(this, 19);
    }

    @Override // p000X.InterfaceC22130AgG
    public void A7R(Capabilities capabilities, Reaction reaction, Long l, Long l2, String str) {
        C24750yX.A0G(str, 0);
        if (capabilities != null && l2 != null) {
            C1281061o c1281061o = (C1281061o) this.A01.A00.get();
            FbUserSession fbUserSession = this.A04;
            ThreadKey threadKey = this.A07.A00;
            if (c1281061o.A02(fbUserSession, threadKey, capabilities)) {
                long jA01 = AbstractC76803hP.A01(fbUserSession);
                long jA0x = threadKey.A0x();
                long jLongValue = l2.longValue();
                String str2 = reaction.A01;
                AbstractC47395MhQ.A00(AFG.A00, this.A05, (C46268LvK) C273418w.A0D(this.A00), C0RG.A00, str, str2, jA01, jA0x, jLongValue, this.A0A);
                return;
            }
        }
        this.A06.A7R(capabilities, reaction, l, l2, str);
    }

    @Override // p000X.InterfaceC22130AgG
    public void CpV(Capabilities capabilities, Long l, String str, String str2) {
        C24750yX.A0I(str, str2);
        if (capabilities != null && l != null) {
            C1281061o c1281061o = (C1281061o) C273418w.A0D(this.A01);
            FbUserSession fbUserSession = this.A04;
            ThreadKey threadKey = this.A07.A00;
            if (c1281061o.A02(fbUserSession, threadKey, capabilities)) {
                long jA01 = AbstractC76803hP.A01(fbUserSession);
                long jA0x = threadKey.A0x();
                long jLongValue = l.longValue();
                AbstractC47395MhQ.A00(AFH.A00, this.A05, (C46268LvK) C273418w.A0D(this.A00), C0RG.A0C, str, str2, jA01, jA0x, jLongValue, this.A0A);
                return;
            }
        }
        this.A06.CpV(capabilities, l, str, str2);
    }
}
