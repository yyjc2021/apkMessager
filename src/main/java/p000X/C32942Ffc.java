package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Ffc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32942Ffc {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public ThreadKey A04;
    public String A05;
    public C0K4 A06;

    public final int A00() {
        ThreadKey threadKey = this.A04;
        if (threadKey == null || threadKey.A15()) {
            return -1;
        }
        String str = this.A05;
        if (!C24750yX.areEqual(str, "FORWARD_PHOTO") && !C24750yX.areEqual(str, "FORWARD_VIDEO")) {
            return -1;
        }
        C273418w.A0G(this.A03);
        return C18N.A08(C1CO.A0A(this.A00), 36602205217822867L);
    }
}
