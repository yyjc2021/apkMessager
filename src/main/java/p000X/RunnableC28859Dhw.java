package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import java.util.List;

/* renamed from: X.Dhw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28859Dhw implements Runnable {
    public static final String __redex_internal_original_name = "MontageThreadImageComponentSpec$onMontageProfileClicked$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C869642t A01;
    public final /* synthetic */ InterfaceC78183kB A02;
    public final /* synthetic */ List A03;

    public RunnableC28859Dhw(FbUserSession fbUserSession, C869642t c869642t, InterfaceC78183kB interfaceC78183kB, List list) {
        this.A01 = c869642t;
        this.A00 = fbUserSession;
        this.A03 = list;
        this.A02 = interfaceC78183kB;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00(this.A00, ((MontageBucketInfo) this.A03.get(0)).A01, this.A02.BJY() == EnumC51172Oe.A01);
    }
}
