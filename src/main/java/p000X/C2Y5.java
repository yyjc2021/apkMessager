package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2Y5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Y5 extends C0RQ implements Function0 {
    public static final C2Y5 A00 = new C2Y5();

    public C2Y5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        final C2JK c2jk = C2JK.SIZE_32;
        return new C4AE(c2jk) { // from class: X.2ZQ
            public final C273418w A00 = C273518x.A00(16710);
            public final C2JK A01;

            {
                this.A01 = c2jk;
            }

            @Override // p000X.C4AE
            public Drawable CsA(FbUserSession fbUserSession, C4F8 c4f8) {
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(c4f8, 1);
                if (c4f8 instanceof C2ZR) {
                    return ((C45761zk) this.A00.A00.get()).A07(((C2ZR) c4f8).A00, this.A01);
                }
                throw AnonymousClass001.A0L("Failed requirement.");
            }
        };
    }
}
