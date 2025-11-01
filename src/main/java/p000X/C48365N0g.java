package p000X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.N0g, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48365N0g {
    public final /* synthetic */ C47862MpX A00;
    public final /* synthetic */ C48116Mu1 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Iterator A03;
    public final /* synthetic */ Map A04;
    public final /* synthetic */ Map A05;

    public C48365N0g(C47862MpX c47862MpX, C48116Mu1 c48116Mu1, String str, Iterator it, Map map, Map map2) {
        this.A01 = c48116Mu1;
        this.A05 = map;
        this.A02 = str;
        this.A03 = it;
        this.A04 = map2;
        this.A00 = c47862MpX;
    }

    public void A00(String str, Throwable th) {
        if (th != null) {
            C48116Mu1 c48116Mu1 = this.A01;
            NLX.A02(c48116Mu1.A00, c48116Mu1.A01, null, th, c48116Mu1.A03);
        } else {
            Map map = this.A05;
            map.put(this.A02, str);
            NHT.A02(this.A00, this.A01, this.A03, this.A04, map);
        }
    }
}
