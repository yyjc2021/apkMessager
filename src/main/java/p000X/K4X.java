package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.widget.CustomFrameLayout;

/* loaded from: classes8.dex */
public final class K4X implements CallerContextable {
    public static final C2C8 A0F;
    public static final CallerContext A0G = CallerContext.A06(K4X.class);
    public static final String __redex_internal_original_name = "ThumbnailViewController";
    public Context A00;
    public View A01;
    public TextView A02;
    public TextView A03;
    public FbUserSession A04;
    public InterfaceC60151UAv A05;
    public C53F A06;
    public C78303kQ A07;
    public C273418w A08;
    public C273418w A09;
    public JQ5 A0A;
    public MediaResource A0B;
    public CustomFrameLayout A0C;
    public C43961wV A0D;
    public String A0E;

    static {
        C2CA c2ca = new C2CA();
        c2ca.A0A = true;
        c2ca.A07 = false;
        A0F = new C2C8(c2ca);
    }

    public static final void A00(Uri uri, ImageView imageView, K4X k4x) {
        C53F c53fA0G = k4x.A06;
        if (c53fA0G == null) {
            C53G c53gA0E = AbstractC165607oQ.A0E();
            ((HTF) c53gA0E).A0E = true;
            ((HTF) c53gA0E).A06 = A0F;
            ((HTF) c53gA0E).A07 = k4x.A07;
            c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
        }
        k4x.A06 = c53fA0G;
        AbstractC1286864n.A00(uri, imageView, k4x.A05, c53fA0G, A0G);
    }
}
