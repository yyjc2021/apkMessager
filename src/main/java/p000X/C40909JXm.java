package p000X;

import java.util.ArrayList;

/* renamed from: X.JXm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40909JXm {
    public boolean A00;
    public final ArrayList A01 = AnonymousClass001.A0t();

    public final void A00() {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        ArrayList arrayList = this.A01;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            C24750yX.A0C(obj);
            C64W.A00((C64U) obj);
        }
    }

    public final void A01() {
        if (this.A00) {
            this.A00 = false;
            ArrayList arrayList = this.A01;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                Object obj = arrayList.get(i);
                C24750yX.A0C(obj);
                C64W.A01((C64U) obj);
            }
        }
    }
}
