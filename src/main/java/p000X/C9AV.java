package p000X;

import android.net.Uri;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.widget.text.BetterTextView;

/* renamed from: X.9AV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9AV extends C44C implements CallerContextable {
    public static final String __redex_internal_original_name = "QuickReplyViewHolder";
    public View A00;
    public LinearLayout A01;
    public FbUserSession A02;
    public C202429iw A03;
    public C43961wV A04;
    public BetterTextView A05;

    public static final void A00(C9AV c9av, QuickReplyItem quickReplyItem) {
        String str = quickReplyItem.A09;
        if (str == null || str.length() == 0) {
            c9av.A04.A03();
        } else {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            C53G c53gA0Q = AbstractC165627oS.A0Q();
            ((HTF) c53gA0Q).A05 = C53V.A05;
            C53F c53f = new C53F(c53gA0Q);
            CallerContext callerContextA06 = CallerContext.A06(c9av.getClass());
            C43961wV c43961wV = c9av.A04;
            AbstractC1286864n.A01(uriA04, AbstractC93744aC.A09(c43961wV), c53f, callerContextA06);
            c43961wV.A04();
        }
        String str2 = quickReplyItem.A0B;
        if (str2 != null) {
            BetterTextView betterTextView = c9av.A05;
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                int i2 = length;
                if (!z) {
                    i2 = i;
                }
                boolean zA1K = AbstractC93764aE.A1K(str2, i2);
                if (z) {
                    if (!zA1K) {
                        break;
                    } else {
                        length--;
                    }
                } else if (zA1K) {
                    i++;
                } else {
                    z = true;
                }
            }
            betterTextView.setText(AbstractC93754aD.A0o(length, i, str2));
        }
    }
}
