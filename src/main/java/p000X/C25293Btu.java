package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Btu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25293Btu extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C109625Cf A01;

    public C25293Btu() {
        super("MigIconButtonTileLayout");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C2JK c2jk;
        FbUserSession fbUserSession = this.A00;
        C109625Cf c109625Cf = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(c109625Cf, 2);
        C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c41681s6);
        EnumC34141dR enumC34141dR = c109625Cf.A01;
        c79063luA0f.A2S(enumC34141dR);
        Integer num = c109625Cf.A05;
        if (num == null) {
            c2jk = C2JK.SIZE_32;
        } else {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                c2jk = C2JK.SIZE_62;
            } else if (iIntValue == zA0Q) {
                c2jk = C2JK.SIZE_40;
            } else if (iIntValue == 2) {
                c2jk = C2JK.SIZE_36;
            } else if (iIntValue != 3 && iIntValue == 4) {
                c2jk = C2JK.SIZE_24;
            }
        }
        c79063luA0f.A2T(c2jk);
        c79063luA0f.A2Y(c109625Cf.A04);
        c79063luA0f.A2V(c109625Cf.A03);
        c79063luA0f.A2W(c109625Cf.A02);
        String string = c109625Cf.A06;
        if (string == null || string.length() == 0) {
            string = enumC34141dR.toString();
        }
        c79063luA0f.A2L(string);
        c79063luA0f.A1B(c109625Cf.A00);
        return c79063luA0f.A2O();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
