package ner_odin_android;

import java.util.List;
import p000X.AbstractC29061Hl;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C46107LqW;
import p000X.C46112Lqb;
import p000X.C49274Nl5;

/* loaded from: classes9.dex */
public final class NerOdinAndroidBridge {
    public static final NerOdinAndroidBridge INSTANCE = new NerOdinAndroidBridge();

    public static final int[][] predict(String str, List list, List list2, String str2) {
        C24750yX.A0G(str, 0);
        C18Q.A0W(list, list2, str2);
        C46107LqW c46107LqWA01 = ((C49274Nl5) AbstractC29061Hl.A06(C18P.A0K(), 132716)).A01(str, str2, list, list2);
        if (!c46107LqWA01.A02) {
            return new int[0][];
        }
        List list3 = (List) c46107LqWA01.A00;
        int size = list3.size();
        int[][] iArr = new int[size][];
        for (int i = 0; i < size; i++) {
            C46112Lqb c46112Lqb = (C46112Lqb) list3.get(i);
            iArr[i] = new int[]{c46112Lqb.A03, c46112Lqb.A01, c46112Lqb.A02};
        }
        return iArr;
    }
}
