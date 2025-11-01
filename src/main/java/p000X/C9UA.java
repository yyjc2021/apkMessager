package p000X;

import com.facebook.rsys.callmanager.callclient.gen.CallClient;
import com.facebook.rsys.callmanager.gen.Call;
import com.facebook.rsys.execution.gen.Task;
import kotlin.jvm.functions.Function2;

/* renamed from: X.9UA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9UA extends Task {

    /* renamed from: $t */
    public final int f699$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C9UA(int i, Object obj, Object obj2, Object obj3) {
        this.f699$t = i;
        this.A02 = obj;
        this.A00 = obj3;
        this.A01 = obj2;
    }

    @Override // com.facebook.rsys.execution.gen.Task
    public void run() {
        if (this.f699$t != 0) {
            ((Function2) this.A01).invoke(this.A00, this.A02);
            return;
        }
        C8SP.A01((C8SP) this.A02, (CallClient) this.A01, (Call) this.A00);
    }
}
