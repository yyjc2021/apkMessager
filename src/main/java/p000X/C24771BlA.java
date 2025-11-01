package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.publicchats.prompts.PromptResponseEntryReactionOverlayFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.util.BitSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.BlA */
/* loaded from: classes6.dex */
public final class C24771BlA extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public PromptResponseEntryReactionOverlayFragment A03;
    public MigColorScheme A04;
    public BQR A05;
    public List A06;
    public boolean A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        BZ1 bz1A05 = C22524An2.A05(c41681s6A0N);
        FbUserSession fbUserSession = this.A02;
        bz1A05.A01.A05 = fbUserSession;
        bz1A05.A02.set(5);
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A04;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        BQR bqr = this.A05;
        boolean z = this.A08;
        PromptResponseEntryReactionOverlayFragment promptResponseEntryReactionOverlayFragment = this.A03;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(bqr, 2);
        C24750yX.A0G(promptResponseEntryReactionOverlayFragment, 5);
        C24525BhC c24525BhC = new C24525BhC();
        c24525BhC.A00 = fbUserSession;
        c24525BhC.A03 = bqr;
        c24525BhC.A02 = migColorScheme;
        c24525BhC.A04 = z;
        c24525BhC.A01 = promptResponseEntryReactionOverlayFragment;
        bz1A05.A01.A06 = AbstractC22358AkJ.A0S(c24525BhC, c41681s6A0N, c2h4A0V, c29xA0d).makeShallowCopy();
        BitSet bitSet = bz1A05.A02;
        bitSet.set(0);
        bz1A05.A01.A00 = 0;
        bitSet.set(1);
        String str = bqr.A02.A02;
        Set singletonImmutableSet = str != null ? new SingletonImmutableSet(str) : RegularImmutableSet.A05;
        C22524An2 c22524An2 = bz1A05.A01;
        c22524An2.A0E = singletonImmutableSet;
        BitSet bitSet2 = bz1A05.A02;
        bitSet2.set(4);
        c22524An2.A08 = null;
        c22524An2.A0C = bqr.A04;
        bitSet2.set(7);
        c22524An2.A09 = null;
        int iAeB = migColorScheme.AeB();
        C22524An2 c22524An22 = bz1A05.A01;
        c22524An22.A02 = iAeB;
        BitSet bitSet3 = bz1A05.A02;
        bitSet3.set(8);
        c22524An22.A0A = promptResponseEntryReactionOverlayFragment;
        bitSet3.set(9);
        c22524An22.A0D = this.A06;
        bitSet3.set(11);
        int iBCk = migColorScheme.BCk();
        C22524An2 c22524An23 = bz1A05.A01;
        c22524An23.A04 = iBCk;
        BitSet bitSet4 = bz1A05.A02;
        bitSet4.set(12);
        c22524An23.A03 = this.A01;
        bitSet4.set(10);
        c22524An23.A0B = null;
        c22524An23.A0G = bqr.A07;
        bitSet4.set(6);
        c22524An23.A0I = false;
        bitSet4.set(14);
        c22524An23.A0F = this.A07;
        bitSet4.set(2);
        c22524An23.A01 = this.A00;
        bitSet4.set(3);
        c22524An23.A0H = true;
        bitSet4.set(13);
        C22524An2 c22524An2A2N = bz1A05.A2N();
        C24750yX.A0C(c22524An2A2N);
        return c22524An2A2N;
    }
}
