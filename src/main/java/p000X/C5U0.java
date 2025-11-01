package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: X.5U0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5U0 {
    public ImmutableList A00;
    public Object A01;

    public synchronized ImmutableList A00() {
        ImmutableList immutableListM411of;
        immutableListM411of = this.A00;
        if (immutableListM411of == null) {
            Object obj = this.A01;
            if (obj == null) {
                immutableListM411of = ImmutableList.m410of();
                this.A00 = immutableListM411of;
            } else if (obj instanceof ArrayList) {
                immutableListM411of = ImmutableList.copyOf((Collection) obj);
                this.A00 = immutableListM411of;
            } else {
                immutableListM411of = ImmutableList.m411of(obj);
                this.A00 = immutableListM411of;
            }
        }
        return immutableListM411of;
    }

    public synchronized void A01() {
        Object obj = this.A01;
        if (obj instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) obj;
            if (!arrayList.isEmpty()) {
                arrayList.clear();
                this.A00 = null;
            }
        } else if (obj != null) {
            this.A01 = null;
            this.A00 = null;
        }
    }
}
