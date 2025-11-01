package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.6B6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6B6 implements InterfaceC163217k5 {
    public static final ImmutableMap A00;

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put("369239263222822", "1414612202018851");
        builder.put("369239343222814", "1414612185352186");
        builder.put("369239383222810", "1414612162018855");
        A00 = builder.build();
    }

    @Override // p000X.InterfaceC163217k5
    public InterfaceC164647mX CjJ(C6BA c6ba, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        if (!(interfaceC164647mX instanceof C113935Wc)) {
            return interfaceC164647mX;
        }
        C113935Wc c113935Wc = (C113935Wc) interfaceC164647mX;
        String str = (String) A00.get(c113935Wc.A03);
        if (str == null) {
            return interfaceC164647mX;
        }
        C6FP c6fp = new C6FP(c113935Wc);
        c6fp.A03 = str;
        return new C113935Wc(c6fp);
    }
}
