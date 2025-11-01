package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.google.common.base.Function;

/* loaded from: classes7.dex */
public final class H7E implements Function {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ LithoView A03;
    public final /* synthetic */ InterfaceC883249o A04;
    public final /* synthetic */ C45501zI A05;

    public H7E(Context context, C0X0 c0x0, FbUserSession fbUserSession, LithoView lithoView, InterfaceC883249o interfaceC883249o, C45501zI c45501zI) {
        this.A05 = c45501zI;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A04 = interfaceC883249o;
        this.A01 = c0x0;
        this.A03 = lithoView;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        C33051Fj8 c33051Fj8 = (C33051Fj8) obj;
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        C24750yX.A0I(fbUserSession, context);
        C45901zy c45901zyA00 = AbstractC45751zj.A00(context, fbUserSession, EnumC34131dQ.A2F);
        String strA0t = C18N.A0t(context, 2132018553);
        C4C0 c4c0 = AnonymousClass200.A00;
        C24750yX.A0D(c4c0);
        return new AnonymousClass203(null, null, c45901zyA00, null, c4c0.A00, new C35232Gnr(c33051Fj8, this), new C35233Gns(c33051Fj8, this), strA0t, "AllContactsButton", false);
    }
}
