package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.C6q, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25719C6q extends AbstractC25831CFz implements C4AH {
    public static final String __redex_internal_original_name = "ContactCardPreferenceFragment";
    public FbUserSession A00;
    public CPD A01;
    public CVQ A02;
    public Boolean A03;
    public Integer A04;
    public Integer A05;
    public boolean A06;
    public boolean A07;
    public final C26904ClT A08 = new C26904ClT(this);
    public final InterfaceC878747m A09 = new DN0(this, 2);
    public final C26905ClU A0A = new C26905ClU(this);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        AbstractC35081fI.A00(this, this.A09);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            CVQ cvq = (CVQ) C1C7.A05(fbUserSession, 115604);
            this.A02 = cvq;
            if (cvq != null) {
                C26905ClU c26905ClU = this.A0A;
                C24750yX.A0G(c26905ClU, 0);
                cvq.A03 = c26905ClU;
                this.A07 = bundle != null ? bundle.getBoolean("is_first_fetch") : true;
                this.A01 = (CPD) AbstractC22356AkH.A0l(this, 115553);
                return;
            }
            str = "contactCardPreferenceManager";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -563789917);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        frameLayoutA0K.setClickable(true);
        frameLayoutA0K.addView(A1Y(layoutInflater, viewGroup));
        C0DX.A08(-1563460674, iA05);
        return frameLayoutA0K;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(1233937110);
        super.onDestroy();
        CVQ cvq = this.A02;
        if (cvq == null) {
            C24750yX.A0O("contactCardPreferenceManager");
            throw C0RU.createAndThrow();
        }
        if (cvq.A06) {
            AbstractC45281yp.A01(cvq.A04, AbstractC22356AkH.A0Z(cvq.A01));
            cvq.A06 = false;
        }
        cvq.A03 = null;
        C0DX.A08(-347951347, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("is_first_fetch", this.A07);
    }
}
