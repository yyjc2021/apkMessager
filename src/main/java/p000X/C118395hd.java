package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import java.util.List;

/* renamed from: X.5hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118395hd {
    public static final C118395hd A00 = new C118395hd();

    public static final List A00(InterfaceC164647mX interfaceC164647mX) {
        AIGeneratedMetadata aIGeneratedMetadata;
        if (interfaceC164647mX == null || (aIGeneratedMetadata = (AIGeneratedMetadata) interfaceC164647mX.B09(C5WY.A00)) == null) {
            return null;
        }
        return aIGeneratedMetadata.A00;
    }

    public static final boolean A01(Message message) {
        if (message != null) {
            return (message.A0o == null && message.A0n == null) ? false : true;
        }
        return false;
    }

    public static final boolean A02(Message message) {
        List list;
        AIGeneratedMetadata aIGeneratedMetadata = message.A0n;
        Object objA0V = (aIGeneratedMetadata == null || (list = aIGeneratedMetadata.A00) == null) ? null : AbstractC12100Xa.A0V(list);
        return C24750yX.areEqual(objA0V, C6HJ.IMAGINE.toString()) || C24750yX.areEqual(objA0V, C6HJ.MEMU.toString());
    }

    public static final boolean A03(InterfaceC164647mX interfaceC164647mX) {
        String string = C6HJ.MEMU.toString();
        List listA00 = A00(interfaceC164647mX);
        return C24750yX.areEqual(string, listA00 != null ? AbstractC12100Xa.A0V(listA00) : null);
    }

    public final boolean A04(Message message) {
        List list;
        String string = C6HJ.MEMU.toString();
        AIGeneratedMetadata aIGeneratedMetadata = message.A0n;
        return C24750yX.areEqual(string, (aIGeneratedMetadata == null || (list = aIGeneratedMetadata.A00) == null) ? null : AbstractC12100Xa.A0V(list));
    }
}
