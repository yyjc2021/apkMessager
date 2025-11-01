package p000X;

import android.content.Context;
import android.widget.TextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class J8T {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    public void A00(TextView textView, String str, String str2, String str3, int i) {
        A01(textView, ECG.A0v(this.A00, i), str, str2, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01(TextView textView, String str, String str2, String str3, String str4) {
        AbstractC36439HSu.A1E(textView);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) str2);
        ImmutableList immutableListM411of2 = ImmutableList.m411of((Object) new C82663sU(str3, str4));
        Preconditions.checkArgument(AnonymousClass001.A1P(immutableListM411of.size(), immutableListM411of2.size()));
        Context context = this.A00;
        int iA00 = C41962JsX.A00(context);
        C0DK c0dk = new C0DK(context.getResources());
        c0dk.A03(str);
        for (int i = 0; i < immutableListM411of.size(); i++) {
            C82663sU c82663sU = (C82663sU) immutableListM411of2.get(i);
            c0dk.A06(new C37177Hjv(c82663sU, this, iA00), C18N.A0w(immutableListM411of, i), (String) c82663sU.A00, 33);
        }
        textView.setText(c0dk.A00());
    }
}
