package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5j, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23363B5j extends C62082rd implements InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "CreatePromptExtensionFragment";
    public FbUserSession A00;
    public InterfaceC44599KzJ A01;
    public C118315hS A02;
    public CT4 A03;
    public final C273418w A04 = AbstractC22354AkF.A0V(this);

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        C24750yX.A0G(interfaceC44599KzJ, 0);
        this.A01 = interfaceC44599KzJ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        int iA02 = C0DX.A02(-1990728680);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L != null) {
            this.A03 = (CT4) C1C7.A05(fbUserSessionA0L, 82389);
            this.A02 = AbstractC22359AkK.A0e();
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                C33151bO c33151bO = (C33151bO) C1C7.A05(fbUserSession, 68393);
                Context context = getContext();
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A04);
                    boolean zA00 = c33151bO.A00();
                    String[] stringArray = AbstractC93744aC.A05(this).getStringArray(R.array._name_removed__res_0x7f03003c);
                    C24750yX.A0C(stringArray);
                    C08020Dh c08020Dh = AbstractC08010Dg.A00;
                    C24750yX.A0G(c08020Dh, 1);
                    for (int length = stringArray.length - 1; length > 0; length--) {
                        int iA05 = c08020Dh.A05(length + 1);
                        String str = stringArray[length];
                        stringArray[length] = stringArray[iA05];
                        stringArray[iA05] = str;
                    }
                    List listA0D = AbstractC061004r.A0D(stringArray);
                    C24750yX.A0G(migColorSchemeA0o, 2);
                    C9LL c9ll = new C9LL();
                    c9ll.A00 = fbUserSession2;
                    c9ll.A02 = migColorSchemeA0o;
                    c9ll.A04 = zA00;
                    c9ll.A03 = listA0D;
                    c9ll.A01 = this;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    LithoView lithoViewA01 = LithoView.A01(context, c9ll);
                    C0DX.A08(1499008453, iA02);
                    return lithoViewA01;
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
