package p000X;

import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.3H9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3H9 {
    public String A00;
    public ArrayList A01;

    public C3H9(String str, ArrayList arrayList) {
        this.A00 = str;
        this.A01 = arrayList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
