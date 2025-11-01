package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxNullable;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class GBG {
    public int A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public Boolean A07;

    @NeverInline
    public static final void A00(GBG gbg, C32266F8r c32266F8r) {
        Long nullableLong;
        C5YU c5yu = (C5YU) C273418w.A0D(gbg.A05);
        if (c32266F8r == null || (nullableLong = c32266F8r.mResultSet.getNullableLong(0, 29)) == null) {
            return;
        }
        c5yu.A01.A00 = Long.valueOf(nullableLong.longValue());
    }

    public int A01() {
        int i = this.A00;
        if (i != 0) {
            if (i == 1 || i == 2) {
                return i;
            }
            return 2;
        }
        try {
            C32266F8r c32266F8r = (C32266F8r) ((MailboxNullable) ((CBP) C273418w.A0D(this.A02)).A00(null).get()).value;
            A00(this, c32266F8r);
            int integer = c32266F8r != null ? c32266F8r.mResultSet.getInteger(0, 17) : 2;
            this.A00 = integer;
            this.A07 = true;
            return integer;
        } catch (InterruptedException | ExecutionException e) {
            String message = e.getMessage();
            C18960nH.A0Q("NotificationPrimaryAppSelectorControllerImpl", e, message != null ? message : "");
            this.A00 = 2;
            return 2;
        }
    }
}
