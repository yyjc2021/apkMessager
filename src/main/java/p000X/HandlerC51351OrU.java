package p000X;

import android.os.Handler;
import android.os.Message;
import android.view.animation.AnimationUtils;
import java.util.ArrayList;

/* renamed from: X.OrU */
/* loaded from: classes10.dex */
public final class HandlerC51351OrU extends Handler {
    /* JADX WARN: Removed duplicated region for block: B:91:0x0050  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) {
        boolean z;
        int i = message.what;
        if (i == 0) {
            ArrayList arrayList = C54018QmA.A0M;
            if (arrayList.size() <= 0) {
                z = C54018QmA.A0N.size() <= 0;
                while (true) {
                    ArrayList arrayList2 = C54018QmA.A0P;
                    if (arrayList2.size() <= 0) {
                        break;
                    }
                    int size = arrayList2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        C54018QmA c54018QmA = (C54018QmA) arrayList2.get(i2);
                        c54018QmA.A0E = true;
                        arrayList.add(c54018QmA);
                    }
                    arrayList2.clear();
                }
            }
        } else if (i != 1) {
            return;
        } else {
            z = true;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        ArrayList arrayList3 = C54018QmA.A0N;
        int size2 = arrayList3.size();
        for (int i3 = 0; i3 < size2; i3++) {
            C54018QmA c54018QmA2 = (C54018QmA) arrayList3.get(i3);
            if (c54018QmA2.A0H) {
                long j = jCurrentAnimationTimeMillis - c54018QmA2.A06;
                if (j > 0) {
                    c54018QmA2.A09 = jCurrentAnimationTimeMillis - j;
                    c54018QmA2.A04 = 1;
                    C54018QmA.A0Q.add(c54018QmA2);
                }
            } else {
                c54018QmA2.A0H = true;
                c54018QmA2.A06 = jCurrentAnimationTimeMillis;
            }
        }
        ArrayList arrayList4 = C54018QmA.A0Q;
        if (arrayList4.size() > 0) {
            int size3 = arrayList4.size();
            for (int i4 = 0; i4 < size3; i4++) {
                C54018QmA c54018QmA3 = (C54018QmA) arrayList4.get(i4);
                c54018QmA3.A0E = true;
                C54018QmA.A0M.add(c54018QmA3);
                c54018QmA3.A0F = true;
                arrayList3.remove(c54018QmA3);
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = C54018QmA.A0M;
        int size4 = arrayList5.size();
        int i5 = 0;
        while (i5 < size4) {
            C54018QmA c54018QmA4 = (C54018QmA) arrayList5.get(i5);
            if (C54018QmA.A02(c54018QmA4, jCurrentAnimationTimeMillis)) {
                C54018QmA.A0O.add(c54018QmA4);
            }
            if (arrayList5.size() == size4) {
                i5++;
            } else {
                size4--;
                C54018QmA.A0O.remove(c54018QmA4);
            }
        }
        ArrayList arrayList6 = C54018QmA.A0O;
        if (arrayList6.size() > 0) {
            int size5 = arrayList6.size();
            for (int i6 = 0; i6 < size5; i6++) {
                C54018QmA.A01((C54018QmA) arrayList6.get(i6));
            }
            arrayList6.clear();
        }
        if (z) {
            if (arrayList5.isEmpty() && arrayList3.isEmpty()) {
                return;
            }
            sendEmptyMessageDelayed(1, Math.max(0L, 10 - (AnimationUtils.currentAnimationTimeMillis() - jCurrentAnimationTimeMillis)));
        }
    }
}
