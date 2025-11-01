package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* loaded from: classes6.dex */
public final class Da5 implements InterfaceC30531Og {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public ThreadKey A03;
    public EnumC28021Bz A04;
    public HeterogeneousMap A05;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3, types: [int] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.Azt] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.Azu] */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C2J8 c2j8A0d;
        int i;
        String strA0n;
        C2ON c2onA00;
        EnumC77263iL enumC77263iLA00;
        boolean z;
        CNW cnw;
        ?? r18;
        int i2;
        ?? r182;
        boolean zA0V = C24750yX.A0V(interfaceC872644c, str);
        int iHashCode = str.hashCode();
        if (iHashCode == -1299397666) {
            if (str.equals("com.facebook.xapp.messaging.aibot.logging.events.OnSwipeDownFromAiNullState")) {
                c2j8A0d = AbstractC22357AkI.A0d(this.A02);
                FbUserSession fbUserSession = this.A01;
                HeterogeneousMap heterogeneousMap = this.A05;
                C24750yX.A0G(heterogeneousMap, 0);
                i = !AbstractC22361AkM.A1Z(ThreadViewAiBotParamsMetadata.A10, heterogeneousMap) ? 1 : 0;
                ThreadKey threadKey = this.A03;
                strA0n = AbstractC93744aC.A0n(threadKey);
                c2onA00 = AbstractC70593Md.A00(this.A04);
                C24750yX.A0G(fbUserSession, 0);
                enumC77263iLA00 = C2J9.A00(threadKey);
                z = false;
                cnw = null;
                r18 = 4;
                i2 = 16;
                r182 = r18;
            }
            throw C18P.A0c(str);
        }
        if (iHashCode != -1119406006) {
            if (iHashCode == 294638230 && str.equals("com.facebook.xapp.messaging.aibot.logging.events.OnAINuxInlineDisclosureImpression")) {
                c2j8A0d = AbstractC22357AkI.A0d(this.A02);
                FbUserSession fbUserSession2 = this.A01;
                HeterogeneousMap heterogeneousMap2 = this.A05;
                C24750yX.A0G(heterogeneousMap2, 0);
                i = !AbstractC22361AkM.A1Z(ThreadViewAiBotParamsMetadata.A10, heterogeneousMap2) ? 1 : 0;
                ThreadKey threadKey2 = this.A03;
                c2onA00 = AbstractC70593Md.A00(this.A04);
                C24750yX.A0G(fbUserSession2, 0);
                enumC77263iLA00 = C2J9.A00(threadKey2);
                strA0n = threadKey2 != null ? AbstractC93744aC.A0n(threadKey2) : null;
                z = false;
                cnw = null;
                i2 = 19;
                r182 = zA0V;
            }
        } else if (str.equals("com.facebook.xapp.messaging.aibot.logging.events.OnNullStateVisible")) {
            c2j8A0d = AbstractC22357AkI.A0d(this.A02);
            FbUserSession fbUserSession3 = this.A01;
            HeterogeneousMap heterogeneousMap3 = this.A05;
            C24750yX.A0G(heterogeneousMap3, 0);
            i = !AbstractC22361AkM.A1Z(ThreadViewAiBotParamsMetadata.A10, heterogeneousMap3) ? 1 : 0;
            ThreadKey threadKey3 = this.A03;
            strA0n = AbstractC93744aC.A0n(threadKey3);
            c2onA00 = AbstractC70593Md.A00(this.A04);
            C24750yX.A0G(fbUserSession3, 0);
            enumC77263iLA00 = C2J9.A00(threadKey3);
            z = false;
            cnw = null;
            r18 = zA0V;
            i2 = 16;
            r182 = r18;
        }
        throw C18P.A0c(str);
        C2J8.A04(c2onA00, cnw, enumC77263iLA00, cnw, cnw, c2j8A0d, z, cnw, strA0n, cnw, cnw, cnw, cnw, cnw, r182, i2, i);
    }
}
