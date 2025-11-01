package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.RejectedExecutionException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class M1P extends C3lQ implements OX3 {
    public float A00;
    public int A01;
    public L79 A02;

    @NeverInline
    public M1P(AbstractC89774Gq abstractC89774Gq, C100044lm c100044lm, float f) {
        C18P.A1I(c100044lm, abstractC89774Gq);
        this.A02 = c100044lm.A00(abstractC89774Gq, C4G4.A01, null);
        this.A00 = f;
        this.A01 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C3lQ
    public Uri A01(Context context) {
        boolean z = this instanceof C91794Qh;
        File file = (File) this.A02.A00();
        if (!z) {
            if (file == null) {
                return null;
            }
            return Uri.fromFile(file);
        }
        if (file == null) {
            return null;
        }
        try {
            C0MD c0md = new C0MD();
            c0md.A05 = file;
            Uri uriA00 = c0md.A0A().A01().A00(context);
            context.grantUriPermission("com.android.systemui", uriA00, 1);
            return uriA00;
        } catch (IOException e) {
            C18960nH.A0H("RemoteNotificationSound", "Error sharing remote notification sound uri", e);
            return null;
        }
    }

    @Override // p000X.C3lQ
    public C3lQ A02(float f, int i) {
        L79 l79 = this.A02;
        C24750yX.A0G(l79, 1);
        M1P m1p = new M1P();
        m1p.A02 = l79;
        m1p.A00 = f;
        m1p.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m1p;
    }

    @Override // p000X.C3lQ
    public boolean A04(C1288265b c1288265b) {
        return A05(c1288265b, this.A00, 1);
    }

    @Override // p000X.C3lQ
    public boolean A05(C1288265b c1288265b, float f, int i) {
        File file = (File) this.A02.A00();
        if (file == null) {
            return false;
        }
        String path = file.getPath();
        FbUserSession fbUserSessionA0F = ECI.A0F(c1288265b.A01);
        if (c1288265b.A06.A0A()) {
            try {
                c1288265b.A07.execute(new RunnableC50166OFa(fbUserSessionA0F, c1288265b, path, f, i));
            } catch (RejectedExecutionException e) {
                C18960nH.A06(C1288265b.class, AbstractC93724aA.A00(589), e);
            }
        } else {
            C1288265b.A04(fbUserSessionA0F, c1288265b, path, f, i);
        }
        return true;
    }

    @Override // p000X.OX3
    public int AjP() {
        return this.A01;
    }

    @Override // p000X.OX3
    public float BOO() {
        return this.A00;
    }
}
