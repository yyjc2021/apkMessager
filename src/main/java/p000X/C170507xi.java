package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewQuickReplyTrayParamsMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.7xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170507xi implements InterfaceC165467o1 {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final MigColorScheme A02;
    public final InterfaceC22548AnS A03;
    public final C4H5 A04;
    public final InterfaceC21901AcL A05;
    public final InterfaceC22348Ak9 A06;
    public final boolean A07;
    public final boolean A08;
    public final C34781ei A09;
    public final C170517xj A0A;
    public final HeterogeneousMap A0B;

    public C170507xi(FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, InterfaceC22548AnS interfaceC22548AnS, C4H5 c4h5, HeterogeneousMap heterogeneousMap, InterfaceC22348Ak9 interfaceC22348Ak9, boolean z, boolean z2) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(heterogeneousMap, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(interfaceC22548AnS, 4);
        C24750yX.A0G(c4h5, 5);
        C24750yX.A0G(migColorScheme, 6);
        C24750yX.A0G(interfaceC22348Ak9, 7);
        this.A01 = threadKey;
        this.A0B = heterogeneousMap;
        this.A00 = fbUserSession;
        this.A03 = interfaceC22548AnS;
        this.A04 = c4h5;
        this.A02 = migColorScheme;
        this.A06 = interfaceC22348Ak9;
        this.A08 = z;
        this.A07 = z2;
        this.A05 = EnumC149266xR.A05;
        this.A0A = new C170517xj(fbUserSession, threadKey, heterogeneousMap);
        this.A09 = (C34781ei) C272118f.A01(67762);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r40v0, types: [X.EAx] */
    /* JADX WARN: Type inference failed for: r41v0, types: [X.51R] */
    /* JADX WARN: Type inference failed for: r42v0, types: [X.EBF] */
    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        Integer num;
        int iIntValue;
        C194919Hg c194919Hg;
        String str;
        List list2;
        C186398pv c186398pv;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list, 5);
        if (this.A0A.BZY(interfaceC21908AcS, i)) {
            Context context = c44101wk.A0C;
            C143036mS c143036mS = (C143036mS) AbstractC165607oQ.A13(context, 82658);
            FbUserSession fbUserSession = this.A00;
            C143036mS.A03(c143036mS);
            if (!(C34781ei.A04(fbUserSession) instanceof C5X2) || C143036mS.A04(c143036mS).A0I()) {
                C142756lz c142756lz = (C142756lz) ((C131016Ek) interfaceC21908AcS).A01.A01.A00(C142756lz.A01);
                ThreadViewQuickReplyTrayParamsMetadata threadViewQuickReplyTrayParamsMetadata = (ThreadViewQuickReplyTrayParamsMetadata) this.A0B.A00(ThreadViewQuickReplyTrayParamsMetadata.A02);
                if (threadViewQuickReplyTrayParamsMetadata == null || (num = threadViewQuickReplyTrayParamsMetadata.A00) == null) {
                    num = C0RG.A00;
                }
                C9YD c9yd = (num == C0RG.A01 || num == C0RG.A0C) ? C9YD.A03 : C9YD.A02;
                if (num.intValue() == 2) {
                    str = null;
                    c194919Hg = new C194919Hg(Float.valueOf(100.0f), null, null, null, null, null, null, 55.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8.0f, 8.0f, this.A03.CsH(C0RG.A0c), 0, 15, 0, 0, 2, 64025048, false, false, false, true);
                } else {
                    boolean z = this.A07;
                    if (this.A08) {
                        iIntValue = this.A02.B7S();
                    } else {
                        Number number = (Number) AbstractC12100Xa.A0X(this.A06.AqR(context));
                        iIntValue = number != null ? number.intValue() : this.A03.CsH(C0RG.A0F);
                    }
                    str = null;
                    c194919Hg = new C194919Hg(null, null, null, null, null, null, C34781ei.A0h(fbUserSession, this.A01) ? AbstractC182408iA.A01(context) : null, 60.0f, 0.0f, 8.0f, 8.0f, 0.0f, 0.0f, 0.0f, 0.0f, iIntValue, z ? 1 : 0, 0, 0, 0, 2, 66056668, false, false, false, false);
                }
                Integer num2 = num == C0RG.A0C ? 2132031096 : null;
                C26u c26uA01 = C26D.A01(c44101wk, str, 0);
                c26uA01.A2P(c1gb);
                if (c142756lz == null || (c186398pv = c142756lz.A00) == null || (list2 = (List) c186398pv.A00) == null) {
                    list2 = C17700kr.A00;
                }
                return AbstractC165607oQ.A0X(c26uA01, new C9OX(fbUserSession, c9yd, c194919Hg, this.A03, str, str, str, str, num2, str, list2, new C187458rp(this, 34), false, false, false, false, this.A08, false, false));
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A05;
    }
}
