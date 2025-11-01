package p000X;

/* renamed from: X.1Aa */
/* loaded from: classes2.dex */
public final class C27561Aa extends C47H {
    public final int[][] A00 = {new int[]{3}, new int[]{18}, new int[]{21}, new int[]{22, 37}};

    @Override // p000X.AbstractC70923Ob
    public void A01(C1A9 c1a9, int i) {
        int i2;
        int i3 = 0;
        while (true) {
            int[][] iArr = this.A00;
            if (i3 >= iArr.length) {
                return;
            }
            int length = iArr[i3].length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    break;
                }
                if (iArr[i3][i4] == i) {
                    if (i3 == 0) {
                        i2 = 115512;
                    } else if (i3 == 1) {
                        i2 = 69557;
                    } else if (i3 == 2) {
                        i2 = 115234;
                    } else {
                        if (i3 != 3) {
                            throw AnonymousClass001.A0q("Something went wrong and this listener is missing from the generated code");
                        }
                        i2 = 69558;
                    }
                    ((AbstractC70923Ob) AbstractC272018e.A05(i2)).A01(c1a9, i);
                } else {
                    i4++;
                }
            }
            i3++;
        }
    }
}
