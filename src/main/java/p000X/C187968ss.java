package p000X;

import android.net.Uri;
import android.text.Spannable;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.8ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187968ss implements InterfaceC162707jE {

    /* renamed from: $t */
    public final int f545$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C187968ss(Object obj, Object obj2, String str, int i) {
        this.f545$t = i;
        this.A01 = obj;
        this.A02 = str;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC162707jE
    public /* bridge */ /* synthetic */ Object get() throws NumberFormatException {
        CharSequence charSequence;
        Uri uriA04;
        switch (this.f545$t) {
            case 0:
                AnonymousClass825 anonymousClass825 = (AnonymousClass825) this.A01;
                String strA18 = AbstractC165607oQ.A18(anonymousClass825.A09, this.A02);
                FbUserSession fbUserSession = anonymousClass825.A02;
                if (C18N.A1X(C1CO.A08(), 36324264999146967L) && C24750yX.A0W("/data/", 1, strA18)) {
                    strA18 = AbstractC10760Rg.A0Z("file://", strA18);
                }
                C6BT c6bt = (C6BT) this.A00;
                try {
                    uriA04 = C0C4.A04(strA18);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 != null) {
                    Uri uri = (Uri) ((C188628un) AbstractC29061Hl.A06(fbUserSession, 131266)).A00.AsH(uriA04);
                    if (uri != null) {
                        AnonymousClass825.A00(uri, anonymousClass825, c6bt);
                    } else if (C24750yX.A03(uriA04).length() == 0) {
                        AnonymousClass825.A01(EnumC198419Yw.ERROR, anonymousClass825, c6bt, null, "audio uri download error", true);
                    } else {
                        ListenableFuture listenableFuture = anonymousClass825.A00;
                        if (listenableFuture != null) {
                            listenableFuture.cancel(false);
                        }
                        C1E4 c1e4A01 = ((C6UY) C273418w.A0D(anonymousClass825.A03)).A01(fbUserSession, new C1521379v(false, uriA04));
                        anonymousClass825.A00 = c1e4A01;
                        C1E6.A0E(new AON(1, uriA04, anonymousClass825, c6bt, c6bt), c1e4A01, C273418w.A0E(anonymousClass825.A06));
                    }
                } else {
                    AnonymousClass825.A01(EnumC198419Yw.ERROR, anonymousClass825, c6bt, null, "audio uri download error", true);
                }
                return C0Es.A00;
            case 1:
                String strAMf = ((C7t2) this.A01).A02.AMf(this.A02);
                C24750yX.A0C(strAMf);
                C130956Dz c130956Dz = (C130956Dz) this.A00;
                Spannable.Factory factory = Spannable.Factory.getInstance();
                if (c130956Dz == null || (charSequence = c130956Dz.A00) == null) {
                    charSequence = strAMf;
                }
                Spannable spannableNewSpannable = factory.newSpannable(charSequence);
                C24750yX.A0C(spannableNewSpannable);
                return spannableNewSpannable;
            default:
                return null;
        }
    }
}
