package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes8.dex */
public final class J7j {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public ThreadKey A05;
    public C4H5 A06;
    public InterfaceC44593KzD A07;
    public InterfaceC164647mX A08;
    public boolean A09;

    public void A00() {
        Context context = this.A01;
        Resources resources = context.getResources();
        C23061AwO c23061AwOA0Q = ECJ.A0Q(context, this.A03);
        c23061AwOA0Q.A0J(resources.getString(this.A00));
        boolean z = this.A09;
        c23061AwOA0Q.A0P(resources.getString(z ? 2132024826 : 2132021549));
        c23061AwOA0Q.A0G(DialogInterfaceOnClickListenerC42096JvP.A00(this, 18), resources.getString(z ? 2132021548 : 2132031582));
        c23061AwOA0Q.A0E(DialogInterfaceOnClickListenerC42091JvK.A00, resources.getString(2132021593));
        AbstractC22355AkG.A17(c23061AwOA0Q);
    }
}
