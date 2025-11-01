package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2Bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C48382Bf extends C0RQ implements Function1 {
    public final /* synthetic */ String $errorCategory;
    public final /* synthetic */ String $errorMessage;
    public final /* synthetic */ C0M4 $reporter;
    public final /* synthetic */ Function0 $shouldSampleWithSoftError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C48382Bf(C0M4 c0m4, String str, String str2, Function0 function0) {
        super(1);
        this.$shouldSampleWithSoftError = function0;
        this.$reporter = c0m4;
        this.$errorCategory = str;
        this.$errorMessage = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        Throwable th = (Throwable) obj;
        if (((Boolean) this.$shouldSampleWithSoftError.invoke()).booleanValue()) {
            C18N.A0I(this.$reporter).softReport(this.$errorCategory, this.$errorMessage, th);
        }
        if (th == null) {
            throw AnonymousClass001.A0O();
        }
        throw th;
    }
}
