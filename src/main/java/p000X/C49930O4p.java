package p000X;

import android.content.Context;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;

/* renamed from: X.O4p */
/* loaded from: classes9.dex */
public final class C49930O4p implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ AbstractC36523HXa A01;
    public final /* synthetic */ C48696NKy A02;
    public final /* synthetic */ C36624HaZ A03;
    public final /* synthetic */ InterfaceC44543KyP A04;
    public final /* synthetic */ boolean A05;

    public C49930O4p(Context context, AbstractC36523HXa abstractC36523HXa, C48696NKy c48696NKy, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, boolean z) {
        this.A02 = c48696NKy;
        this.A05 = z;
        this.A00 = context;
        this.A03 = c36624HaZ;
        this.A04 = interfaceC44543KyP;
        this.A01 = abstractC36523HXa;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C48696NKy c48696NKy = this.A02;
        ((C48390N2d) C273418w.A0D(c48696NKy.A0A)).A02((short) 2);
        C18960nH.A0Q("MSGBloksCaaHandleLoginResponseImplementation", th, "M4A session initialization error - runAfterLoginComponents");
        if (this.A05) {
            C48696NKy.A02(c48696NKy);
            return;
        }
        C48696NKy.A01(this.A00, this.A01, c48696NKy, this.A03, this.A04);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C48696NKy c48696NKy = this.A02;
        ((C48390N2d) C273418w.A0D(c48696NKy.A0A)).A02((short) 2);
        if (this.A05) {
            C48696NKy.A02(c48696NKy);
            return;
        }
        Context context = this.A00;
        C48696NKy.A01(context, this.A01, c48696NKy, this.A03, this.A04);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c48696NKy.A08);
        C28051Cd c28051Cd = C1YC.A0s;
        if (fbSharedPreferencesA0B.Ac7(c28051Cd, false)) {
            User userA0Y = C18P.A0Y();
            if (userA0Y != null) {
                C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(context);
                c23061AwOA0b.A0P(AbstractC93744aC.A0l(context.getResources(), userA0Y.A0a.A00(), 2132031511));
                c23061AwOA0b.A05(2132031510);
                c23061AwOA0b.A0A(NQp.A00);
                c23061AwOA0b.A0K(true);
                AbstractC22355AkG.A17(c23061AwOA0b);
            }
            C18P.A14(c48696NKy.A08.A00, c28051Cd, false);
        }
    }
}
