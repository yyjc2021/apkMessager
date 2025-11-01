package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3nX */
/* loaded from: classes3.dex */
public final class C79963nX {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;

    public C79963nX(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        C27791Ba.A00(context, 68519);
        this.A02 = C273318u.A00(65553);
        this.A01 = C273518x.A00(131160);
        this.A03 = C273518x.A00(67706);
    }

    public static final void A00(C79963nX c79963nX) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(c79963nX.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        c79963nX.A03.A00.get();
    }

    public final CharSequence A01(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(fbUserSession, 0);
        A00(this);
        if (C18N.A1X(C273418w.A09(this.A03), 36317165418393677L)) {
            return A03(c181488gO.A03.A04);
        }
        String string = this.A00.getString(2132025761);
        C24750yX.A0F(string);
        return string;
    }

    @NeverInline
    public final String A02() {
        A00(this);
        String string = this.A00.getString(2132025769);
        if (string != null) {
            return string;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A03(long j) {
        String string;
        Context context;
        int i;
        A00(this);
        if (j > 0) {
            long jA00 = C273418w.A00(this.A01) - j;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long minutes = timeUnit.toMinutes(jA00);
            if (minutes > 0) {
                if (minutes < 60) {
                    context = this.A00;
                    i = 2132025773;
                } else {
                    minutes = timeUnit.toHours(jA00);
                    if (minutes < 24) {
                        context = this.A00;
                        i = 2132025772;
                    } else {
                        minutes = timeUnit.toDays(jA00);
                        context = this.A00;
                        i = 2132025771;
                    }
                }
                string = C18O.A0f(context, Long.valueOf(minutes), i);
            } else {
                string = this.A00.getString(2132025770);
            }
        }
        if (string != null) {
            return string;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }
}
