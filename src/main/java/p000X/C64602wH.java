package p000X;

import android.content.ContentResolver;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;

/* renamed from: X.2wH */
/* loaded from: classes2.dex */
public final class C64602wH extends AbstractC64512w6 {
    public final ContentResolver A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C64602wH(ContentResolver contentResolver, C2EG c2eg, Executor executor) {
        super(c2eg, executor);
        C18P.A1J(executor, contentResolver);
        this.A00 = contentResolver;
    }
}
