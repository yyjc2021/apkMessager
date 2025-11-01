package p000X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.4Dm */
/* loaded from: classes3.dex */
public interface InterfaceC89104Dm extends InterfaceC09350Kg {
    boolean ADx(Throwable th);

    void AHA();

    void BUr(Function1 function1);

    boolean BV1();

    boolean BVw();

    void CsY(Object obj, Function3 function3);

    @Deprecated(level = EnumC12680ac.A04, message = "Use the overload that also accepts the `value` and the coroutine context in lambda", replaceWith = @ReplaceWith(expression = "resume(value) { cause, _, _ -> onCancellation(cause) }", imports = {}))
    void CsZ(Function1 function1, Object obj);

    void Csd(Object obj, AbstractC63382tr abstractC63382tr);

    Object DG9(Object obj, Function3 function3);
}
