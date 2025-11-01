package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.pages.app.commshub.suggestions.model.ContextualSuggestionModel;
import com.mapbox.mapboxsdk.style.layers.Property;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IMG extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public C26085CRd A02;
    public ContextualSuggestionModel A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        I28 i28;
        C24750yX.A0G(c479229a, 0);
        ContextualSuggestionModel contextualSuggestionModel = this.A03;
        String str2 = contextualSuggestionModel.A09;
        I26 i26A00 = null;
        if (str2 == null || (str = contextualSuggestionModel.A06) == null) {
            return null;
        }
        FbUserSession fbUserSession = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        I26 i26A002 = JD2.A00(c41681s6);
        I2C.A00(i26A002).A2A("PRIMARY_BUTTON");
        String str3 = contextualSuggestionModel.A07;
        if (str3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        i26A002.A04 = str3;
        EnumC39900Iwj enumC39900Iwj = EnumC39900Iwj.A08;
        i26A002.A01 = enumC39900Iwj;
        i26A002.A03 = AbstractC165607oQ.A0b(new C29977E3s(this, 10));
        I24 i24 = new I24(c41681s6);
        I2C.A00(i24).A28("android.widget.Button");
        Integer num = C0RG.A00;
        i24.A00 = num;
        C24750yX.A0G(num, 0);
        i24.A00 = num;
        ((I29) i24).A01 = AbstractC165607oQ.A0b(new C29977E3s(this, 11));
        I2C.A00(i24).A2A("DISMISS_BUTTON");
        String str4 = contextualSuggestionModel.A03;
        if (str4 == null || str4.length() == 0) {
            i28 = null;
        } else {
            i28 = new I28(c41681s6);
            i28.A04 = c41681s6;
            i28.A05 = Property.LINE_CAP_SQUARE;
            i28.A00 = 32;
            EnumC39831Ivc enumC39831Ivc = EnumC39831Ivc.A02;
            i28.A02 = enumC39831Ivc;
            i28.A03 = enumC39831Ivc;
            i28.A01 = InterfaceC84623wX.A01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            i28.A06 = str4;
            i28.A05 = "circle";
        }
        String str5 = contextualSuggestionModel.A08;
        if (str5 != null && str5.length() != 0) {
            i26A00 = JD2.A00(c41681s6);
            I2C.A00(i26A00).A2A("SECONDARY_BUTTON");
            i26A00.A04 = str5;
            i26A00.A01 = enumC39900Iwj;
            i26A00.A03 = AbstractC165607oQ.A0b(new C29977E3s(this, 12));
        }
        I2D i2d = C41583Jjz.A01;
        C43342Kdm c43342Kdm = new C43342Kdm(AbstractC165607oQ.A0b(new C29977E3s(this, 13)), 1);
        C29X c29x = i2d.A00;
        C50192Ix c50192Ix = new C50192Ix(C0RG.A0Y, c43342Kdm);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0b = AbstractC22362AkN.A0b(AbstractC165607oQ.A0d(c29x, c50192Ix), EnumC49692Gu.A06, C0RG.A0j, 0);
        C41583Jjz c41583Jjz = new C41583Jjz();
        c41583Jjz.A00 = c29xA0b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0H(fbUserSession, 0, str);
        EnumC39793Iv0 enumC39793Iv0 = EnumC39793Iv0.A03;
        IQA iqa = new IQA();
        iqa.A00 = i26A002;
        iqa.A06 = str;
        iqa.A05 = enumC39793Iv0;
        iqa.A07 = str2;
        iqa.A03 = i24;
        iqa.A04 = i28;
        iqa.A01 = i26A00;
        iqa.A02 = c41583Jjz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iqa;
    }
}
