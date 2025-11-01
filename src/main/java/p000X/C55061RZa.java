package p000X;

/* renamed from: X.RZa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55061RZa implements InterfaceC44403Kw6 {
    public Object A00;

    @Override // p000X.InterfaceC44403Kw6
    public String AS8() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("attempted to overwrite the existing value '");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0g(sbA0k, '\'');
    }
}
