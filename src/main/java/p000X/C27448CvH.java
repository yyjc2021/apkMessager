package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.CvH */
/* loaded from: classes6.dex */
public final class C27448CvH {
    public final NPR A00 = (NPR) C272118f.A01(132785);

    public BYB A00(FbUserSession fbUserSession, C41681s6 c41681s6, String str) {
        BYB bybA05 = C25383Bvj.A05(c41681s6);
        C25383Bvj c25383Bvj = bybA05.A01;
        c25383Bvj.A00 = fbUserSession;
        BitSet bitSet = bybA05.A02;
        bitSet.set(0);
        c25383Bvj.A01 = str;
        bitSet.set(1);
        return bybA05;
    }
}
