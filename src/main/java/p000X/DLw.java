package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.sticker.repository.messaging.artifacto.AvatarStickerArtifactoMediator;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DLw implements InterfaceC36287HMn {

    /* renamed from: $t */
    public final int f1244$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public DLw(Object obj, Object obj2, int i) {
        this.f1244$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x019f  */
    @Override // p000X.InterfaceC36287HMn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CQJ(ThreadSummary threadSummary) {
        List list;
        boolean z;
        boolean z2;
        boolean z3;
        Capabilities capabilities;
        Capabilities capabilities2;
        switch (this.f1244$t) {
            case 0:
                Object obj = null;
                if (threadSummary == null || (list = threadSummary.A1B) == null) {
                    list = C17700kr.A00;
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = AbstractC93734aB.A0j(it).A05.A0G.f3830id;
                    if (str != null) {
                        arrayListA0t.add(str);
                    }
                }
                AvatarStickerArtifactoMediator avatarStickerArtifactoMediator = (AvatarStickerArtifactoMediator) this.A01;
                Iterator it2 = arrayListA0t.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        if (!C24750yX.areEqual(next, avatarStickerArtifactoMediator.A04)) {
                            obj = next;
                        }
                    }
                }
                ((InterfaceC09350Kg) this.A00).resumeWith(obj);
                return;
            case 1:
                if (threadSummary != null) {
                    ECS ecs = (ECS) this.A00;
                    Da4 da4 = (Da4) this.A01;
                    C2MQ c2mq = new C2MQ(threadSummary);
                    c2mq.A1X = ecs.mResultSet.getNullableLong(0, 14);
                    c2mq.A1W = AbstractC22357AkI.A0h(ecs, 0);
                    c2mq.A28 = ecs.mResultSet.getBoolean(0, 18);
                    ThreadSummary threadSummary2 = new ThreadSummary(c2mq);
                    FbUserSession fbUserSession = da4.A01;
                    AbstractC140736iB.A00(da4.A00, fbUserSession, threadSummary2);
                    AbstractC171637zj.A01(fbUserSession, da4.A02, null, 1151);
                    C0X0 c0x0BjJ = da4.A04.BjJ();
                    if (c0x0BjJ != null) {
                        AbstractC22358AkJ.A10().execute(new RunnableC28871Di8(c0x0BjJ, new InterstitialTrigger(1151, (String) null), AbstractC140736iB.A00(da4.A00, da4.A01, threadSummary2), C273518x.A00(68137), da4));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                if (threadSummary != null) {
                    C25198Bs3 c25198Bs3 = (C25198Bs3) this.A01;
                    User user = c25198Bs3.A0A;
                    String str2 = user.A17;
                    C2MG c2mgA02 = ((C113355Tl) AbstractC272018e.A05(100163)).A02(threadSummary, C18N.A0a(str2));
                    Fh9 fh9 = (Fh9) C273418w.A0D(c25198Bs3.A05);
                    FbUserSession fbUserSession2 = c25198Bs3.A02;
                    Integer num = ((Fh9) C273418w.A0D(c25198Bs3.A05)).A01(fbUserSession2, c2mgA02, threadSummary, AbstractC22356AkH.A1Y(c25198Bs3.A02, c25198Bs3.A0A.A17)) ? C0RG.A01 : fh9.A02(c2mgA02, threadSummary, user, AbstractC22356AkH.A1Y(fbUserSession2, c25198Bs3.A0A.A17)) ? C0RG.A00 : C0RG.A0C;
                    if (C25198Bs3.A05(c25198Bs3)) {
                        z2 = C25198Bs3.A06(c25198Bs3, threadSummary);
                    }
                    if (C25198Bs3.A05(c25198Bs3) && C18P.A1P(66156) && c25198Bs3.A0A.A02() == C2MA.NOT_BLOCKED && !((C4IH) C273418w.A0D(c25198Bs3.A04)).A03(C5T5.A02(threadSummary))) {
                        z3 = true;
                        if (AbstractC22356AkH.A1Y(c25198Bs3.A02, c25198Bs3.A0A.A17)) {
                        }
                    } else {
                        z3 = false;
                    }
                    AnonymousClass655 anonymousClass655 = (AnonymousClass655) this.A00;
                    MigColorScheme migColorScheme = c25198Bs3.A09;
                    C27648CzJ c27648CzJ = c25198Bs3.A06;
                    EnumC131656Hr enumC131656Hr = c25198Bs3.A01;
                    long jA09 = AbstractC93734aB.A09(str2);
                    String str3 = c25198Bs3.A0B;
                    AbstractC22363AkO.A1U(fbUserSession2, migColorScheme, c27648CzJ, num);
                    C24750yX.A0G(enumC131656Hr, 7);
                    C25085BqE c25085BqE = new C25085BqE();
                    c25085BqE.A02 = fbUserSession2;
                    c25085BqE.A04 = migColorScheme;
                    c25085BqE.A03 = c27648CzJ;
                    c25085BqE.A05 = num;
                    c25085BqE.A07 = z2;
                    c25085BqE.A08 = z3;
                    c25085BqE.A01 = enumC131656Hr;
                    c25085BqE.A00 = jA09;
                    c25085BqE.A06 = str3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AnonymousClass655.A00(c25085BqE, anonymousClass655, null, false);
                    return;
                }
                return;
            case 3:
                C03G c03g = (C03G) this.A00;
                ThreadKey threadKey = ((C23361B5h) this.A01).A02;
                if (threadKey == null) {
                    AbstractC22352AkD.A13();
                    throw C0RU.createAndThrow();
                }
                c03g.element = C2P5.A05(threadKey, threadSummary);
                return;
            case 4:
                C22604AoN c22604AoN = (C22604AoN) this.A01;
                if (threadSummary != null) {
                    z = ((C2NJ) AbstractC165617oR.A0o(this.A00)).A0C(threadSummary).booleanValue();
                }
                c22604AoN.A01 = z;
                return;
            case 5:
                C22588Ao7 c22588Ao7 = (C22588Ao7) this.A01;
                c22588Ao7.A00 = true;
                if (threadSummary == null || (capabilities = threadSummary.A13) == null || !capabilities.A00(23)) {
                    return;
                }
                c22588Ao7.A02 = true;
                if (c22588Ao7.A01) {
                    C22588Ao7.A00(c22588Ao7, (FbSharedPreferences) this.A00);
                    return;
                }
                return;
            default:
                C28440Dad c28440Dad = (C28440Dad) this.A01;
                C28051Cd c28051Cd = C28440Dad.A06;
                c28440Dad.A00 = true;
                if (threadSummary == null || (capabilities2 = threadSummary.A13) == null || !capabilities2.A00(23)) {
                    return;
                }
                c28440Dad.A02 = true;
                if (c28440Dad.A01) {
                    C28440Dad.A00(c28440Dad, (FbSharedPreferences) this.A00);
                    return;
                }
                return;
        }
    }
}
