package p000X;

import com.facebook.contacts.picker.SingleTapActionConfig;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GJC {
    public SingleTapActionConfig A01;
    public User A03;
    public Integer A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0B;
    public InterfaceC36268HLu A00 = EnumC32524FOa.UNKNOWN;
    public InterfaceC36422HSc A02 = EnumC32537FOn.A0U;
    public boolean A0A = true;

    public static GJC A00(InterfaceC36268HLu interfaceC36268HLu, InterfaceC36422HSc interfaceC36422HSc, User user, Integer num) {
        GJC gjc = new GJC();
        gjc.A03 = user;
        gjc.A04 = num;
        gjc.A00 = interfaceC36268HLu;
        gjc.A02 = interfaceC36422HSc;
        return gjc;
    }
}
