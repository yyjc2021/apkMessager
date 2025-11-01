package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KZa */
/* loaded from: classes8.dex */
public final class RunnableC43130KZa implements Runnable {
    public static final String __redex_internal_original_name = "AutofillToastLauncher$showToastOnUiThread$1";
    public final /* synthetic */ NG9 A00;
    public final /* synthetic */ C41875Jqv A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ C03R A03;
    public final /* synthetic */ Function0 A04;
    public final /* synthetic */ Function0 A05;
    public final /* synthetic */ Function1 A06;

    public RunnableC43130KZa(NG9 ng9, C41875Jqv c41875Jqv, String str, C03R c03r, Function0 function0, Function0 function02, Function1 function1) {
        this.A01 = c41875Jqv;
        this.A00 = ng9;
        this.A02 = str;
        this.A03 = c03r;
        this.A05 = function0;
        this.A04 = function02;
        this.A06 = function1;
    }

    @Override // java.lang.Runnable
    public void run() {
        C41875Jqv c41875Jqv = this.A01;
        String str = this.A02;
        C03R c03r = this.A03;
        Function0 function0 = this.A05;
        Function0 function02 = this.A04;
        Function1 function1 = this.A06;
        C40289J8k c40289J8kA00 = C41875Jqv.A00(c41875Jqv, str, c03r, function02);
        if (function1 != null) {
            function1.invoke(c40289J8kA00);
        }
        if (function0 != null) {
            function0.invoke();
        }
        c40289J8kA00.A01();
    }
}
