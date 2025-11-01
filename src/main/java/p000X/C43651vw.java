package p000X;

/* renamed from: X.1vw */
/* loaded from: classes2.dex */
public final class C43651vw {
    public int A01;
    public int A02;
    public long A07;
    public int A06 = -1;
    public int A05 = 0;
    public int A00 = 0;
    public int A04 = 1;
    public int A03 = 0;
    public boolean A0C = false;
    public boolean A08 = false;
    public boolean A0D = false;
    public boolean A09 = false;
    public boolean A0B = false;
    public boolean A0A = false;

    public int A00() {
        return this.A08 ? this.A05 - this.A00 : this.A03;
    }

    public void A01(int i) {
        int i2 = this.A04;
        if ((i2 & i) == 0) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0x("Layout state should be one of ", Integer.toBinaryString(i), " but it is ", Integer.toBinaryString(i2)));
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("State{mTargetPosition=");
        sbA0k.append(this.A06);
        sbA0k.append(", mData=");
        sbA0k.append((Object) null);
        sbA0k.append(", mItemCount=");
        sbA0k.append(this.A03);
        sbA0k.append(", mIsMeasuring=");
        sbA0k.append(this.A09);
        sbA0k.append(", mPreviousLayoutItemCount=");
        sbA0k.append(this.A05);
        sbA0k.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
        sbA0k.append(this.A00);
        sbA0k.append(", mStructureChanged=");
        sbA0k.append(this.A0C);
        sbA0k.append(", mInPreLayout=");
        sbA0k.append(this.A08);
        sbA0k.append(", mRunSimpleAnimations=");
        sbA0k.append(this.A0B);
        sbA0k.append(", mRunPredictiveAnimations=");
        sbA0k.append(this.A0A);
        return AnonymousClass001.A0f(sbA0k);
    }
}
