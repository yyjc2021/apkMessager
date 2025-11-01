package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.NcN, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48866NcN implements C0L8 {

    /* renamed from: $t */
    public final int f2852$t;
    public final Object A00;

    public C48866NcN(NM4 nm4, int i) {
        this.f2852$t = i;
        this.A00 = nm4;
    }

    @Override // p000X.C0L8
    public final Object apply(Object obj) {
        boolean zContainsKey;
        switch (this.f2852$t) {
            case 0:
                return this.A00;
            case 1:
                return ((Function1) this.A00).invoke(obj);
            case 2:
                zContainsKey = true;
                break;
            default:
                zContainsKey = ((C48643NDz) obj).A0A.containsKey("BIO");
                break;
        }
        return Boolean.valueOf(zContainsKey);
    }

    public C48866NcN(Object obj, int i) {
        this.f2852$t = i;
        this.A00 = obj;
    }
}
