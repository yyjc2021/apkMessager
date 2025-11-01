package p000X;

import com.facebook.graphservice.interfaces.Summary;

/* renamed from: X.HdO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36794HdO {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final LDG A00(ENZ enz) {
        int i;
        C36791HdL c36791HdL = enz.A03;
        Summary summary = c36791HdL != null ? c36791HdL.A04 : null;
        if (((C112265Nr) enz).A02 != 2) {
            i = 5;
        } else if (enz.A01()) {
            i = 3;
        } else if (c36791HdL == null) {
            i = 1;
        } else if (3 == c36791HdL.A00) {
            i = 0;
        } else {
            long j = c36791HdL.A01;
            i = 2;
            if (j == -1) {
            }
        }
        return new LDG(summary == null ? LDC.A00() : LDD.A00(summary), i);
    }
}
