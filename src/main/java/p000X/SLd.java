package p000X;

import com.facebook.resources.p103ui.FbTextView;
import java.util.Random;

/* loaded from: classes11.dex */
public final class SLd extends HU3 {
    public final /* synthetic */ C56629SMl A00;

    public SLd(C56629SMl c56629SMl) {
        this.A00 = c56629SMl;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        C56629SMl c56629SMl = this.A00;
        Random random = C56629SMl.A0i;
        if (c56629SMl.A0T == C0RG.A00) {
            c56629SMl.A0J.setVisibility(0);
            c56629SMl.A0B.setVisibility(4);
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        FbTextView fbTextView;
        int i;
        Integer num;
        Integer num2;
        float fA01 = (float) AbstractC36438HSt.A01(c113475Ty);
        C56629SMl c56629SMl = this.A00;
        Random random = C56629SMl.A0i;
        c56629SMl.A0B.setY(fA01);
        if (C56629SMl.A0A(c56629SMl) && fA01 > c56629SMl.A0S.getTop() && (num2 = c56629SMl.A0T) != C0RG.A0C && num2 != C0RG.A0Y) {
            fbTextView = c56629SMl.A0K;
            i = c56629SMl.A06;
        } else if (C56629SMl.A0A(c56629SMl) && fA01 < c56629SMl.A0S.getTop() && (num = c56629SMl.A0T) != C0RG.A0C && num != C0RG.A0Y) {
            fbTextView = c56629SMl.A0K;
            i = c56629SMl.A05;
        } else {
            if (!C56629SMl.A0A(c56629SMl) || fA01 >= c56629SMl.A0S.getTop()) {
                return;
            }
            Integer num3 = c56629SMl.A0T;
            if (num3 != C0RG.A0C && num3 != C0RG.A0Y) {
                return;
            }
            fbTextView = c56629SMl.A0K;
            i = c56629SMl.A04;
        }
        fbTextView.setTextColor(i);
    }
}
