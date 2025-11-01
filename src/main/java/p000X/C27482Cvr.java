package p000X;

import com.facebook.proxygen.LigerHttpResponseHandler;
import java.io.File;
import java.util.List;

/* renamed from: X.Cvr */
/* loaded from: classes6.dex */
public final class C27482Cvr {
    public C273418w A00;
    public C273418w A01;

    public static final String A00(C22645Ap7 c22645Ap7) {
        List list = c22645Ap7.A0K;
        return C18O.A0j("_", AbstractC16250gj.A1H(c22645Ap7.A0H, c22645Ap7.A0I, list.isEmpty() ? LigerHttpResponseHandler.DEFAULT_REASON : C18O.A0j("-", list, null)), null);
    }

    public final Object A01(C22645Ap7 c22645Ap7, EnumC25881CIb enumC25881CIb, File file, InterfaceC09350Kg interfaceC09350Kg) {
        return AbstractC42831uN.A00(interfaceC09350Kg, new C22684Apk(c22645Ap7, this, file, enumC25881CIb, (InterfaceC09350Kg) null, 9, 42));
    }
}
