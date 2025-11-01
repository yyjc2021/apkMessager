package p000X;

import java.io.File;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: X.5PC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5PC implements C4ZY {
    public C32411Zu A00;
    public File A01;

    @Override // p000X.C4ZY
    public Collection AYb() {
        String[] list = this.A01.list();
        return list == null ? C17700kr.A00 : AbstractC16250gj.A1H(Arrays.copyOf(list, list.length));
    }

    @Override // p000X.C4ZY
    public boolean BcF(String str) {
        return false;
    }

    @Override // p000X.C4ZY
    public long Bco(String str) {
        return 0L;
    }

    @Override // p000X.C4ZY
    public long[] getItemInformation(String str) {
        File fileA0F = AnonymousClass001.A0F(this.A01, str);
        return new long[]{0, fileA0F.lastModified(), C5PK.A00(fileA0F)};
    }

    @Override // p000X.C4ZY
    public boolean remove(String str, int i) {
        return this.A00.A05(AnonymousClass001.A0F(this.A01, str));
    }
}
