package p000X;

import android.content.IntentFilter;
import java.util.Collection;
import kotlin.Deprecated;

@Deprecated(message = "Please use new secure receivers see  https://fburl.com/secure_receiver")
/* renamed from: X.0ym */
/* loaded from: classes.dex */
public abstract class C0ym extends AbstractC09500La {
    public IntentFilter A00;
    public C0SJ A01;
    public Collection A02;

    @Override // p000X.AbstractC09500La
    public synchronized InterfaceC09450Kv A01(String str) {
        C0SJ c0sj;
        c0sj = this.A01;
        if (c0sj == null) {
            C24750yX.A0O("actionMap");
            throw C0RU.createAndThrow();
        }
        return (InterfaceC09450Kv) c0sj.get(str);
    }

    @Override // p000X.AbstractC09500La
    public synchronized boolean A06(String str) {
        boolean z;
        Collection collection = this.A02;
        z = false;
        if (collection != null) {
            if (!collection.contains(str)) {
                z = true;
            }
        }
        return z;
    }
}
