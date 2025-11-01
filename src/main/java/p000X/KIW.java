package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KIW implements InterfaceC60105U8f {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ DialogC39079Ifq A02;
    public final /* synthetic */ InterfaceC44477KxJ A03;
    public final /* synthetic */ JXO A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ boolean A07;

    public KIW(Context context, FbUserSession fbUserSession, DialogC39079Ifq dialogC39079Ifq, InterfaceC44477KxJ interfaceC44477KxJ, JXO jxo, String str, String str2, boolean z) {
        this.A04 = jxo;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A05 = str;
        this.A06 = str2;
        this.A07 = z;
        this.A03 = interfaceC44477KxJ;
        this.A02 = dialogC39079Ifq;
    }

    @Override // p000X.InterfaceC60105U8f
    public void CQN(C57261Sjt c57261Sjt, boolean z) {
        JXO jxo = this.A04;
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        Boolean boolValueOf = Boolean.valueOf(jxo.A00.A0R());
        String str = this.A05;
        String str2 = c57261Sjt != null ? c57261Sjt.A02 : "";
        String str3 = this.A06;
        boolean z2 = this.A07;
        InterfaceC44477KxJ interfaceC44477KxJ = this.A03;
        C1E6.A0C(jxo.A01, new C49932O4r(5, context, fbUserSession, jxo, interfaceC44477KxJ, z2), JXO.A00(fbUserSession, jxo, boolValueOf, Boolean.valueOf(z), str2, str, str3, z2));
        this.A02.dismiss();
        interfaceC44477KxJ.CCU();
    }
}
