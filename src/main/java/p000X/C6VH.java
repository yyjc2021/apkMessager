package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.6VH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6VH extends C79Z {
    public Uri A01;
    public CallerContext A02;
    public C43961wV A03;
    public final ColorDrawable A04;
    public final C53F A05;
    public final InterfaceC165037nE A08;
    public final Context A09;
    public final FbUserSession A0A;
    public final C273418w A06 = C273518x.A00(67673);
    public final C273418w A07 = C273318u.A00(67372);
    public long A00 = -1;

    public C6VH(Context context, FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC164467mE interfaceC164467mE, InterfaceC165037nE interfaceC165037nE) throws Resources.NotFoundException {
        this.A0A = fbUserSession;
        this.A09 = context;
        InterfaceC22259Aif interfaceC22259Aif = (InterfaceC22259Aif) AbstractC272018e.A07(context, 65720);
        interfaceC163697ks.Cm5(this);
        this.A08 = interfaceC165037nE;
        ColorDrawable colorDrawable = new ColorDrawable(interfaceC22259Aif.BJE());
        this.A04 = colorDrawable;
        Context context2 = interfaceC164467mE.getContext();
        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039);
        C53G c53gA00 = C53T.A00(C53F.A0P);
        c53gA00.A07(colorDrawable);
        DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
        C24750yX.A0C(displayMetrics);
        ((HTF) c53gA00).A01 = new C6VI(displayMetrics, dimensionPixelSize);
        this.A05 = new C53F(c53gA00);
    }
}
