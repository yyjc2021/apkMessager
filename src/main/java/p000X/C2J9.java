package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.2J9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2J9 {
    public static final EnumC77263iL A00(ThreadKey threadKey) {
        if (threadKey != null) {
            if (threadKey.A1W()) {
                return EnumC77263iL.A0I;
            }
            if (ThreadKey.A0q(threadKey)) {
                return EnumC77263iL.A0G;
            }
            if (threadKey.A1L()) {
                return EnumC77263iL.A0C;
            }
            if (threadKey.A1P()) {
                return EnumC77263iL.A0E;
            }
            if (threadKey.A1U()) {
                return EnumC77263iL.A0J;
            }
            if (threadKey.A1Q()) {
                return EnumC77263iL.A0F;
            }
            if (threadKey.A06 == C2M9.A0O) {
                return EnumC77263iL.A0H;
            }
            if (threadKey.A12()) {
                return EnumC77263iL.A03;
            }
            if (threadKey.A11()) {
                return EnumC77263iL.A02;
            }
            if (threadKey.A13()) {
                return EnumC77263iL.A01;
            }
            if (threadKey.A14()) {
                return EnumC77263iL.A0D;
            }
        }
        return EnumC77263iL.A0L;
    }

    @NeverInline
    public static final String A01(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        if (C6EI.A09(interfaceC164647mX)) {
            EnumC142706lu enumC142706luA01 = C6EI.A01(interfaceC164647mX);
            if (enumC142706luA01 != null) {
                return enumC142706luA01.toString();
            }
            return null;
        }
        List listA00 = C118395hd.A00(interfaceC164647mX);
        if (listA00 != null) {
            return (String) AbstractC12100Xa.A0V(listA00);
        }
        return null;
    }

    public final HashMap A02(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        Integer num;
        String strA00;
        C24750yX.A0G(interfaceC164647mX, 0);
        if (!C6EI.A09(interfaceC164647mX)) {
            List listA00 = C118395hd.A00(interfaceC164647mX);
            Object objA0V = listA00 != null ? AbstractC12100Xa.A0V(listA00) : null;
            if (!C24750yX.areEqual(objA0V, C6HJ.IMAGINE.toString()) && !C24750yX.areEqual(objA0V, C6HJ.MEMU.toString())) {
                return null;
            }
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        String strA05 = C6EI.A05(interfaceC164647mX);
        if (strA05 != null) {
            mapA0w.put("bot_response_id", strA05);
        }
        String strA01 = A01(interfaceC164647mX);
        if (strA01 != null) {
            mapA0w.put(AbstractC44809L6o.A00(2), strA01);
        }
        if (C6EI.A0D(interfaceC164647mX)) {
            num = threadKey.A13() ? C0RG.A0C : C0RG.A01;
        } else {
            String string = C6HJ.IMAGINE.toString();
            List listA002 = C118395hd.A00(interfaceC164647mX);
            if (!C24750yX.areEqual(string, listA002 != null ? AbstractC12100Xa.A0V(listA002) : null) && !C118395hd.A03(interfaceC164647mX)) {
                return mapA0w;
            }
            num = C0RG.A00;
        }
        switch (num.intValue()) {
            case 0:
                strA00 = "intent";
                break;
            case 1:
                strA00 = AnonymousClass000.A00(240);
                break;
            default:
                strA00 = "canonical";
                break;
        }
        mapA0w.put(AbstractC36434HSp.A00(41), strA00);
        return mapA0w;
    }
}
