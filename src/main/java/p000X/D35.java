package p000X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D35 {
    public List A00;
    public List A01;
    public List A02;

    public D35(List list, List list2, List list3) {
        C18Q.A0W(list, list2, list3);
        this.A00 = list;
        this.A01 = list2;
        this.A02 = list3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static ArrayList A00(D35 d35) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        arrayList.addAll(GRZ.A01("ACTIVE_ACCOUNT", hashSet, d35.A00));
        arrayList.addAll(GRZ.A01("INACTIVE_LOGGED_IN_ACCOUNTS", hashSet, d35.A01));
        arrayList.addAll(GRZ.A01("SAVED_ACCOUNTS", hashSet, d35.A02));
        return arrayList;
    }
}
