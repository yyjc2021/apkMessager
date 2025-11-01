package p000X;

import android.text.format.DateUtils;

/* renamed from: X.KHn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42695KHn implements InterfaceC44355KvI {
    @Override // p000X.InterfaceC44355KvI
    public String AVV(long j) {
        if (j < 0) {
            j = 0;
        }
        String elapsedTime = DateUtils.formatElapsedTime(j);
        return elapsedTime == null ? "" : elapsedTime;
    }
}
