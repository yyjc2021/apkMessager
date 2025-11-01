package p000X;

import android.content.Context;
import android.view.View;

/* loaded from: classes7.dex */
public final class FG7 extends C99o {
    public final /* synthetic */ C34097G4y A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FG7(C34097G4y c34097G4y, String str) {
        super(str);
        this.A00 = c34097G4y;
    }

    @Override // p000X.C99o, android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        super.onClick(view);
        C34097G4y c34097G4y = this.A00;
        C111455Kn c111455Kn = (C111455Kn) C273418w.A0D(c34097G4y.A05);
        Context contextA0B = AbstractC93734aB.A0B(view);
        String packageName = c34097G4y.A02.getPackageName();
        C24750yX.A0C(packageName);
        c111455Kn.A06(contextA0B, packageName);
    }
}
