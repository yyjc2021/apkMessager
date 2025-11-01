package p000X;

import android.os.Environment;
import java.io.File;

/* renamed from: X.MsI */
/* loaded from: classes9.dex */
public final class C48025MsI {
    public final C273418w A00;
    public final C273418w A01;
    public final File A02;

    public C48025MsI() {
        C273418w c273418wA00 = C273518x.A00(132523);
        this.A01 = c273418wA00;
        this.A00 = C273318u.A00(100725);
        C273418w.A0G(c273418wA00);
        synchronized (C0RC.class) {
        }
        this.A02 = AnonymousClass001.A0F(Environment.getExternalStorageDirectory(), (String) C273418w.A0D(this.A00));
    }
}
