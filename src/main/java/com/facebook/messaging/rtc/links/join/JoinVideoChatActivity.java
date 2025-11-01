package com.facebook.messaging.rtc.links.join;

import android.R;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.rtc.links.join.p065ui.JoinVideoChatData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.rtc.interfaces.LinkLogMetadata;
import com.facebook.rtc.interfaces.RtcCallVideoOptions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import p000X.AbstractC165597oP;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC33529Fr8;
import p000X.AbstractC63092tJ;
import p000X.AbstractC76793hO;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass463;
import p000X.C03S;
import p000X.C09Z;
import p000X.C0A8;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C125325v6;
import p000X.C18N;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C33269Fmj;
import p000X.C33878FxS;
import p000X.C37430HqV;
import p000X.C40611px;
import p000X.C56332fO;
import p000X.C78343kV;
import p000X.C78353kW;
import p000X.C8BY;
import p000X.C8JM;
import p000X.C8oM;
import p000X.DialogC37024HhJ;
import p000X.ECG;
import p000X.ECH;
import p000X.GL7;
import p000X.GTI;
import p000X.HM7;
import p000X.InterfaceC22224Ai1;
import p000X.InterfaceC22336Ajx;
import p000X.InterfaceC75383cx;
import p000X.InterfaceC83863v3;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class JoinVideoChatActivity extends FbFragmentActivity implements InterfaceC83863v3, InterfaceC75383cx, HM7 {
    public FbUserSession A00;
    public C8JM A01;
    public C33269Fmj A02;
    public JoinVideoChatData A03;
    public GL7 A04;
    public MigColorScheme A05;
    public boolean A06;
    public boolean A07;
    public C40611px A08;
    public AnonymousClass463 A09;
    public final C273418w A0H = C273318u.A00(65627);
    public final C273418w A0C = ECG.A0I();
    public final C273418w A0D = C273518x.A00(66919);
    public final C273418w A0E = C273518x.A00(67814);
    public final C273418w A0A = C273518x.A00(82051);
    public final C273418w A0B = C273318u.A00(82042);
    public final C273418w A0F = C273518x.A00(100376);
    public final C273418w A0G = C273318u.A00(66519);
    public final C273418w A0I = C273318u.A00(81922);
    public final C33878FxS A0J = new C33878FxS(this);

    /* JADX WARN: Removed duplicated region for block: B:19:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0172 A[PHI: r14
      0x0172: PHI (r14v1 java.lang.String) = 
      (r14v0 java.lang.String)
      (r14v0 java.lang.String)
      (r14v0 java.lang.String)
      (r14v0 java.lang.String)
      (r14v2 java.lang.String)
      (r14v2 java.lang.String)
     binds: [B:5:0x000f, B:9:0x0024, B:18:0x0084, B:20:0x0093, B:44:0x0103, B:30:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A1A(JoinVideoChatActivity joinVideoChatActivity) {
        JoinVideoChatData joinVideoChatData;
        C09Z c09z;
        String str;
        String str2;
        if (joinVideoChatActivity.A07) {
            return;
        }
        InterfaceC22224Ai1 interfaceC22224Ai1A00 = C8oM.A00(joinVideoChatActivity.A0G);
        JoinVideoChatData joinVideoChatData2 = joinVideoChatActivity.A03;
        String str3 = "joinVideoChatData";
        String string = null;
        if (joinVideoChatData2 != null) {
            InterfaceC22336Ajx interfaceC22336AjxBKZ = interfaceC22224Ai1A00.BKZ(joinVideoChatData2.A06);
            interfaceC22336AjxBKZ.Bin("join_video_chat_activity_start_join", null);
            C8JM c8jm = joinVideoChatActivity.A01;
            if (c8jm == null) {
                C24750yX.A0O("analyticsLogger");
            } else {
                JoinVideoChatData joinVideoChatData3 = joinVideoChatActivity.A03;
                if (joinVideoChatData3 != null) {
                    String str4 = joinVideoChatData3.A08;
                    LinkLogMetadata linkLogMetadata = joinVideoChatData3.A00;
                    C56332fO c56332fOA00 = C8JM.A00(c8jm, "link_opened");
                    if (c56332fOA00 != null) {
                        c56332fOA00.A0C("links_link_url", str4);
                    }
                    if (linkLogMetadata != null) {
                        if (c56332fOA00 != null) {
                            c56332fOA00.A0C("links_surface", linkLogMetadata.A03);
                            c56332fOA00.A0C(AbstractC76793hO.A00(602), linkLogMetadata.A01);
                            c56332fOA00.A0C(AbstractC76793hO.A00(603), linkLogMetadata.A02);
                            c56332fOA00.A0C(AbstractC76793hO.A00(546), linkLogMetadata.A05);
                            c56332fOA00.Beo();
                        }
                        C78353kW c78353kW = C78343kV.A03;
                        c78353kW.A05("VideoChatLinksAnalyticsLogger", AbstractC76793hO.A00(295), "link_opened", str4);
                        C0M4 c0m4 = joinVideoChatActivity.A0A.A00;
                        c0m4.get();
                        c0m4.get();
                        joinVideoChatData = joinVideoChatActivity.A03;
                        if (joinVideoChatData == null) {
                            C03S.A01(C18N.A17("start_join_link_url", joinVideoChatData.A08));
                            JoinVideoChatData joinVideoChatData4 = joinVideoChatActivity.A03;
                            if (joinVideoChatData4 != null) {
                                String str5 = joinVideoChatData4.A08;
                                AnonymousClass463 anonymousClass463 = joinVideoChatActivity.A09;
                                if (anonymousClass463 != null) {
                                    FbUserSession fbUserSession = joinVideoChatActivity.A00;
                                    String str6 = "fbUserSession";
                                    if (fbUserSession != null) {
                                        if (anonymousClass463.A0L(fbUserSession)) {
                                            str3 = "sharedState";
                                            if (str5 == null) {
                                                Integer num = C0RG.A00;
                                                C40611px c40611px = joinVideoChatActivity.A08;
                                                if (c40611px != null) {
                                                    boolean z = c40611px.A01 != null;
                                                    AnonymousClass463 anonymousClass4632 = joinVideoChatActivity.A09;
                                                    if (anonymousClass4632 != null) {
                                                        FbUserSession fbUserSession2 = joinVideoChatActivity.A00;
                                                        if (fbUserSession2 != null) {
                                                            if (anonymousClass4632.A0M(fbUserSession2)) {
                                                                num = z ? C0RG.A0C : C0RG.A01;
                                                            }
                                                            C8JM c8jm2 = joinVideoChatActivity.A01;
                                                            if (c8jm2 != null) {
                                                                C24750yX.A0G(num, 0);
                                                                switch (num.intValue()) {
                                                                    case 0:
                                                                        str = "PstnCall";
                                                                        break;
                                                                    case 1:
                                                                        str = "RtcCall";
                                                                        break;
                                                                    default:
                                                                        str = "VideoChatLinkCall";
                                                                        break;
                                                                }
                                                                c8jm2.A0E("call_ongoing", str, str5, null);
                                                                String string2 = joinVideoChatActivity.getString(2132035514);
                                                                if (str5 != null && z) {
                                                                    string = joinVideoChatActivity.getString(2132035516);
                                                                    string2 = joinVideoChatActivity.getString(2132035515);
                                                                }
                                                                ((C125325v6) C273418w.A0D(joinVideoChatActivity.A0H)).A01(AbstractC22353AkE.A08(joinVideoChatActivity), string2, string, false);
                                                                str2 = "User in different call";
                                                                c0m4.get();
                                                                interfaceC22336AjxBKZ.ATA(str2);
                                                                joinVideoChatActivity.finish();
                                                                return;
                                                            }
                                                            C24750yX.A0O("analyticsLogger");
                                                        }
                                                    }
                                                    C24750yX.A0O("rtcLauncher");
                                                }
                                                C24750yX.A0O(str3);
                                            } else {
                                                C40611px c40611px2 = joinVideoChatActivity.A08;
                                                if (c40611px2 != null) {
                                                    if (str5.equals(c40611px2.A09())) {
                                                        FbUserSession fbUserSession3 = joinVideoChatActivity.A00;
                                                        if (fbUserSession3 != null) {
                                                            ((C8BY) C1C7.A02(null, fbUserSession3, 66419)).A0m("JoinVideoChatActivity");
                                                            C8JM c8jm3 = joinVideoChatActivity.A01;
                                                            if (c8jm3 != null) {
                                                                C56332fO c56332fOA002 = C8JM.A00(c8jm3, "user_is_in_same_call");
                                                                String strA02 = C8JM.A02(c8jm3);
                                                                if (c56332fOA002 != null) {
                                                                    c56332fOA002.A0C("links_link_url", strA02);
                                                                    c56332fOA002.Beo();
                                                                }
                                                                c78353kW.A05("VideoChatLinksAnalyticsLogger", AbstractC165597oP.A00(62), "user_is_in_same_call", strA02);
                                                                str2 = "User in same call";
                                                                c0m4.get();
                                                                interfaceC22336AjxBKZ.ATA(str2);
                                                                joinVideoChatActivity.finish();
                                                                return;
                                                            }
                                                            C24750yX.A0O("analyticsLogger");
                                                        }
                                                    }
                                                }
                                                C24750yX.A0O(str3);
                                            }
                                        } else {
                                            String strA0t = C18N.A0t(joinVideoChatActivity, 2132032183);
                                            Fragment fragmentA0a = joinVideoChatActivity.BH4().A0a("load_link_progress_fragment");
                                            if (!(fragmentA0a instanceof C37430HqV) || (c09z = (C09Z) fragmentA0a) == null) {
                                                MigColorScheme migColorScheme = joinVideoChatActivity.A05;
                                                if (migColorScheme == null) {
                                                    str6 = "migColorScheme";
                                                } else {
                                                    C37430HqV c37430HqVA05 = C37430HqV.A05(strA0t, -1, migColorScheme.Ajy(), true, false);
                                                    c37430HqVA05.A00 = new GTI(joinVideoChatActivity, 7);
                                                    C0X0 c0x0BH4 = joinVideoChatActivity.BH4();
                                                    if (!C0A8.A00(c0x0BH4) && C0A8.A01(c0x0BH4)) {
                                                        c37430HqVA05.A0x(c0x0BH4, "load_link_progress_fragment");
                                                    }
                                                }
                                            } else {
                                                Dialog dialog = c09z.mDialog;
                                                if (dialog != null) {
                                                    ((DialogC37024HhJ) dialog).A04(strA0t);
                                                }
                                                c09z.requireArguments().putString("message", strA0t.toString());
                                            }
                                            c0m4.get();
                                            GL7 gl7 = joinVideoChatActivity.A04;
                                            if (gl7 == null) {
                                                str6 = "wakeupInfraDelegate";
                                            } else {
                                                FbUserSession fbUserSession4 = joinVideoChatActivity.A00;
                                                if (fbUserSession4 != null) {
                                                    gl7.A03(fbUserSession4, 0, -1);
                                                    joinVideoChatActivity.A07 = true;
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                    C24750yX.A0O(str6);
                                } else {
                                    C24750yX.A0O("rtcLauncher");
                                }
                            } else {
                                C24750yX.A0O(str3);
                            }
                        }
                    } else {
                        if (c56332fOA00 != null) {
                            c56332fOA00.Beo();
                        }
                        C78353kW c78353kW2 = C78343kV.A03;
                        c78353kW2.A05("VideoChatLinksAnalyticsLogger", AbstractC76793hO.A00(295), "link_opened", str4);
                        C0M4 c0m42 = joinVideoChatActivity.A0A.A00;
                        c0m42.get();
                        c0m42.get();
                        joinVideoChatData = joinVideoChatActivity.A03;
                        if (joinVideoChatData == null) {
                        }
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        C273418w.A0G(this.A0A);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        this.A00 = fbUserSessionA0B;
        String str = "fbUserSession";
        if (fbUserSessionA0B != null) {
            this.A09 = (AnonymousClass463) C1C7.A02(null, fbUserSessionA0B, 66124);
            this.A02 = (C33269Fmj) AbstractC272018e.A07(this, 100375);
            this.A05 = AbstractC93754aD.A0Y(this);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A01 = (C8JM) C1C7.A02(null, fbUserSession, 68187);
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    this.A08 = (C40611px) C1C7.A02(null, fbUserSession2, 66479);
                    Bundle extras = getIntent().getExtras();
                    if (extras == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String string = extras.getString("linkUrl");
                    String string2 = extras.getString("originalUserId");
                    Integer numA0h = AbstractC22356AkH.A0h(extras, "linkType");
                    boolean z = extras.getBoolean("bypassInterstitial");
                    boolean z2 = extras.getBoolean("shouldLaunchInVideoChatHead");
                    Bundle bundle2 = extras.getBundle("rtcCallVideoOptions");
                    if (bundle2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    RtcCallVideoOptions rtcCallVideoOptions = new RtcCallVideoOptions(bundle2.getBoolean("isVideoEnabled"), bundle2.getBoolean("isSetByUser"));
                    boolean z3 = extras.getBoolean("isNotification");
                    boolean z4 = extras.getBoolean("isXMA");
                    ImmutableList immutableListCopyOf = extras.getStringArrayList("expectedParticipantIds") == null ? null : ImmutableList.copyOf((Collection) extras.getStringArrayList("expectedParticipantIds"));
                    Integer numA0h2 = extras.get("expectedParticipantCount") != null ? AbstractC22356AkH.A0h(extras, "expectedParticipantCount") : null;
                    LinkLogMetadata linkLogMetadataA00 = AbstractC33529Fr8.A00.A00(extras.getBundle("linkLogMetadata"));
                    ImmutableList immutableListCopyOf2 = extras.getStringArrayList("userIdsToRing") != null ? ImmutableList.copyOf((Collection) extras.getStringArrayList("userIdsToRing")) : null;
                    Long lA0j = AbstractC22356AkH.A0j(extras, "ttrcTraceId");
                    String string3 = extras.getString("rtc_call_trigger");
                    JoinVideoChatData joinVideoChatData = new JoinVideoChatData();
                    joinVideoChatData.A08 = string;
                    joinVideoChatData.A09 = string2;
                    joinVideoChatData.A05 = numA0h;
                    joinVideoChatData.A0A = z;
                    joinVideoChatData.A0D = z2;
                    joinVideoChatData.A01 = rtcCallVideoOptions;
                    joinVideoChatData.A0B = z3;
                    joinVideoChatData.A0C = z4;
                    joinVideoChatData.A02 = immutableListCopyOf;
                    joinVideoChatData.A04 = numA0h2;
                    joinVideoChatData.A00 = linkLogMetadataA00;
                    joinVideoChatData.A03 = immutableListCopyOf2;
                    joinVideoChatData.A06 = lA0j;
                    joinVideoChatData.A07 = string3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A03 = joinVideoChatData;
                    AbstractC272018e.A05(147986);
                    JoinVideoChatData joinVideoChatData2 = this.A03;
                    if (joinVideoChatData2 == null) {
                        str = "joinVideoChatData";
                    } else {
                        GL7 gl7 = new GL7();
                        gl7.A00 = this;
                        gl7.A08 = this;
                        gl7.A07 = joinVideoChatData2;
                        gl7.A02 = C273518x.A00(65824);
                        gl7.A06 = C273318u.A01(this, 98729);
                        gl7.A03 = C273318u.A01(this, 100374);
                        gl7.A05 = C273518x.A00(16426);
                        gl7.A04 = C273318u.A00(66519);
                        gl7.A01 = C273518x.A00(82051);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A04 = gl7;
                        if (this.A02 != null) {
                            return;
                        } else {
                            str = "roomsJoinActivityHelper";
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "rtc_join_video_chat_activity";
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-1778741273);
        super.onPause();
        overridePendingTransition(0, R.anim.fade_out);
        C0DX.A07(524307666, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(1362144602);
        super.onStart();
        overridePendingTransition(0, 0);
        MessagingPerformanceLogger messagingPerformanceLoggerA0G = ECH.A0G(this.A0C);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        MessagingPerformanceLogger.A0C(fbUserSession, messagingPerformanceLoggerA0G, "join_video_chat");
        synchronized (C273418w.A0D(this.A0D)) {
        }
        ((AbstractC63092tJ) C273418w.A0D(this.A0E)).A0F("join_rtc_call");
        A1A(this);
        C0DX.A07(-1546708094, iA00);
    }
}
