package p000X;

import android.graphics.Bitmap;
import java.io.Serializable;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O6F implements Serializable, Cloneable {
    public final int currentIndex;
    public final List historyEntryList;

    public O6F(List list, int i) {
        C24750yX.A0G(list, 1);
        this.currentIndex = i;
        this.historyEntryList = AnonymousClass001.A0t();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = this.historyEntryList;
            Object obj = list.get(i2);
            C24750yX.A0F(obj);
            O6G o6g = (O6G) obj;
            String str = o6g.A03;
            String str2 = o6g.A01;
            String str3 = o6g.A02;
            Bitmap bitmap = o6g.A00;
            C18Q.A0W(str, str2, str3);
            O6G o6g2 = new O6G();
            o6g2.A03 = str;
            o6g2.A01 = str2;
            o6g2.A02 = str3;
            o6g2.A00 = bitmap;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list2.add(o6g2);
        }
    }

    public final O6G A00(int i) {
        if (i < 0 || i >= this.historyEntryList.size()) {
            return null;
        }
        return (O6G) this.historyEntryList.get(i);
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return new O6F(this.historyEntryList, this.currentIndex);
    }
}
