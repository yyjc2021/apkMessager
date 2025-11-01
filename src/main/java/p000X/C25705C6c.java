package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.C6c, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25705C6c extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "MessengerSupportInboxItemDetailReasonFragment";
    public FbUserSession A00;
    public C34123G7z A01 = null;
    public final C0M4 A04 = C271818c.A00(16437);
    public String A02 = null;
    public boolean A03 = false;

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18O.A0C().A05(this);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(484296366);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(-255340294, iA02);
        return lithoViewA1Y;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1273474294);
        super.onDestroyView();
        this.A03 = false;
        C0DX.A08(692737341, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-809431373);
        super.onStart();
        C0DX.A08(57870331, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-1569037964);
        super.onStop();
        C0DX.A08(-1690916680, iA02);
    }
}
