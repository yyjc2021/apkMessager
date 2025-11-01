package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.ITh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38641ITh extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6IC A01;

    public C38641ITh() {
        super("MediaSyncStopWatchingPluginComponent");
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("stop_watching_button_fade_transition");
        AbstractC22358AkJ.A1J(c51932RwA0P);
        return c51932RwA0P;
    }

    @Override // p000X.AbstractC63432tz
    public void A0T(C41681s6 c41681s6) {
        IWO iwo = (IWO) AbstractC165617oR.A0K(c41681s6);
        C6IC c6ic = this.A01;
        AbstractC1521779z abstractC1521779z = iwo.A00;
        C24750yX.A0G(c6ic, 1);
        c6ic.Cm7(abstractC1521779z);
    }

    @Override // p000X.AbstractC63432tz
    public void A0U(C41681s6 c41681s6) {
        IWO iwo = (IWO) AbstractC165617oR.A0K(c41681s6);
        C6IC c6ic = this.A01;
        AbstractC1521779z abstractC1521779z = iwo.A00;
        C24750yX.A0G(c6ic, 1);
        c6ic.A0B(abstractC1521779z);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            AbstractC22360AkL.A1N(((C38641ITh) c89744Gn.A00.A01).A00, null);
            throw C0RU.createAndThrow();
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        c41681s6.A0I();
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A00.A03 = EnumC25949CKv.WRAP;
        C28u c28u = C28u.CENTER;
        c26uA00.A2Q(c28u);
        c26uA00.A2R(c28u);
        c26uA00.A1o(c28u);
        c26uA00.A0R();
        c26uA00.A12(32.0f);
        c26uA00.A2V();
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWO();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWO iwo = (IWO) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        C39140IhC c39140IhCA00 = C39140IhC.A00(c41681s6, 18);
        iwo.A01 = false;
        iwo.A00 = c39140IhCA00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
