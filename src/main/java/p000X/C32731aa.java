package p000X;

import com.google.firebase.iid.FirebaseInstanceId;
import redex.C$StoreFenceHelper;

/* renamed from: X.1aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C32731aa implements InterfaceC89484Fk {
    public static final InterfaceC89484Fk A00 = new C32731aa();

    @Override // p000X.InterfaceC89484Fk
    public final Object AJE(C49Z c49z) {
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) c49z.A02(FirebaseInstanceId.class);
        C32661aR c32661aR = new C32661aR();
        c32661aR.A00 = firebaseInstanceId;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32661aR;
    }
}
