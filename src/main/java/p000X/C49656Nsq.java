package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import java.util.ArrayList;

/* renamed from: X.Nsq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49656Nsq implements MailboxCallback {
    public static final C49656Nsq A00 = new C49656Nsq();

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
        if (ecsA0n != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int iA04 = C18N.A04(ecsA0n);
            for (int i = 0; i < iA04; i++) {
                AbstractC44812L6r.A1Q(ecsA0n.mResultSet, arrayListA0t, i, 1);
                AbstractC44812L6r.A1Q(ecsA0n.mResultSet, arrayListA0t, i, 0);
                String strA0o = AbstractC22357AkI.A0o(ecsA0n, i);
                if (strA0o != null) {
                    arrayListA0t.add(strA0o);
                }
            }
            AbstractC48589NBf.A00(MG0.A04, AbstractC12100Xa.A0k(arrayListA0t));
        }
    }
}
