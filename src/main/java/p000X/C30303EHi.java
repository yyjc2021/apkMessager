package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;

/* renamed from: X.EHi */
/* loaded from: classes7.dex */
public final class C30303EHi extends AbstractC30302EHh {
    public EIN A00;
    public InterfaceC36408HRi A01;
    public EHT A02;
    public String A03;
    public boolean A04;
    public final FbUserSession A05;
    public final C0M4 A06;
    public final C30305EHk A07;

    public C30303EHi(ViewGroup viewGroup, FbUserSession fbUserSession, C30300EHf c30300EHf, EHT eht) {
        super(viewGroup, c30300EHf, R.id._name_removed__res_0x7f0b0c9a);
        this.A06 = AbstractC93744aC.A0G();
        this.A05 = fbUserSession;
        Context context = viewGroup.getContext();
        Integer num = C1C7.A00;
        this.A07 = new C30305EHk(new C29931Lm(context, fbUserSession, 100818), this);
        this.A02 = eht;
    }
}
