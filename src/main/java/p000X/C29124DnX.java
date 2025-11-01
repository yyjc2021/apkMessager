package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29124DnX extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1496$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29124DnX(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        super(0);
        this.f1496$t = i;
        this.A04 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
        this.A05 = str;
        this.A02 = obj4;
        this.A00 = obj5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f1496$t != 0) {
            C27647CzI c27647CzI = (C27647CzI) this.A04;
            ((A28) C273418w.A0D(c27647CzI.A04)).A01((C0X0) this.A02, (ThreadKey) this.A03);
            if (C24750yX.areEqual(this.A05, "MEDIA_VIEWER")) {
                C273418w.A0E(c27647CzI.A05).execute(new RunnableC28642DeR((Context) this.A00));
            }
        } else {
            Object objA0D = C273418w.A0D(((C143036mS) this.A04).A05);
            Object obj = this.A01;
            ThreadKey threadKey = (ThreadKey) this.A03;
            String str = this.A05;
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            Context context = (Context) this.A00;
            AbstractC93764aE.A0k(0, obj, fbUserSession, context);
            AnonymousClass804.A03(context, fbUserSession, threadKey, new C43786Kl8(fbUserSession, threadKey, objA0D, obj, str, 2));
        }
        return C0Es.A00;
    }
}
