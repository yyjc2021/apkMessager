package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.scaledtextureview.ScaledTextureView;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.PuD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52834PuD {
    public Context A00;
    public FbUserSession A01;
    public R7L A02;
    public InterfaceC22092Afa A03;
    public QKn A04;
    public C52831PuA A05;
    public QYh A06;
    public C273418w A07;
    public Object A08;
    public boolean A09;

    public final synchronized R7L A00() {
        R7L r7lA01;
        r7lA01 = this.A02;
        if (r7lA01 == null) {
            FbUserSession fbUserSession = this.A01;
            WeakReference weakReferenceA1C = AbstractC93734aB.A1C(this);
            C24750yX.A0G(fbUserSession, 1);
            R2Z r2z = new R2Z();
            r2z.A00 = fbUserSession;
            r2z.A01 = weakReferenceA1C;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C54487R7u c54487R7u = C18N.A1X(C1CO.A08(), 36313587712007592L) ? new C54487R7u((C177158Rg) C273418w.A0D(this.A04.A08)) : null;
            C53879Qhq c53879Qhq = C53879Qhq.A00;
            Context context = this.A00;
            C24750yX.A0B(context);
            Object obj = InterfaceC56097Rvm.A00;
            QKn qKn = this.A04;
            r7lA01 = c53879Qhq.A01(context, fbUserSession, qKn.A07, r2z, c54487R7u, obj);
            C177158Rg c177158Rg = (C177158Rg) C273418w.A0D(qKn.A08);
            C24750yX.A0G(c177158Rg, 1);
            R81 r81 = new R81();
            r81.A00 = new C8CW(c177158Rg);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((C51678OxX) R7L.A00(r7lA01)).A0N = r81;
            r7lA01.A07(qKn.A00);
            this.A02 = r7lA01;
        }
        return r7lA01;
    }

    public final void A01(C201209gf c201209gf) {
        ScaledTextureView scaledTextureView;
        synchronized (this.A08) {
            InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) R7L.A03(this, InterfaceC56151Rwq.A00);
            if (c201209gf == null) {
                scaledTextureView = null;
            } else {
                scaledTextureView = c201209gf.A07;
                if (scaledTextureView != null) {
                }
            }
            interfaceC56151Rwq.D3T(scaledTextureView);
        }
    }
}
