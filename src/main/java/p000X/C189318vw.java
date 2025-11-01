package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.Map;

/* renamed from: X.8vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189318vw extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6BA A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21904AcO A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22181AhA A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Photo A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21908AcS A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Map A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C189318vw() {
        super("VitoStoryReplyMessageComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1755229903) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        View view = ((C4b5) obj).A00;
        C189318vw c189318vw = (C189318vw) c4aq;
        InterfaceC21908AcS interfaceC21908AcS = c189318vw.A05;
        InterfaceC22181AhA interfaceC22181AhA = c189318vw.A03;
        AbstractC93754aD.A1K(c41681s6, interfaceC21908AcS);
        C24750yX.A0G(view, 4);
        if (interfaceC22181AhA == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC22181AhA.Bud(C41681s6.A00(c41681s6), view, interfaceC21908AcS);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        String str = this.A06;
        String str2 = this.A07;
        Photo photo = this.A04;
        C6BA c6ba = this.A01;
        InterfaceC21904AcO interfaceC21904AcO = this.A02;
        Map map = this.A08;
        InterfaceC22181AhA interfaceC22181AhA = this.A03;
        boolean z = this.A09;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0H(fbUserSession, 1, str);
        AbstractC93764aE.A14(c6ba, interfaceC21904AcO, map);
        if (photo == null) {
            return new C479929i();
        }
        C2GO c2goA00 = C2GL.A00(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0C, 0, Double.doubleToRawLongBits(216.0d)), C0RG.A00, 0, Double.doubleToRawLongBits(144.0d));
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A0B;
        C24750yX.A0D(interfaceC84623wX);
        c2goA00.A2P(new C1728385h(fbUserSession, new ContextChain((ContextChain) null, MDo.__redex_internal_original_name, "VitoStoryReplyMessageComponentSpec"), interfaceC84623wX, null, null, null, c29xA00, c6ba, null, null, AbstractC148466w3.A00, interfaceC21904AcO, C2ZY.A05, photo, null, null, null, null, AnonymousClass277.RIGHT, null, null, null, null, null, str2, str, null, map, null, null, null, -1, 0, false, z, false, false, false, false, false, false, true));
        c2goA00.A1a(interfaceC22181AhA != null ? c41681s6.A0E(C189318vw.class, "VitoStoryReplyMessageComponent", -1755229903) : null);
        return c2goA00.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A08, this.A03, this.A06, this.A07, this.A04, this.A05, Boolean.valueOf(this.A09), this.A01};
    }
}
