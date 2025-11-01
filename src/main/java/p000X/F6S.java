package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class F6S extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;

    public static H5C A00(C32390FEs c32390FEs) {
        int i = c32390FEs.setField_;
        if (i == 1) {
            return (H5C) C32390FEs.A00(c32390FEs, 1);
        }
        if (i == 2) {
            return ((H4F) C32390FEs.A00(c32390FEs, 2)).message;
        }
        throw AnonymousClass001.A0q("No message found in DeltaPowerUpMessage");
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        ECJ.A0N(this.A03).A08(ECG.A0a(bundle), AbstractC35722Gzq.A0N(c34199GCc.A02), c34199GCc.A00);
    }
}
