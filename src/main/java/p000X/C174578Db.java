package p000X;

import java.util.ArrayList;

/* renamed from: X.8Db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174578Db {
    public InterfaceC22256Aic A00 = null;
    public ArrayList A02 = new ArrayList();
    public ArrayList A01 = new ArrayList();

    public boolean A00() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A01;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((C8DG) arrayList.get(i)).A00()) {
                return true;
            }
            i++;
        }
    }
}
