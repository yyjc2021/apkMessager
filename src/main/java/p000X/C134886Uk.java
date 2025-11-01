package p000X;

import android.content.res.Resources;
import com.facebook.fbservice.service.ServiceException;

/* renamed from: X.6Uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134886Uk implements HPV {
    public final /* synthetic */ Resources A00;
    public final /* synthetic */ C125865w9 A01;

    public C134886Uk(Resources resources, C125865w9 c125865w9) {
        this.A01 = c125865w9;
        this.A00 = resources;
    }

    @Override // p000X.HPV
    public void CTa(ServiceException serviceException) {
        C125865w9 c125865w9 = this.A01;
        Resources resources = this.A00;
        GD1 gd1 = new GD1(resources);
        gd1.A05 = resources.getString(2132026101);
        gd1.A00(2132023187);
        c125865w9.A02(new GRP(gd1));
    }

    @Override // p000X.HPV
    public void CYT() {
    }
}
