package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.JWu */
/* loaded from: classes8.dex */
public final class C40891JWu {
    public GestureDetector A00;
    public double A01;
    public double A02;
    public double A03;
    public final Context A04;

    public C40891JWu(FbUserSession fbUserSession, Context context) {
        Context contextA00 = FbInjector.A00();
        this.A04 = contextA00;
        C1C7.A02(context, fbUserSession, 163997);
        HTD htd = (HTD) C272118f.A01(67301);
        this.A02 = (htd.A07() * (1.0d - ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37156255999918349L))) / 2.0d;
        this.A01 = htd.A07() - this.A02;
        this.A03 = htd.A05() * (1.0d - ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37156255999852812L));
        this.A00 = new GestureDetector(contextA00, new C37216HkY(this, 3));
    }

    public boolean A00(MotionEvent motionEvent) {
        return ((double) motionEvent.getRawX()) >= this.A02 && ((double) motionEvent.getRawX()) <= this.A01 && ((double) motionEvent.getRawY()) >= this.A03;
    }
}
