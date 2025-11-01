package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.games.nativetos.GamingLoginNativeToSFragment;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveAudienceViewerComponent;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.DEp */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27916DEp implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1178$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public ViewOnClickListenerC27916DEp(Object obj, Object obj2, String str, int i) {
        this.f1178$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        Uri uriA04;
        switch (this.f1178$t) {
            case 0:
                iA05 = C0DX.A05(2077946282);
                GamingLoginNativeToSFragment gamingLoginNativeToSFragment = (GamingLoginNativeToSFragment) this.A01;
                Context context = (Context) this.A00;
                GamingLoginNativeToSFragment.A02(context, gamingLoginNativeToSFragment);
                String str = "fbUserSession";
                String str2 = "gamingLoginNativeToSContextController";
                if (!gamingLoginNativeToSFragment.A0H) {
                    CWj cWj = gamingLoginNativeToSFragment.A0A;
                    if (cWj != null) {
                        FbUserSession fbUserSession = gamingLoginNativeToSFragment.A07;
                        if (fbUserSession != null) {
                            String str3 = this.A02;
                            C27614Cyd c27614Cyd = gamingLoginNativeToSFragment.A08;
                            if (c27614Cyd != null) {
                                List listA01 = c27614Cyd.A01();
                                C27614Cyd c27614Cyd2 = gamingLoginNativeToSFragment.A08;
                                if (c27614Cyd2 != null) {
                                    List listA012 = c27614Cyd2.A01();
                                    C27614Cyd c27614Cyd3 = gamingLoginNativeToSFragment.A08;
                                    if (c27614Cyd3 != null) {
                                        String strA00 = c27614Cyd3.A00();
                                        DIY diy = new DIY(context, gamingLoginNativeToSFragment);
                                        C27614Cyd c27614Cyd4 = gamingLoginNativeToSFragment.A08;
                                        if (c27614Cyd4 != null) {
                                            cWj.A00(c27614Cyd4.A00, fbUserSession, diy, str3, strA00, c27614Cyd4.A03, listA01, listA012);
                                            i = 849781360;
                                        }
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    str2 = "gamingLoginNativeToSSubmitHelper";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                CX9 cx9 = gamingLoginNativeToSFragment.A0C;
                if (cx9 != null) {
                    FbUserSession fbUserSession2 = gamingLoginNativeToSFragment.A07;
                    if (fbUserSession2 != null) {
                        String str4 = this.A02;
                        C27614Cyd c27614Cyd5 = gamingLoginNativeToSFragment.A08;
                        if (c27614Cyd5 != null) {
                            List listA013 = c27614Cyd5.A01();
                            C27614Cyd c27614Cyd6 = gamingLoginNativeToSFragment.A08;
                            if (c27614Cyd6 != null) {
                                List list = c27614Cyd6.A08;
                                if (list != null) {
                                    String strA002 = c27614Cyd6.A00();
                                    EnumC46568MFv enumC46568MFv = EnumC46568MFv.A04;
                                    C27614Cyd c27614Cyd7 = gamingLoginNativeToSFragment.A08;
                                    if (c27614Cyd7 != null) {
                                        cx9.A00(context, fbUserSession2, enumC46568MFv, str4, strA002, c27614Cyd7.A05, listA013, list, new HV6(gamingLoginNativeToSFragment, 36), false);
                                        i = 849781360;
                                        break;
                                    }
                                } else {
                                    str = "requestedPermissions";
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str2 = "gamingLoginWinbackExperienceHelper";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 1:
                iA05 = C0DX.A05(-50975727);
                C187228rQ c187228rQA0c = AbstractC165627oS.A0c();
                try {
                    uriA04 = C0C4.A04(this.A02);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null) {
                    i = -344669087;
                    break;
                } else {
                    c187228rQA0c.A04((Context) this.A00, uriA04, ((C24987Boe) this.A01).A00, EnumC93794aH.A1U);
                    i = 1221687821;
                    break;
                }
            case 2:
                iA05 = C0DX.A05(1998786907);
                GTB gtb = (GTB) AbstractC165617oR.A0o(this.A00);
                C24781BlK c24781BlK = (C24781BlK) this.A01;
                gtb.A0D(c24781BlK.A00, AbstractC93734aB.A0H(this.A02), c24781BlK.A01, EnumC93794aH.A1V);
                i = 1176263230;
                break;
            case 3:
                iA05 = C0DX.A05(-1442352088);
                GTB gtb2 = (GTB) AbstractC165617oR.A0o(this.A00);
                C24478BgR c24478BgR = (C24478BgR) this.A01;
                gtb2.A0D(c24478BgR.A00, AbstractC93734aB.A0H(this.A02), c24478BgR.A01, EnumC93794aH.A1V);
                i = 2002527689;
                break;
            case 4:
                iA05 = C0DX.A05(-1410421704);
                C24625Bio c24625Bio = (C24625Bio) this.A01;
                if (C24750yX.areEqual(c24625Bio.A03, "qr_code")) {
                    AbstractC22363AkO.A1X(GLO.A00((GLO) AbstractC165617oR.A0o(this.A00)), "qr_code_camera_access_page_allow", this.A02);
                }
                c24625Bio.A04.invoke();
                i = 1721314321;
                break;
            default:
                iA05 = C0DX.A05(-233633277);
                C25059Bpo c25059Bpo = (C25059Bpo) this.A01;
                long j = C25059Bpo.A07;
                C0X0 c0x0 = c25059Bpo.A00;
                if (c0x0.A0a("MsgrQuicksnapArchiveAudienceViewerComponent") == null) {
                    String str5 = MsgrQuicksnapArchiveAudienceViewerComponent.A01;
                    ImmutableList immutableListA01 = C1C4.A01((ImmutableList.Builder) this.A00);
                    String str6 = !AbstractC18130li.A0Q(c25059Bpo.A02.A04) ? this.A02 : "";
                    C24750yX.A0G(str6, 2);
                    MsgrQuicksnapArchiveAudienceViewerComponent msgrQuicksnapArchiveAudienceViewerComponent = new MsgrQuicksnapArchiveAudienceViewerComponent();
                    MsgrQuicksnapArchiveAudienceViewerComponent.A00 = immutableListA01;
                    MsgrQuicksnapArchiveAudienceViewerComponent.A01 = str6;
                    msgrQuicksnapArchiveAudienceViewerComponent.A0x(c0x0, "MsgrQuicksnapArchiveAudienceViewerComponent");
                }
                i = -1872117003;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
