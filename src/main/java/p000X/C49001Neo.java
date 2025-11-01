package p000X;

import com.facebook.auth.protocol.messengeronlyaccountlogin.ConfirmedMessengerOnlyUserCredentials;

/* renamed from: X.Neo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49001Neo implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$14";
    public final /* synthetic */ NjO A00;
    public final /* synthetic */ ConfirmedMessengerOnlyUserCredentials A01;

    public C49001Neo(NjO njO, ConfirmedMessengerOnlyUserCredentials confirmedMessengerOnlyUserCredentials) {
        this.A00 = njO;
        this.A01 = confirmedMessengerOnlyUserCredentials;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        return AbstractC44813L6s.A0Y(this.A00.A0L, AbstractC44812L6r.A0W(), this, this.A01);
    }
}
