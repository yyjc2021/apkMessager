package p000X;

import android.location.Location;
import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.OpenIDLoginCredentials;
import com.facebook.common.callercontext.CallerContext;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nf5, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49017Nf5 implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$OpenIDAuthOperation";
    public final OpenIDLoginCredentials A00;
    public final Integer A01;
    public final String A02;
    public final List A03;
    public final /* synthetic */ NjO A04;

    public C49017Nf5(OpenIDLoginCredentials openIDLoginCredentials, NjO njO, Integer num, String str, List list) {
        this.A04 = njO;
        this.A00 = openIDLoginCredentials;
        this.A01 = num;
        this.A03 = list;
        this.A02 = str;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public AuthenticationResult call() {
        NjO njO = this.A04;
        String strA0a = AbstractC44813L6s.A0a(njO);
        String strBGI = AbstractC44812L6r.A0l(njO).BGI(C1YC.A0A, null);
        C48673NGf c48673NGfA03 = ((NNS) njO.A0j.get()).A03(NjO.__redex_internal_original_name, MJh.A09);
        OpenIDLoginCredentials openIDLoginCredentials = this.A00;
        Location location = c48673NGfA03 == null ? null : new Location(c48673NGfA03.A00);
        boolean zA1Q = C18P.A1Q(101239);
        String str = this.A02;
        Integer num = this.A01;
        List list = this.A03;
        MVZ mvz = new MVZ();
        mvz.A01 = openIDLoginCredentials;
        mvz.A05 = strA0a;
        mvz.A03 = strBGI;
        mvz.A00 = location;
        mvz.A07 = zA1Q;
        mvz.A04 = str;
        mvz.A02 = num;
        mvz.A06 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return (AuthenticationResult) AbstractC44812L6r.A0W().A05(CallerContext.A09(getClass(), NjO.__redex_internal_original_name), AbstractC44810L6p.A0F(njO.A0X), null, mvz);
    }
}
