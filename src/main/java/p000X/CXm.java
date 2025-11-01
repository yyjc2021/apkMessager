package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class CXm {
    public Context A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C0K4 A06;
    public C0K4 A07;
    public C0K4 A08;
    public C0K4 A09;
    public C0K4 A0A;
    public C0K4 A0B;
    public C0K4 A0C;

    public final D96 A00(CLL cll) {
        D96 d96;
        C0K4 c0k4;
        switch (AbstractC22359AkK.A03(cll)) {
            case 0:
                d96 = (C5K) this.A06.getValue();
                return d96;
            case 1:
                c0k4 = this.A07;
                d96 = (C5L) c0k4.getValue();
                return d96;
            case 2:
                d96 = (C5J) this.A09.getValue();
                return d96;
            case 3:
                c0k4 = this.A08;
                d96 = (C5L) c0k4.getValue();
                return d96;
            case 4:
                c0k4 = this.A0B;
                d96 = (C5L) c0k4.getValue();
                return d96;
            case 5:
                c0k4 = this.A0A;
                d96 = (C5L) c0k4.getValue();
                return d96;
            case 6:
                c0k4 = this.A0C;
                d96 = (C5L) c0k4.getValue();
                return d96;
            default:
                throw C18N.A16();
        }
    }
}
