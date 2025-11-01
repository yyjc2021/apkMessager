package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.Cwl */
/* loaded from: classes6.dex */
public final class C27529Cwl {
    public final C273418w A00 = C273318u.A00(83023);
    public final C273418w A01 = C273518x.A00(148150);
    public final C273418w A02 = C273318u.A00(81987);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4, types: [X.Tic, java.lang.Object] */
    public final void A00(ThreadKey threadKey, S3Y s3y, Set set) {
        C24750yX.A0G(set, 1);
        if (set.isEmpty()) {
            return;
        }
        boolean z = s3y.A02;
        C0M4 c0m4 = this.A01.A00;
        s3y.A03(C18N.A1X(C1CO.A09(c0m4), 36315099543315913L));
        TC8 tc8 = new TC8(s3y, z);
        s3y.A01 = tc8;
        C56321S0p c56321S0p = s3y.A00;
        Preconditions.checkNotNull(c56321S0p);
        c56321S0p.A09 = tc8;
        if (threadKey != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C27072CoP) C273418w.A0D(this.A02)).A00), C18M.A00(1863));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A6X("thread_id", AbstractC22356AkH.A0k(threadKey));
                AbstractC93734aB.A1K(AbstractC77253iK.A00(threadKey), c62112rgA0A);
                c62112rgA0A.Beo();
            }
        }
        c0m4.get();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        int iCeil = (int) Math.ceil(C18N.A08(C1CO.A08(), 36596574516088255L) / set.size());
        ArrayList arrayListA0u = AnonymousClass001.A0u(set.size() * iCeil);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            D8Y d8y = (D8Y) C273418w.A0D(this.A00);
            C24750yX.A0G(strA0h, 0);
            C06A c06a = d8y.A02;
            ?? A0b = c06a.get(strA0h);
            if (A0b == 0) {
                InterfaceC77103i2 interfaceC77103i2 = d8y.A04;
                Context context = d8y.A00;
                Drawable drawableB1h = interfaceC77103i2.B1h(context, C82T.A02, strA0h);
                if (drawableB1h != null) {
                    FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) C273318u.A05(context, 65552));
                    C0M4 c0m4A0I = AbstractC165607oQ.A0I(d8y.A03);
                    float fA00 = C0CS.A00(context, C18N.A08(C1CO.A0B(fbUserSessionA06, 0), 36596574515760574L));
                    float fA002 = C0CS.A00(context, C18N.A08(C1CO.A09(c0m4A0I), 36596574515695037L));
                    A0b = AbstractC22357AkI.A0b(drawableB1h);
                    A0b.A02 = new C59126Tie(0.7f);
                    D8Y.A01(A0b, d8y, fA00, fA002);
                    c0m4A0I.get();
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                    float fAkJ = (float) ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37159524469309887L);
                    c0m4A0I.get();
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                    A0b.A01(new DU4(fAkJ, (float) ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37159524469244350L)));
                    c06a.put(strA0h, A0b);
                }
            }
            for (int i = 0; i < iCeil; i++) {
                arrayListA0u.add(A0b);
            }
        }
        if (arrayListA0u.isEmpty()) {
            return;
        }
        Collections.shuffle(arrayListA0u);
        Iterator itA0z = C18N.A0z(arrayListA0u);
        while (itA0z.hasNext()) {
            s3y.A02((C59124Tic) C18N.A0o(itA0z));
        }
    }
}
