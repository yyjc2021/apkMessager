package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.user.model.User;

/* renamed from: X.TfV, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58946TfV implements U87 {
    public final /* synthetic */ C57211Sit A00;

    public C58946TfV(C57211Sit c57211Sit) {
        this.A00 = c57211Sit;
    }

    @Override // p000X.U87
    public /* bridge */ /* synthetic */ void ABb(InterfaceC60071U6g interfaceC60071U6g, U9S u9s) {
        User user = ((C58944TfS) interfaceC60071U6g).A00;
        C24750yX.A0G(user, 0);
        C58816TdA c58816TdA = ((C58950TfZ) u9s).A01;
        c58816TdA.A03.setText(user.A0a.displayName);
        String strA06 = user.A06();
        if (strA06 != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA06);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            AbstractC1286864n.A01(uriA04, c58816TdA.A01, c58816TdA.A02, CallerContext.A06(C58816TdA.class));
        }
    }
}
