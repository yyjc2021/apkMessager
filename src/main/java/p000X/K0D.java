package p000X;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class K0D implements View.OnFocusChangeListener {

    /* renamed from: $t */
    public final int f2319$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public K0D(int i, Object obj, Object obj2, Object obj3) {
        this.f2319$t = i;
        this.A00 = obj;
        this.A01 = obj3;
        this.A02 = obj2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (this.f2319$t == 0) {
            HTZ htz = (HTZ) this.A00;
            InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
            C118825ig c118825ig = (C118825ig) this.A02;
            C36443HSz c36443HSz = new C36443HSz();
            c36443HSz.A02(Boolean.valueOf(z));
            AbstractC36766Hcw.A03(htz, c118825ig, c36443HSz, interfaceC44543KyP);
            return;
        }
        if (z) {
            return;
        }
        JW6 jw6 = (JW6) this.A00;
        TextView textView = (TextView) this.A01;
        ImageView imageView = (ImageView) this.A02;
        textView.setTransformationMethod(PasswordTransformationMethod.getInstance());
        AbstractC36436HSr.A1F(imageView, EnumC34131dQ.A31, AbstractC36435HSq.A0q(jw6.A01));
        jw6.A00 = true;
    }
}
