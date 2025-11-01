package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class OG0 implements Runnable {
    public static final String __redex_internal_original_name = "MSGBloksCaaHandleLoginResponseHandler$evaluate$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ AbstractC36523HXa A02;
    public final /* synthetic */ C48696NKy A03;
    public final /* synthetic */ C36624HaZ A04;
    public final /* synthetic */ InterfaceC44543KyP A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public OG0(Context context, FbUserSession fbUserSession, AbstractC36523HXa abstractC36523HXa, C48696NKy c48696NKy, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, boolean z, boolean z2) {
        this.A03 = c48696NKy;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = c36624HaZ;
        this.A02 = abstractC36523HXa;
        this.A05 = interfaceC44543KyP;
        this.A06 = z;
        this.A07 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48696NKy c48696NKy = this.A03;
        FbUserSession fbUserSession = this.A01;
        C48696NKy.A00(this.A00, fbUserSession, this.A02, c48696NKy, this.A04, this.A05, this.A06, this.A07);
    }
}
