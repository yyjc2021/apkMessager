package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import redex.C$StoreFenceHelper;

/* renamed from: X.BlH */
/* loaded from: classes6.dex */
public final class C24778BlH extends C1H4 {
    public C2ON A00;
    public FbUserSession A01;
    public C27214Cqj A02;
    public C27862DAx A03;
    public BRU A04;
    public MigColorScheme A05;
    public Integer A06;
    public String A07;
    public boolean A08;
    public boolean A09;

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("audio_button_transition_key");
        AbstractC22358AkJ.A1J(c51932RwA0P);
        AbstractC165607oQ.A1R(c51932RwA0P, MapboxConstants.ANIMATION_DURATION);
        C2S1.A00(c479229a, c51932RwA0P);
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29191Doc.A00, new Object[0]);
        C2J4.A00(c479229a, C29190Dob.A00, new Object[0]);
        boolean z2 = !this.A08;
        FbUserSession fbUserSession = this.A01;
        boolean zA1X = C18N.A1X(C1CO.A0B(fbUserSession, 0), 36325471885810192L);
        Integer num = this.A06;
        if (num == C0RG.A01) {
            z = AbstractC31971Xk.A00(c479229a.A06.A0C) ? false : true;
        }
        int iAYk = this.A05.AYk();
        BQB bqb = new BQB();
        bqb.A03 = false;
        bqb.A02 = z2;
        bqb.A05 = zA1X;
        bqb.A04 = z;
        bqb.A00 = iAYk;
        bqb.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        DKA dka = new DKA(this);
        BRU bru = this.A04;
        String str = bru.A0A;
        Uri uri = bru.A01;
        String str2 = bru.A05.A02;
        EnumC25990CMk enumC25990CMk = bru.A04;
        EnumC25989CMj enumC25989CMj = bru.A03;
        String str3 = bru.A08;
        int i = bru.A00;
        BRI bri = new BRI();
        bri.A07 = false;
        bri.A06 = str;
        bri.A01 = uri;
        bri.A05 = str2;
        bri.A03 = enumC25990CMk;
        bri.A02 = enumC25989CMj;
        bri.A04 = str3;
        bri.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (this.A09 || num != C0RG.A00) {
            return D9V.A00(this.A00, fbUserSession, c45761zk, c479229a, bri, dka, bqb, this.A05);
        }
        return D9V.A01(fbUserSession, c45761zk, c479229a, dka, bqb, this.A05, false);
    }
}
