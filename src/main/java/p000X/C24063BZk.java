package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.BZk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24063BZk extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25376Bvc A01;
    public BitSet A02;
    public String[] A03;

    public static C25376Bvc A06(FbUserSession fbUserSession, C41681s6 c41681s6, C1087058r c1087058r, int i) {
        C24063BZk c24063BZkA05 = C25376Bvc.A05(c41681s6);
        C25376Bvc c25376Bvc = c24063BZkA05.A01;
        c25376Bvc.A00 = fbUserSession;
        BitSet bitSet = c24063BZkA05.A02;
        bitSet.set(i);
        c25376Bvc.A01 = c1087058r;
        bitSet.set(1);
        return c24063BZkA05.A2N();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C25376Bvc A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A01;
    }
}
