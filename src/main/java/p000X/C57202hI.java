package p000X;

import java.net.InetAddress;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2hI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57202hI extends C0RQ implements Function1 {
    public static final C57202hI A00 = new C57202hI();

    public C57202hI() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InetAddress inetAddress = (InetAddress) obj;
        C24750yX.A0G(inetAddress, 0);
        String hostAddress = inetAddress.getHostAddress();
        C24750yX.A0C(hostAddress);
        return hostAddress;
    }
}
