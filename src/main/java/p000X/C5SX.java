package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Iterator;

/* renamed from: X.5SX, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5SX {
    public static final C5SY A00(long j) {
        Capabilities capabilitiesA03 = Capabilities.A01.A03(new long[]{j});
        C5SY c5sy = C5SY.ADMIN;
        if (capabilitiesA03.A00(c5sy.value)) {
            return c5sy;
        }
        C5SY c5sy2 = C5SY.MODERATOR;
        if (capabilitiesA03.A00(c5sy2.value)) {
            return c5sy2;
        }
        C5SY c5sy3 = C5SY.CHAT_CAPTAIN;
        if (capabilitiesA03.A00(c5sy3.value)) {
            return c5sy3;
        }
        C5SY c5sy4 = C5SY.MARKETPLACE_BUYER;
        if (capabilitiesA03.A00(c5sy4.value)) {
            return c5sy4;
        }
        C5SY c5sy5 = C5SY.MARKETPLACE_SELLER;
        if (capabilitiesA03.A00(c5sy5.value)) {
            return c5sy5;
        }
        C5SY c5sy6 = C5SY.ADMIN_VIA_PAGE;
        if (capabilitiesA03.A00(c5sy6.value)) {
            return c5sy6;
        }
        return null;
    }

    public static final EnumC182658ij A01(long j) {
        C5SY c5syA00 = A00(j);
        Integer numValueOf = c5syA00 != null ? Integer.valueOf(c5syA00.value) : null;
        Object obj = null;
        if (numValueOf == null) {
            return null;
        }
        Iterator<E> it = EnumC182658ij.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((EnumC182658ij) next).value == numValueOf.intValue()) {
                obj = next;
                break;
            }
        }
        return (EnumC182658ij) obj;
    }
}
