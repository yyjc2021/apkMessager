package p000X;

import android.widget.PopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;

/* renamed from: X.G3n, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34076G3n {
    public final /* synthetic */ PopupWindow.OnDismissListener A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ GDI A02;
    public final /* synthetic */ SingleMontageAd A03;
    public final /* synthetic */ C32773FbO A04;

    public C34076G3n(PopupWindow.OnDismissListener onDismissListener, FbUserSession fbUserSession, GDI gdi, SingleMontageAd singleMontageAd, C32773FbO c32773FbO) {
        this.A04 = c32773FbO;
        this.A02 = gdi;
        this.A03 = singleMontageAd;
        this.A01 = fbUserSession;
        this.A00 = onDismissListener;
    }
}
