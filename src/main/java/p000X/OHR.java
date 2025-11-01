package p000X;

import com.facebook.auth.protocol.InstagramPasswordCredentials;
import com.facebook.auth.protocol.UserTypeResult;
import com.facebook.common.callercontext.CallerContextable;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OHR implements Callable, CallerContextable {
    public static final String __redex_internal_original_name = "AuthOperations$IGAuthenticateOperation";
    public final InstagramPasswordCredentials A00;
    public final /* synthetic */ NjO A01;

    public OHR(NjO njO, InstagramPasswordCredentials instagramPasswordCredentials) {
        this.A01 = njO;
        this.A00 = instagramPasswordCredentials;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        InstagramPasswordCredentials instagramPasswordCredentials = this.A00;
        MOL mol = new MOL();
        mol.A00 = instagramPasswordCredentials;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return (UserTypeResult) AbstractC44813L6s.A0Y(this.A01.A0G, AbstractC44812L6r.A0W(), this, mol);
    }
}
