package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.text.SimpleVariableTextLayoutView;
import java.util.Random;

/* loaded from: classes11.dex */
public final class SLY extends HU3 {
    public final FbUserSession A00;
    public final /* synthetic */ C56629SMl A01;

    public SLY(FbUserSession fbUserSession, C56629SMl c56629SMl) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = c56629SMl;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        String str;
        C24750yX.A0G(c113475Ty, 0);
        float f = (float) c113475Ty.A09.A00;
        C56629SMl c56629SMl = this.A01;
        Random random = C56629SMl.A0i;
        SimpleVariableTextLayoutView simpleVariableTextLayoutView = c56629SMl.A0S;
        simpleVariableTextLayoutView.setScaleX(f);
        simpleVariableTextLayoutView.setScaleY(f);
        if (f < 1.0f || !c56629SMl.A0f) {
            return;
        }
        c56629SMl.A0f = false;
        C56629SMl.A06(c56629SMl);
        c56629SMl.A0T = C0RG.A00;
        C56629SMl.A08(c56629SMl);
        c56629SMl.A0A.setVisibility(8);
        c56629SMl.A0C.setVisibility(8);
        c56629SMl.A0B.setVisibility(4);
        SimpleVariableTextLayoutView simpleVariableTextLayoutView2 = c56629SMl.A0S;
        simpleVariableTextLayoutView2.setVisibility(0);
        FbTextView fbTextView = c56629SMl.A0J;
        fbTextView.setVisibility(0);
        C56629SMl.A01(c56629SMl.A0K, c56629SMl, 0);
        C56629SMl.A01(fbTextView, c56629SMl, 0);
        fbTextView.setTextColor(c56629SMl.A04);
        String str2 = c56629SMl.A0Y;
        if (str2 == null) {
            str2 = "";
        }
        simpleVariableTextLayoutView2.A09(str2);
        C113475Ty c113475Ty2 = c56629SMl.A0M;
        if (c113475Ty2 == null) {
            str = "redSpring";
        } else {
            c113475Ty2.A06(0.0d);
            c113475Ty2.A02();
            C113475Ty c113475Ty3 = c56629SMl.A0Q;
            if (c113475Ty3 != null) {
                c113475Ty3.A06(0.0d);
                c113475Ty3.A02();
                c56629SMl.A0E(0.0d);
                return;
            }
            str = "whiteSpring";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
