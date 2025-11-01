package p000X;

import android.os.Build;
import android.view.MotionEvent;
import java.util.List;

/* loaded from: classes11.dex */
public final class TCs {
    public int A00;
    public final int A01;
    public final C57245SjX A02;
    public final List A03;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TCs(C57245SjX c57245SjX, List list) {
        int i;
        MotionEvent motionEvent;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        MotionEvent motionEvent4;
        this.A03 = list;
        this.A02 = c57245SjX;
        this.A01 = (Build.VERSION.SDK_INT < 29 || c57245SjX == null || (motionEvent4 = c57245SjX.A01.A00) == null) ? 0 : motionEvent4.getClassification();
        C57245SjX c57245SjX2 = this.A02;
        if (c57245SjX2 != null && (motionEvent3 = c57245SjX2.A01.A00) != null) {
            motionEvent3.getButtonState();
        }
        C57245SjX c57245SjX3 = this.A02;
        if (c57245SjX3 != null && (motionEvent2 = c57245SjX3.A01.A00) != null) {
            motionEvent2.getMetaState();
        }
        C57245SjX c57245SjX4 = this.A02;
        if (c57245SjX4 == null || (motionEvent = c57245SjX4.A01.A00) == null) {
            List list2 = this.A03;
            int size = list2.size();
            for (int i2 = 0; i2 < size; i2++) {
                C57329SlT c57329SlTA0Y = AbstractC56225RyY.A0Y(list2, i2);
                if (c57329SlTA0Y.A0E && !c57329SlTA0Y.A0D) {
                    i = 2;
                } else if (!c57329SlTA0Y.A0E && c57329SlTA0Y.A0D) {
                    i = 1;
                }
            }
            i = 3;
        } else {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                i = 1;
            } else if (actionMasked == 1) {
                i = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        break;
                    case 6:
                        break;
                    case 7:
                        i = 3;
                        break;
                    case 8:
                        i = 6;
                        break;
                    case 9:
                        i = 4;
                        break;
                    case 10:
                        i = 5;
                        break;
                    default:
                        i = 0;
                        break;
                }
            }
        }
        this.A00 = i;
    }
}
