package p000X;

import android.content.Context;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.user.model.User;

/* renamed from: X.Gtx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35534Gtx implements HPV {
    public final /* synthetic */ C35254Gon A00;
    public final /* synthetic */ User A01;

    public C35534Gtx(C35254Gon c35254Gon, User user) {
        this.A00 = c35254Gon;
        this.A01 = user;
    }

    @Override // p000X.HPV
    public void CTa(ServiceException serviceException) throws NumberFormatException {
        EVt eVt = (EVt) this.A00.A00;
        Context context = eVt.A01;
        if (context != null) {
            AbstractC165607oQ.A1D(context, 2132020900, 0);
            EVt.A04(eVt, this.A01, C0RG.A0C);
        }
    }

    @Override // p000X.HPV
    public void CYT() throws NumberFormatException {
        C35254Gon c35254Gon = this.A00;
        EVt eVt = (EVt) c35254Gon.A00;
        C34225GDi c34225GDiA01 = GPY.A01(eVt);
        c34225GDiA01.A02 = "remove_from_group";
        C34225GDi.A00(eVt, c34225GDiA01);
        EVt.A04(eVt, EVt.A02(eVt), C0RG.A0C);
        c35254Gon.C13("remove_group_exit");
    }
}
