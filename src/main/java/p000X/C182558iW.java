package p000X;

import androidx.lifecycle.Lifecycle;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8iW */
/* loaded from: classes5.dex */
public final class C182558iW {
    public final C0M4 A00 = C273518x.A00(65727);
    public final C182568iX A01;
    public final C1Ae A02;

    public C182558iW(C1Ae c1Ae) {
        this.A02 = c1Ae;
        this.A01 = (C182568iX) AbstractC272018e.A09(c1Ae.A00.A00, 66984);
    }

    public static final C8iY A00(Lifecycle lifecycle, C182558iW c182558iW, ThreadKey threadKey) {
        C24750yX.A0G(lifecycle, 5);
        return new C8iY(lifecycle, c182558iW.A00, c182558iW.A01, threadKey, 4);
    }
}
