package p000X;

import android.content.ContentResolver;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* renamed from: X.A8z */
/* loaded from: classes5.dex */
public final class C21117A8z implements C4H3, InterfaceC162087iA, CallerContextable {
    public static final CallerContext A07 = CallerContext.A06(C21117A8z.class);
    public static final String __redex_internal_original_name = "AddressBookPeriodicRunner";
    public Context A00;
    public C1D3 A01;
    public InterfaceC17960lN A02;
    public C199769cM A03;
    public BlueServiceOperationFactory A04;
    public Object A05;
    public volatile C47g A06;

    @Override // p000X.C4H3
    public void AG0() {
        C47g c47g;
        if (this.A06 != null) {
            synchronized (this.A05) {
                c47g = null;
                if (this.A06 != null) {
                    C47g c47g2 = this.A06;
                    this.A06 = null;
                    c47g = c47g2;
                }
            }
            if (c47g != null) {
                c47g.cancel(false);
            }
        }
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) throws C198589Zs {
        C1EZ c1ezA00;
        C199769cM c199769cM;
        if (!c51k.A01()) {
            return false;
        }
        FbUserSession fbUserSessionA00 = c51k.A00();
        synchronized (this) {
            if (this.A06 == null) {
                boolean z = false;
                try {
                    c199769cM = this.A03;
                } catch (C198589Zs unused) {
                }
                try {
                    long jA00 = c199769cM.A01.A00(AbstractC103994te.A02, -1L);
                    C104004tf c104004tf = AbstractC103994te.A01;
                    C1D3 c1d3 = this.A01;
                    String string = c1d3.A04().toString();
                    try {
                        String strA01 = c199769cM.A01.A01(c104004tf);
                        if (strA01 == null) {
                            strA01 = string;
                        }
                        long jNow = this.A02.now() - jA00;
                        if (jNow >= 0) {
                            if (jA00 != -1) {
                                if (jNow < TimeUnit.HOURS.toMillis(24L)) {
                                    if (!AbstractC29281Ij.A0B(c1d3.A04().toString(), strA01)) {
                                    }
                                    return true;
                                }
                            }
                        }
                        z = true;
                        if (z) {
                            synchronized (this.A05) {
                                try {
                                    if (this.A06 == null) {
                                        c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), fbUserSessionA00, A07, this.A04, C18M.A00(592), 1209839013), true);
                                        this.A06 = c1ezA00;
                                    } else {
                                        c1ezA00 = null;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (c1ezA00 != null) {
                                try {
                                    OperationResult operationResult = (OperationResult) c1ezA00.get();
                                    if (operationResult != null && operationResult.success) {
                                        ContentResolver contentResolver = this.A00.getApplicationContext().getContentResolver();
                                        String[] strArr = Ft0.A0D;
                                        for (Integer num : C0RG.A00(10)) {
                                            contentResolver.notifyChange(GLW.A00(num), null);
                                        }
                                        synchronized (this.A05) {
                                            this.A06 = null;
                                        }
                                    }
                                } catch (InterruptedException | ExecutionException unused2) {
                                }
                                synchronized (this.A05) {
                                    try {
                                        this.A06 = null;
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                        return true;
                    } catch (IllegalStateException e) {
                        c199769cM.A00.softReport("AddressBookPeriodicRunner.DBPropertyUtilWithValueRetrievalErrorHandling", "Failed to get value in getValueForKey", e);
                        throw new C198589Zs(e);
                    }
                } catch (IllegalStateException e2) {
                    c199769cM.A00.softReport("AddressBookPeriodicRunner.DBPropertyUtilWithValueRetrievalErrorHandling", "Failed to get value in getValueForKeyAsLong", e2);
                    throw new C198589Zs(e2);
                }
            }
            return false;
        }
    }
}
