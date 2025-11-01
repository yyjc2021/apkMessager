package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.AHu, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21338AHu implements InterfaceC22127AgD {
    public Fragment A00;
    public C201079gL A01;
    public C4H5 A02;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // p000X.InterfaceC22127AgD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        boolean z;
        AbstractC93764aE.A0j(0, c41681s6, interfaceC21908AcS, c209489xe);
        C4H5 c4h5 = this.A02;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        AbstractC165607oQ.A1U(C9ZB.A0m, c4h5, interfaceC164647mX);
        if (!(interfaceC164647mX instanceof C5WZ)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(interfaceC164647mX, "Tried to save a photo message that wasn't a PhotoMessage: ", sbA0k);
            C18960nH.A0G("SaveImageActionDrawerListener", sbA0k.toString());
            return;
        }
        C5WZ c5wz = (C5WZ) interfaceC164647mX;
        if (c5wz != null) {
            Photo photo = c5wz.A00;
            if (photo == null && (photo = (Photo) AbstractC12100Xa.A0V(c5wz.A01)) == null) {
                return;
            }
            C201079gL c201079gL = this.A01;
            Context contextA00 = C41681s6.A00(c41681s6);
            C34820Gfu c34820GfuA00 = c201079gL.A00(contextA00);
            if (c34820GfuA00 != null) {
                c34820GfuA00.ABM();
            }
            C41996JtR c41996JtR = (C41996JtR) AbstractC272018e.A05(115537);
            String str = photo.A0G;
            C24750yX.A0C(str);
            String str2 = photo.A0F;
            String str3 = photo.A0D;
            if (c5wz.B09(C1299469t.A00) == null) {
                z = c5wz.B09(C5WY.A00) != null;
            }
            c41996JtR.A06(contextA00, this.A00, new C23927BRe(str, 1, str2, str3, z), new C22394Aku(10, c209489xe, interfaceC164647mX, c34820GfuA00));
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
