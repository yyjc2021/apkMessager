package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.9P2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9P2 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C21062A0q A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Message A02;

    public C9P2() {
        super("DialtoneNuxComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1803022739) {
            C9P2 c9p2 = (C9P2) c89744Gn.A00.A01;
            Message message = c9p2.A02;
            C21062A0q c21062A0q = c9p2.A01;
            C24750yX.A0J(message, c21062A0q);
            String str = message.A1f;
            if (str != null && str.length() != 0) {
                C0K4 c0k4 = c21062A0q.A02;
                if (!((List) c0k4.getValue()).contains(str)) {
                    C1BN.A09();
                    ((List) c0k4.getValue()).add(str);
                    C48c c48cEdit = c21062A0q.A00.edit();
                    c48cEdit.CkF(AbstractC205139oF.A00, C21062A0q.A03.join((Iterable) c0k4.getValue()));
                    c48cEdit.commit();
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A2r(2132025787);
        c2imA05.A1L(C01882._name_removed__res_0x7f190039);
        c2imA05.A1z(AnonymousClass277.VERTICAL, 2132344837);
        c2imA05.A2q(C01872._name_removed__res_0x7f180038);
        c2imA05.A2t(C01882._name_removed__res_0x7f190030);
        c2imA05.A2W();
        c2imA05.A1l(c41681s6.A0C(C9P2.class, "DialtoneNuxComponent"));
        c2imA05.A0n(1.0f);
        return c2imA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A02};
    }
}
