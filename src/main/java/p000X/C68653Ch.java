package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C68653Ch {
    public int A00;
    public C1GB A01;
    public C68653Ch A02;
    public List A03;

    @NeverInline
    public final C68653Ch A00(int i) {
        if (this.A00 == i) {
            return this;
        }
        C68653Ch c68653Ch = this.A02;
        C1GB c1gb = this.A01;
        List list = this.A03;
        C24750yX.A0J(c1gb, list);
        C68653Ch c68653Ch2 = new C68653Ch();
        c68653Ch2.A02 = c68653Ch;
        c68653Ch2.A01 = c1gb;
        c68653Ch2.A03 = list;
        c68653Ch2.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c68653Ch2;
    }
}
