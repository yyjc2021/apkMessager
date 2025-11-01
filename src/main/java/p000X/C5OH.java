package p000X;

import android.os.Parcelable;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5OH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5OH extends AnonymousClass794 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A0A;
    public LiveData A00;
    public FbUserSession A01;
    public E9N A02;
    public ThreadKey A03;
    public C188438uU A04;
    public AnonymousClass289 A05;
    public Executor A06;
    public C0K4 A07;
    public Function1 A08;
    public boolean A09;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A0A = new AnonymousClass289(InterfaceC161587hM.class, "GCUCountdownDataSource");
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A05;
    }
}
