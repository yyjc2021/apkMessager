package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.CtE */
/* loaded from: classes6.dex */
public final class C27352CtE {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C148406vx A05;
    public ConcurrentHashMap A06;
    public C0WC A07;
    public C0WF A08;

    public static final C22455Alv A00(C22455Alv c22455Alv, C27352CtE c27352CtE) {
        Uri uri = (Uri) c22455Alv.A03;
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A03(uri);
        c5vsA00.A02();
        Uri uri2 = c27352CtE.A05.A01(AbstractC93734aB.A0p(c5vsA00)).A0G;
        String str = c22455Alv.A05;
        Uri uri3 = (Uri) c22455Alv.A01;
        EnumC118355hZ enumC118355hZ = (EnumC118355hZ) c22455Alv.A00;
        EnumC118355hZ enumC118355hZ2 = (EnumC118355hZ) c22455Alv.A02;
        String str2 = c22455Alv.A04;
        C24750yX.A0G(str, 0);
        C18Q.A0J(1, uri3, enumC118355hZ, uri2, enumC118355hZ2);
        C24750yX.A0G(str2, 5);
        return new C22455Alv(uri3, uri2, enumC118355hZ, enumC118355hZ2, str, str2, 1);
    }
}
