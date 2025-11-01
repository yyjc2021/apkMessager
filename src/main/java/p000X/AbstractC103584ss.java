package p000X;

/* renamed from: X.4ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC103584ss {
    public static final int A00(InterfaceC50857OfT interfaceC50857OfT) {
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT changes()");
        try {
            interfaceC44831L7oCiQ.DD4();
            int i = (int) interfaceC44831L7oCiQ.getLong(0);
            interfaceC44831L7oCiQ.close();
            return i;
        } finally {
        }
    }
}
