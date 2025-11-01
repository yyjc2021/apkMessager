package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.5vR */
/* loaded from: classes4.dex */
public final class C125475vR {
    public final C53762aQ A00;
    public final InterfaceC77103i2 A01;
    public final Resources A02;

    public C125475vR(Context context, C53762aQ c53762aQ, InterfaceC77103i2 interfaceC77103i2) {
        C24750yX.A0G(c53762aQ, 2);
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        this.A02 = resources;
        this.A00 = c53762aQ;
        this.A01 = interfaceC77103i2;
    }

    @NeverInline
    public final String A00(int i) {
        return AbstractC10760Rg.A0Z(this.A00.A00(), this.A02.getString(2132034234, AnonymousClass001.A1Z(i)));
    }

    public final String A01(List list) {
        if (!list.isEmpty()) {
            return this.A00.A01(list);
        }
        String string = this.A02.getString(2132034238);
        C24750yX.A0F(string);
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C125475vR() {
        Context contextA00;
        if (FbInjector.A02 == null) {
            contextA00 = FbInjector.A00();
        } else {
            contextA00 = FbInjector.A02;
        }
        C24750yX.A0C(contextA00);
        this(contextA00, (C53762aQ) AbstractC272018e.A05(65553), (InterfaceC77103i2) C272118f.A01(66287));
    }
}
