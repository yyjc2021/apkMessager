package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public final class R5K implements InterfaceC44450Kws {
    public final /* synthetic */ RVI A00;

    public R5K(RVI rvi) {
        this.A00 = rvi;
    }

    @Override // p000X.InterfaceC44450Kws
    public void Bru() throws Resources.NotFoundException {
        RVI rvi = this.A00;
        C90774Ll c90774Ll = rvi.A03;
        C90774Ll.A00(rvi.A00, null, rvi.A01, rvi.A02, c90774Ll);
    }

    @Override // p000X.InterfaceC44450Kws
    public void Bw3(List list) throws Resources.NotFoundException {
        RVI rvi = this.A00;
        C90774Ll c90774Ll = rvi.A03;
        CallerContext callerContext = C90774Ll.A0J;
        c90774Ll.A0B.get();
        FbUserSession fbUserSession = rvi.A01;
        ArrayList arrayList = rvi.A04;
        CallerContext callerContext2 = C876846i.A0M;
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i = 0; i < list.size(); i++) {
            C2D2 c2d2 = (C2D2) list.get(i);
            try {
                C4LQ c4lq = (C4LQ) c2d2.A09();
                mapA0w.put((UserKey) arrayList.get(i), c4lq instanceof C2D5 ? ((C2D5) c4lq).A04 : null);
                c2d2.close();
            } catch (Throwable th) {
                C2D2.A04(c2d2);
                throw th;
            }
        }
        C90774Ll.A00(rvi.A00, (Bitmap) mapA0w.get(arrayList.get(0)), fbUserSession, rvi.A02, c90774Ll);
    }
}
