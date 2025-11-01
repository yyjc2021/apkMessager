package p000X;

/* renamed from: X.6Ra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134016Ra implements InterfaceC163167k0 {
    public static final C134016Ra A00 = new C134016Ra();

    @Override // p000X.InterfaceC163167k0
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
        Integer numB9x;
        C24750yX.A0G(interfaceC165077nI, 1);
        if (interfaceC165077nI.BA8(i) == null || (numB9x = interfaceC165077nI.B9x(i)) == null || numB9x.intValue() != 4 || interfaceC165077nI.B9w(i) == null) {
            return null;
        }
        C6FP c6fp = new C6FP();
        Long lB9w = interfaceC165077nI.B9w(i);
        if (lB9w == null) {
            throw C18N.A0j();
        }
        c6fp.A05(String.valueOf(lB9w.longValue()));
        return c6fp;
    }
}
