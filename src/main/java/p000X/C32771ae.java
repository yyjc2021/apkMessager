package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32771ae {
    public final String A00;
    public final String A01;
    public final List A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public C32771ae(String str, Integer num, String str2) {
        ?? arrayList;
        C24750yX.A0G(str2, 3);
        C24750yX.A0G(num, 4);
        this.A00 = "256002347743983";
        this.A01 = str2;
        try {
            String[] strArrSplit = str.split("\\.");
            C24750yX.A0C(strArrSplit);
            arrayList = new ArrayList(strArrSplit.length);
            for (String str3 : strArrSplit) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str3)));
            }
        } catch (NumberFormatException unused) {
            arrayList = C17700kr.A00;
        }
        this.A02 = arrayList;
    }
}
