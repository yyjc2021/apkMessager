package p000X;

import java.util.BitSet;

/* renamed from: X.Amm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22508Amm extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22507Aml A01;
    public final BitSet A02;
    public final String[] A03;

    public C22508Amm(C41681s6 c41681s6, C22507Aml c22507Aml) {
        super(c22507Aml, c41681s6, 0, 0);
        this.A03 = new String[]{"canToggleAlbums", "fbUserSession", "isAlbumListShowing", "showAlbumToggle", "titleText"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        this.A02 = bitSetA1D;
        this.A01 = c22507Aml;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}
