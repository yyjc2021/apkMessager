package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.29S */
/* loaded from: classes2.dex */
public final class C29S {
    public final Context A00;
    public final C0M4 A03 = new C271818c(65723);
    public final C0M4 A02 = new C271818c(16618);
    public final C0M4 A01 = new C271818c(32910);

    public C29S() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    public void A00() {
        String strA00 = AbstractC76793hO.A00(6);
        C2R7 c2r7 = new C2R7("click");
        c2r7.A0E("pigeon_reserved_keyword_obj_id", strA00);
        c2r7.A0E("pigeon_reserved_keyword_obj_type", "android_button");
        C35291fi c35291fi = (C35291fi) this.A03.get();
        if (C66232zD.A00 == null) {
            synchronized (C66232zD.class) {
                if (C66232zD.A00 == null) {
                    C66232zD.A00 = new C66232zD(c35291fi);
                }
            }
        }
        C66232zD.A00.A03(c2r7);
    }
}
