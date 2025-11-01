package p000X;

import android.net.Uri;
import android.text.Spannable;
import android.text.style.URLSpan;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.H5v, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35883H5v implements InterfaceC162967jg {
    public FbUserSession A00;
    public C273418w A01;

    @Override // p000X.InterfaceC162967jg
    public List AoV(InterfaceC164647mX interfaceC164647mX) {
        String str;
        C5W2 c5w2;
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(interfaceC164647mX, 0);
        C9IO c9io = (C9IO) interfaceC164647mX.B09(C35897H6j.A00);
        if (c9io != null && (str = c9io.A00) != null && AbstractC18130li.A0V(str, "SHARE", false) && (interfaceC164647mX instanceof C5W2) && (c5w2 = (C5W2) interfaceC164647mX) != null) {
            String str2 = c5w2.A03;
            String url = null;
            if (str2.length() != 0) {
                Spannable spannableA05 = ECH.A05(str2);
                C24750yX.A0C(spannableA05);
                C273418w.A0G(this.A01);
                C8Vw.A00(spannableA05, null, null, null, 1);
                URLSpan[] uRLSpanArr = (URLSpan[]) spannableA05.getSpans(0, spannableA05.length(), URLSpan.class);
                C24750yX.A0F(uRLSpanArr);
                if (uRLSpanArr.length != 0) {
                    url = uRLSpanArr[0].getURL();
                }
            }
            if (url != null) {
                boolean zA00 = false;
                try {
                    Uri uriA04 = C0C4.A04(url);
                    if (uriA04 != null) {
                        zA00 = AbstractC30258EFl.A00(uriA04);
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                arrayListA0v.add(zA00 ? FNB.A0P : FNB.A0g);
                return arrayListA0v;
            }
        }
        return arrayListA0v;
    }
}
