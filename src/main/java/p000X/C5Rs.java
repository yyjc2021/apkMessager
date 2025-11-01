package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxObservable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5Rs, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5Rs {
    /* JADX WARN: Type inference failed for: r0v0, types: [X.5Rt] */
    public static final C5Rt A00(final Function0 function0, final Function1 function1) {
        return new LiveData(function1) { // from class: X.5Rt
            public C4AO A00;
            public final MailboxCallback A01;

            {
                this.A01 = new C22414AlE(function1, this, 7);
            }

            @Override // androidx.lifecycle.LiveData
            public void onActive() {
                this.A00 = (C4AO) ((MailboxObservable) this.A02.invoke()).addResultCallback(this.A01);
            }

            @Override // androidx.lifecycle.LiveData
            public void onInactive() {
                C4AO c4ao = this.A00;
                if (c4ao == null) {
                    throw AnonymousClass001.A0O();
                }
                c4ao.removeResultCallback(this.A01);
                c4ao.addResultCallback(new C187358rd(c4ao, 35));
                this.A00 = null;
            }
        };
    }
}
