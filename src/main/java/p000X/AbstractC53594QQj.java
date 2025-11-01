package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function0;

/* renamed from: X.QQj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53594QQj {
    public final C273418w A00 = C273518x.A00(16424);
    public final C0K4 A02 = AnonymousClass016.A01(C74883c1.A00);
    public final C0K4 A01 = AnonymousClass016.A01(C55271ReW.A00);

    public QQU A01() {
        return (QQU) C273418w.A0D(((C51712Oyg) this).A01);
    }

    public final ListenableFuture A02(Function0 function0) {
        try {
            ListenableFuture listenableFutureSubmit = ((AnonymousClass469) this.A01.getValue()).submit(new RYD(function0, 1));
            C24750yX.A0F(listenableFutureSubmit);
            return listenableFutureSubmit;
        } catch (Throwable th) {
            return AbstractC165617oR.A0h(th);
        }
    }

    public final String A03(FbUserSession fbUserSession, String str, int i) {
        byte[] resourceToMemory;
        AbstractC93754aD.A1K(fbUserSession, str);
        C273418w.A07(this.A00).A00();
        A01().A01("fetch_storage_data_internal_start", i);
        try {
            resourceToMemory = ((C52232Tc) this.A02.getValue()).readResourceToMemory(str);
        } catch (Throwable th) {
            AbstractC93754aD.A1H((C0NX) C273418w.A0D(((C51712Oyg) this).A02), AbstractC10760Rg.A0Z("Error reading data for ", str), th, 970532449);
            A01().A00(i, "error_read_data");
            resourceToMemory = null;
        }
        A01().A01("fetch_storage_data_internal_end", i);
        if (resourceToMemory != null) {
            return AbstractC44810L6p.A0v(resourceToMemory);
        }
        return null;
    }
}
