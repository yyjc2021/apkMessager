package p000X;

import com.facebook.auth.protocol.UserTypeResult;
import com.facebook.common.callercontext.CallerContextable;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OHS implements Callable, CallerContextable {
    public static final String __redex_internal_original_name = "AuthOperations$DetermineUserTypeOperation";
    public final String A00;
    public final String A01;
    public final /* synthetic */ NjO A02;

    public OHS(NjO njO, String str, String str2) {
        this.A02 = njO;
        this.A01 = str;
        this.A00 = str2;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public UserTypeResult call() {
        String str = this.A01;
        String str2 = this.A00;
        C46793MPz c46793MPz = new C46793MPz();
        c46793MPz.A01 = str;
        c46793MPz.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return (UserTypeResult) AbstractC44813L6s.A0Y(this.A02.A0F, AbstractC44812L6r.A0W(), this, c46793MPz);
    }
}
