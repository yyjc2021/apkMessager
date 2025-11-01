package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* renamed from: X.DEx */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27924DEx implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1183$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public ViewOnClickListenerC27924DEx(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f1183$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A03 = str;
        this.A02 = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.7mX, java.lang.String] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        String strA0g;
        EnumC77263iL enumC77263iLA00;
        C2ON c2on;
        int i2;
        int i3;
        int i4;
        switch (this.f1183$t) {
            case 0:
                iA05 = C0DX.A05(-80391935);
                C273418w c273418w = (C273418w) this.A02;
                CHG chg = MigBottomSheetDialogFragment.A00;
                ((GTB) C273418w.A0D(c273418w)).A0D((Context) this.A00, C0C4.A04(this.A03), (FbUserSession) this.A01, EnumC93794aH.A0Z);
                i = 1440548444;
                break;
            case 1:
                iA05 = C0DX.A05(-1026357529);
                C273418w c273418w2 = (C273418w) this.A01;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                ((GTB) C273418w.A0D(c273418w2)).A0D((Context) this.A00, C0C4.A04(this.A03), ((BaseMigBottomSheetDialogFragment) this.A02).fbUserSession, EnumC93794aH.A12);
                i = -1535215286;
                break;
            default:
                iA05 = C0DX.A05(956161809);
                C24570Bhv c24570Bhv = (C24570Bhv) this.A02;
                Integer num = c24570Bhv.A03;
                Integer num2 = C0RG.A01;
                C2J8 c2j8 = (C2J8) AbstractC165617oR.A0o(this.A00);
                ThreadKey threadKey = c24570Bhv.A01;
                if (num == num2) {
                    strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
                    enumC77263iLA00 = C2J9.A00(threadKey);
                    c2on = null;
                    i2 = Integer.MIN_VALUE;
                    i3 = 0;
                    i4 = 79;
                } else {
                    strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
                    enumC77263iLA00 = C2J9.A00(threadKey);
                    c2on = null;
                    i2 = Integer.MIN_VALUE;
                    i3 = 0;
                    i4 = 81;
                }
                ?? r14 = c2on;
                String str = c2on;
                C2J8.A04(c2on, c2on, enumC77263iLA00, c2on, c2on, c2j8, c2on, r14, str, c2on, strA0g, c2on, c2on, c2on, i3, i4, i2);
                c24570Bhv.A04.invoke();
                AbstractC165627oS.A0c().A03(AbstractC22353AkE.A0A(this.A01), AbstractC93734aB.A0F(this.A03), c24570Bhv.A00, threadKey, EnumC93794aH.A0a, r14, str);
                i = 622752123;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
