package p000X;

import android.R;
import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class Gw8 implements S2B {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C34429GRe A02;
    public final /* synthetic */ MigColorScheme A03;
    public final /* synthetic */ String A04;

    public Gw8(Context context, FbUserSession fbUserSession, C34429GRe c34429GRe, MigColorScheme migColorScheme, String str) {
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = migColorScheme;
        this.A02 = c34429GRe;
        this.A04 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002a  */
    @Override // p000X.S2B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        Integer num;
        int i;
        C33974FzC c33974FzC = (C33974FzC) AbstractC272018e.A05(99812);
        Context context = this.A00;
        MigColorScheme migColorScheme = this.A03;
        String str = this.A02.A05;
        if (!C24750yX.areEqual(str, AbstractC33432FpX.A00(C0RG.A00))) {
            z = C24750yX.areEqual(str, AbstractC33432FpX.A00(C0RG.A0N)) ? false : true;
        }
        String str2 = this.A04;
        C24750yX.A0G(str2, 4);
        if (z) {
            num = 2132024477;
            i = 2132024476;
        } else {
            num = 2132024479;
            i = 2132024478;
        }
        Integer numValueOf = Integer.valueOf(i);
        int iIntValue = num.intValue();
        int iIntValue2 = numValueOf.intValue();
        C273418w.A0G(c33974FzC.A00);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        AbstractC22354AkF.A12(context, c23061AwO, iIntValue);
        c23061AwO.A0J(C18O.A0f(context, str2, iIntValue2));
        c23061AwO.A0G(GUL.A00, context.getString(R.string.ok));
        c23061AwO.A03();
    }
}
