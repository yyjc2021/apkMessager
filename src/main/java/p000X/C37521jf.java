package p000X;

import android.content.Context;
import com.google.common.collect.ImmutableList;

/* renamed from: X.1jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37521jf extends C62982t8 {
    public final C36771iL A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37521jf(Context context, InterfaceC75613dL interfaceC75613dL, C36771iL c36771iL, ImmutableList immutableList, String str) {
        super(context, interfaceC75613dL, immutableList, str);
        C24750yX.A0G(interfaceC75613dL, 2);
        this.A00 = c36771iL;
    }

    @Override // p000X.C62982t8
    public int A02() {
        Integer num;
        C36771iL c36771iL = this.A00;
        if (c36771iL == null || (num = c36771iL.A00) == null) {
            return 51200;
        }
        return num.intValue();
    }

    @Override // p000X.C62982t8
    public long A03() {
        Long l;
        C36771iL c36771iL = this.A00;
        if (c36771iL == null || (l = c36771iL.A01) == null) {
            return -1L;
        }
        return l.longValue();
    }
}
