package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.F3b */
/* loaded from: classes7.dex */
public final class C32163F3b extends F3Z {
    public FbUserSession A00;
    public ThreadSummary A01;
    public C41331rM A02;
    public C33895Fxk A03;
    public Integer A04;
    public Long A05;
    public String A06;

    @Override // p000X.F3Z, p000X.AbstractC34230GDr
    public void A03(Bundle bundle) {
        super.A03(bundle);
        Integer num = this.A04;
        if (num != null) {
            bundle.putInt("open_next_cursor", num.intValue());
        }
        Long l = this.A05;
        if (l != null) {
            bundle.putLong(C18M.A00(105), l.longValue());
        }
    }
}
