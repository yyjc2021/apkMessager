package p000X;

import android.content.Context;
import com.facebook.common.build.BuildConstants;

/* renamed from: X.0Pl, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Pl {
    public static C0Pl A03;
    public Context A00;
    public final int A01 = BuildConstants.A01();
    public final InterfaceC056402f A02;

    public C0Pl(Context context) {
        this.A02 = C5YL.A00(context).A01();
        int i = this.A02.getInt("native_version", -1);
        if (i == -1 || i != this.A01) {
            C06F c06fA01 = C06F.A01(this.A02);
            c06fA01.A06();
            c06fA01.A08("native_version", this.A01);
            c06fA01.A0D();
        }
    }
}
