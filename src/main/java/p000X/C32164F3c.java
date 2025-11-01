package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.F3c */
/* loaded from: classes7.dex */
public final class C32164F3c extends F3Z {
    public FbUserSession A00;
    public ThreadSummary A01;
    public C41331rM A02;
    public C33895Fxk A03;
    public Long A04;
    public String A05;
    public String A06;
    public boolean A07;

    @Override // p000X.F3Z, p000X.AbstractC34230GDr
    public void A03(Bundle bundle) {
        super.A03(bundle);
        Long l = this.A04;
        if (l != null) {
            bundle.putLong("act_last_message_order", l.longValue());
        }
    }
}
