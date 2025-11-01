package p000X;

import java.util.Map;

/* loaded from: classes5.dex */
public final class ABV implements InterfaceC21948Ad7 {
    public final /* synthetic */ String A00;
    public final /* synthetic */ Map A01;

    public ABV(String str, Map map) {
        this.A00 = str;
        this.A01 = map;
    }

    @Override // p000X.InterfaceC21948Ad7
    public void CWT(String str, Boolean bool) {
        String str2 = this.A00;
        if (str.equals(str2)) {
            this.A01.put(str2, bool);
        }
    }
}
