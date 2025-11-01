package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;

/* loaded from: classes11.dex */
public final class TY0 implements View.OnTouchListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C58401TDe A02;
    public final /* synthetic */ TVv A03;
    public final /* synthetic */ String A04;

    public TY0(FbUserSession fbUserSession, C58401TDe c58401TDe, TVv tVv, String str, int i) {
        this.A03 = tVv;
        this.A02 = c58401TDe;
        this.A00 = i;
        this.A04 = str;
        this.A01 = fbUserSession;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
    
        if (r2 != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        TVv tVv = this.A03;
        int[] iArr = TVv.A0U;
        if (tVv.A0G != null) {
            C58401TDe c58401TDe = this.A02;
            if (c58401TDe.A00) {
                boolean z = c58401TDe.A01 ? false : true;
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 3) {
                        }
                    } else if (z) {
                        c58401TDe.A01 = true;
                        c58401TDe.A02 = true;
                        c58401TDe.A00 = false;
                        int i2 = tVv.A01;
                        int i3 = this.A00;
                        if (i2 == i3) {
                            String str = this.A04;
                            FbUserSession fbUserSession = this.A01;
                            if (AbstractC56224RyX.A0X(tVv) != null) {
                                C58540TMl c58540TMl = (C58540TMl) C1C7.A04(fbUserSession, 163908);
                                InterfaceC36408HRi interfaceC36408HRi = tVv.A0J;
                                Preconditions.checkNotNull(interfaceC36408HRi);
                                c58540TMl.A02(AbstractC34428GQz.A02(AbstractC56224RyX.A0X(tVv), i3, false), str, AbstractC93734aB.A07(((EIG) interfaceC36408HRi).A01.A05 + 86400000));
                                InterfaceC36408HRi interfaceC36408HRi2 = tVv.A0J;
                                Preconditions.checkNotNull(interfaceC36408HRi2);
                                TVv.A04(fbUserSession, tVv, interfaceC36408HRi2, str, i3);
                                InterfaceC36408HRi interfaceC36408HRi3 = tVv.A0J;
                                Preconditions.checkNotNull(interfaceC36408HRi3);
                                TVv.A07(tVv, interfaceC36408HRi3, str, i3);
                                TVv.A03(fbUserSession, tVv);
                                C0M4 c0m4 = tVv.A09;
                                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                                C28061Ce c28061Ce = GI1.A0S;
                                if (!fbSharedPreferencesA0Q.Ac7(c28061Ce, false)) {
                                    C18N.A1I(C18P.A0V(c0m4), c28061Ce, true);
                                }
                            }
                        }
                        i = -1;
                    }
                    tVv.A01 = i;
                    return true;
                }
                if (z) {
                    i = this.A00;
                    tVv.A01 = i;
                    return true;
                }
            }
        }
        return false;
    }
}
