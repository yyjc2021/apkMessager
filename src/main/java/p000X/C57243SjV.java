package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.SjV, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57243SjV {
    public Function0 A00;
    public InterfaceC89104Dm A01;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String strA0e;
        InterfaceC89104Dm interfaceC89104Dm = this.A01;
        String strA00 = interfaceC89104Dm.getContext().get(C103284sF.A00) != null ? AbstractC93724aA.A00(835) : null;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Request@");
        String string = Integer.toString(hashCode(), 16);
        C24750yX.A0C(string);
        sbA0k.append(string);
        if (strA00 != null) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append('[');
            sbA0k2.append(strA00);
            strA0e = AnonymousClass001.A0e("](", sbA0k2);
            if (strA0e == null) {
                strA0e = "(";
            }
        }
        sbA0k.append(strA0e);
        sbA0k.append("currentBounds()=");
        sbA0k.append(this.A00.invoke());
        sbA0k.append(", continuation=");
        return AnonymousClass001.A0a(interfaceC89104Dm, sbA0k);
    }
}
