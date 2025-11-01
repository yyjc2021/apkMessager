package p000X;

import com.facebook.stickers.model.StickerPack;
import java.util.List;

/* renamed from: X.CGm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25844CGm extends AbstractC22426AlQ {
    public final StickerPack A00;
    public final List A01;
    public final boolean A02;

    public C25844CGm(C25840CGi c25840CGi) {
        super(c25840CGi);
        this.A02 = c25840CGi.A02;
        this.A01 = c25840CGi.A01;
        this.A00 = c25840CGi.A00;
    }

    @Override // p000X.AbstractC22426AlQ
    public boolean equals(Object obj) {
        if (!(obj instanceof C25844CGm) || !super.equals(obj)) {
            return false;
        }
        C25844CGm c25844CGm = (C25844CGm) obj;
        return this.A02 == c25844CGm.A02 && C24750yX.areEqual(this.A01, c25844CGm.A01);
    }

    @Override // p000X.AbstractC22426AlQ
    public int hashCode() {
        int iA00 = AbstractC93734aB.A00(super.hashCode() * 31, this.A02);
        List list = this.A01;
        int iHashCode = iA00 + (list != null ? list.hashCode() : 0);
        StickerPack stickerPack = this.A00;
        return iHashCode + (stickerPack != null ? stickerPack.hashCode() : 0);
    }
}
