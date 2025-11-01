package p000X;

import android.os.Build;
import android.os.Looper;
import androidx.activity.ComponentActivity;
import kotlin.jvm.functions.Function0;

/* renamed from: X.07I, reason: invalid class name */
/* loaded from: classes.dex */
public final class C07I extends C0RQ implements Function0 {
    public final /* synthetic */ ComponentActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07I(ComponentActivity componentActivity) {
        super(0);
        this.this$0 = componentActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        final ComponentActivity componentActivity = this.this$0;
        final C08B c08b = new C08B(new Runnable() { // from class: X.08A
            public static final String __redex_internal_original_name = "ComponentActivity$onBackPressedDispatcher$2$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C07I.A00(componentActivity);
            }
        });
        final ComponentActivity componentActivity2 = this.this$0;
        if (Build.VERSION.SDK_INT >= 33) {
            if (C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                componentActivity2.A0A(c08b);
                return c08b;
            }
            AnonymousClass001.A09().post(new Runnable() { // from class: X.0RS
                public static final String __redex_internal_original_name = "ComponentActivity$onBackPressedDispatcher$2$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    componentActivity2.A0A(c08b);
                }
            });
        }
        return c08b;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void A00(ComponentActivity componentActivity) throws Throwable {
        String message;
        String str;
        try {
            super/*android.app.Activity*/.onBackPressed();
        } catch (IllegalStateException e) {
            e = e;
            message = e.getMessage();
            str = "Can not perform this action after onSaveInstanceState";
            if (C24750yX.areEqual(message, str)) {
                throw e;
            }
        } catch (NullPointerException e2) {
            e = e2;
            message = e.getMessage();
            str = "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference";
            if (C24750yX.areEqual(message, str)) {
            }
        }
    }
}
