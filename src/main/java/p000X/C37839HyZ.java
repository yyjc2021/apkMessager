package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.HyZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37839HyZ extends FDX {
    public final C10E A00;

    public C37839HyZ() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C41655JlE c41655JlE = (C41655JlE) C272118f.A01(99673);
        C0FK c0fk = new C0FK(C070309c.A00(C18N.A0B(interfaceC90164IoA08, 36592653211075626L)), new C83953vD(C18O.A0D(), "DefaultFailOpenExternalIntentHandler"));
        C37837HyX c37837HyX = new C37837HyX();
        c37837HyX.A00 = c41655JlE;
        c37837HyX.A01 = c0fk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c37837HyX;
    }

    @Override // p000X.C10E
    public boolean A0A(Activity activity, Intent intent, int i) {
        return this.A00.A0A(activity, intent, i);
    }

    @Override // p000X.C10E
    public boolean A0B(Context context, Intent intent) {
        return this.A00.A0B(context, intent);
    }

    @Override // p000X.C10E
    public boolean A0D(Intent intent, Fragment fragment, int i) {
        return this.A00.A0D(intent, fragment, i);
    }
}
