package p000X;

import java.util.ArrayList;

@Deprecated
/* loaded from: classes8.dex */
public final class JW0 {
    public boolean A01 = false;
    public ArrayList A00 = AnonymousClass001.A0t();

    public void A00() {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A00;
            if (i >= arrayList.size()) {
                return;
            }
            ((HWN) arrayList.get(i)).A02();
            i++;
        }
    }
}
