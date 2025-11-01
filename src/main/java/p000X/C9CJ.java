package p000X;

import android.app.Activity;
import com.facebook.base.activity.FbFragmentActivity;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9CJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9CJ extends AbstractC36456HTr {
    public C273418w A00;
    public C177778Wx A01;
    public String A02;
    public String A03;
    public WeakReference A04;
    public Function1 A05;
    public Function1 A06;
    public boolean A07;
    public boolean A08;

    @NeverInline
    public static final void A00(C9CJ c9cj, String str) {
        c9cj.A05.invoke(str);
        if (c9cj.A01.A01) {
            c9cj.A01();
        }
    }

    @NeverInline
    public final void A01() {
        FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) this.A04.get();
        if (fbFragmentActivity != null) {
            fbFragmentActivity.Co8(this);
        }
        C48482Bp c48482Bp = (C48482Bp) C273418w.A0D(this.A00);
        synchronized (c48482Bp) {
            c48482Bp.A01.remove(this);
        }
        this.A07 = false;
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CJK(Activity activity) {
        A00(this, "activity_pause");
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CQZ(Activity activity) {
        if (this.A01.A04) {
            this.A06.invoke("activity_resume");
        }
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CWu(Activity activity) {
        if (this.A01.A03) {
            A00(this, "activity_stop");
        }
    }

    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public void Cd3(Activity activity) {
        A00(this, "activity_user_leave_hint");
    }
}
