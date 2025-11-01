package p000X;

import java.util.BitSet;

/* renamed from: X.An3 */
/* loaded from: classes6.dex */
public final class C22525An3 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22521Amz A01;
    public final BitSet A02;
    public final String[] A03;

    public C22525An3(C41681s6 c41681s6, C22521Amz c22521Amz) {
        super(c22521Amz, c41681s6, 0, 0);
        this.A03 = new String[]{"animatedReactionsEnabled", "currentUserReactions", "customReactionIconHandler", "fbUserSession", "isAuthorViewer", "message", "messageId", "reactionsBarBackgroundColor", "reactionsBarInteractor", "reactionsList", "selectedReactionBackgroundColor", "shouldUseContextMenu", "soundManager", "viewPositionPx"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(14);
        this.A02 = bitSetA1D;
        this.A01 = c22521Amz;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 14);
        return this.A01;
    }
}
