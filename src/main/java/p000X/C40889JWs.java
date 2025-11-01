package p000X;

import androidx.activity.ComponentActivity;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.JWs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40889JWs {
    public int A00;
    public AbstractC10740Re A01;
    public Function1 A02;
    public final ComponentActivity A03;
    public final String A04;

    @NeverInline
    public C40889JWs(ComponentActivity componentActivity, String str) {
        C18P.A1I(str, componentActivity);
        this.A04 = str;
        this.A03 = componentActivity;
        this.A02 = null;
        this.A00 = AbstractC41084Jbt.A00(componentActivity, str);
    }

    public final void A00() {
        Function1 function1;
        int iA00 = AbstractC41084Jbt.A00(this.A03, this.A04);
        boolean zA1P = AnonymousClass001.A1P(this.A00, iA00);
        this.A00 = iA00;
        if (zA1P || (function1 = this.A02) == null) {
            return;
        }
        JYT jyt = new JYT();
        jyt.A00 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(jyt);
    }
}
