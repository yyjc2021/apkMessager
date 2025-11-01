package p000X;

import android.net.Uri;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gdi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34690Gdi implements InterfaceC162037i5 {
    public final Function1 A00;
    public final /* synthetic */ G15 A01;

    public C34690Gdi(G15 g15, Function1 function1) {
        this.A01 = g15;
        this.A00 = function1;
    }

    @Override // p000X.InterfaceC162037i5
    public void ADN(C7JN c7jn) {
        String str;
        if (c7jn == null || (str = c7jn.A0M) == null) {
            this.A00.invoke(null);
            return;
        }
        Uri uri = c7jn.A01;
        if (uri == null) {
            uri = c7jn.A00;
        }
        Function1 function1 = this.A00;
        String string = uri != null ? uri.toString() : null;
        String str2 = c7jn.A0K;
        String str3 = c7jn.A0J;
        String string2 = uri != null ? uri.toString() : null;
        C35454GsY c35454GsY = new C35454GsY();
        Uri uriA04 = null;
        if (string != null) {
            try {
                uriA04 = C0C4.A04(string);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        c35454GsY.A00 = uriA04;
        c35454GsY.A04 = str;
        c35454GsY.A03 = str2;
        c35454GsY.A05 = str3;
        c35454GsY.A02 = string2;
        c35454GsY.A01 = c7jn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c35454GsY);
    }
}
