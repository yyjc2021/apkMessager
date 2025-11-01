package p000X;

import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.http.internal.tigonengine.TigonHttpClientAdapterImpl;
import com.facebook.tigon.TigonCallbacks;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.TigonErrorException;
import com.facebook.tigon.TigonXplatService;
import com.facebook.tigon.iface.TigonRequest;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import org.apache.http.HttpResponse;

/* renamed from: X.2qM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61362qM extends TigonCallbacks {
    public final int A02;
    public final C48S A03;
    public final String A05;
    public final /* synthetic */ TigonHttpClientAdapterImpl A06;
    public long A00 = 0;
    public long A01 = -1;
    public final C61122ps A04 = (C61122ps) C272118f.A01(67711);

    public C61362qM(C48S c48s, TigonHttpClientAdapterImpl tigonHttpClientAdapterImpl, String str, int i) {
        this.A06 = tigonHttpClientAdapterImpl;
        this.A02 = i;
        this.A03 = c48s;
        if (c48s != null) {
            c48s.Bli();
        }
        this.A05 = str;
    }

    @Override // com.facebook.tigon.TigonCallbacks
    public void onBody(ByteBuffer byteBuffer) {
        TigonHttpClientAdapterImpl tigonHttpClientAdapterImpl;
        C60242oK c60242oK;
        int i;
        C61392qQ c61392qQA00;
        C61192q1 c61192q1;
        try {
            tigonHttpClientAdapterImpl = this.A06;
            c60242oK = tigonHttpClientAdapterImpl.mRequestStates;
            i = this.A02;
        } catch (Exception unused) {
            if (byteBuffer == null) {
                return;
            }
        } catch (Throwable th) {
            if (byteBuffer != null) {
                ((TigonXplatService) this.A06.mTigonService.get()).releaseBodyBuffer(byteBuffer);
            }
            throw th;
        }
        if (c60242oK.A00(i) == null || (c61392qQA00 = tigonHttpClientAdapterImpl.mRequestStates.A00(i)) == null) {
            if (byteBuffer == null) {
                return;
            }
            ((TigonXplatService) this.A06.mTigonService.get()).releaseBodyBuffer(byteBuffer);
        } else {
            synchronized (c61392qQA00) {
                c61192q1 = c61392qQA00.A03;
            }
            c61192q1.A03(byteBuffer);
        }
    }

    @Override // com.facebook.tigon.TigonCallbacks
    public void onEOM(C85983zP c85983zP) {
        Throwable th;
        TigonHttpClientAdapterImpl tigonHttpClientAdapterImpl = this.A06;
        C61392qQ c61392qQA00 = tigonHttpClientAdapterImpl.mRequestStates.A00(this.A02);
        if (c61392qQA00 != null) {
            synchronized (c61392qQA00) {
                if (c61392qQA00.A01 != 10) {
                    Preconditions.checkState(false);
                    throw C0RU.createAndThrow();
                }
                c61392qQA00.A01 = (byte) 11;
                c61392qQA00.A05 = c85983zP;
                byte b = c61392qQA00.A00;
                if (b == 2) {
                    c61392qQA00.A03.A01();
                    C61392qQ.A00(tigonHttpClientAdapterImpl, c61392qQA00, c61392qQA00.A06, c61392qQA00.A02);
                } else if (b != 3 || (th = c61392qQA00.A07) == null) {
                    c61392qQA00.A03.A01();
                } else {
                    c61392qQA00.A03.A02(th);
                    C61392qQ.A01(tigonHttpClientAdapterImpl, c61392qQA00, c61392qQA00.A07, c61392qQA00.A02);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Throwable] */
    @Override // com.facebook.tigon.TigonCallbacks
    public void onError(TigonError tigonError, C85983zP c85983zP) {
        TigonHttpClientAdapterImpl tigonHttpClientAdapterImpl = this.A06;
        C61392qQ c61392qQA00 = tigonHttpClientAdapterImpl.mRequestStates.A00(this.A02);
        if (c61392qQA00 != null) {
            String str = this.A05;
            synchronized (c61392qQA00) {
                Preconditions.checkState(AnonymousClass001.A1P(c61392qQA00.A01, 10));
                c61392qQA00.A01 = (byte) 12;
                c61392qQA00.A05 = c85983zP;
                TigonErrorException tigonErrorException = new TigonErrorException(tigonError, str);
                byte b = c61392qQA00.A00;
                if (b == 1) {
                    c61392qQA00.A03.A02(tigonErrorException);
                    c61392qQA00.A07 = tigonErrorException;
                } else if (b != 2) {
                    ?? r0 = c61392qQA00.A07;
                    if (r0 != 0) {
                        tigonErrorException = r0;
                    }
                    c61392qQA00.A03.A02(tigonErrorException);
                    C61392qQ.A01(tigonHttpClientAdapterImpl, c61392qQA00, tigonErrorException, c61392qQA00.A02);
                } else {
                    c61392qQA00.A03.A01();
                    C61392qQ.A00(tigonHttpClientAdapterImpl, c61392qQA00, c61392qQA00.A06, c61392qQA00.A02);
                }
            }
        }
    }

    @Override // com.facebook.tigon.TigonCallbacks
    public void onFirstByteFlushed(long j) {
        this.A01 = j;
    }

    @Override // com.facebook.tigon.TigonCallbacks
    public void onLastByteAcked(long j, long j2) {
        C61122ps c61122ps = this.A04;
        long j3 = this.A00;
        long j4 = (j - j2) - this.A01;
        synchronized (c61122ps) {
            if (j3 > 0 && j4 > 0) {
                c61122ps.A00.A6f(((j3 * 8.0d) / 1000.0d) / (j4 / 1000.0d));
            }
        }
    }

    @Override // com.facebook.tigon.TigonCallbacks
    public void onResponse(C85823z9 c85823z9) {
        boolean z;
        final int i;
        TigonHttpClientAdapterImpl tigonHttpClientAdapterImpl = this.A06;
        final C61392qQ c61392qQA00 = tigonHttpClientAdapterImpl.mRequestStates.A00(this.A02);
        if (c61392qQA00 != null) {
            synchronized (c61392qQA00) {
                z = c61392qQA00.A00 == 0;
            }
            if (!z) {
                Preconditions.checkState(z);
                throw C0RU.createAndThrow();
            }
            final HttpResponse httpResponseA03 = c61392qQA00.A03(c85823z9);
            synchronized (c61392qQA00) {
                i = c61392qQA00.A02;
            }
            try {
                ((Executor) tigonHttpClientAdapterImpl.mResponseHandlerExecutor.get()).execute(C0w1.A01(new Runnable() { // from class: X.3zH
                    public static final String __redex_internal_original_name = "TigonHttpClientAdapterImpl$ClientCallbacks$1";

                    @Override // java.lang.Runnable
                    public void run() throws Exception {
                        boolean z2;
                        try {
                            C61392qQ c61392qQ = c61392qQA00;
                            int i2 = i;
                            synchronized (c61392qQ) {
                                try {
                                    z2 = false;
                                    if (i2 == c61392qQ.A02) {
                                        if (c61392qQ.A01 == 12) {
                                            c61392qQ.A00 = (byte) 3;
                                        }
                                        byte b = c61392qQ.A00;
                                        if (b == 0) {
                                            z2 = true;
                                            c61392qQ.A00 = (byte) 1;
                                        } else if (b != 2 && b != 3) {
                                            throw new IllegalStateException();
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (z2) {
                                Object objA02 = c61392qQ.A02(httpResponseA03);
                                TigonHttpClientAdapterImpl tigonHttpClientAdapterImpl2 = this.A01.A06;
                                synchronized (c61392qQ) {
                                    try {
                                        if (i2 == c61392qQ.A02) {
                                            c61392qQ.A00 = (byte) 2;
                                            byte b2 = c61392qQ.A01;
                                            if (b2 == 11 || b2 == 12) {
                                                C61392qQ.A00(tigonHttpClientAdapterImpl2, c61392qQ, objA02, i2);
                                            } else {
                                                c61392qQ.A06 = objA02;
                                                c61392qQ.A07 = null;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        } catch (IOException e) {
                            c61392qQA00.A04(this.A01.A06, e, i);
                        } catch (Exception e2) {
                            TigonHttpClientAdapterImpl tigonHttpClientAdapterImpl3 = this.A01.A06;
                            if (tigonHttpClientAdapterImpl3.mRethrowGeneralExceptions) {
                                throw e2;
                            }
                            c61392qQA00.A04(tigonHttpClientAdapterImpl3, e2, i);
                        }
                    }
                }, "TigonHttpClientAdapterImpl_handleResponse", ReqContextTypeResolver.sProvider == null ? 0 : 7));
            } catch (RejectedExecutionException e) {
                c61392qQA00.A04(tigonHttpClientAdapterImpl, e, i);
            }
        }
    }

    @Override // com.facebook.tigon.TigonCallbacks
    public void onStarted(TigonRequest tigonRequest) {
        C61392qQ c61392qQA00 = this.A06.mRequestStates.A00(this.A02);
        if (c61392qQA00 != null) {
            c61392qQA00.A06(tigonRequest);
        }
        if (this.A03 != null) {
            tigonRequest.url();
        }
    }

    @Override // com.facebook.tigon.TigonCallbacks
    public void onUploadProgress(long j, long j2) {
        if (this.A06.mRequestStates.A00(this.A02) != null) {
            this.A00 = j;
            C48S c48s = this.A03;
            if (c48s != null) {
                c48s.CcY(j);
            }
        }
    }

    @Override // com.facebook.tigon.TigonCallbacks
    public void onWillRetry(TigonError tigonError, C85983zP c85983zP) {
        C61392qQ c61392qQA00 = this.A06.mRequestStates.A00(this.A02);
        if (c61392qQA00 != null) {
            c61392qQA00.A05(tigonError, c85983zP);
        }
    }
}
