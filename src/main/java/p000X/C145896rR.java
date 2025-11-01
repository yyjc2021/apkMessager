package p000X;

import android.net.Uri;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ExecutionException;

/* renamed from: X.6rR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145896rR implements InterfaceC163247k8 {
    public static final C145896rR A00 = new C145896rR();

    @Override // p000X.InterfaceC163247k8
    public ImmutableList BMI(InterfaceC78183kB interfaceC78183kB) throws ExecutionException, InterruptedException {
        Object obj;
        ImmutableList immutableListBMX;
        InterfaceC76023eN interfaceC76023eNB7i = interfaceC78183kB.B7i();
        if (interfaceC76023eNB7i == null || (immutableListBMX = interfaceC78183kB.BMX()) == null || immutableListBMX.isEmpty()) {
            obj = Uri.EMPTY;
        } else {
            try {
                obj = interfaceC76023eNB7i.ATr(((UserKey) AbstractC12100Xa.A0U(immutableListBMX)).f3830id).get();
            } catch (InterruptedException | ExecutionException unused) {
                obj = Uri.EMPTY;
            }
        }
        return AbstractC93734aB.A0y(obj);
    }
}
