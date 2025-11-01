package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: X.4Br, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC88744Br {
    public static final String A00;

    static {
        String strA00 = C101804pE.A00("WorkerWrapper");
        C24750yX.A0C(strA00);
        A00 = strA00;
    }

    public static final Object A00(AbstractC44838L7w abstractC44838L7w, final ListenableFuture listenableFuture, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj;
        try {
            if (!listenableFuture.isDone()) {
                String str = C42811uK.__redex_internal_original_name;
                final C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
                c42811uK.A0G();
                listenableFuture.addListener(new Runnable(listenableFuture, c42811uK) { // from class: X.4CE
                    public static final String __redex_internal_original_name = "ToContinuation";
                    public final ListenableFuture A00;
                    public final InterfaceC89104Dm A01;

                    {
                        this.A00 = listenableFuture;
                        this.A01 = c42811uK;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        Object obj2;
                        ListenableFuture listenableFuture2 = this.A00;
                        if (listenableFuture2.isCancelled()) {
                            this.A01.ADx(null);
                            return;
                        }
                        try {
                            InterfaceC89104Dm interfaceC89104Dm = this.A01;
                            boolean z = false;
                            while (true) {
                                try {
                                    obj2 = listenableFuture2.get();
                                    break;
                                } catch (InterruptedException unused) {
                                    z = true;
                                } catch (Throwable th) {
                                    if (z) {
                                        AnonymousClass001.A16();
                                    }
                                    throw th;
                                }
                            }
                            if (z) {
                                AnonymousClass001.A16();
                            }
                            interfaceC89104Dm.resumeWith(obj2);
                        } catch (ExecutionException e) {
                            InterfaceC89104Dm interfaceC89104Dm2 = this.A01;
                            Throwable cause = e.getCause();
                            C24750yX.A0F(cause);
                            interfaceC89104Dm2.resumeWith(C0AX.A00(cause));
                        }
                    }
                }, C5KV.A01);
                c42811uK.BUr(new C4MD(0, abstractC44838L7w, listenableFuture));
                return c42811uK.A0F();
            }
            boolean z = false;
            while (true) {
                try {
                    obj = listenableFuture.get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        AnonymousClass001.A16();
                    }
                    throw th;
                }
            }
            if (!z) {
                return obj;
            }
            AnonymousClass001.A16();
            return obj;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            C24750yX.A0F(cause);
            throw cause;
        }
    }
}
