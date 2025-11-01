package p000X;

import android.os.Bundle;
import java.io.IOException;

/* renamed from: X.EOd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30455EOd extends AbstractC883449r {
    public static final String __redex_internal_original_name = "MessageSearchDataFragment";
    public final G5q A00;

    public C30455EOd() {
        Integer num = C0RG.A00;
        boolean zA1W = AbstractC93744aC.A1W(num);
        G5q g5q = new G5q();
        g5q.A03 = num;
        g5q.A07 = null;
        g5q.A05 = null;
        g5q.A01 = null;
        g5q.A00 = zA1W ? 1 : 0;
        g5q.A0A = zA1W;
        g5q.A09 = zA1W;
        g5q.A06 = null;
        g5q.A04 = null;
        g5q.A02 = null;
        g5q.A0B = zA1W;
        g5q.A08 = zA1W;
        this.A00 = g5q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(584542528);
        super.onCreate(bundle);
        setRetainInstance(true);
        C0DX.A08(1290439008, iA02);
    }
}
