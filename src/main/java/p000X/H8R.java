package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.proxygen.TraceFieldType;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class H8R implements C4LW {
    public final /* synthetic */ C34106G5n A00;
    public final /* synthetic */ ReachabilitySetting A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public H8R(C34106G5n c34106G5n, ReachabilitySetting reachabilitySetting, String str, String str2, String str3, boolean z) {
        this.A00 = c34106G5n;
        this.A05 = z;
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A01 = reachabilitySetting;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C34106G5n c34106G5n = this.A00;
        F4F f4f = c34106G5n.A09;
        C34820Gfu c34820Gfu = f4f.A01;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        C0M4 c0m4 = f4f.A02;
        if (c0m4 == null) {
            throw AnonymousClass001.A0O();
        }
        c0m4.get();
        C23061AwO c23061AwOA01 = C23061AwO.A01(f4f);
        c23061AwOA01.A09(GUN.A00);
        c23061AwOA01.A0M(2132034973);
        c23061AwOA01.A05(2132034699);
        AbstractC22355AkG.A17(c23061AwOA01);
        C273418w.A0G(c34106G5n.A06);
        FbUserSession fbUserSession = c34106G5n.A01;
        String str = this.A01.A06;
        C24750yX.A0C(str);
        C34433GRo.A02(fbUserSession, str, this.A02, this.A03, this.A04, false);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        int iOrdinal;
        String str;
        String str2;
        ReachabilitySetting reachabilitySetting = (ReachabilitySetting) obj;
        C34106G5n c34106G5n = this.A00;
        F4F f4f = c34106G5n.A09;
        C34820Gfu c34820Gfu = f4f.A01;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        if (reachabilitySetting == null) {
            onFailure(AnonymousClass001.A0P("Update reachability setting delivery option failed"));
            return;
        }
        if (this.A05 || (str2 = reachabilitySetting.A0D) == null || str2.length() == 0) {
            C273418w.A0G(c34106G5n.A04);
            EnumC32498FMq enumC32498FMqA00 = reachabilitySetting.A00();
            if (enumC32498FMqA00 != null && ((iOrdinal = enumC32498FMqA00.ordinal()) == 6 || iOrdinal == 7 || iOrdinal == 8 || iOrdinal == 9)) {
                String str3 = this.A03;
                String str4 = this.A04;
                String str5 = reachabilitySetting.A06;
                C24750yX.A0C(str5);
                int iHashCode = str5.hashCode();
                if (iHashCode != -622385630) {
                    if (iHashCode != 161374330) {
                        if (iHashCode == 2143567942 && str5.equals("FB_OTHERS")) {
                            str = "MESSAGE_REACHABILITY_POTENTIAL_CONNECTIONS_OTHERS_ON_FB";
                            C44827L7j c44827L7j = (C44827L7j) C273418w.A0D(f4f.A0C);
                            Context contextRequireContext = f4f.requireContext();
                            C0X0 c0x0 = f4f.mFragmentManager;
                            C24750yX.A0C(c0x0);
                            N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.well_being.youth.messenger_nido.in_app_settings");
                            n3iA0D.A02("access_type", String.valueOf(enumC32498FMqA00));
                            Locale locale = Locale.ROOT;
                            n3iA0D.A02("usf_node_id", AbstractC93734aB.A1B(locale, str));
                            n3iA0D.A02("delivery_option", AbstractC93734aB.A1B(locale, str3));
                            n3iA0D.A02(TraceFieldType.RequestID, str4);
                            c44827L7j.A0A(contextRequireContext, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), f4f.A0B, n3iA0D.A00(), 50, 80);
                        }
                    } else if (str5.equals("FB_FRIENDS_OF_FRIENDS")) {
                        str = "MESSAGE_REACHABILITY_POTENTIAL_CONNECTIONS_FRIENDS_OF_FRIENDS";
                        C44827L7j c44827L7j2 = (C44827L7j) C273418w.A0D(f4f.A0C);
                        Context contextRequireContext2 = f4f.requireContext();
                        C0X0 c0x02 = f4f.mFragmentManager;
                        C24750yX.A0C(c0x02);
                        N3I n3iA0D2 = AbstractC165607oQ.A0D("com.bloks.www.well_being.youth.messenger_nido.in_app_settings");
                        n3iA0D2.A02("access_type", String.valueOf(enumC32498FMqA00));
                        Locale locale2 = Locale.ROOT;
                        n3iA0D2.A02("usf_node_id", AbstractC93734aB.A1B(locale2, str));
                        n3iA0D2.A02("delivery_option", AbstractC93734aB.A1B(locale2, str3));
                        n3iA0D2.A02(TraceFieldType.RequestID, str4);
                        c44827L7j2.A0A(contextRequireContext2, c0x02, new MSGBloksBottomSheetBehavior(true, true, true), f4f.A0B, n3iA0D2.A00(), 50, 80);
                    }
                } else if (str5.equals("FB_HAS_PHONE_NUMBER")) {
                    str = "MESSAGE_REACHABILITY_POTENTIAL_CONNECTIONS_PHONE_NUMBER";
                    C44827L7j c44827L7j22 = (C44827L7j) C273418w.A0D(f4f.A0C);
                    Context contextRequireContext22 = f4f.requireContext();
                    C0X0 c0x022 = f4f.mFragmentManager;
                    C24750yX.A0C(c0x022);
                    N3I n3iA0D22 = AbstractC165607oQ.A0D("com.bloks.www.well_being.youth.messenger_nido.in_app_settings");
                    n3iA0D22.A02("access_type", String.valueOf(enumC32498FMqA00));
                    Locale locale22 = Locale.ROOT;
                    n3iA0D22.A02("usf_node_id", AbstractC93734aB.A1B(locale22, str));
                    n3iA0D22.A02("delivery_option", AbstractC93734aB.A1B(locale22, str3));
                    n3iA0D22.A02(TraceFieldType.RequestID, str4);
                    c44827L7j22.A0A(contextRequireContext22, c0x022, new MSGBloksBottomSheetBehavior(true, true, true), f4f.A0B, n3iA0D22.A00(), 50, 80);
                }
            }
        } else {
            String str6 = this.A02;
            String str7 = this.A03;
            String str8 = reachabilitySetting.A0C;
            C24750yX.A0C(str8);
            C0M4 c0m4 = f4f.A02;
            if (c0m4 == null) {
                throw AnonymousClass001.A0O();
            }
            c0m4.get();
            C23061AwO c23061AwOA01 = C23061AwO.A01(f4f);
            c23061AwOA01.A0D(new GTR(str7, f4f, 2), 2132031387);
            c23061AwOA01.A0B(new GTR(str6, f4f, 3), 2132031385);
            c23061AwOA01.A0P(str2);
            c23061AwOA01.A0J(str8);
            AbstractC22355AkG.A17(c23061AwOA01);
        }
        f4f.A1f(reachabilitySetting);
        C273418w.A0G(c34106G5n.A06);
        FbUserSession fbUserSession = c34106G5n.A01;
        String str9 = this.A01.A06;
        C24750yX.A0C(str9);
        C34433GRo.A02(fbUserSession, str9, this.A02, this.A03, this.A04, true);
    }
}
