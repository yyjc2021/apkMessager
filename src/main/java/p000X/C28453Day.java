package p000X;

/* renamed from: X.Day */
/* loaded from: classes6.dex */
public final class C28453Day implements E90 {
    public final /* synthetic */ CH0 A00;
    public final /* synthetic */ C4D0 A01;

    public C28453Day(CH0 ch0, C4D0 c4d0) {
        this.A00 = ch0;
        this.A01 = c4d0;
    }

    @Override // p000X.E90
    public void CXl(BTS bts) {
        CH0 ch0 = this.A00;
        ch0.A09(Integer.valueOf(AbstractC22352AkD.A02(bts.A00)));
        C4D0 c4d0 = this.A01;
        if (ch0.A07.getAndSet(true)) {
            return;
        }
        ch0.A09 = AbstractC42681u7.A02(null, null, new C22589Ao8(ch0, null, 26), c4d0, 3);
    }
}
