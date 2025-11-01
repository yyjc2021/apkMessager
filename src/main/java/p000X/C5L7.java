package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.5L7 */
/* loaded from: classes4.dex */
public abstract class C5L7 {
    public static final Object A00(final ListenableFuture listenableFuture, InterfaceC09350Kg interfaceC09350Kg) {
        try {
            if (listenableFuture.isDone()) {
                return C1FZ.A00(listenableFuture);
            }
            String str = C42811uK.__redex_internal_original_name;
            final C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
            c42811uK.A0G();
            listenableFuture.addListener(new Runnable(listenableFuture, c42811uK) { // from class: X.5L8
                public static final String __redex_internal_original_name = "ToContinuation";
                public final ListenableFuture A00;
                public final InterfaceC89104Dm A01;

                {
                    this.A00 = listenableFuture;
                    this.A01 = c42811uK;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ListenableFuture listenableFuture2 = this.A00;
                    if (listenableFuture2.isCancelled()) {
                        this.A01.ADx(null);
                        return;
                    }
                    try {
                        this.A01.resumeWith(C1FZ.A00(listenableFuture2));
                    } catch (ExecutionException e) {
                        InterfaceC89104Dm interfaceC89104Dm = this.A01;
                        Throwable cause = e.getCause();
                        C24750yX.A0F(cause);
                        interfaceC89104Dm.resumeWith(C0AX.A00(cause));
                    }
                }
            }, C1E5.A01);
            c42811uK.BUr(new S1O(listenableFuture, 6));
            return c42811uK.A0F();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            C24750yX.A0F(cause);
            throw cause;
        }
    }

    public static final C3VO A01(Integer num, InterfaceC09530Lf interfaceC09530Lf, Function2 function2, C4D0 c4d0) {
        C161047gU c161047gU = new C161047gU(AbstractC42691u8.A02(interfaceC09530Lf, c4d0), true);
        C3VO c3vo = new C3VO();
        c3vo.A01 = c161047gU;
        c3vo.A00 = C18N.A0f();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c161047gU.A00 = c3vo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c161047gU.A0X(num, c161047gU, function2);
        return c161047gU.A00;
    }

    public static final C3VO A02(C4BV c4bv) {
        C3VO c3vo = new C3VO();
        c3vo.A01 = c4bv;
        c3vo.A00 = C18N.A0f();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4bv.BUu(new C44819L7a(c3vo, c4bv, 11));
        return c3vo;
    }
}
