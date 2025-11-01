package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANX implements InterfaceC165467o1 {
    public Integer A00;
    public final ThreadKey A01;
    public final InterfaceC21901AcL A02;
    public final FbUserSession A03;
    public final C78C A04;
    public final InterfaceC22182AhB A05;
    public final C5O2 A06;

    @NeverInline
    public ANX(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC22182AhB interfaceC22182AhB, C5O2 c5o2) {
        AbstractC165637oT.A1P(threadKey, interfaceC22182AhB, fbUserSession);
        this.A01 = threadKey;
        this.A05 = interfaceC22182AhB;
        this.A06 = c5o2;
        this.A03 = fbUserSession;
        this.A02 = EnumC149266xR.A0f;
        this.A04 = new C78C(threadKey);
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(c6ba, c1gb, interfaceC21908AcS);
        C24750yX.A0G(list, 5);
        if (this.A04.BZY(interfaceC21908AcS, i)) {
            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
            InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
            C5O2 c5o2 = this.A06;
            C6CX c6cx = (C6CX) c5o2.A02.get();
            if (c6cx == null) {
                c6cx = C6CX.A01;
            }
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            C6Ed c6Ed = (C6Ed) c6cx.A00.get(abstractC187088rA.A08);
            if (c6Ed == null) {
                c6Ed = C6Ed.A03;
            }
            C61Y c61y = c5o2.A01;
            C24750yX.A0G(c61y, 2);
            C201049gH c201049gH = new C201049gH();
            c201049gH.A01 = c5o2;
            c201049gH.A00 = c61y;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Context contextA00 = C41681s6.A00(c44101wk);
            FbUserSession fbUserSession = this.A03;
            ThreadKey threadKey = this.A01;
            C21386AKm c21386AKm = new C21386AKm();
            c21386AKm.A00 = contextA00;
            c21386AKm.A01 = fbUserSession;
            c21386AKm.A06 = interfaceC164647mX;
            c21386AKm.A05 = c6Ed;
            c21386AKm.A04 = c201049gH;
            c21386AKm.A03 = threadKey;
            c21386AKm.A02 = C273318u.A00(69321);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (c131016Ek.A01.A06) {
                Integer num = this.A00;
                Integer num2 = c6Ed.A00;
                if (num != num2) {
                    this.A00 = num2;
                    C271918d c271918dA00 = C271918d.A00(69321);
                    Integer num3 = C0RG.A0Y;
                    boolean zA1W = C18O.A1W(num2, num3);
                    if (num2 == C0RG.A0N) {
                        c271918dA00.get();
                        A2F.A00(fbUserSession, threadKey, num3);
                    } else {
                        if (num2 == C0RG.A0C) {
                            num3 = C0RG.A0u;
                        } else if (num2 == C0RG.A01) {
                            num3 = C0RG.A1G;
                        } else if (zA1W) {
                            num3 = C0RG.A1O;
                        }
                        c271918dA00.get();
                        A2F.A00(fbUserSession, threadKey, num3);
                    }
                }
                return AbstractC165607oQ.A0X(C26D.A00(c44101wk), new C188528ud(contextA00, c1gb, c21386AKm, this.A05, interfaceC164647mX, interfaceC21908AcS, abstractC187088rA.A0F ? C28u.FLEX_END : C28u.FLEX_START, 2132344848, C01882._name_removed__res_0x7f190009));
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A02;
    }
}
