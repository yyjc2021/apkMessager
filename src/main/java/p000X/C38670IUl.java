package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.IUl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38670IUl extends AbstractC63432tz {
    public static final CallerContext A00 = CallerContext.A0B("LandingPageSurveyOpenEndedQuestionComponentSpec");

    public C38670IUl() {
        super(AbstractC22351AkC.A00(332));
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 3213444245336846L);
        return c45111yWA00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C41681s6 c41681s6;
        C52122Sr c52122SrA0W;
        String str;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 378110312:
                c41681s6 = c89744Gn.A00.A00;
                String str2 = ((C27484Cvt) obj).A01;
                boolean zA0U = C24750yX.A0U(c41681s6, str2);
                if (c41681s6.A02 != null) {
                    c52122SrA0W = AbstractC165627oS.A0W(str2, zA0U ? 1 : 0);
                    str = "updateState:LandingPageSurveyOpenEndedQuestionComponent.updateWriteInResponse";
                    break;
                }
                return null;
            case 435584735:
                c41681s6 = c89744Gn.A00.A00;
                int i = ((C127395zN) obj).A01;
                C24750yX.A0G(c41681s6, 0);
                if (c41681s6.A02 != null) {
                    c52122SrA0W = AbstractC165627oS.A0W(Integer.valueOf(i), 1);
                    str = "updateState:LandingPageSurveyOpenEndedQuestionComponent.updateCursorPosition";
                    break;
                }
                return null;
            case 1345852158:
                c89744Gn.A00.A00.A0I();
                C24750yX.A0G(null, 1);
                throw C0RU.createAndThrow();
            default:
                return null;
        }
        c41681s6.A0T(c52122SrA0W, str);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        c41681s6.A0I();
        synchronized (JF9.class) {
            C24750yX.A0G(null, 1);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWZ();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWZ iwz = (IWZ) abstractC64162vT;
        int length = "".length();
        Integer numValueOf = Integer.valueOf(length);
        iwz.A01 = "";
        if (numValueOf != null) {
            iwz.A00 = length;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{C18N.A0g(), null, null};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
