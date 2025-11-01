package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C5X extends C8r3 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5X(FbUserSession fbUserSession, Context context) {
        super("IgMediaSharePickerPresenter");
        C18P.A1I(fbUserSession, context);
        this.A00 = fbUserSession;
        this.A05 = context;
        this.A02 = C273318u.A01(context, 114961);
        this.A04 = C273318u.A01(context, 82478);
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A03 = AbstractC165607oQ.A0O();
    }

    public static final BW0 A00(C5X c5x) {
        if (c5x.A0U().isPresent()) {
            Object obj = c5x.A0U().get();
            C24750yX.A0F(obj);
            return (BW0) obj;
        }
        List listA1H = AbstractC16250gj.A1H(EnumC25967CLn.A02, EnumC25967CLn.A03, EnumC25967CLn.A04);
        boolean z = !((InterfaceC22289Aj9) C273418w.A0D(c5x.A01)).Ba7(7);
        EnumC25967CLn enumC25967CLn = (EnumC25967CLn) listA1H.get(0);
        C24750yX.A0G(enumC25967CLn, 1);
        BW0 bw0 = new BW0();
        bw0.A00 = enumC25967CLn;
        bw0.A02 = listA1H;
        bw0.A03 = z;
        bw0.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bw0;
    }

    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        C24750yX.A0G(interfaceC21975AdY, 0);
        A0a(A00(this));
    }
}
