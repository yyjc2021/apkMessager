package p000X;

import java.util.HashMap;

/* loaded from: classes8.dex */
public final class K51 implements InterfaceC44416KwK {
    public EnumC39887IwW A00;
    public final /* synthetic */ JYO A01;

    public K51(JYO jyo) {
        this.A01 = jyo;
    }

    @Override // p000X.InterfaceC44416KwK
    public void CbU() {
    }

    @Override // p000X.InterfaceC44416KwK
    public void CbY() throws J06 {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(EnumC39887IwW.ACTION.mDismissActionType, this.A00.mDismissActionType);
        JYO jyo = this.A01;
        K4S k4s = jyo.A0B;
        C32650FTk c32650FTk = jyo.A06;
        Integer num = C0RG.A0j;
        Integer num2 = C0RG.A0C;
        K4S.A00(k4s.A03, c32650FTk, EnumC39871IwG.SURVEY_BODY, k4s, num, num2, mapA0w);
        k4s.A01(jyo.A03, c32650FTk, jyo.A0A.A06);
    }

    public String toString() {
        return "Cancelled Phase State";
    }
}
