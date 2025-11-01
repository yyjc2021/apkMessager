package p000X;

/* renamed from: X.Ifk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39074Ifk extends K50 {
    public final /* synthetic */ JYO A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39074Ifk(JYO jyo) {
        super(jyo);
        this.A00 = jyo;
    }

    @Override // p000X.K50, p000X.InterfaceC44416KwK
    public void CbU() throws J06 {
        JYO jyo = this.A00;
        if (jyo.A0D.get(EnumC40012Iyb.CANCELLED) != jyo.A01.A00) {
            K4S k4s = jyo.A0B;
            C32650FTk c32650FTk = jyo.A06;
            Integer num = C0RG.A0N;
            Integer num2 = C0RG.A01;
            K4S.A00(k4s.A03, c32650FTk, EnumC39871IwG.SURVEY_BODY, k4s, num, num2, null);
        }
        super.CbU();
    }

    @Override // p000X.K50, p000X.InterfaceC44416KwK
    public void CbY() throws J06 {
        JYO jyo = this.A00;
        K4S k4s = jyo.A0B;
        C32650FTk c32650FTk = jyo.A06;
        Integer num = C0RG.A0C;
        Integer num2 = C0RG.A00;
        K4S.A00(k4s.A03, c32650FTk, EnumC39871IwG.SURVEY_BODY, k4s, num, num2, null);
        super.CbY();
    }

    @Override // p000X.K50
    public String toString() {
        return "Intro Phase State";
    }
}
